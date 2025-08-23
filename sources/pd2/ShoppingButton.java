package pd2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xa3;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingFooterActionsData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00072\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\b\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0018\u001a\u0004\b\u001a\u0010\u000f¨\u0006&"}, m122960d2 = {"Lpd2/o;", "Lpd2/b;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionId", "Lmd0/xa3;", "buttonType", "", "isDisabled", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "primary", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/xa3;ZLcom/bex/graphqlmodels/egds/fragment/Icon;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/xa3;", "getButtonType", "()Lmd0/xa3;", "d", "Z", "()Z", "e", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "getIcon", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pd2.o, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class ShoppingButton implements InterfaceC59936b {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String actionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final xa3 buttonType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isDisabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Icon icon;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String primary;

    public ShoppingButton() {
        this(null, null, null, false, null, null, 63, null);
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    /* renamed from: c, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingButton)) {
            return false;
        }
        ShoppingButton shoppingButton = (ShoppingButton) other;
        return Intrinsics.m123810e(this.accessibility, shoppingButton.accessibility) && Intrinsics.m123810e(this.actionId, shoppingButton.actionId) && this.buttonType == shoppingButton.buttonType && this.isDisabled == shoppingButton.isDisabled && Intrinsics.m123810e(this.icon, shoppingButton.icon) && Intrinsics.m123810e(this.primary, shoppingButton.primary);
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.actionId;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.buttonType.hashCode()) * 31) + Boolean.hashCode(this.isDisabled)) * 31;
        Icon icon = this.icon;
        int iHashCode3 = (iHashCode2 + (icon == null ? 0 : icon.hashCode())) * 31;
        String str3 = this.primary;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingButton(accessibility=" + this.accessibility + ", actionId=" + this.actionId + ", buttonType=" + this.buttonType + ", isDisabled=" + this.isDisabled + ", icon=" + this.icon + ", primary=" + this.primary + ")";
    }

    public ShoppingButton(String str, String str2, @NotNull xa3 buttonType, boolean z14, Icon icon, String str3) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.accessibility = str;
        this.actionId = str2;
        this.buttonType = buttonType;
        this.isDisabled = z14;
        this.icon = icon;
        this.primary = str3;
    }

    public /* synthetic */ ShoppingButton(String str, String str2, xa3 xa3Var, boolean z14, Icon icon, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? xa3.f206000g : xa3Var, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? null : icon, (i14 & 32) != 0 ? null : str3);
    }
}
