package com.expedia.bookings.deeplink;

import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: DeepLinkHandlerUtil.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJH\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0011JD\u0010\u0015\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/DeepLinkHandlerUtil;", "", "deepLinkRouter", "Lcom/expedia/bookings/deeplink/IDeepLinkRouter;", "deepLinkParser", "Lcom/expedia/bookings/deeplink/RootDeepLinkParser;", "logger", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "<init>", "(Lcom/expedia/bookings/deeplink/IDeepLinkRouter;Lcom/expedia/bookings/deeplink/RootDeepLinkParser;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "parseAndRouteDeeplink", "", "scheme", "", "urlString", "deferredDeepLink", "buildNewTask", "", "onComplete", "Lkotlin/Function0;", "isFromSEODeepLink", "routeDeepLink", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DeepLinkHandlerUtil {

    @NotNull
    private final RootDeepLinkParser deepLinkParser;

    @NotNull
    private final IDeepLinkRouter deepLinkRouter;

    @NotNull
    private final FirebaseCrashlyticsLogger logger;

    public DeepLinkHandlerUtil(@NotNull IDeepLinkRouter deepLinkRouter, @NotNull RootDeepLinkParser deepLinkParser, @NotNull FirebaseCrashlyticsLogger logger) {
        Intrinsics.checkNotNullParameter(deepLinkRouter, "deepLinkRouter");
        Intrinsics.checkNotNullParameter(deepLinkParser, "deepLinkParser");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.deepLinkRouter = deepLinkRouter;
        this.deepLinkParser = deepLinkParser;
        this.logger = logger;
    }

    public static /* synthetic */ void parseAndRouteDeeplink$default(DeepLinkHandlerUtil deepLinkHandlerUtil, String str, String str2, String str3, boolean z14, Function0 function0, boolean z15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            str3 = null;
        }
        String str4 = str3;
        if ((i14 & 8) != 0) {
            z14 = true;
        }
        boolean z16 = z14;
        if ((i14 & 32) != 0) {
            z15 = false;
        }
        deepLinkHandlerUtil.parseAndRouteDeeplink(str, str2, str4, z16, function0, z15);
    }

    private final void routeDeepLink(String scheme, String urlString, String deferredDeepLink, final boolean buildNewTask, final Function0<Unit> onComplete, boolean isFromSEODeepLink) {
        this.deepLinkParser.parseDeepLink(scheme, urlString, deferredDeepLink, isFromSEODeepLink).subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.deeplink.DeepLinkHandlerUtil.routeDeepLink.1
            @Override // zs3.InterfaceC88517g
            public final void accept(DeepLink deepLink) {
                Intrinsics.checkNotNullParameter(deepLink, "deepLink");
                DeepLinkHandlerUtil.this.deepLinkRouter.route(deepLink, buildNewTask);
                Function0<Unit> function0 = onComplete;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }, new InterfaceC88517g() { // from class: com.expedia.bookings.deeplink.DeepLinkHandlerUtil.routeDeepLink.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Throwable it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
    }

    public final void parseAndRouteDeeplink(String scheme, @NotNull String urlString, String deferredDeepLink, boolean buildNewTask, Function0<Unit> onComplete, boolean isFromSEODeepLink) {
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        this.logger.logMessage("opening deeplink : " + urlString);
        routeDeepLink(scheme, urlString, deferredDeepLink, buildNewTask, onComplete, isFromSEODeepLink);
    }
}
