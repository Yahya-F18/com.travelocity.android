package p275h1;

import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;

/* compiled from: ColorPainter.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R \u0010&\u001a\u00020%8\u0016X\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\b\u0010\u001e\u001a\u0004\b!\u0010 \u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006'"}, m122960d2 = {"Lh1/b;", "Lh1/c;", "Landroidx/compose/ui/graphics/Color;", "color", "<init>", "(JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf1/f;", "", "m", "(Lf1/f;)V", "", "alpha", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/j0;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "j", "J", "getColor-0d7_KjU", "()J", "k", "F", "l", "Landroidx/compose/ui/graphics/j0;", "Ld1/m;", "intrinsicSize", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h1.b, reason: from toString */
/* loaded from: classes.dex */
public final class ColorPainter extends AbstractC31158c {

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final long color;

    /* renamed from: k, reason: from kotlin metadata */
    public float alpha;

    /* renamed from: l, reason: from kotlin metadata */
    public C3186j0 colorFilter;

    /* renamed from: m, reason: from kotlin metadata */
    public final long intrinsicSize;

    public /* synthetic */ ColorPainter(long j14, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14);
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: a */
    public boolean mo13531a(float alpha) {
        this.alpha = alpha;
        return true;
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: c */
    public boolean mo13532c(C3186j0 colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ColorPainter) && Color.m13122p(this.color, ((ColorPainter) other).color);
    }

    public int hashCode() {
        return Color.m13128v(this.color);
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: k, reason: from getter */
    public long getIntrinsicSize() {
        return this.intrinsicSize;
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: m */
    public void mo13534m(@NotNull InterfaceC26244f interfaceC26244f) {
        InterfaceC26244f.m77888i1(interfaceC26244f, this.color, 0L, 0L, this.alpha, null, this.colorFilter, 0, 86, null);
    }

    @NotNull
    public String toString() {
        return "ColorPainter(color=" + ((Object) Color.m13129w(this.color)) + ')';
    }

    public ColorPainter(long j14) {
        this.color = j14;
        this.alpha = 1.0f;
        this.intrinsicSize = C21067m.INSTANCE.m61974a();
    }
}
