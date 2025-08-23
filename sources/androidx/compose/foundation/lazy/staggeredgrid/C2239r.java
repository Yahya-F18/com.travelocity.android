package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.InterfaceC2195x;
import androidx.compose.p019ui.graphics.InterfaceC3241x0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: LazyStaggeredGridMeasure.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\r\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u00020\r*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\"*\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001d\u0010\f\u001a\u00020\u000b8\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b-\u00107R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b/\u0010<\u001a\u0004\b=\u0010>R\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001d\u0010\u0013\u001a\u00020\u00128\u0006ø\u0001\u0001ø\u0001\u0000¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\b1\u00107R\u0017\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bA\u0010@\u001a\u0004\b)\u0010BR\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bD\u0010@\u001a\u0004\b%\u0010BR\u0017\u0010\u0016\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b=\u00109\u001a\u0004\bE\u0010;R\u0017\u0010\u0017\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\bF\u0010@\u001a\u0004\bD\u0010BR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b+\u0010G\u001a\u0004\b5\u0010HR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b3\u0010I\u001a\u0004\b8\u0010JR\u0017\u0010N\u001a\u00020K8\u0006¢\u0006\f\n\u0004\bE\u0010L\u001a\u0004\bF\u0010MR\u0017\u0010R\u001a\u00020O8\u0006¢\u0006\f\n\u0004\b#\u0010P\u001a\u0004\bC\u0010QR\u0017\u0010S\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b'\u0010@\u001a\u0004\b?\u0010B\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006T"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/r;", "", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "", "", "pinnedItems", "Landroidx/compose/foundation/lazy/staggeredgrid/j;", "itemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "resolvedSlots", "Ll2/b;", "constraints", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/x;", "measureScope", "mainAxisAvailableSize", "Ll2/n;", "contentOffset", "beforeContentPadding", "afterContentPadding", "reverseLayout", "mainAxisSpacing", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/ui/graphics/x0;", "graphicsContext", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;Ljava/util/List;Landroidx/compose/foundation/lazy/staggeredgrid/j;Landroidx/compose/foundation/lazy/staggeredgrid/c0;JZLandroidx/compose/foundation/lazy/layout/x;IJIIZILxv3/o0;Landroidx/compose/ui/graphics/x0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "itemIndex", "s", "(Landroidx/compose/foundation/lazy/staggeredgrid/j;I)Z", "lane", "Landroidx/compose/foundation/lazy/staggeredgrid/f0;", "q", "(Landroidx/compose/foundation/lazy/staggeredgrid/j;II)J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "r", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "b", "Ljava/util/List;", "n", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/lazy/staggeredgrid/j;", "g", "()Landroidx/compose/foundation/lazy/staggeredgrid/j;", "d", "Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "o", "()Landroidx/compose/foundation/lazy/staggeredgrid/c0;", "e", "J", "()J", PhoneLaunchActivity.TAG, "Z", "t", "()Z", "Landroidx/compose/foundation/lazy/layout/x;", "l", "()Landroidx/compose/foundation/lazy/layout/x;", "h", "I", "j", "()I", "i", "k", "p", "m", "Lxv3/o0;", "()Lxv3/o0;", "Landroidx/compose/ui/graphics/x0;", "()Landroidx/compose/ui/graphics/x0;", "Landroidx/compose/foundation/lazy/staggeredgrid/u;", "Landroidx/compose/foundation/lazy/staggeredgrid/u;", "()Landroidx/compose/foundation/lazy/staggeredgrid/u;", "measuredItemProvider", "Landroidx/compose/foundation/lazy/staggeredgrid/p;", "Landroidx/compose/foundation/lazy/staggeredgrid/p;", "()Landroidx/compose/foundation/lazy/staggeredgrid/p;", "laneInfo", "laneCount", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.staggeredgrid.r */
/* loaded from: classes.dex */
public final class C2239r {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LazyStaggeredGridState state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<Integer> pinnedItems;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2231j itemProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C2219c0 resolvedSlots;

    /* renamed from: e, reason: from kotlin metadata */
    public final long constraints;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean isVertical;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2195x measureScope;

    /* renamed from: h, reason: from kotlin metadata */
    public final int mainAxisAvailableSize;

    /* renamed from: i, reason: from kotlin metadata */
    public final long contentOffset;

    /* renamed from: j, reason: from kotlin metadata */
    public final int beforeContentPadding;

    /* renamed from: k, reason: from kotlin metadata */
    public final int afterContentPadding;

    /* renamed from: l, reason: from kotlin metadata */
    public final boolean reverseLayout;

    /* renamed from: m, reason: from kotlin metadata */
    public final int mainAxisSpacing;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3241x0 graphicsContext;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final AbstractC2242u measuredItemProvider;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C2237p laneInfo;

    /* renamed from: r, reason: from kotlin metadata */
    public final int laneCount;

