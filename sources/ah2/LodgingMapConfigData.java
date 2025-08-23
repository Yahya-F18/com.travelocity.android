package ah2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertySummaryConfigData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lah2/k0;", "", "", "showShareIcon", "isCameraMovesAnimated", "isMapOpenedOnSRP", "<init>", "(ZZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ah2.k0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingMapConfigData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean showShareIcon;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isCameraMovesAnimated;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isMapOpenedOnSRP;

    public LodgingMapConfigData() {
        this(false, false, false, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getShowShareIcon() {
        return this.showShareIcon;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getIsCameraMovesAnimated() {
        return this.isCameraMovesAnimated;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsMapOpenedOnSRP() {
        return this.isMapOpenedOnSRP;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingMapConfigData)) {
            return false;
        }
        LodgingMapConfigData lodgingMapConfigData = (LodgingMapConfigData) other;
        return this.showShareIcon == lodgingMapConfigData.showShareIcon && this.isCameraMovesAnimated == lodgingMapConfigData.isCameraMovesAnimated && this.isMapOpenedOnSRP == lodgingMapConfigData.isMapOpenedOnSRP;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.showShareIcon) * 31) + Boolean.hashCode(this.isCameraMovesAnimated)) * 31) + Boolean.hashCode(this.isMapOpenedOnSRP);
    }

    @NotNull
    public String toString() {
        return "LodgingMapConfigData(showShareIcon=" + this.showShareIcon + ", isCameraMovesAnimated=" + this.isCameraMovesAnimated + ", isMapOpenedOnSRP=" + this.isMapOpenedOnSRP + ")";
    }

    public LodgingMapConfigData(boolean z14, boolean z15, boolean z16) {
        this.showShareIcon = z14;
        this.isCameraMovesAnimated = z15;
        this.isMapOpenedOnSRP = z16;
    }

    public /* synthetic */ LodgingMapConfigData(boolean z14, boolean z15, boolean z16, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16);
    }
}
