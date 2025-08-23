package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.C1930o0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.C2158e0;
import androidx.compose.foundation.lazy.layout.C2159f;
import androidx.compose.foundation.lazy.layout.C2160f0;
import androidx.compose.foundation.lazy.layout.C2165i;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2180p0;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3304e1;
import androidx.compose.p019ui.layout.RemeasurementModifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import ju3.C38171b;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p396l2.C42753b;
import p396l2.InterfaceC42755d;
import p723x0.C81223a;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p760y0.AbstractC84454k;

/* compiled from: LazyGridState.kt */
@Metadata(m122959d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 t2\u00020\u0001:\u00019B'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J$\u0010\u0013\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018JA\u0010!\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192'\u0010 \u001a#\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001b¢\u0006\u0002\b\u001fH\u0096@¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020\nH\u0000¢\u0006\u0004\b&\u0010$J$\u0010'\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u00022\b\b\u0002\u0010\u0012\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b'\u0010\u0014J!\u0010+\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020(2\b\b\u0002\u0010*\u001a\u00020\u0015H\u0000¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00020\u00022\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020\u0002H\u0000¢\u0006\u0004\b0\u00101R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010;\u001a\b\u0012\u0004\u0012\u00020(088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u001a\u0010A\u001a\u00020<8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R$\u0010G\u001a\u00020\n2\u0006\u0010B\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010HR$\u0010M\u001a\u00020\u00022\u0006\u0010B\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b+\u0010J\u001a\u0004\bK\u0010LR\"\u0010T\u001a\u00020\u00158\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR(\u0010Z\u001a\u0004\u0018\u00010U2\b\u0010B\u001a\u0004\u0018\u00010U8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\bX\u0010YR\u001a\u0010`\u001a\u00020[8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u001a\u0010e\u001a\u00020a8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bb\u0010c\u001a\u0004\bV\u0010dR \u0010l\u001a\b\u0012\u0004\u0012\u00020g0f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001a\u0010q\u001a\u00020m8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bn\u0010o\u001a\u0004\b\\\u0010pR\u001a\u0010v\u001a\u00020r8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010s\u001a\u0004\bt\u0010uR\u0014\u0010y\u001a\u00020w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010xR\u0014\u0010}\u001a\u00020z8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|R\u001e\u0010\u0083\u0001\u001a\u00020~8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b\u007f\u0010\u0080\u0001\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001R%\u0010\u0088\u0001\u001a\u00030\u0084\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\b\u0085\u0001\u0010:\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001R$\u0010\u008a\u0001\u001a\u00030\u0084\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010:\u001a\u0005\b\u007f\u0010\u0087\u0001R.\u0010\u008c\u0001\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b\u0081\u0001\u0010:\u001a\u0005\b\u008b\u0001\u0010Q\"\u0004\bD\u0010SR/\u0010\u008f\u0001\u001a\u00020\u00152\u0006\u0010B\u001a\u00020\u00158V@RX\u0096\u008e\u0002¢\u0006\u0015\n\u0005\b\u0086\u0001\u0010:\u001a\u0005\b\u008d\u0001\u0010Q\"\u0005\b\u008e\u0001\u0010SR\u0016\u0010\u0090\u0001\u001a\u00020\u00028BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010LR\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bh\u0010LR\u0011\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bn\u0010LR\u0012\u0010\r\u001a\u00020\f8F¢\u0006\u0007\u001a\u0005\b{\u0010\u0091\u0001R\u0016\u0010\u0093\u0001\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010LR\u0017\u0010\u0096\u0001\u001a\u00030\u0094\u00018@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bb\u0010\u0095\u0001R!\u0010\u009b\u0001\u001a\u00030\u0097\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b\u0085\u0001\u0010\u0098\u0001*\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0016\u0010\u009c\u0001\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010Q\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u009d\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Landroidx/compose/foundation/gestures/n0;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/grid/a0;", "prefetchStrategy", "<init>", "(IILandroidx/compose/foundation/lazy/grid/a0;)V", "(II)V", "", "delta", "Landroidx/compose/foundation/lazy/grid/s;", "layoutInfo", "", "A", "(FLandroidx/compose/foundation/lazy/grid/s;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "C", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRemeasure", "G", "(IIZ)V", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/h0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchRawDelta", "(F)F", "distance", "B", PhoneLaunchActivity.TAG, "Landroidx/compose/foundation/lazy/grid/u;", "result", "visibleItemsStayedTheSame", "g", "(Landroidx/compose/foundation/lazy/grid/u;Z)V", "Landroidx/compose/foundation/lazy/grid/l;", "itemProvider", "firstItemIndex", "H", "(Landroidx/compose/foundation/lazy/grid/l;I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/grid/a0;", "Landroidx/compose/foundation/lazy/grid/d0;", "b", "Landroidx/compose/foundation/lazy/grid/d0;", "scrollPosition", "Ln0/i1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "layoutInfoState", "La0/l;", "d", "La0/l;", "n", "()La0/l;", "internalInteractionSource", "<set-?>", "e", "F", "y", "()F", "scrollToBeConsumed", "Landroidx/compose/foundation/gestures/n0;", "scrollableState", "I", "getNumMeasurePasses$foundation_release", "()I", "numMeasurePasses", "h", "Z", "getPrefetchingEnabled$foundation_release", "()Z", "setPrefetchingEnabled$foundation_release", "(Z)V", "prefetchingEnabled", "Landroidx/compose/ui/layout/e1;", "i", "Landroidx/compose/ui/layout/e1;", "w", "()Landroidx/compose/ui/layout/e1;", "remeasurement", "Landroidx/compose/ui/layout/RemeasurementModifier;", "j", "Landroidx/compose/ui/layout/RemeasurementModifier;", "x", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "k", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/grid/v;", "l", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "o", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/i;", "m", "Landroidx/compose/foundation/lazy/layout/i;", "()Landroidx/compose/foundation/lazy/layout/i;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/f0;", "Landroidx/compose/foundation/lazy/layout/f0;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/compose/foundation/lazy/layout/f0;", "prefetchState", "Landroidx/compose/foundation/lazy/grid/z;", "Landroidx/compose/foundation/lazy/grid/z;", "prefetchScope", "Landroidx/compose/foundation/lazy/grid/e;", "p", "Landroidx/compose/foundation/lazy/grid/e;", "animateScrollScope", "Landroidx/compose/foundation/lazy/layout/e0;", "q", "Landroidx/compose/foundation/lazy/layout/e0;", "t", "()Landroidx/compose/foundation/lazy/layout/e0;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/q0;", "r", "u", "()Ln0/i1;", "placementScopeInvalidator", "s", "measurementScopeInvalidator", "getCanScrollForward", "canScrollForward", "getCanScrollBackward", "E", "canScrollBackward", "numOfItemsToTeleport", "()Landroidx/compose/foundation/lazy/grid/s;", "z", "slotsPerLine", "Ll2/d;", "()Ll2/d;", "density", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class LazyGridState implements InterfaceC1928n0 {

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: w */
    @NotNull
    public static final InterfaceC81233k<LazyGridState, ?> f10478w = C81223a.m256787a(C2087a.f10500d, C2088b.f10501d);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2096a0 prefetchStrategy;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C2102d0 scrollPosition;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<C2125u> layoutInfoState;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0016l internalInteractionSource;

    /* renamed from: e, reason: from kotlin metadata */
    public float scrollToBeConsumed;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1928n0 scrollableState;

    /* renamed from: g, reason: from kotlin metadata */
    public int numMeasurePasses;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean prefetchingEnabled;

    /* renamed from: i, reason: from kotlin metadata */
    public InterfaceC3304e1 remeasurement;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final RemeasurementModifier remeasurementModifier;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final AwaitFirstLayoutModifier awaitLayoutModifier;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final LazyLayoutItemAnimator<C2126v> itemAnimator;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C2165i beyondBoundsInfo;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C2160f0 prefetchState;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2130z prefetchScope;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C2103e animateScrollScope;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C2158e0 pinnedItems;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Unit> placementScopeInvalidator;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Unit> measurementScopeInvalidator;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 canScrollForward;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 canScrollBackward;

    /* compiled from: LazyGridState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "it", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/foundation/lazy/grid/LazyGridState;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$a */
    public static final class C2087a extends Lambda implements Function2<InterfaceC81235m, LazyGridState, List<? extends Integer>> {

        /* renamed from: d */
        public static final C2087a f10500d = new C2087a();

        public C2087a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull LazyGridState lazyGridState) {
            return C41063f.m123530q(Integer.valueOf(lazyGridState.m7788l()), Integer.valueOf(lazyGridState.m7789m()));
        }
    }

    /* compiled from: LazyGridState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "it", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Landroidx/compose/foundation/lazy/grid/LazyGridState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$b */
    public static final class C2088b extends Lambda implements Function1<List<? extends Integer>, LazyGridState> {

        /* renamed from: d */
        public static final C2088b f10501d = new C2088b();

        public C2088b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyGridState invoke(@NotNull List<Integer> list) {
            return new LazyGridState(list.get(0).intValue(), list.get(1).intValue());
        }
    }

    /* compiled from: LazyGridState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridState$c;", "", "<init>", "()V", "Lx0/k;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<LazyGridState, ?> m7805a() {
            return LazyGridState.f10478w;
        }

        public Companion() {
        }
    }

    /* compiled from: LazyGridState.kt */
    @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"androidx/compose/foundation/lazy/grid/LazyGridState$d", "Landroidx/compose/foundation/lazy/grid/z;", "", "lineIndex", "", "Landroidx/compose/foundation/lazy/layout/f0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/util/List;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$d */
    public static final class C2090d implements InterfaceC2130z {
        public C2090d() {
        }

        @Override // androidx.compose.foundation.lazy.grid.InterfaceC2130z
        @NotNull
        /* renamed from: a */
        public List<C2160f0.b> mo7806a(int lineIndex) {
            ArrayList arrayList = new ArrayList();
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            LazyGridState lazyGridState = LazyGridState.this;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            try {
                List<Pair<Integer, C42753b>> listInvoke = ((C2125u) lazyGridState.layoutInfoState.getValue()).m7930p().invoke(Integer.valueOf(lineIndex));
                int size = listInvoke.size();
                for (int i14 = 0; i14 < size; i14++) {
                    Pair<Integer, C42753b> pair = listInvoke.get(i14);
                    arrayList.add(lazyGridState.getPrefetchState().m8059e(pair.m122970e().intValue(), pair.m122971f().getValue()));
                }
                Unit unit = Unit.f159932a;
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                return arrayList;
            } catch (Throwable th4) {
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                throw th4;
            }
        }
    }

    /* compiled from: LazyGridState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/p0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/p0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$e */
    public static final class C2091e extends Lambda implements Function1<InterfaceC2180p0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f10504e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2091e(int i14) {
            super(1);
            this.f10504e = i14;
        }

        /* renamed from: a */
        public final void m7807a(@NotNull InterfaceC2180p0 interfaceC2180p0) {
            InterfaceC2096a0 interfaceC2096a0 = LazyGridState.this.prefetchStrategy;
            int i14 = this.f10504e;
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            companion.m265775m(abstractC84454kM265768d, companion.m265770f(abstractC84454kM265768d), abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null);
            interfaceC2096a0.mo7810a(interfaceC2180p0, i14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2180p0 interfaceC2180p0) {
            m7807a(interfaceC2180p0);
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyGridState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.grid.LazyGridState", m123675f = "LazyGridState.kt", m123676l = {370, 371}, m123677m = "scroll")
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$f */
    public static final class C2092f extends ContinuationImpl {

        /* renamed from: d */
        public Object f10505d;

        /* renamed from: e */
        public Object f10506e;

        /* renamed from: f */
        public Object f10507f;

        /* renamed from: g */
        public /* synthetic */ Object f10508g;

        /* renamed from: i */
        public int f10510i;

        public C2092f(Continuation<? super C2092f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10508g = obj;
            this.f10510i |= Integer.MIN_VALUE;
            return LazyGridState.this.scroll(null, null, this);
        }
    }

    /* compiled from: LazyGridState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", m123675f = "LazyGridState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$g */
    public static final class C2093g extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10511d;

        /* renamed from: f */
        public final /* synthetic */ int f10513f;

        /* renamed from: g */
        public final /* synthetic */ int f10514g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2093g(int i14, int i15, Continuation<? super C2093g> continuation) {
            super(2, continuation);
            this.f10513f = i14;
            this.f10514g = i15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return LazyGridState.this.new C2093g(this.f10513f, this.f10514g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f10511d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LazyGridState.this.m7781G(this.f10513f, this.f10514g, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((C2093g) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyGridState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.grid.LazyGridState$h */
    public static final class C2094h extends Lambda implements Function1<Float, Float> {
        public C2094h() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Float m7809a(float f14) {
            return Float.valueOf(-LazyGridState.this.m7779B(-f14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m7809a(f14.floatValue());
        }
    }

    public LazyGridState() {
        this(0, 0, null, 7, null);
    }

    /* renamed from: D */
    public static /* synthetic */ Object m7770D(LazyGridState lazyGridState, int i14, int i15, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        return lazyGridState.m7780C(i14, i15, continuation);
    }

    /* renamed from: E */
    private void m7771E(boolean z14) {
        this.canScrollBackward.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F */
    private void m7772F(boolean z14) {
        this.canScrollForward.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static /* synthetic */ void m7777h(LazyGridState lazyGridState, C2125u c2125u, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        lazyGridState.m7784g(c2125u, z14);
    }

    /* renamed from: A */
    public final void m7778A(float delta, InterfaceC2123s layoutInfo) {
        if (this.prefetchingEnabled) {
            this.prefetchStrategy.mo7811c(this.prefetchScope, delta, layoutInfo);
        }
    }

    /* renamed from: B */
    public final float m7779B(float distance) {
        if ((distance < 0.0f && !getCanScrollForward()) || (distance > 0.0f && !getCanScrollBackward())) {
            return 0.0f;
        }
        if (Math.abs(this.scrollToBeConsumed) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.scrollToBeConsumed).toString());
        }
        float f14 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f14;
        if (Math.abs(f14) > 0.5f) {
            C2125u value = this.layoutInfoState.getValue();
            float f15 = this.scrollToBeConsumed;
            if (value.m7932r(C38171b.m114355d(f15))) {
                m7784g(value, true);
                C2182q0.m8182d(this.placementScopeInvalidator);
                m7778A(f15 - this.scrollToBeConsumed, value);
            } else {
                InterfaceC3304e1 interfaceC3304e1 = this.remeasurement;
                if (interfaceC3304e1 != null) {
                    interfaceC3304e1.mo14042f();
                }
                m7778A(f15 - this.scrollToBeConsumed, m7792p());
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f16 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f16;
    }

    /* renamed from: C */
    public final Object m7780C(int i14, int i15, @NotNull Continuation<? super Unit> continuation) {
        Object objM6972a = InterfaceC1928n0.m6972a(this, null, new C2093g(i14, i15, null), continuation, 1, null);
        return objM6972a == C23268a.m68194g() ? objM6972a : Unit.f159932a;
    }

    /* renamed from: G */
    public final void m7781G(int index, int scrollOffset, boolean forceRemeasure) {
        if (this.scrollPosition.m7830a() != index || this.scrollPosition.m7832c() != scrollOffset) {
            this.itemAnimator.m7989o();
        }
        this.scrollPosition.m7833d(index, scrollOffset);
        if (!forceRemeasure) {
            C2182q0.m8182d(this.measurementScopeInvalidator);
            return;
        }
        InterfaceC3304e1 interfaceC3304e1 = this.remeasurement;
        if (interfaceC3304e1 != null) {
            interfaceC3304e1.mo14042f();
        }
    }

    /* renamed from: H */
    public final int m7782H(@NotNull InterfaceC2116l itemProvider, int firstItemIndex) {
        return this.scrollPosition.m7839j(itemProvider, firstItemIndex);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    /* renamed from: f */
    public final Object m7783f(int i14, int i15, @NotNull Continuation<? super Unit> continuation) {
        Object objM8048d = C2159f.m8048d(this.animateScrollScope, i14, i15, m7795s(), m7787k(), continuation);
        return objM8048d == C23268a.m68194g() ? objM8048d : Unit.f159932a;
    }

    /* renamed from: g */
    public final void m7784g(@NotNull C2125u result, boolean visibleItemsStayedTheSame) {
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        m7771E(result.m7924j());
        m7772F(result.getCanScrollForward());
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.m7838i(result.getFirstVisibleLineScrollOffset());
        } else {
            this.scrollPosition.m7837h(result);
            if (this.prefetchingEnabled) {
                this.prefetchStrategy.mo7812d(this.prefetchScope, result);
            }
        }
        this.numMeasurePasses++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean getCanScrollBackward() {
        return ((Boolean) this.canScrollBackward.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean getCanScrollForward() {
        return ((Boolean) this.canScrollForward.getValue()).booleanValue();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final AwaitFirstLayoutModifier getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final C2165i getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC42755d m7787k() {
        return this.layoutInfoState.getValue().getDensity();
    }

    /* renamed from: l */
    public final int m7788l() {
        return this.scrollPosition.m7830a();
    }

    /* renamed from: m */
    public final int m7789m() {
        return this.scrollPosition.m7832c();
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final InterfaceC0016l getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    @NotNull
    /* renamed from: o */
    public final LazyLayoutItemAnimator<C2126v> m7791o() {
        return this.itemAnimator;
    }

    @NotNull
    /* renamed from: p */
    public final InterfaceC2123s m7792p() {
        return this.layoutInfoState.getValue();
    }

    @NotNull
    /* renamed from: q */
    public final InterfaceC53449i1<Unit> m7793q() {
        return this.measurementScopeInvalidator;
    }

    @NotNull
    /* renamed from: r */
    public final IntRange m7794r() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    /* renamed from: s */
    public final int m7795s() {
        return m7802z() * 100;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0069, code lost:
    
        if (r5.scroll(r6, r7, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object scroll(@org.jetbrains.annotations.NotNull androidx.compose.foundation.EnumC2657v0 r6, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.foundation.gestures.InterfaceC1916h0, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.grid.LazyGridState.C2092f
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.grid.LazyGridState$f r0 = (androidx.compose.foundation.lazy.grid.LazyGridState.C2092f) r0
            int r1 = r0.f10510i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10510i = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.grid.LazyGridState$f r0 = new androidx.compose.foundation.lazy.grid.LazyGridState$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f10508g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f10510i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L46
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.m122984b(r8)
            goto L6c
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            java.lang.Object r5 = r0.f10507f
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r5 = r0.f10506e
            r6 = r5
            androidx.compose.foundation.v0 r6 = (androidx.compose.foundation.EnumC2657v0) r6
            java.lang.Object r5 = r0.f10505d
            androidx.compose.foundation.lazy.grid.LazyGridState r5 = (androidx.compose.foundation.lazy.grid.LazyGridState) r5
            kotlin.ResultKt.m122984b(r8)
            goto L5a
        L46:
            kotlin.ResultKt.m122984b(r8)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r8 = r5.awaitLayoutModifier
            r0.f10505d = r5
            r0.f10506e = r6
            r0.f10507f = r7
            r0.f10510i = r4
            java.lang.Object r8 = r8.waitForFirstLayout(r0)
            if (r8 != r1) goto L5a
            goto L6b
        L5a:
            androidx.compose.foundation.gestures.n0 r5 = r5.scrollableState
            r8 = 0
            r0.f10505d = r8
            r0.f10506e = r8
            r0.f10507f = r8
            r0.f10510i = r3
            java.lang.Object r5 = r5.scroll(r6, r7, r0)
            if (r5 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.grid.LazyGridState.scroll(androidx.compose.foundation.v0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final C2158e0 getPinnedItems() {
        return this.pinnedItems;
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC53449i1<Unit> m7797u() {
        return this.placementScopeInvalidator;
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final C2160f0 getPrefetchState() {
        return this.prefetchState;
    }

    /* renamed from: w, reason: from getter */
    public final InterfaceC3304e1 getRemeasurement() {
        return this.remeasurement;
    }

    @NotNull
    /* renamed from: x, reason: from getter */
    public final RemeasurementModifier getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    /* renamed from: y, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    /* renamed from: z */
    public final int m7802z() {
        return this.layoutInfoState.getValue().getSlotsPerLine();
    }

    public LazyGridState(int i14, int i15, @NotNull InterfaceC2096a0 interfaceC2096a0) {
        this.prefetchStrategy = interfaceC2096a0;
        C2102d0 c2102d0 = new C2102d0(i14, i15);
        this.scrollPosition = c2102d0;
        this.layoutInfoState = C53493s2.m167623j(C2112i0.f10574a, C53493s2.m167625l());
        this.internalInteractionSource = C0015k.m16a();
        this.scrollableState = C1930o0.m6976a(new C2094h());
        this.prefetchingEnabled = true;
        this.remeasurementModifier = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.grid.LazyGridState$remeasurementModifier$1
            @Override // androidx.compose.p019ui.layout.RemeasurementModifier
            public void onRemeasurementAvailable(@NotNull InterfaceC3304e1 remeasurement) {
                this.this$0.remeasurement = remeasurement;
            }

            @Override // androidx.compose.p019ui.layout.RemeasurementModifier, androidx.compose.ui.Modifier.Element, androidx.compose.p019ui.Modifier
            @NotNull
            public /* bridge */ /* synthetic */ Modifier then(@NotNull Modifier modifier) {
                return super.then(modifier);
            }
        };
        this.awaitLayoutModifier = new AwaitFirstLayoutModifier();
        this.itemAnimator = new LazyLayoutItemAnimator<>();
        this.beyondBoundsInfo = new C2165i();
        this.prefetchState = new C2160f0(interfaceC2096a0.m7813b(), new C2091e(i14));
        this.prefetchScope = new C2090d();
        this.animateScrollScope = new C2103e(this);
        this.pinnedItems = new C2158e0();
        c2102d0.getNearestRangeState();
        this.placementScopeInvalidator = C2182q0.m8181c(null, 1, null);
        this.measurementScopeInvalidator = C2182q0.m8181c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = C53513x2.m167685f(bool, null, 2, null);
        this.canScrollBackward = C53513x2.m167685f(bool, null, 2, null);
    }

    public /* synthetic */ LazyGridState(int i14, int i15, InterfaceC2096a0 interfaceC2096a0, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i14, (i16 & 2) != 0 ? 0 : i15, (i16 & 4) != 0 ? C2098b0.m7816b(0, 1, null) : interfaceC2096a0);
    }

    public LazyGridState(int i14, int i15) {
        this(i14, i15, C2098b0.m7816b(0, 1, null));
    }
}
