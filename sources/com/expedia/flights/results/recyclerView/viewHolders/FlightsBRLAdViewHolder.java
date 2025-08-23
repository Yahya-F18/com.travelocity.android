package com.expedia.flights.results.recyclerView.viewHolders;

import android.content.Context;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.sponsoredcontent.MeSoRumUtilsKt;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.flights.data.FlightsBRLResultState;
import com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder;
import com.expedia.flights.results.sponsoredContent.FlightsSponsoredFlowProvider;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.Function0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sr2.C69638r;
import tj0.InterfaceC72640c0;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z20.BrandResultsListingFlightsAdFragment;

/* compiled from: FlightsBRLAdViewHolder.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0017R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsBRLAdViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "root", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Ltj0/c0;", "rumTrackable", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "flightsSponsoredFlowProvider", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Ltj0/c0;Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;)V", "", "data", "", "bind", "(Ljava/lang/Object;)V", "Lcom/expedia/flights/data/FlightsBRLResultState;", "flightsBRLResultState", "FlightsBRLCardView", "(Lcom/expedia/flights/data/FlightsBRLResultState;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Ltj0/c0;", "Lcom/expedia/flights/results/sponsoredContent/FlightsSponsoredFlowProvider;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsBRLAdViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private FlightsSponsoredFlowProvider flightsSponsoredFlowProvider;

    @NotNull
    private final ComposeView root;

    @NotNull
    private final InterfaceC72640c0 rumTrackable;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightsBRLAdViewHolder(@NotNull ComposeView root, @NotNull EGWebViewLauncher egWebViewLauncher, @NotNull InterfaceC72640c0 rumTrackable, @NotNull FlightsSponsoredFlowProvider flightsSponsoredFlowProvider) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(rumTrackable, "rumTrackable");
        Intrinsics.checkNotNullParameter(flightsSponsoredFlowProvider, "flightsSponsoredFlowProvider");
        this.root = root;
        this.egWebViewLauncher = egWebViewLauncher;
        this.rumTrackable = rumTrackable;
        this.flightsSponsoredFlowProvider = flightsSponsoredFlowProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsBRLCardView$lambda$0(FlightsBRLAdViewHolder flightsBRLAdViewHolder, FlightsBRLResultState flightsBRLResultState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsBRLAdViewHolder.FlightsBRLCardView(flightsBRLResultState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsBRLCardView$lambda$1(FlightsBRLAdViewHolder flightsBRLAdViewHolder, FlightsBRLResultState flightsBRLResultState, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightsBRLAdViewHolder.FlightsBRLCardView(flightsBRLResultState, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void FlightsBRLCardView(@NotNull final FlightsBRLResultState flightsBRLResultState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(flightsBRLResultState, "flightsBRLResultState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1219403881);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(flightsBRLResultState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1219403881, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder.FlightsBRLCardView (FlightsBRLAdViewHolder.kt:52)");
            }
            final BrandResultsListingFlightsAdFragment flightsBrlFragment = flightsBRLResultState.getFlightsBrlFragment();
            if (flightsBrlFragment == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FlightsBRLAdViewHolder.FlightsBRLCardView$lambda$0(this.f52211d, flightsBRLResultState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            Function0.m31514c(C76975c.m241308e(-186406124, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder.FlightsBRLCardView.1

                /* compiled from: FlightsBRLAdViewHolder.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder$FlightsBRLCardView$1$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ InterfaceC84103o0 $coroutineScope;
                    final /* synthetic */ BrandResultsListingFlightsAdFragment $flightsBRLDataFragment;
                    final /* synthetic */ FlightsBRLResultState $flightsBRLResultState;
                    final /* synthetic */ FlightsBRLAdViewHolder this$0;

                    public AnonymousClass1(BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment, FlightsBRLResultState flightsBRLResultState, FlightsBRLAdViewHolder flightsBRLAdViewHolder, InterfaceC84103o0 interfaceC84103o0) {
                        this.$flightsBRLDataFragment = brandResultsListingFlightsAdFragment;
                        this.$flightsBRLResultState = flightsBRLResultState;
                        this.this$0 = flightsBRLAdViewHolder;
                        this.$coroutineScope = interfaceC84103o0;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(String str, FlightsBRLResultState flightsBRLResultState, FlightsBRLAdViewHolder flightsBRLAdViewHolder, Context context, InterfaceC84103o0 interfaceC84103o0, AbstractC37959g interaction) {
                        Intrinsics.checkNotNullParameter(interaction, "interaction");
                        String value = ((AbstractC37959g.LinkActionInteraction) interaction).getAction().getResource().getValue();
                        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(flightsBRLAdViewHolder.egWebViewLauncher, context, str, MeSoRumUtilsKt.getAdUrlWithSourceInfoForTracking$default(MeSoRumUtilsKt.FLIGHTS_SRP_SCREEN_ID_FOR_ADS, "BRL", str, null, value, null, flightsBRLResultState.getTraceId(), MeSoRumUtilsKt.sendCustomActionToRum(flightsBRLAdViewHolder.rumTrackable, MeSoRumUtilsKt.FLIGHTS_SRP_SCREEN_ID_FOR_ADS), MeSoRumUtilsKt.sendErrorToRum(flightsBRLAdViewHolder.rumTrackable, MeSoRumUtilsKt.FLIGHTS_SRP_SCREEN_ID_FOR_ADS), 40, null), null, false, false, false, false, false, false, 1008, null);
                        C84086k.m264625d(interfaceC84103o0, null, null, new FlightsBRLAdViewHolder$FlightsBRLCardView$1$1$1$1$1(flightsBRLAdViewHolder, value, null), 3, null);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(InterfaceC84103o0 interfaceC84103o0, FlightsBRLAdViewHolder flightsBRLAdViewHolder, AbstractC37958f action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        if (action instanceof AbstractC37958f.BeaconCallback) {
                            C84086k.m264625d(interfaceC84103o0, null, null, new FlightsBRLAdViewHolder$FlightsBRLCardView$1$1$2$1$1(flightsBRLAdViewHolder, action, null), 3, null);
                        }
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
                            C3049b.m12472S(-209925444, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder.FlightsBRLCardView.<anonymous>.<anonymous> (FlightsBRLAdViewHolder.kt:58)");
                        }
                        final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
                        final String heading = this.$flightsBRLDataFragment.getHeading();
                        BrandResultsListingFlightsAdFragment brandResultsListingFlightsAdFragment = this.$flightsBRLDataFragment;
                        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FlightsBRLComponent");
                        C18518c c18518c = C18518c.f60317a;
                        int i15 = C18518c.f60318b;
                        Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48120B5(interfaceC3048a, i15), 0.0f, c18518c.m48120B5(interfaceC3048a, i15), c18518c.m48120B5(interfaceC3048a, i15), 2, null);
                        interfaceC3048a.mo12271u(1053452660);
                        boolean zMo12268t = interfaceC3048a.mo12268t(heading) | interfaceC3048a.mo12268t(this.$flightsBRLResultState) | interfaceC3048a.mo12203Q(this.this$0) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(this.$coroutineScope);
                        final FlightsBRLResultState flightsBRLResultState = this.$flightsBRLResultState;
                        final FlightsBRLAdViewHolder flightsBRLAdViewHolder = this.this$0;
                        final InterfaceC84103o0 interfaceC84103o0 = this.$coroutineScope;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            Object obj = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return FlightsBRLAdViewHolder.C149671.AnonymousClass1.invoke$lambda$1$lambda$0(heading, flightsBRLResultState, flightsBRLAdViewHolder, context, interfaceC84103o0, (AbstractC37959g) obj2);
                                }
                            };
                            interfaceC3048a.mo12187I(obj);
                            objMo12199O = obj;
                        }
                        Function1 function1 = (Function1) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(1053492399);
                        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$coroutineScope) | interfaceC3048a.mo12203Q(this.this$0);
                        final InterfaceC84103o0 interfaceC84103o02 = this.$coroutineScope;
                        final FlightsBRLAdViewHolder flightsBRLAdViewHolder2 = this.this$0;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    return FlightsBRLAdViewHolder.C149671.AnonymousClass1.invoke$lambda$3$lambda$2(interfaceC84103o02, flightsBRLAdViewHolder2, (AbstractC37958f) obj2);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C69638r.m217443o(brandResultsListingFlightsAdFragment, modifierM7352o, function1, (Function1) objMo12199O2, interfaceC3048a, BrandResultsListingFlightsAdFragment.f357244o, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-186406124, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder.FlightsBRLCardView.<anonymous> (FlightsBRLAdViewHolder.kt:57)");
                    }
                    C33416e.f126056a.m99020b(C76975c.m241308e(-209925444, true, new AnonymousClass1(flightsBrlFragment, flightsBRLResultState, this, coroutineScope), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsBRLAdViewHolder.FlightsBRLCardView$lambda$1(this.f52218d, flightsBRLResultState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull final Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FlightsBRLResultState flightsBRLResultState = (FlightsBRLResultState) data;
        final BrandResultsListingFlightsAdFragment flightsBrlFragment = flightsBRLResultState.getFlightsBrlFragment();
        final Boolean boolIsBRLLoading = flightsBRLResultState.isBRLLoading();
        this.root.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        this.root.setContent(C76975c.m241306c(-1216964571, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder.bind.1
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
                    C3049b.m12472S(-1216964571, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.FlightsBRLAdViewHolder.bind.<anonymous> (FlightsBRLAdViewHolder.kt:40)");
                }
                if (flightsBrlFragment == null && Intrinsics.m123810e(boolIsBRLLoading, Boolean.TRUE)) {
                    interfaceC3048a.mo12271u(848370998);
                    FlightsBRLShimmerCardKt.FlightsBRLShimmerCardView(interfaceC3048a, 0);
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC3048a.mo12271u(848437493);
                    if (flightsBrlFragment != null) {
                        this.FlightsBRLCardView((FlightsBRLResultState) data, interfaceC3048a, 0);
                        Unit unit = Unit.f159932a;
                    }
                    interfaceC3048a.mo12262r();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
