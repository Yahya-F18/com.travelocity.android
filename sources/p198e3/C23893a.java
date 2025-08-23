package p198e3;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.os.CancellationSignal;
import android.os.Handler;
import androidx.annotation.NonNull;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: FingerprintManagerCompat.java */
@Deprecated
/* renamed from: e3.a */
/* loaded from: classes.dex */
public class C23893a {

    /* renamed from: a */
    public final Context f83782a;

    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: e3.a$a */
    public static class a {
        /* renamed from: a */
        public static void m70253a(Object obj, Object obj2, CancellationSignal cancellationSignal, int i14, Object obj3, Handler handler) {
            ((FingerprintManager) obj).authenticate((FingerprintManager.CryptoObject) obj2, cancellationSignal, i14, (FingerprintManager.AuthenticationCallback) obj3, handler);
        }

        /* renamed from: b */
        public static FingerprintManager.CryptoObject m70254b(Object obj) {
            return ((FingerprintManager.AuthenticationResult) obj).getCryptoObject();
        }

        /* renamed from: c */
        public static FingerprintManager m70255c(Context context) {
            if (context.getPackageManager().hasSystemFeature("android.hardware.fingerprint")) {
                return (FingerprintManager) context.getSystemService(FingerprintManager.class);
            }
            return null;
        }

        /* renamed from: d */
        public static boolean m70256d(Object obj) {
            return ((FingerprintManager) obj).hasEnrolledFingerprints();
        }

        /* renamed from: e */
        public static boolean m70257e(Object obj) {
            return ((FingerprintManager) obj).isHardwareDetected();
        }

        /* renamed from: f */
        public static b m70258f(Object obj) {
            FingerprintManager.CryptoObject cryptoObject = (FingerprintManager.CryptoObject) obj;
            if (cryptoObject == null) {
                return null;
            }
            if (cryptoObject.getCipher() != null) {
                return new b(cryptoObject.getCipher());
            }
            if (cryptoObject.getSignature() != null) {
                return new b(cryptoObject.getSignature());
            }
            if (cryptoObject.getMac() != null) {
                return new b(cryptoObject.getMac());
            }
            return null;
        }

        /* renamed from: g */
        public static FingerprintManager.CryptoObject m70259g(b bVar) {
            if (bVar == null) {
                return null;
            }
            if (bVar.m70260a() != null) {
                return new FingerprintManager.CryptoObject(bVar.m70260a());
            }
            if (bVar.m70262c() != null) {
                return new FingerprintManager.CryptoObject(bVar.m70262c());
            }
            if (bVar.m70261b() != null) {
                return new FingerprintManager.CryptoObject(bVar.m70261b());
            }
            return null;
        }
    }

    public C23893a(Context context) {
        this.f83782a = context;
    }

    @NonNull
    /* renamed from: a */
    public static C23893a m70249a(@NonNull Context context) {
        return new C23893a(context);
    }

    /* renamed from: b */
    public static FingerprintManager m70250b(@NonNull Context context) {
        return a.m70255c(context);
    }

    /* renamed from: c */
    public boolean m70251c() {
        FingerprintManager fingerprintManagerM70250b = m70250b(this.f83782a);
        return fingerprintManagerM70250b != null && a.m70256d(fingerprintManagerM70250b);
    }

    /* renamed from: d */
    public boolean m70252d() {
        FingerprintManager fingerprintManagerM70250b = m70250b(this.f83782a);
        return fingerprintManagerM70250b != null && a.m70257e(fingerprintManagerM70250b);
    }

    /* compiled from: FingerprintManagerCompat.java */
    /* renamed from: e3.a$b */
    public static class b {

        /* renamed from: a */
        public final Signature f83783a;

        /* renamed from: b */
        public final Cipher f83784b;

        /* renamed from: c */
        public final Mac f83785c;

        public b(@NonNull Signature signature) {
            this.f83783a = signature;
            this.f83784b = null;
            this.f83785c = null;
        }

        /* renamed from: a */
        public Cipher m70260a() {
            return this.f83784b;
        }

        /* renamed from: b */
        public Mac m70261b() {
            return this.f83785c;
        }

        /* renamed from: c */
        public Signature m70262c() {
            return this.f83783a;
        }

        public b(@NonNull Cipher cipher) {
            this.f83784b = cipher;
            this.f83783a = null;
            this.f83785c = null;
        }

        public b(@NonNull Mac mac) {
            this.f83785c = mac;
            this.f83784b = null;
            this.f83783a = null;
        }
    }
}
