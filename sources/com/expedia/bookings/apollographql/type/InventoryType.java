package com.expedia.bookings.apollographql.type;

import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46474g0;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: InventoryType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b=\b\u0086\u0081\u0002\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001?B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/InventoryType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "AICTRAVELGROUP", "AMOMA", "ANA", "BESTBUYHOTEL", "BONOTEL", "CNTRAVEL", "CTRIP", "DESPEGAR", "DIDATRAVEL", "DIRECT_AGENCY", "EUROPLAYAS", "EXCITEHOLIDAYS", "EZZEGO_1", "GETAROOM", "HOME_AWAY", "HOTELDOBESTDAYTRAVEL", "HOTEL_BEDS", "HRS", "JAC_TRAVEL", "JAL", "JALAN", "JTB", "JUMBOTOURS", "MAGICROOMS", "MERCHANT", "MGBEDBANK", "MIKI", "MTS", "NTA", "NUITEE", "OPAQUE", "OSTROVOK", "PEGASUS", "RAKUTEN", "RESTEL", "ROOMER", "SMYROOMS", "SUNHOTELS", "THOMASCOOK_EUR", "THOMASCOOK_UK", "TOURICO", "TRAVELLANDA", "TRAVELREPUBLIC", "TRIPCOM", "VENERE", "VRBO", "VRBO_MUVR", "WELCOME_BEDS", "WOORI", "WORLDHOTELLINK", "WORLDSPAN", "WOTIF", "YOUTRAVEL", "ZUMATA", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class InventoryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ InventoryType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final InventoryType AICTRAVELGROUP = new InventoryType("AICTRAVELGROUP", 0, "AICTRAVELGROUP");
    public static final InventoryType AMOMA = new InventoryType("AMOMA", 1, "AMOMA");
    public static final InventoryType ANA = new InventoryType("ANA", 2, "ANA");
    public static final InventoryType BESTBUYHOTEL = new InventoryType("BESTBUYHOTEL", 3, "BESTBUYHOTEL");
    public static final InventoryType BONOTEL = new InventoryType("BONOTEL", 4, "BONOTEL");
    public static final InventoryType CNTRAVEL = new InventoryType("CNTRAVEL", 5, "CNTRAVEL");

    @Deprecated
    public static final InventoryType CTRIP = new InventoryType("CTRIP", 6, "CTRIP");
    public static final InventoryType DESPEGAR = new InventoryType("DESPEGAR", 7, "DESPEGAR");
    public static final InventoryType DIDATRAVEL = new InventoryType("DIDATRAVEL", 8, "DIDATRAVEL");
    public static final InventoryType DIRECT_AGENCY = new InventoryType("DIRECT_AGENCY", 9, "DIRECT_AGENCY");
    public static final InventoryType EUROPLAYAS = new InventoryType("EUROPLAYAS", 10, "EUROPLAYAS");
    public static final InventoryType EXCITEHOLIDAYS = new InventoryType("EXCITEHOLIDAYS", 11, "EXCITEHOLIDAYS");
    public static final InventoryType EZZEGO_1 = new InventoryType("EZZEGO_1", 12, "EZZEGO_1");
    public static final InventoryType GETAROOM = new InventoryType("GETAROOM", 13, "GETAROOM");
    public static final InventoryType HOME_AWAY = new InventoryType("HOME_AWAY", 14, "HOME_AWAY");
    public static final InventoryType HOTELDOBESTDAYTRAVEL = new InventoryType("HOTELDOBESTDAYTRAVEL", 15, "HOTELDOBESTDAYTRAVEL");
    public static final InventoryType HOTEL_BEDS = new InventoryType("HOTEL_BEDS", 16, "HOTEL_BEDS");

    @Deprecated
    public static final InventoryType HRS = new InventoryType("HRS", 17, "HRS");
    public static final InventoryType JAC_TRAVEL = new InventoryType("JAC_TRAVEL", 18, "JAC_TRAVEL");
    public static final InventoryType JAL = new InventoryType("JAL", 19, "JAL");
    public static final InventoryType JALAN = new InventoryType("JALAN", 20, "JALAN");
    public static final InventoryType JTB = new InventoryType("JTB", 21, "JTB");
    public static final InventoryType JUMBOTOURS = new InventoryType("JUMBOTOURS", 22, "JUMBOTOURS");
    public static final InventoryType MAGICROOMS = new InventoryType("MAGICROOMS", 23, "MAGICROOMS");
    public static final InventoryType MERCHANT = new InventoryType("MERCHANT", 24, "MERCHANT");
    public static final InventoryType MGBEDBANK = new InventoryType("MGBEDBANK", 25, "MGBEDBANK");
    public static final InventoryType MIKI = new InventoryType("MIKI", 26, "MIKI");
    public static final InventoryType MTS = new InventoryType("MTS", 27, "MTS");
    public static final InventoryType NTA = new InventoryType("NTA", 28, "NTA");
    public static final InventoryType NUITEE = new InventoryType("NUITEE", 29, "NUITEE");
    public static final InventoryType OPAQUE = new InventoryType("OPAQUE", 30, "OPAQUE");
    public static final InventoryType OSTROVOK = new InventoryType("OSTROVOK", 31, "OSTROVOK");
    public static final InventoryType PEGASUS = new InventoryType("PEGASUS", 32, "PEGASUS");
    public static final InventoryType RAKUTEN = new InventoryType("RAKUTEN", 33, "RAKUTEN");
    public static final InventoryType RESTEL = new InventoryType("RESTEL", 34, "RESTEL");
    public static final InventoryType ROOMER = new InventoryType("ROOMER", 35, "ROOMER");
    public static final InventoryType SMYROOMS = new InventoryType("SMYROOMS", 36, "SMYROOMS");
    public static final InventoryType SUNHOTELS = new InventoryType("SUNHOTELS", 37, "SUNHOTELS");
    public static final InventoryType THOMASCOOK_EUR = new InventoryType("THOMASCOOK_EUR", 38, "THOMASCOOK_EUR");
    public static final InventoryType THOMASCOOK_UK = new InventoryType("THOMASCOOK_UK", 39, "THOMASCOOK_UK");
    public static final InventoryType TOURICO = new InventoryType("TOURICO", 40, "TOURICO");
    public static final InventoryType TRAVELLANDA = new InventoryType("TRAVELLANDA", 41, "TRAVELLANDA");
    public static final InventoryType TRAVELREPUBLIC = new InventoryType("TRAVELREPUBLIC", 42, "TRAVELREPUBLIC");
    public static final InventoryType TRIPCOM = new InventoryType("TRIPCOM", 43, "TRIPCOM");
    public static final InventoryType VENERE = new InventoryType("VENERE", 44, "VENERE");
    public static final InventoryType VRBO = new InventoryType("VRBO", 45, "VRBO");
    public static final InventoryType VRBO_MUVR = new InventoryType("VRBO_MUVR", 46, "VRBO_MUVR");
    public static final InventoryType WELCOME_BEDS = new InventoryType("WELCOME_BEDS", 47, "WELCOME_BEDS");
    public static final InventoryType WOORI = new InventoryType("WOORI", 48, "WOORI");
    public static final InventoryType WORLDHOTELLINK = new InventoryType("WORLDHOTELLINK", 49, "WORLDHOTELLINK");
    public static final InventoryType WORLDSPAN = new InventoryType("WORLDSPAN", 50, "WORLDSPAN");
    public static final InventoryType WOTIF = new InventoryType("WOTIF", 51, "WOTIF");
    public static final InventoryType YOUTRAVEL = new InventoryType("YOUTRAVEL", 52, "YOUTRAVEL");
    public static final InventoryType ZUMATA = new InventoryType("ZUMATA", 53, "ZUMATA");
    public static final InventoryType UNKNOWN__ = new InventoryType("UNKNOWN__", 54, "UNKNOWN__");

    /* compiled from: InventoryType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\f8F¢\u0006\f\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/InventoryType$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/InventoryType;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/InventoryType;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/InventoryType;", "", "getKnownEntries", "()Ljava/util/List;", "getKnownEntries$annotations", "knownEntries", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<InventoryType> getKnownEntries() {
            return C41063f.m123530q(InventoryType.AICTRAVELGROUP, InventoryType.AMOMA, InventoryType.ANA, InventoryType.BESTBUYHOTEL, InventoryType.BONOTEL, InventoryType.CNTRAVEL, InventoryType.CTRIP, InventoryType.DESPEGAR, InventoryType.DIDATRAVEL, InventoryType.DIRECT_AGENCY, InventoryType.EUROPLAYAS, InventoryType.EXCITEHOLIDAYS, InventoryType.EZZEGO_1, InventoryType.GETAROOM, InventoryType.HOME_AWAY, InventoryType.HOTELDOBESTDAYTRAVEL, InventoryType.HOTEL_BEDS, InventoryType.HRS, InventoryType.JAC_TRAVEL, InventoryType.JAL, InventoryType.JALAN, InventoryType.JTB, InventoryType.JUMBOTOURS, InventoryType.MAGICROOMS, InventoryType.MERCHANT, InventoryType.MGBEDBANK, InventoryType.MIKI, InventoryType.MTS, InventoryType.NTA, InventoryType.NUITEE, InventoryType.OPAQUE, InventoryType.OSTROVOK, InventoryType.PEGASUS, InventoryType.RAKUTEN, InventoryType.RESTEL, InventoryType.ROOMER, InventoryType.SMYROOMS, InventoryType.SUNHOTELS, InventoryType.THOMASCOOK_EUR, InventoryType.THOMASCOOK_UK, InventoryType.TOURICO, InventoryType.TRAVELLANDA, InventoryType.TRAVELREPUBLIC, InventoryType.TRIPCOM, InventoryType.VENERE, InventoryType.VRBO, InventoryType.VRBO_MUVR, InventoryType.WELCOME_BEDS, InventoryType.WOORI, InventoryType.WORLDHOTELLINK, InventoryType.WORLDSPAN, InventoryType.WOTIF, InventoryType.YOUTRAVEL, InventoryType.ZUMATA);
        }

        @NotNull
        public final C46474g0 getType() {
            return InventoryType.type;
        }

        @Deprecated
        @NotNull
        public final InventoryType[] knownValues() {
            return (InventoryType[]) getKnownEntries().toArray(new InventoryType[0]);
        }

        @NotNull
        public final InventoryType safeValueOf(@NotNull String rawValue) {
            InventoryType next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<InventoryType> it = InventoryType.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.getRawValue(), rawValue)) {
                    break;
                }
            }
            InventoryType inventoryType = next;
            return inventoryType == null ? InventoryType.UNKNOWN__ : inventoryType;
        }

        private Companion() {
        }

        public static /* synthetic */ void getKnownEntries$annotations() {
        }
    }

    private static final /* synthetic */ InventoryType[] $values() {
        return new InventoryType[]{AICTRAVELGROUP, AMOMA, ANA, BESTBUYHOTEL, BONOTEL, CNTRAVEL, CTRIP, DESPEGAR, DIDATRAVEL, DIRECT_AGENCY, EUROPLAYAS, EXCITEHOLIDAYS, EZZEGO_1, GETAROOM, HOME_AWAY, HOTELDOBESTDAYTRAVEL, HOTEL_BEDS, HRS, JAC_TRAVEL, JAL, JALAN, JTB, JUMBOTOURS, MAGICROOMS, MERCHANT, MGBEDBANK, MIKI, MTS, NTA, NUITEE, OPAQUE, OSTROVOK, PEGASUS, RAKUTEN, RESTEL, ROOMER, SMYROOMS, SUNHOTELS, THOMASCOOK_EUR, THOMASCOOK_UK, TOURICO, TRAVELLANDA, TRAVELREPUBLIC, TRIPCOM, VENERE, VRBO, VRBO_MUVR, WELCOME_BEDS, WOORI, WORLDHOTELLINK, WORLDSPAN, WOTIF, YOUTRAVEL, ZUMATA, UNKNOWN__};
    }

    static {
        InventoryType[] inventoryTypeArr$values = $values();
        $VALUES = inventoryTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(inventoryTypeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("InventoryType", C41063f.m123530q("AICTRAVELGROUP", "AMOMA", "ANA", "BESTBUYHOTEL", "BONOTEL", "CNTRAVEL", "CTRIP", "DESPEGAR", "DIDATRAVEL", "DIRECT_AGENCY", "EUROPLAYAS", "EXCITEHOLIDAYS", "EZZEGO_1", "GETAROOM", "HOME_AWAY", "HOTELDOBESTDAYTRAVEL", "HOTEL_BEDS", "HRS", "JAC_TRAVEL", "JAL", "JALAN", "JTB", "JUMBOTOURS", "MAGICROOMS", "MERCHANT", "MGBEDBANK", "MIKI", "MTS", "NTA", "NUITEE", "OPAQUE", "OSTROVOK", "PEGASUS", "RAKUTEN", "RESTEL", "ROOMER", "SMYROOMS", "SUNHOTELS", "THOMASCOOK_EUR", "THOMASCOOK_UK", "TOURICO", "TRAVELLANDA", "TRAVELREPUBLIC", "TRIPCOM", "VENERE", "VRBO", "VRBO_MUVR", "WELCOME_BEDS", "WOORI", "WORLDHOTELLINK", "WORLDSPAN", "WOTIF", "YOUTRAVEL", "ZUMATA"));
    }

    private InventoryType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<InventoryType> getEntries() {
        return $ENTRIES;
    }

    public static InventoryType valueOf(String str) {
        return (InventoryType) Enum.valueOf(InventoryType.class, str);
    }

    public static InventoryType[] values() {
        return (InventoryType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
