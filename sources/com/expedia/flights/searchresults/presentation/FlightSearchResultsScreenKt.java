package com.expedia.flights.searchresults.presentation;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.material.C2747h1;
import androidx.compose.material.C2787o1;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.flights.searchresults.domain.FlightSearchResultInput;
import com.expedia.flights.searchresults.domain.FlightSearchResultState;
import com.expedia.flights.searchresults.domain.FlightSearchResultsScreenStates;
import com.expedia.flights.searchresults.domain.action.FlightSearchResultsAction;
import com.expedia.flights.searchresults.domain.template.FlightSearchResultsScreenTemplateState;
import com.expedia.flights.searchresults.navigation.FlightsNavigation;
import com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt;
import com.expedia.flights.searchresults.utils.FlightsSearchResultsTestTags;
import gb3.C29279h;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p662v4.C77246a;

/* compiled from: FlightSearchResultsScreen.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a3\u0010\b\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a;\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aM\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/flights/searchresults/presentation/FlightSearchResultsViewModel;", "viewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation;", "", "onNavAction", "FlightSearchResultsScreen", "(Lcom/expedia/flights/searchresults/presentation/FlightSearchResultsViewModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "SampleFloatingActionsButtons", "(Lcom/expedia/flights/searchresults/presentation/FlightSearchResultsViewModel;Landroidx/compose/runtime/a;I)V", "", "Lcom/expedia/bookings/data/template/TemplateComponent;", "toolbarComponents", "Lcom/expedia/flights/searchresults/domain/action/FlightSearchResultsAction;", "onAction", FlightsSearchResultsTestTags.FLIGHT_SEARCH_RESULTS_SCREEN_TOOLBAR, "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "toolbarContent", "floatingActionButtons", "Landroidx/compose/foundation/layout/f1;", "content", "FlightSearchResultsScreenWrapper", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightSearchResultsScreenKt {

    /* compiled from: FlightSearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt$FlightSearchResultsScreen$1 */
    public static final class C151121 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function1<FlightsNavigation, Unit> $onNavAction;
        final /* synthetic */ FlightSearchResultsScreenTemplateState $templateState;
        final /* synthetic */ FlightSearchResultsViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C151121(FlightSearchResultsScreenTemplateState flightSearchResultsScreenTemplateState, FlightSearchResultsViewModel flightSearchResultsViewModel, Function1<? super FlightsNavigation, Unit> function1) {
            this.$templateState = flightSearchResultsScreenTemplateState;
            this.$viewModel = flightSearchResultsViewModel;
            this.$onNavAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(FlightSearchResultsViewModel flightSearchResultsViewModel, Function1 function1, FlightSearchResultsAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            flightSearchResultsViewModel.onFlightSearchResultAction(action, function1);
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
                C3049b.m12472S(1879525043, i14, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreen.<anonymous> (FlightSearchResultsScreen.kt:41)");
            }
            List<TemplateComponent> toolbarComponents = this.$templateState.getToolbarComponents();
            interfaceC3048a.mo12271u(645304850);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12268t(this.$onNavAction);
            final FlightSearchResultsViewModel flightSearchResultsViewModel = this.$viewModel;
            final Function1<FlightsNavigation, Unit> function1 = this.$onNavAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.flights.searchresults.presentation.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightSearchResultsScreenKt.C151121.invoke$lambda$1$lambda$0(flightSearchResultsViewModel, function1, (FlightSearchResultsAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            FlightSearchResultsScreenKt.FlightSearchResultsScreenToolbar(null, toolbarComponents, (Function1) objMo12199O, interfaceC3048a, 0, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: FlightSearchResultsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt$FlightSearchResultsScreen$3 */
    public static final class C151143 implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InterfaceC53426d3<FlightSearchResultInput> $inputState;
        final /* synthetic */ Function1<FlightsNavigation, Unit> $onNavAction;
        final /* synthetic */ FlightSearchResultsScreenTemplateState $templateState;
        final /* synthetic */ InterfaceC53426d3<FlightSearchResultState> $uiState;
        final /* synthetic */ FlightSearchResultsViewModel $viewModel;

        /* JADX WARN: Multi-variable type inference failed */
        public C151143(FlightSearchResultsScreenTemplateState flightSearchResultsScreenTemplateState, FlightSearchResultsViewModel flightSearchResultsViewModel, Function1<? super FlightsNavigation, Unit> function1, InterfaceC53426d3<? extends FlightSearchResultState> interfaceC53426d3, InterfaceC53426d3<FlightSearchResultInput> interfaceC53426d32) {
            this.$templateState = flightSearchResultsScreenTemplateState;
            this.$viewModel = flightSearchResultsViewModel;
            this.$onNavAction = function1;
            this.$uiState = interfaceC53426d3;
            this.$inputState = interfaceC53426d32;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(FlightSearchResultsViewModel flightSearchResultsViewModel, Function1 function1, FlightSearchResultsAction action) {
            Intrinsics.checkNotNullParameter(action, "action");
            flightSearchResultsViewModel.onFlightSearchResultAction(action, function1);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2006f1 innerPadding, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(innerPadding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-679962952, i14, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreen.<anonymous> (FlightSearchResultsScreen.kt:49)");
            }
            List<TemplateComponent> listingComponents = this.$templateState.getListingComponents();
            interfaceC3048a.mo12271u(645316114);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$viewModel) | interfaceC3048a.mo12268t(this.$onNavAction);
            final FlightSearchResultsViewModel flightSearchResultsViewModel = this.$viewModel;
            final Function1<FlightsNavigation, Unit> function1 = this.$onNavAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.flights.searchresults.presentation.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightSearchResultsScreenKt.C151143.invoke$lambda$1$lambda$0(flightSearchResultsViewModel, function1, (FlightSearchResultsAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            FlightSearchResultsScreenContentKt.FlightSearchResultsScreenContent(null, innerPadding, listingComponents, (Function1) objMo12199O, new FlightSearchResultsScreenStates(this.$uiState, this.$inputState), interfaceC3048a, (i14 << 3) & 112, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void FlightSearchResultsScreen(@NotNull final FlightSearchResultsViewModel viewModel, @NotNull Modifier modifier, @NotNull Function1<? super FlightsNavigation, Unit> onNavAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final FlightSearchResultsViewModel flightSearchResultsViewModel;
        final Function1<? super FlightsNavigation, Unit> function1;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-291458468);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(viewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onNavAction) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            flightSearchResultsViewModel = viewModel;
            function1 = onNavAction;
            modifier2 = modifier;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-291458468, i16, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreen (FlightSearchResultsScreen.kt:33)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(viewModel.getUiState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            InterfaceC53426d3 interfaceC53426d3M242495c2 = C77246a.m242495c(viewModel.getInputState(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            FlightSearchResultsScreenTemplateState flightSearchResultsScreenTemplateState = (FlightSearchResultsScreenTemplateState) C77246a.m242495c(viewModel.getScreenTemplateState(), null, null, null, interfaceC3048aMo12172C, 0, 7).getValue();
            flightSearchResultsViewModel = viewModel;
            function1 = onNavAction;
            modifier2 = modifier;
            FlightSearchResultsScreenWrapper(modifier2, C76975c.m241308e(1879525043, true, new C151121(flightSearchResultsScreenTemplateState, viewModel, onNavAction), interfaceC3048aMo12172C, 54), C76975c.m241308e(1519065332, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt.FlightSearchResultsScreen.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1519065332, i17, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreen.<anonymous> (FlightSearchResultsScreen.kt:63)");
                    }
                    FlightSearchResultsScreenKt.SampleFloatingActionsButtons(viewModel, interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), C76975c.m241308e(-679962952, true, new C151143(flightSearchResultsScreenTemplateState, viewModel, onNavAction, interfaceC53426d3M242495c, interfaceC53426d3M242495c2), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 3504, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.searchresults.presentation.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightSearchResultsScreenKt.FlightSearchResultsScreen$lambda$0(flightSearchResultsViewModel, modifier2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightSearchResultsScreen$lambda$0(FlightSearchResultsViewModel flightSearchResultsViewModel, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightSearchResultsScreen(flightSearchResultsViewModel, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void FlightSearchResultsScreenToolbar(Modifier modifier, @NotNull final List<TemplateComponent> toolbarComponents, @NotNull final Function1<? super FlightSearchResultsAction, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(toolbarComponents, "toolbarComponents");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-983244779);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-983244779, i16, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenToolbar (FlightSearchResultsScreen.kt:106)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, FlightsSearchResultsTestTags.FLIGHT_SEARCH_RESULTS_SCREEN_TOOLBAR);
            AbstractC54976y.a aVar = new AbstractC54976y.a(EnumC54973v.f217488e);
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            interfaceC3048aMo12172C.mo12271u(1495753749);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.searchresults.presentation.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.f159932a;
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29279h.m87161b(aVar, enumC54971t, (Function0) objMo12199O, modifierM15206a, "Flight Search Results", null, null, false, "navigationIconContentDescription", null, null, null, null, interfaceC3048a2, AbstractC54976y.a.f217507d | 100688304, 0, 7904);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.searchresults.presentation.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightSearchResultsScreenKt.FlightSearchResultsScreenToolbar$lambda$9(modifier3, toolbarComponents, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightSearchResultsScreenToolbar$lambda$9(Modifier modifier, List list, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        FlightSearchResultsScreenToolbar(modifier, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    public static final void FlightSearchResultsScreenWrapper(final Modifier modifier, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function22, @NotNull final Function3<? super InterfaceC2006f1, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-570244988);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 32 : 16;
        }
        int i19 = i15 & 4;
        if (i19 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function22) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                function2 = ComposableSingletons$FlightSearchResultsScreenKt.INSTANCE.m279982getLambda5$search_results_release();
            }
            if (i19 != 0) {
                function22 = ComposableSingletons$FlightSearchResultsScreenKt.INSTANCE.m279983getLambda6$search_results_release();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-570244988, i16, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenWrapper (FlightSearchResultsScreen.kt:128)");
            }
            FlightResultComponentFactoryProviderKt.FlightResultComponentFactoryProvider(C76975c.m241308e(-1217772996, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt.FlightSearchResultsScreenWrapper.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i24) {
                    if ((i24 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1217772996, i24, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenWrapper.<anonymous> (FlightSearchResultsScreen.kt:130)");
                    }
                    int iM10854b = C2747h1.INSTANCE.m10854b();
                    Modifier modifier2 = modifier;
                    final Function2<InterfaceC3048a, Integer, Unit> function23 = function2;
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-2019327999, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt.FlightSearchResultsScreenWrapper.1.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i25) {
                            if ((i25 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-2019327999, i25, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenWrapper.<anonymous>.<anonymous> (FlightSearchResultsScreen.kt:132)");
                            }
                            function23.invoke(interfaceC3048a3, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54);
                    final Function2<InterfaceC3048a, Integer, Unit> function24 = function22;
                    InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(1657669380, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt.FlightSearchResultsScreenWrapper.1.2
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i25) {
                            if ((i25 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1657669380, i25, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenWrapper.<anonymous>.<anonymous> (FlightSearchResultsScreen.kt:134)");
                            }
                            function24.invoke(interfaceC3048a3, 0);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54);
                    final Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> function3 = content;
                    C2821u2.m11207a(modifier2, null, interfaceC76973aM241308e, null, null, interfaceC76973aM241308e2, iM10854b, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1895409414, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt.FlightSearchResultsScreenWrapper.1.3
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC2006f1, interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC2006f1 innerPadding, InterfaceC3048a interfaceC3048a3, int i25) {
                            Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
                            if ((i25 & 6) == 0) {
                                i25 |= interfaceC3048a3.mo12268t(innerPadding) ? 4 : 2;
                            }
                            if ((i25 & 19) == 18 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1895409414, i25, -1, "com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenWrapper.<anonymous>.<anonymous> (FlightSearchResultsScreen.kt:136)");
                            }
                            function3.invoke(innerPadding, interfaceC3048a3, Integer.valueOf(i25 & 14));
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, 196992, 12582912, 130970);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function23 = function2;
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function24 = function22;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.searchresults.presentation.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightSearchResultsScreenKt.FlightSearchResultsScreenWrapper$lambda$10(modifier2, function23, function24, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightSearchResultsScreenWrapper$lambda$10(Modifier modifier, Function2 function2, Function2 function22, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        FlightSearchResultsScreenWrapper(modifier, function2, function22, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void SampleFloatingActionsButtons(final FlightSearchResultsViewModel flightSearchResultsViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-419364502);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(flightSearchResultsViewModel) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-419364502, i15, -1, "com.expedia.flights.searchresults.presentation.SampleFloatingActionsButtons (FlightSearchResultsScreen.kt:69)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, FlightsSearchResultsTestTags.FLIGHT_SEARCH_RESULTS_SCREEN_FLOATING_BUTTONS);
            ComposableSingletons$FlightSearchResultsScreenKt composableSingletons$FlightSearchResultsScreenKt = ComposableSingletons$FlightSearchResultsScreenKt.INSTANCE;
            Function2<InterfaceC3048a, Integer, Unit> function2M279978getLambda1$search_results_release = composableSingletons$FlightSearchResultsScreenKt.m279978getLambda1$search_results_release();
            interfaceC3048aMo12172C.mo12271u(-1777609922);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightSearchResultsViewModel);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.searchresults.presentation.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightSearchResultsScreenKt.SampleFloatingActionsButtons$lambda$5$lambda$2$lambda$1(flightSearchResultsViewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2787o1.m11042a(function2M279978getLambda1$search_results_release, (Function0) objMo12199O, modifierM15206a, composableSingletons$FlightSearchResultsScreenKt.m279979getLambda2$search_results_release(), null, null, 0L, 0L, null, interfaceC3048aMo12172C, 3462, 496);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, FlightsSearchResultsTestTags.FLIGHT_SEARCH_RESULTS_SCREEN_FLOATING_BUTTONS);
            Function2<InterfaceC3048a, Integer, Unit> function2M279980getLambda3$search_results_release = composableSingletons$FlightSearchResultsScreenKt.m279980getLambda3$search_results_release();
            interfaceC3048aMo12172C.mo12271u(-1777591202);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(flightSearchResultsViewModel);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.flights.searchresults.presentation.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightSearchResultsScreenKt.SampleFloatingActionsButtons$lambda$5$lambda$4$lambda$3(flightSearchResultsViewModel);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2787o1.m11042a(function2M279980getLambda3$search_results_release, (Function0) objMo12199O2, modifierM15206a2, composableSingletons$FlightSearchResultsScreenKt.m279981getLambda4$search_results_release(), null, null, 0L, 0L, null, interfaceC3048aMo12172C, 3462, 496);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.searchresults.presentation.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightSearchResultsScreenKt.SampleFloatingActionsButtons$lambda$6(flightSearchResultsViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SampleFloatingActionsButtons$lambda$5$lambda$2$lambda$1(FlightSearchResultsViewModel flightSearchResultsViewModel) {
        flightSearchResultsViewModel.updateInputState(0);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SampleFloatingActionsButtons$lambda$5$lambda$4$lambda$3(FlightSearchResultsViewModel flightSearchResultsViewModel) {
        flightSearchResultsViewModel.updateInputState(2);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SampleFloatingActionsButtons$lambda$6(FlightSearchResultsViewModel flightSearchResultsViewModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        SampleFloatingActionsButtons(flightSearchResultsViewModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
