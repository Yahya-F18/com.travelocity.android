package com.expedia.flights.flightsInfoSite.presentation;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import c32.EnumC7466a;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.detailsAndFares.view.DetailsAndFaresWrapperKt;
import com.expedia.flights.flightsInfoSite.data.FlightsInfoSiteDialogMapperKt;
import com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt;
import com.expedia.flights.rateDetails.detailsAndFares.DetailsAndFaresRateDetailsVM;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.viewModel.FlightViewModelFactory;
import com.expediagroup.egds.tokens.C18518c;
import e52.C24064h;
import e52.InterfaceC24057e1;
import fm0.EnumC27545c;
import fm0.Event;
import fm0.Experience;
import fm0.ProductUnavailablePresented;
import gm0.EnumC30342c;
import gm0.ProductUnavailableSelected;
import h42.ErrorButtonData;
import h42.FlightsInfoSiteErrorModel;
import h52.FareCardPaddingConfig;
import i42.C33647g;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C33721b0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m92.C46434d0;
import mp.EGAnalyticsTrackingFragment;
import mp.FlightsClickStreamAnalyticsFragment;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p185dq.FlightClickActionFragment;
import p415lq.EGDSDialogFragment;
import p415lq.FlightsDialogFragment;
import p415lq.FlightsExperienceActionButton;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p760y0.SnapshotStateMap;
import p92.C59779a;
import q42.FlightInfoSitePriceSummaryInputParams;
import r52.C63696m;
import r52.FlightsDialogData;
import rz2.C66903q;
import s72.C68042r;
import t42.C71625f;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.EnumC76865f;
import wz2.EnumC81214a;
import x42.AbstractC81561a;

