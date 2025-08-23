package com.expedia.p148vm.launch;

import com.expedia.bookings.deeplink.DeepLink;
import com.expedia.bookings.deeplink.DeepLinkLogger;
import com.expedia.bookings.deeplink.DeepLinkParser;
import com.expedia.bookings.deeplink.HomeDeepLink;
import com.expedia.bookings.deeplink.IDeepLinkRouter;
import com.expedia.bookings.deeplink.UniversalDeepLinkParser;
import com.expedia.bookings.deeplink.WebDeepLink;
import com.expedia.bookings.tracking.DeepLinkTracking;
import com.expedia.p125lx.common.MapConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeepLinkWebViewActivityViewModel.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0016J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001f\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0014\u001a\u0012\u0012\u0004\u0012\u00020\u00160\u0015j\b\u0012\u0004\u0012\u00020\u0016`\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006#"}, m122960d2 = {"Lcom/expedia/vm/launch/DeepLinkWebViewActivityViewModel;", "", "universalDeepLinkParser", "Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;", "deepLinkRouter", "Lcom/expedia/bookings/deeplink/IDeepLinkRouter;", "deepLinkLogger", "Lcom/expedia/bookings/deeplink/DeepLinkLogger;", "deepLinkTracking", "Lcom/expedia/bookings/tracking/DeepLinkTracking;", "homeDeepLink", "Lcom/expedia/bookings/deeplink/HomeDeepLink;", "<init>", "(Lcom/expedia/bookings/deeplink/UniversalDeepLinkParser;Lcom/expedia/bookings/deeplink/IDeepLinkRouter;Lcom/expedia/bookings/deeplink/DeepLinkLogger;Lcom/expedia/bookings/tracking/DeepLinkTracking;Lcom/expedia/bookings/deeplink/HomeDeepLink;)V", "shouldInterceptToNative", "", "getShouldInterceptToNative", "()Z", "setShouldInterceptToNative", "(Z)V", "interceptWhitelist", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getInterceptWhitelist", "()Ljava/util/ArrayList;", "setInterceptWhitelist", "(Ljava/util/ArrayList;)V", "shouldOverrideUrlLoading", "url", "shouldOverrideHttpUrl", "httpUrl", "Lokhttp3/HttpUrl;", "getFinalDeepLink", "Lcom/expedia/bookings/deeplink/DeepLink;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DeepLinkWebViewActivityViewModel {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkLogger deepLinkLogger;

    @NotNull
    private final IDeepLinkRouter deepLinkRouter;

    @NotNull
    private final DeepLinkTracking deepLinkTracking;

    @NotNull
    private final HomeDeepLink homeDeepLink;

    @NotNull
    private ArrayList<String> interceptWhitelist;
    private boolean shouldInterceptToNative;

    @NotNull
    private final UniversalDeepLinkParser universalDeepLinkParser;

    public DeepLinkWebViewActivityViewModel(@NotNull UniversalDeepLinkParser universalDeepLinkParser, @NotNull IDeepLinkRouter deepLinkRouter, @NotNull DeepLinkLogger deepLinkLogger, @NotNull DeepLinkTracking deepLinkTracking, @NotNull HomeDeepLink homeDeepLink) {
        Intrinsics.checkNotNullParameter(universalDeepLinkParser, "universalDeepLinkParser");
        Intrinsics.checkNotNullParameter(deepLinkRouter, "deepLinkRouter");
        Intrinsics.checkNotNullParameter(deepLinkLogger, "deepLinkLogger");
        Intrinsics.checkNotNullParameter(deepLinkTracking, "deepLinkTracking");
        Intrinsics.checkNotNullParameter(homeDeepLink, "homeDeepLink");
        this.universalDeepLinkParser = universalDeepLinkParser;
        this.deepLinkRouter = deepLinkRouter;
        this.deepLinkLogger = deepLinkLogger;
        this.deepLinkTracking = deepLinkTracking;
        this.homeDeepLink = homeDeepLink;
        this.interceptWhitelist = new ArrayList<>();
    }

    private final DeepLink getFinalDeepLink(HttpUrl httpUrl) {
        String strQueryParameter = httpUrl.queryParameter("$canonical_url");
        return (strQueryParameter == null || strQueryParameter.length() == 0) ? DeepLinkParser.DefaultImpls.parseDeepLink$default(this.universalDeepLinkParser, httpUrl, false, 2, null) : this.homeDeepLink;
    }

    private final boolean shouldOverrideHttpUrl(HttpUrl httpUrl) {
        String routingDestination = this.universalDeepLinkParser.getRoutingDestination(httpUrl);
        if (this.shouldInterceptToNative || this.interceptWhitelist.contains(routingDestination)) {
            DeepLink finalDeepLink = getFinalDeepLink(httpUrl);
            if (!(finalDeepLink instanceof WebDeepLink)) {
                this.deepLinkTracking.trackTransitionToDeepLinkableScreen();
                DeepLinkLogger deepLinkLogger = this.deepLinkLogger;
                String simpleName = finalDeepLink.getClass().getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                DeepLinkLogger.DefaultImpls.logDeepLink$default(deepLinkLogger, simpleName, httpUrl.getUrl(), httpUrl.encodedPath(), httpUrl.host(), null, MapConstants.DEFAULT_COORDINATE, false, Boolean.TRUE, null, 256, null);
                this.deepLinkRouter.route(finalDeepLink, false);
                return true;
            }
        }
        return false;
    }

    @NotNull
    public final ArrayList<String> getInterceptWhitelist() {
        return this.interceptWhitelist;
    }

    public final boolean getShouldInterceptToNative() {
        return this.shouldInterceptToNative;
    }

    public final void setInterceptWhitelist(@NotNull ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.interceptWhitelist = arrayList;
    }

    public final void setShouldInterceptToNative(boolean z14) {
        this.shouldInterceptToNative = z14;
    }

    public final boolean shouldOverrideUrlLoading(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(url);
        if (httpUrl != null) {
            return shouldOverrideHttpUrl(httpUrl);
        }
        return false;
    }
}
