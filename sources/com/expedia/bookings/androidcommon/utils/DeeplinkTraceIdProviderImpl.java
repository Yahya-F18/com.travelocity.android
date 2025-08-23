package com.expedia.bookings.androidcommon.utils;

import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeeplinkTraceIdProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProviderImpl;", "Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProvider;", "deeplinkTraceIdPersistence", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;)V", "putFISTraceId", "", ReqResponseLog.KEY_RESPONSE, "Lokhttp3/Response;", "getFISTraceId", "", "clear", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DeeplinkTraceIdProviderImpl implements DeeplinkTraceIdProvider {

    @NotNull
    public static final String FLIGHTS_RATE_DETAILS_PAGE_ID = "page.Flight.Ratedetails";

    @NotNull
    public static final String FLIGHTS_RESPONSE_TRACE_ID = "flight_page_rate_details_traceId";

    @NotNull
    private final PersistenceProvider deeplinkTraceIdPersistence;
    public static final int $stable = 8;

    public DeeplinkTraceIdProviderImpl(@NotNull PersistenceProvider deeplinkTraceIdPersistence) {
        Intrinsics.checkNotNullParameter(deeplinkTraceIdPersistence, "deeplinkTraceIdPersistence");
        this.deeplinkTraceIdPersistence = deeplinkTraceIdPersistence;
    }

    @Override // com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider
    public void clear() {
        this.deeplinkTraceIdPersistence.clear();
    }

    @Override // com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider
    @NotNull
    public String getFISTraceId() {
        return this.deeplinkTraceIdPersistence.getString(FLIGHTS_RESPONSE_TRACE_ID, "");
    }

    @Override // com.expedia.bookings.androidcommon.utils.DeeplinkTraceIdProvider
    public void putFISTraceId(@NotNull Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        String str = response.headers().get("x-page-id");
        if (str != null) {
            StringsKt.m130301U(str, FLIGHTS_RATE_DETAILS_PAGE_ID, false, 2, null);
            PersistenceProvider persistenceProvider = this.deeplinkTraceIdPersistence;
            String str2 = response.headers().get("trace-id");
            if (str2 == null) {
                str2 = "";
            }
            persistenceProvider.putString(FLIGHTS_RESPONSE_TRACE_ID, str2);
        }
    }
}
