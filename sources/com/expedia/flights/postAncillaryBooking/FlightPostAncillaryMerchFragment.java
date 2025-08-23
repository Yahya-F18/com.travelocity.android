package com.expedia.flights.postAncillaryBooking;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.C4041x;
import androidx.fragment.app.Fragment;
import c32.EnumC7466a;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment;
import com.expedia.flights.rateDetails.ancillary.tracking.FlightsAncillaryTracking;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.dialogState.FlightsDialogStateProvider;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expedia.flights.shared.sharedViewModel.FlightsSharedViewModel;
import e52.AbstractC24049c;
import e52.C24064h;
import e52.C24071j0;
import e52.C24080m0;
import e52.FlightsActionHandlerOnActionData;
import e52.InterfaceC24057e1;
import hr.FlightsMerchHubPriceSummaryQuery;
import hz2.C33416e;
import java.util.Iterator;
import java.util.List;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.FlightTripInfoDataInput;
import md0.FlightsAncillaryCriteriaInput;
import md0.j31;
import n62.C53751f1;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsClickActionFragment;
import p415lq.FlightsDialogFragment;
import p62.PostAncillaryActionsModel;
import p62.PostAncillaryErrorDialogButtonModel;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import q22.AncillaryCardActions;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import xt3.InterfaceC83974a;

