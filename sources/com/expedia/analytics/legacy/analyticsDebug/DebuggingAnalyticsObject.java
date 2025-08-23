package com.expedia.analytics.legacy.analyticsDebug;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;

/* compiled from: DebuggingAnalyticsObject.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u000e\u001a\u00020\u0003H\u0016J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/analytics/legacy/analyticsDebug/DebuggingAnalyticsObject;", "", "type", "", "content", "timeStamp", "Lorg/joda/time/DateTime;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lorg/joda/time/DateTime;)V", "getType", "()Ljava/lang/String;", "getContent", "getTimeStamp", "()Lorg/joda/time/DateTime;", "toString", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class DebuggingAnalyticsObject {

    @NotNull
    private final String content;

    @NotNull
    private final DateTime timeStamp;

    @NotNull
    private final String type;

    public DebuggingAnalyticsObject(@NotNull String type, @NotNull String content, @NotNull DateTime timeStamp) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        this.type = type;
        this.content = content;
        this.timeStamp = timeStamp;
    }

    public static /* synthetic */ DebuggingAnalyticsObject copy$default(DebuggingAnalyticsObject debuggingAnalyticsObject, String str, String str2, DateTime dateTime, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = debuggingAnalyticsObject.type;
        }
        if ((i14 & 2) != 0) {
            str2 = debuggingAnalyticsObject.content;
        }
        if ((i14 & 4) != 0) {
            dateTime = debuggingAnalyticsObject.timeStamp;
        }
        return debuggingAnalyticsObject.copy(str, str2, dateTime);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final DateTime getTimeStamp() {
        return this.timeStamp;
    }

    @NotNull
    public final DebuggingAnalyticsObject copy(@NotNull String type, @NotNull String content, @NotNull DateTime timeStamp) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(timeStamp, "timeStamp");
        return new DebuggingAnalyticsObject(type, content, timeStamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DebuggingAnalyticsObject)) {
            return false;
        }
        DebuggingAnalyticsObject debuggingAnalyticsObject = (DebuggingAnalyticsObject) other;
        return Intrinsics.m123810e(this.type, debuggingAnalyticsObject.type) && Intrinsics.m123810e(this.content, debuggingAnalyticsObject.content) && Intrinsics.m123810e(this.timeStamp, debuggingAnalyticsObject.timeStamp);
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final DateTime getTimeStamp() {
        return this.timeStamp;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + this.content.hashCode()) * 31) + this.timeStamp.hashCode();
    }

    @NotNull
    public String toString() {
        return this.type + "\n" + this.timeStamp + "\n" + this.content;
    }
}
