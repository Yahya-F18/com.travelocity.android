package kotlin;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationItemsGroup.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0081\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J|\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u00052\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010 \u001a\u0004\b\u001f\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b*\u0010)R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010 \u001a\u0004\b&\u0010\u0017R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b(\u00102\u001a\u0004\b.\u00103¨\u00064"}, m122960d2 = {"Lfp2/d0;", "Lfp2/j;", "", TextNodeElement.JSON_PROPERTY_TEXT, "subtext", "", "hasRemoveButton", "Lfp2/b;", "removeIconData", "iconData", "Lfp2/c;", "imageData", "description", "", "Lfp2/w1;", "subItems", "Lfp2/d;", "link", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLfp2/b;Lfp2/b;Lfp2/c;Ljava/lang/String;Ljava/util/List;Lfp2/d;)V", "b", "(Ljava/lang/String;Ljava/lang/String;ZLfp2/b;Lfp2/b;Lfp2/c;Ljava/lang/String;Ljava/util/List;Lfp2/d;)Lfp2/d0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "e", "()Z", "d", "Lfp2/b;", "i", "()Lfp2/b;", PhoneLaunchActivity.TAG, "Lfp2/c;", "g", "()Lfp2/c;", "h", "Ljava/util/List;", "j", "()Ljava/util/List;", "Lfp2/d;", "()Lfp2/d;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.d0, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SearchLocationItem implements InterfaceC27756j {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasRemoveButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final IconData removeIconData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final IconData iconData;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final ImageData imageData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<SearchLocationSubItem> subItems;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LinkData link;

    public SearchLocationItem(@NotNull String text, String str, boolean z14, IconData iconData, IconData iconData2, ImageData imageData, String str2, @NotNull List<SearchLocationSubItem> subItems, LinkData linkData) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(subItems, "subItems");
        this.text = text;
        this.subtext = str;
        this.hasRemoveButton = z14;
        this.removeIconData = iconData;
        this.iconData = iconData2;
        this.imageData = imageData;
        this.description = str2;
        this.subItems = subItems;
        this.link = linkData;
    }

    /* renamed from: c */
    public static /* synthetic */ SearchLocationItem m82666c(SearchLocationItem searchLocationItem, String str, String str2, boolean z14, IconData iconData, IconData iconData2, ImageData imageData, String str3, List list, LinkData linkData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchLocationItem.text;
        }
        if ((i14 & 2) != 0) {
            str2 = searchLocationItem.subtext;
        }
        if ((i14 & 4) != 0) {
            z14 = searchLocationItem.hasRemoveButton;
        }
        if ((i14 & 8) != 0) {
            iconData = searchLocationItem.removeIconData;
        }
        if ((i14 & 16) != 0) {
            iconData2 = searchLocationItem.iconData;
        }
        if ((i14 & 32) != 0) {
            imageData = searchLocationItem.imageData;
        }
        if ((i14 & 64) != 0) {
            str3 = searchLocationItem.description;
        }
        if ((i14 & 128) != 0) {
            list = searchLocationItem.subItems;
        }
        if ((i14 & 256) != 0) {
            linkData = searchLocationItem.link;
        }
        List list2 = list;
        LinkData linkData2 = linkData;
        ImageData imageData2 = imageData;
        String str4 = str3;
        IconData iconData3 = iconData2;
        boolean z15 = z14;
        return searchLocationItem.m82668b(str, str2, z15, iconData, iconData3, imageData2, str4, list2, linkData2);
    }

    @Override // kotlin.InterfaceC27756j
    /* renamed from: a, reason: from getter */
    public String getSubtext() {
        return this.subtext;
    }

    @NotNull
    /* renamed from: b */
    public final SearchLocationItem m82668b(@NotNull String text, String subtext, boolean hasRemoveButton, IconData removeIconData, IconData iconData, ImageData imageData, String description, @NotNull List<SearchLocationSubItem> subItems, LinkData link) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(subItems, "subItems");
        return new SearchLocationItem(text, subtext, hasRemoveButton, removeIconData, iconData, imageData, description, subItems, link);
    }

    /* renamed from: d, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: e, reason: from getter */
    public boolean getHasRemoveButton() {
        return this.hasRemoveButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationItem)) {
            return false;
        }
        SearchLocationItem searchLocationItem = (SearchLocationItem) other;
        return Intrinsics.m123810e(this.text, searchLocationItem.text) && Intrinsics.m123810e(this.subtext, searchLocationItem.subtext) && this.hasRemoveButton == searchLocationItem.hasRemoveButton && Intrinsics.m123810e(this.removeIconData, searchLocationItem.removeIconData) && Intrinsics.m123810e(this.iconData, searchLocationItem.iconData) && Intrinsics.m123810e(this.imageData, searchLocationItem.imageData) && Intrinsics.m123810e(this.description, searchLocationItem.description) && Intrinsics.m123810e(this.subItems, searchLocationItem.subItems) && Intrinsics.m123810e(this.link, searchLocationItem.link);
    }

    /* renamed from: f, reason: from getter */
    public final IconData getIconData() {
        return this.iconData;
    }

    /* renamed from: g, reason: from getter */
    public final ImageData getImageData() {
        return this.imageData;
    }

    @Override // kotlin.InterfaceC27756j
    @NotNull
    public String getText() {
        return this.text;
    }

    /* renamed from: h, reason: from getter */
    public final LinkData getLink() {
        return this.link;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.subtext;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.hasRemoveButton)) * 31;
        IconData iconData = this.removeIconData;
        int iHashCode3 = (iHashCode2 + (iconData == null ? 0 : iconData.hashCode())) * 31;
        IconData iconData2 = this.iconData;
        int iHashCode4 = (iHashCode3 + (iconData2 == null ? 0 : iconData2.hashCode())) * 31;
        ImageData imageData = this.imageData;
        int iHashCode5 = (iHashCode4 + (imageData == null ? 0 : imageData.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode6 = (((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.subItems.hashCode()) * 31;
        LinkData linkData = this.link;
        return iHashCode6 + (linkData != null ? linkData.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public IconData getRemoveIconData() {
        return this.removeIconData;
    }

    @NotNull
    /* renamed from: j */
    public final List<SearchLocationSubItem> m82675j() {
        return this.subItems;
    }

    @NotNull
    public String toString() {
        return "SearchLocationItem(text=" + this.text + ", subtext=" + this.subtext + ", hasRemoveButton=" + this.hasRemoveButton + ", removeIconData=" + this.removeIconData + ", iconData=" + this.iconData + ", imageData=" + this.imageData + ", description=" + this.description + ", subItems=" + this.subItems + ", link=" + this.link + ")";
    }

    public /* synthetic */ SearchLocationItem(String str, String str2, boolean z14, IconData iconData, IconData iconData2, ImageData imageData, String str3, List list, LinkData linkData, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : iconData, (i14 & 16) != 0 ? null : iconData2, (i14 & 32) != 0 ? null : imageData, (i14 & 64) != 0 ? null : str3, (i14 & 128) != 0 ? C41063f.m123527n() : list, (i14 & 256) != 0 ? null : linkData);
    }
}
