package com.expedia.bookings.data.flights;

import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: RichContentFlightTravelerCategory.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/data/flights/TravelerCode;", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getCode", "()Ljava/lang/String;", "ADULT", "CHILD", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TravelerCode {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TravelerCode[] $VALUES;
    public static final TravelerCode ADULT = new TravelerCode("ADULT", 0, "adult");
    public static final TravelerCode CHILD = new TravelerCode("CHILD", 1, "child");

    @NotNull
    private final String code;

    private static final /* synthetic */ TravelerCode[] $values() {
        return new TravelerCode[]{ADULT, CHILD};
    }

    static {
        TravelerCode[] travelerCodeArr$values = $values();
        $VALUES = travelerCodeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(travelerCodeArr$values);
    }

    private TravelerCode(String str, int i14, String str2) {
        this.code = str2;
    }

    @NotNull
    public static EnumEntries<TravelerCode> getEntries() {
        return $ENTRIES;
    }

    public static TravelerCode valueOf(String str) {
        return (TravelerCode) Enum.valueOf(TravelerCode.class, str);
    }

    public static TravelerCode[] values() {
        return (TravelerCode[]) $VALUES.clone();
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
