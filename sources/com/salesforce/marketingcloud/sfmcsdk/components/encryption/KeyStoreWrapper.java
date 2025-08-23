package com.salesforce.marketingcloud.sfmcsdk.components.encryption;

import android.content.Context;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Base64;
import android.util.Log;
import java.io.IOException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.cert.CertificateException;

/* loaded from: classes11.dex */
class KeyStoreWrapper {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";

    /* renamed from: EC */
    private static final String f69410EC = "EC";
    private static final int EC_KEY_LENGTH = 256;
    private static final String RSA = "RSA";
    private static final int RSA_KEY_LENGTH = 2048;
    private static final String TAG = "KeyStoreWrapper";
    private final Context context;
    private final KeyStore keyStore = loadKeyStore();

    public KeyStoreWrapper(Context context) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException {
        this.context = context.getApplicationContext();
    }

    private synchronized void createKeysIfNecessary(String str, String str2, int i14) {
        try {
        } catch (Exception e14) {
            Log.e(TAG, "Could not generate key pair", e14);
        }
        if (!this.keyStore.containsAlias(str2)) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, ANDROID_KEYSTORE);
            KeyGenParameterSpec.Builder encryptionPaddings = new KeyGenParameterSpec.Builder(str2, 3).setKeySize(i14).setEncryptionPaddings("PKCS1Padding");
            encryptionPaddings.setIsStrongBoxBacked(false);
            keyPairGenerator.initialize(encryptionPaddings.build());
            keyPairGenerator.generateKeyPair();
        }
    }

    private PrivateKey getPrivateKey(String str, String str2, int i14) {
        createKeysIfNecessary(str, str2, i14);
        try {
            return (PrivateKey) this.keyStore.getKey(str2, null);
        } catch (Exception e14) {
            Log.e(TAG, "Could not retrieve private key", e14);
            return null;
        }
    }

    private PublicKey getPublicKey(String str, String str2, int i14) {
        createKeysIfNecessary(str, str2, i14);
        try {
            return this.keyStore.getCertificate(str2).getPublicKey();
        } catch (Exception e14) {
            Log.e(TAG, "Could not retrieve public key", e14);
            return null;
        }
    }

    private String getPublicKeyString(String str, String str2, int i14) {
        PublicKey publicKey = getPublicKey(str, str2, i14);
        if (publicKey != null) {
            return Base64.encodeToString(publicKey.getEncoded(), 3);
        }
        return null;
    }

    private KeyStore loadKeyStore() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEYSTORE);
        keyStore.load(null);
        return keyStore;
    }

    public PrivateKey getECPrivateKey(String str) {
        return getPrivateKey(f69410EC, str, 256);
    }

    public PublicKey getECPublicKey(String str) {
        return getPublicKey(f69410EC, str, 256);
    }

    public String getECPublicString(String str) {
        return getPublicKeyString(f69410EC, str, 256);
    }

    public PrivateKey getRSAPrivateKey(String str) {
        return getRSAPrivateKey(str, 2048);
    }

    public PublicKey getRSAPublicKey(String str) {
        return getRSAPublicKey(str, 2048);
    }

    public String getRSAPublicString(String str) {
        return getRSAPublicString(str, 2048);
    }

    public PrivateKey getRSAPrivateKey(String str, int i14) {
        return getPrivateKey(RSA, str, i14);
    }

    public PublicKey getRSAPublicKey(String str, int i14) {
        return getPublicKey(RSA, str, i14);
    }

    public String getRSAPublicString(String str, int i14) {
        return getPublicKeyString(RSA, str, i14);
    }
}
