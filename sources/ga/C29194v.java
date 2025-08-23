package ga;

import android.graphics.Color;
import android.graphics.Rect;
import ca.C7781b;
import ca.C7789j;
import ca.C7790k;
import ca.C7791l;
import com.airbnb.lottie.C8619h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p174da.C21389a;
import p174da.InterfaceC21391c;
import p205ea.C24353e;
import p284ha.AbstractC31649c;
import p315ia.C33944h;
import p341ja.C36308a;

/* compiled from: LayerParser.java */
/* renamed from: ga.v */
/* loaded from: classes12.dex */
public class C29194v {

    /* renamed from: a */
    public static final AbstractC31649c.a f108341a = AbstractC31649c.a.m94031a("nm", "ind", "refId", "ty", LocalState.JSON_PROPERTY_PARENT, "sw", "sh", "sc", "ks", "tt", "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", "ip", "op", "tm", "cl", "hd");

    /* renamed from: b */
    public static final AbstractC31649c.a f108342b = AbstractC31649c.a.m94031a("d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX);

    /* renamed from: c */
    public static final AbstractC31649c.a f108343c = AbstractC31649c.a.m94031a("ty", "nm");

    /* compiled from: LayerParser.java */
    /* renamed from: ga.v$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f108344a;

        static {
            int[] iArr = new int[C24353e.b.values().length];
            f108344a = iArr;
            try {
                iArr[C24353e.b.LUMA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f108344a[C24353e.b.LUMA_INVERTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: a */
    public static C24353e m86891a(C8619h c8619h) {
        Rect rectM34848b = c8619h.m34848b();
        List list = Collections.EMPTY_LIST;
        return new C24353e(list, c8619h, "__container", -1L, C24353e.a.PRE_COMP, -1L, null, list, new C7791l(), 0, 0, 0, 0.0f, 0.0f, rectM34848b.width(), rectM34848b.height(), null, null, list, C24353e.b.NONE, null, false, null, null);
    }

    /* renamed from: b */
    public static C24353e m86892b(AbstractC31649c abstractC31649c, C8619h c8619h) throws IOException {
        Float f14;
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(1.0f);
        C24353e.b bVar = C24353e.b.NONE;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        abstractC31649c.mo94023c();
        C24353e.b bVar2 = bVar;
        String strNextString = null;
        C7791l c7791lM86827g = null;
        C7789j c7789jM86832d = null;
        C7790k c7790kM86818a = null;
        C7781b c7781bM86834f = null;
        C21389a c21389aM86842b = null;
        C29177j c29177jM86859b = null;
        float fNextDouble = 0.0f;
        float fM34852f = 0.0f;
        float fNextDouble2 = 0.0f;
        float fNextDouble3 = 0.0f;
        float fNextDouble4 = 0.0f;
        long jNextInt = 0;
        int iNextInt = 0;
        int iNextInt2 = 0;
        int color = 0;
        boolean zNextBoolean = false;
        long jNextInt2 = -1;
        float fNextDouble5 = 1.0f;
        String strNextString2 = "UNSET";
        String strNextString3 = null;
        C24353e.a aVar = null;
        while (abstractC31649c.hasNext()) {
            switch (abstractC31649c.mo94028l(f108341a)) {
                case 0:
                    strNextString2 = abstractC31649c.nextString();
                    break;
                case 1:
                    jNextInt = abstractC31649c.nextInt();
                    break;
                case 2:
                    strNextString = abstractC31649c.nextString();
                    break;
                case 3:
                    int iNextInt3 = abstractC31649c.nextInt();
                    aVar = C24353e.a.UNKNOWN;
                    if (iNextInt3 >= aVar.ordinal()) {
                        break;
                    } else {
                        aVar = C24353e.a.values()[iNextInt3];
                        break;
                    }
                case 4:
                    jNextInt2 = abstractC31649c.nextInt();
                    break;
                case 5:
                    iNextInt = (int) (abstractC31649c.nextInt() * C33944h.m101008e());
                    break;
                case 6:
                    iNextInt2 = (int) (abstractC31649c.nextInt() * C33944h.m101008e());
                    break;
                case 7:
                    color = Color.parseColor(abstractC31649c.nextString());
                    break;
                case 8:
                    c7791lM86827g = C29163c.m86827g(abstractC31649c, c8619h);
                    break;
                case 9:
                    int iNextInt4 = abstractC31649c.nextInt();
                    if (iNextInt4 < C24353e.b.values().length) {
                        bVar2 = C24353e.b.values()[iNextInt4];
                        int i14 = a.f108344a[bVar2.ordinal()];
                        if (i14 == 1) {
                            c8619h.m34847a("Unsupported matte type: Luma");
                        } else if (i14 == 2) {
                            c8619h.m34847a("Unsupported matte type: Luma Inverted");
                        }
                        c8619h.m34865s(1);
                        break;
                    } else {
                        c8619h.m34847a("Unsupported matte type: " + iNextInt4);
                        break;
                    }
                case 10:
                    abstractC31649c.mo94022b();
                    while (abstractC31649c.hasNext()) {
                        arrayList.add(C29196x.m86899a(abstractC31649c, c8619h));
                    }
                    c8619h.m34865s(arrayList.size());
                    abstractC31649c.mo94024d();
                    break;
                case 11:
                    abstractC31649c.mo94022b();
                    while (abstractC31649c.hasNext()) {
                        InterfaceC21391c interfaceC21391cM86848a = C29173h.m86848a(abstractC31649c, c8619h);
                        if (interfaceC21391cM86848a != null) {
                            arrayList2.add(interfaceC21391cM86848a);
                        }
                    }
                    abstractC31649c.mo94024d();
                    break;
                case 12:
                    abstractC31649c.mo94023c();
                    while (abstractC31649c.hasNext()) {
                        int iMo94028l = abstractC31649c.mo94028l(f108342b);
                        if (iMo94028l == 0) {
                            c7789jM86832d = C29165d.m86832d(abstractC31649c, c8619h);
                        } else if (iMo94028l != 1) {
                            abstractC31649c.mo94029m();
                            abstractC31649c.skipValue();
                        } else {
                            abstractC31649c.mo94022b();
                            if (abstractC31649c.hasNext()) {
                                c7790kM86818a = C29161b.m86818a(abstractC31649c, c8619h);
                            }
                            while (abstractC31649c.hasNext()) {
                                abstractC31649c.skipValue();
                            }
                            abstractC31649c.mo94024d();
                        }
                    }
                    abstractC31649c.mo94025e();
                    break;
                case 13:
                    abstractC31649c.mo94022b();
                    ArrayList arrayList3 = new ArrayList();
                    while (abstractC31649c.hasNext()) {
                        abstractC31649c.mo94023c();
                        while (abstractC31649c.hasNext()) {
                            int iMo94028l2 = abstractC31649c.mo94028l(f108343c);
                            if (iMo94028l2 == 0) {
                                int iNextInt5 = abstractC31649c.nextInt();
                                if (iNextInt5 == 29) {
                                    c21389aM86842b = C29167e.m86842b(abstractC31649c, c8619h);
                                } else if (iNextInt5 == 25) {
                                    c29177jM86859b = new C29179k().m86859b(abstractC31649c, c8619h);
                                }
                            } else if (iMo94028l2 != 1) {
                                abstractC31649c.mo94029m();
                                abstractC31649c.skipValue();
                            } else {
                                arrayList3.add(abstractC31649c.nextString());
                            }
                        }
                        abstractC31649c.mo94025e();
                    }
                    abstractC31649c.mo94024d();
                    c8619h.m34847a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    break;
                case 14:
                    fNextDouble5 = (float) abstractC31649c.nextDouble();
                    break;
                case 15:
                    fNextDouble4 = (float) abstractC31649c.nextDouble();
                    break;
                case 16:
                    fNextDouble2 = (float) (abstractC31649c.nextDouble() * C33944h.m101008e());
                    break;
                case 17:
                    fNextDouble3 = (float) (abstractC31649c.nextDouble() * C33944h.m101008e());
                    break;
                case 18:
                    fNextDouble = (float) abstractC31649c.nextDouble();
                    break;
                case 19:
                    fM34852f = (float) abstractC31649c.nextDouble();
                    break;
                case 20:
                    c7781bM86834f = C29165d.m86834f(abstractC31649c, c8619h, false);
                    break;
                case 21:
                    strNextString3 = abstractC31649c.nextString();
                    break;
                case 22:
                    zNextBoolean = abstractC31649c.nextBoolean();
                    break;
                default:
                    abstractC31649c.mo94029m();
                    abstractC31649c.skipValue();
                    break;
            }
        }
        abstractC31649c.mo94025e();
        ArrayList arrayList4 = new ArrayList();
        if (fNextDouble > 0.0f) {
            f14 = fValueOf;
            arrayList4.add(new C36308a(c8619h, fValueOf, fValueOf, null, 0.0f, Float.valueOf(fNextDouble)));
        } else {
            f14 = fValueOf;
        }
        if (fM34852f <= 0.0f) {
            fM34852f = c8619h.m34852f();
        }
        arrayList4.add(new C36308a(c8619h, fValueOf2, fValueOf2, null, fNextDouble, Float.valueOf(fM34852f)));
        arrayList4.add(new C36308a(c8619h, f14, f14, null, fM34852f, Float.valueOf(Float.MAX_VALUE)));
        if (strNextString2.endsWith(".ai") || "ai".equals(strNextString3)) {
            c8619h.m34847a("Convert your Illustrator layers to shape layers.");
        }
        return new C24353e(arrayList2, c8619h, strNextString2, jNextInt, aVar, jNextInt2, strNextString, arrayList, c7791lM86827g, iNextInt, iNextInt2, color, fNextDouble5, fNextDouble4, fNextDouble2, fNextDouble3, c7789jM86832d, c7790kM86818a, arrayList4, bVar2, c7781bM86834f, zNextBoolean, c21389aM86842b, c29177jM86859b);
    }
}
