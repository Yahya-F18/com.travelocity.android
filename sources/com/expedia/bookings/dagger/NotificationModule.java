package com.expedia.bookings.dagger;

import android.app.AlarmManager;
import android.app.NotificationManager;
import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.account.user.IUserStateManager;
import com.expedia.analytics.legacy.carnival.NoOpPushNotificationsBySalesforceProvider;
import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.analytics.legacy.carnival.PushProviderAttributeTracker;
import com.expedia.analytics.legacy.carnival.PushProviderAttributeTrackerImpl;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.AsynchronousPersistenceSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.StorageSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.firebasepush.PushNotificationsByFirebase;
import com.expedia.bookings.firebasepush.PushNotificationsByFirebaseProvider;
import com.expedia.bookings.itin.tripstore.utils.InMemoryItins;
import com.expedia.bookings.itin.tripstore.utils.TripSyncStateModel;
import com.expedia.bookings.marketing.salesforce.PushNotificationsBySalesforceProvider;
import com.expedia.bookings.marketing.salesforce.SalesforceAttributeManager;
import com.expedia.bookings.marketing.salesforce.SalesforceAttributeManagerImpl;
import com.expedia.bookings.marketing.salesforce.SalesforceNotificationChannelInitializer;
import com.expedia.bookings.marketing.salesforce.SalesforceNotificationChannelsForBelowO;
import com.expedia.bookings.marketing.salesforce.SalesforceNotificationChannelsForOAndAbove;
import com.expedia.bookings.notification.CarNotificationsGenerator;
import com.expedia.bookings.notification.FirebaseTokenKeeper;
import com.expedia.bookings.notification.FlightNotificationGenerator;
import com.expedia.bookings.notification.FlightRegistrationHandler;
import com.expedia.bookings.notification.HotelNotificationGenerator;
import com.expedia.bookings.notification.IFlightRegistrationHandler;
import com.expedia.bookings.notification.INotificationManager;
import com.expedia.bookings.notification.INotificationUtils;
import com.expedia.bookings.notification.LocalNotificationGenerator;
import com.expedia.bookings.notification.LxNotificationGenerator;
import com.expedia.bookings.notification.NotificationIntentUtils;
import com.expedia.bookings.notification.NotificationScheduler;
import com.expedia.bookings.notification.NotificationSettingsAndTrackingUtils;
import com.expedia.bookings.notification.NotificationTimeUtils;
import com.expedia.bookings.notification.TnsCourierProvider;
import com.expedia.bookings.offline.foregroundinfo.ForegroundNotificationProvider;
import com.expedia.bookings.offline.foregroundinfo.ForegroundNotificationProviderImpl;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.services.ITNSServices;
import com.expedia.bookings.services.TNSServices;
import com.expedia.bookings.work.OneTimeWorkRequestBuilderProvider;
import com.expedia.bookings.work.OneTimeWorkRequestBuilderSource;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationModule.kt */
@Metadata(m122959d1 = {"\u0000²\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\bJ\u0015\u0010\t\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b\u000bJ\r\u0010\f\u001a\u00020\rH\u0001¢\u0006\u0002\b\u000eJ%\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\nH\u0001¢\u0006\u0002\b\u0015J]\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b*J\r\u0010+\u001a\u00020\u001bH\u0001¢\u0006\u0002\b,J=\u0010-\u001a\u00020.2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010/\u001a\u0002002\u0006\u0010\"\u001a\u00020#2\u0006\u00101\u001a\u00020'2\u0006\u0010(\u001a\u00020)H\u0001¢\u0006\u0002\b2J\r\u00103\u001a\u00020\rH\u0001¢\u0006\u0002\b4JM\u0010\u001e\u001a\u00020\u001f2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020AH\u0001¢\u0006\u0002\bBJ\u0015\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020FH\u0001¢\u0006\u0002\bGJ\u0015\u0010H\u001a\u00020I2\u0006\u0010E\u001a\u00020JH\u0001¢\u0006\u0002\bKJ%\u0010L\u001a\u00020I2\u0006\u0010M\u001a\u00020N2\u0006\u0010O\u001a\u00020J2\u0006\u0010P\u001a\u00020QH\u0001¢\u0006\u0002\bRJ\u0015\u0010S\u001a\u00020T2\u0006\u0010E\u001a\u00020UH\u0001¢\u0006\u0002\bVJ\u001d\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\\H\u0001¢\u0006\u0002\b]J\u0015\u0010^\u001a\u00020_2\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¢\u0006\u0002\b`J\u0015\u0010a\u001a\u00020b2\u0006\u0010E\u001a\u00020cH\u0001¢\u0006\u0002\bdJ\r\u0010e\u001a\u00020fH\u0001¢\u0006\u0002\bgJ\r\u0010h\u001a\u00020iH\u0001¢\u0006\u0002\bjJ\u0015\u0010k\u001a\u00020l2\u0006\u0010E\u001a\u00020mH\u0001¢\u0006\u0002\bnJ\u0015\u0010o\u001a\u00020p2\u0006\u0010E\u001a\u00020qH\u0001¢\u0006\u0002\br¨\u0006s"}, m122960d2 = {"Lcom/expedia/bookings/dagger/NotificationModule;", "", "<init>", "()V", "provideAlarmManager", "Landroid/app/AlarmManager;", "context", "Landroid/content/Context;", "provideAlarmManager$project_travelocityRelease", "provideAndroidNotificationManager", "Landroid/app/NotificationManager;", "provideAndroidNotificationManager$project_travelocityRelease", "provideBrandScheme", "", "provideBrandScheme$project_travelocityRelease", "provideNotificationManager", "Lcom/expedia/bookings/notification/INotificationManager;", "notificationIntentUtils", "Lcom/expedia/bookings/notification/NotificationIntentUtils;", "alarmManager", "notificationManager", "provideNotificationManager$project_travelocityRelease", "provideNotificationScheduler", "Lcom/expedia/bookings/notification/NotificationScheduler;", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "tnsServices", "Lcom/expedia/bookings/services/ITNSServices;", "inMemoryItins", "Lcom/expedia/bookings/itin/tripstore/utils/InMemoryItins;", "localNotificationGenerator", "Lcom/expedia/bookings/notification/LocalNotificationGenerator;", "tripSyncStateModel", "Lcom/expedia/bookings/itin/tripstore/utils/TripSyncStateModel;", "tnsCourierProvider", "Lcom/expedia/bookings/notification/TnsCourierProvider;", "storageSource", "Lcom/expedia/bookings/androidcommon/utils/StorageSource;", "posSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "deviceUserAgentIdProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "provideNotificationScheduler$project_travelocityRelease", "provideTNSServices", "provideTNSServices$project_travelocityRelease", "provideFlightRegistrationService", "Lcom/expedia/bookings/notification/IFlightRegistrationHandler;", "firebaseTokenKeeper", "Lcom/expedia/bookings/notification/FirebaseTokenKeeper;", "pos", "provideFlightRegistrationService$project_travelocityRelease", "provideMediaUrl", "provideMediaUrl$project_travelocityRelease", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "iNotificationManager", "lxNotificationGenerator", "Lcom/expedia/bookings/notification/LxNotificationGenerator;", "flightNotificationGenerator", "Lcom/expedia/bookings/notification/FlightNotificationGenerator;", "carNotificationsGenerator", "Lcom/expedia/bookings/notification/CarNotificationsGenerator;", "hotelNotificationGenerator", "Lcom/expedia/bookings/notification/HotelNotificationGenerator;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "localNotificationGenerator$project_travelocityRelease", "provideNotificationUtils", "Lcom/expedia/bookings/notification/INotificationUtils;", "impl", "Lcom/expedia/bookings/notification/NotificationSettingsAndTrackingUtils;", "provideNotificationUtils$project_travelocityRelease", "provideNoOpPushNotificationsBySalesforceProvider", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "Lcom/expedia/analytics/legacy/carnival/NoOpPushNotificationsBySalesforceProvider;", "provideNoOpPushNotificationsBySalesforceProvider$project_travelocityRelease", "providePushNotificationsBySalesforceProvider", "pushNotificationsBySalesforceProvider", "Lcom/expedia/bookings/marketing/salesforce/PushNotificationsBySalesforceProvider;", "noOpPushNotificationsBySalesforceProvider", "featureConfiguration", "Lcom/expedia/bookings/platformfeatures/featureconfig/BaseFeatureConfigurationInterface;", "providePushNotificationsBySalesforceProvider$project_travelocityRelease", "providePushProviderAttributeTracker", "Lcom/expedia/analytics/legacy/carnival/PushProviderAttributeTracker;", "Lcom/expedia/analytics/legacy/carnival/PushProviderAttributeTrackerImpl;", "providePushProviderAttributeTracker$project_travelocityRelease", "provideSalesforceNotificationChannelInitializer", "Lcom/expedia/bookings/marketing/salesforce/SalesforceNotificationChannelInitializer;", "channelInitializerForOAndAbove", "Lcom/expedia/bookings/marketing/salesforce/SalesforceNotificationChannelsForOAndAbove;", "channelInitializerForBelowO", "Lcom/expedia/bookings/marketing/salesforce/SalesforceNotificationChannelsForBelowO;", "provideSalesforceNotificationChannelInitializer$project_travelocityRelease", "provideSalesforceAttributePersistence", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "provideSalesforceAttributePersistence$project_travelocityRelease", "provideSalesforceAttributeManager", "Lcom/expedia/bookings/marketing/salesforce/SalesforceAttributeManager;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceAttributeManagerImpl;", "provideSalesforceAttributeManager$project_travelocityRelease", "provideNotificationTimeUtils", "Lcom/expedia/bookings/notification/NotificationTimeUtils;", "provideNotificationTimeUtils$project_travelocityRelease", "provideOneTimeWorkRequestBuilderSource", "Lcom/expedia/bookings/work/OneTimeWorkRequestBuilderSource;", "provideOneTimeWorkRequestBuilderSource$project_travelocityRelease", "providePushNotificationsByFirebaseProvider", "Lcom/expedia/bookings/firebasepush/PushNotificationsByFirebase;", "Lcom/expedia/bookings/firebasepush/PushNotificationsByFirebaseProvider;", "providePushNotificationsByFirebaseProvider$project_travelocityRelease", "provideForegroundNotificationProvider", "Lcom/expedia/bookings/offline/foregroundinfo/ForegroundNotificationProvider;", "Lcom/expedia/bookings/offline/foregroundinfo/ForegroundNotificationProviderImpl;", "provideForegroundNotificationProvider$project_travelocityRelease", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationModule {
    public static final int $stable = 0;

    @NotNull
    public final LocalNotificationGenerator localNotificationGenerator$project_travelocityRelease(@NotNull StringSource stringSource, @NotNull INotificationManager iNotificationManager, @NotNull InMemoryItins inMemoryItins, @NotNull LxNotificationGenerator lxNotificationGenerator, @NotNull FlightNotificationGenerator flightNotificationGenerator, @NotNull CarNotificationsGenerator carNotificationsGenerator, @NotNull HotelNotificationGenerator hotelNotificationGenerator, @NotNull FeatureSource featureSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(iNotificationManager, "iNotificationManager");
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(lxNotificationGenerator, "lxNotificationGenerator");
        Intrinsics.checkNotNullParameter(flightNotificationGenerator, "flightNotificationGenerator");
        Intrinsics.checkNotNullParameter(carNotificationsGenerator, "carNotificationsGenerator");
        Intrinsics.checkNotNullParameter(hotelNotificationGenerator, "hotelNotificationGenerator");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        return new LocalNotificationGenerator(stringSource, iNotificationManager, C41063f.m123530q(lxNotificationGenerator, carNotificationsGenerator, flightNotificationGenerator, hotelNotificationGenerator), inMemoryItins, featureSource);
    }

    @NotNull
    public final AlarmManager provideAlarmManager$project_travelocityRelease(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("alarm");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.AlarmManager");
        return (AlarmManager) systemService;
    }

    @NotNull
    public final NotificationManager provideAndroidNotificationManager$project_travelocityRelease(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("notification");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        return (NotificationManager) systemService;
    }

    @NotNull
    public final String provideBrandScheme$project_travelocityRelease() {
        return "tvly";
    }

    @NotNull
    public final IFlightRegistrationHandler provideFlightRegistrationService$project_travelocityRelease(@NotNull ITNSServices tnsServices, @NotNull IUserStateManager userStateManager, @NotNull FirebaseTokenKeeper firebaseTokenKeeper, @NotNull TnsCourierProvider tnsCourierProvider, @NotNull PointOfSaleSource pos, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        Intrinsics.checkNotNullParameter(tnsServices, "tnsServices");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(firebaseTokenKeeper, "firebaseTokenKeeper");
        Intrinsics.checkNotNullParameter(tnsCourierProvider, "tnsCourierProvider");
        Intrinsics.checkNotNullParameter(pos, "pos");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        return new FlightRegistrationHandler(tnsServices, userStateManager.getUserSource(), firebaseTokenKeeper, pos, tnsCourierProvider, deviceUserAgentIdProvider);
    }

    @NotNull
    public final ForegroundNotificationProvider provideForegroundNotificationProvider$project_travelocityRelease(@NotNull ForegroundNotificationProviderImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final String provideMediaUrl$project_travelocityRelease() {
        return BuildConfig.MEDIA_URL;
    }

    @NotNull
    /* renamed from: provideNoOpPushNotificationsBySalesforceProvider$project_travelocityRelease */
    public final PushNotificationsBySalesforceSource m40792xbace6cff(@NotNull NoOpPushNotificationsBySalesforceProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final INotificationManager provideNotificationManager$project_travelocityRelease(@NotNull NotificationIntentUtils notificationIntentUtils, @NotNull AlarmManager alarmManager, @NotNull NotificationManager notificationManager) {
        Intrinsics.checkNotNullParameter(notificationIntentUtils, "notificationIntentUtils");
        Intrinsics.checkNotNullParameter(alarmManager, "alarmManager");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        return new com.expedia.bookings.notification.NotificationManager(notificationIntentUtils, alarmManager, notificationManager);
    }

    @NotNull
    public final NotificationScheduler provideNotificationScheduler$project_travelocityRelease(@NotNull INotificationManager notificationManager, @NotNull IUserStateManager userStateManager, @NotNull ITNSServices tnsServices, @NotNull InMemoryItins inMemoryItins, @NotNull LocalNotificationGenerator localNotificationGenerator, @NotNull TripSyncStateModel tripSyncStateModel, @NotNull TnsCourierProvider tnsCourierProvider, @NotNull StorageSource storageSource, @NotNull PointOfSaleSource posSource, @NotNull DeviceUserAgentIdProvider deviceUserAgentIdProvider) {
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(tnsServices, "tnsServices");
        Intrinsics.checkNotNullParameter(inMemoryItins, "inMemoryItins");
        Intrinsics.checkNotNullParameter(localNotificationGenerator, "localNotificationGenerator");
        Intrinsics.checkNotNullParameter(tripSyncStateModel, "tripSyncStateModel");
        Intrinsics.checkNotNullParameter(tnsCourierProvider, "tnsCourierProvider");
        Intrinsics.checkNotNullParameter(storageSource, "storageSource");
        Intrinsics.checkNotNullParameter(posSource, "posSource");
        Intrinsics.checkNotNullParameter(deviceUserAgentIdProvider, "deviceUserAgentIdProvider");
        return new NotificationScheduler(deviceUserAgentIdProvider, notificationManager, userStateManager, tnsServices, posSource.getPointOfSale(), inMemoryItins, localNotificationGenerator, storageSource, tripSyncStateModel, tnsCourierProvider);
    }

    @NotNull
    public final NotificationTimeUtils provideNotificationTimeUtils$project_travelocityRelease() {
        return NotificationTimeUtils.INSTANCE;
    }

    @NotNull
    public final INotificationUtils provideNotificationUtils$project_travelocityRelease(@NotNull NotificationSettingsAndTrackingUtils impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    /* renamed from: provideOneTimeWorkRequestBuilderSource$project_travelocityRelease */
    public final OneTimeWorkRequestBuilderSource m40793x9a91b7a7() {
        return new OneTimeWorkRequestBuilderProvider();
    }

    @NotNull
    /* renamed from: providePushNotificationsByFirebaseProvider$project_travelocityRelease */
    public final PushNotificationsByFirebase m40794x4ba07335(@NotNull PushNotificationsByFirebaseProvider impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    /* renamed from: providePushNotificationsBySalesforceProvider$project_travelocityRelease */
    public final PushNotificationsBySalesforceSource m40795x64ad95dd(@NotNull PushNotificationsBySalesforceProvider pushNotificationsBySalesforceProvider, @NotNull NoOpPushNotificationsBySalesforceProvider noOpPushNotificationsBySalesforceProvider, @NotNull BaseFeatureConfigurationInterface featureConfiguration) {
        Intrinsics.checkNotNullParameter(pushNotificationsBySalesforceProvider, "pushNotificationsBySalesforceProvider");
        Intrinsics.checkNotNullParameter(noOpPushNotificationsBySalesforceProvider, "noOpPushNotificationsBySalesforceProvider");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        return featureConfiguration.shouldUseSalesforceMarketingCloud() ? pushNotificationsBySalesforceProvider : noOpPushNotificationsBySalesforceProvider;
    }

    @NotNull
    public final PushProviderAttributeTracker providePushProviderAttributeTracker$project_travelocityRelease(@NotNull PushProviderAttributeTrackerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final SalesforceAttributeManager provideSalesforceAttributeManager$project_travelocityRelease(@NotNull SalesforceAttributeManagerImpl impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        return impl;
    }

    @NotNull
    public final PersistenceProvider provideSalesforceAttributePersistence$project_travelocityRelease(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("SalesforceAttributePreferences", 0);
        Intrinsics.m123812g(sharedPreferences);
        return new AsynchronousPersistenceSource(sharedPreferences);
    }

    @NotNull
    /* renamed from: provideSalesforceNotificationChannelInitializer$project_travelocityRelease */
    public final SalesforceNotificationChannelInitializer m40796x3e151b07(@NotNull SalesforceNotificationChannelsForOAndAbove channelInitializerForOAndAbove, @NotNull SalesforceNotificationChannelsForBelowO channelInitializerForBelowO) {
        Intrinsics.checkNotNullParameter(channelInitializerForOAndAbove, "channelInitializerForOAndAbove");
        Intrinsics.checkNotNullParameter(channelInitializerForBelowO, "channelInitializerForBelowO");
        return channelInitializerForOAndAbove;
    }

    @NotNull
    public final ITNSServices provideTNSServices$project_travelocityRelease() {
        return new TNSServices();
    }
}
