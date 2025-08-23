package com.p063eg.clickstream.partner_central_clickstream.schema_v1.android_sdk;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidSdk.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0002'(B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J3\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020$HÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006)"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/AndroidSdk;", "", "identifiers", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Identifiers;", "deviceInformation", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation;", "experience", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Experience;", "timestamps", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Identifiers;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Experience;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;)V", "getDeviceInformation", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation;", "setDeviceInformation", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation;)V", "getExperience", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Experience;", "setExperience", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Experience;)V", "getIdentifiers", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Identifiers;", "setIdentifiers", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Identifiers;)V", "getTimestamps", "()Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;", "setTimestamps", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Builder", "Companion", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final /* data */ class AndroidSdk {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @InterfaceC55851c("device_information")
    private DeviceInformation deviceInformation;

    @InterfaceC55851c("experience")
    @NotNull
    private Experience experience;

    @InterfaceC55851c("identifiers")
    @NotNull
    private Identifiers identifiers;

    @InterfaceC55851c("timestamps")
    @NotNull
    private Timestamps timestamps;

    /* compiled from: AndroidSdk.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\t\u001a\u00020\u00002\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005J\u000e\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003J\u000e\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/AndroidSdk$Builder;", "", "identifiers", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Identifiers;", "experience", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Experience;", "timestamps", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;", "(Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Identifiers;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Experience;Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;)V", "deviceInformation", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/DeviceInformation;", "build", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/AndroidSdk;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Builder {
        private DeviceInformation deviceInformation;

        @NotNull
        private Experience experience;

        @NotNull
        private Identifiers identifiers;

        @NotNull
        private Timestamps timestamps;

        public Builder(@NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull Timestamps timestamps) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(timestamps, "timestamps");
            this.identifiers = identifiers;
            this.experience = experience;
            this.timestamps = timestamps;
        }

        @NotNull
        public final AndroidSdk build() {
            return new AndroidSdk(this.identifiers, this.deviceInformation, this.experience, this.timestamps);
        }

        @NotNull
        public final Builder deviceInformation(DeviceInformation deviceInformation) {
            this.deviceInformation = deviceInformation;
            return this;
        }

        @NotNull
        public final Builder experience(@NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.experience = experience;
            return this;
        }

        @NotNull
        public final Builder identifiers(@NotNull Identifiers identifiers) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            this.identifiers = identifiers;
            return this;
        }

        @NotNull
        public final Builder timestamps(@NotNull Timestamps timestamps) {
            Intrinsics.checkNotNullParameter(timestamps, "timestamps");
            this.timestamps = timestamps;
            return this;
        }
    }

    /* compiled from: AndroidSdk.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"}, m122960d2 = {"Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/AndroidSdk$Companion;", "", "()V", "builder", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/AndroidSdk$Builder;", "identifiers", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Identifiers;", "experience", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Experience;", "timestamps", "Lcom/eg/clickstream/partner_central_clickstream/schema_v1/android_sdk/Timestamps;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        public final Builder builder(@NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull Timestamps timestamps) {
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(timestamps, "timestamps");
            return new Builder(identifiers, experience, timestamps);
        }

        private Companion() {
        }
    }

    public AndroidSdk(@NotNull Identifiers identifiers, DeviceInformation deviceInformation, @NotNull Experience experience, @NotNull Timestamps timestamps) {
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(timestamps, "timestamps");
        this.identifiers = identifiers;
        this.deviceInformation = deviceInformation;
        this.experience = experience;
        this.timestamps = timestamps;
    }

    @JvmStatic
    @NotNull
    public static final Builder builder(@NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull Timestamps timestamps) {
        return INSTANCE.builder(identifiers, experience, timestamps);
    }

    public static /* synthetic */ AndroidSdk copy$default(AndroidSdk androidSdk, Identifiers identifiers, DeviceInformation deviceInformation, Experience experience, Timestamps timestamps, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            identifiers = androidSdk.identifiers;
        }
        if ((i14 & 2) != 0) {
            deviceInformation = androidSdk.deviceInformation;
        }
        if ((i14 & 4) != 0) {
            experience = androidSdk.experience;
        }
        if ((i14 & 8) != 0) {
            timestamps = androidSdk.timestamps;
        }
        return androidSdk.copy(identifiers, deviceInformation, experience, timestamps);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    /* renamed from: component2, reason: from getter */
    public final DeviceInformation getDeviceInformation() {
        return this.deviceInformation;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Timestamps getTimestamps() {
        return this.timestamps;
    }

    @NotNull
    public final AndroidSdk copy(@NotNull Identifiers identifiers, DeviceInformation deviceInformation, @NotNull Experience experience, @NotNull Timestamps timestamps) {
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(timestamps, "timestamps");
        return new AndroidSdk(identifiers, deviceInformation, experience, timestamps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidSdk)) {
            return false;
        }
        AndroidSdk androidSdk = (AndroidSdk) other;
        return Intrinsics.m123810e(this.identifiers, androidSdk.identifiers) && Intrinsics.m123810e(this.deviceInformation, androidSdk.deviceInformation) && Intrinsics.m123810e(this.experience, androidSdk.experience) && Intrinsics.m123810e(this.timestamps, androidSdk.timestamps);
    }

    public final DeviceInformation getDeviceInformation() {
        return this.deviceInformation;
    }

    @NotNull
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    public final Timestamps getTimestamps() {
        return this.timestamps;
    }

    public int hashCode() {
        int iHashCode = this.identifiers.hashCode() * 31;
        DeviceInformation deviceInformation = this.deviceInformation;
        return ((((iHashCode + (deviceInformation == null ? 0 : deviceInformation.hashCode())) * 31) + this.experience.hashCode()) * 31) + this.timestamps.hashCode();
    }

    public final void setDeviceInformation(DeviceInformation deviceInformation) {
        this.deviceInformation = deviceInformation;
    }

    public final void setExperience(@NotNull Experience experience) {
        Intrinsics.checkNotNullParameter(experience, "<set-?>");
        this.experience = experience;
    }

    public final void setIdentifiers(@NotNull Identifiers identifiers) {
        Intrinsics.checkNotNullParameter(identifiers, "<set-?>");
        this.identifiers = identifiers;
    }

    public final void setTimestamps(@NotNull Timestamps timestamps) {
        Intrinsics.checkNotNullParameter(timestamps, "<set-?>");
        this.timestamps = timestamps;
    }

    @NotNull
    public String toString() {
        return "AndroidSdk(identifiers=" + this.identifiers + ", deviceInformation=" + this.deviceInformation + ", experience=" + this.experience + ", timestamps=" + this.timestamps + ")";
    }

    public /* synthetic */ AndroidSdk(Identifiers identifiers, DeviceInformation deviceInformation, Experience experience, Timestamps timestamps, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(identifiers, (i14 & 2) != 0 ? null : deviceInformation, experience, timestamps);
    }
}
