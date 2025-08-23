package com.expedia.cars.analytics;

import com.expedia.profile.utils.RewardsTrackingProviderFactoryKt;
import com.p063eg.clickstream.serde.Key;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsConstants.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/cars/analytics/AnalyticsMapping;", "", "<init>", "()V", "omnitureKeyMapping", "", "", "getOmnitureKeyMapping", "()Ljava/util/Map;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class AnalyticsMapping {

    @NotNull
    public static final AnalyticsMapping INSTANCE = new AnalyticsMapping();

    @NotNull
    private static final Map<String, String> omnitureKeyMapping = C41077t.m123594n(TuplesKt.m122991a(Key.EVENTS, RewardsTrackingProviderFactoryKt.EVENTS), TuplesKt.m122991a("products", "&&products"), TuplesKt.m122991a("currencyCode", "&&cc"));
    public static final int $stable = 8;

    private AnalyticsMapping() {
    }

    @NotNull
    public final Map<String, String> getOmnitureKeyMapping() {
        return omnitureKeyMapping;
    }
}
