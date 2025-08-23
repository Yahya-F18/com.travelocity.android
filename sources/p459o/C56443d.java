package p459o;

import android.annotation.SuppressLint;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.security.identity.IdentityCredential;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;

/* compiled from: CryptoObjectUtils.java */
/* renamed from: o.d */
/* loaded from: classes.dex */
public class C56443d {

    /* compiled from: CryptoObjectUtils.java */
    /* renamed from: o.d$a */
    public static class a {
        @NonNull
        /* renamed from: a */
        public static KeyGenParameterSpec m175803a(@NonNull KeyGenParameterSpec.Builder builder) {
            return builder.build();
        }

        @NonNull
        /* renamed from: b */
        public static KeyGenParameterSpec.Builder m175804b(@NonNull String str, int i14) {
            return new KeyGenParameterSpec.Builder(str, i14);
        }

        /* renamed from: c */
        public static void m175805c(@NonNull KeyGenerator keyGenerator, @NonNull KeyGenParameterSpec keyGenParameterSpec) throws InvalidAlgorithmParameterException {
            keyGenerator.init(keyGenParameterSpec);
        }

        /* renamed from: d */
        public static void m175806d(@NonNull KeyGenParameterSpec.Builder builder) {
            builder.setBlockModes("CBC");
        }

        /* renamed from: e */
        public static void m175807e(@NonNull KeyGenParameterSpec.Builder builder) {
            builder.setEncryptionPaddings("PKCS7Padding");
        }
    }

    /* compiled from: CryptoObjectUtils.java */
    /* renamed from: o.d$b */
    public static class b {
        @NonNull
        /* renamed from: a */
        public static BiometricPrompt.CryptoObject m175808a(@NonNull Signature signature) {
            return new BiometricPrompt.CryptoObject(signature);
        }

        @NonNull
        /* renamed from: b */
        public static BiometricPrompt.CryptoObject m175809b(@NonNull Cipher cipher) {
            return new BiometricPrompt.CryptoObject(cipher);
        }

        @NonNull
        /* renamed from: c */
        public static BiometricPrompt.CryptoObject m175810c(@NonNull Mac mac) {
            return new BiometricPrompt.CryptoObject(mac);
        }
    }

    /* compiled from: CryptoObjectUtils.java */
    /* renamed from: o.d$c */
    public static class c {
        @NonNull
        /* renamed from: a */
        public static BiometricPrompt.CryptoObject m175811a(@NonNull IdentityCredential identityCredential) {
            return new BiometricPrompt.CryptoObject(identityCredential);
        }
    }

    @SuppressLint({"TrulyRandom"})
    /* renamed from: a */
    public static C56442c m175801a() throws NoSuchPaddingException, NoSuchAlgorithmException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder builderM175804b = a.m175804b("androidxBiometric", 3);
            a.m175806d(builderM175804b);
            a.m175807e(builderM175804b);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            a.m175805c(keyGenerator, a.m175803a(builderM175804b));
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new C56442c(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException e14) {
            Log.w("CryptoObjectUtils", "Failed to create fake crypto object.", e14);
            return null;
        }
    }

    /* renamed from: b */
    public static BiometricPrompt.CryptoObject m175802b(C56442c c56442c) {
        IdentityCredential identityCredentialM175798b;
        if (c56442c == null) {
            return null;
        }
        Cipher cipherM175797a = c56442c.m175797a();
        if (cipherM175797a != null) {
            return b.m175809b(cipherM175797a);
        }
        Signature signatureM175800d = c56442c.m175800d();
        if (signatureM175800d != null) {
            return b.m175808a(signatureM175800d);
        }
        Mac macM175799c = c56442c.m175799c();
        if (macM175799c != null) {
            return b.m175810c(macM175799c);
        }
        if (Build.VERSION.SDK_INT < 30 || (identityCredentialM175798b = c56442c.m175798b()) == null) {
            return null;
        }
        return c.m175811a(identityCredentialM175798b);
    }
}
