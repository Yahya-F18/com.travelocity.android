package com.expedia.bookings.utils.navigation;

import android.app.TaskStackBuilder;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.app.C3733c;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.car.activity.CarSearchActivity;
import com.expedia.bookings.car.activity.CarWebViewActivity;
import com.expedia.bookings.car.utils.CarsIntentProvider;
import com.expedia.bookings.data.abacus.AbacusDetails;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.tracking.CarWebViewTracking;
import com.expedia.bookings.utils.CarExperienceEvent;
import com.expedia.bookings.utils.WebViewIntentBuilderUtil;
import com.expedia.cars.shared.CarResultsActivity;
import com.expedia.cars.utils.CarConstants;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.p147ui.LOBWebViewActivity;
import com.expedia.shoppingnavigation.ShoppingNavigationActivity;
import com.google.gson.C19427e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import sh3.C68757b;
import sh3.C68758c;
import tp3.C73923a;

/* compiled from: CarNavUtils.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u001b*\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ)\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b$\u0010%J)\u0010&\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\b\u0010\"\u001a\u0004\u0018\u00010\u001aH\u0002¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u001bH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u001bH\u0002¢\u0006\u0004\b-\u0010,J\u000f\u0010.\u001a\u00020\u001bH\u0002¢\u0006\u0004\b.\u0010,J\u000f\u0010/\u001a\u00020\u001bH\u0002¢\u0006\u0004\b/\u0010,J\u000f\u00100\u001a\u00020\u001bH\u0002¢\u0006\u0004\b0\u0010,J3\u00102\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u00101\u001a\u00020\u001b¢\u0006\u0004\b2\u00103J1\u00107\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u00104\u001a\u00020\u001a2\b\b\u0002\u00105\u001a\u00020\u001b2\b\b\u0002\u00106\u001a\u00020\u001b¢\u0006\u0004\b7\u00108J\u0015\u00109\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020\u001a¢\u0006\u0004\b9\u0010\u001dJ\u0015\u0010<\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b<\u0010=J)\u0010?\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010>\u001a\u00020\u001b¢\u0006\u0004\b?\u0010@R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010AR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010BR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010CR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010DR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010ER\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010FR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010GR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010HR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010IR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010JR\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010KR\u0014\u0010M\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010N¨\u0006O"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/CarNavUtils;", "Lcom/expedia/bookings/utils/navigation/NavUtils;", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "abTestEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnlTestEvaluator", "Lcom/expedia/bookings/features/FeatureSource;", "featureSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/tracking/CarWebViewTracking;", "carWebViewTracking", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/google/gson/e;", "gson", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "systemEventLogger", "Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "carsIntentProvider", "Lsh3/b;", "searchEntryRouter", "<init>", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/tracking/CarWebViewTracking;Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/google/gson/e;Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/car/utils/CarsIntentProvider;Lsh3/b;)V", "", "", "isPDPUrl", "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "", "expediaFlags", "url", "", "startWebViewActivity", "(Landroid/content/Context;ILjava/lang/String;)V", "startLobWebViewActivity", "isCarsWebViewFeatureEnabled", "(Lcom/expedia/bookings/features/FeatureSource;)Z", "isCarsNativeStoreFrontEnabledForEMEA", "(Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;)Z", "isCarsNativeStoreEnabledAPAC", "()Z", "isCarsNativeStoreFrontEnabled", "isCarsExperienceEnabled", "isSearchEntryCarsExperienceEnabled", "hasCachedAbacus", "createNewTaskTask", "goToCars", "(Landroid/content/Context;ILjava/lang/String;Z)V", "searchUrl", FlightsConstants.SHOW_CLOSE_BUTTON, FlightsConstants.SKIP_SEARCHFORM_BACK, "goToCarsSearchResults", "(Landroid/content/Context;Ljava/lang/String;ZZ)V", "isValidCarDeeplink", "Landroid/net/Uri;", "uri", "isValidCarSearchLocationParams", "(Landroid/net/Uri;)Z", "createNewTaskStack", "launchCarSearchActivity", "(Landroid/content/Context;Ljava/lang/String;Z)V", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "Lcom/expedia/bookings/features/FeatureSource;", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/tracking/CarWebViewTracking;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lcom/google/gson/e;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "Lcom/expedia/bookings/car/utils/CarsIntentProvider;", "Lsh3/b;", "Lcom/expedia/bookings/utils/CarExperienceEvent;", "carExperienceSystemEvent", "Lcom/expedia/bookings/utils/CarExperienceEvent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarNavUtils extends NavUtils {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final CarExperienceEvent carExperienceSystemEvent;

    @NotNull
    private final CarWebViewTracking carWebViewTracking;

    @NotNull
    private final CarsIntentProvider carsIntentProvider;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final C19427e gson;

    @NotNull
    private final PersistenceProvider persistenceProvider;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final C68757b searchEntryRouter;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLEvaluator tnlTestEvaluator;

    public CarNavUtils(@NotNull ABTestEvaluator abTestEvaluator, @NotNull TnLEvaluator tnlTestEvaluator, @NotNull FeatureSource featureSource, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull StringSource stringSource, @NotNull CarWebViewTracking carWebViewTracking, @NotNull PersistenceProvider persistenceProvider, @NotNull C19427e gson, @NotNull SystemEventLogger systemEventLogger, @NotNull CarsIntentProvider carsIntentProvider, @NotNull C68757b searchEntryRouter) {
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(tnlTestEvaluator, "tnlTestEvaluator");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(carWebViewTracking, "carWebViewTracking");
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(carsIntentProvider, "carsIntentProvider");
        Intrinsics.checkNotNullParameter(searchEntryRouter, "searchEntryRouter");
        this.abTestEvaluator = abTestEvaluator;
        this.tnlTestEvaluator = tnlTestEvaluator;
        this.featureSource = featureSource;
        this.pointOfSaleSource = pointOfSaleSource;
        this.stringSource = stringSource;
        this.carWebViewTracking = carWebViewTracking;
        this.persistenceProvider = persistenceProvider;
        this.gson = gson;
        this.systemEventLogger = systemEventLogger;
        this.carsIntentProvider = carsIntentProvider;
        this.searchEntryRouter = searchEntryRouter;
        this.carExperienceSystemEvent = new CarExperienceEvent();
    }

    public static /* synthetic */ void goToCars$default(CarNavUtils carNavUtils, Context context, int i14, String str, boolean z14, int i15, Object obj) {
        if ((i15 & 4) != 0) {
            str = null;
        }
        if ((i15 & 8) != 0) {
            z14 = true;
        }
        carNavUtils.goToCars(context, i14, str, z14);
    }

    public static /* synthetic */ void goToCarsSearchResults$default(CarNavUtils carNavUtils, Context context, String str, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        if ((i14 & 8) != 0) {
            z15 = false;
        }
        carNavUtils.goToCarsSearchResults(context, str, z14, z15);
    }

    private final boolean hasCachedAbacus() {
        List listM123527n = (List) this.gson.m53907m(this.persistenceProvider.getString("abacusCache", ""), new C73923a<List<? extends Map<String, ? extends AbacusDetails>>>() { // from class: com.expedia.bookings.utils.navigation.CarNavUtils$hasCachedAbacus$abacusDetailsType$1
        }.getType());
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        if (((Map) CollectionsKt.firstOrNull(listM123527n)) != null) {
            return !r3.isEmpty();
        }
        return false;
    }

    private final boolean isCarsExperienceEnabled() {
        return this.tnlTestEvaluator.isVariant(TnLMVTValue.NATIVE_CARS_EXPERIENCE_CONTAINER, true);
    }

    private final boolean isCarsNativeStoreEnabledAPAC() {
        PointOfSaleId pointOfSaleId = this.pointOfSaleSource.getPointOfSale().getPointOfSaleId();
        return pointOfSaleId == PointOfSaleId.JAPAN || pointOfSaleId == PointOfSaleId.SOUTH_KOREA || pointOfSaleId == PointOfSaleId.TAIWAN || pointOfSaleId == PointOfSaleId.HONG_KONG || pointOfSaleId == PointOfSaleId.INDIA || pointOfSaleId == PointOfSaleId.SINGAPORE;
    }

    private final boolean isCarsNativeStoreFrontEnabled() {
        return Intrinsics.m123810e(this.pointOfSaleSource.getPointOfSale().getBusinessRegion(), "NA") || Intrinsics.m123810e(this.pointOfSaleSource.getPointOfSale().getBusinessRegion(), "LATAM") || Intrinsics.m123810e(this.pointOfSaleSource.getPointOfSale().getBusinessRegion(), "ANZ");
    }

    private final boolean isCarsNativeStoreFrontEnabledForEMEA(ABTestEvaluator abTestEvaluator) {
        ABTest EBAndroidAppCarsNativeStoreFrontEMEA = AbacusUtils.EBAndroidAppCarsNativeStoreFrontEMEA;
        Intrinsics.checkNotNullExpressionValue(EBAndroidAppCarsNativeStoreFrontEMEA, "EBAndroidAppCarsNativeStoreFrontEMEA");
        return abTestEvaluator.isVariant1(EBAndroidAppCarsNativeStoreFrontEMEA) && Intrinsics.m123810e(this.pointOfSaleSource.getPointOfSale().getBusinessRegion(), "EMEA");
    }

    private final boolean isCarsWebViewFeatureEnabled(FeatureSource featureSource) {
        return featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getCarsWebViewActivityPath());
    }

    private final boolean isPDPUrl(String str) {
        if (str != null) {
            return StringsKt.m130301U(str, CarConstants.CARS_PDP_URL_PATH, false, 2, null);
        }
        return false;
    }

    private final boolean isSearchEntryCarsExperienceEnabled() {
        return this.tnlTestEvaluator.isVariant(TnLMVTValue.SEARCH_ENTRY_CARS_EXPERIENCE_CONTAINER, true);
    }

    public static /* synthetic */ void launchCarSearchActivity$default(CarNavUtils carNavUtils, Context context, String str, boolean z14, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z14 = true;
        }
        carNavUtils.launchCarSearchActivity(context, str, z14);
    }

    private final void startLobWebViewActivity(Context context, int expediaFlags, String url) {
        BaseNavUtils.sendKillActivityBroadcast(context);
        LOBWebViewActivity.IntentBuilder intentBuilder = new LOBWebViewActivity.IntentBuilder(context);
        if (url == null) {
            url = this.pointOfSaleSource.getPointOfSale().getCarsTabWebViewURL();
        }
        intentBuilder.setUrl(url);
        LOBWebViewActivity.IntentBuilder defaultWebViewIntentProperties = WebViewIntentBuilderUtil.setDefaultWebViewIntentProperties(intentBuilder);
        defaultWebViewIntentProperties.setTitle(this.stringSource.fetch(C9869R.string.toolbar_label_car_rentals));
        defaultWebViewIntentProperties.setTrackingName("CarWebView");
        BaseNavUtils.startActivity(context, defaultWebViewIntentProperties.getIntent(), null);
        BaseNavUtils.finishIfFlagged(context, expediaFlags);
    }

    private final void startWebViewActivity(Context context, int expediaFlags, String url) {
        if (!isCarsWebViewFeatureEnabled(this.featureSource)) {
            startLobWebViewActivity(context, expediaFlags, url);
        } else {
            BaseNavUtils.sendKillActivityBroadcast(context);
            context.startActivity(CarWebViewActivity.INSTANCE.createIntent(context, url));
        }
    }

    public final void goToCars(@NotNull Context context, int expediaFlags, String url, boolean createNewTaskTask) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!isCarsExperienceEnabled() && !isSearchEntryCarsExperienceEnabled()) {
            this.carWebViewTracking.trackAppCarWebViewTests();
            String strValueOf = String.valueOf(hasCachedAbacus());
            if (isCarsNativeStoreFrontEnabled() || isCarsNativeStoreFrontEnabledForEMEA(this.abTestEvaluator) || isCarsNativeStoreEnabledAPAC()) {
                SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.carExperienceSystemEvent, C41077t.m123594n(TuplesKt.m122991a("CarExperience", "Native"), TuplesKt.m122991a("AbacusCache", strValueOf)), null, 4, null);
                launchCarSearchActivity(context, url, createNewTaskTask);
                return;
            } else {
                SystemEventLogger.DefaultImpls.log$default(this.systemEventLogger, this.carExperienceSystemEvent, C41077t.m123594n(TuplesKt.m122991a("CarExperience", "WebView"), TuplesKt.m122991a("AbacusCache", strValueOf)), null, 4, null);
                startWebViewActivity(context, expediaFlags, url);
                return;
            }
        }
        if (isPDPUrl(url)) {
            context.startActivity(CarResultsActivity.INSTANCE.createIntent(context, url));
            return;
        }
        if (url != null && !isValidCarDeeplink(url)) {
            startWebViewActivity(context, expediaFlags, url);
            return;
        }
        if (isSearchEntryCarsExperienceEnabled()) {
            C68757b.m214903c(this.searchEntryRouter, context, C68758c.m214909c(url), false, 4, null);
            return;
        }
        Intent intent = new Intent();
        intent.addFlags(536870912);
        intent.setClass(context, ShoppingNavigationActivity.class);
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_LOB, LineOfBusiness.CARS);
        intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_DEEPLINK, url);
        context.startActivity(intent);
    }

    public final void goToCarsSearchResults(@NotNull Context context, @NotNull String searchUrl, boolean showCloseButton, boolean skipSearchFormBack) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(searchUrl, "searchUrl");
        if (isSearchEntryCarsExperienceEnabled() && !skipSearchFormBack) {
            C68757b.m214903c(this.searchEntryRouter, context, C68758c.m214909c(searchUrl), false, 4, null);
            return;
        }
        if (isCarsExperienceEnabled()) {
            Intent intent = new Intent();
            intent.addFlags(536870912);
            intent.setClass(context, ShoppingNavigationActivity.class);
            intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_LOB, LineOfBusiness.CARS);
            intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_DEEPLINK, searchUrl);
            context.startActivity(intent);
            return;
        }
        if (!isCarsWebViewFeatureEnabled(this.featureSource) && !TnLEvaluator.DefaultImpls.isVariant$default(this.tnlTestEvaluator, TnLMVTValue.CAR_NATIVE_SRP_CIS_TEST, false, 2, null)) {
            startLobWebViewActivity(context, 0, searchUrl);
            return;
        }
        BaseNavUtils.sendKillActivityBroadcast(context);
        NavUtils.getLaunchIntent(context).addFlags(536903680);
        Intent intentCreateIntent = CarSearchActivity.INSTANCE.createIntent(context, searchUrl);
        Intent intentPutExtras = StringsKt.m130301U(searchUrl, CarConstants.CARS_PDP_URL_PATH, false, 2, null) ? this.carsIntentProvider.getDetailPageIntent(context, searchUrl).putExtras(C33545c.m99648b(TuplesKt.m122991a(CarResultsActivity.CAR_DETAILS_CLOSE_BUTTON, Boolean.valueOf(showCloseButton)))) : this.carsIntentProvider.getSearchResultIntent(context, searchUrl).putExtras(C33545c.m99648b(TuplesKt.m122991a(CarResultsActivity.CAR_SERP_CLOSE_BUTTON, Boolean.valueOf(showCloseButton))));
        Intrinsics.m123812g(intentPutExtras);
        Bundle bundleMo16232c = showCloseButton ? C3733c.m16230a(context, C10001R.anim.slide_up_partially, C10001R.anim.slide_down_partially).mo16232c() : null;
        if (skipSearchFormBack) {
            context.startActivity(intentPutExtras, bundleMo16232c);
        } else {
            context.startActivities(new Intent[]{intentCreateIntent, intentPutExtras});
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isValidCarDeeplink(@org.jetbrains.annotations.NotNull java.lang.String r3) {
        /*
            r2 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            r0 = 0
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L22
            android.net.Uri r1 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L22
            boolean r3 = com.expedia.cars.utils.StringExtensionsKt.isDetailUrl(r3)     // Catch: java.lang.Throwable -> L22
            if (r3 == 0) goto L24
            java.lang.String r3 = "piid"
            java.lang.String r3 = r1.getQueryParameter(r3)     // Catch: java.lang.Throwable -> L22
            if (r3 == 0) goto L24
            boolean r3 = kotlin.text.StringsKt.m130339n0(r3)     // Catch: java.lang.Throwable -> L22
            if (r3 == 0) goto L4b
            goto L24
        L22:
            r2 = move-exception
            goto L57
        L24:
            kotlin.jvm.internal.Intrinsics.m123812g(r1)     // Catch: java.lang.Throwable -> L22
            boolean r2 = r2.isValidCarSearchLocationParams(r1)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L4d
            java.lang.String r2 = "date1"
            java.lang.String r2 = r1.getQueryParameter(r2)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L4d
            boolean r2 = kotlin.text.StringsKt.m130339n0(r2)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L3c
            goto L4d
        L3c:
            java.lang.String r2 = "date2"
            java.lang.String r2 = r1.getQueryParameter(r2)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L4d
            boolean r2 = kotlin.text.StringsKt.m130339n0(r2)     // Catch: java.lang.Throwable -> L22
            if (r2 == 0) goto L4b
            goto L4d
        L4b:
            r2 = 1
            goto L4e
        L4d:
            r2 = r0
        L4e:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L22
            java.lang.Object r2 = kotlin.Result.m122974b(r2)     // Catch: java.lang.Throwable -> L22
            goto L61
        L57:
            kotlin.Result$Companion r3 = kotlin.Result.INSTANCE
            java.lang.Object r2 = kotlin.ResultKt.m122983a(r2)
            java.lang.Object r2 = kotlin.Result.m122974b(r2)
        L61:
            boolean r3 = kotlin.Result.m122979g(r2)
            if (r3 == 0) goto L68
            r2 = 0
        L68:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto L70
            boolean r0 = r2.booleanValue()
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.utils.navigation.CarNavUtils.isValidCarDeeplink(java.lang.String):boolean");
    }

    public final boolean isValidCarSearchLocationParams(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = uri.getQueryParameter("locn");
        if (queryParameter != null && !StringsKt.m130339n0(queryParameter)) {
            return true;
        }
        String queryParameter2 = uri.getQueryParameter("dpln");
        return (queryParameter2 == null || StringsKt.m130339n0(queryParameter2)) ? false : true;
    }

    public final void launchCarSearchActivity(@NotNull Context context, String url, boolean createNewTaskStack) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.carWebViewTracking.trackCarsNativePageName();
        Intent intentCreateIntent = CarSearchActivity.INSTANCE.createIntent(context, url);
        if (!createNewTaskStack) {
            context.startActivity(intentCreateIntent);
            return;
        }
        BaseNavUtils.sendKillActivityBroadcast(context);
        Intent launchIntent = NavUtils.getLaunchIntent(context);
        launchIntent.addFlags(536903680);
        context.startActivities(TaskStackBuilder.create(context).addNextIntent(launchIntent).addNextIntent(intentCreateIntent).getIntents());
    }
}
