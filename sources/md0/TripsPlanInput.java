package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsPlanInput.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010\u0014R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001d\u001a\u0004\b!\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001d\u001a\u0004\b\"\u0010\u001eR\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001d\u001a\u0004\b#\u0010\u001eR\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b$\u0010\u001eR\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b%\u0010\u001e¨\u0006&"}, m122960d2 = {"Lmd0/gz3;", "", "Lma/w0;", "Lmd0/m04;", C20314k.a.f69536h, "", "itemId", "Lmd0/zl2;", "pageLocation", "Lmd0/qz3;", "productSearchCriteria", "Lmd0/hz3;", "source", "Lmd0/z14;", "subscriptionAttributes", "Lmd0/ir3;", "tripItem", "<init>", "(Lma/w0;Ljava/lang/String;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gz3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TripsPlanInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsSaveItemAttributesInput> attributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<zl2> pageLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsProductSearchCriteriaInput> productSearchCriteria;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<hz3> source;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripsSubscriptionAttributesInput> subscriptionAttributes;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<TripItemInput> tripItem;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsPlanInput(@NotNull AbstractC46506w0<TripsSaveItemAttributesInput> attributes, @NotNull String itemId, @NotNull AbstractC46506w0<? extends zl2> pageLocation, @NotNull AbstractC46506w0<TripsProductSearchCriteriaInput> productSearchCriteria, @NotNull AbstractC46506w0<? extends hz3> source, @NotNull AbstractC46506w0<TripsSubscriptionAttributesInput> subscriptionAttributes, @NotNull AbstractC46506w0<TripItemInput> tripItem) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(productSearchCriteria, "productSearchCriteria");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(subscriptionAttributes, "subscriptionAttributes");
        Intrinsics.checkNotNullParameter(tripItem, "tripItem");
        this.attributes = attributes;
        this.itemId = itemId;
        this.pageLocation = pageLocation;
        this.productSearchCriteria = productSearchCriteria;
        this.source = source;
        this.subscriptionAttributes = subscriptionAttributes;
        this.tripItem = tripItem;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<TripsSaveItemAttributesInput> m150799a() {
        return this.attributes;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<zl2> m150801c() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<TripsProductSearchCriteriaInput> m150802d() {
        return this.productSearchCriteria;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<hz3> m150803e() {
        return this.source;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPlanInput)) {
            return false;
        }
        TripsPlanInput tripsPlanInput = (TripsPlanInput) other;
        return Intrinsics.m123810e(this.attributes, tripsPlanInput.attributes) && Intrinsics.m123810e(this.itemId, tripsPlanInput.itemId) && Intrinsics.m123810e(this.pageLocation, tripsPlanInput.pageLocation) && Intrinsics.m123810e(this.productSearchCriteria, tripsPlanInput.productSearchCriteria) && Intrinsics.m123810e(this.source, tripsPlanInput.source) && Intrinsics.m123810e(this.subscriptionAttributes, tripsPlanInput.subscriptionAttributes) && Intrinsics.m123810e(this.tripItem, tripsPlanInput.tripItem);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<TripsSubscriptionAttributesInput> m150804f() {
        return this.subscriptionAttributes;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<TripItemInput> m150805g() {
        return this.tripItem;
    }

    public int hashCode() {
        return (((((((((((this.attributes.hashCode() * 31) + this.itemId.hashCode()) * 31) + this.pageLocation.hashCode()) * 31) + this.productSearchCriteria.hashCode()) * 31) + this.source.hashCode()) * 31) + this.subscriptionAttributes.hashCode()) * 31) + this.tripItem.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsPlanInput(attributes=" + this.attributes + ", itemId=" + this.itemId + ", pageLocation=" + this.pageLocation + ", productSearchCriteria=" + this.productSearchCriteria + ", source=" + this.source + ", subscriptionAttributes=" + this.subscriptionAttributes + ", tripItem=" + this.tripItem + ")";
    }

    public /* synthetic */ TripsPlanInput(AbstractC46506w0 abstractC46506w0, String str, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06);
    }
}
