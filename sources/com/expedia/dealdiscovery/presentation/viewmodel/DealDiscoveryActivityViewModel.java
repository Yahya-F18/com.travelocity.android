package com.expedia.dealdiscovery.presentation.viewmodel;

import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4135s0;
import aw3.C5608k;
import aw3.C5609k0;
import aw3.C5629u0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.expedia.android.foundation.remotelogger.RemoteLogger;
import com.expedia.android.foundation.remotelogger.model.Log;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.cars.utils.Navigation;
import com.expedia.dealdiscovery.analytics.DealDiscoveryTrackingProvider;
import com.expedia.dealdiscovery.performance.DealDiscoveryKeyComponentsKt;
import com.expedia.dealdiscovery.util.DealDestinationParams;
import com.expedia.dealdiscovery.util.DealsChangeNotifierTriggers;
import com.expedia.dealdiscovery.util.DealsSearchInputDataStore;
import com.expedia.dealdiscovery.util.DealsTrackingChangeNotifier;
import com.expedia.dealdiscovery.util.DeeplinkExtensionKt;
import com.expedia.dealdiscovery.util.FilterUtilsKt;
import com.expedia.dealdiscovery.util.TrackingUtils;
import com.expedia.performance.tracker.model.ScreenId;
import com.google.gson.C19427e;
import com.p063eg.clickstream.Tracker;
import du3.C23268a;
import dx1.AbstractC23619c0;
import dx1.C23618c;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import my0.DealResultsViewed;
import my0.Event;
import my0.Identifiers;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;
import tj0.InterfaceC72640c0;
import tj0.ViewInit;
import tj0.ViewUsable;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealDiscoveryActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 l2\u00020\u0001:\u0002mlBQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ#\u0010\u001e\u001a\u00020\u00182\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0\u001bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00182\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b$\u0010#J\u0017\u0010'\u001a\u00020\u00182\b\b\u0002\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u001b\u0010-\u001a\u00020,2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)¢\u0006\u0004\b-\u0010.J\u001b\u0010/\u001a\u00020\u00182\f\u0010+\u001a\b\u0012\u0004\u0012\u00020*0)¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020\u00182\u0006\u00101\u001a\u00020%¢\u0006\u0004\b2\u0010(J\u0017\u00104\u001a\u00020\u00182\b\u00103\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\u00182\b\u00106\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b7\u00105J\u0015\u0010:\u001a\u0002092\u0006\u00108\u001a\u00020\u001c¢\u0006\u0004\b:\u0010;J\r\u0010<\u001a\u000209¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0018¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u0004\u0018\u00010%¢\u0006\u0004\b@\u0010AR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010ER\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010FR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010GR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010HR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010IR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010JR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010K\u001a\u0004\bL\u0010MR\u0017\u0010O\u001a\u00020N8\u0006¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001c\u0010T\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u001f\u0010W\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0V8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001a\u0010[\u001a\b\u0012\u0004\u0012\u00020%0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010UR\u001d\u0010\\\u001a\b\u0012\u0004\u0012\u00020%0V8\u0006¢\u0006\f\n\u0004\b\\\u0010X\u001a\u0004\b]\u0010ZR\u0016\u0010^\u001a\u00020,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001a\u0010b\u001a\b\u0012\u0004\u0012\u00020a0`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR \u0010f\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020e0d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0017\u0010k\u001a\b\u0012\u0004\u0012\u00020a0h8F¢\u0006\u0006\u001a\u0004\bi\u0010j¨\u0006n"}, m122960d2 = {"Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/s0;", "savedStateHandle", "Lcom/google/gson/e;", "gson", "Lcom/eg/clickstream/Tracker;", "clickstreamTracker", "Ltj0/c0;", "rumTrackerProvider", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "remoteLogger", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeNotifier;", "dealsTrackingChangeNotifier", "Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore;", "dealsSearchInputDataStore", "Lcom/expedia/dealdiscovery/analytics/DealDiscoveryTrackingProvider;", "trackingProvider", "Ldx1/c$a;", "listingUiModelFactory", "<init>", "(Landroidx/lifecycle/s0;Lcom/google/gson/e;Lcom/eg/clickstream/Tracker;Ltj0/c0;Lcom/expedia/android/foundation/remotelogger/RemoteLogger;Lcom/expedia/dealdiscovery/util/DealsTrackingChangeNotifier;Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore;Lcom/expedia/dealdiscovery/analytics/DealDiscoveryTrackingProvider;Ldx1/c$a;)V", "Ldx1/c0;", "state", "", "trackPagePerformance", "(Ldx1/c0;)V", "Lkotlin/Pair;", "", "displayAnalytics", "trackPageViewEvent", "(Lkotlin/Pair;)V", "Lcom/expedia/dealdiscovery/util/DealDestinationParams;", Navigation.CAR_SEARCH_PARAMS, "updateDealResultInput", "(Lcom/expedia/dealdiscovery/util/DealDestinationParams;)V", "navigateToDealDestination", "Lyw1/d;", "input", "fetchDealsData", "(Lyw1/d;)V", "Lma/w0;", "Lmd0/ge3;", "filterCriteria", "", "shouldPersistFilters", "(Lma/w0;)Z", DealDiscoveryActivityViewModel.KEY_PERSIST_FILTER, "(Lma/w0;)V", "resultInput", "applySearchInput", "deeplink", "handleDealDestinationDeepLink", "(Ljava/lang/String;)V", "url", "launchDealDestinationWithUrl", "toastMessage", "Lxv3/b2;", "showToastMessage", "(Ljava/lang/String;)Lxv3/b2;", "onNotificationPermissionGranted", "()Lxv3/b2;", "onTrackingSubscriptionChanged", "()V", "getCachedDealsSearchInput", "()Lyw1/d;", "Landroidx/lifecycle/s0;", "getSavedStateHandle", "()Landroidx/lifecycle/s0;", "Lcom/google/gson/e;", "Lcom/eg/clickstream/Tracker;", "Ltj0/c0;", "Lcom/expedia/android/foundation/remotelogger/RemoteLogger;", "Lcom/expedia/dealdiscovery/util/DealsTrackingChangeNotifier;", "Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore;", "Lcom/expedia/dealdiscovery/analytics/DealDiscoveryTrackingProvider;", "getTrackingProvider", "()Lcom/expedia/dealdiscovery/analytics/DealDiscoveryTrackingProvider;", "Ldx1/c;", "listingUiModel", "Ldx1/c;", "getListingUiModel", "()Ldx1/c;", "Law3/e0;", "_toastState", "Law3/e0;", "Law3/s0;", "toastState", "Law3/s0;", "getToastState", "()Law3/s0;", "_dealResultInputState", "dealResultInputState", "getDealResultInputState", "pagePerformanceMetricsFired", "Z", "Law3/d0;", "Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel$NavigationState;", "_navigationState", "Law3/d0;", "", "Lmy0/a;", "eventMap", "Ljava/util/Map;", "Law3/i0;", "getNavigationState", "()Law3/i0;", "navigationState", "Companion", "NavigationState", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DealDiscoveryActivityViewModel extends AbstractC4086d1 {

    @NotNull
    public static final String KEY_PERSIST_FILTER = "persistFilters";

    @NotNull
    public static final String TAG = "DealDiscoveryActivityViewModel";

    @NotNull
    private final InterfaceC5597e0<DealDiscoveryResultInput> _dealResultInputState;

    @NotNull
    private final InterfaceC5595d0<NavigationState> _navigationState;

    @NotNull
    private final InterfaceC5597e0<String> _toastState;

    @NotNull
    private Tracker clickstreamTracker;

    @NotNull
    private final InterfaceC5625s0<DealDiscoveryResultInput> dealResultInputState;

    @NotNull
    private final DealsSearchInputDataStore dealsSearchInputDataStore;

    @NotNull
    private final DealsTrackingChangeNotifier dealsTrackingChangeNotifier;

    @NotNull
    private final Map<String, DealResultsViewed> eventMap;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final C23618c listingUiModel;
    private boolean pagePerformanceMetricsFired;

    @NotNull
    private final RemoteLogger remoteLogger;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final C4135s0 savedStateHandle;

    @NotNull
    private final InterfaceC5625s0<String> toastState;

    @NotNull
    private final DealDiscoveryTrackingProvider trackingProvider;
    public static final int $stable = 8;

    /* compiled from: DealDiscoveryActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel$1", m123675f = "DealDiscoveryActivityViewModel.kt", m123676l = {86}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel$1 */
    public static final class C143151 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C143151(Continuation<? super C143151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DealDiscoveryActivityViewModel.this.new C143151(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5625s0<AbstractC23619c0> interfaceC5625s0Mo69442c = DealDiscoveryActivityViewModel.this.getListingUiModel().mo69442c();
                final DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel = DealDiscoveryActivityViewModel.this;
                InterfaceC5606j<? super AbstractC23619c0> interfaceC5606j = new InterfaceC5606j() { // from class: com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel.1.1
                    @Override // aw3.InterfaceC5606j
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((AbstractC23619c0) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(AbstractC23619c0 abstractC23619c0, Continuation<? super Unit> continuation) {
                        if (abstractC23619c0 instanceof AbstractC23619c0.Success) {
                            dealDiscoveryActivityViewModel.trackPagePerformance(abstractC23619c0);
                            Pair<String, String> pairM69433c = ((AbstractC23619c0.Success) abstractC23619c0).getListingResult().m69433c();
                            if (pairM69433c != null) {
                                dealDiscoveryActivityViewModel.trackPageViewEvent(pairM69433c);
                            }
                            dealDiscoveryActivityViewModel.dealsSearchInputDataStore.saveSearchInput(dealDiscoveryActivityViewModel.getListingUiModel().getDefaultResultInput());
                        } else if ((abstractC23619c0 instanceof AbstractC23619c0.NoDealResult) || (abstractC23619c0 instanceof AbstractC23619c0.Error)) {
                            dealDiscoveryActivityViewModel.trackPagePerformance(abstractC23619c0);
                        } else if (!(abstractC23619c0 instanceof AbstractC23619c0.b)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return Unit.f159932a;
                    }
                };
                this.label = 1;
                if (interfaceC5625s0Mo69442c.collect(interfaceC5606j, this) == objM68194g) {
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
            return ((C143151) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDiscoveryActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel$NavigationState;", "", "NavigateToDealDestination", "AllDeals", "Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel$NavigationState$AllDeals;", "Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel$NavigationState$NavigateToDealDestination;", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface NavigationState {

        /* compiled from: DealDiscoveryActivityViewModel.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel$NavigationState$AllDeals;", "Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel$NavigationState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class AllDeals implements NavigationState {
            public static final int $stable = 0;

            @NotNull
            public static final AllDeals INSTANCE = new AllDeals();

            private AllDeals() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof AllDeals);
            }

            public int hashCode() {
                return 891131271;
            }

            @NotNull
            public String toString() {
                return "AllDeals";
            }
        }

        /* compiled from: DealDiscoveryActivityViewModel.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel$NavigationState$NavigateToDealDestination;", "Lcom/expedia/dealdiscovery/presentation/viewmodel/DealDiscoveryActivityViewModel$NavigationState;", "dealDestinationParams", "", "<init>", "(Ljava/lang/String;)V", "getDealDestinationParams", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class NavigateToDealDestination implements NavigationState {
            public static final int $stable = 0;

            @NotNull
            private final String dealDestinationParams;

            public NavigateToDealDestination(@NotNull String dealDestinationParams) {
                Intrinsics.checkNotNullParameter(dealDestinationParams, "dealDestinationParams");
                this.dealDestinationParams = dealDestinationParams;
            }

            public static /* synthetic */ NavigateToDealDestination copy$default(NavigateToDealDestination navigateToDealDestination, String str, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    str = navigateToDealDestination.dealDestinationParams;
                }
                return navigateToDealDestination.copy(str);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final String getDealDestinationParams() {
                return this.dealDestinationParams;
            }

            @NotNull
            public final NavigateToDealDestination copy(@NotNull String dealDestinationParams) {
                Intrinsics.checkNotNullParameter(dealDestinationParams, "dealDestinationParams");
                return new NavigateToDealDestination(dealDestinationParams);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavigateToDealDestination) && Intrinsics.m123810e(this.dealDestinationParams, ((NavigateToDealDestination) other).dealDestinationParams);
            }

            @NotNull
            public final String getDealDestinationParams() {
                return this.dealDestinationParams;
            }

            public int hashCode() {
                return this.dealDestinationParams.hashCode();
            }

            @NotNull
            public String toString() {
                return "NavigateToDealDestination(dealDestinationParams=" + this.dealDestinationParams + ")";
            }
        }
    }

    /* compiled from: DealDiscoveryActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel$navigateToDealDestination$1", m123675f = "DealDiscoveryActivityViewModel.kt", m123676l = {183}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel$navigateToDealDestination$1 */
    public static final class C143161 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ DealDestinationParams $params;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C143161(DealDestinationParams dealDestinationParams, Continuation<? super C143161> continuation) {
            super(2, continuation);
            this.$params = dealDestinationParams;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DealDiscoveryActivityViewModel.this.new C143161(this.$params, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5595d0 interfaceC5595d0 = DealDiscoveryActivityViewModel.this._navigationState;
                    String strM53917x = DealDiscoveryActivityViewModel.this.gson.m53917x(this.$params);
                    Intrinsics.checkNotNullExpressionValue(strM53917x, "toJson(...)");
                    NavigationState.NavigateToDealDestination navigateToDealDestination = new NavigationState.NavigateToDealDestination(strM53917x);
                    this.label = 1;
                    if (interfaceC5595d0.emit(navigateToDealDestination, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
            } catch (Exception unused) {
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C143161) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDiscoveryActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel$onNotificationPermissionGranted$1", m123675f = "DealDiscoveryActivityViewModel.kt", m123676l = {197}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel$onNotificationPermissionGranted$1 */
    public static final class C143171 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        int label;

        public C143171(Continuation<? super C143171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DealDiscoveryActivityViewModel.this.new C143171(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                DealsTrackingChangeNotifier dealsTrackingChangeNotifier = DealDiscoveryActivityViewModel.this.dealsTrackingChangeNotifier;
                DealsChangeNotifierTriggers dealsChangeNotifierTriggers = DealsChangeNotifierTriggers.ACTION_ON_PERMISSION_GRANTED;
                this.label = 1;
                if (dealsTrackingChangeNotifier.notify(dealsChangeNotifierTriggers, this) == objM68194g) {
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
            return ((C143171) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DealDiscoveryActivityViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel$showToastMessage$1", m123675f = "DealDiscoveryActivityViewModel.kt", m123676l = {193}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.dealdiscovery.presentation.viewmodel.DealDiscoveryActivityViewModel$showToastMessage$1 */
    public static final class C143181 extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $toastMessage;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C143181(String str, Continuation<? super C143181> continuation) {
            super(2, continuation);
            this.$toastMessage = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DealDiscoveryActivityViewModel.this.new C143181(this.$toastMessage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.label;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5597e0 interfaceC5597e0 = DealDiscoveryActivityViewModel.this._toastState;
                String str = this.$toastMessage;
                this.label = 1;
                if (interfaceC5597e0.emit(str, this) == objM68194g) {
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
            return ((C143181) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DealDiscoveryActivityViewModel(@NotNull C4135s0 savedStateHandle, @NotNull C19427e gson, @NotNull Tracker clickstreamTracker, @NotNull InterfaceC72640c0 rumTrackerProvider, @NotNull RemoteLogger remoteLogger, @NotNull DealsTrackingChangeNotifier dealsTrackingChangeNotifier, @NotNull DealsSearchInputDataStore dealsSearchInputDataStore, @NotNull DealDiscoveryTrackingProvider trackingProvider, @NotNull C23618c.a listingUiModelFactory) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(clickstreamTracker, "clickstreamTracker");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        Intrinsics.checkNotNullParameter(remoteLogger, "remoteLogger");
        Intrinsics.checkNotNullParameter(dealsTrackingChangeNotifier, "dealsTrackingChangeNotifier");
        Intrinsics.checkNotNullParameter(dealsSearchInputDataStore, "dealsSearchInputDataStore");
        Intrinsics.checkNotNullParameter(trackingProvider, "trackingProvider");
        Intrinsics.checkNotNullParameter(listingUiModelFactory, "listingUiModelFactory");
        this.savedStateHandle = savedStateHandle;
        this.gson = gson;
        this.clickstreamTracker = clickstreamTracker;
        this.rumTrackerProvider = rumTrackerProvider;
        this.remoteLogger = remoteLogger;
        this.dealsTrackingChangeNotifier = dealsTrackingChangeNotifier;
        this.dealsSearchInputDataStore = dealsSearchInputDataStore;
        this.trackingProvider = trackingProvider;
        this.listingUiModel = listingUiModelFactory.create(C4089e1.m18680a(this));
        String str = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        InterfaceC5597e0<String> interfaceC5597e0M25784a = C5629u0.m25784a(null);
        this._toastState = interfaceC5597e0M25784a;
        this.toastState = C5608k.m25678b(interfaceC5597e0M25784a);
        DealDiscoveryResultInput cachedDealsSearchInput = getCachedDealsSearchInput();
        if (cachedDealsSearchInput == null) {
            cachedDealsSearchInput = new DealDiscoveryResultInput(null, null, null, null, 15, null);
        }
        InterfaceC5597e0<DealDiscoveryResultInput> interfaceC5597e0M25784a2 = C5629u0.m25784a(cachedDealsSearchInput);
        this._dealResultInputState = interfaceC5597e0M25784a2;
        this.dealResultInputState = C5608k.m25678b(interfaceC5597e0M25784a2);
        this._navigationState = C5609k0.m25715b(1, 0, null, 6, null);
        this.eventMap = C41076s.m123584f(TuplesKt.m122991a("deal_results.viewed", DealResultsViewed.INSTANCE.m167193a(new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Identifiers(str, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0)).m167192a()));
        ScreenId screenId = ScreenId.DEAL_DISCOVERY;
        rumTrackerProvider.trackEvent(new ViewInit(screenId.getId(), screenId.getId(), DealDiscoveryKeyComponentsKt.dealDiscoveryKeyComponentIds(), 0 == true ? 1 : 0, 8, 0 == true ? 1 : 0));
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143151(null), 3, null);
    }

    public static /* synthetic */ void fetchDealsData$default(DealDiscoveryActivityViewModel dealDiscoveryActivityViewModel, DealDiscoveryResultInput dealDiscoveryResultInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dealDiscoveryResultInput = dealDiscoveryActivityViewModel._dealResultInputState.getValue();
        }
        dealDiscoveryActivityViewModel.fetchDealsData(dealDiscoveryResultInput);
    }

    private final void navigateToDealDestination(DealDestinationParams params) {
        C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143161(params, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final void trackPagePerformance(AbstractC23619c0 state) {
        JSONObject jSONObjectCreateProperties = TrackingUtils.INSTANCE.createProperties(state);
        if (!this.pagePerformanceMetricsFired) {
            this.pagePerformanceMetricsFired = true;
            this.rumTrackerProvider.trackEvent(new ViewUsable(ScreenId.DEAL_DISCOVERY.getId(), null, 2, 0 == true ? 1 : 0));
        }
        this.remoteLogger.log(Log.Level.INFO, "deal_discovery", jSONObjectCreateProperties);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void trackPageViewEvent(Pair<String, String> displayAnalytics) {
        DealResultsViewed c53344a = this.eventMap.get(displayAnalytics.m122970e());
        if (c53344a != null) {
            this.clickstreamTracker.track(c53344a, displayAnalytics.m122971f());
        }
    }

    private final void updateDealResultInput(DealDestinationParams params) {
        this._dealResultInputState.setValue(DealDiscoveryResultInput.m270723b(params.convertToQueryParams(), null, AbstractC46506w0.INSTANCE.m146517a(), null, null, 13, null));
    }

    public final void applySearchInput(@NotNull DealDiscoveryResultInput resultInput) {
        Intrinsics.checkNotNullParameter(resultInput, "resultInput");
        this._dealResultInputState.setValue(resultInput);
        this.listingUiModel.m69457j(resultInput);
    }

    public final void fetchDealsData(@NotNull DealDiscoveryResultInput input) {
        Intrinsics.checkNotNullParameter(input, "input");
        this.listingUiModel.m69457j(input);
    }

    public final DealDiscoveryResultInput getCachedDealsSearchInput() {
        return this.dealsSearchInputDataStore.retrieveSearchInput();
    }

    @NotNull
    public final InterfaceC5625s0<DealDiscoveryResultInput> getDealResultInputState() {
        return this.dealResultInputState;
    }

    @NotNull
    public final C23618c getListingUiModel() {
        return this.listingUiModel;
    }

    @NotNull
    public final InterfaceC5605i0<NavigationState> getNavigationState() {
        return this._navigationState;
    }

    @NotNull
    public final C4135s0 getSavedStateHandle() {
        return this.savedStateHandle;
    }

    @NotNull
    public final InterfaceC5625s0<String> getToastState() {
        return this.toastState;
    }

    @NotNull
    public final DealDiscoveryTrackingProvider getTrackingProvider() {
        return this.trackingProvider;
    }

    public final void handleDealDestinationDeepLink(String deeplink) {
        HttpUrl httpUrl;
        DealDestinationParams dealDestinationParams = (deeplink == null || (httpUrl = HttpUrl.INSTANCE.parse(deeplink)) == null) ? null : DeeplinkExtensionKt.getDealDestinationParams(httpUrl);
        if (dealDestinationParams == null || !dealDestinationParams.areRequiredParamsFilled()) {
            return;
        }
        updateDealResultInput(dealDestinationParams);
        navigateToDealDestination(dealDestinationParams);
    }

    public final void launchDealDestinationWithUrl(String url) {
        HttpUrl httpUrl;
        DealDestinationParams dealDestinationParams = (url == null || (httpUrl = HttpUrl.INSTANCE.parse(url)) == null) ? null : DeeplinkExtensionKt.getDealDestinationParams(httpUrl);
        if (dealDestinationParams == null || !dealDestinationParams.areRequiredParamsFilled()) {
            return;
        }
        navigateToDealDestination(dealDestinationParams);
    }

    @NotNull
    public final InterfaceC84046b2 onNotificationPermissionGranted() {
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143171(null), 3, null);
    }

    public final void onTrackingSubscriptionChanged() {
        this.listingUiModel.getTrackingCarouselUiModel().m265401e();
    }

    public final void persistFilters(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> filterCriteria) {
        Intrinsics.checkNotNullParameter(filterCriteria, "filterCriteria");
        InterfaceC5597e0<DealDiscoveryResultInput> interfaceC5597e0 = this._dealResultInputState;
        interfaceC5597e0.setValue(DealDiscoveryResultInput.m270723b(interfaceC5597e0.getValue(), null, null, null, filterCriteria, 7, null));
    }

    public final boolean shouldPersistFilters(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> filterCriteria) {
        Intrinsics.checkNotNullParameter(filterCriteria, "filterCriteria");
        return !FilterUtilsKt.absentSafeEqual(this._dealResultInputState.getValue().m270727e().m146515a(), filterCriteria.m146515a());
    }

    @NotNull
    public final InterfaceC84046b2 showToastMessage(@NotNull String toastMessage) {
        Intrinsics.checkNotNullParameter(toastMessage, "toastMessage");
        return C84086k.m264625d(C4089e1.m18680a(this), null, null, new C143181(toastMessage, null), 3, null);
    }
}
