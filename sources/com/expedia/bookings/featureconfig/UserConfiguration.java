package com.expedia.bookings.featureconfig;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserConfiguration.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/featureconfig/UserConfiguration;", "Lcom/expedia/bookings/featureconfig/BaseProductFlavourUserConfig;", "featureConfiguration", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "<init>", "(Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class UserConfiguration extends BaseProductFlavourUserConfig {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserConfiguration(@NotNull BaseFeatureConfiguration featureConfiguration) {
        super(featureConfiguration);
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
    }
}
