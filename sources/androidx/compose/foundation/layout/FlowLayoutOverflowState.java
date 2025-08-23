package androidx.compose.foundation.layout;

import androidx.collection.C1763l;
import androidx.compose.foundation.layout.AbstractC2001e0;
import androidx.compose.foundation.layout.C1989b0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;

/* compiled from: FlowLayoutOverflow.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0080\b\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ/\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0011\u0010\u0012J6\u0010\u001a\u001a\u00020\u00192\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000ø\u0001\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ6\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0000ø\u0001\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010'\u001a\u00020\t2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010%R\u001a\u0010\u0006\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b1\u0010%R\"\u00106\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010.\u001a\u0004\b3\u0010%\"\u0004\b4\u00105R\"\u00109\u001a\u00020\u00048\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010.\u001a\u0004\b7\u0010%\"\u0004\b8\u00105R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010<R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010<R\u001e\u0010A\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b8\u0010@R\u001e\u0010B\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b4\u0010@RJ\u0010I\u001a6\u0012\u0013\u0012\u00110\t¢\u0006\f\bD\u0012\b\bE\u0012\u0004\b\b(F\u0012\u0013\u0012\u00110\u0004¢\u0006\f\bD\u0012\b\bE\u0012\u0004\b\b(G\u0012\u0006\u0012\u0004\u0018\u00010\u001e\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010HR\u0014\u0010G\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b>\u0010%\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006J"}, m122960d2 = {"Landroidx/compose/foundation/layout/f0;", "", "Landroidx/compose/foundation/layout/e0$a;", "type", "", "minLinesToShowCollapse", "minCrossAxisSizeToShowCollapse", "<init>", "(Landroidx/compose/foundation/layout/e0$a;II)V", "", "hasNext", "lineIndex", "totalCrossAxisSize", "Landroidx/collection/l;", PhoneLaunchActivity.TAG, "(ZII)Landroidx/collection/l;", "Landroidx/compose/foundation/layout/b0$a;", "e", "(ZII)Landroidx/compose/foundation/layout/b0$a;", "Landroidx/compose/ui/layout/r;", "seeMoreMeasurable", "collapseMeasurable", "isHorizontal", "Ll2/b;", "constraints", "", "m", "(Landroidx/compose/ui/layout/r;Landroidx/compose/ui/layout/r;ZJ)V", "Landroidx/compose/foundation/layout/h0;", "measurePolicy", "Landroidx/compose/ui/layout/j0;", "l", "(Landroidx/compose/foundation/layout/h0;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;J)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/layout/e0$a;", "i", "()Landroidx/compose/foundation/layout/e0$a;", "b", "I", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getMinCrossAxisSizeToShowCollapse$foundation_layout_release", "d", "getItemShown$foundation_layout_release", "k", "(I)V", "itemShown", "getItemCount$foundation_layout_release", "j", "itemCount", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/layout/c1;", "Landroidx/compose/ui/layout/c1;", "seeMorePlaceable", "h", "collapsePlaceable", "Landroidx/collection/l;", "seeMoreSize", "collapseSize", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "isExpandable", "noOfItemsShown", "Lkotlin/jvm/functions/Function2;", "getOverflowMeasurable", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.f0, reason: from toString */
/* loaded from: classes.dex */
public final /* data */ class FlowLayoutOverflowState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC2001e0.a type;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int minLinesToShowCollapse;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int minCrossAxisSizeToShowCollapse;

    /* renamed from: d, reason: from kotlin metadata */
    public int itemShown = -1;

    /* renamed from: e, reason: from kotlin metadata */
    public int itemCount;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC3318j0 seeMoreMeasurable;

    /* renamed from: g, reason: from kotlin metadata */
    public AbstractC3298c1 seeMorePlaceable;

    /* renamed from: h, reason: from kotlin metadata */
    public InterfaceC3318j0 collapseMeasurable;

    /* renamed from: i, reason: from kotlin metadata */
    public AbstractC3298c1 collapsePlaceable;

    /* renamed from: j, reason: from kotlin metadata */
    public C1763l seeMoreSize;

    /* renamed from: k, reason: from kotlin metadata */
    public C1763l collapseSize;

    /* renamed from: l, reason: from kotlin metadata */
    public Function2<? super Boolean, ? super Integer, ? extends InterfaceC3318j0> getOverflowMeasurable;

    /* compiled from: FlowLayoutOverflow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.layout.f0$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f10108a;

        static {
            int[] iArr = new int[AbstractC2001e0.a.values().length];
            try {
                iArr[AbstractC2001e0.a.Visible.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AbstractC2001e0.a.Clip.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AbstractC2001e0.a.ExpandIndicator.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AbstractC2001e0.a.ExpandOrCollapseIndicator.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10108a = iArr;
        }
    }

    /* compiled from: FlowLayoutOverflow.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/c1;", "placeable", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.f0$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2013h0 f10110e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC2013h0 interfaceC2013h0) {
            super(1);
            this.f10110e = interfaceC2013h0;
        }

        /* renamed from: a */
        public final void m7407a(AbstractC3298c1 abstractC3298c1) {
            int iMo7220j;
            int iMo7218g;
            if (abstractC3298c1 != null) {
                InterfaceC2013h0 interfaceC2013h0 = this.f10110e;
                iMo7220j = interfaceC2013h0.mo7220j(abstractC3298c1);
                iMo7218g = interfaceC2013h0.mo7218g(abstractC3298c1);
            } else {
                iMo7220j = 0;
                iMo7218g = 0;
            }
            FlowLayoutOverflowState.this.seeMoreSize = C1763l.m6135a(C1763l.m6136b(iMo7220j, iMo7218g));
            FlowLayoutOverflowState.this.seeMorePlaceable = abstractC3298c1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1 abstractC3298c1) {
            m7407a(abstractC3298c1);
            return Unit.f159932a;
        }
    }

    /* compiled from: FlowLayoutOverflow.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/c1;", "placeable", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.f0$c */
    public static final class c extends Lambda implements Function1<AbstractC3298c1, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC2013h0 f10112e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC2013h0 interfaceC2013h0) {
            super(1);
            this.f10112e = interfaceC2013h0;
        }

        /* renamed from: a */
        public final void m7408a(AbstractC3298c1 abstractC3298c1) {
            int iMo7220j;
            int iMo7218g;
            if (abstractC3298c1 != null) {
                InterfaceC2013h0 interfaceC2013h0 = this.f10112e;
                iMo7220j = interfaceC2013h0.mo7220j(abstractC3298c1);
                iMo7218g = interfaceC2013h0.mo7218g(abstractC3298c1);
            } else {
                iMo7220j = 0;
                iMo7218g = 0;
            }
            FlowLayoutOverflowState.this.collapseSize = C1763l.m6135a(C1763l.m6136b(iMo7220j, iMo7218g));
            FlowLayoutOverflowState.this.collapsePlaceable = abstractC3298c1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1 abstractC3298c1) {
            m7408a(abstractC3298c1);
            return Unit.f159932a;
        }
    }

    public FlowLayoutOverflowState(@NotNull AbstractC2001e0.a aVar, int i14, int i15) {
        this.type = aVar;
        this.minLinesToShowCollapse = i14;
        this.minCrossAxisSizeToShowCollapse = i15;
    }

    /* renamed from: e */
    public final C1989b0.a m7398e(boolean hasNext, int lineIndex, int totalCrossAxisSize) {
        InterfaceC3318j0 interfaceC3318j0Invoke;
        C1763l c1763l;
        AbstractC3298c1 abstractC3298c1;
        InterfaceC3318j0 interfaceC3318j0;
        AbstractC3298c1 abstractC3298c12;
        int i14 = a.f10108a[this.type.ordinal()];
        if (i14 == 1 || i14 == 2) {
            return null;
        }
        if (i14 != 3 && i14 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (hasNext) {
            Function2<? super Boolean, ? super Integer, ? extends InterfaceC3318j0> function2 = this.getOverflowMeasurable;
            if (function2 == null || (interfaceC3318j0Invoke = function2.invoke(Boolean.TRUE, Integer.valueOf(m7401h()))) == null) {
                interfaceC3318j0Invoke = this.seeMoreMeasurable;
            }
            c1763l = this.seeMoreSize;
            if (this.getOverflowMeasurable == null) {
                abstractC3298c1 = this.seeMorePlaceable;
                abstractC3298c12 = abstractC3298c1;
                interfaceC3318j0 = interfaceC3318j0Invoke;
            }
            interfaceC3318j0 = interfaceC3318j0Invoke;
            abstractC3298c12 = null;
        } else {
            if (lineIndex < this.minLinesToShowCollapse - 1 || totalCrossAxisSize < this.minCrossAxisSizeToShowCollapse) {
                interfaceC3318j0Invoke = null;
            } else {
                Function2<? super Boolean, ? super Integer, ? extends InterfaceC3318j0> function22 = this.getOverflowMeasurable;
                if (function22 == null || (interfaceC3318j0Invoke = function22.invoke(Boolean.FALSE, Integer.valueOf(m7401h()))) == null) {
                    interfaceC3318j0Invoke = this.collapseMeasurable;
                }
            }
            c1763l = this.collapseSize;
            if (this.getOverflowMeasurable == null) {
                abstractC3298c1 = this.collapsePlaceable;
                abstractC3298c12 = abstractC3298c1;
                interfaceC3318j0 = interfaceC3318j0Invoke;
            }
            interfaceC3318j0 = interfaceC3318j0Invoke;
            abstractC3298c12 = null;
        }
        if (interfaceC3318j0 == null) {
            return null;
        }
        Intrinsics.m123812g(c1763l);
        return new C1989b0.a(interfaceC3318j0, abstractC3298c12, c1763l.getPackedValue(), false, 8, null);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowLayoutOverflowState)) {
            return false;
        }
        FlowLayoutOverflowState flowLayoutOverflowState = (FlowLayoutOverflowState) other;
        return this.type == flowLayoutOverflowState.type && this.minLinesToShowCollapse == flowLayoutOverflowState.minLinesToShowCollapse && this.minCrossAxisSizeToShowCollapse == flowLayoutOverflowState.minCrossAxisSizeToShowCollapse;
    }

    /* renamed from: f */
    public final C1763l m7399f(boolean hasNext, int lineIndex, int totalCrossAxisSize) {
        int i14 = a.f10108a[this.type.ordinal()];
        if (i14 != 1 && i14 != 2) {
            if (i14 != 3) {
                if (i14 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                if (hasNext) {
                    return this.seeMoreSize;
                }
                if (lineIndex + 1 < this.minLinesToShowCollapse || totalCrossAxisSize < this.minCrossAxisSizeToShowCollapse) {
                    return null;
                }
                return this.collapseSize;
            }
            if (hasNext) {
                return this.seeMoreSize;
            }
        }
        return null;
    }

    /* renamed from: g, reason: from getter */
    public final int getMinLinesToShowCollapse() {
        return this.minLinesToShowCollapse;
    }

    /* renamed from: h */
    public final int m7401h() {
        int i14 = this.itemShown;
        if (i14 != -1) {
            return i14;
        }
        throw new IllegalStateException("Accessing noOfItemsShown before it is set. Are you calling this in the Composition phase, rather than in the draw phase? Consider our samples on how to use it during the draw phase or consider using ContextualFlowRow/ContextualFlowColumn which initializes this method in the composition phase.");
    }

    public int hashCode() {
        return (((this.type.hashCode() * 31) + Integer.hashCode(this.minLinesToShowCollapse)) * 31) + Integer.hashCode(this.minCrossAxisSizeToShowCollapse);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final AbstractC2001e0.a getType() {
        return this.type;
    }

    /* renamed from: j */
    public final void m7403j(int i14) {
        this.itemCount = i14;
    }

    /* renamed from: k */
    public final void m7404k(int i14) {
        this.itemShown = i14;
    }

    /* renamed from: l */
    public final void m7405l(@NotNull InterfaceC2013h0 measurePolicy, InterfaceC3318j0 seeMoreMeasurable, InterfaceC3318j0 collapseMeasurable, long constraints) {
        EnumC2057w0 enumC2057w0 = measurePolicy.mo7459p() ? EnumC2057w0.Horizontal : EnumC2057w0.Vertical;
        long jM7302f = C1994c1.m7302f(C1994c1.m7301e(C1994c1.m7299c(constraints, enumC2057w0), 0, 0, 0, 0, 10, null), enumC2057w0);
        if (seeMoreMeasurable != null) {
            C1997d0.m7328k(seeMoreMeasurable, measurePolicy, jM7302f, new b(measurePolicy));
            this.seeMoreMeasurable = seeMoreMeasurable;
        }
        if (collapseMeasurable != null) {
            C1997d0.m7328k(collapseMeasurable, measurePolicy, jM7302f, new c(measurePolicy));
            this.collapseMeasurable = collapseMeasurable;
        }
    }

    /* renamed from: m */
    public final void m7406m(InterfaceC3338r seeMoreMeasurable, InterfaceC3338r collapseMeasurable, boolean isHorizontal, long constraints) {
        long jM7299c = C1994c1.m7299c(constraints, isHorizontal ? EnumC2057w0.Horizontal : EnumC2057w0.Vertical);
        if (seeMoreMeasurable != null) {
            int iM7326i = C1997d0.m7326i(seeMoreMeasurable, isHorizontal, C42753b.m134726k(jM7299c));
            this.seeMoreSize = C1763l.m6135a(C1763l.m6136b(iM7326i, C1997d0.m7323f(seeMoreMeasurable, isHorizontal, iM7326i)));
            this.seeMoreMeasurable = seeMoreMeasurable instanceof InterfaceC3318j0 ? (InterfaceC3318j0) seeMoreMeasurable : null;
            this.seeMorePlaceable = null;
        }
        if (collapseMeasurable != null) {
            int iM7326i2 = C1997d0.m7326i(collapseMeasurable, isHorizontal, C42753b.m134726k(jM7299c));
            this.collapseSize = C1763l.m6135a(C1763l.m6136b(iM7326i2, C1997d0.m7323f(collapseMeasurable, isHorizontal, iM7326i2)));
            this.collapseMeasurable = collapseMeasurable instanceof InterfaceC3318j0 ? (InterfaceC3318j0) collapseMeasurable : null;
            this.collapsePlaceable = null;
        }
    }

    @NotNull
    public String toString() {
        return "FlowLayoutOverflowState(type=" + this.type + ", minLinesToShowCollapse=" + this.minLinesToShowCollapse + ", minCrossAxisSizeToShowCollapse=" + this.minCrossAxisSizeToShowCollapse + ')';
    }
}
