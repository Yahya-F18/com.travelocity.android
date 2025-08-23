package com.expedia.flights.flightsInfoSite.presentation;

import android.content.Context;
import androidx.compose.material.C2749h3;
import androidx.view.C4151y;
import androidx.view.InterfaceC4149x;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import com.expedia.flights.flightsInfoSite.navigation.FlightsInfoSiteNavigationKt;
import com.expedia.flights.flightsInfoSite.presentation.FlightsNavigationActions;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import du3.C23268a;
import e52.C24080m0;
import e52.InterfaceC24057e1;
import kotlin.InterfaceC53426d3;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.mc1;
import x42.AbstractC81561a;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsInfoSiteFragment.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
@DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1", m123675f = "FlightsInfoSiteFragment.kt", m123676l = {285}, m123677m = "invokeSuspend")
/* loaded from: classes5.dex */
public final class FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ InterfaceC53426d3<InterfaceC5605i0<FlightsNavigationActions>> $flightsNavigationActions$delegate;
    final /* synthetic */ C2749h3 $snackbarHostState;
    int label;
    final /* synthetic */ FlightsInfoSiteFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1(InterfaceC53426d3<? extends InterfaceC5605i0<? extends FlightsNavigationActions>> interfaceC53426d3, FlightsInfoSiteFragment flightsInfoSiteFragment, Context context, C2749h3 c2749h3, Continuation<? super FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1> continuation) {
        super(2, continuation);
        this.$flightsNavigationActions$delegate = interfaceC53426d3;
        this.this$0 = flightsInfoSiteFragment;
        this.$context = context;
        this.$snackbarHostState = c2749h3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1(this.$flightsNavigationActions$delegate, this.this$0, this.$context, this.$snackbarHostState, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objM68194g = C23268a.m68194g();
        int i14 = this.label;
        if (i14 == 0) {
            ResultKt.m122984b(obj);
            InterfaceC5605i0 interfaceC5605i0FlightsInfoSiteActions$lambda$12 = FlightsInfoSiteFragment.FlightsInfoSiteActions$lambda$12(this.$flightsNavigationActions$delegate);
            final FlightsInfoSiteFragment flightsInfoSiteFragment = this.this$0;
            final Context context = this.$context;
            final C2749h3 c2749h3 = this.$snackbarHostState;
            InterfaceC5606j interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1.1

                /* compiled from: FlightsInfoSiteFragment.kt */
                @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
                @DebugMetadata(m123674c = "com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1$1$1", m123675f = "FlightsInfoSiteFragment.kt", m123676l = {289}, m123677m = "invokeSuspend")
                /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1$1$1, reason: invalid class name */
                public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
                    final /* synthetic */ FlightsNavigationActions $actions;
                    final /* synthetic */ C2749h3 $snackbarHostState;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public AnonymousClass1(C2749h3 c2749h3, FlightsNavigationActions flightsNavigationActions, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$snackbarHostState = c2749h3;
                        this.$actions = flightsNavigationActions;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$snackbarHostState, this.$actions, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        Object objM68194g = C23268a.m68194g();
                        int i14 = this.label;
                        if (i14 == 0) {
                            ResultKt.m122984b(obj);
                            C2749h3 c2749h3 = this.$snackbarHostState;
                            String text = ((FlightsNavigationActions.ShowFlightsActionToast) this.$actions).getData().getText();
                            this.label = 1;
                            if (C2749h3.m10859e(c2749h3, text, null, null, this, 6, null) == objM68194g) {
                                return objM68194g;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.m122984b(obj);
                        }
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                    }
                }

                /* compiled from: FlightsInfoSiteFragment.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                /* renamed from: com.expedia.flights.flightsInfoSite.presentation.FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1$1$WhenMappings */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[mc1.values().length];
                        try {
                            iArr[mc1.f195659j.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[mc1.f195656g.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                @Override // aw3.InterfaceC5606j
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((FlightsNavigationActions) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(FlightsNavigationActions flightsNavigationActions, Continuation<? super Unit> continuation) {
                    FlightsNavigationSource flightsNavigationSource = null;
                    if (flightsNavigationActions instanceof FlightsNavigationActions.ShowFlightsActionToast) {
                        InterfaceC4149x viewLifecycleOwner = flightsInfoSiteFragment.getViewLifecycleOwner();
                        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                        C84086k.m264625d(C4151y.m18797a(viewLifecycleOwner), null, null, new AnonymousClass1(c2749h3, flightsNavigationActions, null), 3, null);
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToWebCKO) {
                        FlightsNavigationSource flightsNavigationSource2 = flightsInfoSiteFragment.flightsNavigationSource;
                        if (flightsNavigationSource2 == null) {
                            Intrinsics.m123828w("flightsNavigationSource");
                        } else {
                            flightsNavigationSource = flightsNavigationSource2;
                        }
                        flightsNavigationSource.navigateToWebCKO(((FlightsNavigationActions.NavigateToWebCKO) flightsNavigationActions).getUrl());
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToLearnMoreDialog) {
                        flightsInfoSiteFragment.getInsurtechQueryDialogViewModel().m186884q3();
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToNextStep) {
                        int i15 = WhenMappings.$EnumSwitchMapping$0[((FlightsNavigationActions.NavigateToNextStep) flightsNavigationActions).getNextStep().ordinal()];
                        if (i15 == 1) {
                            FlightsInfoSiteNavigationKt.navigateToSeatDetailsScreen(flightsInfoSiteFragment.getNavController());
                        } else if (i15 == 2) {
                            FlightsInfoSiteNavigationKt.navigateToBagDetailsScreen(flightsInfoSiteFragment.getNavController());
                        }
                        flightsInfoSiteFragment.getFlightsInfoSiteViewModel().manageViewState(AbstractC81561a.c.f337145a);
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToPricePresentationDialog) {
                        C24080m0.f85030a.m70971d(((FlightsNavigationActions.NavigateToPricePresentationDialog) flightsNavigationActions).getPriceSummaryDialogId(), flightsInfoSiteFragment.getDialogStateProvider().getDialogState());
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.DisplayDetailsAndFare) {
                        FlightsNavigationActions.DisplayDetailsAndFare displayDetailsAndFare = (FlightsNavigationActions.DisplayDetailsAndFare) flightsNavigationActions;
                        flightsInfoSiteFragment.displayDetailsAndFares(displayDetailsAndFare.getLegIndex(), displayDetailsAndFare.getDetailsAndFaresPresentation(), displayDetailsAndFare.getFareScrollIndex(), displayDetailsAndFare.getSelectedTokensInput());
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.OpenLinkLauncher) {
                        InterfaceC24057e1.a.m70876a(flightsInfoSiteFragment.getFlightsLinkLauncher(), context, ((FlightsNavigationActions.OpenLinkLauncher) flightsNavigationActions).getUrl(), false, true, 4, null);
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToFSRFromPackageFlow) {
                        FlightsNavigationSource flightsNavigationSource3 = flightsInfoSiteFragment.flightsNavigationSource;
                        if (flightsNavigationSource3 == null) {
                            Intrinsics.m123828w("flightsNavigationSource");
                        } else {
                            flightsNavigationSource = flightsNavigationSource3;
                        }
                        flightsNavigationSource.handleChangeAction(((FlightsNavigationActions.NavigateToFSRFromPackageFlow) flightsNavigationActions).getAction());
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToFSRWithObidPresent) {
                        FlightsNavigationSource flightsNavigationSource4 = flightsInfoSiteFragment.flightsNavigationSource;
                        if (flightsNavigationSource4 == null) {
                            Intrinsics.m123828w("flightsNavigationSource");
                        } else {
                            flightsNavigationSource = flightsNavigationSource4;
                        }
                        flightsNavigationSource.navigateToSearch();
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToFSRWithMetaLink) {
                        FlightsNavigationSource flightsNavigationSource5 = flightsInfoSiteFragment.flightsNavigationSource;
                        if (flightsNavigationSource5 == null) {
                            Intrinsics.m123828w("flightsNavigationSource");
                        } else {
                            flightsNavigationSource = flightsNavigationSource5;
                        }
                        flightsNavigationSource.handleChangeFlightForNFISMetaDeepLink(((FlightsNavigationActions.NavigateToFSRWithMetaLink) flightsNavigationActions).getLegNumber());
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToFSROnChangeFlight) {
                        FlightsNavigationSource flightsNavigationSource6 = flightsInfoSiteFragment.flightsNavigationSource;
                        if (flightsNavigationSource6 == null) {
                            Intrinsics.m123828w("flightsNavigationSource");
                        } else {
                            flightsNavigationSource = flightsNavigationSource6;
                        }
                        flightsNavigationSource.handleChangeFlight(((FlightsNavigationActions.NavigateToFSROnChangeFlight) flightsNavigationActions).getLegNumber());
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.ShowSkipToCheckoutDialog) {
                        C24080m0.f85030a.m70970c(((FlightsNavigationActions.ShowSkipToCheckoutDialog) flightsNavigationActions).getSkipToCheckoutDialogId(), flightsInfoSiteFragment.getDialogStateProvider().getDialogState());
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateToFlightDetails) {
                        FlightsNavigationSource flightsNavigationSource7 = flightsInfoSiteFragment.flightsNavigationSource;
                        if (flightsNavigationSource7 == null) {
                            Intrinsics.m123828w("flightsNavigationSource");
                        } else {
                            flightsNavigationSource = flightsNavigationSource7;
                        }
                        FlightsNavigationActions.NavigateToFlightDetails navigateToFlightDetails = (FlightsNavigationActions.NavigateToFlightDetails) flightsNavigationActions;
                        flightsNavigationSource.navigateFromFlightsInfoSiteToDetailFragment(flightsInfoSiteFragment.getFlightsInfoSiteViewModel().getSelectedFareData(), navigateToFlightDetails.getFlightDetailsSheetData().getToolbarData(), flightsInfoSiteFragment.getFlightsInfoSiteViewModel().getTripType(), navigateToFlightDetails.getFlightDetailsSheetData().getSelectedId());
                    } else if (flightsNavigationActions instanceof FlightsNavigationActions.NavigateBackFromError) {
                        FlightsNavigationSource flightsNavigationSource8 = flightsInfoSiteFragment.flightsNavigationSource;
                        if (flightsNavigationSource8 == null) {
                            Intrinsics.m123828w("flightsNavigationSource");
                        } else {
                            flightsNavigationSource = flightsNavigationSource8;
                        }
                        flightsNavigationSource.navigateToFSRWithLegNumber(0);
                    }
                    return Unit.f159932a;
                }
            };
            this.label = 1;
            if (interfaceC5605i0FlightsInfoSiteActions$lambda$12.collect(interfaceC5606j, this) == objM68194g) {
                return objM68194g;
            }
        } else {
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
        return ((FlightsInfoSiteFragment$FlightsInfoSiteActions$1$1) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
    }
}
