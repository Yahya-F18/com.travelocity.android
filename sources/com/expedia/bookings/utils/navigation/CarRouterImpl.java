package com.expedia.bookings.utils.navigation;

import android.content.Context;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.car.activity.CarWebViewActivity;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.utils.WebViewIntentBuilderUtil;
import com.expedia.cars.utils.CarConstants;
import com.expedia.p147ui.LOBWebViewActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarRouter.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J \u0010\u0014\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0018\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\"\u0010\u0018\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/CarRouterImpl;", "Lcom/expedia/bookings/utils/navigation/CarRouter;", "posSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "carsIntentProvider", "Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/car/utils/CarsIntentProvider;)V", "goToCarsSearch", "", "context", "Landroid/content/Context;", "url", "", "expediaFlags", "", "startWebViewActivity", "isCarsWebViewFeatureEnabled", "", "startCarWebViewActivity", "startLobWebViewActivity", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarRouterImpl implements CarRouter {
    public static final int $stable = 8;

    @NotNull
    private final CarsIntentProvider carsIntentProvider;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final PointOfSaleSource posSource;

    @NotNull
    private final StringSource stringSource;

    public CarRouterImpl(@NotNull PointOfSaleSource posSource, @NotNull FeatureSource featureSource, @NotNull StringSource stringSource, @NotNull CarsIntentProvider carsIntentProvider) {
        Intrinsics.checkNotNullParameter(posSource, "posSource");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(carsIntentProvider, "carsIntentProvider");
        this.posSource = posSource;
        this.featureSource = featureSource;
        this.stringSource = stringSource;
        this.carsIntentProvider = carsIntentProvider;
    }

    private final boolean isCarsWebViewFeatureEnabled(FeatureSource featureSource) {
        return featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getCarsWebViewActivityPath());
    }

    private final void startCarWebViewActivity(Context context, String url) {
        BaseNavUtils.sendKillActivityBroadcast(context);
        if (StringsKt.m130301U(url, CarConstants.CARS_PDP_URL_PATH, false, 2, null)) {
            context.startActivity(CarWebViewActivity.INSTANCE.createIntent(context, url));
        } else {
            context.startActivity(this.carsIntentProvider.getSearchResultIntent(context, url));
        }
    }

    private final void startLobWebViewActivity(Context context, int expediaFlags, String url) {
        BaseNavUtils.sendKillActivityBroadcast(context);
        LOBWebViewActivity.IntentBuilder intentBuilder = new LOBWebViewActivity.IntentBuilder(context);
        if (url == null) {
            url = this.posSource.getPointOfSale().getCarsTabWebViewURL();
        }
        intentBuilder.setUrl(url);
        LOBWebViewActivity.IntentBuilder defaultWebViewIntentProperties = WebViewIntentBuilderUtil.setDefaultWebViewIntentProperties(intentBuilder);
        defaultWebViewIntentProperties.setTitle(this.stringSource.fetch(C9869R.string.nav_car_rentals));
        defaultWebViewIntentProperties.setTrackingName("CarWebView");
        BaseNavUtils.startActivity(context, defaultWebViewIntentProperties.getIntent(), null);
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    private final void startWebViewActivity(Context context, int expediaFlags, String url) {
        if (isCarsWebViewFeatureEnabled(this.featureSource)) {
            startCarWebViewActivity(context, url);
        } else {
            startLobWebViewActivity(context, expediaFlags, url);
        }
    }

    @Override // com.expedia.bookings.utils.navigation.CarRouter
    public void goToCarsSearch(@NotNull Context context, @NotNull String url, int expediaFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        startWebViewActivity(context, expediaFlags, url);
    }
}
