package ci1;

import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LXOfferComponentResult.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u000eR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\u000eR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u000eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u0010¨\u0006\u001f"}, m122960d2 = {"Lci1/t;", "", "", "groupName", "radioHeading", "", "Lci1/s;", "radioList", "selected", "", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "getSelected", "e", "I", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ci1.t, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class RadioGroupData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String groupName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String radioHeading;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RadioButtonAttributes> radioList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String selected;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int selectedIndex;

    public RadioGroupData(@NotNull String groupName, String str, @NotNull List<RadioButtonAttributes> radioList, String str2, int i14) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(radioList, "radioList");
        this.groupName = groupName;
        this.radioHeading = str;
        this.radioList = radioList;
        this.selected = str2;
        this.selectedIndex = i14;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* renamed from: b, reason: from getter */
    public final String getRadioHeading() {
        return this.radioHeading;
    }

    @NotNull
    /* renamed from: c */
    public final List<RadioButtonAttributes> m33701c() {
        return this.radioList;
    }

    /* renamed from: d, reason: from getter */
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
        return Intrinsics.m123810e(this.groupName, radioGroupData.groupName) && Intrinsics.m123810e(this.radioHeading, radioGroupData.radioHeading) && Intrinsics.m123810e(this.radioList, radioGroupData.radioList) && Intrinsics.m123810e(this.selected, radioGroupData.selected) && this.selectedIndex == radioGroupData.selectedIndex;
    }

    public int hashCode() {
        int iHashCode = this.groupName.hashCode() * 31;
        String str = this.radioHeading;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.radioList.hashCode()) * 31;
        String str2 = this.selected;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Integer.hashCode(this.selectedIndex);
    }

    @NotNull
    public String toString() {
        return "RadioGroupData(groupName=" + this.groupName + ", radioHeading=" + this.radioHeading + ", radioList=" + this.radioList + ", selected=" + this.selected + ", selectedIndex=" + this.selectedIndex + ")";
    }
}
