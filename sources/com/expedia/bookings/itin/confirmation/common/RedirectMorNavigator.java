package com.expedia.bookings.itin.confirmation.common;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.engagement.google.GoogleEngageRepository;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RedirectMorNavigator.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000fH\u0000¢\u0006\u0002\b\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0012H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/common/RedirectMorNavigator;", "", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "navigateToDeeplink", "", "url", "", "context", "Landroid/content/Context;", "shouldClearStack", "", "navigateToDeeplink$trips_release", "getDeeplinkUri", "Landroid/net/Uri;", "getDeeplinkIntent", "Landroid/content/Intent;", "uri", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class RedirectMorNavigator {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final StringSource stringSource;

    public RedirectMorNavigator(@NotNull BuildConfigProvider buildConfigProvider, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.buildConfigProvider = buildConfigProvider;
        this.stringSource = stringSource;
    }

    private final Intent getDeeplinkIntent(Uri uri) {
        Intent intent = new Intent();
        intent.setData(uri);
        intent.setAction("android.intent.action.VIEW");
        return intent;
    }

    private final Uri getDeeplinkUri(String url) {
        return Uri.parse(this.stringSource.fetchWithPhrase(C10001R.string.deeplink_redirect_mor_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a(GoogleEngageRepository.BRAND_SCHEME, this.buildConfigProvider.getDeepLinkScheme()), TuplesKt.m122991a("path", url))));
    }

    public static /* synthetic */ void navigateToDeeplink$trips_release$default(RedirectMorNavigator redirectMorNavigator, String str, Context context, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        redirectMorNavigator.navigateToDeeplink$trips_release(str, context, z14);
    }

    public final void navigateToDeeplink$trips_release(@NotNull String url, @NotNull Context context, boolean shouldClearStack) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent deeplinkIntent = getDeeplinkIntent(getDeeplinkUri(url));
        if (shouldClearStack) {
            deeplinkIntent.addFlags(335577088);
        }
        context.startActivity(deeplinkIntent);
    }
}
