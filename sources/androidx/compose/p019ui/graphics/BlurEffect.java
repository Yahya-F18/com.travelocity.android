package androidx.compose.p019ui.graphics;

import android.graphics.RenderEffect;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidRenderEffect.android.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0015¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/graphics/a0;", "Landroidx/compose/ui/graphics/t1;", "renderEffect", "", "radiusX", "radiusY", "Landroidx/compose/ui/graphics/k2;", "edgeTreatment", "<init>", "(Landroidx/compose/ui/graphics/t1;FFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/graphics/RenderEffect;", "b", "()Landroid/graphics/RenderEffect;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/graphics/t1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "d", "e", "I", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.a0, reason: from toString */
/* loaded from: classes.dex */
public final class BlurEffect extends AbstractC3223t1 {

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AbstractC3223t1 renderEffect;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float radiusX;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float radiusY;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int edgeTreatment;

    public /* synthetic */ BlurEffect(AbstractC3223t1 abstractC3223t1, float f14, float f15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC3223t1, f14, f15, i14);
    }

    @Override // androidx.compose.p019ui.graphics.AbstractC3223t1
    @NotNull
    /* renamed from: b */
    public RenderEffect mo13145b() {
        return C3248z1.f18355a.m13767a(this.renderEffect, this.radiusX, this.radiusY, this.edgeTreatment);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BlurEffect)) {
            return false;
        }
        BlurEffect blurEffect = (BlurEffect) other;
        return this.radiusX == blurEffect.radiusX && this.radiusY == blurEffect.radiusY && C3192k2.m13457f(this.edgeTreatment, blurEffect.edgeTreatment) && Intrinsics.m123810e(this.renderEffect, blurEffect.renderEffect);
    }

    public int hashCode() {
        AbstractC3223t1 abstractC3223t1 = this.renderEffect;
        return ((((((abstractC3223t1 != null ? abstractC3223t1.hashCode() : 0) * 31) + Float.hashCode(this.radiusX)) * 31) + Float.hashCode(this.radiusY)) * 31) + C3192k2.m13458g(this.edgeTreatment);
    }

    @NotNull
    public String toString() {
        return "BlurEffect(renderEffect=" + this.renderEffect + ", radiusX=" + this.radiusX + ", radiusY=" + this.radiusY + ", edgeTreatment=" + ((Object) C3192k2.m13459h(this.edgeTreatment)) + ')';
    }

    public BlurEffect(AbstractC3223t1 abstractC3223t1, float f14, float f15, int i14) {
        super(null);
        this.renderEffect = abstractC3223t1;
        this.radiusX = f14;
        this.radiusY = f15;
        this.edgeTreatment = i14;
    }
}
