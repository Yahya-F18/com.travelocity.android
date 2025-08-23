package com.expedia.bookings.loyalty.onboarding.onboardinglogger;

import android.os.Build;
import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.data.pos.PointOfSaleProvider;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.tnl.TnLExperimentCache;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.bookings.utils.Constants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: OnboardingSplunkLogger.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010 \n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0014\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\u0017H\u0002J\u000e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00130\u0019H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingSplunkLogger;", "Lcom/expedia/bookings/loyalty/onboarding/onboardinglogger/OnboardingLogger;", "systemEventLogger", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "posProvider", "Lcom/expedia/bookings/data/pos/PointOfSaleProvider;", "brandNameProvider", "Lcom/expedia/bookings/utils/BrandNameProvider;", "tnLExperimentCache", "Lcom/expedia/bookings/tnl/TnLExperimentCache;", "<init>", "(Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;Lcom/expedia/bookings/data/pos/PointOfSaleProvider;Lcom/expedia/bookings/utils/BrandNameProvider;Lcom/expedia/bookings/tnl/TnLExperimentCache;)V", "getSystemEventLogger", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "log", "", "systemEvent", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", GrowthMobileProviderImpl.MESSAGE, "", "error", "", "createSplunkData", "", "getExperiments", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class OnboardingSplunkLogger implements OnboardingLogger {
    public static final int $stable = 8;

    @NotNull
    private final BrandNameProvider brandNameProvider;

    @NotNull
    private final PointOfSaleProvider posProvider;

    @NotNull
    private final SystemEventLogger systemEventLogger;

    @NotNull
    private final TnLExperimentCache tnLExperimentCache;

    public OnboardingSplunkLogger(@NotNull SystemEventLogger systemEventLogger, @NotNull PointOfSaleProvider posProvider, @NotNull BrandNameProvider brandNameProvider, @NotNull TnLExperimentCache tnLExperimentCache) {
        Intrinsics.checkNotNullParameter(systemEventLogger, "systemEventLogger");
        Intrinsics.checkNotNullParameter(posProvider, "posProvider");
        Intrinsics.checkNotNullParameter(brandNameProvider, "brandNameProvider");
        Intrinsics.checkNotNullParameter(tnLExperimentCache, "tnLExperimentCache");
        this.systemEventLogger = systemEventLogger;
        this.posProvider = posProvider;
        this.brandNameProvider = brandNameProvider;
        this.tnLExperimentCache = tnLExperimentCache;
    }

    private final Map<String, String> createSplunkData() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("model", Build.MODEL);
        linkedHashMap.put("osVersion", Build.VERSION.RELEASE);
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = "Android".toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        linkedHashMap.put(C20314k.a.f69530b, upperCase);
        linkedHashMap.put("manufacturer", Build.MANUFACTURER);
        linkedHashMap.put(Constants.APP_VERSION_COOKIE, BuildConfig.VERSION_NAME);
        linkedHashMap.put("localTime", String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("tpid", String.valueOf(this.posProvider.getPointOfSale().getTpid()));
        linkedHashMap.put("eapid", String.valueOf(this.posProvider.getPointOfSale().getEAPID()));
        linkedHashMap.put(C20314k.a.f69542n, this.posProvider.getPointOfSale().getLocaleIdentifier().toString());
        linkedHashMap.put("languageId", String.valueOf(this.posProvider.getPointOfSale().getDualLanguageId()));
        linkedHashMap.put("posId", this.posProvider.getPointOfSale().getPointOfSaleId().name());
        linkedHashMap.put("brand", this.brandNameProvider.getBrandName());
        linkedHashMap.put("enabledTnls", getExperiments().toString());
        return linkedHashMap;
    }

    private final List<String> getExperiments() {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Long, Integer> entry : this.tnLExperimentCache.getEvaluatedExperiments().entrySet()) {
            arrayList.add(entry.getKey() + " : " + entry.getValue());
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger
    @NotNull
    public SystemEventLogger getSystemEventLogger() {
        return this.systemEventLogger;
    }

    @Override // com.expedia.bookings.loyalty.onboarding.onboardinglogger.OnboardingLogger
    public void log(@NotNull SystemEvent systemEvent, String message, Throwable error) {
        Intrinsics.checkNotNullParameter(systemEvent, "systemEvent");
        Map<String, String> mapCreateSplunkData = createSplunkData();
        if (message == null) {
            message = "";
        }
        mapCreateSplunkData.put(GrowthMobileProviderImpl.MESSAGE, message);
        getSystemEventLogger().log(systemEvent, mapCreateSplunkData, error);
    }
}
