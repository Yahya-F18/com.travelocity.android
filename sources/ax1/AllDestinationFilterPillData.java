package ax1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yw1.AllDestinationBottomSheetData;

/* compiled from: AllDestinationFilterPillData.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\t2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001f\u001a\u0004\b \u0010!R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b\u0017\u0010\u0010R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b\u001c\u0010$¨\u0006%"}, m122960d2 = {"Lax1/a;", "", "", PillElement.JSON_PROPERTY_LABEL, "iconToken", "Lyw1/a;", "bottomSheetData", "Lke/l;", "selectAnalytics", "", "isSelected", Constants.HOTEL_FILTER_ACCESSIBILITY, "enabled", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lyw1/a;Lke/l;ZLjava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lyw1/a;", "()Lyw1/a;", "Lke/l;", PhoneLaunchActivity.TAG, "()Lke/l;", "Z", "g", "()Z", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ax1.a, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AllDestinationFilterPillData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String iconToken;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AllDestinationBottomSheetData bottomSheetData;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics selectAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean isSelected;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    public AllDestinationFilterPillData(@NotNull String label, String str, @NotNull AllDestinationBottomSheetData bottomSheetData, ClientSideAnalytics clientSideAnalytics, boolean z14, String str2, boolean z15) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(bottomSheetData, "bottomSheetData");
        this.label = label;
        this.iconToken = str;
        this.bottomSheetData = bottomSheetData;
        this.selectAnalytics = clientSideAnalytics;
        this.isSelected = z14;
        this.accessibility = str2;
        this.enabled = z15;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final AllDestinationBottomSheetData getBottomSheetData() {
        return this.bottomSheetData;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: d, reason: from getter */
    public final String getIconToken() {
        return this.iconToken;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AllDestinationFilterPillData)) {
            return false;
        }
        AllDestinationFilterPillData allDestinationFilterPillData = (AllDestinationFilterPillData) other;
        return Intrinsics.m123810e(this.label, allDestinationFilterPillData.label) && Intrinsics.m123810e(this.iconToken, allDestinationFilterPillData.iconToken) && Intrinsics.m123810e(this.bottomSheetData, allDestinationFilterPillData.bottomSheetData) && Intrinsics.m123810e(this.selectAnalytics, allDestinationFilterPillData.selectAnalytics) && this.isSelected == allDestinationFilterPillData.isSelected && Intrinsics.m123810e(this.accessibility, allDestinationFilterPillData.accessibility) && this.enabled == allDestinationFilterPillData.enabled;
    }

    /* renamed from: f, reason: from getter */
    public final ClientSideAnalytics getSelectAnalytics() {
        return this.selectAnalytics;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.iconToken;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.bottomSheetData.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics = this.selectAnalytics;
        int iHashCode3 = (((iHashCode2 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31) + Boolean.hashCode(this.isSelected)) * 31;
        String str2 = this.accessibility;
        return ((iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31) + Boolean.hashCode(this.enabled);
    }

    @NotNull
    public String toString() {
        return "AllDestinationFilterPillData(label=" + this.label + ", iconToken=" + this.iconToken + ", bottomSheetData=" + this.bottomSheetData + ", selectAnalytics=" + this.selectAnalytics + ", isSelected=" + this.isSelected + ", accessibility=" + this.accessibility + ", enabled=" + this.enabled + ")";
    }
}
