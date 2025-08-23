package ef3;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pc3.EnumC59867a;

/* compiled from: EGDSTeamTypeaheadCustomList.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013BC\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0012\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b\u001d\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b!\u0010\u0016R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b*\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001e\u001a\u0004\b+\u0010\u0016R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b'\u0010,\u001a\u0004\b%\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b+\u0010.\u001a\u0004\b)\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010\u001e\u001a\u0004\b \u0010\u0016¨\u00061"}, m122960d2 = {"Lef3/e;", "Lef3/c;", "", TextNodeElement.JSON_PROPERTY_TEXT, "subtext", "", "hasDeleteButton", "deleteButtonDescription", "", "Lef3/g;", "nestedListItems", "itemDescription", "url", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "Lpc3/a;", "iconSize", "contentDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lpc3/a;Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "d", "()Z", "e", "Ljava/util/List;", "h", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "g", "i", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "Lpc3/a;", "()Lpc3/a;", "j", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ef3.e, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class EGDSTeamTypeaheadCustomListItem implements InterfaceC24699c {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasDeleteButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String deleteButtonDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<EGDSTeamTypeaheadCustomNestedListItem> nestedListItems;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String itemDescription;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String url;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Integer iconId;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final EnumC59867a iconSize;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    public EGDSTeamTypeaheadCustomListItem(@NotNull String text, String str, boolean z14, String str2, @NotNull List<EGDSTeamTypeaheadCustomNestedListItem> nestedListItems, String str3, String str4, Integer num, EnumC59867a enumC59867a, String str5) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(nestedListItems, "nestedListItems");
        this.text = text;
        this.subtext = str;
        this.hasDeleteButton = z14;
        this.deleteButtonDescription = str2;
        this.nestedListItems = nestedListItems;
        this.itemDescription = str3;
        this.url = str4;
        this.iconId = num;
        this.iconSize = enumC59867a;
        this.contentDescription = str5;
    }

    @Override // ef3.InterfaceC24699c
    /* renamed from: a, reason: from getter */
    public String getSubtext() {
        return this.subtext;
    }

    /* renamed from: b, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    /* renamed from: c, reason: from getter */
    public String getDeleteButtonDescription() {
        return this.deleteButtonDescription;
    }

    /* renamed from: d, reason: from getter */
    public boolean getHasDeleteButton() {
        return this.hasDeleteButton;
    }

    /* renamed from: e, reason: from getter */
    public final Integer getIconId() {
        return this.iconId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamTypeaheadCustomListItem)) {
            return false;
        }
        EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem = (EGDSTeamTypeaheadCustomListItem) other;
        return Intrinsics.m123810e(this.text, eGDSTeamTypeaheadCustomListItem.text) && Intrinsics.m123810e(this.subtext, eGDSTeamTypeaheadCustomListItem.subtext) && this.hasDeleteButton == eGDSTeamTypeaheadCustomListItem.hasDeleteButton && Intrinsics.m123810e(this.deleteButtonDescription, eGDSTeamTypeaheadCustomListItem.deleteButtonDescription) && Intrinsics.m123810e(this.nestedListItems, eGDSTeamTypeaheadCustomListItem.nestedListItems) && Intrinsics.m123810e(this.itemDescription, eGDSTeamTypeaheadCustomListItem.itemDescription) && Intrinsics.m123810e(this.url, eGDSTeamTypeaheadCustomListItem.url) && Intrinsics.m123810e(this.iconId, eGDSTeamTypeaheadCustomListItem.iconId) && this.iconSize == eGDSTeamTypeaheadCustomListItem.iconSize && Intrinsics.m123810e(this.contentDescription, eGDSTeamTypeaheadCustomListItem.contentDescription);
    }

    /* renamed from: f, reason: from getter */
    public final EnumC59867a getIconSize() {
        return this.iconSize;
    }

    /* renamed from: g, reason: from getter */
    public final String getItemDescription() {
        return this.itemDescription;
    }

    @Override // ef3.InterfaceC24699c
    @NotNull
    public String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: h */
    public final List<EGDSTeamTypeaheadCustomNestedListItem> m73065h() {
        return this.nestedListItems;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.subtext;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.hasDeleteButton)) * 31;
        String str2 = this.deleteButtonDescription;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.nestedListItems.hashCode()) * 31;
        String str3 = this.itemDescription;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.url;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.iconId;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        EnumC59867a enumC59867a = this.iconSize;
        int iHashCode7 = (iHashCode6 + (enumC59867a == null ? 0 : enumC59867a.hashCode())) * 31;
        String str5 = this.contentDescription;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public String toString() {
        return "EGDSTeamTypeaheadCustomListItem(text=" + this.text + ", subtext=" + this.subtext + ", hasDeleteButton=" + this.hasDeleteButton + ", deleteButtonDescription=" + this.deleteButtonDescription + ", nestedListItems=" + this.nestedListItems + ", itemDescription=" + this.itemDescription + ", url=" + this.url + ", iconId=" + this.iconId + ", iconSize=" + this.iconSize + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ EGDSTeamTypeaheadCustomListItem(String str, String str2, boolean z14, String str3, List list, String str4, String str5, Integer num, EnumC59867a enumC59867a, String str6, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? C41063f.m123527n() : list, (i14 & 32) != 0 ? null : str4, (i14 & 64) != 0 ? null : str5, (i14 & 128) != 0 ? null : num, (i14 & 256) != 0 ? null : enumC59867a, (i14 & 512) != 0 ? null : str6);
    }

    public /* synthetic */ EGDSTeamTypeaheadCustomListItem(String str, String str2, boolean z14, String str3, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? C41063f.m123527n() : list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EGDSTeamTypeaheadCustomListItem(@NotNull String text, String str, boolean z14, String str2, @NotNull List<EGDSTeamTypeaheadCustomNestedListItem> nestedListItems) {
        this(text, str, z14, str2, nestedListItems, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(nestedListItems, "nestedListItems");
    }
}
