package ix2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacAnalyticModels.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\nR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0012\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lix2/r;", "Lix2/q;", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getEventName", "b", "getEventVersion", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Object;", "()Ljava/lang/Object;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ix2.r, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class VirtualAgentControlInteractionAnalyticEventData extends AbstractC35734q {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventVersion;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Object payload;

    public VirtualAgentControlInteractionAnalyticEventData(@NotNull String eventName, @NotNull String eventVersion, @NotNull Object payload) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.eventName = eventName;
        this.eventVersion = eventVersion;
        this.payload = payload;
    }

    @Override // ix2.AbstractC35734q
    @NotNull
    /* renamed from: a, reason: from getter */
    public Object getPayload() {
        return this.payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VirtualAgentControlInteractionAnalyticEventData)) {
            return false;
        }
        VirtualAgentControlInteractionAnalyticEventData virtualAgentControlInteractionAnalyticEventData = (VirtualAgentControlInteractionAnalyticEventData) other;
        return Intrinsics.m123810e(this.eventName, virtualAgentControlInteractionAnalyticEventData.eventName) && Intrinsics.m123810e(this.eventVersion, virtualAgentControlInteractionAnalyticEventData.eventVersion) && Intrinsics.m123810e(this.payload, virtualAgentControlInteractionAnalyticEventData.payload);
    }

    public int hashCode() {
        return (((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "VirtualAgentControlInteractionAnalyticEventData(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
    }
}
