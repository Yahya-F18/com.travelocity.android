package ga;

import android.graphics.Rect;
import androidx.collection.C1742b1;
import androidx.collection.C1789y;
import ba.C6260c;
import ba.C6261d;
import ba.C6265h;
import com.airbnb.lottie.C8618g0;
import com.airbnb.lottie.C8619h;
import io.ably.lib.transport.Defaults;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p205ea.C24353e;
import p284ha.AbstractC31649c;
import p315ia.C33940d;
import p315ia.C33944h;

/* compiled from: LottieCompositionMoshiParser.java */
/* renamed from: ga.w */
/* loaded from: classes12.dex */
public class C29195w {

    /* renamed from: a */
    public static final AbstractC31649c.a f108345a = AbstractC31649c.a.m94031a("w", "h", "ip", "op", "fr", Defaults.ABLY_VERSION_PARAM, "layers", "assets", "fonts", "chars", "markers");

    /* renamed from: b */
    public static AbstractC31649c.a f108346b = AbstractC31649c.a.m94031a("id", "layers", "w", "h", "p", "u");

    /* renamed from: c */
    public static final AbstractC31649c.a f108347c = AbstractC31649c.a.m94031a("list");

    /* renamed from: d */
    public static final AbstractC31649c.a f108348d = AbstractC31649c.a.m94031a("cm", "tm", "dr");

