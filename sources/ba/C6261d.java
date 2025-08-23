package ba;

import java.util.List;
import p174da.C21404p;

/* compiled from: FontCharacter.java */
/* renamed from: ba.d */
/* loaded from: classes12.dex */
public class C6261d {

    /* renamed from: a */
    public final List<C21404p> f32556a;

    /* renamed from: b */
    public final char f32557b;

    /* renamed from: c */
    public final double f32558c;

    /* renamed from: d */
    public final double f32559d;

    /* renamed from: e */
    public final String f32560e;

    /* renamed from: f */
    public final String f32561f;

    public C6261d(List<C21404p> list, char c14, double d14, double d15, String str, String str2) {
        this.f32556a = list;
        this.f32557b = c14;
        this.f32558c = d14;
        this.f32559d = d15;
        this.f32560e = str;
        this.f32561f = str2;
    }

    /* renamed from: c */
    public static int m27522c(char c14, String str, String str2) {
        return (((c14 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* renamed from: a */
    public List<C21404p> m27523a() {
        return this.f32556a;
    }

    /* renamed from: b */
    public double m27524b() {
        return this.f32559d;
    }

    public int hashCode() {
        return m27522c(this.f32557b, this.f32561f, this.f32560e);
    }
}
