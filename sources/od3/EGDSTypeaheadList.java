package od3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;

/* compiled from: EGDSTypeaheadList.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJL\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u0019\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b \u0010\u0011¨\u0006$"}, m122960d2 = {"Lod3/d;", "", "", "listTitle", "", "Lod3/e;", "listItems", "", "listItemIcon", "Lpc3/a;", "listItemIconSize", "listItemIconContentDescription", "<init>", "(Ljava/lang/String;Ljava/util/List;ILpc3/a;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;ILpc3/a;Ljava/lang/String;)Lod3/d;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "g", "b", "Ljava/util/List;", PhoneLaunchActivity.TAG, "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "Lpc3/a;", "e", "()Lpc3/a;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: od3.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTypeaheadList {

    /* renamed from: f */
    public static final int f227995f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String listTitle;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSTypeaheadListItem> listItems;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int listItemIcon;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC59867a listItemIconSize;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String listItemIconContentDescription;

    public EGDSTypeaheadList(String str, @NotNull List<EGDSTypeaheadListItem> listItems, int i14, @NotNull EnumC59867a listItemIconSize, String str2) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(listItemIconSize, "listItemIconSize");
        this.listTitle = str;
        this.listItems = listItems;
        this.listItemIcon = i14;
        this.listItemIconSize = listItemIconSize;
        this.listItemIconContentDescription = str2;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSTypeaheadList m179176b(EGDSTypeaheadList eGDSTypeaheadList, String str, List list, int i14, EnumC59867a enumC59867a, String str2, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = eGDSTypeaheadList.listTitle;
        }
        if ((i15 & 2) != 0) {
            list = eGDSTypeaheadList.listItems;
        }
        if ((i15 & 4) != 0) {
            i14 = eGDSTypeaheadList.listItemIcon;
        }
        if ((i15 & 8) != 0) {
            enumC59867a = eGDSTypeaheadList.listItemIconSize;
        }
        if ((i15 & 16) != 0) {
            str2 = eGDSTypeaheadList.listItemIconContentDescription;
        }
        String str3 = str2;
        int i16 = i14;
        return eGDSTypeaheadList.m179177a(str, list, i16, enumC59867a, str3);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSTypeaheadList m179177a(String listTitle, @NotNull List<EGDSTypeaheadListItem> listItems, int listItemIcon, @NotNull EnumC59867a listItemIconSize, String listItemIconContentDescription) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(listItemIconSize, "listItemIconSize");
        return new EGDSTypeaheadList(listTitle, listItems, listItemIcon, listItemIconSize, listItemIconContentDescription);
    }

    /* renamed from: c, reason: from getter */
    public final int getListItemIcon() {
        return this.listItemIcon;
    }

    /* renamed from: d, reason: from getter */
    public final String getListItemIconContentDescription() {
        return this.listItemIconContentDescription;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC59867a getListItemIconSize() {
        return this.listItemIconSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTypeaheadList)) {
            return false;
        }
        EGDSTypeaheadList eGDSTypeaheadList = (EGDSTypeaheadList) other;
        return Intrinsics.m123810e(this.listTitle, eGDSTypeaheadList.listTitle) && Intrinsics.m123810e(this.listItems, eGDSTypeaheadList.listItems) && this.listItemIcon == eGDSTypeaheadList.listItemIcon && this.listItemIconSize == eGDSTypeaheadList.listItemIconSize && Intrinsics.m123810e(this.listItemIconContentDescription, eGDSTypeaheadList.listItemIconContentDescription);
    }

    @NotNull
    /* renamed from: f */
    public final List<EGDSTypeaheadListItem> m179181f() {
        return this.listItems;
    }

    /* renamed from: g, reason: from getter */
    public final String getListTitle() {
        return this.listTitle;
    }

    public int hashCode() {
        String str = this.listTitle;
        int iHashCode = (((((((str == null ? 0 : str.hashCode()) * 31) + this.listItems.hashCode()) * 31) + Integer.hashCode(this.listItemIcon)) * 31) + this.listItemIconSize.hashCode()) * 31;
        String str2 = this.listItemIconContentDescription;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSTypeaheadList(listTitle=" + this.listTitle + ", listItems=" + this.listItems + ", listItemIcon=" + this.listItemIcon + ", listItemIconSize=" + this.listItemIconSize + ", listItemIconContentDescription=" + this.listItemIconContentDescription + ")";
    }

    public /* synthetic */ EGDSTypeaheadList(String str, List list, int i14, EnumC59867a enumC59867a, String str2, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? null : str, list, i14, (i15 & 8) != 0 ? EnumC59867a.f237977h : enumC59867a, (i15 & 16) != 0 ? null : str2);
    }
}
