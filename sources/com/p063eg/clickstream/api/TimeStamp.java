package com.p063eg.clickstream.api;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TimeStamp.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, m122960d2 = {"Lcom/eg/clickstream/api/TimeStamp;", "", "event_origination_timestamp", "", "(J)V", "getEvent_origination_timestamp", "()J", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TimeStamp {
    private final long event_origination_timestamp;

    public TimeStamp(long j14) {
        this.event_origination_timestamp = j14;
    }

    public static /* synthetic */ TimeStamp copy$default(TimeStamp timeStamp, long j14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = timeStamp.event_origination_timestamp;
        }
        return timeStamp.copy(j14);
    }

    /* renamed from: component1, reason: from getter */
    public final long getEvent_origination_timestamp() {
        return this.event_origination_timestamp;
    }

    @NotNull
    public final TimeStamp copy(long event_origination_timestamp) {
        return new TimeStamp(event_origination_timestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TimeStamp) && this.event_origination_timestamp == ((TimeStamp) other).event_origination_timestamp;
    }

    public final long getEvent_origination_timestamp() {
        return this.event_origination_timestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.event_origination_timestamp);
    }

    @NotNull
    public String toString() {
        return "TimeStamp(event_origination_timestamp=" + this.event_origination_timestamp + ")";
    }
}
