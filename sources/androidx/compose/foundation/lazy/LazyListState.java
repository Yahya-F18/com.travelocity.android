package androidx.compose.foundation.lazy;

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
import java.util.List;
import kotlin.AnimationState;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C76885b2;
import kotlin.C76914j;
import kotlin.C76922l;
import kotlin.C76926m;
import kotlin.C76936o1;
import kotlin.C76954t1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC76972z1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0014j;
import p002a0.InterfaceC0016l;
import p396l2.InterfaceC42755d;
import p723x0.C81223a;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;
import p760y0.AbstractC84454k;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: LazyListState.kt */
@Metadata(m122959d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u008e\u00012\u00020\u0001:\u0001AB'\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\tJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J$\u0010\u0019\u001a\u00020\u000e2\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0019\u0010\u001aJ'\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJA\u0010'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2'\u0010&\u001a#\b\u0001\u0012\u0004\u0012\u00020\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0#\u0012\u0006\u0012\u0004\u0018\u00010$0!¢\u0006\u0002\b%H\u0096@¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\nH\u0000¢\u0006\u0004\b,\u0010*J$\u0010-\u001a\u00020\u000e2\b\b\u0001\u0010\u0017\u001a\u00020\u00022\b\b\u0002\u0010\u0018\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b-\u0010\u001aJ)\u00102\u001a\u00020\u000e2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u001b2\b\b\u0002\u00101\u001a\u00020\u001bH\u0000¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0002H\u0000¢\u0006\u0004\b7\u00108R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010@\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001b8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R(\u0010E\u001a\u0004\u0018\u00010.2\b\u0010;\u001a\u0004\u0018\u00010.8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010O\u001a\b\u0012\u0004\u0012\u00020.0N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010PR\u001a\u0010V\u001a\u00020Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR$\u0010Y\u001a\u00020\n2\u0006\u0010;\u001a\u00020\n8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\bW\u0010XR\u0014\u0010Z\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R$\u0010`\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u00028\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\"\u0010d\u001a\u00020\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b2\u0010=\u001a\u0004\ba\u0010?\"\u0004\bb\u0010cR(\u0010j\u001a\u0004\u0018\u00010e2\b\u0010;\u001a\u0004\u0018\u00010e8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010iR\u001a\u0010p\u001a\u00020k8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u001a\u0010u\u001a\u00020q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bl\u0010tR \u0010|\u001a\b\u0012\u0004\u0012\u00020w0v8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bx\u0010y\u001a\u0004\bz\u0010{R\u001c\u0010\u0081\u0001\u001a\u00020}8\u0000X\u0080\u0004¢\u0006\r\n\u0004\b~\u0010\u007f\u001a\u0005\br\u0010\u0080\u0001R \u0010\u0087\u0001\u001a\u00030\u0082\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\u0017\u0010\u008a\u0001\u001a\u00030\u0088\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b>\u0010\u0089\u0001R \u0010\u0090\u0001\u001a\u00030\u008b\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R$\u0010\u0094\u0001\u001a\u00030\u0091\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0004\bT\u0010P\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R.\u0010\u0097\u0001\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001b8V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0004\bz\u0010P\u001a\u0005\b\u0095\u0001\u0010?\"\u0005\b\u0096\u0001\u0010cR.\u0010\u009a\u0001\u001a\u00020\u001b2\u0006\u0010;\u001a\u00020\u001b8V@RX\u0096\u008e\u0002¢\u0006\u0014\n\u0005\b\u0098\u0001\u0010P\u001a\u0005\b\u0099\u0001\u0010?\"\u0004\b]\u0010cR%\u0010\u009c\u0001\u001a\u00030\u0091\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\b\u0092\u0001\u0010P\u001a\u0006\b\u009b\u0001\u0010\u0093\u0001R'\u0010¡\u0001\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0005\u0012\u00030\u009e\u00010\u009d\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b~\u0010_R\u0012\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010_R\u0013\u0010\r\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010¢\u0001R\u0015\u0010¥\u0001\u001a\u00030£\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010¤\u0001R\u0015\u0010\u0012\u001a\u00020\u00118@X\u0080\u0004¢\u0006\u0007\u001a\u0005\bx\u0010¦\u0001R!\u0010«\u0001\u001a\u00030§\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b\u009f\u0001\u0010¨\u0001*\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010¬\u0001\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¬\u0001\u0010?R\u0016\u0010®\u0001\u001a\u00020\n8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010X\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¯\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState;", "Landroidx/compose/foundation/gestures/n0;", "", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/v;", "prefetchStrategy", "<init>", "(IILandroidx/compose/foundation/lazy/v;)V", "(II)V", "", "delta", "Landroidx/compose/foundation/lazy/q;", "layoutInfo", "", "E", "(FLandroidx/compose/foundation/lazy/q;)V", "Ll2/d;", "density", "Lxv3/o0;", "coroutineScope", "L", "(FLl2/d;Lxv3/o0;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "G", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRemeasure", "K", "(IIZ)V", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/h0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatchRawDelta", "(F)F", "distance", "F", "g", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "result", "isLookingAhead", "visibleItemsStayedTheSame", "i", "(Landroidx/compose/foundation/lazy/LazyListMeasureResult;ZZ)V", "Landroidx/compose/foundation/lazy/m;", "itemProvider", "firstItemIndex", "M", "(Landroidx/compose/foundation/lazy/m;I)I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/v;", "<set-?>", "b", "Z", "p", "()Z", "hasLookaheadPassOccurred", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "y", "()Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "postLookaheadLayoutInfo", "Landroidx/compose/foundation/lazy/y;", "d", "Landroidx/compose/foundation/lazy/y;", "scrollPosition", "Landroidx/compose/foundation/lazy/f;", "e", "Landroidx/compose/foundation/lazy/f;", "animateScrollScope", "Ln0/i1;", "layoutInfoState", "Ln0/i1;", "La0/l;", PhoneLaunchActivity.TAG, "La0/l;", "r", "()La0/l;", "internalInteractionSource", "D", "()F", "scrollToBeConsumed", "scrollableState", "Landroidx/compose/foundation/gestures/n0;", "h", "I", "getNumMeasurePasses$foundation_release", "()I", "numMeasurePasses", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "(Z)V", "prefetchingEnabled", "Landroidx/compose/ui/layout/e1;", "j", "Landroidx/compose/ui/layout/e1;", "A", "()Landroidx/compose/ui/layout/e1;", "remeasurement", "Landroidx/compose/ui/layout/RemeasurementModifier;", "k", "Landroidx/compose/ui/layout/RemeasurementModifier;", "B", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "l", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/s;", "m", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "s", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/i;", "n", "Landroidx/compose/foundation/lazy/layout/i;", "()Landroidx/compose/foundation/lazy/layout/i;", "beyondBoundsInfo", "Landroidx/compose/foundation/lazy/layout/f0;", "o", "Landroidx/compose/foundation/lazy/layout/f0;", "z", "()Landroidx/compose/foundation/lazy/layout/f0;", "prefetchState", "Landroidx/compose/foundation/lazy/u;", "Landroidx/compose/foundation/lazy/u;", "prefetchScope", "Landroidx/compose/foundation/lazy/layout/e0;", "q", "Landroidx/compose/foundation/lazy/layout/e0;", "w", "()Landroidx/compose/foundation/lazy/layout/e0;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/q0;", "u", "()Ln0/i1;", "measurementScopeInvalidator", "getCanScrollForward", "J", "canScrollForward", "t", "getCanScrollBackward", "canScrollBackward", "x", "placementScopeInvalidator", "Lv/k;", "Lv/m;", Defaults.ABLY_VERSION_PARAM, "Lv/k;", "_scrollDeltaBetweenPasses", "()Landroidx/compose/foundation/lazy/q;", "La0/j;", "()La0/j;", "interactionSource", "()Ll2/d;", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/LazyListState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "C", "scrollDeltaBetweenPasses", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class LazyListState implements InterfaceC1928n0 {

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: x */
    @NotNull
    public static final InterfaceC81233k<LazyListState, ?> f10395x = C81223a.m256787a(C2068a.f10418d, C2069b.f10419d);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2250v prefetchStrategy;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean hasLookaheadPassOccurred;

    /* renamed from: c, reason: from kotlin metadata */
    public LazyListMeasureResult postLookaheadLayoutInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C2253y scrollPosition;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C2085f animateScrollScope;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0016l internalInteractionSource;

    /* renamed from: g, reason: from kotlin metadata */
    public float scrollToBeConsumed;

    /* renamed from: h, reason: from kotlin metadata */
    public int numMeasurePasses;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean prefetchingEnabled;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC3304e1 remeasurement;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final RemeasurementModifier remeasurementModifier;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final AwaitFirstLayoutModifier awaitLayoutModifier;

    @NotNull
    private final InterfaceC53449i1<LazyListMeasureResult> layoutInfoState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final LazyLayoutItemAnimator<C2206s> itemAnimator;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C2165i beyondBoundsInfo;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C2160f0 prefetchState;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC2249u prefetchScope;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C2158e0 pinnedItems;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Unit> measurementScopeInvalidator;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 canScrollForward;

    @NotNull
    private final InterfaceC1928n0 scrollableState;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 canScrollBackward;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Unit> placementScopeInvalidator;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public AnimationState<Float, C76926m> _scrollDeltaBetweenPasses;

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/foundation/lazy/LazyListState;", "it", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/foundation/lazy/LazyListState;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$a */
    public static final class C2068a extends Lambda implements Function2<InterfaceC81235m, LazyListState, List<? extends Integer>> {

        /* renamed from: d */
        public static final C2068a f10418d = new C2068a();

        public C2068a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<Integer> invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull LazyListState lazyListState) {
            return C41063f.m123530q(Integer.valueOf(lazyListState.m7712n()), Integer.valueOf(lazyListState.m7713o()));
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "it", "Landroidx/compose/foundation/lazy/LazyListState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Landroidx/compose/foundation/lazy/LazyListState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$b */
    public static final class C2069b extends Lambda implements Function1<List<? extends Integer>, LazyListState> {

        /* renamed from: d */
        public static final C2069b f10419d = new C2069b();

        public C2069b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyListState invoke(@NotNull List<Integer> list) {
            return new LazyListState(list.get(0).intValue(), list.get(1).intValue());
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\u0006\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/lazy/LazyListState$c;", "", "<init>", "()V", "Lx0/k;", "Landroidx/compose/foundation/lazy/LazyListState;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<LazyListState, ?> m7727a() {
            return LazyListState.f10395x;
        }

        public Companion() {
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"androidx/compose/foundation/lazy/LazyListState$d", "Landroidx/compose/foundation/lazy/u;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Landroidx/compose/foundation/lazy/layout/f0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroidx/compose/foundation/lazy/layout/f0$b;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$d */
    public static final class C2071d implements InterfaceC2249u {
        public C2071d() {
        }

        @Override // androidx.compose.foundation.lazy.InterfaceC2249u
        @NotNull
        /* renamed from: a */
        public C2160f0.b mo7728a(int index) {
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            LazyListState lazyListState = LazyListState.this;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            try {
                long jM7677l = ((LazyListMeasureResult) lazyListState.layoutInfoState.getValue()).getChildConstraints();
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                return LazyListState.this.getPrefetchState().m8059e(index, jM7677l);
            } catch (Throwable th4) {
                companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                throw th4;
            }
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/layout/p0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/layout/p0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$e */
    public static final class C2072e extends Lambda implements Function1<InterfaceC2180p0, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f10422e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2072e(int i14) {
            super(1);
            this.f10422e = i14;
        }

        /* renamed from: a */
        public final void m7729a(@NotNull InterfaceC2180p0 interfaceC2180p0) {
            InterfaceC2250v interfaceC2250v = LazyListState.this.prefetchStrategy;
            int i14 = this.f10422e;
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            companion.m265775m(abstractC84454kM265768d, companion.m265770f(abstractC84454kM265768d), abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null);
            interfaceC2250v.mo7732a(interfaceC2180p0, i14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2180p0 interfaceC2180p0) {
            m7729a(interfaceC2180p0);
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.LazyListState", m123675f = "LazyListState.kt", m123676l = {388, 389}, m123677m = "scroll")
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$f */
    public static final class C2073f extends ContinuationImpl {

        /* renamed from: d */
        public Object f10423d;

        /* renamed from: e */
        public Object f10424e;

        /* renamed from: f */
        public Object f10425f;

        /* renamed from: g */
        public /* synthetic */ Object f10426g;

        /* renamed from: i */
        public int f10428i;

        public C2073f(Continuation<? super C2073f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f10426g = obj;
            this.f10428i |= Integer.MIN_VALUE;
            return LazyListState.this.scroll(null, null, this);
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.LazyListState$scrollToItem$2", m123675f = "LazyListState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$g */
    public static final class C2074g extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10429d;

        /* renamed from: f */
        public final /* synthetic */ int f10431f;

        /* renamed from: g */
        public final /* synthetic */ int f10432g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2074g(int i14, int i15, Continuation<? super C2074g> continuation) {
            super(2, continuation);
            this.f10431f = i14;
            this.f10432g = i15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return LazyListState.this.new C2074g(this.f10431f, this.f10432g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f10429d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LazyListState.this.m7704K(this.f10431f, this.f10432g, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((C2074g) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$h */
    public static final class C2075h extends Lambda implements Function1<Float, Float> {
        public C2075h() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Float m7731a(float f14) {
            return Float.valueOf(-LazyListState.this.m7700F(-f14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m7731a(f14.floatValue());
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$1", m123675f = "LazyListState.kt", m123676l = {578}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$i */
    public static final class C2076i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10434d;

        public C2076i(Continuation<? super C2076i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return LazyListState.this.new C2076i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f10434d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AnimationState animationState = LazyListState.this._scrollDeltaBetweenPasses;
                Float fM123671c = Boxing.m123671c(0.0f);
                C76936o1 c76936o1M240972l = C76914j.m240972l(0.0f, 400.0f, Boxing.m123671c(0.5f), 1, null);
                this.f10434d = 1;
                if (C76954t1.m241113j(animationState, fM123671c, c76936o1M240972l, true, null, this, 8, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C2076i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyListState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.LazyListState$updateScrollDeltaForPostLookahead$2$2", m123675f = "LazyListState.kt", m123676l = {587}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.LazyListState$j */
    public static final class C2077j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f10436d;

        public C2077j(Continuation<? super C2077j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return LazyListState.this.new C2077j(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f10436d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AnimationState animationState = LazyListState.this._scrollDeltaBetweenPasses;
                Float fM123671c = Boxing.m123671c(0.0f);
                C76936o1 c76936o1M240972l = C76914j.m240972l(0.0f, 400.0f, Boxing.m123671c(0.5f), 1, null);
                this.f10436d = 1;
                if (C76954t1.m241113j(animationState, fM123671c, c76936o1M240972l, true, null, this, 8, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C2077j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public LazyListState() {
        this(0, 0, null, 7, null);
    }

    /* renamed from: H */
    public static /* synthetic */ Object m7687H(LazyListState lazyListState, int i14, int i15, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        return lazyListState.m7701G(i14, i15, continuation);
    }

    /* renamed from: h */
    public static /* synthetic */ Object m7693h(LazyListState lazyListState, int i14, int i15, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        return lazyListState.m7707g(i14, i15, continuation);
    }

    /* renamed from: j */
    public static /* synthetic */ void m7694j(LazyListState lazyListState, LazyListMeasureResult lazyListMeasureResult, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            z15 = false;
        }
        lazyListState.m7708i(lazyListMeasureResult, z14, z15);
    }

    /* renamed from: A, reason: from getter */
    public final InterfaceC3304e1 getRemeasurement() {
        return this.remeasurement;
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final RemeasurementModifier getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    /* renamed from: C */
    public final float m7697C() {
        return this._scrollDeltaBetweenPasses.getValue().floatValue();
    }

    /* renamed from: D, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    /* renamed from: E */
    public final void m7699E(float delta, InterfaceC2204q layoutInfo) {
        if (this.prefetchingEnabled) {
            this.prefetchStrategy.mo7733c(this.prefetchScope, delta, layoutInfo);
        }
    }

    /* renamed from: F */
    public final float m7700F(float distance) {
        if ((distance < 0.0f && !getCanScrollForward()) || (distance > 0.0f && !getCanScrollBackward())) {
            return 0.0f;
        }
        if (Math.abs(this.scrollToBeConsumed) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.scrollToBeConsumed).toString());
        }
        float f14 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f14;
        if (Math.abs(f14) > 0.5f) {
            LazyListMeasureResult value = this.layoutInfoState.getValue();
            float f15 = this.scrollToBeConsumed;
            int iRound = Math.round(f15);
            LazyListMeasureResult lazyListMeasureResult = this.postLookaheadLayoutInfo;
            boolean zM7683r = value.m7683r(iRound, !this.hasLookaheadPassOccurred);
            if (zM7683r && lazyListMeasureResult != null) {
                zM7683r = lazyListMeasureResult.m7683r(iRound, true);
            }
            if (zM7683r) {
                m7708i(value, this.hasLookaheadPassOccurred, true);
                C2182q0.m8182d(this.placementScopeInvalidator);
                m7699E(f15 - this.scrollToBeConsumed, value);
            } else {
                InterfaceC3304e1 interfaceC3304e1 = this.remeasurement;
                if (interfaceC3304e1 != null) {
                    interfaceC3304e1.mo14042f();
                }
                m7699E(f15 - this.scrollToBeConsumed, m7718t());
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f16 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f16;
    }

    /* renamed from: G */
    public final Object m7701G(int i14, int i15, @NotNull Continuation<? super Unit> continuation) {
        Object objM6972a = InterfaceC1928n0.m6972a(this, null, new C2074g(i14, i15, null), continuation, 1, null);
        return objM6972a == C23268a.m68194g() ? objM6972a : Unit.f159932a;
    }

    /* renamed from: I */
    public final void m7702I(boolean z14) {
        this.canScrollBackward.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: J */
    public final void m7703J(boolean z14) {
        this.canScrollForward.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: K */
    public final void m7704K(int index, int scrollOffset, boolean forceRemeasure) {
        if (this.scrollPosition.m8449a() != index || this.scrollPosition.m8451c() != scrollOffset) {
            this.itemAnimator.m7989o();
        }
        this.scrollPosition.m8452d(index, scrollOffset);
        if (!forceRemeasure) {
            C2182q0.m8182d(this.measurementScopeInvalidator);
            return;
        }
        InterfaceC3304e1 interfaceC3304e1 = this.remeasurement;
        if (interfaceC3304e1 != null) {
            interfaceC3304e1.mo14042f();
        }
    }

    /* renamed from: L */
    public final void m7705L(float delta, InterfaceC42755d density, InterfaceC84103o0 coroutineScope) {
        if (delta <= density.mo6765w1(C2079a0.f10442a)) {
            return;
        }
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            float fFloatValue = this._scrollDeltaBetweenPasses.getValue().floatValue();
            if (this._scrollDeltaBetweenPasses.getIsRunning()) {
                this._scrollDeltaBetweenPasses = C76922l.m241018g(this._scrollDeltaBetweenPasses, fFloatValue - delta, 0.0f, 0L, 0L, false, 30, null);
                C84086k.m264625d(coroutineScope, null, null, new C2076i(null), 3, null);
            } else {
                this._scrollDeltaBetweenPasses = new AnimationState<>(C76885b2.m240862e(FloatCompanionObject.f160314a), Float.valueOf(-delta), null, 0L, 0L, false, 60, null);
                C84086k.m264625d(coroutineScope, null, null, new C2077j(null), 3, null);
            }
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        } catch (Throwable th4) {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            throw th4;
        }
    }

    /* renamed from: M */
    public final int m7706M(@NotNull InterfaceC2200m itemProvider, int firstItemIndex) {
        return this.scrollPosition.m8458j(itemProvider, firstItemIndex);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    /* renamed from: g */
    public final Object m7707g(int i14, int i15, @NotNull Continuation<? super Unit> continuation) {
        Object objM8048d = C2159f.m8048d(this.animateScrollScope, i14, i15, 100, m7711m(), continuation);
        return objM8048d == C23268a.m68194g() ? objM8048d : Unit.f159932a;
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

    /* renamed from: i */
    public final void m7708i(@NotNull LazyListMeasureResult result, boolean isLookingAhead, boolean visibleItemsStayedTheSame) {
        if (!isLookingAhead && this.hasLookaheadPassOccurred) {
            this.postLookaheadLayoutInfo = result;
            return;
        }
        if (isLookingAhead) {
            this.hasLookaheadPassOccurred = true;
        }
        m7702I(result.m7675j());
        m7703J(result.getCanScrollForward());
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.m8457i(result.getFirstVisibleItemScrollOffset());
        } else {
            this.scrollPosition.m8456h(result);
            if (this.prefetchingEnabled) {
                this.prefetchStrategy.mo7734d(this.prefetchScope, result);
            }
        }
        if (isLookingAhead) {
            m7705L(result.getScrollBackAmount(), result.getDensity(), result.getCoroutineScope());
        }
        this.numMeasurePasses++;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final AwaitFirstLayoutModifier getAwaitLayoutModifier() {
        return this.awaitLayoutModifier;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final C2165i getBeyondBoundsInfo() {
        return this.beyondBoundsInfo;
    }

    @NotNull
    /* renamed from: m */
    public final InterfaceC42755d m7711m() {
        return this.layoutInfoState.getValue().getDensity();
    }

    /* renamed from: n */
    public final int m7712n() {
        return this.scrollPosition.m8449a();
    }

    /* renamed from: o */
    public final int m7713o() {
        return this.scrollPosition.m8451c();
    }

    /* renamed from: p, reason: from getter */
    public final boolean getHasLookaheadPassOccurred() {
        return this.hasLookaheadPassOccurred;
    }

    @NotNull
    /* renamed from: q */
    public final InterfaceC0014j m7715q() {
        return this.internalInteractionSource;
    }

    @NotNull
    /* renamed from: r, reason: from getter */
    public final InterfaceC0016l getInternalInteractionSource() {
        return this.internalInteractionSource;
    }

    @NotNull
    /* renamed from: s */
    public final LazyLayoutItemAnimator<C2206s> m7717s() {
        return this.itemAnimator;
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.LazyListState.C2073f
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.LazyListState$f r0 = (androidx.compose.foundation.lazy.LazyListState.C2073f) r0
            int r1 = r0.f10428i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10428i = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.LazyListState$f r0 = new androidx.compose.foundation.lazy.LazyListState$f
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f10426g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f10428i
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
            java.lang.Object r5 = r0.f10425f
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r5 = r0.f10424e
            r6 = r5
            androidx.compose.foundation.v0 r6 = (androidx.compose.foundation.EnumC2657v0) r6
            java.lang.Object r5 = r0.f10423d
            androidx.compose.foundation.lazy.LazyListState r5 = (androidx.compose.foundation.lazy.LazyListState) r5
            kotlin.ResultKt.m122984b(r8)
            goto L5a
        L46:
            kotlin.ResultKt.m122984b(r8)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r8 = r5.awaitLayoutModifier
            r0.f10423d = r5
            r0.f10424e = r6
            r0.f10425f = r7
            r0.f10428i = r4
            java.lang.Object r8 = r8.waitForFirstLayout(r0)
            if (r8 != r1) goto L5a
            goto L6b
        L5a:
            androidx.compose.foundation.gestures.n0 r5 = r5.scrollableState
            r8 = 0
            r0.f10423d = r8
            r0.f10424e = r8
            r0.f10425f = r8
            r0.f10428i = r3
            java.lang.Object r5 = r5.scroll(r6, r7, r0)
            if (r5 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.LazyListState.scroll(androidx.compose.foundation.v0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: t */
    public final InterfaceC2204q m7718t() {
        return this.layoutInfoState.getValue();
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC53449i1<Unit> m7719u() {
        return this.measurementScopeInvalidator;
    }

    @NotNull
    /* renamed from: v */
    public final IntRange m7720v() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public final C2158e0 getPinnedItems() {
        return this.pinnedItems;
    }

    @NotNull
    /* renamed from: x */
    public final InterfaceC53449i1<Unit> m7722x() {
        return this.placementScopeInvalidator;
    }

    /* renamed from: y, reason: from getter */
    public final LazyListMeasureResult getPostLookaheadLayoutInfo() {
        return this.postLookaheadLayoutInfo;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final C2160f0 getPrefetchState() {
        return this.prefetchState;
    }

    public LazyListState(int i14, int i15, @NotNull InterfaceC2250v interfaceC2250v) {
        this.prefetchStrategy = interfaceC2250v;
        C2253y c2253y = new C2253y(i14, i15);
        this.scrollPosition = c2253y;
        this.animateScrollScope = new C2085f(this);
        this.layoutInfoState = C53493s2.m167623j(C2079a0.f10443b, C53493s2.m167625l());
        this.internalInteractionSource = C0015k.m16a();
        this.scrollableState = C1930o0.m6976a(new C2075h());
        this.prefetchingEnabled = true;
        this.remeasurementModifier = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.LazyListState$remeasurementModifier$1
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
        this.prefetchState = new C2160f0(interfaceC2250v.m8442b(), new C2072e(i14));
        this.prefetchScope = new C2071d();
        this.pinnedItems = new C2158e0();
        c2253y.getNearestRangeState();
        this.measurementScopeInvalidator = C2182q0.m8181c(null, 1, null);
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = C53513x2.m167685f(bool, null, 2, null);
        this.canScrollBackward = C53513x2.m167685f(bool, null, 2, null);
        this.placementScopeInvalidator = C2182q0.m8181c(null, 1, null);
        InterfaceC76972z1<Float, C76926m> interfaceC76972z1M240862e = C76885b2.m240862e(FloatCompanionObject.f160314a);
        Float fValueOf = Float.valueOf(0.0f);
        this._scrollDeltaBetweenPasses = C76922l.m241015d(interfaceC76972z1M240862e, fValueOf, fValueOf, 0L, 0L, false, 56, null);
    }

    public /* synthetic */ LazyListState(int i14, int i15, InterfaceC2250v interfaceC2250v, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i14, (i16 & 2) != 0 ? 0 : i15, (i16 & 4) != 0 ? C2251w.m8444b(0, 1, null) : interfaceC2250v);
    }

    public /* synthetic */ LazyListState(int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this((i16 & 1) != 0 ? 0 : i14, (i16 & 2) != 0 ? 0 : i15);
    }

    public LazyListState(int i14, int i15) {
        this(i14, i15, C2251w.m8444b(0, 1, null));
    }
}
