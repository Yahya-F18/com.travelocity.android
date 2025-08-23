package ce2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;

/* compiled from: NestedListingExpandoCardContainerData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\b\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001a\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lce2/m;", "", "Llq/fi;", "graphic", "", "expandedLabel", "collapsedLabel", "", "isExpandedByDefault", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(Llq/fi;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Llq/fi;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llq/fi;", "b", "Ljava/lang/String;", "d", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ce2.m, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ShoppingListingExpandoCardContainerLayout {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final UIGraphicFragment graphic;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String expandedLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String collapsedLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean isExpandedByDefault;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String subtitle;

    public ShoppingListingExpandoCardContainerLayout(UIGraphicFragment uIGraphicFragment, String str, String str2, Boolean bool, String str3) {
        this.graphic = uIGraphicFragment;
        this.expandedLabel = str;
        this.collapsedLabel = str2;
        this.isExpandedByDefault = bool;
        this.subtitle = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getCollapsedLabel() {
        return this.collapsedLabel;
    }

    /* renamed from: b, reason: from getter */
    public final String getExpandedLabel() {
        return this.expandedLabel;
    }

    /* renamed from: c, reason: from getter */
    public final UIGraphicFragment getGraphic() {
        return this.graphic;
    }

    /* renamed from: d, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingListingExpandoCardContainerLayout)) {
            return false;
        }
        ShoppingListingExpandoCardContainerLayout shoppingListingExpandoCardContainerLayout = (ShoppingListingExpandoCardContainerLayout) other;
        return Intrinsics.m123810e(this.graphic, shoppingListingExpandoCardContainerLayout.graphic) && Intrinsics.m123810e(this.expandedLabel, shoppingListingExpandoCardContainerLayout.expandedLabel) && Intrinsics.m123810e(this.collapsedLabel, shoppingListingExpandoCardContainerLayout.collapsedLabel) && Intrinsics.m123810e(this.isExpandedByDefault, shoppingListingExpandoCardContainerLayout.isExpandedByDefault) && Intrinsics.m123810e(this.subtitle, shoppingListingExpandoCardContainerLayout.subtitle);
    }

    public int hashCode() {
        UIGraphicFragment uIGraphicFragment = this.graphic;
        int iHashCode = (uIGraphicFragment == null ? 0 : uIGraphicFragment.hashCode()) * 31;
        String str = this.expandedLabel;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.collapsedLabel;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isExpandedByDefault;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.subtitle;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingListingExpandoCardContainerLayout(graphic=" + this.graphic + ", expandedLabel=" + this.expandedLabel + ", collapsedLabel=" + this.collapsedLabel + ", isExpandedByDefault=" + this.isExpandedByDefault + ", subtitle=" + this.subtitle + ")";
    }
}
