package v22;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaggageAncillaryDetailsLoadedData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0017\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lv22/c;", "", "", "travellerIdentifier", "", "travellerIndex", "", "Lv22/b;", "ancillaryOptionsList", "errorMessage", "<init>", "(Ljava/lang/String;ILjava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "I", "getTravellerIndex", "Ljava/util/List;", "()Ljava/util/List;", "d", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: v22.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillaryPerTravellerListData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String travellerIdentifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int travellerIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final List<AncillaryOptions> ancillaryOptionsList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    public AncillaryPerTravellerListData(String str, int i14, List<AncillaryOptions> list, String str2) {
        this.travellerIdentifier = str;
        this.travellerIndex = i14;
        this.ancillaryOptionsList = list;
        this.errorMessage = str2;
    }

    /* renamed from: a */
    public final List<AncillaryOptions> m242363a() {
        return this.ancillaryOptionsList;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: c, reason: from getter */
    public final String getTravellerIdentifier() {
        return this.travellerIdentifier;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryPerTravellerListData)) {
            return false;
        }
        AncillaryPerTravellerListData ancillaryPerTravellerListData = (AncillaryPerTravellerListData) other;
        return Intrinsics.m123810e(this.travellerIdentifier, ancillaryPerTravellerListData.travellerIdentifier) && this.travellerIndex == ancillaryPerTravellerListData.travellerIndex && Intrinsics.m123810e(this.ancillaryOptionsList, ancillaryPerTravellerListData.ancillaryOptionsList) && Intrinsics.m123810e(this.errorMessage, ancillaryPerTravellerListData.errorMessage);
    }

    public int hashCode() {
        String str = this.travellerIdentifier;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.travellerIndex)) * 31;
        List<AncillaryOptions> list = this.ancillaryOptionsList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.errorMessage;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "AncillaryPerTravellerListData(travellerIdentifier=" + this.travellerIdentifier + ", travellerIndex=" + this.travellerIndex + ", ancillaryOptionsList=" + this.ancillaryOptionsList + ", errorMessage=" + this.errorMessage + ")";
    }
}
