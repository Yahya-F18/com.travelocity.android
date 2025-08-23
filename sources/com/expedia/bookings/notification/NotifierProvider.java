package com.expedia.bookings.notification;

import android.content.Context;
import android.content.res.Resources;
import com.expedia.bookings.androidcommon.utils.BrandSpecificImages;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotifierProvider.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/notification/NotifierProvider;", "", "context", "Landroid/content/Context;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "deepLinkGenerator", "Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "notificationManager", "Landroid/app/NotificationManager;", "resources", "Landroid/content/res/Resources;", "brandSpecificImages", "Lcom/expedia/bookings/androidcommon/utils/BrandSpecificImages;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/utils/intent/EGIntentFactory;Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Landroid/app/NotificationManager;Landroid/content/res/Resources;Lcom/expedia/bookings/androidcommon/utils/BrandSpecificImages;)V", "provide", "Lcom/expedia/bookings/notification/Notifier;", "notification", "Lcom/expedia/bookings/notification/Notification;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotifierProvider {
    public static final int $stable = 8;

    @NotNull
    private final BrandSpecificImages brandSpecificImages;

    @NotNull
    private final Context context;

    @NotNull
    private final TripsDeepLinkGenerator deepLinkGenerator;

    @NotNull
    private final EGIntentFactory intentFactory;

    @NotNull
    private final android.app.NotificationManager notificationManager;

    @NotNull
    private final Resources resources;

    @NotNull
    private final StringSource stringSource;

    public NotifierProvider(@NotNull Context context, @NotNull EGIntentFactory intentFactory, @NotNull TripsDeepLinkGenerator deepLinkGenerator, @NotNull StringSource stringSource, @NotNull android.app.NotificationManager notificationManager, @NotNull Resources resources, @NotNull BrandSpecificImages brandSpecificImages) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(deepLinkGenerator, "deepLinkGenerator");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(brandSpecificImages, "brandSpecificImages");
        this.context = context;
        this.intentFactory = intentFactory;
        this.deepLinkGenerator = deepLinkGenerator;
        this.stringSource = stringSource;
        this.notificationManager = notificationManager;
        this.resources = resources;
        this.brandSpecificImages = brandSpecificImages;
    }

    @NotNull
    public final Notifier provide(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        return new Notifier(this.context, this.intentFactory, this.deepLinkGenerator, notification, this.stringSource, this.notificationManager, this.resources, this.brandSpecificImages);
    }
}
