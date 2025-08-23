package com.expedia.cars.analytics;

import com.expedia.analytics.legacy.AppAnalytics;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.cars.common.CarsPageIdentityProvider;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tl.CarAnalytics;

/* compiled from: CarsBaseTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0016J%\u0010\u001c\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00132\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010(R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010,R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001b\u00107\u001a\u0002038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010/\u001a\u0004\b5\u00106R$\u0010<\u001a\u0012\u0012\u0004\u0012\u00020$\u0012\u0006\u0012\u0004\u0018\u000109\u0018\u0001088&X¦\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;¨\u0006="}, m122960d2 = {"Lcom/expedia/cars/analytics/CarsBaseTrackingImpl;", "Lcom/expedia/cars/analytics/CarsTracking;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "uisPrimeTracking", "Lcom/expedia/cars/common/CarsPageIdentityProvider;", "pageIdentityProvider", "Lcom/expedia/analytics/legacy/AppAnalytics;", "appAnalytics", "Lcom/expedia/cars/analytics/CarsPageLoadOmnitureTracking;", "carsPageLoadOmnitureTracking", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "firebaseCrashlyticsLogger", "<init>", "(Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/cars/common/CarsPageIdentityProvider;Lcom/expedia/analytics/legacy/AppAnalytics;Lcom/expedia/cars/analytics/CarsPageLoadOmnitureTracking;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "", "Ltl/j;", "analytics", "", "trackClick", "(Ljava/util/List;)V", "(Ltl/j;)V", "trackImpression", "Lcom/expedia/analytics/tracking/data/UISPrimeData;", C20312i.f69494e, "", "addPageIdentifier", "trackCustomEvents", "(Ljava/util/List;Z)V", "trackOmnitureEvent", "()V", "", "loadTimeInMillis", "trackPageUsableTime", "(J)V", "", "getPageName", "()Ljava/lang/String;", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "Lcom/expedia/cars/common/CarsPageIdentityProvider;", "Lcom/expedia/analytics/legacy/AppAnalytics;", "Lcom/expedia/cars/analytics/CarsPageLoadOmnitureTracking;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "Lkotlin/Lazy;", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "pageIdentity$delegate", "getPageIdentity", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", CarConstants.KEY_PAGE_IDENTITY, "", "", "getExtensions", "()Ljava/util/Map;", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public abstract class CarsBaseTrackingImpl implements CarsTracking {
    public static final int $stable = 8;

    @NotNull
    private final AppAnalytics appAnalytics;

    @NotNull
    private final CarsPageLoadOmnitureTracking carsPageLoadOmnitureTracking;

    @NotNull
    private final FirebaseCrashlyticsLogger firebaseCrashlyticsLogger;

    /* renamed from: pageIdentity$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy pageIdentity;

    @NotNull
    private final CarsPageIdentityProvider pageIdentityProvider;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    public CarsBaseTrackingImpl(@NotNull ParentViewProvider parentViewProvider, @NotNull UISPrimeTracking uisPrimeTracking, @NotNull CarsPageIdentityProvider pageIdentityProvider, @NotNull AppAnalytics appAnalytics, @NotNull CarsPageLoadOmnitureTracking carsPageLoadOmnitureTracking, @NotNull FirebaseCrashlyticsLogger firebaseCrashlyticsLogger) {
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(pageIdentityProvider, "pageIdentityProvider");
        Intrinsics.checkNotNullParameter(appAnalytics, "appAnalytics");
        Intrinsics.checkNotNullParameter(carsPageLoadOmnitureTracking, "carsPageLoadOmnitureTracking");
        Intrinsics.checkNotNullParameter(firebaseCrashlyticsLogger, "firebaseCrashlyticsLogger");
        this.parentViewProvider = parentViewProvider;
        this.uisPrimeTracking = uisPrimeTracking;
        this.pageIdentityProvider = pageIdentityProvider;
        this.appAnalytics = appAnalytics;
        this.carsPageLoadOmnitureTracking = carsPageLoadOmnitureTracking;
        this.firebaseCrashlyticsLogger = firebaseCrashlyticsLogger;
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.analytics.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarsBaseTrackingImpl.parentView_delegate$lambda$0(this.f49859d);
            }
        });
        this.pageIdentity = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.cars.analytics.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CarsBaseTrackingImpl.pageIdentity_delegate$lambda$1(this.f49860d);
            }
        });
    }

    private final UISPrimeData.PageIdentity getPageIdentity() {
        return (UISPrimeData.PageIdentity) this.pageIdentity.getValue();
    }

    private final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.PageIdentity pageIdentity_delegate$lambda$1(CarsBaseTrackingImpl carsBaseTrackingImpl) {
        return carsBaseTrackingImpl.pageIdentityProvider.getResultsPageIdentity(carsBaseTrackingImpl.getExtensions());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$0(CarsBaseTrackingImpl carsBaseTrackingImpl) {
        return carsBaseTrackingImpl.parentViewProvider.getParentView(carsBaseTrackingImpl.getExtensions());
    }

    public abstract Map<String, Object> getExtensions();

    @Override // com.expedia.cars.analytics.CarsTracking
    @NotNull
    public String getPageName() {
        return getPageIdentity().getPageIdentifier();
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackClick(@NotNull List<CarAnalytics> analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        UISPrimeTracking uISPrimeTracking = this.uisPrimeTracking;
        List<CarAnalytics> list = analytics;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (CarAnalytics carAnalytics : list) {
            arrayList.add(new Pair<>(carAnalytics.getReferrerId(), carAnalytics.getLinkName()));
        }
        uISPrimeTracking.trackReferrer(arrayList, getPageIdentity(), getParentView(), EventType.Click.INSTANCE);
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackCustomEvents(@NotNull List<? extends UISPrimeData> messages, boolean addPageIdentifier) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (addPageIdentifier) {
            messages = CollectionsKt.m123319V0(C41063f.m123530q(getPageIdentity(), getParentView()), messages);
        }
        AppAnalytics appAnalytics = this.appAnalytics;
        List<? extends UISPrimeData> list = messages;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (UISPrimeData uISPrimeData : list) {
            arrayList.add(new AnalyticsMicroMessage(uISPrimeData.getSchemaName(), uISPrimeData));
        }
        appAnalytics.trackCustomMicroMessages(arrayList);
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackImpression(@NotNull CarAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.uisPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(analytics.getReferrerId(), analytics.getLinkName())), getPageIdentity(), getParentView(), EventType.Impression.INSTANCE);
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackOmnitureEvent() {
        try {
            Map<String, ? extends Object> extensions = getExtensions();
            if (extensions != null) {
                this.carsPageLoadOmnitureTracking.trackBEXAPIResults(extensions);
            }
        } catch (Exception e14) {
            this.firebaseCrashlyticsLogger.logException(e14);
        }
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackPageUsableTime(long loadTimeInMillis) {
        UISPrimeTracking.DefaultImpls.trackPageUsableTime$default(this.uisPrimeTracking, loadTimeInMillis, null, getPageIdentity(), getParentView(), 2, null);
    }

    @Override // com.expedia.cars.analytics.CarsTracking
    public void trackClick(@NotNull CarAnalytics analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.uisPrimeTracking.trackReferrer(C41062e.m123518e(new Pair(analytics.getReferrerId(), analytics.getLinkName())), getPageIdentity(), getParentView(), EventType.Click.INSTANCE);
    }
}
