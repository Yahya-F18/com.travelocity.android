package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamAnalyticsData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lo03/p;", "Lma/m0;", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "getEventVersion", PhoneLaunchActivity.TAG, "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.p, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class ClickstreamAnalyticsData implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String eventName;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String eventVersion;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Object payload;

    public ClickstreamAnalyticsData(String str, String str2, @NotNull Object payload) {
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.eventName = str;
        this.eventVersion = str2;
        this.payload = payload;
    }

    /* renamed from: a, reason: from getter */
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Object getPayload() {
        return this.payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClickstreamAnalyticsData)) {
            return false;
        }
        ClickstreamAnalyticsData clickstreamAnalyticsData = (ClickstreamAnalyticsData) other;
        return Intrinsics.m123810e(this.eventName, clickstreamAnalyticsData.eventName) && Intrinsics.m123810e(this.eventVersion, clickstreamAnalyticsData.eventVersion) && Intrinsics.m123810e(this.payload, clickstreamAnalyticsData.payload);
    }

    public int hashCode() {
        String str = this.eventName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.eventVersion;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClickstreamAnalyticsData(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
    }
}
