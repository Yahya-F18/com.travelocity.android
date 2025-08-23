package cf3;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SheetGrabberAttr.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Lcf3/d;", "", "", "isVisible", "Landroidx/compose/ui/graphics/Color;", "grabberColor", "backgroundColor", "<init>", "(ZLandroidx/compose/ui/graphics/Color;Landroidx/compose/ui/graphics/Color;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "b", "Landroidx/compose/ui/graphics/Color;", "()Landroidx/compose/ui/graphics/Color;", "search-experience_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: cf3.d, reason: from toString */
/* loaded from: classes9.dex */
public final /* data */ class SheetGrabberAttr {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isVisible;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Color grabberColor;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Color backgroundColor;

    public /* synthetic */ SheetGrabberAttr(boolean z14, Color color, Color color2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, color, color2);
    }

    /* renamed from: a, reason: from getter */
    public final Color getBackgroundColor() {
        return this.backgroundColor;
    }

    /* renamed from: b, reason: from getter */
    public final Color getGrabberColor() {
        return this.grabberColor;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsVisible() {
        return this.isVisible;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SheetGrabberAttr)) {
            return false;
        }
        SheetGrabberAttr sheetGrabberAttr = (SheetGrabberAttr) other;
        return this.isVisible == sheetGrabberAttr.isVisible && Intrinsics.m123810e(this.grabberColor, sheetGrabberAttr.grabberColor) && Intrinsics.m123810e(this.backgroundColor, sheetGrabberAttr.backgroundColor);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.isVisible) * 31;
        Color color = this.grabberColor;
        int iM13128v = (iHashCode + (color == null ? 0 : Color.m13128v(color.getValue()))) * 31;
        Color color2 = this.backgroundColor;
        return iM13128v + (color2 != null ? Color.m13128v(color2.getValue()) : 0);
    }

    @NotNull
    public String toString() {
        return "SheetGrabberAttr(isVisible=" + this.isVisible + ", grabberColor=" + this.grabberColor + ", backgroundColor=" + this.backgroundColor + ")";
    }

    public SheetGrabberAttr(boolean z14, Color color, Color color2) {
        this.isVisible = z14;
        this.grabberColor = color;
        this.backgroundColor = color2;
    }
}
