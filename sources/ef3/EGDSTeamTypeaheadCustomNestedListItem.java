package ef3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamTypeaheadCustomList.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u0016\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lef3/g;", "Lef3/c;", "", TextNodeElement.JSON_PROPERTY_TEXT, "subtext", "", "hasDeleteButton", "deleteButtonDescription", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "d", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ef3.g, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class EGDSTeamTypeaheadCustomNestedListItem implements InterfaceC24699c {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String subtext;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasDeleteButton;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String deleteButtonDescription;

    public EGDSTeamTypeaheadCustomNestedListItem(@NotNull String text, @NotNull String subtext, boolean z14, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(subtext, "subtext");
        this.text = text;
        this.subtext = subtext;
        this.hasDeleteButton = z14;
        this.deleteButtonDescription = str;
    }

    @Override // ef3.InterfaceC24699c
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getSubtext() {
        return this.subtext;
    }

    /* renamed from: b, reason: from getter */
    public String getDeleteButtonDescription() {
        return this.deleteButtonDescription;
    }

    /* renamed from: c, reason: from getter */
    public boolean getHasDeleteButton() {
        return this.hasDeleteButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamTypeaheadCustomNestedListItem)) {
            return false;
        }
        EGDSTeamTypeaheadCustomNestedListItem eGDSTeamTypeaheadCustomNestedListItem = (EGDSTeamTypeaheadCustomNestedListItem) other;
        return Intrinsics.m123810e(this.text, eGDSTeamTypeaheadCustomNestedListItem.text) && Intrinsics.m123810e(this.subtext, eGDSTeamTypeaheadCustomNestedListItem.subtext) && this.hasDeleteButton == eGDSTeamTypeaheadCustomNestedListItem.hasDeleteButton && Intrinsics.m123810e(this.deleteButtonDescription, eGDSTeamTypeaheadCustomNestedListItem.deleteButtonDescription);
    }

    @Override // ef3.InterfaceC24699c
    @NotNull
    public String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.subtext.hashCode()) * 31) + Boolean.hashCode(this.hasDeleteButton)) * 31;
        String str = this.deleteButtonDescription;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGDSTeamTypeaheadCustomNestedListItem(text=" + this.text + ", subtext=" + this.subtext + ", hasDeleteButton=" + this.hasDeleteButton + ", deleteButtonDescription=" + this.deleteButtonDescription + ")";
    }

    public /* synthetic */ EGDSTeamTypeaheadCustomNestedListItem(String str, String str2, boolean z14, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : str3);
    }
}
