package com.expedia.bookings.androidcommon.communicationCenter;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PushNotificationPermissionState.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState;", "", "<init>", "(Ljava/lang/String;I)V", "NEVER_REQUESTED", "SHOULD_REQUEST", "SHOULD_NOT_REQUEST", "UNKNOWN", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PushNotificationPermissionState {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PushNotificationPermissionState[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final PushNotificationPermissionState NEVER_REQUESTED = new PushNotificationPermissionState("NEVER_REQUESTED", 0);
    public static final PushNotificationPermissionState SHOULD_REQUEST = new PushNotificationPermissionState("SHOULD_REQUEST", 1);
    public static final PushNotificationPermissionState SHOULD_NOT_REQUEST = new PushNotificationPermissionState("SHOULD_NOT_REQUEST", 2);
    public static final PushNotificationPermissionState UNKNOWN = new PushNotificationPermissionState("UNKNOWN", 3);

    /* compiled from: PushNotificationPermissionState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState$Companion;", "", "<init>", "()V", "getStateFrom", "Lcom/expedia/bookings/androidcommon/communicationCenter/PushNotificationPermissionState;", "value", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PushNotificationPermissionState getStateFrom(@NotNull String value) {
            PushNotificationPermissionState pushNotificationPermissionState;
            Intrinsics.checkNotNullParameter(value, "value");
            PushNotificationPermissionState[] pushNotificationPermissionStateArrValues = PushNotificationPermissionState.values();
            int length = pushNotificationPermissionStateArrValues.length;
            int i14 = 0;
            while (true) {
                if (i14 >= length) {
                    pushNotificationPermissionState = null;
                    break;
                }
                pushNotificationPermissionState = pushNotificationPermissionStateArrValues[i14];
                if (Intrinsics.m123810e(pushNotificationPermissionState.name(), value)) {
                    break;
                }
                i14++;
            }
            return pushNotificationPermissionState == null ? PushNotificationPermissionState.UNKNOWN : pushNotificationPermissionState;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PushNotificationPermissionState[] $values() {
        return new PushNotificationPermissionState[]{NEVER_REQUESTED, SHOULD_REQUEST, SHOULD_NOT_REQUEST, UNKNOWN};
    }

    static {
        PushNotificationPermissionState[] pushNotificationPermissionStateArr$values = $values();
        $VALUES = pushNotificationPermissionStateArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pushNotificationPermissionStateArr$values);
        INSTANCE = new Companion(null);
    }

    private PushNotificationPermissionState(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PushNotificationPermissionState> getEntries() {
        return $ENTRIES;
    }

    public static PushNotificationPermissionState valueOf(String str) {
        return (PushNotificationPermissionState) Enum.valueOf(PushNotificationPermissionState.class, str);
    }

    public static PushNotificationPermissionState[] values() {
        return (PushNotificationPermissionState[]) $VALUES.clone();
    }
}
