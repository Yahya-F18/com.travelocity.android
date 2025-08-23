package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.AbstractC20909z;
import cw3.C20875c0;
import cw3.C20882g;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CompletionHandlerException;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.InterfaceC84094m;

/* compiled from: CancellableContinuationImpl.kt */
@Metadata(m122959d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001a\b\u0011\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\u00060\u0004j\u0002`\u00052\u00020\u0006B\u001d\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\u00020\u00182\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J!\u0010#\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'J\u0088\u0001\u0010\u0001\u001a\u0004\u0018\u00010\u001e\"\u0004\b\u0001\u0010(2\u0006\u0010\"\u001a\u00020)2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2M\u00101\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110/¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u0018\u0018\u00010+2\b\u00102\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b\u0001\u00103Jx\u00105\u001a\u0004\u0018\u000104\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\b\u00102\u001a\u0004\u0018\u00010\u001e2M\u00101\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110/¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u0018\u0018\u00010+H\u0002¢\u0006\u0004\b5\u00106J\u0019\u00108\u001a\u0002072\b\u0010*\u001a\u0004\u0018\u00010\u001eH\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0018H\u0002¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u0018H\u0016¢\u0006\u0004\b<\u0010;J\u000f\u0010=\u001a\u00020\rH\u0001¢\u0006\u0004\b=\u0010\u000fJ\u0011\u0010>\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020\u00182\b\u0010@\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0010¢\u0006\u0004\bA\u0010BJ\u0019\u0010C\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\bC\u0010\u0015J\u0017\u0010D\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\bD\u0010EJ\u001f\u0010G\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020F2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\bG\u0010HJp\u0010I\u001a\u00020\u0018\"\u0004\b\u0001\u0010(2K\u00101\u001aG\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110/¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u00180+2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010.\u001a\u00028\u0001¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00122\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u0011\u0010O\u001a\u0004\u0018\u00010\u001eH\u0001¢\u0006\u0004\bO\u0010?J\u000f\u0010P\u001a\u00020\u0018H\u0000¢\u0006\u0004\bP\u0010;J\u001d\u0010S\u001a\u00020\u00182\f\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00000QH\u0016¢\u0006\u0004\bS\u0010!J<\u0010U\u001a\u00020\u00182\u0006\u0010.\u001a\u00028\u00002#\u00101\u001a\u001f\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u0018\u0018\u00010TH\u0016¢\u0006\u0004\bU\u0010VJp\u0010W\u001a\u00020\u0018\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010.\u001a\u00028\u00012M\u00101\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110/¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u0018\u0018\u00010+H\u0016¢\u0006\u0004\bW\u0010XJ#\u0010Z\u001a\u00020\u00182\n\u0010\u0017\u001a\u0006\u0012\u0002\b\u00030\u00162\u0006\u0010Y\u001a\u00020\tH\u0016¢\u0006\u0004\bZ\u0010[J8\u0010]\u001a\u00020\u00182'\u0010\u001f\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u00180Tj\u0002`\\H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010_\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020FH\u0000¢\u0006\u0004\b_\u0010`Jv\u0010(\u001a\u00020\u0018\"\u0004\b\u0001\u0010(2\u0006\u0010*\u001a\u00028\u00012\u0006\u0010\n\u001a\u00020\t2O\b\u0002\u00101\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110/¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u0018\u0018\u00010+H\u0000¢\u0006\u0004\b(\u0010aJ\u000f\u0010b\u001a\u00020\u0018H\u0000¢\u0006\u0004\bb\u0010;J|\u0010c\u001a\u0004\u0018\u00010\u001e\"\b\b\u0001\u0010(*\u00028\u00002\u0006\u0010.\u001a\u00028\u00012\b\u00102\u001a\u0004\u0018\u00010\u001e2M\u00101\u001aI\u0012\u0013\u0012\u00110\u0012¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(\u0013\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110/¢\u0006\f\b,\u0012\b\b-\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u0018\u0018\u00010+H\u0016¢\u0006\u0004\bc\u0010dJ\u0019\u0010f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010e\u001a\u00020\u0012H\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010i\u001a\u00020\u00182\u0006\u0010h\u001a\u00020\u001eH\u0016¢\u0006\u0004\bi\u0010!J\u001b\u0010k\u001a\u00020\u0018*\u00020j2\u0006\u0010.\u001a\u00028\u0000H\u0016¢\u0006\u0004\bk\u0010lJ\u001f\u0010m\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u00012\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bm\u0010nJ\u001b\u0010o\u001a\u0004\u0018\u00010\u00122\b\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0010¢\u0006\u0004\bo\u0010pJ\u000f\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\br\u0010sJ\u000f\u0010t\u001a\u00020qH\u0014¢\u0006\u0004\bt\u0010sR \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010xR\u001a\u00100\u001a\u00020/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010y\u001a\u0004\bz\u0010{R\u0016\u0010}\u001a\u0004\u0018\u00010\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b|\u0010\u001dR\u0014\u0010\u007f\u001a\u00020q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b~\u0010sR\u0017\u0010\"\u001a\u0004\u0018\u00010\u001e8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010?R\u0016\u0010\u0082\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010\u000fR\u0016\u0010\u0084\u0001\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0083\u0001\u0010\u000fR\u001f\u0010\u0087\u0001\u001a\n\u0018\u00010\u0004j\u0004\u0018\u0001`\u00058VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R\f\u0010\u0088\u0001\u001a\u00020\u001e8\u0002X\u0082\u0004R\u0014\u0010\u0089\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001e0\u001e8\u0002X\u0082\u0004R\u0014\u0010\u008a\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001b0\u001e8\u0002X\u0082\u0004¨\u0006\u008b\u0001"}, m122960d2 = {"Lxv3/p;", "T", "Lxv3/b1;", "Lxv3/n;", "Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "Lkotlinx/coroutines/internal/CoroutineStackFrame;", "Lxv3/f3;", "Lkotlin/coroutines/Continuation;", "delegate", "", "resumeMode", "<init>", "(Lkotlin/coroutines/Continuation;I)V", "", "W", "()Z", "U", "F", "", "cause", "n", "(Ljava/lang/Throwable;)Z", "Lcw3/z;", "segment", "", "m", "(Lcw3/z;Ljava/lang/Throwable;)V", "Lxv3/g1;", "C", "()Lxv3/g1;", "", "handler", "D", "(Ljava/lang/Object;)V", "state", "H", "(Ljava/lang/Object;Ljava/lang/Object;)V", "mode", "q", "(I)V", "R", "Lxv3/o2;", "proposedUpdate", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/CoroutineContext;", "context", "onCancellation", "idempotent", "(Lxv3/o2;Ljava/lang/Object;ILkotlin/jvm/functions/Function3;Ljava/lang/Object;)Ljava/lang/Object;", "Lcw3/c0;", "V", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lcw3/c0;", "", "j", "(Ljava/lang/Object;)Ljava/lang/Void;", "p", "()V", "B", "N", "h", "()Ljava/lang/Object;", "takenState", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", "G", "J", "(Ljava/lang/Throwable;)V", "Lxv3/m;", "k", "(Lxv3/m;Ljava/lang/Throwable;)V", "l", "(Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Ljava/lang/Object;)V", "Lxv3/b2;", LocalState.JSON_PROPERTY_PARENT, "s", "(Lxv3/b2;)Ljava/lang/Throwable;", "u", "K", "Lkotlin/Result;", "result", "resumeWith", "Lkotlin/Function1;", "P", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "L", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "(Lcw3/z;I)V", "Lkotlinx/coroutines/CompletionHandler;", "O", "(Lkotlin/jvm/functions/Function1;)V", "E", "(Lxv3/m;)V", "(Ljava/lang/Object;ILkotlin/jvm/functions/Function3;)V", "o", "i0", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Ljava/lang/Object;", "exception", "d0", "(Ljava/lang/Throwable;)Ljava/lang/Object;", "token", "M", "Lxv3/k0;", Defaults.ABLY_VERSION_PARAM, "(Lxv3/k0;Ljava/lang/Object;)V", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;)Ljava/lang/Object;", "e", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "", "toString", "()Ljava/lang/String;", "I", "g", "Lkotlin/coroutines/Continuation;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/coroutines/Continuation;", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "t", "parentHandle", "x", "stateDebugRepresentation", "w", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "isActive", "r", "isCompleted", "getCallerFrame", "()Lkotlin/coroutines/jvm/internal/CoroutineStackFrame;", "callerFrame", "_decisionAndIndex", "_state", "_parentHandle", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@PublishedApi
@SourceDebugExtension
/* renamed from: xv3.p */
/* loaded from: classes11.dex */
public class C84106p<T> extends AbstractC84045b1<T> implements InterfaceC84098n<T>, CoroutineStackFrame, InterfaceC84067f3 {

