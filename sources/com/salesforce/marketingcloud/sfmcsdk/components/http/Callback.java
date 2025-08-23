package com.salesforce.marketingcloud.sfmcsdk.components.http;

import com.expedia.cars.utils.ReqResponseLog;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkManager.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/salesforce/marketingcloud/sfmcsdk/components/http/Callback;", "", "onResponse", "", ReqResponseLog.KEY_REQUEST, "Lcom/salesforce/marketingcloud/sfmcsdk/components/http/Request;", ReqResponseLog.KEY_RESPONSE, "Lcom/salesforce/marketingcloud/sfmcsdk/components/http/Response;", "sfmcsdk_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public interface Callback {
    void onResponse(@NotNull Request request, @NotNull Response response);
}
