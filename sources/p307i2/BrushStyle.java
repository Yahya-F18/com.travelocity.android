package p307i2;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.AbstractC3156b2;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TextForegroundStyle.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001e\u001a\u00020\u001b8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006#"}, m122960d2 = {"Li2/c;", "Li2/n;", "Landroidx/compose/ui/graphics/b2;", "value", "", "alpha", "<init>", "(Landroidx/compose/ui/graphics/b2;F)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "b", "Landroidx/compose/ui/graphics/b2;", PhoneLaunchActivity.TAG, "()Landroidx/compose/ui/graphics/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "Landroidx/compose/ui/graphics/Color;", "d", "()J", "color", "Landroidx/compose/ui/graphics/b0;", "e", "()Landroidx/compose/ui/graphics/b0;", "brush", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i2.c, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class BrushStyle implements InterfaceC33523n {

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC3156b2 value;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float alpha;

    public BrushStyle(@NotNull AbstractC3156b2 abstractC3156b2, float f14) {
        this.value = abstractC3156b2;
        this.alpha = f14;
    }

    @Override // p307i2.InterfaceC33523n
    /* renamed from: a, reason: from getter */
    public float getAlpha() {
        return this.alpha;
    }

    @Override // p307i2.InterfaceC33523n
    /* renamed from: d */
    public long getValue() {
        return Color.INSTANCE.m13138h();
    }

    @Override // p307i2.InterfaceC33523n
    @NotNull
    /* renamed from: e */
    public AbstractC3154b0 mo99424e() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BrushStyle)) {
            return false;
        }
        BrushStyle brushStyle = (BrushStyle) other;
        return Intrinsics.m123810e(this.value, brushStyle.value) && Float.compare(this.alpha, brushStyle.alpha) == 0;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final AbstractC3156b2 getValue() {
        return this.value;
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + Float.hashCode(this.alpha);
    }

    @NotNull
    public String toString() {
        return "BrushStyle(value=" + this.value + ", alpha=" + this.alpha + ')';
    }
}
