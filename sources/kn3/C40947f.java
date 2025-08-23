package kn3;

import android.content.Context;
import android.content.res.Resources;
import java.io.IOException;
import java.io.InputStream;
import nn3.C55698i;

/* compiled from: DevelopmentPlatformProvider.java */
/* renamed from: kn3.f */
/* loaded from: classes10.dex */
public class C40947f {

    /* renamed from: a */
    public final Context f159468a;

    /* renamed from: b */
    public b f159469b = null;

    /* compiled from: DevelopmentPlatformProvider.java */
    /* renamed from: kn3.f$b */
    public class b {

        /* renamed from: a */
        public final String f159470a;

        /* renamed from: b */
        public final String f159471b;

        public b() throws Resources.NotFoundException {
            int iM173747p = C55698i.m173747p(C40947f.this.f159468a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iM173747p == 0) {
                if (!C40947f.this.m122782c("flutter_assets/NOTICES.Z")) {
                    this.f159470a = null;
                    this.f159471b = null;
                    return;
                } else {
                    this.f159470a = "Flutter";
                    this.f159471b = null;
                    C40948g.m122788f().m122796i("Development platform is: Flutter");
                    return;
                }
            }
            this.f159470a = "Unity";
            String string = C40947f.this.f159468a.getResources().getString(iM173747p);
            this.f159471b = string;
            C40948g.m122788f().m122796i("Unity Editor version is: " + string);
        }
    }

    public C40947f(Context context) {
        this.f159468a = context;
    }

    /* renamed from: c */
    public final boolean m122782c(String str) throws IOException {
        if (this.f159468a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f159468a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public String m122783d() {
        return m122785f().f159470a;
    }

    /* renamed from: e */
    public String m122784e() {
        return m122785f().f159471b;
    }

    /* renamed from: f */
    public final b m122785f() {
        if (this.f159469b == null) {
            this.f159469b = new b();
        }
        return this.f159469b;
    }
}
