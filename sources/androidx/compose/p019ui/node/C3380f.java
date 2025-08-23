package androidx.compose.p019ui.node;

import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.node.LayoutNode;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p257g1.C28691c;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p461o1.C56809a;
import p500p0.C59138b;
import p501p1.AbstractC59248a;
import p501p1.C59252b0;
import p501p1.C59261e0;
import p501p1.C59264f0;
import p501p1.C59267g0;
import p501p1.C59311y0;
import p501p1.InterfaceC59251b;
import p501p1.InterfaceC59273i0;

/* compiled from: LayoutNodeLayoutDelegate.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0017\u001bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0010\u0010\rJ\r\u0010\u0011\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\rJ\u000f\u0010\u0012\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0012\u0010\rJ\r\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b\u0013\u0010\rJ\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\rJ\r\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\rJ\r\u0010\u0016\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020 8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R$\u0010(\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b&\u0010\u001c\u001a\u0004\b'\u0010\u001eR$\u0010+\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u001eR\u0016\u0010-\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010\u001cR$\u00100\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b.\u0010\u001c\u001a\u0004\b/\u0010\u001eR$\u00103\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00198\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b1\u0010\u001c\u001a\u0004\b2\u0010\u001eR\u0016\u00105\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u0010\u001cR\u0016\u00109\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010;\u001a\u0002068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u00108R*\u0010@\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010\u001c\u001a\u0004\b>\u0010\u001e\"\u0004\b\u001c\u0010?R*\u0010D\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bA\u0010\u001c\u001a\u0004\bB\u0010\u001e\"\u0004\bC\u0010?R*\u0010J\u001a\u0002062\u0006\u0010<\u001a\u0002068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00108\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR*\u0010N\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010\u001c\u001a\u0004\bL\u0010\u001e\"\u0004\bM\u0010?R*\u0010R\u001a\u00020\u00192\u0006\u0010<\u001a\u00020\u00198\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bO\u0010\u001c\u001a\u0004\bP\u0010\u001e\"\u0004\bQ\u0010?R*\u0010U\u001a\u0002062\u0006\u0010<\u001a\u0002068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u00108\u001a\u0004\bS\u0010G\"\u0004\bT\u0010IR\u001e\u0010Z\u001a\u00060VR\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\b8\u0010YR0\u0010_\u001a\b\u0018\u00010[R\u00020\u00002\f\u0010\u001a\u001a\b\u0018\u00010[R\u00020\u00008\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bF\u0010\\\u001a\u0004\b]\u0010^R\u001c\u0010`\u001a\u00020\u00068\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bS\u0010'R\u001a\u0010c\u001a\b\u0012\u0004\u0012\u00020\b0a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010bR\u0011\u0010g\u001a\u00020d8F¢\u0006\u0006\u001a\u0004\be\u0010fR\u0019\u0010j\u001a\u0004\u0018\u00010\u00068Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bh\u0010iR\u0019\u0010l\u001a\u0004\u0018\u00010\u00068Fø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\bk\u0010iR\u0014\u0010n\u001a\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bm\u0010GR\u0014\u0010p\u001a\u0002068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010GR\u0014\u0010s\u001a\u00020q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bW\u0010rR\u0016\u0010u\u001a\u0004\u0018\u00010q8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bt\u0010r\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006v"}, m122960d2 = {"Landroidx/compose/ui/node/f;", "", "Landroidx/compose/ui/node/LayoutNode;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/LayoutNode;)V", "Ll2/b;", "constraints", "", "U", "(J)V", "T", "O", "()V", "R", "P", "Q", "S", "q", "c0", "M", "V", "N", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroidx/compose/ui/node/LayoutNode;", "", "<set-?>", "b", "Z", "w", "()Z", "detachedFromParentLookaheadPass", "Landroidx/compose/ui/node/LayoutNode$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/compose/ui/node/LayoutNode$d;", "B", "()Landroidx/compose/ui/node/LayoutNode$d;", "layoutState", "d", "J", "measurePending", "e", "A", "layoutPending", PhoneLaunchActivity.TAG, "layoutPendingForAlignment", "g", "G", "lookaheadMeasurePending", "h", "F", "lookaheadLayoutPending", "i", "lookaheadLayoutPendingForAlignment", "", "j", "I", "nextChildLookaheadPlaceOrder", "k", "nextChildPlaceOrder", "value", "l", Defaults.ABLY_VERSION_PARAM, "(Z)V", "coordinatesAccessedDuringPlacement", "m", "u", "Y", "coordinatesAccessedDuringModifierPlacement", "n", "s", "()I", "W", "(I)V", "childrenAccessingCoordinatesDuringPlacement", "o", "E", "b0", "lookaheadCoordinatesAccessedDuringPlacement", "p", "D", "a0", "lookaheadCoordinatesAccessedDuringModifierPlacement", "t", "X", "childrenAccessingLookaheadCoordinatesDuringPlacement", "Landroidx/compose/ui/node/f$b;", "r", "Landroidx/compose/ui/node/f$b;", "()Landroidx/compose/ui/node/f$b;", "measurePassDelegate", "Landroidx/compose/ui/node/f$a;", "Landroidx/compose/ui/node/f$a;", "H", "()Landroidx/compose/ui/node/f$a;", "lookaheadPassDelegate", "performMeasureConstraints", "Lkotlin/Function0;", "Lkotlin/jvm/functions/Function0;", "performMeasureBlock", "Landroidx/compose/ui/node/l;", "K", "()Landroidx/compose/ui/node/l;", "outerCoordinator", "y", "()Ll2/b;", "lastConstraints", "z", "lastLookaheadConstraints", "x", OTUXParamsKeys.OT_UX_HEIGHT, "L", OTUXParamsKeys.OT_UX_WIDTH, "Lp1/b;", "()Lp1/b;", "alignmentLinesOwner", "C", "lookaheadAlignmentLinesOwner", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.node.f */
/* loaded from: classes.dex */
public final class C3380f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final LayoutNode layoutNode;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean detachedFromParentLookaheadPass;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean measurePending;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean layoutPending;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean layoutPendingForAlignment;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean lookaheadMeasurePending;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean lookaheadLayoutPending;

    /* renamed from: i, reason: from kotlin metadata */
    public boolean lookaheadLayoutPendingForAlignment;

    /* renamed from: j, reason: from kotlin metadata */
    public int nextChildLookaheadPlaceOrder;

    /* renamed from: k, reason: from kotlin metadata */
    public int nextChildPlaceOrder;

    /* renamed from: l, reason: from kotlin metadata */
    public boolean coordinatesAccessedDuringPlacement;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean coordinatesAccessedDuringModifierPlacement;

    /* renamed from: n, reason: from kotlin metadata */
    public int childrenAccessingCoordinatesDuringPlacement;

    /* renamed from: o, reason: from kotlin metadata */
    public boolean lookaheadCoordinatesAccessedDuringPlacement;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean lookaheadCoordinatesAccessedDuringModifierPlacement;

    /* renamed from: q, reason: from kotlin metadata */
    public int childrenAccessingLookaheadCoordinatesDuringPlacement;

    /* renamed from: s, reason: from kotlin metadata */
    public a lookaheadPassDelegate;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public LayoutNode.EnumC3370d layoutState = LayoutNode.EnumC3370d.Idle;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final b measurePassDelegate = new b();

    /* renamed from: t, reason: from kotlin metadata */
    public long performMeasureConstraints = C42754c.m134740b(0, 0, 0, 0, 15, null);

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Function0<Unit> performMeasureBlock = new d();

    /* compiled from: LayoutNodeLayoutDelegate.kt */
    @Metadata(m122959d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b&\n\u0002\u0018\u0002\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0019\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\tJ\u000f\u0010\u001c\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001c\u0010\tJ\u000f\u0010\u001d\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001d\u0010\tJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\tJ\u001b\u0010#\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 H\u0016¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u00020\u00072\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0013H\u0016¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0007H\u0016¢\u0006\u0004\b(\u0010\tJ\u000f\u0010)\u001a\u00020\u0007H\u0016¢\u0006\u0004\b)\u0010\tJ\r\u0010*\u001a\u00020\u0007¢\u0006\u0004\b*\u0010\tJ\u001a\u0010-\u001a\u00020\u00012\u0006\u0010,\u001a\u00020+H\u0016ø\u0001\u0000¢\u0006\u0004\b-\u0010.J\u0018\u00100\u001a\u00020/2\u0006\u0010,\u001a\u00020+ø\u0001\u0000¢\u0006\u0004\b0\u00101J=\u00102\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0019\u0010\u0016\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u0015H\u0014ø\u0001\u0000¢\u0006\u0004\b2\u00103J*\u00104\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0014ø\u0001\u0000¢\u0006\u0004\b4\u00105J\u0018\u00107\u001a\u00020\"2\u0006\u00106\u001a\u00020!H\u0096\u0002¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\"2\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b:\u0010;J\u0017\u0010<\u001a\u00020\"2\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b<\u0010;J\u0017\u0010>\u001a\u00020\"2\u0006\u0010=\u001a\u00020\"H\u0016¢\u0006\u0004\b>\u0010;J\u0017\u0010?\u001a\u00020\"2\u0006\u0010=\u001a\u00020\"H\u0016¢\u0006\u0004\b?\u0010;J\u0015\u0010A\u001a\u00020\u00072\u0006\u0010@\u001a\u00020/¢\u0006\u0004\bA\u0010BJ\r\u0010C\u001a\u00020\u0007¢\u0006\u0004\bC\u0010\tJ\r\u0010D\u001a\u00020/¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u0007H\u0000¢\u0006\u0004\bF\u0010\tJ\r\u0010G\u001a\u00020\u0007¢\u0006\u0004\bG\u0010\tJ\r\u0010H\u001a\u00020\u0007¢\u0006\u0004\bH\u0010\tR\u0016\u0010K\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u001e\u0010O\u001a\u00020\"2\u0006\u0010L\u001a\u00020\"8\u0002@BX\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\"\u0010U\u001a\u00020\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bP\u0010N\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010]\u001a\u00020V8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010a\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b^\u0010J\u001a\u0004\b_\u0010E\"\u0004\b`\u0010BR\"\u0010e\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bb\u0010J\u001a\u0004\bc\u0010E\"\u0004\bd\u0010BR\u0016\u0010g\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010JR\u001e\u0010j\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bh\u0010iR*\u0010o\u001a\u00020\u000f2\u0006\u0010L\u001a\u00020\u000f8\u0000@BX\u0080\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\bk\u0010l\u001a\u0004\bm\u0010nR$\u0010t\u001a\u00020\u00112\u0006\u0010L\u001a\u00020\u00118\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sRJ\u0010y\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00152\u0019\u0010L\u001a\u0015\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0013¢\u0006\u0002\b\u00158\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR(\u0010~\u001a\u0004\u0018\u00010\u00172\b\u0010L\u001a\u0004\u0018\u00010\u00178\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R%\u0010\u0082\u0001\u001a\u00020/8\u0016@\u0016X\u0096\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010J\u001a\u0005\b\u0080\u0001\u0010E\"\u0005\b\u0081\u0001\u0010BR \u0010\u0087\u0001\u001a\u00030\u0083\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0084\u0001\u0010\u0086\u0001R#\u0010\u008c\u0001\u001a\u000e\u0012\t\u0012\u00070\u0000R\u00030\u0089\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R&\u0010\u0090\u0001\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010J\u001a\u0005\b\u008e\u0001\u0010E\"\u0005\b\u008f\u0001\u0010BR'\u0010\u0093\u0001\u001a\u00020/2\u0006\u0010L\u001a\u00020/8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010J\u001a\u0005\b\u0092\u0001\u0010ER\u0018\u0010\u0095\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010JR/\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0096\u00012\t\u0010L\u001a\u0005\u0018\u00010\u0096\u00018\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\b\u0097\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R/\u0010\u009e\u0001\u001a\u00020/2\u0007\u0010\u009c\u0001\u001a\u00020/8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b\u009d\u0001\u0010J\u001a\u0005\b\u009e\u0001\u0010E\"\u0005\b\u009f\u0001\u0010BR\u0018\u0010¡\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010JR\u001d\u0010¥\u0001\u001a\b0¢\u0001R\u00030\u0089\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b£\u0001\u0010¤\u0001R\u001c\u0010¨\u0001\u001a\u0004\u0018\u00010+8Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R\u0018\u0010¬\u0001\u001a\u00030©\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bª\u0001\u0010«\u0001R#\u0010°\u0001\u001a\u000e\u0012\t\u0012\u00070\u0000R\u00030\u0089\u00010\u00ad\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b®\u0001\u0010¯\u0001R\u0019\u0010³\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u0016\u0010µ\u0001\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010RR\u0016\u0010·\u0001\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010R\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006¸\u0001"}, m122960d2 = {"Landroidx/compose/ui/node/f$a;", "Landroidx/compose/ui/layout/c1;", "Landroidx/compose/ui/layout/j0;", "Lp1/b;", "Lp1/i0;", "<init>", "(Landroidx/compose/ui/node/f;)V", "", "H1", "()V", "S1", "Landroidx/compose/ui/node/LayoutNode;", "node", "f2", "(Landroidx/compose/ui/node/LayoutNode;)V", "Ll2/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Lg1/c;", "layer", "Y1", "(JFLkotlin/jvm/functions/Function1;Lg1/c;)V", "V1", "I1", "R1", "U1", "D0", "", "Landroidx/compose/ui/layout/a;", "", "L", "()Ljava/util/Map;", "block", "c1", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "m0", "T1", "Ll2/b;", "constraints", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "", "Z1", "(J)Z", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "x1", "(JFLg1/c;)V", "alignmentLine", "Z0", "(Landroidx/compose/ui/layout/a;)I", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", "W0", OTUXParamsKeys.OT_UX_WIDTH, "I0", "o0", "forceRequest", "P1", "(Z)V", "Q1", "g2", "()Z", "X1", "a2", "W1", "i", "Z", "relayoutWithoutParentInProgress", "<set-?>", "j", "I", "previousPlaceOrder", "k", "getPlaceOrder$ui_release", "()I", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "(I)V", "placeOrder", "Landroidx/compose/ui/node/LayoutNode$e;", "l", "Landroidx/compose/ui/node/LayoutNode$e;", "N1", "()Landroidx/compose/ui/node/LayoutNode$e;", "c2", "(Landroidx/compose/ui/node/LayoutNode$e;)V", "measuredByParent", "m", "getDuringAlignmentLinesQuery$ui_release", "setDuringAlignmentLinesQuery$ui_release", "duringAlignmentLinesQuery", "n", "O1", "setPlacedOnce$ui_release", "placedOnce", "o", "measuredOnce", "p", "Ll2/b;", "lookaheadConstraints", "q", "J", "getLastPosition-nOcc-ac$ui_release", "()J", "lastPosition", "r", "F", "getLastZIndex$ui_release", "()F", "lastZIndex", "s", "Lkotlin/jvm/functions/Function1;", "getLastLayerBlock$ui_release", "()Lkotlin/jvm/functions/Function1;", "lastLayerBlock", "t", "Lg1/c;", "getLastExplicitLayer$ui_release", "()Lg1/c;", "lastExplicitLayer", "u", "G", "e2", "isPlaced", "Lp1/a;", Defaults.ABLY_VERSION_PARAM, "Lp1/a;", "()Lp1/a;", "alignmentLines", "Lp0/b;", "Landroidx/compose/ui/node/f;", "w", "Lp0/b;", "_childDelegates", "x", "getChildDelegatesDirty$ui_release", "b2", "childDelegatesDirty", "y", "L1", "layingOutChildren", "z", "parentDataDirty", "", "A", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "parentData", "new", "B", "isPlacedUnderMotionFrameOfReference", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "C", "onNodePlacedCalled", "Landroidx/compose/ui/node/f$b;", "M1", "()Landroidx/compose/ui/node/f$b;", "measurePassDelegate", "K1", "()Ll2/b;", "lastConstraints", "Landroidx/compose/ui/node/l;", "L0", "()Landroidx/compose/ui/node/l;", "innerCoordinator", "", "J1", "()Ljava/util/List;", "childDelegates", "y0", "()Lp1/b;", "parentAlignmentLinesOwner", "o1", "measuredWidth", "p0", "measuredHeight", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.f$a */
    public final class a extends AbstractC3298c1 implements InterfaceC3318j0, InterfaceC59251b, InterfaceC59273i0 {

        /* renamed from: B, reason: from kotlin metadata */
        public boolean isPlacedUnderMotionFrameOfReference;

        /* renamed from: C, reason: from kotlin metadata */
        public boolean onNodePlacedCalled;

        /* renamed from: i, reason: from kotlin metadata */
        public boolean relayoutWithoutParentInProgress;

        /* renamed from: m, reason: from kotlin metadata */
        public boolean duringAlignmentLinesQuery;

        /* renamed from: n, reason: from kotlin metadata */
        public boolean placedOnce;

        /* renamed from: o, reason: from kotlin metadata */
        public boolean measuredOnce;

        /* renamed from: p, reason: from kotlin metadata */
        public C42753b lookaheadConstraints;

        /* renamed from: r, reason: from kotlin metadata */
        public float lastZIndex;

        /* renamed from: s, reason: from kotlin metadata */
        public Function1<? super InterfaceC3247z0, Unit> lastLayerBlock;

        /* renamed from: t, reason: from kotlin metadata */
        public C28691c lastExplicitLayer;

        /* renamed from: u, reason: from kotlin metadata */
        public boolean isPlaced;

        /* renamed from: y, reason: from kotlin metadata */
        public boolean layingOutChildren;

        /* renamed from: j, reason: from kotlin metadata */
        public int previousPlaceOrder = Integer.MAX_VALUE;

        /* renamed from: k, reason: from kotlin metadata */
        public int placeOrder = Integer.MAX_VALUE;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public LayoutNode.EnumC3371e measuredByParent = LayoutNode.EnumC3371e.NotUsed;

        /* renamed from: q, reason: from kotlin metadata */
        public long lastPosition = C42765n.INSTANCE.m134818a();

        /* renamed from: v, reason: from kotlin metadata */
        @NotNull
        public final AbstractC59248a alignmentLines = new C59267g0(this);

        /* renamed from: w, reason: from kotlin metadata */
        @NotNull
        public final C59138b<a> _childDelegates = new C59138b<>(new a[16], 0);

        /* renamed from: x, reason: from kotlin metadata */
        public boolean childDelegatesDirty = true;

        /* renamed from: z, reason: from kotlin metadata */
        public boolean parentDataDirty = true;

        /* renamed from: A, reason: from kotlin metadata */
        public Object parentData = m14459M1().getParentData();

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.node.f$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89225a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f19078a;

            /* renamed from: b */
            public static final /* synthetic */ int[] f19079b;

            static {
                int[] iArr = new int[LayoutNode.EnumC3370d.values().length];
                try {
                    iArr[LayoutNode.EnumC3370d.LookaheadMeasuring.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LayoutNode.EnumC3370d.Measuring.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[LayoutNode.EnumC3370d.LayingOut.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[LayoutNode.EnumC3370d.LookaheadLayingOut.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f19078a = iArr;
                int[] iArr2 = new int[LayoutNode.EnumC3371e.values().length];
                try {
                    iArr2[LayoutNode.EnumC3371e.InMeasureBlock.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[LayoutNode.EnumC3371e.InLayoutBlock.ordinal()] = 2;
                } catch (NoSuchFieldError unused6) {
                }
                f19079b = iArr2;
            }
        }

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.ui.node.f$a$b */
        public static final class b extends Lambda implements Function0<Unit> {

            /* renamed from: e */
            public final /* synthetic */ AbstractC3383i f19081e;

            /* renamed from: f */
            public final /* synthetic */ C3380f f19082f;

            /* compiled from: LayoutNodeLayoutDelegate.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/b;", "child", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.ui.node.f$a$b$a, reason: collision with other inner class name */
            public static final class C89226a extends Lambda implements Function1<InterfaceC59251b, Unit> {

                /* renamed from: d */
                public static final C89226a f19083d = new C89226a();

                public C89226a() {
                    super(1);
                }

                /* renamed from: a */
                public final void m14484a(@NotNull InterfaceC59251b interfaceC59251b) {
                    interfaceC59251b.getAlignmentLines().m185235t(false);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC59251b interfaceC59251b) {
                    m14484a(interfaceC59251b);
                    return Unit.f159932a;
                }
            }

            /* compiled from: LayoutNodeLayoutDelegate.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/b;", "child", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.ui.node.f$a$b$b, reason: collision with other inner class name */
            public static final class C89227b extends Lambda implements Function1<InterfaceC59251b, Unit> {

                /* renamed from: d */
                public static final C89227b f19084d = new C89227b();

                public C89227b() {
                    super(1);
                }

                /* renamed from: a */
                public final void m14485a(@NotNull InterfaceC59251b interfaceC59251b) {
                    interfaceC59251b.getAlignmentLines().m185232q(interfaceC59251b.getAlignmentLines().getUsedDuringParentLayout());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC59251b interfaceC59251b) {
                    m14485a(interfaceC59251b);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AbstractC3383i abstractC3383i, C3380f c3380f) {
                super(0);
                this.f19081e = abstractC3383i;
                this.f19082f = c3380f;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                a.this.m14453I1();
                a.this.mo14474c1(C89226a.f19083d);
                AbstractC3383i lookaheadDelegate = a.this.mo14457L0().getLookaheadDelegate();
                if (lookaheadDelegate != null) {
                    boolean isPlacingForAlignment = lookaheadDelegate.getIsPlacingForAlignment();
                    List<LayoutNode> listM14215F = this.f19082f.layoutNode.m14215F();
                    int size = listM14215F.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        AbstractC3383i lookaheadDelegate2 = listM14215F.get(i14).m14297o0().getLookaheadDelegate();
                        if (lookaheadDelegate2 != null) {
                            lookaheadDelegate2.m14549Z1(isPlacingForAlignment);
                        }
                    }
                }
                this.f19081e.mo14537N1().mo7686x();
                AbstractC3383i lookaheadDelegate3 = a.this.mo14457L0().getLookaheadDelegate();
                if (lookaheadDelegate3 != null) {
                    lookaheadDelegate3.getIsPlacingForAlignment();
                    List<LayoutNode> listM14215F2 = this.f19082f.layoutNode.m14215F();
                    int size2 = listM14215F2.size();
                    for (int i15 = 0; i15 < size2; i15++) {
                        AbstractC3383i lookaheadDelegate4 = listM14215F2.get(i15).m14297o0().getLookaheadDelegate();
                        if (lookaheadDelegate4 != null) {
                            lookaheadDelegate4.m14549Z1(false);
                        }
                    }
                }
                a.this.m14452H1();
                a.this.mo14474c1(C89227b.f19084d);
            }
        }

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.node.f$a$c */
        public static final class c extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3380f f19085d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC3387m f19086e;

            /* renamed from: f */
            public final /* synthetic */ long f19087f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3380f c3380f, InterfaceC3387m interfaceC3387m, long j14) {
                super(0);
                this.f19085d = c3380f;
                this.f19086e = interfaceC3387m;
                this.f19087f = j14;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AbstractC3383i lookaheadDelegate;
                AbstractC3298c1.a placementScope = null;
                if (C59264f0.m185258a(this.f19085d.layoutNode)) {
                    AbstractC3386l wrappedBy = this.f19085d.m14418K().getWrappedBy();
                    if (wrappedBy != null) {
                        placementScope = wrappedBy.getPlacementScope();
                    }
                } else {
                    AbstractC3386l wrappedBy2 = this.f19085d.m14418K().getWrappedBy();
                    if (wrappedBy2 != null && (lookaheadDelegate = wrappedBy2.getLookaheadDelegate()) != null) {
                        placementScope = lookaheadDelegate.getPlacementScope();
                    }
                }
                if (placementScope == null) {
                    placementScope = this.f19086e.getPlacementScope();
                }
                C3380f c3380f = this.f19085d;
                long j14 = this.f19087f;
                AbstractC3383i lookaheadDelegate2 = c3380f.m14418K().getLookaheadDelegate();
                Intrinsics.m123812g(lookaheadDelegate2);
                AbstractC3298c1.a.m14005k(placementScope, lookaheadDelegate2, j14, 0.0f, 2, null);
            }
        }

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.f$a$d */
        public static final class d extends Lambda implements Function1<InterfaceC59251b, Unit> {

            /* renamed from: d */
            public static final d f19088d = new d();

            public d() {
                super(1);
            }

            /* renamed from: a */
            public final void m14486a(@NotNull InterfaceC59251b interfaceC59251b) {
                interfaceC59251b.getAlignmentLines().m185236u(false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC59251b interfaceC59251b) {
                m14486a(interfaceC59251b);
                return Unit.f159932a;
            }
        }

        public a() {
        }

        /* renamed from: Y1 */
        private final void m14449Y1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock, C28691c layer) {
            if (C3380f.this.layoutNode.getIsDeactivated()) {
                C56809a.m177182a("place is called on a deactivated node");
            }
            C3380f.this.layoutState = LayoutNode.EnumC3370d.LookaheadLayingOut;
            this.placedOnce = true;
            this.onNodePlacedCalled = false;
            if (!C42765n.m134809i(position, this.lastPosition)) {
                if (C3380f.this.getLookaheadCoordinatesAccessedDuringModifierPlacement() || C3380f.this.getLookaheadCoordinatesAccessedDuringPlacement()) {
                    C3380f.this.lookaheadLayoutPending = true;
                }
                m14466T1();
            }
            InterfaceC3387m interfaceC3387mM185254b = C59261e0.m185254b(C3380f.this.layoutNode);
            if (C3380f.this.getLookaheadLayoutPending() || !getIsPlaced()) {
                C3380f.this.m14434a0(false);
                getAlignmentLines().m185233r(false);
                C59311y0.m185475d(interfaceC3387mM185254b.getSnapshotObserver(), C3380f.this.layoutNode, false, new c(C3380f.this, interfaceC3387mM185254b, position), 2, null);
            } else {
                AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
                Intrinsics.m123812g(lookaheadDelegate);
                lookaheadDelegate.m14563m2(position);
                m14470X1();
            }
            this.lastPosition = position;
            this.lastZIndex = zIndex;
            this.lastLayerBlock = layerBlock;
            this.lastExplicitLayer = layer;
            C3380f.this.layoutState = LayoutNode.EnumC3370d.Idle;
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: D0 */
        public void mo14450D0() {
            this.layingOutChildren = true;
            getAlignmentLines().m185230o();
            if (C3380f.this.getLookaheadLayoutPending()) {
                m14467U1();
            }
            AbstractC3383i lookaheadDelegate = mo14457L0().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            if (C3380f.this.lookaheadLayoutPendingForAlignment || (!this.duringAlignmentLinesQuery && !lookaheadDelegate.getIsPlacingForAlignment() && C3380f.this.getLookaheadLayoutPending())) {
                C3380f.this.lookaheadLayoutPending = false;
                LayoutNode.EnumC3370d layoutState = C3380f.this.getLayoutState();
                C3380f.this.layoutState = LayoutNode.EnumC3370d.LookaheadLayingOut;
                InterfaceC3387m interfaceC3387mM185254b = C59261e0.m185254b(C3380f.this.layoutNode);
                C3380f.this.m14435b0(false);
                C59311y0.m185476f(interfaceC3387mM185254b.getSnapshotObserver(), C3380f.this.layoutNode, false, new b(lookaheadDelegate, C3380f.this), 2, null);
                C3380f.this.layoutState = layoutState;
                if (C3380f.this.getLookaheadCoordinatesAccessedDuringPlacement() && lookaheadDelegate.getIsPlacingForAlignment()) {
                    requestLayout();
                }
                C3380f.this.lookaheadLayoutPendingForAlignment = false;
            }
            if (getAlignmentLines().getUsedDuringParentLayout()) {
                getAlignmentLines().m185232q(true);
            }
            if (getAlignmentLines().getDirty() && getAlignmentLines().m185226k()) {
                getAlignmentLines().m185229n();
            }
            this.layingOutChildren = false;
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: G, reason: from getter */
        public boolean getIsPlaced() {
            return this.isPlaced;
        }

        /* renamed from: H1 */
        public final void m14452H1() {
            C59138b<LayoutNode> c59138bM14320y0 = C3380f.this.layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    a lookaheadPassDelegate = layoutNodeArrM185078p[i14].getLayoutDelegate().getLookaheadPassDelegate();
                    Intrinsics.m123812g(lookaheadPassDelegate);
                    int i15 = lookaheadPassDelegate.previousPlaceOrder;
                    int i16 = lookaheadPassDelegate.placeOrder;
                    if (i15 != i16 && i16 == Integer.MAX_VALUE) {
                        lookaheadPassDelegate.m14465S1();
                    }
                    i14++;
                } while (i14 < size);
            }
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: I0 */
        public int mo14132I0(int width) {
            m14468V1();
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return lookaheadDelegate.mo14132I0(width);
        }

        /* renamed from: I1 */
        public final void m14453I1() {
            int i14 = 0;
            C3380f.this.nextChildLookaheadPlaceOrder = 0;
            C59138b<LayoutNode> c59138bM14320y0 = C3380f.this.layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                do {
                    a lookaheadPassDelegate = layoutNodeArrM185078p[i14].getLayoutDelegate().getLookaheadPassDelegate();
                    Intrinsics.m123812g(lookaheadPassDelegate);
                    lookaheadPassDelegate.previousPlaceOrder = lookaheadPassDelegate.placeOrder;
                    lookaheadPassDelegate.placeOrder = Integer.MAX_VALUE;
                    if (lookaheadPassDelegate.measuredByParent == LayoutNode.EnumC3371e.InLayoutBlock) {
                        lookaheadPassDelegate.measuredByParent = LayoutNode.EnumC3371e.NotUsed;
                    }
                    i14++;
                } while (i14 < size);
            }
        }

        @NotNull
        /* renamed from: J1 */
        public final List<a> m14454J1() {
            C3380f.this.layoutNode.m14215F();
            if (!this.childDelegatesDirty) {
                return this._childDelegates.m185072j();
            }
            LayoutNode layoutNode = C3380f.this.layoutNode;
            C59138b<a> c59138b = this._childDelegates;
            C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                    if (c59138b.getSize() <= i14) {
                        a lookaheadPassDelegate = layoutNode2.getLayoutDelegate().getLookaheadPassDelegate();
                        Intrinsics.m123812g(lookaheadPassDelegate);
                        c59138b.m185067c(lookaheadPassDelegate);
                    } else {
                        a lookaheadPassDelegate2 = layoutNode2.getLayoutDelegate().getLookaheadPassDelegate();
                        Intrinsics.m123812g(lookaheadPassDelegate2);
                        c59138b.m185063B(i14, lookaheadPassDelegate2);
                    }
                    i14++;
                } while (i14 < size);
            }
            c59138b.m185088z(layoutNode.m14215F().size(), c59138b.getSize());
            this.childDelegatesDirty = false;
            return this._childDelegates.m185072j();
        }

        /* renamed from: K1, reason: from getter */
        public final C42753b getLookaheadConstraints() {
            return this.lookaheadConstraints;
        }

        @Override // p501p1.InterfaceC59251b
        @NotNull
        /* renamed from: L */
        public Map<AbstractC3290a, Integer> mo14456L() {
            if (!this.duringAlignmentLinesQuery) {
                if (C3380f.this.getLayoutState() == LayoutNode.EnumC3370d.LookaheadMeasuring) {
                    getAlignmentLines().m185234s(true);
                    if (getAlignmentLines().getDirty()) {
                        C3380f.this.m14423P();
                    }
                } else {
                    getAlignmentLines().m185233r(true);
                }
            }
            AbstractC3383i lookaheadDelegate = mo14457L0().getLookaheadDelegate();
            if (lookaheadDelegate != null) {
                lookaheadDelegate.m14549Z1(true);
            }
            mo14450D0();
            AbstractC3383i lookaheadDelegate2 = mo14457L0().getLookaheadDelegate();
            if (lookaheadDelegate2 != null) {
                lookaheadDelegate2.m14549Z1(false);
            }
            return getAlignmentLines().m185223h();
        }

        @Override // p501p1.InterfaceC59251b
        @NotNull
        /* renamed from: L0 */
        public AbstractC3386l mo14457L0() {
            return C3380f.this.layoutNode.m14243Q();
        }

        /* renamed from: L1, reason: from getter */
        public final boolean getLayingOutChildren() {
            return this.layingOutChildren;
        }

        @NotNull
        /* renamed from: M1 */
        public final b m14459M1() {
            return C3380f.this.getMeasurePassDelegate();
        }

        @NotNull
        /* renamed from: N1, reason: from getter */
        public final LayoutNode.EnumC3371e getMeasuredByParent() {
            return this.measuredByParent;
        }

        /* renamed from: O1, reason: from getter */
        public final boolean getPlacedOnce() {
            return this.placedOnce;
        }

        /* renamed from: P1 */
        public final void m14462P1(boolean forceRequest) {
            LayoutNode layoutNode;
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            LayoutNode.EnumC3371e intrinsicsUsageByParent = C3380f.this.layoutNode.getIntrinsicsUsageByParent();
            if (layoutNodeM14301q0 == null || intrinsicsUsageByParent == LayoutNode.EnumC3371e.NotUsed) {
                return;
            }
            do {
                layoutNode = layoutNodeM14301q0;
                if (layoutNode.getIntrinsicsUsageByParent() != intrinsicsUsageByParent) {
                    break;
                } else {
                    layoutNodeM14301q0 = layoutNode.m14301q0();
                }
            } while (layoutNodeM14301q0 != null);
            int i14 = C89225a.f19079b[intrinsicsUsageByParent.ordinal()];
            if (i14 == 1) {
                if (layoutNode.getLookaheadRoot() != null) {
                    LayoutNode.m14197u1(layoutNode, forceRequest, false, false, 6, null);
                    return;
                } else {
                    LayoutNode.m14201y1(layoutNode, forceRequest, false, false, 6, null);
                    return;
                }
            }
            if (i14 != 2) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (layoutNode.getLookaheadRoot() != null) {
                layoutNode.m14305r1(forceRequest);
            } else {
                layoutNode.m14315v1(forceRequest);
            }
        }

        /* renamed from: Q1 */
        public final void m14463Q1() {
            this.parentDataDirty = true;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: R0 */
        public int mo14133R0(int height) {
            m14468V1();
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return lookaheadDelegate.mo14133R0(height);
        }

        /* renamed from: R1 */
        public final void m14464R1() {
            boolean isPlaced = getIsPlaced();
            m14478e2(true);
            if (!isPlaced && C3380f.this.getLookaheadMeasurePending()) {
                LayoutNode.m14197u1(C3380f.this.layoutNode, true, false, false, 6, null);
            }
            C59138b<LayoutNode> c59138bM14320y0 = C3380f.this.layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    LayoutNode layoutNode = layoutNodeArrM185078p[i14];
                    a aVarM14263a0 = layoutNode.m14263a0();
                    if (aVarM14263a0 == null) {
                        throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                    }
                    if (aVarM14263a0.placeOrder != Integer.MAX_VALUE) {
                        aVarM14263a0.m14464R1();
                        layoutNode.m14323z1(layoutNode);
                    }
                    i14++;
                } while (i14 < size);
            }
        }

        /* renamed from: S1 */
        public final void m14465S1() {
            if (getIsPlaced()) {
                int i14 = 0;
                m14478e2(false);
                C59138b<LayoutNode> c59138bM14320y0 = C3380f.this.layoutNode.m14320y0();
                int size = c59138bM14320y0.getSize();
                if (size > 0) {
                    LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                    do {
                        a lookaheadPassDelegate = layoutNodeArrM185078p[i14].getLayoutDelegate().getLookaheadPassDelegate();
                        Intrinsics.m123812g(lookaheadPassDelegate);
                        lookaheadPassDelegate.m14465S1();
                        i14++;
                    } while (i14 < size);
                }
            }
        }

        /* renamed from: T1 */
        public final void m14466T1() {
            C59138b<LayoutNode> c59138bM14320y0;
            int size;
            if (C3380f.this.getChildrenAccessingLookaheadCoordinatesDuringPlacement() <= 0 || (size = (c59138bM14320y0 = C3380f.this.layoutNode.m14320y0()).getSize()) <= 0) {
                return;
            }
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArrM185078p[i14];
                C3380f layoutDelegate = layoutNode.getLayoutDelegate();
                if ((layoutDelegate.getLookaheadCoordinatesAccessedDuringPlacement() || layoutDelegate.getLookaheadCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate.getLookaheadLayoutPending()) {
                    LayoutNode.m14196s1(layoutNode, false, 1, null);
                }
                a lookaheadPassDelegate = layoutDelegate.getLookaheadPassDelegate();
                if (lookaheadPassDelegate != null) {
                    lookaheadPassDelegate.m14466T1();
                }
                i14++;
            } while (i14 < size);
        }

        /* renamed from: U1 */
        public final void m14467U1() {
            LayoutNode layoutNode = C3380f.this.layoutNode;
            C3380f c3380f = C3380f.this;
            C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                    if (layoutNode2.m14260Z() && layoutNode2.m14284i0() == LayoutNode.EnumC3371e.InMeasureBlock) {
                        a lookaheadPassDelegate = layoutNode2.getLayoutDelegate().getLookaheadPassDelegate();
                        Intrinsics.m123812g(lookaheadPassDelegate);
                        C42753b c42753bM14446z = layoutNode2.getLayoutDelegate().m14446z();
                        Intrinsics.m123812g(c42753bM14446z);
                        if (lookaheadPassDelegate.m14471Z1(c42753bM14446z.getValue())) {
                            LayoutNode.m14197u1(c3380f.layoutNode, false, false, false, 7, null);
                        }
                    }
                    i14++;
                } while (i14 < size);
            }
        }

        /* renamed from: V1 */
        public final void m14468V1() {
            LayoutNode.m14197u1(C3380f.this.layoutNode, false, false, false, 7, null);
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            if (layoutNodeM14301q0 == null || C3380f.this.layoutNode.getIntrinsicsUsageByParent() != LayoutNode.EnumC3371e.NotUsed) {
                return;
            }
            LayoutNode layoutNode = C3380f.this.layoutNode;
            int i14 = C89225a.f19078a[layoutNodeM14301q0.m14256X().ordinal()];
            layoutNode.m14217F1(i14 != 2 ? i14 != 3 ? layoutNodeM14301q0.getIntrinsicsUsageByParent() : LayoutNode.EnumC3371e.InLayoutBlock : LayoutNode.EnumC3371e.InMeasureBlock);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: W0 */
        public int mo14134W0(int height) {
            m14468V1();
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return lookaheadDelegate.mo14134W0(height);
        }

        /* renamed from: W1 */
        public final void m14469W1() {
            this.placeOrder = Integer.MAX_VALUE;
            this.previousPlaceOrder = Integer.MAX_VALUE;
            m14478e2(false);
        }

        /* renamed from: X1 */
        public final void m14470X1() {
            this.onNodePlacedCalled = true;
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            if (!getIsPlaced()) {
                m14464R1();
                if (this.relayoutWithoutParentInProgress && layoutNodeM14301q0 != null) {
                    LayoutNode.m14196s1(layoutNodeM14301q0, false, 1, null);
                }
            }
            if (layoutNodeM14301q0 == null) {
                this.placeOrder = 0;
            } else if (!this.relayoutWithoutParentInProgress && (layoutNodeM14301q0.m14256X() == LayoutNode.EnumC3370d.LayingOut || layoutNodeM14301q0.m14256X() == LayoutNode.EnumC3370d.LookaheadLayingOut)) {
                if (!(this.placeOrder == Integer.MAX_VALUE)) {
                    C56809a.m177183b("Place was called on a node which was placed already");
                }
                this.placeOrder = layoutNodeM14301q0.getLayoutDelegate().nextChildLookaheadPlaceOrder;
                layoutNodeM14301q0.getLayoutDelegate().nextChildLookaheadPlaceOrder++;
            }
            mo14450D0();
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
        @Override // androidx.compose.p019ui.layout.InterfaceC3318j0
        @org.jetbrains.annotations.NotNull
        /* renamed from: Y0 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public androidx.compose.p019ui.layout.AbstractC3298c1 mo14089Y0(long r4) {
            /*
                r3 = this;
                androidx.compose.ui.node.f r0 = androidx.compose.p019ui.node.C3380f.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.p019ui.node.C3380f.m14392a(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.m14301q0()
                r1 = 0
                if (r0 == 0) goto L12
                androidx.compose.ui.node.LayoutNode$d r0 = r0.m14256X()
                goto L13
            L12:
                r0 = r1
            L13:
                androidx.compose.ui.node.LayoutNode$d r2 = androidx.compose.p019ui.node.LayoutNode.EnumC3370d.LookaheadMeasuring
                if (r0 == r2) goto L2b
                androidx.compose.ui.node.f r0 = androidx.compose.p019ui.node.C3380f.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.p019ui.node.C3380f.m14392a(r0)
                androidx.compose.ui.node.LayoutNode r0 = r0.m14301q0()
                if (r0 == 0) goto L27
                androidx.compose.ui.node.LayoutNode$d r1 = r0.m14256X()
            L27:
                androidx.compose.ui.node.LayoutNode$d r0 = androidx.compose.p019ui.node.LayoutNode.EnumC3370d.LookaheadLayingOut
                if (r1 != r0) goto L31
            L2b:
                androidx.compose.ui.node.f r0 = androidx.compose.p019ui.node.C3380f.this
                r1 = 0
                androidx.compose.p019ui.node.C3380f.m14400i(r0, r1)
            L31:
                androidx.compose.ui.node.f r0 = androidx.compose.p019ui.node.C3380f.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.p019ui.node.C3380f.m14392a(r0)
                r3.m14479f2(r0)
                androidx.compose.ui.node.f r0 = androidx.compose.p019ui.node.C3380f.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.p019ui.node.C3380f.m14392a(r0)
                androidx.compose.ui.node.LayoutNode$e r0 = r0.getIntrinsicsUsageByParent()
                androidx.compose.ui.node.LayoutNode$e r1 = androidx.compose.p019ui.node.LayoutNode.EnumC3371e.NotUsed
                if (r0 != r1) goto L51
                androidx.compose.ui.node.f r0 = androidx.compose.p019ui.node.C3380f.this
                androidx.compose.ui.node.LayoutNode r0 = androidx.compose.p019ui.node.C3380f.m14392a(r0)
                r0.m14308t()
            L51:
                r3.m14471Z1(r4)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.node.C3380f.a.mo14089Y0(long):androidx.compose.ui.layout.c1");
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3330n0
        /* renamed from: Z0 */
        public int mo14137Z0(@NotNull AbstractC3290a alignmentLine) {
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            if ((layoutNodeM14301q0 != null ? layoutNodeM14301q0.m14256X() : null) == LayoutNode.EnumC3370d.LookaheadMeasuring) {
                getAlignmentLines().m185236u(true);
            } else {
                LayoutNode layoutNodeM14301q02 = C3380f.this.layoutNode.m14301q0();
                if ((layoutNodeM14301q02 != null ? layoutNodeM14301q02.m14256X() : null) == LayoutNode.EnumC3370d.LookaheadLayingOut) {
                    getAlignmentLines().m185235t(true);
                }
            }
            this.duringAlignmentLinesQuery = true;
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            int iMo14137Z0 = lookaheadDelegate.mo14137Z0(alignmentLine);
            this.duringAlignmentLinesQuery = false;
            return iMo14137Z0;
        }

        /* renamed from: Z1 */
        public final boolean m14471Z1(long constraints) {
            if (C3380f.this.layoutNode.getIsDeactivated()) {
                C56809a.m177182a("measure is called on a deactivated node");
            }
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            C3380f.this.layoutNode.m14208C1(C3380f.this.layoutNode.getCanMultiMeasure() || (layoutNodeM14301q0 != null && layoutNodeM14301q0.getCanMultiMeasure()));
            if (!C3380f.this.layoutNode.m14260Z()) {
                C42753b c42753b = this.lookaheadConstraints;
                if (c42753b == null ? false : C42753b.m134721f(c42753b.getValue(), constraints)) {
                    InterfaceC3387m owner = C3380f.this.layoutNode.getOwner();
                    if (owner != null) {
                        owner.mo14710s(C3380f.this.layoutNode, true);
                    }
                    C3380f.this.layoutNode.m14206B1();
                    return false;
                }
            }
            this.lookaheadConstraints = C42753b.m134716a(constraints);
            m13989E1(constraints);
            getAlignmentLines().m185234s(false);
            mo14474c1(d.f19088d);
            long measuredSize = this.measuredOnce ? getMeasuredSize() : C42770s.m134851a(Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.measuredOnce = true;
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            if (!(lookaheadDelegate != null)) {
                C56809a.m177183b("Lookahead result from lookaheadRemeasure cannot be null");
            }
            C3380f.this.m14427T(constraints);
            m13988D1(C42770s.m134851a(lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()));
            return (C42769r.m134846g(measuredSize) == lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() && C42769r.m134845f(measuredSize) == lookaheadDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) ? false : true;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3330n0, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: a, reason: from getter */
        public Object getParentData() {
            return this.parentData;
        }

        /* renamed from: a2 */
        public final void m14472a2() {
            a aVar;
            LayoutNode layoutNodeM14301q0;
            try {
                this.relayoutWithoutParentInProgress = true;
                if (!this.placedOnce) {
                    C56809a.m177183b("replace() called on item that was not placed");
                }
                this.onNodePlacedCalled = false;
                boolean isPlaced = getIsPlaced();
                aVar = this;
                try {
                    aVar.m14449Y1(this.lastPosition, 0.0f, this.lastLayerBlock, this.lastExplicitLayer);
                    if (isPlaced && !aVar.onNodePlacedCalled && (layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0()) != null) {
                        LayoutNode.m14196s1(layoutNodeM14301q0, false, 1, null);
                    }
                    aVar.relayoutWithoutParentInProgress = false;
                } catch (Throwable th4) {
                    th = th4;
                    aVar.relayoutWithoutParentInProgress = false;
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                aVar = this;
            }
        }

        /* renamed from: b2 */
        public final void m14473b2(boolean z14) {
            this.childDelegatesDirty = z14;
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: c1 */
        public void mo14474c1(@NotNull Function1<? super InterfaceC59251b, Unit> block) {
            C59138b<LayoutNode> c59138bM14320y0 = C3380f.this.layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    InterfaceC59251b interfaceC59251bM14410C = layoutNodeArrM185078p[i14].getLayoutDelegate().m14410C();
                    Intrinsics.m123812g(interfaceC59251bM14410C);
                    block.invoke(interfaceC59251bM14410C);
                    i14++;
                } while (i14 < size);
            }
        }

        /* renamed from: c2 */
        public final void m14475c2(@NotNull LayoutNode.EnumC3371e enumC3371e) {
            this.measuredByParent = enumC3371e;
        }

        @Override // p501p1.InterfaceC59273i0
        /* renamed from: d1 */
        public void mo14476d1(boolean z14) {
            AbstractC3383i lookaheadDelegate;
            AbstractC3383i lookaheadDelegate2 = C3380f.this.m14418K().getLookaheadDelegate();
            if (!Intrinsics.m123810e(Boolean.valueOf(z14), lookaheadDelegate2 != null ? Boolean.valueOf(lookaheadDelegate2.getIsPlacedUnderMotionFrameOfReference()) : null) && (lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate()) != null) {
                lookaheadDelegate.mo14476d1(z14);
            }
            this.isPlacedUnderMotionFrameOfReference = z14;
        }

        /* renamed from: d2 */
        public final void m14477d2(int i14) {
            this.placeOrder = i14;
        }

        /* renamed from: e2 */
        public void m14478e2(boolean z14) {
            this.isPlaced = z14;
        }

        /* renamed from: f2 */
        public final void m14479f2(LayoutNode node) {
            LayoutNode.EnumC3371e enumC3371e;
            LayoutNode layoutNodeM14301q0 = node.m14301q0();
            if (layoutNodeM14301q0 == null) {
                this.measuredByParent = LayoutNode.EnumC3371e.NotUsed;
                return;
            }
            if (!(this.measuredByParent == LayoutNode.EnumC3371e.NotUsed || node.getCanMultiMeasure())) {
                C56809a.m177183b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i14 = C89225a.f19078a[layoutNodeM14301q0.m14256X().ordinal()];
            if (i14 == 1 || i14 == 2) {
                enumC3371e = LayoutNode.EnumC3371e.InMeasureBlock;
            } else {
                if (i14 != 3 && i14 != 4) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + layoutNodeM14301q0.m14256X());
                }
                enumC3371e = LayoutNode.EnumC3371e.InLayoutBlock;
            }
            this.measuredByParent = enumC3371e;
        }

        /* renamed from: g2 */
        public final boolean m14480g2() {
            if (getParentData() == null) {
                AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
                Intrinsics.m123812g(lookaheadDelegate);
                if (lookaheadDelegate.getParentData() == null) {
                    return false;
                }
            }
            if (!this.parentDataDirty) {
                return false;
            }
            this.parentDataDirty = false;
            AbstractC3383i lookaheadDelegate2 = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate2);
            this.parentData = lookaheadDelegate2.getParentData();
            return true;
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: m0 */
        public void mo14481m0() {
            LayoutNode.m14197u1(C3380f.this.layoutNode, false, false, false, 7, null);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: o0 */
        public int mo14136o0(int width) {
            m14468V1();
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return lookaheadDelegate.mo14136o0(width);
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1
        /* renamed from: o1 */
        public int mo13993o1() {
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return lookaheadDelegate.mo13993o1();
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1, androidx.compose.p019ui.layout.InterfaceC3330n0
        /* renamed from: p0 */
        public int mo13994p0() {
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            return lookaheadDelegate.mo13994p0();
        }

        @Override // p501p1.InterfaceC59251b
        public void requestLayout() {
            LayoutNode.m14196s1(C3380f.this.layoutNode, false, 1, null);
        }

        @Override // p501p1.InterfaceC59251b
        @NotNull
        /* renamed from: v, reason: from getter */
        public AbstractC59248a getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1
        /* renamed from: x1 */
        public void mo13998x1(long position, float zIndex, @NotNull C28691c layer) {
            m14449Y1(position, zIndex, null, layer);
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: y0 */
        public InterfaceC59251b mo14483y0() {
            C3380f layoutDelegate;
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            if (layoutNodeM14301q0 == null || (layoutDelegate = layoutNodeM14301q0.getLayoutDelegate()) == null) {
                return null;
            }
            return layoutDelegate.m14410C();
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1
        /* renamed from: z1 */
        public void mo13999z1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock) {
            m14449Y1(position, zIndex, layerBlock, null);
        }
    }

    /* compiled from: LayoutNodeLayoutDelegate.kt */
    @Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010$\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u0000\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000b\b\u0086\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\tJ\u000f\u0010\f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\f\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJG\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00172\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001f\u0010\tJ\u000f\u0010 \u001a\u00020\u0007H\u0000¢\u0006\u0004\b \u0010\tJ\u000f\u0010!\u001a\u00020\u0007H\u0016¢\u0006\u0004\b!\u0010\tJ\u000f\u0010\"\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\"\u0010\tJ\u001a\u0010%\u001a\u00020\u00022\u0006\u0010$\u001a\u00020#H\u0016ø\u0001\u0000¢\u0006\u0004\b%\u0010&J\u0018\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#ø\u0001\u0000¢\u0006\u0004\b(\u0010)J\u0018\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020*H\u0096\u0002¢\u0006\u0004\b-\u0010.J=\u0010/\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0019\u0010\u0018\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u0017H\u0014ø\u0001\u0000¢\u0006\u0004\b/\u00100J*\u00101\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u001a\u001a\u00020\u0019H\u0014ø\u0001\u0000¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0007¢\u0006\u0004\b3\u0010\tJ\u0017\u00105\u001a\u00020,2\u0006\u00104\u001a\u00020,H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00107\u001a\u00020,2\u0006\u00104\u001a\u00020,H\u0016¢\u0006\u0004\b7\u00106J\u0017\u00109\u001a\u00020,2\u0006\u00108\u001a\u00020,H\u0016¢\u0006\u0004\b9\u00106J\u0017\u0010:\u001a\u00020,2\u0006\u00108\u001a\u00020,H\u0016¢\u0006\u0004\b:\u00106J\r\u0010;\u001a\u00020\u0007¢\u0006\u0004\b;\u0010\tJ\r\u0010<\u001a\u00020'¢\u0006\u0004\b<\u0010=J\u001b\u0010?\u001a\u000e\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020,0>H\u0016¢\u0006\u0004\b?\u0010@J#\u0010B\u001a\u00020\u00072\u0012\u0010A\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u0015H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u00020\u0007H\u0016¢\u0006\u0004\bD\u0010\tJ\u000f\u0010E\u001a\u00020\u0007H\u0016¢\u0006\u0004\bE\u0010\tJ\r\u0010F\u001a\u00020\u0007¢\u0006\u0004\bF\u0010\tJ\u0015\u0010H\u001a\u00020\u00072\u0006\u0010G\u001a\u00020'¢\u0006\u0004\bH\u0010IJ\r\u0010J\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010\tR\u0016\u0010M\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR$\u0010S\u001a\u00020,2\u0006\u0010N\u001a\u00020,8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR$\u0010V\u001a\u00020,2\u0006\u0010N\u001a\u00020,8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010RR\u0016\u0010X\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010LR\u0016\u0010Z\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010LR\"\u0010b\u001a\u00020[8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010f\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bc\u0010L\u001a\u0004\bd\u0010=\"\u0004\be\u0010IR\u001c\u0010i\u001a\u00020\u00118\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bg\u0010hR)\u0010l\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010kR\u0018\u0010o\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010r\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010t\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010LR(\u0010z\u001a\u0004\u0018\u00010u2\b\u0010N\u001a\u0004\u0018\u00010u8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR*\u0010~\u001a\u00020'2\u0006\u0010N\u001a\u00020'8\u0016@PX\u0096\u000e¢\u0006\u0012\n\u0004\b{\u0010L\u001a\u0004\b|\u0010=\"\u0004\b}\u0010IR-\u0010\u0082\u0001\u001a\u00020'2\u0006\u0010N\u001a\u00020'8\u0006@@X\u0086\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010L\u001a\u0005\b\u0080\u0001\u0010=\"\u0005\b\u0081\u0001\u0010IR\u001f\u0010\u0087\u0001\u001a\u00030\u0083\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0005\b{\u0010\u0086\u0001R#\u0010\u008c\u0001\u001a\u000e\u0012\t\u0012\u00070\u0000R\u00030\u0089\u00010\u0088\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R&\u0010\u0090\u0001\u001a\u00020'8\u0000@\u0000X\u0080\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010L\u001a\u0005\b\u008e\u0001\u0010=\"\u0005\b\u008f\u0001\u0010IR'\u0010\u0093\u0001\u001a\u00020'2\u0006\u0010N\u001a\u00020'8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\b\u0091\u0001\u0010L\u001a\u0005\b\u0092\u0001\u0010=R\u001e\u0010\u0097\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0094\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R'\u0010\u0014\u001a\u00020\u00132\u0006\u0010N\u001a\u00020\u00138\u0000@BX\u0080\u000e¢\u0006\u000f\n\u0005\b\u0098\u0001\u0010q\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u0018\u0010\u009c\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009b\u0001\u0010LR+\u0010\u009e\u0001\u001a\u0015\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0015¢\u0006\u0002\b\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u009d\u0001\u0010kR\u0019\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010nR\u001d\u0010 \u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b|\u0010hR\u0018\u0010¢\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b¡\u0001\u0010qR\u001d\u0010£\u0001\u001a\t\u0012\u0004\u0012\u00020\u00070\u0094\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010\u0096\u0001R\u0017\u0010¤\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010LR/\u0010§\u0001\u001a\u00020'2\u0007\u0010¥\u0001\u001a\u00020'8\u0016@VX\u0096\u000e¢\u0006\u0015\n\u0005\b¦\u0001\u0010L\u001a\u0005\b§\u0001\u0010=\"\u0005\b¨\u0001\u0010IR\u001c\u0010«\u0001\u001a\u0004\u0018\u00010#8Fø\u0001\u0000ø\u0001\u0001¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001R\u0018\u0010¯\u0001\u001a\u00030¬\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u00ad\u0001\u0010®\u0001R#\u0010³\u0001\u001a\u000e\u0012\t\u0012\u00070\u0000R\u00030\u0089\u00010°\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b±\u0001\u0010²\u0001R\u0016\u0010µ\u0001\u001a\u00020,8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b´\u0001\u0010RR\u0016\u0010·\u0001\u001a\u00020,8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¶\u0001\u0010RR\u0019\u0010º\u0001\u001a\u0004\u0018\u00010\u00038VX\u0096\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010¹\u0001\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006»\u0001"}, m122960d2 = {"Landroidx/compose/ui/node/f$b;", "Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/layout/c1;", "Lp1/b;", "Lp1/i0;", "<init>", "(Landroidx/compose/ui/node/f;)V", "", "L1", "()V", "Y1", "X1", "M1", "Landroidx/compose/ui/node/LayoutNode;", "node", "l2", "(Landroidx/compose/ui/node/LayoutNode;)V", "Ll2/n;", "position", "", "zIndex", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/z0;", "Lkotlin/ExtensionFunctionType;", "layerBlock", "Lg1/c;", "layer", "f2", "(JFLkotlin/jvm/functions/Function1;Lg1/c;)V", "e2", "b2", "a2", "W1", "D0", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_DROP_OFF_DATE_FORMAT_2, "Ll2/b;", "constraints", "Y0", "(J)Landroidx/compose/ui/layout/c1;", "", "g2", "(J)Z", "Landroidx/compose/ui/layout/a;", "alignmentLine", "", "Z0", "(Landroidx/compose/ui/layout/a;)I", "z1", "(JFLkotlin/jvm/functions/Function1;)V", "x1", "(JFLg1/c;)V", "h2", OTUXParamsKeys.OT_UX_HEIGHT, "R0", "(I)I", "W0", OTUXParamsKeys.OT_UX_WIDTH, "I0", "o0", "U1", "m2", "()Z", "", "L", "()Ljava/util/Map;", "block", "c1", "(Lkotlin/jvm/functions/Function1;)V", "requestLayout", "m0", "Z1", "forceRequest", "T1", "(Z)V", "c2", "i", "Z", "relayoutWithoutParentInProgress", "<set-?>", "j", "I", "getPreviousPlaceOrder$ui_release", "()I", "previousPlaceOrder", "k", "R1", "placeOrder", "l", "measuredOnce", "m", "placedOnce", "Landroidx/compose/ui/node/LayoutNode$e;", "n", "Landroidx/compose/ui/node/LayoutNode$e;", "Q1", "()Landroidx/compose/ui/node/LayoutNode$e;", "j2", "(Landroidx/compose/ui/node/LayoutNode$e;)V", "measuredByParent", "o", "getDuringAlignmentLinesQuery$ui_release", "setDuringAlignmentLinesQuery$ui_release", "duringAlignmentLinesQuery", "p", "J", "lastPosition", "q", "Lkotlin/jvm/functions/Function1;", "lastLayerBlock", "r", "Lg1/c;", "lastExplicitLayer", "s", "F", "lastZIndex", "t", "parentDataDirty", "", "u", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "parentData", Defaults.ABLY_VERSION_PARAM, "G", "k2", "isPlaced", "w", "V1", "setPlacedByParent$ui_release", "isPlacedByParent", "Lp1/a;", "x", "Lp1/a;", "()Lp1/a;", "alignmentLines", "Lp0/b;", "Landroidx/compose/ui/node/f;", "y", "Lp0/b;", "_childDelegates", "z", "getChildDelegatesDirty$ui_release", "i2", "childDelegatesDirty", "A", "P1", "layingOutChildren", "Lkotlin/Function0;", "B", "Lkotlin/jvm/functions/Function0;", "layoutChildrenBlock", "C", "S1", "()F", "D", "onNodePlacedCalled", "E", "placeOuterCoordinatorLayerBlock", "placeOuterCoordinatorLayer", "placeOuterCoordinatorPosition", "H", "placeOuterCoordinatorZIndex", "placeOuterCoordinatorBlock", "needsCoordinatesUpdate", "new", "K", "isPlacedUnderMotionFrameOfReference", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "O1", "()Ll2/b;", "lastConstraints", "Landroidx/compose/ui/node/l;", "L0", "()Landroidx/compose/ui/node/l;", "innerCoordinator", "", "N1", "()Ljava/util/List;", "childDelegates", "o1", "measuredWidth", "p0", "measuredHeight", "y0", "()Lp1/b;", "parentAlignmentLinesOwner", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.ui.node.f$b */
    public final class b extends AbstractC3298c1 implements InterfaceC3318j0, InterfaceC59251b, InterfaceC59273i0 {

        /* renamed from: A, reason: from kotlin metadata */
        public boolean layingOutChildren;

        /* renamed from: B, reason: from kotlin metadata */
        @NotNull
        public final Function0<Unit> layoutChildrenBlock;

        /* renamed from: C, reason: from kotlin metadata */
        public float zIndex;

        /* renamed from: D, reason: from kotlin metadata */
        public boolean onNodePlacedCalled;

        /* renamed from: E, reason: from kotlin metadata */
        public Function1<? super InterfaceC3247z0, Unit> placeOuterCoordinatorLayerBlock;

        /* renamed from: F, reason: from kotlin metadata */
        public C28691c placeOuterCoordinatorLayer;

        /* renamed from: G, reason: from kotlin metadata */
        public long placeOuterCoordinatorPosition;

        /* renamed from: H, reason: from kotlin metadata */
        public float placeOuterCoordinatorZIndex;

        /* renamed from: I, reason: from kotlin metadata */
        @NotNull
        public final Function0<Unit> placeOuterCoordinatorBlock;

        /* renamed from: J, reason: from kotlin metadata */
        public boolean needsCoordinatesUpdate;

        /* renamed from: K, reason: from kotlin metadata */
        public boolean isPlacedUnderMotionFrameOfReference;

        /* renamed from: i, reason: from kotlin metadata */
        public boolean relayoutWithoutParentInProgress;

        /* renamed from: l, reason: from kotlin metadata */
        public boolean measuredOnce;

        /* renamed from: m, reason: from kotlin metadata */
        public boolean placedOnce;

        /* renamed from: o, reason: from kotlin metadata */
        public boolean duringAlignmentLinesQuery;

        /* renamed from: p, reason: from kotlin metadata */
        public long lastPosition;

        /* renamed from: q, reason: from kotlin metadata */
        public Function1<? super InterfaceC3247z0, Unit> lastLayerBlock;

        /* renamed from: r, reason: from kotlin metadata */
        public C28691c lastExplicitLayer;

        /* renamed from: s, reason: from kotlin metadata */
        public float lastZIndex;

        /* renamed from: t, reason: from kotlin metadata */
        public boolean parentDataDirty;

        /* renamed from: u, reason: from kotlin metadata */
        public Object parentData;

        /* renamed from: v, reason: from kotlin metadata */
        public boolean isPlaced;

        /* renamed from: w, reason: from kotlin metadata */
        public boolean isPlacedByParent;

        /* renamed from: x, reason: from kotlin metadata */
        @NotNull
        public final AbstractC59248a alignmentLines;

        /* renamed from: y, reason: from kotlin metadata */
        @NotNull
        public final C59138b<b> _childDelegates;

        /* renamed from: z, reason: from kotlin metadata */
        public boolean childDelegatesDirty;

        /* renamed from: j, reason: from kotlin metadata */
        public int previousPlaceOrder = Integer.MAX_VALUE;

        /* renamed from: k, reason: from kotlin metadata */
        public int placeOrder = Integer.MAX_VALUE;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public LayoutNode.EnumC3371e measuredByParent = LayoutNode.EnumC3371e.NotUsed;

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.node.f$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f19119a;

            /* renamed from: b */
            public static final /* synthetic */ int[] f19120b;

            static {
                int[] iArr = new int[LayoutNode.EnumC3370d.values().length];
                try {
                    iArr[LayoutNode.EnumC3370d.Measuring.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[LayoutNode.EnumC3370d.LayingOut.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f19119a = iArr;
                int[] iArr2 = new int[LayoutNode.EnumC3371e.values().length];
                try {
                    iArr2[LayoutNode.EnumC3371e.InMeasureBlock.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[LayoutNode.EnumC3371e.InLayoutBlock.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                f19120b = iArr2;
            }
        }

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.node.f$b$b, reason: collision with other inner class name */
        public static final class C89228b extends Lambda implements Function0<Unit> {

            /* compiled from: LayoutNodeLayoutDelegate.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.ui.node.f$b$b$a */
            public static final class a extends Lambda implements Function1<InterfaceC59251b, Unit> {

                /* renamed from: d */
                public static final a f19122d = new a();

                public a() {
                    super(1);
                }

                /* renamed from: a */
                public final void m14521a(@NotNull InterfaceC59251b interfaceC59251b) {
                    interfaceC59251b.getAlignmentLines().m185235t(false);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC59251b interfaceC59251b) {
                    m14521a(interfaceC59251b);
                    return Unit.f159932a;
                }
            }

            /* compiled from: LayoutNodeLayoutDelegate.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.ui.node.f$b$b$b, reason: collision with other inner class name */
            public static final class C89229b extends Lambda implements Function1<InterfaceC59251b, Unit> {

                /* renamed from: d */
                public static final C89229b f19123d = new C89229b();

                public C89229b() {
                    super(1);
                }

                /* renamed from: a */
                public final void m14522a(@NotNull InterfaceC59251b interfaceC59251b) {
                    interfaceC59251b.getAlignmentLines().m185232q(interfaceC59251b.getAlignmentLines().getUsedDuringParentLayout());
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC59251b interfaceC59251b) {
                    m14522a(interfaceC59251b);
                    return Unit.f159932a;
                }
            }

            public C89228b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                b.this.m14494M1();
                b.this.mo14474c1(a.f19122d);
                b.this.mo14457L0().mo14537N1().mo7686x();
                b.this.m14493L1();
                b.this.mo14474c1(C89229b.f19123d);
            }
        }

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.compose.ui.node.f$b$c */
        public static final class c extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3380f f19124d;

            /* renamed from: e */
            public final /* synthetic */ b f19125e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C3380f c3380f, b bVar) {
                super(0);
                this.f19124d = c3380f;
                this.f19125e = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AbstractC3298c1.a placementScope;
                AbstractC3386l wrappedBy = this.f19124d.m14418K().getWrappedBy();
                if (wrappedBy == null || (placementScope = wrappedBy.getPlacementScope()) == null) {
                    placementScope = C59261e0.m185254b(this.f19124d.layoutNode).getPlacementScope();
                }
                AbstractC3298c1.a aVar = placementScope;
                b bVar = this.f19125e;
                C3380f c3380f = this.f19124d;
                Function1<? super InterfaceC3247z0, Unit> function1 = bVar.placeOuterCoordinatorLayerBlock;
                C28691c c28691c = bVar.placeOuterCoordinatorLayer;
                if (c28691c != null) {
                    aVar.m14027y(c3380f.m14418K(), bVar.placeOuterCoordinatorPosition, c28691c, bVar.placeOuterCoordinatorZIndex);
                } else if (function1 == null) {
                    aVar.m14019j(c3380f.m14418K(), bVar.placeOuterCoordinatorPosition, bVar.placeOuterCoordinatorZIndex);
                } else {
                    aVar.m14026x(c3380f.m14418K(), bVar.placeOuterCoordinatorPosition, bVar.placeOuterCoordinatorZIndex, function1);
                }
            }
        }

        /* compiled from: LayoutNodeLayoutDelegate.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lp1/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lp1/b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.ui.node.f$b$d */
        public static final class d extends Lambda implements Function1<InterfaceC59251b, Unit> {

            /* renamed from: d */
            public static final d f19126d = new d();

            public d() {
                super(1);
            }

            /* renamed from: a */
            public final void m14523a(@NotNull InterfaceC59251b interfaceC59251b) {
                interfaceC59251b.getAlignmentLines().m185236u(false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC59251b interfaceC59251b) {
                m14523a(interfaceC59251b);
                return Unit.f159932a;
            }
        }

        public b() {
            C42765n.Companion companion = C42765n.INSTANCE;
            this.lastPosition = companion.m134818a();
            this.parentDataDirty = true;
            this.alignmentLines = new C59252b0(this);
            this._childDelegates = new C59138b<>(new b[16], 0);
            this.childDelegatesDirty = true;
            this.layoutChildrenBlock = new C89228b();
            this.placeOuterCoordinatorPosition = companion.m134818a();
            this.placeOuterCoordinatorBlock = new c(C3380f.this, this);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: L1 */
        public final void m14493L1() {
            LayoutNode layoutNode = C3380f.this.layoutNode;
            C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                    if (layoutNode2.m14273e0().previousPlaceOrder != layoutNode2.m14304r0()) {
                        layoutNode.m14288j1();
                        layoutNode.m14216F0();
                        if (layoutNode2.m14304r0() == Integer.MAX_VALUE) {
                            layoutNode2.m14273e0().m14496Y1();
                        }
                    }
                    i14++;
                } while (i14 < size);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: M1 */
        public final void m14494M1() {
            C3380f.this.nextChildPlaceOrder = 0;
            C59138b<LayoutNode> c59138bM14320y0 = C3380f.this.layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    b bVarM14273e0 = layoutNodeArrM185078p[i14].m14273e0();
                    bVarM14273e0.previousPlaceOrder = bVarM14273e0.placeOrder;
                    bVarM14273e0.placeOrder = Integer.MAX_VALUE;
                    bVarM14273e0.isPlacedByParent = false;
                    if (bVarM14273e0.measuredByParent == LayoutNode.EnumC3371e.InLayoutBlock) {
                        bVarM14273e0.measuredByParent = LayoutNode.EnumC3371e.NotUsed;
                    }
                    i14++;
                } while (i14 < size);
            }
        }

        /* renamed from: X1 */
        private final void m14495X1() {
            boolean isPlaced = getIsPlaced();
            m14518k2(true);
            LayoutNode layoutNode = C3380f.this.layoutNode;
            if (!isPlaced) {
                if (layoutNode.m14275f0()) {
                    LayoutNode.m14201y1(layoutNode, true, false, false, 6, null);
                } else if (layoutNode.m14260Z()) {
                    LayoutNode.m14197u1(layoutNode, true, false, false, 6, null);
                }
            }
            AbstractC3386l wrapped = layoutNode.m14243Q().getWrapped();
            for (AbstractC3386l abstractC3386lM14297o0 = layoutNode.m14297o0(); !Intrinsics.m123810e(abstractC3386lM14297o0, wrapped) && abstractC3386lM14297o0 != null; abstractC3386lM14297o0 = abstractC3386lM14297o0.getWrapped()) {
                if (abstractC3386lM14297o0.getLastLayerDrawingWasSkipped()) {
                    abstractC3386lM14297o0.m14647V2();
                }
            }
            C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                    if (layoutNode2.m14304r0() != Integer.MAX_VALUE) {
                        layoutNode2.m14273e0().m14495X1();
                        layoutNode.m14323z1(layoutNode2);
                    }
                    i14++;
                } while (i14 < size);
            }
        }

        /* renamed from: Y1 */
        private final void m14496Y1() {
            if (getIsPlaced()) {
                int i14 = 0;
                m14518k2(false);
                LayoutNode layoutNode = C3380f.this.layoutNode;
                AbstractC3386l wrapped = layoutNode.m14243Q().getWrapped();
                for (AbstractC3386l abstractC3386lM14297o0 = layoutNode.m14297o0(); !Intrinsics.m123810e(abstractC3386lM14297o0, wrapped) && abstractC3386lM14297o0 != null; abstractC3386lM14297o0 = abstractC3386lM14297o0.getWrapped()) {
                    abstractC3386lM14297o0.m14661l3();
                }
                C59138b<LayoutNode> c59138bM14320y0 = C3380f.this.layoutNode.m14320y0();
                int size = c59138bM14320y0.getSize();
                if (size > 0) {
                    LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                    do {
                        layoutNodeArrM185078p[i14].m14273e0().m14496Y1();
                        i14++;
                    } while (i14 < size);
                }
            }
        }

        /* renamed from: a2 */
        private final void m14497a2() {
            LayoutNode layoutNode = C3380f.this.layoutNode;
            C3380f c3380f = C3380f.this;
            C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                    if (layoutNode2.m14275f0() && layoutNode2.m14281h0() == LayoutNode.EnumC3371e.InMeasureBlock && LayoutNode.m14192n1(layoutNode2, null, 1, null)) {
                        LayoutNode.m14201y1(c3380f.layoutNode, false, false, false, 7, null);
                    }
                    i14++;
                } while (i14 < size);
            }
        }

        /* renamed from: b2 */
        private final void m14498b2() {
            LayoutNode.m14201y1(C3380f.this.layoutNode, false, false, false, 7, null);
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            if (layoutNodeM14301q0 == null || C3380f.this.layoutNode.getIntrinsicsUsageByParent() != LayoutNode.EnumC3371e.NotUsed) {
                return;
            }
            LayoutNode layoutNode = C3380f.this.layoutNode;
            int i14 = a.f19119a[layoutNodeM14301q0.m14256X().ordinal()];
            layoutNode.m14217F1(i14 != 1 ? i14 != 2 ? layoutNodeM14301q0.getIntrinsicsUsageByParent() : LayoutNode.EnumC3371e.InLayoutBlock : LayoutNode.EnumC3371e.InMeasureBlock);
        }

        /* renamed from: f2 */
        private final void m14499f2(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock, C28691c layer) {
            AbstractC3298c1.a placementScope;
            this.isPlacedByParent = true;
            if (!C42765n.m134809i(position, this.lastPosition) || this.needsCoordinatesUpdate) {
                if (C3380f.this.getCoordinatesAccessedDuringModifierPlacement() || C3380f.this.getCoordinatesAccessedDuringPlacement() || this.needsCoordinatesUpdate) {
                    C3380f.this.layoutPending = true;
                    this.needsCoordinatesUpdate = false;
                }
                m14510Z1();
            }
            if (C59264f0.m185258a(C3380f.this.layoutNode)) {
                AbstractC3386l wrappedBy = C3380f.this.m14418K().getWrappedBy();
                if (wrappedBy == null || (placementScope = wrappedBy.getPlacementScope()) == null) {
                    placementScope = C59261e0.m185254b(C3380f.this.layoutNode).getPlacementScope();
                }
                AbstractC3298c1.a aVar = placementScope;
                C3380f c3380f = C3380f.this;
                a lookaheadPassDelegate = c3380f.getLookaheadPassDelegate();
                Intrinsics.m123812g(lookaheadPassDelegate);
                LayoutNode layoutNodeM14301q0 = c3380f.layoutNode.m14301q0();
                if (layoutNodeM14301q0 != null) {
                    layoutNodeM14301q0.getLayoutDelegate().nextChildLookaheadPlaceOrder = 0;
                }
                lookaheadPassDelegate.m14477d2(Integer.MAX_VALUE);
                AbstractC3298c1.a.m14004i(aVar, lookaheadPassDelegate, C42765n.m134810j(position), C42765n.m134811k(position), 0.0f, 4, null);
            }
            a lookaheadPassDelegate2 = C3380f.this.getLookaheadPassDelegate();
            if ((lookaheadPassDelegate2 == null || lookaheadPassDelegate2.getPlacedOnce()) ? false : true) {
                C56809a.m177183b("Error: Placement happened before lookahead.");
            }
            m14513e2(position, zIndex, layerBlock, layer);
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: D0 */
        public void mo14450D0() {
            this.layingOutChildren = true;
            getAlignmentLines().m185230o();
            if (C3380f.this.getLayoutPending()) {
                m14497a2();
            }
            if (C3380f.this.layoutPendingForAlignment || (!this.duringAlignmentLinesQuery && !mo14457L0().getIsPlacingForAlignment() && C3380f.this.getLayoutPending())) {
                C3380f.this.layoutPending = false;
                LayoutNode.EnumC3370d layoutState = C3380f.this.getLayoutState();
                C3380f.this.layoutState = LayoutNode.EnumC3370d.LayingOut;
                C3380f.this.m14433Z(false);
                LayoutNode layoutNode = C3380f.this.layoutNode;
                C59261e0.m185254b(layoutNode).getSnapshotObserver().m185481e(layoutNode, false, this.layoutChildrenBlock);
                C3380f.this.layoutState = layoutState;
                if (mo14457L0().getIsPlacingForAlignment() && C3380f.this.getCoordinatesAccessedDuringPlacement()) {
                    requestLayout();
                }
                C3380f.this.layoutPendingForAlignment = false;
            }
            if (getAlignmentLines().getUsedDuringParentLayout()) {
                getAlignmentLines().m185232q(true);
            }
            if (getAlignmentLines().getDirty() && getAlignmentLines().m185226k()) {
                getAlignmentLines().m185229n();
            }
            this.layingOutChildren = false;
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: G, reason: from getter */
        public boolean getIsPlaced() {
            return this.isPlaced;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: I0 */
        public int mo14132I0(int width) {
            m14498b2();
            return C3380f.this.m14418K().mo14132I0(width);
        }

        @Override // p501p1.InterfaceC59251b
        @NotNull
        /* renamed from: L */
        public Map<AbstractC3290a, Integer> mo14456L() {
            if (!this.duringAlignmentLinesQuery) {
                if (C3380f.this.getLayoutState() == LayoutNode.EnumC3370d.Measuring) {
                    getAlignmentLines().m185234s(true);
                    if (getAlignmentLines().getDirty()) {
                        C3380f.this.m14422O();
                    }
                } else {
                    getAlignmentLines().m185233r(true);
                }
            }
            mo14457L0().m14549Z1(true);
            mo14450D0();
            mo14457L0().m14549Z1(false);
            return getAlignmentLines().m185223h();
        }

        @Override // p501p1.InterfaceC59251b
        @NotNull
        /* renamed from: L0 */
        public AbstractC3386l mo14457L0() {
            return C3380f.this.layoutNode.m14243Q();
        }

        @NotNull
        /* renamed from: N1 */
        public final List<b> m14500N1() {
            C3380f.this.layoutNode.m14236M1();
            if (!this.childDelegatesDirty) {
                return this._childDelegates.m185072j();
            }
            LayoutNode layoutNode = C3380f.this.layoutNode;
            C59138b<b> c59138b = this._childDelegates;
            C59138b<LayoutNode> c59138bM14320y0 = layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    LayoutNode layoutNode2 = layoutNodeArrM185078p[i14];
                    if (c59138b.getSize() <= i14) {
                        c59138b.m185067c(layoutNode2.getLayoutDelegate().getMeasurePassDelegate());
                    } else {
                        c59138b.m185063B(i14, layoutNode2.getLayoutDelegate().getMeasurePassDelegate());
                    }
                    i14++;
                } while (i14 < size);
            }
            c59138b.m185088z(layoutNode.m14215F().size(), c59138b.getSize());
            this.childDelegatesDirty = false;
            return this._childDelegates.m185072j();
        }

        /* renamed from: O1 */
        public final C42753b m14501O1() {
            if (this.measuredOnce) {
                return C42753b.m134716a(getMeasurementConstraints());
            }
            return null;
        }

        /* renamed from: P1, reason: from getter */
        public final boolean getLayingOutChildren() {
            return this.layingOutChildren;
        }

        @NotNull
        /* renamed from: Q1, reason: from getter */
        public final LayoutNode.EnumC3371e getMeasuredByParent() {
            return this.measuredByParent;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: R0 */
        public int mo14133R0(int height) {
            m14498b2();
            return C3380f.this.m14418K().mo14133R0(height);
        }

        /* renamed from: R1, reason: from getter */
        public final int getPlaceOrder() {
            return this.placeOrder;
        }

        /* renamed from: S1, reason: from getter */
        public final float getZIndex() {
            return this.zIndex;
        }

        /* renamed from: T1 */
        public final void m14506T1(boolean forceRequest) {
            LayoutNode layoutNode;
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            LayoutNode.EnumC3371e intrinsicsUsageByParent = C3380f.this.layoutNode.getIntrinsicsUsageByParent();
            if (layoutNodeM14301q0 == null || intrinsicsUsageByParent == LayoutNode.EnumC3371e.NotUsed) {
                return;
            }
            do {
                layoutNode = layoutNodeM14301q0;
                if (layoutNode.getIntrinsicsUsageByParent() != intrinsicsUsageByParent) {
                    break;
                } else {
                    layoutNodeM14301q0 = layoutNode.m14301q0();
                }
            } while (layoutNodeM14301q0 != null);
            int i14 = a.f19120b[intrinsicsUsageByParent.ordinal()];
            if (i14 == 1) {
                LayoutNode.m14201y1(layoutNode, forceRequest, false, false, 6, null);
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                layoutNode.m14315v1(forceRequest);
            }
        }

        /* renamed from: U1 */
        public final void m14507U1() {
            this.parentDataDirty = true;
        }

        /* renamed from: V1, reason: from getter */
        public final boolean getIsPlacedByParent() {
            return this.isPlacedByParent;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: W0 */
        public int mo14134W0(int height) {
            m14498b2();
            return C3380f.this.m14418K().mo14134W0(height);
        }

        /* renamed from: W1 */
        public final void m14509W1() {
            C3380f.this.detachedFromParentLookaheadPass = true;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3318j0
        @NotNull
        /* renamed from: Y0 */
        public AbstractC3298c1 mo14089Y0(long constraints) {
            LayoutNode.EnumC3371e intrinsicsUsageByParent = C3380f.this.layoutNode.getIntrinsicsUsageByParent();
            LayoutNode.EnumC3371e enumC3371e = LayoutNode.EnumC3371e.NotUsed;
            if (intrinsicsUsageByParent == enumC3371e) {
                C3380f.this.layoutNode.m14308t();
            }
            if (C59264f0.m185258a(C3380f.this.layoutNode)) {
                a lookaheadPassDelegate = C3380f.this.getLookaheadPassDelegate();
                Intrinsics.m123812g(lookaheadPassDelegate);
                lookaheadPassDelegate.m14475c2(enumC3371e);
                lookaheadPassDelegate.mo14089Y0(constraints);
            }
            m14519l2(C3380f.this.layoutNode);
            m14514g2(constraints);
            return this;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3330n0
        /* renamed from: Z0 */
        public int mo14137Z0(@NotNull AbstractC3290a alignmentLine) {
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            if ((layoutNodeM14301q0 != null ? layoutNodeM14301q0.m14256X() : null) == LayoutNode.EnumC3370d.Measuring) {
                getAlignmentLines().m185236u(true);
            } else {
                LayoutNode layoutNodeM14301q02 = C3380f.this.layoutNode.m14301q0();
                if ((layoutNodeM14301q02 != null ? layoutNodeM14301q02.m14256X() : null) == LayoutNode.EnumC3370d.LayingOut) {
                    getAlignmentLines().m185235t(true);
                }
            }
            this.duringAlignmentLinesQuery = true;
            int iMo14137Z0 = C3380f.this.m14418K().mo14137Z0(alignmentLine);
            this.duringAlignmentLinesQuery = false;
            return iMo14137Z0;
        }

        /* renamed from: Z1 */
        public final void m14510Z1() {
            C59138b<LayoutNode> c59138bM14320y0;
            int size;
            if (C3380f.this.getChildrenAccessingCoordinatesDuringPlacement() <= 0 || (size = (c59138bM14320y0 = C3380f.this.layoutNode.m14320y0()).getSize()) <= 0) {
                return;
            }
            LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
            int i14 = 0;
            do {
                LayoutNode layoutNode = layoutNodeArrM185078p[i14];
                C3380f layoutDelegate = layoutNode.getLayoutDelegate();
                if ((layoutDelegate.getCoordinatesAccessedDuringPlacement() || layoutDelegate.getCoordinatesAccessedDuringModifierPlacement()) && !layoutDelegate.getLayoutPending()) {
                    LayoutNode.m14200w1(layoutNode, false, 1, null);
                }
                layoutDelegate.getMeasurePassDelegate().m14510Z1();
                i14++;
            } while (i14 < size);
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3330n0, androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: a, reason: from getter */
        public Object getParentData() {
            return this.parentData;
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: c1 */
        public void mo14474c1(@NotNull Function1<? super InterfaceC59251b, Unit> block) {
            C59138b<LayoutNode> c59138bM14320y0 = C3380f.this.layoutNode.m14320y0();
            int size = c59138bM14320y0.getSize();
            if (size > 0) {
                LayoutNode[] layoutNodeArrM185078p = c59138bM14320y0.m185078p();
                int i14 = 0;
                do {
                    block.invoke(layoutNodeArrM185078p[i14].getLayoutDelegate().m14438r());
                    i14++;
                } while (i14 < size);
            }
        }

        /* renamed from: c2 */
        public final void m14511c2() {
            this.placeOrder = Integer.MAX_VALUE;
            this.previousPlaceOrder = Integer.MAX_VALUE;
            m14518k2(false);
        }

        @Override // p501p1.InterfaceC59273i0
        /* renamed from: d1 */
        public void mo14476d1(boolean z14) {
            boolean isPlacedUnderMotionFrameOfReference = C3380f.this.m14418K().getIsPlacedUnderMotionFrameOfReference();
            if (z14 != isPlacedUnderMotionFrameOfReference) {
                C3380f.this.m14418K().mo14476d1(isPlacedUnderMotionFrameOfReference);
                this.needsCoordinatesUpdate = true;
            }
            this.isPlacedUnderMotionFrameOfReference = z14;
        }

        /* renamed from: d2 */
        public final void m14512d2() {
            this.onNodePlacedCalled = true;
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            float zIndex = mo14457L0().getZIndex();
            LayoutNode layoutNode = C3380f.this.layoutNode;
            AbstractC3386l abstractC3386lM14297o0 = layoutNode.m14297o0();
            AbstractC3386l abstractC3386lM14243Q = layoutNode.m14243Q();
            while (abstractC3386lM14297o0 != abstractC3386lM14243Q) {
                Intrinsics.m123813h(abstractC3386lM14297o0, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                C3379e c3379e = (C3379e) abstractC3386lM14297o0;
                zIndex += c3379e.getZIndex();
                abstractC3386lM14297o0 = c3379e.getWrapped();
            }
            if (zIndex != this.zIndex) {
                this.zIndex = zIndex;
                if (layoutNodeM14301q0 != null) {
                    layoutNodeM14301q0.m14288j1();
                }
                if (layoutNodeM14301q0 != null) {
                    layoutNodeM14301q0.m14216F0();
                }
            }
            if (!getIsPlaced()) {
                if (layoutNodeM14301q0 != null) {
                    layoutNodeM14301q0.m14216F0();
                }
                m14495X1();
                if (this.relayoutWithoutParentInProgress && layoutNodeM14301q0 != null) {
                    LayoutNode.m14200w1(layoutNodeM14301q0, false, 1, null);
                }
            }
            if (layoutNodeM14301q0 == null) {
                this.placeOrder = 0;
            } else if (!this.relayoutWithoutParentInProgress && layoutNodeM14301q0.m14256X() == LayoutNode.EnumC3370d.LayingOut) {
                if (!(this.placeOrder == Integer.MAX_VALUE)) {
                    C56809a.m177183b("Place was called on a node which was placed already");
                }
                this.placeOrder = layoutNodeM14301q0.getLayoutDelegate().nextChildPlaceOrder;
                layoutNodeM14301q0.getLayoutDelegate().nextChildPlaceOrder++;
            }
            mo14450D0();
        }

        /* renamed from: e2 */
        public final void m14513e2(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock, C28691c layer) {
            if (C3380f.this.layoutNode.getIsDeactivated()) {
                C56809a.m177182a("place is called on a deactivated node");
            }
            C3380f.this.layoutState = LayoutNode.EnumC3370d.LayingOut;
            this.lastPosition = position;
            this.lastZIndex = zIndex;
            this.lastLayerBlock = layerBlock;
            this.lastExplicitLayer = layer;
            this.placedOnce = true;
            this.onNodePlacedCalled = false;
            InterfaceC3387m interfaceC3387mM185254b = C59261e0.m185254b(C3380f.this.layoutNode);
            if (C3380f.this.getLayoutPending() || !getIsPlaced()) {
                getAlignmentLines().m185233r(false);
                C3380f.this.m14432Y(false);
                this.placeOuterCoordinatorLayerBlock = layerBlock;
                this.placeOuterCoordinatorPosition = position;
                this.placeOuterCoordinatorZIndex = zIndex;
                this.placeOuterCoordinatorLayer = layer;
                interfaceC3387mM185254b.getSnapshotObserver().m185480c(C3380f.this.layoutNode, false, this.placeOuterCoordinatorBlock);
            } else {
                C3380f.this.m14418K().m14659i3(position, zIndex, layerBlock, layer);
                m14512d2();
            }
            C3380f.this.layoutState = LayoutNode.EnumC3370d.Idle;
        }

        /* renamed from: g2 */
        public final boolean m14514g2(long constraints) {
            if (C3380f.this.layoutNode.getIsDeactivated()) {
                C56809a.m177182a("measure is called on a deactivated node");
            }
            InterfaceC3387m interfaceC3387mM185254b = C59261e0.m185254b(C3380f.this.layoutNode);
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            boolean z14 = true;
            C3380f.this.layoutNode.m14208C1(C3380f.this.layoutNode.getCanMultiMeasure() || (layoutNodeM14301q0 != null && layoutNodeM14301q0.getCanMultiMeasure()));
            if (!C3380f.this.layoutNode.m14275f0() && C42753b.m134721f(getMeasurementConstraints(), constraints)) {
                InterfaceC3387m.m14694e(interfaceC3387mM185254b, C3380f.this.layoutNode, false, 2, null);
                C3380f.this.layoutNode.m14206B1();
                return false;
            }
            getAlignmentLines().m185234s(false);
            mo14474c1(d.f19126d);
            this.measuredOnce = true;
            long jMo14052b = C3380f.this.m14418K().mo14052b();
            m13989E1(constraints);
            C3380f.this.m14428U(constraints);
            if (C42769r.m134844e(C3380f.this.m14418K().mo14052b(), jMo14052b) && C3380f.this.m14418K().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() == getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() && C3380f.this.m14418K().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() == getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) {
                z14 = false;
            }
            m13988D1(C42770s.m134851a(C3380f.this.m14418K().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C3380f.this.m14418K().getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()));
            return z14;
        }

        /* renamed from: h2 */
        public final void m14515h2() {
            b bVar;
            LayoutNode layoutNodeM14301q0;
            try {
                this.relayoutWithoutParentInProgress = true;
                if (!this.placedOnce) {
                    C56809a.m177183b("replace called on unplaced item");
                }
                boolean isPlaced = getIsPlaced();
                bVar = this;
                try {
                    bVar.m14513e2(this.lastPosition, this.lastZIndex, this.lastLayerBlock, this.lastExplicitLayer);
                    if (isPlaced && !bVar.onNodePlacedCalled && (layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0()) != null) {
                        LayoutNode.m14200w1(layoutNodeM14301q0, false, 1, null);
                    }
                    bVar.relayoutWithoutParentInProgress = false;
                } catch (Throwable th4) {
                    th = th4;
                    bVar.relayoutWithoutParentInProgress = false;
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                bVar = this;
            }
        }

        /* renamed from: i2 */
        public final void m14516i2(boolean z14) {
            this.childDelegatesDirty = z14;
        }

        /* renamed from: j2 */
        public final void m14517j2(@NotNull LayoutNode.EnumC3371e enumC3371e) {
            this.measuredByParent = enumC3371e;
        }

        /* renamed from: k2 */
        public void m14518k2(boolean z14) {
            this.isPlaced = z14;
        }

        /* renamed from: l2 */
        public final void m14519l2(LayoutNode node) {
            LayoutNode.EnumC3371e enumC3371e;
            LayoutNode layoutNodeM14301q0 = node.m14301q0();
            if (layoutNodeM14301q0 == null) {
                this.measuredByParent = LayoutNode.EnumC3371e.NotUsed;
                return;
            }
            if (!(this.measuredByParent == LayoutNode.EnumC3371e.NotUsed || node.getCanMultiMeasure())) {
                C56809a.m177183b("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
            }
            int i14 = a.f19119a[layoutNodeM14301q0.m14256X().ordinal()];
            if (i14 == 1) {
                enumC3371e = LayoutNode.EnumC3371e.InMeasureBlock;
            } else {
                if (i14 != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is " + layoutNodeM14301q0.m14256X());
                }
                enumC3371e = LayoutNode.EnumC3371e.InLayoutBlock;
            }
            this.measuredByParent = enumC3371e;
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: m0 */
        public void mo14481m0() {
            LayoutNode.m14201y1(C3380f.this.layoutNode, false, false, false, 7, null);
        }

        /* renamed from: m2 */
        public final boolean m14520m2() {
            if ((getParentData() == null && C3380f.this.m14418K().getParentData() == null) || !this.parentDataDirty) {
                return false;
            }
            this.parentDataDirty = false;
            this.parentData = C3380f.this.m14418K().getParentData();
            return true;
        }

        @Override // androidx.compose.p019ui.layout.InterfaceC3338r
        /* renamed from: o0 */
        public int mo14136o0(int width) {
            m14498b2();
            return C3380f.this.m14418K().mo14136o0(width);
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1
        /* renamed from: o1 */
        public int mo13993o1() {
            return C3380f.this.m14418K().mo13993o1();
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1, androidx.compose.p019ui.layout.InterfaceC3330n0
        /* renamed from: p0 */
        public int mo13994p0() {
            return C3380f.this.m14418K().mo13994p0();
        }

        @Override // p501p1.InterfaceC59251b
        public void requestLayout() {
            LayoutNode.m14200w1(C3380f.this.layoutNode, false, 1, null);
        }

        @Override // p501p1.InterfaceC59251b
        @NotNull
        /* renamed from: v, reason: from getter */
        public AbstractC59248a getAlignmentLines() {
            return this.alignmentLines;
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1
        /* renamed from: x1 */
        public void mo13998x1(long position, float zIndex, @NotNull C28691c layer) {
            m14499f2(position, zIndex, null, layer);
        }

        @Override // p501p1.InterfaceC59251b
        /* renamed from: y0 */
        public InterfaceC59251b mo14483y0() {
            C3380f layoutDelegate;
            LayoutNode layoutNodeM14301q0 = C3380f.this.layoutNode.m14301q0();
            if (layoutNodeM14301q0 == null || (layoutDelegate = layoutNodeM14301q0.getLayoutDelegate()) == null) {
                return null;
            }
            return layoutDelegate.m14438r();
        }

        @Override // androidx.compose.p019ui.layout.AbstractC3298c1
        /* renamed from: z1 */
        public void mo13999z1(long position, float zIndex, Function1<? super InterfaceC3247z0, Unit> layerBlock) {
            m14499f2(position, zIndex, layerBlock, null);
        }
    }

    /* compiled from: LayoutNodeLayoutDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.f$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: e */
        public final /* synthetic */ long f19128e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14) {
            super(0);
            this.f19128e = j14;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AbstractC3383i lookaheadDelegate = C3380f.this.m14418K().getLookaheadDelegate();
            Intrinsics.m123812g(lookaheadDelegate);
            lookaheadDelegate.mo14089Y0(this.f19128e);
        }
    }

    /* compiled from: LayoutNodeLayoutDelegate.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.node.f$d */
    public static final class d extends Lambda implements Function0<Unit> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C3380f.this.m14418K().mo14089Y0(C3380f.this.performMeasureConstraints);
        }
    }

    public C3380f(@NotNull LayoutNode layoutNode) {
        this.layoutNode = layoutNode;
    }

    /* renamed from: A, reason: from getter */
    public final boolean getLayoutPending() {
        return this.layoutPending;
    }

    @NotNull
    /* renamed from: B, reason: from getter */
    public final LayoutNode.EnumC3370d getLayoutState() {
        return this.layoutState;
    }

    /* renamed from: C */
    public final InterfaceC59251b m14410C() {
        return this.lookaheadPassDelegate;
    }

    /* renamed from: D, reason: from getter */
    public final boolean getLookaheadCoordinatesAccessedDuringModifierPlacement() {
        return this.lookaheadCoordinatesAccessedDuringModifierPlacement;
    }

    /* renamed from: E, reason: from getter */
    public final boolean getLookaheadCoordinatesAccessedDuringPlacement() {
        return this.lookaheadCoordinatesAccessedDuringPlacement;
    }

    /* renamed from: F, reason: from getter */
    public final boolean getLookaheadLayoutPending() {
        return this.lookaheadLayoutPending;
    }

    /* renamed from: G, reason: from getter */
    public final boolean getLookaheadMeasurePending() {
        return this.lookaheadMeasurePending;
    }

    /* renamed from: H, reason: from getter */
    public final a getLookaheadPassDelegate() {
        return this.lookaheadPassDelegate;
    }

    @NotNull
    /* renamed from: I, reason: from getter */
    public final b getMeasurePassDelegate() {
        return this.measurePassDelegate;
    }

    /* renamed from: J, reason: from getter */
    public final boolean getMeasurePending() {
        return this.measurePending;
    }

    @NotNull
    /* renamed from: K */
    public final AbstractC3386l m14418K() {
        return this.layoutNode.getNodes().getOuterCoordinator();
    }

    /* renamed from: L */
    public final int m14419L() {
        return this.measurePassDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
    }

    /* renamed from: M */
    public final void m14420M() {
        this.measurePassDelegate.m14507U1();
        a aVar = this.lookaheadPassDelegate;
        if (aVar != null) {
            aVar.m14463Q1();
        }
    }

    /* renamed from: N */
    public final void m14421N() {
        this.measurePassDelegate.m14516i2(true);
        a aVar = this.lookaheadPassDelegate;
        if (aVar != null) {
            aVar.m14473b2(true);
        }
    }

    /* renamed from: O */
    public final void m14422O() {
        this.layoutPending = true;
        this.layoutPendingForAlignment = true;
    }

    /* renamed from: P */
    public final void m14423P() {
        this.lookaheadLayoutPending = true;
        this.lookaheadLayoutPendingForAlignment = true;
    }

    /* renamed from: Q */
    public final void m14424Q() {
        this.lookaheadMeasurePending = true;
    }

    /* renamed from: R */
    public final void m14425R() {
        this.measurePending = true;
    }

    /* renamed from: S */
    public final void m14426S() {
        LayoutNode.EnumC3370d enumC3370dM14256X = this.layoutNode.m14256X();
        if (enumC3370dM14256X == LayoutNode.EnumC3370d.LayingOut || enumC3370dM14256X == LayoutNode.EnumC3370d.LookaheadLayingOut) {
            if (this.measurePassDelegate.getLayingOutChildren()) {
                m14433Z(true);
            } else {
                m14432Y(true);
            }
        }
        if (enumC3370dM14256X == LayoutNode.EnumC3370d.LookaheadLayingOut) {
            a aVar = this.lookaheadPassDelegate;
            if (aVar == null || !aVar.getLayingOutChildren()) {
                m14434a0(true);
            } else {
                m14435b0(true);
            }
        }
    }

    /* renamed from: T */
    public final void m14427T(long constraints) {
        this.layoutState = LayoutNode.EnumC3370d.LookaheadMeasuring;
        this.lookaheadMeasurePending = false;
        C59311y0.m185477h(C59261e0.m185254b(this.layoutNode).getSnapshotObserver(), this.layoutNode, false, new c(constraints), 2, null);
        m14423P();
        if (C59264f0.m185258a(this.layoutNode)) {
            m14422O();
        } else {
            m14425R();
        }
        this.layoutState = LayoutNode.EnumC3370d.Idle;
    }

    /* renamed from: U */
    public final void m14428U(long constraints) {
        LayoutNode.EnumC3370d enumC3370d = this.layoutState;
        LayoutNode.EnumC3370d enumC3370d2 = LayoutNode.EnumC3370d.Idle;
        if (!(enumC3370d == enumC3370d2)) {
            C56809a.m177183b("layout state is not idle before measure starts");
        }
        LayoutNode.EnumC3370d enumC3370d3 = LayoutNode.EnumC3370d.Measuring;
        this.layoutState = enumC3370d3;
        this.measurePending = false;
        this.performMeasureConstraints = constraints;
        C59261e0.m185254b(this.layoutNode).getSnapshotObserver().m185482g(this.layoutNode, false, this.performMeasureBlock);
        if (this.layoutState == enumC3370d3) {
            m14422O();
            this.layoutState = enumC3370d2;
        }
    }

    /* renamed from: V */
    public final void m14429V() {
        AbstractC59248a alignmentLines;
        this.measurePassDelegate.getAlignmentLines().m185231p();
        a aVar = this.lookaheadPassDelegate;
        if (aVar == null || (alignmentLines = aVar.getAlignmentLines()) == null) {
            return;
        }
        alignmentLines.m185231p();
    }

    /* renamed from: W */
    public final void m14430W(int i14) {
        int i15 = this.childrenAccessingCoordinatesDuringPlacement;
        this.childrenAccessingCoordinatesDuringPlacement = i14;
        if ((i15 == 0) != (i14 == 0)) {
            LayoutNode layoutNodeM14301q0 = this.layoutNode.m14301q0();
            C3380f layoutDelegate = layoutNodeM14301q0 != null ? layoutNodeM14301q0.getLayoutDelegate() : null;
            if (layoutDelegate != null) {
                if (i14 == 0) {
                    layoutDelegate.m14430W(layoutDelegate.childrenAccessingCoordinatesDuringPlacement - 1);
                } else {
                    layoutDelegate.m14430W(layoutDelegate.childrenAccessingCoordinatesDuringPlacement + 1);
                }
            }
        }
    }

    /* renamed from: X */
    public final void m14431X(int i14) {
        int i15 = this.childrenAccessingLookaheadCoordinatesDuringPlacement;
        this.childrenAccessingLookaheadCoordinatesDuringPlacement = i14;
        if ((i15 == 0) != (i14 == 0)) {
            LayoutNode layoutNodeM14301q0 = this.layoutNode.m14301q0();
            C3380f layoutDelegate = layoutNodeM14301q0 != null ? layoutNodeM14301q0.getLayoutDelegate() : null;
            if (layoutDelegate != null) {
                if (i14 == 0) {
                    layoutDelegate.m14431X(layoutDelegate.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
                } else {
                    layoutDelegate.m14431X(layoutDelegate.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
                }
            }
        }
    }

    /* renamed from: Y */
    public final void m14432Y(boolean z14) {
        if (this.coordinatesAccessedDuringModifierPlacement != z14) {
            this.coordinatesAccessedDuringModifierPlacement = z14;
            if (z14 && !this.coordinatesAccessedDuringPlacement) {
                m14430W(this.childrenAccessingCoordinatesDuringPlacement + 1);
            } else {
                if (z14 || this.coordinatesAccessedDuringPlacement) {
                    return;
                }
                m14430W(this.childrenAccessingCoordinatesDuringPlacement - 1);
            }
        }
    }

    /* renamed from: Z */
    public final void m14433Z(boolean z14) {
        if (this.coordinatesAccessedDuringPlacement != z14) {
            this.coordinatesAccessedDuringPlacement = z14;
            if (z14 && !this.coordinatesAccessedDuringModifierPlacement) {
                m14430W(this.childrenAccessingCoordinatesDuringPlacement + 1);
            } else {
                if (z14 || this.coordinatesAccessedDuringModifierPlacement) {
                    return;
                }
                m14430W(this.childrenAccessingCoordinatesDuringPlacement - 1);
            }
        }
    }

    /* renamed from: a0 */
    public final void m14434a0(boolean z14) {
        if (this.lookaheadCoordinatesAccessedDuringModifierPlacement != z14) {
            this.lookaheadCoordinatesAccessedDuringModifierPlacement = z14;
            if (z14 && !this.lookaheadCoordinatesAccessedDuringPlacement) {
                m14431X(this.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
            } else {
                if (z14 || this.lookaheadCoordinatesAccessedDuringPlacement) {
                    return;
                }
                m14431X(this.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
            }
        }
    }

    /* renamed from: b0 */
    public final void m14435b0(boolean z14) {
        if (this.lookaheadCoordinatesAccessedDuringPlacement != z14) {
            this.lookaheadCoordinatesAccessedDuringPlacement = z14;
            if (z14 && !this.lookaheadCoordinatesAccessedDuringModifierPlacement) {
                m14431X(this.childrenAccessingLookaheadCoordinatesDuringPlacement + 1);
            } else {
                if (z14 || this.lookaheadCoordinatesAccessedDuringModifierPlacement) {
                    return;
                }
                m14431X(this.childrenAccessingLookaheadCoordinatesDuringPlacement - 1);
            }
        }
    }

    /* renamed from: c0 */
    public final void m14436c0() {
        LayoutNode layoutNodeM14301q0;
        if (this.measurePassDelegate.m14520m2() && (layoutNodeM14301q0 = this.layoutNode.m14301q0()) != null) {
            LayoutNode.m14201y1(layoutNodeM14301q0, false, false, false, 7, null);
        }
        a aVar = this.lookaheadPassDelegate;
        if (aVar == null || !aVar.m14480g2()) {
            return;
        }
        if (C59264f0.m185258a(this.layoutNode)) {
            LayoutNode layoutNodeM14301q02 = this.layoutNode.m14301q0();
            if (layoutNodeM14301q02 != null) {
                LayoutNode.m14201y1(layoutNodeM14301q02, false, false, false, 7, null);
                return;
            }
            return;
        }
        LayoutNode layoutNodeM14301q03 = this.layoutNode.m14301q0();
        if (layoutNodeM14301q03 != null) {
            LayoutNode.m14197u1(layoutNodeM14301q03, false, false, false, 7, null);
        }
    }

    /* renamed from: q */
    public final void m14437q() {
        if (this.lookaheadPassDelegate == null) {
            this.lookaheadPassDelegate = new a();
        }
    }

    @NotNull
    /* renamed from: r */
    public final InterfaceC59251b m14438r() {
        return this.measurePassDelegate;
    }

    /* renamed from: s, reason: from getter */
    public final int getChildrenAccessingCoordinatesDuringPlacement() {
        return this.childrenAccessingCoordinatesDuringPlacement;
    }

    /* renamed from: t, reason: from getter */
    public final int getChildrenAccessingLookaheadCoordinatesDuringPlacement() {
        return this.childrenAccessingLookaheadCoordinatesDuringPlacement;
    }

    /* renamed from: u, reason: from getter */
    public final boolean getCoordinatesAccessedDuringModifierPlacement() {
        return this.coordinatesAccessedDuringModifierPlacement;
    }

    /* renamed from: v, reason: from getter */
    public final boolean getCoordinatesAccessedDuringPlacement() {
        return this.coordinatesAccessedDuringPlacement;
    }

    /* renamed from: w, reason: from getter */
    public final boolean getDetachedFromParentLookaheadPass() {
        return this.detachedFromParentLookaheadPass;
    }

    /* renamed from: x */
    public final int m14444x() {
        return this.measurePassDelegate.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
    }

    /* renamed from: y */
    public final C42753b m14445y() {
        return this.measurePassDelegate.m14501O1();
    }

    /* renamed from: z */
    public final C42753b m14446z() {
        a aVar = this.lookaheadPassDelegate;
        if (aVar != null) {
            return aVar.getLookaheadConstraints();
        }
        return null;
    }
}
