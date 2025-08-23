package com.expedia.bookings.storefront.sponsoredcontent;

import android.content.Context;
import com.expedia.bookings.androidcommon.action.SponsoredContentComponentAction;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.sponsoredcontent.MeSoRumUtilsKt;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.performance.tracker.model.ScreenId;
import java.util.Map;
import js2.AbstractC37959g;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tj0.EnumC72665t;
import tj0.EnumC72667v;
import tj0.Error;
import tj0.InterfaceC72640c0;
import tj0.InterfaceC72669x;
import tj0.SingleAction;
import vr2.SponsoredContentAdData;

/* compiled from: SponsoredContentClickActionHandler.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J-\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J7\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00112\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u00132\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandlerImpl;", "Lcom/expedia/bookings/storefront/sponsoredcontent/SponsoredContentClickActionHandler;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "webViewLauncher", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Ltj0/c0;", "rumTrackerProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Ltj0/c0;)V", "Lcom/expedia/bookings/androidcommon/action/SponsoredContentComponentAction;", "action", "Landroid/content/Context;", "context", "", "handleSponsoredAdsClickAction", "(Lcom/expedia/bookings/androidcommon/action/SponsoredContentComponentAction;Landroid/content/Context;)V", "", "actionName", "", "", "ddAttributes", "sendCustomActionToRum", "(Ljava/lang/String;Ljava/util/Map;)V", GrowthMobileProviderImpl.MESSAGE, "", "error", "sendErrorToRum", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/Throwable;)V", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Ltj0/c0;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SponsoredContentClickActionHandlerImpl implements SponsoredContentClickActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final InterfaceC72640c0 rumTrackerProvider;

    @NotNull
    private final EGWebViewLauncher webViewLauncher;

    public SponsoredContentClickActionHandlerImpl(@NotNull EGWebViewLauncher webViewLauncher, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull InterfaceC72640c0 rumTrackerProvider) {
        Intrinsics.checkNotNullParameter(webViewLauncher, "webViewLauncher");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        Intrinsics.checkNotNullParameter(rumTrackerProvider, "rumTrackerProvider");
        this.webViewLauncher = webViewLauncher;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.rumTrackerProvider = rumTrackerProvider;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit handleSponsoredAdsClickAction$lambda$0(SponsoredContentClickActionHandlerImpl sponsoredContentClickActionHandlerImpl, String errorCode, Map ddAttributes) {
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        sponsoredContentClickActionHandlerImpl.sendErrorToRum(errorCode, C41077t.m123589B(ddAttributes), null);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.storefront.sponsoredcontent.SponsoredContentClickActionHandler
    public void handleSponsoredAdsClickAction(@NotNull SponsoredContentComponentAction action, @NotNull Context context) {
        SponsoredContentAdData adData;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC37959g interaction = action.getInteraction();
        AbstractC37959g.OnClick onClick = interaction instanceof AbstractC37959g.OnClick ? (AbstractC37959g.OnClick) interaction : null;
        if (onClick == null || (adData = onClick.getAdData()) == null) {
            return;
        }
        String adjustedSponsoredClickUrl = MeSoRumUtilsKt.getAdjustedSponsoredClickUrl(adData, ScreenId.HOME.getId(), new C12705x61b92851(this), new Function2() { // from class: com.expedia.bookings.storefront.sponsoredcontent.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return SponsoredContentClickActionHandlerImpl.handleSponsoredAdsClickAction$lambda$0(this.f49338d, (String) obj, (Map) obj2);
            }
        });
        String title = adData.getTitle();
        if (title == null) {
            title = "";
        }
        if (this.productFlavourFeatureConfig.isExpediaBrand()) {
            this.webViewLauncher.launchMerchWebViewWithInterceptor(context, title, adjustedSponsoredClickUrl);
        } else {
            EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(this.webViewLauncher, context, title, adjustedSponsoredClickUrl, null, false, false, false, false, false, false, 1008, null);
        }
    }

    public final void sendCustomActionToRum(@NotNull String actionName, @NotNull Map<String, ? extends Object> ddAttributes) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        this.rumTrackerProvider.trackEvent(new SingleAction(ScreenId.HOME.getId(), EnumC72665t.f293440i, actionName, C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, ddAttributes))));
    }

    public final void sendErrorToRum(@NotNull String message, @NotNull Map<String, ? extends Object> ddAttributes, Throwable error) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(ddAttributes, "ddAttributes");
        this.rumTrackerProvider.trackEvent(new Error(ScreenId.HOME.getId(), C41076s.m123584f(TuplesKt.m122991a(InterfaceC72669x.a.f293467g, ddAttributes)), message, EnumC72667v.f293448d, error));
    }
}
