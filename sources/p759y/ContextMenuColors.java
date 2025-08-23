package p759y;

import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContextMenuUi.android.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0016R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0016R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u0019\u0010\u0016R\u001d\u0010\u0007\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0017\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001b"}, m122960d2 = {"Ly/b;", "", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", OTUXParamsKeys.OT_UX_TEXT_COLOR, OTUXParamsKeys.OT_UX_ICON_COLOR, "disabledTextColor", "disabledIconColor", "<init>", "(JJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "J", "()J", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y.b, reason: from toString */
/* loaded from: classes.dex */
public final class ContextMenuColors {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final long backgroundColor;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final long textColor;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long iconColor;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final long disabledTextColor;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final long disabledIconColor;

    public /* synthetic */ ContextMenuColors(long j14, long j15, long j16, long j17, long j18, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17, j18);
    }

    /* renamed from: a, reason: from getter */
    public final long getBackgroundColor() {
        return this.backgroundColor;
    }

    /* renamed from: b, reason: from getter */
    public final long getDisabledIconColor() {
        return this.disabledIconColor;
    }

    /* renamed from: c, reason: from getter */
    public final long getDisabledTextColor() {
        return this.disabledTextColor;
    }

    /* renamed from: d, reason: from getter */
    public final long getIconColor() {
        return this.iconColor;
    }

    /* renamed from: e, reason: from getter */
    public final long getTextColor() {
        return this.textColor;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof ContextMenuColors)) {
            return false;
        }
        ContextMenuColors contextMenuColors = (ContextMenuColors) other;
        return Color.m13122p(this.backgroundColor, contextMenuColors.backgroundColor) && Color.m13122p(this.textColor, contextMenuColors.textColor) && Color.m13122p(this.iconColor, contextMenuColors.iconColor) && Color.m13122p(this.disabledTextColor, contextMenuColors.disabledTextColor) && Color.m13122p(this.disabledIconColor, contextMenuColors.disabledIconColor);
    }

    public int hashCode() {
        return (((((((Color.m13128v(this.backgroundColor) * 31) + Color.m13128v(this.textColor)) * 31) + Color.m13128v(this.iconColor)) * 31) + Color.m13128v(this.disabledTextColor)) * 31) + Color.m13128v(this.disabledIconColor);
    }

    @NotNull
    public String toString() {
        return "ContextMenuColors(backgroundColor=" + ((Object) Color.m13129w(this.backgroundColor)) + ", textColor=" + ((Object) Color.m13129w(this.textColor)) + ", iconColor=" + ((Object) Color.m13129w(this.iconColor)) + ", disabledTextColor=" + ((Object) Color.m13129w(this.disabledTextColor)) + ", disabledIconColor=" + ((Object) Color.m13129w(this.disabledIconColor)) + ')';
    }

    public ContextMenuColors(long j14, long j15, long j16, long j17, long j18) {
        this.backgroundColor = j14;
        this.textColor = j15;
        this.iconColor = j16;
        this.disabledTextColor = j17;
        this.disabledIconColor = j18;
    }
}
