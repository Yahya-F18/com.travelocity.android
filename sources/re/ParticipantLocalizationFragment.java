package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ParticipantLocalizationFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b \u0010\r¨\u0006!"}, m122960d2 = {"Lre/pa0;", "Lma/m0;", "", "outboundMessageContextAccessibilityLabel", "typeSupplier", "typeHumanAgent", "typeTraveler", "typeVirtualAgent", "eventJoined", "eventLeft", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "g", "h", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "j", "b", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.pa0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ParticipantLocalizationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String outboundMessageContextAccessibilityLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typeSupplier;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typeHumanAgent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typeTraveler;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typeVirtualAgent;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventJoined;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventLeft;

    public ParticipantLocalizationFragment(@NotNull String outboundMessageContextAccessibilityLabel, @NotNull String typeSupplier, @NotNull String typeHumanAgent, @NotNull String typeTraveler, @NotNull String typeVirtualAgent, @NotNull String eventJoined, @NotNull String eventLeft) {
        Intrinsics.checkNotNullParameter(outboundMessageContextAccessibilityLabel, "outboundMessageContextAccessibilityLabel");
        Intrinsics.checkNotNullParameter(typeSupplier, "typeSupplier");
        Intrinsics.checkNotNullParameter(typeHumanAgent, "typeHumanAgent");
        Intrinsics.checkNotNullParameter(typeTraveler, "typeTraveler");
        Intrinsics.checkNotNullParameter(typeVirtualAgent, "typeVirtualAgent");
        Intrinsics.checkNotNullParameter(eventJoined, "eventJoined");
        Intrinsics.checkNotNullParameter(eventLeft, "eventLeft");
        this.outboundMessageContextAccessibilityLabel = outboundMessageContextAccessibilityLabel;
        this.typeSupplier = typeSupplier;
        this.typeHumanAgent = typeHumanAgent;
        this.typeTraveler = typeTraveler;
        this.typeVirtualAgent = typeVirtualAgent;
        this.eventJoined = eventJoined;
        this.eventLeft = eventLeft;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getEventJoined() {
        return this.eventJoined;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getEventLeft() {
        return this.eventLeft;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getOutboundMessageContextAccessibilityLabel() {
        return this.outboundMessageContextAccessibilityLabel;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTypeHumanAgent() {
        return this.typeHumanAgent;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getTypeSupplier() {
        return this.typeSupplier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ParticipantLocalizationFragment)) {
            return false;
        }
        ParticipantLocalizationFragment participantLocalizationFragment = (ParticipantLocalizationFragment) other;
        return Intrinsics.m123810e(this.outboundMessageContextAccessibilityLabel, participantLocalizationFragment.outboundMessageContextAccessibilityLabel) && Intrinsics.m123810e(this.typeSupplier, participantLocalizationFragment.typeSupplier) && Intrinsics.m123810e(this.typeHumanAgent, participantLocalizationFragment.typeHumanAgent) && Intrinsics.m123810e(this.typeTraveler, participantLocalizationFragment.typeTraveler) && Intrinsics.m123810e(this.typeVirtualAgent, participantLocalizationFragment.typeVirtualAgent) && Intrinsics.m123810e(this.eventJoined, participantLocalizationFragment.eventJoined) && Intrinsics.m123810e(this.eventLeft, participantLocalizationFragment.eventLeft);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getTypeTraveler() {
        return this.typeTraveler;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getTypeVirtualAgent() {
        return this.typeVirtualAgent;
    }

    public int hashCode() {
        return (((((((((((this.outboundMessageContextAccessibilityLabel.hashCode() * 31) + this.typeSupplier.hashCode()) * 31) + this.typeHumanAgent.hashCode()) * 31) + this.typeTraveler.hashCode()) * 31) + this.typeVirtualAgent.hashCode()) * 31) + this.eventJoined.hashCode()) * 31) + this.eventLeft.hashCode();
    }

    @NotNull
    public String toString() {
        return "ParticipantLocalizationFragment(outboundMessageContextAccessibilityLabel=" + this.outboundMessageContextAccessibilityLabel + ", typeSupplier=" + this.typeSupplier + ", typeHumanAgent=" + this.typeHumanAgent + ", typeTraveler=" + this.typeTraveler + ", typeVirtualAgent=" + this.typeVirtualAgent + ", eventJoined=" + this.eventJoined + ", eventLeft=" + this.eventLeft + ")";
    }
}
