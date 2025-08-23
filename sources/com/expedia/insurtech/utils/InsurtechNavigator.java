package com.expedia.insurtech.utils;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechNavigator.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0000¢\u0006\u0002\b\u000eJ\u001d\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bH\u0000¢\u0006\u0002\b\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/insurtech/utils/InsurtechNavigator;", "", "deeeplinkActionHandler", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "<init>", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;)V", "navigateToTripsDeeplink", "", "url", "", "context", "Landroid/content/Context;", "navigateToTripsDeeplink$insurtech_release", "redirectToPostPurchaseWebView", "redirectToPostPurchaseWebView$insurtech_release", "insurtech_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class InsurtechNavigator {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkActionHandler deeeplinkActionHandler;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    public InsurtechNavigator(@NotNull DeepLinkActionHandler deeeplinkActionHandler, @NotNull EGWebViewLauncher egWebViewLauncher) {
        Intrinsics.checkNotNullParameter(deeeplinkActionHandler, "deeeplinkActionHandler");
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        this.deeeplinkActionHandler = deeeplinkActionHandler;
        this.egWebViewLauncher = egWebViewLauncher;
    }

    public final void navigateToTripsDeeplink$insurtech_release(@NotNull String url, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(context, "context");
        DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeeplinkActionHandler, url, context, false, 4, null);
    }

    public final void redirectToPostPurchaseWebView$insurtech_release(@NotNull Context context, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        this.egWebViewLauncher.launchMerchWebView(context, "", url);
    }
}
