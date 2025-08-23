package androidx.compose.p019ui.graphics.painter;

import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.graphics.C3225u0;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import com.expedia.bookings.data.p075lx.LxSearchParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;
import p226f1.InterfaceC26244f;
import p275h1.AbstractC31158c;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;

/* compiled from: BitmapPainter.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\"\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b&\u0010%R(\u0010-\u001a\u00020'8\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010,R\u001a\u0010.\u001a\u00020\u00068\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\f\u0010%R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010/R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u00100R\u001a\u00103\u001a\u0002018VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b&\u00102\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m122960d2 = {"Landroidx/compose/ui/graphics/painter/BitmapPainter;", "Lh1/c;", "Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Ll2/n;", "srcOffset", "Ll2/r;", "srcSize", "<init>", "(Landroidx/compose/ui/graphics/b1;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Lf1/f;", "", "m", "(Lf1/f;)V", "", "alpha", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Z", "Landroidx/compose/ui/graphics/j0;", "colorFilter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/graphics/j0;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "o", "(JJ)J", "Landroidx/compose/ui/graphics/b1;", "j", "J", "k", "Landroidx/compose/ui/graphics/u0;", "l", "I", "getFilterQuality-f-v9h1I$ui_graphics_release", "n", "(I)V", "filterQuality", "size", "F", "Landroidx/compose/ui/graphics/j0;", "Ld1/m;", "()J", "intrinsicSize", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class BitmapPainter extends AbstractC31158c {

    @NotNull
    private final InterfaceC3155b1 image;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final long srcOffset;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final long srcSize;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public int filterQuality;

    /* renamed from: m, reason: from kotlin metadata */
    public final long size;

    /* renamed from: n, reason: from kotlin metadata */
    public float alpha;

    /* renamed from: o, reason: from kotlin metadata */
    public C3186j0 colorFilter;

    public /* synthetic */ BitmapPainter(InterfaceC3155b1 interfaceC3155b1, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3155b1, j14, j15);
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
        if (!(other instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) other;
        return Intrinsics.m123810e(this.image, bitmapPainter.image) && C42765n.m134809i(this.srcOffset, bitmapPainter.srcOffset) && C42769r.m134844e(this.srcSize, bitmapPainter.srcSize) && C3225u0.m13596d(this.filterQuality, bitmapPainter.filterQuality);
    }

    public int hashCode() {
        return (((((this.image.hashCode() * 31) + C42765n.m134812l(this.srcOffset)) * 31) + C42769r.m134847h(this.srcSize)) * 31) + C3225u0.m13597e(this.filterQuality);
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: k */
    public long mo13533k() {
        return C42770s.m134855e(this.size);
    }

    @Override // p275h1.AbstractC31158c
    /* renamed from: m */
    public void mo13534m(@NotNull InterfaceC26244f interfaceC26244f) {
        InterfaceC26244f.m77885V(interfaceC26244f, this.image, this.srcOffset, this.srcSize, 0L, C42770s.m134851a(Math.round(C21067m.m61968i(interfaceC26244f.mo77893d())), Math.round(C21067m.m61966g(interfaceC26244f.mo77893d()))), this.alpha, null, this.colorFilter, 0, this.filterQuality, LxSearchParams.lxMaxRange, null);
    }

    /* renamed from: n */
    public final void m13535n(int i14) {
        this.filterQuality = i14;
    }

    /* renamed from: o */
    public final long m13536o(long srcOffset, long srcSize) {
        if (C42765n.m134810j(srcOffset) < 0 || C42765n.m134811k(srcOffset) < 0 || C42769r.m134846g(srcSize) < 0 || C42769r.m134845f(srcSize) < 0 || C42769r.m134846g(srcSize) > this.image.getWidth() || C42769r.m134845f(srcSize) > this.image.getHeight()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        return srcSize;
    }

    @NotNull
    public String toString() {
        return "BitmapPainter(image=" + this.image + ", srcOffset=" + ((Object) C42765n.m134815o(this.srcOffset)) + ", srcSize=" + ((Object) C42769r.m134848i(this.srcSize)) + ", filterQuality=" + ((Object) C3225u0.m13598f(this.filterQuality)) + ')';
    }

    public /* synthetic */ BitmapPainter(InterfaceC3155b1 interfaceC3155b1, long j14, long j15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC3155b1, (i14 & 2) != 0 ? C42765n.INSTANCE.m134818a() : j14, (i14 & 4) != 0 ? C42770s.m134851a(interfaceC3155b1.getWidth(), interfaceC3155b1.getHeight()) : j15, null);
    }

    public BitmapPainter(InterfaceC3155b1 interfaceC3155b1, long j14, long j15) {
        this.image = interfaceC3155b1;
        this.srcOffset = j14;
        this.srcSize = j15;
        this.filterQuality = C3225u0.INSTANCE.m13599a();
        this.size = m13536o(j14, j15);
        this.alpha = 1.0f;
    }
}
