package com.expedia.hotels.searchresults;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.socialshare.GrowthComposeKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationState;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18522g;
import dc2.C21613g;
import dc2.LodgingToolbarData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53513x2;
import kotlin.C76878a;
import kotlin.C76882b;
import kotlin.C76926m;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21067m;
import p275h1.AbstractC31158c;
import p396l2.C42765n;
import p658v0.C76975c;
import pc3.EnumC59867a;

/* compiled from: HotelResultsPresenter.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelResultsPresenter$SharedUILodgingToolbar$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ HotelResultsPresenter this$0;

    public HotelResultsPresenter$SharedUILodgingToolbar$1(HotelResultsPresenter hotelResultsPresenter) {
        this.this$0 = hotelResultsPresenter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TripsIconAnimationState invoke$lambda$11$lambda$1(InterfaceC53449i1<TripsIconAnimationState> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$10$lambda$9(C76878a c76878a, InterfaceC53449i1 interfaceC53449i1, C76878a c76878a2, C76878a c76878a3, InterfaceC3247z0 graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.mo13162c(((Number) c76878a.m240822n()).floatValue());
        float f14 = 2;
        graphicsLayer.mo13176m(C42765n.m134810j(((C42765n) interfaceC53449i1.getValue()).getPackedValue()) - (C21067m.m61968i(graphicsLayer.getSize()) / f14));
        graphicsLayer.mo13165e((C42765n.m134811k(((C42765n) interfaceC53449i1.getValue()).getPackedValue()) + ((Number) c76878a2.m240822n()).floatValue()) - (C21067m.m61966g(graphicsLayer.getSize()) / f14));
        graphicsLayer.mo13171j(((Number) c76878a3.m240822n()).floatValue());
        graphicsLayer.mo13174l(((Number) c76878a3.m240822n()).floatValue());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$11$lambda$8$lambda$7(HotelResultsPresenter hotelResultsPresenter) {
        hotelResultsPresenter.onBackButtonClicked$hotels_release();
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(128639798, i14, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUILodgingToolbar.<anonymous> (HotelResultsPresenter.kt:1801)");
        }
        final HotelResultsPresenter hotelResultsPresenter = this.this$0;
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2024l c2024l = C2024l.f10204a;
        interfaceC3048a.mo12271u(438588968);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion3.m12453a()) {
            objMo12199O = C53513x2.m167685f(TripsIconAnimationState.COMPLETED, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(438593942);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion3.m12453a()) {
            objMo12199O2 = C76882b.m240842b(TripsIconAnimationConstants.HeartAnimation.INSTANCE.getInitialState().getFavoriteIconTranslation(), 0.0f, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        final C76878a c76878a = (C76878a) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(438599152);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (objMo12199O3 == companion3.m12453a()) {
            objMo12199O3 = C76882b.m240842b(TripsIconAnimationConstants.HeartAnimation.INSTANCE.getInitialState().getFavoriteIconScale(), 0.0f, 2, null);
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        final C76878a c76878a2 = (C76878a) objMo12199O3;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(438604176);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (objMo12199O4 == companion3.m12453a()) {
            objMo12199O4 = C76882b.m240842b(TripsIconAnimationConstants.HeartAnimation.INSTANCE.getInitialState().getFavoriteIconAlpha(), 0.0f, 2, null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        final C76878a c76878a3 = (C76878a) objMo12199O4;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(438608753);
        Object objMo12199O5 = interfaceC3048a.mo12199O();
        if (objMo12199O5 == companion3.m12453a()) {
            objMo12199O5 = C53513x2.m167685f(C42765n.m134802b(C42765n.INSTANCE.m134818a()), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O5);
        }
        final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O5;
        interfaceC3048a.mo12262r();
        InterfaceC53449i1<LodgingToolbarData> toolbarState = hotelResultsPresenter.getViewModel().getToolbarState();
        interfaceC3048a.mo12271u(438613951);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(hotelResultsPresenter);
        Object objMo12199O6 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O6 == companion3.m12453a()) {
            objMo12199O6 = new Function0() { // from class: com.expedia.hotels.searchresults.h1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return HotelResultsPresenter$SharedUILodgingToolbar$1.invoke$lambda$11$lambda$8$lambda$7(hotelResultsPresenter);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O6);
        }
        interfaceC3048a.mo12262r();
        C21613g.m63509f(toolbarState, (Function0) objMo12199O6, C76975c.m241308e(-1564702862, true, new Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.HotelResultsPresenter$SharedUILodgingToolbar$1$1$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a2, Integer num) throws Resources.NotFoundException {
                invoke(interfaceC2035o1, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2035o1 LodgingToolbar, InterfaceC3048a interfaceC3048a2, int i15) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(LodgingToolbar, "$this$LodgingToolbar");
                if ((i15 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1564702862, i15, -1, "com.expedia.hotels.searchresults.HotelResultsPresenter.SharedUILodgingToolbar.<anonymous>.<anonymous>.<anonymous> (HotelResultsPresenter.kt:1819)");
                }
                if (!hotelResultsPresenter.getBaseViewModel().getFromPreBundlePackages() && hotelResultsPresenter.getViewModel().getResultsBehaviorHelper().shouldShowFavouritesMenuItem()) {
                    interfaceC3048a2.mo12271u(-736270695);
                    Object objMo12199O7 = interfaceC3048a2.mo12199O();
                    InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O7 == companion4.m12453a()) {
                        objMo12199O7 = C76882b.m240842b(TripsIconAnimationConstants.RingAnimation.INSTANCE.getInitialState().getIconRotation(), 0.0f, 2, null);
                        interfaceC3048a2.mo12187I(objMo12199O7);
                    }
                    C76878a c76878a4 = (C76878a) objMo12199O7;
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2.mo12271u(-736265194);
                    Object objMo12199O8 = interfaceC3048a2.mo12199O();
                    if (objMo12199O8 == companion4.m12453a()) {
                        objMo12199O8 = C76882b.m240842b(TripsIconAnimationConstants.RingAnimation.INSTANCE.getInitialState().getIconScale(), 0.0f, 2, null);
                        interfaceC3048a2.mo12187I(objMo12199O8);
                    }
                    C76878a c76878a5 = (C76878a) objMo12199O8;
                    interfaceC3048a2.mo12262r();
                    Unit unit = Unit.f159932a;
                    interfaceC3048a2.mo12271u(-736259767);
                    boolean zMo12203Q2 = interfaceC3048a2.mo12203Q(hotelResultsPresenter);
                    HotelResultsPresenter hotelResultsPresenter2 = hotelResultsPresenter;
                    InterfaceC53449i1<TripsIconAnimationState> interfaceC53449i13 = interfaceC53449i1;
                    Object objMo12199O9 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q2 || objMo12199O9 == companion4.m12453a()) {
                        objMo12199O9 = new HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$1$1(hotelResultsPresenter2, interfaceC53449i13, null);
                        interfaceC3048a2.mo12187I(objMo12199O9);
                    }
                    interfaceC3048a2.mo12262r();
                    C90423g0.m167427g(unit, (Function2) objMo12199O9, interfaceC3048a2, 6);
                    TripsIconAnimationState tripsIconAnimationStateInvoke$lambda$11$lambda$1 = HotelResultsPresenter$SharedUILodgingToolbar$1.invoke$lambda$11$lambda$1(interfaceC53449i1);
                    interfaceC3048a2.mo12271u(-736242234);
                    boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(c76878a4) | interfaceC3048a2.mo12203Q(c76878a5) | interfaceC3048a2.mo12203Q(hotelResultsPresenter) | interfaceC3048a2.mo12203Q(c76878a) | interfaceC3048a2.mo12203Q(c76878a2) | interfaceC3048a2.mo12203Q(c76878a3);
                    C76878a<Float, C76926m> c76878a6 = c76878a;
                    C76878a<Float, C76926m> c76878a7 = c76878a2;
                    C76878a<Float, C76926m> c76878a8 = c76878a3;
                    InterfaceC53449i1<TripsIconAnimationState> interfaceC53449i14 = interfaceC53449i1;
                    HotelResultsPresenter hotelResultsPresenter3 = hotelResultsPresenter;
                    Object objMo12199O10 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q3 || objMo12199O10 == companion4.m12453a()) {
                        Object hotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1 = new HotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1(c76878a4, c76878a5, c76878a6, c76878a7, c76878a8, interfaceC53449i14, hotelResultsPresenter3, null);
                        interfaceC3048a2.mo12187I(hotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1);
                        objMo12199O10 = hotelResultsPresenter$SharedUILodgingToolbar$1$1$2$2$1;
                    }
                    interfaceC3048a2.mo12262r();
                    C90423g0.m167427g(tripsIconAnimationStateInvoke$lambda$11$lambda$1, (Function2) objMo12199O10, interfaceC3048a2, 0);
                    GrowthComposeKt.GrowthShareButton(hotelResultsPresenter.getViewModel().getGrowthViewModel(), interfaceC3048a2, 0);
                    HotelResultsPresenter hotelResultsPresenter4 = hotelResultsPresenter;
                    TripsIconAnimationState tripsIconAnimationStateInvoke$lambda$11$lambda$12 = HotelResultsPresenter$SharedUILodgingToolbar$1.invoke$lambda$11$lambda$1(interfaceC53449i1);
                    InterfaceC53449i1<C42765n> interfaceC53449i15 = interfaceC53449i12;
                    int i16 = C76878a.f312035o;
                    hotelResultsPresenter4.TripButton(tripsIconAnimationStateInvoke$lambda$11$lambda$12, interfaceC53449i15, c76878a4, c76878a5, interfaceC3048a2, (i16 << 9) | (i16 << 6) | 48);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 384, 0);
        interfaceC3048a.mo12271u(438710820);
        if (invoke$lambda$11$lambda$1(interfaceC53449i1) == TripsIconAnimationState.HEART_VARIANT_INITIATED) {
            AbstractC31158c abstractC31158cM48577y = C18522g.f60324a.m48577y(interfaceC3048a, C18522g.f60325b);
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "favoriteAnimationIcon");
            interfaceC3048a.mo12271u(438722084);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c76878a3) | interfaceC3048a.mo12203Q(c76878a) | interfaceC3048a.mo12203Q(c76878a2);
            Object objMo12199O7 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O7 == companion3.m12453a()) {
                objMo12199O7 = new Function1() { // from class: com.expedia.hotels.searchresults.i1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return HotelResultsPresenter$SharedUILodgingToolbar$1.invoke$lambda$11$lambda$10$lambda$9(c76878a3, interfaceC53449i12, c76878a, c76878a2, (InterfaceC3247z0) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O7);
            }
            interfaceC3048a.mo12262r();
            C18470y.m46502c(abstractC31158cM48577y, enumC59867a, C18516a.f60310a.m47313W6(interfaceC3048a, C18516a.f60311b), C3244y0.m13758a(modifierM15206a, (Function1) objMo12199O7), null, interfaceC3048a, 48, 16);
        }
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
