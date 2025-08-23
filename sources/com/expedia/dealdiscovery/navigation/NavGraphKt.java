package com.expedia.dealdiscovery.navigation;

import androidx.compose.foundation.C1882e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.C4135s0;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.dealdiscovery.navigation.NavGraphKt;
import com.expedia.dealdiscovery.navigation.Screen;
import com.expedia.dealdiscovery.presentation.viewmodel.DealDestinationViewModel;
import com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel;
import com.expediagroup.egds.tokens.C18516a;
import dx1.AbstractC23620d;
import dx1.C23616b;
import dx1.C23618c;
import dx1.C23637l0;
import dx1.C23644s;
import hz2.C33416e;
import jx1.AbstractC38409a;
import kotlin.C33721b0;
import kotlin.C33727e0;
import kotlin.C33744n;
import kotlin.C33752u;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nx1.C56389n;
import nx1.C56390o;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p595s4.C67895a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;

/* compiled from: NavGraph.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u001aY\u0010\f\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u000f\u001a\u00020\u0007*\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0013\u001a\u00020\u0007*\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a#\u0010\u0015\u001a\u00020\u0007*\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001aW\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\tH\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001d\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Li7/b0;", "navController", "Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel;", "viewmodel", "", "startDestination", "Lkotlin/Function1;", "", "navigateToFlightListing", "Lkotlin/Function0;", "navigateToLogin", "navigateToNotificationSettings", "DealDiscoveryNavHost", "(Li7/b0;Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Li7/y;", "allDealsScreen", "(Li7/y;Li7/b0;Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel;Lkotlin/jvm/functions/Function1;)V", "Ldx1/d;", "onAction", "dealDestinationScreen", "(Li7/y;Lkotlin/jvm/functions/Function1;)V", "dealSearchFormScreen", "(Li7/y;Li7/b0;Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel;)V", "action", "handleDealDestinationAction", "(Ldx1/d;Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel;Li7/b0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "navigateToDealSearchForm", "(Li7/b0;)V", "destinationArguments", "navigateToDealDestination", "(Li7/b0;Ljava/lang/String;)V", "deal-discovery_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class NavGraphKt {
    /* JADX WARN: Removed duplicated region for block: B:102:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void DealDiscoveryNavHost(@org.jetbrains.annotations.NotNull final kotlin.C33721b0 r16, @org.jetbrains.annotations.NotNull final com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel r17, java.lang.String r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.dealdiscovery.navigation.NavGraphKt.DealDiscoveryNavHost(i7.b0, com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DealDiscoveryNavHost$lambda$2$lambda$1(final C33721b0 c33721b0, final DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, final Function1 function1, final Function0 function0, final Function0 function02, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        allDealsScreen(NavHost, c33721b0, dealDiscoveryActivityViewModel, function1);
        dealDestinationScreen(NavHost, new Function1() { // from class: com.expedia.dealdiscovery.navigation.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavGraphKt.DealDiscoveryNavHost$lambda$2$lambda$1$lambda$0(dealDiscoveryActivityViewModel, c33721b0, function1, function0, function02, (AbstractC23620d) obj);
            }
        });
        dealSearchFormScreen(NavHost, c33721b0, dealDiscoveryActivityViewModel);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DealDiscoveryNavHost$lambda$2$lambda$1$lambda$0(DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, C33721b0 c33721b0, Function1 function1, Function0 function0, Function0 function02, AbstractC23620d action) {
        Intrinsics.checkNotNullParameter(action, "action");
        handleDealDestinationAction(action, dealDiscoveryActivityViewModel, c33721b0, function1, function0, function02);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit DealDiscoveryNavHost$lambda$3(C33721b0 c33721b0, DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, String str, Function1 function1, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        DealDiscoveryNavHost(c33721b0, dealDiscoveryActivityViewModel, str, function1, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    private static final void allDealsScreen(C33756y c33756y, final C33721b0 c33721b0, final DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, final Function1<? super String, Unit> function1) {
        C36207i.m108290b(c33756y, Screen.AllDealsScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(-1063056138, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.navigation.NavGraphKt.allDealsScreen.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1063056138, i14, -1, "com.expedia.dealdiscovery.navigation.allDealsScreen.<anonymous> (NavGraph.kt:62)");
                }
                C33416e c33416e = C33416e.f126056a;
                final DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel2 = dealDiscoveryActivityViewModel;
                final C33721b0 c33721b02 = c33721b0;
                final Function1<String, Unit> function12 = function1;
                c33416e.m99020b(C76975c.m241308e(1393494606, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.navigation.NavGraphKt.allDealsScreen.1.1

                    /* compiled from: NavGraph.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.dealdiscovery.navigation.NavGraphKt$allDealsScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894421 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ C33721b0 $navController;
                        final /* synthetic */ Function1<String, Unit> $navigateToFlightListing;
                        final /* synthetic */ DealDiscoveryActivityViewModel $viewmodel;

                        /* JADX WARN: Multi-variable type inference failed */
                        public C894421(C33721b0 c33721b0, DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, Function1<? super String, Unit> function1) {
                            this.$navController = c33721b0;
                            this.$viewmodel = dealDiscoveryActivityViewModel;
                            this.$navigateToFlightListing = function1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$2$lambda$1(C33721b0 c33721b0, Function1 function1, DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, AbstractC23620d it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (it instanceof AbstractC23620d.f) {
                                NavGraphKt.navigateToDealSearchForm(c33721b0);
                            } else if (it instanceof AbstractC23620d.NavigateToFlightSearchResult) {
                                function1.invoke(((AbstractC23620d.NavigateToFlightSearchResult) it).getDeeplinkUrl());
                            } else if (it instanceof AbstractC23620d.NavigateToDealDestination) {
                                dealDiscoveryActivityViewModel.launchDealDestinationWithUrl(((AbstractC23620d.NavigateToDealDestination) it).getDeeplinkUrl());
                            } else if (it instanceof AbstractC23620d.ApplyDealFilters) {
                                dealDiscoveryActivityViewModel.persistFilters(((AbstractC23620d.ApplyDealFilters) it).m69470a());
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
                                C3049b.m12472S(116900922, i14, -1, "com.expedia.dealdiscovery.navigation.allDealsScreen.<anonymous>.<anonymous>.<anonymous> (NavGraph.kt:65)");
                            }
                            C33744n c33744nM100249A = this.$navController.m100249A();
                            interfaceC3048a.mo12271u(-966569660);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12203Q(this.$viewmodel);
                            C33721b0 c33721b0 = this.$navController;
                            DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel = this.$viewmodel;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new NavGraphKt$allDealsScreen$1$1$1$1$1(c33721b0, dealDiscoveryActivityViewModel, null);
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C90423g0.m167427g(c33744nM100249A, (Function2) objMo12199O, interfaceC3048a, 0);
                            C23618c listingUiModel = this.$viewmodel.getListingUiModel();
                            Modifier modifierM6778d = C1882e.m6778d(C3519q2.m15206a(Modifier.INSTANCE, "DealListingScreen"), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null);
                            interfaceC3048a.mo12271u(-966539423);
                            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.$navController) | interfaceC3048a.mo12268t(this.$navigateToFlightListing) | interfaceC3048a.mo12203Q(this.$viewmodel);
                            final C33721b0 c33721b02 = this.$navController;
                            final Function1<String, Unit> function1 = this.$navigateToFlightListing;
                            final DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel2 = this.$viewmodel;
                            Object objMo12199O2 = interfaceC3048a.mo12199O();
                            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O2 = new Function1() { // from class: com.expedia.dealdiscovery.navigation.f
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NavGraphKt.C142801.AnonymousClass1.C894421.invoke$lambda$2$lambda$1(c33721b02, function1, dealDiscoveryActivityViewModel2, (AbstractC23620d) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O2);
                            }
                            Function1 function12 = (Function1) objMo12199O2;
                            interfaceC3048a.mo12262r();
                            interfaceC3048a.mo12271u(-966510342);
                            Object objMo12199O3 = interfaceC3048a.mo12199O();
                            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O3 = new Function0() { // from class: com.expedia.dealdiscovery.navigation.g
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.f159932a;
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O3);
                            }
                            interfaceC3048a.mo12262r();
                            C23644s.m69530u(listingUiModel, modifierM6778d, function12, (Function0) objMo12199O3, interfaceC3048a, C23618c.f82690h | 3072, 0);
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

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(1393494606, i15, -1, "com.expedia.dealdiscovery.navigation.allDealsScreen.<anonymous>.<anonymous> (NavGraph.kt:63)");
                        }
                        C66903q.m209707F(dealDiscoveryActivityViewModel2.getTrackingProvider(), C76975c.m241308e(116900922, true, new C894421(c33721b02, dealDiscoveryActivityViewModel2, function12), interfaceC3048a2, 54), interfaceC3048a2, 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    private static final void dealDestinationScreen(C33756y c33756y, final Function1<? super AbstractC23620d, Unit> function1) {
        Screen.DealDestinationScreen dealDestinationScreen = Screen.DealDestinationScreen.INSTANCE;
        C36207i.m108290b(c33756y, dealDestinationScreen.getRoute(), dealDestinationScreen.getNavArguments(), null, C76975c.m241306c(-1383188368, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.navigation.NavGraphKt.dealDestinationScreen.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1383188368, i14, -1, "com.expedia.dealdiscovery.navigation.dealDestinationScreen.<anonymous> (NavGraph.kt:118)");
                }
                interfaceC3048a.mo12197N(1890788296);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
                interfaceC3048a.mo12197N(1729797275);
                AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(DealDestinationViewModel.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                final DealDestinationViewModel dealDestinationViewModel = (DealDestinationViewModel) abstractC4086d1M258241d;
                C33416e c33416e = C33416e.f126056a;
                final Function1<AbstractC23620d, Unit> function12 = function1;
                c33416e.m99020b(C76975c.m241308e(-868097080, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.navigation.NavGraphKt.dealDestinationScreen.1.1

                    /* compiled from: NavGraph.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.dealdiscovery.navigation.NavGraphKt$dealDestinationScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894431 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ Function1<AbstractC23620d, Unit> $onAction;
                        final /* synthetic */ DealDestinationViewModel $viewModel;

                        /* JADX WARN: Multi-variable type inference failed */
                        public C894431(DealDestinationViewModel dealDestinationViewModel, Function1<? super AbstractC23620d, Unit> function1) {
                            this.$viewModel = dealDestinationViewModel;
                            this.$onAction = function1;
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
                                C3049b.m12472S(-132086604, i14, -1, "com.expedia.dealdiscovery.navigation.dealDestinationScreen.<anonymous>.<anonymous>.<anonymous> (NavGraph.kt:122)");
                            }
                            C23616b dealDestinationUiModel = this.$viewModel.getDealDestinationUiModel();
                            Modifier modifierM6778d = C1882e.m6778d(C3519q2.m15206a(Modifier.INSTANCE, "DealListingScreen"), C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null);
                            Function1<AbstractC23620d, Unit> function1 = this.$onAction;
                            interfaceC3048a.mo12271u(-1542684892);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function0() { // from class: com.expedia.dealdiscovery.navigation.h
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Unit.f159932a;
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C23637l0.m69493j(dealDestinationUiModel, modifierM6778d, function1, (Function0) objMo12199O, interfaceC3048a, C23616b.f82656g | 3072, 0);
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

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-868097080, i15, -1, "com.expedia.dealdiscovery.navigation.dealDestinationScreen.<anonymous>.<anonymous> (NavGraph.kt:121)");
                        }
                        C66903q.m209707F(dealDestinationViewModel.getTrackingProvider(), C76975c.m241308e(-132086604, true, new C894431(dealDestinationViewModel, function12), interfaceC3048a2, 54), interfaceC3048a2, 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    private static final void dealSearchFormScreen(C33756y c33756y, final C33721b0 c33721b0, final DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel) {
        C36207i.m108290b(c33756y, Screen.DealSearchFormScreen.INSTANCE.getRoute(), null, null, C76975c.m241306c(-1125529387, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.navigation.NavGraphKt.dealSearchFormScreen.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1125529387, i14, -1, "com.expedia.dealdiscovery.navigation.dealSearchFormScreen.<anonymous> (NavGraph.kt:142)");
                }
                C33416e c33416e = C33416e.f126056a;
                final DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel2 = dealDiscoveryActivityViewModel;
                final C33721b0 c33721b02 = c33721b0;
                c33416e.m99020b(C76975c.m241308e(-86363603, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.dealdiscovery.navigation.NavGraphKt.dealSearchFormScreen.1.1

                    /* compiled from: NavGraph.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.dealdiscovery.navigation.NavGraphKt$dealSearchFormScreen$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894441 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ C33721b0 $navController;
                        final /* synthetic */ DealDiscoveryActivityViewModel $viewmodel;

                        public C894441(DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, C33721b0 c33721b0) {
                            this.$viewmodel = dealDiscoveryActivityViewModel;
                            this.$navController = c33721b0;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$1$lambda$0(DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, C33721b0 c33721b0, AbstractC38409a formAction) {
                            Intrinsics.checkNotNullParameter(formAction, "formAction");
                            if (!(formAction instanceof AbstractC38409a.OnSearchButtonClicked)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            dealDiscoveryActivityViewModel.applySearchInput(((AbstractC38409a.OnSearchButtonClicked) formAction).getResultInput());
                            c33721b0.m100283f0();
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
                                C3049b.m12472S(933544473, i14, -1, "com.expedia.dealdiscovery.navigation.dealSearchFormScreen.<anonymous>.<anonymous>.<anonymous> (NavGraph.kt:144)");
                            }
                            C56390o c56390oM69459l = this.$viewmodel.getListingUiModel().getSearchFormUiModel();
                            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "DealSearchFormScreen");
                            interfaceC3048a.mo12271u(1393666716);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$viewmodel) | interfaceC3048a.mo12203Q(this.$navController);
                            final DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel = this.$viewmodel;
                            final C33721b0 c33721b0 = this.$navController;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.dealdiscovery.navigation.i
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return NavGraphKt.C142821.AnonymousClass1.C894441.invoke$lambda$1$lambda$0(dealDiscoveryActivityViewModel, c33721b0, (AbstractC38409a) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C56389n.m175648q(c56390oM69459l, modifierM15206a, (Function1) objMo12199O, interfaceC3048a, C56390o.f223479j | 48, 0);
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

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-86363603, i15, -1, "com.expedia.dealdiscovery.navigation.dealSearchFormScreen.<anonymous>.<anonymous> (NavGraph.kt:143)");
                        }
                        C66903q.m209707F(dealDiscoveryActivityViewModel2.getTrackingProvider(), C76975c.m241308e(933544473, true, new C894441(dealDiscoveryActivityViewModel2, c33721b02), interfaceC3048a2, 54), interfaceC3048a2, 48);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 6, null);
    }

    private static final void handleDealDestinationAction(AbstractC23620d abstractC23620d, DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, C33721b0 c33721b0, Function1<? super String, Unit> function1, Function0<Unit> function0, Function0<Unit> function02) {
        C4135s0 c4135s0M100218i;
        C33752u destination;
        if (Intrinsics.m123810e(abstractC23620d, AbstractC23620d.b.f82730a)) {
            function02.invoke();
            return;
        }
        if (Intrinsics.m123810e(abstractC23620d, AbstractC23620d.h.f82736a)) {
            function0.invoke();
            return;
        }
        if (abstractC23620d instanceof AbstractC23620d.DisplayToast) {
            dealDiscoveryActivityViewModel.showToastMessage(((AbstractC23620d.DisplayToast) abstractC23620d).getMessage());
            return;
        }
        if (abstractC23620d instanceof AbstractC23620d.NavigateToFlightSearchResult) {
            function1.invoke(((AbstractC23620d.NavigateToFlightSearchResult) abstractC23620d).getDeeplinkUrl());
            return;
        }
        if (Intrinsics.m123810e(abstractC23620d, AbstractC23620d.i.f82737a)) {
            dealDiscoveryActivityViewModel.onTrackingSubscriptionChanged();
            return;
        }
        if (!(abstractC23620d instanceof AbstractC23620d.PersistFilters)) {
            if (abstractC23620d instanceof AbstractC23620d.d) {
                c33721b0.m100283f0();
                return;
            }
            return;
        }
        C33744n c33744nM100262I = c33721b0.m100262I();
        if (Intrinsics.m123810e((c33744nM100262I == null || (destination = c33744nM100262I.getDestination()) == null) ? null : destination.getCom.google.android.libraries.places.api.model.PlaceTypes.ROUTE java.lang.String(), ScreenKt.FLIGHT_DEALS_ROUTE)) {
            AbstractC23620d.PersistFilters persistFilters = (AbstractC23620d.PersistFilters) abstractC23620d;
            if (dealDiscoveryActivityViewModel.shouldPersistFilters(persistFilters.m69474a())) {
                dealDiscoveryActivityViewModel.persistFilters(persistFilters.m69474a());
                C33744n c33744nM100262I2 = c33721b0.m100262I();
                if (c33744nM100262I2 == null || (c4135s0M100218i = c33744nM100262I2.m100218i()) == null) {
                    return;
                }
                c4135s0M100218i.m18777l(DealDiscoveryActivityViewModel.KEY_PERSIST_FILTER, Boolean.TRUE);
            }
        }
    }

    public static final void navigateToDealDestination(@NotNull C33721b0 c33721b0, @NotNull String destinationArguments) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        Intrinsics.checkNotNullParameter(destinationArguments, "destinationArguments");
        c33721b0.m100279a0(Screen.DealDestinationScreen.INSTANCE.createRoute(destinationArguments), new Function1() { // from class: com.expedia.dealdiscovery.navigation.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavGraphKt.navigateToDealDestination$lambda$5((C33727e0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToDealDestination$lambda$5(C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.m100089i(true);
        navigate.m100086f(true);
        return Unit.f159932a;
    }

    public static final void navigateToDealSearchForm(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<this>");
        c33721b0.m100279a0(Screen.DealSearchFormScreen.INSTANCE.getRoute(), new Function1() { // from class: com.expedia.dealdiscovery.navigation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NavGraphKt.navigateToDealSearchForm$lambda$4((C33727e0) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit navigateToDealSearchForm$lambda$4(C33727e0 navigate) {
        Intrinsics.checkNotNullParameter(navigate, "$this$navigate");
        navigate.m100089i(true);
        navigate.m100086f(true);
        return Unit.f159932a;
    }
}
