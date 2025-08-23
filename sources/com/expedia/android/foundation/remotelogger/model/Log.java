package com.expedia.android.foundation.remotelogger.model;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kw3.C42335b;
import org.jetbrains.annotations.NotNull;

/* compiled from: Log.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001:\u00010B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JF\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u0013J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b'\u0010\u0013R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010(\u001a\u0004\b)\u0010\u0015R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b+\u0010\u0017R\u0011\u0010/\u001a\u00020,8F¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/Log;", "", "Lkw3/b;", "timestamp", "Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", BranchConstants.BRANCH_EVENT_LEVEL, "", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "Lcom/expedia/android/foundation/remotelogger/model/Properties;", "properties", "<init>", "(Lkw3/b;Lcom/expedia/android/foundation/remotelogger/model/Log$Level;Ljava/lang/String;Ljava/lang/Throwable;Lcom/expedia/android/foundation/remotelogger/model/Properties;)V", "component1", "()Lkw3/b;", "component2", "()Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "component3", "()Ljava/lang/String;", "component4", "()Ljava/lang/Throwable;", "component5", "()Lcom/expedia/android/foundation/remotelogger/model/Properties;", "copy", "(Lkw3/b;Lcom/expedia/android/foundation/remotelogger/model/Log$Level;Ljava/lang/String;Ljava/lang/Throwable;Lcom/expedia/android/foundation/remotelogger/model/Properties;)Lcom/expedia/android/foundation/remotelogger/model/Log;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkw3/b;", "getTimestamp", "Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "getLevel", "Ljava/lang/String;", "getMessage", "Ljava/lang/Throwable;", "getThrowable", "Lcom/expedia/android/foundation/remotelogger/model/Properties;", "getProperties", "", "getId", "()J", "id", "Level", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Log {

    @NotNull
    private final Level level;

    @NotNull
    private final String message;
    private final Properties properties;
    private final Throwable throwable;

    @NotNull
    private final C42335b timestamp;

    /* compiled from: Log.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/Log$Level;", "", "(Ljava/lang/String;I)V", "VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public enum Level {
        VERBOSE,
        DEBUG,
        INFO,
        WARN,
        ERROR
    }

    public Log(@NotNull C42335b timestamp, @NotNull Level level, @NotNull String message, Throwable th4, Properties properties) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        this.timestamp = timestamp;
        this.level = level;
        this.message = message;
        this.throwable = th4;
        this.properties = properties;
    }

    public static /* synthetic */ Log copy$default(Log log, C42335b c42335b, Level level, String str, Throwable th4, Properties properties, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            c42335b = log.timestamp;
        }
        if ((i14 & 2) != 0) {
            level = log.level;
        }
        if ((i14 & 4) != 0) {
            str = log.message;
        }
        if ((i14 & 8) != 0) {
            th4 = log.throwable;
        }
        if ((i14 & 16) != 0) {
            properties = log.properties;
        }
        Properties properties2 = properties;
        String str2 = str;
        return log.copy(c42335b, level, str2, th4, properties2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final C42335b getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Level getLevel() {
        return this.level;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component4, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    /* renamed from: component5, reason: from getter */
    public final Properties getProperties() {
        return this.properties;
    }

    @NotNull
    public final Log copy(@NotNull C42335b timestamp, @NotNull Level level, @NotNull String message, Throwable throwable, Properties properties) {
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(message, "message");
        return new Log(timestamp, level, message, throwable, properties);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Log)) {
            return false;
        }
        Log log = (Log) other;
        return Intrinsics.m123810e(this.timestamp, log.timestamp) && this.level == log.level && Intrinsics.m123810e(this.message, log.message) && Intrinsics.m123810e(this.throwable, log.throwable) && Intrinsics.m123810e(this.properties, log.properties);
    }

    public final long getId() {
        return this.timestamp.m133393b();
    }

    @NotNull
    public final Level getLevel() {
        return this.level;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public final Properties getProperties() {
        return this.properties;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    @NotNull
    public final C42335b getTimestamp() {
        return this.timestamp;
    }

    public int hashCode() {
        int iHashCode = ((((this.timestamp.hashCode() * 31) + this.level.hashCode()) * 31) + this.message.hashCode()) * 31;
        Throwable th4 = this.throwable;
        int iHashCode2 = (iHashCode + (th4 == null ? 0 : th4.hashCode())) * 31;
        Properties properties = this.properties;
        return iHashCode2 + (properties != null ? properties.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Log(timestamp=" + this.timestamp + ", level=" + this.level + ", message=" + this.message + ", throwable=" + this.throwable + ", properties=" + this.properties + ')';
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public /* synthetic */ Log(kw3.C42335b r2, com.expedia.android.foundation.remotelogger.model.Log.Level r3, java.lang.String r4, java.lang.Throwable r5, com.expedia.android.foundation.remotelogger.model.Properties r6, int r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
        /*
            r1 = this;
            r8 = r7 & 1
            if (r8 == 0) goto La
            kw3.a r2 = kw3.C42334a.f167962a
            kw3.b r2 = r2.m133391a()
        La:
            r8 = r7 & 8
            r0 = 0
            if (r8 == 0) goto L10
            r5 = r0
        L10:
            r7 = r7 & 16
            if (r7 == 0) goto L1b
            r8 = r0
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            goto L21
        L1b:
            r8 = r6
            r7 = r5
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
        L21:
            r3.<init>(r4, r5, r6, r7, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.android.foundation.remotelogger.model.Log.<init>(kw3.b, com.expedia.android.foundation.remotelogger.model.Log$Level, java.lang.String, java.lang.Throwable, com.expedia.android.foundation.remotelogger.model.Properties, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
