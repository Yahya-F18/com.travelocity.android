package com.expedia.cars.components;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.bookings.androidcommon.extensions.GenericExtensionKt;
import com.expedia.bookings.androidcommon.mojo.adapters.badge.MJBadgeViewKt;
import com.expedia.cars.C13193R;
import com.expedia.cars.utils.Navigation;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import tl.CarOfferCard;
import tl.CarsRichText;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;

/* compiled from: SupplierRecommendation.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0015\u0010\f\u001a\u00020\u000b*\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Ltl/c3$k;", Navigation.NAV_CUSTOMER_RECOMMENDATION, "", "SupplierRecommendation", "(Landroidx/compose/ui/Modifier;Lke/c2;Ltl/c3$k;Landroidx/compose/runtime/a;II)V", "RealTimeReviewComponent", "(Landroidx/compose/ui/Modifier;Ltl/c3$k;Landroidx/compose/runtime/a;I)V", "", "hasValidRichRatingTheme", "(Ltl/c3$k;)Z", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class SupplierRecommendationKt {
    public static final void RealTimeReviewComponent(@NotNull final Modifier modifier, final CarOfferCard.Review review, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        CarsRichText carsRichText;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1010533466);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(review) : interfaceC3048aMo12172C.mo12203Q(review) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1010533466, i15, -1, "com.expedia.cars.components.RealTimeReviewComponent (SupplierRecommendation.kt:74)");
            }
            if (review == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                String rating = review.getRating();
                String str = !StringsKt.m130339n0(rating) ? rating : null;
                interfaceC3048aMo12172C.mo12271u(1506699295);
                if (str != null) {
                    final String strM223058c = C71330i.m223058c(C13193R.string.car_accessibility_cont_desc_rtr_rating_TEMPLATE, new Object[]{str}, interfaceC3048aMo12172C, 0);
                    Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
                    interfaceC3048aMo12172C.mo12271u(1759570584);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223058c);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.cars.components.ye
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SupplierRecommendationKt.RealTimeReviewComponent$lambda$20$lambda$8$lambda$7$lambda$6(strM223058c, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM241495c = C77028m.m241495c(modifierM7350m, (Function1) objMo12199O);
                    CarOfferCard.RichRatingText richRatingText = review.getRichRatingText();
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    C7810a.m32195a(new AbstractC77610d.Standard(MJBadgeViewKt.getEGDSStandardBadgeTheme((richRatingText == null || (carsRichText = richRatingText.getCarsRichText()) == null) ? null : carsRichText.getTheme()), EnumC77608b.f316457k), modifierM241495c, str, null, null, interfaceC3048a2, AbstractC77610d.Standard.f316509e, 24);
                } else {
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                }
                interfaceC3048a2.mo12262r();
                InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
                C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048a2.mo12271u(244804);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion2.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.ze
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return SupplierRecommendationKt.RealTimeReviewComponent$lambda$20$lambda$10$lambda$9((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, bVarM12808k, interfaceC3048a2, 54);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM241498f);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                String superlative = review.getSuperlative();
                if (StringsKt.m130339n0(superlative)) {
                    superlative = null;
                }
                interfaceC3048a2.mo12271u(1759592847);
                if (superlative != null) {
                    AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208149f, null, 0, null, 14, null);
                    interfaceC3048a2.mo12271u(134021898);
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    if (objMo12199O3 == companion2.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: com.expedia.cars.components.af
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SupplierRecommendationKt.m42563xcaa30e3((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a2.mo12262r();
                    InterfaceC3048a interfaceC3048a3 = interfaceC3048a2;
                    C18465v0.m46468a(superlative, cVar, C77028m.m241498f(modifier, false, (Function1) objMo12199O3, 1, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048a2 = interfaceC3048a3;
                }
                interfaceC3048a2.mo12262r();
                CarOfferCard.RichRatingText richRatingText2 = review.getRichRatingText();
                if (richRatingText2 == null || StringsKt.m130339n0(richRatingText2.getCarsRichText().getValue())) {
                    richRatingText2 = null;
                }
                interfaceC3048a2.mo12271u(1759606923);
                if (richRatingText2 != null) {
                    String value = richRatingText2.getCarsRichText().getValue();
                    AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                    interfaceC3048a2.mo12271u(134036594);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    if (objMo12199O4 == companion2.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: com.expedia.cars.components.bf
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return SupplierRecommendationKt.m42564x92a0d1ef((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a2.mo12262r();
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048a2;
                    C18465v0.m46468a(value, bVar, C77028m.m241498f(modifier, false, (Function1) objMo12199O4, 1, null), 0, 0, null, interfaceC3048a4, AbstractC52073a.b.f208126f << 3, 56);
                    interfaceC3048a2 = interfaceC3048a4;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.cf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SupplierRecommendationKt.RealTimeReviewComponent$lambda$21(modifier, review, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealTimeReviewComponent$lambda$20$lambda$10$lambda$9(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: RealTimeReviewComponent$lambda$20$lambda$19$lambda$14$lambda$13$lambda$12 */
    public static final Unit m42563xcaa30e3(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: RealTimeReviewComponent$lambda$20$lambda$19$lambda$18$lambda$17$lambda$16 */
    public static final Unit m42564x92a0d1ef(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealTimeReviewComponent$lambda$20$lambda$8$lambda$7$lambda$6(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RealTimeReviewComponent$lambda$21(Modifier modifier, CarOfferCard.Review review, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        RealTimeReviewComponent(modifier, review, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void SupplierRecommendation(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r25, ke.Image r26, final tl.CarOfferCard.Review r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 503
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.cars.components.SupplierRecommendationKt.SupplierRecommendation(androidx.compose.ui.Modifier, ke.c2, tl.c3$k, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SupplierRecommendation$lambda$4(Modifier modifier, Image image, CarOfferCard.Review review, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        SupplierRecommendation(modifier, image, review, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final boolean hasValidRichRatingTheme(CarOfferCard.Review review) {
        CarOfferCard.RichRatingText richRatingText;
        CarsRichText carsRichText;
        return GenericExtensionKt.isNotNull((review == null || (richRatingText = review.getRichRatingText()) == null || (carsRichText = richRatingText.getCarsRichText()) == null) ? null : carsRichText.getTheme());
    }
}
