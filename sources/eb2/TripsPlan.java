package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kb2.AbstractC39099o1;
import kb2.EnumC39121w;
import kb2.TripItem;
import kb2.TripsSubscriptionAttributesData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsAction.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$¨\u0006%"}, m122960d2 = {"Leb2/l0;", "", "Lkb2/o1;", C20314k.a.f69536h, "", "itemId", "Lkb2/w;", "pageLocation", "Lkb2/c2;", "subscriptionAttributes", "Lkb2/h0;", "tripItem", "<init>", "(Lkb2/o1;Ljava/lang/String;Lkb2/w;Lkb2/c2;Lkb2/h0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkb2/o1;", "()Lkb2/o1;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkb2/w;", "()Lkb2/w;", "d", "Lkb2/c2;", "()Lkb2/c2;", "e", "Lkb2/h0;", "()Lkb2/h0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.l0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsPlan {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final AbstractC39099o1 attributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final EnumC39121w pageLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final TripsSubscriptionAttributesData subscriptionAttributes;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripItem tripItem;

    public TripsPlan(AbstractC39099o1 abstractC39099o1, @NotNull String itemId, EnumC39121w enumC39121w, TripsSubscriptionAttributesData tripsSubscriptionAttributesData, TripItem tripItem) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.attributes = abstractC39099o1;
        this.itemId = itemId;
        this.pageLocation = enumC39121w;
        this.subscriptionAttributes = tripsSubscriptionAttributesData;
        this.tripItem = tripItem;
    }

    /* renamed from: a, reason: from getter */
    public final AbstractC39099o1 getAttributes() {
        return this.attributes;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* renamed from: c, reason: from getter */
    public final EnumC39121w getPageLocation() {
        return this.pageLocation;
    }

    /* renamed from: d, reason: from getter */
    public final TripsSubscriptionAttributesData getSubscriptionAttributes() {
        return this.subscriptionAttributes;
    }

    /* renamed from: e, reason: from getter */
    public final TripItem getTripItem() {
        return this.tripItem;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPlan)) {
            return false;
        }
        TripsPlan tripsPlan = (TripsPlan) other;
        return Intrinsics.m123810e(this.attributes, tripsPlan.attributes) && Intrinsics.m123810e(this.itemId, tripsPlan.itemId) && this.pageLocation == tripsPlan.pageLocation && Intrinsics.m123810e(this.subscriptionAttributes, tripsPlan.subscriptionAttributes) && Intrinsics.m123810e(this.tripItem, tripsPlan.tripItem);
    }

    public int hashCode() {
        AbstractC39099o1 abstractC39099o1 = this.attributes;
        int iHashCode = (((abstractC39099o1 == null ? 0 : abstractC39099o1.hashCode()) * 31) + this.itemId.hashCode()) * 31;
        EnumC39121w enumC39121w = this.pageLocation;
        int iHashCode2 = (iHashCode + (enumC39121w == null ? 0 : enumC39121w.hashCode())) * 31;
        TripsSubscriptionAttributesData tripsSubscriptionAttributesData = this.subscriptionAttributes;
        int iHashCode3 = (iHashCode2 + (tripsSubscriptionAttributesData == null ? 0 : tripsSubscriptionAttributesData.hashCode())) * 31;
        TripItem tripItem = this.tripItem;
        return iHashCode3 + (tripItem != null ? tripItem.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsPlan(attributes=" + this.attributes + ", itemId=" + this.itemId + ", pageLocation=" + this.pageLocation + ", subscriptionAttributes=" + this.subscriptionAttributes + ", tripItem=" + this.tripItem + ")";
    }
}
