package com.expedia.bookingservicing.changeBooking.flight.p098vm;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.data.flights.FlightSearchParams;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.changeBooking.flight.tracking.ChangeYourFlightTracking;
import com.expedia.bookingservicing.changeBooking.flight.utils.ExtensionsKt;
import com.expedia.bookingservicing.common.action.BookingServicingAction;
import com.expedia.bookingservicing.common.action.BookingServicingActionFactory;
import com.expedia.bookingservicing.common.action.BookingServicingAnalytics;
import com.expedia.bookingservicing.common.action.BookingServicingInputs;
import com.expedia.bookingservicing.common.action.BookingServicingSearchInputs;
import com.expedia.bookingservicing.navigation.compose.BookingServicingScreen;
import com.expedia.bookingservicing.ntti.BookingServicingKeyComponents;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Uri;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BookingChangeFlightInput;
import md0.BookingServicingChangeCriteriaInput;
import org.jetbrains.annotations.NotNull;
import re.BookingServicingChangePresentation;
import re.BookingServicingClientActionFragment;
import re.BookingServicingSearchCriteriaInputType;
import re.BookingServicingSearchFlightCriteriaInputType;
import re.BookingServicingSearchView;
import re.BookingServicingToolbarFragment;
import s72.C68042r;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;

/* compiled from: ChangeYourFlightViewModel.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ/\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001e¢\u0006\u0004\b!\u0010 J\u001d\u0010$\u001a\u00020\u001e2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010\u0010¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020\u00152\u0006\u0010*\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b+\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00102\u001a\u0004\b3\u00104R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00105R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00106R\u001b\u0010<\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001b\u0010?\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\b>\u0010;R\u001b\u0010A\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u00109\u001a\u0004\bA\u0010;R\u0016\u0010B\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u0002078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010C¨\u0006E"}, m122960d2 = {"Lcom/expedia/bookingservicing/changeBooking/flight/vm/ChangeYourFlightViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTracking;", "tracking", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "actionFactory", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "bookingServicingKeyComponents", "<init>", "(Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTracking;Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;Lcom/expedia/bookings/tnl/TnLEvaluator;Ltj0/c0;Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;)V", "Lre/qc;", "view", "", "Lre/g3$a;", "analyticsList", "Lmd0/nn;", "flightInput", "Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "handleNavigateToSearch", "(Lre/qc;Ljava/util/List;Lmd0/nn;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "Lre/g3;", "redirect", "Lmd0/dp;", "input", "handleChangeRedirect", "(Lre/g3;Lmd0/dp;)Lcom/expedia/bookingservicing/common/action/BookingServicingAction;", "", "trackScreenStart", "()V", "trackUsable", "Lcom/expedia/bookingservicing/common/action/BookingServicingAnalytics;", "list", "trackEvent", "(Ljava/util/List;)V", "Lre/l2;", "onQuerySuccess", "onBackAnalytics", "(Lre/l2;)V", "action", "handleScreenAction", "Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTracking;", "getTracking", "()Lcom/expedia/bookingservicing/changeBooking/flight/tracking/ChangeYourFlightTracking;", "Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "getActionFactory", "()Lcom/expedia/bookingservicing/common/action/BookingServicingActionFactory;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "Ltj0/c0;", "Lcom/expedia/bookingservicing/ntti/BookingServicingKeyComponents;", "", "allowTelemetry$delegate", "Lkotlin/Lazy;", "getAllowTelemetry", "()Z", "allowTelemetry", "allowServicingPerformanceTracking$delegate", "getAllowServicingPerformanceTracking", "allowServicingPerformanceTracking", "isE2EUIFeatureEnabled$delegate", "isE2EUIFeatureEnabled", "hasTrackedPut", "Z", "hasTrackedViewInit", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ChangeYourFlightViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private final BookingServicingActionFactory actionFactory;

    /* renamed from: allowServicingPerformanceTracking$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy allowServicingPerformanceTracking;

    /* renamed from: allowTelemetry$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy allowTelemetry;

    @NotNull
    private final BookingServicingKeyComponents bookingServicingKeyComponents;
    private boolean hasTrackedPut;
    private boolean hasTrackedViewInit;

    /* renamed from: isE2EUIFeatureEnabled$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isE2EUIFeatureEnabled;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final ChangeYourFlightTracking tracking;

    public ChangeYourFlightViewModel(@NotNull ChangeYourFlightTracking tracking, @NotNull BookingServicingActionFactory actionFactory, @NotNull TnLEvaluator tnLEvaluator, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull BookingServicingKeyComponents bookingServicingKeyComponents) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(bookingServicingKeyComponents, "bookingServicingKeyComponents");
        this.tracking = tracking;
        this.actionFactory = actionFactory;
        this.tnLEvaluator = tnLEvaluator;
        this.rumTrackerProvider = rumTrackerProvider;
        this.bookingServicingKeyComponents = bookingServicingKeyComponents;
        this.allowTelemetry = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.changeBooking.flight.vm.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChangeYourFlightViewModel.allowTelemetry_delegate$lambda$0(this.f49642d));
            }
        });
        this.allowServicingPerformanceTracking = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.changeBooking.flight.vm.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChangeYourFlightViewModel.allowServicingPerformanceTracking_delegate$lambda$1(this.f49643d));
            }
        });
        this.isE2EUIFeatureEnabled = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookingservicing.changeBooking.flight.vm.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(ChangeYourFlightViewModel.isE2EUIFeatureEnabled_delegate$lambda$2(this.f49644d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean allowServicingPerformanceTracking_delegate$lambda$1(ChangeYourFlightViewModel changeYourFlightViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(changeYourFlightViewModel.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_PERFORMANCE_TRACKING, false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean allowTelemetry_delegate$lambda$0(ChangeYourFlightViewModel changeYourFlightViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(changeYourFlightViewModel.tnLEvaluator, TnLMVTValue.BOOKING_SERVICING_ALLOW_VOL_CHANGE_TELEMETRY, false, 2, null);
    }

    private final boolean getAllowServicingPerformanceTracking() {
        return ((Boolean) this.allowServicingPerformanceTracking.getValue()).booleanValue();
    }

    private final BookingServicingAction handleChangeRedirect(BookingServicingClientActionFragment redirect, BookingServicingChangeCriteriaInput input) {
        String strM120857e;
        BookingServicingClientActionFragment.RedirectURI kVarM200402a;
        Uri c40220p4M200410a;
        if (input == null) {
            return BookingServicingAction.TakeNoAction.INSTANCE;
        }
        List<BookingServicingClientActionFragment.AnalyticsList> listM200379b = redirect.m200379b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM200379b, 10));
        for (BookingServicingClientActionFragment.AnalyticsList aVar : listM200379b) {
            arrayList.add(new BookingServicingAnalytics(aVar.getClientSideAnalytics().getLinkName(), aVar.getClientSideAnalytics().getReferrerId(), aVar.getClientSideAnalytics().getEventType()));
        }
        BookingServicingClientActionFragment.OnBookingServicingChangeRedirectAction fVarM200382e = redirect.getOnBookingServicingChangeRedirectAction();
        if (fVarM200382e == null || (kVarM200402a = fVarM200382e.getRedirectURI()) == null || (c40220p4M200410a = kVarM200402a.getUri()) == null || (strM120857e = c40220p4M200410a.getValue()) == null) {
            strM120857e = "";
        }
        return new BookingServicingAction.RedirectAction(input, strM120857e, arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final BookingServicingAction handleNavigateToSearch(BookingServicingSearchView view, List<BookingServicingClientActionFragment.AnalyticsList> analyticsList, BookingChangeFlightInput flightInput) {
        if (flightInput != null) {
            FlightSearchParams flightSearchParams = ExtensionsKt.toFlightSearchParams(flightInput, null);
            if (flightSearchParams != null) {
                List<BookingServicingClientActionFragment.AnalyticsList> list = analyticsList;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                for (BookingServicingClientActionFragment.AnalyticsList aVar : list) {
                    arrayList.add(new BookingServicingAnalytics(aVar.getClientSideAnalytics().getLinkName(), aVar.getClientSideAnalytics().getReferrerId(), aVar.getClientSideAnalytics().getEventType()));
                }
                BookingServicingSearchCriteriaInputType.FlightCriteriaInput aVarM199699a = view.getSearchInputs().getBookingServicingSearchCriteriaInputType().getFlightCriteriaInput();
                BookingServicingSearchFlightCriteriaInputType c64330fcM199700a = aVarM199699a != null ? aVarM199699a.getBookingServicingSearchFlightCriteriaInputType() : null;
                String route = BookingServicingScreen.SearchResultsScreen.INSTANCE.getRoute();
                int legNumber = ExtensionsKt.toLegNumber(flightInput);
                String strM200284b = c64330fcM199700a != null ? c64330fcM199700a.getObid() : null;
                if (strM200284b == null) {
                    strM200284b = "";
                }
                return new BookingServicingAction.NavigateAction(route, new BookingServicingInputs(null, new BookingServicingSearchInputs(legNumber, strM200284b, c64330fcM199700a != null ? c64330fcM199700a.getJcid() : null, flightSearchParams, view.getStrategy().getBookingServicingStrategyType(), c64330fcM199700a != null ? c64330fcM199700a.getTripType() : null, flightInput.getTripId()), null, 4, null), null, arrayList, 4, 0 == true ? 1 : 0);
            }
        }
        return BookingServicingAction.TakeNoAction.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isE2EUIFeatureEnabled_delegate$lambda$2(ChangeYourFlightViewModel changeYourFlightViewModel) {
        return TnLEvaluator.DefaultImpls.isVariant$default(changeYourFlightViewModel.tnLEvaluator, TnLMVTValue.RESHOP_CYF_E2EUI_FEATURE_GATE, false, 2, null);
    }

    @NotNull
    public final BookingServicingActionFactory getActionFactory() {
        return this.actionFactory;
    }

    public final boolean getAllowTelemetry() {
        return ((Boolean) this.allowTelemetry.getValue()).booleanValue();
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @NotNull
    public final ChangeYourFlightTracking getTracking() {
        return this.tracking;
    }

    @NotNull
    public final BookingServicingAction handleScreenAction(@NotNull BookingServicingClientActionFragment action, BookingServicingChangeCriteriaInput input) {
        BookingServicingAction bookingServicingActionCreateAction;
        BookingServicingClientActionFragment.Destination cVarM200399b;
        BookingServicingSearchView c64861qcM200396f;
        AbstractC46506w0<BookingChangeFlightInput> abstractC46506w0M148993a;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.getOnBookingServicingChangeRedirectAction() == null || (bookingServicingActionCreateAction = handleChangeRedirect(action, input)) == null) {
            BookingServicingClientActionFragment.OnBookingServicingAppNavigation dVarM200380c = action.getOnBookingServicingAppNavigation();
            if (dVarM200380c == null || (cVarM200399b = dVarM200380c.getDestination()) == null || (c64861qcM200396f = cVarM200399b.getBookingServicingSearchView()) == null) {
                bookingServicingActionCreateAction = this.actionFactory.createAction(action);
            } else {
                bookingServicingActionCreateAction = handleNavigateToSearch(c64861qcM200396f, action.m200379b(), (input == null || (abstractC46506w0M148993a = input.m148993a()) == null) ? null : abstractC46506w0M148993a.m146515a());
            }
        }
        trackEvent(bookingServicingActionCreateAction.getAnalytics());
        return bookingServicingActionCreateAction;
    }

    public final boolean isE2EUIFeatureEnabled() {
        return ((Boolean) this.isE2EUIFeatureEnabled.getValue()).booleanValue();
    }

    public final void onBackAnalytics(BookingServicingChangePresentation onQuerySuccess) {
        BookingServicingChangePresentation.Toolbar gVarM201399h;
        BookingServicingToolbarFragment c64820peM201412a;
        BookingServicingToolbarFragment.Navigation bVarM202299b;
        if (onQuerySuccess == null || (gVarM201399h = onQuerySuccess.getToolbar()) == null || (c64820peM201412a = gVarM201399h.getBookingServicingToolbarFragment()) == null || (bVarM202299b = c64820peM201412a.getNavigation()) == null) {
            return;
        }
        Iterator<T> it = bVarM202299b.getBookingServicingToolbarNavigationFragment().getAction().getBookingServicingClientActionFragment().m200379b().iterator();
        while (it.hasNext()) {
            C68042r.m213549l(this.tracking.getTracking(), ((BookingServicingClientActionFragment.AnalyticsList) it.next()).getClientSideAnalytics());
        }
    }

    public final void trackEvent(List<BookingServicingAnalytics> list) {
        com.expedia.bookingservicing.common.util.ExtensionsKt.logAnalytics(this.tracking.getTracking(), list);
    }

    public final void trackScreenStart() {
        if (this.hasTrackedViewInit || !getAllowServicingPerformanceTracking()) {
            return;
        }
        InterfaceC72640c0 interfaceC72640c0 = this.rumTrackerProvider;
        ScreenId screenId = ScreenId.BOOKING_SERVICING_CYF;
        interfaceC72640c0.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), this.bookingServicingKeyComponents.getCYFComponentIds(), null, 8, null));
        this.hasTrackedViewInit = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void trackUsable() {
        if (this.hasTrackedPut || !getAllowServicingPerformanceTracking()) {
            return;
        }
        this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.BOOKING_SERVICING_CYF.getId(), null, 2, 0 == true ? 1 : 0));
        this.hasTrackedPut = true;
    }
}
