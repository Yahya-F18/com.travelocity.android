package com.expedia.flights.flightsInfoSite.navigation;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import aw3.InterfaceC5625s0;
import com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt;
import com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteScreen;
import com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteViewModel;
import e52.C24064h;
import f42.AbstractC26353g0;
import f42.C26365m0;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import l42.AbstractC42983t;
import l42.C42973j;
import md0.mc1;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p338j7.C36209k;
import p658v0.C76975c;
import p727x4.C81552c;
import x42.AbstractC81561a;
import z32.AbstractC86722e;
import z32.C86765z0;

/* compiled from: FlightsInfoSiteNavigation.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aE\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a3\u0010\u0010\u001a\u00020\t*\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\t*\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a#\u0010\u0014\u001a\u00020\t*\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0018\u001a\u00020\t*\u00020\u0000H\u0000¢\u0006\u0004\b\u0018\u0010\u0017\u001a`\u0010#\u001a\u00020\t\"\b\b\u0000\u0010\u001a*\u00020\u00192\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0006\u0010\u001d\u001a\u00020\u000b2'\u0010\"\u001a#\b\u0001\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001e¢\u0006\u0002\b!H\u0003¢\u0006\u0004\b#\u0010$¨\u0006)²\u0006\u000e\u0010&\u001a\u0004\u0018\u00010%8\nX\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u00020'8\nX\u008a\u0084\u0002²\u0006\f\u0010(\u001a\u00020'8\nX\u008a\u0084\u0002"}, m122960d2 = {"Li7/b0;", "navHostController", "Le52/h;", "flightsActionHandler", "Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;", "flightsInfoSiteViewModel", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "backPressHandler", "Landroidx/lifecycle/g1$c;", "flightViewModelFactory", "FlightsInfoSiteNavHost", "(Li7/b0;Le52/h;Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/lifecycle/g1$c;Landroidx/compose/runtime/a;I)V", "Li7/y;", "flightInfoScreen", "(Li7/y;Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Le52/h;Landroidx/lifecycle/g1$c;Li7/b0;)V", "seatDetailsScreen", "(Li7/y;Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Li7/b0;Landroidx/lifecycle/g1$c;)V", "bagDetailsScreen", "(Li7/y;Lcom/expedia/flights/flightsInfoSite/presentation/FlightsInfoSiteViewModel;Li7/b0;)V", "navigateToSeatDetailsScreen", "(Li7/b0;)V", "navigateToBagDetailsScreen", "Landroidx/lifecycle/d1;", "T", "Lkotlin/reflect/KClass;", "viewModelClass", "factory", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "initialize", "LazyStepPrefetcher", "(Li7/b0;Lkotlin/reflect/KClass;Landroidx/lifecycle/g1$c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "Lk42/f;", "pageContentRefreshed", "Lmd0/mc1;", "prefetchNextStep", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsInfoSiteNavigationKt {

    /* compiled from: FlightsInfoSiteNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt$bagDetailsScreen$1 */
    public static final class C144851 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ FlightsInfoSiteViewModel $flightsInfoSiteViewModel;
        final /* synthetic */ C33721b0 $navHostController;

        public C144851(FlightsInfoSiteViewModel flightsInfoSiteViewModel, C33721b0 c33721b0) {
            this.$flightsInfoSiteViewModel = flightsInfoSiteViewModel;
            this.$navHostController = c33721b0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(FlightsInfoSiteViewModel flightsInfoSiteViewModel, AbstractC81561a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            flightsInfoSiteViewModel.manageViewState(it);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1826873816, i14, -1, "com.expedia.flights.flightsInfoSite.navigation.bagDetailsScreen.<anonymous> (FlightsInfoSiteNavigation.kt:201)");
            }
            interfaceC3048a.mo12271u(1202900579);
            C33721b0 c33721b0 = this.$navHostController;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = c33721b0.m100308y(FlightsInfoSiteScreen.FlightsInfoSiteParentScreen.INSTANCE.getRoute()).getViewModelStore();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            C4098h1 c4098h1 = (C4098h1) objMo12199O;
            interfaceC3048a.mo12262r();
            String journeyContinuationId = this.$flightsInfoSiteViewModel.getJourneyContinuationId();
            String upsellOfferToken = this.$flightsInfoSiteViewModel.getUpsellOfferToken();
            String tripType = this.$flightsInfoSiteViewModel.getTripType();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "BagDetailsScreen");
            interfaceC3048a.mo12271u(1202917575);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$flightsInfoSiteViewModel);
            final FlightsInfoSiteViewModel flightsInfoSiteViewModel = this.$flightsInfoSiteViewModel;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.flights.flightsInfoSite.navigation.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightsInfoSiteNavigationKt.C144851.invoke$lambda$2$lambda$1(flightsInfoSiteViewModel, (AbstractC81561a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C86765z0.m272327K(journeyContinuationId, upsellOfferToken, tripType, c4098h1, modifierM15206a, (Function1) objMo12199O2, interfaceC3048a, 24576, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: FlightsInfoSiteNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt$flightInfoScreen$1 */
    public static final class C144861 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C4095g1.c $flightViewModelFactory;
        final /* synthetic */ C24064h $flightsActionHandler;
        final /* synthetic */ FlightsInfoSiteViewModel $flightsInfoSiteViewModel;
        final /* synthetic */ C33721b0 $navHostController;

        public C144861(FlightsInfoSiteViewModel flightsInfoSiteViewModel, C24064h c24064h, C33721b0 c33721b0, C4095g1.c cVar) {
            this.$flightsInfoSiteViewModel = flightsInfoSiteViewModel;
            this.$flightsActionHandler = c24064h;
            this.$navHostController = c33721b0;
            this.$flightViewModelFactory = cVar;
        }

        private static final FlightInfoSiteDetailsStepInputParams invoke$lambda$0(InterfaceC53426d3<FlightInfoSiteDetailsStepInputParams> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        private static final mc1 invoke$lambda$1(InterfaceC53426d3<? extends mc1> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(FlightsInfoSiteViewModel flightsInfoSiteViewModel) {
            FlightsInfoSiteViewModel.displayErrorScreen$default(flightsInfoSiteViewModel, true, null, 2, null);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$7$lambda$6(FlightsInfoSiteViewModel flightsInfoSiteViewModel, AbstractC81561a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            flightsInfoSiteViewModel.manageViewState(it);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(277004133, i14, -1, "com.expedia.flights.flightsInfoSite.navigation.flightInfoScreen.<anonymous> (FlightsInfoSiteNavigation.kt:93)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(this.$flightsInfoSiteViewModel.getRefreshPageContent(), null, interfaceC3048a, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(this.$flightsInfoSiteViewModel.getPrefetchNextStep(), mc1.f195660k, null, interfaceC3048a, 48, 2);
            interfaceC3048a.mo12271u(1197589829);
            mc1 mc1VarInvoke$lambda$1 = invoke$lambda$1(interfaceC53426d3M167614a);
            C33721b0 c33721b0 = this.$navHostController;
            C4095g1.c cVar = this.$flightViewModelFactory;
            FlightsInfoSiteViewModel flightsInfoSiteViewModel = this.$flightsInfoSiteViewModel;
            interfaceC3048a.mo12271u(1197590749);
            if (mc1VarInvoke$lambda$1 == mc1.f195659j) {
                KClass kClassM123839c = Reflection.m123839c(AbstractC26353g0.class);
                interfaceC3048a.mo12271u(-581285120);
                boolean zMo12268t = interfaceC3048a.mo12268t(flightsInfoSiteViewModel);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new FlightsInfoSiteNavigationKt$flightInfoScreen$1$1$1$1(flightsInfoSiteViewModel, null);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                FlightsInfoSiteNavigationKt.LazyStepPrefetcher(c33721b0, kClassM123839c, cVar, (Function2) objMo12199O, interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "FlightDetailsScreen");
            FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParamsInvoke$lambda$0 = invoke$lambda$0(interfaceC53426d3M167615b);
            if (flightInfoSiteDetailsStepInputParamsInvoke$lambda$0 == null) {
                flightInfoSiteDetailsStepInputParamsInvoke$lambda$0 = this.$flightsInfoSiteViewModel.getFlightInfoSiteDetailsStepInputParams(false);
            }
            InterfaceC5625s0<AbstractC42983t> flightsInfoSiteDetailsUiState = this.$flightsInfoSiteViewModel.getFlightsInfoSiteDetailsUiState();
            String tripType = this.$flightsInfoSiteViewModel.getTripType();
            InterfaceC5625s0<FlightInfoSiteDetailsStepInputParams> refreshPageContent = this.$flightsInfoSiteViewModel.getRefreshPageContent();
            C24064h c24064h = this.$flightsActionHandler;
            interfaceC3048a.mo12271u(1197631326);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$flightsInfoSiteViewModel);
            final FlightsInfoSiteViewModel flightsInfoSiteViewModel2 = this.$flightsInfoSiteViewModel;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.flights.flightsInfoSite.navigation.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightsInfoSiteNavigationKt.C144861.invoke$lambda$5$lambda$4(flightsInfoSiteViewModel2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1197637771);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.$flightsInfoSiteViewModel);
            final FlightsInfoSiteViewModel flightsInfoSiteViewModel3 = this.$flightsInfoSiteViewModel;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: com.expedia.flights.flightsInfoSite.navigation.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightsInfoSiteNavigationKt.C144861.invoke$lambda$7$lambda$6(flightsInfoSiteViewModel3, (AbstractC81561a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C42973j.m135530j(flightsInfoSiteDetailsUiState, flightInfoSiteDetailsStepInputParamsInvoke$lambda$0, c24064h, null, refreshPageContent, modifierM15206a, function0, tripType, (Function1) objMo12199O3, interfaceC3048a, (FlightInfoSiteDetailsStepInputParams.f149615g << 3) | 196608 | (C24064h.f84918e << 6), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: FlightsInfoSiteNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt$seatDetailsScreen$1 */
    public static final class C144871 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ C4095g1.c $flightViewModelFactory;
        final /* synthetic */ FlightsInfoSiteViewModel $flightsInfoSiteViewModel;
        final /* synthetic */ C33721b0 $navHostController;

        public C144871(FlightsInfoSiteViewModel flightsInfoSiteViewModel, C33721b0 c33721b0, C4095g1.c cVar) {
            this.$flightsInfoSiteViewModel = flightsInfoSiteViewModel;
            this.$navHostController = c33721b0;
            this.$flightViewModelFactory = cVar;
        }

        private static final mc1 invoke$lambda$2(InterfaceC53426d3<? extends mc1> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$6$lambda$5(FlightsInfoSiteViewModel flightsInfoSiteViewModel, AbstractC81561a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            flightsInfoSiteViewModel.manageViewState(it);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1894118045, i14, -1, "com.expedia.flights.flightsInfoSite.navigation.seatDetailsScreen.<anonymous> (FlightsInfoSiteNavigation.kt:149)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048a.mo12271u(-336163491);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$flightsInfoSiteViewModel);
            FlightsInfoSiteViewModel flightsInfoSiteViewModel = this.$flightsInfoSiteViewModel;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new FlightsInfoSiteNavigationKt$seatDetailsScreen$1$1$1(flightsInfoSiteViewModel, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048a, 6);
            interfaceC3048a.mo12271u(-336160190);
            C33721b0 c33721b0 = this.$navHostController;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = c33721b0.m100308y(FlightsInfoSiteScreen.FlightsInfoSiteParentScreen.INSTANCE.getRoute()).getViewModelStore();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            C4098h1 c4098h1 = (C4098h1) objMo12199O2;
            interfaceC3048a.mo12262r();
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            InterfaceC53426d3 interfaceC53426d3M167614a = C53493s2.m167614a(this.$flightsInfoSiteViewModel.getPrefetchNextStep(), mc1.f195660k, null, interfaceC3048a2, 48, 2);
            interfaceC3048a2.mo12271u(-336150310);
            mc1 mc1VarInvoke$lambda$2 = invoke$lambda$2(interfaceC53426d3M167614a);
            C33721b0 c33721b02 = this.$navHostController;
            C4095g1.c cVar = this.$flightViewModelFactory;
            FlightsInfoSiteViewModel flightsInfoSiteViewModel2 = this.$flightsInfoSiteViewModel;
            interfaceC3048a2.mo12271u(-336149390);
            if (mc1VarInvoke$lambda$2 == mc1.f195656g) {
                KClass kClassM123839c = Reflection.m123839c(AbstractC86722e.class);
                interfaceC3048a2.mo12271u(-1864288809);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(flightsInfoSiteViewModel2);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new FlightsInfoSiteNavigationKt$seatDetailsScreen$1$2$1$1(flightsInfoSiteViewModel2, null);
                    interfaceC3048a2.mo12187I(objMo12199O3);
                }
                interfaceC3048a2.mo12262r();
                FlightsInfoSiteNavigationKt.LazyStepPrefetcher(c33721b02, kClassM123839c, cVar, (Function2) objMo12199O3, interfaceC3048a2, 0);
                interfaceC3048a2 = interfaceC3048a2;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SeatDetailsScreen");
            String journeyContinuationId = this.$flightsInfoSiteViewModel.getJourneyContinuationId();
            String upsellOfferToken = this.$flightsInfoSiteViewModel.getUpsellOfferToken();
            String tripType = this.$flightsInfoSiteViewModel.getTripType();
            interfaceC3048a2.mo12271u(-336112730);
            boolean zMo12268t3 = interfaceC3048a2.mo12268t(this.$flightsInfoSiteViewModel);
            final FlightsInfoSiteViewModel flightsInfoSiteViewModel3 = this.$flightsInfoSiteViewModel;
            Object objMo12199O4 = interfaceC3048a2.mo12199O();
            if (zMo12268t3 || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: com.expedia.flights.flightsInfoSite.navigation.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightsInfoSiteNavigationKt.C144871.invoke$lambda$6$lambda$5(flightsInfoSiteViewModel3, (AbstractC81561a) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O4);
            }
            interfaceC3048a2.mo12262r();
            C26365m0.m78354h(journeyContinuationId, upsellOfferToken, c4098h1, modifierM15206a, tripType, (Function1) objMo12199O4, interfaceC3048a2, 3072, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void FlightsInfoSiteNavHost(@NotNull final C33721b0 navHostController, @NotNull final C24064h flightsActionHandler, @NotNull final FlightsInfoSiteViewModel flightsInfoSiteViewModel, @NotNull final Modifier modifier, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> backPressHandler, @NotNull final C4095g1.c flightViewModelFactory, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(navHostController, "navHostController");
        Intrinsics.checkNotNullParameter(flightsActionHandler, "flightsActionHandler");
        Intrinsics.checkNotNullParameter(flightsInfoSiteViewModel, "flightsInfoSiteViewModel");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(backPressHandler, "backPressHandler");
        Intrinsics.checkNotNullParameter(flightViewModelFactory, "flightViewModelFactory");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(514950417);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(navHostController) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(flightsActionHandler) : interfaceC3048aMo12172C.mo12203Q(flightsActionHandler) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(flightsInfoSiteViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(backPressHandler) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(flightViewModelFactory) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(514950417, i15, -1, "com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavHost (FlightsInfoSiteNavigation.kt:48)");
            }
            backPressHandler.invoke(interfaceC3048aMo12172C, Integer.valueOf((i15 >> 12) & 14));
            String route = FlightsInfoSiteScreen.FlightDetailsScreen.INSTANCE.getRoute();
            String route2 = FlightsInfoSiteScreen.FlightsInfoSiteParentScreen.INSTANCE.getRoute();
            interfaceC3048aMo12172C.mo12271u(-1951537595);
            boolean z14 = false;
            boolean z15 = (i15 & 896) == 256;
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(flightsActionHandler))) {
                z14 = true;
            }
            boolean zMo12203Q = z15 | z14 | interfaceC3048aMo12172C.mo12203Q(flightViewModelFactory) | interfaceC3048aMo12172C.mo12203Q(navHostController);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.flights.flightsInfoSite.navigation.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightsInfoSiteNavigationKt.FlightsInfoSiteNavHost$lambda$1$lambda$0(flightsInfoSiteViewModel, flightsActionHandler, flightViewModelFactory, navHostController, (C33756y) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C36209k.m108300b(navHostController, route, modifier, route2, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.navigation.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsInfoSiteNavigationKt.FlightsInfoSiteNavHost$lambda$2(navHostController, flightsActionHandler, flightsInfoSiteViewModel, modifier, backPressHandler, flightViewModelFactory, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteNavHost$lambda$1$lambda$0(FlightsInfoSiteViewModel flightsInfoSiteViewModel, C24064h c24064h, C4095g1.c cVar, C33721b0 c33721b0, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        flightInfoScreen(NavHost, flightsInfoSiteViewModel, c24064h, cVar, c33721b0);
        seatDetailsScreen(NavHost, flightsInfoSiteViewModel, c33721b0, cVar);
        bagDetailsScreen(NavHost, flightsInfoSiteViewModel, c33721b0);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FlightsInfoSiteNavHost$lambda$2(C33721b0 c33721b0, C24064h c24064h, FlightsInfoSiteViewModel flightsInfoSiteViewModel, Modifier modifier, Function2 function2, C4095g1.c cVar, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        FlightsInfoSiteNavHost(c33721b0, c24064h, flightsInfoSiteViewModel, modifier, function2, cVar, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"UnrememberedGetBackStackEntry"})
    public static final <T extends AbstractC4086d1> void LazyStepPrefetcher(final C33721b0 c33721b0, final KClass<T> kClass, C4095g1.c cVar, final Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C4095g1.c cVar2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2032670897);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c33721b0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(kClass) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(cVar) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            cVar2 = cVar;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2032670897, i15, -1, "com.expedia.flights.flightsInfoSite.navigation.LazyStepPrefetcher (FlightsInfoSiteNavigation.kt:247)");
            }
            interfaceC3048aMo12172C.mo12271u(-844165461);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = c33721b0.m100308y(FlightsInfoSiteScreen.FlightsInfoSiteParentScreen.INSTANCE.getRoute());
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(JvmClassMappingKt.m123762b(kClass), (C33744n) objMo12199O, null, cVar, null, interfaceC3048aMo12172C, (i15 << 3) & 7168, 20);
            cVar2 = cVar;
            interfaceC3048aMo12172C.mo12271u(-844155584);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(function2) | interfaceC3048aMo12172C.mo12203Q(abstractC4086d1M258241d);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new FlightsInfoSiteNavigationKt$LazyStepPrefetcher$1$1(function2, abstractC4086d1M258241d, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(abstractC4086d1M258241d, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.flightsInfoSite.navigation.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightsInfoSiteNavigationKt.LazyStepPrefetcher$lambda$5(c33721b0, kClass, cVar2, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LazyStepPrefetcher$lambda$5(C33721b0 c33721b0, KClass kClass, C4095g1.c cVar, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LazyStepPrefetcher(c33721b0, kClass, cVar, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @SuppressLint({"UnrememberedGetBackStackEntry"})
    private static final void bagDetailsScreen(C33756y c33756y, FlightsInfoSiteViewModel flightsInfoSiteViewModel, C33721b0 c33721b0) {
        C36207i.m108290b(c33756y, FlightsInfoSiteScreen.BagDetailsScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(-1826873816, true, new C144851(flightsInfoSiteViewModel, c33721b0)), 6, null);
    }

    private static final void flightInfoScreen(C33756y c33756y, FlightsInfoSiteViewModel flightsInfoSiteViewModel, C24064h c24064h, C4095g1.c cVar, C33721b0 c33721b0) {
        C36207i.m108290b(c33756y, FlightsInfoSiteScreen.FlightDetailsScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(277004133, true, new C144861(flightsInfoSiteViewModel, c24064h, c33721b0, cVar)), 6, null);
    }

    public static final void navigateToBagDetailsScreen(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        C33747p.m100233b0(c33721b0, FlightsInfoSiteScreen.BagDetailsScreen.INSTANCE.getRoute(), null, null, 6, null);
    }

    public static final void navigateToSeatDetailsScreen(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        C33747p.m100233b0(c33721b0, FlightsInfoSiteScreen.SeatDetailsScreen.INSTANCE.getRoute(), null, null, 6, null);
    }

    @SuppressLint({"UnrememberedGetBackStackEntry"})
    private static final void seatDetailsScreen(C33756y c33756y, FlightsInfoSiteViewModel flightsInfoSiteViewModel, C33721b0 c33721b0, C4095g1.c cVar) {
        C36207i.m108290b(c33756y, FlightsInfoSiteScreen.SeatDetailsScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(1894118045, true, new C144871(flightsInfoSiteViewModel, c33721b0, cVar)), 6, null);
    }
}
