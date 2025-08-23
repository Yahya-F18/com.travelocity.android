package androidx.compose.p019ui.graphics;

import android.graphics.ColorFilter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ColorFilter.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B%\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/graphics/x;", "Landroidx/compose/ui/graphics/j0;", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/graphics/w;", "blendMode", "Landroid/graphics/ColorFilter;", "Landroidx/compose/ui/graphics/NativeColorFilter;", "nativeColorFilter", "<init>", "(JILandroid/graphics/ColorFilter;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(JILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "getColor-0d7_KjU", "()J", "d", "I", "b", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.x, reason: from toString */
/* loaded from: classes.dex */
public final class BlendModeColorFilter extends C3186j0 {

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final long color;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int blendMode;

    public /* synthetic */ BlendModeColorFilter(long j14, int i14, ColorFilter colorFilter, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, i14, colorFilter);
    }

    /* renamed from: b, reason: from getter */
    public final int getBlendMode() {
        return this.blendMode;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlendModeColorFilter)) {
            return false;
        }
        BlendModeColorFilter blendModeColorFilter = (BlendModeColorFilter) other;
        return Color.m13122p(this.color, blendModeColorFilter.color) && C3237w.m13694E(this.blendMode, blendModeColorFilter.blendMode);
    }

    public int hashCode() {
        return (Color.m13128v(this.color) * 31) + C3237w.m13695F(this.blendMode);
    }

    @NotNull
    public String toString() {
        return "BlendModeColorFilter(color=" + ((Object) Color.m13129w(this.color)) + ", blendMode=" + ((Object) C3237w.m13696G(this.blendMode)) + ')';
    }

    public /* synthetic */ BlendModeColorFilter(long j14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, i14);
    }

    public BlendModeColorFilter(long j14, int i14, ColorFilter colorFilter) {
        super(colorFilter);
        this.color = j14;
        this.blendMode = i14;
    }

    public BlendModeColorFilter(long j14, int i14) {
        this(j14, i14, C3161d.m13257c(j14, i14), null);
    }
}
