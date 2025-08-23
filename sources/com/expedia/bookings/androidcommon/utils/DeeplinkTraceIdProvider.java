package com.expedia.bookings.androidcommon.utils;

import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeeplinkTraceIdProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H&J\b\u0010\b\u001a\u00020\u0003H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/DeeplinkTraceIdProvider;", "", "putFISTraceId", "", ReqResponseLog.KEY_RESPONSE, "Lokhttp3/Response;", "getFISTraceId", "", "clear", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface DeeplinkTraceIdProvider {
    void clear();

    String getFISTraceId();

    void putFISTraceId(@NotNull Response response);
}
