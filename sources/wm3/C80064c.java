package wm3;

import an3.C1446u;
import an3.C1448w;
import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import javax.crypto.KeyGenerator;
import sm3.InterfaceC69385a;
import sm3.InterfaceC69397m;

/* compiled from: AndroidKeystoreKmsClient.java */
/* renamed from: wm3.c */
/* loaded from: classes10.dex */
public final class C80064c implements InterfaceC69397m {

    /* renamed from: c */
    public static final String f330741c = "c";

    /* renamed from: a */
    public final String f330742a;

    /* renamed from: b */
    public KeyStore f330743b;

    /* compiled from: AndroidKeystoreKmsClient.java */
    /* renamed from: wm3.c$b */
    public static final class b {

        /* renamed from: a */
        public String f330744a = null;

        /* renamed from: b */
        public KeyStore f330745b;

        public b() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
            this.f330745b = null;
            if (!C80064c.m252879f()) {
                throw new IllegalStateException("need Android Keystore on Android M or newer");
            }
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f330745b = keyStore;
                keyStore.load(null);
            } catch (IOException | GeneralSecurityException e14) {
                throw new IllegalStateException(e14);
            }
        }

        /* renamed from: a */
        public C80064c m252882a() {
            return new C80064c(this);
        }

        /* renamed from: b */
        public b m252883b(KeyStore keyStore) {
            if (keyStore == null) {
                throw new IllegalArgumentException("val cannot be null");
            }
            this.f330745b = keyStore;
            return this;
        }
    }

    /* renamed from: d */
    public static void m252878d(String str) throws GeneralSecurityException {
        if (new C80064c().m252881e(str)) {
            throw new IllegalArgumentException(String.format("cannot generate a new key %s because it already exists; please delete it with deleteKey() and try again", str));
        }
        String strM4592b = C1448w.m4592b("android-keystore://", str);
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
        keyGenerator.init(new KeyGenParameterSpec.Builder(strM4592b, 3).setKeySize(256).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").build());
        keyGenerator.generateKey();
    }

    /* renamed from: f */
    public static boolean m252879f() {
        return true;
    }

    /* renamed from: g */
    public static InterfaceC69385a m252880g(InterfaceC69385a interfaceC69385a) throws GeneralSecurityException {
        byte[] bArrM4587c = C1446u.m4587c(10);
        byte[] bArr = new byte[0];
        if (Arrays.equals(bArrM4587c, interfaceC69385a.mo4515b(interfaceC69385a.mo4514a(bArrM4587c, bArr), bArr))) {
            return interfaceC69385a;
        }
        throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0023  */
    @Override // sm3.InterfaceC69397m
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized boolean mo216727a(java.lang.String r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.String r0 = r2.f330742a     // Catch: java.lang.Throwable -> Le
            r1 = 1
            if (r0 == 0) goto L10
            boolean r0 = r0.equals(r3)     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto L10
            monitor-exit(r2)
            return r1
        Le:
            r3 = move-exception
            goto L26
        L10:
            java.lang.String r0 = r2.f330742a     // Catch: java.lang.Throwable -> Le
            if (r0 != 0) goto L23
            java.util.Locale r0 = java.util.Locale.US     // Catch: java.lang.Throwable -> Le
            java.lang.String r3 = r3.toLowerCase(r0)     // Catch: java.lang.Throwable -> Le
            java.lang.String r0 = "android-keystore://"
            boolean r3 = r3.startsWith(r0)     // Catch: java.lang.Throwable -> Le
            if (r3 == 0) goto L23
            goto L24
        L23:
            r1 = 0
        L24:
            monitor-exit(r2)
            return r1
        L26:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> Le
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: wm3.C80064c.mo216727a(java.lang.String):boolean");
    }

    @Override // sm3.InterfaceC69397m
    /* renamed from: b */
    public synchronized InterfaceC69385a mo216728b(String str) throws GeneralSecurityException {
        try {
            String str2 = this.f330742a;
            if (str2 != null && !str2.equals(str)) {
                throw new GeneralSecurityException(String.format("this client is bound to %s, cannot load keys bound to %s", this.f330742a, str));
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return m252880g(new C80063b(C1448w.m4592b("android-keystore://", str), this.f330743b));
    }

    /* renamed from: e */
    public synchronized boolean m252881e(String str) throws GeneralSecurityException {
        String strM4592b;
        strM4592b = C1448w.m4592b("android-keystore://", str);
        try {
        } catch (NullPointerException unused) {
            Log.w(f330741c, "Keystore is temporarily unavailable, wait 20ms, reinitialize Keystore and try again.");
            try {
                Thread.sleep(20L);
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                this.f330743b = keyStore;
                keyStore.load(null);
            } catch (IOException e14) {
                throw new GeneralSecurityException(e14);
            } catch (InterruptedException unused2) {
            }
            return this.f330743b.containsAlias(strM4592b);
        }
        return this.f330743b.containsAlias(strM4592b);
    }

    public C80064c() throws GeneralSecurityException {
        this(new b());
    }

    public C80064c(b bVar) {
        this.f330742a = bVar.f330744a;
        this.f330743b = bVar.f330745b;
    }
}
