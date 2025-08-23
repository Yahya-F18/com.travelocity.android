package com.expedia.analytics.legacy.cras;

import com.expedia.bookings.androidcommon.cookiemanagement.CookieManagementRefactorFeatureController;
import com.expedia.bookings.androidcommon.cookiemanagement.EGCookieHandler;
import com.expedia.bookings.androidcommon.cookiemanagement.util.CookieExpiryGenerator;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.PersistentCookieManager;
import java.net.URI;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import okhttp3.Cookie;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: CRASTrackingUtil.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B1\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/analytics/legacy/cras/CRASTrackingUtil;", "", "cookieManager", "Lcom/expedia/bookings/utils/PersistentCookieManager;", "endpointProvider", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "egCookieHandler", "Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;", "cookieExpiryGenerator", "Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGenerator;", "cookieManagementRefactorFeatureController", "Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;", "<init>", "(Lcom/expedia/bookings/utils/PersistentCookieManager;Lcom/expedia/bookings/server/EndpointProviderInterface;Lcom/expedia/bookings/androidcommon/cookiemanagement/EGCookieHandler;Lcom/expedia/bookings/androidcommon/cookiemanagement/util/CookieExpiryGenerator;Lcom/expedia/bookings/androidcommon/cookiemanagement/CookieManagementRefactorFeatureController;)V", "storeMarketingCode", "", "marketingValue", "", "dateNow", "Lorg/joda/time/DateTime;", "Companion", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class CRASTrackingUtil {

    @NotNull
    private static final String CRAS_COOKIE_NAME = "CRAS";

    @NotNull
    private final CookieExpiryGenerator cookieExpiryGenerator;

    @NotNull
    private final CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController;

    @NotNull
    private final PersistentCookieManager cookieManager;

    @NotNull
    private final EGCookieHandler egCookieHandler;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    public CRASTrackingUtil(@NotNull PersistentCookieManager cookieManager, @NotNull EndpointProviderInterface endpointProvider, @NotNull EGCookieHandler egCookieHandler, @NotNull CookieExpiryGenerator cookieExpiryGenerator, @NotNull CookieManagementRefactorFeatureController cookieManagementRefactorFeatureController) {
        Intrinsics.checkNotNullParameter(cookieManager, "cookieManager");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        Intrinsics.checkNotNullParameter(egCookieHandler, "egCookieHandler");
        Intrinsics.checkNotNullParameter(cookieExpiryGenerator, "cookieExpiryGenerator");
        Intrinsics.checkNotNullParameter(cookieManagementRefactorFeatureController, "cookieManagementRefactorFeatureController");
        this.cookieManager = cookieManager;
        this.endpointProvider = endpointProvider;
        this.egCookieHandler = egCookieHandler;
        this.cookieExpiryGenerator = cookieExpiryGenerator;
        this.cookieManagementRefactorFeatureController = cookieManagementRefactorFeatureController;
    }

    public final void storeMarketingCode(@NotNull String marketingValue, @NotNull DateTime dateNow) {
        Intrinsics.checkNotNullParameter(marketingValue, "marketingValue");
        Intrinsics.checkNotNullParameter(dateNow, "dateNow");
        if (!this.cookieManagementRefactorFeatureController.isRefactoredEnabledForCRASTracking()) {
            this.cookieManager.put(new URI(this.endpointProvider.getE3EndpointUrl()), C41076s.m123584f(TuplesKt.m122991a("Set-Cookie", C41062e.m123518e(new Cookie.Builder().name(CRAS_COOKIE_NAME).value(marketingValue).domain(this.endpointProvider.getDomainUrl()).expiresAt(dateNow.plusDays(7).getMillis()).build().toString()))));
        } else {
            this.egCookieHandler.removeCookie(CRAS_COOKIE_NAME);
            EGCookieHandler eGCookieHandler = this.egCookieHandler;
            CookieExpiryGenerator cookieExpiryGenerator = this.cookieExpiryGenerator;
            Duration.Companion companion = Duration.INSTANCE;
            eGCookieHandler.setCookie(CRAS_COOKIE_NAME, marketingValue, cookieExpiryGenerator.getExpiry(Duration.m130482z(DurationKt.m130508s(7, DurationUnit.f164537k))));
        }
    }
}
