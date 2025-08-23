package p636u9;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShowkaseBrowserColor.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u0004R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\u0010\u0010\u0004R\u0017\u0010\u0013\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0012\u0010\u0004R \u0010\u0018\u001a\u00020\u00148\u0006ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\f\u0010\u0017\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Lu9/a;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "colorGroup", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "colorName", "getColorKDoc", "colorKDoc", "Landroidx/compose/ui/graphics/Color;", "d", "J", "()J", "color", "showkase_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: u9.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ShowkaseBrowserColor {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String colorGroup;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String colorName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String colorKDoc;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long color;

    /* renamed from: a, reason: from getter */
    public final long getColor() {
        return this.color;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getColorGroup() {
        return this.colorGroup;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getColorName() {
        return this.colorName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowkaseBrowserColor)) {
            return false;
        }
        ShowkaseBrowserColor showkaseBrowserColor = (ShowkaseBrowserColor) other;
        return Intrinsics.m123810e(this.colorGroup, showkaseBrowserColor.colorGroup) && Intrinsics.m123810e(this.colorName, showkaseBrowserColor.colorName) && Intrinsics.m123810e(this.colorKDoc, showkaseBrowserColor.colorKDoc) && Color.m13122p(this.color, showkaseBrowserColor.color);
    }

    public int hashCode() {
        return (((((this.colorGroup.hashCode() * 31) + this.colorName.hashCode()) * 31) + this.colorKDoc.hashCode()) * 31) + Color.m13128v(this.color);
    }

    @NotNull
    public String toString() {
        return "ShowkaseBrowserColor(colorGroup=" + this.colorGroup + ", colorName=" + this.colorName + ", colorKDoc=" + this.colorKDoc + ", color=" + Color.m13129w(this.color) + ")";
    }
}
