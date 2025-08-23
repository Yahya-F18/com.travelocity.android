package com.expedia.bookings.androidcommon.permissions;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: LocationPermission.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007j\u0002\b\u0004j\u0002\b\u0005¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/permissions/LocationPermission;", "", "<init>", "(Ljava/lang/String;I)V", "FOREGROUND", "REVOKED", "toAnalytics", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LocationPermission {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ LocationPermission[] $VALUES;
    public static final LocationPermission FOREGROUND = new LocationPermission("FOREGROUND", 0);
    public static final LocationPermission REVOKED = new LocationPermission("REVOKED", 1);

    /* compiled from: LocationPermission.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LocationPermission.values().length];
            try {
                iArr[LocationPermission.FOREGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LocationPermission.REVOKED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final /* synthetic */ LocationPermission[] $values() {
        return new LocationPermission[]{FOREGROUND, REVOKED};
    }

    static {
        LocationPermission[] locationPermissionArr$values = $values();
        $VALUES = locationPermissionArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(locationPermissionArr$values);
    }

    private LocationPermission(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<LocationPermission> getEntries() {
        return $ENTRIES;
    }

    public static LocationPermission valueOf(String str) {
        return (LocationPermission) Enum.valueOf(LocationPermission.class, str);
    }

    public static LocationPermission[] values() {
        return (LocationPermission[]) $VALUES.clone();
    }

    @NotNull
    public final String toAnalytics() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
        if (i14 == 1) {
            return "Location:ForegroundOnly";
        }
        if (i14 == 2) {
            return "Location:Revoked";
        }
        throw new NoWhenBranchMatchedException();
    }
}
