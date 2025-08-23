package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ju3.C38171b;
import kotlin.C53423d0;
import kotlin.C53480p1;
import kotlin.C53481p2;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C53515y0;
import kotlin.C76916j1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53439g1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.SnapshotStateList;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.EnumC84111q0;
import xv3.InterfaceC84103o0;

/* compiled from: Transition.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0004;=,'B1\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB#\b\u0011\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\nB\u001b\b\u0010\u0012\u0006\u0010\u000b\u001a\u00028\u0000\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0015H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0000¢\u0006\u0004\b \u0010\u0012J\u000f\u0010!\u001a\u00020\u0010H\u0000¢\u0006\u0004\b!\u0010\u0012J'\u0010$\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\"\u001a\u00028\u00002\u0006\u0010#\u001a\u00020\rH\u0007¢\u0006\u0004\b$\u0010%J\u001b\u0010'\u001a\u00020\u001a2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b'\u0010(J\u001b\u0010)\u001a\u00020\u001a2\n\u0010&\u001a\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b)\u0010(J)\u0010,\u001a\u00020\u001a2\u0018\u0010+\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030*R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b,\u0010-J)\u0010.\u001a\u00020\u00102\u0018\u0010+\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030*R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b.\u0010/J\u0017\u00100\u001a\u00020\u00102\u0006\u0010\"\u001a\u00028\u0000H\u0000¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u00102\u0006\u0010\"\u001a\u00028\u0000H\u0001¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\rH\u0000¢\u0006\u0004\b4\u0010\u001fJ\u000f\u00105\u001a\u00020\u0006H\u0016¢\u0006\u0004\b5\u00106J)\u00109\u001a\u00020\u00102\u0018\u00108\u001a\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u000307R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0000¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00008\u0007¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b,\u0010A\u001a\u0004\bB\u00106R+\u0010\"\u001a\u00028\u00002\u0006\u0010C\u001a\u00028\u00008F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u00101R7\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00000H2\f\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00000H8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b2\u0010D\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR+\u0010Q\u001a\u00020\r2\u0006\u0010C\u001a\u00020\r8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010N\u001a\u0004\bO\u0010\u000f\"\u0004\bP\u0010\u001fR+\u0010U\u001a\u00020\r2\u0006\u0010C\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bR\u0010N\u001a\u0004\bS\u0010\u000f\"\u0004\bT\u0010\u001fR+\u0010[\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\bV\u0010D\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR,\u0010_\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030*R\b\u0012\u0004\u0012\u00028\u00000\u00000\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\u001e\u0010`\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00000\\8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010^R+\u0010d\u001a\u00020\u001a2\u0006\u0010C\u001a\u00020\u001a8G@AX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\ba\u0010D\u001a\u0004\bb\u0010X\"\u0004\bc\u0010ZR\"\u0010g\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\be\u0010T\u001a\u0004\ba\u0010\u000f\"\u0004\bf\u0010\u001fR\u001b\u0010j\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010h\u001a\u0004\bi\u0010\u000fR\u0011\u0010k\u001a\u00028\u00008F¢\u0006\u0006\u001a\u0004\bV\u0010FR\u0011\u0010m\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\bl\u0010XR$\u0010#\u001a\u00020\r2\u0006\u0010n\u001a\u00020\r8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\be\u0010\u000f\"\u0004\bo\u0010\u001fR)\u0010r\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0002\b\u0003\u0012\u0002\b\u00030*R\b\u0012\u0004\u0012\u00028\u00000\u00000p8F¢\u0006\u0006\u001a\u0004\bR\u0010qR\u001a\u0010t\u001a\u00020\u001a8GX\u0087\u0004¢\u0006\f\u0012\u0004\bs\u0010\u0012\u001a\u0004\b]\u0010X¨\u0006u"}, m122960d2 = {"Lv/v1;", "S", "", "Lv/x1;", "transitionState", "parentTransition", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lv/x1;Lv/v1;Ljava/lang/String;)V", "(Lv/x1;Ljava/lang/String;)V", "initialState", "(Ljava/lang/Object;Ljava/lang/String;)V", "", PhoneLaunchActivity.TAG, "()J", "", "D", "()V", "u", "frameTimeNanos", "", "durationScale", "w", "(JF)V", "scaledPlayTimeNanos", "", "scaleToEnd", "x", "(JZ)V", "z", "(J)V", Defaults.ABLY_VERSION_PARAM, "y", "targetState", "playTimeNanos", "E", "(Ljava/lang/Object;Ljava/lang/Object;J)V", "transition", "d", "(Lv/v1;)Z", "C", "Lv/v1$d;", DialogElement.JSON_PROPERTY_ANIMATION, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lv/v1$d;)Z", "B", "(Lv/v1$d;)V", "N", "(Ljava/lang/Object;)V", "e", "(Ljava/lang/Object;Landroidx/compose/runtime/a;I)V", "F", "toString", "()Ljava/lang/String;", "Lv/v1$a;", "deferredAnimation", "A", "(Lv/v1$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/x1;", "b", "Lv/v1;", "getParentTransition", "()Lv/v1;", "Ljava/lang/String;", "j", "<set-?>", "Ln0/i1;", "o", "()Ljava/lang/Object;", "K", "Lv/v1$b;", "m", "()Lv/v1$b;", "I", "(Lv/v1$b;)V", "segment", "Ln0/g1;", "r", "M", "_playTimeNanos", "g", "n", "J", "startTimeNanos", "h", "q", "()Z", "L", "(Z)V", "updateChildrenNeeded", "Ly0/v;", "i", "Ly0/v;", "_animations", "_transitions", "k", "t", "H", "isSeeking", "l", "setLastSeekedTimeNanos$animation_core_release", "lastSeekedTimeNanos", "Ln0/d3;", "p", "totalDurationNanos", "currentState", "s", "isRunning", "value", "G", "", "()Ljava/util/List;", "animations", "getHasInitialValueAnimations$annotations", "hasInitialValueAnimations", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.v1 */
/* loaded from: classes.dex */
public final class C76960v1<S> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC76966x1<S> transitionState;

    /* renamed from: b, reason: from kotlin metadata */
    public final C76960v1<?> parentTransition;

    /* renamed from: c, reason: from kotlin metadata */
    public final String label;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 targetState;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 segment;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53439g1 _playTimeNanos;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53439g1 startTimeNanos;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 updateChildrenNeeded;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<C76960v1<S>.d<?, ?>> _animations;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateList<C76960v1<?>> _transitions;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isSeeking;

    /* renamed from: l, reason: from kotlin metadata */
    public long lastSeekedTimeNanos;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 totalDurationNanos;

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\u00020\u0004:\u0001\u0015B%\b\u0000\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ[\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u00142#\u0010\u000f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\r0\u000b¢\u0006\u0002\b\u000e2!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00028\u00010\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0000¢\u0006\u0004\b\u0018\u0010\u0019R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R{\u0010(\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"2.\u0010#\u001a*\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010!R\u0018\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0000R\b\u0012\u0004\u0012\u00028\u00000\"8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b\u001d\u0010&\"\u0004\b$\u0010'¨\u0006)"}, m122960d2 = {"Lv/v1$a;", "T", "Lv/q;", "V", "", "Lv/z1;", "typeConverter", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lv/v1;Lv/z1;Ljava/lang/String;)V", "Lkotlin/Function1;", "Lv/v1$b;", "Lv/n0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Ln0/d3;", "", "d", "()V", "Lv/z1;", "getTypeConverter", "()Lv/z1;", "b", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lv/v1$a$a;", "Lv/v1;", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "()Lv/v1$a$a;", "(Lv/v1$a$a;)V", "data", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v.v1$a */
    public final class a<T, V extends AbstractC76942q> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC76972z1<T, V> typeConverter;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final String label;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53449i1 data = C53513x2.m167685f(null, null, 2, null);

        /* compiled from: Transition.kt */
        @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0013\b\u0080\u0004\u0018\u0000*\u0004\b\u0003\u0010\u0001*\b\b\u0004\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00030\u0004Bm\u0012\u001c\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012#\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b\u0012!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\t¢\u0006\u0004\b\u0015\u0010\u0016R-\u0010\u0007\u001a\u0018\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u00040\u0005R\b\u0012\u0004\u0012\u00028\u00000\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR?\u0010\f\u001a\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\t\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00030\n0\b¢\u0006\u0002\b\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R=\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00028\u00030\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u0014\u0010&\u001a\u00028\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lv/v1$a$a;", "T", "Lv/q;", "V", "Ln0/d3;", "Lv/v1$d;", "Lv/v1;", DialogElement.JSON_PROPERTY_ANIMATION, "Lkotlin/Function1;", "Lv/v1$b;", "Lv/n0;", "Lkotlin/ExtensionFunctionType;", "transitionSpec", "Lkotlin/ParameterName;", "name", "state", "targetValueByState", "<init>", "(Lv/v1$a;Lv/v1$d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "segment", "", "A", "(Lv/v1$b;)V", "d", "Lv/v1$d;", "l", "()Lv/v1$d;", "e", "Lkotlin/jvm/functions/Function1;", "s", "()Lkotlin/jvm/functions/Function1;", "y", "(Lkotlin/jvm/functions/Function1;)V", PhoneLaunchActivity.TAG, "m", Defaults.ABLY_VERSION_PARAM, "getValue", "()Ljava/lang/Object;", "value", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v.v1$a$a, reason: collision with other inner class name */
        public final class C90210a<T, V extends AbstractC76942q> implements InterfaceC53426d3<T> {

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final C76960v1<S>.d<T, V> animation;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public Function1<? super b<S>, ? extends InterfaceC76931n0<T>> transitionSpec;

            /* renamed from: f, reason: from kotlin metadata */
            @NotNull
            public Function1<? super S, ? extends T> targetValueByState;

            public C90210a(@NotNull C76960v1<S>.d<T, V> dVar, @NotNull Function1<? super b<S>, ? extends InterfaceC76931n0<T>> function1, @NotNull Function1<? super S, ? extends T> function12) {
                this.animation = dVar;
                this.transitionSpec = function1;
                this.targetValueByState = function12;
            }

            /* renamed from: A */
            public final void m241221A(@NotNull b<S> segment) {
                T tInvoke = this.targetValueByState.invoke(segment.mo6314b());
                if (!C76960v1.this.m241210t()) {
                    this.animation.m241243P(tInvoke, this.transitionSpec.invoke(segment));
                } else {
                    this.animation.m241242O(this.targetValueByState.invoke(segment.mo6316d()), tInvoke, this.transitionSpec.invoke(segment));
                }
            }

            @Override // kotlin.InterfaceC53426d3
            public T getValue() {
                m241221A(C76960v1.this.m241203m());
                return this.animation.getValue();
            }

            @NotNull
            /* renamed from: l */
            public final C76960v1<S>.d<T, V> m241222l() {
                return this.animation;
            }

            @NotNull
            /* renamed from: m */
            public final Function1<S, T> m241223m() {
                return this.targetValueByState;
            }

            @NotNull
            /* renamed from: s */
            public final Function1<b<S>, InterfaceC76931n0<T>> m241224s() {
                return this.transitionSpec;
            }

            /* renamed from: v */
            public final void m241225v(@NotNull Function1<? super S, ? extends T> function1) {
                this.targetValueByState = function1;
            }

            /* renamed from: y */
            public final void m241226y(@NotNull Function1<? super b<S>, ? extends InterfaceC76931n0<T>> function1) {
                this.transitionSpec = function1;
            }
        }

        public a(@NotNull InterfaceC76972z1<T, V> interfaceC76972z1, @NotNull String str) {
            this.typeConverter = interfaceC76972z1;
            this.label = str;
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC53426d3<T> m241217a(@NotNull Function1<? super b<S>, ? extends InterfaceC76931n0<T>> transitionSpec, @NotNull Function1<? super S, ? extends T> targetValueByState) {
            C76960v1<S>.C90210a<T, V>.a<T, V> c90210aM241218b = m241218b();
            if (c90210aM241218b == null) {
                C76960v1<S> c76960v1 = C76960v1.this;
                c90210aM241218b = new C90210a<>(c76960v1.new d(targetValueByState.invoke(c76960v1.m241198h()), C76922l.m241020i(this.typeConverter, targetValueByState.invoke(C76960v1.this.m241198h())), this.typeConverter, this.label), transitionSpec, targetValueByState);
                C76960v1<S> c76960v12 = C76960v1.this;
                m241219c(c90210aM241218b);
                c76960v12.m241193c(c90210aM241218b.m241222l());
            }
            C76960v1<S> c76960v13 = C76960v1.this;
            c90210aM241218b.m241225v(targetValueByState);
            c90210aM241218b.m241226y(transitionSpec);
            c90210aM241218b.m241221A(c76960v13.m241203m());
            return c90210aM241218b;
        }

        /* renamed from: b */
        public final C76960v1<S>.C90210a<T, V>.a<T, V> m241218b() {
            return (C90210a) this.data.getValue();
        }

        /* renamed from: c */
        public final void m241219c(C76960v1<S>.C90210a<T, V>.a<T, V> c90210a) {
            this.data.setValue(c90210a);
        }

        /* renamed from: d */
        public final void m241220d() {
            C76960v1<S>.C90210a<T, V>.a<T, V> c90210aM241218b = m241218b();
            if (c90210aM241218b != null) {
                C76960v1<S> c76960v1 = C76960v1.this;
                c90210aM241218b.m241222l().m241242O(c90210aM241218b.m241223m().invoke(c76960v1.m241203m().mo6316d()), c90210aM241218b.m241223m().invoke(c76960v1.m241203m().mo6314b()), c90210aM241218b.m241224s().invoke(c76960v1.m241203m()));
            }
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\bf\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002J\u001c\u0010\u0005\u001a\u00020\u0004*\u00028\u00012\u0006\u0010\u0003\u001a\u00028\u0001H\u0096\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\t\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00028\u00018&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0003"}, m122960d2 = {"Lv/v1$b;", "S", "", "targetState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/Object;)Z", "d", "()Ljava/lang/Object;", "initialState", "b", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.v1$b */
    public interface b<S> {
        /* renamed from: a */
        default boolean m241227a(S s14, S s15) {
            return Intrinsics.m123810e(s14, mo6316d()) && Intrinsics.m123810e(s15, mo6314b());
        }

        /* renamed from: b */
        S mo6314b();

        /* renamed from: d */
        S mo6316d();
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00028\u0001\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0003\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00018\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lv/v1$c;", "S", "Lv/v1$b;", "initialState", "targetState", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Object;", "d", "()Ljava/lang/Object;", "b", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.v1$c */
    public static final class c<S> implements b<S> {

        /* renamed from: a, reason: from kotlin metadata */
        public final S initialState;

        /* renamed from: b, reason: from kotlin metadata */
        public final S targetState;

        public c(S s14, S s15) {
            this.initialState = s14;
            this.targetState = s15;
        }

        @Override // kotlin.C76960v1.b
        /* renamed from: b */
        public S mo6314b() {
            return this.targetState;
        }

        @Override // kotlin.C76960v1.b
        /* renamed from: d */
        public S mo6316d() {
            return this.initialState;
        }

        public boolean equals(Object other) {
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.m123810e(mo6316d(), bVar.mo6316d()) && Intrinsics.m123810e(mo6314b(), bVar.mo6314b());
        }

        public int hashCode() {
            S sMo6316d = mo6316d();
            int iHashCode = (sMo6316d != null ? sMo6316d.hashCode() : 0) * 31;
            S sMo6314b = mo6314b();
            return iHashCode + (sMo6314b != null ? sMo6314b.hashCode() : 0);
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087\u0004\u0018\u0000*\u0004\b\u0001\u0010\u0001*\b\b\u0002\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00010\u0004B5\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0002\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00028\u00012\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ%\u0010 \u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00028\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001eH\u0000¢\u0006\u0004\b \u0010!J-\u0010\"\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00028\u00012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001eH\u0000¢\u0006\u0004\b\"\u0010#R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010\u001cR+\u0010\u001d\u001a\u00028\u00012\u0006\u0010+\u001a\u00028\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00028\u0001028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R7\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e2\f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u0010-\u001a\u0004\b7\u00108\"\u0004\b9\u0010:RC\u0010A\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020;2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020;8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b<\u0010-\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R$\u0010D\u001a\u0010\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u0002\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR+\u0010J\u001a\u00020\r2\u0006\u0010+\u001a\u00020\r8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\bE\u0010-\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR+\u0010Q\u001a\u00020K2\u0006\u0010+\u001a\u00020K8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b=\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\u0016\u0010S\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010RR+\u0010W\u001a\u00028\u00012\u0006\u0010+\u001a\u00028\u00018V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\bT\u0010-\u001a\u0004\bU\u0010/\"\u0004\bV\u00101R\u0016\u0010Z\u001a\u00028\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR+\u0010`\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00128@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010\u0018R\u0016\u0010b\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010RR\u001a\u0010e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010dR$\u0010g\u001a\u0004\u0018\u00010f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010l¨\u0006m"}, m122960d2 = {"Lv/v1$d;", "T", "Lv/q;", "V", "Ln0/d3;", "initialValue", "initialVelocityVector", "Lv/z1;", "typeConverter", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lv/v1;Ljava/lang/Object;Lv/q;Lv/z1;Ljava/lang/String;)V", "", "isInterrupted", "", "M", "(Ljava/lang/Object;Z)V", "", "playTimeNanos", "scaleToEnd", "C", "(JZ)V", "E", "(J)V", "D", "()V", "toString", "()Ljava/lang/String;", "targetValue", "Lv/n0;", "animationSpec", "P", "(Ljava/lang/Object;Lv/n0;)V", "O", "(Ljava/lang/Object;Ljava/lang/Object;Lv/n0;)V", "d", "Lv/z1;", "getTypeConverter", "()Lv/z1;", "e", "Ljava/lang/String;", "getLabel", "<set-?>", PhoneLaunchActivity.TAG, "Ln0/i1;", "A", "()Ljava/lang/Object;", "K", "(Ljava/lang/Object;)V", "Lv/o1;", "g", "Lv/o1;", "defaultSpring", "h", "m", "()Lv/n0;", "G", "(Lv/n0;)V", "Lv/u1;", "i", "l", "()Lv/u1;", "F", "(Lv/u1;)V", DialogElement.JSON_PROPERTY_ANIMATION, "j", "Lv/u1;", "initialValueAnimation", "k", "B", "()Z", "I", "(Z)V", "isFinished", "", "Ln0/e1;", "y", "()F", "J", "(F)V", "resetSnapValue", "Z", "useOnlyInitialValue", "n", "getValue", "L", "value", "o", "Lv/q;", "velocityVector", "p", "Ln0/g1;", "s", "()J", "H", "durationNanos", "q", "isSeeking", "r", "Lv/n0;", "interruptionSpec", "Lv/j1$b;", "initialValueState", "Lv/j1$b;", Defaults.ABLY_VERSION_PARAM, "()Lv/j1$b;", "setInitialValueState$animation_core_release", "(Lv/j1$b;)V", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v.v1$d */
    public final class d<T, V extends AbstractC76942q> implements InterfaceC53426d3<T> {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC76972z1<T, V> typeConverter;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final String label;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53449i1 targetValue;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final C76936o1<T> defaultSpring;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53449i1 animationSpec;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53449i1 animation;

        /* renamed from: j, reason: from kotlin metadata */
        public C76957u1<T, V> initialValueAnimation;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53449i1 isFinished;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53429e1 resetSnapValue;

        /* renamed from: m, reason: from kotlin metadata */
        public boolean useOnlyInitialValue;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53449i1 value;

        /* renamed from: o, reason: from kotlin metadata */
        @NotNull
        public V velocityVector;

        /* renamed from: p, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53439g1 durationNanos;

        /* renamed from: q, reason: from kotlin metadata */
        public boolean isSeeking;

        /* renamed from: r, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC76931n0<T> interruptionSpec;

        public d(T t14, @NotNull V v14, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, @NotNull String str) {
            T tInvoke;
            this.typeConverter = interfaceC76972z1;
            this.label = str;
            this.targetValue = C53513x2.m167685f(t14, null, 2, null);
            C76936o1<T> c76936o1M240972l = C76914j.m240972l(0.0f, 0.0f, null, 7, null);
            this.defaultSpring = c76936o1M240972l;
            this.animationSpec = C53513x2.m167685f(c76936o1M240972l, null, 2, null);
            this.animation = C53513x2.m167685f(new C76957u1(m241245m(), interfaceC76972z1, t14, m241229A(), v14), null, 2, null);
            this.isFinished = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            this.resetSnapValue = C53480p1.m167583a(-1.0f);
            this.value = C53513x2.m167685f(t14, null, 2, null);
            this.velocityVector = v14;
            this.durationNanos = C53481p2.m167584a(m241244l().getDurationNanos());
            Float f14 = C76945q2.m241080h().get(interfaceC76972z1);
            if (f14 != null) {
                float fFloatValue = f14.floatValue();
                V vInvoke = interfaceC76972z1.mo240839a().invoke(t14);
                int iMo241033b = vInvoke.getSize();
                for (int i14 = 0; i14 < iMo241033b; i14++) {
                    vInvoke.mo241036e(i14, fFloatValue);
                }
                tInvoke = this.typeConverter.mo240840b().invoke(vInvoke);
            } else {
                tInvoke = null;
            }
            this.interruptionSpec = C76914j.m240972l(0.0f, 0.0f, tInvoke, 3, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: N */
        public static /* synthetic */ void m241228N(d dVar, Object obj, boolean z14, int i14, Object obj2) {
            if ((i14 & 1) != 0) {
                obj = dVar.getValue();
            }
            if ((i14 & 2) != 0) {
                z14 = false;
            }
            dVar.m241241M(obj, z14);
        }

        /* renamed from: A */
        public final T m241229A() {
            return this.targetValue.getValue();
        }

        /* renamed from: B */
        public final boolean m241230B() {
            return ((Boolean) this.isFinished.getValue()).booleanValue();
        }

        /* renamed from: C */
        public final void m241231C(long playTimeNanos, boolean scaleToEnd) {
            if (scaleToEnd) {
                playTimeNanos = m241244l().getDurationNanos();
            }
            m241240L(m241244l().mo240913e(playTimeNanos));
            this.velocityVector = (V) m241244l().mo240915g(playTimeNanos);
            if (m241244l().m240910b(playTimeNanos)) {
                m241237I(true);
            }
        }

        /* renamed from: D */
        public final void m241232D() {
            m241238J(-2.0f);
        }

        /* renamed from: E */
        public final void m241233E(long playTimeNanos) {
            if (m241248y() == -1.0f) {
                this.isSeeking = true;
                if (Intrinsics.m123810e(m241244l().mo240914f(), m241244l().m241147i())) {
                    m241240L(m241244l().mo240914f());
                } else {
                    m241240L(m241244l().mo240913e(playTimeNanos));
                    this.velocityVector = (V) m241244l().mo240915g(playTimeNanos);
                }
            }
        }

        /* renamed from: F */
        public final void m241234F(C76957u1<T, V> c76957u1) {
            this.animation.setValue(c76957u1);
        }

        /* renamed from: G */
        public final void m241235G(InterfaceC76931n0<T> interfaceC76931n0) {
            this.animationSpec.setValue(interfaceC76931n0);
        }

        /* renamed from: H */
        public final void m241236H(long j14) {
            this.durationNanos.mo12783x(j14);
        }

        /* renamed from: I */
        public final void m241237I(boolean z14) {
            this.isFinished.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: J */
        public final void m241238J(float f14) {
            this.resetSnapValue.mo12772k(f14);
        }

        /* renamed from: K */
        public final void m241239K(T t14) {
            this.targetValue.setValue(t14);
        }

        /* renamed from: L */
        public void m241240L(T t14) {
            this.value.setValue(t14);
        }

        /* renamed from: M */
        public final void m241241M(T initialValue, boolean isInterrupted) {
            C76957u1<T, V> c76957u1 = this.initialValueAnimation;
            if (Intrinsics.m123810e(c76957u1 != null ? c76957u1.mo240914f() : null, m241229A())) {
                m241234F(new C76957u1<>(this.interruptionSpec, this.typeConverter, initialValue, initialValue, C76946r.m241087g(this.velocityVector)));
                this.useOnlyInitialValue = true;
                m241236H(m241244l().getDurationNanos());
                return;
            }
            InterfaceC76910i interfaceC76910iM241245m = (!isInterrupted || this.isSeeking || (m241245m() instanceof C76936o1)) ? m241245m() : this.interruptionSpec;
            if (C76960v1.this.m241202l() > 0) {
                interfaceC76910iM241245m = C76914j.m240963c(interfaceC76910iM241245m, C76960v1.this.m241202l());
            }
            m241234F(new C76957u1<>(interfaceC76910iM241245m, this.typeConverter, initialValue, m241229A(), this.velocityVector));
            m241236H(m241244l().getDurationNanos());
            this.useOnlyInitialValue = false;
            C76960v1.this.m241211u();
        }

        /* renamed from: O */
        public final void m241242O(T initialValue, T targetValue, @NotNull InterfaceC76931n0<T> animationSpec) {
            m241239K(targetValue);
            m241235G(animationSpec);
            if (Intrinsics.m123810e(m241244l().m241147i(), initialValue) && Intrinsics.m123810e(m241244l().mo240914f(), targetValue)) {
                return;
            }
            m241228N(this, initialValue, false, 2, null);
        }

        /* renamed from: P */
        public final void m241243P(T targetValue, @NotNull InterfaceC76931n0<T> animationSpec) {
            if (this.useOnlyInitialValue) {
                C76957u1<T, V> c76957u1 = this.initialValueAnimation;
                if (Intrinsics.m123810e(targetValue, c76957u1 != null ? c76957u1.mo240914f() : null)) {
                    return;
                }
            }
            if (Intrinsics.m123810e(m241229A(), targetValue) && m241248y() == -1.0f) {
                return;
            }
            m241239K(targetValue);
            m241235G(animationSpec);
            m241241M(m241248y() == -3.0f ? targetValue : getValue(), !m241230B());
            m241237I(m241248y() == -3.0f);
            if (m241248y() >= 0.0f) {
                m241240L(m241244l().mo240913e((long) (m241244l().getDurationNanos() * m241248y())));
            } else if (m241248y() == -3.0f) {
                m241240L(targetValue);
            }
            this.useOnlyInitialValue = false;
            m241238J(-1.0f);
        }

        @Override // kotlin.InterfaceC53426d3
        public T getValue() {
            return this.value.getValue();
        }

        @NotNull
        /* renamed from: l */
        public final C76957u1<T, V> m241244l() {
            return (C76957u1) this.animation.getValue();
        }

        @NotNull
        /* renamed from: m */
        public final InterfaceC76931n0<T> m241245m() {
            return (InterfaceC76931n0) this.animationSpec.getValue();
        }

        /* renamed from: s */
        public final long m241246s() {
            return this.durationNanos.mo12781b();
        }

        @NotNull
        public String toString() {
            return "current value: " + getValue() + ", target: " + m241229A() + ", spec: " + m241245m();
        }

        /* renamed from: v */
        public final C76916j1.b m241247v() {
            return null;
        }

        /* renamed from: y */
        public final float m241248y() {
            return this.resetSnapValue.mo12771a();
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.v1$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<S> f312470d;

        /* renamed from: e */
        public final /* synthetic */ S f312471e;

        /* renamed from: f */
        public final /* synthetic */ int f312472f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C76960v1<S> c76960v1, S s14, int i14) {
            super(2);
            this.f312470d = c76960v1;
            this.f312471e = s14;
            this.f312472f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            this.f312470d.m241195e(this.f312471e, interfaceC3048a, C53512x1.m167679a(this.f312472f | 1));
        }
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"<anonymous>", "", "S", "invoke", "()Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.v1$g */
    public static final class g extends Lambda implements Function0<Long> {

        /* renamed from: d */
        public final /* synthetic */ C76960v1<S> f312473d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C76960v1<S> c76960v1) {
            super(0);
            this.f312473d = c76960v1;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Long invoke() {
            return Long.valueOf(this.f312473d.m241196f());
        }
    }

    public C76960v1(@NotNull AbstractC76966x1<S> abstractC76966x1, C76960v1<?> c76960v1, String str) {
        this.transitionState = abstractC76966x1;
        this.parentTransition = c76960v1;
        this.label = str;
        this.targetState = C53513x2.m167685f(m241198h(), null, 2, null);
        this.segment = C53513x2.m167685f(new c(m241198h(), m241198h()), null, 2, null);
        this._playTimeNanos = C53481p2.m167584a(0L);
        this.startTimeNanos = C53481p2.m167584a(Long.MIN_VALUE);
        Boolean bool = Boolean.FALSE;
        this.updateChildrenNeeded = C53513x2.m167685f(bool, null, 2, null);
        this._animations = C53493s2.m167619f();
        this._transitions = C53493s2.m167619f();
        this.isSeeking = C53513x2.m167685f(bool, null, 2, null);
        this.totalDurationNanos = C53493s2.m167617d(new g(this));
        abstractC76966x1.mo240900f(this);
    }

    /* renamed from: A */
    public final void m241179A(@NotNull C76960v1<S>.a<?, ?> deferredAnimation) {
        C76960v1<S>.d<?, ?> dVarM241222l;
        C76960v1<S>.C90210a<?, ?>.a<?, V> c90210aM241218b = deferredAnimation.m241218b();
        if (c90210aM241218b == 0 || (dVarM241222l = c90210aM241218b.m241222l()) == null) {
            return;
        }
        m241180B(dVarM241222l);
    }

    /* renamed from: B */
    public final void m241180B(@NotNull C76960v1<S>.d<?, ?> animation) {
        this._animations.remove(animation);
    }

    /* renamed from: C */
    public final boolean m241181C(@NotNull C76960v1<?> transition) {
        return this._transitions.remove(transition);
    }

    /* renamed from: D */
    public final void m241182D() {
        SnapshotStateList<C76960v1<S>.d<?, ?>> c84467v = this._animations;
        int size = c84467v.size();
        for (int i14 = 0; i14 < size; i14++) {
            c84467v.get(i14).m241232D();
        }
        SnapshotStateList<C76960v1<?>> c84467v2 = this._transitions;
        int size2 = c84467v2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            c84467v2.get(i15).m241182D();
        }
    }

    @JvmName
    /* renamed from: E */
    public final void m241183E(S initialState, S targetState, long playTimeNanos) {
        m241188J(Long.MIN_VALUE);
        this.transitionState.m241276e(false);
        if (!m241210t() || !Intrinsics.m123810e(m241198h(), initialState) || !Intrinsics.m123810e(m241205o(), targetState)) {
            if (!Intrinsics.m123810e(m241198h(), initialState)) {
                AbstractC76966x1<S> abstractC76966x1 = this.transitionState;
                if (abstractC76966x1 instanceof C76888c1) {
                    abstractC76966x1.mo240899d(initialState);
                }
            }
            m241189K(targetState);
            m241186H(true);
            m241187I(new c(initialState, targetState));
        }
        SnapshotStateList<C76960v1<?>> c84467v = this._transitions;
        int size = c84467v.size();
        for (int i14 = 0; i14 < size; i14++) {
            C76960v1<?> c76960v1 = c84467v.get(i14);
            Intrinsics.m123813h(c76960v1, "null cannot be cast to non-null type androidx.compose.animation.core.Transition<kotlin.Any>");
            if (c76960v1.m241210t()) {
                c76960v1.m241183E(c76960v1.m241198h(), c76960v1.m241205o(), playTimeNanos);
            }
        }
        SnapshotStateList<C76960v1<S>.d<?, ?>> c84467v2 = this._animations;
        int size2 = c84467v2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            c84467v2.get(i15).m241233E(playTimeNanos);
        }
        this.lastSeekedTimeNanos = playTimeNanos;
    }

    /* renamed from: F */
    public final void m241184F(long playTimeNanos) {
        if (m241204n() == Long.MIN_VALUE) {
            m241188J(playTimeNanos);
        }
        m241185G(playTimeNanos);
        m241190L(false);
        SnapshotStateList<C76960v1<S>.d<?, ?>> c84467v = this._animations;
        int size = c84467v.size();
        for (int i14 = 0; i14 < size; i14++) {
            c84467v.get(i14).m241233E(playTimeNanos);
        }
        SnapshotStateList<C76960v1<?>> c84467v2 = this._transitions;
        int size2 = c84467v2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            C76960v1<?> c76960v1 = c84467v2.get(i15);
            if (!Intrinsics.m123810e(c76960v1.m241205o(), c76960v1.m241198h())) {
                c76960v1.m241184F(playTimeNanos);
            }
        }
    }

    /* renamed from: G */
    public final void m241185G(long j14) {
        if (this.parentTransition == null) {
            m241191M(j14);
        }
    }

    /* renamed from: H */
    public final void m241186H(boolean z14) {
        this.isSeeking.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: I */
    public final void m241187I(b<S> bVar) {
        this.segment.setValue(bVar);
    }

    /* renamed from: J */
    public final void m241188J(long j14) {
        this.startTimeNanos.mo12783x(j14);
    }

    /* renamed from: K */
    public final void m241189K(S s14) {
        this.targetState.setValue(s14);
    }

    /* renamed from: L */
    public final void m241190L(boolean z14) {
        this.updateChildrenNeeded.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: M */
    public final void m241191M(long j14) {
        this._playTimeNanos.mo12783x(j14);
    }

    /* renamed from: N */
    public final void m241192N(S targetState) {
        if (Intrinsics.m123810e(m241205o(), targetState)) {
            return;
        }
        m241187I(new c(m241205o(), targetState));
        if (!Intrinsics.m123810e(m241198h(), m241205o())) {
            this.transitionState.mo240899d(m241205o());
        }
        m241189K(targetState);
        if (!m241209s()) {
            m241190L(true);
        }
        m241182D();
    }

    /* renamed from: c */
    public final boolean m241193c(@NotNull C76960v1<S>.d<?, ?> animation) {
        return this._animations.add(animation);
    }

    /* renamed from: d */
    public final boolean m241194d(@NotNull C76960v1<?> transition) {
        return this._transitions.add(transition);
    }

    /* renamed from: e */
    public final void m241195e(S s14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1493585151);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(s14) : interfaceC3048aMo12172C.mo12203Q(s14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1493585151, i15, -1, "androidx.compose.animation.core.Transition.animateTo (Transition.kt:1211)");
            }
            if (m241210t()) {
                interfaceC3048aMo12172C.mo12271u(1823992347);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1822507602);
                m241192N(s14);
                if (!Intrinsics.m123810e(s14, m241198h()) || m241209s() || m241207q()) {
                    interfaceC3048aMo12172C.mo12271u(1822738893);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion aVar = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == aVar.m12453a()) {
                        C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                        interfaceC3048aMo12172C.mo12187I(c53498u);
                        objMo12199O = c53498u;
                    }
                    InterfaceC84103o0 interfaceC84103o0M167644a = ((C53498u) objMo12199O).getCoroutineScope();
                    int i16 = i15 & 112;
                    boolean zMo12203Q = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0M167644a);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == aVar.m12453a()) {
                        objMo12199O2 = new e(interfaceC84103o0M167644a, this);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    C90423g0.m167422b(interfaceC84103o0M167644a, this, (Function1) objMo12199O2, interfaceC3048aMo12172C, i16);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1823982427);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(this, s14, i14));
        }
    }

    /* renamed from: f */
    public final long m241196f() {
        SnapshotStateList<C76960v1<S>.d<?, ?>> c84467v = this._animations;
        int size = c84467v.size();
        long jMax = 0;
        for (int i14 = 0; i14 < size; i14++) {
            jMax = Math.max(jMax, c84467v.get(i14).m241246s());
        }
        SnapshotStateList<C76960v1<?>> c84467v2 = this._transitions;
        int size2 = c84467v2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            jMax = Math.max(jMax, c84467v2.get(i15).m241196f());
        }
        return jMax;
    }

    @NotNull
    /* renamed from: g */
    public final List<C76960v1<S>.d<?, ?>> m241197g() {
        return this._animations;
    }

    /* renamed from: h */
    public final S m241198h() {
        return this.transitionState.mo240897a();
    }

    /* renamed from: i */
    public final boolean m241199i() {
        SnapshotStateList<C76960v1<S>.d<?, ?>> c84467v = this._animations;
        int size = c84467v.size();
        for (int i14 = 0; i14 < size; i14++) {
            c84467v.get(i14).m241247v();
        }
        SnapshotStateList<C76960v1<?>> c84467v2 = this._transitions;
        int size2 = c84467v2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            if (c84467v2.get(i15).m241199i()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: k, reason: from getter */
    public final long getLastSeekedTimeNanos() {
        return this.lastSeekedTimeNanos;
    }

    /* renamed from: l */
    public final long m241202l() {
        C76960v1<?> c76960v1 = this.parentTransition;
        return c76960v1 != null ? c76960v1.m241202l() : m241208r();
    }

    @NotNull
    /* renamed from: m */
    public final b<S> m241203m() {
        return (b) this.segment.getValue();
    }

    /* renamed from: n */
    public final long m241204n() {
        return this.startTimeNanos.mo12781b();
    }

    /* renamed from: o */
    public final S m241205o() {
        return (S) this.targetState.getValue();
    }

    /* renamed from: p */
    public final long m241206p() {
        return ((Number) this.totalDurationNanos.getValue()).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: q */
    public final boolean m241207q() {
        return ((Boolean) this.updateChildrenNeeded.getValue()).booleanValue();
    }

    /* renamed from: r */
    public final long m241208r() {
        return this._playTimeNanos.mo12781b();
    }

    /* renamed from: s */
    public final boolean m241209s() {
        return m241204n() != Long.MIN_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final boolean m241210t() {
        return ((Boolean) this.isSeeking.getValue()).booleanValue();
    }

    @NotNull
    public String toString() {
        List<C76960v1<S>.d<?, ?>> listM241197g = m241197g();
        int size = listM241197g.size();
        String str = "Transition animation values: ";
        for (int i14 = 0; i14 < size; i14++) {
            str = str + listM241197g.get(i14) + ", ";
        }
        return str;
    }

    /* renamed from: u */
    public final void m241211u() {
        m241190L(true);
        if (m241210t()) {
            SnapshotStateList<C76960v1<S>.d<?, ?>> c84467v = this._animations;
            int size = c84467v.size();
            long jMax = 0;
            for (int i14 = 0; i14 < size; i14++) {
                C76960v1<S>.d<?, ?> dVar = c84467v.get(i14);
                jMax = Math.max(jMax, dVar.m241246s());
                dVar.m241233E(this.lastSeekedTimeNanos);
            }
            m241190L(false);
        }
    }

    /* renamed from: v */
    public final void m241212v() {
        m241215y();
        this.transitionState.mo240901g();
    }

    /* renamed from: w */
    public final void m241213w(long frameTimeNanos, float durationScale) {
        if (m241204n() == Long.MIN_VALUE) {
            m241216z(frameTimeNanos);
        }
        long jM241204n = frameTimeNanos - m241204n();
        if (durationScale != 0.0f) {
            jM241204n = C38171b.m114356e(jM241204n / durationScale);
        }
        m241185G(jM241204n);
        m241214x(jM241204n, durationScale == 0.0f);
    }

    /* renamed from: x */
    public final void m241214x(long scaledPlayTimeNanos, boolean scaleToEnd) {
        boolean z14 = true;
        if (m241204n() == Long.MIN_VALUE) {
            m241216z(scaledPlayTimeNanos);
        } else if (!this.transitionState.m241275c()) {
            this.transitionState.m241276e(true);
        }
        m241190L(false);
        SnapshotStateList<C76960v1<S>.d<?, ?>> c84467v = this._animations;
        int size = c84467v.size();
        for (int i14 = 0; i14 < size; i14++) {
            C76960v1<S>.d<?, ?> dVar = c84467v.get(i14);
            if (!dVar.m241230B()) {
                dVar.m241231C(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!dVar.m241230B()) {
                z14 = false;
            }
        }
        SnapshotStateList<C76960v1<?>> c84467v2 = this._transitions;
        int size2 = c84467v2.size();
        for (int i15 = 0; i15 < size2; i15++) {
            C76960v1<?> c76960v1 = c84467v2.get(i15);
            if (!Intrinsics.m123810e(c76960v1.m241205o(), c76960v1.m241198h())) {
                c76960v1.m241214x(scaledPlayTimeNanos, scaleToEnd);
            }
            if (!Intrinsics.m123810e(c76960v1.m241205o(), c76960v1.m241198h())) {
                z14 = false;
            }
        }
        if (z14) {
            m241215y();
        }
    }

    /* renamed from: y */
    public final void m241215y() {
        m241188J(Long.MIN_VALUE);
        AbstractC76966x1<S> abstractC76966x1 = this.transitionState;
        if (abstractC76966x1 instanceof C76888c1) {
            abstractC76966x1.mo240899d(m241205o());
        }
        m241185G(0L);
        this.transitionState.m241276e(false);
        SnapshotStateList<C76960v1<?>> c84467v = this._transitions;
        int size = c84467v.size();
        for (int i14 = 0; i14 < size; i14++) {
            c84467v.get(i14).m241215y();
        }
    }

    /* renamed from: z */
    public final void m241216z(long frameTimeNanos) {
        m241188J(frameTimeNanos);
        this.transitionState.m241276e(true);
    }

    /* compiled from: Transition.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"S", "Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: v.v1$e */
    public static final class e extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f312462d;

        /* renamed from: e */
        public final /* synthetic */ C76960v1<S> f312463e;

        /* compiled from: Transition.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"S", "Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.animation.core.Transition$animateTo$1$1$1", m123675f = "Transition.kt", m123676l = {1227}, m123677m = "invokeSuspend")
        /* renamed from: v.v1$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public float f312464d;

            /* renamed from: e */
            public int f312465e;

            /* renamed from: f */
            public /* synthetic */ Object f312466f;

            /* renamed from: g */
            public final /* synthetic */ C76960v1<S> f312467g;

            /* compiled from: Transition.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"S", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: v.v1$e$a$a, reason: collision with other inner class name */
            public static final class C90211a extends Lambda implements Function1<Long, Unit> {

                /* renamed from: d */
                public final /* synthetic */ C76960v1<S> f312468d;

                /* renamed from: e */
                public final /* synthetic */ float f312469e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90211a(C76960v1<S> c76960v1, float f14) {
                    super(1);
                    this.f312468d = c76960v1;
                    this.f312469e = f14;
                }

                /* renamed from: a */
                public final void m241250a(long j14) {
                    if (this.f312468d.m241210t()) {
                        return;
                    }
                    this.f312468d.m241213w(j14, this.f312469e);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
                    m241250a(l14.longValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76960v1<S> c76960v1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f312467g = c76960v1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f312467g, continuation);
                aVar.f312466f = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                float fM241117n;
                InterfaceC84103o0 interfaceC84103o0;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f312465e;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC84103o0 interfaceC84103o02 = (InterfaceC84103o0) this.f312466f;
                    fM241117n = C76954t1.m241117n(interfaceC84103o02.getCoroutineContext());
                    interfaceC84103o0 = interfaceC84103o02;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fM241117n = this.f312464d;
                    interfaceC84103o0 = (InterfaceC84103o0) this.f312466f;
                    ResultKt.m122984b(obj);
                }
                while (C84107p0.m264720g(interfaceC84103o0)) {
                    C90211a c90211a = new C90211a(this.f312467g, fM241117n);
                    this.f312466f = interfaceC84103o0;
                    this.f312464d = fM241117n;
                    this.f312465e = 1;
                    if (C53515y0.m167691c(c90211a, this) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC84103o0 interfaceC84103o0, C76960v1<S> c76960v1) {
            super(1);
            this.f312462d = interfaceC84103o0;
            this.f312463e = c76960v1;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 c53423d0) {
            C84086k.m264625d(this.f312462d, null, EnumC84111q0.f346806g, new a(this.f312463e, null), 1, null);
            return new b();
        }

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"v/v1$e$b", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: v.v1$e$b */
        public static final class b implements InterfaceC53418c0 {
            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
            }
        }
    }

    @PublishedApi
    public C76960v1(@NotNull AbstractC76966x1<S> abstractC76966x1, String str) {
        this(abstractC76966x1, null, str);
    }

    public C76960v1(S s14, String str) {
        this(new C76888c1(s14), null, str);
    }
}
