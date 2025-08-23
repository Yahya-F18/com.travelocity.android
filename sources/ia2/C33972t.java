package ia2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import dl2.C22362p0;
import dl2.C22370s;
import dl2.PriceDetailsData;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechPricePresentationDialogContent;
import p396l2.C42759h;
import p587rx.PriceLineHeading;
import p587rx.PricePresentation;
import p587rx.PricePresentationLineItem;
import p587rx.PricePresentationLineItemEntry;
import p587rx.PricePresentationLineItemMessage;
import p587rx.PricePresentationSection;
import p587rx.PricePresentationSubSection;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;

/* compiled from: PostPurchasePricePresentationDialogContent.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a5\u0010\f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lku/z4;", "dialogContent", "", "j", "(Lku/z4;Landroidx/compose/runtime/a;I)V", "Ldl2/r;", "section", "Lrx/de;", "totalPrice", "Ll2/h;", "contentStartPadding", "contentEndPadding", "g", "(Ldl2/r;Lrx/de;FFLandroidx/compose/runtime/a;II)V", "totalItem", "n", "(Lrx/de;Landroidx/compose/runtime/a;I)V", "", "title", AppsFlyerConstants.PRICE, "", "Ldl2/k2;", "subtext", "Lmd3/c;", "theme", "l", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lmd3/c;Landroidx/compose/runtime/a;II)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ia2.t */
/* loaded from: classes19.dex */
public final class C33972t {
    /* JADX WARN: Removed duplicated region for block: B:103:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a1  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101072g(final dl2.PriceDetailsData r22, final p587rx.PricePresentationSection r23, float r24, float r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 625
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ia2.C33972t.m101072g(dl2.r, rx.de, float, float, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m101073h(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m101074i(PriceDetailsData priceDetailsData, PricePresentationSection pricePresentationSection, float f14, float f15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101072g(priceDetailsData, pricePresentationSection, f14, f15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m101075j(@NotNull final InsurtechPricePresentationDialogContent dialogContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogContent, "dialogContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2062942651);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2062942651, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ui.dialogs.PostPurchasePricePresentationDialog (PostPurchasePricePresentationDialogContent.kt:40)");
            }
            PricePresentation pricePresentation = dialogContent.getPriceDetails().getPricePresentation();
            PriceDetailsData priceDetailsDataM65457t = C22370s.m65457t(pricePresentation, null, null, 3, null);
            PricePresentation.Section section = (PricePresentation.Section) CollectionsKt.m123306I0(pricePresentation.m208973c());
            PricePresentationSection pricePresentationSection = section != null ? section.getPricePresentationSection() : null;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InsurtechPricePresentationDialog");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            float f14 = 0;
            m101072g(priceDetailsDataM65457t, pricePresentationSection, C42759h.m134762p(f14), C42759h.m134762p(f14), interfaceC3048aMo12172C, PriceDetailsData.f77313i | 3456, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ia2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33972t.m101076k(dialogContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m101076k(InsurtechPricePresentationDialogContent insurtechPricePresentationDialogContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101075j(insurtechPricePresentationDialogContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0399  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0213  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m101077l(final java.lang.String r26, final java.lang.String r27, java.util.List<dl2.SubText> r28, md3.EnumC52075c r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 1005
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ia2.C33972t.m101077l(java.lang.String, java.lang.String, java.util.List, md3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m101078m(String str, String str2, List list, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m101077l(str, str2, list, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m101079n(final PricePresentationSection pricePresentationSection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String primary;
        InterfaceC3048a interfaceC3048a2;
        String primary2;
        PricePresentationSubSection pricePresentationSubSection;
        List<PricePresentationSubSection.Item> listM208355b;
        PricePresentationSubSection.Item item;
        PricePresentationLineItem pricePresentationLineItem;
        PricePresentationLineItem.EnrichedValue enrichedValue;
        PricePresentationLineItemEntry pricePresentationLineItemEntry;
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage;
        PricePresentationSubSection pricePresentationSubSection2;
        List<PricePresentationSubSection.Item> listM208355b2;
        PricePresentationSubSection.Item item2;
        PricePresentationLineItem pricePresentationLineItem2;
        PricePresentationLineItem.Name name;
        PricePresentationLineItemEntry pricePresentationLineItemEntry2;
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage2;
        PricePresentationLineItemMessage pricePresentationLineItemMessage2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(930876176);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(pricePresentationSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(930876176, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ui.dialogs.TotalPriceSection (PostPurchasePricePresentationDialogContent.kt:102)");
            }
            PricePresentationSection.SubSection subSection = (PricePresentationSection.SubSection) CollectionsKt.firstOrNull(pricePresentationSection.m208118b());
            PriceLineHeading priceLineHeading = null;
            PriceLineHeading priceLineHeading2 = (subSection == null || (pricePresentationSubSection2 = subSection.getPricePresentationSubSection()) == null || (listM208355b2 = pricePresentationSubSection2.m208355b()) == null || (item2 = (PricePresentationSubSection.Item) CollectionsKt.firstOrNull(listM208355b2)) == null || (pricePresentationLineItem2 = item2.getPricePresentationLineItem()) == null || (name = pricePresentationLineItem2.getName()) == null || (pricePresentationLineItemEntry2 = name.getPricePresentationLineItemEntry()) == null || (primaryMessage2 = pricePresentationLineItemEntry2.getPrimaryMessage()) == null || (pricePresentationLineItemMessage2 = primaryMessage2.getPricePresentationLineItemMessage()) == null) ? null : pricePresentationLineItemMessage2.getPriceLineHeading();
            PricePresentationSection.SubSection subSection2 = (PricePresentationSection.SubSection) CollectionsKt.firstOrNull(pricePresentationSection.m208118b());
            if (subSection2 != null && (pricePresentationSubSection = subSection2.getPricePresentationSubSection()) != null && (listM208355b = pricePresentationSubSection.m208355b()) != null && (item = (PricePresentationSubSection.Item) CollectionsKt.firstOrNull(listM208355b)) != null && (pricePresentationLineItem = item.getPricePresentationLineItem()) != null && (enrichedValue = pricePresentationLineItem.getEnrichedValue()) != null && (pricePresentationLineItemEntry = enrichedValue.getPricePresentationLineItemEntry()) != null && (primaryMessage = pricePresentationLineItemEntry.getPrimaryMessage()) != null && (pricePresentationLineItemMessage = primaryMessage.getPricePresentationLineItemMessage()) != null) {
                priceLineHeading = pricePresentationLineItemMessage.getPriceLineHeading();
            }
            String str = "";
            if (priceLineHeading2 == null || (primary = priceLineHeading2.getPrimary()) == null) {
                primary = "";
            }
            if (priceLineHeading != null && (primary2 = priceLineHeading.getPrimary()) != null) {
                str = primary2;
            }
            EnumC52075c enumC52075c = EnumC52075c.f208142m;
            EnumC52076d enumC52076d = EnumC52076d.f208150g;
            interfaceC3048aMo12172C.mo12271u(-496189051);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ia2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33972t.m101080o();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C22362p0.m65410y(primary, null, str, null, null, null, null, null, true, enumC52075c, enumC52076d, (Function0) objMo12199O, null, false, interfaceC3048a2, 920349744, 54, 12288);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ia2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33972t.m101081p(pricePresentationSection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m101080o() {
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m101081p(PricePresentationSection pricePresentationSection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m101079n(pricePresentationSection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