    /* JADX WARN: Failed to find 'out' block for switch in B:6:0x0044. Please report as an issue. */
    /* renamed from: a */
    public static C8619h m86893a(AbstractC31649c abstractC31649c) throws IOException {
        float f14;
        AbstractC31649c abstractC31649c2 = abstractC31649c;
        float fM101008e = C33944h.m101008e();
        C1789y<C24353e> c1789y = new C1789y<>();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        C1742b1<C6261d> c1742b1 = new C1742b1<>();
        C8619h c8619h = new C8619h();
        abstractC31649c2.mo94023c();
        float fNextDouble = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        int iNextInt = 0;
        int iNextInt2 = 0;
        while (abstractC31649c2.hasNext()) {
            switch (abstractC31649c2.mo94028l(f108345a)) {
                case 0:
                    iNextInt = abstractC31649c.nextInt();
                    abstractC31649c2 = abstractC31649c;
                    break;
                case 1:
                    iNextInt2 = abstractC31649c.nextInt();
                    abstractC31649c2 = abstractC31649c;
                    break;
                case 2:
                    f14 = fM101008e;
                    fNextDouble = (float) abstractC31649c.nextDouble();
                    abstractC31649c2 = abstractC31649c;
                    fM101008e = f14;
                    break;
                case 3:
                    f14 = fM101008e;
                    fNextDouble2 = ((float) abstractC31649c.nextDouble()) - 0.01f;
                    abstractC31649c2 = abstractC31649c;
                    fM101008e = f14;
                    break;
                case 4:
                    f14 = fM101008e;
                    fNextDouble3 = (float) abstractC31649c.nextDouble();
                    abstractC31649c2 = abstractC31649c;
                    fM101008e = f14;
                    break;
                case 5:
                    String[] strArrSplit = abstractC31649c2.nextString().split("\\.");
                    if (!C33944h.m101013j(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), 4, 4, 0)) {
                        c8619h.m34847a("Lottie only supports bodymovin >= 4.4.0");
                    }
                    abstractC31649c2 = abstractC31649c;
                    break;
                case 6:
                    m86897e(abstractC31649c2, c8619h, arrayList, c1789y);
                    abstractC31649c2 = abstractC31649c;
                    break;
                case 7:
                    m86894b(abstractC31649c2, c8619h, map, map2);
                    abstractC31649c2 = abstractC31649c;
                    break;
                case 8:
                    m86896d(abstractC31649c2, map3);
                    abstractC31649c2 = abstractC31649c;
                    break;
                case 9:
                    m86895c(abstractC31649c2, c8619h, c1742b1);
                    abstractC31649c2 = abstractC31649c;
                    break;
                case 10:
                    m86898f(abstractC31649c2, arrayList2);
                    abstractC31649c2 = abstractC31649c;
                    break;
                default:
                    abstractC31649c2.mo94029m();
                    abstractC31649c2.skipValue();
                    abstractC31649c2 = abstractC31649c;
                    break;
            }
        }
        float f15 = fM101008e;
        c8619h.m34866t(new Rect(0, 0, (int) (iNextInt * f15), (int) (iNextInt2 * f15)), fNextDouble, fNextDouble2, fNextDouble3, arrayList, c1789y, map, map2, c1742b1, map3, arrayList2);
        return c8619h;
    }

    /* renamed from: b */
    public static void m86894b(AbstractC31649c abstractC31649c, C8619h c8619h, Map<String, List<C24353e>> map, Map<String, C8618g0> map2) throws IOException {
        abstractC31649c.mo94022b();
        while (abstractC31649c.hasNext()) {
            ArrayList arrayList = new ArrayList();
            C1789y c1789y = new C1789y();
            abstractC31649c.mo94023c();
            int iNextInt = 0;
            int iNextInt2 = 0;
            String strNextString = null;
            String strNextString2 = null;
            String strNextString3 = null;
            while (abstractC31649c.hasNext()) {
                int iMo94028l = abstractC31649c.mo94028l(f108346b);
                if (iMo94028l == 0) {
                    strNextString = abstractC31649c.nextString();
                } else if (iMo94028l == 1) {
                    abstractC31649c.mo94022b();
                    while (abstractC31649c.hasNext()) {
                        C24353e c24353eM86892b = C29194v.m86892b(abstractC31649c, c8619h);
                        c1789y.m6288i(c24353eM86892b.m71995d(), c24353eM86892b);
                        arrayList.add(c24353eM86892b);
                    }
                    abstractC31649c.mo94024d();
                } else if (iMo94028l == 2) {
                    iNextInt = abstractC31649c.nextInt();
                } else if (iMo94028l == 3) {
                    iNextInt2 = abstractC31649c.nextInt();
                } else if (iMo94028l == 4) {
                    strNextString2 = abstractC31649c.nextString();
                } else if (iMo94028l != 5) {
                    abstractC31649c.mo94029m();
                    abstractC31649c.skipValue();
                } else {
                    strNextString3 = abstractC31649c.nextString();
                }
            }
            abstractC31649c.mo94025e();
            if (strNextString2 != null) {
                C8618g0 c8618g0 = new C8618g0(iNextInt, iNextInt2, strNextString, strNextString2, strNextString3);
                map2.put(c8618g0.m34844d(), c8618g0);
            } else {
                map.put(strNextString, arrayList);
            }
        }
        abstractC31649c.mo94024d();
    }

    /* renamed from: c */
    public static void m86895c(AbstractC31649c abstractC31649c, C8619h c8619h, C1742b1<C6261d> c1742b1) throws IOException {
        abstractC31649c.mo94022b();
        while (abstractC31649c.hasNext()) {
            C6261d c6261dM86863a = C29183m.m86863a(abstractC31649c, c8619h);
            c1742b1.m5999l(c6261dM86863a.hashCode(), c6261dM86863a);
        }
        abstractC31649c.mo94024d();
    }

    /* renamed from: d */
    public static void m86896d(AbstractC31649c abstractC31649c, Map<String, C6260c> map) throws IOException {
        abstractC31649c.mo94023c();
        while (abstractC31649c.hasNext()) {
            if (abstractC31649c.mo94028l(f108347c) != 0) {
                abstractC31649c.mo94029m();
                abstractC31649c.skipValue();
            } else {
                abstractC31649c.mo94022b();
                while (abstractC31649c.hasNext()) {
                    C6260c c6260cM86865a = C29185n.m86865a(abstractC31649c);
                    map.put(c6260cM86865a.m27518b(), c6260cM86865a);
                }
                abstractC31649c.mo94024d();
            }
        }
        abstractC31649c.mo94025e();
    }

    /* renamed from: e */
    public static void m86897e(AbstractC31649c abstractC31649c, C8619h c8619h, List<C24353e> list, C1789y<C24353e> c1789y) throws IOException {
        abstractC31649c.mo94022b();
        int i14 = 0;
        while (abstractC31649c.hasNext()) {
            C24353e c24353eM86892b = C29194v.m86892b(abstractC31649c, c8619h);
            if (c24353eM86892b.m71997f() == C24353e.a.IMAGE) {
                i14++;
            }
            list.add(c24353eM86892b);
            c1789y.m6288i(c24353eM86892b.m71995d(), c24353eM86892b);
            if (i14 > 4) {
                C33940d.m100966c("You have " + i14 + " images. Lottie should primarily be used with shapes. If you are using Adobe Illustrator, convert the Illustrator layers to shape layers.");
            }
        }
        abstractC31649c.mo94024d();
    }

    /* renamed from: f */
    public static void m86898f(AbstractC31649c abstractC31649c, List<C6265h> list) throws IOException {
        abstractC31649c.mo94022b();
        while (abstractC31649c.hasNext()) {
            abstractC31649c.mo94023c();
            float fNextDouble = 0.0f;
            String strNextString = null;
            float fNextDouble2 = 0.0f;
            while (abstractC31649c.hasNext()) {
                int iMo94028l = abstractC31649c.mo94028l(f108348d);
                if (iMo94028l == 0) {
                    strNextString = abstractC31649c.nextString();
                } else if (iMo94028l == 1) {
                    fNextDouble = (float) abstractC31649c.nextDouble();
                } else if (iMo94028l != 2) {
                    abstractC31649c.mo94029m();
                    abstractC31649c.skipValue();
                } else {
                    fNextDouble2 = (float) abstractC31649c.nextDouble();
                }
            }
            abstractC31649c.mo94025e();
            list.add(new C6265h(strNextString, fNextDouble, fNextDouble2));
        }
        abstractC31649c.mo94024d();
    }
}
