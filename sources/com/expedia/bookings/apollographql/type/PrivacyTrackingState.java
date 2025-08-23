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
/* compiled from: PrivacyTrackingState.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "CAN_NOT_TRACK", "CAN_TRACK", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PrivacyTrackingState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PrivacyTrackingState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final PrivacyTrackingState CAN_NOT_TRACK = new PrivacyTrackingState("CAN_NOT_TRACK", 0, "CAN_NOT_TRACK");
    public static final PrivacyTrackingState CAN_TRACK = new PrivacyTrackingState("CAN_TRACK", 1, "CAN_TRACK");
    public static final PrivacyTrackingState UNKNOWN__ = new PrivacyTrackingState("UNKNOWN__", 2, "UNKNOWN__");

    /* compiled from: PrivacyTrackingState.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/PrivacyTrackingState;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<PrivacyTrackingState> getKnownEntries() {
            return C41063f.m123530q(PrivacyTrackingState.CAN_NOT_TRACK, PrivacyTrackingState.CAN_TRACK);
        }

        @NotNull
        public final C46474g0 getType() {
            return PrivacyTrackingState.type;
        }

        @Deprecated
        @NotNull
        public final PrivacyTrackingState[] knownValues() {
            return (PrivacyTrackingState[]) getKnownEntries().toArray(new PrivacyTrackingState[0]);
        }

        @NotNull
        public final PrivacyTrackingState safeValueOf(@NotNull String rawValue) {
            PrivacyTrackingState next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<PrivacyTrackingState> it = PrivacyTrackingState.getEntries().iterator();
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
            PrivacyTrackingState privacyTrackingState = next;
            return privacyTrackingState == null ? PrivacyTrackingState.UNKNOWN__ : privacyTrackingState;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PrivacyTrackingState[] $values() {
        return new PrivacyTrackingState[]{CAN_NOT_TRACK, CAN_TRACK, UNKNOWN__};
    }

    static {
        PrivacyTrackingState[] privacyTrackingStateArr$values = $values();
        $VALUES = privacyTrackingStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(privacyTrackingStateArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("PrivacyTrackingState", C41063f.m123530q("CAN_NOT_TRACK", "CAN_TRACK"));
    }

    private PrivacyTrackingState(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<PrivacyTrackingState> getEntries() {
        return $ENTRIES;
    }

    public static PrivacyTrackingState valueOf(String str) {
        return (PrivacyTrackingState) Enum.valueOf(PrivacyTrackingState.class, str);
    }

    public static PrivacyTrackingState[] values() {
        return (PrivacyTrackingState[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
