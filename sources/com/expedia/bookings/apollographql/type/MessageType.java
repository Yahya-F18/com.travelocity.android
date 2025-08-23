package com.expedia.bookings.apollographql.type;

import com.expedia.cars.utils.ShoppingSearchCriteria;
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
/* compiled from: MessageType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/MessageType;", "", "rawValue", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getRawValue", "()Ljava/lang/String;", "ADDON", "BRANDED_THEME_ACCENT", "BRANDED_THEME_DARK", "BRANDED_THEME_LIGHT", "COMPRESSION", "COUPON", "DOUBLE_POINTS", ShoppingSearchCriteria.VALUE_FREE_CANCELLATION, "FREE_LX", "HOTRATE", "LEGAL", "LOGIN", "LOYALTY", "NO_CC", "OVERFILTERED", "PARTNER_LINKOFF", "VACATION_RENTALS", "UNKNOWN__", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MessageType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MessageType[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    @NotNull
    private static final C46474g0 type;

    @NotNull
    private final String rawValue;
    public static final MessageType ADDON = new MessageType("ADDON", 0, "ADDON");
    public static final MessageType BRANDED_THEME_ACCENT = new MessageType("BRANDED_THEME_ACCENT", 1, "BRANDED_THEME_ACCENT");
    public static final MessageType BRANDED_THEME_DARK = new MessageType("BRANDED_THEME_DARK", 2, "BRANDED_THEME_DARK");
    public static final MessageType BRANDED_THEME_LIGHT = new MessageType("BRANDED_THEME_LIGHT", 3, "BRANDED_THEME_LIGHT");
    public static final MessageType COMPRESSION = new MessageType("COMPRESSION", 4, "COMPRESSION");
    public static final MessageType COUPON = new MessageType("COUPON", 5, "COUPON");
    public static final MessageType DOUBLE_POINTS = new MessageType("DOUBLE_POINTS", 6, "DOUBLE_POINTS");
    public static final MessageType FREE_CANCELLATION = new MessageType(ShoppingSearchCriteria.VALUE_FREE_CANCELLATION, 7, ShoppingSearchCriteria.VALUE_FREE_CANCELLATION);
    public static final MessageType FREE_LX = new MessageType("FREE_LX", 8, "FREE_LX");
    public static final MessageType HOTRATE = new MessageType("HOTRATE", 9, "HOTRATE");
    public static final MessageType LEGAL = new MessageType("LEGAL", 10, "LEGAL");
    public static final MessageType LOGIN = new MessageType("LOGIN", 11, "LOGIN");
    public static final MessageType LOYALTY = new MessageType("LOYALTY", 12, "LOYALTY");
    public static final MessageType NO_CC = new MessageType("NO_CC", 13, "NO_CC");
    public static final MessageType OVERFILTERED = new MessageType("OVERFILTERED", 14, "OVERFILTERED");
    public static final MessageType PARTNER_LINKOFF = new MessageType("PARTNER_LINKOFF", 15, "PARTNER_LINKOFF");
    public static final MessageType VACATION_RENTALS = new MessageType("VACATION_RENTALS", 16, "VACATION_RENTALS");
    public static final MessageType UNKNOWN__ = new MessageType("UNKNOWN__", 17, "UNKNOWN__");

    /* compiled from: MessageType.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/MessageType$Companion;", "", "<init>", "()V", "", "Lcom/expedia/bookings/apollographql/type/MessageType;", "knownValues", "()[Lcom/expedia/bookings/apollographql/type/MessageType;", "", "rawValue", "safeValueOf", "(Ljava/lang/String;)Lcom/expedia/bookings/apollographql/type/MessageType;", "Lma/g0;", "type", "Lma/g0;", "getType", "()Lma/g0;", "", "getKnownEntries", "()Ljava/util/List;", "knownEntries", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final List<MessageType> getKnownEntries() {
            return C41063f.m123530q(MessageType.ADDON, MessageType.BRANDED_THEME_ACCENT, MessageType.BRANDED_THEME_DARK, MessageType.BRANDED_THEME_LIGHT, MessageType.COMPRESSION, MessageType.COUPON, MessageType.DOUBLE_POINTS, MessageType.FREE_CANCELLATION, MessageType.FREE_LX, MessageType.HOTRATE, MessageType.LEGAL, MessageType.LOGIN, MessageType.LOYALTY, MessageType.NO_CC, MessageType.OVERFILTERED, MessageType.PARTNER_LINKOFF, MessageType.VACATION_RENTALS);
        }

        @NotNull
        public final C46474g0 getType() {
            return MessageType.type;
        }

        @Deprecated
        @NotNull
        public final MessageType[] knownValues() {
            return (MessageType[]) getKnownEntries().toArray(new MessageType[0]);
        }

        @NotNull
        public final MessageType safeValueOf(@NotNull String rawValue) {
            MessageType next;
            Intrinsics.checkNotNullParameter(rawValue, "rawValue");
            Iterator<MessageType> it = MessageType.getEntries().iterator();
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
            MessageType messageType = next;
            return messageType == null ? MessageType.UNKNOWN__ : messageType;
        }

        private Companion() {
        }
    }

    private static final /* synthetic */ MessageType[] $values() {
        return new MessageType[]{ADDON, BRANDED_THEME_ACCENT, BRANDED_THEME_DARK, BRANDED_THEME_LIGHT, COMPRESSION, COUPON, DOUBLE_POINTS, FREE_CANCELLATION, FREE_LX, HOTRATE, LEGAL, LOGIN, LOYALTY, NO_CC, OVERFILTERED, PARTNER_LINKOFF, VACATION_RENTALS, UNKNOWN__};
    }

    static {
        MessageType[] messageTypeArr$values = $values();
        $VALUES = messageTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(messageTypeArr$values);
        INSTANCE = new Companion(null);
        type = new C46474g0("MessageType", C41063f.m123530q("ADDON", "BRANDED_THEME_ACCENT", "BRANDED_THEME_DARK", "BRANDED_THEME_LIGHT", "COMPRESSION", "COUPON", "DOUBLE_POINTS", ShoppingSearchCriteria.VALUE_FREE_CANCELLATION, "FREE_LX", "HOTRATE", "LEGAL", "LOGIN", "LOYALTY", "NO_CC", "OVERFILTERED", "PARTNER_LINKOFF", "VACATION_RENTALS"));
    }

    private MessageType(String str, int i14, String str2) {
        this.rawValue = str2;
    }

    @NotNull
    public static EnumEntries<MessageType> getEntries() {
        return $ENTRIES;
    }

    public static MessageType valueOf(String str) {
        return (MessageType) Enum.valueOf(MessageType.class, str);
    }

    public static MessageType[] values() {
        return (MessageType[]) $VALUES.clone();
    }

    @NotNull
    public final String getRawValue() {
        return this.rawValue;
    }
}
