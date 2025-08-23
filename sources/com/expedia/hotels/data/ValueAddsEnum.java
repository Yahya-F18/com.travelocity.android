package com.expedia.hotels.data;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.tokens.C18515R;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ValueAddsEnum.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/hotels/data/ValueAddsEnum;", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "", "jsonKey", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "getIconId", "()I", "getJsonKey", "()Ljava/lang/String;", "INTERNET", "BREAKFAST", "PARKING", "FREE_AIRPORT_SHUTTLE", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ValueAddsEnum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ValueAddsEnum[] $VALUES;
    private final int iconId;

    @NotNull
    private final String jsonKey;
    public static final ValueAddsEnum INTERNET = new ValueAddsEnum("INTERNET", 0, C18515R.drawable.icon__wifi, "internet");
    public static final ValueAddsEnum BREAKFAST = new ValueAddsEnum("BREAKFAST", 1, C18515R.drawable.icon__free_breakfast, "breakfast");
    public static final ValueAddsEnum PARKING = new ValueAddsEnum("PARKING", 2, C18515R.drawable.icon__local_parking, PlaceTypes.PARKING);
    public static final ValueAddsEnum FREE_AIRPORT_SHUTTLE = new ValueAddsEnum("FREE_AIRPORT_SHUTTLE", 3, C18515R.drawable.icon__airport_shuttle, "airportShuttle");

    private static final /* synthetic */ ValueAddsEnum[] $values() {
        return new ValueAddsEnum[]{INTERNET, BREAKFAST, PARKING, FREE_AIRPORT_SHUTTLE};
    }

    static {
        ValueAddsEnum[] valueAddsEnumArr$values = $values();
        $VALUES = valueAddsEnumArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(valueAddsEnumArr$values);
    }

    private ValueAddsEnum(String str, int i14, int i15, String str2) {
        this.iconId = i15;
        this.jsonKey = str2;
    }

    @NotNull
    public static EnumEntries<ValueAddsEnum> getEntries() {
        return $ENTRIES;
    }

    public static ValueAddsEnum valueOf(String str) {
        return (ValueAddsEnum) Enum.valueOf(ValueAddsEnum.class, str);
    }

    public static ValueAddsEnum[] values() {
        return (ValueAddsEnum[]) $VALUES.clone();
    }

    public final int getIconId() {
        return this.iconId;
    }

    @NotNull
    public final String getJsonKey() {
        return this.jsonKey;
    }
}
