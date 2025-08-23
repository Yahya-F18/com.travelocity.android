package hi1;

import ad3.EGDSRadioButtonAttributes;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferRadioGroupData.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u000f¨\u0006\u001d"}, m122960d2 = {"Lhi1/e1;", "", "", "groupName", "radioHeading", "", "Lad3/a;", "radioList", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getGroupName", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "I", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hi1.e1, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RadioGroupData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String groupName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String radioHeading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSRadioButtonAttributes> radioList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int selectedIndex;

    public RadioGroupData(@NotNull String groupName, String str, @NotNull List<EGDSRadioButtonAttributes> radioList, int i14) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(radioList, "radioList");
        this.groupName = groupName;
        this.radioHeading = str;
        this.radioList = radioList;
        this.selectedIndex = i14;
    }

    /* renamed from: a, reason: from getter */
    public final String getRadioHeading() {
        return this.radioHeading;
    }

    @NotNull
    /* renamed from: b */
    public final List<EGDSRadioButtonAttributes> m95153b() {
        return this.radioList;
    }

    /* renamed from: c, reason: from getter */
    public final int getSelectedIndex() {
        return this.selectedIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadioGroupData)) {
            return false;
        }
        RadioGroupData radioGroupData = (RadioGroupData) other;
        return Intrinsics.m123810e(this.groupName, radioGroupData.groupName) && Intrinsics.m123810e(this.radioHeading, radioGroupData.radioHeading) && Intrinsics.m123810e(this.radioList, radioGroupData.radioList) && this.selectedIndex == radioGroupData.selectedIndex;
    }

    public int hashCode() {
        int iHashCode = this.groupName.hashCode() * 31;
        String str = this.radioHeading;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.radioList.hashCode()) * 31) + Integer.hashCode(this.selectedIndex);
    }

    @NotNull
    public String toString() {
        return "RadioGroupData(groupName=" + this.groupName + ", radioHeading=" + this.radioHeading + ", radioList=" + this.radioList + ", selectedIndex=" + this.selectedIndex + ")";
    }
}
