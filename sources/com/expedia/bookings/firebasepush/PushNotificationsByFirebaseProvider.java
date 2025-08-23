package com.expedia.bookings.firebasepush;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.app.C3743m;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.NotificationChannelProvider;
import com.google.firebase.messaging.RemoteMessage;
import java.util.Map;
import java.util.Random;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: PushNotificationsByFirebaseProvider.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB;\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0001\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0003J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0002\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/firebasepush/PushNotificationsByFirebaseProvider;", "Lcom/expedia/bookings/firebasepush/PushNotificationsByFirebase;", "context", "Landroid/content/Context;", "notificationManager", "Landroid/app/NotificationManager;", "brandNameSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "sdkVersion", "", "channelProvider", "Lcom/expedia/bookings/launch/NotificationChannelProvider;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Landroid/content/Context;Landroid/app/NotificationManager;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;ILcom/expedia/bookings/launch/NotificationChannelProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "handleNotification", "", GrowthMobileProviderImpl.MESSAGE, "Lcom/google/firebase/messaging/RemoteMessage;", "isFirebaseMessage", "", "createNotificationChannel", "Landroid/app/NotificationChannel;", "getPendingIntentForDeeplink", "Landroid/app/PendingIntent;", "deepLink", "", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PushNotificationsByFirebaseProvider implements PushNotificationsByFirebase {

    @NotNull
    public static final String DEFAULT_NOTIFICATION_CHANNEL_ID = "channel_default";

    @NotNull
    public static final String DEFAULT_NOTIFICATION_CHANNEL_NAME = "default";

    @NotNull
    private final BrandNameSource brandNameSource;

    @NotNull
    private final NotificationChannelProvider channelProvider;

    @NotNull
    private final Context context;

    @NotNull
    private final NotificationManager notificationManager;
    private final int sdkVersion;

    @NotNull
    private final StringSource stringSource;
    public static final int $stable = 8;

    public PushNotificationsByFirebaseProvider(@NotNull Context context, @NotNull NotificationManager notificationManager, @NotNull BrandNameSource brandNameSource, int i14, @NotNull NotificationChannelProvider channelProvider, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(channelProvider, "channelProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.context = context;
        this.notificationManager = notificationManager;
        this.brandNameSource = brandNameSource;
        this.sdkVersion = i14;
        this.channelProvider = channelProvider;
        this.stringSource = stringSource;
    }

    private final NotificationChannel createNotificationChannel() {
        NotificationChannel notificationChannelProvide = this.channelProvider.provide("channel_default", "default", 3);
        notificationChannelProvide.setLightColor(-65536);
        notificationChannelProvide.setShowBadge(true);
        return notificationChannelProvide;
    }

    @NotNull
    public final PendingIntent getPendingIntentForDeeplink(@NotNull Context context, String deepLink) {
        Intrinsics.checkNotNullParameter(context, "context");
        PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent("android.intent.action.VIEW", Uri.parse((deepLink == null || StringsKt.m130339n0(deepLink)) ? this.stringSource.fetchWithPhrase(C9869R.string.deeplink_all_brand_home_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a(GoogleEngageRepository.BRAND_SCHEME, "tvly"))) : C41405k.m130407J(deepLink, (String) StringsKt.split$default(deepLink, new String[]{"://"}, false, 0, 6, null).get(0), "tvly", false, 4, null))), 201326592);
        Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
        return activity;
    }

    @Override // com.expedia.bookings.firebasepush.PushNotificationsByFirebase
    public void handleNotification(RemoteMessage message) {
        String id4;
        Map<String, String> data;
        Map<String, String> data2;
        if (this.sdkVersion >= 26) {
            NotificationChannel notificationChannelCreateNotificationChannel = createNotificationChannel();
            this.notificationManager.createNotificationChannel(notificationChannelCreateNotificationChannel);
            id4 = notificationChannelCreateNotificationChannel.getId();
        } else {
            id4 = "channel_default";
        }
        String str = null;
        String str2 = (message == null || (data2 = message.getData()) == null) ? null : data2.get(GrowthMobileProviderImpl.MESSAGE);
        if (message != null && (data = message.getData()) != null) {
            str = data.get("deepLink");
        }
        C3743m.c cVarM16306h = new C3743m.c().m16306h(str2);
        Intrinsics.checkNotNullExpressionValue(cVarM16306h, "bigText(...)");
        C3743m.e eVarM16323j = new C3743m.e(this.context, id4).m16321h(this.context.getColor(C9869R.color.splash_screen_bg)).m16338y(C9869R.drawable.ic_stat_notify).m16310A(cVarM16306h).m16325l(this.brandNameSource.getBrandName()).m16324k(str2).m16335v(0).m16323j(getPendingIntentForDeeplink(this.context, str));
        Intrinsics.checkNotNullExpressionValue(eVarM16323j, "setContentIntent(...)");
        this.notificationManager.notify(new Random().nextInt(), eVarM16323j.m16316b());
    }

    @Override // com.expedia.bookings.firebasepush.PushNotificationsByFirebase
    public boolean isFirebaseMessage(@NotNull RemoteMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return message.getMessageId() != null;
    }
}
