package wm3;

import android.util.Log;
import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.ProviderException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import sm3.InterfaceC69385a;

/* compiled from: AndroidKeystoreAesGcm.java */
/* renamed from: wm3.b */
/* loaded from: classes10.dex */
public final class C80063b implements InterfaceC69385a {

    /* renamed from: b */
    public static final String f330739b = "b";

    /* renamed from: a */
    public final SecretKey f330740a;

    public C80063b(String str, KeyStore keyStore) throws GeneralSecurityException {
        SecretKey secretKey = (SecretKey) keyStore.getKey(str, null);
        this.f330740a = secretKey;
        if (secretKey != null) {
            return;
        }
        throw new InvalidKeyException("Keystore cannot load the key with ID: " + str);
    }

    /* renamed from: e */
    public static void m252874e() throws InterruptedException {
        try {
            Thread.sleep((int) (Math.random() * 100.0d));
        } catch (InterruptedException unused) {
        }
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: a */
    public byte[] mo4514a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException, InterruptedException {
        try {
            return m252876d(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e14) {
            Log.w(f330739b, "encountered a potentially transient KeyStore error, will wait and retry", e14);
            m252874e();
            return this.m252876d(bArr, bArr2);
        }
    }

    @Override // sm3.InterfaceC69385a
    /* renamed from: b */
    public byte[] mo4515b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException, InterruptedException {
        try {
            return m252875c(bArr, bArr2);
        } catch (GeneralSecurityException | ProviderException e14) {
            Log.w(f330739b, "encountered a potentially transient KeyStore error, will wait and retry", e14);
            m252874e();
            return this.m252875c(bArr, bArr2);
        }
    }

    /* renamed from: c */
    public final byte[] m252875c(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, bArr, 0, 12);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, this.f330740a, gCMParameterSpec);
        cipher.updateAAD(bArr2);
        return cipher.doFinal(bArr, 12, bArr.length - 12);
    }

    /* renamed from: d */
    public final byte[] m252876d(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length > 2147483619) {
            throw new GeneralSecurityException("plaintext too long");
        }
        byte[] bArr3 = new byte[bArr.length + 28];
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(1, this.f330740a);
        cipher.updateAAD(bArr2);
        cipher.doFinal(bArr, 0, bArr.length, bArr3, 12);
        System.arraycopy(cipher.getIV(), 0, bArr3, 0, 12);
        return bArr3;
    }
}
