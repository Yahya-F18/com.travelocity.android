package com.expedia.bookingservicing.genericBooking.headsUp.tracking.ntti;

import com.expedia.bookings.androidcommon.performance.ComponentId;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: HUDComponentId.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0003\u001a\u00020\u0004H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookingservicing/genericBooking/headsUp/tracking/ntti/HUDComponentId;", "Lcom/expedia/bookings/androidcommon/performance/ComponentId;", "", "id", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "GENERIC_HEADSUP", "BookingServicing_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HUDComponentId implements ComponentId {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HUDComponentId[] $VALUES;
    public static final HUDComponentId GENERIC_HEADSUP = new HUDComponentId("GENERIC_HEADSUP", 0, "generic_headsup");

    @NotNull
    private final String id;

    private static final /* synthetic */ HUDComponentId[] $values() {
        return new HUDComponentId[]{GENERIC_HEADSUP};
    }

    static {
        HUDComponentId[] hUDComponentIdArr$values = $values();
        $VALUES = hUDComponentIdArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(hUDComponentIdArr$values);
    }

    private HUDComponentId(String str, int i14, String str2) {
        this.id = str2;
    }

    @NotNull
    public static EnumEntries<HUDComponentId> getEntries() {
        return $ENTRIES;
    }

    public static HUDComponentId valueOf(String str) {
        return (HUDComponentId) Enum.valueOf(HUDComponentId.class, str);
    }

    public static HUDComponentId[] values() {
        return (HUDComponentId[]) $VALUES.clone();
    }

    @Override // com.expedia.bookings.androidcommon.performance.ComponentId
    @NotNull
    /* renamed from: id, reason: from getter */
    public String getId() {
        return this.id;
    }
}
