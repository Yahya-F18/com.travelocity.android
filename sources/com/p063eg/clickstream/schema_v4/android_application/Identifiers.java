package com.p063eg.clickstream.schema_v4.android_application;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: Identifiers.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u00112\u00020\u0001:\u0002\u0010\u0011B\u0011\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0012"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/android_application/Identifiers;", "", "deviceUserAgentId", "", "(Ljava/lang/String;)V", "getDeviceUserAgentId", "()Ljava/lang/String;", "setDeviceUserAgentId", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class Identifiers {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("device_user_agent_id")
    private String deviceUserAgentId;

    /* compiled from: Identifiers.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/android_application/Identifiers$Builder;", "", "()V", "deviceUserAgentId", "", "build", "Lcom/eg/clickstream/schema_v4/android_application/Identifiers;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {
        private String deviceUserAgentId;

        @NotNull
        public final Identifiers build() {
            return new Identifiers(this.deviceUserAgentId);
        }

        @NotNull
        public final Builder deviceUserAgentId(String deviceUserAgentId) {
            this.deviceUserAgentId = deviceUserAgentId;
            return this;
        }
    }

    /* compiled from: Identifiers.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, m122960d2 = {"Lcom/eg/clickstream/schema_v4/android_application/Identifiers$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/schema_v4/android_application/Identifiers$Builder;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder() {
            return new Builder();
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Identifiers() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @JvmStatic
    @NotNull
    public static final Builder builder() {
        return INSTANCE.builder();
    }

    public static /* synthetic */ Identifiers copy$default(Identifiers identifiers, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = identifiers.deviceUserAgentId;
        }
        return identifiers.copy(str);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDeviceUserAgentId() {
        return this.deviceUserAgentId;
    }

    @NotNull
    public final Identifiers copy(String deviceUserAgentId) {
        return new Identifiers(deviceUserAgentId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Identifiers) && Intrinsics.m123810e(this.deviceUserAgentId, ((Identifiers) other).deviceUserAgentId);
    }

    public final String getDeviceUserAgentId() {
        return this.deviceUserAgentId;
    }

    public int hashCode() {
        String str = this.deviceUserAgentId;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setDeviceUserAgentId(String str) {
        this.deviceUserAgentId = str;
    }

    @NotNull
    public String toString() {
        return "Identifiers(deviceUserAgentId=" + this.deviceUserAgentId + ")";
    }

    public Identifiers(String str) {
        this.deviceUserAgentId = str;
    }

    public /* synthetic */ Identifiers(String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str);
    }
}
