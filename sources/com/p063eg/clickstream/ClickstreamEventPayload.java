package com.p063eg.clickstream;

import com.p063eg.clickstream.api.ClickstreamEvent;
import com.p063eg.clickstream.api.DeviceInformation;
import com.p063eg.clickstream.api.EventPayload;
import com.p063eg.clickstream.api.Experience;
import com.p063eg.clickstream.api.Identifiers;
import com.p063eg.clickstream.api.PointOfSale;
import com.p063eg.clickstream.api.TimeStamp;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamEventPayload.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003J\t\u0010!\u001a\u00020\u000eHÆ\u0003JE\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eHÆ\u0001J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, m122960d2 = {"Lcom/eg/clickstream/ClickstreamEventPayload;", "Lcom/eg/clickstream/api/EventPayload;", "Ljava/io/Serializable;", "event", "Lcom/eg/clickstream/api/ClickstreamEvent;", "identifiers", "Lcom/eg/clickstream/api/Identifiers;", "point_of_sale", "Lcom/eg/clickstream/api/PointOfSale;", "device_information", "Lcom/eg/clickstream/api/DeviceInformation;", "experience", "Lcom/eg/clickstream/api/Experience;", "timestamps", "Lcom/eg/clickstream/api/TimeStamp;", "(Lcom/eg/clickstream/api/ClickstreamEvent;Lcom/eg/clickstream/api/Identifiers;Lcom/eg/clickstream/api/PointOfSale;Lcom/eg/clickstream/api/DeviceInformation;Lcom/eg/clickstream/api/Experience;Lcom/eg/clickstream/api/TimeStamp;)V", "getDevice_information", "()Lcom/eg/clickstream/api/DeviceInformation;", "getEvent", "()Lcom/eg/clickstream/api/ClickstreamEvent;", "getExperience", "()Lcom/eg/clickstream/api/Experience;", "getIdentifiers", "()Lcom/eg/clickstream/api/Identifiers;", "getPoint_of_sale", "()Lcom/eg/clickstream/api/PointOfSale;", "getTimestamps", "()Lcom/eg/clickstream/api/TimeStamp;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class ClickstreamEventPayload implements EventPayload, Serializable {

    @NotNull
    private final DeviceInformation device_information;

    @NotNull
    private final ClickstreamEvent event;

    @NotNull
    private final Experience experience;

    @NotNull
    private final Identifiers identifiers;

    @NotNull
    private final PointOfSale point_of_sale;

    @NotNull
    private final TimeStamp timestamps;

    public ClickstreamEventPayload(@NotNull ClickstreamEvent event, @NotNull Identifiers identifiers, @NotNull PointOfSale point_of_sale, @NotNull DeviceInformation device_information, @NotNull Experience experience, @NotNull TimeStamp timestamps) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(point_of_sale, "point_of_sale");
        Intrinsics.checkNotNullParameter(device_information, "device_information");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(timestamps, "timestamps");
        this.event = event;
        this.identifiers = identifiers;
        this.point_of_sale = point_of_sale;
        this.device_information = device_information;
        this.experience = experience;
        this.timestamps = timestamps;
    }

    public static /* synthetic */ ClickstreamEventPayload copy$default(ClickstreamEventPayload clickstreamEventPayload, ClickstreamEvent clickstreamEvent, Identifiers identifiers, PointOfSale pointOfSale, DeviceInformation deviceInformation, Experience experience, TimeStamp timeStamp, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            clickstreamEvent = clickstreamEventPayload.event;
        }
        if ((i14 & 2) != 0) {
            identifiers = clickstreamEventPayload.identifiers;
        }
        if ((i14 & 4) != 0) {
            pointOfSale = clickstreamEventPayload.point_of_sale;
        }
        if ((i14 & 8) != 0) {
            deviceInformation = clickstreamEventPayload.device_information;
        }
        if ((i14 & 16) != 0) {
            experience = clickstreamEventPayload.experience;
        }
        if ((i14 & 32) != 0) {
            timeStamp = clickstreamEventPayload.timestamps;
        }
        Experience experience2 = experience;
        TimeStamp timeStamp2 = timeStamp;
        return clickstreamEventPayload.copy(clickstreamEvent, identifiers, pointOfSale, deviceInformation, experience2, timeStamp2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ClickstreamEvent getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Identifiers getIdentifiers() {
        return this.identifiers;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final PointOfSale getPoint_of_sale() {
        return this.point_of_sale;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final DeviceInformation getDevice_information() {
        return this.device_information;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final TimeStamp getTimestamps() {
        return this.timestamps;
    }

    @NotNull
    public final ClickstreamEventPayload copy(@NotNull ClickstreamEvent event, @NotNull Identifiers identifiers, @NotNull PointOfSale point_of_sale, @NotNull DeviceInformation device_information, @NotNull Experience experience, @NotNull TimeStamp timestamps) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(point_of_sale, "point_of_sale");
        Intrinsics.checkNotNullParameter(device_information, "device_information");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(timestamps, "timestamps");
        return new ClickstreamEventPayload(event, identifiers, point_of_sale, device_information, experience, timestamps);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClickstreamEventPayload)) {
            return false;
        }
        ClickstreamEventPayload clickstreamEventPayload = (ClickstreamEventPayload) other;
        return Intrinsics.m123810e(this.event, clickstreamEventPayload.event) && Intrinsics.m123810e(this.identifiers, clickstreamEventPayload.identifiers) && Intrinsics.m123810e(this.point_of_sale, clickstreamEventPayload.point_of_sale) && Intrinsics.m123810e(this.device_information, clickstreamEventPayload.device_information) && Intrinsics.m123810e(this.experience, clickstreamEventPayload.experience) && Intrinsics.m123810e(this.timestamps, clickstreamEventPayload.timestamps);
    }

    @NotNull
    public final DeviceInformation getDevice_information() {
        return this.device_information;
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
    public final PointOfSale getPoint_of_sale() {
        return this.point_of_sale;
    }

    @NotNull
    public final TimeStamp getTimestamps() {
        return this.timestamps;
    }

    public int hashCode() {
        return (((((((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.point_of_sale.hashCode()) * 31) + this.device_information.hashCode()) * 31) + this.experience.hashCode()) * 31) + this.timestamps.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClickstreamEventPayload(event=" + this.event + ", identifiers=" + this.identifiers + ", point_of_sale=" + this.point_of_sale + ", device_information=" + this.device_information + ", experience=" + this.experience + ", timestamps=" + this.timestamps + ")";
    }

    @Override // com.p063eg.clickstream.api.EventPayload
    @NotNull
    public ClickstreamEvent getEvent() {
        return this.event;
    }
}
