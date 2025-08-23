package com.expedia.bookings.platformfeatures.p085di;

import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppString.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/di/AppStrings;", "", "<init>", "(Ljava/lang/String;I)V", BranchConstants.BRAND_KEYWORD, "ONE_TRUST_APP_ID", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppStrings {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ AppStrings[] $VALUES;
    public static final AppStrings BRAND = new AppStrings(BranchConstants.BRAND_KEYWORD, 0);
    public static final AppStrings ONE_TRUST_APP_ID = new AppStrings("ONE_TRUST_APP_ID", 1);

    private static final /* synthetic */ AppStrings[] $values() {
        return new AppStrings[]{BRAND, ONE_TRUST_APP_ID};
    }

    static {
        AppStrings[] appStringsArr$values = $values();
        $VALUES = appStringsArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(appStringsArr$values);
    }

    private AppStrings(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<AppStrings> getEntries() {
        return $ENTRIES;
    }

    public static AppStrings valueOf(String str) {
        return (AppStrings) Enum.valueOf(AppStrings.class, str);
    }

    public static AppStrings[] values() {
        return (AppStrings[]) $VALUES.clone();
    }
}
