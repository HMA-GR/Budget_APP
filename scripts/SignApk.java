import com.android.apksig.ApkSigner;
import com.android.apksig.ApkVerifier;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.KeyStore;
import java.security.MessageDigest;
import java.security.PrivateKey;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;

class SignApk {
    public static void main(String[] args) throws Exception {
        if (args.length != 4) throw new IllegalArgumentException("unsigned.apk signed.apk key.p12 password-file");
        var store = KeyStore.getInstance("PKCS12");
        char[] password = Files.readString(Path.of(args[3])).stripTrailing().toCharArray();
        try (InputStream input = Files.newInputStream(Path.of(args[2]))) {
            store.load(input, password);
            String alias = "butcem";
            PrivateKey key = (PrivateKey) store.getKey(alias, password);
            X509Certificate cert = (X509Certificate) store.getCertificate(alias);
            var signer = new ApkSigner.SignerConfig.Builder(alias, key, List.of(cert)).build();
            var output = Path.of(args[1]).toFile();
            new ApkSigner.Builder(List.of(signer))
                .setInputApk(Path.of(args[0]).toFile()).setOutputApk(output)
                .setV1SigningEnabled(false).setV2SigningEnabled(true).setV3SigningEnabled(true).build().sign();
            var report = new ApkVerifier.Builder(output).build().verify();
            if (!report.isVerified() || !report.isVerifiedUsingV2Scheme()
                    || !report.getSignerCertificates().equals(List.of(cert))) {
                throw new IllegalStateException("Signed APK did not verify: " + report.getErrors());
            }
            System.out.println("Signer SHA-256: " +
                HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(cert.getEncoded())));
        } finally {
            Arrays.fill(password, '\0');
        }
    }
}