/* compiled from: FlightPostAncillaryMerchFragment.kt */
@Metadata(m122959d1 = {"\u0000Ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0003¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u001f\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001c\u001a\u00020\u00042\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010!\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b!\u0010\"J\u0019\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010#\u001a\u00020\u0015H\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0004H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010+\u001a\u00020\u00042\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0019\u0010/\u001a\u00020\u00042\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b/\u00100J+\u00106\u001a\u0002052\u0006\u00102\u001a\u0002012\b\u00104\u001a\u0004\u0018\u0001032\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b6\u00107J!\u00109\u001a\u00020\u00042\u0006\u00108\u001a\u0002052\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u00020\u0004H\u0007¢\u0006\u0004\b;\u0010<R\"\u0010=\u001a\u00020\u000e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010\u0011R\"\u0010B\u001a\u00020\u000e8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bB\u0010>\u001a\u0004\bC\u0010@\"\u0004\bD\u0010\u0011R\"\u0010F\u001a\u00020E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR8\u0010N\u001a$\u0012\u0006\u0012\u0004\u0018\u00010M\u0012\u0004\u0012\u00020\u001f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e0L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR8\u0010P\u001a$\u0012\u0006\u0012\u0004\u0018\u00010M\u0012\u0004\u0012\u00020\u001f\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001e0L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010OR\"\u0010R\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010Y\u001a\u00020X8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R(\u0010a\u001a\b\u0012\u0004\u0012\u00020`0_8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\u001b\u0010l\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\"\u0010n\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010u\u001a\u00020t8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR$\u0010|\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\u0083\u0001\u001a\u00030\u0082\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u0018\u0010\u0085\u0001\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010>¨\u0006\u0086\u0001"}, m122960d2 = {"Lcom/expedia/flights/postAncillaryBooking/FlightPostAncillaryMerchFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "setAncillaryView", "Lp62/c;", "errorButtonData", "Lp62/b;", "postAncillaryLoadingActionsData", "Lmd0/jz0;", "tripInfoData", "CallAncillaryPage", "(Lp62/c;Lp62/b;Lmd0/jz0;Landroidx/compose/runtime/a;II)V", "", "checkoutButtonUri", "checkoutHandler", "(Ljava/lang/String;)V", "observeAncillaryDialogData", "Llq/a5;", "dialog", "Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;", "ancillaryType", "CreateAncillaryCkoDialog", "(Llq/a5;Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;Landroidx/compose/runtime/a;I)V", "", "Llq/f4$a;", "it", "sendCKOClickAnalytics", "(Ljava/util/List;)V", "Ly0/x;", "", "dialogState", "launchDialogForAncillary", "(Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;Ly0/x;)V", "flightsAncillaryType", "Lro/b$e;", "getAncillaryDetails", "(Lcom/expedia/flights/shared/FlightsConstants$FlightsAncillaryType;)Lro/b$e;", "openSeatSelectionPage", "openBagSelectionPage", "Landroid/content/Context;", "context", "onAttach", "(Landroid/content/Context;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "AncillaryPage", "(Landroidx/compose/runtime/a;I)V", "tripId", "Ljava/lang/String;", "getTripId$flights_release", "()Ljava/lang/String;", "setTripId$flights_release", FlightPostAncillaryMerchFragmentKt.FLIGHTS_TRIP_INFO_INPUT, "getFlightsTripInfoInput$flights_release", "setFlightsTripInfoInput$flights_release", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "dialogStateProvider", "Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "getDialogStateProvider", "()Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;", "setDialogStateProvider", "(Lcom/expedia/flights/shared/dialogState/FlightsDialogStateProvider;)V", "Lkotlin/Triple;", "Lmd0/j31;", "seatsDialog", "Lkotlin/Triple;", "baggageDialog", "Le52/e1;", "flightsLinkLauncherImpl", "Le52/e1;", "getFlightsLinkLauncherImpl", "()Le52/e1;", "setFlightsLinkLauncherImpl", "(Le52/e1;)V", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "factory", "Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "getFactory", "()Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;", "setFactory", "(Lcom/expedia/bookings/androidcommon/viewmodel/ViewModelFactory;)V", "Lxt3/a;", "Lcom/expedia/flights/postAncillaryBooking/FlightPostAncillaryViewModelImpl;", "viewModelProvider", "Lxt3/a;", "getViewModelProvider", "()Lxt3/a;", "setViewModelProvider", "(Lxt3/a;)V", "Lcom/expedia/flights/postAncillaryBooking/FlightPostAncillaryViewModel;", "postAncillaryViewModel$delegate", "Lkotlin/Lazy;", "getPostAncillaryViewModel", "()Lcom/expedia/flights/postAncillaryBooking/FlightPostAncillaryViewModel;", "postAncillaryViewModel", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "flightsSharedViewModel", "Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "getFlightsSharedViewModel", "()Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;", "setFlightsSharedViewModel", "(Lcom/expedia/flights/shared/sharedViewModel/FlightsSharedViewModel;)V", "Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "trackingProvider", "Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "getTrackingProvider", "()Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;", "setTrackingProvider", "(Lcom/expedia/flights/rateDetails/ancillary/tracking/FlightsAncillaryTracking;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "navigationSourceProviderFactory", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "getNavigationSourceProviderFactory", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "setNavigationSourceProviderFactory", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;)V", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "navigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "checkoutUri", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightPostAncillaryMerchFragment extends Fragment {
    public static final int $stable = 8;

    @NotNull
    private Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> baggageDialog;

    @NotNull
    private String checkoutUri;

    @NotNull
    private FlightsDialogStateProvider dialogStateProvider = new FlightsDialogStateProvider() { // from class: com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment$dialogStateProvider$1
        private final SnapshotStateMap<String, Boolean> dialogState = C24080m0.f85030a.m70969b();

        @Override // com.expedia.flights.shared.dialogState.FlightsDialogStateProvider
        public SnapshotStateMap<String, Boolean> getDialogState() {
            return this.dialogState;
        }
    };
    public ViewModelFactory factory;
    public InterfaceC24057e1 flightsLinkLauncherImpl;
    public FlightsSharedViewModel flightsSharedViewModel;
    public String flightsTripInfoInput;
    private FlightsNavigationSource navigationSource;
    public FlightsNavigationSourceProviderFactory navigationSourceProviderFactory;

    /* renamed from: postAncillaryViewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy postAncillaryViewModel;

    @NotNull
    private Triple<? extends j31, Boolean, SnapshotStateMap<String, Boolean>> seatsDialog;
    public FlightsAncillaryTracking trackingProvider;
    public String tripId;
    public InterfaceC83974a<FlightPostAncillaryViewModelImpl> viewModelProvider;

    /* compiled from: FlightPostAncillaryMerchFragment.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightsConstants.FlightsAncillaryType.values().length];
            try {
                iArr[FlightsConstants.FlightsAncillaryType.SEAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightsConstants.FlightsAncillaryType.BAG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FlightPostAncillaryMerchFragment() {
        Boolean bool = Boolean.TRUE;
        this.seatsDialog = new Triple<>(null, bool, null);
        this.baggageDialog = new Triple<>(null, bool, null);
        this.postAncillaryViewModel = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.flights.postAncillaryBooking.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightPostAncillaryMerchFragment.postAncillaryViewModel_delegate$lambda$0(this.f51985d);
            }
        });
        this.checkoutUri = "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$11$lambda$10(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.length() > 0) {
            flightPostAncillaryMerchFragment.checkoutUri = it;
            flightPostAncillaryMerchFragment.checkoutHandler(it);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$13$lambda$12(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment) {
        FlightsNavigationSource flightsNavigationSource = flightPostAncillaryMerchFragment.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateFromPostAncillaryToSelf(flightPostAncillaryMerchFragment.getTripId$flights_release());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$15$lambda$14(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        FlightsNavigationSource flightsNavigationSource = flightPostAncillaryMerchFragment.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateToWebCKO(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$17$lambda$16(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, FlightsMerchHubPriceSummaryQuery.PriceSummary priceSummary) {
        flightPostAncillaryMerchFragment.getPostAncillaryViewModel().updateSeatAncillaryCheckOutDialogData(priceSummary != null ? priceSummary.getFlightsPostPriceSummary() : null);
        flightPostAncillaryMerchFragment.observeAncillaryDialogData();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$19$lambda$18(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment) {
        FlightsNavigationSource flightsNavigationSource = flightPostAncillaryMerchFragment.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateFromPostAncillaryToSelf(flightPostAncillaryMerchFragment.getTripId$flights_release());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$20(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightPostAncillaryMerchFragment.AncillaryPage(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$3$lambda$2(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment) {
        flightPostAncillaryMerchFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$5$lambda$4(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment) {
        flightPostAncillaryMerchFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$7$lambda$6(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment) {
        flightPostAncillaryMerchFragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AncillaryPage$lambda$9$lambda$8(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment) {
        C24080m0.f85030a.m70971d(EnumC7466a.f38584e.getRawValue(), flightPostAncillaryMerchFragment.dialogStateProvider.getDialogState());
        return Unit.f159932a;
    }

    private final void CallAncillaryPage(final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, final PostAncillaryActionsModel postAncillaryActionsModel, final FlightTripInfoDataInput flightTripInfoDataInput, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1702906168);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(postAncillaryErrorDialogButtonModel) : interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogButtonModel) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(postAncillaryActionsModel) : interfaceC3048aMo12172C.mo12203Q(postAncillaryActionsModel) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(flightTripInfoDataInput) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(this) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                flightTripInfoDataInput = null;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1702906168, i16, -1, "com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.CallAncillaryPage (FlightPostAncillaryMerchFragment.kt:190)");
            }
            interfaceC3048aMo12172C.mo12271u(746109222);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(getPostAncillaryViewModel().getRefreshAncillaryDataType(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12209T(746111746, ((InterfaceC53449i1) objMo12199O).getValue());
            AppThemeKt.AppTheme(C76975c.m241308e(1463338134, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.CallAncillaryPage.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i18) {
                    if ((i18 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1463338134, i18, -1, "com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.CallAncillaryPage.<anonymous>.<anonymous> (FlightPostAncillaryMerchFragment.kt:193)");
                    }
                    C33416e c33416e = C33416e.f126056a;
                    final FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment = FlightPostAncillaryMerchFragment.this;
                    final FlightTripInfoDataInput flightTripInfoDataInput2 = flightTripInfoDataInput;
                    final PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel2 = postAncillaryErrorDialogButtonModel;
                    final PostAncillaryActionsModel postAncillaryActionsModel2 = postAncillaryActionsModel;
                    c33416e.m99020b(C76975c.m241308e(2003683390, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.CallAncillaryPage.2.1

                        /* compiled from: FlightPostAncillaryMerchFragment.kt */
                        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                        @SourceDebugExtension
                        /* renamed from: com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment$CallAncillaryPage$2$1$1, reason: invalid class name and collision with other inner class name */
                        public static final class C894501 implements Function2<InterfaceC3048a, Integer, Unit> {
                            final /* synthetic */ PostAncillaryErrorDialogButtonModel $errorButtonData;
                            final /* synthetic */ PostAncillaryActionsModel $postAncillaryLoadingActionsData;
                            final /* synthetic */ FlightTripInfoDataInput $tripInfoData;
                            final /* synthetic */ FlightPostAncillaryMerchFragment this$0;

                            public C894501(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, FlightTripInfoDataInput flightTripInfoDataInput, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, PostAncillaryActionsModel postAncillaryActionsModel) {
                                this.this$0 = flightPostAncillaryMerchFragment;
                                this.$tripInfoData = flightTripInfoDataInput;
                                this.$errorButtonData = postAncillaryErrorDialogButtonModel;
                                this.$postAncillaryLoadingActionsData = postAncillaryActionsModel;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$1$lambda$0(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, AndroidFlightsAncillarySummaryLoadingQuery.Data it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                flightPostAncillaryMerchFragment.openSeatSelectionPage();
                                return Unit.f159932a;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$15$lambda$14(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, AndroidFlightsAncillarySummaryLoadingQuery.Data bagAncillaryData) {
                                Intrinsics.checkNotNullParameter(bagAncillaryData, "bagAncillaryData");
                                flightPostAncillaryMerchFragment.getPostAncillaryViewModel().setAncillaryDetails(bagAncillaryData, FlightsConstants.FlightsAncillaryType.BAG);
                                return Unit.f159932a;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$7$lambda$6(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, AndroidFlightsAncillarySummaryLoadingQuery.Data seatAncillaryDetails) {
                                Intrinsics.checkNotNullParameter(seatAncillaryDetails, "seatAncillaryDetails");
                                flightPostAncillaryMerchFragment.getPostAncillaryViewModel().setAncillaryDetails(seatAncillaryDetails, FlightsConstants.FlightsAncillaryType.SEAT);
                                return Unit.f159932a;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            public static final Unit invoke$lambda$9$lambda$8(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, AndroidFlightsAncillarySummaryLoadingQuery.Data it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                flightPostAncillaryMerchFragment.openBagSelectionPage();
                                return Unit.f159932a;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                                invoke(interfaceC3048a, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                                int i15;
                                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                    interfaceC3048a.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(323733202, i14, -1, "com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.CallAncillaryPage.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightPostAncillaryMerchFragment.kt:195)");
                                }
                                FlightsAncillaryCriteriaInput flightsAncillaryCriteriaInputAncillaryCriteriaInputData = this.this$0.getPostAncillaryViewModel().ancillaryCriteriaInputData(this.this$0.getTripId$flights_release());
                                AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(this.$tripInfoData);
                                interfaceC3048a.mo12271u(-170094383);
                                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                                final FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment = this.this$0;
                                Object objMo12199O = interfaceC3048a.mo12199O();
                                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                    objMo12199O = new Function1() { // from class: com.expedia.flights.postAncillaryBooking.r
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return FlightPostAncillaryMerchFragment.C145932.AnonymousClass1.C894501.invoke$lambda$1$lambda$0(flightPostAncillaryMerchFragment, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O);
                                }
                                Function1 function1 = (Function1) objMo12199O;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-170077896);
                                Object objMo12199O2 = interfaceC3048a.mo12199O();
                                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                                if (objMo12199O2 == companion.m12453a()) {
                                    objMo12199O2 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.s
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.f159932a;
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O2);
                                }
                                Function0 function0 = (Function0) objMo12199O2;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-170092008);
                                Object objMo12199O3 = interfaceC3048a.mo12199O();
                                if (objMo12199O3 == companion.m12453a()) {
                                    objMo12199O3 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.t
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.f159932a;
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O3);
                                }
                                Function0 function02 = (Function0) objMo12199O3;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-170089928);
                                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.this$0);
                                final FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment2 = this.this$0;
                                Object objMo12199O4 = interfaceC3048a.mo12199O();
                                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                                    objMo12199O4 = new Function1() { // from class: com.expedia.flights.postAncillaryBooking.u
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return FlightPostAncillaryMerchFragment.C145932.AnonymousClass1.C894501.invoke$lambda$7$lambda$6(flightPostAncillaryMerchFragment2, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O4);
                                }
                                interfaceC3048a.mo12262r();
                                AncillaryCardActions ancillaryCardActions = new AncillaryCardActions(function1, function0, function02, (Function1) objMo12199O4, null, 16, null);
                                interfaceC3048a.mo12271u(-170073424);
                                boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.this$0);
                                final FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment3 = this.this$0;
                                Object objMo12199O5 = interfaceC3048a.mo12199O();
                                if (zMo12203Q3 || objMo12199O5 == companion.m12453a()) {
                                    objMo12199O5 = new Function1() { // from class: com.expedia.flights.postAncillaryBooking.v
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return FlightPostAncillaryMerchFragment.C145932.AnonymousClass1.C894501.invoke$lambda$9$lambda$8(flightPostAncillaryMerchFragment3, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O5);
                                }
                                Function1 function12 = (Function1) objMo12199O5;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-170057256);
                                Object objMo12199O6 = interfaceC3048a.mo12199O();
                                if (objMo12199O6 == companion.m12453a()) {
                                    objMo12199O6 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.w
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.f159932a;
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O6);
                                }
                                Function0 function03 = (Function0) objMo12199O6;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-170071080);
                                Object objMo12199O7 = interfaceC3048a.mo12199O();
                                if (objMo12199O7 == companion.m12453a()) {
                                    objMo12199O7 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.x
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Unit.f159932a;
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O7);
                                }
                                Function0 function04 = (Function0) objMo12199O7;
                                interfaceC3048a.mo12262r();
                                interfaceC3048a.mo12271u(-170069009);
                                boolean zMo12203Q4 = interfaceC3048a.mo12203Q(this.this$0);
                                final FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment4 = this.this$0;
                                Object objMo12199O8 = interfaceC3048a.mo12199O();
                                if (zMo12203Q4 || objMo12199O8 == companion.m12453a()) {
                                    objMo12199O8 = new Function1() { // from class: com.expedia.flights.postAncillaryBooking.y
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return FlightPostAncillaryMerchFragment.C145932.AnonymousClass1.C894501.invoke$lambda$15$lambda$14(flightPostAncillaryMerchFragment4, (AndroidFlightsAncillarySummaryLoadingQuery.Data) obj);
                                        }
                                    };
                                    interfaceC3048a.mo12187I(objMo12199O8);
                                }
                                interfaceC3048a.mo12262r();
                                AncillaryCardActions ancillaryCardActions2 = new AncillaryCardActions(function12, function03, function04, (Function1) objMo12199O8, null, 16, null);
                                String tripId$flights_release = this.this$0.getTripId$flights_release();
                                SnapshotStateMap<String, Boolean> dialogState = this.this$0.getDialogStateProvider().getDialogState();
                                PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel = this.$errorButtonData;
                                PostAncillaryActionsModel postAncillaryActionsModel = this.$postAncillaryLoadingActionsData;
                                int i16 = AncillaryCardActions.f246013f;
                                C53751f1.m168472b(flightsAncillaryCriteriaInputAncillaryCriteriaInputData, null, abstractC46506w0M146519c, null, null, null, false, null, null, null, tripId$flights_release, true, ancillaryCardActions, ancillaryCardActions2, dialogState, postAncillaryErrorDialogButtonModel, postAncillaryActionsModel, interfaceC3048a, 0, (i16 << 9) | (i16 << 6) | 48 | (PostAncillaryErrorDialogButtonModel.f236997e << 15) | (PostAncillaryActionsModel.f236989h << 18), 1018);
                                FlightsDialogFragment flightsDialogFragment = (FlightsDialogFragment) C53493s2.m167615b(this.this$0.getPostAncillaryViewModel().getSeatDialogStateFlow(), null, interfaceC3048a, 0, 1).getValue();
                                interfaceC3048a.mo12271u(-170041702);
                                if (flightsDialogFragment == null) {
                                    i15 = 48;
                                } else {
                                    i15 = 48;
                                    this.this$0.CreateAncillaryCkoDialog(flightsDialogFragment, FlightsConstants.FlightsAncillaryType.SEAT, interfaceC3048a, 48);
                                    Unit unit = Unit.f159932a;
                                }
                                interfaceC3048a.mo12262r();
                                FlightsDialogFragment flightsDialogFragment2 = (FlightsDialogFragment) C53493s2.m167615b(this.this$0.getPostAncillaryViewModel().getBagDialogStateFlow(), null, interfaceC3048a, 0, 1).getValue();
                                if (flightsDialogFragment2 != null) {
                                    this.this$0.CreateAncillaryCkoDialog(flightsDialogFragment2, FlightsConstants.FlightsAncillaryType.BAG, interfaceC3048a, i15);
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                            invoke(interfaceC3048a3, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a3, int i19) {
                            if ((i19 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                interfaceC3048a3.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(2003683390, i19, -1, "com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.CallAncillaryPage.<anonymous>.<anonymous>.<anonymous> (FlightPostAncillaryMerchFragment.kt:194)");
                            }
                            C66903q.m209707F(flightPostAncillaryMerchFragment.getTrackingProvider(), C76975c.m241308e(323733202, true, new C894501(flightPostAncillaryMerchFragment, flightTripInfoDataInput2, postAncillaryErrorDialogButtonModel2, postAncillaryActionsModel2), interfaceC3048a3, 54), interfaceC3048a3, 48);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12219Y();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final FlightTripInfoDataInput flightTripInfoDataInput2 = flightTripInfoDataInput;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.postAncillaryBooking.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightPostAncillaryMerchFragment.CallAncillaryPage$lambda$22(this.f51992d, postAncillaryErrorDialogButtonModel, postAncillaryActionsModel, flightTripInfoDataInput2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CallAncillaryPage$lambda$22(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel, PostAncillaryActionsModel postAncillaryActionsModel, FlightTripInfoDataInput flightTripInfoDataInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        flightPostAncillaryMerchFragment.CallAncillaryPage(postAncillaryErrorDialogButtonModel, postAncillaryActionsModel, flightTripInfoDataInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void CreateAncillaryCkoDialog(final FlightsDialogFragment flightsDialogFragment, final FlightsConstants.FlightsAncillaryType flightsAncillaryType, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(327565607);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(flightsDialogFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(flightsAncillaryType) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(327565607, i15, -1, "com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.CreateAncillaryCkoDialog (FlightPostAncillaryMerchFragment.kt:275)");
            }
            interfaceC3048aMo12172C.mo12271u(-1378879167);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C24080m0.f85030a.m70969b();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            SnapshotStateMap<String, Boolean> snapshotStateMap = (SnapshotStateMap) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (flightsAncillaryType == FlightsConstants.FlightsAncillaryType.SEAT) {
                this.seatsDialog = new Triple<>(this.seatsDialog.m122988d(), this.seatsDialog.m122989e(), snapshotStateMap);
            } else {
                this.baggageDialog = new Triple<>(this.baggageDialog.m122988d(), this.baggageDialog.m122989e(), snapshotStateMap);
            }
            interfaceC3048aMo12172C.mo12271u(-1378864985);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function2() { // from class: com.expedia.flights.postAncillaryBooking.g
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FlightPostAncillaryMerchFragment.CreateAncillaryCkoDialog$lambda$28$lambda$27(this.f51986d, (AbstractC24049c.FlightsClickAction) obj, (Context) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C24071j0.m70943x(flightsDialogFragment, snapshotStateMap, new C24064h((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), getFlightsLinkLauncherImpl(), null, new FlightsActionHandlerOnActionData(null, null, null, null, null, (Function2) objMo12199O2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048543, null), 4, null), Boolean.TRUE, null, null, interfaceC3048aMo12172C, (i15 & 14) | 3120 | (C24064h.f84918e << 6), 48);
            launchDialogForAncillary(flightsAncillaryType, snapshotStateMap);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.postAncillaryBooking.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightPostAncillaryMerchFragment.CreateAncillaryCkoDialog$lambda$29(this.f51987d, flightsDialogFragment, flightsAncillaryType, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateAncillaryCkoDialog$lambda$28$lambda$27(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, AbstractC24049c.FlightsClickAction action, Context context) {
        List<FlightsClickActionFragment.AnalyticsList> listM140659b;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "<unused var>");
        FlightsClickActionFragment flightsSelectionAction = action.getFlightsSelectionAction();
        if (flightsSelectionAction != null && (listM140659b = flightsSelectionAction.m140659b()) != null) {
            flightPostAncillaryMerchFragment.sendCKOClickAnalytics(listM140659b);
        }
        if (flightPostAncillaryMerchFragment.checkoutUri.length() > 0) {
            FlightsNavigationSource flightsNavigationSource = flightPostAncillaryMerchFragment.navigationSource;
            if (flightsNavigationSource == null) {
                Intrinsics.m123828w("navigationSource");
                flightsNavigationSource = null;
            }
            flightsNavigationSource.navigateToWebCKO(flightPostAncillaryMerchFragment.checkoutUri);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateAncillaryCkoDialog$lambda$29(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, FlightsDialogFragment flightsDialogFragment, FlightsConstants.FlightsAncillaryType flightsAncillaryType, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        flightPostAncillaryMerchFragment.CreateAncillaryCkoDialog(flightsDialogFragment, flightsAncillaryType, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void checkoutHandler(String checkoutButtonUri) {
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f = this.seatsDialog.m122990f();
        SnapshotStateMap<String, Boolean> snapshotStateMapM122990f2 = this.baggageDialog.m122990f();
        boolean zBooleanValue = getAncillaryDetails(FlightsConstants.FlightsAncillaryType.SEAT) != null ? this.seatsDialog.m122989e().booleanValue() : false;
        boolean zBooleanValue2 = getAncillaryDetails(FlightsConstants.FlightsAncillaryType.BAG) != null ? this.baggageDialog.m122989e().booleanValue() : false;
        FlightsNavigationSource flightsNavigationSource = null;
        if (this.seatsDialog.m122988d() != null && zBooleanValue && snapshotStateMapM122990f != null) {
            C24080m0 c24080m0 = C24080m0.f85030a;
            j31 j31VarM122988d = this.seatsDialog.m122988d();
            c24080m0.m70970c(String.valueOf(j31VarM122988d != null ? j31VarM122988d.name() : null), snapshotStateMapM122990f);
        } else if (this.baggageDialog.m122988d() != null && zBooleanValue2 && snapshotStateMapM122990f2 != null) {
            C24080m0 c24080m02 = C24080m0.f85030a;
            j31 j31VarM122988d2 = this.baggageDialog.m122988d();
            c24080m02.m70970c(String.valueOf(j31VarM122988d2 != null ? j31VarM122988d2.name() : null), snapshotStateMapM122990f2);
        } else {
            FlightsNavigationSource flightsNavigationSource2 = this.navigationSource;
            if (flightsNavigationSource2 == null) {
                Intrinsics.m123828w("navigationSource");
            } else {
                flightsNavigationSource = flightsNavigationSource2;
            }
            flightsNavigationSource.navigateToWebCKO(checkoutButtonUri);
        }
    }

    private final AndroidFlightsAncillarySummaryLoadingQuery.Data getAncillaryDetails(FlightsConstants.FlightsAncillaryType flightsAncillaryType) {
        return flightsAncillaryType == FlightsConstants.FlightsAncillaryType.SEAT ? getPostAncillaryViewModel().getFlightsSeatDataHandler().getAncillaryDetails() : getPostAncillaryViewModel().getFlightsBaggageDataHandler().getAncillaryDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FlightPostAncillaryViewModel getPostAncillaryViewModel() {
        return (FlightPostAncillaryViewModel) this.postAncillaryViewModel.getValue();
    }

    private final void launchDialogForAncillary(FlightsConstants.FlightsAncillaryType ancillaryType, SnapshotStateMap<String, Boolean> dialogState) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[ancillaryType.ordinal()];
        if (i14 == 1) {
            if (Intrinsics.m123810e(dialogState.get("SEAT_SELECTION_DIALOG"), Boolean.TRUE)) {
                if (getAncillaryDetails(ancillaryType) != null) {
                    openSeatSelectionPage();
                }
                dialogState.put("SEAT_SELECTION_DIALOG", Boolean.FALSE);
                return;
            }
            return;
        }
        if (i14 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        if (Intrinsics.m123810e(dialogState.get("PAID_BAGS_DIALOG"), Boolean.TRUE)) {
            if (getAncillaryDetails(ancillaryType) != null) {
                openBagSelectionPage();
            }
            dialogState.put("PAID_BAGS_DIALOG", Boolean.FALSE);
        }
    }

    private final void observeAncillaryDialogData() {
        getPostAncillaryViewModel().getSeatAncillaryCheckOutDialogData().m18669j(getViewLifecycleOwner(), new C14595x42f8b857(new Function1() { // from class: com.expedia.flights.postAncillaryBooking.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightPostAncillaryMerchFragment.observeAncillaryDialogData$lambda$23(this.f51979d, (FlightsDialogFragment) obj);
            }
        }));
        getPostAncillaryViewModel().getBaggageAncillaryCheckOutDialogData().m18669j(getViewLifecycleOwner(), new C14595x42f8b857(new Function1() { // from class: com.expedia.flights.postAncillaryBooking.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightPostAncillaryMerchFragment.observeAncillaryDialogData$lambda$24(this.f51991d, (FlightsDialogFragment) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryDialogData$lambda$23(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, FlightsDialogFragment flightsDialogFragment) {
        flightPostAncillaryMerchFragment.seatsDialog = new Triple<>(flightsDialogFragment.getDialogId(), flightPostAncillaryMerchFragment.seatsDialog.m122989e(), flightPostAncillaryMerchFragment.seatsDialog.m122990f());
        flightPostAncillaryMerchFragment.getPostAncillaryViewModel().getSeatDialogStateFlow().setValue(flightsDialogFragment);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit observeAncillaryDialogData$lambda$24(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, FlightsDialogFragment flightsDialogFragment) {
        flightPostAncillaryMerchFragment.baggageDialog = new Triple<>(flightsDialogFragment.getDialogId(), flightPostAncillaryMerchFragment.baggageDialog.m122989e(), flightPostAncillaryMerchFragment.baggageDialog.m122990f());
        flightPostAncillaryMerchFragment.getPostAncillaryViewModel().getBagDialogStateFlow().setValue(flightsDialogFragment);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onCreate$lambda$1(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment, String str, Bundle bundle) {
        Object serializable;
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        FlightPostAncillaryViewModel postAncillaryViewModel = flightPostAncillaryMerchFragment.getPostAncillaryViewModel();
        String string = bundle.getString(FlightsConstants.FLIGHTS_ANCILLARY_ID);
        String string2 = bundle.getString(FlightsConstants.FLIGHTS_ANCILLARY_ERROR);
        if (Build.VERSION.SDK_INT >= 33) {
            serializable = bundle.getSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE, FlightsConstants.FlightsAncillaryType.class);
        } else {
            Object serializable2 = bundle.getSerializable(FlightsConstants.FLIGHTS_ANCILLARY_TYPE);
            if (!(serializable2 instanceof FlightsConstants.FlightsAncillaryType)) {
                serializable2 = null;
            }
            serializable = (FlightsConstants.FlightsAncillaryType) serializable2;
        }
        postAncillaryViewModel.setAncillaryResult(string, string2, (FlightsConstants.FlightsAncillaryType) serializable);
        flightPostAncillaryMerchFragment.setAncillaryView();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openBagSelectionPage() {
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateFromPostAncillaryToBagSelection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void openSeatSelectionPage() {
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource == null) {
            Intrinsics.m123828w("navigationSource");
            flightsNavigationSource = null;
        }
        flightsNavigationSource.navigateFromPostAncillaryToSeatMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightPostAncillaryViewModelImpl postAncillaryViewModel_delegate$lambda$0(FlightPostAncillaryMerchFragment flightPostAncillaryMerchFragment) {
        return (FlightPostAncillaryViewModelImpl) flightPostAncillaryMerchFragment.getFactory().newViewModel((Fragment) flightPostAncillaryMerchFragment, (InterfaceC83974a) flightPostAncillaryMerchFragment.getViewModelProvider());
    }

    private final void sendCKOClickAnalytics(List<FlightsClickActionFragment.AnalyticsList> it) {
        Iterator<T> it4 = it.iterator();
        while (it4.hasNext()) {
            C68042r.m213549l(C74592x.m234673a(getTrackingProvider()), ((FlightsClickActionFragment.AnalyticsList) it4.next()).getClientSideAnalytics());
        }
    }

    private final void setAncillaryView() {
        View view = getView();
        ComposeView composeView = view instanceof ComposeView ? (ComposeView) view : null;
        if (composeView != null) {
            composeView.setContent(C76975c.m241306c(584033229, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.setAncillaryView.1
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
                        C3049b.m12472S(584033229, i14, -1, "com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.setAncillaryView.<anonymous> (FlightPostAncillaryMerchFragment.kt:132)");
                    }
                    FlightPostAncillaryMerchFragment.this.AncillaryPage(interfaceC3048a, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }));
        }
    }

    public final void AncillaryPage(InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-757047112);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-757047112, i15, -1, "com.expedia.flights.postAncillaryBooking.FlightPostAncillaryMerchFragment.AncillaryPage (FlightPostAncillaryMerchFragment.kt:136)");
            }
            interfaceC3048aMo12172C.mo12271u(-922899759);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$3$lambda$2(this.f51998d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-922895567);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$5$lambda$4(this.f51999d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel = new PostAncillaryErrorDialogButtonModel(function0, (Function0) objMo12199O2, getPostAncillaryViewModel().getFlightsSeatDataHandler().getInlineErrorMessage(), getPostAncillaryViewModel().getFlightsBaggageDataHandler().getInlineErrorMessage());
            interfaceC3048aMo12172C.mo12271u(-922882351);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$7$lambda$6(this.f52000d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function02 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-922874282);
            boolean zMo12203Q4 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$9$lambda$8(this.f52001d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            Function0 function03 = (Function0) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-922859859);
            boolean zMo12203Q5 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new Function1() { // from class: com.expedia.flights.postAncillaryBooking.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$11$lambda$10(this.f52002d, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            Function1 function1 = (Function1) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-922878608);
            boolean zMo12203Q6 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O6 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$13$lambda$12(this.f52003d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            }
            Function0 function04 = (Function0) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-922850140);
            boolean zMo12203Q7 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q7 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O7 = new Function1() { // from class: com.expedia.flights.postAncillaryBooking.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$15$lambda$14(this.f52004d, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            Function1 function12 = (Function1) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-922866178);
            boolean zMo12203Q8 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q8 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O8 = new Function1() { // from class: com.expedia.flights.postAncillaryBooking.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$17$lambda$16(this.f51980d, (FlightsMerchHubPriceSummaryQuery.PriceSummary) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O8);
            }
            Function1 function13 = (Function1) objMo12199O8;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-922853936);
            boolean zMo12203Q9 = interfaceC3048aMo12172C.mo12203Q(this);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q9 || objMo12199O9 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O9 = new Function0() { // from class: com.expedia.flights.postAncillaryBooking.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$19$lambda$18(this.f51981d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            CallAncillaryPage(postAncillaryErrorDialogButtonModel, new PostAncillaryActionsModel(function02, function03, function1, function04, function12, function13, (Function0) objMo12199O9), getPostAncillaryViewModel().getTripsInfoDataInput(getFlightsTripInfoInput$flights_release()), interfaceC3048aMo12172C, PostAncillaryErrorDialogButtonModel.f236997e | (PostAncillaryActionsModel.f236989h << 3) | ((i15 << 9) & 7168), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.postAncillaryBooking.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FlightPostAncillaryMerchFragment.AncillaryPage$lambda$20(this.f51982d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final FlightsDialogStateProvider getDialogStateProvider() {
        return this.dialogStateProvider;
    }

    @NotNull
    public final ViewModelFactory getFactory() {
        ViewModelFactory viewModelFactory = this.factory;
        if (viewModelFactory != null) {
            return viewModelFactory;
        }
        Intrinsics.m123828w("factory");
        return null;
    }

    @NotNull
    public final InterfaceC24057e1 getFlightsLinkLauncherImpl() {
        InterfaceC24057e1 interfaceC24057e1 = this.flightsLinkLauncherImpl;
        if (interfaceC24057e1 != null) {
            return interfaceC24057e1;
        }
        Intrinsics.m123828w("flightsLinkLauncherImpl");
        return null;
    }

    @NotNull
    public final FlightsSharedViewModel getFlightsSharedViewModel() {
        FlightsSharedViewModel flightsSharedViewModel = this.flightsSharedViewModel;
        if (flightsSharedViewModel != null) {
            return flightsSharedViewModel;
        }
        Intrinsics.m123828w("flightsSharedViewModel");
        return null;
    }

    @NotNull
    public final String getFlightsTripInfoInput$flights_release() {
        String str = this.flightsTripInfoInput;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w(FlightPostAncillaryMerchFragmentKt.FLIGHTS_TRIP_INFO_INPUT);
        return null;
    }

    @NotNull
    public final FlightsNavigationSourceProviderFactory getNavigationSourceProviderFactory() {
        FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory = this.navigationSourceProviderFactory;
        if (flightsNavigationSourceProviderFactory != null) {
            return flightsNavigationSourceProviderFactory;
        }
        Intrinsics.m123828w("navigationSourceProviderFactory");
        return null;
    }

    @NotNull
    public final FlightsAncillaryTracking getTrackingProvider() {
        FlightsAncillaryTracking flightsAncillaryTracking = this.trackingProvider;
        if (flightsAncillaryTracking != null) {
            return flightsAncillaryTracking;
        }
        Intrinsics.m123828w("trackingProvider");
        return null;
    }

    @NotNull
    public final String getTripId$flights_release() {
        String str = this.tripId;
        if (str != null) {
            return str;
        }
        Intrinsics.m123828w("tripId");
        return null;
    }

    @NotNull
    public final InterfaceC83974a<FlightPostAncillaryViewModelImpl> getViewModelProvider() {
        InterfaceC83974a<FlightPostAncillaryViewModelImpl> interfaceC83974a = this.viewModelProvider;
        if (interfaceC83974a != null) {
            return interfaceC83974a;
        }
        Intrinsics.m123828w("viewModelProvider");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.navigationSource = getNavigationSourceProviderFactory().getFlightsNavSourceProvider(context);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C4041x.m18523c(this, FlightsConstants.FLIGHTS_ANCILLARY_BOOKING_RESULT, new Function2() { // from class: com.expedia.flights.postAncillaryBooking.e
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return FlightPostAncillaryMerchFragment.onCreate$lambda$1(this.f51984d, (String) obj, (Bundle) obj2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("tripId") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(FlightPostAncillaryMerchFragmentKt.FLIGHTS_TRIP_INFO_INPUT) : null;
        if (string2 == null) {
            string2 = "";
        }
        setFlightsTripInfoInput$flights_release(string2);
        if (string == null) {
            return new View(getContext());
        }
        setTripId$flights_release(string);
        getFlightsSharedViewModel().setTripId(getTripId$flights_release());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new ComposeView(contextRequireContext, null, 0, 6, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        C10637Ui.setFullScreen(getContext(), false);
        getPostAncillaryViewModel().refreshAncillaryDataType();
        setAncillaryView();
    }

    public final void setDialogStateProvider(@NotNull FlightsDialogStateProvider flightsDialogStateProvider) {
        Intrinsics.checkNotNullParameter(flightsDialogStateProvider, "<set-?>");
        this.dialogStateProvider = flightsDialogStateProvider;
    }

    public final void setFactory(@NotNull ViewModelFactory viewModelFactory) {
        Intrinsics.checkNotNullParameter(viewModelFactory, "<set-?>");
        this.factory = viewModelFactory;
    }

    public final void setFlightsLinkLauncherImpl(@NotNull InterfaceC24057e1 interfaceC24057e1) {
        Intrinsics.checkNotNullParameter(interfaceC24057e1, "<set-?>");
        this.flightsLinkLauncherImpl = interfaceC24057e1;
    }

    public final void setFlightsSharedViewModel(@NotNull FlightsSharedViewModel flightsSharedViewModel) {
        Intrinsics.checkNotNullParameter(flightsSharedViewModel, "<set-?>");
        this.flightsSharedViewModel = flightsSharedViewModel;
    }

    public final void setFlightsTripInfoInput$flights_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.flightsTripInfoInput = str;
    }

    public final void setNavigationSourceProviderFactory(@NotNull FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        Intrinsics.checkNotNullParameter(flightsNavigationSourceProviderFactory, "<set-?>");
        this.navigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public final void setTrackingProvider(@NotNull FlightsAncillaryTracking flightsAncillaryTracking) {
        Intrinsics.checkNotNullParameter(flightsAncillaryTracking, "<set-?>");
        this.trackingProvider = flightsAncillaryTracking;
    }

    public final void setTripId$flights_release(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tripId = str;
    }

    public final void setViewModelProvider(@NotNull InterfaceC83974a<FlightPostAncillaryViewModelImpl> interfaceC83974a) {
        Intrinsics.checkNotNullParameter(interfaceC83974a, "<set-?>");
        this.viewModelProvider = interfaceC83974a;
    }
}
