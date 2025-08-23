package com.expedia.bookings.storefront.merch;

import android.content.Context;
import com.expedia.bookings.androidcommon.action.MerchAction;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.extensions.MiscExtensionsKt;
import com.expedia.bookings.launch.LaunchScreenTracking;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import im1.InterfaceC34928d;
import im1.LaunchMerchWebViewWithInterceptor;
import im1.NavigateToMerchOffersScreen;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchActionHandler.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/storefront/merch/MerchActionHandlerImpl;", "Lcom/expedia/bookings/storefront/merch/MerchActionHandler;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "navUtilsWrapper", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "tracking", "Lcom/expedia/bookings/launch/LaunchScreenTracking;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/launch/LaunchScreenTracking;)V", "handleMerchAction", "", "action", "Lcom/expedia/bookings/androidcommon/action/MerchAction;", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MerchActionHandlerImpl implements MerchActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final INavUtilsWrapper navUtilsWrapper;

    @NotNull
    private final LaunchScreenTracking tracking;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    public MerchActionHandlerImpl(@NotNull EGWebViewLauncher webViewLauncher, @NotNull INavUtilsWrapper navUtilsWrapper, @NotNull LaunchScreenTracking tracking) {
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(navUtilsWrapper, "navUtilsWrapper");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.webViewLauncher = webViewLauncher;
        this.navUtilsWrapper = navUtilsWrapper;
        this.tracking = tracking;
    }

    @Override // com.expedia.bookings.storefront.merch.MerchActionHandler
    public void handleMerchAction(@NotNull MerchAction action, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC34928d merchTileAction = action.getMerchTileAction();
        if (action.isHero()) {
            this.tracking.trackMegaHeroCardClick(merchTileAction.getCampaignId());
        } else {
            this.tracking.trackMerchandisingTileClick(merchTileAction.getIndex() + 1, merchTileAction.getCampaignId());
        }
        if (merchTileAction instanceof LaunchMerchWebViewWithInterceptor) {
            LaunchMerchWebViewWithInterceptor launchMerchWebViewWithInterceptor = (LaunchMerchWebViewWithInterceptor) merchTileAction;
            this.webViewLauncher.launchMerchWebViewWithInterceptor(context, launchMerchWebViewWithInterceptor.getTitle(), launchMerchWebViewWithInterceptor.getResource().getValue());
        } else {
            if (!(merchTileAction instanceof NavigateToMerchOffersScreen)) {
                throw new NoWhenBranchMatchedException();
            }
            this.navUtilsWrapper.goToMerchandisingOffersScreen(context, ((NavigateToMerchOffersScreen) merchTileAction).getCampaignId());
        }
        MiscExtensionsKt.getExhaustive(Unit.f159932a);
    }
}
