package com.expedia.bookings.deviceRegistry;

import com.expedia.bookings.data.device.UserDevice;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.PUT;
import retrofit2.http.Url;

/* compiled from: DeviceRegistryApi.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J<\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\b2\b\b\u0001\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u0006H§@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/deviceRegistry/DeviceRegistryApi;", "", "register", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "url", "", "device", "Lcom/expedia/bookings/data/device/UserDevice;", "appname", "hasessionId", "(Ljava/lang/String;Lcom/expedia/bookings/data/device/UserDevice;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface DeviceRegistryApi {
    @PUT
    Object register(@Url @NotNull String str, @Body @NotNull UserDevice userDevice, @Header("x-ha-ctx-mobile-appname") @NotNull String str2, @Header("x-homeaway-thin-ui-ha-session") @NotNull String str3, @NotNull Continuation<? super Response<ResponseBody>> continuation);
}
