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

/* compiled from: PackageDeepLinkIntentBuilder.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/packages/deeplink/PackageDeepLinkIntentBuilder;", "", "<init>", "()V", "deepLink", "Lcom/expedia/bookings/deeplink/PackageDeepLink;", UrlParamsAndKeys.originKey, "build", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageDeepLinkIntentBuilder {
    public static final int $stable = 8;
    private PackageDeepLink deepLink;

    @NotNull
    public final Intent build(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.addFlags(67108864);
        C19427e c19427eGenerateGsonForDeepLink = PackagesDataUtil.INSTANCE.generateGsonForDeepLink();
        PackageDeepLink packageDeepLink = this.deepLink;
        if (packageDeepLink == null) {
            Intrinsics.m123828w("deepLink");
            packageDeepLink = null;
        }
        intent.putExtra(PackageExtras.EXTRA_PACKAGE_SEARCH_PARAMS, c19427eGenerateGsonForDeepLink.m53917x(packageDeepLink));
        intent.putExtra(Codes.TAG_EXTERNAL_SEARCH_PARAMS, true);
        intent.setClass(context, PackageActivityV2.class);
        return intent;
    }

    @NotNull
    public final PackageDeepLinkIntentBuilder from(@NotNull PackageDeepLink deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        this.deepLink = deepLink;
        return this;
    }
}
