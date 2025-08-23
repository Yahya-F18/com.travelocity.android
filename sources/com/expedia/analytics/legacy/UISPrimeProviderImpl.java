package com.expedia.analytics.legacy;

import com.expedia.analytics.legacy.UISPrimeProviderImpl;
import com.expedia.analytics.legacy.omnitureData.OmnitureData;
import com.expedia.analytics.legacy.omnitureData.UISPrimeDataMapper;
import com.expedia.analytics.legacy.uisprime.UISPrimeMergeTraceIdContent;
import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.uisPrime.AnalyticsMicroMessage;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.UISPrimeService;
import com.expedia.analytics.tracking.uisPrime.UUIDProvider;
import com.expedia.analytics.tracking.uisPrime.UserDataProvider;
import com.expedia.analytics.tracking.uisPrime.trace.UISPrimeUserTraceIdContent;
import com.expedia.bookings.analytics.PageData;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.ObservableExtensionsKt;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.cars.utils.Extensions;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import ws3.InterfaceC80856x;
import xs3.InterfaceC83962c;

/* compiled from: LegacyUISPrimeProvider.kt */
@Metadata(m122959d1 = {"\u0000o\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\b\u0005*\u00019\u0018\u0000 <2\u00020\u0001:\u0001<B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJU\u0010\u001e\u001a\u00020\u001d2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0016\b\u0002\u0010\u001c\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001b0\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b!\u0010\"J9\u0010#\u001a\u00020\u001d2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b#\u0010$J!\u0010&\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010&\u001a\u00020\u001d2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016¢\u0006\u0004\b&\u0010)J7\u0010&\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010*J\u000f\u0010+\u001a\u00020\u001dH\u0016¢\u0006\u0004\b+\u0010,J%\u0010/\u001a\u00020\u001d2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b/\u00100J!\u00101\u001a\u00020\u001d2\b\u0010%\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b1\u0010'J%\u00102\u001a\u00020\u001d2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u0006\u0010.\u001a\u00020\u0010H\u0016¢\u0006\u0004\b2\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006="}, m122960d2 = {"Lcom/expedia/analytics/legacy/UISPrimeProviderImpl;", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "Lcom/expedia/analytics/legacy/omnitureData/UISPrimeDataMapper;", "dataMapper", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "uisPrimeLogger", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/analytics/tracking/uisPrime/UUIDProvider;", "uuidProvider", "Lcom/expedia/analytics/tracking/uisPrime/UserDataProvider;", "userDataProvider", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/analytics/legacy/omnitureData/UISPrimeDataMapper;Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/analytics/tracking/uisPrime/UUIDProvider;Lcom/expedia/analytics/tracking/uisPrime/UserDataProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, "Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;", "omnitureData", "Lcom/expedia/analytics/tracking/uisPrime/EventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "Lcom/expedia/analytics/tracking/uisPrime/AnalyticsMicroMessage;", "customMessages", "Lws3/x;", "Lretrofit2/Response;", "", "traceIdObservable", "", "mapDataAndLogMessages", "(Ljava/lang/String;Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;Lcom/expedia/analytics/tracking/uisPrime/EventType;Ljava/util/List;Lws3/x;)V", "", "shouldAppendUserObject", "()Z", "trackAction", "(Ljava/lang/String;Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;Lcom/expedia/analytics/tracking/uisPrime/EventType;Ljava/util/List;)V", "appState", "trackState", "(Ljava/lang/String;Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;)V", C20312i.f69494e, "(Ljava/util/List;)V", "(Ljava/lang/String;Lcom/expedia/analytics/legacy/omnitureData/OmnitureData;Ljava/util/List;Lcom/expedia/analytics/tracking/uisPrime/EventType;)V", "getUserTraceId", "()V", "traceIds", "traceIdOfTheView", "mergeTraceId", "(Ljava/util/List;Ljava/lang/String;)V", "trackStateAndMerge", "mergeLodgingTraceId", "Lcom/expedia/analytics/legacy/omnitureData/UISPrimeDataMapper;", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeService;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/analytics/tracking/uisPrime/UUIDProvider;", "Lcom/expedia/analytics/tracking/uisPrime/UserDataProvider;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "com/expedia/analytics/legacy/UISPrimeProviderImpl$captureTraceIdObserver$1", "captureTraceIdObserver", "Lcom/expedia/analytics/legacy/UISPrimeProviderImpl$captureTraceIdObserver$1;", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimeProviderImpl implements LegacyUISPrimeProvider {
    private static InterfaceC83962c flightsTraceIdDisposable;
    private static String userTraceId;
    private static InterfaceC83962c userTraceIdDisposable;

    @NotNull
    private final UISPrimeProviderImpl$captureTraceIdObserver$1 captureTraceIdObserver;

    @NotNull
    private final UISPrimeDataMapper dataMapper;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final UISPrimeService uisPrimeLogger;

    @NotNull
    private final UserDataProvider userDataProvider;

    @NotNull
    private final UUIDProvider uuidProvider;

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final List<String> traceIdMergeQueue = new ArrayList();

    /* compiled from: LegacyUISPrimeProvider.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\tR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/analytics/legacy/UISPrimeProviderImpl$Companion;", "", "<init>", "()V", "", "userTraceId", "Ljava/lang/String;", "Lxs3/c;", "userTraceIdDisposable", "Lxs3/c;", "flightsTraceIdDisposable", "", "traceIdMergeQueue", "Ljava/util/List;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.expedia.analytics.legacy.UISPrimeProviderImpl$captureTraceIdObserver$1] */
    public UISPrimeProviderImpl(@NotNull UISPrimeDataMapper dataMapper, @NotNull UISPrimeService uisPrimeLogger, @NotNull FeatureSource featureSource, @NotNull UUIDProvider uuidProvider, @NotNull UserDataProvider userDataProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(dataMapper, "dataMapper");
        Intrinsics.checkNotNullParameter(uisPrimeLogger, "uisPrimeLogger");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(uuidProvider, "uuidProvider");
        Intrinsics.checkNotNullParameter(userDataProvider, "userDataProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.dataMapper = dataMapper;
        this.uisPrimeLogger = uisPrimeLogger;
        this.featureSource = featureSource;
        this.uuidProvider = uuidProvider;
        this.userDataProvider = userDataProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.captureTraceIdObserver = new InterfaceC80856x<Response<Object>>() { // from class: com.expedia.analytics.legacy.UISPrimeProviderImpl$captureTraceIdObserver$1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c d14) {
                Intrinsics.checkNotNullParameter(d14, "d");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Response<Object> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                UISPrimeProviderImpl.Companion unused = UISPrimeProviderImpl.Companion;
                UISPrimeProviderImpl.userTraceId = response.headers().get(Extensions.KEY_TRACE_ID);
                String str = UISPrimeProviderImpl.userTraceId;
                if (str == null || UISPrimeProviderImpl.traceIdMergeQueue.isEmpty()) {
                    return;
                }
                this.this$0.mergeTraceId(UISPrimeProviderImpl.traceIdMergeQueue, str);
                UISPrimeProviderImpl.traceIdMergeQueue.clear();
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        };
    }

    private final void mapDataAndLogMessages(String linkName, OmnitureData omnitureData, EventType eventType, List<AnalyticsMicroMessage> customMessages, InterfaceC80856x<Response<Object>> traceIdObservable) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.dataMapper.getMicroMessages(linkName, omnitureData, eventType));
        if (customMessages != null) {
            arrayList.addAll(customMessages);
        }
        if ((this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getEnableUISPrimeLogging()) || customMessages != null) && !arrayList.isEmpty()) {
            PageData pageData = omnitureData.getPageData();
            String pageIdHeaderString = pageData != null ? pageData.getPageIdHeaderString() : null;
            String traceIdOfTheView = pageData != null ? pageData.getTraceIdOfTheView() : null;
            if (traceIdOfTheView == null) {
                traceIdOfTheView = this.uuidProvider.getUUID();
            }
            String str = traceIdOfTheView;
            if (shouldAppendUserObject()) {
                arrayList.add(new AnalyticsMicroMessage(RewardsTrackingProviderFactoryKt.USER, this.userDataProvider.getUserData()));
            }
            if (traceIdObservable == null) {
                UISPrimeService.DefaultImpls.logMicroMessages$default(this.uisPrimeLogger, arrayList, str, pageIdHeaderString, null, 8, null);
                return;
            }
            InterfaceC83962c interfaceC83962c = flightsTraceIdDisposable;
            if (interfaceC83962c != null) {
                interfaceC83962c.dispose();
            }
            flightsTraceIdDisposable = ObservableExtensionsKt.subscribeObserver(UISPrimeService.DefaultImpls.logMicroMessagesObservable$default(this.uisPrimeLogger, arrayList, str, null, 4, null), traceIdObservable);
        }
    }

    public static /* synthetic */ void mapDataAndLogMessages$default(UISPrimeProviderImpl uISPrimeProviderImpl, String str, OmnitureData omnitureData, EventType eventType, List list, InterfaceC80856x interfaceC80856x, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            eventType = EventType.Click.INSTANCE;
        }
        uISPrimeProviderImpl.mapDataAndLogMessages(str, omnitureData, eventType, (i14 & 8) != 0 ? null : list, (i14 & 16) != 0 ? null : interfaceC80856x);
    }

    private final boolean shouldAppendUserObject() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.UISPRIME_POPULATE_USER_OBJECT_IN_EVERY_CALL, false, 2, null);
    }

    @Override // com.expedia.analytics.legacy.LegacyUISPrimeProvider
    public void getUserTraceId() {
        InterfaceC83962c interfaceC83962c = userTraceIdDisposable;
        if (interfaceC83962c != null) {
            interfaceC83962c.dispose();
        }
        UISPrimeData.User userData = this.userDataProvider.getUserData();
        userTraceIdDisposable = ObservableExtensionsKt.subscribeObserver(UISPrimeService.DefaultImpls.logMicroMessagesObservable$default(this.uisPrimeLogger, C41062e.m123518e(new AnalyticsMicroMessage(RewardsTrackingProviderFactoryKt.USER, new UISPrimeUserTraceIdContent(userData.getRegistered(), userData.getTuid(), userData.getUserType(), userData.getExpUserId(), userData.getSoftAccount()))), this.uuidProvider.getUUID(), null, 4, null), this.captureTraceIdObserver);
    }

    @Override // com.expedia.analytics.legacy.LegacyUISPrimeProvider
    public void mergeLodgingTraceId(@NotNull List<String> traceIds, @NotNull String traceIdOfTheView) {
        Intrinsics.checkNotNullParameter(traceIds, "traceIds");
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        if (traceIds.isEmpty()) {
            return;
        }
        UISPrimeService.DefaultImpls.logMicroMessages$default(this.uisPrimeLogger, C41062e.m123518e(new AnalyticsMicroMessage("mergeTraces", new UISPrimeMergeTraceIdContent(traceIds))), traceIdOfTheView, null, null, 12, null);
    }

    @Override // com.expedia.analytics.legacy.LegacyUISPrimeProvider
    public void mergeTraceId(@NotNull List<String> traceIds, @NotNull String traceIdOfTheView) {
        Intrinsics.checkNotNullParameter(traceIds, "traceIds");
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        if (traceIds.isEmpty()) {
            return;
        }
        String str = userTraceId;
        if (str == null) {
            traceIdMergeQueue.addAll(traceIds);
            getUserTraceId();
            return;
        }
        Intrinsics.m123812g(str);
        List listM123533t = C41063f.m123533t(str);
        listM123533t.addAll(traceIds);
        UISPrimeService.DefaultImpls.logMicroMessages$default(this.uisPrimeLogger, C41062e.m123518e(new AnalyticsMicroMessage("mergeTraces", new UISPrimeMergeTraceIdContent(listM123533t))), traceIdOfTheView, null, null, 12, null);
    }

    @Override // com.expedia.analytics.legacy.LegacyUISPrimeProvider
    public void trackAction(String linkName, @NotNull OmnitureData omnitureData, @NotNull EventType eventType, List<AnalyticsMicroMessage> customMessages) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        mapDataAndLogMessages$default(this, linkName, omnitureData, eventType, customMessages, null, 16, null);
    }

    @Override // com.expedia.analytics.legacy.LegacyUISPrimeProvider
    public void trackState(String appState, @NotNull OmnitureData omnitureData) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        mapDataAndLogMessages$default(this, appState, omnitureData, null, null, null, 28, null);
    }

    @Override // com.expedia.analytics.legacy.LegacyUISPrimeProvider
    public void trackStateAndMerge(String appState, @NotNull OmnitureData omnitureData) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        PageData pageData = omnitureData.getPageData();
        final String traceIdOfTheView = pageData != null ? pageData.getTraceIdOfTheView() : null;
        mapDataAndLogMessages$default(this, appState, omnitureData, null, null, new InterfaceC80856x<Response<Object>>() { // from class: com.expedia.analytics.legacy.UISPrimeProviderImpl.trackStateAndMerge.1
            @Override // ws3.InterfaceC80856x
            public void onError(Throwable e14) {
                Intrinsics.checkNotNullParameter(e14, "e");
            }

            @Override // ws3.InterfaceC80856x
            public void onSubscribe(InterfaceC83962c d14) {
                Intrinsics.checkNotNullParameter(d14, "d");
            }

            @Override // ws3.InterfaceC80856x
            public void onNext(Response<Object> response) {
                String str;
                Intrinsics.checkNotNullParameter(response, "response");
                String str2 = response.headers().get(Extensions.KEY_TRACE_ID);
                if (str2 == null || (str = traceIdOfTheView) == null) {
                    return;
                }
                UISPrimeService.DefaultImpls.logMicroMessages$default(this.uisPrimeLogger, C41062e.m123518e(new AnalyticsMicroMessage("mergeTraces", new UISPrimeMergeTraceIdContent(C41063f.m123530q(str, str2)))), traceIdOfTheView, null, null, 12, null);
            }

            @Override // ws3.InterfaceC80856x
            public void onComplete() {
            }
        }, 12, null);
    }

    @Override // com.expedia.analytics.legacy.LegacyUISPrimeProvider
    public void trackState(@NotNull List<AnalyticsMicroMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        if (messages.isEmpty() || !this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getEnableUISPrimeLogging())) {
            return;
        }
        UISPrimeService.DefaultImpls.logMicroMessages$default(this.uisPrimeLogger, messages, this.uuidProvider.getUUID(), null, null, 12, null);
    }

    @Override // com.expedia.analytics.legacy.LegacyUISPrimeProvider
    public void trackState(String appState, @NotNull OmnitureData omnitureData, @NotNull List<AnalyticsMicroMessage> messages, @NotNull EventType eventType) {
        Intrinsics.checkNotNullParameter(omnitureData, "omnitureData");
        Intrinsics.checkNotNullParameter(messages, "messages");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        mapDataAndLogMessages$default(this, appState, omnitureData, eventType, messages, null, 16, null);
    }
}
