package jn3;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import androidx.annotation.NonNull;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.FirebaseApp;
import en3.InterfaceC25292a;
import go3.InterfaceC30522a;
import ho3.InterfaceC32558g;
import hp3.InterfaceC32710a;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kn3.C40945d;
import kn3.C40947f;
import kn3.C40948g;
import kn3.C40953l;
import kn3.InterfaceC40942a;
import kp3.C41542a;
import nn3.C55679a;
import nn3.C55692f;
import nn3.C55693f0;
import nn3.C55698i;
import nn3.C55703k0;
import nn3.C55706m;
import nn3.C55732z;
import on3.C57977f;
import sn3.C69421b;
import tn3.C73795g;
import vn3.C78118g;

/* compiled from: FirebaseCrashlytics.java */
/* renamed from: jn3.h */
/* loaded from: classes10.dex */
public class C37337h {

    /* renamed from: a */
    public final C55732z f143371a;

    public C37337h(@NonNull C55732z c55732z) {
        this.f143371a = c55732z;
    }

    @NonNull
    /* renamed from: b */
    public static C37337h m111590b() {
        C37337h c37337h = (C37337h) FirebaseApp.m53247m().m53255j(C37337h.class);
        if (c37337h != null) {
            return c37337h;
        }
        throw new NullPointerException("FirebaseCrashlytics component is not present.");
    }

    /* renamed from: c */
    public static C37337h m111591c(@NonNull FirebaseApp firebaseApp, @NonNull InterfaceC32558g interfaceC32558g, @NonNull InterfaceC30522a<InterfaceC40942a> interfaceC30522a, @NonNull InterfaceC30522a<InterfaceC25292a> interfaceC30522a2, @NonNull InterfaceC30522a<InterfaceC32710a> interfaceC30522a3, ExecutorService executorService, ExecutorService executorService2, ExecutorService executorService3) throws Resources.NotFoundException {
        Context contextM53256k = firebaseApp.m53256k();
        String packageName = contextM53256k.getPackageName();
        C40948g.m122788f().m122794g("Initializing Firebase Crashlytics " + C55732z.m173866n() + " for " + packageName);
        C57977f c57977f = new C57977f(executorService, executorService2);
        C73795g c73795g = new C73795g(contextM53256k);
        C55693f0 c55693f0 = new C55693f0(firebaseApp);
        C55703k0 c55703k0 = new C55703k0(contextM53256k, packageName, interfaceC32558g, c55693f0);
        C40945d c40945d = new C40945d(interfaceC30522a);
        C37333d c37333d = new C37333d(interfaceC30522a2);
        C55706m c55706m = new C55706m(c55693f0, c73795g);
        C41542a.m130904e(c55706m);
        C55732z c55732z = new C55732z(firebaseApp, c55703k0, c40945d, c55693f0, c37333d.m111583e(), c37333d.m111582d(), c73795g, c55706m, new C40953l(interfaceC30522a3), c57977f);
        String strM53351c = firebaseApp.m53258o().m53351c();
        String strM173744m = C55698i.m173744m(contextM53256k);
        List<C55692f> listM173741j = C55698i.m173741j(contextM53256k);
        C40948g.m122788f().m122790b("Mapping file ID is: " + strM173744m);
        for (C55692f c55692f : listM173741j) {
            C40948g.m122788f().m122790b(String.format("Build id for %s on %s: %s", c55692f.m173700c(), c55692f.m173698a(), c55692f.m173699b()));
        }
        try {
            C55679a c55679aM173645a = C55679a.m173645a(contextM53256k, c55703k0, strM53351c, strM173744m, listM173741j, new C40947f(contextM53256k));
            C40948g.m122788f().m122796i("Installer package name is: " + c55679aM173645a.f220714d);
            C78118g c78118gM245427l = C78118g.m245427l(contextM53256k, strM53351c, c55703k0, new C69421b(), c55679aM173645a.f220716f, c55679aM173645a.f220717g, c73795g, c55693f0);
            c78118gM245427l.m245433o(c57977f).addOnFailureListener(executorService3, new OnFailureListener() { // from class: jn3.g
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    C40948g.m122788f().m122793e("Error fetching settings.", exc);
                }
            });
            if (c55732z.m173877t(c55679aM173645a, c78118gM245427l)) {
                c55732z.m173871l(c78118gM245427l);
            }
            return new C37337h(c55732z);
        } catch (PackageManager.NameNotFoundException e14) {
            C40948g.m122788f().m122793e("Error retrieving app package info.", e14);
            return null;
        }
    }

    /* renamed from: d */
    public void m111592d(@NonNull String str) {
        this.f143371a.m173873p(str);
    }

    /* renamed from: e */
    public void m111593e(@NonNull Throwable th4) {
        if (th4 == null) {
            C40948g.m122788f().m122798k("A null value was passed to recordException. Ignoring.");
        } else {
            this.f143371a.m173874q(th4, Collections.EMPTY_MAP);
        }
    }

    /* renamed from: f */
    public void m111594f(boolean z14) {
        this.f143371a.m173878u(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public void m111595g(@NonNull String str, int i14) {
        this.f143371a.m173879v(str, Integer.toString(i14));
    }

    /* renamed from: h */
    public void m111596h(@NonNull String str, @NonNull String str2) {
        this.f143371a.m173879v(str, str2);
    }

    /* renamed from: i */
    public void m111597i(@NonNull String str, boolean z14) {
        this.f143371a.m173879v(str, Boolean.toString(z14));
    }

    /* renamed from: j */
    public void m111598j(@NonNull String str) {
        this.f143371a.m173880w(str);
    }
}
