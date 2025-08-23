package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFlexContainerItem.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u0018\u0010(¨\u0006)"}, m122960d2 = {"Ls30/ia;", "Lma/m0;", "", "__typename", "", LayoutFlexItemElement.JSON_PROPERTY_GROW, "Ls30/d3;", "tripsButton", "Ls30/u2;", "tripsAvatarGroup", "Ls30/g9;", "tripsEmbeddedContentCard", "<init>", "(Ljava/lang/String;Ljava/lang/Double;Ls30/d3;Ls30/u2;Ls30/g9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/lang/Double;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Double;", PhoneLaunchActivity.TAG, "Ls30/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/d3;", "g", "Ls30/u2;", "b", "()Ls30/u2;", "h", "Ls30/g9;", "()Ls30/g9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ia, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsFlexContainerItem implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Double grow;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsButton tripsButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsAvatarGroup tripsAvatarGroup;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final TripsEmbeddedContentCard tripsEmbeddedContentCard;

    public TripsFlexContainerItem(@NotNull String __typename, Double d14, TripsButton tripsButton, TripsAvatarGroup tripsAvatarGroup, TripsEmbeddedContentCard tripsEmbeddedContentCard) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.grow = d14;
        this.tripsButton = tripsButton;
        this.tripsAvatarGroup = tripsAvatarGroup;
        this.tripsEmbeddedContentCard = tripsEmbeddedContentCard;
    }

    /* renamed from: a, reason: from getter */
    public final Double getGrow() {
        return this.grow;
    }

    /* renamed from: b, reason: from getter */
    public final TripsAvatarGroup getTripsAvatarGroup() {
        return this.tripsAvatarGroup;
    }

    /* renamed from: c, reason: from getter */
    public final TripsButton getTripsButton() {
        return this.tripsButton;
    }

    /* renamed from: d, reason: from getter */
    public final TripsEmbeddedContentCard getTripsEmbeddedContentCard() {
        return this.tripsEmbeddedContentCard;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFlexContainerItem)) {
            return false;
        }
        TripsFlexContainerItem tripsFlexContainerItem = (TripsFlexContainerItem) other;
        return Intrinsics.m123810e(this.__typename, tripsFlexContainerItem.__typename) && Intrinsics.m123810e(this.grow, tripsFlexContainerItem.grow) && Intrinsics.m123810e(this.tripsButton, tripsFlexContainerItem.tripsButton) && Intrinsics.m123810e(this.tripsAvatarGroup, tripsFlexContainerItem.tripsAvatarGroup) && Intrinsics.m123810e(this.tripsEmbeddedContentCard, tripsFlexContainerItem.tripsEmbeddedContentCard);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        Double d14 = this.grow;
        int iHashCode2 = (iHashCode + (d14 == null ? 0 : d14.hashCode())) * 31;
        TripsButton tripsButton = this.tripsButton;
        int iHashCode3 = (iHashCode2 + (tripsButton == null ? 0 : tripsButton.hashCode())) * 31;
        TripsAvatarGroup tripsAvatarGroup = this.tripsAvatarGroup;
        int iHashCode4 = (iHashCode3 + (tripsAvatarGroup == null ? 0 : tripsAvatarGroup.hashCode())) * 31;
        TripsEmbeddedContentCard tripsEmbeddedContentCard = this.tripsEmbeddedContentCard;
        return iHashCode4 + (tripsEmbeddedContentCard != null ? tripsEmbeddedContentCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsFlexContainerItem(__typename=" + this.__typename + ", grow=" + this.grow + ", tripsButton=" + this.tripsButton + ", tripsAvatarGroup=" + this.tripsAvatarGroup + ", tripsEmbeddedContentCard=" + this.tripsEmbeddedContentCard + ")";
    }
}
