package androidx.compose.foundation.lazy.staggeredgrid;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.InterfaceC42755d;

/* compiled from: LazyStaggeredGridDsl.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B&\u0012\u001d\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ\"\u0010\f\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0004H\u0016ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rR+\u0010\u0007\u001a\u0019\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u001c\u0010\u0011\u001a\u00020\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/b0;", "Landroidx/compose/foundation/lazy/staggeredgrid/a;", "Lkotlin/Function2;", "Ll2/d;", "Ll2/b;", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "Lkotlin/ExtensionFunctionType;", "calculation", "<init>", "(Lkotlin/jvm/functions/Function2;)V", "density", "constraints", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll2/d;J)Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "Lkotlin/jvm/functions/Function2;", "b", "J", "cachedConstraints", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "cachedDensity", "d", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "cachedSizes", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.b0 */
/* loaded from: classes.dex */
public final class C2217b0 implements InterfaceC2214a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC42755d, C42753b, C2219c0> calculation;

    /* renamed from: b, reason: from kotlin metadata */
    public long cachedConstraints = C42754c.m134740b(0, 0, 0, 0, 15, null);

    /* renamed from: c, reason: from kotlin metadata */
    public float cachedDensity;

    /* renamed from: d, reason: from kotlin metadata */
    public C2219c0 cachedSizes;

    /* JADX WARN: Multi-variable type inference failed */
    public C2217b0(@NotNull Function2<? super InterfaceC42755d, ? super C42753b, C2219c0> function2) {
        this.calculation = function2;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.InterfaceC2214a
    @NotNull
    /* renamed from: a */
    public C2219c0 mo8294a(@NotNull InterfaceC42755d density, long constraints) {
        if (this.cachedSizes != null && C42753b.m134721f(this.cachedConstraints, constraints) && this.cachedDensity == density.getDensity()) {
            C2219c0 c2219c0 = this.cachedSizes;
            Intrinsics.m123812g(c2219c0);
            return c2219c0;
        }
        this.cachedConstraints = constraints;
        this.cachedDensity = density.getDensity();
        C2219c0 c2219c0Invoke = this.calculation.invoke(density, C42753b.m134716a(constraints));
        this.cachedSizes = c2219c0Invoke;
        return c2219c0Invoke;
    }
}
