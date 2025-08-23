package com.expedia.bookings.packages.deeplink;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.deeplink.PackageDeepLink;
import com.expedia.bookings.packages.activity.PackageActivityV2;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.legacy.utils.PackagesDataUtil;
import com.google.gson.C19427e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageIntentBuilder.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/packages/deeplink/PackageIntentBuilder;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "deepLink", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", UrlParamsAndKeys.originKey, "build", "Landroid/content/Intent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageIntentBuilder {
    public static final int $stable = 8;

    @NotNull
    private final Context context;
    private PackageDeepLink deepLink;

    public PackageIntentBuilder(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @NotNull
    public final Intent build() {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        C19427e c19427eGenerateGsonForDeepLink = PackagesDataUtil.INSTANCE.generateGsonForDeepLink();
        PackageDeepLink packageDeepLink = this.deepLink;
        PackageDeepLink packageDeepLink2 = null;
        if (packageDeepLink == null) {
            Intrinsics.m123828w("deepLink");
            packageDeepLink = null;
        }
        intent.putExtra(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, c19427eGenerateGsonForDeepLink.m53917x(packageDeepLink));
        intent.putExtra(Codes.TAG_EXTERNAL_SEARCH_PARAMS, true);
        PackageDeepLink packageDeepLink3 = this.deepLink;
        if (packageDeepLink3 == null) {
            Intrinsics.m123828w("deepLink");
        } else {
            packageDeepLink2 = packageDeepLink3;
        }
        intent.putExtra(PackageActivityV2.EXTRA_DEEPLINK_RENDER_STRATEGY, packageDeepLink2.getDeeplinkStrategy().getValue());
        intent.setClass(this.context, PackageActivityV2.class);
        return intent;
    }

    @NotNull
    public final PackageIntentBuilder from(@NotNull PackageDeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        this.deepLink = deepLink;
        return this;
    }
}
