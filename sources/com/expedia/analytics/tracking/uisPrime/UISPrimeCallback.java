package com.expedia.analytics.tracking.uisPrime;

import com.expedia.analytics.uisprime.UISPrimeEventStorage;
import com.expedia.cars.utils.ReqResponseLog;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/* compiled from: UISPrimeCallback.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001e\u0010\f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J$\u0010\u0012\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00020\u0014H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/analytics/tracking/uisPrime/UISPrimeCallback;", "Lretrofit2/Callback;", "Lokhttp3/ResponseBody;", "payload", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;", "pageID", "", PlaceTypes.STORAGE, "Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;", "viewID", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimePayload;Ljava/lang/String;Lcom/expedia/analytics/uisprime/UISPrimeEventStorage;Ljava/lang/String;)V", "onFailure", "", "call", "Lretrofit2/Call;", "error", "", "onResponse", ReqResponseLog.KEY_RESPONSE, "Lretrofit2/Response;", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimeCallback implements Callback<ResponseBody> {
    private final String pageID;

    @NotNull
    private final UISPrimePayload payload;

    @NotNull
    private final UISPrimeEventStorage storage;
    private final String viewID;

    public UISPrimeCallback(@NotNull UISPrimePayload payload, String str, @NotNull UISPrimeEventStorage storage, String str2) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(storage, "storage");
        this.payload = payload;
        this.pageID = str;
        this.storage = storage;
        this.viewID = str2;
    }

    @Override // retrofit2.Callback
    public void onFailure(@NotNull Call<ResponseBody> call, @NotNull Throwable error) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(error, "error");
        this.storage.store(this.payload, this.pageID, this.viewID);
    }

    @Override // retrofit2.Callback
    public void onResponse(@NotNull Call<ResponseBody> call, @NotNull Response<ResponseBody> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
    }

    public /* synthetic */ UISPrimeCallback(UISPrimePayload uISPrimePayload, String str, UISPrimeEventStorage uISPrimeEventStorage, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(uISPrimePayload, (i14 & 2) != 0 ? null : str, uISPrimeEventStorage, (i14 & 8) != 0 ? null : str2);
    }
}
