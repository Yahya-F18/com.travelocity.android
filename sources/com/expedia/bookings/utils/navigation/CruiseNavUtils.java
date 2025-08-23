package com.expedia.bookings.utils.navigation;

import android.content.Context;
import com.expedia.bookings.androidcommon.communicationCenter.UtilsExtensionsKt;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.cruise.utils.CruiseFallBackUtil;
import com.expedia.bookings.utils.WebViewIntentBuilderUtil;
import com.expedia.p147ui.LOBWebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CruiseNavUtils.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/CruiseNavUtils;", "Lcom/expedia/bookings/utils/navigation/NavUtils;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "startCruiseWebViewActivity", "", "context", "Landroid/content/Context;", "title", "", "url", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CruiseNavUtils extends NavUtils {
    public static final int $stable = 8;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    public CruiseNavUtils(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.pointOfSaleSource = pointOfSaleSource;
    }

    public final void startCruiseWebViewActivity(@NotNull Context context, @NotNull String title, @NotNull String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        BaseNavUtils.sendKillActivityBroadcast(context);
        LOBWebViewActivity.IntentBuilder intentBuilder = new LOBWebViewActivity.IntentBuilder(context);
        intentBuilder.setUrl(CruiseFallBackUtil.INSTANCE.getFinalURL(this.pointOfSaleSource.getPointOfSale(), url));
        intentBuilder.setRetryOnFailure(true);
        intentBuilder.setHandleBack(true);
        LOBWebViewActivity.IntentBuilder defaultWebViewIntentProperties = WebViewIntentBuilderUtil.setDefaultWebViewIntentProperties(intentBuilder);
        defaultWebViewIntentProperties.setTitle(title);
        defaultWebViewIntentProperties.setTrackingName("CruiseWebView");
        defaultWebViewIntentProperties.setDarkMode(UtilsExtensionsKt.isDarkModeOn(context));
        BaseNavUtils.startActivity(context, defaultWebViewIntentProperties.getIntent(), null);
        BaseNavUtils.finishIfFlagged(context, 0);
    }
}
