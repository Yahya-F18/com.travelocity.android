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
/* compiled from: HistoryType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/HistoryType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ACTIVITY_DETAIL", "ACTIVITY_SEARCH", "CAR_DETAIL", "CAR_SEARCH", "CRUISE_SEARCH", "FLIGHT_DETAIL", "FLIGHT_SEARCH", "PACKAGE_SEARCH", "PROPERTY_DETAIL", "PROPERTY_SEARCH", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HistoryType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ HistoryType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final HistoryType ACTIVITY_DETAIL = new HistoryType("ACTIVITY_DETAIL", 0, "ACTIVITY_DETAIL");
    public static final HistoryType ACTIVITY_SEARCH = new HistoryType("ACTIVITY_SEARCH", 1, "ACTIVITY_SEARCH");
    public static final HistoryType CAR_DETAIL = new HistoryType("CAR_DETAIL", 2, "CAR_DETAIL");
    public static final HistoryType CAR_SEARCH = new HistoryType("CAR_SEARCH", 3, "CAR_SEARCH");
    public static final HistoryType CRUISE_SEARCH = new HistoryType("CRUISE_SEARCH", 4, "CRUISE_SEARCH");
    public static final HistoryType FLIGHT_DETAIL = new HistoryType("FLIGHT_DETAIL", 5, "FLIGHT_DETAIL");
    public static final HistoryType FLIGHT_SEARCH = new HistoryType("FLIGHT_SEARCH", 6, "FLIGHT_SEARCH");
    public static final HistoryType PACKAGE_SEARCH = new HistoryType("PACKAGE_SEARCH", 7, "PACKAGE_SEARCH");
    public static final HistoryType PROPERTY_DETAIL = new HistoryType("PROPERTY_DETAIL", 8, "PROPERTY_DETAIL");
    public static final HistoryType PROPERTY_SEARCH = new HistoryType("PROPERTY_SEARCH", 9, "PROPERTY_SEARCH");
    public static final HistoryType UNKNOWN__ = new HistoryType("UNKNOWN__", 10, "UNKNOWN__");

    /* compiled from: HistoryType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/HistoryType$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/HistoryType;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/HistoryType;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/HistoryType;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<HistoryType> getKnownEntries() {
            return C41063f.m123530q(HistoryType.ACTIVITY_DETAIL, HistoryType.ACTIVITY_SEARCH, HistoryType.CAR_DETAIL, HistoryType.CAR_SEARCH, HistoryType.CRUISE_SEARCH, HistoryType.FLIGHT_DETAIL, HistoryType.FLIGHT_SEARCH, HistoryType.PACKAGE_SEARCH, HistoryType.PROPERTY_DETAIL, HistoryType.PROPERTY_SEARCH);
        }

        @NotNull
        public final C46474g0 getType() {
            return HistoryType.type;
        }

        @Deprecated
        @NotNull
        public final HistoryType[] knownValues() {
            return (HistoryType[]) getKnownEntries().toArray(new HistoryType[0]);
        }

        @NotNull
        public final HistoryType safeValueOf(@NotNull String rawValue) {
            HistoryType next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<HistoryType> it = HistoryType.getEntries().iterator();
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
            HistoryType historyType = next;
            return historyType == null ? HistoryType.UNKNOWN__ : historyType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ HistoryType[] $values() {
        return new HistoryType[]{ACTIVITY_DETAIL, ACTIVITY_SEARCH, CAR_DETAIL, CAR_SEARCH, CRUISE_SEARCH, FLIGHT_DETAIL, FLIGHT_SEARCH, PACKAGE_SEARCH, PROPERTY_DETAIL, PROPERTY_SEARCH, UNKNOWN__};
    }

    static {
        HistoryType[] historyTypeArr$values = $values();
        $VALUES = historyTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(historyTypeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("HistoryType", C41063f.m123530q("ACTIVITY_DETAIL", "ACTIVITY_SEARCH", "CAR_DETAIL", "CAR_SEARCH", "CRUISE_SEARCH", "FLIGHT_DETAIL", "FLIGHT_SEARCH", "PACKAGE_SEARCH", "PROPERTY_DETAIL", "PROPERTY_SEARCH"));
    }

    private HistoryType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<HistoryType> getEntries() {
        return $ENTRIES;
    }

    public static HistoryType valueOf(String str) {
        return (HistoryType) Enum.valueOf(HistoryType.class, str);
    }

    public static HistoryType[] values() {
        return (HistoryType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
