package lo1;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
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
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p513pi.ImageFragment;
import p513pi.PaymentBackgroundBadgeFragment;
import p513pi.PaymentHeaderContainerFragment;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import to1.C73804f;

/* compiled from: PaymentHeaderContainer.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lpi/e3;", "headerContainer", "Lkotlin/Function0;", "", "shouldHidePaymentFields", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lpi/e3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lo1.e0 */
/* loaded from: classes18.dex */
public final class C44451e0 {
    /* renamed from: c */
    public static final void m139903c(@NotNull final PaymentHeaderContainerFragment headerContainer, @NotNull final Function0<Boolean> shouldHidePaymentFields, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        PaymentBackgroundBadgeFragment paymentBackgroundBadgeFragment;
        PaymentBackgroundBadgeFragment.SmallViewPortImage smallViewPortImage;
        ImageFragment imageFragment;
        String url;
        Intrinsics.checkNotNullParameter(headerContainer, "headerContainer");
        Intrinsics.checkNotNullParameter(shouldHidePaymentFields, "shouldHidePaymentFields");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1472370672);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(headerContainer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(shouldHidePaymentFields) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1472370672, i15, -1, "com.eg.shareduicomponents.checkout.payment.presentation.ui.common.component.PaymentHeaderContainer (PaymentHeaderContainer.kt:40)");
            }
            String str = C2654u.m10476a(interfaceC3048aMo12172C, 0) ? "Dark-2x.png" : "Light-2x.png";
            interfaceC3048aMo12172C.mo12271u(2055849150);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                PaymentHeaderContainerFragment.PaymentBackgroundBadge paymentBackgroundBadge = headerContainer.getPaymentBackgroundBadge();
                objMo12199O = (paymentBackgroundBadge == null || (paymentBackgroundBadgeFragment = paymentBackgroundBadge.getPaymentBackgroundBadgeFragment()) == null || (smallViewPortImage = paymentBackgroundBadgeFragment.getSmallViewPortImage()) == null || (imageFragment = smallViewPortImage.getImageFragment()) == null || (url = imageFragment.getUrl()) == null) ? null : C73804f.m232824n(url, str);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            String str2 = (String) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion2, 0.0f, 1, null);
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion3.m12809l();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7424e(), cVarM12809l, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, c2038p1.mo7513c(companion2, companion3.m12809l()), 1.0f, false, 2, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48517z5(interfaceC3048aMo12172C, i16)), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            PaymentHeaderContainerFragment.PaymentTitle paymentTitle = headerContainer.getPaymentTitle();
            interfaceC3048aMo12172C.mo12271u(483798804);
            if (paymentTitle != null) {
                C44469n0.m139945b(headerContainer.getPaymentTitle().getPaymentTitle(), false, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(483802723);
            if (headerContainer.getPaymentConfidenceNotes() != null && !shouldHidePaymentFields.invoke().booleanValue()) {
                C44454g.m139907b(headerContainer.getPaymentConfidenceNotes().getPaymentConfidenceNotes(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12271u(-1151471608);
            if (shouldHidePaymentFields.invoke().booleanValue() || str2 == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier modifierMo7513c = c2038p1.mo7513c(C1998d1.m7352o(C3519q2.m15206a(companion2, "PaymentHeaderImage"), c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), companion3.m12809l());
                interfaceC3048aMo12172C.mo12271u(483828196);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: lo1.c0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C44451e0.m139904d((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(new AbstractC62206h.Remote(str2, false, null, false, 14, null), C77028m.m241498f(modifierMo7513c, false, (Function1) objMo12199O2, 1, null), null, new AbstractC62205g.SizeValue(C42759h.m134762p(c18518c.m48477u5(interfaceC3048aMo12172C, i16) + c18518c.m48469t5(interfaceC3048aMo12172C, i16)), c18518c.m48477u5(interfaceC3048aMo12172C, i16), null), null, null, EnumC62201c.f247589g, 0, false, null, null, null, null, interfaceC3048a2, 1572864, 0, 8116);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lo1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C44451e0.m139905e(headerContainer, shouldHidePaymentFields, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m139904d(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m139905e(PaymentHeaderContainerFragment paymentHeaderContainerFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m139903c(paymentHeaderContainerFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
