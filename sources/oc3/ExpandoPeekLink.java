package oc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tc3.EnumC72105i;

/* compiled from: ExpandoPeekLink.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0014\u0010\f¨\u0006\u001c"}, m122960d2 = {"Loc3/a;", "", "Ltc3/i;", "linkSize", "", "expandLabel", "collapseLabel", "expandContentDescription", "collapseContentDescription", "<init>", "(Ltc3/i;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltc3/i;", "e", "()Ltc3/i;", "b", "Ljava/lang/String;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: oc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class ExpandoPeekLink {

    /* renamed from: f */
    public static final int f227343f = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC72105i linkSize;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String expandLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collapseLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String expandContentDescription;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String collapseContentDescription;

    public ExpandoPeekLink(@NotNull EnumC72105i linkSize, @NotNull String expandLabel, @NotNull String collapseLabel, String str, String str2) {
        Intrinsics.checkNotNullParameter(linkSize, "linkSize");
        Intrinsics.checkNotNullParameter(expandLabel, "expandLabel");
        Intrinsics.checkNotNullParameter(collapseLabel, "collapseLabel");
        this.linkSize = linkSize;
        this.expandLabel = expandLabel;
        this.collapseLabel = collapseLabel;
        this.expandContentDescription = str;
        this.collapseContentDescription = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getCollapseContentDescription() {
        return this.collapseContentDescription;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCollapseLabel() {
        return this.collapseLabel;
    }

    /* renamed from: c, reason: from getter */
    public final String getExpandContentDescription() {
        return this.expandContentDescription;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getExpandLabel() {
        return this.expandLabel;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final EnumC72105i getLinkSize() {
        return this.linkSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpandoPeekLink)) {
            return false;
        }
        ExpandoPeekLink expandoPeekLink = (ExpandoPeekLink) other;
        return this.linkSize == expandoPeekLink.linkSize && Intrinsics.m123810e(this.expandLabel, expandoPeekLink.expandLabel) && Intrinsics.m123810e(this.collapseLabel, expandoPeekLink.collapseLabel) && Intrinsics.m123810e(this.expandContentDescription, expandoPeekLink.expandContentDescription) && Intrinsics.m123810e(this.collapseContentDescription, expandoPeekLink.collapseContentDescription);
    }

    public int hashCode() {
        int iHashCode = ((((this.linkSize.hashCode() * 31) + this.expandLabel.hashCode()) * 31) + this.collapseLabel.hashCode()) * 31;
        String str = this.expandContentDescription;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.collapseContentDescription;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ExpandoPeekLink(linkSize=" + this.linkSize + ", expandLabel=" + this.expandLabel + ", collapseLabel=" + this.collapseLabel + ", expandContentDescription=" + this.expandContentDescription + ", collapseContentDescription=" + this.collapseContentDescription + ")";
    }

    public /* synthetic */ ExpandoPeekLink(EnumC72105i enumC72105i, String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC72105i, str, str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4);
    }
}
