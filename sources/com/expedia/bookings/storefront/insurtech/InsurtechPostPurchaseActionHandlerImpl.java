package com.expedia.bookings.storefront.insurtech;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.analytics.AnalyticsLogger;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.insurtech.presentation.InsurtechPostPurchaseActivity;
import com.expedia.insurtech.utils.InsurtechHelperKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ak2;
import md0.xx1;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: InsurtechPostPurchaseActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J(\u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0011H\u0002J\u0018\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandlerImpl;", "Lcom/expedia/bookings/storefront/insurtech/InsurtechPostPurchaseActionHandler;", "egWebViewLauncher", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "logger", "Lcom/expedia/bookings/analytics/AnalyticsLogger;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/utils/intent/EGIntentFactory;Lcom/expedia/bookings/analytics/AnalyticsLogger;)V", "onCardClicked", "", "context", "Landroid/content/Context;", "link", "", "clickAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "navigateToPostPurchase", "lob", "source", "tripId", "openWebView", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class InsurtechPostPurchaseActionHandlerImpl implements InsurtechPostPurchaseActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final EGIntentFactory intentFactory;

    @NotNull
    private final AnalyticsLogger logger;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public InsurtechPostPurchaseActionHandlerImpl(@NotNull EGWebViewLauncher egWebViewLauncher, @NotNull TnLEvaluator tnLEvaluator, @NotNull EGIntentFactory intentFactory, @NotNull AnalyticsLogger logger) {
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.egWebViewLauncher = egWebViewLauncher;
        this.tnLEvaluator = tnLEvaluator;
        this.intentFactory = intentFactory;
        this.logger = logger;
    }

    private final void navigateToPostPurchase(Context context, String lob, String source, String tripId) {
        Intent intentCreate = this.intentFactory.create(context, InsurtechPostPurchaseActivity.class);
        intentCreate.putExtra("tripId", tripId);
        intentCreate.putExtra("lob", lob);
        intentCreate.putExtra("source", source);
        context.startActivity(intentCreate);
    }

    private final void openWebView(Context context, String link) {
        this.egWebViewLauncher.launchMerchWebViewWithInterceptor(context, "", link);
    }

    @Override // com.expedia.bookings.storefront.insurtech.InsurtechPostPurchaseActionHandler
    public void onCardClicked(@NotNull Context context, @NotNull String link, SDUIAnalytics clickAnalytics) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link, "link");
        if (clickAnalytics != null) {
            AnalyticsLogger.DefaultImpls.logEvent$default(this.logger, clickAnalytics, null, 2, null);
        }
        boolean zIsVariant = this.tnLEvaluator.isVariant(TnLMVTValue.INSURANCE_POST_PURCHASE_TNL, true);
        boolean zIsVariant2 = this.tnLEvaluator.isVariant(TnLMVTValue.INSURANCE_POST_PURCHASE_PACKAGE_FH, true);
        if (!zIsVariant && !zIsVariant2) {
            openWebView(context, link);
            return;
        }
        HttpUrl httpUrl = HttpUrl.INSTANCE.parse(link);
        if (httpUrl == null) {
            openWebView(context, link);
            return;
        }
        String strQueryParameter = httpUrl.queryParameter("tripId");
        if (strQueryParameter == null) {
            strQueryParameter = "";
        }
        String strQueryParameter2 = httpUrl.queryParameter("lob");
        if (strQueryParameter2 == null) {
            strQueryParameter2 = "";
        }
        String strQueryParameter3 = httpUrl.queryParameter("source");
        String str = strQueryParameter3 != null ? strQueryParameter3 : "";
        if (strQueryParameter.length() == 0 || strQueryParameter2.length() == 0 || str.length() == 0) {
            openWebView(context, link);
            return;
        }
        if (InsurtechHelperKt.mapLobToDomain(strQueryParameter2) == xx1.f206406j && zIsVariant) {
            navigateToPostPurchase(context, strQueryParameter2, str, strQueryParameter);
        } else if (InsurtechHelperKt.mapLobToDomain(strQueryParameter2) == xx1.f206409m && zIsVariant2 && InsurtechHelperKt.getPackageType(strQueryParameter2) == ak2.f187879h) {
            navigateToPostPurchase(context, strQueryParameter2, str, strQueryParameter);
        } else {
            openWebView(context, link);
        }
    }
}
