package com.expedia.flights.error.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.Screen;
import com.expedia.flights.shared.statemanagers.ErrorFetcher;
import com.expedia.flights.shared.tracking.ExtensionUtil;
import com.expedia.flights.shared.tracking.FlightsPageIdentityProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p415lq.ErrorMessaging;
import p415lq.FlightsAction;
import p415lq.FlightsActionableErrorMessaging;
import p415lq.FlightsAnalytics;
import p415lq.FlightsNoFlightsFoundActionButtonFragment;
import p415lq.FlightsNoFlightsFoundWithAirportMessaging;
import p415lq.FlightsNoFlightsFoundWithFilterMessaging;

/* compiled from: FlightsErrorTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u00110\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001c\u001a\u00020\u00142\n\u0010\u001b\u001a\u00060\u0019j\u0002`\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0016\u0010\"\u001a\u0004\u0018\u00010!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u0012\u0012\u0006\u0012\u0004\u0018\u00010%\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R3\u0010.\u001a\u00060\u0019j\u0002`\u001a2\n\u0010(\u001a\u00060\u0019j\u0002`\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010\u001d¨\u0006/"}, m122960d2 = {"Lcom/expedia/flights/error/tracking/FlightsErrorTrackingImpl;", "Lcom/expedia/flights/error/tracking/FlightsErrorTracking;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/flights/shared/statemanagers/ErrorFetcher;", "errorFetcher", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "flightsPageIdentityProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/flights/shared/tracking/ExtensionUtil;", "extensionUtil", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/flights/shared/statemanagers/ErrorFetcher;Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/flights/shared/tracking/ExtensionUtil;)V", "Lcom/expedia/flights/shared/Screen;", "screen", "", "Lkotlin/Pair;", "", "analytics", "", "trackClickEvent", "(Lcom/expedia/flights/shared/Screen;Ljava/util/List;)V", "trackErrorButtonClick", "(Lcom/expedia/flights/shared/Screen;)V", "", "Lcom/expedia/flights/results/LegNumber;", "value", "updateLegNumber", "(I)V", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/flights/shared/tracking/FlightsPageIdentityProvider;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Llq/f1;", "errorData", "Llq/f1;", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Ljava/util/Map;", "<set-?>", "legNumber$delegate", "Lkotlin/properties/ReadWriteProperty;", "getLegNumber", "()I", "setLegNumber", FlightsConstants.LEG_NUMBER, "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class FlightsErrorTrackingImpl implements FlightsErrorTracking {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(FlightsErrorTrackingImpl.class, FlightsConstants.LEG_NUMBER, "getLegNumber()I", 0))};
    public static final int $stable = 8;
    private final ErrorMessaging errorData;
    private Map<String, ? extends Object> extensions;

    @NotNull
    private final FlightsPageIdentityProvider flightsPageIdentityProvider;

    /* renamed from: legNumber$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty legNumber;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* compiled from: FlightsErrorTrackingImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Screen.values().length];
            try {
                iArr[Screen.RESULTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Screen.RATE_DETAILS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public FlightsErrorTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ErrorFetcher errorFetcher, @NotNull FlightsPageIdentityProvider flightsPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider, @NotNull ExtensionUtil extensionUtil) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(errorFetcher, "errorFetcher");
        Intrinsics.checkNotNullParameter(flightsPageIdentityProvider, "flightsPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(extensionUtil, "extensionUtil");
        this.uisPrimeTracking = uisPrimeTracking;
        this.flightsPageIdentityProvider = flightsPageIdentityProvider;
        this.parentViewProvider = parentViewProvider;
        this.errorData = errorFetcher.getErrorData();
        this.legNumber = Delegates.f160366a.m123904a();
        this.extensions = extensionUtil.extractExtension(errorFetcher.getExtensionData());
    }

    private final int getLegNumber() {
        return ((Number) this.legNumber.getValue(this, $$delegatedProperties[0])).intValue();
    }

    private final void setLegNumber(int i14) {
        this.legNumber.setValue(this, $$delegatedProperties[0], Integer.valueOf(i14));
    }

    private final void trackClickEvent(Screen screen, List<Pair<String, String>> analytics) {
        UISPrimeData.PageIdentity resultsPageIdentity;
        UISPrimeData.ParentView parentView;
        int i14 = WhenMappings.$EnumSwitchMapping$0[screen.ordinal()];
        if (i14 == 1) {
            resultsPageIdentity = this.flightsPageIdentityProvider.getResultsPageIdentity(getLegNumber());
            parentView = this.parentViewProvider.getParentView(this.extensions);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            resultsPageIdentity = this.flightsPageIdentityProvider.getRateDetailsPageIdentity();
            parentView = this.parentViewProvider.getParentView(this.extensions);
        }
        this.uisPrimeTracking.trackReferrer(analytics, resultsPageIdentity, parentView, EventType.Click.INSTANCE);
    }

    @Override // com.expedia.flights.error.tracking.FlightsErrorTracking
    public void trackErrorButtonClick(@NotNull Screen screen) {
        FlightsNoFlightsFoundWithFilterMessaging flightsNoFlightsFoundWithFilterMessaging;
        FlightsNoFlightsFoundWithFilterMessaging.ClearFiltersAction clearFiltersAction;
        FlightsAction flightsAction;
        List<FlightsAction.AnalyticsList> listM141397b;
        FlightsActionableErrorMessaging.Action action;
        FlightsAction flightsAction2;
        List<FlightsAction.AnalyticsList> listM141397b2;
        FlightsNoFlightsFoundActionButtonFragment flightsNoFlightsFoundActionButtonFragment;
        FlightsNoFlightsFoundActionButtonFragment.ClientAction clientAction;
        List<FlightsNoFlightsFoundActionButtonFragment.AnalyticsList> listM141273a;
        FlightsNoFlightsFoundActionButtonFragment.AnalyticsList analyticsList;
        FlightsNoFlightsFoundWithAirportMessaging flightsNoFlightsFoundWithAirportMessaging;
        List<FlightsNoFlightsFoundWithAirportMessaging.Action> listM142083a;
        Intrinsics.checkNotNullParameter(screen, "screen");
        ErrorMessaging errorMessaging = this.errorData;
        ArrayList arrayList = null;
        FlightsNoFlightsFoundWithAirportMessaging.Action action2 = (errorMessaging == null || (flightsNoFlightsFoundWithAirportMessaging = errorMessaging.getFlightsNoFlightsFoundWithAirportMessaging()) == null || (listM142083a = flightsNoFlightsFoundWithAirportMessaging.m142083a()) == null) ? null : (FlightsNoFlightsFoundWithAirportMessaging.Action) CollectionsKt.m123365x0(listM142083a, 0);
        ClientSideAnalytics clientSideAnalytics = (action2 == null || (flightsNoFlightsFoundActionButtonFragment = action2.getFlightsNoFlightsFoundActionButtonFragment()) == null || (clientAction = flightsNoFlightsFoundActionButtonFragment.getClientAction()) == null || (listM141273a = clientAction.m141273a()) == null || (analyticsList = (FlightsNoFlightsFoundActionButtonFragment.AnalyticsList) CollectionsKt.m123365x0(listM141273a, 0)) == null) ? null : analyticsList.getClientSideAnalytics();
        if (clientSideAnalytics != null) {
            trackClickEvent(screen, FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics));
        }
        ErrorMessaging errorMessaging2 = this.errorData;
        if ((errorMessaging2 != null ? errorMessaging2.getFlightsActionableErrorMessaging() : null) != null) {
            FlightsActionableErrorMessaging flightsActionableErrorMessaging = this.errorData.getFlightsActionableErrorMessaging();
            if (flightsActionableErrorMessaging != null && (action = flightsActionableErrorMessaging.getAction()) != null && (flightsAction2 = action.getFlightsAction()) != null && (listM141397b2 = flightsAction2.m141397b()) != null) {
                List<FlightsAction.AnalyticsList> list = listM141397b2;
                arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((FlightsAction.AnalyticsList) it.next()).getFlightsAnalytics());
                }
            }
        } else {
            ErrorMessaging errorMessaging3 = this.errorData;
            if ((errorMessaging3 != null ? errorMessaging3.getFlightsNoFlightsFoundWithFilterMessaging() : null) != null && (flightsNoFlightsFoundWithFilterMessaging = this.errorData.getFlightsNoFlightsFoundWithFilterMessaging()) != null && (clearFiltersAction = flightsNoFlightsFoundWithFilterMessaging.getClearFiltersAction()) != null && (flightsAction = clearFiltersAction.getFlightsAction()) != null && (listM141397b = flightsAction.m141397b()) != null) {
                List<FlightsAction.AnalyticsList> list2 = listM141397b;
                arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it4 = list2.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((FlightsAction.AnalyticsList) it4.next()).getFlightsAnalytics());
                }
            }
        }
        if (clientSideAnalytics != null || arrayList == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            C41068k.m123544E(arrayList2, FlightsSearchGraphQLExtensionsKt.toAnalytics((FlightsAnalytics) it5.next()));
        }
        trackClickEvent(screen, arrayList2);
    }

    @Override // com.expedia.flights.error.tracking.FlightsErrorTracking
    public void updateLegNumber(int value) {
        setLegNumber(value);
    }
}
