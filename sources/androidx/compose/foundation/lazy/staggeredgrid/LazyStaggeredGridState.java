package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.C1930o0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier;
import androidx.compose.foundation.lazy.layout.C2158e0;
import androidx.compose.foundation.lazy.layout.C2160f0;
import androidx.compose.foundation.lazy.layout.C2165i;
import androidx.compose.foundation.lazy.layout.C2182q0;
import androidx.compose.foundation.lazy.layout.InterfaceC2185s;
import androidx.compose.foundation.lazy.layout.InterfaceC2192v0;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimator;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3304e1;
import androidx.compose.p019ui.layout.RemeasurementModifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ju3.C38171b;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p396l2.C42753b;
import p396l2.C42765n;
import p723x0.C81223a;
import p723x0.InterfaceC81233k;
import p723x0.InterfaceC81235m;

/* compiled from: LazyStaggeredGridState.kt */
@Metadata(m122959d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000  \u00012\u00020\u0001:\u0001IB#\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bB\u001d\b\u0016\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\t0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\tH\u0002¢\u0006\u0004\b \u0010!JA\u0010*\u001a\u00020\u00142\u0006\u0010#\u001a\u00020\"2'\u0010)\u001a#\b\u0001\u0012\u0004\u0012\u00020%\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140&\u0012\u0006\u0012\u0004\u0018\u00010'0$¢\u0006\u0002\b(H\u0096@¢\u0006\u0004\b*\u0010+J\"\u0010.\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\t2\b\b\u0002\u0010-\u001a\u00020\tH\u0086@¢\u0006\u0004\b.\u0010/J'\u00102\u001a\u00020\u00142\u0006\u0010,\u001a\u00020\t2\u0006\u0010-\u001a\u00020\t2\u0006\u00101\u001a\u000200H\u0000¢\u0006\u0004\b2\u00103J\u001f\u00107\u001a\u00020\u00022\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u0002H\u0000¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b9\u0010\u0010J!\u0010<\u001a\u00020\u00142\u0006\u0010:\u001a\u00020\u00122\b\b\u0002\u0010;\u001a\u000200H\u0000¢\u0006\u0004\b<\u0010=R\u001a\u0010C\u001a\u00020>8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00120D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010M\u001a\u00020H8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR+\u0010T\u001a\u0002002\u0006\u0010N\u001a\u0002008V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bO\u0010F\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR+\u0010X\u001a\u0002002\u0006\u0010N\u001a\u0002008V@RX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bU\u0010F\u001a\u0004\bV\u0010Q\"\u0004\bW\u0010SR\u0014\u0010[\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010ZR(\u0010a\u001a\u0004\u0018\u00010\\2\b\u0010N\u001a\u0004\u0018\u00010\\8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\b_\u0010`R\u001a\u0010f\u001a\u00020b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010c\u001a\u0004\bd\u0010eR\u001a\u0010k\u001a\u00020g8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010h\u001a\u0004\bi\u0010jR\u001a\u0010p\u001a\u00020l8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b \u0010m\u001a\u0004\bn\u0010oR\"\u0010t\u001a\u0002008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bi\u0010q\u001a\u0004\br\u0010Q\"\u0004\bs\u0010SR\u001a\u0010y\u001a\u00020u8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bn\u0010v\u001a\u0004\bw\u0010xR\u0014\u0010|\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010{R%\u0010\u0080\u0001\u001a\u00020\r2\u0006\u0010N\u001a\u00020\r8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b}\u0010.\u001a\u0004\b~\u0010\u007fR(\u0010\u0086\u0001\u001a\u00020\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b\u0081\u0001\u0010R\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u0018\u0010\u0088\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010RR$\u0010\u008c\u0001\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0005\u0012\u00030\u008a\u00010\u0089\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bK\u0010\u008b\u0001R \u0010\u0092\u0001\u001a\u00030\u008d\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0098\u0001\u001a\u00030\u0093\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R'\u0010\u009d\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010\u0099\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u009b\u0001\u001a\u0006\b\u0081\u0001\u0010\u009c\u0001R%\u0010¢\u0001\u001a\u00030\u009e\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\b\u009f\u0001\u0010F\u001a\u0006\b \u0001\u0010¡\u0001R%\u0010£\u0001\u001a\u00030\u009e\u00018\u0000X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u000f\n\u0005\b\u0096\u0001\u0010F\u001a\u0006\b\u0094\u0001\u0010¡\u0001R\u0013\u0010¤\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\bz\u0010\u0083\u0001R\u0013\u0010¥\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b}\u0010\u0083\u0001R\u0014\u0010§\u0001\u001a\u00020\u001b8F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010¦\u0001R\u0016\u0010\u001f\u001a\u00020\t8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0087\u0001\u0010\u0083\u0001R!\u0010¬\u0001\u001a\u00030¨\u00018@X\u0080\u0084\u0002¢\u0006\u0010\u001a\u0006\b\u009f\u0001\u0010©\u0001*\u0006\bª\u0001\u0010«\u0001R\u0016\u0010\u00ad\u0001\u001a\u0002008VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010Q\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006®\u0001"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "Landroidx/compose/foundation/gestures/n0;", "", "initialFirstVisibleItems", "initialFirstVisibleOffsets", "Landroidx/compose/foundation/lazy/layout/v0;", "prefetchScheduler", "<init>", "([I[ILandroidx/compose/foundation/lazy/layout/v0;)V", "", "initialFirstVisibleItemIndex", "initialFirstVisibleItemOffset", "(II)V", "", "distance", "E", "(F)F", "delta", "Landroidx/compose/foundation/lazy/staggeredgrid/v;", "info", "", "C", "(FLandroidx/compose/foundation/lazy/staggeredgrid/v;)V", "", "prefetchHandlesUsed", "i", "(Ljava/util/Set;)V", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "h", "(Landroidx/compose/foundation/lazy/staggeredgrid/q;)V", "itemIndex", "laneCount", "j", "(II)[I", "Landroidx/compose/foundation/v0;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/h0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "scroll", "(Landroidx/compose/foundation/v0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "scrollOffset", "F", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "forceRemeasure", "J", "(IIZ)V", "Landroidx/compose/foundation/lazy/layout/s;", "itemProvider", "firstItemIndex", "K", "(Landroidx/compose/foundation/lazy/layout/s;[I)[I", "dispatchRawDelta", "result", "visibleItemsStayedTheSame", PhoneLaunchActivity.TAG, "(Landroidx/compose/foundation/lazy/staggeredgrid/v;Z)V", "Landroidx/compose/foundation/lazy/staggeredgrid/z;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/foundation/lazy/staggeredgrid/z;", "A", "()Landroidx/compose/foundation/lazy/staggeredgrid/z;", "scrollPosition", "Ln0/i1;", "b", "Ln0/i1;", "layoutInfoState", "Landroidx/compose/foundation/lazy/staggeredgrid/p;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/foundation/lazy/staggeredgrid/p;", "q", "()Landroidx/compose/foundation/lazy/staggeredgrid/p;", "laneInfo", "<set-?>", "d", "getCanScrollForward", "()Z", "I", "(Z)V", "canScrollForward", "e", "getCanScrollBackward", "H", "canScrollBackward", "Landroidx/compose/foundation/lazy/staggeredgrid/b;", "Landroidx/compose/foundation/lazy/staggeredgrid/b;", "animateScrollScope", "Landroidx/compose/ui/layout/e1;", "g", "Landroidx/compose/ui/layout/e1;", "y", "()Landroidx/compose/ui/layout/e1;", "remeasurement", "Landroidx/compose/ui/layout/RemeasurementModifier;", "Landroidx/compose/ui/layout/RemeasurementModifier;", "z", "()Landroidx/compose/ui/layout/RemeasurementModifier;", "remeasurementModifier", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "k", "()Landroidx/compose/foundation/lazy/layout/AwaitFirstLayoutModifier;", "awaitLayoutModifier", "Landroidx/compose/foundation/lazy/layout/i;", "Landroidx/compose/foundation/lazy/layout/i;", "l", "()Landroidx/compose/foundation/lazy/layout/i;", "beyondBoundsInfo", "Z", "getPrefetchingEnabled$foundation_release", "setPrefetchingEnabled$foundation_release", "prefetchingEnabled", "Landroidx/compose/foundation/lazy/layout/f0;", "Landroidx/compose/foundation/lazy/layout/f0;", "x", "()Landroidx/compose/foundation/lazy/layout/f0;", "prefetchState", "m", "Landroidx/compose/foundation/gestures/n0;", "scrollableState", "n", "B", "()F", "scrollToBeConsumed", "o", "getMeasurePassCount$foundation_release", "()I", "setMeasurePassCount$foundation_release", "(I)V", "measurePassCount", "p", "prefetchBaseIndex", "", "Landroidx/compose/foundation/lazy/layout/f0$b;", "Ljava/util/Map;", "currentItemPrefetchHandles", "La0/l;", "r", "La0/l;", "t", "()La0/l;", "mutableInteractionSource", "Landroidx/compose/foundation/lazy/layout/e0;", "s", "Landroidx/compose/foundation/lazy/layout/e0;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/compose/foundation/lazy/layout/e0;", "pinnedItems", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "Landroidx/compose/foundation/lazy/staggeredgrid/x;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator;", "itemAnimator", "Landroidx/compose/foundation/lazy/layout/q0;", "u", "w", "()Ln0/i1;", "placementScopeInvalidator", "measurementScopeInvalidator", "firstVisibleItemIndex", "firstVisibleItemScrollOffset", "()Landroidx/compose/foundation/lazy/staggeredgrid/q;", "layoutInfo", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "getNearestRange$foundation_release$delegate", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)Ljava/lang/Object;", "nearestRange", "isScrollInProgress", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class LazyStaggeredGridState implements InterfaceC1928n0 {

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: x */
    public static final int f11089x = 8;

    /* renamed from: y */
    @NotNull
    public static final InterfaceC81233k<LazyStaggeredGridState, Object> f11090y = C81223a.m256787a(C2207a.f11113d, C2208b.f11114d);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C2247z scrollPosition;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<C2243v> layoutInfoState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C2237p laneInfo;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 canScrollForward;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 canScrollBackward;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C2216b animateScrollScope;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC3304e1 remeasurement;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final RemeasurementModifier remeasurementModifier;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final AwaitFirstLayoutModifier awaitLayoutModifier;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C2165i beyondBoundsInfo;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean prefetchingEnabled;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C2160f0 prefetchState;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1928n0 scrollableState;

    /* renamed from: n, reason: from kotlin metadata */
    public float scrollToBeConsumed;

    /* renamed from: o, reason: from kotlin metadata */
    public int measurePassCount;

    /* renamed from: p, reason: from kotlin metadata */
    public int prefetchBaseIndex;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, C2160f0.b> currentItemPrefetchHandles;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC0016l mutableInteractionSource;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C2158e0 pinnedItems;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final LazyLayoutItemAnimator<C2245x> itemAnimator;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Unit> placementScopeInvalidator;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1<Unit> measurementScopeInvalidator;

    /* compiled from: LazyStaggeredGridState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0015\n\u0002\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lx0/m;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "state", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx0/m;Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;)Ljava/util/List;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$a */
    public static final class C2207a extends Lambda implements Function2<InterfaceC81235m, LazyStaggeredGridState, List<? extends int[]>> {

        /* renamed from: d */
        public static final C2207a f11113d = new C2207a();

        public C2207a() {
            super(2);
        }

        @Override // kotlin.jvm.functions.Function2
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<int[]> invoke(@NotNull InterfaceC81235m interfaceC81235m, @NotNull LazyStaggeredGridState lazyStaggeredGridState) {
            return C41063f.m123530q(lazyStaggeredGridState.getScrollPosition().getIndices(), lazyStaggeredGridState.getScrollPosition().getScrollOffsets());
        }
    }

    /* compiled from: LazyStaggeredGridState.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "", "it", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$b */
    public static final class C2208b extends Lambda implements Function1<List<? extends int[]>, LazyStaggeredGridState> {

        /* renamed from: d */
        public static final C2208b f11114d = new C2208b();

        public C2208b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LazyStaggeredGridState invoke(@NotNull List<int[]> list) {
            return new LazyStaggeredGridState(list.get(0), list.get(1), null);
        }
    }

    /* compiled from: LazyStaggeredGridState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState$c;", "", "<init>", "()V", "Lx0/k;", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridState;", "Saver", "Lx0/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lx0/k;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC81233k<LazyStaggeredGridState, Object> m8290a() {
            return LazyStaggeredGridState.f11090y;
        }

        public Companion() {
        }
    }

    /* compiled from: LazyStaggeredGridState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState", m123675f = "LazyStaggeredGridState.kt", m123676l = {235, 236}, m123677m = "scroll")
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$d */
    public static final class C2210d extends ContinuationImpl {

        /* renamed from: d */
        public Object f11115d;

        /* renamed from: e */
        public Object f11116e;

        /* renamed from: f */
        public Object f11117f;

        /* renamed from: g */
        public /* synthetic */ Object f11118g;

        /* renamed from: i */
        public int f11120i;

        public C2210d(Continuation<? super C2210d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11118g = obj;
            this.f11120i |= Integer.MIN_VALUE;
            return LazyStaggeredGridState.this.scroll(null, null, this);
        }
    }

    /* compiled from: LazyStaggeredGridState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$e */
    public /* synthetic */ class C2211e extends FunctionReferenceImpl implements Function2<Integer, Integer, int[]> {
        public C2211e(Object obj) {
            super(2, obj, LazyStaggeredGridState.class, "fillNearestIndices", "fillNearestIndices(II)[I", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ int[] invoke(Integer num, Integer num2) {
            return m8291r(num.intValue(), num2.intValue());
        }

        @NotNull
        /* renamed from: r */
        public final int[] m8291r(int i14, int i15) {
            return ((LazyStaggeredGridState) this.receiver).m8271j(i14, i15);
        }
    }

    /* compiled from: LazyStaggeredGridState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/h0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/h0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$scrollToItem$2", m123675f = "LazyStaggeredGridState.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$f */
    public static final class C2212f extends SuspendLambda implements Function2<InterfaceC1916h0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f11121d;

        /* renamed from: f */
        public final /* synthetic */ int f11123f;

        /* renamed from: g */
        public final /* synthetic */ int f11124g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2212f(int i14, int i15, Continuation<? super C2212f> continuation) {
            super(2, continuation);
            this.f11123f = i14;
            this.f11124g = i15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return LazyStaggeredGridState.this.new C2212f(this.f11123f, this.f11124g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f11121d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            LazyStaggeredGridState.this.m8266J(this.f11123f, this.f11124g, true);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1916h0 interfaceC1916h0, Continuation<? super Unit> continuation) {
            return ((C2212f) create(interfaceC1916h0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyStaggeredGridState.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0007\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"", "it", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$g */
    public static final class C2213g extends Lambda implements Function1<Float, Float> {
        public C2213g() {
            super(1);
        }

        @NotNull
        /* renamed from: a */
        public final Float m8293a(float f14) {
            return Float.valueOf(-LazyStaggeredGridState.this.m8264E(-f14));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Float invoke(Float f14) {
            return m8293a(f14.floatValue());
        }
    }

    public LazyStaggeredGridState(@NotNull int[] iArr, @NotNull int[] iArr2, InterfaceC2192v0 interfaceC2192v0) {
        C2247z c2247z = new C2247z(iArr, iArr2, new C2211e(this));
        this.scrollPosition = c2247z;
        this.layoutInfoState = C53493s2.m167623j(C2244w.m8410b(), C53493s2.m167625l());
        this.laneInfo = new C2237p();
        Boolean bool = Boolean.FALSE;
        this.canScrollForward = C53513x2.m167685f(bool, null, 2, null);
        this.canScrollBackward = C53513x2.m167685f(bool, null, 2, null);
        this.animateScrollScope = new C2216b(this);
        this.remeasurementModifier = new RemeasurementModifier() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$remeasurementModifier$1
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
        this.beyondBoundsInfo = new C2165i();
        this.prefetchingEnabled = true;
        this.prefetchState = new C2160f0(interfaceC2192v0, null, 2, null);
        this.scrollableState = C1930o0.m6976a(new C2213g());
        this.prefetchBaseIndex = -1;
        this.currentItemPrefetchHandles = new LinkedHashMap();
        this.mutableInteractionSource = C0015k.m16a();
        this.pinnedItems = new C2158e0();
        this.itemAnimator = new LazyLayoutItemAnimator<>();
        c2247z.getNearestRangeState();
        this.placementScopeInvalidator = C2182q0.m8181c(null, 1, null);
        this.measurementScopeInvalidator = C2182q0.m8181c(null, 1, null);
    }

    /* renamed from: D */
    public static /* synthetic */ void m8252D(LazyStaggeredGridState lazyStaggeredGridState, float f14, C2243v c2243v, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c2243v = lazyStaggeredGridState.layoutInfoState.getValue();
        }
        lazyStaggeredGridState.m8263C(f14, c2243v);
    }

    /* renamed from: G */
    public static /* synthetic */ Object m8253G(LazyStaggeredGridState lazyStaggeredGridState, int i14, int i15, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i15 = 0;
        }
        return lazyStaggeredGridState.m8265F(i14, i15, continuation);
    }

    /* renamed from: H */
    private void m8254H(boolean z14) {
        this.canScrollBackward.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: I */
    private void m8255I(boolean z14) {
        this.canScrollForward.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: g */
    public static /* synthetic */ void m8260g(LazyStaggeredGridState lazyStaggeredGridState, C2243v c2243v, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        lazyStaggeredGridState.m8268f(c2243v, z14);
    }

    @NotNull
    /* renamed from: A, reason: from getter */
    public final C2247z getScrollPosition() {
        return this.scrollPosition;
    }

    /* renamed from: B, reason: from getter */
    public final float getScrollToBeConsumed() {
        return this.scrollToBeConsumed;
    }

    /* renamed from: C */
    public final void m8263C(float delta, C2243v info) {
        int i14;
        if (!this.prefetchingEnabled || info.mo8351h().isEmpty()) {
            return;
        }
        boolean z14 = delta < 0.0f;
        int index = z14 ? ((C2245x) CollectionsKt.m123304G0(info.mo8351h())).getIndex() : ((C2245x) CollectionsKt.m123361v0(info.mo8351h())).getIndex();
        if (index == this.prefetchBaseIndex) {
            return;
        }
        this.prefetchBaseIndex = index;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        C2219c0 slots = info.getSlots();
        int length = slots.getSizes().length;
        for (int i15 = 0; i15 < length; i15++) {
            index = z14 ? this.laneInfo.m8331e(index, i15) : this.laneInfo.m8332f(index, i15);
            if (index < 0 || index >= info.getTotalItemsCount() || linkedHashSet.contains(Integer.valueOf(index))) {
                break;
            }
            linkedHashSet.add(Integer.valueOf(index));
            if (!this.currentItemPrefetchHandles.containsKey(Integer.valueOf(index))) {
                boolean zM8300a = info.getSpanProvider().m8300a(index);
                int i16 = zM8300a ? 0 : i15;
                int i17 = zM8300a ? length : 1;
                if (i17 == 1) {
                    i14 = slots.getSizes()[i16];
                } else {
                    int i18 = slots.getPositions()[i16];
                    int i19 = (i16 + i17) - 1;
                    i14 = (slots.getPositions()[i19] + slots.getSizes()[i19]) - i18;
                }
                this.currentItemPrefetchHandles.put(Integer.valueOf(index), this.prefetchState.m8059e(index, info.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Vertical ? C42753b.INSTANCE.m134738e(i14) : C42753b.INSTANCE.m134737d(i14)));
            }
        }
        m8270i(linkedHashSet);
    }

    /* renamed from: E */
    public final float m8264E(float distance) {
        if ((distance < 0.0f && !getCanScrollForward()) || (distance > 0.0f && !getCanScrollBackward())) {
            return 0.0f;
        }
        if (Math.abs(this.scrollToBeConsumed) > 0.5f) {
            throw new IllegalStateException(("entered drag with non-zero pending scroll: " + this.scrollToBeConsumed).toString());
        }
        float f14 = this.scrollToBeConsumed + distance;
        this.scrollToBeConsumed = f14;
        if (Math.abs(f14) > 0.5f) {
            C2243v value = this.layoutInfoState.getValue();
            float f15 = this.scrollToBeConsumed;
            if (value.m8408q(C38171b.m114355d(f15))) {
                m8268f(value, true);
                C2182q0.m8182d(this.placementScopeInvalidator);
                m8263C(f15 - this.scrollToBeConsumed, value);
            } else {
                InterfaceC3304e1 interfaceC3304e1 = this.remeasurement;
                if (interfaceC3304e1 != null) {
                    interfaceC3304e1.mo14042f();
                }
                m8252D(this, f15 - this.scrollToBeConsumed, null, 2, null);
            }
        }
        if (Math.abs(this.scrollToBeConsumed) <= 0.5f) {
            return distance;
        }
        float f16 = distance - this.scrollToBeConsumed;
        this.scrollToBeConsumed = 0.0f;
        return f16;
    }

    /* renamed from: F */
    public final Object m8265F(int i14, int i15, @NotNull Continuation<? super Unit> continuation) {
        Object objM6972a = InterfaceC1928n0.m6972a(this, null, new C2212f(i14, i15, null), continuation, 1, null);
        return objM6972a == C23268a.m68194g() ? objM6972a : Unit.f159932a;
    }

    /* renamed from: J */
    public final void m8266J(int index, int scrollOffset, boolean forceRemeasure) {
        boolean z14 = (this.scrollPosition.m8425c() == index && this.scrollPosition.m8428f() == scrollOffset) ? false : true;
        if (z14) {
            this.itemAnimator.m7989o();
        }
        C2243v value = this.layoutInfoState.getValue();
        InterfaceC2230i interfaceC2230iM8409a = C2244w.m8409a(value, index);
        if (interfaceC2230iM8409a == null || !z14) {
            this.scrollPosition.m8430h(index, scrollOffset);
        } else {
            int iM134811k = (value.getCom.expediagroup.ui.platform.mojo.protocol.model.ListElement.JSON_PROPERTY_ORIENTATION java.lang.String() == EnumC1906c0.Vertical ? C42765n.m134811k(interfaceC2230iM8409a.getOffset()) : C42765n.m134810j(interfaceC2230iM8409a.getOffset())) + scrollOffset;
            int length = value.getFirstVisibleItemScrollOffsets().length;
            int[] iArr = new int[length];
            for (int i14 = 0; i14 < length; i14++) {
                iArr[i14] = value.getFirstVisibleItemScrollOffsets()[i14] + iM134811k;
            }
            this.scrollPosition.m8435m(iArr);
        }
        if (!forceRemeasure) {
            C2182q0.m8182d(this.measurementScopeInvalidator);
            return;
        }
        InterfaceC3304e1 interfaceC3304e1 = this.remeasurement;
        if (interfaceC3304e1 != null) {
            interfaceC3304e1.mo14042f();
        }
    }

    @NotNull
    /* renamed from: K */
    public final int[] m8267K(@NotNull InterfaceC2185s itemProvider, @NotNull int[] firstItemIndex) {
        return this.scrollPosition.m8436n(itemProvider, firstItemIndex);
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public float dispatchRawDelta(float delta) {
        return this.scrollableState.dispatchRawDelta(delta);
    }

    /* renamed from: f */
    public final void m8268f(@NotNull C2243v result, boolean visibleItemsStayedTheSame) {
        this.scrollToBeConsumed -= result.getConsumedScroll();
        this.layoutInfoState.setValue(result);
        if (visibleItemsStayedTheSame) {
            this.scrollPosition.m8435m(result.getFirstVisibleItemScrollOffsets());
        } else {
            this.scrollPosition.m8434l(result);
            m8269h(result);
        }
        m8254H(result.m8399g());
        m8255I(result.getCanScrollForward());
        this.measurePassCount++;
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

    /* renamed from: h */
    public final void m8269h(InterfaceC2238q info) {
        List<InterfaceC2230i> listMo8351h = info.mo8351h();
        if (this.prefetchBaseIndex == -1 || listMo8351h.isEmpty()) {
            return;
        }
        int index = ((InterfaceC2230i) CollectionsKt.m123361v0(listMo8351h)).getIndex();
        int index2 = ((InterfaceC2230i) CollectionsKt.m123304G0(listMo8351h)).getIndex();
        int i14 = this.prefetchBaseIndex;
        if (index > i14 || i14 > index2) {
            this.prefetchBaseIndex = -1;
            Iterator<T> it = this.currentItemPrefetchHandles.values().iterator();
            while (it.hasNext()) {
                ((C2160f0.b) it.next()).cancel();
            }
            this.currentItemPrefetchHandles.clear();
        }
    }

    /* renamed from: i */
    public final void m8270i(Set<Integer> prefetchHandlesUsed) {
        Iterator<Map.Entry<Integer, C2160f0.b>> it = this.currentItemPrefetchHandles.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, C2160f0.b> next = it.next();
            if (!prefetchHandlesUsed.contains(next.getKey())) {
                next.getValue().cancel();
                it.remove();
            }
        }
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1928n0
    public boolean isScrollInProgress() {
        return this.scrollableState.isScrollInProgress();
    }

    /* renamed from: j */
    public final int[] m8271j(int itemIndex, int laneCount) {
        int iMin;
        int[] iArr = new int[laneCount];
        if (this.layoutInfoState.getValue().getSpanProvider().m8300a(itemIndex)) {
            ArraysKt___ArraysJvmKt.m123166x(iArr, itemIndex, 0, 0, 6, null);
            return iArr;
        }
        this.laneInfo.m8330d(itemIndex + laneCount);
        int iM8334h = this.laneInfo.m8334h(itemIndex);
        if (iM8334h == -2 || iM8334h == -1) {
            iMin = 0;
        } else {
            if (iM8334h < 0) {
                throw new IllegalArgumentException(("Expected positive lane number, got " + iM8334h + " instead.").toString());
            }
            iMin = Math.min(iM8334h, laneCount);
        }
        int i14 = iMin;
        int i15 = i14 - 1;
        int iM8332f = itemIndex;
        while (true) {
            if (-1 >= i15) {
                break;
            }
            iM8332f = this.laneInfo.m8332f(iM8332f, i15);
            iArr[i15] = iM8332f;
            if (iM8332f == -1) {
                ArraysKt___ArraysJvmKt.m123166x(iArr, -1, 0, i15, 2, null);
                break;
            }
            i15--;
        }
        iArr[i14] = itemIndex;
        while (true) {
            i14++;
            if (i14 >= laneCount) {
                return iArr;
            }
            itemIndex = this.laneInfo.m8331e(itemIndex, i14);
            iArr[i14] = itemIndex;
        }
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

    /* renamed from: m */
    public final int m8274m() {
        return this.scrollPosition.m8425c();
    }

    /* renamed from: n */
    public final int m8275n() {
        return this.scrollPosition.m8428f();
    }

    @NotNull
    /* renamed from: o */
    public final LazyLayoutItemAnimator<C2245x> m8276o() {
        return this.itemAnimator;
    }

    /* renamed from: p */
    public final int m8277p() {
        return this.layoutInfoState.getValue().getSlots().getSizes().length;
    }

    @NotNull
    /* renamed from: q, reason: from getter */
    public final C2237p getLaneInfo() {
        return this.laneInfo;
    }

    @NotNull
    /* renamed from: r */
    public final InterfaceC2238q m8279r() {
        return this.layoutInfoState.getValue();
    }

    @NotNull
    /* renamed from: s */
    public final InterfaceC53449i1<Unit> m8280s() {
        return this.measurementScopeInvalidator;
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
            boolean r0 = r8 instanceof androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.C2210d
            if (r0 == 0) goto L13
            r0 = r8
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$d r0 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.C2210d) r0
            int r1 = r0.f11120i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11120i = r1
            goto L18
        L13:
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$d r0 = new androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState$d
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f11118g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f11120i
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
            java.lang.Object r5 = r0.f11117f
            r7 = r5
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r5 = r0.f11116e
            r6 = r5
            androidx.compose.foundation.v0 r6 = (androidx.compose.foundation.EnumC2657v0) r6
            java.lang.Object r5 = r0.f11115d
            androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState r5 = (androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState) r5
            kotlin.ResultKt.m122984b(r8)
            goto L5a
        L46:
            kotlin.ResultKt.m122984b(r8)
            androidx.compose.foundation.lazy.layout.AwaitFirstLayoutModifier r8 = r5.awaitLayoutModifier
            r0.f11115d = r5
            r0.f11116e = r6
            r0.f11117f = r7
            r0.f11120i = r4
            java.lang.Object r8 = r8.waitForFirstLayout(r0)
            if (r8 != r1) goto L5a
            goto L6b
        L5a:
            androidx.compose.foundation.gestures.n0 r5 = r5.scrollableState
            r8 = 0
            r0.f11115d = r8
            r0.f11116e = r8
            r0.f11117f = r8
            r0.f11120i = r3
            java.lang.Object r5 = r5.scroll(r6, r7, r0)
            if (r5 != r1) goto L6c
        L6b:
            return r1
        L6c:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState.scroll(androidx.compose.foundation.v0, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final InterfaceC0016l getMutableInteractionSource() {
        return this.mutableInteractionSource;
    }

    @NotNull
    /* renamed from: u */
    public final IntRange m8282u() {
        return this.scrollPosition.getNearestRangeState().getValue();
    }

    @NotNull
    /* renamed from: v, reason: from getter */
    public final C2158e0 getPinnedItems() {
        return this.pinnedItems;
    }

    @NotNull
    /* renamed from: w */
    public final InterfaceC53449i1<Unit> m8284w() {
        return this.placementScopeInvalidator;
    }

    @NotNull
    /* renamed from: x, reason: from getter */
    public final C2160f0 getPrefetchState() {
        return this.prefetchState;
    }

    /* renamed from: y, reason: from getter */
    public final InterfaceC3304e1 getRemeasurement() {
        return this.remeasurement;
    }

    @NotNull
    /* renamed from: z, reason: from getter */
    public final RemeasurementModifier getRemeasurementModifier() {
        return this.remeasurementModifier;
    }

    public LazyStaggeredGridState(int i14, int i15) {
        this(new int[]{i14}, new int[]{i15}, null);
    }
}
