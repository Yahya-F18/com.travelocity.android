package com.expedia.profile.utils;

import android.net.Uri;
import android.webkit.URLUtil;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UrlUtil.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/profile/utils/UrlUtil;", "", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "isNetworkUrl", "", "url", "", "isInternalDeeplinkUrl", "isInternalDeeplink", "uri", "Landroid/net/Uri;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UrlUtil {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final UriProvider uriProvider;

    public UrlUtil(@NotNull UriProvider uriProvider, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.uriProvider = uriProvider;
        this.buildConfigProvider = buildConfigProvider;
    }

    private final boolean isInternalDeeplink(Uri uri) {
        return Intrinsics.m123810e(uri.getScheme(), this.buildConfigProvider.getDeepLinkScheme()) || (Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom") && Intrinsics.m123810e(uri.getScheme(), "hcom"));
    }

    public final boolean isInternalDeeplinkUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return isInternalDeeplink(this.uriProvider.parse(url));
    }

    public final boolean isNetworkUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return URLUtil.isNetworkUrl(url);
    }
}
