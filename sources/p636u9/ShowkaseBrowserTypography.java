package p636u9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p724x1.TextStyle;

/* compiled from: ShowkaseBrowserTypography.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0012\u0010\u0004R\u0017\u0010\u0018\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\f\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lu9/e;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "typographyGroup", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "typographyName", "getTypographyKDoc", "typographyKDoc", "Lx1/v0;", "d", "Lx1/v0;", "()Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "showkase_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: u9.e, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ShowkaseBrowserTypography {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typographyGroup;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typographyName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String typographyKDoc;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TextStyle textStyle;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final TextStyle getTextStyle() {
        return this.textStyle;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getTypographyGroup() {
        return this.typographyGroup;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTypographyName() {
        return this.typographyName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowkaseBrowserTypography)) {
            return false;
        }
        ShowkaseBrowserTypography showkaseBrowserTypography = (ShowkaseBrowserTypography) other;
        return Intrinsics.m123810e(this.typographyGroup, showkaseBrowserTypography.typographyGroup) && Intrinsics.m123810e(this.typographyName, showkaseBrowserTypography.typographyName) && Intrinsics.m123810e(this.typographyKDoc, showkaseBrowserTypography.typographyKDoc) && Intrinsics.m123810e(this.textStyle, showkaseBrowserTypography.textStyle);
    }

    public int hashCode() {
        return (((((this.typographyGroup.hashCode() * 31) + this.typographyName.hashCode()) * 31) + this.typographyKDoc.hashCode()) * 31) + this.textStyle.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShowkaseBrowserTypography(typographyGroup=" + this.typographyGroup + ", typographyName=" + this.typographyName + ", typographyKDoc=" + this.typographyKDoc + ", textStyle=" + this.textStyle + ")";
    }
}
