package com.expedia.bookings.launch.mojo;

import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: MojoClickstreamEvent.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÂ\u0003J!\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/launch/mojo/MojoClickstreamEvent;", "", "eventName", "", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MojoClickstreamEvent {
    public static final int $stable = 0;

    @InterfaceC55851c(Key.EVENT_NAME)
    private final String eventName;

    @InterfaceC55851c(Key.EVENT_VERSION)
    private final String eventVersion;

    /* JADX WARN: Multi-variable type inference failed */
    public MojoClickstreamEvent() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: component1, reason: from getter */
    private final String getEventName() {
        return this.eventName;
    }

    /* renamed from: component2, reason: from getter */
    private final String getEventVersion() {
        return this.eventVersion;
    }

    public static /* synthetic */ MojoClickstreamEvent copy$default(MojoClickstreamEvent mojoClickstreamEvent, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = mojoClickstreamEvent.eventName;
        }
        if ((i14 & 2) != 0) {
            str2 = mojoClickstreamEvent.eventVersion;
        }
        return mojoClickstreamEvent.copy(str, str2);
    }

    @NotNull
    public final MojoClickstreamEvent copy(String eventName, String eventVersion) {
        return new MojoClickstreamEvent(eventName, eventVersion);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MojoClickstreamEvent)) {
            return false;
        }
        MojoClickstreamEvent mojoClickstreamEvent = (MojoClickstreamEvent) other;
        return Intrinsics.m123810e(this.eventName, mojoClickstreamEvent.eventName) && Intrinsics.m123810e(this.eventVersion, mojoClickstreamEvent.eventVersion);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.eventVersion;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MojoClickstreamEvent(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ")";
    }

    public MojoClickstreamEvent(String str, String str2) {
        this.eventName = str;
        this.eventVersion = str2;
    }

    public /* synthetic */ MojoClickstreamEvent(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
    }
}
