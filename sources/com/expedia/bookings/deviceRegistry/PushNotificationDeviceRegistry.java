package com.expedia.bookings.deviceRegistry;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.device.UserDevice;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.server.EndPoint;
import com.expedia.bookings.server.EndpointProviderInterface;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushNotificationDeviceRegistry.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001BI\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u000e\u0010\u0014\u001a\u00020\u0015H\u0086@¢\u0006\u0002\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0002J\b\u0010\u001c\u001a\u00020\u0018H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/deviceRegistry/PushNotificationDeviceRegistry;", "", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "firebaseTokenKeeper", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "deviceRegistryService", "Lcom/expedia/bookings/deviceRegistry/DeviceRegistryService;", "endpointProviderInterface", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/notification/FirebaseTokenKeeper;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/deviceRegistry/DeviceRegistryService;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "registerForPushNotifications", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSiteName", "", "siteId", "", "getEndPoint", "getAppname", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PushNotificationDeviceRegistry {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final DeviceRegistryService deviceRegistryService;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final EndpointProviderInterface endpointProviderInterface;

    @NotNull
    private final FirebaseTokenKeeper firebaseTokenKeeper;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final IUserStateManager userStateManager;

    public PushNotificationDeviceRegistry(@NotNull IUserStateManager userStateManager, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull FirebaseTokenKeeper firebaseTokenKeeper, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull BuildConfigProvider buildConfigProvider, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull DeviceRegistryService deviceRegistryService, @NotNull EndpointProviderInterface endpointProviderInterface) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(deviceRegistryService, "deviceRegistryService");
        Intrinsics.checkNotNullParameter(endpointProviderInterface, "endpointProviderInterface");
        this.userStateManager = userStateManager;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.firebaseTokenKeeper = firebaseTokenKeeper;
        this.duaidProvider = duaidProvider;
        this.buildConfigProvider = buildConfigProvider;
        this.pointOfSaleSource = pointOfSaleSource;
        this.deviceRegistryService = deviceRegistryService;
        this.endpointProviderInterface = endpointProviderInterface;
    }

    private final String getAppname() {
        return Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "vrbo") ? "android_vrbo_traveler" : "android_homeaway_traveler";
    }

    private final String getEndPoint() {
        return this.endpointProviderInterface.getEndPoint() == EndPoint.PRODUCTION ? "https://www.homeaway.com/v1/comms/devices" : "https://stage.homeaway.com/v1/comms/devices";
    }

    private final String getSiteName(int siteId) {
        switch (siteId) {
            case 9001001:
                return "VRBO";
            case 9003013:
                return "ABRITEL";
            case 9003020:
                return "HOMEAWAY_DE";
            case 9005044:
                return "STAYZ";
            case 9006043:
                return "BOOKABACH";
            default:
                return "VRBO";
        }
    }

    public final Object registerForPushNotifications(@NotNull Continuation<? super Unit> continuation) {
        if (!this.userStateManager.isUserAuthenticated() || !this.productFlavourFeatureConfig.isVrBrand()) {
            return Unit.f159932a;
        }
        String strValueOf = String.valueOf(this.firebaseTokenKeeper.getTokenValue());
        String strValueOf2 = String.valueOf(this.userStateManager.getHASessionID());
        String duaid = this.duaidProvider.getDuaid();
        String versionName = this.buildConfigProvider.getVersionName();
        String siteName = getSiteName(this.pointOfSaleSource.getPointOfSale().getSiteId());
        String localeIdentifier = this.pointOfSaleSource.getPointOfSale().getLocaleIdentifier();
        Intrinsics.checkNotNullExpressionValue(localeIdentifier, "getLocaleIdentifier(...)");
        Object objRegister = this.deviceRegistryService.register(getEndPoint(), new UserDevice(duaid, null, null, strValueOf, "MODASH", versionName, siteName, localeIdentifier, 6, null), getAppname(), strValueOf2, continuation);
        return objRegister == C23268a.m68194g() ? objRegister : Unit.f159932a;
    }
}
