package com.expedia.bookings.notification;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.app.C3743m;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.bitmaps.PicassoHelper;
import com.expedia.bookings.androidcommon.bitmaps.PicassoTarget;
import com.expedia.bookings.androidcommon.snackbar.SnackbarViewModelKt;
import com.expedia.bookings.androidcommon.utils.BrandSpecificImages;
import com.expedia.bookings.androidcommon.utils.DeviceUtils;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.featureconfig.ProductFlavorFeatureConfiguration;
import com.expedia.bookings.notification.Notification;
import com.expedia.bookings.utils.Akeakamai;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import com.squareup.picasso.C20383s;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Notifier.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000*\u0002\u0017\u001a\b\u0007\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00172\u0006\u0010\b\u001a\u00020\tH\u0002¢\u0006\u0002\u0010\u0018J#\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020 J\u001e\u0010!\u001a\u00020 2\u0006\u0010\b\u001a\u00020\t2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J\u0010\u0010\"\u001a\u00020 2\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010\b\u001a\u00020\tH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/notification/Notifier;", "", "context", "Landroid/content/Context;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "deepLinkGenerator", "Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;", "notification", "Lcom/expedia/bookings/notification/Notification;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "notificationManager", "Landroid/app/NotificationManager;", "resources", "Landroid/content/res/Resources;", "brandSpecificImages", "Lcom/expedia/bookings/androidcommon/utils/BrandSpecificImages;", "<init>", "(Landroid/content/Context;Lcom/expedia/bookings/utils/intent/EGIntentFactory;Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;Lcom/expedia/bookings/notification/Notification;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Landroid/app/NotificationManager;Landroid/content/res/Resources;Lcom/expedia/bookings/androidcommon/utils/BrandSpecificImages;)V", "mBitmap", "Landroid/graphics/Bitmap;", "makeDestinationImageLoaded", "com/expedia/bookings/notification/Notifier$makeDestinationImageLoaded$1", "(Lcom/expedia/bookings/notification/Notification;)Lcom/expedia/bookings/notification/Notifier$makeDestinationImageLoaded$1;", "makeTwoLevelImageLoaded", "com/expedia/bookings/notification/Notifier$makeTwoLevelImageLoaded$1", "urls", "", "", "(Lcom/expedia/bookings/notification/Notification;Ljava/util/List;)Lcom/expedia/bookings/notification/Notifier$makeTwoLevelImageLoaded$1;", "start", "", "loadNextUrl", LayoutGridElement.JSON_PROPERTY_DISPLAY, "generateDismissPendingIntent", "Landroid/app/PendingIntent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class Notifier {
    public static final int $stable = 8;

    @NotNull
    private final BrandSpecificImages brandSpecificImages;

    @NotNull
    private final Context context;

    @NotNull
    private final TripsDeepLinkGenerator deepLinkGenerator;

    @NotNull
    private final EGIntentFactory intentFactory;
    private Bitmap mBitmap;

    @NotNull
    private final Notification notification;

    @NotNull
    private final android.app.NotificationManager notificationManager;

    @NotNull
    private final Resources resources;

    @NotNull
    private final StringSource stringSource;

    /* compiled from: Notifier.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Notification.ImageType.values().length];
            try {
                iArr[Notification.ImageType.URLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Notification.ImageType.DESTINATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Notification.ImageType.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Notifier(@NotNull Context context, @NotNull EGIntentFactory intentFactory, @NotNull TripsDeepLinkGenerator deepLinkGenerator, @NotNull Notification notification, @NotNull StringSource stringSource, @NotNull android.app.NotificationManager notificationManager, @NotNull Resources resources, @NotNull BrandSpecificImages brandSpecificImages) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(deepLinkGenerator, "deepLinkGenerator");
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(notificationManager, "notificationManager");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(brandSpecificImages, "brandSpecificImages");
        this.context = context;
        this.intentFactory = intentFactory;
        this.deepLinkGenerator = deepLinkGenerator;
        this.notification = notification;
        this.stringSource = stringSource;
        this.notificationManager = notificationManager;
        this.resources = resources;
        this.brandSpecificImages = brandSpecificImages;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void display(Notification notification) {
        C3743m.g gVarM16300j = this.mBitmap != null ? new C3743m.b().m16299i(this.mBitmap).m16300j(notification.getBody()) : new C3743m.c().m16306h(notification.getBody());
        String deepLink = notification.getDeepLink();
        if (deepLink == null) {
            deepLink = this.deepLinkGenerator.getTripsScheme();
        }
        PendingIntent activity = PendingIntent.getActivity(this.context, 0, this.intentFactory.create(deepLink), 67108864);
        C3743m.e eVarM16323j = new C3743m.e(this.context, "").m16310A(gVarM16300j).m16311B(notification.getTitle()).m16330q(BitmapFactory.decodeResource(this.resources, notification.getIconResId())).m16325l(notification.getTitle()).m16324k(notification.getBody()).m16318e(true).m16327n(generateDismissPendingIntent(notification)).m16323j(activity);
        Intrinsics.checkNotNullExpressionValue(eVarM16323j, "setContentIntent(...)");
        eVarM16323j.m16338y(C9869R.drawable.ic_stat);
        eVarM16323j.m16331r(ProductFlavorFeatureConfiguration.getInstance().getNotificationIndicatorLEDColor(), 200, SnackbarViewModelKt.EGDS_TOAST_DURATION_LONG);
        if ((notification.getFlags() & 64) != 0) {
            eVarM16323j = eVarM16323j.m16315a(C9869R.drawable.ic_view_itin, this.stringSource.fetch(C9869R.string.itin_action_view), activity);
        }
        android.app.Notification notificationM16316b = eVarM16323j.m16316b();
        Intrinsics.checkNotNullExpressionValue(notificationM16316b, "build(...)");
        this.notificationManager.notify(notification.getUniqueId(), 0, notificationM16316b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void loadNextUrl(Notification notification, List<String> urls) {
        if (urls.isEmpty()) {
            this.mBitmap = null;
            display(notification);
        } else {
            new PicassoHelper.Builder(this.context).setTarget(makeTwoLevelImageLoaded(notification, CollectionsKt.m123343m0(urls, 1))).setCacheEnabled(true).build().load((String) CollectionsKt.m123361v0(urls));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.bookings.notification.Notifier$makeDestinationImageLoaded$1] */
    private final C120411 makeDestinationImageLoaded(final Notification notification) {
        return new PicassoTarget() { // from class: com.expedia.bookings.notification.Notifier.makeDestinationImageLoaded.1
            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapFailed(Drawable errorDrawable) {
                super.onBitmapFailed(errorDrawable);
                Notifier.this.mBitmap = null;
                Notifier.this.display(notification);
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapLoaded(Bitmap bitmap, C20383s.e from) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(from, "from");
                super.onBitmapLoaded(bitmap, from);
                Notifier.this.mBitmap = bitmap;
                Notifier.this.display(notification);
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.expedia.bookings.notification.Notifier$makeTwoLevelImageLoaded$1] */
    private final C120421 makeTwoLevelImageLoaded(final Notification notification, final List<String> urls) {
        return new PicassoTarget() { // from class: com.expedia.bookings.notification.Notifier.makeTwoLevelImageLoaded.1
            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapFailed(Drawable errorDrawable) {
                super.onBitmapFailed(errorDrawable);
                Notifier.this.loadNextUrl(notification, urls);
            }

            @Override // com.expedia.bookings.androidcommon.bitmaps.PicassoTarget, com.squareup.picasso.InterfaceC20361a0
            public void onBitmapLoaded(Bitmap bitmap, C20383s.e from) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter(from, "from");
                super.onBitmapLoaded(bitmap, from);
                try {
                    Notifier.this.mBitmap = bitmap.copy(bitmap.getConfig(), false);
                } catch (OutOfMemoryError e14) {
                    Log.m40571w("Ran out of memory downloading a notification bitmap", e14);
                    Notifier.this.mBitmap = null;
                }
                Notifier.this.display(notification);
            }
        };
    }

    @NotNull
    public final PendingIntent generateDismissPendingIntent(@NotNull Notification notification) {
        Intrinsics.checkNotNullParameter(notification, "notification");
        Intent intent = new Intent(this.context, (Class<?>) NotificationReceiver.class);
        intent.setData(Uri.parse("expedia://notification/dismiss/" + notification.getUniqueId()));
        intent.putExtra("EXTRA_ACTION", 1);
        intent.putExtra("EXTRA_NOTIFICATION", notification.toJson().toString());
        PendingIntent broadcast = PendingIntent.getBroadcast(this.context, 0, intent, 67108864);
        Intrinsics.checkNotNullExpressionValue(broadcast, "getBroadcast(...)");
        return broadcast;
    }

    public final void start() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.notification.getImageType().ordinal()];
        if (i14 == 1) {
            List<String> imageUrls = this.notification.getImageUrls();
            Notification notification = this.notification;
            Intrinsics.m123812g(imageUrls);
            loadNextUrl(notification, imageUrls);
            return;
        }
        if (i14 != 2) {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            display(this.notification);
            return;
        }
        String imageValue = this.notification.getImageValue();
        int i15 = DeviceUtils.getScreenSize(this.context).x;
        int i16 = (int) (this.resources.getDisplayMetrics().density * 256);
        BrandSpecificImages brandSpecificImages = this.brandSpecificImages;
        Intrinsics.m123812g(imageValue);
        new PicassoHelper.Builder(this.context).setTarget(makeDestinationImageLoaded(this.notification)).setCacheEnabled(true).build().load(new Akeakamai(brandSpecificImages.getFlightDestinationImage(imageValue)).resizeExactly(i15, i16).build());
    }
}
