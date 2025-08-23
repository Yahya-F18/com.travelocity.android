package p459o;

import android.content.Context;
import android.hardware.biometrics.BiometricManager;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.biometric.C1722a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p198e3.C23893a;

/* compiled from: BiometricManager.java */
/* renamed from: o.b */
/* loaded from: classes.dex */
public class C56441b {

    /* renamed from: a */
    @NonNull
    public final d f223675a;

    /* renamed from: b */
    public final BiometricManager f223676b;

    /* renamed from: c */
    public final C23893a f223677c;

    /* compiled from: BiometricManager.java */
    /* renamed from: o.b$a */
    public static class a {
        /* renamed from: a */
        public static int m175788a(@NonNull BiometricManager biometricManager) {
            return biometricManager.canAuthenticate();
        }

        /* renamed from: b */
        public static BiometricManager m175789b(@NonNull Context context) {
            return (BiometricManager) context.getSystemService(BiometricManager.class);
        }

        /* renamed from: c */
        public static Method m175790c() {
            try {
                return BiometricManager.class.getMethod("canAuthenticate", BiometricPrompt.CryptoObject.class);
            } catch (NoSuchMethodException unused) {
                return null;
            }
        }
    }

    /* compiled from: BiometricManager.java */
    /* renamed from: o.b$b */
    public static class b {
        /* renamed from: a */
        public static int m175791a(@NonNull BiometricManager biometricManager, int i14) {
            return biometricManager.canAuthenticate(i14);
        }
    }

    /* compiled from: BiometricManager.java */
    /* renamed from: o.b$c */
    public static class c implements d {

        /* renamed from: a */
        @NonNull
        public final Context f223678a;

        public c(@NonNull Context context) {
            this.f223678a = context.getApplicationContext();
        }

        @Override // p459o.C56441b.d
        /* renamed from: a */
        public boolean mo175792a() {
            return C56444e.m175812a(this.f223678a) != null;
        }

        @Override // p459o.C56441b.d
        /* renamed from: b */
        public boolean mo175793b() {
            return C56444e.m175813b(this.f223678a);
        }

        @Override // p459o.C56441b.d
        /* renamed from: c */
        public boolean mo175794c() {
            return C1722a.m5930a(this.f223678a, Build.MODEL);
        }

        @Override // p459o.C56441b.d
        /* renamed from: d */
        public C23893a mo175795d() {
            return C23893a.m70249a(this.f223678a);
        }

        @Override // p459o.C56441b.d
        /* renamed from: e */
        public BiometricManager mo175796e() {
            return a.m175789b(this.f223678a);
        }
    }

    /* compiled from: BiometricManager.java */
    /* renamed from: o.b$d */
    public interface d {
        /* renamed from: a */
        boolean mo175792a();

        /* renamed from: b */
        boolean mo175793b();

        /* renamed from: c */
        boolean mo175794c();

        /* renamed from: d */
        C23893a mo175795d();

        /* renamed from: e */
        BiometricManager mo175796e();
    }

    public C56441b(@NonNull d dVar) {
        this.f223675a = dVar;
        int i14 = Build.VERSION.SDK_INT;
        this.f223676b = dVar.mo175796e();
        this.f223677c = i14 <= 29 ? dVar.mo175795d() : null;
    }

    @NonNull
    /* renamed from: g */
    public static C56441b m175781g(@NonNull Context context) {
        return new C56441b(new c(context));
    }

    /* renamed from: a */
    public int m175782a(int i14) {
        if (Build.VERSION.SDK_INT < 30) {
            return m175783b(i14);
        }
        BiometricManager biometricManager = this.f223676b;
        if (biometricManager != null) {
            return b.m175791a(biometricManager, i14);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }

    /* renamed from: b */
    public final int m175783b(int i14) {
        if (!C56440a.m175779b(i14)) {
            return -2;
        }
        if (i14 != 0 && this.f223675a.mo175792a()) {
            return C56440a.m175778a(i14) ? this.f223675a.mo175793b() ? 0 : 11 : Build.VERSION.SDK_INT == 29 ? C56440a.m175780c(i14) ? m175787f() : m175786e() : m175784c();
        }
        return 12;
    }

    /* renamed from: c */
    public final int m175784c() {
        C23893a c23893a = this.f223677c;
        if (c23893a == null) {
            Log.e("BiometricManager", "Failure in canAuthenticate(). FingerprintManager was null.");
            return 1;
        }
        if (c23893a.m70252d()) {
            return !this.f223677c.m70251c() ? 11 : 0;
        }
        return 12;
    }

    /* renamed from: d */
    public final int m175785d() {
        return !this.f223675a.mo175793b() ? m175784c() : m175784c() == 0 ? 0 : -1;
    }

    /* renamed from: e */
    public final int m175786e() {
        BiometricPrompt.CryptoObject cryptoObjectM175802b;
        Method methodM175790c = a.m175790c();
        if (methodM175790c != null && (cryptoObjectM175802b = C56443d.m175802b(C56443d.m175801a())) != null) {
            try {
                Object objInvoke = Build.VERSION.SDK_INT == 29 ? methodM175790c.invoke(this.f223676b, cryptoObjectM175802b) : null;
                if (objInvoke instanceof Integer) {
                    return ((Integer) objInvoke).intValue();
                }
                Log.w("BiometricManager", "Invalid return type for canAuthenticate(CryptoObject).");
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException e14) {
                Log.w("BiometricManager", "Failed to invoke canAuthenticate(CryptoObject).", e14);
            }
        }
        int iM175787f = m175787f();
        return (this.f223675a.mo175794c() || iM175787f != 0) ? iM175787f : m175785d();
    }

    /* renamed from: f */
    public final int m175787f() {
        BiometricManager biometricManager = this.f223676b;
        if (biometricManager != null) {
            return a.m175788a(biometricManager);
        }
        Log.e("BiometricManager", "Failure in canAuthenticate(). BiometricManager was null.");
        return 1;
    }
}
