package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Timestamps.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00122\u00020\u0001:\u0002\u0011\u0012B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0013"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;", "", "eventOriginationTimestamp", "", "(Ljava/lang/Number;)V", "getEventOriginationTimestamp", "()Ljava/lang/Number;", "setEventOriginationTimestamp", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Timestamps {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("event_origination_timestamp")
    @NotNull
    private Number eventOriginationTimestamp;

    /* compiled from: Timestamps.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps$Builder;", "", "eventOriginationTimestamp", "", "(Ljava/lang/Number;)V", "build", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private Number eventOriginationTimestamp;

        public Builder(@NotNull Number eventOriginationTimestamp) {
            Intrinsics.checkNotNullParameter(eventOriginationTimestamp, "eventOriginationTimestamp");
            this.eventOriginationTimestamp = eventOriginationTimestamp;
        }

        @NotNull
        public final Timestamps build() {
            return new Timestamps(this.eventOriginationTimestamp);
        }

        @NotNull
        public final Builder eventOriginationTimestamp(@NotNull Number eventOriginationTimestamp) {
            Intrinsics.checkNotNullParameter(eventOriginationTimestamp, "eventOriginationTimestamp");
            this.eventOriginationTimestamp = eventOriginationTimestamp;
            return this;
        }
    }

    /* compiled from: Timestamps.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0004\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps$Builder;", "eventOriginationTimestamp", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull Number eventOriginationTimestamp) {
            Intrinsics.checkNotNullParameter(eventOriginationTimestamp, "eventOriginationTimestamp");
            return new Builder(eventOriginationTimestamp);
        }

        private Companion() {
        }
    }

    public Timestamps(@NotNull Number eventOriginationTimestamp) {
        Intrinsics.checkNotNullParameter(eventOriginationTimestamp, "eventOriginationTimestamp");
        this.eventOriginationTimestamp = eventOriginationTimestamp;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull Number number) {
        return INSTANCE.builder(number);
    }

    public static /* synthetic */ Timestamps copy$default(Timestamps timestamps, Number number, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            number = timestamps.eventOriginationTimestamp;
        }
        return timestamps.copy(number);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Number getEventOriginationTimestamp() {
        return this.eventOriginationTimestamp;
    }

    @NotNull
    public final Timestamps copy(@NotNull Number eventOriginationTimestamp) {
        Intrinsics.checkNotNullParameter(eventOriginationTimestamp, "eventOriginationTimestamp");
        return new Timestamps(eventOriginationTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Timestamps) && Intrinsics.m123810e(this.eventOriginationTimestamp, ((Timestamps) other).eventOriginationTimestamp);
    }

    @NotNull
    public final Number getEventOriginationTimestamp() {
        return this.eventOriginationTimestamp;
    }

    public int hashCode() {
        return this.eventOriginationTimestamp.hashCode();
    }

    public final void setEventOriginationTimestamp(@NotNull Number number) {
        Intrinsics.checkNotNullParameter(number, "<set-?>");
        this.eventOriginationTimestamp = number;
    }

    @NotNull
    public String toString() {
        return "Timestamps(eventOriginationTimestamp=" + this.eventOriginationTimestamp + ")";
    }
}
