package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PrimaryGroundTransfersCriteriaInput.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0007\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u0006\u0012\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u0006\u0012\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u0006\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0006\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b \u0010\"R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R%\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00078\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b,\u0010'\u001a\u0004\b,\u0010(R%\u0010\u000f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b-\u0010'\u001a\u0004\b-\u0010(R%\u0010\u0010\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00070\u00068\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b.\u0010(R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00068\u0006¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b/\u0010(R\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00078\u0006¢\u0006\f\n\u0004\b0\u0010*\u001a\u0004\b0\u0010+¨\u00061"}, m122960d2 = {"Lmd0/hw2;", "", "Lmd0/dj2;", "dateRange", "Lmd0/gf1;", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Lma/w0;", "", "Lmd0/hf1;", "journeyCriteria", "Lmd0/if1;", "locations", "Lmd0/kf1;", "pinnedOffers", "", "pinnedProductIds", "selectedOffers", "Lmd0/jc3;", "shoppingPath", "Lmd0/lf1;", "travelerDetails", "<init>", "(Lmd0/dj2;Lmd0/gf1;Lma/w0;Ljava/util/List;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/dj2;", "()Lmd0/dj2;", "b", "Lmd0/gf1;", "()Lmd0/gf1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.hw2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PrimaryGroundTransfersCriteriaInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final OptionalDateTimeRangeInput dateRange;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final gf1 direction;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GroundTransfersJourneyCriteriaInput>> journeyCriteria;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GroundTransfersLocationInput> locations;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> pinnedOffers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<String>> pinnedProductIds;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> selectedOffers;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<jc3> shoppingPath;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GroundTransfersTravelerDetailsInput> travelerDetails;

    /* JADX WARN: Multi-variable type inference failed */
    public PrimaryGroundTransfersCriteriaInput(@NotNull OptionalDateTimeRangeInput dateRange, @NotNull gf1 direction, @NotNull AbstractC46506w0<? extends List<GroundTransfersJourneyCriteriaInput>> journeyCriteria, @NotNull List<GroundTransfersLocationInput> locations, @NotNull AbstractC46506w0<? extends List<GroundTransfersNaturalKeyInput>> pinnedOffers, @NotNull AbstractC46506w0<? extends List<String>> pinnedProductIds, @NotNull AbstractC46506w0<? extends List<GroundTransfersNaturalKeyInput>> selectedOffers, @NotNull AbstractC46506w0<? extends jc3> shoppingPath, @NotNull List<GroundTransfersTravelerDetailsInput> travelerDetails) {
        Intrinsics.checkNotNullParameter(dateRange, "dateRange");
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(journeyCriteria, "journeyCriteria");
        Intrinsics.checkNotNullParameter(locations, "locations");
        Intrinsics.checkNotNullParameter(pinnedOffers, "pinnedOffers");
        Intrinsics.checkNotNullParameter(pinnedProductIds, "pinnedProductIds");
        Intrinsics.checkNotNullParameter(selectedOffers, "selectedOffers");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        Intrinsics.checkNotNullParameter(travelerDetails, "travelerDetails");
        this.dateRange = dateRange;
        this.direction = direction;
        this.journeyCriteria = journeyCriteria;
        this.locations = locations;
        this.pinnedOffers = pinnedOffers;
        this.pinnedProductIds = pinnedProductIds;
        this.selectedOffers = selectedOffers;
        this.shoppingPath = shoppingPath;
        this.travelerDetails = travelerDetails;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final OptionalDateTimeRangeInput getDateRange() {
        return this.dateRange;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final gf1 getDirection() {
        return this.direction;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<List<GroundTransfersJourneyCriteriaInput>> m151290c() {
        return this.journeyCriteria;
    }

    @NotNull
    /* renamed from: d */
    public final List<GroundTransfersLocationInput> m151291d() {
        return this.locations;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> m151292e() {
        return this.pinnedOffers;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryGroundTransfersCriteriaInput)) {
            return false;
        }
        PrimaryGroundTransfersCriteriaInput primaryGroundTransfersCriteriaInput = (PrimaryGroundTransfersCriteriaInput) other;
        return Intrinsics.m123810e(this.dateRange, primaryGroundTransfersCriteriaInput.dateRange) && this.direction == primaryGroundTransfersCriteriaInput.direction && Intrinsics.m123810e(this.journeyCriteria, primaryGroundTransfersCriteriaInput.journeyCriteria) && Intrinsics.m123810e(this.locations, primaryGroundTransfersCriteriaInput.locations) && Intrinsics.m123810e(this.pinnedOffers, primaryGroundTransfersCriteriaInput.pinnedOffers) && Intrinsics.m123810e(this.pinnedProductIds, primaryGroundTransfersCriteriaInput.pinnedProductIds) && Intrinsics.m123810e(this.selectedOffers, primaryGroundTransfersCriteriaInput.selectedOffers) && Intrinsics.m123810e(this.shoppingPath, primaryGroundTransfersCriteriaInput.shoppingPath) && Intrinsics.m123810e(this.travelerDetails, primaryGroundTransfersCriteriaInput.travelerDetails);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<String>> m151293f() {
        return this.pinnedProductIds;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<List<GroundTransfersNaturalKeyInput>> m151294g() {
        return this.selectedOffers;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<jc3> m151295h() {
        return this.shoppingPath;
    }

    public int hashCode() {
        return (((((((((((((((this.dateRange.hashCode() * 31) + this.direction.hashCode()) * 31) + this.journeyCriteria.hashCode()) * 31) + this.locations.hashCode()) * 31) + this.pinnedOffers.hashCode()) * 31) + this.pinnedProductIds.hashCode()) * 31) + this.selectedOffers.hashCode()) * 31) + this.shoppingPath.hashCode()) * 31) + this.travelerDetails.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final List<GroundTransfersTravelerDetailsInput> m151296i() {
        return this.travelerDetails;
    }

    @NotNull
    public String toString() {
        return "PrimaryGroundTransfersCriteriaInput(dateRange=" + this.dateRange + ", direction=" + this.direction + ", journeyCriteria=" + this.journeyCriteria + ", locations=" + this.locations + ", pinnedOffers=" + this.pinnedOffers + ", pinnedProductIds=" + this.pinnedProductIds + ", selectedOffers=" + this.selectedOffers + ", shoppingPath=" + this.shoppingPath + ", travelerDetails=" + this.travelerDetails + ")";
    }

    public /* synthetic */ PrimaryGroundTransfersCriteriaInput(OptionalDateTimeRangeInput optionalDateTimeRangeInput, gf1 gf1Var, AbstractC46506w0 abstractC46506w0, List list, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, List list2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(optionalDateTimeRangeInput, gf1Var, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, list, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, list2);
    }
}
