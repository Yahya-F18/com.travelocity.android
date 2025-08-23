package com.expedia.bookings.utils;

import com.expedia.bookings.BuildConfig;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: BrandNameProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/utils/BrandNameProvider;", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "getBrandName", "", "getBrandNameInEnglish", "getBrandRewardsProgramName", "getBrandApplicationName", "getBrandConfigFlavor", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BrandNameProvider implements BrandNameSource {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public BrandNameProvider(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.bookings.androidcommon.utils.BrandNameSource
    @NotNull
    public String getBrandApplicationName() {
        return StringsKt.m130283G0(BuildConfig.APPLICATION_ID, ".debug");
    }

    @Override // com.expedia.bookings.androidcommon.utils.BrandNameSource
    @NotNull
    public String getBrandConfigFlavor() {
        return "travelocity";
    }

    @Override // com.expedia.bookings.androidcommon.utils.BrandNameSource
    @NotNull
    public String getBrandName() {
        return this.stringSource.fetch(C9869R.string.brand_name);
    }

    @Override // com.expedia.bookings.androidcommon.utils.BrandNameSource
    @NotNull
    public String getBrandNameInEnglish() {
        return BuildConfig.BRAND_NAME;
    }

    @Override // com.expedia.bookings.androidcommon.utils.BrandNameSource
    @NotNull
    public String getBrandRewardsProgramName() {
        return this.stringSource.fetch(C9869R.string.brand_reward_name);
    }
}
