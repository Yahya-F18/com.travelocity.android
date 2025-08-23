package com.expedia.bookings.engagement.google.telemetry;

import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: GoogleEngageEventType.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/engagement/google/telemetry/GoogleEngageEventType;", "", "systemEventLogLevel", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "<init>", "(Ljava/lang/String;ILcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;)V", "getSystemEventLogLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "ENGAGE_SERVICE_NOT_AVAILABLE", "MAX_ATTEMPTS_REACHED", "SDK_INTERNAL_ERROR", "DX_API_NULL_RESPONSE", "DX_API_EMPTY_RESPONSE", "DX_API_INVALID_RESPONSE", "TRANSIENT_FAILURE_RETRY", "UNIQUE_WORK_SCHEDULED", "PERIODIC_WORK_SCHEDULED", "WORK_SUCCEEDED", "IMAGE_DOWNLOADED", "COLLECTIONS_APP_OPEN", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class GoogleEngageEventType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GoogleEngageEventType[] $VALUES;
    public static final GoogleEngageEventType COLLECTIONS_APP_OPEN;
    public static final GoogleEngageEventType DX_API_EMPTY_RESPONSE;
    public static final GoogleEngageEventType DX_API_INVALID_RESPONSE;
    public static final GoogleEngageEventType DX_API_NULL_RESPONSE;
    public static final GoogleEngageEventType ENGAGE_SERVICE_NOT_AVAILABLE;
    public static final GoogleEngageEventType IMAGE_DOWNLOADED;
    public static final GoogleEngageEventType MAX_ATTEMPTS_REACHED;
    public static final GoogleEngageEventType PERIODIC_WORK_SCHEDULED;
    public static final GoogleEngageEventType SDK_INTERNAL_ERROR;
    public static final GoogleEngageEventType TRANSIENT_FAILURE_RETRY;
    public static final GoogleEngageEventType UNIQUE_WORK_SCHEDULED;
    public static final GoogleEngageEventType WORK_SUCCEEDED;

    @NotNull
    private final SystemEventLogLevel systemEventLogLevel;

    private static final /* synthetic */ GoogleEngageEventType[] $values() {
        return new GoogleEngageEventType[]{ENGAGE_SERVICE_NOT_AVAILABLE, MAX_ATTEMPTS_REACHED, SDK_INTERNAL_ERROR, DX_API_NULL_RESPONSE, DX_API_EMPTY_RESPONSE, DX_API_INVALID_RESPONSE, TRANSIENT_FAILURE_RETRY, UNIQUE_WORK_SCHEDULED, PERIODIC_WORK_SCHEDULED, WORK_SUCCEEDED, IMAGE_DOWNLOADED, COLLECTIONS_APP_OPEN};
    }

    static {
        SystemEventLogLevel systemEventLogLevel = SystemEventLogLevel.ERROR;
        ENGAGE_SERVICE_NOT_AVAILABLE = new GoogleEngageEventType("ENGAGE_SERVICE_NOT_AVAILABLE", 0, systemEventLogLevel);
        MAX_ATTEMPTS_REACHED = new GoogleEngageEventType("MAX_ATTEMPTS_REACHED", 1, systemEventLogLevel);
        SDK_INTERNAL_ERROR = new GoogleEngageEventType("SDK_INTERNAL_ERROR", 2, systemEventLogLevel);
        DX_API_NULL_RESPONSE = new GoogleEngageEventType("DX_API_NULL_RESPONSE", 3, systemEventLogLevel);
        DX_API_EMPTY_RESPONSE = new GoogleEngageEventType("DX_API_EMPTY_RESPONSE", 4, systemEventLogLevel);
        DX_API_INVALID_RESPONSE = new GoogleEngageEventType("DX_API_INVALID_RESPONSE", 5, systemEventLogLevel);
        TRANSIENT_FAILURE_RETRY = new GoogleEngageEventType("TRANSIENT_FAILURE_RETRY", 6, SystemEventLogLevel.WARN);
        SystemEventLogLevel systemEventLogLevel2 = SystemEventLogLevel.DEBUG;
        UNIQUE_WORK_SCHEDULED = new GoogleEngageEventType("UNIQUE_WORK_SCHEDULED", 7, systemEventLogLevel2);
        PERIODIC_WORK_SCHEDULED = new GoogleEngageEventType("PERIODIC_WORK_SCHEDULED", 8, systemEventLogLevel2);
        WORK_SUCCEEDED = new GoogleEngageEventType("WORK_SUCCEEDED", 9, systemEventLogLevel2);
        SystemEventLogLevel systemEventLogLevel3 = SystemEventLogLevel.INFO;
        IMAGE_DOWNLOADED = new GoogleEngageEventType("IMAGE_DOWNLOADED", 10, systemEventLogLevel3);
        COLLECTIONS_APP_OPEN = new GoogleEngageEventType("COLLECTIONS_APP_OPEN", 11, systemEventLogLevel3);
        GoogleEngageEventType[] googleEngageEventTypeArr$values = $values();
        $VALUES = googleEngageEventTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(googleEngageEventTypeArr$values);
    }

    private GoogleEngageEventType(String str, int i14, SystemEventLogLevel systemEventLogLevel) {
        this.systemEventLogLevel = systemEventLogLevel;
    }

    @NotNull
    public static EnumEntries<GoogleEngageEventType> getEntries() {
        return $ENTRIES;
    }

    public static GoogleEngageEventType valueOf(String str) {
        return (GoogleEngageEventType) Enum.valueOf(GoogleEngageEventType.class, str);
    }

    public static GoogleEngageEventType[] values() {
        return (GoogleEngageEventType[]) $VALUES.clone();
    }

    @NotNull
    public final SystemEventLogLevel getSystemEventLogLevel() {
        return this.systemEventLogLevel;
    }
}
