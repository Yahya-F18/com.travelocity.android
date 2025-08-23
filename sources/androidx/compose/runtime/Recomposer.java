package androidx.compose.runtime;

import androidx.collection.AbstractC1790y0;
import androidx.collection.C1770o0;
import au3.C5427b;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.search.reshop.tracking.TelemetryTags;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C53407a;
import kotlin.C53414b1;
import kotlin.C53419c1;
import kotlin.C53437g;
import kotlin.C53515y0;
import kotlin.C53519z0;
import kotlin.C53520z1;
import kotlin.InterfaceC53507w0;
import kotlin.InterfaceC53514y;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import p500p0.C59140d;
import p500p0.C59141e;
import p523q0.C61729a;
import p523q0.InterfaceC61735g;
import p760y0.AbstractC84449h0;
import p760y0.AbstractC84454k;
import p760y0.AbstractC84456l;
import p760y0.C84438c;
import p760y0.C84446g;
import p795z0.InterfaceC86423a;
import xv3.C84056d2;
import xv3.C84078i;
import xv3.C84106p;
import xv3.C84108p1;
import xv3.InterfaceC84039a0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84098n;
import xv3.InterfaceC84103o0;

/* compiled from: Recomposer.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 ¸\u00012\u00020\u0001:\u0004GUhlB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0017\u001a\u00020\u00072\n\u0010\u0013\u001a\u00060\u0011j\u0002`\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010\u001dJ\u0010\u0010 \u001a\u00020\u0007H\u0082@¢\u0006\u0004\b \u0010!JN\u0010,\u001a\u00020\u00072<\u0010+\u001a8\b\u0001\u0012\u0004\u0012\u00020#\u0012\u0013\u0012\u00110$¢\u0006\f\b%\u0012\b\b&\u0012\u0004\b\b('\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070(\u0012\u0006\u0012\u0004\u0018\u00010)0\"¢\u0006\u0002\b*H\u0082@¢\u0006\u0004\b,\u0010-J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b.\u0010\u001dJ)\u00101\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u00142\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010/H\u0002¢\u0006\u0004\b1\u00102J3\u00106\u001a\b\u0012\u0004\u0012\u00020\u0014032\f\u00105\u001a\b\u0012\u0004\u0012\u000204032\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010/H\u0002¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0002¢\u0006\u0004\b8\u0010\u001aJ#\u0010:\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0007092\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b:\u0010;J3\u0010<\u001a\u000e\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u0007092\u0006\u0010\u001b\u001a\u00020\u00142\u000e\u00100\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010/H\u0002¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\u00072\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0010\u0010B\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bB\u0010!J\r\u0010C\u001a\u00020\u0007¢\u0006\u0004\bC\u0010\u001aJ\u0010\u0010D\u001a\u00020\u0007H\u0086@¢\u0006\u0004\bD\u0010!J%\u0010G\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00142\f\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00070EH\u0010¢\u0006\u0004\bG\u0010HJ\r\u0010I\u001a\u00020\u0007¢\u0006\u0004\bI\u0010\u001aJ\r\u0010J\u001a\u00020\u0007¢\u0006\u0004\bJ\u0010\u001aJ\u001d\u0010N\u001a\u00020\u00072\f\u0010M\u001a\b\u0012\u0004\u0012\u00020L0KH\u0010¢\u0006\u0004\bN\u0010OJ\u0017\u0010P\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0010¢\u0006\u0004\bP\u0010\u001dJ\u0017\u0010Q\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0010¢\u0006\u0004\bQ\u0010\u001dJ\u0017\u0010S\u001a\u00020\u00072\u0006\u0010R\u001a\u000204H\u0010¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00072\u0006\u0010R\u001a\u000204H\u0010¢\u0006\u0004\bU\u0010TJ\u001f\u0010X\u001a\u00020\u00072\u0006\u0010R\u001a\u0002042\u0006\u0010W\u001a\u00020VH\u0010¢\u0006\u0004\bX\u0010YJ\u0017\u0010Z\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0014H\u0010¢\u0006\u0004\bZ\u0010\u001dJ\u0019\u0010[\u001a\u0004\u0018\u00010V2\u0006\u0010R\u001a\u000204H\u0010¢\u0006\u0004\b[\u0010\\R$\u0010b\u001a\u00020]2\u0006\u0010^\u001a\u00020]8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bG\u0010_\u001a\u0004\b`\u0010aR\u0014\u0010e\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010dR\u0014\u0010f\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010j\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001a\u0010p\u001a\b\u0012\u0004\u0012\u00020\u00140o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u001e\u0010r\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010qR\u001c\u0010u\u001a\b\u0012\u0004\u0012\u00020)0/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001a\u0010y\u001a\b\u0012\u0004\u0012\u00020\u00140v8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bw\u0010xR\u001a\u0010{\u001a\b\u0012\u0004\u0012\u00020\u00140o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bz\u0010qR\u001a\u0010}\u001a\b\u0012\u0004\u0012\u0002040o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b|\u0010qR1\u0010\u0082\u0001\u001a\u001c\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u007f\u0012\n\u0012\b\u0012\u0004\u0012\u0002040o0~8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\"\u0010\u0083\u0001\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u00020V0~8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bS\u0010\u0081\u0001R\u001f\u0010\u0084\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010qR \u0010\u0086\u0001\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bX\u0010\u0085\u0001R \u0010\u0088\u0001\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b[\u0010\u0087\u0001R\u0019\u0010\u008b\u0001\u001a\u00030\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bN\u0010\u008a\u0001R\u0018\u0010\u008d\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010 R\u001b\u0010\u0090\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bZ\u0010\u008f\u0001R\u0018\u0010\u0092\u0001\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010 R\u001f\u0010\u0097\u0001\u001a\n\u0012\u0005\u0012\u00030\u0094\u00010\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0017\u0010\u009a\u0001\u001a\u00030\u0098\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bP\u0010\u0099\u0001R\u001d\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\u000f\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0005\b|\u0010\u009d\u0001R\u001c\u0010¡\u0001\u001a\u00070\u009e\u0001R\u00020\u00008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001d\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u0014038BX\u0082\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R\u0016\u0010¦\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¥\u0001\u0010\fR\u0016\u0010¨\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b§\u0001\u0010\fR\u0016\u0010ª\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b©\u0001\u0010\fR\u0016\u0010¬\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b«\u0001\u0010\fR\u0016\u0010®\u0001\u001a\u00020\n8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u00ad\u0001\u0010\fR\u001c\u0010²\u0001\u001a\n\u0012\u0005\u0012\u00030\u0094\u00010¯\u00018F¢\u0006\b\u001a\u0006\b°\u0001\u0010±\u0001R\u0017\u0010´\u0001\u001a\u00030\u0089\u00018PX\u0090\u0004¢\u0006\u0007\u001a\u0005\bz\u0010³\u0001R\u0015\u0010µ\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bl\u0010\fR\u0015\u0010¶\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0015\u0010·\u0001\u001a\u00020\n8PX\u0090\u0004¢\u0006\u0006\u001a\u0004\bs\u0010\f¨\u0006¹\u0001"}, m122960d2 = {"Landroidx/compose/runtime/Recomposer;", "Landroidx/compose/runtime/c;", "Lkotlin/coroutines/CoroutineContext;", "effectCoroutineContext", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "Lxv3/n;", "", "c0", "()Lxv3/n;", "", "w0", "()Z", "Lxv3/b2;", "callingJob", "y0", "(Lxv3/b2;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Ln0/y;", "failedInitialComposition", "recoverable", "s0", "(Ljava/lang/Exception;Ln0/y;Z)V", "b0", "()V", "composition", "z0", "(Ln0/y;)V", "X", "x0", "Z", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "Lxv3/o0;", "Ln0/w0;", "Lkotlin/ParameterName;", "name", "parentFrameClock", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "v0", "(Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o0", "Landroidx/collection/o0;", "modifiedValues", "r0", "(Ln0/y;Landroidx/collection/o0;)Ln0/y;", "", "Ln0/c1;", "references", "q0", "(Ljava/util/List;Landroidx/collection/o0;)Ljava/util/List;", "d0", "Lkotlin/Function1;", "u0", "(Ln0/y;)Lkotlin/jvm/functions/Function1;", "C0", "(Ln0/y;Landroidx/collection/o0;)Lkotlin/jvm/functions/Function1;", "Ly0/c;", "snapshot", "Y", "(Ly0/c;)V", "B0", "a0", "m0", "Lkotlin/Function0;", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/y;Lkotlin/jvm/functions/Function2;)V", "n0", "A0", "", "Lz0/a;", "table", "o", "(Ljava/util/Set;)V", "t", "l", "reference", "k", "(Ln0/c1;)V", "b", "Ln0/b1;", "data", "m", "(Ln0/c1;Ln0/b1;)V", "q", "n", "(Ln0/c1;)Ln0/b1;", "", "<set-?>", "J", "e0", "()J", "changeCount", "Ln0/g;", "Ln0/g;", "broadcastFrameClock", "stateLock", "Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/b2;", "runnerJob", "", "d", "Ljava/lang/Throwable;", "closeCause", "", "_knownCompositions", "Ljava/util/List;", "_knownCompositionsCache", PhoneLaunchActivity.TAG, "Landroidx/collection/o0;", "snapshotInvalidations", "Lp0/b;", "g", "Lp0/b;", "compositionInvalidations", "h", "compositionsAwaitingApply", "i", "compositionValuesAwaitingInsert", "", "Ln0/z0;", "j", "Ljava/util/Map;", "compositionValuesRemoved", "compositionValueStatesAvailable", "failedCompositions", "Ljava/util/Set;", "compositionsRemoved", "Lxv3/n;", "workContinuation", "", "I", "concurrentCompositionsOutstanding", "p", "isClosed", "Landroidx/compose/runtime/Recomposer$b;", "Landroidx/compose/runtime/Recomposer$b;", TelemetryTags.FLIGHT_LISTINGS_ERROR_STATE_FIELD, "r", "frameClockPaused", "Law3/e0;", "Landroidx/compose/runtime/Recomposer$d;", "s", "Law3/e0;", "_state", "Lxv3/a0;", "Lxv3/a0;", "effectJob", "u", "Lkotlin/coroutines/CoroutineContext;", "()Lkotlin/coroutines/CoroutineContext;", "Landroidx/compose/runtime/Recomposer$c;", Defaults.ABLY_VERSION_PARAM, "Landroidx/compose/runtime/Recomposer$c;", "recomposerInfo", "k0", "()Ljava/util/List;", "knownCompositions", "h0", "hasBroadcastFrameClockAwaitersLocked", "g0", "hasBroadcastFrameClockAwaiters", "l0", "shouldKeepRecomposing", "j0", "hasSchedulingWork", "i0", "hasFrameWorkLocked", "Law3/s0;", "f0", "()Law3/s0;", "currentState", "()I", "compoundHashKey", "collectingCallByInformation", "collectingParameterInformation", "collectingSourceInformation", "w", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class Recomposer extends AbstractC3050c {

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: x */
    public static final int f17666x = 8;

    /* renamed from: y */
    @NotNull
    public static final InterfaceC5597e0<InterfaceC61735g<C3038c>> f17667y = C5629u0.m25784a(C61729a.m192529c());

    /* renamed from: z */
    @NotNull
    public static final AtomicReference<Boolean> f17668z = new AtomicReference<>(Boolean.FALSE);

    @NotNull
    private final List<InterfaceC53514y> _knownCompositions;

    /* renamed from: a, reason: from kotlin metadata */
    public long changeCount;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C53437g broadcastFrameClock;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC84046b2 runnerJob;

    /* renamed from: d, reason: from kotlin metadata */
    public Throwable closeCause;

    /* renamed from: e, reason: from kotlin metadata */
    public List<? extends InterfaceC53514y> _knownCompositionsCache;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public C1770o0<Object> snapshotInvalidations;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C59138b<InterfaceC53514y> compositionInvalidations;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC53514y> compositionsAwaitingApply;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final List<C53419c1> compositionValuesAwaitingInsert;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final Map<C53519z0<Object>, List<C53419c1>> compositionValuesRemoved;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Map<C53419c1, C53414b1> compositionValueStatesAvailable;

    /* renamed from: l, reason: from kotlin metadata */
    public List<InterfaceC53514y> failedCompositions;

    /* renamed from: m, reason: from kotlin metadata */
    public Set<InterfaceC53514y> compositionsRemoved;

    /* renamed from: n, reason: from kotlin metadata */
    public InterfaceC84098n<? super Unit> workContinuation;

    /* renamed from: o, reason: from kotlin metadata */
    public int concurrentCompositionsOutstanding;

    /* renamed from: p, reason: from kotlin metadata */
    public boolean isClosed;

    /* renamed from: q, reason: from kotlin metadata */
    public C3037b errorState;

    /* renamed from: r, reason: from kotlin metadata */
    public boolean frameClockPaused;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<EnumC3039d> _state;

    @NotNull
    private final Object stateLock;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84039a0 effectJob;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext effectCoroutineContext;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final C3038c recomposerInfo;

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\n\u001a\u00020\u00072\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\u0002¢\u0006\u0004\b\n\u0010\tR4\u0010\u000f\u001a\"\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f0\u000bj\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\f0\f`\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R$\u0010\u0013\u001a\u0012\u0012\u000e\u0012\f\u0012\b\u0012\u00060\u0004R\u00020\u00050\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/runtime/Recomposer$a;", "", "<init>", "()V", "Landroidx/compose/runtime/Recomposer$c;", "Landroidx/compose/runtime/Recomposer;", "info", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/Recomposer$c;)V", "d", "Ljava/util/concurrent/atomic/AtomicReference;", "", "kotlin.jvm.PlatformType", "Landroidx/compose/runtime/AtomicReference;", "_hotReloadEnabled", "Ljava/util/concurrent/atomic/AtomicReference;", "Law3/e0;", "Lq0/g;", "_runningRecomposers", "Law3/e0;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.Recomposer$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public final void m12439c(C3038c info) {
            InterfaceC61735g interfaceC61735g;
            InterfaceC61735g interfaceC61735gAdd;
            do {
                interfaceC61735g = (InterfaceC61735g) Recomposer.f17667y.getValue();
                interfaceC61735gAdd = interfaceC61735g.add((InterfaceC61735g) info);
                if (interfaceC61735g == interfaceC61735gAdd) {
                    return;
                }
            } while (!Recomposer.f17667y.compareAndSet(interfaceC61735g, interfaceC61735gAdd));
        }

        /* renamed from: d */
        public final void m12440d(C3038c info) {
            InterfaceC61735g interfaceC61735g;
            InterfaceC61735g interfaceC61735gRemove;
            do {
                interfaceC61735g = (InterfaceC61735g) Recomposer.f17667y.getValue();
                interfaceC61735gRemove = interfaceC61735g.remove((InterfaceC61735g) info);
                if (interfaceC61735g == interfaceC61735gRemove) {
                    return;
                }
            } while (!Recomposer.f17667y.compareAndSet(interfaceC61735g, interfaceC61735gRemove));
        }

        public Companion() {
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/runtime/Recomposer$b;", "", "", "recoverable", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "<init>", "(ZLjava/lang/Exception;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "getRecoverable", "()Z", "b", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.Recomposer$b */
    public static final class C3037b {

        /* renamed from: a, reason: from kotlin metadata */
        public final boolean recoverable;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final Exception cause;

        public C3037b(boolean z14, @NotNull Exception exc) {
            this.recoverable = z14;
            this.cause = exc;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public Exception getCause() {
            return this.cause;
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/runtime/Recomposer$c;", "", "<init>", "(Landroidx/compose/runtime/Recomposer;)V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.Recomposer$c */
    public final class C3038c {
        public C3038c() {
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Landroidx/compose/runtime/Recomposer$d;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.Recomposer$d */
    public enum EnumC3039d {
        ShutDown,
        ShuttingDown,
        Inactive,
        InactivePendingWork,
        Idle,
        PendingWork
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.Recomposer$e */
    public static final class C3040e extends Lambda implements Function0<Unit> {
        public C3040e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC84098n interfaceC84098nM12415c0;
            Object obj = Recomposer.this.stateLock;
            Recomposer recomposer = Recomposer.this;
            synchronized (obj) {
                interfaceC84098nM12415c0 = recomposer.m12415c0();
                if (((EnumC3039d) recomposer._state.getValue()).compareTo(EnumC3039d.ShuttingDown) <= 0) {
                    throw C84108p1.m264722a("Recomposer shutdown; frame clock awaiter will never resume", recomposer.closeCause);
                }
            }
            if (interfaceC84098nM12415c0 != null) {
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098nM12415c0.resumeWith(Result.m122974b(Unit.f159932a));
            }
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "throwable", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.Recomposer$f */
    public static final class C3041f extends Lambda implements Function1<Throwable, Unit> {

        /* compiled from: Recomposer.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "runnerJobCause", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: androidx.compose.runtime.Recomposer$f$a */
        public static final class a extends Lambda implements Function1<Throwable, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Recomposer f17703d;

            /* renamed from: e */
            public final /* synthetic */ Throwable f17704e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Recomposer recomposer, Throwable th4) {
                super(1);
                this.f17703d = recomposer;
                this.f17704e = th4;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                invoke2(th4);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th4) {
                Object obj = this.f17703d.stateLock;
                Recomposer recomposer = this.f17703d;
                Throwable th5 = this.f17704e;
                synchronized (obj) {
                    if (th5 == null) {
                        th5 = null;
                    } else if (th4 != null) {
                        try {
                            if (th4 instanceof CancellationException) {
                                th4 = null;
                            }
                            if (th4 != null) {
                                C5427b.m25156a(th5, th4);
                            }
                        } catch (Throwable th6) {
                            throw th6;
                        }
                    }
                    recomposer.closeCause = th5;
                    recomposer._state.setValue(EnumC3039d.ShutDown);
                    Unit unit = Unit.f159932a;
                }
            }
        }

        public C3041f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            InterfaceC84098n interfaceC84098n;
            InterfaceC84098n interfaceC84098n2;
            CancellationException cancellationExceptionM264722a = C84108p1.m264722a("Recomposer effect job completed", th4);
            Object obj = Recomposer.this.stateLock;
            Recomposer recomposer = Recomposer.this;
            synchronized (obj) {
                try {
                    InterfaceC84046b2 interfaceC84046b2 = recomposer.runnerJob;
                    interfaceC84098n = null;
                    if (interfaceC84046b2 != null) {
                        recomposer._state.setValue(EnumC3039d.ShuttingDown);
                        if (recomposer.isClosed) {
                            if (recomposer.workContinuation != null) {
                                interfaceC84098n2 = recomposer.workContinuation;
                            }
                            recomposer.workContinuation = null;
                            interfaceC84046b2.mo264438x(new a(recomposer, th4));
                            interfaceC84098n = interfaceC84098n2;
                        } else {
                            interfaceC84046b2.mo264434d(cancellationExceptionM264722a);
                        }
                        interfaceC84098n2 = null;
                        recomposer.workContinuation = null;
                        interfaceC84046b2.mo264438x(new a(recomposer, th4));
                        interfaceC84098n = interfaceC84098n2;
                    } else {
                        recomposer.closeCause = cancellationExceptionM264722a;
                        recomposer._state.setValue(EnumC3039d.ShutDown);
                        Unit unit = Unit.f159932a;
                    }
                } catch (Throwable th5) {
                    throw th5;
                }
            }
            if (interfaceC84098n != null) {
                Result.Companion companion = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(Unit.f159932a));
            }
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/runtime/Recomposer$d;", "it", "", "<anonymous>", "(Landroidx/compose/runtime/Recomposer$d;)Z"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.runtime.Recomposer$join$2", m123675f = "Recomposer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.runtime.Recomposer$g */
    public static final class C3042g extends SuspendLambda implements Function2<EnumC3039d, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f17705d;

        /* renamed from: e */
        public /* synthetic */ Object f17706e;

        public C3042g(Continuation<? super C3042g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C3042g c3042g = new C3042g(continuation);
            c3042g.f17706e = obj;
            return c3042g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f17705d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return Boxing.m123669a(((EnumC3039d) this.f17706e) == EnumC3039d.ShutDown);
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull EnumC3039d enumC3039d, Continuation<? super Boolean> continuation) {
            return ((C3042g) create(enumC3039d, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.Recomposer$h */
    public static final class C3043h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C1770o0<Object> f17707d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53514y f17708e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3043h(C1770o0<Object> c1770o0, InterfaceC53514y interfaceC53514y) {
            super(0);
            this.f17707d = c1770o0;
            this.f17708e = interfaceC53514y;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C1770o0<Object> c1770o0 = this.f17707d;
            InterfaceC53514y interfaceC53514y = this.f17708e;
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
                            interfaceC53514y.mo12347r(objArr[(i14 << 3) + i16]);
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
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.runtime.Recomposer$i */
    public static final class C3044i extends Lambda implements Function1<Object, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53514y f17709d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3044i(InterfaceC53514y interfaceC53514y) {
            super(1);
            this.f17709d = interfaceC53514y;
        }

        /* renamed from: a */
        public final void m12444a(@NotNull Object obj) {
            this.f17709d.mo12330a(obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m12444a(obj);
            return Unit.f159932a;
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.runtime.Recomposer$recompositionRunner$2", m123675f = "Recomposer.kt", m123676l = {1054}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.Recomposer$j */
    public static final class C3045j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f17710d;

        /* renamed from: e */
        public int f17711e;

        /* renamed from: f */
        public /* synthetic */ Object f17712f;

        /* renamed from: h */
        public final /* synthetic */ Function3<InterfaceC84103o0, InterfaceC53507w0, Continuation<? super Unit>, Object> f17714h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53507w0 f17715i;

        /* compiled from: Recomposer.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.runtime.Recomposer$recompositionRunner$2$3", m123675f = "Recomposer.kt", m123676l = {1055}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.runtime.Recomposer$j$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f17716d;

            /* renamed from: e */
            public /* synthetic */ Object f17717e;

            /* renamed from: f */
            public final /* synthetic */ Function3<InterfaceC84103o0, InterfaceC53507w0, Continuation<? super Unit>, Object> f17718f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53507w0 f17719g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Function3<? super InterfaceC84103o0, ? super InterfaceC53507w0, ? super Continuation<? super Unit>, ? extends Object> function3, InterfaceC53507w0 interfaceC53507w0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f17718f = function3;
                this.f17719g = interfaceC53507w0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f17718f, this.f17719g, continuation);
                aVar.f17717e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f17716d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f17717e;
                    Function3<InterfaceC84103o0, InterfaceC53507w0, Continuation<? super Unit>, Object> function3 = this.f17718f;
                    InterfaceC53507w0 interfaceC53507w0 = this.f17719g;
                    this.f17716d = 1;
                    if (function3.invoke(interfaceC84103o0, interfaceC53507w0, this) == objM68194g) {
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
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: Recomposer.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "", "changed", "Ly0/k;", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Set;Ly0/k;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.runtime.Recomposer$j$b */
        public static final class b extends Lambda implements Function2<Set<? extends Object>, AbstractC84454k, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Recomposer f17720d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Recomposer recomposer) {
                super(2);
                this.f17720d = recomposer;
            }

            /* renamed from: a */
            public final void m12445a(@NotNull Set<? extends Object> set, @NotNull AbstractC84454k abstractC84454k) {
                InterfaceC84098n interfaceC84098nM12415c0;
                Object obj = this.f17720d.stateLock;
                Recomposer recomposer = this.f17720d;
                synchronized (obj) {
                    try {
                        if (((EnumC3039d) recomposer._state.getValue()).compareTo(EnumC3039d.Idle) >= 0) {
                            C1770o0 c1770o0 = recomposer.snapshotInvalidations;
                            if (set instanceof C59140d) {
                                AbstractC1790y0 abstractC1790y0M185097b = ((C59140d) set).m185097b();
                                Object[] objArr = abstractC1790y0M185097b.elements;
                                long[] jArr = abstractC1790y0M185097b.metadata;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i14 = 0;
                                    while (true) {
                                        long j14 = jArr[i14];
                                        if ((((~j14) << 7) & j14 & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int i15 = 8 - ((~(i14 - length)) >>> 31);
                                            for (int i16 = 0; i16 < i15; i16++) {
                                                if ((255 & j14) < 128) {
                                                    Object obj2 = objArr[(i14 << 3) + i16];
                                                    if (!(obj2 instanceof AbstractC84449h0) || ((AbstractC84449h0) obj2).m280462isReadInh_f27i8$runtime_release(C84446g.m265738a(1))) {
                                                        c1770o0.m6185h(obj2);
                                                    }
                                                }
                                                j14 >>= 8;
                                            }
                                            if (i15 != 8) {
                                                break;
                                            }
                                        }
                                        if (i14 == length) {
                                            break;
                                        } else {
                                            i14++;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj3 : set) {
                                    if (!(obj3 instanceof AbstractC84449h0) || ((AbstractC84449h0) obj3).m280462isReadInh_f27i8$runtime_release(C84446g.m265738a(1))) {
                                        c1770o0.m6185h(obj3);
                                    }
                                }
                            }
                            interfaceC84098nM12415c0 = recomposer.m12415c0();
                        } else {
                            interfaceC84098nM12415c0 = null;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                if (interfaceC84098nM12415c0 != null) {
                    Result.Companion companion = Result.INSTANCE;
                    interfaceC84098nM12415c0.resumeWith(Result.m122974b(Unit.f159932a));
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Set<? extends Object> set, AbstractC84454k abstractC84454k) {
                m12445a(set, abstractC84454k);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C3045j(Function3<? super InterfaceC84103o0, ? super InterfaceC53507w0, ? super Continuation<? super Unit>, ? extends Object> function3, InterfaceC53507w0 interfaceC53507w0, Continuation<? super C3045j> continuation) {
            super(2, continuation);
            this.f17714h = function3;
            this.f17715i = interfaceC53507w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            C3045j c3045j = Recomposer.this.new C3045j(this.f17714h, this.f17715i, continuation);
            c3045j.f17712f = obj;
            return c3045j;
        }

        /* JADX WARN: Removed duplicated region for block: B:56:0x00c8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0099 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) throws java.lang.Throwable {
            /*
                Method dump skipped, instructions count: 230
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.C3045j.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((C3045j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "Ln0/w0;", "parentFrameClock", "", "<anonymous>", "(Lxv3/o0;Ln0/w0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", m123675f = "Recomposer.kt", m123676l = {574, 585}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: androidx.compose.runtime.Recomposer$k */
    public static final class C3046k extends SuspendLambda implements Function3<InterfaceC84103o0, InterfaceC53507w0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f17721d;

        /* renamed from: e */
        public Object f17722e;

        /* renamed from: f */
        public Object f17723f;

        /* renamed from: g */
        public Object f17724g;

        /* renamed from: h */
        public Object f17725h;

        /* renamed from: i */
        public Object f17726i;

        /* renamed from: j */
        public Object f17727j;

        /* renamed from: k */
        public Object f17728k;

        /* renamed from: l */
        public int f17729l;

        /* renamed from: m */
        public /* synthetic */ Object f17730m;

        /* compiled from: Recomposer.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "frameTime", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: androidx.compose.runtime.Recomposer$k$a */
        public static final class a extends Lambda implements Function1<Long, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Recomposer f17732d;

            /* renamed from: e */
            public final /* synthetic */ C1770o0<Object> f17733e;

            /* renamed from: f */
            public final /* synthetic */ C1770o0<InterfaceC53514y> f17734f;

            /* renamed from: g */
            public final /* synthetic */ List<InterfaceC53514y> f17735g;

            /* renamed from: h */
            public final /* synthetic */ List<C53419c1> f17736h;

            /* renamed from: i */
            public final /* synthetic */ C1770o0<InterfaceC53514y> f17737i;

            /* renamed from: j */
            public final /* synthetic */ List<InterfaceC53514y> f17738j;

            /* renamed from: k */
            public final /* synthetic */ C1770o0<InterfaceC53514y> f17739k;

            /* renamed from: l */
            public final /* synthetic */ Set<Object> f17740l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Recomposer recomposer, C1770o0<Object> c1770o0, C1770o0<InterfaceC53514y> c1770o02, List<InterfaceC53514y> list, List<C53419c1> list2, C1770o0<InterfaceC53514y> c1770o03, List<InterfaceC53514y> list3, C1770o0<InterfaceC53514y> c1770o04, Set<? extends Object> set) {
                super(1);
                this.f17732d = recomposer;
                this.f17733e = c1770o0;
                this.f17734f = c1770o02;
                this.f17735g = list;
                this.f17736h = list2;
                this.f17737i = c1770o03;
                this.f17738j = list3;
                this.f17739k = c1770o04;
                this.f17740l = set;
            }

            /* JADX WARN: Removed duplicated region for block: B:100:0x0187  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x0211 A[Catch: all -> 0x00d9, PHI: r2
  0x0211: PHI (r2v16 androidx.compose.runtime.Recomposer) = (r2v0 androidx.compose.runtime.Recomposer), (r2v4 androidx.compose.runtime.Recomposer) binds: [B:102:0x018f, B:131:0x01f1] A[DONT_GENERATE, DONT_INLINE], TryCatch #17 {all -> 0x00d9, blocks: (B:11:0x0049, B:12:0x0050, B:22:0x007b, B:23:0x007c, B:24:0x0082, B:26:0x008b, B:29:0x0096, B:31:0x009f, B:43:0x00d5, B:57:0x00f7, B:58:0x00fa, B:52:0x00ec, B:59:0x00fb, B:95:0x017c, B:98:0x0183, B:99:0x0186, B:88:0x0164, B:101:0x018b, B:137:0x0206, B:140:0x020d, B:141:0x0210, B:130:0x01ee, B:142:0x0211, B:143:0x0215, B:145:0x0219, B:146:0x021a, B:148:0x022e, B:149:0x022f, B:161:0x025a, B:163:0x0263, B:192:0x02f5, B:194:0x02fb, B:195:0x02fe, B:197:0x0307, B:203:0x031f, B:167:0x0272, B:168:0x0276, B:191:0x02f4, B:204:0x032c, B:205:0x032d, B:212:0x0343, B:213:0x0346, B:210:0x033d, B:214:0x0347, B:215:0x0348, B:144:0x0216, B:13:0x0051, B:15:0x005b, B:16:0x0060, B:21:0x0072, B:32:0x00a9, B:34:0x00b0, B:39:0x00c2, B:41:0x00c9, B:169:0x0277, B:171:0x0282, B:173:0x028e, B:175:0x0294, B:178:0x029e, B:179:0x02a1, B:181:0x02ad, B:183:0x02bb, B:185:0x02c1, B:189:0x02de, B:188:0x02d0, B:190:0x02e3), top: B:249:0x0049, inners: #9, #11, #12, #13, #18 }] */
            /* JADX WARN: Removed duplicated region for block: B:228:0x0108 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:234:0x0191 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:239:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0155  */
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void m12451a(long r27) {
                /*
                    Method dump skipped, instructions count: 847
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.C3046k.a.m12451a(long):void");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
                m12451a(l14.longValue());
                return Unit.f159932a;
            }
        }

        public C3046k(Continuation<? super C3046k> continuation) {
            super(3, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00bc  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
        /* renamed from: x */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static final void m12448x(androidx.compose.runtime.Recomposer r22, java.util.List<kotlin.InterfaceC53514y> r23, java.util.List<kotlin.C53419c1> r24, java.util.List<kotlin.InterfaceC53514y> r25, androidx.collection.C1770o0<kotlin.InterfaceC53514y> r26, androidx.collection.C1770o0<kotlin.InterfaceC53514y> r27, androidx.collection.C1770o0<java.lang.Object> r28, androidx.collection.C1770o0<kotlin.InterfaceC53514y> r29) {
            /*
                Method dump skipped, instructions count: 269
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.C3046k.m12448x(androidx.compose.runtime.Recomposer, java.util.List, java.util.List, java.util.List, androidx.collection.o0, androidx.collection.o0, androidx.collection.o0, androidx.collection.o0):void");
        }

        /* renamed from: y */
        public static final void m12449y(List<C53419c1> list, Recomposer recomposer) {
            list.clear();
            synchronized (recomposer.stateLock) {
                try {
                    List list2 = recomposer.compositionValuesAwaitingInsert;
                    int size = list2.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        list.add((C53419c1) list2.get(i14));
                    }
                    recomposer.compositionValuesAwaitingInsert.clear();
                    Unit unit = Unit.f159932a;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x010f  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0118  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0101 -> B:24:0x0109). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x010f -> B:12:0x00ac). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.C3046k.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: w, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull InterfaceC53507w0 interfaceC53507w0, Continuation<? super Unit> continuation) {
            C3046k c3046k = Recomposer.this.new C3046k(continuation);
            c3046k.f17730m = interfaceC53507w0;
            return c3046k.invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Recomposer.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.runtime.Recomposer$l */
    public static final class C3047l extends Lambda implements Function1<Object, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53514y f17741d;

        /* renamed from: e */
        public final /* synthetic */ C1770o0<Object> f17742e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3047l(InterfaceC53514y interfaceC53514y, C1770o0<Object> c1770o0) {
            super(1);
            this.f17741d = interfaceC53514y;
            this.f17742e = c1770o0;
        }

        /* renamed from: a */
        public final void m12452a(@NotNull Object obj) {
            this.f17741d.mo12347r(obj);
            C1770o0<Object> c1770o0 = this.f17742e;
            if (c1770o0 != null) {
                c1770o0.m6185h(obj);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m12452a(obj);
            return Unit.f159932a;
        }
    }

    public Recomposer(@NotNull CoroutineContext coroutineContext) {
        C53437g c53437g = new C53437g(new C3040e());
        this.broadcastFrameClock = c53437g;
        this.stateLock = new Object();
        this._knownCompositions = new ArrayList();
        this.snapshotInvalidations = new C1770o0<>(0, 1, null);
        this.compositionInvalidations = new C59138b<>(new InterfaceC53514y[16], 0);
        this.compositionsAwaitingApply = new ArrayList();
        this.compositionValuesAwaitingInsert = new ArrayList();
        this.compositionValuesRemoved = new LinkedHashMap();
        this.compositionValueStatesAvailable = new LinkedHashMap();
        this._state = C5629u0.m25784a(EnumC3039d.Inactive);
        InterfaceC84039a0 interfaceC84039a0M264464a = C84056d2.m264464a((InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE));
        interfaceC84039a0M264464a.mo264438x(new C3041f());
        this.effectJob = interfaceC84039a0M264464a;
        this.effectCoroutineContext = coroutineContext.plus(c53437g).plus(interfaceC84039a0M264464a);
        this.recomposerInfo = new C3038c();
    }

    /* renamed from: p0 */
    public static final void m12399p0(List<C53419c1> list, Recomposer recomposer, InterfaceC53514y interfaceC53514y) {
        list.clear();
        synchronized (recomposer.stateLock) {
            try {
                Iterator<C53419c1> it = recomposer.compositionValuesAwaitingInsert.iterator();
                while (it.hasNext()) {
                    C53419c1 next = it.next();
                    if (Intrinsics.m123810e(next.getComposition(), interfaceC53514y)) {
                        list.add(next);
                        it.remove();
                    }
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: t0 */
    public static /* synthetic */ void m12400t0(Recomposer recomposer, Exception exc, InterfaceC53514y interfaceC53514y, boolean z14, int i14, Object obj) throws Exception {
        if ((i14 & 2) != 0) {
            interfaceC53514y = null;
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        recomposer.m12430s0(exc, interfaceC53514y, z14);
    }

    /* renamed from: A0 */
    public final void m12407A0() {
        InterfaceC84098n<Unit> interfaceC84098nM12415c0;
        synchronized (this.stateLock) {
            if (this.frameClockPaused) {
                this.frameClockPaused = false;
                interfaceC84098nM12415c0 = m12415c0();
            } else {
                interfaceC84098nM12415c0 = null;
            }
        }
        if (interfaceC84098nM12415c0 != null) {
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098nM12415c0.resumeWith(Result.m122974b(Unit.f159932a));
        }
    }

    /* renamed from: B0 */
    public final Object m12408B0(@NotNull Continuation<? super Unit> continuation) {
        Object objM12432v0 = m12432v0(new C3046k(null), continuation);
        return objM12432v0 == C23268a.m68194g() ? objM12432v0 : Unit.f159932a;
    }

    /* renamed from: C0 */
    public final Function1<Object, Unit> m12409C0(InterfaceC53514y composition, C1770o0<Object> modifiedValues) {
        return new C3047l(composition, modifiedValues);
    }

    /* renamed from: X */
    public final void m12410X(InterfaceC53514y composition) {
        this._knownCompositions.add(composition);
        this._knownCompositionsCache = null;
    }

    /* renamed from: Y */
    public final void m12411Y(C84438c snapshot) {
        try {
            if (snapshot.mo265674C() instanceof AbstractC84456l.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            snapshot.mo265678d();
        }
    }

    /* renamed from: Z */
    public final Object m12412Z(Continuation<? super Unit> continuation) {
        C84106p c84106p;
        if (m12422j0()) {
            return Unit.f159932a;
        }
        C84106p c84106p2 = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p2.m264689B();
        synchronized (this.stateLock) {
            if (m12422j0()) {
                c84106p = c84106p2;
            } else {
                this.workContinuation = c84106p2;
                c84106p = null;
            }
        }
        if (c84106p != null) {
            Result.Companion companion = Result.INSTANCE;
            c84106p.resumeWith(Result.m122974b(Unit.f159932a));
        }
        Object objM264711u = c84106p2.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: a */
    public void mo12290a(@NotNull InterfaceC53514y composition, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content) throws Exception {
        boolean zMo12346q = composition.mo12346q();
        try {
            AbstractC84454k.Companion companion = AbstractC84454k.INSTANCE;
            C84438c c84438cM265777o = companion.m265777o(m12431u0(composition), m12409C0(composition, null));
            try {
                AbstractC84454k abstractC84454kM265755l = c84438cM265777o.m265755l();
                try {
                    composition.mo12337h(content);
                    Unit unit = Unit.f159932a;
                    c84438cM265777o.m265757s(abstractC84454kM265755l);
                    m12411Y(c84438cM265777o);
                    if (!zMo12346q) {
                        companion.m265771g();
                    }
                    synchronized (this.stateLock) {
                        if (this._state.getValue().compareTo(EnumC3039d.ShuttingDown) > 0 && !m12423k0().contains(composition)) {
                            m12410X(composition);
                        }
                    }
                    try {
                        m12427o0(composition);
                        try {
                            composition.mo12345p();
                            composition.mo12338i();
                            if (zMo12346q) {
                                return;
                            }
                            companion.m265771g();
                        } catch (Exception e14) {
                            m12400t0(this, e14, null, false, 6, null);
                        }
                    } catch (Exception e15) {
                        m12430s0(e15, composition, true);
                    }
                } catch (Throwable th4) {
                    c84438cM265777o.m265757s(abstractC84454kM265755l);
                    throw th4;
                }
            } catch (Throwable th5) {
                m12411Y(c84438cM265777o);
                throw th5;
            }
        } catch (Exception e16) {
            m12430s0(e16, composition, true);
        }
    }

    /* renamed from: a0 */
    public final void m12413a0() {
        synchronized (this.stateLock) {
            try {
                if (this._state.getValue().compareTo(EnumC3039d.Idle) >= 0) {
                    this._state.setValue(EnumC3039d.ShuttingDown);
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        InterfaceC84046b2.a.m264439a(this.effectJob, null, 1, null);
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: b */
    public void mo12291b(@NotNull C53419c1 reference) {
        synchronized (this.stateLock) {
            C53520z1.m167696a(this.compositionValuesRemoved, reference.m167380c(), reference);
        }
    }

    /* renamed from: b0 */
    public final void m12414b0() {
        this._knownCompositions.clear();
        this._knownCompositionsCache = C41063f.m123527n();
    }

    /* renamed from: c0 */
    public final InterfaceC84098n<Unit> m12415c0() {
        EnumC3039d enumC3039d;
        int i14 = 0;
        int i15 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (this._state.getValue().compareTo(EnumC3039d.ShuttingDown) <= 0) {
            m12414b0();
            this.snapshotInvalidations = new C1770o0<>(i14, i15, defaultConstructorMarker);
            this.compositionInvalidations.m185073k();
            this.compositionsAwaitingApply.clear();
            this.compositionValuesAwaitingInsert.clear();
            this.failedCompositions = null;
            InterfaceC84098n<? super Unit> interfaceC84098n = this.workContinuation;
            if (interfaceC84098n != null) {
                InterfaceC84098n.a.m264674a(interfaceC84098n, null, 1, null);
            }
            this.workContinuation = null;
            this.errorState = null;
            return null;
        }
        if (this.errorState != null) {
            enumC3039d = EnumC3039d.Inactive;
        } else if (this.runnerJob == null) {
            this.snapshotInvalidations = new C1770o0<>(i14, i15, defaultConstructorMarker);
            this.compositionInvalidations.m185073k();
            enumC3039d = m12420h0() ? EnumC3039d.InactivePendingWork : EnumC3039d.Inactive;
        } else {
            enumC3039d = (this.compositionInvalidations.m185082t() || this.snapshotInvalidations.m6298e() || !this.compositionsAwaitingApply.isEmpty() || !this.compositionValuesAwaitingInsert.isEmpty() || this.concurrentCompositionsOutstanding > 0 || m12420h0()) ? EnumC3039d.PendingWork : EnumC3039d.Idle;
        }
        this._state.setValue(enumC3039d);
        if (enumC3039d != EnumC3039d.PendingWork) {
            return null;
        }
        InterfaceC84098n interfaceC84098n2 = this.workContinuation;
        this.workContinuation = null;
        return interfaceC84098n2;
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: d */
    public boolean mo12293d() {
        return f17668z.get().booleanValue();
    }

    /* renamed from: d0 */
    public final void m12416d0() {
        int i14;
        List listM123527n;
        synchronized (this.stateLock) {
            try {
                if (this.compositionValuesRemoved.isEmpty()) {
                    listM123527n = C41063f.m123527n();
                } else {
                    List listM123538A = C41064g.m123538A(this.compositionValuesRemoved.values());
                    this.compositionValuesRemoved.clear();
                    listM123527n = new ArrayList(listM123538A.size());
                    int size = listM123538A.size();
                    for (int i15 = 0; i15 < size; i15++) {
                        C53419c1 c53419c1 = (C53419c1) listM123538A.get(i15);
                        listM123527n.add(TuplesKt.m122991a(c53419c1, this.compositionValueStatesAvailable.get(c53419c1)));
                    }
                    this.compositionValueStatesAvailable.clear();
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        int size2 = listM123527n.size();
        for (i14 = 0; i14 < size2; i14++) {
            Pair pair = (Pair) listM123527n.get(i14);
            C53419c1 c53419c12 = (C53419c1) pair.m122967a();
            C53414b1 c53414b1 = (C53414b1) pair.m122968b();
            if (c53414b1 != null) {
                c53419c12.getComposition().mo12339j(c53414b1);
            }
        }
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: e */
    public boolean mo12294e() {
        return false;
    }

    /* renamed from: e0, reason: from getter */
    public final long getChangeCount() {
        return this.changeCount;
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: f */
    public boolean mo12295f() {
        return false;
    }

    @NotNull
    /* renamed from: f0 */
    public final InterfaceC5625s0<EnumC3039d> m12418f0() {
        return this._state;
    }

    /* renamed from: g0 */
    public final boolean m12419g0() {
        boolean zM12420h0;
        synchronized (this.stateLock) {
            zM12420h0 = m12420h0();
        }
        return zM12420h0;
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: h */
    public int mo12297h() {
        return 1000;
    }

    /* renamed from: h0 */
    public final boolean m12420h0() {
        return !this.frameClockPaused && this.broadcastFrameClock.m167417q();
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    @NotNull
    /* renamed from: i, reason: from getter */
    public CoroutineContext getEffectCoroutineContext() {
        return this.effectCoroutineContext;
    }

    /* renamed from: i0 */
    public final boolean m12421i0() {
        return this.compositionInvalidations.m185082t() || m12420h0();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001e  */
    /* renamed from: j0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m12422j0() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.stateLock
            monitor-enter(r0)
            androidx.collection.o0<java.lang.Object> r1 = r2.snapshotInvalidations     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r1.m6298e()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            p0.b<n0.y> r1 = r2.compositionInvalidations     // Catch: java.lang.Throwable -> L1c
            boolean r1 = r1.m185082t()     // Catch: java.lang.Throwable -> L1c
            if (r1 != 0) goto L1e
            boolean r2 = r2.m12420h0()     // Catch: java.lang.Throwable -> L1c
            if (r2 == 0) goto L1a
            goto L1e
        L1a:
            r2 = 0
            goto L1f
        L1c:
            r2 = move-exception
            goto L21
        L1e:
            r2 = 1
        L1f:
            monitor-exit(r0)
            return r2
        L21:
            monitor-exit(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.m12422j0():boolean");
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: k */
    public void mo12300k(@NotNull C53419c1 reference) {
        InterfaceC84098n<Unit> interfaceC84098nM12415c0;
        synchronized (this.stateLock) {
            this.compositionValuesAwaitingInsert.add(reference);
            interfaceC84098nM12415c0 = m12415c0();
        }
        if (interfaceC84098nM12415c0 != null) {
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098nM12415c0.resumeWith(Result.m122974b(Unit.f159932a));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k0 */
    public final List<InterfaceC53514y> m12423k0() {
        List list = this._knownCompositionsCache;
        List list2 = list;
        if (list == null) {
            List<InterfaceC53514y> list3 = this._knownCompositions;
            List listM123527n = list3.isEmpty() ? C41063f.m123527n() : new ArrayList(list3);
            this._knownCompositionsCache = listM123527n;
            list2 = listM123527n;
        }
        return list2;
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: l */
    public void mo12301l(@NotNull InterfaceC53514y composition) {
        InterfaceC84098n<Unit> interfaceC84098nM12415c0;
        synchronized (this.stateLock) {
            if (this.compositionInvalidations.m185074l(composition)) {
                interfaceC84098nM12415c0 = null;
            } else {
                this.compositionInvalidations.m185067c(composition);
                interfaceC84098nM12415c0 = m12415c0();
            }
        }
        if (interfaceC84098nM12415c0 != null) {
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098nM12415c0.resumeWith(Result.m122974b(Unit.f159932a));
        }
    }

    /* renamed from: l0 */
    public final boolean m12424l0() {
        boolean z14;
        synchronized (this.stateLock) {
            z14 = this.isClosed;
        }
        if (!z14) {
            return true;
        }
        Iterator<InterfaceC84046b2> it = this.effectJob.mo264433c().iterator();
        while (it.hasNext()) {
            if (it.next().mo264413a()) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: m */
    public void mo12302m(@NotNull C53419c1 reference, @NotNull C53414b1 data) {
        synchronized (this.stateLock) {
            this.compositionValueStatesAvailable.put(reference, data);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: m0 */
    public final Object m12425m0(@NotNull Continuation<? super Unit> continuation) {
        Object objM25654E = C5608k.m25654E(m12418f0(), new C3042g(null), continuation);
        return objM25654E == C23268a.m68194g() ? objM25654E : Unit.f159932a;
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: n */
    public C53414b1 mo12303n(@NotNull C53419c1 reference) {
        C53414b1 c53414b1Remove;
        synchronized (this.stateLock) {
            c53414b1Remove = this.compositionValueStatesAvailable.remove(reference);
        }
        return c53414b1Remove;
    }

    /* renamed from: n0 */
    public final void m12426n0() {
        synchronized (this.stateLock) {
            this.frameClockPaused = true;
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: o0 */
    public final void m12427o0(InterfaceC53514y composition) {
        synchronized (this.stateLock) {
            List<C53419c1> list = this.compositionValuesAwaitingInsert;
            int size = list.size();
            for (int i14 = 0; i14 < size; i14++) {
                if (Intrinsics.m123810e(list.get(i14).getComposition(), composition)) {
                    Unit unit = Unit.f159932a;
                    ArrayList arrayList = new ArrayList();
                    m12399p0(arrayList, this, composition);
                    while (!arrayList.isEmpty()) {
                        m12428q0(arrayList, null);
                        m12399p0(arrayList, this, composition);
                    }
                    return;
                }
            }
        }
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: q */
    public void mo12306q(@NotNull InterfaceC53514y composition) {
        synchronized (this.stateLock) {
            try {
                Set linkedHashSet = this.compositionsRemoved;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.compositionsRemoved = linkedHashSet;
                }
                linkedHashSet.add(composition);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b4, code lost:
    
        r1 = r7.size();
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b9, code lost:
    
        if (r6 >= r1) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c5, code lost:
    
        if (r7.get(r6).m122971f() == null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
    
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ca, code lost:
    
        r1 = new java.util.ArrayList(r7.size());
        r6 = r7.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00d8, code lost:
    
        if (r8 >= r6) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        r9 = r7.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e4, code lost:
    
        if (r9.m122971f() != null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e6, code lost:
    
        r9 = r9.m122970e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ef, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r9 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f2, code lost:
    
        r1.add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f5, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f8, code lost:
    
        r6 = r13.stateLock;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00fa, code lost:
    
        monitor-enter(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fb, code lost:
    
        kotlin.collections.C41068k.m123544E(r13.compositionValuesAwaitingInsert, r1);
        r1 = kotlin.Unit.f159932a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0104, code lost:
    
        monitor-exit(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0105, code lost:
    
        r1 = new java.util.ArrayList(r7.size());
        r6 = r7.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0113, code lost:
    
        if (r8 >= r6) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0115, code lost:
    
        r9 = r7.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0120, code lost:
    
        if (r9.m122971f() == null) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0122, code lost:
    
        r1.add(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0125, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0128, code lost:
    
        r7 = r1;
     */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<kotlin.InterfaceC53514y> m12428q0(java.util.List<kotlin.C53419c1> r14, androidx.collection.C1770o0<java.lang.Object> r15) {
        /*
            Method dump skipped, instructions count: 337
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.Recomposer.m12428q0(java.util.List, androidx.collection.o0):java.util.List");
    }

    /* renamed from: r0 */
    public final InterfaceC53514y m12429r0(InterfaceC53514y composition, C1770o0<Object> modifiedValues) {
        Set<InterfaceC53514y> set;
        if (composition.mo12346q() || composition.getDisposed() || ((set = this.compositionsRemoved) != null && set.contains(composition))) {
            return null;
        }
        C84438c c84438cM265777o = AbstractC84454k.INSTANCE.m265777o(m12431u0(composition), m12409C0(composition, modifiedValues));
        try {
            AbstractC84454k abstractC84454kM265755l = c84438cM265777o.m265755l();
            if (modifiedValues != null) {
                try {
                    if (modifiedValues.m6298e()) {
                        composition.mo12343n(new C3043h(modifiedValues, composition));
                    }
                } catch (Throwable th4) {
                    c84438cM265777o.m265757s(abstractC84454kM265755l);
                    throw th4;
                }
            }
            boolean zMo12341l = composition.mo12341l();
            c84438cM265777o.m265757s(abstractC84454kM265755l);
            if (zMo12341l) {
                return composition;
            }
            return null;
        } finally {
            m12411Y(c84438cM265777o);
        }
    }

    /* renamed from: s0 */
    public final void m12430s0(Exception e14, InterfaceC53514y failedInitialComposition, boolean recoverable) throws Exception {
        int i14 = 0;
        if (!f17668z.get().booleanValue() || (e14 instanceof ComposeRuntimeError)) {
            synchronized (this.stateLock) {
                C3037b c3037b = this.errorState;
                if (c3037b != null) {
                    throw c3037b.getCause();
                }
                this.errorState = new C3037b(false, e14);
                Unit unit = Unit.f159932a;
            }
            throw e14;
        }
        synchronized (this.stateLock) {
            try {
                C53407a.m167361f("Error was captured in composition while live edit was enabled.", e14);
                this.compositionsAwaitingApply.clear();
                this.compositionInvalidations.m185073k();
                this.snapshotInvalidations = new C1770o0<>(i14, 1, null);
                this.compositionValuesAwaitingInsert.clear();
                this.compositionValuesRemoved.clear();
                this.compositionValueStatesAvailable.clear();
                this.errorState = new C3037b(recoverable, e14);
                if (failedInitialComposition != null) {
                    m12434x0(failedInitialComposition);
                }
                m12415c0();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: t */
    public void mo12309t(@NotNull InterfaceC53514y composition) {
        synchronized (this.stateLock) {
            m12436z0(composition);
            this.compositionInvalidations.m185085w(composition);
            this.compositionsAwaitingApply.remove(composition);
            Unit unit = Unit.f159932a;
        }
    }

    /* renamed from: u0 */
    public final Function1<Object, Unit> m12431u0(InterfaceC53514y composition) {
        return new C3044i(composition);
    }

    /* renamed from: v0 */
    public final Object m12432v0(Function3<? super InterfaceC84103o0, ? super InterfaceC53507w0, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super Unit> continuation) {
        Object objM264606g = C84078i.m264606g(this.broadcastFrameClock, new C3045j(function3, C53515y0.m167689a(continuation.getContext()), null), continuation);
        return objM264606g == C23268a.m68194g() ? objM264606g : Unit.f159932a;
    }

    /* renamed from: w0 */
    public final boolean m12433w0() {
        List<InterfaceC53514y> listM12423k0;
        boolean zM12421i0;
        synchronized (this.stateLock) {
            if (this.snapshotInvalidations.m6297d()) {
                return m12421i0();
            }
            Set<? extends Object> setM185099a = C59141e.m185099a(this.snapshotInvalidations);
            DefaultConstructorMarker defaultConstructorMarker = null;
            int i14 = 1;
            int i15 = 0;
            this.snapshotInvalidations = new C1770o0<>(i15, i14, defaultConstructorMarker);
            synchronized (this.stateLock) {
                listM12423k0 = m12423k0();
            }
            try {
                int size = listM12423k0.size();
                for (int i16 = 0; i16 < size; i16++) {
                    listM12423k0.get(i16).mo12344o(setM185099a);
                    if (this._state.getValue().compareTo(EnumC3039d.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.stateLock) {
                    this.snapshotInvalidations = new C1770o0<>(i15, i14, defaultConstructorMarker);
                    Unit unit = Unit.f159932a;
                }
                synchronized (this.stateLock) {
                    if (m12415c0() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zM12421i0 = m12421i0();
                }
                return zM12421i0;
            } catch (Throwable th4) {
                synchronized (this.stateLock) {
                    this.snapshotInvalidations.m6187j(setM185099a);
                    throw th4;
                }
            }
        }
    }

    /* renamed from: x0 */
    public final void m12434x0(InterfaceC53514y composition) {
        List arrayList = this.failedCompositions;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.failedCompositions = arrayList;
        }
        if (!arrayList.contains(composition)) {
            arrayList.add(composition);
        }
        m12436z0(composition);
    }

    /* renamed from: y0 */
    public final void m12435y0(InterfaceC84046b2 callingJob) {
        synchronized (this.stateLock) {
            Throwable th4 = this.closeCause;
            if (th4 != null) {
                throw th4;
            }
            if (this._state.getValue().compareTo(EnumC3039d.ShuttingDown) <= 0) {
                throw new IllegalStateException("Recomposer shut down");
            }
            if (this.runnerJob != null) {
                throw new IllegalStateException("Recomposer already running");
            }
            this.runnerJob = callingJob;
            m12415c0();
        }
    }

    /* renamed from: z0 */
    public final void m12436z0(InterfaceC53514y composition) {
        this._knownCompositions.remove(composition);
        this._knownCompositionsCache = null;
    }

    @Override // androidx.compose.runtime.AbstractC3050c
    /* renamed from: o */
    public void mo12304o(@NotNull Set<InterfaceC86423a> table) {
    }
}
