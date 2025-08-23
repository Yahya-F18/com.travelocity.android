package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationItemsGroup.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001aR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lfp2/w1;", "Lfp2/j;", "", TextNodeElement.JSON_PROPERTY_TEXT, "subtext", "", "hasRemoveButton", "Lfp2/b;", "removeIconData", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLfp2/b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "d", "Lfp2/b;", "()Lfp2/b;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fp2.w1, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SearchLocationSubItem implements InterfaceC27756j {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String subtext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasRemoveButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final IconData removeIconData;

    public SearchLocationSubItem(@NotNull String text, String str, boolean z14, IconData iconData) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.subtext = str;
        this.hasRemoveButton = z14;
        this.removeIconData = iconData;
    }

    @Override // kotlin.InterfaceC27756j
    /* renamed from: a, reason: from getter */
    public String getSubtext() {
        return this.subtext;
    }

    /* renamed from: b, reason: from getter */
    public boolean getHasRemoveButton() {
        return this.hasRemoveButton;
    }

    /* renamed from: c, reason: from getter */
    public IconData getRemoveIconData() {
        return this.removeIconData;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationSubItem)) {
            return false;
        }
        SearchLocationSubItem searchLocationSubItem = (SearchLocationSubItem) other;
        return Intrinsics.m123810e(this.text, searchLocationSubItem.text) && Intrinsics.m123810e(this.subtext, searchLocationSubItem.subtext) && this.hasRemoveButton == searchLocationSubItem.hasRemoveButton && Intrinsics.m123810e(this.removeIconData, searchLocationSubItem.removeIconData);
    }

    @Override // kotlin.InterfaceC27756j
    @NotNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.subtext;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Boolean.hashCode(this.hasRemoveButton)) * 31;
        IconData iconData = this.removeIconData;
        return iHashCode2 + (iconData != null ? iconData.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationSubItem(text=" + this.text + ", subtext=" + this.subtext + ", hasRemoveButton=" + this.hasRemoveButton + ", removeIconData=" + this.removeIconData + ")";
    }
}
