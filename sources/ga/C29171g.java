package ga;

import android.graphics.Color;
import java.io.IOException;
import p284ha.AbstractC31649c;

/* compiled from: ColorParser.java */
/* renamed from: ga.g */
/* loaded from: classes12.dex */
public class C29171g implements InterfaceC29186n0<Integer> {

    /* renamed from: a */
    public static final C29171g f108298a = new C29171g();

    @Override // ga.InterfaceC29186n0
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer mo86816a(AbstractC31649c abstractC31649c, float f14) throws IOException {
        boolean z14 = abstractC31649c.mo94026g() == AbstractC31649c.b.BEGIN_ARRAY;
        if (z14) {
            abstractC31649c.mo94022b();
        }
        double dNextDouble = abstractC31649c.nextDouble();
        double dNextDouble2 = abstractC31649c.nextDouble();
        double dNextDouble3 = abstractC31649c.nextDouble();
        double dNextDouble4 = abstractC31649c.mo94026g() == AbstractC31649c.b.NUMBER ? abstractC31649c.nextDouble() : 1.0d;
        if (z14) {
            abstractC31649c.mo94024d();
        }
        if (dNextDouble <= 1.0d && dNextDouble2 <= 1.0d && dNextDouble3 <= 1.0d) {
            dNextDouble *= 255.0d;
            dNextDouble2 *= 255.0d;
            dNextDouble3 *= 255.0d;
            if (dNextDouble4 <= 1.0d) {
                dNextDouble4 *= 255.0d;
            }
        }
        return Integer.valueOf(Color.argb((int) dNextDouble4, (int) dNextDouble, (int) dNextDouble2, (int) dNextDouble3));
    }
}
