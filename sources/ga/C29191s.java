package ga;

import android.graphics.Color;
import android.graphics.PointF;
import com.expedia.bookings.data.SuggestionResultType;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p284ha.AbstractC31649c;

/* compiled from: JsonUtils.java */
/* renamed from: ga.s */
/* loaded from: classes12.dex */
public class C29191s {

    /* renamed from: a */
    public static final AbstractC31649c.a f108334a = AbstractC31649c.a.m94031a("x", "y");

    /* compiled from: JsonUtils.java */
    /* renamed from: ga.s$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f108335a;

        static {
            int[] iArr = new int[AbstractC31649c.b.values().length];
            f108335a = iArr;
            try {
                iArr[AbstractC31649c.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f108335a[AbstractC31649c.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f108335a[AbstractC31649c.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: a */
    public static PointF m86874a(AbstractC31649c abstractC31649c, float f14) throws IOException {
        abstractC31649c.mo94022b();
        float fNextDouble = (float) abstractC31649c.nextDouble();
        float fNextDouble2 = (float) abstractC31649c.nextDouble();
        while (abstractC31649c.mo94026g() != AbstractC31649c.b.END_ARRAY) {
            abstractC31649c.skipValue();
        }
        abstractC31649c.mo94024d();
        return new PointF(fNextDouble * f14, fNextDouble2 * f14);
    }

    /* renamed from: b */
    public static PointF m86875b(AbstractC31649c abstractC31649c, float f14) throws IOException {
        float fNextDouble = (float) abstractC31649c.nextDouble();
        float fNextDouble2 = (float) abstractC31649c.nextDouble();
        while (abstractC31649c.hasNext()) {
            abstractC31649c.skipValue();
        }
        return new PointF(fNextDouble * f14, fNextDouble2 * f14);
    }

    /* renamed from: c */
    public static PointF m86876c(AbstractC31649c abstractC31649c, float f14) throws IOException {
        abstractC31649c.mo94023c();
        float fM86880g = 0.0f;
        float fM86880g2 = 0.0f;
        while (abstractC31649c.hasNext()) {
            int iMo94028l = abstractC31649c.mo94028l(f108334a);
            if (iMo94028l == 0) {
                fM86880g = m86880g(abstractC31649c);
            } else if (iMo94028l != 1) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                fM86880g2 = m86880g(abstractC31649c);
            }
        }
        abstractC31649c.mo94025e();
        return new PointF(fM86880g * f14, fM86880g2 * f14);
    }

    /* renamed from: d */
    public static int m86877d(AbstractC31649c abstractC31649c) throws IOException {
        abstractC31649c.mo94022b();
        int iNextDouble = (int) (abstractC31649c.nextDouble() * 255.0d);
        int iNextDouble2 = (int) (abstractC31649c.nextDouble() * 255.0d);
        int iNextDouble3 = (int) (abstractC31649c.nextDouble() * 255.0d);
        while (abstractC31649c.hasNext()) {
            abstractC31649c.skipValue();
        }
        abstractC31649c.mo94024d();
        return Color.argb(SuggestionResultType.REGION, iNextDouble, iNextDouble2, iNextDouble3);
    }

    /* renamed from: e */
    public static PointF m86878e(AbstractC31649c abstractC31649c, float f14) throws IOException {
        int i14 = a.f108335a[abstractC31649c.mo94026g().ordinal()];
        if (i14 == 1) {
            return m86875b(abstractC31649c, f14);
        }
        if (i14 == 2) {
            return m86874a(abstractC31649c, f14);
        }
        if (i14 == 3) {
            return m86876c(abstractC31649c, f14);
        }
        throw new IllegalArgumentException("Unknown point starts with " + abstractC31649c.mo94026g());
    }

    /* renamed from: f */
    public static List<PointF> m86879f(AbstractC31649c abstractC31649c, float f14) throws IOException {
        ArrayList arrayList = new ArrayList();
        abstractC31649c.mo94022b();
        while (abstractC31649c.mo94026g() == AbstractC31649c.b.BEGIN_ARRAY) {
            abstractC31649c.mo94022b();
            arrayList.add(m86878e(abstractC31649c, f14));
            abstractC31649c.mo94024d();
        }
        abstractC31649c.mo94024d();
        return arrayList;
    }

    /* renamed from: g */
    public static float m86880g(AbstractC31649c abstractC31649c) throws IOException {
        AbstractC31649c.b bVarMo94026g = abstractC31649c.mo94026g();
        int i14 = a.f108335a[bVarMo94026g.ordinal()];
        if (i14 == 1) {
            return (float) abstractC31649c.nextDouble();
        }
        if (i14 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarMo94026g);
        }
        abstractC31649c.mo94022b();
        float fNextDouble = (float) abstractC31649c.nextDouble();
        while (abstractC31649c.hasNext()) {
            abstractC31649c.skipValue();
        }
        abstractC31649c.mo94024d();
        return fNextDouble;
    }
}
