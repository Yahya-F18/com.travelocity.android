package xv3;

import au3.C5427b;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import cw3.C20896n;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.TimeoutCancellationException;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.InterfaceC84046b2;

/* compiled from: JobSupport.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0006¢\u0001«\u0001\u009a\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010 \u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u0014*\u00020\u001d2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b$\u0010!J\u0019\u0010&\u001a\u00020%2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020+H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/J\u0010\u00100\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b2\u00103J\u0019\u00104\u001a\u00020\u000f2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b4\u00105J\u001b\u00106\u001a\u0004\u0018\u00010\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b6\u00103J\u0019\u00107\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\t\u001a\u00020\u0017H\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u000fH\u0002¢\u0006\u0004\b9\u0010:J%\u0010;\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b;\u0010<J#\u0010=\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\u00172\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b=\u0010>J*\u0010A\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010@\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082\u0010¢\u0006\u0004\bA\u0010BJ)\u0010D\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\b2\u0006\u0010C\u001a\u00020?2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u0004\u0018\u00010?*\u00020FH\u0002¢\u0006\u0004\bG\u0010HJ\u0019\u0010J\u001a\u00020I2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\bJ\u0010KJ\u0012\u0010L\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\bL\u00101J\u0019\u0010N\u001a\u00020\u00142\b\u0010M\u001a\u0004\u0018\u00010\u0001H\u0004¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\u0004¢\u0006\u0004\bP\u0010/J\u000f\u0010Q\u001a\u00020\u0014H\u0014¢\u0006\u0004\bQ\u0010RJ\u0011\u0010U\u001a\u00060Sj\u0002`T¢\u0006\u0004\bU\u0010VJ#\u0010X\u001a\u00060Sj\u0002`T*\u00020\u000f2\n\b\u0002\u0010W\u001a\u0004\u0018\u00010IH\u0004¢\u0006\u0004\bX\u0010YJ6\u0010`\u001a\u00020_2'\u0010^\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b[\u0012\b\b\\\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00140Zj\u0002`]¢\u0006\u0004\b`\u0010aJF\u0010d\u001a\u00020_2\u0006\u0010b\u001a\u00020\u00042\u0006\u0010c\u001a\u00020\u00042'\u0010^\u001a#\u0012\u0015\u0012\u0013\u0018\u00010\u000f¢\u0006\f\b[\u0012\b\b\\\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u00020\u00140Zj\u0002`]¢\u0006\u0004\bd\u0010eJ\u001f\u0010g\u001a\u00020_2\u0006\u0010c\u001a\u00020\u00042\u0006\u0010f\u001a\u00020+H\u0000¢\u0006\u0004\bg\u0010hJ\u0010\u0010i\u001a\u00020\u0014H\u0086@¢\u0006\u0004\bi\u00101J\u0017\u0010j\u001a\u00020\u00142\u0006\u0010f\u001a\u00020+H\u0000¢\u0006\u0004\bj\u0010-J\u001f\u0010k\u001a\u00020\u00142\u000e\u0010\u001f\u001a\n\u0018\u00010Sj\u0004\u0018\u0001`TH\u0016¢\u0006\u0004\bk\u0010lJ\u000f\u0010m\u001a\u00020IH\u0014¢\u0006\u0004\bm\u0010nJ\u0017\u0010o\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bo\u0010pJ\u0015\u0010r\u001a\u00020\u00142\u0006\u0010q\u001a\u00020\u0003¢\u0006\u0004\br\u0010sJ\u0017\u0010t\u001a\u00020\u00042\u0006\u0010\u001f\u001a\u00020\u000fH\u0016¢\u0006\u0004\bt\u0010#J\u0017\u0010u\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\bu\u0010#J\u0019\u0010v\u001a\u00020\u00042\b\u0010\u001f\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bv\u0010wJ\u0013\u0010x\u001a\u00060Sj\u0002`TH\u0016¢\u0006\u0004\bx\u0010VJ\u0019\u0010y\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\by\u0010wJ\u001b\u0010z\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\bz\u00103J\u0015\u0010|\u001a\u00020{2\u0006\u0010@\u001a\u00020\u0002¢\u0006\u0004\b|\u0010}J\u0017\u0010\u007f\u001a\u00020\u00142\u0006\u0010~\u001a\u00020\u000fH\u0010¢\u0006\u0004\b\u007f\u0010pJ\u001b\u0010\u0080\u0001\u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u000fH\u0014¢\u0006\u0005\b\u0080\u0001\u0010pJ\u0019\u0010\u0081\u0001\u001a\u00020\u00042\u0006\u0010~\u001a\u00020\u000fH\u0014¢\u0006\u0005\b\u0081\u0001\u0010#J\u001c\u0010\u0082\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001c\u0010\u0084\u0001\u001a\u00020\u00142\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0006\b\u0084\u0001\u0010\u0083\u0001J\u0011\u0010\u0085\u0001\u001a\u00020IH\u0016¢\u0006\u0005\b\u0085\u0001\u0010nJ\u0011\u0010\u0086\u0001\u001a\u00020IH\u0007¢\u0006\u0005\b\u0086\u0001\u0010nJ\u0011\u0010\u0087\u0001\u001a\u00020IH\u0010¢\u0006\u0005\b\u0087\u0001\u0010nJ\u0014\u0010\u0088\u0001\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0014\u0010\u008a\u0001\u001a\u0004\u0018\u00010\nH\u0084@¢\u0006\u0005\b\u008a\u0001\u00101R\u001e\u0010\u008c\u0001\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u008b\u0001\u00105R\u0019\u0010\u0090\u0001\u001a\u0007\u0012\u0002\b\u00030\u008d\u00018F¢\u0006\b\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R.\u0010\u0096\u0001\u001a\u0004\u0018\u00010{2\t\u0010\u0091\u0001\u001a\u0004\u0018\u00010{8@@@X\u0080\u000e¢\u0006\u0010\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001\"\u0006\b\u0094\u0001\u0010\u0095\u0001R\u0018\u0010M\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\n8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u0089\u0001R\u0016\u0010\u009b\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010/R\u0013\u0010\u009d\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009c\u0001\u0010/R\u0013\u0010\u009e\u0001\u001a\u00020\u00048F¢\u0006\u0007\u001a\u0005\b\u009e\u0001\u0010/R\u0016\u0010 \u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b\u009f\u0001\u0010/R\u001b\u0010¤\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010¡\u00018F¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R\u0016\u0010¦\u0001\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010/R\u0016\u0010¨\u0001\u001a\u00020\u00048PX\u0090\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010/R\u0014\u0010©\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\n8\u0002X\u0082\u0004R\u0014\u0010ª\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010{0\n8\u0002X\u0082\u0004¨\u0006¬\u0001"}, m122960d2 = {"Lxv3/g2;", "Lxv3/b2;", "Lxv3/w;", "Lxv3/p2;", "", AppMeasurementSdk.ConditionalUserProperty.ACTIVE, "<init>", "(Z)V", "Lxv3/g2$c;", "state", "", "proposedUpdate", "W", "(Lxv3/g2$c;Ljava/lang/Object;)Ljava/lang/Object;", "", "", "exceptions", "b0", "(Lxv3/g2$c;Ljava/util/List;)Ljava/lang/Throwable;", "rootCause", "", "B", "(Ljava/lang/Throwable;Ljava/util/List;)V", "Lxv3/w1;", "update", "S0", "(Lxv3/w1;Ljava/lang/Object;)Z", "T", "(Lxv3/w1;Ljava/lang/Object;)V", "Lxv3/l2;", "list", "cause", "E0", "(Lxv3/l2;Ljava/lang/Throwable;)V", "P", "(Ljava/lang/Throwable;)Z", "F0", "", "N0", "(Ljava/lang/Object;)I", "Lxv3/j1;", "J0", "(Lxv3/j1;)V", "Lxv3/f2;", "K0", "(Lxv3/f2;)V", "x0", "()Z", "y0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "N", "(Ljava/lang/Object;)Ljava/lang/Object;", "V", "(Ljava/lang/Object;)Ljava/lang/Throwable;", "z0", "g0", "(Lxv3/w1;)Lxv3/l2;", "T0", "(Lxv3/w1;Ljava/lang/Throwable;)Z", "U0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "V0", "(Lxv3/w1;Ljava/lang/Object;)Ljava/lang/Object;", "Lxv3/v;", "child", "W0", "(Lxv3/g2$c;Lxv3/v;Ljava/lang/Object;)Z", "lastChild", "U", "(Lxv3/g2$c;Lxv3/v;Ljava/lang/Object;)V", "Lcw3/n;", "D0", "(Lcw3/n;)Lxv3/v;", "", "O0", "(Ljava/lang/Object;)Ljava/lang/String;", "E", LocalState.JSON_PROPERTY_PARENT, "u0", "(Lxv3/b2;)V", "start", "I0", "()V", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "Z", "()Ljava/util/concurrent/CancellationException;", GrowthMobileProviderImpl.MESSAGE, "P0", "(Ljava/lang/Throwable;Ljava/lang/String;)Ljava/util/concurrent/CancellationException;", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/CompletionHandler;", "handler", "Lxv3/g1;", "x", "(Lkotlin/jvm/functions/Function1;)Lxv3/g1;", "onCancelling", "invokeImmediately", "Y", "(ZZLkotlin/jvm/functions/Function1;)Lxv3/g1;", "node", "v0", "(ZLxv3/f2;)Lxv3/g1;", "l0", "L0", "d", "(Ljava/util/concurrent/CancellationException;)V", "R", "()Ljava/lang/String;", "K", "(Ljava/lang/Throwable;)V", "parentJob", "n0", "(Lxv3/p2;)V", "S", "F", "H", "(Ljava/lang/Object;)Z", "k0", "A0", "B0", "Lxv3/u;", "m0", "(Lxv3/w;)Lxv3/u;", "exception", "t0", "G0", "s0", "H0", "(Ljava/lang/Object;)V", "C", "toString", "R0", "C0", "X", "()Ljava/lang/Object;", "D", "a0", "exceptionOrNull", "Lkotlin/coroutines/CoroutineContext$Key;", "getKey", "()Lkotlin/coroutines/CoroutineContext$Key;", Element.JSON_PROPERTY_KEY, "value", "j0", "()Lxv3/u;", "M0", "(Lxv3/u;)V", "parentHandle", "h0", "()Lxv3/b2;", "p0", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "isActive", "r", "isCompleted", "isCancelled", "f0", "onCancelComplete", "Lkotlin/sequences/Sequence;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/sequences/Sequence;", "children", "w0", "isScopedCoroutine", "e0", "handlesException", "_state", "_parentHandle", "b", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.g2 */
/* loaded from: classes11.dex */
public class C84071g2 implements InterfaceC84046b2, InterfaceC84134w, InterfaceC84109p2 {

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f346742d = AtomicReferenceFieldUpdater.newUpdater(C84071g2.class, Object.class, "_state$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f346743e = AtomicReferenceFieldUpdater.newUpdater(C84071g2.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* compiled from: JobSupport.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lxv3/g2$a;", "T", "Lxv3/p;", "Lkotlin/coroutines/Continuation;", "delegate", "Lxv3/g2;", "job", "<init>", "(Lkotlin/coroutines/Continuation;Lxv3/g2;)V", "Lxv3/b2;", LocalState.JSON_PROPERTY_PARENT, "", "s", "(Lxv3/b2;)Ljava/lang/Throwable;", "", "I", "()Ljava/lang/String;", "l", "Lxv3/g2;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xv3.g2$a */
    public static final class a<T> extends C84106p<T> {

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final C84071g2 job;

        public a(@NotNull Continuation<? super T> continuation, @NotNull C84071g2 c84071g2) {
            super(continuation, 1);
            this.job = c84071g2;
        }

        @Override // xv3.C84106p
        @NotNull
        /* renamed from: I */
        public String mo264574I() {
            return "AwaitContinuation";
        }

        @Override // xv3.C84106p
        @NotNull
        /* renamed from: s */
        public Throwable mo264575s(@NotNull InterfaceC84046b2 parent) {
            Throwable thM264582e;
            Object objM264567p0 = this.job.m264567p0();
            return (!(objM264567p0 instanceof c) || (thM264582e = ((c) objM264567p0).m264582e()) == null) ? objM264567p0 instanceof C84049c0 ? ((C84049c0) objM264567p0).cause : parent.mo264432Z() : thM264582e;
        }
    }

    /* compiled from: JobSupport.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001c\u001a\u00020\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lxv3/g2$b;", "Lxv3/f2;", "Lxv3/g2;", LocalState.JSON_PROPERTY_PARENT, "Lxv3/g2$c;", "state", "Lxv3/v;", "child", "", "proposedUpdate", "<init>", "(Lxv3/g2;Lxv3/g2$c;Lxv3/v;Ljava/lang/Object;)V", "", "cause", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Throwable;)V", "h", "Lxv3/g2;", "i", "Lxv3/g2$c;", "j", "Lxv3/v;", "k", "Ljava/lang/Object;", "", "u", "()Z", "onCancelling", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xv3.g2$b */
    public static final class b extends AbstractC84066f2 {

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final C84071g2 parent;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final c state;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final C84130v child;

        /* renamed from: k, reason: from kotlin metadata */
        public final Object proposedUpdate;

        public b(@NotNull C84071g2 c84071g2, @NotNull c cVar, @NotNull C84130v c84130v, Object obj) {
            this.parent = c84071g2;
            this.state = cVar;
            this.child = c84130v;
            this.proposedUpdate = obj;
        }

        @Override // xv3.AbstractC84066f2
        /* renamed from: u */
        public boolean mo264421u() {
            return false;
        }

        @Override // xv3.AbstractC84066f2
        /* renamed from: v */
        public void mo264422v(Throwable cause) {
            this.parent.m264553U(this.state, this.child, this.proposedUpdate);
        }
    }

    /* compiled from: JobSupport.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r2\b\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\b0\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R(\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\b8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010\u0013R\u0011\u0010'\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b&\u0010 R\u0011\u0010)\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b(\u0010 R\u0014\u0010+\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010 R(\u0010/\u001a\u0004\u0018\u00010\u00012\b\u0010\u001e\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b\u001a\u0010,\"\u0004\b-\u0010.R\u000b\u00100\u001a\u00020\u00018\u0002X\u0082\u0004R\u0013\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00018\u0002X\u0082\u0004R\u0013\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00018\u0002X\u0082\u0004¨\u00063"}, m122960d2 = {"Lxv3/g2$c;", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "Lxv3/w1;", "Lxv3/l2;", "list", "", "isCompleting", "", "rootCause", "<init>", "(Lxv3/l2;ZLjava/lang/Throwable;)V", "proposedException", "", "l", "(Ljava/lang/Throwable;)Ljava/util/List;", "exception", "", "b", "(Ljava/lang/Throwable;)V", "", "toString", "()Ljava/lang/String;", "Ljava/util/ArrayList;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/ArrayList;", "d", "Lxv3/l2;", "getList", "()Lxv3/l2;", "value", "j", "()Z", "m", "(Z)V", "e", "()Ljava/lang/Throwable;", "o", "k", "isSealed", "i", "isCancelling", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "isActive", "()Ljava/lang/Object;", "n", "(Ljava/lang/Object;)V", "exceptionsHolder", "_isCompleting", "_rootCause", "_exceptionsHolder", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xv3.g2$c */
    public static final class c implements InterfaceC84136w1 {

        /* renamed from: e */
        public static final /* synthetic */ AtomicIntegerFieldUpdater f346749e = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* renamed from: f */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f346750f = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");

        /* renamed from: g */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f346751g = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C84093l2 list;

        public c(@NotNull C84093l2 c84093l2, boolean z14, Throwable th4) {
            this.list = c84093l2;
            this._isCompleting$volatile = z14 ? 1 : 0;
            this._rootCause$volatile = th4;
        }

        @Override // xv3.InterfaceC84136w1
        /* renamed from: a */
        public boolean getIsActive() {
            return m264582e() == null;
        }

        /* renamed from: b */
        public final void m264579b(@NotNull Throwable exception) {
            Throwable thM264582e = m264582e();
            if (thM264582e == null) {
                m264589o(exception);
                return;
            }
            if (exception == thM264582e) {
                return;
            }
            Object objM264581d = m264581d();
            if (objM264581d == null) {
                m264588n(exception);
                return;
            }
            if (objM264581d instanceof Throwable) {
                if (exception == objM264581d) {
                    return;
                }
                ArrayList<Throwable> arrayListM264580c = m264580c();
                arrayListM264580c.add(objM264581d);
                arrayListM264580c.add(exception);
                m264588n(arrayListM264580c);
                return;
            }
            if (objM264581d instanceof ArrayList) {
                ((ArrayList) objM264581d).add(exception);
                return;
            }
            throw new IllegalStateException(("State is " + objM264581d).toString());
        }

        /* renamed from: c */
        public final ArrayList<Throwable> m264580c() {
            return new ArrayList<>(4);
        }

        /* renamed from: d */
        public final Object m264581d() {
            return f346751g.get(this);
        }

        /* renamed from: e */
        public final Throwable m264582e() {
            return (Throwable) f346750f.get(this);
        }

        @Override // xv3.InterfaceC84136w1
        @NotNull
        public C84093l2 getList() {
            return this.list;
        }

        /* renamed from: i */
        public final boolean m264583i() {
            return m264582e() != null;
        }

        /* renamed from: j */
        public final boolean m264584j() {
            return f346749e.get(this) != 0;
        }

        /* renamed from: k */
        public final boolean m264585k() {
            return m264581d() == C84076h2.f346766e;
        }

        @NotNull
        /* renamed from: l */
        public final List<Throwable> m264586l(Throwable proposedException) {
            ArrayList<Throwable> arrayListM264580c;
            Object objM264581d = m264581d();
            if (objM264581d == null) {
                arrayListM264580c = m264580c();
            } else if (objM264581d instanceof Throwable) {
                ArrayList<Throwable> arrayListM264580c2 = m264580c();
                arrayListM264580c2.add(objM264581d);
                arrayListM264580c = arrayListM264580c2;
            } else {
                if (!(objM264581d instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + objM264581d).toString());
                }
                arrayListM264580c = (ArrayList) objM264581d;
            }
            Throwable thM264582e = m264582e();
            if (thM264582e != null) {
                arrayListM264580c.add(0, thM264582e);
            }
            if (proposedException != null && !Intrinsics.m123810e(proposedException, thM264582e)) {
                arrayListM264580c.add(proposedException);
            }
            m264588n(C84076h2.f346766e);
            return arrayListM264580c;
        }

        /* renamed from: m */
        public final void m264587m(boolean z14) {
            f346749e.set(this, z14 ? 1 : 0);
        }

        /* renamed from: n */
        public final void m264588n(Object obj) {
            f346751g.set(this, obj);
        }

        /* renamed from: o */
        public final void m264589o(Throwable th4) {
            f346750f.set(this, th4);
        }

        @NotNull
        public String toString() {
            return "Finishing[cancelling=" + m264583i() + ", completing=" + m264584j() + ", rootCause=" + m264582e() + ", exceptions=" + m264581d() + ", list=" + getList() + ']';
        }
    }

