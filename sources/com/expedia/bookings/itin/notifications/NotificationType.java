package com.expedia.bookings.itin.notifications;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: NotificationType.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/itin/notifications/NotificationType;", "", "<init>", "(Ljava/lang/String;I)V", "ACTIVITY_START", "CAR_DROP_OFF", "CAR_PICK_UP", "FLIGHT_CHECK_IN", "HOTEL_CHECK_IN", "HOTEL_CHECK_OUT", "HOTEL_GET_READY", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NotificationType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NotificationType[] $VALUES;
    public static final NotificationType ACTIVITY_START = new NotificationType("ACTIVITY_START", 0);
    public static final NotificationType CAR_DROP_OFF = new NotificationType("CAR_DROP_OFF", 1);
    public static final NotificationType CAR_PICK_UP = new NotificationType("CAR_PICK_UP", 2);
    public static final NotificationType FLIGHT_CHECK_IN = new NotificationType("FLIGHT_CHECK_IN", 3);
    public static final NotificationType HOTEL_CHECK_IN = new NotificationType("HOTEL_CHECK_IN", 4);
    public static final NotificationType HOTEL_CHECK_OUT = new NotificationType("HOTEL_CHECK_OUT", 5);
    public static final NotificationType HOTEL_GET_READY = new NotificationType("HOTEL_GET_READY", 6);

    private static final /* synthetic */ NotificationType[] $values() {
        return new NotificationType[]{ACTIVITY_START, CAR_DROP_OFF, CAR_PICK_UP, FLIGHT_CHECK_IN, HOTEL_CHECK_IN, HOTEL_CHECK_OUT, HOTEL_GET_READY};
    }

    static {
        NotificationType[] notificationTypeArr$values = $values();
        $VALUES = notificationTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(notificationTypeArr$values);
    }

    private NotificationType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<NotificationType> getEntries() {
        return $ENTRIES;
    }

    public static NotificationType valueOf(String str) {
        return (NotificationType) Enum.valueOf(NotificationType.class, str);
    }

    public static NotificationType[] values() {
        return (NotificationType[]) $VALUES.clone();
    }
}
