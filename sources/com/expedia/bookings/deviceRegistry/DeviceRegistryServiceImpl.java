package com.expedia.bookings.deviceRegistry;

import com.expedia.bookings.data.device.UserDevice;
import com.expedia.bookings.scheduler.RxScheduler;
import com.expedia.bookings.scheduler.RxSchedulers;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import ws3.AbstractC80857y;

/* compiled from: DeviceRegistryServiceImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ6\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/deviceRegistry/DeviceRegistryServiceImpl;", "Lcom/expedia/bookings/deviceRegistry/DeviceRegistryService;", "Lcom/expedia/bookings/deviceRegistry/DeviceRegistryApi;", "deviceRegistryApi", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lcom/expedia/bookings/deviceRegistry/DeviceRegistryApi;Lws3/y;Lws3/y;)V", "", "url", "Lcom/expedia/bookings/data/device/UserDevice;", "device", "appname", "hasessionId", "Lretrofit2/Response;", "Lokhttp3/ResponseBody;", "register", "(Ljava/lang/String;Lcom/expedia/bookings/data/device/UserDevice;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/deviceRegistry/DeviceRegistryApi;", "Lws3/y;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeviceRegistryServiceImpl implements DeviceRegistryService {
    public static final int $stable = 8;

    @NotNull
    private final DeviceRegistryApi deviceRegistryApi;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public DeviceRegistryServiceImpl(@NotNull DeviceRegistryApi deviceRegistryApi, @RxScheduler(RxSchedulers.MAIN) @NotNull AbstractC80857y observeOn, @RxScheduler(RxSchedulers.SINGLE) @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(deviceRegistryApi, "deviceRegistryApi");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.deviceRegistryApi = deviceRegistryApi;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
    }

    @Override // com.expedia.bookings.deviceRegistry.DeviceRegistryService
    public Object register(@NotNull String str, @NotNull UserDevice userDevice, @NotNull String str2, @NotNull String str3, @NotNull Continuation<? super Response<ResponseBody>> continuation) {
        return this.deviceRegistryApi.register(str, userDevice, str2, str3, continuation);
    }
}
