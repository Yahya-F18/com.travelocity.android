package com.expedia.bookings.androidcommon.communicationCenter;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PushPromptTriggerLocation.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u0000 \b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;", "", "<init>", "(Ljava/lang/String;I)V", "COMMUNICATION_CENTER_EMPTY_STATE", "MESSAGES_TAB_EMPTY_STATE", "COMMUNICATION_CENTER_POPULATED_STATE_BANNER", "UNKNOWN", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PushPromptTriggerLocation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PushPromptTriggerLocation[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final PushPromptTriggerLocation COMMUNICATION_CENTER_EMPTY_STATE = new PushPromptTriggerLocation("COMMUNICATION_CENTER_EMPTY_STATE", 0);
    public static final PushPromptTriggerLocation MESSAGES_TAB_EMPTY_STATE = new PushPromptTriggerLocation("MESSAGES_TAB_EMPTY_STATE", 1);
    public static final PushPromptTriggerLocation COMMUNICATION_CENTER_POPULATED_STATE_BANNER = new PushPromptTriggerLocation("COMMUNICATION_CENTER_POPULATED_STATE_BANNER", 2);
    public static final PushPromptTriggerLocation UNKNOWN = new PushPromptTriggerLocation("UNKNOWN", 3);

    /* compiled from: PushPromptTriggerLocation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation$Companion;", "", "<init>", "()V", "getTriggerFrom", "Lcom/expedia/bookings/androidcommon/communicationCenter/PushPromptTriggerLocation;", "value", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final PushPromptTriggerLocation getTriggerFrom(@NotNull String value) {
            PushPromptTriggerLocation next;
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator<PushPromptTriggerLocation> it = PushPromptTriggerLocation.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(next.name(), value)) {
                    break;
                }
            }
            PushPromptTriggerLocation pushPromptTriggerLocation = next;
            return pushPromptTriggerLocation == null ? PushPromptTriggerLocation.UNKNOWN : pushPromptTriggerLocation;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ PushPromptTriggerLocation[] $values() {
        return new PushPromptTriggerLocation[]{COMMUNICATION_CENTER_EMPTY_STATE, MESSAGES_TAB_EMPTY_STATE, COMMUNICATION_CENTER_POPULATED_STATE_BANNER, UNKNOWN};
    }

    static {
        PushPromptTriggerLocation[] pushPromptTriggerLocationArr$values = $values();
        $VALUES = pushPromptTriggerLocationArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(pushPromptTriggerLocationArr$values);
        INSTANCE = new Companion(null);
    }

    private PushPromptTriggerLocation(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<PushPromptTriggerLocation> getEntries() {
        return $ENTRIES;
    }

    public static PushPromptTriggerLocation valueOf(String str) {
        return (PushPromptTriggerLocation) Enum.valueOf(PushPromptTriggerLocation.class, str);
    }

    public static PushPromptTriggerLocation[] values() {
        return (PushPromptTriggerLocation[]) $VALUES.clone();
    }
}
