package ui2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OffersInquiry.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0013\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lui2/l0;", "", "", "propertyID", "", "showInquiryViewWithoutClicking", "regionId", "<init>", "(Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "inquiry_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ui2.l0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class OffersInquiryDataProvider {

    /* renamed from: d */
    public static final int f306791d = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String propertyID;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean showInquiryViewWithoutClicking;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String regionId;

    public OffersInquiryDataProvider(@NotNull String propertyID, boolean z14, String str) {
        Intrinsics.checkNotNullParameter(propertyID, "propertyID");
        this.propertyID = propertyID;
        this.showInquiryViewWithoutClicking = z14;
        this.regionId = str;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPropertyID() {
        return this.propertyID;
    }

    /* renamed from: b, reason: from getter */
    public final String getRegionId() {
        return this.regionId;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getShowInquiryViewWithoutClicking() {
        return this.showInquiryViewWithoutClicking;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OffersInquiryDataProvider)) {
            return false;
        }
        OffersInquiryDataProvider offersInquiryDataProvider = (OffersInquiryDataProvider) other;
        return Intrinsics.m123810e(this.propertyID, offersInquiryDataProvider.propertyID) && this.showInquiryViewWithoutClicking == offersInquiryDataProvider.showInquiryViewWithoutClicking && Intrinsics.m123810e(this.regionId, offersInquiryDataProvider.regionId);
    }

    public int hashCode() {
        int iHashCode = ((this.propertyID.hashCode() * 31) + Boolean.hashCode(this.showInquiryViewWithoutClicking)) * 31;
        String str = this.regionId;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "OffersInquiryDataProvider(propertyID=" + this.propertyID + ", showInquiryViewWithoutClicking=" + this.showInquiryViewWithoutClicking + ", regionId=" + this.regionId + ")";
    }

    public /* synthetic */ OffersInquiryDataProvider(String str, boolean z14, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : str2);
    }
}
