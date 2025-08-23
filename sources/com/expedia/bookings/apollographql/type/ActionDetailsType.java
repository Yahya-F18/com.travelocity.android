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
/* compiled from: ActionDetailsType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u0000 \u00112\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/ActionDetailsType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "AUTHWINDOW", "CLOSE", "COPY", "DATEPICKER", "EXTERNAL_LINK", "FREE_LX", "OPEN", "TERMS_AND_CONDITIONS", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ActionDetailsType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ ActionDetailsType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final ActionDetailsType AUTHWINDOW = new ActionDetailsType("AUTHWINDOW", 0, "AUTHWINDOW");
    public static final ActionDetailsType CLOSE = new ActionDetailsType("CLOSE", 1, "CLOSE");
    public static final ActionDetailsType COPY = new ActionDetailsType("COPY", 2, "COPY");
    public static final ActionDetailsType DATEPICKER = new ActionDetailsType("DATEPICKER", 3, "DATEPICKER");
    public static final ActionDetailsType EXTERNAL_LINK = new ActionDetailsType("EXTERNAL_LINK", 4, "EXTERNAL_LINK");
    public static final ActionDetailsType FREE_LX = new ActionDetailsType("FREE_LX", 5, "FREE_LX");
    public static final ActionDetailsType OPEN = new ActionDetailsType("OPEN", 6, "OPEN");
    public static final ActionDetailsType TERMS_AND_CONDITIONS = new ActionDetailsType("TERMS_AND_CONDITIONS", 7, "TERMS_AND_CONDITIONS");
    public static final ActionDetailsType UNKNOWN__ = new ActionDetailsType("UNKNOWN__", 8, "UNKNOWN__");

    /* compiled from: ActionDetailsType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/ActionDetailsType$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/ActionDetailsType;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/ActionDetailsType;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/ActionDetailsType;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<ActionDetailsType> getKnownEntries() {
            return C41063f.m123530q(ActionDetailsType.AUTHWINDOW, ActionDetailsType.CLOSE, ActionDetailsType.COPY, ActionDetailsType.DATEPICKER, ActionDetailsType.EXTERNAL_LINK, ActionDetailsType.FREE_LX, ActionDetailsType.OPEN, ActionDetailsType.TERMS_AND_CONDITIONS);
        }

        @NotNull
        public final C46474g0 getType() {
            return ActionDetailsType.type;
        }

        @Deprecated
        @NotNull
        public final ActionDetailsType[] knownValues() {
            return (ActionDetailsType[]) getKnownEntries().toArray(new ActionDetailsType[0]);
        }

        @NotNull
        public final ActionDetailsType safeValueOf(@NotNull String rawValue) {
            ActionDetailsType next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<ActionDetailsType> it = ActionDetailsType.getEntries().iterator();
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
            ActionDetailsType actionDetailsType = next;
            return actionDetailsType == null ? ActionDetailsType.UNKNOWN__ : actionDetailsType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ ActionDetailsType[] $values() {
        return new ActionDetailsType[]{AUTHWINDOW, CLOSE, COPY, DATEPICKER, EXTERNAL_LINK, FREE_LX, OPEN, TERMS_AND_CONDITIONS, UNKNOWN__};
    }

    static {
        ActionDetailsType[] actionDetailsTypeArr$values = $values();
        $VALUES = actionDetailsTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(actionDetailsTypeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("ActionDetailsType", C41063f.m123530q("AUTHWINDOW", "CLOSE", "COPY", "DATEPICKER", "EXTERNAL_LINK", "FREE_LX", "OPEN", "TERMS_AND_CONDITIONS"));
    }

    private ActionDetailsType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<ActionDetailsType> getEntries() {
        return $ENTRIES;
    }

    public static ActionDetailsType valueOf(String str) {
        return (ActionDetailsType) Enum.valueOf(ActionDetailsType.class, str);
    }

    public static ActionDetailsType[] values() {
        return (ActionDetailsType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
