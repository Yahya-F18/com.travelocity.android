package com.expedia.bookings.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.drawable.Icon;
import android.net.Uri;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.util.Initializer;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShortcutUtils.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/utils/ShortcutUtils;", "Lcom/expedia/bookings/androidcommon/util/Initializer;", "shortcutManager", "Landroid/content/pm/ShortcutManager;", "context", "Landroid/content/Context;", "featureConfiguration", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "<init>", "(Landroid/content/pm/ShortcutManager;Landroid/content/Context;Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)V", "initialize", "", "getIntentForShortcut", "Landroid/content/Intent;", "uri", "Landroid/net/Uri;", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShortcutUtils implements Initializer {

    @NotNull
    private final Context context;

    @NotNull
    private final BaseFeatureConfiguration featureConfiguration;

    @NotNull
    private final ShortcutManager shortcutManager;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @NotNull
    private static final String SOURCE_NAME = "source";

    @NotNull
    private static final String SOURCE_VALUE = "shortcut";

    /* compiled from: ShortcutUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/ShortcutUtils$Companion;", "", "<init>", "()V", "SOURCE_NAME", "", "getSOURCE_NAME", "()Ljava/lang/String;", "SOURCE_VALUE", "getSOURCE_VALUE", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getSOURCE_NAME() {
            return ShortcutUtils.SOURCE_NAME;
        }

        @NotNull
        public final String getSOURCE_VALUE() {
            return ShortcutUtils.SOURCE_VALUE;
        }

        private Companion() {
        }
    }

    public ShortcutUtils(@NotNull ShortcutManager shortcutManager, @NotNull Context context, @NotNull BaseFeatureConfiguration featureConfiguration) {
        Intrinsics.checkNotNullParameter(shortcutManager, "shortcutManager");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.shortcutManager = shortcutManager;
        this.context = context;
        this.featureConfiguration = featureConfiguration;
    }

    private final Intent getIntentForShortcut(Uri uri) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        intent.putExtra(SOURCE_NAME, SOURCE_VALUE);
        return intent;
    }

    @Override // com.expedia.bookings.androidcommon.util.Initializer
    public void initialize() {
        if (this.featureConfiguration.shouldHandleForCarRentals() || !this.featureConfiguration.shouldShowShortcuts()) {
            this.shortcutManager.setDynamicShortcuts(C41063f.m123527n());
            return;
        }
        ShortcutInfo.Builder icon = new ShortcutInfo.Builder(this.context, "trips").setShortLabel(this.context.getResources().getString(C9869R.string.trips)).setLongLabel(this.context.getResources().getString(C9869R.string.my_trips)).setIcon(Icon.createWithResource(this.context, C9869R.drawable.ic_itin_ready));
        Uri uri = Uri.parse(this.context.getString(C9869R.string.deeplink_trips));
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        ShortcutInfo shortcutInfoBuild = icon.setIntent(getIntentForShortcut(uri)).build();
        Intrinsics.checkNotNullExpressionValue(shortcutInfoBuild, "build(...)");
        ShortcutInfo.Builder icon2 = new ShortcutInfo.Builder(this.context, Constants.PRODUCT_HOTEL).setShortLabel(this.context.getResources().getString(C9869R.string.get_a_room)).setLongLabel(this.context.getResources().getString(C9869R.string.find_a_hotel_tonight)).setIcon(Icon.createWithResource(this.context, C9869R.drawable.ic_stat_hotel));
        Uri uri2 = Uri.parse(this.context.getString(C9869R.string.deeplink_hotel_search));
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        ShortcutInfo shortcutInfoBuild2 = icon2.setIntent(getIntentForShortcut(uri2)).build();
        Intrinsics.checkNotNullExpressionValue(shortcutInfoBuild2, "build(...)");
        this.shortcutManager.setDynamicShortcuts(C41063f.m123530q(shortcutInfoBuild, shortcutInfoBuild2));
    }
}
