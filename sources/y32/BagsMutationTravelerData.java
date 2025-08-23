package y32;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.TravellerAncillarySelectionInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: BagsMutationTravelerData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012.\u0010\u0007\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R?\u0010\u0007\u001a*\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0002j\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004`\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001a\u001a\u0004\b\u0015\u0010\u000e¨\u0006\u001b"}, m122960d2 = {"Ly32/c;", "", "Ljava/util/HashMap;", "", "", "Lmd0/hp3;", "Lkotlin/collections/HashMap;", "selectionInput", "", "selectedOfferToken", "journeyContinuationId", "<init>", "(Ljava/util/HashMap;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/HashMap;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/HashMap;", "b", "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y32.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class BagsMutationTravelerData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final HashMap<Integer, List<TravellerAncillarySelectionInput>> selectionInput;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String selectedOfferToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String journeyContinuationId;

    public BagsMutationTravelerData(@NotNull HashMap<Integer, List<TravellerAncillarySelectionInput>> selectionInput, @NotNull String selectedOfferToken, @NotNull String journeyContinuationId) {
        Intrinsics.checkNotNullParameter(selectionInput, "selectionInput");
        Intrinsics.checkNotNullParameter(selectedOfferToken, "selectedOfferToken");
        Intrinsics.checkNotNullParameter(journeyContinuationId, "journeyContinuationId");
        this.selectionInput = selectionInput;
        this.selectedOfferToken = selectedOfferToken;
        this.journeyContinuationId = journeyContinuationId;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getSelectedOfferToken() {
        return this.selectedOfferToken;
    }

    @NotNull
    /* renamed from: c */
    public final HashMap<Integer, List<TravellerAncillarySelectionInput>> m266787c() {
        return this.selectionInput;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BagsMutationTravelerData)) {
            return false;
        }
        BagsMutationTravelerData bagsMutationTravelerData = (BagsMutationTravelerData) other;
        return Intrinsics.m123810e(this.selectionInput, bagsMutationTravelerData.selectionInput) && Intrinsics.m123810e(this.selectedOfferToken, bagsMutationTravelerData.selectedOfferToken) && Intrinsics.m123810e(this.journeyContinuationId, bagsMutationTravelerData.journeyContinuationId);
    }

    public int hashCode() {
        return (((this.selectionInput.hashCode() * 31) + this.selectedOfferToken.hashCode()) * 31) + this.journeyContinuationId.hashCode();
    }

    @NotNull
    public String toString() {
        return "BagsMutationTravelerData(selectionInput=" + this.selectionInput + ", selectedOfferToken=" + this.selectedOfferToken + ", journeyContinuationId=" + this.journeyContinuationId + ")";
    }
}
