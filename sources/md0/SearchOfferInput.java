package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchOfferInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R%\u0010\u0005\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lmd0/t83;", "", "Lma/w0;", "", "Lmd0/t93;", "offerDetails", "Lmd0/u83;", "offerPrice", "", "ratePlanId", "roomTypeId", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.t83, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SearchOfferInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<SelectedValueInput>> offerDetails;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<SearchOfferPriceInput> offerPrice;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> ratePlanId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> roomTypeId;

    public SearchOfferInput() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<List<SelectedValueInput>> m158465a() {
        return this.offerDetails;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<SearchOfferPriceInput> m158466b() {
        return this.offerPrice;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m158467c() {
        return this.ratePlanId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m158468d() {
        return this.roomTypeId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchOfferInput)) {
            return false;
        }
        SearchOfferInput searchOfferInput = (SearchOfferInput) other;
        return Intrinsics.m123810e(this.offerDetails, searchOfferInput.offerDetails) && Intrinsics.m123810e(this.offerPrice, searchOfferInput.offerPrice) && Intrinsics.m123810e(this.ratePlanId, searchOfferInput.ratePlanId) && Intrinsics.m123810e(this.roomTypeId, searchOfferInput.roomTypeId);
    }

    public int hashCode() {
        return (((((this.offerDetails.hashCode() * 31) + this.offerPrice.hashCode()) * 31) + this.ratePlanId.hashCode()) * 31) + this.roomTypeId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchOfferInput(offerDetails=" + this.offerDetails + ", offerPrice=" + this.offerPrice + ", ratePlanId=" + this.ratePlanId + ", roomTypeId=" + this.roomTypeId + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SearchOfferInput(@NotNull AbstractC46506w0<? extends List<SelectedValueInput>> offerDetails, @NotNull AbstractC46506w0<SearchOfferPriceInput> offerPrice, @NotNull AbstractC46506w0<String> ratePlanId, @NotNull AbstractC46506w0<String> roomTypeId) {
        Intrinsics.checkNotNullParameter(offerDetails, "offerDetails");
        Intrinsics.checkNotNullParameter(offerPrice, "offerPrice");
        Intrinsics.checkNotNullParameter(ratePlanId, "ratePlanId");
        Intrinsics.checkNotNullParameter(roomTypeId, "roomTypeId");
        this.offerDetails = offerDetails;
        this.offerPrice = offerPrice;
        this.ratePlanId = ratePlanId;
        this.roomTypeId = roomTypeId;
    }

    public /* synthetic */ SearchOfferInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
