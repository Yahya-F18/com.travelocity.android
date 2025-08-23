package androidx.compose.p019ui.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3325l1;
import androidx.compose.p019ui.layout.InterfaceC3331n1;
import androidx.compose.p019ui.node.AbstractC3383i;
import androidx.compose.p019ui.node.C3380f;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.platform.C3520q3;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import io.ably.lib.transport.Defaults;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53513x2;
import kotlin.InterfaceC53435f2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53452j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.EnumC42771t;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.C59261e0;
import p501p1.C59285m0;
import p501p1.C59286m1;
import p501p1.EnumC59280k1;
import p501p1.InterfaceC59283l1;
import p658v0.C76975c;
import p760y0.AbstractC84454k;

/* compiled from: SubcomposeLayout.kt */
@Metadata(m122959d1 = {"\u0000¼\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0005\u0083\u00019\u0084\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u000e\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J?\u0010\u001c\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u0004\u0018\u00010\t2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020\u0017H\u0002¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\f*\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010&J\u0017\u0010,\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b,\u0010-J)\u00101\u001a\u00020\f2\u0006\u0010.\u001a\u00020\u001e2\u0006\u0010/\u001a\u00020\u001e2\b\b\u0002\u00100\u001a\u00020\u001eH\u0002¢\u0006\u0004\b1\u00102J-\u00105\u001a\b\u0012\u0004\u0012\u000204032\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\fH\u0016¢\u0006\u0004\b7\u0010&J\u000f\u00108\u001a\u00020\fH\u0016¢\u0006\u0004\b8\u0010&J\u000f\u00109\u001a\u00020\fH\u0016¢\u0006\u0004\b9\u0010&J+\u0010:\u001a\b\u0012\u0004\u0012\u000204032\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b:\u00106J\u0015\u0010<\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u001e¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\f¢\u0006\u0004\b>\u0010&J,\u0010F\u001a\u00020E2\u001d\u0010D\u001a\u0019\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A\u0012\u0004\u0012\u00020B0?¢\u0006\u0002\bC¢\u0006\u0004\bF\u0010GJ%\u0010I\u001a\u00020H2\b\u0010\n\u001a\u0004\u0018\u00010\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\f¢\u0006\u0004\bK\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR$\u0010S\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010\u0005\u001a\u00020\u00042\u0006\u0010T\u001a\u00020\u00048\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR\u0016\u0010\\\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010QR\u0016\u0010^\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010QR0\u0010c\u001a\u001e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100_j\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010``8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR4\u0010e\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020_j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u0002``8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010bR\u0018\u0010h\u001a\u00060fR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010gR\u0018\u0010l\u001a\u00060iR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010kR4\u0010n\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u00020_j\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\u0002``8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bm\u0010bR\u0014\u0010r\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\"\u0010v\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020H0s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u001c\u0010z\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u0016\u0010|\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010QR\u0016\u0010~\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010QR\u0017\u0010\u0082\u0001\u001a\u00020\u007f8\u0002X\u0082D¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001¨\u0006\u0085\u0001"}, m122960d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;", "Ln0/j;", "Landroidx/compose/ui/node/LayoutNode;", "root", "Landroidx/compose/ui/layout/n1;", "slotReusePolicy", "<init>", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/n1;)V", "node", "", "slotId", "Lkotlin/Function0;", "", "content", "M", "(Landroidx/compose/ui/node/LayoutNode;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$a;", "nodeState", "L", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$a;)V", "Ln0/f2;", "existing", "container", "", "reuseContent", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "composable", "N", "(Ln0/f2;Landroidx/compose/ui/node/LayoutNode;ZLandroidx/compose/runtime/c;Lkotlin/jvm/functions/Function2;)Ln0/f2;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "A", "(I)Ljava/lang/Object;", "deactivate", "C", "(Z)V", "w", "()V", "H", "(Landroidx/compose/ui/node/LayoutNode;)V", "O", "(Ljava/lang/Object;)Landroidx/compose/ui/node/LayoutNode;", "y", Defaults.ABLY_VERSION_PARAM, "(I)Landroidx/compose/ui/node/LayoutNode;", UrlParamsAndKeys.originKey, UrlParamsAndKeys.destinationKey, "count", "D", "(III)V", "", "Landroidx/compose/ui/layout/j0;", "F", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "k", "e", "b", "K", "startIndex", "x", "(I)V", "B", "Lkotlin/Function2;", "Landroidx/compose/ui/layout/m1;", "Ll2/b;", "Landroidx/compose/ui/layout/l0;", "Lkotlin/ExtensionFunctionType;", "block", "Landroidx/compose/ui/layout/k0;", "u", "(Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/k0;", "Landroidx/compose/ui/layout/l1$a;", "G", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/layout/l1$a;", "z", "d", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/runtime/c;", "getCompositionContext", "()Landroidx/compose/runtime/c;", "I", "(Landroidx/compose/runtime/c;)V", "compositionContext", "value", PhoneLaunchActivity.TAG, "Landroidx/compose/ui/layout/n1;", "getSlotReusePolicy", "()Landroidx/compose/ui/layout/n1;", "J", "(Landroidx/compose/ui/layout/n1;)V", "g", "currentIndex", "h", "currentPostLookaheadIndex", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "i", "Ljava/util/HashMap;", "nodeToNodeState", "j", "slotIdToNode", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$c;", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$c;", "scope", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$b;", "l", "Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$b;", "postLookaheadMeasureScope", "m", "precomposeMap", "Landroidx/compose/ui/layout/n1$a;", "n", "Landroidx/compose/ui/layout/n1$a;", "reusableSlotIdsSet", "", "o", "Ljava/util/Map;", "postLookaheadPrecomposeSlotHandleMap", "Lp0/b;", "p", "Lp0/b;", "postLookaheadComposedSlotIds", "q", "reusableCount", "r", "precomposedCount", "", "s", "Ljava/lang/String;", "NoIntrinsicsMessage", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class LayoutNodeSubcompositionsState implements InterfaceC53452j {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode root;

    /* renamed from: e, reason: from kotlin metadata */
    public AbstractC3050c compositionContext;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3331n1 slotReusePolicy;

    /* renamed from: g, reason: from kotlin metadata */
    public int currentIndex;

    /* renamed from: h, reason: from kotlin metadata */
    public int currentPostLookaheadIndex;

    /* renamed from: q, reason: from kotlin metadata */
    public int reusableCount;

    /* renamed from: r, reason: from kotlin metadata */
    public int precomposedCount;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final HashMap<LayoutNode, C3276a> nodeToNodeState = new HashMap<>();

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Object, LayoutNode> slotIdToNode = new HashMap<>();

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C3278c scope = new C3278c();

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C3277b postLookaheadMeasureScope = new C3277b();

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Object, LayoutNode> precomposeMap = new HashMap<>();

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC3331n1.a reusableSlotIdsSet = new InterfaceC3331n1.a(null, 1, null);

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Map<Object, C3325l1.a> postLookaheadPrecomposeSlotHandleMap = new LinkedHashMap();

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C59138b<Object> postLookaheadComposedSlotIds = new C59138b<>(new Object[16], 0);

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final String NoIntrinsicsMessage = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004Jl\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u001b\b\u0002\u0010\u000f\u001a\u0015\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0002\b\u000e2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0096\u0001¢\u0006\u0004\b\u0013\u0010\u0014JO\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0017\u0010\u0011\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0096\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u0005*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u0005*\u00020\u001aH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u0017*\u00020\u001aH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u0017*\u00020\u001fH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\u0017*\u00020\u0005H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\u0017\u0010&\u001a\u00020%*\u00020$H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020\u001f*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b(\u0010!J\u0017\u0010)\u001a\u00020\u001f*\u00020\u001aH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b)\u0010\u001eJ\u0017\u0010*\u001a\u00020$*\u00020%H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b*\u0010'J\u0017\u0010+\u001a\u00020\u001a*\u00020\u0017H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\u001a\u0010-\u001a\u00020\u001a*\u00020\u001fH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b-\u0010,J-\u00104\u001a\b\u0012\u0004\u0012\u000203022\b\u0010/\u001a\u0004\u0018\u00010.2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\r00H\u0016¢\u0006\u0004\b4\u00105R\u0014\u00108\u001a\u00020\u001f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u001f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b9\u00107R\u0014\u0010>\u001a\u00020;8VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b@\u0010A\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006C"}, m122960d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$b;", "Landroidx/compose/ui/layout/m1;", "Landroidx/compose/ui/layout/m0;", "<init>", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/c1$a;", "placementBlock", "Landroidx/compose/ui/layout/l0;", "C1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "e1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "Ll2/h;", "S0", "(F)I", "Ll2/v;", "B1", "(J)I", "o", "(J)F", "", "x", "(F)F", "w", "(I)F", "Ld1/m;", "Ll2/k;", "n", "(J)J", "w1", "X0", "A", "B", "(F)J", "q", "", "slotId", "Lkotlin/Function0;", "content", "", "Landroidx/compose/ui/layout/j0;", "C0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "getDensity", "()F", "density", "t1", "fontScale", "", "N0", "()Z", "isLookingAhead", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", "layoutDirection", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$b */
    public final class C3277b implements InterfaceC3328m1, InterfaceC3327m0 {

        /* renamed from: d */
        public final /* synthetic */ C3278c f18738d;

        public C3277b() {
            this.f18738d = LayoutNodeSubcompositionsState.this.scope;
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: A */
        public long mo6753A(long j14) {
            return this.f18738d.mo6753A(j14);
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: B */
        public long mo6754B(float f14) {
            return this.f18738d.mo6754B(f14);
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: B1 */
        public int mo6755B1(long j14) {
            return this.f18738d.mo6755B1(j14);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3328m1
        @NotNull
        /* renamed from: C0 */
        public List<InterfaceC3318j0> mo13950C0(Object slotId, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
            LayoutNode layoutNode = (LayoutNode) LayoutNodeSubcompositionsState.this.slotIdToNode.get(slotId);
            List<InterfaceC3318j0> listM14212E = layoutNode != null ? layoutNode.m14212E() : null;
            return listM14212E != null ? listM14212E : LayoutNodeSubcompositionsState.this.m13918F(slotId, content);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
        @NotNull
        /* renamed from: C1 */
        public InterfaceC3324l0 mo8219C1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, Function1<? super InterfaceC3310g1, Unit> rulers, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
            return this.f18738d.mo8219C1(width, height, alignmentLines, rulers, placementBlock);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3340s
        /* renamed from: N0 */
        public boolean mo8220N0() {
            return this.f18738d.mo8220N0();
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: S0 */
        public int mo6757S0(float f14) {
            return this.f18738d.mo6757S0(f14);
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: X0 */
        public float mo6758X0(long j14) {
            return this.f18738d.mo6758X0(j14);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
        @NotNull
        /* renamed from: e1 */
        public InterfaceC3324l0 mo8221e1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
            return this.f18738d.mo8221e1(width, height, alignmentLines, placementBlock);
        }

        @Override // p396l2.InterfaceC42755d
        public float getDensity() {
            return this.f18738d.getDensity();
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3340s
        @NotNull
        public EnumC42771t getLayoutDirection() {
            return this.f18738d.getLayoutDirection();
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: n */
        public long mo6760n(long j14) {
            return this.f18738d.mo6760n(j14);
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: o */
        public float mo6761o(long j14) {
            return this.f18738d.mo6761o(j14);
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: q */
        public long mo6762q(float f14) {
            return this.f18738d.mo6762q(f14);
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: t1 */
        public float getFontScale() {
            return this.f18738d.getFontScale();
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: w */
        public float mo6764w(int i14) {
            return this.f18738d.mo6764w(i14);
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: w1 */
        public float mo6765w1(float f14) {
            return this.f18738d.mo6765w1(f14);
        }

        @Override // p396l2.InterfaceC42755d
        /* renamed from: x */
        public float mo6766x(float f14) {
            return this.f18738d.mo6766x(f14);
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000b\u0010\fJg\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u00102\u0019\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0017\u0010\u0018\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0013¢\u0006\u0002\b\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010#\u001a\u00020\u001c8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010+\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010/\u001a\u00020$8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b,\u0010&\u001a\u0004\b-\u0010(\"\u0004\b.\u0010*R\u0014\u00103\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$c;", "Landroidx/compose/ui/layout/m1;", "<init>", "(Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState;)V", "", "slotId", "Lkotlin/Function0;", "", "content", "", "Landroidx/compose/ui/layout/j0;", "C0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "rulers", "Landroidx/compose/ui/layout/c1$a;", "placementBlock", "Landroidx/compose/ui/layout/l0;", "C1", "(IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/layout/l0;", "Ll2/t;", "d", "Ll2/t;", "getLayoutDirection", "()Ll2/t;", Defaults.ABLY_VERSION_PARAM, "(Ll2/t;)V", "layoutDirection", "", "e", "F", "getDensity", "()F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V", "density", PhoneLaunchActivity.TAG, "t1", "r", "fontScale", "", "N0", "()Z", "isLookingAhead", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$c */
    public final class C3278c implements InterfaceC3328m1 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public EnumC42771t layoutDirection = EnumC42771t.Rtl;

        /* renamed from: e, reason: from kotlin metadata */
        public float density;

        /* renamed from: f, reason: from kotlin metadata */
        public float fontScale;

        /* compiled from: SubcomposeLayout.kt */
        @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR'\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0010¢\u0006\u0002\b\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"androidx/compose/ui/layout/LayoutNodeSubcompositionsState$c$a", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", "getWidth", "()I", OTUXParamsKeys.OT_UX_WIDTH, "getHeight", OTUXParamsKeys.OT_UX_HEIGHT, "", "Landroidx/compose/ui/layout/a;", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$c$a */
        public static final class a implements InterfaceC3324l0 {

            /* renamed from: a */
            public final /* synthetic */ int f18744a;

            /* renamed from: b */
            public final /* synthetic */ int f18745b;

            /* renamed from: c */
            public final /* synthetic */ Map<AbstractC3290a, Integer> f18746c;

            /* renamed from: d */
            public final /* synthetic */ Function1<InterfaceC3310g1, Unit> f18747d;

            /* renamed from: e */
            public final /* synthetic */ C3278c f18748e;

            /* renamed from: f */
            public final /* synthetic */ LayoutNodeSubcompositionsState f18749f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AbstractC3298c1.a, Unit> f18750g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(int i14, int i15, Map<AbstractC3290a, Integer> map, Function1<? super InterfaceC3310g1, Unit> function1, C3278c c3278c, LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, Function1<? super AbstractC3298c1.a, Unit> function12) {
                this.f18744a = i14;
                this.f18745b = i15;
                this.f18746c = map;
                this.f18747d = function1;
                this.f18748e = c3278c;
                this.f18749f = layoutNodeSubcompositionsState;
                this.f18750g = function12;
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
            /* renamed from: getHeight, reason: from getter */
            public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() {
                return this.f18745b;
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
            public int getWidth() {
                return this.f18744a;
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
            @NotNull
            /* renamed from: v */
            public Map<AbstractC3290a, Integer> mo7684v() {
                return this.f18746c;
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
            /* renamed from: w */
            public Function1<InterfaceC3310g1, Unit> mo7685w() {
                return this.f18747d;
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
            /* renamed from: x */
            public void mo7686x() {
                AbstractC3383i lookaheadDelegate;
                if (!this.f18748e.mo8220N0() || (lookaheadDelegate = this.f18749f.root.m14243Q().getLookaheadDelegate()) == null) {
                    this.f18750g.invoke(this.f18749f.root.m14243Q().getPlacementScope());
                } else {
                    this.f18750g.invoke(lookaheadDelegate.getPlacementScope());
                }
            }
        }

        public C3278c() {
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3328m1
        @NotNull
        /* renamed from: C0 */
        public List<InterfaceC3318j0> mo13950C0(Object slotId, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
            return LayoutNodeSubcompositionsState.this.m13923K(slotId, content);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3327m0
        @NotNull
        /* renamed from: C1 */
        public InterfaceC3324l0 mo8219C1(int width, int height, @NotNull Map<AbstractC3290a, Integer> alignmentLines, Function1<? super InterfaceC3310g1, Unit> rulers, @NotNull Function1<? super AbstractC3298c1.a, Unit> placementBlock) {
            if (!((width & DefaultPolylineConfiguration.color) == 0 && ((-16777216) & height) == 0)) {
                C56809a.m177183b("Size(" + width + " x " + height + ") is out of range. Each dimension must be between 0 and 16777215.");
            }
            return new a(width, height, alignmentLines, rulers, this, LayoutNodeSubcompositionsState.this, placementBlock);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3340s
        /* renamed from: N0 */
        public boolean mo8220N0() {
            return LayoutNodeSubcompositionsState.this.root.m14256X() == LayoutNode.EnumC3370d.LookaheadLayingOut || LayoutNodeSubcompositionsState.this.root.m14256X() == LayoutNode.EnumC3370d.LookaheadMeasuring;
        }

        /* renamed from: a */
        public void m13951a(float f14) {
            this.density = f14;
        }

        @Override // p396l2.InterfaceC42755d
        public float getDensity() {
            return this.density;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3340s
        @NotNull
        public EnumC42771t getLayoutDirection() {
            return this.layoutDirection;
        }

        /* renamed from: r */
        public void m13952r(float f14) {
            this.fontScale = f14;
        }

        @Override // p396l2.InterfaceC42763l
        /* renamed from: t1, reason: from getter */
        public float getFontScale() {
            return this.fontScale;
        }

        /* renamed from: v */
        public void m13953v(@NotNull EnumC42771t enumC42771t) {
            this.layoutDirection = enumC42771t;
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010'\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "", "Landroidx/compose/ui/layout/l1$a;", "<name for destructuring parameter 0>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map$Entry;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$d */
    public static final class C3281d extends Lambda implements Function1<Map.Entry<Object, C3325l1.a>, Boolean> {
        public C3281d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(@NotNull Map.Entry<Object, C3325l1.a> entry) {
            boolean z14;
            Object key = entry.getKey();
            C3325l1.a value = entry.getValue();
            int iM185080r = LayoutNodeSubcompositionsState.this.postLookaheadComposedSlotIds.m185080r(key);
            if (iM185080r < 0 || iM185080r >= LayoutNodeSubcompositionsState.this.currentPostLookaheadIndex) {
                value.dispose();
                z14 = true;
            } else {
                z14 = false;
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u00005\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\"\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"androidx/compose/ui/layout/LayoutNodeSubcompositionsState$f", "Landroidx/compose/ui/layout/l1$a;", "", "dispose", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Ll2/b;", "constraints", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(IJ)V", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function1;", "Lp1/l1;", "Lp1/k1;", "block", "b", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()I", "placeablesCount", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$f */
    public static final class C3283f implements C3325l1.a {

        /* renamed from: b */
        public final /* synthetic */ Object f18763b;

        public C3283f(Object obj) {
            this.f18763b = obj;
        }

        @Override // androidx.compose.p019ui.layout.C3325l1.a
        /* renamed from: a */
        public int mo13955a() {
            List<LayoutNode> listM14215F;
            LayoutNode layoutNode = (LayoutNode) LayoutNodeSubcompositionsState.this.precomposeMap.get(this.f18763b);
            if (layoutNode == null || (listM14215F = layoutNode.m14215F()) == null) {
                return 0;
            }
            return listM14215F.size();
        }

        @Override // androidx.compose.p019ui.layout.C3325l1.a
        /* renamed from: b */
        public void mo13956b(Object key, @NotNull Function1<? super InterfaceC59283l1, ? extends EnumC59280k1> block) {
            C59285m0 nodes;
            Modifier.AbstractC3066a head;
            LayoutNode layoutNode = (LayoutNode) LayoutNodeSubcompositionsState.this.precomposeMap.get(this.f18763b);
            if (layoutNode == null || (nodes = layoutNode.getNodes()) == null || (head = nodes.getHead()) == null) {
                return;
            }
            C59286m1.m185370e(head, key, block);
        }

        @Override // androidx.compose.p019ui.layout.C3325l1.a
        /* renamed from: c */
        public void mo13957c(int index, long constraints) {
            LayoutNode layoutNode = (LayoutNode) LayoutNodeSubcompositionsState.this.precomposeMap.get(this.f18763b);
            if (layoutNode == null || !layoutNode.m14235M0()) {
                return;
            }
            int size = layoutNode.m14215F().size();
            if (index < 0 || index >= size) {
                throw new IndexOutOfBoundsException("Index (" + index + ") is out of bound of [0, " + size + ')');
            }
            if (layoutNode.mo13974G()) {
                throw new IllegalArgumentException("Pre-measure called on node that is not placed");
            }
            LayoutNode layoutNode2 = LayoutNodeSubcompositionsState.this.root;
            layoutNode2.ignoreRemeasureRequests = true;
            C59261e0.m185254b(layoutNode).mo14703i(layoutNode.m14215F().get(index), constraints);
            layoutNode2.ignoreRemeasureRequests = false;
        }

        @Override // androidx.compose.p019ui.layout.C3325l1.a
        public void dispose() {
            LayoutNodeSubcompositionsState.this.m13915B();
            LayoutNode layoutNode = (LayoutNode) LayoutNodeSubcompositionsState.this.precomposeMap.remove(this.f18763b);
            if (layoutNode != null) {
                if (LayoutNodeSubcompositionsState.this.precomposedCount <= 0) {
                    throw new IllegalStateException("No pre-composed items to dispose");
                }
                int iIndexOf = LayoutNodeSubcompositionsState.this.root.m14237N().indexOf(layoutNode);
                if (iIndexOf < LayoutNodeSubcompositionsState.this.root.m14237N().size() - LayoutNodeSubcompositionsState.this.precomposedCount) {
                    throw new IllegalStateException("Item is not in pre-composed item range");
                }
                LayoutNodeSubcompositionsState.this.reusableCount++;
                LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = LayoutNodeSubcompositionsState.this;
                layoutNodeSubcompositionsState.precomposedCount--;
                int size = (LayoutNodeSubcompositionsState.this.root.m14237N().size() - LayoutNodeSubcompositionsState.this.precomposedCount) - LayoutNodeSubcompositionsState.this.reusableCount;
                LayoutNodeSubcompositionsState.this.m13917D(iIndexOf, size, 1);
                LayoutNodeSubcompositionsState.this.m13934x(size);
            }
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$g */
    public static final class C3284g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3276a f18764d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f18765e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3284g(C3276a c3276a, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(2);
            this.f18764d = c3276a;
            this.f18765e = function2;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1750409193, i14, -1, "androidx.compose.ui.layout.LayoutNodeSubcompositionsState.subcompose.<anonymous>.<anonymous>.<anonymous> (SubcomposeLayout.kt:493)");
            }
            boolean zM13937a = this.f18764d.m13937a();
            Function2<InterfaceC3048a, Integer, Unit> function2 = this.f18765e;
            interfaceC3048a.mo12253o(OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SYNC_FAILED, Boolean.valueOf(zM13937a));
            boolean zMo12274v = interfaceC3048a.mo12274v(zM13937a);
            interfaceC3048a.mo12271u(-869707859);
            if (zM13937a) {
                function2.invoke(interfaceC3048a, 0);
            } else {
                interfaceC3048a.mo12227c(zMo12274v);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12195M();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public LayoutNodeSubcompositionsState(@NotNull LayoutNode layoutNode, @NotNull InterfaceC3331n1 interfaceC3331n1) {
        this.root = layoutNode;
        this.slotReusePolicy = interfaceC3331n1;
    }

    /* renamed from: E */
    public static /* synthetic */ void m13896E(LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, int i14, int i15, int i16, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            i16 = 1;
        }
        layoutNodeSubcompositionsState.m13917D(i14, i15, i16);
    }

    /* renamed from: A */
    public final Object m13914A(int index) {
        C3276a c3276a = this.nodeToNodeState.get(this.root.m14237N().get(index));
        Intrinsics.m123812g(c3276a);
        return c3276a.getSlotId();
    }

    /* renamed from: B */
    public final void m13915B() {
        int size = this.root.m14237N().size();
        if (this.nodeToNodeState.size() != size) {
            throw new IllegalArgumentException(("Inconsistency between the count of nodes tracked by the state (" + this.nodeToNodeState.size() + ") and the children count on the SubcomposeLayout (" + size + "). Are you trying to use the state of the disposed SubcomposeLayout?").toString());
        }
        if ((size - this.reusableCount) - this.precomposedCount >= 0) {
            if (this.precomposeMap.size() == this.precomposedCount) {
                return;
            }
            throw new IllegalArgumentException(("Incorrect state. Precomposed children " + this.precomposedCount + ". Map size " + this.precomposeMap.size()).toString());
        }
        throw new IllegalArgumentException(("Incorrect state. Total children " + size + ". Reusable children " + this.reusableCount + ". Precomposed children " + this.precomposedCount).toString());
    }

    /* renamed from: C */
    public final void m13916C(boolean deactivate) {
        this.precomposedCount = 0;
        this.precomposeMap.clear();
        int size = this.root.m14237N().size();
        if (this.reusableCount != size) {
            this.reusableCount = size;
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            for (int i14 = 0; i14 < size; i14++) {
                try {
                    LayoutNode layoutNode = this.root.m14237N().get(i14);
                    C3276a c3276a = this.nodeToNodeState.get(layoutNode);
                    if (c3276a != null && c3276a.m13937a()) {
                        m13920H(layoutNode);
                        if (deactivate) {
                            InterfaceC53435f2 composition = c3276a.getComposition();
                            if (composition != null) {
                                composition.deactivate();
                            }
                            c3276a.m13944h(C53513x2.m167685f(Boolean.FALSE, null, 2, null));
                        } else {
                            c3276a.m13943g(false);
                        }
                        c3276a.m13949m(C3322k1.f18843a);
                    }
                } catch (Throwable th4) {
                    companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                    throw th4;
                }
            }
            Unit unit = Unit.f159932a;
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            this.slotIdToNode.clear();
        }
        m13915B();
    }

    /* renamed from: D */
    public final void m13917D(int from, int to4, int count) {
        LayoutNode layoutNode = this.root;
        layoutNode.ignoreRemeasureRequests = true;
        this.root.m14279g1(from, to4, count);
        layoutNode.ignoreRemeasureRequests = false;
    }

    /* renamed from: F */
    public final List<InterfaceC3318j0> m13918F(Object slotId, Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        if (this.postLookaheadComposedSlotIds.getSize() < this.currentPostLookaheadIndex) {
            throw new IllegalArgumentException("Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list.");
        }
        int size = this.postLookaheadComposedSlotIds.getSize();
        int i14 = this.currentPostLookaheadIndex;
        if (size == i14) {
            this.postLookaheadComposedSlotIds.m185067c(slotId);
        } else {
            this.postLookaheadComposedSlotIds.m185063B(i14, slotId);
        }
        this.currentPostLookaheadIndex++;
        if (!this.precomposeMap.containsKey(slotId)) {
            this.postLookaheadPrecomposeSlotHandleMap.put(slotId, m13919G(slotId, content));
            if (this.root.m14256X() == LayoutNode.EnumC3370d.LayingOut) {
                this.root.m14305r1(true);
            } else {
                LayoutNode.m14197u1(this.root, true, false, false, 6, null);
            }
        }
        LayoutNode layoutNode = this.precomposeMap.get(slotId);
        if (layoutNode == null) {
            return C41063f.m123527n();
        }
        List<C3380f.b> listM14500N1 = layoutNode.m14273e0().m14500N1();
        int size2 = listM14500N1.size();
        for (int i15 = 0; i15 < size2; i15++) {
            listM14500N1.get(i15).m14509W1();
        }
        return listM14500N1;
    }

    @NotNull
    /* renamed from: G */
    public final C3325l1.a m13919G(Object slotId, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        if (!this.root.m14235M0()) {
            return new C3282e();
        }
        m13915B();
        if (!this.slotIdToNode.containsKey(slotId)) {
            this.postLookaheadPrecomposeSlotHandleMap.remove(slotId);
            HashMap<Object, LayoutNode> map = this.precomposeMap;
            LayoutNode layoutNodeM13927O = map.get(slotId);
            if (layoutNodeM13927O == null) {
                layoutNodeM13927O = m13927O(slotId);
                if (layoutNodeM13927O != null) {
                    m13917D(this.root.m14237N().indexOf(layoutNodeM13927O), this.root.m14237N().size(), 1);
                    this.precomposedCount++;
                } else {
                    layoutNodeM13927O = m13932v(this.root.m14237N().size());
                    this.precomposedCount++;
                }
                map.put(slotId, layoutNodeM13927O);
            }
            m13925M(layoutNodeM13927O, slotId, content);
        }
        return new C3283f(slotId);
    }

    /* renamed from: H */
    public final void m13920H(LayoutNode layoutNode) {
        C3380f.b bVarM14273e0 = layoutNode.m14273e0();
        LayoutNode.EnumC3371e enumC3371e = LayoutNode.EnumC3371e.NotUsed;
        bVarM14273e0.m14517j2(enumC3371e);
        C3380f.a aVarM14263a0 = layoutNode.m14263a0();
        if (aVarM14263a0 != null) {
            aVarM14263a0.m14475c2(enumC3371e);
        }
    }

    /* renamed from: I */
    public final void m13921I(AbstractC3050c abstractC3050c) {
        this.compositionContext = abstractC3050c;
    }

    /* renamed from: J */
    public final void m13922J(@NotNull InterfaceC3331n1 interfaceC3331n1) {
        if (this.slotReusePolicy != interfaceC3331n1) {
            this.slotReusePolicy = interfaceC3331n1;
            m13916C(false);
            LayoutNode.m14201y1(this.root, false, false, false, 7, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0083  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<androidx.compose.p019ui.layout.InterfaceC3318j0> m13923K(java.lang.Object r13, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r14) {
        /*
            r12 = this;
            r12.m13915B()
            androidx.compose.ui.node.LayoutNode r0 = r12.root
            androidx.compose.ui.node.LayoutNode$d r0 = r0.m14256X()
            androidx.compose.ui.node.LayoutNode$d r1 = androidx.compose.p019ui.node.LayoutNode.EnumC3370d.Measuring
            r2 = 0
            r3 = 1
            if (r0 == r1) goto L1e
            androidx.compose.ui.node.LayoutNode$d r4 = androidx.compose.p019ui.node.LayoutNode.EnumC3370d.LayingOut
            if (r0 == r4) goto L1e
            androidx.compose.ui.node.LayoutNode$d r4 = androidx.compose.p019ui.node.LayoutNode.EnumC3370d.LookaheadMeasuring
            if (r0 == r4) goto L1e
            androidx.compose.ui.node.LayoutNode$d r4 = androidx.compose.p019ui.node.LayoutNode.EnumC3370d.LookaheadLayingOut
            if (r0 != r4) goto L1c
            goto L1e
        L1c:
            r4 = r2
            goto L1f
        L1e:
            r4 = r3
        L1f:
            if (r4 != 0) goto L26
            java.lang.String r4 = "subcompose can only be used inside the measure or layout blocks"
            p461o1.C56809a.m177183b(r4)
        L26:
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r4 = r12.slotIdToNode
            java.lang.Object r5 = r4.get(r13)
            if (r5 != 0) goto L5b
            java.util.HashMap<java.lang.Object, androidx.compose.ui.node.LayoutNode> r5 = r12.precomposeMap
            java.lang.Object r5 = r5.remove(r13)
            androidx.compose.ui.node.LayoutNode r5 = (androidx.compose.p019ui.node.LayoutNode) r5
            if (r5 == 0) goto L4b
            int r6 = r12.precomposedCount
            if (r6 <= 0) goto L3d
            r2 = r3
        L3d:
            if (r2 != 0) goto L44
            java.lang.String r2 = "Check failed."
            p461o1.C56809a.m177183b(r2)
        L44:
            int r2 = r12.precomposedCount
            int r2 = r2 + (-1)
            r12.precomposedCount = r2
            goto L58
        L4b:
            androidx.compose.ui.node.LayoutNode r2 = r12.m13927O(r13)
            if (r2 != 0) goto L57
            int r2 = r12.currentIndex
            androidx.compose.ui.node.LayoutNode r2 = r12.m13932v(r2)
        L57:
            r5 = r2
        L58:
            r4.put(r13, r5)
        L5b:
            androidx.compose.ui.node.LayoutNode r5 = (androidx.compose.p019ui.node.LayoutNode) r5
            androidx.compose.ui.node.LayoutNode r2 = r12.root
            java.util.List r2 = r2.m14237N()
            int r4 = r12.currentIndex
            java.lang.Object r2 = kotlin.collections.CollectionsKt.m123365x0(r2, r4)
            if (r2 == r5) goto L83
            androidx.compose.ui.node.LayoutNode r2 = r12.root
            java.util.List r2 = r2.m14237N()
            int r7 = r2.indexOf(r5)
            int r8 = r12.currentIndex
            if (r7 < r8) goto L85
            if (r8 == r7) goto L83
            r10 = 4
            r11 = 0
            r9 = 0
            r6 = r12
            m13896E(r6, r7, r8, r9, r10, r11)
            goto La5
        L83:
            r6 = r12
            goto La5
        L85:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r14 = "Key \""
            r12.append(r14)
            r12.append(r13)
            java.lang.String r13 = "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item."
            r12.append(r13)
            java.lang.String r12 = r12.toString()
            java.lang.IllegalArgumentException r13 = new java.lang.IllegalArgumentException
            java.lang.String r12 = r12.toString()
            r13.<init>(r12)
            throw r13
        La5:
            int r12 = r6.currentIndex
            int r12 = r12 + r3
            r6.currentIndex = r12
            r6.m13925M(r5, r13, r14)
            if (r0 == r1) goto Lb9
            androidx.compose.ui.node.LayoutNode$d r12 = androidx.compose.p019ui.node.LayoutNode.EnumC3370d.LayingOut
            if (r0 != r12) goto Lb4
            goto Lb9
        Lb4:
            java.util.List r12 = r5.m14209D()
            return r12
        Lb9:
            java.util.List r12 = r5.m14212E()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.layout.LayoutNodeSubcompositionsState.m13923K(java.lang.Object, kotlin.jvm.functions.Function2):java.util.List");
    }

    /* renamed from: L */
    public final void m13924L(LayoutNode node, C3276a nodeState) {
        AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
        AbstractC84454k abstractC84454kM265768d = companion.m265768d();
        Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
        AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
        try {
            LayoutNode layoutNode = this.root;
            layoutNode.ignoreRemeasureRequests = true;
            Function2<InterfaceC3048a, Integer, Unit> function2M13939c = nodeState.m13939c();
            InterfaceC53435f2 composition = nodeState.getComposition();
            AbstractC3050c abstractC3050c = this.compositionContext;
            if (abstractC3050c == null) {
                throw new IllegalStateException("parent composition reference not set");
            }
            nodeState.m13945i(m13926N(composition, node, nodeState.getForceReuse(), abstractC3050c, C76975c.m241306c(-1750409193, true, new C3284g(nodeState, function2M13939c))));
            nodeState.m13948l(false);
            layoutNode.ignoreRemeasureRequests = false;
            Unit unit = Unit.f159932a;
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
        } catch (Throwable th4) {
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            throw th4;
        }
    }

    /* renamed from: M */
    public final void m13925M(LayoutNode node, Object slotId, Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        HashMap<LayoutNode, C3276a> map = this.nodeToNodeState;
        C3276a c3276a = map.get(node);
        if (c3276a == null) {
            C3276a c3276a2 = new C3276a(slotId, C3320k.f18840a.m14090a(), null, 4, null);
            map.put(node, c3276a2);
            c3276a = c3276a2;
        }
        C3276a c3276a3 = c3276a;
        InterfaceC53435f2 composition = c3276a3.getComposition();
        boolean zMo12348s = composition != null ? composition.mo12348s() : true;
        if (c3276a3.m13939c() != content || zMo12348s || c3276a3.getForceRecompose()) {
            c3276a3.m13946j(content);
            m13924L(node, c3276a3);
            c3276a3.m13947k(false);
        }
    }

    /* renamed from: N */
    public final InterfaceC53435f2 m13926N(InterfaceC53435f2 existing, LayoutNode container, boolean reuseContent, AbstractC3050c parent, Function2<? super InterfaceC3048a, ? super Integer, Unit> composable) {
        if (existing == null || existing.getDisposed()) {
            existing = C3520q3.m15207a(container, parent);
        }
        if (reuseContent) {
            existing.mo12334e(composable);
            return existing;
        }
        existing.mo12331b(composable);
        return existing;
    }

    /* renamed from: O */
    public final LayoutNode m13927O(Object slotId) {
        int i14;
        if (this.reusableCount == 0) {
            return null;
        }
        int size = this.root.m14237N().size() - this.precomposedCount;
        int i15 = size - this.reusableCount;
        int i16 = size - 1;
        int i17 = i16;
        while (true) {
            if (i17 < i15) {
                i14 = -1;
                break;
            }
            if (Intrinsics.m123810e(m13914A(i17), slotId)) {
                i14 = i17;
                break;
            }
            i17--;
        }
        if (i14 == -1) {
            while (i16 >= i15) {
                C3276a c3276a = this.nodeToNodeState.get(this.root.m14237N().get(i16));
                Intrinsics.m123812g(c3276a);
                C3276a c3276a2 = c3276a;
                if (c3276a2.getSlotId() == C3322k1.f18843a || this.slotReusePolicy.mo8209b(slotId, c3276a2.getSlotId())) {
                    c3276a2.m13949m(slotId);
                    i17 = i16;
                    i14 = i17;
                    break;
                }
                i16--;
            }
            i17 = i16;
        }
        if (i14 == -1) {
            return null;
        }
        if (i17 != i15) {
            m13917D(i17, i15, 1);
        }
        this.reusableCount--;
        LayoutNode layoutNode = this.root.m14237N().get(i15);
        C3276a c3276a3 = this.nodeToNodeState.get(layoutNode);
        Intrinsics.m123812g(c3276a3);
        C3276a c3276a4 = c3276a3;
        c3276a4.m13944h(C53513x2.m167685f(Boolean.TRUE, null, 2, null));
        c3276a4.m13948l(true);
        c3276a4.m13947k(true);
        return layoutNode;
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: b */
    public void mo13928b() {
        m13933w();
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: e */
    public void mo13929e() {
        m13916C(true);
    }

    @Override // kotlin.InterfaceC53452j
    /* renamed from: k */
    public void mo13930k() {
        m13916C(false);
    }

    @NotNull
    /* renamed from: u */
    public final InterfaceC3321k0 m13931u(@NotNull final Function2<? super InterfaceC3328m1, ? super C42753b, ? extends InterfaceC3324l0> block) {
        final String str = this.NoIntrinsicsMessage;
        return new LayoutNode.NoIntrinsicsMeasurePolicy(str) { // from class: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1

            /* compiled from: SubcomposeLayout.kt */
            @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR'\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e¢\u0006\u0002\b\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m122960d2 = {"androidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1$a", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", "Landroidx/compose/ui/layout/a;", "", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "getHeight", "()I", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "getWidth", OTUXParamsKeys.OT_UX_WIDTH, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$a */
            public static final class C3279a implements InterfaceC3324l0 {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC3324l0 f18753a;

                /* renamed from: b */
                public final /* synthetic */ LayoutNodeSubcompositionsState f18754b;

                /* renamed from: c */
                public final /* synthetic */ int f18755c;

                /* renamed from: d */
                public final /* synthetic */ InterfaceC3324l0 f18756d;

                public C3279a(InterfaceC3324l0 interfaceC3324l0, LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, int i14, InterfaceC3324l0 interfaceC3324l02) {
                    this.f18754b = layoutNodeSubcompositionsState;
                    this.f18755c = i14;
                    this.f18756d = interfaceC3324l02;
                    this.f18753a = interfaceC3324l0;
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                /* renamed from: getHeight */
                public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() {
                    return this.f18753a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                public int getWidth() {
                    return this.f18753a.getWidth();
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                @NotNull
                /* renamed from: v */
                public Map<AbstractC3290a, Integer> mo7684v() {
                    return this.f18753a.mo7684v();
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                /* renamed from: w */
                public Function1<InterfaceC3310g1, Unit> mo7685w() {
                    return this.f18753a.mo7685w();
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                /* renamed from: x */
                public void mo7686x() {
                    this.f18754b.currentPostLookaheadIndex = this.f18755c;
                    this.f18756d.mo7686x();
                    this.f18754b.m13935y();
                }
            }

            /* compiled from: SubcomposeLayout.kt */
            @Metadata(m122959d1 = {"\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR'\u0010\u0013\u001a\u0015\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e¢\u0006\u0002\b\u00108VX\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m122960d2 = {"androidx/compose/ui/layout/LayoutNodeSubcompositionsState$createMeasurePolicy$1$b", "Landroidx/compose/ui/layout/l0;", "", "x", "()V", "", "Landroidx/compose/ui/layout/a;", "", Defaults.ABLY_VERSION_PARAM, "()Ljava/util/Map;", "alignmentLines", "getHeight", "()I", OTUXParamsKeys.OT_UX_HEIGHT, "Lkotlin/Function1;", "Landroidx/compose/ui/layout/g1;", "Lkotlin/ExtensionFunctionType;", "w", "()Lkotlin/jvm/functions/Function1;", "rulers", "getWidth", OTUXParamsKeys.OT_UX_WIDTH, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$createMeasurePolicy$1$b */
            public static final class C3280b implements InterfaceC3324l0 {

                /* renamed from: a */
                public final /* synthetic */ InterfaceC3324l0 f18757a;

                /* renamed from: b */
                public final /* synthetic */ LayoutNodeSubcompositionsState f18758b;

                /* renamed from: c */
                public final /* synthetic */ int f18759c;

                /* renamed from: d */
                public final /* synthetic */ InterfaceC3324l0 f18760d;

                public C3280b(InterfaceC3324l0 interfaceC3324l0, LayoutNodeSubcompositionsState layoutNodeSubcompositionsState, int i14, InterfaceC3324l0 interfaceC3324l02) {
                    this.f18758b = layoutNodeSubcompositionsState;
                    this.f18759c = i14;
                    this.f18760d = interfaceC3324l02;
                    this.f18757a = interfaceC3324l0;
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                /* renamed from: getHeight */
                public int getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() {
                    return this.f18757a.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                public int getWidth() {
                    return this.f18757a.getWidth();
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                @NotNull
                /* renamed from: v */
                public Map<AbstractC3290a, Integer> mo7684v() {
                    return this.f18757a.mo7684v();
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                /* renamed from: w */
                public Function1<InterfaceC3310g1, Unit> mo7685w() {
                    return this.f18757a.mo7685w();
                }

                @Override // androidx.compose.p019ui.layout.InterfaceC3324l0
                /* renamed from: x */
                public void mo7686x() {
                    this.f18758b.currentIndex = this.f18759c;
                    this.f18760d.mo7686x();
                    LayoutNodeSubcompositionsState layoutNodeSubcompositionsState = this.f18758b;
                    layoutNodeSubcompositionsState.m13934x(layoutNodeSubcompositionsState.currentIndex);
                }
            }

            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            @NotNull
            /* renamed from: c */
            public InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
                this.f18751b.scope.m13953v(interfaceC3327m0.getLayoutDirection());
                this.f18751b.scope.m13951a(interfaceC3327m0.getDensity());
                this.f18751b.scope.m13952r(interfaceC3327m0.getFontScale());
                if (interfaceC3327m0.mo8220N0() || this.f18751b.root.getLookaheadRoot() == null) {
                    this.f18751b.currentIndex = 0;
                    InterfaceC3324l0 interfaceC3324l0Invoke = block.invoke(this.f18751b.scope, C42753b.m134716a(j14));
                    return new C3280b(interfaceC3324l0Invoke, this.f18751b, this.f18751b.currentIndex, interfaceC3324l0Invoke);
                }
                this.f18751b.currentPostLookaheadIndex = 0;
                InterfaceC3324l0 interfaceC3324l0Invoke2 = block.invoke(this.f18751b.postLookaheadMeasureScope, C42753b.m134716a(j14));
                return new C3279a(interfaceC3324l0Invoke2, this.f18751b, this.f18751b.currentPostLookaheadIndex, interfaceC3324l0Invoke2);
            }
        };
    }

    /* renamed from: v */
    public final LayoutNode m13932v(int index) {
        LayoutNode layoutNode = new LayoutNode(true, 0, 2, null);
        LayoutNode layoutNode2 = this.root;
        layoutNode2.ignoreRemeasureRequests = true;
        this.root.m14210D0(index, layoutNode);
        layoutNode2.ignoreRemeasureRequests = false;
        return layoutNode;
    }

    /* renamed from: w */
    public final void m13933w() {
        LayoutNode layoutNode = this.root;
        layoutNode.ignoreRemeasureRequests = true;
        Iterator<T> it = this.nodeToNodeState.values().iterator();
        while (it.hasNext()) {
            InterfaceC53435f2 composition = ((C3276a) it.next()).getComposition();
            if (composition != null) {
                composition.dispose();
            }
        }
        this.root.m14298o1();
        layoutNode.ignoreRemeasureRequests = false;
        this.nodeToNodeState.clear();
        this.slotIdToNode.clear();
        this.precomposedCount = 0;
        this.reusableCount = 0;
        this.precomposeMap.clear();
        m13915B();
    }

    /* renamed from: x */
    public final void m13934x(int startIndex) {
        boolean z14 = false;
        this.reusableCount = 0;
        int size = (this.root.m14237N().size() - this.precomposedCount) - 1;
        if (startIndex <= size) {
            this.reusableSlotIdsSet.clear();
            if (startIndex <= size) {
                int i14 = startIndex;
                while (true) {
                    this.reusableSlotIdsSet.add(m13914A(i14));
                    if (i14 == size) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
            this.slotReusePolicy.mo8208a(this.reusableSlotIdsSet);
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            AbstractC84454k abstractC84454kM265768d = companion.m265768d();
            Function1<Object, Unit> function1Mo265717h = abstractC84454kM265768d != null ? abstractC84454kM265768d.mo265717h() : null;
            AbstractC84454k abstractC84454kM265770f = companion.m265770f(abstractC84454kM265768d);
            boolean z15 = false;
            while (size >= startIndex) {
                try {
                    LayoutNode layoutNode = this.root.m14237N().get(size);
                    C3276a c3276a = this.nodeToNodeState.get(layoutNode);
                    Intrinsics.m123812g(c3276a);
                    C3276a c3276a2 = c3276a;
                    Object slotId = c3276a2.getSlotId();
                    if (this.reusableSlotIdsSet.contains(slotId)) {
                        this.reusableCount++;
                        if (c3276a2.m13937a()) {
                            m13920H(layoutNode);
                            c3276a2.m13943g(false);
                            z15 = true;
                        }
                    } else {
                        LayoutNode layoutNode2 = this.root;
                        layoutNode2.ignoreRemeasureRequests = true;
                        this.nodeToNodeState.remove(layoutNode);
                        InterfaceC53435f2 composition = c3276a2.getComposition();
                        if (composition != null) {
                            composition.dispose();
                        }
                        this.root.m14300p1(size, 1);
                        layoutNode2.ignoreRemeasureRequests = false;
                    }
                    this.slotIdToNode.remove(slotId);
                    size--;
                } catch (Throwable th4) {
                    companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
                    throw th4;
                }
            }
            Unit unit = Unit.f159932a;
            companion.m265775m(abstractC84454kM265768d, abstractC84454kM265770f, function1Mo265717h);
            z14 = z15;
        }
        if (z14) {
            AbstractC84454k.INSTANCE.m265776n();
        }
        m13915B();
    }

    /* renamed from: y */
    public final void m13935y() {
        C41068k.m123549J(this.postLookaheadPrecomposeSlotHandleMap.entrySet(), new C3281d());
    }

    /* renamed from: z */
    public final void m13936z() {
        if (this.reusableCount != this.root.m14237N().size()) {
            Iterator<Map.Entry<LayoutNode, C3276a>> it = this.nodeToNodeState.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().m13947k(true);
            }
            if (this.root.m14275f0()) {
                return;
            }
            LayoutNode.m14201y1(this.root, false, false, false, 7, null);
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010 \u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010#\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR(\u0010*\u001a\b\u0012\u0004\u0012\u00020\u001a0$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010-\u001a\u00020\u001a2\u0006\u0010+\u001a\u00020\u001a8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\n\u0010\u001d\"\u0004\b,\u0010\u001f¨\u0006."}, m122960d2 = {"Landroidx/compose/ui/layout/LayoutNodeSubcompositionsState$a;", "", "slotId", "Lkotlin/Function0;", "", "content", "Ln0/f2;", "composition", "<init>", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;Ln0/f2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", PhoneLaunchActivity.TAG, "()Ljava/lang/Object;", "m", "(Ljava/lang/Object;)V", "b", "Lkotlin/jvm/functions/Function2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function2;", "j", "(Lkotlin/jvm/functions/Function2;)V", "Ln0/f2;", "()Ln0/f2;", "i", "(Ln0/f2;)V", "", "d", "Z", "()Z", "k", "(Z)V", "forceRecompose", "e", "l", "forceReuse", "Ln0/i1;", "Ln0/i1;", "getActiveState", "()Ln0/i1;", "h", "(Ln0/i1;)V", "activeState", "value", "g", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$a */
    public static final class C3276a {

        /* renamed from: a, reason: from kotlin metadata */
        public Object slotId;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Function2<? super InterfaceC3048a, ? super Integer, Unit> content;

        /* renamed from: c, reason: from kotlin metadata */
        public InterfaceC53435f2 composition;

        /* renamed from: d, reason: from kotlin metadata */
        public boolean forceRecompose;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean forceReuse;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public InterfaceC53449i1<Boolean> activeState;

        public C3276a(Object obj, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC53435f2 interfaceC53435f2) {
            this.slotId = obj;
            this.content = function2;
            this.composition = interfaceC53435f2;
            this.activeState = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        }

        /* renamed from: a */
        public final boolean m13937a() {
            return this.activeState.getValue().booleanValue();
        }

        /* renamed from: b, reason: from getter */
        public final InterfaceC53435f2 getComposition() {
            return this.composition;
        }

        @NotNull
        /* renamed from: c */
        public final Function2<InterfaceC3048a, Integer, Unit> m13939c() {
            return this.content;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getForceRecompose() {
            return this.forceRecompose;
        }

        /* renamed from: e, reason: from getter */
        public final boolean getForceReuse() {
            return this.forceReuse;
        }

        /* renamed from: f, reason: from getter */
        public final Object getSlotId() {
            return this.slotId;
        }

        /* renamed from: g */
        public final void m13943g(boolean z14) {
            this.activeState.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: h */
        public final void m13944h(@NotNull InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.activeState = interfaceC53449i1;
        }

        /* renamed from: i */
        public final void m13945i(InterfaceC53435f2 interfaceC53435f2) {
            this.composition = interfaceC53435f2;
        }

        /* renamed from: j */
        public final void m13946j(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.content = function2;
        }

        /* renamed from: k */
        public final void m13947k(boolean z14) {
            this.forceRecompose = z14;
        }

        /* renamed from: l */
        public final void m13948l(boolean z14) {
            this.forceReuse = z14;
        }

        /* renamed from: m */
        public final void m13949m(Object obj) {
            this.slotId = obj;
        }

        public /* synthetic */ C3276a(Object obj, Function2 function2, InterfaceC53435f2 interfaceC53435f2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, function2, (i14 & 4) != 0 ? null : interfaceC53435f2);
        }
    }

    /* compiled from: SubcomposeLayout.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"androidx/compose/ui/layout/LayoutNodeSubcompositionsState$e", "Landroidx/compose/ui/layout/l1$a;", "", "dispose", "()V", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.layout.LayoutNodeSubcompositionsState$e */
    public static final class C3282e implements C3325l1.a {
        @Override // androidx.compose.p019ui.layout.C3325l1.a
        public void dispose() {
        }
    }
}
