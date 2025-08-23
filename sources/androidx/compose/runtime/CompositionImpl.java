package androidx.compose.runtime;

import androidx.collection.AbstractC1774q0;
import androidx.collection.AbstractC1790y0;
import androidx.collection.C1747d0;
import androidx.collection.C1768n0;
import androidx.collection.C1770o0;
import androidx.collection.C1792z0;
import androidx.compose.runtime.InterfaceC3052e;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C53414b1;
import kotlin.C53417c;
import kotlin.C53419c1;
import kotlin.C53442h;
import kotlin.C53446h3;
import kotlin.C53470n;
import kotlin.C53476o1;
import kotlin.C53494t;
import kotlin.C76896e1;
import kotlin.EnumC53475o0;
import kotlin.InterfaceC53420c2;
import kotlin.InterfaceC53425d2;
import kotlin.InterfaceC53427e;
import kotlin.InterfaceC53435f2;
import kotlin.InterfaceC53452j;
import kotlin.InterfaceC53514y;
import kotlin.InterfaceC53516y1;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.C41063f;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p460o0.C56446a;
import p500p0.C59142f;
import p760y0.AbstractC84449h0;
import p760y0.C84446g;
import p760y0.InterfaceC84447g0;
import p795z0.InterfaceC86425c;

/* compiled from: Composition.kt */
@Metadata(m122959d1 = {"\u0000Ò\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001@B'\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001c\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001a2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001e\u0010\u0013J\u0017\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010#\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J!\u0010(\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b(\u0010)J)\u0010-\u001a\u00020,2\u0006\u0010&\u001a\u00020%2\u0006\u0010+\u001a\u00020*2\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b-\u0010.J\u001b\u00100\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00040/H\u0002¢\u0006\u0004\b0\u00101J\u0011\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b3\u00104J\u001d\u00105\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b5\u0010\u0011J\u001d\u00106\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b6\u0010\u0011J\u001d\u00107\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b7\u0010\u0011J\u000f\u00108\u001a\u00020\u000eH\u0016¢\u0006\u0004\b8\u0010\u0013J\u001d\u00109\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0016¢\u0006\u0004\b9\u0010:J\u001d\u0010;\u001a\u00020\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u001aH\u0016¢\u0006\u0004\b;\u0010<J\u001d\u0010>\u001a\u00020\u000e2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010 J\u0017\u0010A\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0004H\u0016¢\u0006\u0004\bA\u0010 J\u000f\u0010B\u001a\u00020\u0016H\u0016¢\u0006\u0004\bB\u0010CJ+\u0010H\u001a\u00020\u000e2\u001a\u0010G\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020F\u0012\u0006\u0012\u0004\u0018\u00010F0E0DH\u0016¢\u0006\u0004\bH\u0010IJ\u0017\u0010L\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u00020\u000eH\u0016¢\u0006\u0004\bN\u0010\u0013J\u000f\u0010O\u001a\u00020\u000eH\u0016¢\u0006\u0004\bO\u0010\u0013J\u000f\u0010P\u001a\u00020\u000eH\u0016¢\u0006\u0004\bP\u0010\u0013J\u000f\u0010Q\u001a\u00020\u000eH\u0016¢\u0006\u0004\bQ\u0010\u0013J\u000f\u0010R\u001a\u00020\u000eH\u0016¢\u0006\u0004\bR\u0010\u0013J5\u0010W\u001a\u00028\u0000\"\u0004\b\u0000\u0010S2\b\u0010T\u001a\u0004\u0018\u00010\u00012\u0006\u0010V\u001a\u00020U2\f\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\bW\u0010XJ!\u0010Y\u001a\u00020,2\u0006\u0010&\u001a\u00020%2\b\u0010'\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010[\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010]\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u00042\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\b]\u0010^J\u001b\u0010`\u001a\u00020\u000e2\n\u0010K\u001a\u0006\u0012\u0002\b\u00030_H\u0000¢\u0006\u0004\b`\u0010aJ\u000f\u0010b\u001a\u00020\u000eH\u0016¢\u0006\u0004\bb\u0010\u0013R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010cR\u0018\u0010\b\u001a\u0006\u0012\u0002\b\u00030\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010dR(\u0010h\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040ej\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u0010gR\u0014\u0010j\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010iR \u0010o\u001a\b\u0012\u0004\u0012\u00020l0k8\u0002X\u0082\u0004¢\u0006\f\n\u0004\bW\u0010m\u0012\u0004\bn\u0010\u0013R \u0010u\u001a\u00020p8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b7\u0010q\u0012\u0004\bt\u0010\u0013\u001a\u0004\br\u0010sR \u0010w\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020%0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010vR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020%0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010yR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020%0x8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010yR$\u0010|\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\b\u0012\u0006\u0012\u0002\b\u00030_0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010vR\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010}R\u0014\u0010~\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010}R \u0010\u007f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020%0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010vR#\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00040/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010vR/\u0010\u0087\u0001\u001a\u00020\u00168\u0000@\u0000X\u0080\u000e¢\u0006\u001e\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u0012\u0005\b\u0086\u0001\u0010\u0013\u001a\u0005\b\u0083\u0001\u0010C\"\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001a\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bA\u0010\u0088\u0001R\u0018\u0010\u008b\u0001\u001a\u00020U8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008a\u0001\u0010`R\u001f\u0010\u0090\u0001\u001a\u00030\u008c\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bQ\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R\u0018\u0010\u0092\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R\u0018\u0010\u0095\u0001\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bR\u0010\u0094\u0001R\u001b\u0010\u0097\u0001\u001a\u00020\u00168\u0006¢\u0006\u000f\n\u0006\b\u0096\u0001\u0010\u0082\u0001\u001a\u0005\b\u0097\u0001\u0010CR\u0018\u0010\u0098\u0001\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0018\u0010\u0082\u0001R-\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u000e0\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u001c\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0005\b\u009c\u0001\u0010\u0011R\u0016\u0010\u009f\u0001\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010CR\u0016\u0010 \u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010CR\u0016\u0010¡\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b¡\u0001\u0010CR\u0016\u0010¢\u0001\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010C¨\u0006£\u0001"}, m122960d2 = {"Landroidx/compose/runtime/CompositionImpl;", "Ln0/y;", "Ln0/f2;", "Ln0/y1;", "", "Landroidx/compose/runtime/c;", LocalState.JSON_PROPERTY_PARENT, "Ln0/e;", "applier", "Lkotlin/coroutines/CoroutineContext;", "recomposeContext", "<init>", "(Landroidx/compose/runtime/c;Ln0/e;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function0;", "", "content", "A", "(Lkotlin/jvm/functions/Function2;)V", "B", "()V", "C", "value", "", "forgetConditionalScopes", "w", "(Ljava/lang/Object;Z)V", "", "values", "x", "(Ljava/util/Set;Z)V", "z", "G", "(Ljava/lang/Object;)V", "Lo0/a;", "changes", "y", "(Lo0/a;)V", "Landroidx/compose/runtime/g;", "scope", "instance", "L", "(Landroidx/compose/runtime/g;Ljava/lang/Object;)Z", "Ln0/c;", "anchor", "Ln0/o0;", "F", "(Landroidx/compose/runtime/g;Ln0/c;Ljava/lang/Object;)Ln0/o0;", "Lp0/f;", "K", "()Lp0/f;", "Lz0/c;", "H", "()Lz0/c;", "b", "e", "h", "dispose", "o", "(Ljava/util/Set;)V", "d", "(Ljava/util/Set;)Z", "block", "n", "(Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "r", "l", "()Z", "", "Lkotlin/Pair;", "Ln0/c1;", "references", "k", "(Ljava/util/List;)V", "Ln0/b1;", "state", "j", "(Ln0/b1;)V", "p", "i", PhoneLaunchActivity.TAG, "t", "u", "R", UrlParamsAndKeys.destinationKey, "", "groupIndex", "g", "(Ln0/y;ILkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "m", "(Landroidx/compose/runtime/g;Ljava/lang/Object;)Ln0/o0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/g;)V", "J", "(Ljava/lang/Object;Landroidx/compose/runtime/g;)V", "Landroidx/compose/runtime/e;", "I", "(Landroidx/compose/runtime/e;)V", "deactivate", "Landroidx/compose/runtime/c;", "Ln0/e;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/runtime/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "pendingModifications", "Ljava/lang/Object;", "lock", "", "Ln0/d2;", "Ljava/util/Set;", "getAbandonSet$annotations", "abandonSet", "Landroidx/compose/runtime/i;", "Landroidx/compose/runtime/i;", "getSlotTable$runtime_release", "()Landroidx/compose/runtime/i;", "getSlotTable$runtime_release$annotations", "slotTable", "Lp0/f;", "observations", "Landroidx/collection/o0;", "Landroidx/collection/o0;", "invalidatedScopes", "conditionallyInvalidatedScopes", "derivedStates", "Lo0/a;", "lateChanges", "observationsProcessed", "invalidations", "q", "Z", "getPendingInvalidScopes$runtime_release", "setPendingInvalidScopes$runtime_release", "(Z)V", "getPendingInvalidScopes$runtime_release$annotations", "pendingInvalidScopes", "Landroidx/compose/runtime/CompositionImpl;", "invalidationDelegate", "s", "invalidationDelegateGroup", "Ln0/t;", "Ln0/t;", "E", "()Ln0/t;", "observerHolder", "Landroidx/compose/runtime/ComposerImpl;", "composer", "Landroidx/compose/runtime/ComposerImpl;", "Lkotlin/coroutines/CoroutineContext;", "_recomposeContext", Defaults.ABLY_VERSION_PARAM, "isRoot", "disposed", "Lkotlin/jvm/functions/Function2;", "getComposable", "()Lkotlin/jvm/functions/Function2;", "setComposable", "composable", "D", "areChildrenComposing", "isComposing", "isDisposed", "hasInvalidations", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class CompositionImpl implements InterfaceC53514y, InterfaceC53435f2, InterfaceC53516y1 {

    /* renamed from: y */
    public static final /* synthetic */ int f17630y = 0;

    @NotNull
    private final InterfaceC53427e<?> applier;

    @NotNull
    private final ComposerImpl composer;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC3050c parent;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<Object> pendingModifications;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Object lock;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Set<InterfaceC53425d2> abandonSet;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final C3056i slotTable;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C59142f<Object, C3054g> observations;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final C1770o0<C3054g> invalidatedScopes;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C1770o0<C3054g> conditionallyInvalidatedScopes;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C59142f<Object, InterfaceC3052e<?>> derivedStates;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final C56446a changes;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final C56446a lateChanges;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final C59142f<Object, C3054g> observationsProcessed;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public C59142f<C3054g, Object> invalidations;

    /* renamed from: q, reason: from kotlin metadata */
    public boolean pendingInvalidScopes;

    /* renamed from: r, reason: from kotlin metadata */
    public CompositionImpl invalidationDelegate;

    /* renamed from: s, reason: from kotlin metadata */
    public int invalidationDelegateGroup;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C53494t observerHolder;

    /* renamed from: u, reason: from kotlin metadata */
    public final CoroutineContext _recomposeContext;

    /* renamed from: v, reason: from kotlin metadata */
    public final boolean isRoot;

    /* renamed from: w, reason: from kotlin metadata */
    public boolean disposed;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public Function2<? super InterfaceC3048a, ? super Integer, Unit> composable;

    /* compiled from: Composition.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\t\u0010\nJ/\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J/\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J/\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00152\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u0019\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001aJ/\u0010\u001e\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u001d2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b \u0010!R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\"R\u001a\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001d0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010$R \u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00110#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010$R\u001e\u0010*\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010)R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001d0#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010$R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010-R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010-¨\u00060"}, m122960d2 = {"Landroidx/compose/runtime/CompositionImpl$a;", "Ln0/c2;", "", "Ln0/d2;", "abandoning", "<init>", "(Ljava/util/Set;)V", "instance", "", "e", "(Ln0/d2;)V", "", "endRelativeOrder", "priority", "endRelativeAfter", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d2;III)V", "Lkotlin/Function0;", "effect", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function0;)V", "Ln0/j;", "d", "(Ln0/j;III)V", "b", "g", "()V", "h", PhoneLaunchActivity.TAG, "", "j", "(Ljava/lang/Object;III)V", "i", "(I)V", "Ljava/util/Set;", "", "Ljava/util/List;", "remembering", "leaving", "sideEffects", "Landroidx/collection/o0;", "Landroidx/collection/o0;", "releasing", "pending", "Landroidx/collection/d0;", "Landroidx/collection/d0;", "priorities", "afters", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.CompositionImpl$a */
    public static final class C3024a implements InterfaceC53420c2 {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Set<InterfaceC53425d2> abandoning;

        /* renamed from: e, reason: from kotlin metadata */
        public C1770o0<InterfaceC53452j> releasing;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC53425d2> remembering = new ArrayList();

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<Object> leaving = new ArrayList();

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<Function0<Unit>> sideEffects = new ArrayList();

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final List<Object> pending = new ArrayList();

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final C1747d0 priorities = new C1747d0(0, 1, null);

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final C1747d0 afters = new C1747d0(0, 1, null);

        public C3024a(@NotNull Set<InterfaceC53425d2> set) {
            this.abandoning = set;
        }

        @Override // kotlin.InterfaceC53420c2
        /* renamed from: a */
        public void mo12355a(@NotNull Function0<Unit> effect) {
            this.sideEffects.add(effect);
        }

        @Override // kotlin.InterfaceC53420c2
        /* renamed from: b */
        public void mo12356b(@NotNull InterfaceC53452j instance, int endRelativeOrder, int priority, int endRelativeAfter) {
            C1770o0<InterfaceC53452j> c1770o0M6303a = this.releasing;
            if (c1770o0M6303a == null) {
                c1770o0M6303a = C1792z0.m6303a();
                this.releasing = c1770o0M6303a;
            }
            c1770o0M6303a.m6200w(instance);
            m12364j(instance, endRelativeOrder, priority, endRelativeAfter);
        }

        @Override // kotlin.InterfaceC53420c2
        /* renamed from: c */
        public void mo12357c(@NotNull InterfaceC53425d2 instance, int endRelativeOrder, int priority, int endRelativeAfter) {
            m12364j(instance, endRelativeOrder, priority, endRelativeAfter);
        }

        @Override // kotlin.InterfaceC53420c2
        /* renamed from: d */
        public void mo12358d(@NotNull InterfaceC53452j instance, int endRelativeOrder, int priority, int endRelativeAfter) {
            m12364j(instance, endRelativeOrder, priority, endRelativeAfter);
        }

        @Override // kotlin.InterfaceC53420c2
        /* renamed from: e */
        public void mo12359e(@NotNull InterfaceC53425d2 instance) {
            this.remembering.add(instance);
        }

        /* renamed from: f */
        public final void m12360f() {
            if (this.abandoning.isEmpty()) {
                return;
            }
            Object objM167443a = C53446h3.f214163a.m167443a("Compose:abandons");
            try {
                Iterator<InterfaceC53425d2> it = this.abandoning.iterator();
                while (it.hasNext()) {
                    InterfaceC53425d2 next = it.next();
                    it.remove();
                    next.mo6436e();
                }
                Unit unit = Unit.f159932a;
                C53446h3.f214163a.m167444b(objM167443a);
            } catch (Throwable th4) {
                C53446h3.f214163a.m167444b(objM167443a);
                throw th4;
            }
        }

        /* JADX WARN: Finally extract failed */
        /* renamed from: g */
        public final void m12361g() {
            Object objM167443a;
            m12363i(Integer.MIN_VALUE);
            if (!this.leaving.isEmpty()) {
                objM167443a = C53446h3.f214163a.m167443a("Compose:onForgotten");
                try {
                    AbstractC1790y0 abstractC1790y0 = this.releasing;
                    for (int size = this.leaving.size() - 1; -1 < size; size--) {
                        Object obj = this.leaving.get(size);
                        if (obj instanceof InterfaceC53425d2) {
                            this.abandoning.remove(obj);
                            ((InterfaceC53425d2) obj).mo6437f();
                        }
                        if (obj instanceof InterfaceC53452j) {
                            if (abstractC1790y0 == null || !abstractC1790y0.m6294a(obj)) {
                                ((InterfaceC53452j) obj).mo13929e();
                            } else {
                                ((InterfaceC53452j) obj).mo13928b();
                            }
                        }
                    }
                    Unit unit = Unit.f159932a;
                    C53446h3.f214163a.m167444b(objM167443a);
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            if (this.remembering.isEmpty()) {
                return;
            }
            objM167443a = C53446h3.f214163a.m167443a("Compose:onRemembered");
            try {
                List<InterfaceC53425d2> list = this.remembering;
                int size2 = list.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    InterfaceC53425d2 interfaceC53425d2 = list.get(i14);
                    this.abandoning.remove(interfaceC53425d2);
                    interfaceC53425d2.mo6433b();
                }
                Unit unit2 = Unit.f159932a;
                C53446h3.f214163a.m167444b(objM167443a);
            } finally {
                C53446h3.f214163a.m167444b(objM167443a);
            }
        }

        /* renamed from: h */
        public final void m12362h() {
            if (this.sideEffects.isEmpty()) {
                return;
            }
            Object objM167443a = C53446h3.f214163a.m167443a("Compose:sideeffects");
            try {
                List<Function0<Unit>> list = this.sideEffects;
                int size = list.size();
                for (int i14 = 0; i14 < size; i14++) {
                    list.get(i14).invoke();
                }
                this.sideEffects.clear();
                Unit unit = Unit.f159932a;
                C53446h3.f214163a.m167444b(objM167443a);
            } catch (Throwable th4) {
                C53446h3.f214163a.m167444b(objM167443a);
                throw th4;
            }
        }

        /* renamed from: i */
        public final void m12363i(int endRelativeOrder) {
            if (this.pending.isEmpty()) {
                return;
            }
            int i14 = 0;
            int i15 = 0;
            List listM123533t = null;
            C1747d0 c1747d0 = null;
            C1747d0 c1747d02 = null;
            while (i15 < this.afters.get_size()) {
                if (endRelativeOrder <= this.afters.m6150a(i15)) {
                    Object objRemove = this.pending.remove(i15);
                    int iM6029n = this.afters.m6029n(i15);
                    int iM6029n2 = this.priorities.m6029n(i15);
                    if (listM123533t == null) {
                        listM123533t = C41063f.m123533t(objRemove);
                        c1747d02 = new C1747d0(0, 1, null);
                        c1747d02.m6024i(iM6029n);
                        c1747d0 = new C1747d0(0, 1, null);
                        c1747d0.m6024i(iM6029n2);
                    } else {
                        Intrinsics.m123813h(c1747d0, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        Intrinsics.m123813h(c1747d02, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        listM123533t.add(objRemove);
                        c1747d02.m6024i(iM6029n);
                        c1747d0.m6024i(iM6029n2);
                    }
                } else {
                    i15++;
                }
            }
            if (listM123533t != null) {
                Intrinsics.m123813h(c1747d0, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                Intrinsics.m123813h(c1747d02, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int size = listM123533t.size() - 1;
                while (i14 < size) {
                    int i16 = i14 + 1;
                    int size2 = listM123533t.size();
                    for (int i17 = i16; i17 < size2; i17++) {
                        int iM6150a = c1747d02.m6150a(i14);
                        int iM6150a2 = c1747d02.m6150a(i17);
                        if (iM6150a < iM6150a2 || (iM6150a2 == iM6150a && c1747d0.m6150a(i14) < c1747d0.m6150a(i17))) {
                            C53470n.m167567g(listM123533t, i14, i17);
                            C53470n.m167566f(c1747d0, i14, i17);
                            C53470n.m167566f(c1747d02, i14, i17);
                        }
                    }
                    i14 = i16;
                }
                this.leaving.addAll(listM123533t);
            }
        }

        /* renamed from: j */
        public final void m12364j(Object instance, int endRelativeOrder, int priority, int endRelativeAfter) {
            m12363i(endRelativeOrder);
            if (endRelativeAfter < 0 || endRelativeAfter >= endRelativeOrder) {
                this.leaving.add(instance);
                return;
            }
            this.pending.add(instance);
            this.priorities.m6024i(priority);
            this.afters.m6024i(endRelativeAfter);
        }
    }

    public CompositionImpl(@NotNull AbstractC3050c abstractC3050c, @NotNull InterfaceC53427e<?> interfaceC53427e, CoroutineContext coroutineContext) {
        this.parent = abstractC3050c;
        this.applier = interfaceC53427e;
        DefaultConstructorMarker defaultConstructorMarker = null;
        this.pendingModifications = new AtomicReference<>(null);
        this.lock = new Object();
        int i14 = 0;
        int i15 = 1;
        Set<InterfaceC53425d2> setM6189l = new C1770o0(i14, i15, defaultConstructorMarker).m6189l();
        this.abandonSet = setM6189l;
        C3056i c3056i = new C3056i();
        if (abstractC3050c.mo12293d()) {
            c3056i.m12624o();
        }
        if (abstractC3050c.getCollectingSourceInformation()) {
            c3056i.m12625p();
        }
        this.slotTable = c3056i;
        this.observations = new C59142f<>();
        this.invalidatedScopes = new C1770o0<>(i14, i15, defaultConstructorMarker);
        this.conditionallyInvalidatedScopes = new C1770o0<>(i14, i15, defaultConstructorMarker);
        this.derivedStates = new C59142f<>();
        C56446a c56446a = new C56446a();
        this.changes = c56446a;
        C56446a c56446a2 = new C56446a();
        this.lateChanges = c56446a2;
        this.observationsProcessed = new C59142f<>();
        this.invalidations = new C59142f<>();
        this.observerHolder = new C53494t(null, false, 3, null);
        ComposerImpl composerImpl = new ComposerImpl(interfaceC53427e, abstractC3050c, c3056i, setM6189l, c56446a, c56446a2, this);
        abstractC3050c.mo12305p(composerImpl);
        this.composer = composerImpl;
        this._recomposeContext = coroutineContext;
        this.isRoot = abstractC3050c instanceof Recomposer;
        this.composable = C53442h.f214156a.m167433a();
    }

    /* renamed from: A */
    public final void m12318A(Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        if (this.disposed) {
            C53476o1.m167580b("The composition is disposed");
        }
        this.composable = content;
        this.parent.mo12290a(this, content);
    }

    /* renamed from: B */
    public final void m12319B() {
        Object andSet = this.pendingModifications.getAndSet(C53470n.f214201a);
        if (andSet != null) {
            if (Intrinsics.m123810e(andSet, C53470n.f214201a)) {
                C3049b.m12492t("pending composition has not been applied");
                throw new KotlinNothingValueException();
            }
            if (andSet instanceof Set) {
                m12352x((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                C3049b.m12492t("corrupt pendingModifications drain: " + this.pendingModifications);
                throw new KotlinNothingValueException();
            }
            for (Set<? extends Object> set : (Set[]) andSet) {
                m12352x(set, true);
            }
        }
    }

    /* renamed from: C */
    public final void m12320C() {
        Object andSet = this.pendingModifications.getAndSet(null);
        if (Intrinsics.m123810e(andSet, C53470n.f214201a)) {
            return;
        }
        if (andSet instanceof Set) {
            m12352x((Set) andSet, false);
            return;
        }
        if (andSet instanceof Object[]) {
            for (Set<? extends Object> set : (Set[]) andSet) {
                m12352x(set, false);
            }
            return;
        }
        if (andSet == null) {
            C3049b.m12492t("calling recordModificationsOf and applyChanges concurrently is not supported");
            throw new KotlinNothingValueException();
        }
        C3049b.m12492t("corrupt pendingModifications drain: " + this.pendingModifications);
        throw new KotlinNothingValueException();
    }

    /* renamed from: D */
    public final boolean m12321D() {
        return this.composer.m12186H0();
    }

    @NotNull
    /* renamed from: E, reason: from getter */
    public final C53494t getObserverHolder() {
        return this.observerHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ad A[Catch: all -> 0x001e, EDGE_INSN: B:65:0x00ad->B:50:0x00ad BREAK  A[LOOP:0: B:32:0x0064->B:46:0x00a5], EDGE_INSN: B:66:0x00ad->B:50:0x00ad BREAK  A[LOOP:0: B:32:0x0064->B:46:0x00a5], TRY_LEAVE, TryCatch #0 {all -> 0x001e, blocks: (B:4:0x000b, B:6:0x0010, B:14:0x0023, B:16:0x0029, B:19:0x002d, B:21:0x0032, B:22:0x003b, B:24:0x003f, B:25:0x0048, B:27:0x0054, B:29:0x0058, B:32:0x0064, B:34:0x0074, B:36:0x0080, B:38:0x008a, B:42:0x0099, B:46:0x00a5, B:47:0x00a8, B:50:0x00ad), top: B:63:0x000b }] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.EnumC53475o0 m12323F(androidx.compose.runtime.C3054g r21, kotlin.C53417c r22, java.lang.Object r23) {
        /*
            Method dump skipped, instructions count: 205
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.m12323F(androidx.compose.runtime.g, n0.c, java.lang.Object):n0.o0");
    }

    /* renamed from: G */
    public final void m12324G(Object value) {
        Object objM6268c = this.observations.m185103d().m6268c(value);
        if (objM6268c == null) {
            return;
        }
        if (!(objM6268c instanceof C1770o0)) {
            C3054g c3054g = (C3054g) objM6268c;
            if (c3054g.m12550s(value) == EnumC53475o0.IMMINENT) {
                this.observationsProcessed.m185100a(value, c3054g);
                return;
            }
            return;
        }
        C1770o0 c1770o0 = (C1770o0) objM6268c;
        Object[] objArr = c1770o0.elements;
        long[] jArr = c1770o0.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        C3054g c3054g2 = (C3054g) objArr[(i14 << 3) + i16];
                        if (c3054g2.m12550s(value) == EnumC53475o0.IMMINENT) {
                            this.observationsProcessed.m185100a(value, c3054g2);
                        }
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* renamed from: H */
    public final InterfaceC86425c m12325H() {
        C53494t c53494t = this.observerHolder;
        if (c53494t.getRoot()) {
            c53494t.m167636a();
            return null;
        }
        C53494t c53494tMo12299j = this.parent.getObserverHolder();
        if (c53494tMo12299j != null) {
            c53494tMo12299j.m167636a();
        }
        c53494t.m167636a();
        if (!Intrinsics.m123810e(null, null)) {
            c53494t.m167638c(null);
        }
        return null;
    }

    /* renamed from: I */
    public final void m12326I(@NotNull InterfaceC3052e<?> state) {
        if (this.observations.m185102c(state)) {
            return;
        }
        this.derivedStates.m185106g(state);
    }

    /* renamed from: J */
    public final void m12327J(@NotNull Object instance, @NotNull C3054g scope) {
        this.observations.m185105f(instance, scope);
    }

    /* renamed from: K */
    public final C59142f<C3054g, Object> m12328K() {
        C59142f<C3054g, Object> c59142f = this.invalidations;
        this.invalidations = new C59142f<>();
        return c59142f;
    }

    /* renamed from: L */
    public final boolean m12329L(C3054g scope, Object instance) {
        return mo12346q() && this.composer.m12276v1(scope, instance);
    }

    @Override // kotlin.InterfaceC53514y, kotlin.InterfaceC53516y1
    /* renamed from: a */
    public void mo12330a(@NotNull Object value) {
        C3054g c3054gM12190J0;
        int i14;
        int i15;
        int i16;
        if (m12321D() || (c3054gM12190J0 = this.composer.m12190J0()) == null) {
            return;
        }
        int i17 = 1;
        c3054gM12190J0.m12533H(true);
        if (c3054gM12190J0.m12554w(value)) {
            return;
        }
        if (value instanceof AbstractC84449h0) {
            ((AbstractC84449h0) value).m280463recordReadInh_f27i8$runtime_release(C84446g.m265738a(1));
        }
        this.observations.m185100a(value, c3054gM12190J0);
        if (value instanceof InterfaceC3052e) {
            InterfaceC3052e<?> interfaceC3052e = (InterfaceC3052e) value;
            InterfaceC3052e.a<?> aVarMo12502z = interfaceC3052e.mo12502z();
            this.derivedStates.m185106g(value);
            AbstractC1774q0<InterfaceC84447g0> abstractC1774q0Mo12505b = aVarMo12502z.mo12505b();
            Object[] objArr = abstractC1774q0Mo12505b.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String;
            long[] jArr = abstractC1774q0Mo12505b.metadata;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i18 = 0;
                while (true) {
                    long j14 = jArr[i18];
                    if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i19 = 8;
                        int i24 = 8 - ((~(i18 - length)) >>> 31);
                        int i25 = 0;
                        while (i25 < i24) {
                            if ((j14 & 255) < 128) {
                                i15 = i17;
                                InterfaceC84447g0 interfaceC84447g0 = (InterfaceC84447g0) objArr[(i18 << 3) + i25];
                                if (interfaceC84447g0 instanceof AbstractC84449h0) {
                                    i16 = i19;
                                    ((AbstractC84449h0) interfaceC84447g0).m280463recordReadInh_f27i8$runtime_release(C84446g.m265738a(i15));
                                } else {
                                    i16 = i19;
                                }
                                this.derivedStates.m185100a(interfaceC84447g0, value);
                            } else {
                                i15 = i17;
                                i16 = i19;
                            }
                            j14 >>= i16;
                            i25++;
                            i17 = i15;
                            i19 = i16;
                        }
                        i14 = i17;
                        if (i24 != i19) {
                            break;
                        }
                    } else {
                        i14 = i17;
                    }
                    if (i18 == length) {
                        break;
                    }
                    i18++;
                    i17 = i14;
                }
            }
            c3054gM12190J0.m12553v(interfaceC3052e, aVarMo12502z.mo12504a());
        }
    }

    @Override // kotlin.InterfaceC53462l
    /* renamed from: b */
    public void mo12331b(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        m12318A(content);
    }

    @Override // kotlin.InterfaceC53516y1
    /* renamed from: c */
    public void mo12332c(@NotNull C3054g scope) {
        this.pendingInvalidScopes = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0050, code lost:
    
        return true;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    @Override // kotlin.InterfaceC53514y
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean mo12333d(@org.jetbrains.annotations.NotNull java.util.Set<? extends java.lang.Object> r15) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof p500p0.C59140d
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L5c
            p0.d r15 = (p500p0.C59140d) r15
            androidx.collection.y0 r15 = r15.m185097b()
            java.lang.Object[] r0 = r15.elements
            long[] r15 = r15.metadata
            int r3 = r15.length
            int r3 = r3 + (-2)
            if (r3 < 0) goto L7d
            r4 = r1
        L16:
            r5 = r15[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L57
            int r7 = r4 - r3
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r1
        L30:
            if (r9 >= r7) goto L55
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.32E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L51
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r0[r10]
            p0.f<java.lang.Object, androidx.compose.runtime.g> r11 = r14.observations
            boolean r11 = r11.m185102c(r10)
            if (r11 != 0) goto L50
            p0.f<java.lang.Object, androidx.compose.runtime.e<?>> r11 = r14.derivedStates
            boolean r10 = r11.m185102c(r10)
            if (r10 == 0) goto L51
        L50:
            return r2
        L51:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L30
        L55:
            if (r7 != r8) goto L7d
        L57:
            if (r4 == r3) goto L7d
            int r4 = r4 + 1
            goto L16
        L5c:
            java.lang.Iterable r15 = (java.lang.Iterable) r15
            java.util.Iterator r15 = r15.iterator()
        L62:
            boolean r0 = r15.hasNext()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r15.next()
            p0.f<java.lang.Object, androidx.compose.runtime.g> r3 = r14.observations
            boolean r3 = r3.m185102c(r0)
            if (r3 != 0) goto L7c
            p0.f<java.lang.Object, androidx.compose.runtime.e<?>> r3 = r14.derivedStates
            boolean r0 = r3.m185102c(r0)
            if (r0 == 0) goto L62
        L7c:
            return r2
        L7d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.mo12333d(java.util.Set):boolean");
    }

    @Override // kotlin.InterfaceC53435f2
    public void deactivate() {
        synchronized (this.lock) {
            try {
                boolean z14 = this.slotTable.getGroupsSize() > 0;
                if (z14 || !this.abandonSet.isEmpty()) {
                    C53446h3 c53446h3 = C53446h3.f214163a;
                    Object objM167443a = c53446h3.m167443a("Compose:deactivate");
                    try {
                        C3024a c3024a = new C3024a(this.abandonSet);
                        if (z14) {
                            this.applier.onBeginChanges();
                            SlotWriter slotWriterM12614F = this.slotTable.m12614F();
                            try {
                                C3049b.m12493u(slotWriterM12614F, c3024a);
                                Unit unit = Unit.f159932a;
                                slotWriterM12614F.m12682L(true);
                                this.applier.onEndChanges();
                                c3024a.m12361g();
                            } catch (Throwable th4) {
                                slotWriterM12614F.m12682L(false);
                                throw th4;
                            }
                        }
                        c3024a.m12360f();
                        Unit unit2 = Unit.f159932a;
                        c53446h3.m167444b(objM167443a);
                    } catch (Throwable th5) {
                        C53446h3.f214163a.m167444b(objM167443a);
                        throw th5;
                    }
                }
                this.observations.m185101b();
                this.derivedStates.m185101b();
                this.invalidations.m185101b();
                this.changes.m175825a();
                this.lateChanges.m175825a();
                this.composer.m12272u0();
                Unit unit3 = Unit.f159932a;
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    @Override // kotlin.InterfaceC53462l
    public void dispose() {
        synchronized (this.lock) {
            try {
                if (this.composer.getIsComposing()) {
                    C53476o1.m167580b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
                }
                if (!this.disposed) {
                    this.disposed = true;
                    this.composable = C53442h.f214156a.m167434b();
                    C56446a c56446aM12192K0 = this.composer.getDeferredChanges();
                    if (c56446aM12192K0 != null) {
                        m12353y(c56446aM12192K0);
                    }
                    boolean z14 = this.slotTable.getGroupsSize() > 0;
                    if (z14 || !this.abandonSet.isEmpty()) {
                        C3024a c3024a = new C3024a(this.abandonSet);
                        if (z14) {
                            this.applier.onBeginChanges();
                            SlotWriter slotWriterM12614F = this.slotTable.m12614F();
                            try {
                                C3049b.m12466M(slotWriterM12614F, c3024a);
                                Unit unit = Unit.f159932a;
                                slotWriterM12614F.m12682L(true);
                                this.applier.clear();
                                this.applier.onEndChanges();
                                c3024a.m12361g();
                            } catch (Throwable th4) {
                                slotWriterM12614F.m12682L(false);
                                throw th4;
                            }
                        }
                        c3024a.m12360f();
                    }
                    this.composer.m12275v0();
                }
                Unit unit2 = Unit.f159932a;
            } catch (Throwable th5) {
                throw th5;
            }
        }
        this.parent.mo12309t(this);
    }

    @Override // kotlin.InterfaceC53435f2
    /* renamed from: e */
    public void mo12334e(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        this.composer.m12270t1();
        m12318A(content);
        this.composer.m12167A0();
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: f */
    public void mo12335f() {
        synchronized (this.lock) {
            try {
                this.composer.m12248m0();
                if (!this.abandonSet.isEmpty()) {
                    new C3024a(this.abandonSet).m12360f();
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                try {
                    try {
                        if (!this.abandonSet.isEmpty()) {
                            new C3024a(this.abandonSet).m12360f();
                        }
                        throw th4;
                    } catch (Exception e14) {
                        this.mo12349t();
                        throw e14;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: g */
    public <R> R mo12336g(InterfaceC53514y to4, int groupIndex, @NotNull Function0<? extends R> block) {
        if (to4 == null || Intrinsics.m123810e(to4, this) || groupIndex < 0) {
            return block.invoke();
        }
        this.invalidationDelegate = (CompositionImpl) to4;
        this.invalidationDelegateGroup = groupIndex;
        try {
            return block.invoke();
        } finally {
            this.invalidationDelegate = null;
            this.invalidationDelegateGroup = 0;
        }
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: h */
    public void mo12337h(@NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        try {
            synchronized (this.lock) {
                m12319B();
                C59142f<C3054g, Object> c59142fM12328K = m12328K();
                try {
                    m12325H();
                    this.composer.m12257p0(c59142fM12328K, content);
                } catch (Exception e14) {
                    this.invalidations = c59142fM12328K;
                    throw e14;
                }
            }
        } finally {
        }
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: i */
    public void mo12338i() {
        synchronized (this.lock) {
            try {
                if (this.lateChanges.m175828d()) {
                    m12353y(this.lateChanges);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                try {
                    try {
                        if (!this.abandonSet.isEmpty()) {
                            new C3024a(this.abandonSet).m12360f();
                        }
                        throw th4;
                    } catch (Exception e14) {
                        this.mo12349t();
                        throw e14;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    @Override // kotlin.InterfaceC53462l
    /* renamed from: isDisposed, reason: from getter */
    public boolean getDisposed() {
        return this.disposed;
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: j */
    public void mo12339j(@NotNull C53414b1 state) {
        C3024a c3024a = new C3024a(this.abandonSet);
        SlotWriter slotWriterM12614F = state.getSlotTable().m12614F();
        try {
            C3049b.m12466M(slotWriterM12614F, c3024a);
            Unit unit = Unit.f159932a;
            slotWriterM12614F.m12682L(true);
            c3024a.m12361g();
        } catch (Throwable th4) {
            slotWriterM12614F.m12682L(false);
            throw th4;
        }
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: k */
    public void mo12340k(@NotNull List<Pair<C53419c1, C53419c1>> references) {
        int size = references.size();
        boolean z14 = false;
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                z14 = true;
                break;
            } else if (!Intrinsics.m123810e(references.get(i14).m122970e().getComposition(), this)) {
                break;
            } else {
                i14++;
            }
        }
        C3049b.m12470Q(z14);
        try {
            this.composer.m12202P0(references);
            Unit unit = Unit.f159932a;
        } finally {
        }
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: l */
    public boolean mo12341l() {
        boolean zM12222Z0;
        synchronized (this.lock) {
            try {
                m12319B();
                try {
                    C59142f<C3054g, Object> c59142fM12328K = m12328K();
                    try {
                        m12325H();
                        zM12222Z0 = this.composer.m12222Z0(c59142fM12328K);
                        if (!zM12222Z0) {
                            m12320C();
                        }
                    } catch (Exception e14) {
                        this.invalidations = c59142fM12328K;
                        throw e14;
                    }
                } finally {
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return zM12222Z0;
    }

    @Override // kotlin.InterfaceC53516y1
    @NotNull
    /* renamed from: m */
    public EnumC53475o0 mo12342m(@NotNull C3054g scope, Object instance) {
        CompositionImpl compositionImpl;
        if (scope.m12542k()) {
            scope.m12528C(true);
        }
        C53417c c53417cM12540i = scope.getAnchor();
        if (c53417cM12540i == null || !c53417cM12540i.m167374b()) {
            return EnumC53475o0.IGNORED;
        }
        if (this.slotTable.m12615G(c53417cM12540i)) {
            return !scope.m12541j() ? EnumC53475o0.IGNORED : m12323F(scope, c53417cM12540i, instance);
        }
        synchronized (this.lock) {
            compositionImpl = this.invalidationDelegate;
        }
        return (compositionImpl == null || !compositionImpl.m12329L(scope, instance)) ? EnumC53475o0.IGNORED : EnumC53475o0.IMMINENT;
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: n */
    public void mo12343n(@NotNull Function0<Unit> block) {
        this.composer.m12218X0(block);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r2v6, types: [java.util.Set[]] */
    @Override // kotlin.InterfaceC53514y
    /* renamed from: o */
    public void mo12344o(@NotNull Set<? extends Object> values) {
        Object obj;
        Set<? extends Object> setM123139C;
        do {
            obj = this.pendingModifications.get();
            if (obj == null ? true : Intrinsics.m123810e(obj, C53470n.f214201a)) {
                setM123139C = values;
            } else if (obj instanceof Set) {
                setM123139C = new Set[]{obj, values};
            } else {
                if (!(obj instanceof Object[])) {
                    throw new IllegalStateException(("corrupt pendingModifications: " + this.pendingModifications).toString());
                }
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.collections.Set<kotlin.Any>>");
                setM123139C = ArraysKt___ArraysJvmKt.m123139C((Set[]) obj, values);
            }
        } while (!C76896e1.m240924a(this.pendingModifications, obj, setM123139C));
        if (obj == null) {
            synchronized (this.lock) {
                m12320C();
                Unit unit = Unit.f159932a;
            }
        }
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: p */
    public void mo12345p() {
        synchronized (this.lock) {
            try {
                m12353y(this.changes);
                m12320C();
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                try {
                    try {
                        if (!this.abandonSet.isEmpty()) {
                            new C3024a(this.abandonSet).m12360f();
                        }
                        throw th4;
                    } catch (Exception e14) {
                        this.mo12349t();
                        throw e14;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
        }
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: q */
    public boolean mo12346q() {
        return this.composer.getIsComposing();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    @Override // kotlin.InterfaceC53514y
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo12347r(@org.jetbrains.annotations.NotNull java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.lock
            monitor-enter(r0)
            r14.m12324G(r15)     // Catch: java.lang.Throwable -> L53
            p0.f<java.lang.Object, androidx.compose.runtime.e<?>> r1 = r14.derivedStates     // Catch: java.lang.Throwable -> L53
            androidx.collection.n0 r1 = r1.m185103d()     // Catch: java.lang.Throwable -> L53
            java.lang.Object r15 = r1.m6268c(r15)     // Catch: java.lang.Throwable -> L53
            if (r15 == 0) goto L65
            boolean r1 = r15 instanceof androidx.collection.C1770o0     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L60
            androidx.collection.o0 r15 = (androidx.collection.C1770o0) r15     // Catch: java.lang.Throwable -> L53
            java.lang.Object[] r1 = r15.elements     // Catch: java.lang.Throwable -> L53
            long[] r15 = r15.metadata     // Catch: java.lang.Throwable -> L53
            int r2 = r15.length     // Catch: java.lang.Throwable -> L53
            int r2 = r2 + (-2)
            if (r2 < 0) goto L65
            r3 = 0
            r4 = r3
        L23:
            r5 = r15[r4]     // Catch: java.lang.Throwable -> L53
            long r7 = ~r5     // Catch: java.lang.Throwable -> L53
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L5b
            int r7 = r4 - r2
            int r7 = ~r7     // Catch: java.lang.Throwable -> L53
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L3d:
            if (r9 >= r7) goto L59
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.32E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L55
            int r10 = r4 << 3
            int r10 = r10 + r9
            r10 = r1[r10]     // Catch: java.lang.Throwable -> L53
            androidx.compose.runtime.e r10 = (androidx.compose.runtime.InterfaceC3052e) r10     // Catch: java.lang.Throwable -> L53
            r14.m12324G(r10)     // Catch: java.lang.Throwable -> L53
            goto L55
        L53:
            r14 = move-exception
            goto L69
        L55:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L3d
        L59:
            if (r7 != r8) goto L65
        L5b:
            if (r4 == r2) goto L65
            int r4 = r4 + 1
            goto L23
        L60:
            androidx.compose.runtime.e r15 = (androidx.compose.runtime.InterfaceC3052e) r15     // Catch: java.lang.Throwable -> L53
            r14.m12324G(r15)     // Catch: java.lang.Throwable -> L53
        L65:
            kotlin.Unit r14 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> L53
            monitor-exit(r0)
            return
        L69:
            monitor-exit(r0)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.mo12347r(java.lang.Object):void");
    }

    @Override // kotlin.InterfaceC53462l
    /* renamed from: s */
    public boolean mo12348s() {
        boolean z14;
        synchronized (this.lock) {
            z14 = this.invalidations.m185104e() > 0;
        }
        return z14;
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: t */
    public void mo12349t() {
        this.pendingModifications.set(null);
        this.changes.m175825a();
        this.lateChanges.m175825a();
        if (this.abandonSet.isEmpty()) {
            return;
        }
        new C3024a(this.abandonSet).m12360f();
    }

    @Override // kotlin.InterfaceC53514y
    /* renamed from: u */
    public void mo12350u() {
        synchronized (this.lock) {
            try {
                for (Object obj : this.slotTable.getSlots()) {
                    C3054g c3054g = obj instanceof C3054g ? (C3054g) obj : null;
                    if (c3054g != null) {
                        c3054g.invalidate();
                    }
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: w */
    public final void m12351w(Object value, boolean forgetConditionalScopes) {
        Object objM6268c = this.observations.m185103d().m6268c(value);
        if (objM6268c == null) {
            return;
        }
        if (!(objM6268c instanceof C1770o0)) {
            C3054g c3054g = (C3054g) objM6268c;
            if (this.observationsProcessed.m185105f(value, c3054g) || c3054g.m12550s(value) == EnumC53475o0.IGNORED) {
                return;
            }
            if (!c3054g.m12551t() || forgetConditionalScopes) {
                this.invalidatedScopes.m6185h(c3054g);
                return;
            } else {
                this.conditionallyInvalidatedScopes.m6185h(c3054g);
                return;
            }
        }
        C1770o0 c1770o0 = (C1770o0) objM6268c;
        Object[] objArr = c1770o0.elements;
        long[] jArr = c1770o0.metadata;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i14 = 0;
        while (true) {
            long j14 = jArr[i14];
            if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i15 = 8 - ((~(i14 - length)) >>> 31);
                for (int i16 = 0; i16 < i15; i16++) {
                    if ((255 & j14) < 128) {
                        C3054g c3054g2 = (C3054g) objArr[(i14 << 3) + i16];
                        if (!this.observationsProcessed.m185105f(value, c3054g2) && c3054g2.m12550s(value) != EnumC53475o0.IGNORED) {
                            if (!c3054g2.m12551t() || forgetConditionalScopes) {
                                this.invalidatedScopes.m6185h(c3054g2);
                            } else {
                                this.conditionallyInvalidatedScopes.m6185h(c3054g2);
                            }
                        }
                    }
                    j14 >>= 8;
                }
                if (i15 != 8) {
                    return;
                }
            }
            if (i14 == length) {
                return;
            } else {
                i14++;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017e A[EDGE_INSN: B:70:0x017e->B:219:0x0117 BREAK  A[LOOP:13: B:60:0x014c->B:71:0x0180]] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m12352x(java.util.Set<? extends java.lang.Object> r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 941
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.CompositionImpl.m12352x(java.util.Set, boolean):void");
    }

    /* renamed from: y */
    public final void m12353y(C56446a changes) throws Throwable {
        C3024a c3024a;
        long[] jArr;
        int i14;
        C3024a c3024a2;
        long[] jArr2;
        long j14;
        char c14;
        long j15;
        int i15;
        boolean zM6297d;
        C3024a c3024a3;
        C3024a c3024a4 = new C3024a(this.abandonSet);
        try {
            if (changes.m175827c()) {
                if (this.lateChanges.m175827c()) {
                    c3024a4.m12360f();
                    return;
                }
                return;
            }
            try {
                C53446h3 c53446h3 = C53446h3.f214163a;
                Object objM167443a = c53446h3.m167443a("Compose:applyChanges");
                try {
                    this.applier.onBeginChanges();
                    SlotWriter slotWriterM12614F = this.slotTable.m12614F();
                    int i16 = 0;
                    try {
                        changes.m175826b(this.applier, slotWriterM12614F, c3024a4);
                        Unit unit = Unit.f159932a;
                        slotWriterM12614F.m12682L(true);
                        this.applier.onEndChanges();
                        c53446h3.m167444b(objM167443a);
                        c3024a4.m12361g();
                        c3024a4.m12362h();
                        if (this.pendingInvalidScopes) {
                            Object objM167443a2 = c53446h3.m167443a("Compose:unobserve");
                            try {
                                this.pendingInvalidScopes = false;
                                C1768n0<Object, Object> c1768n0M185103d = this.observations.m185103d();
                                long[] jArr3 = c1768n0M185103d.metadata;
                                int length = jArr3.length - 2;
                                if (length >= 0) {
                                    int i17 = 0;
                                    while (true) {
                                        long j16 = jArr3[i17];
                                        char c15 = 7;
                                        long j17 = -9187201950435737472L;
                                        if ((((~j16) << 7) & j16 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i18 = 8;
                                            int i19 = 8 - ((~(i17 - length)) >>> 31);
                                            int i24 = i16;
                                            while (i24 < i19) {
                                                if ((j16 & 255) < 128) {
                                                    c14 = c15;
                                                    int i25 = (i17 << 3) + i24;
                                                    j15 = j17;
                                                    Object obj = c1768n0M185103d.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[i25];
                                                    Object obj2 = c1768n0M185103d.values[i25];
                                                    if (obj2 instanceof C1770o0) {
                                                        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                                        C1770o0 c1770o0 = (C1770o0) obj2;
                                                        Object[] objArr = c1770o0.elements;
                                                        long[] jArr4 = c1770o0.metadata;
                                                        int i26 = i18;
                                                        int length2 = jArr4.length - 2;
                                                        i14 = i24;
                                                        if (length2 >= 0) {
                                                            jArr2 = jArr3;
                                                            int i27 = 0;
                                                            while (true) {
                                                                long j18 = jArr4[i27];
                                                                j14 = j16;
                                                                if ((((~j18) << c14) & j18 & j15) != j15) {
                                                                    int i28 = 8 - ((~(i27 - length2)) >>> 31);
                                                                    int i29 = 0;
                                                                    while (i29 < i28) {
                                                                        if ((j18 & 255) < 128) {
                                                                            c3024a3 = c3024a4;
                                                                            int i34 = (i27 << 3) + i29;
                                                                            try {
                                                                                if (!((C3054g) objArr[i34]).m12549r()) {
                                                                                    c1770o0.m6202y(i34);
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                C53446h3.f214163a.m167444b(objM167443a2);
                                                                                throw th;
                                                                            }
                                                                        } else {
                                                                            c3024a3 = c3024a4;
                                                                        }
                                                                        j18 >>= i26;
                                                                        i29++;
                                                                        c3024a4 = c3024a3;
                                                                    }
                                                                    c3024a2 = c3024a4;
                                                                    if (i28 != i26) {
                                                                        break;
                                                                    }
                                                                } else {
                                                                    c3024a2 = c3024a4;
                                                                }
                                                                if (i27 == length2) {
                                                                    break;
                                                                }
                                                                i27++;
                                                                j16 = j14;
                                                                c3024a4 = c3024a2;
                                                                i26 = 8;
                                                            }
                                                        } else {
                                                            c3024a2 = c3024a4;
                                                            jArr2 = jArr3;
                                                            j14 = j16;
                                                        }
                                                        zM6297d = c1770o0.m6297d();
                                                    } else {
                                                        i14 = i24;
                                                        c3024a2 = c3024a4;
                                                        jArr2 = jArr3;
                                                        j14 = j16;
                                                        Intrinsics.m123813h(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                                        zM6297d = !((C3054g) obj2).m12549r();
                                                    }
                                                    if (zM6297d) {
                                                        c1768n0M185103d.m6175q(i25);
                                                    }
                                                    i15 = 8;
                                                } else {
                                                    i14 = i24;
                                                    c3024a2 = c3024a4;
                                                    jArr2 = jArr3;
                                                    j14 = j16;
                                                    c14 = c15;
                                                    j15 = j17;
                                                    i15 = i18;
                                                }
                                                j16 = j14 >> i15;
                                                i24 = i14 + 1;
                                                i18 = i15;
                                                c15 = c14;
                                                j17 = j15;
                                                jArr3 = jArr2;
                                                c3024a4 = c3024a2;
                                            }
                                            c3024a = c3024a4;
                                            jArr = jArr3;
                                            if (i19 != i18) {
                                                break;
                                            }
                                        } else {
                                            c3024a = c3024a4;
                                            jArr = jArr3;
                                        }
                                        if (i17 == length) {
                                            break;
                                        }
                                        i17++;
                                        jArr3 = jArr;
                                        c3024a4 = c3024a;
                                        i16 = 0;
                                    }
                                } else {
                                    c3024a = c3024a4;
                                }
                                m12354z();
                                Unit unit2 = Unit.f159932a;
                                C53446h3.f214163a.m167444b(objM167443a2);
                            } catch (Throwable th5) {
                                th = th5;
                            }
                        } else {
                            c3024a = c3024a4;
                        }
                        if (this.lateChanges.m175827c()) {
                            c3024a.m12360f();
                        }
                    } catch (Throwable th6) {
                        try {
                            slotWriterM12614F.m12682L(false);
                            throw th6;
                        } catch (Throwable th7) {
                            th = th7;
                            C53446h3.f214163a.m167444b(objM167443a);
                            throw th;
                        }
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
            } catch (Throwable th9) {
                th = th9;
                if (this.lateChanges.m175827c()) {
                    c3024a4.m12360f();
                }
                throw th;
            }
        } catch (Throwable th10) {
            th = th10;
        }
    }

    /* renamed from: z */
    public final void m12354z() {
        char c14;
        long j14;
        long j15;
        long j16;
        long[] jArr;
        long[] jArr2;
        long j17;
        int i14;
        char c15;
        long j18;
        long j19;
        int i15;
        boolean zM6297d;
        long[] jArr3;
        int i16;
        int i17;
        C1768n0<Object, Object> c1768n0M185103d = this.derivedStates.m185103d();
        long[] jArr4 = c1768n0M185103d.metadata;
        int length = jArr4.length - 2;
        char c16 = 7;
        long j24 = -9187201950435737472L;
        int i18 = 8;
        if (length >= 0) {
            int i19 = 0;
            long j25 = 128;
            while (true) {
                long j26 = jArr4[i19];
                j15 = 255;
                if ((((~j26) << c16) & j26 & j24) != j24) {
                    int i24 = 8 - ((~(i19 - length)) >>> 31);
                    int i25 = 0;
                    while (i25 < i24) {
                        if ((j26 & 255) < j25) {
                            c15 = c16;
                            int i26 = (i19 << 3) + i25;
                            j18 = j24;
                            Object obj = c1768n0M185103d.com.salesforce.marketingcloud.storage.db.i.a.n java.lang.String[i26];
                            Object obj2 = c1768n0M185103d.values[i26];
                            if (obj2 instanceof C1770o0) {
                                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2>");
                                C1770o0 c1770o0 = (C1770o0) obj2;
                                Object[] objArr = c1770o0.elements;
                                long[] jArr5 = c1770o0.metadata;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    j19 = j25;
                                    int i27 = 0;
                                    int i28 = i18;
                                    while (true) {
                                        int i29 = length2;
                                        long j27 = jArr5[i27];
                                        j17 = j26;
                                        if ((((~j27) << c15) & j27 & j18) != j18) {
                                            int i34 = 8 - ((~(i27 - i29)) >>> 31);
                                            int i35 = 0;
                                            while (i35 < i34) {
                                                if ((j27 & 255) < j19) {
                                                    jArr3 = jArr4;
                                                    int i36 = (i27 << 3) + i35;
                                                    i16 = i35;
                                                    i17 = i25;
                                                    if (!this.observations.m185102c((InterfaceC3052e) objArr[i36])) {
                                                        c1770o0.m6202y(i36);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i16 = i35;
                                                    i17 = i25;
                                                }
                                                j27 >>= i28;
                                                i35 = i16 + 1;
                                                i25 = i17;
                                                jArr4 = jArr3;
                                            }
                                            jArr2 = jArr4;
                                            i14 = i25;
                                            if (i34 != i28) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i14 = i25;
                                        }
                                        length2 = i29;
                                        if (i27 == length2) {
                                            break;
                                        }
                                        i27++;
                                        j26 = j17;
                                        i25 = i14;
                                        jArr4 = jArr2;
                                        i28 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    j17 = j26;
                                    i14 = i25;
                                    j19 = j25;
                                }
                                zM6297d = c1770o0.m6297d();
                            } else {
                                jArr2 = jArr4;
                                j17 = j26;
                                i14 = i25;
                                j19 = j25;
                                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type Scope of androidx.compose.runtime.collection.ScopeMap.removeScopeIf$lambda$2");
                                zM6297d = !this.observations.m185102c((InterfaceC3052e) obj2);
                            }
                            if (zM6297d) {
                                c1768n0M185103d.m6175q(i26);
                            }
                            i15 = 8;
                        } else {
                            jArr2 = jArr4;
                            j17 = j26;
                            i14 = i25;
                            c15 = c16;
                            j18 = j24;
                            j19 = j25;
                            i15 = i18;
                        }
                        j26 = j17 >> i15;
                        i25 = i14 + 1;
                        i18 = i15;
                        c16 = c15;
                        j24 = j18;
                        j25 = j19;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    c14 = c16;
                    j14 = j24;
                    j16 = j25;
                    if (i24 != i18) {
                        break;
                    }
                } else {
                    jArr = jArr4;
                    c14 = c16;
                    j14 = j24;
                    j16 = j25;
                }
                if (i19 == length) {
                    break;
                }
                i19++;
                c16 = c14;
                j24 = j14;
                j25 = j16;
                jArr4 = jArr;
                i18 = 8;
            }
        } else {
            c14 = 7;
            j14 = -9187201950435737472L;
            j15 = 255;
            j16 = 128;
        }
        if (!this.conditionallyInvalidatedScopes.m6298e()) {
            return;
        }
        C1770o0<C3054g> c1770o02 = this.conditionallyInvalidatedScopes;
        Object[] objArr2 = c1770o02.elements;
        long[] jArr6 = c1770o02.metadata;
        int length3 = jArr6.length - 2;
        if (length3 < 0) {
            return;
        }
        int i37 = 0;
        while (true) {
            long j28 = jArr6[i37];
            if ((((~j28) << c14) & j28 & j14) != j14) {
                int i38 = 8 - ((~(i37 - length3)) >>> 31);
                for (int i39 = 0; i39 < i38; i39++) {
                    if ((j28 & j15) < j16) {
                        int i44 = (i37 << 3) + i39;
                        if (!((C3054g) objArr2[i44]).m12551t()) {
                            c1770o02.m6202y(i44);
                        }
                    }
                    j28 >>= 8;
                }
                if (i38 != 8) {
                    return;
                }
            }
            if (i37 == length3) {
                return;
            } else {
                i37++;
            }
        }
    }

    public /* synthetic */ CompositionImpl(AbstractC3050c abstractC3050c, InterfaceC53427e interfaceC53427e, CoroutineContext coroutineContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC3050c, interfaceC53427e, (i14 & 4) != 0 ? null : coroutineContext);
    }
}