    /* compiled from: JobSupport.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lkotlin/sequences/SequenceScope;", "Lxv3/b2;", "", "<anonymous>", "(Lkotlin/sequences/SequenceScope;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.JobSupport$children$1", m123675f = "JobSupport.kt", m123676l = {1003, 1005}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: xv3.g2$d */
    public static final class d extends RestrictedSuspendLambda implements Function2<SequenceScope<? super InterfaceC84046b2>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f346753d;

        /* renamed from: e */
        public Object f346754e;

        /* renamed from: f */
        public int f346755f;

        /* renamed from: g */
        public /* synthetic */ Object f346756g;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = C84071g2.this.new d(continuation);
            dVar.f346756g = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0045, code lost:
        
            if (r6.mo130104d(r1, r5) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        
            if (r4.mo130104d(r6, r5) == r0) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            return r0;
         */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x006b -> B:27:0x0081). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007e -> B:27:0x0081). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f346755f
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L2a
                if (r1 == r3) goto L26
                if (r1 != r2) goto L1e
                java.lang.Object r1 = r5.f346754e
                cw3.n r1 = (cw3.C20896n) r1
                java.lang.Object r3 = r5.f346753d
                cw3.m r3 = (cw3.C20894m) r3
                java.lang.Object r4 = r5.f346756g
                kotlin.sequences.SequenceScope r4 = (kotlin.sequences.SequenceScope) r4
                kotlin.ResultKt.m122984b(r6)
                goto L81
            L1e:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L26:
                kotlin.ResultKt.m122984b(r6)
                goto L86
            L2a:
                kotlin.ResultKt.m122984b(r6)
                java.lang.Object r6 = r5.f346756g
                kotlin.sequences.SequenceScope r6 = (kotlin.sequences.SequenceScope) r6
                xv3.g2 r1 = xv3.C84071g2.this
                java.lang.Object r1 = r1.m264567p0()
                boolean r4 = r1 instanceof xv3.C84130v
                if (r4 == 0) goto L48
                xv3.v r1 = (xv3.C84130v) r1
                xv3.w r1 = r1.childJob
                r5.f346755f = r3
                java.lang.Object r5 = r6.mo130104d(r1, r5)
                if (r5 != r0) goto L86
                goto L80
            L48:
                boolean r3 = r1 instanceof xv3.InterfaceC84136w1
                if (r3 == 0) goto L86
                xv3.w1 r1 = (xv3.InterfaceC84136w1) r1
                xv3.l2 r1 = r1.getList()
                if (r1 == 0) goto L86
                java.lang.Object r3 = r1.m61130j()
                java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
                kotlin.jvm.internal.Intrinsics.m123813h(r3, r4)
                cw3.n r3 = (cw3.C20896n) r3
                r4 = r3
                r3 = r1
                r1 = r4
                r4 = r6
            L63:
                boolean r6 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r3)
                if (r6 != 0) goto L86
                boolean r6 = r1 instanceof xv3.C84130v
                if (r6 == 0) goto L81
                r6 = r1
                xv3.v r6 = (xv3.C84130v) r6
                xv3.w r6 = r6.childJob
                r5.f346756g = r4
                r5.f346753d = r3
                r5.f346754e = r1
                r5.f346755f = r2
                java.lang.Object r6 = r4.mo130104d(r6, r5)
                if (r6 != r0) goto L81
            L80:
                return r0
            L81:
                cw3.n r1 = r1.m61131k()
                goto L63
            L86:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: xv3.C84071g2.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(SequenceScope<? super InterfaceC84046b2> sequenceScope, Continuation<? super Unit> continuation) {
            return ((d) create(sequenceScope, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C84071g2(boolean z14) {
        this._state$volatile = z14 ? C84076h2.f346768g : C84076h2.f346767f;
    }

    /* renamed from: Q0 */
    public static /* synthetic */ CancellationException m264522Q0(C84071g2 c84071g2, Throwable th4, String str, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCancellationException");
        }
        if ((i14 & 1) != 0) {
            str = null;
        }
        return c84071g2.m264548P0(th4, str);
    }

    /* renamed from: A0 */
    public final boolean m264527A0(Object proposedUpdate) {
        Object objM264554U0;
        do {
            objM264554U0 = m264554U0(m264567p0(), proposedUpdate);
            if (objM264554U0 == C84076h2.f346762a) {
                return false;
            }
            if (objM264554U0 == C84076h2.f346763b) {
                return true;
            }
        } while (objM264554U0 == C84076h2.f346764c);
        mo61174C(objM264554U0);
        return true;
    }

    /* renamed from: B */
    public final void m264528B(Throwable rootCause, List<? extends Throwable> exceptions) {
        if (exceptions.size() <= 1) {
            return;
        }
        Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(exceptions.size()));
        for (Throwable th4 : exceptions) {
            if (th4 != rootCause && th4 != rootCause && !(th4 instanceof CancellationException) && setNewSetFromMap.add(th4)) {
                C5427b.m25156a(rootCause, th4);
            }
        }
    }

    /* renamed from: B0 */
    public final Object m264529B0(Object proposedUpdate) {
        Object objM264554U0;
        do {
            objM264554U0 = m264554U0(m264567p0(), proposedUpdate);
            if (objM264554U0 == C84076h2.f346762a) {
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + proposedUpdate, m264560a0(proposedUpdate));
            }
        } while (objM264554U0 == C84076h2.f346764c);
        return objM264554U0;
    }

    @NotNull
    /* renamed from: C0 */
    public String mo264408C0() {
        return C84119s0.m264733a(this);
    }

    /* renamed from: D */
    public final Object m264530D(@NotNull Continuation<Object> continuation) throws Throwable {
        Object objM264567p0;
        do {
            objM264567p0 = m264567p0();
            if (!(objM264567p0 instanceof InterfaceC84136w1)) {
                if (objM264567p0 instanceof C84049c0) {
                    throw ((C84049c0) objM264567p0).cause;
                }
                return C84076h2.m264598h(objM264567p0);
            }
        } while (m264545N0(objM264567p0) < 0);
        return m264532E(continuation);
    }

    /* renamed from: D0 */
    public final C84130v m264531D0(C20896n c20896n) {
        while (c20896n.mo61117p()) {
            c20896n = c20896n.m61132l();
        }
        while (true) {
            c20896n = c20896n.m61131k();
            if (!c20896n.mo61117p()) {
                if (c20896n instanceof C84130v) {
                    return (C84130v) c20896n;
                }
                if (c20896n instanceof C84093l2) {
                    return null;
                }
            }
        }
    }

    /* renamed from: E */
    public final Object m264532E(Continuation<Object> continuation) {
        a aVar = new a(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), this);
        aVar.m264689B();
        C84114r.m264726a(aVar, C84061e2.m264512o(this, false, new C84113q2(aVar), 1, null));
        Object objM264711u = aVar.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }

    /* renamed from: E0 */
    public final void m264533E0(C84093l2 list, Throwable cause) throws Throwable {
        m264536G0(cause);
        list.m61126f(4);
        Object objM61130j = list.m61130j();
        Intrinsics.m123813h(objM61130j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (C20896n c20896nM61131k = (C20896n) objM61130j; !Intrinsics.m123810e(c20896nM61131k, list); c20896nM61131k = c20896nM61131k.m61131k()) {
            if ((c20896nM61131k instanceof AbstractC84066f2) && ((AbstractC84066f2) c20896nM61131k).mo264421u()) {
                try {
                    ((AbstractC84066f2) c20896nM61131k).mo264422v(cause);
                } catch (Throwable th4) {
                    if (completionHandlerException != null) {
                        C5427b.m25156a(completionHandlerException, th4);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + c20896nM61131k + " for " + this, th4);
                        Unit unit = Unit.f159932a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            mo264415t0(completionHandlerException);
        }
        m264547P(cause);
    }

    /* renamed from: F */
    public final boolean m264534F(Throwable cause) {
        return m264537H(cause);
    }

    /* renamed from: F0 */
    public final void m264535F0(C84093l2 c84093l2, Throwable th4) throws Throwable {
        c84093l2.m61126f(1);
        Object objM61130j = c84093l2.m61130j();
        Intrinsics.m123813h(objM61130j, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        CompletionHandlerException completionHandlerException = null;
        for (C20896n c20896nM61131k = (C20896n) objM61130j; !Intrinsics.m123810e(c20896nM61131k, c84093l2); c20896nM61131k = c20896nM61131k.m61131k()) {
            if (c20896nM61131k instanceof AbstractC84066f2) {
                try {
                    ((AbstractC84066f2) c20896nM61131k).mo264422v(th4);
                } catch (Throwable th5) {
                    if (completionHandlerException != null) {
                        C5427b.m25156a(completionHandlerException, th5);
                    } else {
                        completionHandlerException = new CompletionHandlerException("Exception in completion handler " + c20896nM61131k + " for " + this, th5);
                        Unit unit = Unit.f159932a;
                    }
                }
            }
        }
        if (completionHandlerException != null) {
            mo264415t0(completionHandlerException);
        }
    }

    /* renamed from: H */
    public final boolean m264537H(Object cause) throws Throwable {
        Object objM264573z0 = C84076h2.f346762a;
        if (mo264460f0() && (objM264573z0 = m264544N(cause)) == C84076h2.f346763b) {
            return true;
        }
        if (objM264573z0 == C84076h2.f346762a) {
            objM264573z0 = m264573z0(cause);
        }
        if (objM264573z0 == C84076h2.f346762a || objM264573z0 == C84076h2.f346763b) {
            return true;
        }
        if (objM264573z0 == C84076h2.f346765d) {
            return false;
        }
        mo61174C(objM264573z0);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [xv3.v1] */
    /* renamed from: J0 */
    public final void m264539J0(C84084j1 state) {
        C84093l2 c84093l2 = new C84093l2();
        if (!state.getIsActive()) {
            c84093l2 = new C84132v1(c84093l2);
        }
        C56828b.m177246a(f346742d, this, state, c84093l2);
    }

    /* renamed from: K */
    public void mo264540K(@NotNull Throwable cause) throws Throwable {
        m264537H(cause);
    }

    /* renamed from: K0 */
    public final void m264541K0(AbstractC84066f2 state) {
        state.m61125e(new C84093l2());
        C56828b.m177246a(f346742d, this, state, state.m61131k());
    }

    /* renamed from: L0 */
    public final void m264542L0(@NotNull AbstractC84066f2 node) {
        Object objM264567p0;
        do {
            objM264567p0 = m264567p0();
            if (!(objM264567p0 instanceof AbstractC84066f2)) {
                if (!(objM264567p0 instanceof InterfaceC84136w1) || ((InterfaceC84136w1) objM264567p0).getList() == null) {
                    return;
                }
                node.m61133q();
                return;
            }
            if (objM264567p0 != node) {
                return;
            }
        } while (!C56828b.m177246a(f346742d, this, objM264567p0, C84076h2.f346768g));
    }

    /* renamed from: M0 */
    public final void m264543M0(InterfaceC84126u interfaceC84126u) {
        f346743e.set(this, interfaceC84126u);
    }

    /* renamed from: N */
    public final Object m264544N(Object cause) {
        Object objM264554U0;
        do {
            Object objM264567p0 = m264567p0();
            if (!(objM264567p0 instanceof InterfaceC84136w1) || ((objM264567p0 instanceof c) && ((c) objM264567p0).m264584j())) {
                return C84076h2.f346762a;
            }
            objM264554U0 = m264554U0(objM264567p0, new C84049c0(m264555V(cause), false, 2, null));
        } while (objM264554U0 == C84076h2.f346764c);
        return objM264554U0;
    }

    /* renamed from: N0 */
    public final int m264545N0(Object state) {
        if (state instanceof C84084j1) {
            if (((C84084j1) state).getIsActive()) {
                return 0;
            }
            if (!C56828b.m177246a(f346742d, this, state, C84076h2.f346768g)) {
                return -1;
            }
            mo264538I0();
            return 1;
        }
        if (!(state instanceof C84132v1)) {
            return 0;
        }
        if (!C56828b.m177246a(f346742d, this, state, ((C84132v1) state).getList())) {
            return -1;
        }
        mo264538I0();
        return 1;
    }

    /* renamed from: O0 */
    public final String m264546O0(Object state) {
        if (!(state instanceof c)) {
            return state instanceof InterfaceC84136w1 ? ((InterfaceC84136w1) state).getIsActive() ? "Active" : "New" : state instanceof C84049c0 ? "Cancelled" : "Completed";
        }
        c cVar = (c) state;
        return cVar.m264583i() ? "Cancelling" : cVar.m264584j() ? "Completing" : "Active";
    }

    /* renamed from: P */
    public final boolean m264547P(Throwable cause) {
        if (mo61176w0()) {
            return true;
        }
        boolean z14 = cause instanceof CancellationException;
        InterfaceC84126u interfaceC84126uM264564j0 = m264564j0();
        return (interfaceC84126uM264564j0 == null || interfaceC84126uM264564j0 == C84101n2.f346793d) ? z14 : interfaceC84126uM264564j0.mo264677b(cause) || z14;
    }

    @NotNull
    /* renamed from: P0 */
    public final CancellationException m264548P0(@NotNull Throwable th4, String str) {
        CancellationException jobCancellationException = th4 instanceof CancellationException ? (CancellationException) th4 : null;
        if (jobCancellationException == null) {
            if (str == null) {
                str = mo264410R();
            }
            jobCancellationException = new JobCancellationException(str, th4, this);
        }
        return jobCancellationException;
    }

    @NotNull
    /* renamed from: R */
    public String mo264410R() {
        return "Job was cancelled";
    }

    @NotNull
    /* renamed from: R0 */
    public final String m264549R0() {
        return mo264408C0() + '{' + m264546O0(m264567p0()) + '}';
    }

    /* renamed from: S */
    public boolean mo30398S(@NotNull Throwable cause) {
        if (cause instanceof CancellationException) {
            return true;
        }
        return m264537H(cause) && getHandlesException();
    }

    /* renamed from: S0 */
    public final boolean m264550S0(InterfaceC84136w1 state, Object update) throws Throwable {
        if (!C56828b.m177246a(f346742d, this, state, C84076h2.m264597g(update))) {
            return false;
        }
        m264536G0(null);
        mo264409H0(update);
        m264551T(state, update);
        return true;
    }

    /* renamed from: T */
    public final void m264551T(InterfaceC84136w1 state, Object update) throws Throwable {
        InterfaceC84126u interfaceC84126uM264564j0 = m264564j0();
        if (interfaceC84126uM264564j0 != null) {
            interfaceC84126uM264564j0.dispose();
            m264543M0(C84101n2.f346793d);
        }
        C84049c0 c84049c0 = update instanceof C84049c0 ? (C84049c0) update : null;
        Throwable th4 = c84049c0 != null ? c84049c0.cause : null;
        if (!(state instanceof AbstractC84066f2)) {
            C84093l2 list = state.getList();
            if (list != null) {
                m264535F0(list, th4);
                return;
            }
            return;
        }
        try {
            ((AbstractC84066f2) state).mo264422v(th4);
        } catch (Throwable th5) {
            mo264415t0(new CompletionHandlerException("Exception in completion handler " + state + " for " + this, th5));
        }
    }

    /* renamed from: T0 */
    public final boolean m264552T0(InterfaceC84136w1 state, Throwable rootCause) throws Throwable {
        C84093l2 c84093l2M264562g0 = m264562g0(state);
        if (c84093l2M264562g0 == null) {
            return false;
        }
        if (!C56828b.m177246a(f346742d, this, state, new c(c84093l2M264562g0, false, rootCause))) {
            return false;
        }
        m264533E0(c84093l2M264562g0, rootCause);
        return true;
    }

    /* renamed from: U */
    public final void m264553U(c state, C84130v lastChild, Object proposedUpdate) {
        C84130v c84130vM264531D0 = m264531D0(lastChild);
        if (c84130vM264531D0 == null || !m264558W0(state, c84130vM264531D0, proposedUpdate)) {
            state.getList().m61126f(2);
            C84130v c84130vM264531D02 = m264531D0(lastChild);
            if (c84130vM264531D02 == null || !m264558W0(state, c84130vM264531D02, proposedUpdate)) {
                mo61174C(m264557W(state, proposedUpdate));
            }
        }
    }

    /* renamed from: U0 */
    public final Object m264554U0(Object state, Object proposedUpdate) {
        return !(state instanceof InterfaceC84136w1) ? C84076h2.f346762a : ((!(state instanceof C84084j1) && !(state instanceof AbstractC84066f2)) || (state instanceof C84130v) || (proposedUpdate instanceof C84049c0)) ? m264556V0((InterfaceC84136w1) state, proposedUpdate) : m264550S0((InterfaceC84136w1) state, proposedUpdate) ? proposedUpdate : C84076h2.f346764c;
    }

    /* renamed from: V */
    public final Throwable m264555V(Object cause) {
        if (cause == null ? true : cause instanceof Throwable) {
            Throwable th4 = (Throwable) cause;
            return th4 == null ? new JobCancellationException(mo264410R(), null, this) : th4;
        }
        Intrinsics.m123813h(cause, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((InterfaceC84109p2) cause).mo264565k0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* renamed from: V0 */
    public final Object m264556V0(InterfaceC84136w1 state, Object proposedUpdate) throws Throwable {
        C84093l2 c84093l2M264562g0 = m264562g0(state);
        if (c84093l2M264562g0 == null) {
            return C84076h2.f346764c;
        }
        c cVar = state instanceof c ? (c) state : null;
        if (cVar == null) {
            cVar = new c(c84093l2M264562g0, false, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (cVar) {
            if (cVar.m264584j()) {
                return C84076h2.f346762a;
            }
            cVar.m264587m(true);
            if (cVar != state && !C56828b.m177246a(f346742d, this, state, cVar)) {
                return C84076h2.f346764c;
            }
            boolean zM264583i = cVar.m264583i();
            C84049c0 c84049c0 = proposedUpdate instanceof C84049c0 ? (C84049c0) proposedUpdate : null;
            if (c84049c0 != null) {
                cVar.m264579b(c84049c0.cause);
            }
            ?? M264582e = zM264583i ? 0 : cVar.m264582e();
            objectRef.f160328d = M264582e;
            Unit unit = Unit.f159932a;
            if (M264582e != 0) {
                m264533E0(c84093l2M264562g0, M264582e);
            }
            C84130v c84130vM264531D0 = m264531D0(c84093l2M264562g0);
            if (c84130vM264531D0 != null && m264558W0(cVar, c84130vM264531D0, proposedUpdate)) {
                return C84076h2.f346763b;
            }
            c84093l2M264562g0.m61126f(2);
            C84130v c84130vM264531D02 = m264531D0(c84093l2M264562g0);
            return (c84130vM264531D02 == null || !m264558W0(cVar, c84130vM264531D02, proposedUpdate)) ? m264557W(cVar, proposedUpdate) : C84076h2.f346763b;
        }
    }

    /* renamed from: W */
    public final Object m264557W(c state, Object proposedUpdate) throws Throwable {
        boolean zM264583i;
        Throwable thM264561b0;
        C84049c0 c84049c0 = proposedUpdate instanceof C84049c0 ? (C84049c0) proposedUpdate : null;
        Throwable th4 = c84049c0 != null ? c84049c0.cause : null;
        synchronized (state) {
            zM264583i = state.m264583i();
            List<Throwable> listM264586l = state.m264586l(th4);
            thM264561b0 = m264561b0(state, listM264586l);
            if (thM264561b0 != null) {
                m264528B(thM264561b0, listM264586l);
            }
        }
        if (thM264561b0 != null && thM264561b0 != th4) {
            proposedUpdate = new C84049c0(thM264561b0, false, 2, null);
        }
        if (thM264561b0 != null && (m264547P(thM264561b0) || mo264568s0(thM264561b0))) {
            Intrinsics.m123813h(proposedUpdate, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            ((C84049c0) proposedUpdate).m264452c();
        }
        if (!zM264583i) {
            m264536G0(thM264561b0);
        }
        mo264409H0(proposedUpdate);
        C56828b.m177246a(f346742d, this, state, C84076h2.m264597g(proposedUpdate));
        m264551T(state, proposedUpdate);
        return proposedUpdate;
    }

    /* renamed from: W0 */
    public final boolean m264558W0(c state, C84130v child, Object proposedUpdate) {
        while (C84056d2.m264477n(child.childJob, false, new b(this, state, child, proposedUpdate)) == C84101n2.f346793d) {
            child = m264531D0(child);
            if (child == null) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: X */
    public final Object m264559X() throws Throwable {
        Object objM264567p0 = m264567p0();
        if (objM264567p0 instanceof InterfaceC84136w1) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (objM264567p0 instanceof C84049c0) {
            throw ((C84049c0) objM264567p0).cause;
        }
        return C84076h2.m264598h(objM264567p0);
    }

    @Override // xv3.InterfaceC84046b2
    @NotNull
    /* renamed from: Y */
    public final InterfaceC84070g1 mo264431Y(boolean onCancelling, boolean invokeImmediately, @NotNull Function1<? super Throwable, Unit> handler) {
        return m264570v0(invokeImmediately, onCancelling ? new C84148z1(handler) : new C84041a2(handler));
    }

    @Override // xv3.InterfaceC84046b2
    @NotNull
    /* renamed from: Z */
    public final CancellationException mo264432Z() {
        Object objM264567p0 = m264567p0();
        if (!(objM264567p0 instanceof c)) {
            if (objM264567p0 instanceof InterfaceC84136w1) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (objM264567p0 instanceof C84049c0) {
                return m264522Q0(this, ((C84049c0) objM264567p0).cause, null, 1, null);
            }
            return new JobCancellationException(C84119s0.m264733a(this) + " has completed normally", null, this);
        }
        Throwable thM264582e = ((c) objM264567p0).m264582e();
        if (thM264582e != null) {
            CancellationException cancellationExceptionM264548P0 = m264548P0(thM264582e, C84119s0.m264733a(this) + " is cancelling");
            if (cancellationExceptionM264548P0 != null) {
                return cancellationExceptionM264548P0;
            }
        }
        throw new IllegalStateException(("Job is still new or active: " + this).toString());
    }

    @Override // xv3.InterfaceC84046b2
    /* renamed from: a */
    public boolean mo264413a() {
        Object objM264567p0 = m264567p0();
        return (objM264567p0 instanceof InterfaceC84136w1) && ((InterfaceC84136w1) objM264567p0).getIsActive();
    }

    /* renamed from: a0 */
    public final Throwable m264560a0(Object obj) {
        C84049c0 c84049c0 = obj instanceof C84049c0 ? (C84049c0) obj : null;
        if (c84049c0 != null) {
            return c84049c0.cause;
        }
        return null;
    }

    /* renamed from: b0 */
    public final Throwable m264561b0(c state, List<? extends Throwable> exceptions) {
        Object next;
        Object obj = null;
        if (exceptions.isEmpty()) {
            if (state.m264583i()) {
                return new JobCancellationException(mo264410R(), null, this);
            }
            return null;
        }
        List<? extends Throwable> list = exceptions;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th4 = (Throwable) next;
        if (th4 != null) {
            return th4;
        }
        Throwable th5 = exceptions.get(0);
        if (th5 instanceof TimeoutCancellationException) {
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next2 = it4.next();
                Throwable th6 = (Throwable) next2;
                if (th6 != th5 && (th6 instanceof TimeoutCancellationException)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th7 = (Throwable) obj;
            if (th7 != null) {
                return th7;
            }
        }
        return th5;
    }

    @Override // xv3.InterfaceC84046b2
    @NotNull
    /* renamed from: c */
    public final Sequence<InterfaceC84046b2> mo264433c() {
        return SequencesKt__SequenceBuilderKt.m130108b(new d(null));
    }

    @Override // xv3.InterfaceC84046b2
    /* renamed from: d */
    public void mo264434d(CancellationException cause) throws Throwable {
        if (cause == null) {
            cause = new JobCancellationException(mo264410R(), null, this);
        }
        mo264540K(cause);
    }

    /* renamed from: e0 */
    public boolean getHandlesException() {
        return true;
    }

    /* renamed from: f0 */
    public boolean mo264460f0() {
        return false;
    }

    @Override // kotlin.coroutines.CoroutineContext
    public <R> R fold(R r14, @NotNull Function2<? super R, ? super CoroutineContext.Element, ? extends R> function2) {
        return (R) InterfaceC84046b2.a.m264440b(this, r14, function2);
    }

    /* renamed from: g0 */
    public final C84093l2 m264562g0(InterfaceC84136w1 state) {
        C84093l2 list = state.getList();
        if (list != null) {
            return list;
        }
        if (state instanceof C84084j1) {
            return new C84093l2();
        }
        if (state instanceof AbstractC84066f2) {
            m264541K0((AbstractC84066f2) state);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + state).toString());
    }

    @Override // kotlin.coroutines.CoroutineContext.Element, kotlin.coroutines.CoroutineContext
    public <E extends CoroutineContext.Element> E get(@NotNull CoroutineContext.Key<E> key) {
        return (E) InterfaceC84046b2.a.m264441c(this, key);
    }

    @Override // kotlin.coroutines.CoroutineContext.Element
    @NotNull
    public final CoroutineContext.Key<?> getKey() {
        return InterfaceC84046b2.INSTANCE;
    }

    /* renamed from: h0 */
    public InterfaceC84046b2 m264563h0() {
        InterfaceC84126u interfaceC84126uM264564j0 = m264564j0();
        if (interfaceC84126uM264564j0 != null) {
            return interfaceC84126uM264564j0.getParent();
        }
        return null;
    }

    @Override // xv3.InterfaceC84046b2
    public final boolean isCancelled() {
        Object objM264567p0 = m264567p0();
        if (objM264567p0 instanceof C84049c0) {
            return true;
        }
        return (objM264567p0 instanceof c) && ((c) objM264567p0).m264583i();
    }

    /* renamed from: j0 */
    public final InterfaceC84126u m264564j0() {
        return (InterfaceC84126u) f346743e.get(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    @Override // xv3.InterfaceC84109p2
    @NotNull
    /* renamed from: k0 */
    public CancellationException mo264565k0() {
        CancellationException cancellationExceptionM264582e;
        Object objM264567p0 = m264567p0();
        if (objM264567p0 instanceof c) {
            cancellationExceptionM264582e = ((c) objM264567p0).m264582e();
        } else if (objM264567p0 instanceof C84049c0) {
            cancellationExceptionM264582e = ((C84049c0) objM264567p0).cause;
        } else {
            if (objM264567p0 instanceof InterfaceC84136w1) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objM264567p0).toString());
            }
            cancellationExceptionM264582e = null;
        }
        CancellationException cancellationException = cancellationExceptionM264582e instanceof CancellationException ? cancellationExceptionM264582e : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        return new JobCancellationException("Parent job is " + m264546O0(objM264567p0), cancellationExceptionM264582e, this);
    }

    @Override // xv3.InterfaceC84046b2
    /* renamed from: l0 */
    public final Object mo264435l0(@NotNull Continuation<? super Unit> continuation) {
        if (m264571x0()) {
            Object objM264572y0 = m264572y0(continuation);
            return objM264572y0 == C23268a.m68194g() ? objM264572y0 : Unit.f159932a;
        }
        C84056d2.m264474k(continuation.getContext());
        return Unit.f159932a;
    }

    @Override // xv3.InterfaceC84046b2
    @NotNull
    /* renamed from: m0 */
    public final InterfaceC84126u mo264436m0(@NotNull InterfaceC84134w child) {
        C84130v c84130v = new C84130v(child);
        c84130v.m264520w(this);
        while (true) {
            Object objM264567p0 = m264567p0();
            if (objM264567p0 instanceof C84084j1) {
                C84084j1 c84084j1 = (C84084j1) objM264567p0;
                if (!c84084j1.getIsActive()) {
                    m264539J0(c84084j1);
                } else if (C56828b.m177246a(f346742d, this, objM264567p0, c84130v)) {
                    return c84130v;
                }
            } else {
                if (!(objM264567p0 instanceof InterfaceC84136w1)) {
                    Object objM264567p02 = m264567p0();
                    C84049c0 c84049c0 = objM264567p02 instanceof C84049c0 ? (C84049c0) objM264567p02 : null;
                    c84130v.mo264422v(c84049c0 != null ? c84049c0.cause : null);
                    return C84101n2.f346793d;
                }
                C84093l2 list = ((InterfaceC84136w1) objM264567p0).getList();
                if (list != null) {
                    if (!list.m61123c(c84130v, 7)) {
                        boolean zM61123c = list.m61123c(c84130v, 3);
                        Object objM264567p03 = m264567p0();
                        if (objM264567p03 instanceof c) {
                            thM264582e = ((c) objM264567p03).m264582e();
                        } else {
                            C84049c0 c84049c02 = objM264567p03 instanceof C84049c0 ? (C84049c0) objM264567p03 : null;
                            if (c84049c02 != null) {
                                thM264582e = c84049c02.cause;
                            }
                        }
                        c84130v.mo264422v(thM264582e);
                        if (!zM61123c) {
                            return C84101n2.f346793d;
                        }
                    }
                    return c84130v;
                }
                Intrinsics.m123813h(objM264567p0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                m264541K0((AbstractC84066f2) objM264567p0);
            }
        }
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext minusKey(@NotNull CoroutineContext.Key<?> key) {
        return InterfaceC84046b2.a.m264442d(this, key);
    }

    @Override // xv3.InterfaceC84134w
    /* renamed from: n0 */
    public final void mo264566n0(@NotNull InterfaceC84109p2 parentJob) throws Throwable {
        m264537H(parentJob);
    }

    /* renamed from: p0 */
    public final Object m264567p0() {
        return f346742d.get(this);
    }

    @Override // kotlin.coroutines.CoroutineContext
    @NotNull
    public CoroutineContext plus(@NotNull CoroutineContext coroutineContext) {
        return InterfaceC84046b2.a.m264443e(this, coroutineContext);
    }

    @Override // xv3.InterfaceC84046b2
    /* renamed from: r */
    public final boolean mo264437r() {
        return !(m264567p0() instanceof InterfaceC84136w1);
    }

    /* renamed from: s0 */
    public boolean mo264568s0(@NotNull Throwable exception) {
        return false;
    }

    @Override // xv3.InterfaceC84046b2
    public final boolean start() {
        int iM264545N0;
        do {
            iM264545N0 = m264545N0(m264567p0());
            if (iM264545N0 == 0) {
                return false;
            }
        } while (iM264545N0 != 1);
        return true;
    }

    @NotNull
    public String toString() {
        return m264549R0() + '@' + C84119s0.m264734b(this);
    }

    /* renamed from: u0 */
    public final void m264569u0(InterfaceC84046b2 parent) {
        if (parent == null) {
            m264543M0(C84101n2.f346793d);
            return;
        }
        parent.start();
        InterfaceC84126u interfaceC84126uMo264436m0 = parent.mo264436m0(this);
        m264543M0(interfaceC84126uMo264436m0);
        if (mo264437r()) {
            interfaceC84126uMo264436m0.dispose();
            m264543M0(C84101n2.f346793d);
        }
    }

    @NotNull
    /* renamed from: v0 */
    public final InterfaceC84070g1 m264570v0(boolean invokeImmediately, @NotNull AbstractC84066f2 node) {
        boolean z14;
        boolean zM61123c;
        node.m264520w(this);
        while (true) {
            Object objM264567p0 = m264567p0();
            z14 = true;
            if (!(objM264567p0 instanceof C84084j1)) {
                if (!(objM264567p0 instanceof InterfaceC84136w1)) {
                    z14 = false;
                    break;
                }
                InterfaceC84136w1 interfaceC84136w1 = (InterfaceC84136w1) objM264567p0;
                C84093l2 list = interfaceC84136w1.getList();
                if (list == null) {
                    Intrinsics.m123813h(objM264567p0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    m264541K0((AbstractC84066f2) objM264567p0);
                } else {
                    if (node.mo264421u()) {
                        c cVar = interfaceC84136w1 instanceof c ? (c) interfaceC84136w1 : null;
                        Throwable thM264582e = cVar != null ? cVar.m264582e() : null;
                        if (thM264582e != null) {
                            if (invokeImmediately) {
                                node.mo264422v(thM264582e);
                            }
                            return C84101n2.f346793d;
                        }
                        zM61123c = list.m61123c(node, 5);
                    } else {
                        zM61123c = list.m61123c(node, 1);
                    }
                    if (zM61123c) {
                        break;
                    }
                }
            } else {
                C84084j1 c84084j1 = (C84084j1) objM264567p0;
                if (!c84084j1.getIsActive()) {
                    m264539J0(c84084j1);
                } else if (C56828b.m177246a(f346742d, this, objM264567p0, node)) {
                    break;
                }
            }
        }
        if (z14) {
            return node;
        }
        if (invokeImmediately) {
            Object objM264567p02 = m264567p0();
            C84049c0 c84049c0 = objM264567p02 instanceof C84049c0 ? (C84049c0) objM264567p02 : null;
            node.mo264422v(c84049c0 != null ? c84049c0.cause : null);
        }
        return C84101n2.f346793d;
    }

    /* renamed from: w0 */
    public boolean mo61176w0() {
        return false;
    }

    @Override // xv3.InterfaceC84046b2
    @NotNull
    /* renamed from: x */
    public final InterfaceC84070g1 mo264438x(@NotNull Function1<? super Throwable, Unit> handler) {
        return m264570v0(true, new C84041a2(handler));
    }

    /* renamed from: x0 */
    public final boolean m264571x0() {
        Object objM264567p0;
        do {
            objM264567p0 = m264567p0();
            if (!(objM264567p0 instanceof InterfaceC84136w1)) {
                return false;
            }
        } while (m264545N0(objM264567p0) < 0);
        return true;
    }

    /* renamed from: y0 */
    public final Object m264572y0(Continuation<? super Unit> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        C84114r.m264726a(c84106p, C84061e2.m264512o(this, false, new C84117r2(c84106p), 1, null));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* renamed from: z0 */
    public final Object m264573z0(Object cause) throws Throwable {
        Throwable thM264555V = null;
        while (true) {
            Object objM264567p0 = m264567p0();
            if (objM264567p0 instanceof c) {
                synchronized (objM264567p0) {
                    if (((c) objM264567p0).m264585k()) {
                        return C84076h2.f346765d;
                    }
                    boolean zM264583i = ((c) objM264567p0).m264583i();
                    if (cause != null || !zM264583i) {
                        if (thM264555V == null) {
                            thM264555V = m264555V(cause);
                        }
                        ((c) objM264567p0).m264579b(thM264555V);
                    }
                    Throwable thM264582e = zM264583i ? null : ((c) objM264567p0).m264582e();
                    if (thM264582e != null) {
                        m264533E0(((c) objM264567p0).getList(), thM264582e);
                    }
                    return C84076h2.f346762a;
                }
            }
            if (!(objM264567p0 instanceof InterfaceC84136w1)) {
                return C84076h2.f346765d;
            }
            if (thM264555V == null) {
                thM264555V = m264555V(cause);
            }
            InterfaceC84136w1 interfaceC84136w1 = (InterfaceC84136w1) objM264567p0;
            if (!interfaceC84136w1.getIsActive()) {
                Object objM264554U0 = m264554U0(objM264567p0, new C84049c0(thM264555V, false, 2, null));
                if (objM264554U0 == C84076h2.f346762a) {
                    throw new IllegalStateException(("Cannot happen in " + objM264567p0).toString());
                }
                if (objM264554U0 != C84076h2.f346764c) {
                    return objM264554U0;
                }
            } else if (m264552T0(interfaceC84136w1, thM264555V)) {
                return C84076h2.f346762a;
            }
        }
    }

    /* renamed from: I0 */
    public void mo264538I0() {
    }

    /* renamed from: C */
    public void mo61174C(Object state) {
    }

    /* renamed from: G0 */
    public void m264536G0(Throwable cause) {
    }

    /* renamed from: H0 */
    public void mo264409H0(Object state) {
    }

    /* renamed from: t0 */
    public void mo264415t0(@NotNull Throwable exception) throws Throwable {
        throw exception;
    }
}
