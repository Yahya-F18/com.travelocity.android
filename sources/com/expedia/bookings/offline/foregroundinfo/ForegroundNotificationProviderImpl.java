package com.expedia.bookings.offline.foregroundinfo;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.core.app.C3743m;
import androidx.work.C4945l;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.launch.NotificationChannelProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ForegroundNotificationProvider.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB+\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u000f\u001a\u00020\fH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/offline/foregroundinfo/ForegroundNotificationProviderImpl;", "Lcom/expedia/bookings/offline/foregroundinfo/ForegroundNotificationProvider;", "Landroid/content/Context;", "appContext", "Lcom/expedia/bookings/launch/NotificationChannelProvider;", "channelProvider", "Landroid/app/NotificationManager;", "notificationManager", "", "sdkVersion", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/launch/NotificationChannelProvider;Landroid/app/NotificationManager;I)V", "Landroid/app/Notification;", "createNotification$project_travelocityRelease", "()Landroid/app/Notification;", "createNotification", "Landroidx/work/l;", "getForegroundInfo", "()Landroidx/work/l;", "Landroid/app/NotificationChannel;", "createNotificationChannel$project_travelocityRelease", "()Landroid/app/NotificationChannel;", "createNotificationChannel", "Landroid/content/Context;", "Lcom/expedia/bookings/launch/NotificationChannelProvider;", "Landroid/app/NotificationManager;", "I", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ForegroundNotificationProviderImpl implements ForegroundNotificationProvider {
    private static final int NOTIFICATION_ID = 1001;

    @NotNull
    private final Context appContext;

    @NotNull
    private final NotificationChannelProvider channelProvider;

    @NotNull
    private final NotificationManager notificationManager;
    private final int sdkVersion;
    public static final int $stable = 8;

    public ForegroundNotificationProviderImpl(@NotNull Context appContext, @NotNull NotificationChannelProvider channelProvider, @NotNull NotificationManager notificationManager, int i14) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(channelProvider, "channelProvider");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        this.appContext = appContext;
        this.channelProvider = channelProvider;
        this.notificationManager = notificationManager;
        this.sdkVersion = i14;
    }

    @NotNull
    public final Notification createNotification$project_travelocityRelease() {
        if (this.sdkVersion >= 26 && this.notificationManager.getNotificationChannel("channel_default") == null) {
            this.notificationManager.createNotificationChannel(createNotificationChannel$project_travelocityRelease());
        }
        String string = this.appContext.getString(C9869R.string.background_work_notification_body);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C3743m.c cVarM16306h = new C3743m.c().m16306h(string);
        Intrinsics.checkNotNullExpressionValue(cVarM16306h, "bigText(...)");
        C3743m.e eVarM16318e = new C3743m.e(this.appContext, "channel_default").m16321h(this.appContext.getColor(C9869R.color.splash_screen_bg)).m16338y(C9869R.drawable.ic_stat_notify).m16310A(cVarM16306h).m16325l(this.appContext.getString(C9869R.string.background_work_notification_title)).m16324k(string).m16335v(0).m16337x(true).m16334u(true).m16318e(false);
        Intrinsics.checkNotNullExpressionValue(eVarM16318e, "setAutoCancel(...)");
        Notification notificationM16316b = eVarM16318e.m16316b();
        Intrinsics.checkNotNullExpressionValue(notificationM16316b, "build(...)");
        return notificationM16316b;
    }

    @NotNull
    public final NotificationChannel createNotificationChannel$project_travelocityRelease() {
        NotificationChannel notificationChannelProvide = this.channelProvider.provide("channel_default", "default", 3);
        notificationChannelProvide.setLightColor(-65536);
        notificationChannelProvide.setShowBadge(true);
        return notificationChannelProvide;
    }

    @Override // com.expedia.bookings.offline.foregroundinfo.ForegroundNotificationProvider
    @NotNull
    public C4945l getForegroundInfo() {
        return new C4945l(1001, createNotification$project_travelocityRelease(), this.sdkVersion >= 29 ? 1 : 0);
    }
}
