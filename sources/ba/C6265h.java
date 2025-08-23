package ba;

/* compiled from: Marker.java */
/* renamed from: ba.h */
/* loaded from: classes12.dex */
public class C6265h {

    /* renamed from: a */
    public final String f32567a;

    /* renamed from: b */
    public final float f32568b;

    /* renamed from: c */
    public final float f32569c;

    public C6265h(String str, float f14, float f15) {
        this.f32567a = str;
        this.f32569c = f15;
        this.f32568b = f14;
    }

    /* renamed from: a */
    public float m27539a() {
        return this.f32568b;
    }

    /* renamed from: b */
    public boolean m27540b(String str) {
        if (this.f32567a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f32567a.endsWith("\r")) {
            String str2 = this.f32567a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