    /* compiled from: LazyStaggeredGridMeasure.kt */
    @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JR\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0011"}, m122960d2 = {"androidx/compose/foundation/lazy/staggeredgrid/r$a", "Landroidx/compose/foundation/lazy/staggeredgrid/u;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "lane", "span", "", Element.JSON_PROPERTY_KEY, "contentType", "", "Landroidx/compose/ui/layout/c1;", "placeables", "Ll2/b;", "constraints", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IIILjava/lang/Object;Ljava/lang/Object;Ljava/util/List;J)Landroidx/compose/foundation/lazy/staggeredgrid/x;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.r$a */
    public static final class a extends AbstractC2242u {
        public a(boolean z14, InterfaceC2231j interfaceC2231j, InterfaceC2195x interfaceC2195x, C2219c0 c2219c0) {
            super(z14, interfaceC2231j, interfaceC2195x, c2219c0);
        }

        @Override // androidx.compose.foundation.lazy.staggeredgrid.AbstractC2242u
        @NotNull
        /* renamed from: c */
        public C2245x mo8372c(int index, int lane, int span, @NotNull Object key, Object contentType, @NotNull List<? extends AbstractC3298c1> placeables, long constraints) {
            return new C2245x(index, key, placeables, C2239r.this.getIsVertical(), C2239r.this.getMainAxisSpacing(), lane, span, C2239r.this.getBeforeContentPadding(), C2239r.this.getAfterContentPadding(), contentType, C2239r.this.getState().m8276o(), constraints, null);
        }
    }

    public /* synthetic */ C2239r(LazyStaggeredGridState lazyStaggeredGridState, List list, InterfaceC2231j interfaceC2231j, C2219c0 c2219c0, long j14, boolean z14, InterfaceC2195x interfaceC2195x, int i14, long j15, int i15, int i16, boolean z15, int i17, InterfaceC84103o0 interfaceC84103o0, InterfaceC3241x0 interfaceC3241x0, DefaultConstructorMarker defaultConstructorMarker) {
        this(lazyStaggeredGridState, list, interfaceC2231j, c2219c0, j14, z14, interfaceC2195x, i14, j15, i15, i16, z15, i17, interfaceC84103o0, interfaceC3241x0);
    }

    /* renamed from: a, reason: from getter */
    public final int getAfterContentPadding() {
        return this.afterContentPadding;
    }

    /* renamed from: b, reason: from getter */
    public final int getBeforeContentPadding() {
        return this.beforeContentPadding;
    }

    /* renamed from: c, reason: from getter */
    public final long getConstraints() {
        return this.constraints;
    }

    /* renamed from: d, reason: from getter */
    public final long getContentOffset() {
        return this.contentOffset;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final InterfaceC84103o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC3241x0 getGraphicsContext() {
        return this.graphicsContext;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final InterfaceC2231j getItemProvider() {
        return this.itemProvider;
    }

    /* renamed from: h, reason: from getter */
    public final int getLaneCount() {
        return this.laneCount;
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final C2237p getLaneInfo() {
        return this.laneInfo;
    }

    /* renamed from: j, reason: from getter */
    public final int getMainAxisAvailableSize() {
        return this.mainAxisAvailableSize;
    }

    /* renamed from: k, reason: from getter */
    public final int getMainAxisSpacing() {
        return this.mainAxisSpacing;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final InterfaceC2195x getMeasureScope() {
        return this.measureScope;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final AbstractC2242u getMeasuredItemProvider() {
        return this.measuredItemProvider;
    }

    @NotNull
    /* renamed from: n */
    public final List<Integer> m8365n() {
        return this.pinnedItems;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final C2219c0 getResolvedSlots() {
        return this.resolvedSlots;
    }

    /* renamed from: p, reason: from getter */
    public final boolean getReverseLayout() {
        return this.reverseLayout;
    }

    /* renamed from: q */
    public final long m8368q(@NotNull InterfaceC2231j interfaceC2231j, int i14, int i15) {
        boolean zM8300a = interfaceC2231j.mo8321e().m8300a(i14);
        int i16 = zM8300a ? this.laneCount : 1;
        if (zM8300a) {
            i15 = 0;
        }
        return C2225f0.m8308a(i15, i16);
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final LazyStaggeredGridState getState() {
        return this.state;
    }

    /* renamed from: s */
    public final boolean m8370s(@NotNull InterfaceC2231j interfaceC2231j, int i14) {
        return interfaceC2231j.mo8321e().m8300a(i14);
    }

    /* renamed from: t, reason: from getter */
    public final boolean getIsVertical() {
        return this.isVertical;
    }

    public C2239r(LazyStaggeredGridState lazyStaggeredGridState, List<Integer> list, InterfaceC2231j interfaceC2231j, C2219c0 c2219c0, long j14, boolean z14, InterfaceC2195x interfaceC2195x, int i14, long j15, int i15, int i16, boolean z15, int i17, InterfaceC84103o0 interfaceC84103o0, InterfaceC3241x0 interfaceC3241x0) {
        this.state = lazyStaggeredGridState;
        this.pinnedItems = list;
        this.itemProvider = interfaceC2231j;
        this.resolvedSlots = c2219c0;
        this.constraints = j14;
        this.isVertical = z14;
        this.measureScope = interfaceC2195x;
        this.mainAxisAvailableSize = i14;
        this.contentOffset = j15;
        this.beforeContentPadding = i15;
        this.afterContentPadding = i16;
        this.reverseLayout = z15;
        this.mainAxisSpacing = i17;
        this.coroutineScope = interfaceC84103o0;
        this.graphicsContext = interfaceC3241x0;
        this.measuredItemProvider = new a(z14, interfaceC2231j, interfaceC2195x, c2219c0);
        this.laneInfo = lazyStaggeredGridState.getLaneInfo();
        this.laneCount = c2219c0.getSizes().length;
    }
}
