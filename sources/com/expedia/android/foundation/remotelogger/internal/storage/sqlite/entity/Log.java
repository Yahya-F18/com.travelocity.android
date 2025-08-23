package com.expedia.android.foundation.remotelogger.internal.storage.sqlite.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Log.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J'\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\r¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/internal/storage/sqlite/entity/Log;", "", "schemaVersion", "", "timestamp", "", "data", "", "(IJLjava/lang/String;)V", "getData", "()Ljava/lang/String;", "id", "getId", "()J", "setId", "(J)V", "getSchemaVersion", "()I", "getTimestamp", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Log {

    @NotNull
    private final String data;
    private long id;
    private final int schemaVersion;
    private final long timestamp;

    public Log(int i14, long j14, @NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.schemaVersion = i14;
        this.timestamp = j14;
        this.data = data;
    }

    public static /* synthetic */ Log copy$default(Log log, int i14, long j14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = log.schemaVersion;
        }
        if ((i15 & 2) != 0) {
            j14 = log.timestamp;
        }
        if ((i15 & 4) != 0) {
            str = log.data;
        }
        return log.copy(i14, j14, str);
    }

    /* renamed from: component1, reason: from getter */
    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    /* renamed from: component2, reason: from getter */
    public final long getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getData() {
        return this.data;
    }

    @NotNull
    public final Log copy(int schemaVersion, long timestamp, @NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new Log(schemaVersion, timestamp, data);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Log)) {
            return false;
        }
        Log log = (Log) other;
        return this.schemaVersion == log.schemaVersion && this.timestamp == log.timestamp && Intrinsics.m123810e(this.data, log.data);
    }

    @NotNull
    public final String getData() {
        return this.data;
    }

    public final long getId() {
        return this.id;
    }

    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.schemaVersion) * 31) + Long.hashCode(this.timestamp)) * 31) + this.data.hashCode();
    }

    public final void setId(long j14) {
        this.id = j14;
    }

    @NotNull
    public String toString() {
        return "Log(schemaVersion=" + this.schemaVersion + ", timestamp=" + this.timestamp + ", data=" + this.data + ')';
    }
}
