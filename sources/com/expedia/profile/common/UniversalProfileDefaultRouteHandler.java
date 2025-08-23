package com.expedia.profile.common;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.profile.common.NavEvent;
import com.expedia.profile.navigation.ProfileDeeplinkIntentFactory;
import com.expedia.profile.utils.UrlUtil;
import com.expedia.profile.webview.WebviewBuilderSource;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UniversalProfileDefaultRouteHandler.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/profile/common/UniversalProfileDefaultRouteHandler;", "", "context", "Landroid/content/Context;", "webViewBuilderSource", "Lcom/expedia/profile/webview/WebviewBuilderSource;", "urlUtil", "Lcom/expedia/profile/utils/UrlUtil;", "uriProvider", "Lcom/expedia/bookings/androidcommon/utils/UriProvider;", "endPointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "deeplinkIntentFactory", "Lcom/expedia/profile/navigation/ProfileDeeplinkIntentFactory;", "<init>", "(Landroid/content/Context;Lcom/expedia/profile/webview/WebviewBuilderSource;Lcom/expedia/profile/utils/UrlUtil;Lcom/expedia/bookings/androidcommon/utils/UriProvider;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/profile/navigation/ProfileDeeplinkIntentFactory;)V", "getNavEvent", "Lcom/expedia/profile/common/NavEvent;", PlaceTypes.ROUTE, "", "getNavIntent", "Landroid/content/Intent;", "getIntent", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class UniversalProfileDefaultRouteHandler {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    @NotNull
    private final ProfileDeeplinkIntentFactory deeplinkIntentFactory;

    @NotNull
    private final EndpointProviderInterface endPointProvider;

    @NotNull
    private final UriProvider uriProvider;

    @NotNull
    private final UrlUtil urlUtil;

    @NotNull
    private final WebviewBuilderSource webViewBuilderSource;

    public UniversalProfileDefaultRouteHandler(@NotNull Context context, @NotNull WebviewBuilderSource webViewBuilderSource, @NotNull UrlUtil urlUtil, @NotNull UriProvider uriProvider, @NotNull EndpointProviderInterface endPointProvider, @NotNull ProfileDeeplinkIntentFactory deeplinkIntentFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webViewBuilderSource, "webViewBuilderSource");
        Intrinsics.checkNotNullParameter(urlUtil, "urlUtil");
        Intrinsics.checkNotNullParameter(uriProvider, "uriProvider");
        Intrinsics.checkNotNullParameter(endPointProvider, "endPointProvider");
        Intrinsics.checkNotNullParameter(deeplinkIntentFactory, "deeplinkIntentFactory");
        this.context = context;
        this.webViewBuilderSource = webViewBuilderSource;
        this.urlUtil = urlUtil;
        this.uriProvider = uriProvider;
        this.endPointProvider = endPointProvider;
        this.deeplinkIntentFactory = deeplinkIntentFactory;
    }

    private final Intent getIntent(String route) {
        if (this.urlUtil.isNetworkUrl(route)) {
            return WebviewBuilderSource.DefaultImpls.provide$default(this.webViewBuilderSource, route, true, false, null, null, 28, null);
        }
        if (this.urlUtil.isInternalDeeplinkUrl(route)) {
            return ProfileDeeplinkIntentFactory.DefaultImpls.create$default(this.deeplinkIntentFactory, this.context, this.uriProvider.parse(route), false, false, false, 24, null);
        }
        return WebviewBuilderSource.DefaultImpls.provide$default(this.webViewBuilderSource, this.endPointProvider.getE3EndpointUrlWithPath(UrlPathProvider.INSTANCE.getPath(route)), true, false, null, null, 28, null);
    }

    @NotNull
    public final NavEvent getNavEvent(@NotNull String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return new NavEvent.NavByIntent(getIntent(route));
    }

    @NotNull
    public final Intent getNavIntent(@NotNull String route) {
        Intrinsics.checkNotNullParameter(route, "route");
        return getIntent(route);
    }
}
