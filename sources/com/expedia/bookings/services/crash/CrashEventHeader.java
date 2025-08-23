package com.expedia.bookings.services.crash;

import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CrashReport.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/services/crash/CrashEventHeader;", "", "eventUUID", "", "eventName", "eventPublishedDatetimeUTC", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getEventUUID", "()Ljava/lang/String;", "getEventName", "getEventPublishedDatetimeUTC", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CrashEventHeader {

    @InterfaceC55851c(Key.EVENT_NAME)
    @NotNull
    private final String eventName;

    @InterfaceC55851c("event_published_datetime_utc")
    private final long eventPublishedDatetimeUTC;

    @InterfaceC55851c("event_uuid")
    @NotNull
    private final String eventUUID;

    public CrashEventHeader(@NotNull String eventUUID, @NotNull String eventName, long j14) {
        Intrinsics.checkNotNullParameter(eventUUID, "eventUUID");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.eventUUID = eventUUID;
        this.eventName = eventName;
        this.eventPublishedDatetimeUTC = j14;
    }

    public static /* synthetic */ CrashEventHeader copy$default(CrashEventHeader crashEventHeader, String str, String str2, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = crashEventHeader.eventUUID;
        }
        if ((i14 & 2) != 0) {
            str2 = crashEventHeader.eventName;
        }
        if ((i14 & 4) != 0) {
            j14 = crashEventHeader.eventPublishedDatetimeUTC;
        }
        return crashEventHeader.copy(str, str2, j14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEventUUID() {
        return this.eventUUID;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    /* renamed from: component3, reason: from getter */
    public final long getEventPublishedDatetimeUTC() {
        return this.eventPublishedDatetimeUTC;
    }

    @NotNull
    public final CrashEventHeader copy(@NotNull String eventUUID, @NotNull String eventName, long eventPublishedDatetimeUTC) {
        Intrinsics.checkNotNullParameter(eventUUID, "eventUUID");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return new CrashEventHeader(eventUUID, eventName, eventPublishedDatetimeUTC);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CrashEventHeader)) {
            return false;
        }
        CrashEventHeader crashEventHeader = (CrashEventHeader) other;
        return Intrinsics.m123810e(this.eventUUID, crashEventHeader.eventUUID) && Intrinsics.m123810e(this.eventName, crashEventHeader.eventName) && this.eventPublishedDatetimeUTC == crashEventHeader.eventPublishedDatetimeUTC;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final long getEventPublishedDatetimeUTC() {
        return this.eventPublishedDatetimeUTC;
    }

    @NotNull
    public final String getEventUUID() {
        return this.eventUUID;
    }

    public int hashCode() {
        return (((this.eventUUID.hashCode() * 31) + this.eventName.hashCode()) * 31) + Long.hashCode(this.eventPublishedDatetimeUTC);
    }

    @NotNull
    public String toString() {
        return "CrashEventHeader(eventUUID=" + this.eventUUID + ", eventName=" + this.eventName + ", eventPublishedDatetimeUTC=" + this.eventPublishedDatetimeUTC + ")";
    }
}