/* compiled from: FlightsStepperInfoScreen.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001ag\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a;\u0010\u001d\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a7\u0010 \u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\nH\u0007¢\u0006\u0004\b \u0010!¨\u0006&²\u0006\f\u0010\"\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\u001a\u0010%\u001a\u0010\u0012\u0004\u0012\u00020\u001b\u0012\u0006\u0012\u0004\u0018\u00010$0#8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Li7/b0;", "navHostController", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;", "flightsInfoSiteViewModel", "Le52/h;", "flightsActionHandler", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "dialogStateProvider", "Lcom/expedia/flights/rateDetails/detailsAndFares/DetailsAndFaresRateDetailsVM;", "flightsDetailsAndFaresRateDetailsVM", "Le52/e1;", "flightsLinkLauncher", "Lp92/a;", "insurtechQueryDialogViewModel", "Lkotlin/Function0;", "", "backPressHandler", "Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;", "flightViewModelFactory", "FlightsInfoSiteContent", "(Landroidx/compose/ui/Modifier;Li7/b0;Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Le52/h;Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;Lcom/expedia/flights/rateDetails/detailsAndFares/DetailsAndFaresRateDetailsVM;Le52/e1;Lp92/a;Lkotlin/jvm/functions/Function2;Lcom/expedia/flights/shared/viewModel/FlightViewModelFactory;Landroidx/compose/runtime/a;II)V", "FlightsInfoSiteDialog", "(Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;Landroidx/compose/runtime/a;I)V", "Ly0/x;", "", "", "dialogState", "FlightsInfoSitePriceSummary", "(Landroidx/compose/ui/Modifier;Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Le52/h;Ly0/x;Landroidx/compose/runtime/a;I)V", "detailsAndFaresViewModel", "FlightsInfoSiteSupportViews", "(Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;Le52/e1;Lp92/a;Lcom/expedia/flights/rateDetails/detailsAndFares/DetailsAndFaresRateDetailsVM;Landroidx/compose/runtime/a;I)V", "shouldShowPriceSummary", "Lkotlin/Pair;", "Lh42/c;", "showErrorMessage", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsStepperInfoScreenKt {
    public static final void FlightsInfoSiteContent(Modifier modifier, @NotNull final C33721b0 navHostController, @NotNull final FlightsInfoSiteViewModel flightsInfoSiteViewModel, @NotNull final C24064h flightsActionHandler, @NotNull FlightsDialogStateProvider dialogStateProvider, @NotNull final DetailsAndFaresRateDetailsVM flightsDetailsAndFaresRateDetailsVM, @NotNull final InterfaceC24057e1 flightsLinkLauncher, @NotNull final C59779a insurtechQueryDialogViewModel, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> backPressHandler, @NotNull final FlightViewModelFactory flightViewModelFactory, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        int i17;
        int i18;
        final FlightsDialogStateProvider flightsDialogStateProvider;
        final Modifier modifier3;
        FlightsClickStreamAnalyticsFragment.Event event;
        EGAnalyticsTrackingFragment eGAnalyticsTrackingFragment;
        FlightsClickStreamAnalyticsFragment.Event event2;
        EGAnalyticsTrackingFragment eGAnalyticsTrackingFragment2;
        FlightsClickStreamAnalyticsFragment.Event event3;
        EGAnalyticsTrackingFragment eGAnalyticsTrackingFragment3;
        final FlightsInfoSiteViewModel flightsInfoSiteViewModel2 = flightsInfoSiteViewModel;
        Intrinsics.checkNotNullParameter(navHostController, "navHostController");
        Intrinsics.checkNotNullParameter(flightsInfoSiteViewModel2, "flightsInfoSiteViewModel");
        Intrinsics.checkNotNullParameter(flightsActionHandler, "flightsActionHandler");
        Intrinsics.checkNotNullParameter(dialogStateProvider, "dialogStateProvider");
        Intrinsics.checkNotNullParameter(flightsDetailsAndFaresRateDetailsVM, "flightsDetailsAndFaresRateDetailsVM");
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        Intrinsics.checkNotNullParameter(insurtechQueryDialogViewModel, "insurtechQueryDialogViewModel");
        Intrinsics.checkNotNullParameter(backPressHandler, "backPressHandler");
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "flightViewModelFactory");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1044159009);
        int i19 = i15 & 1;
        if (i19 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navHostController) ? 32 : 16;
        }
        int i24 = i16;
        if ((i15 & 4) != 0) {
            i24 |= 384;
        } else if ((i14 & 384) == 0) {
            i24 |= interfaceC3048aMo12172C.mo12268t(flightsInfoSiteViewModel2) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i24 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i24 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(flightsActionHandler) : interfaceC3048aMo12172C.mo12203Q(flightsActionHandler) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i24 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i24 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(dialogStateProvider) : interfaceC3048aMo12172C.mo12203Q(dialogStateProvider) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i24 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i24 |= interfaceC3048aMo12172C.mo12203Q(flightsDetailsAndFaresRateDetailsVM) ? 131072 : 65536;
        }
        if ((i15 & 64) != 0) {
            i24 |= 1572864;
        } else if ((i14 & 1572864) == 0) {
            i24 |= interfaceC3048aMo12172C.mo12203Q(flightsLinkLauncher) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((i15 & 128) != 0) {
            i24 |= 12582912;
        } else if ((i14 & 12582912) == 0) {
            i24 |= (16777216 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(insurtechQueryDialogViewModel) : interfaceC3048aMo12172C.mo12203Q(insurtechQueryDialogViewModel) ? 8388608 : 4194304;
        }
        if ((i15 & 256) != 0) {
            i24 |= 100663296;
        } else if ((i14 & 100663296) == 0) {
            i24 |= interfaceC3048aMo12172C.mo12203Q(backPressHandler) ? 67108864 : 33554432;
        }
        if ((i15 & 512) != 0) {
            i24 |= 805306368;
        } else if ((i14 & 805306368) == 0) {
            i24 |= interfaceC3048aMo12172C.mo12203Q(flightViewModelFactory) ? 536870912 : 268435456;
        }
        if ((306783379 & i24) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            flightsDialogStateProvider = dialogStateProvider;
            modifier3 = modifier2;
        } else {
            if (i19 != 0) {
                modifier2 = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1044159009, i24, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteContent (FlightsStepperInfoScreen.kt:61)");
            }
            interfaceC3048aMo12172C.mo12271u(994426809);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = dialogStateProvider.getDialogState();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(flightsInfoSiteViewModel2.getShouldShowPriceSummary(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(flightsInfoSiteViewModel2.getShowErrorScreenFlow(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            final C2024l c2024l = C2024l.f10204a;
            Modifier.Companion companion4 = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion4, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Modifier modifierM15206a = C3519q2.m15206a(InterfaceC2039q.m7546b(C2044s.f10280a, C2043r1.m7573h(companion4, 0.0f, 1, null), 1.0f, false, 2, null), "FlightsInfoSiteNavHost");
            int i25 = i24 >> 3;
            int i26 = C24064h.f84918e;
            int i27 = i24 >> 6;
            int i28 = i24 & 896;
            int i29 = i24;
            int i34 = i29 >> 12;
            FlightsInfoSiteNavigationKt.FlightsInfoSiteNavHost(navHostController, flightsActionHandler, flightsInfoSiteViewModel, modifierM15206a, backPressHandler, flightViewModelFactory, interfaceC3048aMo12172C, (i25 & 14) | (i26 << 3) | (i27 & 112) | i28 | (i34 & 57344) | (i34 & 458752));
            interfaceC3048aMo12172C.mo12271u(528085759);
            if (FlightsInfoSiteContent$lambda$1(interfaceC53426d3M167615b)) {
                C2049t1.m7612a(C2043r1.m7574i(companion4, C18518c.f60317a.m48199L4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierMo7508d = c2024l.mo7508d(C2043r1.m7573h(companion4, 0.0f, 1, null), companion2.m12799b());
            AbstractC1844w abstractC1844wM6616a = AbstractC1844w.INSTANCE.m6616a();
            AbstractC1840u abstractC1840uM6522o = C1836s.m6522o(C76914j.m240974n(200, 0, null, 6, null), 0.0f, 2, null);
            boolean zFlightsInfoSiteContent$lambda$1 = FlightsInfoSiteContent$lambda$1(interfaceC53426d3M167615b);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1734097023, true, new Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsStepperInfoScreenKt$FlightsInfoSiteContent$1$2
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC1813g, interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a2, int i35) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1734097023, i35, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteContent.<anonymous>.<anonymous> (FlightsStepperInfoScreen.kt:92)");
                    }
                    FlightsStepperInfoScreenKt.FlightsInfoSitePriceSummary(c2024l.mo7508d(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12799b()), flightsInfoSiteViewModel, flightsActionHandler, snapshotStateMap, interfaceC3048a2, (C24064h.f84918e << 6) | 3072);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54);
            Modifier modifier4 = modifier2;
            C1811f.m6367g(zFlightsInfoSiteContent$lambda$1, modifierMo7508d, abstractC1840uM6522o, abstractC1844wM6616a, null, interfaceC76973aM241308e, interfaceC3048aMo12172C, 196992, 16);
            interfaceC3048aMo12172C.mo12271u(-1434652817);
            Pair<Boolean, FlightsInfoSiteErrorModel> pairFlightsInfoSiteContent$lambda$2 = FlightsInfoSiteContent$lambda$2(interfaceC53426d3M167615b2);
            boolean zBooleanValue = pairFlightsInfoSiteContent$lambda$2.m122967a().booleanValue();
            final FlightsInfoSiteErrorModel flightsInfoSiteErrorModelM122968b = pairFlightsInfoSiteContent$lambda$2.m122968b();
            interfaceC3048aMo12172C.mo12271u(-1434651277);
            if (!zBooleanValue || flightsInfoSiteErrorModelM122968b == null) {
                i17 = i34;
                i18 = i25;
            } else {
                Modifier modifierM7571f2 = C2043r1.m7571f(companion4, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f2);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7571f(companion4, 0.0f, 1, null), "FlightInfoSiteErrorScreen");
                interfaceC3048aMo12172C.mo12271u(-972919235);
                boolean zMo12203Q = (i28 == 256) | interfaceC3048aMo12172C.mo12203Q(flightsInfoSiteErrorModelM122968b) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FlightsStepperInfoScreenKt.m43148xfc4f2e2a(flightsInfoSiteViewModel, flightsInfoSiteErrorModelM122968b, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function0 function0 = (Function0) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-972848448);
                boolean z14 = i28 == 256;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.a0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FlightsStepperInfoScreenKt.m43149xe4e2106a(flightsInfoSiteViewModel);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                i18 = i25;
                i17 = i34;
                C33647g.m99812g(flightsInfoSiteErrorModelM122968b, modifierM15206a2, flightsActionHandler, null, function0, (Function0) objMo12199O3, interfaceC3048aMo12172C, FlightsInfoSiteErrorModel.f117434g | 48 | (i26 << 6) | (i18 & 896), 8);
                for (FlightsClickStreamAnalyticsFragment flightsClickStreamAnalyticsFragment : flightsInfoSiteErrorModelM122968b.m93413a()) {
                    String strM165597h = (flightsClickStreamAnalyticsFragment == null || (event3 = flightsClickStreamAnalyticsFragment.getEvent()) == null || (eGAnalyticsTrackingFragment3 = event3.getEGAnalyticsTrackingFragment()) == null) ? null : eGAnalyticsTrackingFragment3.m165597h();
                    String str = strM165597h == null ? "" : strM165597h;
                    String strM165598i = (flightsClickStreamAnalyticsFragment == null || (event2 = flightsClickStreamAnalyticsFragment.getEvent()) == null || (eGAnalyticsTrackingFragment2 = event2.getEGAnalyticsTrackingFragment()) == null) ? null : eGAnalyticsTrackingFragment2.m165598i();
                    String str2 = strM165598i == null ? "" : strM165598i;
                    String strM165599j = (flightsClickStreamAnalyticsFragment == null || (event = flightsClickStreamAnalyticsFragment.getEvent()) == null || (eGAnalyticsTrackingFragment = event.getEGAnalyticsTrackingFragment()) == null) ? null : eGAnalyticsTrackingFragment.m165599j();
                    tracking.track(new ProductUnavailablePresented(new Event(str2, null, str, strM165599j == null ? "" : strM165599j, null, 18, null), new Experience("Product Details", "Product Details Flight " + flightsInfoSiteViewModel.getTripType(), EnumC27545c.f101355e)), flightsClickStreamAnalyticsFragment != null ? flightsClickStreamAnalyticsFragment.getPayload() : null);
                }
                interfaceC3048aMo12172C.mo12244l();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Unit unit2 = Unit.f159932a;
            interfaceC3048aMo12172C.mo12262r();
            int i35 = (i27 & 14) | ((i29 >> 9) & 112);
            FlightsInfoSiteSupportViews(flightsInfoSiteViewModel, dialogStateProvider, flightsLinkLauncher, insurtechQueryDialogViewModel, flightsDetailsAndFaresRateDetailsVM, interfaceC3048aMo12172C, (i17 & 896) | i35 | (C59779a.f237485f << 9) | (i17 & 7168) | (i18 & 57344));
            flightsInfoSiteViewModel2 = flightsInfoSiteViewModel;
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            flightsDialogStateProvider = dialogStateProvider;
            FlightsInfoSiteDialog(flightsInfoSiteViewModel2, flightsDialogStateProvider, interfaceC3048aMo12172C, i35);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsStepperInfoScreenKt.FlightsInfoSiteContent$lambda$15(modifier3, navHostController, flightsInfoSiteViewModel2, flightsActionHandler, flightsDialogStateProvider, flightsDetailsAndFaresRateDetailsVM, flightsLinkLauncher, insurtechQueryDialogViewModel, backPressHandler, flightViewModelFactory, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean FlightsInfoSiteContent$lambda$1(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: FlightsInfoSiteContent$lambda$14$lambda$13$lambda$12$lambda$11$lambda$7$lambda$6 */
    public static final Unit m43148xfc4f2e2a(FlightsInfoSiteViewModel flightsInfoSiteViewModel, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel, InterfaceC74590v interfaceC74590v) {
        FlightsInfoSiteViewModel.displayErrorScreen$default(flightsInfoSiteViewModel, false, null, 2, null);
        flightsInfoSiteViewModel.manageViewState(AbstractC81561a.b.f337144a);
        Iterator<T> it = flightsInfoSiteErrorModel.m93414b().iterator();
        while (it.hasNext()) {
            List<FlightClickActionFragment.EgcsAnalytic> listM93407e = ((ErrorButtonData) it.next()).m93407e();
            if (listM93407e != null) {
                for (FlightClickActionFragment.EgcsAnalytic egcsAnalytic : listM93407e) {
                    interfaceC74590v.track(new ProductUnavailableSelected(new gm0.Event(egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165598i(), null, egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165597h(), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getEvent().getEGAnalyticsTrackingFragment().m165599j(), null, 18, null), new gm0.Experience("Product Details", "Product Details Flight " + flightsInfoSiteViewModel.getTripType(), EnumC30342c.f113518e)), egcsAnalytic.getFlightsClickStreamAnalyticsFragment().getPayload());
                }
            }
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: FlightsInfoSiteContent$lambda$14$lambda$13$lambda$12$lambda$11$lambda$9$lambda$8 */
    public static final Unit m43149xe4e2106a(FlightsInfoSiteViewModel flightsInfoSiteViewModel) {
        flightsInfoSiteViewModel.handleErrorActionButtonClick();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteContent$lambda$15(Modifier modifier, C33721b0 c33721b0, FlightsInfoSiteViewModel flightsInfoSiteViewModel, C24064h c24064h, FlightsDialogStateProvider flightsDialogStateProvider, DetailsAndFaresRateDetailsVM detailsAndFaresRateDetailsVM, InterfaceC24057e1 interfaceC24057e1, C59779a c59779a, Function2 function2, FlightViewModelFactory flightViewModelFactory, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        FlightsInfoSiteContent(modifier, c33721b0, flightsInfoSiteViewModel, c24064h, flightsDialogStateProvider, detailsAndFaresRateDetailsVM, interfaceC24057e1, c59779a, function2, flightViewModelFactory, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final Pair<Boolean, FlightsInfoSiteErrorModel> FlightsInfoSiteContent$lambda$2(InterfaceC53426d3<Pair<Boolean, FlightsInfoSiteErrorModel>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    public static final void FlightsInfoSiteDialog(@NotNull final FlightsInfoSiteViewModel flightsInfoSiteViewModel, @NotNull final FlightsDialogStateProvider dialogStateProvider, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(flightsInfoSiteViewModel, "flightsInfoSiteViewModel");
        Intrinsics.checkNotNullParameter(dialogStateProvider, "dialogStateProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(203925639);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(flightsInfoSiteViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(dialogStateProvider) : interfaceC3048aMo12172C.mo12203Q(dialogStateProvider) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(203925639, i15, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteDialog (FlightsStepperInfoScreen.kt:192)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final FlightsDialogFragment flightsDialogFragment = (FlightsDialogFragment) C53493s2.m167615b(flightsInfoSiteViewModel.getSkipToCheckoutDialog(), null, interfaceC3048aMo12172C, 0, 1).getValue();
            if (flightsDialogFragment != null) {
                final List<FlightsExperienceActionButton.ClientAction> listSkipToCKOButtonActions = FlightsInfoSiteDialogMapperKt.skipToCKOButtonActions(flightsDialogFragment);
                SnapshotStateMap<String, Boolean> dialogState = dialogStateProvider.getDialogState();
                interfaceC3048aMo12172C.mo12271u(-289383408);
                int i16 = i15 & 14;
                boolean zMo12203Q = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(flightsDialogFragment);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.c0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FlightsStepperInfoScreenKt.FlightsInfoSiteDialog$lambda$23$lambda$17$lambda$16(flightsInfoSiteViewModel, flightsDialogFragment);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-289373804);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(flightsDialogFragment) | interfaceC3048aMo12172C.mo12203Q(tracking);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.flights.flightsInfoSite.presentation.d0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FlightsStepperInfoScreenKt.FlightsInfoSiteDialog$lambda$23$lambda$20$lambda$19(flightsDialogFragment, tracking);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                FlightsDialogData flightsDialogData = FlightsInfoSiteDialogMapperKt.toFlightsDialogData(flightsDialogFragment, function0, (Function0) objMo12199O2);
                interfaceC3048aMo12172C.mo12271u(-289365010);
                boolean zMo12203Q3 = (i16 == 4) | interfaceC3048aMo12172C.mo12203Q(listSkipToCKOButtonActions) | ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(dialogStateProvider))) | interfaceC3048aMo12172C.mo12203Q(flightsDialogFragment);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.e0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FlightsStepperInfoScreenKt.FlightsInfoSiteDialog$lambda$23$lambda$22$lambda$21(listSkipToCKOButtonActions, flightsInfoSiteViewModel, dialogStateProvider, flightsDialogFragment, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C63696m.m198283k(dialogState, flightsDialogData, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsStepperInfoScreenKt.FlightsInfoSiteDialog$lambda$24(flightsInfoSiteViewModel, dialogStateProvider, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteDialog$lambda$23$lambda$17$lambda$16(FlightsInfoSiteViewModel flightsInfoSiteViewModel, FlightsDialogFragment flightsDialogFragment) {
        flightsInfoSiteViewModel.handleDialogPresentedAnalytics(flightsDialogFragment.m140222f(), flightsInfoSiteViewModel.getTripType());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteDialog$lambda$23$lambda$20$lambda$19(FlightsDialogFragment flightsDialogFragment, InterfaceC74590v interfaceC74590v) {
        ClientSideAnalytics clientSideAnalytics;
        EGDSDialogFragment.CloseAnalytics closeAnalytics = flightsDialogFragment.getDialog().getEGDSDialogFragment().getCloseAnalytics();
        if (closeAnalytics != null && (clientSideAnalytics = closeAnalytics.getClientSideAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteDialog$lambda$23$lambda$22$lambda$21(List list, FlightsInfoSiteViewModel flightsInfoSiteViewModel, FlightsDialogStateProvider flightsDialogStateProvider, FlightsDialogFragment flightsDialogFragment, int i14) {
        flightsInfoSiteViewModel.handleDialogClick((FlightsExperienceActionButton.ClientAction) list.get(i14), flightsInfoSiteViewModel.getTripType());
        flightsDialogStateProvider.getDialogState().put(flightsDialogFragment.getDialogId().name(), Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteDialog$lambda$24(FlightsInfoSiteViewModel flightsInfoSiteViewModel, FlightsDialogStateProvider flightsDialogStateProvider, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightsInfoSiteDialog(flightsInfoSiteViewModel, flightsDialogStateProvider, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void FlightsInfoSitePriceSummary(@NotNull final Modifier modifier, @NotNull final FlightsInfoSiteViewModel flightsInfoSiteViewModel, @NotNull final C24064h flightsActionHandler, @NotNull final SnapshotStateMap<String, Boolean> dialogState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(flightsInfoSiteViewModel, "flightsInfoSiteViewModel");
        Intrinsics.checkNotNullParameter(flightsActionHandler, "flightsActionHandler");
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(759437450);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(flightsInfoSiteViewModel) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(flightsActionHandler) : interfaceC3048aMo12172C.mo12203Q(flightsActionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dialogState) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(759437450, i15, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSitePriceSummary (FlightsStepperInfoScreen.kt:228)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "PriceSummary");
            FlightInfoSitePriceSummaryInputParams priceSummaryQueryInputs = flightsInfoSiteViewModel.getPriceSummaryQueryInputs();
            String rawValue = EnumC7466a.f38584e.getRawValue();
            InterfaceC5625s0<FlightInfoSitePriceSummaryInputParams> refreshPriceSummary = flightsInfoSiteViewModel.getRefreshPriceSummary();
            String tripType = flightsInfoSiteViewModel.getTripType();
            interfaceC3048aMo12172C.mo12271u(135295946);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.g0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightsStepperInfoScreenKt.FlightsInfoSitePriceSummary$lambda$26$lambda$25(flightsInfoSiteViewModel, (FlightsInfoSiteErrorModel) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(135302597);
            boolean z15 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.flights.flightsInfoSite.presentation.h0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightsStepperInfoScreenKt.FlightsInfoSitePriceSummary$lambda$28$lambda$27(flightsInfoSiteViewModel, (AbstractC81561a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C71625f.m223517e(modifierM15206a, priceSummaryQueryInputs, flightsActionHandler, dialogState, rawValue, tripType, function1, refreshPriceSummary, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i15 & 7168) | (FlightInfoSitePriceSummaryInputParams.f246261g << 3) | (C24064h.f84918e << 6) | (i15 & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsStepperInfoScreenKt.FlightsInfoSitePriceSummary$lambda$29(modifier, flightsInfoSiteViewModel, flightsActionHandler, dialogState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSitePriceSummary$lambda$26$lambda$25(FlightsInfoSiteViewModel flightsInfoSiteViewModel, FlightsInfoSiteErrorModel flightsInfoSiteErrorModel) {
        flightsInfoSiteViewModel.displayErrorScreen(true, flightsInfoSiteErrorModel);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSitePriceSummary$lambda$28$lambda$27(FlightsInfoSiteViewModel flightsInfoSiteViewModel, AbstractC81561a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        flightsInfoSiteViewModel.manageViewState(it);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSitePriceSummary$lambda$29(Modifier modifier, FlightsInfoSiteViewModel flightsInfoSiteViewModel, C24064h c24064h, SnapshotStateMap snapshotStateMap, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightsInfoSitePriceSummary(modifier, flightsInfoSiteViewModel, c24064h, snapshotStateMap, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void FlightsInfoSiteSupportViews(@NotNull final FlightsInfoSiteViewModel flightsInfoSiteViewModel, @NotNull final FlightsDialogStateProvider dialogStateProvider, @NotNull final InterfaceC24057e1 flightsLinkLauncher, @NotNull final C59779a insurtechQueryDialogViewModel, @NotNull final DetailsAndFaresRateDetailsVM detailsAndFaresViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(flightsInfoSiteViewModel, "flightsInfoSiteViewModel");
        Intrinsics.checkNotNullParameter(dialogStateProvider, "dialogStateProvider");
        Intrinsics.checkNotNullParameter(flightsLinkLauncher, "flightsLinkLauncher");
        Intrinsics.checkNotNullParameter(insurtechQueryDialogViewModel, "insurtechQueryDialogViewModel");
        Intrinsics.checkNotNullParameter(detailsAndFaresViewModel, "detailsAndFaresViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1035054405);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(flightsInfoSiteViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(dialogStateProvider) : interfaceC3048aMo12172C.mo12203Q(dialogStateProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightsLinkLauncher) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(insurtechQueryDialogViewModel) : interfaceC3048aMo12172C.mo12203Q(insurtechQueryDialogViewModel) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(detailsAndFaresViewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1035054405, i16, -1, "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteSupportViews (FlightsStepperInfoScreen.kt:252)");
            }
            InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(flightsInfoSiteViewModel.getPdrpDialogId(), null, null, interfaceC3048aMo12172C, 48, 2);
            DetailsAndFaresWrapperKt.DetailsAndFaresWrapper(detailsAndFaresViewModel, dialogStateProvider.getDialogState(), flightsLinkLauncher, null, FlightsInfoSiteUIExtensionKt.getFareCardPaddingConfig(flightsInfoSiteViewModel.isPaddingOptimisationDnfEnabled()), null, interfaceC3048aMo12172C, ((i16 >> 12) & 14) | (i16 & 896) | (FareCardPaddingConfig.f117529d << 12), 40);
            String str = (String) interfaceC53426d3M167614a.getValue();
            if (str != null) {
                C46434d0.m146245f(str, null, null, EnumC81214a.f335355e, EnumC76865f.f311915g, insurtechQueryDialogViewModel, interfaceC3048aMo12172C, (C59779a.f237485f << 15) | 27648 | (458752 & (i16 << 6)), 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.presentation.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsStepperInfoScreenKt.FlightsInfoSiteSupportViews$lambda$31(flightsInfoSiteViewModel, dialogStateProvider, flightsLinkLauncher, insurtechQueryDialogViewModel, detailsAndFaresViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteSupportViews$lambda$31(FlightsInfoSiteViewModel flightsInfoSiteViewModel, FlightsDialogStateProvider flightsDialogStateProvider, InterfaceC24057e1 interfaceC24057e1, C59779a c59779a, DetailsAndFaresRateDetailsVM detailsAndFaresRateDetailsVM, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightsInfoSiteSupportViews(flightsInfoSiteViewModel, flightsDialogStateProvider, interfaceC24057e1, c59779a, detailsAndFaresRateDetailsVM, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
