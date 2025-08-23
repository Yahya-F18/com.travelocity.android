package com.expedia.bookings.interceptors;

import com.expedia.analytics.legacy.LegacyUISPrimeProvider;
import com.expedia.analytics.legacy.UISPrimeMergeInterceptor;
import com.expedia.bookings.Apollo4MigrationInterceptorHelperKt;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Request;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeMergeTraceIdInterceptor.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\nR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/UISPrimeMergeTraceIdInterceptor;", "Lcom/expedia/analytics/legacy/UISPrimeMergeInterceptor;", "uisPrimeProvider", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "isProductAmenitiesTnL", "", "()Z", "isProductAmenitiesTnL$delegate", "Lkotlin/Lazy;", "pathsNotToTrack", "", "", "headersNotToTrack", "batchKey", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "shouldTrackOnThisResponse", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Request;", "resetPropertyTraceId", "", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UISPrimeMergeTraceIdInterceptor implements UISPrimeMergeInterceptor {

    @NotNull
    private final String batchKey;

    @NotNull
    private final List<String> headersNotToTrack;

    /* renamed from: isProductAmenitiesTnL$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isProductAmenitiesTnL;

    @NotNull
    private final List<String> pathsNotToTrack;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    @NotNull
    private final LegacyUISPrimeProvider uisPrimeProvider;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final Map<String, String> lodgingTraceIdMap = C41077t.m123595o(TuplesKt.m122991a("androidPropertyOffersPropertyInfo", null), TuplesKt.m122991a("PropertyOffers", null), TuplesKt.m122991a("PropertySummary", null), TuplesKt.m122991a("PropertySearchQuery", null), TuplesKt.m122991a("PropertySearchMap", null), TuplesKt.m122991a("PropertySearchUniversalFiltersQuery", null), TuplesKt.m122991a("BottomBar", null), TuplesKt.m122991a("PropertySummaryAmenities", null), TuplesKt.m122991a(ProductDetailsIdentifiers.TEST_TAG_AMENITIES, null));

    /* compiled from: UISPrimeMergeTraceIdInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0006\u0010\u0011\u001a\u00020\bR\u001c\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/UISPrimeMergeTraceIdInterceptor$Companion;", "", "<init>", "()V", "lodgingTraceIdMap", "", "", "mergeTraceId", "", Element.JSON_PROPERTY_KEY, ReqResponseLog.KEY_TRACE_ID, "uisPrimeProvider", "Lcom/expedia/analytics/legacy/LegacyUISPrimeProvider;", "batching", "", "isReadyToTriggerPDPMergeCall", "isReadyToTriggerSRPMergeCall", "resetMergedPropertyTraceId", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private final boolean isReadyToTriggerPDPMergeCall(boolean r6) {
            /*
                r5 = this;
                java.lang.String r5 = "PropertyOffers"
                r0 = 0
                r1 = 1
                if (r6 == 0) goto L14
                java.util.Map r6 = com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor.access$getLodgingTraceIdMap$cp()
                java.lang.Object r5 = r6.get(r5)
                if (r5 == 0) goto L12
            L10:
                r5 = r1
                goto L35
            L12:
                r5 = r0
                goto L35
            L14:
                java.util.Map r6 = com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor.access$getLodgingTraceIdMap$cp()
                java.lang.String r2 = "androidPropertyOffersPropertyInfo"
                java.lang.Object r6 = r6.get(r2)
                if (r6 == 0) goto L22
                r6 = r1
                goto L23
            L22:
                r6 = r0
            L23:
                java.util.Map r2 = com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor.access$getLodgingTraceIdMap$cp()
                java.lang.Object r5 = r2.get(r5)
                if (r5 == 0) goto L2f
                r5 = r1
                goto L30
            L2f:
                r5 = r0
            L30:
                if (r6 == 0) goto L12
                if (r5 == 0) goto L12
                goto L10
            L35:
                java.util.Map r6 = com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor.access$getLodgingTraceIdMap$cp()
                java.lang.String r2 = "PropertySummary"
                java.lang.Object r6 = r6.get(r2)
                if (r6 == 0) goto L43
                r6 = r1
                goto L44
            L43:
                r6 = r0
            L44:
                java.util.Map r2 = com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor.access$getLodgingTraceIdMap$cp()
                java.lang.String r3 = "PropertySummaryAmenities"
                java.lang.Object r2 = r2.get(r3)
                if (r2 == 0) goto L52
                r2 = r1
                goto L53
            L52:
                r2 = r0
            L53:
                java.util.Map r3 = com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor.access$getLodgingTraceIdMap$cp()
                java.lang.String r4 = "ProductAmenities"
                java.lang.Object r3 = r3.get(r4)
                if (r3 == 0) goto L61
                r3 = r1
                goto L62
            L61:
                r3 = r0
            L62:
                if (r6 != 0) goto L6b
                if (r2 != 0) goto L6b
                if (r3 == 0) goto L69
                goto L6b
            L69:
                r6 = r0
                goto L6c
            L6b:
                r6 = r1
            L6c:
                if (r5 == 0) goto L71
                if (r6 == 0) goto L71
                return r1
            L71:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor.Companion.isReadyToTriggerPDPMergeCall(boolean):boolean");
        }

        private final boolean isReadyToTriggerSRPMergeCall(boolean batching) {
            return batching ? UISPrimeMergeTraceIdInterceptor.lodgingTraceIdMap.get("PropertySearchQuery") != null : (UISPrimeMergeTraceIdInterceptor.lodgingTraceIdMap.get("PropertySearchQuery") == null || UISPrimeMergeTraceIdInterceptor.lodgingTraceIdMap.get("PropertySearchMap") == null || UISPrimeMergeTraceIdInterceptor.lodgingTraceIdMap.get("PropertySearchUniversalFiltersQuery") == null) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final synchronized void mergeTraceId(String key, String traceId, LegacyUISPrimeProvider uisPrimeProvider, boolean batching) {
            try {
                UISPrimeMergeTraceIdInterceptor.lodgingTraceIdMap.put(key, traceId);
                if (isReadyToTriggerSRPMergeCall(batching) || isReadyToTriggerPDPMergeCall(batching)) {
                    uisPrimeProvider.mergeLodgingTraceId(CollectionsKt.m123352q1(CollectionsKt.m123355s0(UISPrimeMergeTraceIdInterceptor.lodgingTraceIdMap.values())), traceId);
                    resetMergedPropertyTraceId();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }

        public static /* synthetic */ void mergeTraceId$default(Companion companion, String str, String str2, LegacyUISPrimeProvider legacyUISPrimeProvider, boolean z14, int i14, Object obj) {
            if ((i14 & 8) != 0) {
                z14 = false;
            }
            companion.mergeTraceId(str, str2, legacyUISPrimeProvider, z14);
        }

        public final synchronized void resetMergedPropertyTraceId() {
            Iterator it = UISPrimeMergeTraceIdInterceptor.lodgingTraceIdMap.entrySet().iterator();
            while (it.hasNext()) {
                ((Map.Entry) it.next()).setValue(null);
            }
        }

        private Companion() {
        }
    }

    public UISPrimeMergeTraceIdInterceptor(@NotNull LegacyUISPrimeProvider uisPrimeProvider, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(uisPrimeProvider, "uisPrimeProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.uisPrimeProvider = uisPrimeProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.isProductAmenitiesTnL = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.interceptors.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(UISPrimeMergeTraceIdInterceptor.isProductAmenitiesTnL_delegate$lambda$0(this.f48452d));
            }
        });
        this.pathsNotToTrack = C41063f.m123530q("/api/multiitem/v1/hotels", "/api/multiitem/v1/rooms", "/api/multiitem/v1/flights", "/api/multiitem/v1/createTrip");
        this.headersNotToTrack = C41063f.m123530q("ReviewsSummary", "ReviewsList", "LodgingSimilarProperties", "RelevantContentQuery", ProductDetailsIdentifiers.TEST_TAG_PROPERTY_PRICE_SUMMARY, "PropertyLevelOffersMessage", "PropertyRoomScores", "PropertySummaryHighlightedBenefits", "androidFlightsResultsFlightsSearch", "androidFlightsRateDetailFlightsDetailLoaded");
        this.batchKey = "BATCHKEY";
    }

    private final boolean isProductAmenitiesTnL() {
        return ((Boolean) this.isProductAmenitiesTnL.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isProductAmenitiesTnL_delegate$lambda$0(UISPrimeMergeTraceIdInterceptor uISPrimeMergeTraceIdInterceptor) {
        return uISPrimeMergeTraceIdInterceptor.tnLEvaluator.isVariant(TnLMVTValue.PRODUCT_AMENITIES_CLICK_STREAM, false);
    }

    private final boolean shouldTrackOnThisResponse(Request request) {
        String operationNameOrThrow = Apollo4MigrationInterceptorHelperKt.getOperationNameOrThrow(request);
        if (this.pathsNotToTrack.contains(request.url().encodedPath())) {
            return false;
        }
        return operationNameOrThrow.length() == 0 || !this.headersNotToTrack.contains(operationNameOrThrow);
    }

    /* JADX WARN: Code restructure failed: missing block: B:79:0x0184, code lost:
    
        r10.uisPrimeProvider.mergeTraceId(kotlin.collections.C41062e.m123518e(r5), r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018d, code lost:
    
        return r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a3  */
    @Override // okhttp3.Interceptor
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public okhttp3.Response intercept(@org.jetbrains.annotations.NotNull okhttp3.Interceptor.Chain r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.interceptors.UISPrimeMergeTraceIdInterceptor.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }

    @Override // com.expedia.analytics.legacy.UISPrimeMergeInterceptor
    public void resetPropertyTraceId() {
        INSTANCE.resetMergedPropertyTraceId();
    }
}
