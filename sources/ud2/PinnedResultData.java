package ud2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: UisPrimeData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lud2/g;", "", "", "pinnedResult", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getPinnedResult", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ud2.g, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PinnedResultData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("pinnedResult")
    public final boolean pinnedResult;

    public PinnedResultData(boolean z14) {
        this.pinnedResult = z14;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PinnedResultData) && this.pinnedResult == ((PinnedResultData) other).pinnedResult;
    }

    public int hashCode() {
        return Boolean.hashCode(this.pinnedResult);
    }

    @NotNull
    public String toString() {
        return "PinnedResultData(pinnedResult=" + this.pinnedResult + ")";
    }
}
