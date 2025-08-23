package com.p063eg.shareduicomponents.common.typeahead;

import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TypeaheadIcons.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\b\u0080\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/TypeaheadIcons;", "", "id", "", "<init>", "(Ljava/lang/String;II)V", "getId", "()I", "HOTEL", "CITY", "MULTICITY", "NEIGHBORHOOD", "MULTIREGION", "POI", "AIRPORT", "TRAINSTATION", "METROCODE", "CRUISE", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final class TypeaheadIcons {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ TypeaheadIcons[] $VALUES;
    private final int id;
    public static final TypeaheadIcons HOTEL = new TypeaheadIcons("HOTEL", 0, C18515R.drawable.icon__lob_hotels);
    public static final TypeaheadIcons CITY = new TypeaheadIcons("CITY", 1, C18515R.drawable.icon__place);
    public static final TypeaheadIcons MULTICITY = new TypeaheadIcons("MULTICITY", 2, C18515R.drawable.icon__place);
    public static final TypeaheadIcons NEIGHBORHOOD = new TypeaheadIcons("NEIGHBORHOOD", 3, C18515R.drawable.icon__place);
    public static final TypeaheadIcons MULTIREGION = new TypeaheadIcons("MULTIREGION", 4, C18515R.drawable.icon__place);
    public static final TypeaheadIcons POI = new TypeaheadIcons("POI", 5, C18515R.drawable.icon__place);
    public static final TypeaheadIcons AIRPORT = new TypeaheadIcons("AIRPORT", 6, C18515R.drawable.icon__lob_flights);
    public static final TypeaheadIcons TRAINSTATION = new TypeaheadIcons("TRAINSTATION", 7, C18515R.drawable.icon__train);
    public static final TypeaheadIcons METROCODE = new TypeaheadIcons("METROCODE", 8, C18515R.drawable.icon__train);
    public static final TypeaheadIcons CRUISE = new TypeaheadIcons("CRUISE", 9, C18515R.drawable.icon__lob_cruise);

    private static final /* synthetic */ TypeaheadIcons[] $values() {
        return new TypeaheadIcons[]{HOTEL, CITY, MULTICITY, NEIGHBORHOOD, MULTIREGION, POI, AIRPORT, TRAINSTATION, METROCODE, CRUISE};
    }

    static {
        TypeaheadIcons[] typeaheadIconsArr$values = $values();
        $VALUES = typeaheadIconsArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(typeaheadIconsArr$values);
    }

    private TypeaheadIcons(String str, int i14, int i15) {
        this.id = i15;
    }

    @NotNull
    public static EnumEntries<TypeaheadIcons> getEntries() {
        return $ENTRIES;
    }

    public static TypeaheadIcons valueOf(String str) {
        return (TypeaheadIcons) Enum.valueOf(TypeaheadIcons.class, str);
    }

    public static TypeaheadIcons[] values() {
        return (TypeaheadIcons[]) $VALUES.clone();
    }

    public final int getId() {
        return this.id;
    }
}
