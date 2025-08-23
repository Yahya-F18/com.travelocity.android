package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import h72.C31486c;
import java.util.Iterator;
import java.util.List;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C57115y0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l72.InterfaceC43220i;
import lt.HelpCenterTripCategoryFragment;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p724x1.C81400d;
import p724x1.SpanStyle;
import pc3.EnumC59867a;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: HelpCenterTripCategoryView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Llt/m2;", "helpCenterTripCategory", "Landroidx/compose/ui/Modifier;", "modifier", "Ll72/i;", "actionHandler", "Lkotlin/Function0;", "Ln0/i1;", "", "isVAEnabled", "", "b", "(Llt/m2;Landroidx/compose/ui/Modifier;Ll72/i;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.y0 */
/* loaded from: classes19.dex */
public final class C57115y0 {
    /* renamed from: b */
    public static final void m178022b(@NotNull final HelpCenterTripCategoryFragment helpCenterTripCategory, @NotNull final Modifier modifier, @NotNull final InterfaceC43220i actionHandler, @NotNull final Function0<? extends InterfaceC53449i1<Boolean>> isVAEnabled, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(helpCenterTripCategory, "helpCenterTripCategory");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        Intrinsics.checkNotNullParameter(isVAEnabled, "isVAEnabled");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2105701140);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(helpCenterTripCategory) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(isVAEnabled) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2105701140, i15, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripCategoryView (HelpCenterTripCategoryView.kt:47)");
            }
            interfaceC3048aMo12172C.mo12271u(-811916212);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18436j.m46020j(true, C3080h.m12843a(C2043r1.m7574i(C2043r1.m7557A(companion, C42759h.m134762p(c18518c.m48287W4(interfaceC3048aMo12172C, i16) - c18518c.m48215N4(interfaceC3048aMo12172C, i16))), C42759h.m134762p(c18518c.m48199L4(interfaceC3048aMo12172C, i16) + c18518c.m48143E4(interfaceC3048aMo12172C, i16))), C2329e.m8720d(c18518c.m48183J4(interfaceC3048aMo12172C, i16))), null, null, null, false, false, false, null, null, C76975c.m241308e(825959442, true, new a(helpCenterTripCategory, tracking, (InterfaceC53449i1) objMo12199O, modifier, actionHandler, isVAEnabled), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6, 6, 1020);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C57115y0.m178023c(helpCenterTripCategory, modifier, actionHandler, isVAEnabled, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m178023c(HelpCenterTripCategoryFragment helpCenterTripCategoryFragment, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m178022b(helpCenterTripCategoryFragment, modifier, interfaceC43220i, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* compiled from: HelpCenterTripCategoryView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o72.y0$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ HelpCenterTripCategoryFragment f226351d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f226352e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f226353f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f226354g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC43220i f226355h;

        /* renamed from: i */
        public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226356i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(HelpCenterTripCategoryFragment helpCenterTripCategoryFragment, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1, Modifier modifier, InterfaceC43220i interfaceC43220i, Function0<? extends InterfaceC53449i1<Boolean>> function0) {
            this.f226351d = helpCenterTripCategoryFragment;
            this.f226352e = interfaceC74590v;
            this.f226353f = interfaceC53449i1;
            this.f226354g = modifier;
            this.f226355h = interfaceC43220i;
            this.f226356i = function0;
        }

        /* renamed from: i */
        public static final Unit m178026i(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, HelpCenterTripCategoryFragment helpCenterTripCategoryFragment) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            String numberOfBooking = helpCenterTripCategoryFragment.getNumberOfBooking();
            C31486c.m93688b(interfaceC74590v, numberOfBooking != null ? StringsKt.toIntOrNull(numberOfBooking) : null, helpCenterTripCategoryFragment.getHeader());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m178028h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Image image;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(825959442, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripCategoryView.<anonymous> (HelpCenterTripCategoryView.kt:58)");
            }
            final HelpCenterTripCategoryFragment helpCenterTripCategoryFragment = this.f226351d;
            final InterfaceC74590v interfaceC74590v = this.f226352e;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f226353f;
            Modifier modifier = this.f226354g;
            InterfaceC43220i interfaceC43220i = this.f226355h;
            Function0<InterfaceC53449i1<Boolean>> function0 = this.f226356i;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(-1066637435);
            interfaceC3048a.mo12271u(-1066638946);
            HelpCenterTripCategoryFragment.Image image2 = helpCenterTripCategoryFragment.getImage();
            String strM120543g = (image2 == null || (image = image2.getImage()) == null) ? null : image.m120543g();
            helpCenterTripCategoryFragment.getTripId();
            AbstractC62206h local = (strM120543g == null || strM120543g.length() == 0) ? new AbstractC62206h.Local(C18376R.drawable.image__missing__fill, false, 2, null) : new AbstractC62206h.Remote(strM120543g, false, null, false, 14, null);
            String tripName = helpCenterTripCategoryFragment.getTripName();
            if (tripName == null) {
                tripName = "";
            }
            EnumC62199a enumC62199a = EnumC62199a.f247574k;
            EnumC62201c enumC62201c = EnumC62201c.f247589g;
            interfaceC3048a.mo12271u(1840680048);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(helpCenterTripCategoryFragment);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: o72.w0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C57115y0.a.m178026i(interfaceC53449i1, interfaceC74590v, helpCenterTripCategoryFragment);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18399a0.m45666b(local, null, tripName, null, enumC62199a, null, enumC62201c, 0, false, (Function0) objMo12199O, null, null, null, interfaceC3048a, 1597440, 0, 7594);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            interfaceC3048a2.mo12271u(-1066613079);
            if (interfaceC53449i1.getValue().booleanValue() && helpCenterTripCategoryFragment.getTripId() != null) {
                String tripId = helpCenterTripCategoryFragment.getTripId();
                String tripName2 = helpCenterTripCategoryFragment.getTripName();
                Intrinsics.m123812g(tripName2);
                String timePeriod = helpCenterTripCategoryFragment.getTimePeriod();
                Intrinsics.m123812g(timePeriod);
                interfaceC3048a2.mo12271u(1840698048);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: o72.x0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C57115y0.a.m178027k(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C57113x1.m178000b(null, tripId, null, null, null, false, null, null, null, modifier, interfaceC43220i, function0, (Function0) objMo12199O2, tripName2, timePeriod, interfaceC3048a, 0, 384, 509);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048a2.mo12262r();
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12801d());
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierMo7508d, c18518c.m48183J4(interfaceC3048a2, i15), c18518c.m48295X4(interfaceC3048a2, i15), c18518c.m48516z4(interfaceC3048a2, i15), c18518c.m48516z4(interfaceC3048a2, i15));
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a2, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7351n);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7435p(c18518c.m48380i4(interfaceC3048a2, i15), companion2.m12804g()), companion2.m12806i(), interfaceC3048a2, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a2, companion);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a3);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            List<HelpCenterTripCategoryFragment.BookingIcon> listM142756b = helpCenterTripCategoryFragment.m142756b();
            interfaceC3048a2.mo12271u(1472984936);
            if (listM142756b != null) {
                Iterator<T> it4 = listM142756b.iterator();
                while (it4.hasNext()) {
                    int iM177912a = C57063h.m177912a(((HelpCenterTripCategoryFragment.BookingIcon) it4.next()).getId());
                    EnumC59867a enumC59867a = EnumC59867a.f237975f;
                    Modifier.Companion companion4 = Modifier.INSTANCE;
                    C18518c c18518c2 = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    C18470y.m46500a(iM177912a, enumC59867a, C1998d1.m7348k(C1882e.m6777c(C2043r1.m7574i(C2043r1.m7557A(companion4, c18518c2.m48247R4(interfaceC3048a2, i16)), c18518c2.m48247R4(interfaceC3048a2, i16)), C18516a.f60310a.m47433am(interfaceC3048a2, C18516a.f60311b), C2329e.m8720d(C42759h.m134762p(c18518c2.m48247R4(interfaceC3048a2, i16) * 10))), c18518c2.m48516z4(interfaceC3048a2, i16)), null, null, interfaceC3048a, 48, 24);
                    interfaceC3048a2 = interfaceC3048a;
                    C2049t1.m7612a(C2043r1.m7557A(companion4, c18518c2.m48517z5(interfaceC3048a2, i16)), interfaceC3048a2, 0);
                }
                Unit unit2 = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            interfaceC3048a2.mo12271u(1840761096);
            C81400d.a aVar = new C81400d.a(0, 1, null);
            C18516a c18516a = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            int iM257456o = aVar.m257456o(new SpanStyle(c18516a.m47433am(interfaceC3048a2, i17), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
            try {
                aVar.append(helpCenterTripCategoryFragment.getTripName());
                aVar.m257453l(iM257456o);
                C81400d c81400dM257458q = aVar.m257458q();
                interfaceC3048a2.mo12262r();
                C18465v0.m46469b(c81400dM257458q, new AbstractC52073a.f(EnumC52076d.f208150g, null, 0, null, 14, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.f.f208130f << 3, 60);
                interfaceC3048a2.mo12271u(1840779818);
                aVar = new C81400d.a(0, 1, null);
                iM257456o = aVar.m257456o(new SpanStyle(c18516a.m47433am(interfaceC3048a2, i17), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
                try {
                    aVar.append(helpCenterTripCategoryFragment.getTimePeriod());
                    aVar.m257453l(iM257456o);
                    C81400d c81400dM257458q2 = aVar.m257458q();
                    interfaceC3048a2.mo12262r();
                    C18465v0.m46469b(c81400dM257458q2, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 60);
                    interfaceC3048a.mo12244l();
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                } finally {
                }
            } finally {
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m178028h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final InterfaceC53449i1 m178027k(InterfaceC53449i1 interfaceC53449i1) {
            return interfaceC53449i1;
        }
    }
}
