package com.expedia.hotels.searchresults.performance;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackagesSRPComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/performance/PackagesSRPComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PACKAGES_RESULTS_LIST", "PACKAGES_FILTERS_PILL", "PACKAGES_STEP_INDICATOR", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackagesSRPComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackagesSRPComponentId[] $VALUES;

    @NotNull
    private final String id;
    public static final PackagesSRPComponentId PACKAGES_RESULTS_LIST = new PackagesSRPComponentId("PACKAGES_RESULTS_LIST", 0, "property_results_list");
    public static final PackagesSRPComponentId PACKAGES_FILTERS_PILL = new PackagesSRPComponentId("PACKAGES_FILTERS_PILL", 1, "property_filters_pill");
    public static final PackagesSRPComponentId PACKAGES_STEP_INDICATOR = new PackagesSRPComponentId("PACKAGES_STEP_INDICATOR", 2, "packages_step_indicator");

    private static final /* synthetic */ PackagesSRPComponentId[] $values() {
        return new PackagesSRPComponentId[]{PACKAGES_RESULTS_LIST, PACKAGES_FILTERS_PILL, PACKAGES_STEP_INDICATOR};
    }

    static {
        PackagesSRPComponentId[] packagesSRPComponentIdArr$values = $values();
        $VALUES = packagesSRPComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packagesSRPComponentIdArr$values);
    }

    private PackagesSRPComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<PackagesSRPComponentId> getEntries() {
        return $ENTRIES;
    }

    public static PackagesSRPComponentId valueOf(String str) {
        return (PackagesSRPComponentId) Enum.valueOf(PackagesSRPComponentId.class, str);
    }

    public static PackagesSRPComponentId[] values() {
        return (PackagesSRPComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