    /* renamed from: i */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f346797i = AtomicIntegerFieldUpdater.newUpdater(C84106p.class, "_decisionAndIndex$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f346798j = AtomicReferenceFieldUpdater.newUpdater(C84106p.class, Object.class, "_state$volatile");

    /* renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f346799k = AtomicReferenceFieldUpdater.newUpdater(C84106p.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Continuation<T> delegate;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    /* JADX WARN: Multi-variable type inference failed */
    public C84106p(@NotNull Continuation<? super T> continuation, int i14) {
        super(i14);
        this.delegate = continuation;
        this.context = continuation.getF93709d();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C84053d.f346716d;
    }

    /* renamed from: Q */
    public static final Unit m264682Q(Function1 function1, Throwable th4, Object obj, CoroutineContext coroutineContext) {
        function1.invoke(th4);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static /* synthetic */ void m264683S(C84106p c84106p, Object obj, int i14, Function3 function3, int i15, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resumeImpl");
        }
        if ((i15 & 4) != 0) {
            function3 = null;
        }
        c84106p.m264699R(obj, i14, function3);
    }

    /* renamed from: U */
    private final boolean m264684U() {
        int i14;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f346797i;
        do {
            i14 = atomicIntegerFieldUpdater.get(this);
            int i15 = i14 >> 29;
            if (i15 != 0) {
                if (i15 == 1) {
                    return false;
                }
                throw new IllegalStateException("Already resumed");
            }
        } while (!f346797i.compareAndSet(this, i14, 1073741824 + (536870911 & i14)));
        return true;
    }

    /* renamed from: W */
    private final boolean m264685W() {
        int i14;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f346797i;
        do {
            i14 = atomicIntegerFieldUpdater.get(this);
            int i15 = i14 >> 29;
            if (i15 != 0) {
                if (i15 == 2) {
                    return false;
                }
                throw new IllegalStateException("Already suspended");
            }
        } while (!f346797i.compareAndSet(this, i14, 536870912 + (536870911 & i14)));
        return true;
    }

    /* renamed from: B */
    public void m264689B() {
        InterfaceC84070g1 interfaceC84070g1M264690C = m264690C();
        if (interfaceC84070g1M264690C != null && mo106814r()) {
            interfaceC84070g1M264690C.dispose();
            f346799k.set(this, C84101n2.f346793d);
        }
    }

    /* renamed from: C */
    public final InterfaceC84070g1 m264690C() {
        InterfaceC84046b2 interfaceC84046b2 = (InterfaceC84046b2) getF93709d().get(InterfaceC84046b2.INSTANCE);
        if (interfaceC84046b2 == null) {
            return null;
        }
        InterfaceC84070g1 interfaceC84070g1M264512o = C84061e2.m264512o(interfaceC84046b2, false, new C84122t(this), 1, null);
        C56828b.m177246a(f346799k, this, null, interfaceC84070g1M264512o);
        return interfaceC84070g1M264512o;
    }

    /* renamed from: D */
    public final void m264691D(Object handler) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f346798j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C84053d) {
                if (C56828b.m177246a(f346798j, this, obj, handler)) {
                    return;
                }
            } else if ((obj instanceof InterfaceC84094m) || (obj instanceof AbstractC20909z)) {
                m264694H(handler, obj);
            } else {
                if (obj instanceof C84049c0) {
                    C84049c0 c84049c0 = (C84049c0) obj;
                    if (!c84049c0.m264452c()) {
                        m264694H(handler, obj);
                    }
                    if (obj instanceof C84118s) {
                        if (obj == null) {
                            c84049c0 = null;
                        }
                        Throwable th4 = c84049c0 != null ? c84049c0.cause : null;
                        if (handler instanceof InterfaceC84094m) {
                            m264703k((InterfaceC84094m) handler, th4);
                            return;
                        } else {
                            Intrinsics.m123813h(handler, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                            m264705m((AbstractC20909z) handler, th4);
                            return;
                        }
                    }
                    return;
                }
                if (obj instanceof CompletedContinuation) {
                    CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                    if (completedContinuation.cancelHandler != null) {
                        m264694H(handler, obj);
                    }
                    if (handler instanceof AbstractC20909z) {
                        return;
                    }
                    Intrinsics.m123813h(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    InterfaceC84094m interfaceC84094m = (InterfaceC84094m) handler;
                    if (completedContinuation.m264425c()) {
                        m264703k(interfaceC84094m, completedContinuation.cancelCause);
                        return;
                    } else {
                        if (C56828b.m177246a(f346798j, this, obj, CompletedContinuation.m264423b(completedContinuation, null, interfaceC84094m, null, null, null, 29, null))) {
                            return;
                        }
                    }
                } else {
                    if (handler instanceof AbstractC20909z) {
                        return;
                    }
                    Intrinsics.m123813h(handler, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                    if (C56828b.m177246a(f346798j, this, obj, new CompletedContinuation(obj, (InterfaceC84094m) handler, null, null, null, 28, null))) {
                        return;
                    }
                }
            }
        }
    }

    /* renamed from: E */
    public final void m264692E(@NotNull InterfaceC84094m handler) {
        m264691D(handler);
    }

    /* renamed from: F */
    public final boolean m264693F() {
        if (!C84050c1.m264455c(this.resumeMode)) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        Intrinsics.m123813h(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C20882g) continuation).m61072n();
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: G */
    public boolean mo106804G(Throwable cause) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f346798j;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC84105o2)) {
                return false;
            }
        } while (!C56828b.m177246a(f346798j, this, obj, new C84118s(this, cause, (obj instanceof InterfaceC84094m) || (obj instanceof AbstractC20909z))));
        InterfaceC84105o2 interfaceC84105o2 = (InterfaceC84105o2) obj;
        if (interfaceC84105o2 instanceof InterfaceC84094m) {
            m264703k((InterfaceC84094m) obj, cause);
        } else if (interfaceC84105o2 instanceof AbstractC20909z) {
            m264705m((AbstractC20909z) obj, cause);
        }
        m264708p();
        m264709q(this.resumeMode);
        return true;
    }

    /* renamed from: H */
    public final void m264694H(Object handler, Object state) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + handler + ", already has " + state).toString());
    }

    @NotNull
    /* renamed from: I */
    public String mo264574I() {
        return "CancellableContinuation";
    }

    /* renamed from: J */
    public final void m264695J(@NotNull Throwable cause) {
        if (m264706n(cause)) {
            return;
        }
        mo106804G(cause);
        m264708p();
    }

    /* renamed from: K */
    public final void m264696K() {
        Throwable thM61075q;
        Continuation<T> continuation = this.delegate;
        C20882g c20882g = continuation instanceof C20882g ? (C20882g) continuation : null;
        if (c20882g == null || (thM61075q = c20882g.m61075q(this)) == null) {
            return;
        }
        m264707o();
        mo106804G(thM61075q);
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: L */
    public <R extends T> void mo106805L(R value, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        m264699R(value, this.resumeMode, onCancellation);
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: M */
    public void mo106806M(@NotNull Object token) {
        m264709q(this.resumeMode);
    }

    @JvmName
    /* renamed from: N */
    public final boolean m264697N() {
        Object obj = f346798j.get(this);
        if ((obj instanceof CompletedContinuation) && ((CompletedContinuation) obj).idempotentResume != null) {
            m264707o();
            return false;
        }
        f346797i.set(this, 536870911);
        f346798j.set(this, C84053d.f346716d);
        return true;
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: O */
    public void mo106807O(@NotNull Function1<? super Throwable, Unit> handler) {
        C84114r.m264728c(this, new InterfaceC84094m.a(handler));
    }

    /* renamed from: P */
    public void m264698P(T value, final Function1<? super Throwable, Unit> onCancellation) {
        m264699R(value, this.resumeMode, onCancellation != null ? new Function3() { // from class: xv3.o
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C84106p.m264682Q(onCancellation, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        } : null);
    }

    /* renamed from: R */
    public final <R> void m264699R(R proposedUpdate, int resumeMode, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f346798j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC84105o2)) {
                C84106p<T> c84106p = this;
                R r14 = proposedUpdate;
                Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3 = onCancellation;
                if (obj instanceof C84118s) {
                    C84118s c84118s = (C84118s) obj;
                    if (c84118s.m264732e()) {
                        if (function3 != null) {
                            c84106p.m264704l(function3, c84118s.cause, r14);
                            return;
                        }
                        return;
                    }
                }
                c84106p.m264702j(r14);
                throw new KotlinNothingValueException();
            }
            C84106p<T> c84106p2 = this;
            R r15 = proposedUpdate;
            int i14 = resumeMode;
            Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function32 = onCancellation;
            if (C56828b.m177246a(f346798j, c84106p2, obj, c84106p2.m264700T((InterfaceC84105o2) obj, r15, i14, function32, null))) {
                c84106p2.m264708p();
                c84106p2.m264709q(i14);
                return;
            } else {
                this = c84106p2;
                proposedUpdate = r15;
                resumeMode = i14;
                onCancellation = function32;
            }
        }
    }

    /* renamed from: T */
    public final <R> Object m264700T(InterfaceC84105o2 state, R proposedUpdate, int resumeMode, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation, Object idempotent) {
        if (proposedUpdate instanceof C84049c0) {
            return proposedUpdate;
        }
        if ((C84050c1.m264454b(resumeMode) || idempotent != null) && !(onCancellation == null && !(state instanceof InterfaceC84094m) && idempotent == null)) {
            return new CompletedContinuation(proposedUpdate, state instanceof InterfaceC84094m ? (InterfaceC84094m) state : null, onCancellation, idempotent, null, 16, null);
        }
        return proposedUpdate;
    }

    /* renamed from: V */
    public final <R> C20875c0 m264701V(R proposedUpdate, Object idempotent, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f346798j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof InterfaceC84105o2)) {
                Object obj2 = idempotent;
                if ((obj instanceof CompletedContinuation) && obj2 != null && ((CompletedContinuation) obj).idempotentResume == obj2) {
                    return C84110q.f346802a;
                }
                return null;
            }
            C84106p<T> c84106p = this;
            R r14 = proposedUpdate;
            Object obj3 = idempotent;
            Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> function3 = onCancellation;
            if (C56828b.m177246a(f346798j, c84106p, obj, c84106p.m264700T((InterfaceC84105o2) obj, r14, this.resumeMode, function3, obj3))) {
                c84106p.m264708p();
                return C84110q.f346802a;
            }
            this = c84106p;
            proposedUpdate = r14;
            onCancellation = function3;
            idempotent = obj3;
        }
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: a */
    public boolean mo106808a() {
        return m264712w() instanceof InterfaceC84105o2;
    }

    @Override // xv3.AbstractC84045b1
    /* renamed from: b */
    public void mo264427b(Object takenState, @NotNull Throwable cause) {
        Throwable th4;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f346798j;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof InterfaceC84105o2) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C84049c0) {
                return;
            }
            if (obj instanceof CompletedContinuation) {
                CompletedContinuation completedContinuation = (CompletedContinuation) obj;
                if (completedContinuation.m264425c()) {
                    throw new IllegalStateException("Must be called at most once");
                }
                Throwable th5 = cause;
                th4 = th5;
                if (C56828b.m177246a(f346798j, this, obj, CompletedContinuation.m264423b(completedContinuation, null, null, null, null, th5, 15, null))) {
                    completedContinuation.m264426d(this, th4);
                    return;
                }
            } else {
                th4 = cause;
                if (C56828b.m177246a(f346798j, this, obj, new CompletedContinuation(obj, null, null, null, th4, 14, null))) {
                    return;
                }
            }
            cause = th4;
        }
    }

    @Override // xv3.AbstractC84045b1
    @NotNull
    /* renamed from: c */
    public final Continuation<T> mo61066c() {
        return this.delegate;
    }

    @Override // xv3.InterfaceC84067f3
    /* renamed from: d */
    public void mo98478d(@NotNull AbstractC20909z<?> segment, int index) {
        int i14;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f346797i;
        do {
            i14 = atomicIntegerFieldUpdater.get(this);
            if ((i14 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i14, ((i14 >> 29) << 29) + index));
        m264691D(segment);
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: d0 */
    public Object mo106809d0(@NotNull Throwable exception) {
        return m264701V(new C84049c0(exception, false, 2, null), null, null);
    }

    @Override // xv3.AbstractC84045b1
    /* renamed from: e */
    public Throwable mo264428e(Object state) {
        Throwable thMo264428e = super.mo264428e(state);
        if (thMo264428e != null) {
            return thMo264428e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // xv3.AbstractC84045b1
    /* renamed from: f */
    public <T> T mo264429f(Object state) {
        return state instanceof CompletedContinuation ? (T) ((CompletedContinuation) state).result : state;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public CoroutineStackFrame getCallerFrame() {
        Continuation<T> continuation = this.delegate;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    @NotNull
    /* renamed from: getContext, reason: from getter */
    public CoroutineContext getF93709d() {
        return this.context;
    }

    @Override // xv3.AbstractC84045b1
    /* renamed from: h */
    public Object mo61067h() {
        return m264712w();
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: i0 */
    public <R extends T> Object mo106813i0(R value, Object idempotent, Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation) {
        return m264701V(value, idempotent, onCancellation);
    }

    /* renamed from: j */
    public final Void m264702j(Object proposedUpdate) {
        throw new IllegalStateException(("Already resumed, but proposed with update " + proposedUpdate).toString());
    }

    /* renamed from: k */
    public final void m264703k(@NotNull InterfaceC84094m handler, Throwable cause) {
        try {
            handler.mo98477a(cause);
        } catch (Throwable th4) {
            C84095m0.m264670a(getF93709d(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th4));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final <R> void m264704l(@NotNull Function3<? super Throwable, ? super R, ? super CoroutineContext, Unit> onCancellation, @NotNull Throwable cause, R value) {
        try {
            onCancellation.invoke(cause, value, getF93709d());
        } catch (Throwable th4) {
            C84095m0.m264670a(getF93709d(), new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th4));
        }
    }

    /* renamed from: m */
    public final void m264705m(AbstractC20909z<?> segment, Throwable cause) {
        int i14 = f346797i.get(this) & 536870911;
        if (i14 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            segment.mo61180s(i14, cause, getF93709d());
        } catch (Throwable th4) {
            C84095m0.m264670a(getF93709d(), new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th4));
        }
    }

    /* renamed from: n */
    public final boolean m264706n(Throwable cause) {
        if (!m264693F()) {
            return false;
        }
        Continuation<T> continuation = this.delegate;
        Intrinsics.m123813h(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return ((C20882g) continuation).m61073o(cause);
    }

    /* renamed from: o */
    public final void m264707o() {
        InterfaceC84070g1 interfaceC84070g1M264710t = m264710t();
        if (interfaceC84070g1M264710t == null) {
            return;
        }
        interfaceC84070g1M264710t.dispose();
        f346799k.set(this, C84101n2.f346793d);
    }

    /* renamed from: p */
    public final void m264708p() {
        if (m264693F()) {
            return;
        }
        m264707o();
    }

    /* renamed from: q */
    public final void m264709q(int mode) {
        if (m264684U()) {
            return;
        }
        C84050c1.m264453a(this, mode);
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: r */
    public boolean mo106814r() {
        return !(m264712w() instanceof InterfaceC84105o2);
    }

    @Override // kotlin.coroutines.Continuation
    public void resumeWith(@NotNull Object result) {
        m264683S(this, C84054d0.m264463c(result, this), this.resumeMode, null, 4, null);
    }

    @NotNull
    /* renamed from: s */
    public Throwable mo264575s(@NotNull InterfaceC84046b2 parent) {
        return parent.mo264432Z();
    }

    /* renamed from: t */
    public final InterfaceC84070g1 m264710t() {
        return (InterfaceC84070g1) f346799k.get(this);
    }

    @NotNull
    public String toString() {
        return mo264574I() + '(' + C84119s0.m264735c(this.delegate) + "){" + m264713x() + "}@" + C84119s0.m264734b(this);
    }

    @PublishedApi
    /* renamed from: u */
    public final Object m264711u() {
        InterfaceC84046b2 interfaceC84046b2;
        boolean zM264693F = m264693F();
        if (m264685W()) {
            if (m264710t() == null) {
                m264690C();
            }
            if (zM264693F) {
                m264696K();
            }
            return C23268a.m68194g();
        }
        if (zM264693F) {
            m264696K();
        }
        Object objM264712w = m264712w();
        if (objM264712w instanceof C84049c0) {
            throw ((C84049c0) objM264712w).cause;
        }
        if (!C84050c1.m264454b(this.resumeMode) || (interfaceC84046b2 = (InterfaceC84046b2) getF93709d().get(InterfaceC84046b2.INSTANCE)) == null || interfaceC84046b2.mo264413a()) {
            return mo264429f(objM264712w);
        }
        CancellationException cancellationExceptionMo264432Z = interfaceC84046b2.mo264432Z();
        mo264427b(objM264712w, cancellationExceptionMo264432Z);
        throw cancellationExceptionMo264432Z;
    }

    @Override // xv3.InterfaceC84098n
    /* renamed from: v */
    public void mo106815v(@NotNull AbstractC84087k0 abstractC84087k0, T t14) {
        Continuation<T> continuation = this.delegate;
        C20882g c20882g = continuation instanceof C20882g ? (C20882g) continuation : null;
        m264683S(this, t14, (c20882g != null ? c20882g.dispatcher : null) == abstractC84087k0 ? 4 : this.resumeMode, null, 4, null);
    }

    /* renamed from: w */
    public final Object m264712w() {
        return f346798j.get(this);
    }

    /* renamed from: x */
    public final String m264713x() {
        Object objM264712w = m264712w();
        return objM264712w instanceof InterfaceC84105o2 ? "Active" : objM264712w instanceof C84118s ? "Cancelled" : "Completed";
    }
}
