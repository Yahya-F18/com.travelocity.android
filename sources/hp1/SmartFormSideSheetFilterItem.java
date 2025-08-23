package hp1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AnalyticsDataAndConstants.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lhp1/e;", "", "", "filterId", "filterCategory", "filterValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp1.e, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class SmartFormSideSheetFilterItem {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String filterId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String filterCategory;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String filterValue;

    public SmartFormSideSheetFilterItem() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getFilterCategory() {
        return this.filterCategory;
    }

    /* renamed from: b, reason: from getter */
    public final String getFilterId() {
        return this.filterId;
    }

    /* renamed from: c, reason: from getter */
    public final String getFilterValue() {
        return this.filterValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormSideSheetFilterItem)) {
            return false;
        }
        SmartFormSideSheetFilterItem smartFormSideSheetFilterItem = (SmartFormSideSheetFilterItem) other;
        return Intrinsics.m123810e(this.filterId, smartFormSideSheetFilterItem.filterId) && Intrinsics.m123810e(this.filterCategory, smartFormSideSheetFilterItem.filterCategory) && Intrinsics.m123810e(this.filterValue, smartFormSideSheetFilterItem.filterValue);
    }

    public int hashCode() {
        String str = this.filterId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.filterCategory;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.filterValue;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SmartFormSideSheetFilterItem(filterId=" + this.filterId + ", filterCategory=" + this.filterCategory + ", filterValue=" + this.filterValue + ")";
    }

    public SmartFormSideSheetFilterItem(String str, String str2, String str3) {
        this.filterId = str;
        this.filterCategory = str2;
        this.filterValue = str3;
    }

    public /* synthetic */ SmartFormSideSheetFilterItem(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3);
    }
}
