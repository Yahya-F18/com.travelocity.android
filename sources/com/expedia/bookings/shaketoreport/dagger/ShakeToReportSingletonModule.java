package com.expedia.bookings.shaketoreport.dagger;

import android.content.Context;
import android.content.SharedPreferences;
import android.hardware.SensorManager;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.shaketoreport.AccelerometerHelper;
import com.expedia.bookings.shaketoreport.FeatureEnabledController;
import com.expedia.bookings.shaketoreport.ShakeToReportController;
import com.expedia.bookings.shaketoreport.service.DirectWordApi;
import com.expedia.bookings.shaketoreport.service.ShakeToReportService;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import ut3.C76443a;
import vs3.C78305b;
import ws3.AbstractC80857y;
import xv3.C84060e1;

/* compiled from: ShakeToReportSingletonModule.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J*\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005H\u0007J\u0012\u0010\u0011\u001a\u00020\u00122\b\b\u0001\u0010\u0013\u001a\u00020\u0014H\u0007J\"\u0010\u0015\u001a\u00020\u00162\b\b\u0001\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0019H\u0007¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/dagger/ShakeToReportSingletonModule;", "", "<init>", "()V", "provideDirectWordApi", "Lcom/expedia/bookings/shaketoreport/service/DirectWordApi;", "client", "Lokhttp3/OkHttpClient;", "provideMatchService", "Lcom/expedia/bookings/shaketoreport/service/ShakeToReportService;", Constants.APP_VERSION_COOKIE, "", "brand", "Lcom/expedia/bookings/utils/BrandNameProvider;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "directWordApi", "provideFeatureEnabledController", "Lcom/expedia/bookings/shaketoreport/FeatureEnabledController;", "context", "Landroid/content/Context;", "provideShakeToReportController", "Lcom/expedia/bookings/shaketoreport/ShakeToReportController;", "featureEnabledController", "accelerometerHelper", "Lcom/expedia/bookings/shaketoreport/AccelerometerHelper;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShakeToReportSingletonModule {
    public static final int $stable = 0;

    @NotNull
    public final DirectWordApi provideDirectWordApi(@NotNull OkHttpClient client) throws SecurityException {
        Intrinsics.checkNotNullParameter(client, "client");
        Object objCreate = new Retrofit.Builder().baseUrl("https://www.directword.io/survey/").addConverterFactory(GsonConverterFactory.create()).client(client.newBuilder().build()).addCallAdapterFactory(RxJava3CallAdapterFactory.create()).build().create(DirectWordApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        return (DirectWordApi) objCreate;
    }

    @NotNull
    public final FeatureEnabledController provideFeatureEnabledController(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("SHAKE_TO_REPORT_PREFERENCES", 0);
        Intrinsics.m123812g(sharedPreferences);
        return new FeatureEnabledController(sharedPreferences, false);
    }

    @NotNull
    public final ShakeToReportService provideMatchService(@NotNull String appVersion, @NotNull BrandNameProvider brand, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull DirectWordApi directWordApi) {
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(directWordApi, "directWordApi");
        AbstractC80857y abstractC80857yM245982b = C78305b.m245982b();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM245982b, "mainThread(...)");
        AbstractC80857y abstractC80857yM239500d = C76443a.m239500d();
        Intrinsics.checkNotNullExpressionValue(abstractC80857yM239500d, "io(...)");
        return new ShakeToReportService(directWordApi, appVersion, brand, duaidProvider, abstractC80857yM245982b, abstractC80857yM239500d);
    }

    @NotNull
    public final ShakeToReportController provideShakeToReportController(@NotNull Context context, @NotNull FeatureEnabledController featureEnabledController, @NotNull AccelerometerHelper accelerometerHelper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureEnabledController, "featureEnabledController");
        Intrinsics.checkNotNullParameter(accelerometerHelper, "accelerometerHelper");
        Object systemService = context.getSystemService("sensor");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.hardware.SensorManager");
        return new ShakeToReportController((SensorManager) systemService, featureEnabledController, accelerometerHelper, C84060e1.m264495b());
    }
}
