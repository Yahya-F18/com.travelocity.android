package nn3;

import java.io.File;
import java.io.IOException;
import kn3.C40948g;
import tn3.C73795g;

/* compiled from: CrashlyticsFileMarker.java */
/* renamed from: nn3.a0 */
/* loaded from: classes10.dex */
public class C55680a0 {

    /* renamed from: a */
    public final String f220719a;

    /* renamed from: b */
    public final C73795g f220720b;

    public C55680a0(String str, C73795g c73795g) {
        this.f220719a = str;
        this.f220720b = c73795g;
    }

    /* renamed from: a */
    public boolean m173647a() {
        try {
            return m173648b().createNewFile();
        } catch (IOException e14) {
            C40948g.m122788f().m122793e("Error creating marker: " + this.f220719a, e14);
            return false;
        }
    }

    /* renamed from: b */
    public final File m173648b() {
        return this.f220720b.m232726g(this.f220719a);
    }

    /* renamed from: c */
    public boolean m173649c() {
        return m173648b().exists();
    }

    /* renamed from: d */
    public boolean m173650d() {
        return m173648b().delete();
    }
}
