package com.expedia.analytics.dagger;

import com.expedia.analytics.legacy.uisprime.OmnitureToUISPrimeDataMapper;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeDataMapperModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J@\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\b\b\u0001\u0010\t\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\u0006H\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/analytics/dagger/UISPrimeDataMapperModule;", "", "<init>", "()V", "provideUISPrimeDataMappers", "", "Lcom/expedia/analytics/legacy/uisprime/OmnitureToUISPrimeDataMapper;", "referrerMapper", "performanceMapper", "abacusMapper", "eventsMapper", "pageDataMapper", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UISPrimeDataMapperModule {

    @NotNull
    public static final UISPrimeDataMapperModule INSTANCE = new UISPrimeDataMapperModule();

    private UISPrimeDataMapperModule() {
    }

    @NotNull
    public final List<OmnitureToUISPrimeDataMapper> provideUISPrimeDataMappers(@NotNull OmnitureToUISPrimeDataMapper referrerMapper, @NotNull OmnitureToUISPrimeDataMapper performanceMapper, @NotNull OmnitureToUISPrimeDataMapper abacusMapper, @NotNull OmnitureToUISPrimeDataMapper eventsMapper, @NotNull OmnitureToUISPrimeDataMapper pageDataMapper) {
        Intrinsics.checkNotNullParameter(referrerMapper, "referrerMapper");
        Intrinsics.checkNotNullParameter(performanceMapper, "performanceMapper");
        Intrinsics.checkNotNullParameter(abacusMapper, "abacusMapper");
        Intrinsics.checkNotNullParameter(eventsMapper, "eventsMapper");
        Intrinsics.checkNotNullParameter(pageDataMapper, "pageDataMapper");
        return C41063f.m123530q(referrerMapper, performanceMapper, abacusMapper, eventsMapper, pageDataMapper);
    }
}
