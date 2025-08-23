package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravellerAncillarySelectionInput.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lmd0/hp3;", "", "", "", "ancillaryTokens", "", "travelerIndex", "<init>", "(Ljava/util/List;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "I", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.hp3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class TravellerAncillarySelectionInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> ancillaryTokens;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int travelerIndex;

    public TravellerAncillarySelectionInput(@NotNull List<String> ancillaryTokens, int i14) {
        Intrinsics.checkNotNullParameter(ancillaryTokens, "ancillaryTokens");
        this.ancillaryTokens = ancillaryTokens;
        this.travelerIndex = i14;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m151183a() {
        return this.ancillaryTokens;
    }

    /* renamed from: b, reason: from getter */
    public final int getTravelerIndex() {
        return this.travelerIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravellerAncillarySelectionInput)) {
            return false;
        }
        TravellerAncillarySelectionInput travellerAncillarySelectionInput = (TravellerAncillarySelectionInput) other;
        return Intrinsics.m123810e(this.ancillaryTokens, travellerAncillarySelectionInput.ancillaryTokens) && this.travelerIndex == travellerAncillarySelectionInput.travelerIndex;
    }

    public int hashCode() {
        return (this.ancillaryTokens.hashCode() * 31) + Integer.hashCode(this.travelerIndex);
    }

    @NotNull
    public String toString() {
        return "TravellerAncillarySelectionInput(ancillaryTokens=" + this.ancillaryTokens + ", travelerIndex=" + this.travelerIndex + ")";
    }
}
