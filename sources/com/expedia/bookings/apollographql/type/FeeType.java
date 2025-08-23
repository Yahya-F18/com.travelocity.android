package com.expedia.bookings.apollographql.type;

import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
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
/* compiled from: FeeType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0086\u0081\u0002\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0014B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/FeeType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "CARD_ON_FILE_DAMAGE_LIABILITY", OneKeyLoyaltyFragment.DEFAULT, "DEFAULT_SUPPLIER_COLLECTED", "GROUPED_MANDATORY_FEES", "L26_TAX_BREAKOUT", "NORMAL", "OTHER", "PER_PERSON_PER_NIGHT", "PROPERTY", "REFUNDABLE_DAMAGE_DEPOSIT", "RESORT", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FeeType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FeeType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final FeeType CARD_ON_FILE_DAMAGE_LIABILITY = new FeeType("CARD_ON_FILE_DAMAGE_LIABILITY", 0, "CARD_ON_FILE_DAMAGE_LIABILITY");
    public static final FeeType DEFAULT = new FeeType(OneKeyLoyaltyFragment.DEFAULT, 1, OneKeyLoyaltyFragment.DEFAULT);
    public static final FeeType DEFAULT_SUPPLIER_COLLECTED = new FeeType("DEFAULT_SUPPLIER_COLLECTED", 2, "DEFAULT_SUPPLIER_COLLECTED");
    public static final FeeType GROUPED_MANDATORY_FEES = new FeeType("GROUPED_MANDATORY_FEES", 3, "GROUPED_MANDATORY_FEES");
    public static final FeeType L26_TAX_BREAKOUT = new FeeType("L26_TAX_BREAKOUT", 4, "L26_TAX_BREAKOUT");
    public static final FeeType NORMAL = new FeeType("NORMAL", 5, "NORMAL");
    public static final FeeType OTHER = new FeeType("OTHER", 6, "OTHER");
    public static final FeeType PER_PERSON_PER_NIGHT = new FeeType("PER_PERSON_PER_NIGHT", 7, "PER_PERSON_PER_NIGHT");
    public static final FeeType PROPERTY = new FeeType("PROPERTY", 8, "PROPERTY");
    public static final FeeType REFUNDABLE_DAMAGE_DEPOSIT = new FeeType("REFUNDABLE_DAMAGE_DEPOSIT", 9, "REFUNDABLE_DAMAGE_DEPOSIT");
    public static final FeeType RESORT = new FeeType("RESORT", 10, "RESORT");
    public static final FeeType UNKNOWN__ = new FeeType("UNKNOWN__", 11, "UNKNOWN__");

    /* compiled from: FeeType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/FeeType$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/FeeType;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/FeeType;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/FeeType;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<FeeType> getKnownEntries() {
            return C41063f.m123530q(FeeType.CARD_ON_FILE_DAMAGE_LIABILITY, FeeType.DEFAULT, FeeType.DEFAULT_SUPPLIER_COLLECTED, FeeType.GROUPED_MANDATORY_FEES, FeeType.L26_TAX_BREAKOUT, FeeType.NORMAL, FeeType.OTHER, FeeType.PER_PERSON_PER_NIGHT, FeeType.PROPERTY, FeeType.REFUNDABLE_DAMAGE_DEPOSIT, FeeType.RESORT);
        }

        @NotNull
        public final C46474g0 getType() {
            return FeeType.type;
        }

        @Deprecated
        @NotNull
        public final FeeType[] knownValues() {
            return (FeeType[]) getKnownEntries().toArray(new FeeType[0]);
        }

        @NotNull
        public final FeeType safeValueOf(@NotNull String rawValue) {
            FeeType next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<FeeType> it = FeeType.getEntries().iterator();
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
            FeeType feeType = next;
            return feeType == null ? FeeType.UNKNOWN__ : feeType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ FeeType[] $values() {
        return new FeeType[]{CARD_ON_FILE_DAMAGE_LIABILITY, DEFAULT, DEFAULT_SUPPLIER_COLLECTED, GROUPED_MANDATORY_FEES, L26_TAX_BREAKOUT, NORMAL, OTHER, PER_PERSON_PER_NIGHT, PROPERTY, REFUNDABLE_DAMAGE_DEPOSIT, RESORT, UNKNOWN__};
    }

    static {
        FeeType[] feeTypeArr$values = $values();
        $VALUES = feeTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(feeTypeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("FeeType", C41063f.m123530q("CARD_ON_FILE_DAMAGE_LIABILITY", OneKeyLoyaltyFragment.DEFAULT, "DEFAULT_SUPPLIER_COLLECTED", "GROUPED_MANDATORY_FEES", "L26_TAX_BREAKOUT", "NORMAL", "OTHER", "PER_PERSON_PER_NIGHT", "PROPERTY", "REFUNDABLE_DAMAGE_DEPOSIT", "RESORT"));
    }

    private FeeType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<FeeType> getEntries() {
        return $ENTRIES;
    }

    public static FeeType valueOf(String str) {
        return (FeeType) Enum.valueOf(FeeType.class, str);
    }

    public static FeeType[] values() {
        return (FeeType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
