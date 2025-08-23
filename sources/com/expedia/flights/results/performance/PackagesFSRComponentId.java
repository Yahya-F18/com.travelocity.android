package com.expedia.flights.results.performance;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PackagesFSRComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m122960d2 = {"Lcom/expedia/flights/results/performance/PackagesFSRComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "PACKAGES_FLIGHTS_LISTING", "PACKAGES_STEP_INDICATOR", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PackagesFSRComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PackagesFSRComponentId[] $VALUES;
    public static final PackagesFSRComponentId PACKAGES_FLIGHTS_LISTING = new PackagesFSRComponentId("PACKAGES_FLIGHTS_LISTING", 0, "flights_listing");
    public static final PackagesFSRComponentId PACKAGES_STEP_INDICATOR = new PackagesFSRComponentId("PACKAGES_STEP_INDICATOR", 1, "packages_step_indicator");

    @NotNull
    private final String id;

    private static final /* synthetic */ PackagesFSRComponentId[] $values() {
        return new PackagesFSRComponentId[]{PACKAGES_FLIGHTS_LISTING, PACKAGES_STEP_INDICATOR};
    }

    static {
        PackagesFSRComponentId[] packagesFSRComponentIdArr$values = $values();
        $VALUES = packagesFSRComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(packagesFSRComponentIdArr$values);
    }

    private PackagesFSRComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<PackagesFSRComponentId> getEntries() {
        return $ENTRIES;
    }

    public static PackagesFSRComponentId valueOf(String str) {
        return (PackagesFSRComponentId) Enum.valueOf(PackagesFSRComponentId.class, str);
    }

    public static PackagesFSRComponentId[] values() {
        return (PackagesFSRComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
