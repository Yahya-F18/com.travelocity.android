package com.expedia.bookings.interceptors.customheader;

import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomHeaderInterceptor.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0014\u0010\u000e\u001a\u00020\u000f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fJ\u0010\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/customheader/CustomHeaderInterceptor;", "Lokhttp3/Interceptor;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "dataSource", "Lcom/expedia/bookings/interceptors/customheader/KeyValueDataSource;", "Lcom/expedia/bookings/interceptors/customheader/CustomHeaderData;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/interceptors/customheader/KeyValueDataSource;)V", "getDataSource", "()Lcom/expedia/bookings/interceptors/customheader/KeyValueDataSource;", "customHeaders", "", "Lcom/expedia/bookings/interceptors/customheader/CustomHeader;", "setCustomHeaders", "", "intercept", "Lokhttp3/Response;", Constants.HOTEL_FILTER_CHAIN, "Lokhttp3/Interceptor$Chain;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CustomHeaderInterceptor implements Interceptor {

    @NotNull
    public static final String EALO_SHADOW_VALUE = "experience-api-lodging-offers-shadow";

    @NotNull
    public static final String EALP_SHADOW_VALUE = "experience-api-lodging-property-shadow";

    @NotNull
    public static final String EALR_SHADOW_VALUE = "experience-api-lodging-reviews-shadow";

    @NotNull
    public static final String EALS_SHADOW_VALUE = "experience-api-lodging-search-shadow";

    @NotNull
    public static final String PDEA_SHADOW_VALUE = "product-details-experience-api-shadow";

    @NotNull
    public static final String SHADOW_HEADER_KEY = "route-to-environment";

    @NotNull
    private List<CustomHeader> customHeaders;

    @NotNull
    private final KeyValueDataSource<CustomHeaderData> dataSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: CustomHeaderInterceptor.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u0012\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\tH\u0002R\u000e\u0010\u000f\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000eX\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/customheader/CustomHeaderInterceptor$Companion;", "", "<init>", "()V", "addHeader", "", "builder", "Lokhttp3/Request$Builder;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "customHeaderList", "", "Lcom/expedia/bookings/interceptors/customheader/CustomHeader;", "buildShadowHeader", "", "SHADOW_HEADER_KEY", "PDEA_SHADOW_VALUE", "EALP_SHADOW_VALUE", "EALO_SHADOW_VALUE", "EALS_SHADOW_VALUE", "EALR_SHADOW_VALUE", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addHeader(Request.Builder builder, TnLEvaluator tnLEvaluator) {
            String strBuildShadowHeader = buildShadowHeader(tnLEvaluator);
            if (strBuildShadowHeader != null) {
                builder.addHeader(CustomHeaderInterceptor.SHADOW_HEADER_KEY, strBuildShadowHeader);
            }
        }

        private final String buildShadowHeader(TnLEvaluator tnLEvaluator) {
            TnLMVTValue tnLMVTValue = TnLMVTValue.NATIVE_CRITICAL_PATH_TEST_SHADOW_HEADER;
            if (TnLEvaluator.DefaultImpls.isVariantNth$default(tnLEvaluator, tnLMVTValue, 1, false, 4, null)) {
                return CustomHeaderInterceptor.PDEA_SHADOW_VALUE;
            }
            if (TnLEvaluator.DefaultImpls.isVariantNth$default(tnLEvaluator, tnLMVTValue, 2, false, 4, null)) {
                return CustomHeaderInterceptor.EALP_SHADOW_VALUE;
            }
            if (TnLEvaluator.DefaultImpls.isVariantNth$default(tnLEvaluator, tnLMVTValue, 3, false, 4, null)) {
                return CustomHeaderInterceptor.EALO_SHADOW_VALUE;
            }
            if (TnLEvaluator.DefaultImpls.isVariantNth$default(tnLEvaluator, tnLMVTValue, 4, false, 4, null)) {
                return CustomHeaderInterceptor.EALS_SHADOW_VALUE;
            }
            if (TnLEvaluator.DefaultImpls.isVariantNth$default(tnLEvaluator, tnLMVTValue, 5, false, 4, null)) {
                return CustomHeaderInterceptor.EALR_SHADOW_VALUE;
            }
            return null;
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void addHeader(Request.Builder builder, List<CustomHeader> customHeaderList) {
            if (customHeaderList.isEmpty()) {
                return;
            }
            for (CustomHeader customHeader : customHeaderList) {
                builder.addHeader(customHeader.getName(), customHeader.getProperty().getValue());
            }
        }
    }

    public CustomHeaderInterceptor(@NotNull TnLEvaluator tnLEvaluator, @NotNull KeyValueDataSource<CustomHeaderData> dataSource) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        this.tnLEvaluator = tnLEvaluator;
        this.dataSource = dataSource;
        this.customHeaders = C41063f.m123527n();
        Map<String, CustomHeaderData> entries = dataSource.getEntries();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, CustomHeaderData> entry : entries.entrySet()) {
            if (entry.getValue().getEnabled()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            arrayList.add(new CustomHeader((String) entry2.getKey(), (CustomHeaderData) entry2.getValue()));
        }
        setCustomHeaders(arrayList);
    }

    @NotNull
    public final KeyValueDataSource<CustomHeaderData> getDataSource() {
        return this.dataSource;
    }

    @Override // okhttp3.Interceptor
    @NotNull
    public Response intercept(@NotNull Interceptor.Chain chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request.Builder builderNewBuilder = chain.request().newBuilder();
        builderNewBuilder.headers(chain.request().headers());
        Companion companion = INSTANCE;
        companion.addHeader(builderNewBuilder, this.tnLEvaluator);
        companion.addHeader(builderNewBuilder, this.customHeaders);
        return chain.proceed(builderNewBuilder.build());
    }

    public final void setCustomHeaders(@NotNull List<CustomHeader> customHeaders) {
        Intrinsics.checkNotNullParameter(customHeaders, "customHeaders");
        this.customHeaders = customHeaders;
    }
}
