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
/* compiled from: CreditCardCheckoutSignalType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSignalType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "OFFER_CHANGED", "PRICE_ADJUSTED", "PRICE_CHANGED", "USER_TIER_UPGRADED", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CreditCardCheckoutSignalType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CreditCardCheckoutSignalType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final CreditCardCheckoutSignalType OFFER_CHANGED = new CreditCardCheckoutSignalType("OFFER_CHANGED", 0, "OFFER_CHANGED");
    public static final CreditCardCheckoutSignalType PRICE_ADJUSTED = new CreditCardCheckoutSignalType("PRICE_ADJUSTED", 1, "PRICE_ADJUSTED");
    public static final CreditCardCheckoutSignalType PRICE_CHANGED = new CreditCardCheckoutSignalType("PRICE_CHANGED", 2, "PRICE_CHANGED");
    public static final CreditCardCheckoutSignalType USER_TIER_UPGRADED = new CreditCardCheckoutSignalType("USER_TIER_UPGRADED", 3, "USER_TIER_UPGRADED");
    public static final CreditCardCheckoutSignalType UNKNOWN__ = new CreditCardCheckoutSignalType("UNKNOWN__", 4, "UNKNOWN__");

    /* compiled from: CreditCardCheckoutSignalType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSignalType$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSignalType;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSignalType;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/CreditCardCheckoutSignalType;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<CreditCardCheckoutSignalType> getKnownEntries() {
            return C41063f.m123530q(CreditCardCheckoutSignalType.OFFER_CHANGED, CreditCardCheckoutSignalType.PRICE_ADJUSTED, CreditCardCheckoutSignalType.PRICE_CHANGED, CreditCardCheckoutSignalType.USER_TIER_UPGRADED);
        }

        @NotNull
        public final C46474g0 getType() {
            return CreditCardCheckoutSignalType.type;
        }

        @Deprecated
        @NotNull
        public final CreditCardCheckoutSignalType[] knownValues() {
            return (CreditCardCheckoutSignalType[]) getKnownEntries().toArray(new CreditCardCheckoutSignalType[0]);
        }

        @NotNull
        public final CreditCardCheckoutSignalType safeValueOf(@NotNull String rawValue) {
            CreditCardCheckoutSignalType next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<CreditCardCheckoutSignalType> it = CreditCardCheckoutSignalType.getEntries().iterator();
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
            CreditCardCheckoutSignalType creditCardCheckoutSignalType = next;
            return creditCardCheckoutSignalType == null ? CreditCardCheckoutSignalType.UNKNOWN__ : creditCardCheckoutSignalType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ CreditCardCheckoutSignalType[] $values() {
        return new CreditCardCheckoutSignalType[]{OFFER_CHANGED, PRICE_ADJUSTED, PRICE_CHANGED, USER_TIER_UPGRADED, UNKNOWN__};
    }

    static {
        CreditCardCheckoutSignalType[] creditCardCheckoutSignalTypeArr$values = $values();
        $VALUES = creditCardCheckoutSignalTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(creditCardCheckoutSignalTypeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("CreditCardCheckoutSignalType", C41063f.m123530q("OFFER_CHANGED", "PRICE_ADJUSTED", "PRICE_CHANGED", "USER_TIER_UPGRADED"));
    }

    private CreditCardCheckoutSignalType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<CreditCardCheckoutSignalType> getEntries() {
        return $ENTRIES;
    }

    public static CreditCardCheckoutSignalType valueOf(String str) {
        return (CreditCardCheckoutSignalType) Enum.valueOf(CreditCardCheckoutSignalType.class, str);
    }

    public static CreditCardCheckoutSignalType[] values() {
        return (CreditCardCheckoutSignalType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
