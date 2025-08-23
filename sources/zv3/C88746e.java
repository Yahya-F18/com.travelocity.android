package zv3;

import au3.C5427b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import cw3.AbstractC20872b;
import cw3.AbstractC20909z;
import cw3.C20870a;
import cw3.C20871a0;
import cw3.C20873b0;
import cw3.C20886i;
import cw3.C20905v;
import du3.C23268a;
import hw3.C33246g;
import hw3.C33248i;
import hw3.EnumC33251l;
import hw3.InterfaceC33245f;
import hw3.InterfaceC33249j;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.channels.ClosedReceiveChannelException;
import kotlinx.coroutines.channels.ClosedSendChannelException;
import kotlinx.coroutines.internal.UndeliveredElementException;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;
import xv3.C84106p;
import xv3.C84114r;
import xv3.InterfaceC84067f3;
import xv3.InterfaceC84098n;

/* compiled from: BufferedChannel.kt */
@Metadata(m122959d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b5\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0003<Þ\u0001B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\"\b\u0002\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u0007¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\f\u0010\rJ6\u0010\u0013\u001a\u00020\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J%\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJG\u0010 \u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!JG\u0010\"\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0011H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010%J\u001b\u0010(\u001a\u00020\u001e*\u00020\u001c2\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0004\b(\u0010)J=\u0010-\u001a\u00118\u0000¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b-\u0010.J)\u0010/\u001a\u00020\u0006*\u00020\u00152\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b/\u0010\u0017J\u001d\u00100\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b0\u00101J4\u00103\u001a\b\u0012\u0004\u0012\u00028\u0000022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b3\u0010.J#\u00104\u001a\u00020\u00062\u0012\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000020\u0018H\u0002¢\u0006\u0004\b4\u00101J9\u00105\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b5\u00106J9\u00107\u001a\u0004\u0018\u00010\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010*\u001a\u00020\u00112\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\b7\u00106J)\u00108\u001a\u00020\u001e*\u00020\u001c2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u0003H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H\u0002¢\u0006\u0004\b:\u0010;J-\u0010=\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0004\b=\u0010>J-\u0010?\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010<\u001a\u00020\u0011H\u0002¢\u0006\u0004\b?\u0010>J\u0019\u0010A\u001a\u00020\u00062\b\b\u0002\u0010@\u001a\u00020\u0011H\u0002¢\u0006\u0004\bA\u0010BJ%\u0010F\u001a\u00020\u00062\n\u0010D\u001a\u0006\u0012\u0002\b\u00030C2\b\u0010E\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bF\u0010GJ\u001b\u0010H\u001a\u00020\u00062\n\u0010D\u001a\u0006\u0012\u0002\b\u00030CH\u0002¢\u0006\u0004\bH\u0010IJ%\u0010K\u001a\u0004\u0018\u00010\u001c2\b\u0010E\u001a\u0004\u0018\u00010\u001c2\b\u0010J\u001a\u0004\u0018\u00010\u001cH\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020\u0006H\u0002¢\u0006\u0004\bM\u0010;J\u000f\u0010N\u001a\u00020\u0006H\u0002¢\u0006\u0004\bN\u0010;J\u000f\u0010O\u001a\u00020\u0006H\u0002¢\u0006\u0004\bO\u0010;J\u000f\u0010P\u001a\u00020\u0006H\u0002¢\u0006\u0004\bP\u0010;J\u000f\u0010Q\u001a\u00020\u0006H\u0002¢\u0006\u0004\bQ\u0010;J\u001d\u0010S\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010R\u001a\u00020\u0011H\u0002¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u0011H\u0002¢\u0006\u0004\bU\u0010BJ\u0015\u0010V\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bV\u0010WJ\u001d\u0010Y\u001a\u00020\u00112\f\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bY\u0010ZJ\u001d\u0010[\u001a\u00020\u00062\f\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\b[\u0010\\J%\u0010^\u001a\u00020\u00062\f\u0010X\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010]\u001a\u00020\u0011H\u0002¢\u0006\u0004\b^\u0010_J\u0013\u0010`\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\b`\u0010aJ\u0013\u0010b\u001a\u00020\u0006*\u00020\u0015H\u0002¢\u0006\u0004\bb\u0010aJ\u001b\u0010d\u001a\u00020\u0006*\u00020\u00152\u0006\u0010c\u001a\u00020\u001eH\u0002¢\u0006\u0004\bd\u0010eJ\u001f\u0010h\u001a\u00020\u001e2\u0006\u0010f\u001a\u00020\u00112\u0006\u0010g\u001a\u00020\u001eH\u0002¢\u0006\u0004\bh\u0010iJ-\u0010k\u001a\u00020\u001e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010j\u001a\u00020\u0011H\u0002¢\u0006\u0004\bk\u0010>J-\u0010n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010l\u001a\u00020\u00112\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bn\u0010oJ-\u0010p\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010l\u001a\u00020\u00112\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bp\u0010oJ5\u0010r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000e2\u0006\u0010l\u001a\u00020\u00112\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0006\u0010q\u001a\u00020\u0011H\u0002¢\u0006\u0004\br\u0010sJ%\u0010t\u001a\u00020\u00062\u0006\u0010l\u001a\u00020\u00112\f\u0010m\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0002¢\u0006\u0004\bt\u0010uJ\u0017\u0010w\u001a\u00020\u00062\u0006\u0010v\u001a\u00020\u0011H\u0002¢\u0006\u0004\bw\u0010BJ\u0017\u0010x\u001a\u00020\u00062\u0006\u0010v\u001a\u00020\u0011H\u0002¢\u0006\u0004\bx\u0010BJG\u0010|\u001a \u0012\u0004\u0012\u00020z\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u000002\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u00060y*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0004\b|\u0010}J0\u0010\u0080\u0001\u001a\u00020\u00062\u0006\u0010~\u001a\u00020z2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u0000022\u0006\u0010\u007f\u001a\u00020{H\u0002¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001JO\u0010\u0083\u0001\u001a\u001d\u0012\u0004\u0012\u00020z\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u00060\u0082\u0001*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u00072\u0006\u0010\u000b\u001a\u00028\u0000H\u0002¢\u0006\u0006\b\u0083\u0001\u0010\u0084\u0001JC\u0010\u0085\u0001\u001a\u001a\u0012\u0004\u0012\u00020z\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u00060y*\u0018\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00028\u0000`\u0007H\u0002¢\u0006\u0005\b\u0085\u0001\u0010}J*\u0010\u0086\u0001\u001a\u00020\u00062\u0006\u0010~\u001a\u00020z2\u0006\u0010\u000b\u001a\u00028\u00002\u0006\u0010\u007f\u001a\u00020{H\u0002¢\u0006\u0006\b\u0086\u0001\u0010\u0081\u0001J\u001a\u0010\u0087\u0001\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00028\u0000H\u0096@¢\u0006\u0005\b\u0087\u0001\u0010\rJ \u0010\u0088\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006022\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J \u0010\u008a\u0001\u001a\b\u0012\u0004\u0012\u00020\u0006022\u0006\u0010\u000b\u001a\u00028\u0000H\u0004¢\u0006\u0006\b\u008a\u0001\u0010\u0089\u0001J\u0011\u0010\u008b\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u008b\u0001\u0010;J\u0011\u0010\u008c\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u008c\u0001\u0010;J\u0013\u0010\u008d\u0001\u001a\u00028\u0000H\u0096@¢\u0006\u0006\b\u008d\u0001\u0010\u008e\u0001J\u0019\u0010\u008f\u0001\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0096@¢\u0006\u0006\b\u008f\u0001\u0010\u008e\u0001J\u0018\u0010\u0090\u0001\u001a\b\u0012\u0004\u0012\u00028\u000002H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001a\u0010\u0093\u0001\u001a\u00020\u00062\u0007\u0010\u0092\u0001\u001a\u00020\u0011H\u0004¢\u0006\u0005\b\u0093\u0001\u0010BJ\u0019\u0010\u0094\u0001\u001a\u00020\u00062\u0006\u0010j\u001a\u00020\u0011H\u0000¢\u0006\u0005\b\u0094\u0001\u0010BJ\u001a\u0010\u0096\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0095\u0001H\u0096\u0002¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0011\u0010\u0098\u0001\u001a\u00020\u0006H\u0014¢\u0006\u0005\b\u0098\u0001\u0010;J\u001c\u0010\u0099\u0001\u001a\u00020\u001e2\b\u0010~\u001a\u0004\u0018\u00010zH\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u009a\u0001J\"\u0010\u009d\u0001\u001a\u00020\u00062\u0010\u0010~\u001a\f\u0018\u00010\u009b\u0001j\u0005\u0018\u0001`\u009c\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001c\u0010\u009f\u0001\u001a\u00020\u001e2\b\u0010~\u001a\u0004\u0018\u00010zH\u0010¢\u0006\u0006\b\u009f\u0001\u0010\u009a\u0001J%\u0010¡\u0001\u001a\u00020\u001e2\b\u0010~\u001a\u0004\u0018\u00010z2\u0007\u0010 \u0001\u001a\u00020\u001eH\u0014¢\u0006\u0006\b¡\u0001\u0010¢\u0001J8\u0010¤\u0001\u001a\u00020\u00062$\u0010£\u0001\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010z¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(~\u0012\u0004\u0012\u00020\u00060\u0005H\u0016¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u0012\u0010¦\u0001\u001a\u00020\u001eH\u0000¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u0013\u0010©\u0001\u001a\u00030¨\u0001H\u0016¢\u0006\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010«\u0001R0\u0010\b\u001a\u001c\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001`\u00078\u0000X\u0081\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010¬\u0001R\u0092\u0001\u0010³\u0001\u001av\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030C¢\u0006\f\b+\u0012\b\b,\u0012\u0004\b\b(D\u0012\u0016\u0012\u0014\u0018\u00010\u001c¢\u0006\r\b+\u0012\t\b,\u0012\u0005\b\b(\u00ad\u0001\u0012\u0016\u0012\u0014\u0018\u00010\u001c¢\u0006\r\b+\u0012\t\b,\u0012\u0005\b\b(®\u0001\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u00020z\u0012\u0006\u0012\u0004\u0018\u00010\u001c\u0012\u0004\u0012\u00020{\u0012\u0004\u0012\u00020\u00060\u0082\u0001\u0018\u00010\u0082\u0001j\u0005\u0018\u0001`¯\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b°\u0001\u0010±\u0001\u0012\u0005\b²\u0001\u0010;R\u0017\u0010¶\u0001\u001a\u00020\u00118BX\u0082\u0004¢\u0006\b\u001a\u0006\b´\u0001\u0010µ\u0001R\u0017\u0010¸\u0001\u001a\u00020\u001e8BX\u0082\u0004¢\u0006\b\u001a\u0006\b·\u0001\u0010§\u0001R\u0017\u0010»\u0001\u001a\u00020z8BX\u0082\u0004¢\u0006\b\u001a\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010½\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¼\u0001\u0010%R\u001a\u0010¿\u0001\u001a\u00020\u001e*\u00020\u00118BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b¾\u0001\u0010%R\u0016\u0010]\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\bÀ\u0001\u0010µ\u0001R\u0017\u0010Â\u0001\u001a\u00020\u00118@X\u0080\u0004¢\u0006\b\u001a\u0006\bÁ\u0001\u0010µ\u0001R+\u0010Ç\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u0000020Ã\u00018VX\u0096\u0004¢\u0006\u000f\u0012\u0005\bÆ\u0001\u0010;\u001a\u0006\bÄ\u0001\u0010Å\u0001R\u0019\u0010É\u0001\u001a\u0004\u0018\u00010z8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÈ\u0001\u0010º\u0001R\u0017\u0010Ë\u0001\u001a\u00020z8DX\u0084\u0004¢\u0006\b\u001a\u0006\bÊ\u0001\u0010º\u0001R\u0017\u0010Í\u0001\u001a\u00020\u001e8TX\u0094\u0004¢\u0006\b\u001a\u0006\bÌ\u0001\u0010§\u0001R\u001e\u0010Ð\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÏ\u0001\u0010;\u001a\u0006\bÎ\u0001\u0010§\u0001R\u001d\u0010g\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÒ\u0001\u0010;\u001a\u0006\bÑ\u0001\u0010§\u0001R\u001e\u0010Ó\u0001\u001a\u00020\u001e8VX\u0097\u0004¢\u0006\u000f\u0012\u0005\bÔ\u0001\u0010;\u001a\u0006\bÓ\u0001\u0010§\u0001R\f\u0010Õ\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004R\f\u0010Ö\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004R\f\u0010×\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004R\f\u0010Ø\u0001\u001a\u00020\u001c8\u0002X\u0082\u0004R\u0018\u0010Ù\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u001c8\u0002X\u0082\u0004R\u0018\u0010Ú\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u001c8\u0002X\u0082\u0004R\u0018\u0010Û\u0001\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\u001c8\u0002X\u0082\u0004R\u0014\u0010Ü\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004R\u0014\u0010Ý\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u001c8\u0002X\u0082\u0004¨\u0006ß\u0001"}, m122960d2 = {"Lzv3/e;", "E", "Lzv3/g;", "", "capacity", "Lkotlin/Function1;", "", "Lkotlinx/coroutines/internal/OnUndeliveredElement;", "onUndeliveredElement", "<init>", "(ILkotlin/jvm/functions/Function1;)V", ModuleResponse.JSON_PROPERTY_ELEMENT, "O0", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzv3/m;", "segment", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "s", "h1", "(Lzv3/m;ILjava/lang/Object;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/f3;", "V0", "(Lxv3/f3;Lzv3/m;I)V", "Lxv3/n;", "cont", "P0", "(Ljava/lang/Object;Lxv3/n;)V", "", "waiter", "", "closed", "q1", "(Lzv3/m;ILjava/lang/Object;JLjava/lang/Object;Z)I", "r1", "curSendersAndCloseStatus", "i1", "(J)Z", "curSenders", "Q", "j1", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "r", "Lkotlin/ParameterName;", "name", "a1", "(Lzv3/m;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "U0", "M0", "(Lxv3/n;)V", "Lzv3/k;", "Z0", "L0", "o1", "(Lzv3/m;IJLjava/lang/Object;)Ljava/lang/Object;", "p1", "k1", "(Ljava/lang/Object;Lzv3/m;I)Z", "Z", "()V", "b", "m1", "(Lzv3/m;IJ)Z", "n1", "nAttempts", "t0", "(J)V", "Lhw3/j;", "select", "ignoredParam", "b1", "(Lhw3/j;Ljava/lang/Object;)V", "N0", "(Lhw3/j;)V", "selectResult", "W0", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "v0", "G0", "F0", "E0", "X", "sendersCur", "W", "(J)Lzv3/m;", "V", "T", "()Lzv3/m;", "lastSegment", "D0", "(Lzv3/m;)J", "c1", "(Lzv3/m;)V", "sendersCounter", "S", "(Lzv3/m;J)V", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "(Lxv3/f3;)V", "e1", "receiver", "f1", "(Lxv3/f3;Z)V", "sendersAndCloseStatusCur", "isClosedForReceive", "x0", "(JZ)Z", "globalIndex", "w0", "id", "startFrom", "c0", "(JLzv3/m;)Lzv3/m;", "b0", "currentBufferEndCounter", "a0", "(JLzv3/m;J)Lzv3/m;", "H0", "(JLzv3/m;)V", "value", "t1", "s1", "Lkotlin/reflect/KFunction3;", "", "Lkotlin/coroutines/CoroutineContext;", "P", "(Lkotlin/jvm/functions/Function1;)Lkotlin/reflect/KFunction;", "cause", "context", "I0", "(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", "Lkotlin/Function3;", "M", "(Lkotlin/jvm/functions/Function1;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "N", "J0", "t", "j", "(Ljava/lang/Object;)Ljava/lang/Object;", "l1", "R0", "Q0", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "o", "n", "()Ljava/lang/Object;", "globalCellIndex", "Y", "u1", "Lzv3/i;", "iterator", "()Lzv3/i;", "K0", "q", "(Ljava/lang/Throwable;)Z", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "d", "(Ljava/util/concurrent/CancellationException;)V", "R", "cancel", "U", "(Ljava/lang/Throwable;Z)Z", "handler", "i", "(Lkotlin/jvm/functions/Function1;)V", "s0", "()Z", "", "toString", "()Ljava/lang/String;", "I", "Lkotlin/jvm/functions/Function1;", "param", "internalResult", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function3;", "getOnUndeliveredElementReceiveCancellationConstructor$annotations", "onUndeliveredElementReceiveCancellationConstructor", "e0", "()J", "bufferEndCounter", "C0", "isRendezvousOrUnlimited", "j0", "()Ljava/lang/Throwable;", "receiveException", "A0", "isClosedForSend0", "z0", "isClosedForReceive0", "q0", "m0", "receiversCounter", "Lhw3/f;", "k", "()Lhw3/f;", "getOnReceiveCatching$annotations", "onReceiveCatching", "g0", "closeCause", "n0", "sendException", "B0", "isConflatedDropOldest", "p", "isClosedForSend$annotations", "isClosedForSend", "y0", "isClosedForReceive$annotations", "isEmpty", "isEmpty$annotations", "sendersAndCloseStatus", "receivers", "bufferEnd", "completedExpandBuffersAndPauseFlag", "sendSegment", "receiveSegment", "bufferEndSegment", "_closeCause", "closeHandler", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv3.e */
/* loaded from: classes11.dex */
public class C88746e<E> implements InterfaceC88748g<E> {

    /* renamed from: g */
    public static final /* synthetic */ AtomicLongFieldUpdater f367015g = AtomicLongFieldUpdater.newUpdater(C88746e.class, "sendersAndCloseStatus$volatile");

    /* renamed from: h */
    public static final /* synthetic */ AtomicLongFieldUpdater f367016h = AtomicLongFieldUpdater.newUpdater(C88746e.class, "receivers$volatile");

    /* renamed from: i */
    public static final /* synthetic */ AtomicLongFieldUpdater f367017i = AtomicLongFieldUpdater.newUpdater(C88746e.class, "bufferEnd$volatile");

    /* renamed from: j */
    public static final /* synthetic */ AtomicLongFieldUpdater f367018j = AtomicLongFieldUpdater.newUpdater(C88746e.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* renamed from: k */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f367019k = AtomicReferenceFieldUpdater.newUpdater(C88746e.class, Object.class, "sendSegment$volatile");

    /* renamed from: l */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f367020l = AtomicReferenceFieldUpdater.newUpdater(C88746e.class, Object.class, "receiveSegment$volatile");

    /* renamed from: m */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f367021m = AtomicReferenceFieldUpdater.newUpdater(C88746e.class, Object.class, "bufferEndSegment$volatile");

    /* renamed from: n */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f367022n = AtomicReferenceFieldUpdater.newUpdater(C88746e.class, Object.class, "_closeCause$volatile");

    /* renamed from: o */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f367023o = AtomicReferenceFieldUpdater.newUpdater(C88746e.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;

    /* renamed from: d, reason: from kotlin metadata */
    public final int capacity;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public final Function1<E, Unit> onUndeliveredElement;

    /* renamed from: f, reason: from kotlin metadata */
    public final Function3<InterfaceC33249j<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> onUndeliveredElementReceiveCancellationConstructor;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    /* compiled from: BufferedChannel.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096B¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00028\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J.\u0010\u001b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001d\u0010\u0015R\u0018\u0010 \u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u001e\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m122960d2 = {"Lzv3/e$a;", "Lzv3/i;", "Lxv3/f3;", "<init>", "(Lzv3/e;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcw3/z;", "segment", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "d", "(Lcw3/z;I)V", "next", "()Ljava/lang/Object;", ModuleResponse.JSON_PROPERTY_ELEMENT, "i", "(Ljava/lang/Object;)Z", "j", "()V", "g", "()Z", "Lzv3/m;", "", "r", PhoneLaunchActivity.TAG, "(Lzv3/m;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "", "Ljava/lang/Object;", "receiveResult", "Lxv3/p;", "e", "Lxv3/p;", "continuation", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zv3.e$a */
    public final class a implements InterfaceC88750i<E>, InterfaceC84067f3 {

        /* renamed from: d, reason: from kotlin metadata */
        public Object receiveResult = C88747f.f367059p;

        /* renamed from: e, reason: from kotlin metadata */
        public C84106p<? super Boolean> continuation;

        public a() {
        }

        @Override // zv3.InterfaceC88750i
        /* renamed from: a */
        public Object mo278881a(@NotNull Continuation<? super Boolean> continuation) throws Throwable {
            C88754m<E> c88754mM278837b0;
            boolean zM278883g = true;
            if (this.receiveResult == C88747f.f367059p || this.receiveResult == C88747f.m278920z()) {
                C88746e<E> c88746e = C88746e.this;
                C88754m<E> c88754m = (C88754m) C88746e.m278785k0().get(c88746e);
                while (true) {
                    if (c88746e.m278876y0()) {
                        zM278883g = m278883g();
                        break;
                    }
                    long andIncrement = C88746e.m278787l0().getAndIncrement(c88746e);
                    int i14 = C88747f.f367045b;
                    long j14 = andIncrement / i14;
                    int i15 = (int) (andIncrement % i14);
                    if (c88754m.id != j14) {
                        c88754mM278837b0 = c88746e.m278837b0(j14, c88754m);
                        if (c88754mM278837b0 == null) {
                            continue;
                        }
                    } else {
                        c88754mM278837b0 = c88754m;
                    }
                    Object objM278862o1 = c88746e.m278862o1(c88754mM278837b0, i15, andIncrement, null);
                    if (objM278862o1 == C88747f.f367056m) {
                        throw new IllegalStateException("unreachable");
                    }
                    if (objM278862o1 == C88747f.f367058o) {
                        if (andIncrement < c88746e.m278865q0()) {
                            c88754mM278837b0.m61032c();
                        }
                        c88754m = c88754mM278837b0;
                    } else {
                        if (objM278862o1 == C88747f.f367057n) {
                            return m278882f(c88754mM278837b0, i15, andIncrement, continuation);
                        }
                        c88754mM278837b0.m61032c();
                        this.receiveResult = objM278862o1;
                    }
                }
            }
            return Boxing.m123669a(zM278883g);
        }

        @Override // xv3.InterfaceC84067f3
        /* renamed from: d */
        public void mo98478d(@NotNull AbstractC20909z<?> segment, int index) {
            C84106p<? super Boolean> c84106p = this.continuation;
            if (c84106p != null) {
                c84106p.mo98478d(segment, index);
            }
        }

        /* renamed from: f */
        public final Object m278882f(C88754m<E> c88754m, int i14, long j14, Continuation<? super Boolean> continuation) {
            Boolean boolM123669a;
            C88754m c88754m2;
            C88746e<E> c88746e = C88746e.this;
            C84106p c84106pM264727b = C84114r.m264727b(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation));
            try {
                this.continuation = c84106pM264727b;
                Object objM278862o1 = c88746e.m278862o1(c88754m, i14, j14, this);
                if (objM278862o1 == C88747f.f367056m) {
                    c88746e.m278826U0(this, c88754m, i14);
                } else {
                    Function3 function3M278812M = null;
                    if (objM278862o1 == C88747f.f367058o) {
                        if (j14 < c88746e.m278865q0()) {
                            c88754m.m61032c();
                        }
                        C88754m c88754m3 = (C88754m) C88746e.m278785k0().get(c88746e);
                        while (true) {
                            if (c88746e.m278876y0()) {
                                m278884h();
                                break;
                            }
                            long andIncrement = C88746e.m278787l0().getAndIncrement(c88746e);
                            int i15 = C88747f.f367045b;
                            long j15 = andIncrement / i15;
                            int i16 = (int) (andIncrement % i15);
                            if (c88754m3.id != j15) {
                                C88754m c88754mM278837b0 = c88746e.m278837b0(j15, c88754m3);
                                if (c88754mM278837b0 != null) {
                                    c88754m2 = c88754mM278837b0;
                                }
                            } else {
                                c88754m2 = c88754m3;
                            }
                            Object objM278862o12 = c88746e.m278862o1(c88754m2, i16, andIncrement, this);
                            C88754m c88754m4 = c88754m2;
                            if (objM278862o12 == C88747f.f367056m) {
                                c88746e.m278826U0(this, c88754m4, i16);
                                break;
                            }
                            if (objM278862o12 == C88747f.f367058o) {
                                if (andIncrement < c88746e.m278865q0()) {
                                    c88754m4.m61032c();
                                }
                                c88754m3 = c88754m4;
                            } else {
                                if (objM278862o12 == C88747f.f367057n) {
                                    throw new IllegalStateException("unexpected");
                                }
                                c88754m4.m61032c();
                                this.receiveResult = objM278862o12;
                                this.continuation = null;
                                boolM123669a = Boxing.m123669a(true);
                                Function1<E, Unit> function1 = c88746e.onUndeliveredElement;
                                if (function1 != null) {
                                    function3M278812M = c88746e.m278812M(function1, objM278862o12);
                                }
                            }
                        }
                    } else {
                        c88754m.m61032c();
                        this.receiveResult = objM278862o1;
                        this.continuation = null;
                        boolM123669a = Boxing.m123669a(true);
                        Function1<E, Unit> function12 = c88746e.onUndeliveredElement;
                        if (function12 != null) {
                            function3M278812M = c88746e.m278812M(function12, objM278862o1);
                        }
                    }
                    c84106pM264727b.mo106805L(boolM123669a, function3M278812M);
                }
                Object objM264711u = c84106pM264727b.m264711u();
                if (objM264711u == C23268a.m68194g()) {
                    DebugProbesKt.c(continuation);
                }
                return objM264711u;
            } catch (Throwable th4) {
                c84106pM264727b.m264696K();
                throw th4;
            }
        }

        /* renamed from: g */
        public final boolean m278883g() throws Throwable {
            this.receiveResult = C88747f.m278920z();
            Throwable thM278847g0 = C88746e.this.m278847g0();
            if (thM278847g0 == null) {
                return false;
            }
            throw C20873b0.m61043a(thM278847g0);
        }

        /* renamed from: h */
        public final void m278884h() {
            C84106p<? super Boolean> c84106p = this.continuation;
            Intrinsics.m123812g(c84106p);
            this.continuation = null;
            this.receiveResult = C88747f.m278920z();
            Throwable thM278847g0 = C88746e.this.m278847g0();
            if (thM278847g0 == null) {
                Result.Companion companion = Result.INSTANCE;
                c84106p.resumeWith(Result.m122974b(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                c84106p.resumeWith(Result.m122974b(ResultKt.m122983a(thM278847g0)));
            }
        }

        /* renamed from: i */
        public final boolean m278885i(E element) {
            C84106p<? super Boolean> c84106p = this.continuation;
            Intrinsics.m123812g(c84106p);
            this.continuation = null;
            this.receiveResult = element;
            Boolean bool = Boolean.TRUE;
            C88746e<E> c88746e = C88746e.this;
            Function1<E, Unit> function1 = c88746e.onUndeliveredElement;
            return C88747f.m278893B(c84106p, bool, function1 != null ? c88746e.m278812M(function1, element) : null);
        }

        /* renamed from: j */
        public final void m278886j() {
            C84106p<? super Boolean> c84106p = this.continuation;
            Intrinsics.m123812g(c84106p);
            this.continuation = null;
            this.receiveResult = C88747f.m278920z();
            Throwable thM278847g0 = C88746e.this.m278847g0();
            if (thM278847g0 == null) {
                Result.Companion companion = Result.INSTANCE;
                c84106p.resumeWith(Result.m122974b(Boolean.FALSE));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                c84106p.resumeWith(Result.m122974b(ResultKt.m122983a(thM278847g0)));
            }
        }

        @Override // zv3.InterfaceC88750i
        public E next() throws Throwable {
            E e14 = (E) this.receiveResult;
            if (e14 == C88747f.f367059p) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.receiveResult = C88747f.f367059p;
            if (e14 != C88747f.m278920z()) {
                return e14;
            }
            throw C20873b0.m61043a(C88746e.this.m278851j0());
        }
    }

    /* compiled from: BufferedChannel.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001J$\u0010\u0007\u001a\u00020\u00062\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0001¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e¨\u0006\u0010"}, m122960d2 = {"Lzv3/e$b;", "Lxv3/f3;", "Lcw3/z;", "segment", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "d", "(Lcw3/z;I)V", "Lxv3/n;", "", "e", "Lxv3/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lxv3/n;", "cont", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv3.e$b */
    public static final class b implements InterfaceC84067f3 {

        /* renamed from: d */
        public final /* synthetic */ C84106p<Boolean> f367030d;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84098n<Boolean> cont;

        @NotNull
        /* renamed from: a */
        public final InterfaceC84098n<Boolean> m278887a() {
            return this.cont;
        }

        @Override // xv3.InterfaceC84067f3
        /* renamed from: d */
        public void mo98478d(@NotNull AbstractC20909z<?> segment, int index) {
            this.f367030d.mo98478d(segment, index);
        }
    }

    /* compiled from: BufferedChannel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv3.e$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function3<Throwable, E, CoroutineContext, Unit> {
        public c(Object obj) {
            super(3, obj, C88746e.class, "onCancellationImplDoNotCall", "onCancellationImplDoNotCall(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, Object obj, CoroutineContext coroutineContext) {
            m278888r(th4, obj, coroutineContext);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m278888r(Throwable th4, E e14, CoroutineContext coroutineContext) {
            ((C88746e) this.receiver).m278809J0(th4, e14, coroutineContext);
        }
    }

    /* compiled from: BufferedChannel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv3.e$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function3<Throwable, C88752k<? extends E>, CoroutineContext, Unit> {
        public d(Object obj) {
            super(3, obj, C88746e.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, Object obj, CoroutineContext coroutineContext) {
            m278889r(th4, ((C88752k) obj).getHolder(), coroutineContext);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m278889r(Throwable th4, Object obj, CoroutineContext coroutineContext) {
            ((C88746e) this.receiver).m278808I0(th4, obj, coroutineContext);
        }
    }

    /* compiled from: BufferedChannel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv3.e$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function3<C88746e<?>, InterfaceC33249j<?>, Object, Unit> {

        /* renamed from: d */
        public static final e f367032d = new e();

        public e() {
            super(3, C88746e.class, "registerSelectForReceive", "registerSelectForReceive(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C88746e<?> c88746e, InterfaceC33249j<?> interfaceC33249j, Object obj) {
            m278890r(c88746e, interfaceC33249j, obj);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m278890r(C88746e<?> c88746e, InterfaceC33249j<?> interfaceC33249j, Object obj) {
            c88746e.m278838b1(interfaceC33249j, obj);
        }
    }

    /* compiled from: BufferedChannel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zv3.e$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function3<C88746e<?>, Object, Object, Object> {

        /* renamed from: d */
        public static final f f367033d = new f();

        public f() {
            super(3, C88746e.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Object invoke(C88746e<?> c88746e, Object obj, Object obj2) {
            return c88746e.m278830W0(obj, obj2);
        }
    }

    /* compiled from: BufferedChannel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.channels.BufferedChannel", m123675f = "BufferedChannel.kt", m123676l = {759}, m123677m = "receiveCatching-JP2dKIU$suspendImpl")
    /* renamed from: zv3.e$g */
    public static final class g<E> extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f367034d;

        /* renamed from: e */
        public final /* synthetic */ C88746e<E> f367035e;

        /* renamed from: f */
        public int f367036f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C88746e<E> c88746e, Continuation<? super g> continuation) {
            super(continuation);
            this.f367035e = c88746e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f367034d = obj;
            this.f367036f |= Integer.MIN_VALUE;
            Object objM278773Y0 = C88746e.m278773Y0(this.f367035e, this);
            return objM278773Y0 == C23268a.m68194g() ? objM278773Y0 : C88752k.m278928b(objM278773Y0);
        }
    }

    /* compiled from: BufferedChannel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "kotlinx.coroutines.channels.BufferedChannel", m123675f = "BufferedChannel.kt", m123676l = {3117}, m123677m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk")
    /* renamed from: zv3.e$h */
    public static final class h extends ContinuationImpl {

        /* renamed from: d */
        public Object f367037d;

        /* renamed from: e */
        public Object f367038e;

        /* renamed from: f */
        public int f367039f;

        /* renamed from: g */
        public long f367040g;

        /* renamed from: h */
        public /* synthetic */ Object f367041h;

        /* renamed from: i */
        public final /* synthetic */ C88746e<E> f367042i;

        /* renamed from: j */
        public int f367043j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C88746e<E> c88746e, Continuation<? super h> continuation) {
            super(continuation);
            this.f367042i = c88746e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f367041h = obj;
            this.f367043j |= Integer.MIN_VALUE;
            Object objM278834Z0 = this.f367042i.m278834Z0(null, 0, 0L, this);
            return objM278834Z0 == C23268a.m68194g() ? objM278834Z0 : C88752k.m278928b(objM278834Z0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C88746e(int i14, Function1<? super E, Unit> function1) {
        this.capacity = i14;
        this.onUndeliveredElement = function1;
        if (i14 < 0) {
            throw new IllegalArgumentException(("Invalid channel capacity: " + i14 + ", should be >=0").toString());
        }
        this.bufferEnd$volatile = C88747f.m278892A(i14);
        this.completedExpandBuffersAndPauseFlag$volatile = m278844e0();
        C88754m c88754m = new C88754m(0L, null, this, 3);
        this.sendSegment$volatile = c88754m;
        this.receiveSegment$volatile = c88754m;
        if (m278802C0()) {
            c88754m = C88747f.f367044a;
            Intrinsics.m123813h(c88754m, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = c88754m;
        this.onUndeliveredElementReceiveCancellationConstructor = function1 != 0 ? new Function3() { // from class: zv3.b
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C88746e.m278770S0(this.f367009d, (InterfaceC33249j) obj, obj2, obj3);
            }
        } : null;
        this._closeCause$volatile = C88747f.f367062s;
    }

    /* renamed from: O */
    public static final Unit m278769O(Function1 function1, Object obj, Throwable th4, Object obj2, CoroutineContext coroutineContext) {
        C20905v.m61168a(function1, obj, coroutineContext);
        return Unit.f159932a;
    }

    /* renamed from: S0 */
    public static final Function3 m278770S0(final C88746e c88746e, final InterfaceC33249j interfaceC33249j, Object obj, final Object obj2) {
        return new Function3() { // from class: zv3.d
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj3, Object obj4, Object obj5) {
                return C88746e.m278771T0(obj2, c88746e, interfaceC33249j, (Throwable) obj3, obj4, (CoroutineContext) obj5);
            }
        };
    }

    /* renamed from: T0 */
    public static final Unit m278771T0(Object obj, C88746e c88746e, InterfaceC33249j interfaceC33249j, Throwable th4, Object obj2, CoroutineContext coroutineContext) {
        if (obj != C88747f.m278920z()) {
            C20905v.m61168a(c88746e.onUndeliveredElement, obj, interfaceC33249j.getContext());
        }
        return Unit.f159932a;
    }

    /* renamed from: X0 */
    public static /* synthetic */ <E> Object m278772X0(C88746e<E> c88746e, Continuation<? super E> continuation) throws Throwable {
        C88754m<E> c88754m;
        C88754m<E> c88754m2 = (C88754m) m278785k0().get(c88746e);
        while (!c88746e.m278876y0()) {
            long andIncrement = m278787l0().getAndIncrement(c88746e);
            int i14 = C88747f.f367045b;
            long j14 = andIncrement / i14;
            int i15 = (int) (andIncrement % i14);
            if (c88754m2.id != j14) {
                C88754m<E> c88754mM278837b0 = c88746e.m278837b0(j14, c88754m2);
                if (c88754mM278837b0 == null) {
                    continue;
                } else {
                    c88754m = c88754mM278837b0;
                }
            } else {
                c88754m = c88754m2;
            }
            C88746e<E> c88746e2 = c88746e;
            Object objM278862o1 = c88746e2.m278862o1(c88754m, i15, andIncrement, null);
            if (objM278862o1 == C88747f.f367056m) {
                throw new IllegalStateException("unexpected");
            }
            if (objM278862o1 != C88747f.f367058o) {
                if (objM278862o1 == C88747f.f367057n) {
                    return c88746e2.m278836a1(c88754m, i15, andIncrement, continuation);
                }
                c88754m.m61032c();
                return objM278862o1;
            }
            if (andIncrement < c88746e2.m278865q0()) {
                c88754m.m61032c();
            }
            c88746e = c88746e2;
            c88754m2 = c88754m;
        }
        throw C20873b0.m61043a(c88746e.m278851j0());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Type inference failed for: r14v12, types: [zv3.k$b] */
    /* JADX WARN: Type inference failed for: r7v2, types: [zv3.e] */
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ <E> java.lang.Object m278773Y0(zv3.C88746e<E> r13, kotlin.coroutines.Continuation<? super zv3.C88752k<? extends E>> r14) {
        /*
            boolean r0 = r14 instanceof zv3.C88746e.g
            if (r0 == 0) goto L14
            r0 = r14
            zv3.e$g r0 = (zv3.C88746e.g) r0
            int r1 = r0.f367036f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f367036f = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            zv3.e$g r0 = new zv3.e$g
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.f367034d
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r6.f367036f
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            kotlin.ResultKt.m122984b(r14)
            zv3.k r14 = (zv3.C88752k) r14
            java.lang.Object r13 = r14.getHolder()
            return r13
        L31:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L39:
            kotlin.ResultKt.m122984b(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = m278793u()
            java.lang.Object r14 = r14.get(r13)
            zv3.m r14 = (zv3.C88754m) r14
        L46:
            boolean r1 = r13.m278876y0()
            if (r1 == 0) goto L57
            zv3.k$b r14 = zv3.C88752k.INSTANCE
            java.lang.Throwable r13 = r13.m278847g0()
            java.lang.Object r13 = r14.m278938a(r13)
            return r13
        L57:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = m278795v()
            long r4 = r1.getAndIncrement(r13)
            int r1 = zv3.C88747f.f367045b
            long r7 = (long) r1
            long r7 = r4 / r7
            long r9 = (long) r1
            long r9 = r4 % r9
            int r3 = (int) r9
            long r9 = r14.id
            int r1 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r1 == 0) goto L77
            zv3.m r1 = m278786l(r13, r7, r14)
            if (r1 != 0) goto L75
            goto L46
        L75:
            r8 = r1
            goto L78
        L77:
            r8 = r14
        L78:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = m278767K(r7, r8, r9, r10, r12)
            r1 = r7
            cw3.c0 r14 = zv3.C88747f.m278912r()
            if (r13 == r14) goto Lb6
            cw3.c0 r14 = zv3.C88747f.m278902h()
            if (r13 != r14) goto L9b
            long r13 = r1.m278865q0()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L98
            r8.m61032c()
        L98:
            r13 = r1
            r14 = r8
            goto L46
        L9b:
            cw3.c0 r14 = zv3.C88747f.m278913s()
            if (r13 != r14) goto Lac
            r6.f367036f = r2
            r2 = r8
            java.lang.Object r13 = r1.m278834Z0(r2, r3, r4, r6)
            if (r13 != r0) goto Lab
            return r0
        Lab:
            return r13
        Lac:
            r8.m61032c()
            zv3.k$b r14 = zv3.C88752k.INSTANCE
            java.lang.Object r13 = r14.m278940c(r13)
            return r13
        Lb6:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "unexpected"
            r13.<init>(r14)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88746e.m278773Y0(zv3.e, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: g1 */
    public static /* synthetic */ <E> Object m278781g1(C88746e<E> c88746e, E e14, Continuation<? super Unit> continuation) {
        C88754m<E> c88754m;
        C88754m<E> c88754m2 = (C88754m) m278789o0().get(c88746e);
        while (true) {
            long andIncrement = m278790p0().getAndIncrement(c88746e);
            long j14 = andIncrement & 1152921504606846975L;
            boolean zM278800A0 = c88746e.m278800A0(andIncrement);
            int i14 = C88747f.f367045b;
            long j15 = j14 / i14;
            int i15 = (int) (j14 % i14);
            if (c88754m2.id != j15) {
                C88754m<E> c88754mM278839c0 = c88746e.m278839c0(j15, c88754m2);
                if (c88754mM278839c0 != null) {
                    c88754m = c88754mM278839c0;
                } else if (zM278800A0) {
                    Object objM278816O0 = c88746e.m278816O0(e14, continuation);
                    if (objM278816O0 == C23268a.m68194g()) {
                        return objM278816O0;
                    }
                }
            } else {
                c88754m = c88754m2;
            }
            C88746e<E> c88746e2 = c88746e;
            E e15 = e14;
            int iM278866q1 = c88746e2.m278866q1(c88754m, i15, e15, j14, null, zM278800A0);
            if (iM278866q1 == 0) {
                c88754m.m61032c();
                break;
            }
            if (iM278866q1 == 1) {
                break;
            }
            if (iM278866q1 != 2) {
                if (iM278866q1 == 3) {
                    Object objM278848h1 = c88746e2.m278848h1(c88754m, i15, e15, j14, continuation);
                    if (objM278848h1 == C23268a.m68194g()) {
                        return objM278848h1;
                    }
                } else if (iM278866q1 != 4) {
                    if (iM278866q1 == 5) {
                        c88754m.m61032c();
                    }
                    c88746e = c88746e2;
                    c88754m2 = c88754m;
                    e14 = e15;
                } else {
                    if (j14 < c88746e2.m278856m0()) {
                        c88754m.m61032c();
                    }
                    Object objM278816O02 = c88746e2.m278816O0(e15, continuation);
                    if (objM278816O02 == C23268a.m68194g()) {
                        return objM278816O02;
                    }
                }
            } else if (zM278800A0) {
                c88754m.m61181t();
                Object objM278816O03 = c88746e2.m278816O0(e15, continuation);
                if (objM278816O03 == C23268a.m68194g()) {
                    return objM278816O03;
                }
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m278785k0() {
        return f367020l;
    }

    /* renamed from: l0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m278787l0() {
        return f367016h;
    }

    /* renamed from: o0 */
    public static final /* synthetic */ AtomicReferenceFieldUpdater m278789o0() {
        return f367019k;
    }

    /* renamed from: p0 */
    public static final /* synthetic */ AtomicLongFieldUpdater m278790p0() {
        return f367015g;
    }

    /* renamed from: u0 */
    public static /* synthetic */ void m278794u0(C88746e c88746e, long j14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incCompletedExpandBufferAttempts");
        }
        if ((i14 & 1) != 0) {
            j14 = 1;
        }
        c88746e.m278870t0(j14);
    }

    /* renamed from: A0 */
    public final boolean m278800A0(long j14) {
        return m278875x0(j14, false);
    }

    /* renamed from: B0 */
    public boolean mo278801B0() {
        return false;
    }

    /* renamed from: C0 */
    public final boolean m278802C0() {
        long jM278844e0 = m278844e0();
        return jM278844e0 == 0 || jM278844e0 == Long.MAX_VALUE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003c, code lost:
    
        r8 = (zv3.C88754m) r8.m61037h();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: D0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long m278803D0(zv3.C88754m<E> r8) {
        /*
            r7 = this;
        L0:
            int r0 = zv3.C88747f.f367045b
            int r0 = r0 + (-1)
        L4:
            r1 = -1
            r3 = -1
            if (r3 >= r0) goto L3c
            long r3 = r8.id
            int r5 = zv3.C88747f.f367045b
            long r5 = (long) r5
            long r3 = r3 * r5
            long r5 = (long) r0
            long r3 = r3 + r5
            long r5 = r7.m278856m0()
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L1a
            return r1
        L1a:
            java.lang.Object r1 = r8.m278943B(r0)
            if (r1 == 0) goto L2c
            cw3.c0 r2 = zv3.C88747f.m278905k()
            if (r1 != r2) goto L27
            goto L2c
        L27:
            cw3.c0 r2 = zv3.C88747f.f367047d
            if (r1 != r2) goto L39
            return r3
        L2c:
            cw3.c0 r2 = zv3.C88747f.m278920z()
            boolean r1 = r8.m278949v(r0, r1, r2)
            if (r1 == 0) goto L1a
            r8.m61181t()
        L39:
            int r0 = r0 + (-1)
            goto L4
        L3c:
            cw3.b r8 = r8.m61037h()
            zv3.m r8 = (zv3.C88754m) r8
            if (r8 != 0) goto L0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88746e.m278803D0(zv3.m):long");
    }

    /* renamed from: E0 */
    public final void m278804E0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f367015g;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            if (((int) (j14 >> 60)) != 0) {
                return;
            }
            C88746e<E> c88746e = this;
            if (atomicLongFieldUpdater.compareAndSet(c88746e, j14, C88747f.m278917w(1152921504606846975L & j14, 1))) {
                return;
            } else {
                this = c88746e;
            }
        }
    }

    /* renamed from: F0 */
    public final void m278805F0() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f367015g;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            C88746e<E> c88746e = this;
            if (atomicLongFieldUpdater.compareAndSet(c88746e, j14, C88747f.m278917w(1152921504606846975L & j14, 3))) {
                return;
            } else {
                this = c88746e;
            }
        }
    }

    /* renamed from: G0 */
    public final void m278806G0() {
        long jM278917w;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f367015g;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            int i14 = (int) (j14 >> 60);
            if (i14 == 0) {
                jM278917w = C88747f.m278917w(1152921504606846975L & j14, 2);
            } else if (i14 != 1) {
                return;
            } else {
                jM278917w = C88747f.m278917w(1152921504606846975L & j14, 3);
            }
            C88746e<E> c88746e = this;
            if (atomicLongFieldUpdater.compareAndSet(c88746e, j14, jM278917w)) {
                return;
            } else {
                this = c88746e;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m278807H0(long r5, zv3.C88754m<E> r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.id
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            cw3.b r0 = r7.m61035f()
            zv3.m r0 = (zv3.C88754m) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.mo61038k()
            if (r5 == 0) goto L22
            cw3.b r5 = r7.m61035f()
            zv3.m r5 = (zv3.C88754m) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = m278779f0()
        L26:
            java.lang.Object r6 = r5.get(r4)
            cw3.z r6 = (cw3.AbstractC20909z) r6
            long r0 = r6.id
            long r2 = r7.id
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L35
            return
        L35:
            boolean r0 = r7.m61182u()
            if (r0 != 0) goto L3c
            goto L11
        L3c:
            boolean r0 = p462o2.C56828b.m177246a(r5, r4, r6, r7)
            if (r0 == 0) goto L4c
            boolean r4 = r6.m61178p()
            if (r4 == 0) goto L4b
            r6.m61041n()
        L4b:
            return
        L4c:
            boolean r6 = r7.m61178p()
            if (r6 == 0) goto L26
            r7.m61041n()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88746e.m278807H0(long, zv3.m):void");
    }

    /* renamed from: I0 */
    public final void m278808I0(Throwable cause, Object element, CoroutineContext context) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        Intrinsics.m123812g(function1);
        Object objM278932f = C88752k.m278932f(element);
        Intrinsics.m123812g(objM278932f);
        C20905v.m61168a(function1, objM278932f, context);
    }

    /* renamed from: J0 */
    public final void m278809J0(Throwable cause, E element, CoroutineContext context) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        Intrinsics.m123812g(function1);
        C20905v.m61168a(function1, element, context);
    }

    /* renamed from: L0 */
    public final void m278811L0(InterfaceC84098n<? super C88752k<? extends E>> cont) {
        Result.Companion companion = Result.INSTANCE;
        cont.resumeWith(Result.m122974b(C88752k.m278928b(C88752k.INSTANCE.m278938a(m278847g0()))));
    }

    /* renamed from: M */
    public final Function3<Throwable, Object, CoroutineContext, Unit> m278812M(final Function1<? super E, Unit> function1, final E e14) {
        return new Function3() { // from class: zv3.c
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C88746e.m278769O(function1, e14, (Throwable) obj, obj2, (CoroutineContext) obj3);
            }
        };
    }

    /* renamed from: M0 */
    public final void m278813M0(InterfaceC84098n<? super E> cont) {
        Result.Companion companion = Result.INSTANCE;
        cont.resumeWith(Result.m122974b(ResultKt.m122983a(m278851j0())));
    }

    /* renamed from: N */
    public final KFunction<Unit> m278814N(Function1<? super E, Unit> function1) {
        return new c(this);
    }

    /* renamed from: N0 */
    public final void m278815N0(InterfaceC33249j<?> select) {
        select.mo98479e(C88747f.m278920z());
    }

    /* renamed from: O0 */
    public final Object m278816O0(E e14, Continuation<? super Unit> continuation) {
        UndeliveredElementException undeliveredElementExceptionM61170c;
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 == null || (undeliveredElementExceptionM61170c = C20905v.m61170c(function1, e14, null, 2, null)) == null) {
            Throwable thM278859n0 = m278859n0();
            Result.Companion companion = Result.INSTANCE;
            c84106p.resumeWith(Result.m122974b(ResultKt.m122983a(thM278859n0)));
        } else {
            C5427b.m25156a(undeliveredElementExceptionM61170c, m278859n0());
            Result.Companion companion2 = Result.INSTANCE;
            c84106p.resumeWith(Result.m122974b(ResultKt.m122983a(undeliveredElementExceptionM61170c)));
        }
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u == C23268a.m68194g() ? objM264711u : Unit.f159932a;
    }

    /* renamed from: P */
    public final KFunction<Unit> m278817P(Function1<? super E, Unit> function1) {
        return new d(this);
    }

    /* renamed from: P0 */
    public final void m278818P0(E element, InterfaceC84098n<? super Unit> cont) {
        Function1<E, Unit> function1 = this.onUndeliveredElement;
        if (function1 != null) {
            C20905v.m61168a(function1, element, cont.getContext());
        }
        Throwable thM278859n0 = m278859n0();
        Result.Companion companion = Result.INSTANCE;
        cont.resumeWith(Result.m122974b(ResultKt.m122983a(thM278859n0)));
    }

    /* renamed from: Q */
    public final boolean m278819Q(long curSenders) {
        return curSenders < m278844e0() || curSenders < m278856m0() + ((long) this.capacity);
    }

    /* renamed from: R */
    public boolean m278821R(Throwable cause) {
        if (cause == null) {
            cause = new CancellationException("Channel was cancelled");
        }
        return m278825U(cause, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: S */
    public final void m278823S(C88754m<E> lastSegment, long sendersCounter) {
        Object objM61080b = C20886i.m61080b(null, 1, null);
        loop0: while (lastSegment != null) {
            for (int i14 = C88747f.f367045b - 1; -1 < i14; i14--) {
                if ((lastSegment.id * C88747f.f367045b) + i14 < sendersCounter) {
                    break loop0;
                }
                while (true) {
                    Object objM278943B = lastSegment.m278943B(i14);
                    if (objM278943B != null && objM278943B != C88747f.f367048e) {
                        if (!(objM278943B instanceof WaiterEB)) {
                            if (!(objM278943B instanceof InterfaceC84067f3)) {
                                break;
                            }
                            if (lastSegment.m278949v(i14, objM278943B, C88747f.m278920z())) {
                                objM61080b = C20886i.m61081c(objM61080b, objM278943B);
                                lastSegment.m278944C(i14, true);
                                break;
                            }
                        } else {
                            if (lastSegment.m278949v(i14, objM278943B, C88747f.m278920z())) {
                                objM61080b = C20886i.m61081c(objM61080b, ((WaiterEB) objM278943B).waiter);
                                lastSegment.m278944C(i14, true);
                                break;
                            }
                        }
                    } else {
                        if (lastSegment.m278949v(i14, objM278943B, C88747f.m278920z())) {
                            lastSegment.m61181t();
                            break;
                        }
                    }
                }
            }
            lastSegment = (C88754m) lastSegment.m61037h();
        }
        if (objM61080b != null) {
            if (!(objM61080b instanceof ArrayList)) {
                m278842d1((InterfaceC84067f3) objM61080b);
                return;
            }
            Intrinsics.m123813h(objM61080b, "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>");
            ArrayList arrayList = (ArrayList) objM61080b;
            for (int size = arrayList.size() - 1; -1 < size; size--) {
                m278842d1((InterfaceC84067f3) arrayList.get(size));
            }
        }
    }

    /* renamed from: T */
    public final C88754m<E> m278824T() {
        Object obj = f367021m.get(this);
        C88754m c88754m = (C88754m) f367019k.get(this);
        if (c88754m.id > ((C88754m) obj).id) {
            obj = c88754m;
        }
        C88754m c88754m2 = (C88754m) f367020l.get(this);
        if (c88754m2.id > ((C88754m) obj).id) {
            obj = c88754m2;
        }
        return (C88754m) C20870a.m61024b((AbstractC20872b) obj);
    }

    /* renamed from: U */
    public boolean m278825U(Throwable cause, boolean cancel) {
        if (cancel) {
            m278804E0();
        }
        boolean zM177246a = C56828b.m177246a(f367022n, this, C88747f.f367062s, cause);
        if (cancel) {
            m278805F0();
        } else {
            m278806G0();
        }
        m278831X();
        m278810K0();
        if (zM177246a) {
            m278873v0();
        }
        return zM177246a;
    }

    /* renamed from: U0 */
    public final void m278826U0(InterfaceC84067f3 interfaceC84067f3, C88754m<E> c88754m, int i14) {
        m278822R0();
        interfaceC84067f3.mo98478d(c88754m, i14);
    }

    /* renamed from: V */
    public final void m278827V(long sendersCur) {
        m278840c1(m278829W(sendersCur));
    }

    /* renamed from: V0 */
    public final void m278828V0(InterfaceC84067f3 interfaceC84067f3, C88754m<E> c88754m, int i14) {
        interfaceC84067f3.mo98478d(c88754m, i14 + C88747f.f367045b);
    }

    /* renamed from: W */
    public final C88754m<E> m278829W(long sendersCur) {
        C88754m<E> c88754mM278824T = m278824T();
        if (mo278801B0()) {
            long jM278803D0 = m278803D0(c88754mM278824T);
            if (jM278803D0 != -1) {
                m278832Y(jM278803D0);
            }
        }
        m278823S(c88754mM278824T, sendersCur);
        return c88754mM278824T;
    }

    /* renamed from: W0 */
    public final Object m278830W0(Object ignoredParam, Object selectResult) {
        return C88752k.m278928b(selectResult == C88747f.m278920z() ? C88752k.INSTANCE.m278938a(m278847g0()) : C88752k.INSTANCE.m278940c(selectResult));
    }

    /* renamed from: X */
    public final void m278831X() {
        mo278863p();
    }

    /* renamed from: Y */
    public final void m278832Y(long globalCellIndex) {
        C88754m<E> c88754m;
        UndeliveredElementException undeliveredElementExceptionM61170c;
        C88754m<E> c88754m2 = (C88754m) f367020l.get(this);
        while (true) {
            long j14 = f367016h.get(this);
            if (globalCellIndex < Math.max(this.capacity + j14, this.m278844e0())) {
                return;
            }
            C88746e<E> c88746e = this;
            if (f367016h.compareAndSet(c88746e, j14, 1 + j14)) {
                int i14 = C88747f.f367045b;
                long j15 = j14 / i14;
                int i15 = (int) (j14 % i14);
                if (c88754m2.id != j15) {
                    C88754m<E> c88754mM278837b0 = c88746e.m278837b0(j15, c88754m2);
                    if (c88754mM278837b0 != null) {
                        c88754m = c88754mM278837b0;
                    }
                } else {
                    c88754m = c88754m2;
                }
                Object objM278862o1 = c88746e.m278862o1(c88754m, i15, j14, null);
                if (objM278862o1 != C88747f.f367058o) {
                    c88754m.m61032c();
                    Function1<E, Unit> function1 = c88746e.onUndeliveredElement;
                    if (function1 != null && (undeliveredElementExceptionM61170c = C20905v.m61170c(function1, objM278862o1, null, 2, null)) != null) {
                        throw undeliveredElementExceptionM61170c;
                    }
                } else if (j14 < c88746e.m278865q0()) {
                    c88754m.m61032c();
                }
                this = c88746e;
                c88754m2 = c88754m;
            }
            this = c88746e;
        }
    }

    /* renamed from: Z */
    public final void m278833Z() {
        C88746e<E> c88746e;
        if (m278802C0()) {
            return;
        }
        C88754m<E> c88754m = (C88754m) f367021m.get(this);
        while (true) {
            long andIncrement = f367017i.getAndIncrement(this);
            int i14 = C88747f.f367045b;
            long j14 = andIncrement / i14;
            if (this.m278865q0() <= andIncrement) {
                if (c88754m.id < j14 && c88754m.m61035f() != 0) {
                    this.m278807H0(j14, c88754m);
                }
                m278794u0(this, 0L, 1, null);
                return;
            }
            if (c88754m.id != j14) {
                c88746e = this;
                C88754m<E> c88754mM278835a0 = c88746e.m278835a0(j14, c88754m, andIncrement);
                if (c88754mM278835a0 == null) {
                    continue;
                    this = c88746e;
                } else {
                    c88754m = c88754mM278835a0;
                }
            } else {
                c88746e = this;
            }
            if (c88746e.m278857m1(c88754m, (int) (andIncrement % i14), andIncrement)) {
                m278794u0(c88746e, 0L, 1, null);
                return;
            } else {
                m278794u0(c88746e, 0L, 1, null);
                this = c88746e;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: Z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m278834Z0(zv3.C88754m<E> r11, int r12, long r13, kotlin.coroutines.Continuation<? super zv3.C88752k<? extends E>> r15) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88746e.m278834Z0(zv3.m, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: a0 */
    public final C88754m<E> m278835a0(long id4, C88754m<E> startFrom, long currentBufferEndCounter) {
        Object objM61025c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f367021m;
        Function2 function2 = (Function2) C88747f.m278919y();
        loop0: while (true) {
            objM61025c = C20870a.m61025c(startFrom, id4, function2);
            if (!C20871a0.m61028c(objM61025c)) {
                AbstractC20909z abstractC20909zM61027b = C20871a0.m61027b(objM61025c);
                while (true) {
                    AbstractC20909z abstractC20909z = (AbstractC20909z) atomicReferenceFieldUpdater.get(this);
                    if (abstractC20909z.id >= abstractC20909zM61027b.id) {
                        break loop0;
                    }
                    if (!abstractC20909zM61027b.m61182u()) {
                        break;
                    }
                    if (C56828b.m177246a(atomicReferenceFieldUpdater, this, abstractC20909z, abstractC20909zM61027b)) {
                        if (abstractC20909z.m61178p()) {
                            abstractC20909z.m61041n();
                        }
                    } else if (abstractC20909zM61027b.m61178p()) {
                        abstractC20909zM61027b.m61041n();
                    }
                }
            } else {
                break;
            }
        }
        if (C20871a0.m61028c(objM61025c)) {
            m278831X();
            m278807H0(id4, startFrom);
            m278794u0(this, 0L, 1, null);
            return null;
        }
        C88754m<E> c88754m = (C88754m) C20871a0.m61027b(objM61025c);
        if (c88754m.id <= id4) {
            return c88754m;
        }
        long j14 = c88754m.id;
        int i14 = C88747f.f367045b;
        if (f367017i.compareAndSet(this, currentBufferEndCounter + 1, j14 * i14)) {
            m278870t0((c88754m.id * i14) - currentBufferEndCounter);
        } else {
            m278794u0(this, 0L, 1, null);
        }
        return null;
    }

    /* renamed from: a1 */
    public final Object m278836a1(C88754m<E> c88754m, int i14, long j14, Continuation<? super E> continuation) {
        Function3 function3;
        C88754m c88754m2;
        C84106p c84106pM264727b = C84114r.m264727b(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation));
        try {
            Object objM278862o1 = m278862o1(c88754m, i14, j14, c84106pM264727b);
            if (objM278862o1 == C88747f.f367056m) {
                m278826U0(c84106pM264727b, c88754m, i14);
            } else {
                if (objM278862o1 == C88747f.f367058o) {
                    if (j14 < m278865q0()) {
                        c88754m.m61032c();
                    }
                    C88754m c88754m3 = (C88754m) m278785k0().get(this);
                    while (true) {
                        if (m278876y0()) {
                            m278813M0(c84106pM264727b);
                            break;
                        }
                        long andIncrement = m278787l0().getAndIncrement(this);
                        int i15 = C88747f.f367045b;
                        long j15 = andIncrement / i15;
                        int i16 = (int) (andIncrement % i15);
                        if (c88754m3.id != j15) {
                            C88754m c88754mM278837b0 = m278837b0(j15, c88754m3);
                            if (c88754mM278837b0 != null) {
                                c88754m2 = c88754mM278837b0;
                            }
                        } else {
                            c88754m2 = c88754m3;
                        }
                        objM278862o1 = m278862o1(c88754m2, i16, andIncrement, c84106pM264727b);
                        C88754m c88754m4 = c88754m2;
                        if (objM278862o1 == C88747f.f367056m) {
                            C84106p c84106p = c84106pM264727b != null ? c84106pM264727b : null;
                            if (c84106p != null) {
                                m278826U0(c84106p, c88754m4, i16);
                            }
                        } else if (objM278862o1 == C88747f.f367058o) {
                            if (andIncrement < m278865q0()) {
                                c88754m4.m61032c();
                            }
                            c88754m3 = c88754m4;
                        } else {
                            if (objM278862o1 == C88747f.f367057n) {
                                throw new IllegalStateException("unexpected");
                            }
                            c88754m4.m61032c();
                            Function1<E, Unit> function1 = this.onUndeliveredElement;
                            function3 = (Function3) (function1 != null ? m278814N(function1) : null);
                        }
                    }
                } else {
                    c88754m.m61032c();
                    Function1<E, Unit> function12 = this.onUndeliveredElement;
                    function3 = (Function3) (function12 != null ? m278814N(function12) : null);
                }
                c84106pM264727b.mo106805L(objM278862o1, function3);
            }
            Object objM264711u = c84106pM264727b.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u;
        } catch (Throwable th4) {
            c84106pM264727b.m264696K();
            throw th4;
        }
    }

    /* renamed from: b0 */
    public final C88754m<E> m278837b0(long id4, C88754m<E> startFrom) {
        Object objM61025c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f367020l;
        Function2 function2 = (Function2) C88747f.m278919y();
        loop0: while (true) {
            objM61025c = C20870a.m61025c(startFrom, id4, function2);
            if (!C20871a0.m61028c(objM61025c)) {
                AbstractC20909z abstractC20909zM61027b = C20871a0.m61027b(objM61025c);
                while (true) {
                    AbstractC20909z abstractC20909z = (AbstractC20909z) atomicReferenceFieldUpdater.get(this);
                    if (abstractC20909z.id >= abstractC20909zM61027b.id) {
                        break loop0;
                    }
                    if (!abstractC20909zM61027b.m61182u()) {
                        break;
                    }
                    if (C56828b.m177246a(atomicReferenceFieldUpdater, this, abstractC20909z, abstractC20909zM61027b)) {
                        if (abstractC20909z.m61178p()) {
                            abstractC20909z.m61041n();
                        }
                    } else if (abstractC20909zM61027b.m61178p()) {
                        abstractC20909zM61027b.m61041n();
                    }
                }
            } else {
                break;
            }
        }
        if (C20871a0.m61028c(objM61025c)) {
            m278831X();
            if (startFrom.id * C88747f.f367045b < m278865q0()) {
                startFrom.m61032c();
            }
            return null;
        }
        C88754m<E> c88754m = (C88754m) C20871a0.m61027b(objM61025c);
        if (!m278802C0() && id4 <= m278844e0() / C88747f.f367045b) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f367021m;
            while (true) {
                AbstractC20909z abstractC20909z2 = (AbstractC20909z) atomicReferenceFieldUpdater2.get(this);
                if (abstractC20909z2.id >= c88754m.id || !c88754m.m61182u()) {
                    break;
                }
                if (C56828b.m177246a(atomicReferenceFieldUpdater2, this, abstractC20909z2, c88754m)) {
                    if (abstractC20909z2.m61178p()) {
                        abstractC20909z2.m61041n();
                    }
                } else if (c88754m.m61178p()) {
                    c88754m.m61041n();
                }
            }
        }
        long j14 = c88754m.id;
        if (j14 <= id4) {
            return c88754m;
        }
        int i14 = C88747f.f367045b;
        m278869s1(j14 * i14);
        if (c88754m.id * i14 < m278865q0()) {
            c88754m.m61032c();
        }
        return null;
    }

    /* renamed from: b1 */
    public final void m278838b1(InterfaceC33249j<?> select, Object ignoredParam) {
        C88754m c88754m;
        C88754m c88754m2 = (C88754m) m278785k0().get(this);
        while (!this.m278876y0()) {
            long andIncrement = m278787l0().getAndIncrement(this);
            int i14 = C88747f.f367045b;
            long j14 = andIncrement / i14;
            int i15 = (int) (andIncrement % i14);
            if (c88754m2.id != j14) {
                C88754m c88754mM278837b0 = this.m278837b0(j14, c88754m2);
                if (c88754mM278837b0 == null) {
                    continue;
                } else {
                    c88754m = c88754mM278837b0;
                }
            } else {
                c88754m = c88754m2;
            }
            C88746e<E> c88746e = this;
            InterfaceC33249j<?> interfaceC33249j = select;
            Object objM278862o1 = c88746e.m278862o1(c88754m, i15, andIncrement, interfaceC33249j);
            c88754m2 = c88754m;
            if (objM278862o1 == C88747f.f367056m) {
                InterfaceC84067f3 interfaceC84067f3 = interfaceC33249j instanceof InterfaceC84067f3 ? (InterfaceC84067f3) interfaceC33249j : null;
                if (interfaceC84067f3 != null) {
                    c88746e.m278826U0(interfaceC84067f3, c88754m2, i15);
                    return;
                }
                return;
            }
            if (objM278862o1 != C88747f.f367058o) {
                if (objM278862o1 == C88747f.f367057n) {
                    throw new IllegalStateException("unexpected");
                }
                c88754m2.m61032c();
                interfaceC33249j.mo98479e(objM278862o1);
                return;
            }
            if (andIncrement < c88746e.m278865q0()) {
                c88754m2.m61032c();
            }
            this = c88746e;
            select = interfaceC33249j;
        }
        this.m278815N0(select);
    }

    /* renamed from: c0 */
    public final C88754m<E> m278839c0(long id4, C88754m<E> startFrom) {
        Object objM61025c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f367019k;
        Function2 function2 = (Function2) C88747f.m278919y();
        loop0: while (true) {
            objM61025c = C20870a.m61025c(startFrom, id4, function2);
            if (!C20871a0.m61028c(objM61025c)) {
                AbstractC20909z abstractC20909zM61027b = C20871a0.m61027b(objM61025c);
                while (true) {
                    AbstractC20909z abstractC20909z = (AbstractC20909z) atomicReferenceFieldUpdater.get(this);
                    if (abstractC20909z.id >= abstractC20909zM61027b.id) {
                        break loop0;
                    }
                    if (!abstractC20909zM61027b.m61182u()) {
                        break;
                    }
                    if (C56828b.m177246a(atomicReferenceFieldUpdater, this, abstractC20909z, abstractC20909zM61027b)) {
                        if (abstractC20909z.m61178p()) {
                            abstractC20909z.m61041n();
                        }
                    } else if (abstractC20909zM61027b.m61178p()) {
                        abstractC20909zM61027b.m61041n();
                    }
                }
            } else {
                break;
            }
        }
        if (C20871a0.m61028c(objM61025c)) {
            m278831X();
            if (startFrom.id * C88747f.f367045b < m278856m0()) {
                startFrom.m61032c();
            }
            return null;
        }
        C88754m<E> c88754m = (C88754m) C20871a0.m61027b(objM61025c);
        long j14 = c88754m.id;
        if (j14 <= id4) {
            return c88754m;
        }
        int i14 = C88747f.f367045b;
        m278871t1(j14 * i14);
        if (c88754m.id * i14 < m278856m0()) {
            c88754m.m61032c();
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b3, code lost:
    
        r12 = (zv3.C88754m) r12.m61037h();
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m278840c1(zv3.C88754m<E> r12) {
        /*
            r11 = this;
            kotlin.jvm.functions.Function1<E, kotlin.Unit> r0 = r11.onUndeliveredElement
            r1 = 0
            r2 = 1
            java.lang.Object r3 = cw3.C20886i.m61080b(r1, r2, r1)
        L8:
            int r4 = zv3.C88747f.f367045b
            int r4 = r4 - r2
        Lb:
            r5 = -1
            if (r5 >= r4) goto Lb3
            long r6 = r12.id
            int r8 = zv3.C88747f.f367045b
            long r8 = (long) r8
            long r6 = r6 * r8
            long r8 = (long) r4
            long r6 = r6 + r8
        L16:
            java.lang.Object r8 = r12.m278943B(r4)
            cw3.c0 r9 = zv3.C88747f.m278900f()
            if (r8 == r9) goto Lbb
            cw3.c0 r9 = zv3.C88747f.f367047d
            if (r8 != r9) goto L48
            long r9 = r11.m278856m0()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            cw3.c0 r9 = zv3.C88747f.m278920z()
            boolean r8 = r12.m278949v(r4, r8, r9)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L40
            java.lang.Object r5 = r12.m278942A(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = cw3.C20905v.m61169b(r0, r5, r1)
        L40:
            r12.m278950w(r4)
            r12.m61181t()
            goto Laf
        L48:
            cw3.c0 r9 = zv3.C88747f.m278905k()
            if (r8 == r9) goto La2
            if (r8 != 0) goto L51
            goto La2
        L51:
            boolean r9 = r8 instanceof xv3.InterfaceC84067f3
            if (r9 != 0) goto L6e
            boolean r9 = r8 instanceof zv3.WaiterEB
            if (r9 == 0) goto L5a
            goto L6e
        L5a:
            cw3.c0 r9 = zv3.C88747f.m278910p()
            if (r8 == r9) goto Lbb
            cw3.c0 r9 = zv3.C88747f.m278911q()
            if (r8 != r9) goto L67
            goto Lbb
        L67:
            cw3.c0 r9 = zv3.C88747f.m278910p()
            if (r8 == r9) goto L16
            goto Laf
        L6e:
            long r9 = r11.m278856m0()
            int r9 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r9 < 0) goto Lbb
            boolean r9 = r8 instanceof zv3.WaiterEB
            if (r9 == 0) goto L80
            r9 = r8
            zv3.x r9 = (zv3.WaiterEB) r9
            xv3.f3 r9 = r9.waiter
            goto L83
        L80:
            r9 = r8
            xv3.f3 r9 = (xv3.InterfaceC84067f3) r9
        L83:
            cw3.c0 r10 = zv3.C88747f.m278920z()
            boolean r8 = r12.m278949v(r4, r8, r10)
            if (r8 == 0) goto L16
            if (r0 == 0) goto L97
            java.lang.Object r5 = r12.m278942A(r4)
            kotlinx.coroutines.internal.UndeliveredElementException r1 = cw3.C20905v.m61169b(r0, r5, r1)
        L97:
            java.lang.Object r3 = cw3.C20886i.m61081c(r3, r9)
            r12.m278950w(r4)
            r12.m61181t()
            goto Laf
        La2:
            cw3.c0 r9 = zv3.C88747f.m278920z()
            boolean r8 = r12.m278949v(r4, r8, r9)
            if (r8 == 0) goto L16
            r12.m61181t()
        Laf:
            int r4 = r4 + (-1)
            goto Lb
        Lb3:
            cw3.b r12 = r12.m61037h()
            zv3.m r12 = (zv3.C88754m) r12
            if (r12 != 0) goto L8
        Lbb:
            if (r3 == 0) goto Le1
            boolean r12 = r3 instanceof java.util.ArrayList
            if (r12 != 0) goto Lc7
            xv3.f3 r3 = (xv3.InterfaceC84067f3) r3
            r11.m278845e1(r3)
            goto Le1
        Lc7:
            java.lang.String r12 = "null cannot be cast to non-null type java.util.ArrayList<E of kotlinx.coroutines.internal.InlineList>"
            kotlin.jvm.internal.Intrinsics.m123813h(r3, r12)
            java.util.ArrayList r3 = (java.util.ArrayList) r3
            int r12 = r3.size()
            int r12 = r12 - r2
        Ld3:
            if (r5 >= r12) goto Le1
            java.lang.Object r0 = r3.get(r12)
            xv3.f3 r0 = (xv3.InterfaceC84067f3) r0
            r11.m278845e1(r0)
            int r12 = r12 + (-1)
            goto Ld3
        Le1:
            if (r1 != 0) goto Le4
            return
        Le4:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88746e.m278840c1(zv3.m):void");
    }

    @Override // zv3.InterfaceC88763v
    /* renamed from: d */
    public final void mo278841d(CancellationException cause) {
        m278821R(cause);
    }

    /* renamed from: d1 */
    public final void m278842d1(InterfaceC84067f3 interfaceC84067f3) {
        m278846f1(interfaceC84067f3, true);
    }

    @Override // zv3.InterfaceC88763v
    /* renamed from: e */
    public Object mo278843e(@NotNull Continuation<? super E> continuation) {
        return m278772X0(this, continuation);
    }

    /* renamed from: e0 */
    public final long m278844e0() {
        return f367017i.get(this);
    }

    /* renamed from: e1 */
    public final void m278845e1(InterfaceC84067f3 interfaceC84067f3) {
        m278846f1(interfaceC84067f3, false);
    }

    /* renamed from: f1 */
    public final void m278846f1(InterfaceC84067f3 interfaceC84067f3, boolean z14) {
        if (interfaceC84067f3 instanceof b) {
            InterfaceC84098n<Boolean> interfaceC84098nM278887a = ((b) interfaceC84067f3).m278887a();
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098nM278887a.resumeWith(Result.m122974b(Boolean.FALSE));
            return;
        }
        if (interfaceC84067f3 instanceof InterfaceC84098n) {
            Continuation continuation = (Continuation) interfaceC84067f3;
            Result.Companion companion2 = Result.INSTANCE;
            continuation.resumeWith(Result.m122974b(ResultKt.m122983a(z14 ? m278851j0() : m278859n0())));
        } else if (interfaceC84067f3 instanceof C88762u) {
            C84106p<C88752k<? extends E>> c84106p = ((C88762u) interfaceC84067f3).cont;
            Result.Companion companion3 = Result.INSTANCE;
            c84106p.resumeWith(Result.m122974b(C88752k.m278928b(C88752k.INSTANCE.m278938a(m278847g0()))));
        } else if (interfaceC84067f3 instanceof a) {
            ((a) interfaceC84067f3).m278886j();
        } else {
            if (interfaceC84067f3 instanceof InterfaceC33249j) {
                ((InterfaceC33249j) interfaceC84067f3).mo98480f(this, C88747f.m278920z());
                return;
            }
            throw new IllegalStateException(("Unexpected waiter: " + interfaceC84067f3).toString());
        }
    }

    /* renamed from: g0 */
    public final Throwable m278847g0() {
        return (Throwable) f367022n.get(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0104 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0105  */
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m278848h1(zv3.C88754m<E> r16, int r17, E r18, long r19, kotlin.coroutines.Continuation<? super kotlin.Unit> r21) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88746e.m278848h1(zv3.m, int, java.lang.Object, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: i */
    public void mo278849i(@NotNull Function1<? super Throwable, Unit> handler) {
        if (C56828b.m177246a(f367023o, this, null, handler)) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f367023o;
        do {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != C88747f.f367060q) {
                if (obj == C88747f.f367061r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
        } while (!C56828b.m177246a(f367023o, this, C88747f.f367060q, C88747f.f367061r));
        handler.invoke(m278847g0());
    }

    /* renamed from: i1 */
    public final boolean m278850i1(long curSendersAndCloseStatus) {
        if (m278800A0(curSendersAndCloseStatus)) {
            return false;
        }
        return !m278819Q(curSendersAndCloseStatus & 1152921504606846975L);
    }

    @Override // zv3.InterfaceC88763v
    public boolean isEmpty() {
        if (m278876y0() || m278868s0()) {
            return false;
        }
        return !m278876y0();
    }

    @Override // zv3.InterfaceC88763v
    @NotNull
    public InterfaceC88750i<E> iterator() {
        return new a();
    }

    @Override // zv3.InterfaceC88764w
    @NotNull
    /* renamed from: j */
    public Object mo136338j(E element) {
        E e14;
        int i14;
        C88754m c88754m;
        C88746e<E> c88746e;
        if (m278850i1(f367015g.get(this))) {
            return C88752k.INSTANCE.m278939b();
        }
        Object obj = C88747f.f367053j;
        C88754m c88754m2 = (C88754m) m278789o0().get(this);
        while (true) {
            long andIncrement = m278790p0().getAndIncrement(this);
            long j14 = andIncrement & 1152921504606846975L;
            boolean zM278800A0 = this.m278800A0(andIncrement);
            int i15 = C88747f.f367045b;
            long j15 = j14 / i15;
            int i16 = (int) (j14 % i15);
            if (c88754m2.id != j15) {
                C88754m c88754mM278839c0 = this.m278839c0(j15, c88754m2);
                if (c88754mM278839c0 != null) {
                    i14 = i16;
                    c88754m = c88754mM278839c0;
                    c88746e = this;
                    e14 = element;
                } else if (zM278800A0) {
                    return C88752k.INSTANCE.m278938a(this.m278859n0());
                }
            } else {
                e14 = element;
                i14 = i16;
                c88754m = c88754m2;
                c88746e = this;
            }
            int iM278866q1 = c88746e.m278866q1(c88754m, i14, e14, j14, obj, zM278800A0);
            C88746e<E> c88746e2 = c88746e;
            c88754m2 = c88754m;
            if (iM278866q1 == 0) {
                c88754m2.m61032c();
                return C88752k.INSTANCE.m278940c(Unit.f159932a);
            }
            if (iM278866q1 == 1) {
                return C88752k.INSTANCE.m278940c(Unit.f159932a);
            }
            if (iM278866q1 == 2) {
                if (zM278800A0) {
                    c88754m2.m61181t();
                    return C88752k.INSTANCE.m278938a(c88746e2.m278859n0());
                }
                InterfaceC84067f3 interfaceC84067f3 = obj instanceof InterfaceC84067f3 ? (InterfaceC84067f3) obj : null;
                if (interfaceC84067f3 != null) {
                    c88746e2.m278828V0(interfaceC84067f3, c88754m2, i14);
                }
                c88754m2.m61181t();
                return C88752k.INSTANCE.m278939b();
            }
            if (iM278866q1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM278866q1 == 4) {
                if (j14 < c88746e2.m278856m0()) {
                    c88754m2.m61032c();
                }
                return C88752k.INSTANCE.m278938a(c88746e2.m278859n0());
            }
            if (iM278866q1 == 5) {
                c88754m2.m61032c();
            }
            this = c88746e2;
            element = e14;
        }
    }

    /* renamed from: j0 */
    public final Throwable m278851j0() {
        Throwable thM278847g0 = m278847g0();
        return thM278847g0 == null ? new ClosedReceiveChannelException("Channel was closed") : thM278847g0;
    }

    /* renamed from: j1 */
    public final boolean m278852j1(Object obj, E e14) {
        if (obj instanceof InterfaceC33249j) {
            return ((InterfaceC33249j) obj).mo98480f(this, e14);
        }
        if (obj instanceof C88762u) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            C84106p<C88752k<? extends E>> c84106p = ((C88762u) obj).cont;
            C88752k c88752kM278928b = C88752k.m278928b(C88752k.INSTANCE.m278940c(e14));
            Function1<E, Unit> function1 = this.onUndeliveredElement;
            return C88747f.m278893B(c84106p, c88752kM278928b, (Function3) (function1 != null ? m278817P(function1) : null));
        }
        if (obj instanceof a) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
            return ((a) obj).m278885i(e14);
        }
        if (obj instanceof InterfaceC84098n) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC84098n interfaceC84098n = (InterfaceC84098n) obj;
            Function1<E, Unit> function12 = this.onUndeliveredElement;
            return C88747f.m278893B(interfaceC84098n, e14, (Function3) (function12 != null ? m278814N(function12) : null));
        }
        throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
    }

    @Override // zv3.InterfaceC88763v
    @NotNull
    /* renamed from: k */
    public InterfaceC33245f<C88752k<E>> mo278853k() {
        e eVar = e.f367032d;
        Intrinsics.m123813h(eVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"select\")] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \"param\")] kotlin.Any?, kotlin.Unit>");
        Function3 function3 = (Function3) TypeIntrinsics.m123877f(eVar, 3);
        f fVar = f.f367033d;
        Intrinsics.m123813h(fVar, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \"clauseObject\")] kotlin.Any, @[ParameterName(name = \"param\")] kotlin.Any?, @[ParameterName(name = \"clauseResult\")] kotlin.Any?, kotlin.Any?>");
        return new C33246g(this, function3, (Function3) TypeIntrinsics.m123877f(fVar, 3), this.onUndeliveredElementReceiveCancellationConstructor);
    }

    /* renamed from: k1 */
    public final boolean m278854k1(Object obj, C88754m<E> c88754m, int i14) {
        if (obj instanceof InterfaceC84098n) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return C88747f.m278894C((InterfaceC84098n) obj, Unit.f159932a, null, 2, null);
        }
        if (obj instanceof InterfaceC33249j) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
            EnumC33251l enumC33251lM98490x = ((C33248i) obj).m98490x(this, Unit.f159932a);
            if (enumC33251lM98490x == EnumC33251l.f125276e) {
                c88754m.m278950w(i14);
            }
            return enumC33251lM98490x == EnumC33251l.f125275d;
        }
        if (obj instanceof b) {
            return C88747f.m278894C(((b) obj).m278887a(), Boolean.TRUE, null, 2, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    @NotNull
    /* renamed from: l1 */
    public final Object m278855l1(E element) {
        C88754m c88754mM278839c0;
        int i14;
        C88746e<E> c88746e;
        Object obj = C88747f.f367047d;
        C88754m c88754m = (C88754m) m278789o0().get(this);
        while (true) {
            long andIncrement = m278790p0().getAndIncrement(this);
            long j14 = andIncrement & 1152921504606846975L;
            boolean zM278800A0 = this.m278800A0(andIncrement);
            int i15 = C88747f.f367045b;
            long j15 = j14 / i15;
            int i16 = (int) (j14 % i15);
            if (c88754m.id != j15) {
                c88754mM278839c0 = this.m278839c0(j15, c88754m);
                if (c88754mM278839c0 != null) {
                    c88746e = this;
                    i14 = i16;
                } else if (zM278800A0) {
                    return C88752k.INSTANCE.m278938a(this.m278859n0());
                }
            } else {
                c88754mM278839c0 = c88754m;
                i14 = i16;
                c88746e = this;
            }
            E e14 = element;
            int iM278866q1 = c88746e.m278866q1(c88754mM278839c0, i14, e14, j14, obj, zM278800A0);
            C88746e<E> c88746e2 = c88746e;
            c88754m = c88754mM278839c0;
            if (iM278866q1 == 0) {
                c88754m.m61032c();
                return C88752k.INSTANCE.m278940c(Unit.f159932a);
            }
            if (iM278866q1 == 1) {
                return C88752k.INSTANCE.m278940c(Unit.f159932a);
            }
            if (iM278866q1 == 2) {
                if (zM278800A0) {
                    c88754m.m61181t();
                    return C88752k.INSTANCE.m278938a(c88746e2.m278859n0());
                }
                InterfaceC84067f3 interfaceC84067f3 = obj instanceof InterfaceC84067f3 ? (InterfaceC84067f3) obj : null;
                if (interfaceC84067f3 != null) {
                    c88746e2.m278828V0(interfaceC84067f3, c88754m, i14);
                }
                c88746e2.m278832Y((c88754m.id * i15) + i14);
                return C88752k.INSTANCE.m278940c(Unit.f159932a);
            }
            if (iM278866q1 == 3) {
                throw new IllegalStateException("unexpected");
            }
            if (iM278866q1 == 4) {
                if (j14 < c88746e2.m278856m0()) {
                    c88754m.m61032c();
                }
                return C88752k.INSTANCE.m278938a(c88746e2.m278859n0());
            }
            if (iM278866q1 == 5) {
                c88754m.m61032c();
            }
            this = c88746e2;
            element = e14;
        }
    }

    /* renamed from: m0 */
    public final long m278856m0() {
        return f367016h.get(this);
    }

    /* renamed from: m1 */
    public final boolean m278857m1(C88754m<E> segment, int index, long b14) {
        Object objM278943B = segment.m278943B(index);
        if (!(objM278943B instanceof InterfaceC84067f3) || b14 < f367016h.get(this) || !segment.m278949v(index, objM278943B, C88747f.f367050g)) {
            return m278860n1(segment, index, b14);
        }
        if (m278854k1(objM278943B, segment, index)) {
            segment.m278947F(index, C88747f.f367047d);
            return true;
        }
        segment.m278947F(index, C88747f.f367053j);
        segment.m278944C(index, false);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zv3.InterfaceC88763v
    @NotNull
    /* renamed from: n */
    public Object mo278858n() {
        C88754m c88754mM278837b0;
        long j14 = f367016h.get(this);
        long j15 = f367015g.get(this);
        if (m278877z0(j15)) {
            return C88752k.INSTANCE.m278938a(m278847g0());
        }
        if (j14 >= (j15 & 1152921504606846975L)) {
            return C88752k.INSTANCE.m278939b();
        }
        Object obj = C88747f.f367054k;
        C88754m c88754m = (C88754m) m278785k0().get(this);
        while (!this.m278876y0()) {
            long andIncrement = m278787l0().getAndIncrement(this);
            int i14 = C88747f.f367045b;
            long j16 = andIncrement / i14;
            int i15 = (int) (andIncrement % i14);
            if (c88754m.id != j16) {
                c88754mM278837b0 = this.m278837b0(j16, c88754m);
                if (c88754mM278837b0 == null) {
                    continue;
                }
            } else {
                c88754mM278837b0 = c88754m;
            }
            C88746e<E> c88746e = this;
            Object objM278862o1 = c88746e.m278862o1(c88754mM278837b0, i15, andIncrement, obj);
            c88754m = c88754mM278837b0;
            if (objM278862o1 == C88747f.f367056m) {
                InterfaceC84067f3 interfaceC84067f3 = obj instanceof InterfaceC84067f3 ? (InterfaceC84067f3) obj : null;
                if (interfaceC84067f3 != null) {
                    c88746e.m278826U0(interfaceC84067f3, c88754m, i15);
                }
                c88746e.m278872u1(andIncrement);
                c88754m.m61181t();
                return C88752k.INSTANCE.m278939b();
            }
            if (objM278862o1 != C88747f.f367058o) {
                if (objM278862o1 == C88747f.f367057n) {
                    throw new IllegalStateException("unexpected");
                }
                c88754m.m61032c();
                return C88752k.INSTANCE.m278940c(objM278862o1);
            }
            if (andIncrement < c88746e.m278865q0()) {
                c88754m.m61032c();
            }
            this = c88746e;
        }
        return C88752k.INSTANCE.m278938a(this.m278847g0());
    }

    @NotNull
    /* renamed from: n0 */
    public final Throwable m278859n0() {
        Throwable thM278847g0 = m278847g0();
        return thM278847g0 == null ? new ClosedSendChannelException("Channel was closed") : thM278847g0;
    }

    /* renamed from: n1 */
    public final boolean m278860n1(C88754m<E> segment, int index, long b14) {
        while (true) {
            Object objM278943B = segment.m278943B(index);
            if (objM278943B instanceof InterfaceC84067f3) {
                if (b14 < f367016h.get(this)) {
                    if (segment.m278949v(index, objM278943B, new WaiterEB((InterfaceC84067f3) objM278943B))) {
                        return true;
                    }
                } else if (segment.m278949v(index, objM278943B, C88747f.f367050g)) {
                    if (m278854k1(objM278943B, segment, index)) {
                        segment.m278947F(index, C88747f.f367047d);
                        return true;
                    }
                    segment.m278947F(index, C88747f.f367053j);
                    segment.m278944C(index, false);
                    return false;
                }
            } else {
                if (objM278943B == C88747f.f367053j) {
                    return false;
                }
                if (objM278943B == null) {
                    if (segment.m278949v(index, objM278943B, C88747f.f367048e)) {
                        return true;
                    }
                } else {
                    if (objM278943B == C88747f.f367047d || objM278943B == C88747f.f367051h || objM278943B == C88747f.f367052i || objM278943B == C88747f.f367054k || objM278943B == C88747f.m278920z()) {
                        return true;
                    }
                    if (objM278943B != C88747f.f367049f) {
                        throw new IllegalStateException(("Unexpected cell state: " + objM278943B).toString());
                    }
                }
            }
        }
    }

    @Override // zv3.InterfaceC88763v
    /* renamed from: o */
    public Object mo278861o(@NotNull Continuation<? super C88752k<? extends E>> continuation) {
        return m278773Y0(this, continuation);
    }

    /* renamed from: o1 */
    public final Object m278862o1(C88754m<E> segment, int index, long r14, Object waiter) {
        Object objM278943B = segment.m278943B(index);
        if (objM278943B == null) {
            if (r14 >= (f367015g.get(this) & 1152921504606846975L)) {
                if (waiter == null) {
                    return C88747f.f367057n;
                }
                if (segment.m278949v(index, objM278943B, waiter)) {
                    m278833Z();
                    return C88747f.f367056m;
                }
            }
        } else if (objM278943B == C88747f.f367047d && segment.m278949v(index, objM278943B, C88747f.f367052i)) {
            m278833Z();
            return segment.m278945D(index);
        }
        return m278864p1(segment, index, r14, waiter);
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: p */
    public boolean mo278863p() {
        return m278800A0(f367015g.get(this));
    }

    /* renamed from: p1 */
    public final Object m278864p1(C88754m<E> segment, int index, long r14, Object waiter) {
        while (true) {
            Object objM278943B = segment.m278943B(index);
            if (objM278943B == null || objM278943B == C88747f.f367048e) {
                if (r14 < (f367015g.get(this) & 1152921504606846975L)) {
                    if (segment.m278949v(index, objM278943B, C88747f.f367051h)) {
                        m278833Z();
                        return C88747f.f367058o;
                    }
                } else {
                    if (waiter == null) {
                        return C88747f.f367057n;
                    }
                    if (segment.m278949v(index, objM278943B, waiter)) {
                        m278833Z();
                        return C88747f.f367056m;
                    }
                }
            } else {
                if (objM278943B != C88747f.f367047d) {
                    if (objM278943B != C88747f.f367053j && objM278943B != C88747f.f367051h) {
                        if (objM278943B == C88747f.m278920z()) {
                            m278833Z();
                            return C88747f.f367058o;
                        }
                        if (objM278943B != C88747f.f367050g && segment.m278949v(index, objM278943B, C88747f.f367049f)) {
                            boolean z14 = objM278943B instanceof WaiterEB;
                            if (z14) {
                                objM278943B = ((WaiterEB) objM278943B).waiter;
                            }
                            if (m278854k1(objM278943B, segment, index)) {
                                segment.m278947F(index, C88747f.f367052i);
                                m278833Z();
                                return segment.m278945D(index);
                            }
                            segment.m278947F(index, C88747f.f367053j);
                            segment.m278944C(index, false);
                            if (z14) {
                                m278833Z();
                            }
                            return C88747f.f367058o;
                        }
                    }
                    return C88747f.f367058o;
                }
                if (segment.m278949v(index, objM278943B, C88747f.f367052i)) {
                    m278833Z();
                    return segment.m278945D(index);
                }
            }
        }
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: q */
    public boolean mo136339q(Throwable cause) {
        return m278825U(cause, false);
    }

    /* renamed from: q0 */
    public final long m278865q0() {
        return f367015g.get(this) & 1152921504606846975L;
    }

    /* renamed from: q1 */
    public final int m278866q1(C88754m<E> segment, int index, E element, long s14, Object waiter, boolean closed) {
        segment.m278948G(index, element);
        if (closed) {
            return m278867r1(segment, index, element, s14, waiter, closed);
        }
        Object objM278943B = segment.m278943B(index);
        if (objM278943B == null) {
            if (m278819Q(s14)) {
                if (segment.m278949v(index, null, C88747f.f367047d)) {
                    return 1;
                }
            } else {
                if (waiter == null) {
                    return 3;
                }
                if (segment.m278949v(index, null, waiter)) {
                    return 2;
                }
            }
        } else if (objM278943B instanceof InterfaceC84067f3) {
            segment.m278950w(index);
            if (m278852j1(objM278943B, element)) {
                segment.m278947F(index, C88747f.f367052i);
                m278820Q0();
                return 0;
            }
            if (segment.m278951x(index, C88747f.f367054k) == C88747f.f367054k) {
                return 5;
            }
            segment.m278944C(index, true);
            return 5;
        }
        return m278867r1(segment, index, element, s14, waiter, closed);
    }

    /* renamed from: r1 */
    public final int m278867r1(C88754m<E> segment, int index, E element, long s14, Object waiter, boolean closed) {
        while (true) {
            Object objM278943B = segment.m278943B(index);
            if (objM278943B == null) {
                if (!m278819Q(s14) || closed) {
                    if (closed) {
                        if (segment.m278949v(index, null, C88747f.f367053j)) {
                            segment.m278944C(index, false);
                            return 4;
                        }
                    } else {
                        if (waiter == null) {
                            return 3;
                        }
                        if (segment.m278949v(index, null, waiter)) {
                            return 2;
                        }
                    }
                } else if (segment.m278949v(index, null, C88747f.f367047d)) {
                    return 1;
                }
            } else {
                if (objM278943B != C88747f.f367048e) {
                    if (objM278943B == C88747f.f367054k) {
                        segment.m278950w(index);
                        return 5;
                    }
                    if (objM278943B == C88747f.f367051h) {
                        segment.m278950w(index);
                        return 5;
                    }
                    if (objM278943B == C88747f.m278920z()) {
                        segment.m278950w(index);
                        m278831X();
                        return 4;
                    }
                    segment.m278950w(index);
                    if (objM278943B instanceof WaiterEB) {
                        objM278943B = ((WaiterEB) objM278943B).waiter;
                    }
                    if (m278852j1(objM278943B, element)) {
                        segment.m278947F(index, C88747f.f367052i);
                        m278820Q0();
                        return 0;
                    }
                    if (segment.m278951x(index, C88747f.f367054k) != C88747f.f367054k) {
                        segment.m278944C(index, true);
                    }
                    return 5;
                }
                if (segment.m278949v(index, objM278943B, C88747f.f367047d)) {
                    return 1;
                }
            }
        }
    }

    /* renamed from: s0 */
    public final boolean m278868s0() {
        while (true) {
            C88754m<E> c88754mM278837b0 = (C88754m) f367020l.get(this);
            long jM278856m0 = m278856m0();
            if (m278865q0() <= jM278856m0) {
                return false;
            }
            int i14 = C88747f.f367045b;
            long j14 = jM278856m0 / i14;
            if (c88754mM278837b0.id == j14 || (c88754mM278837b0 = m278837b0(j14, c88754mM278837b0)) != null) {
                c88754mM278837b0.m61032c();
                if (m278874w0(c88754mM278837b0, (int) (jM278856m0 % i14), jM278856m0)) {
                    return true;
                }
                f367016h.compareAndSet(this, jM278856m0, 1 + jM278856m0);
            } else if (((C88754m) f367020l.get(this)).id < j14) {
                return false;
            }
        }
    }

    /* renamed from: s1 */
    public final void m278869s1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f367016h;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            if (j14 >= value) {
                return;
            }
            C88746e<E> c88746e = this;
            long j15 = value;
            if (f367016h.compareAndSet(c88746e, j14, j15)) {
                return;
            }
            this = c88746e;
            value = j15;
        }
    }

    @Override // zv3.InterfaceC88764w
    /* renamed from: t */
    public Object mo136340t(E e14, @NotNull Continuation<? super Unit> continuation) {
        return m278781g1(this, e14, continuation);
    }

    /* renamed from: t0 */
    public final void m278870t0(long nAttempts) {
        if ((f367018j.addAndGet(this, nAttempts) & 4611686018427387904L) != 0) {
            while ((f367018j.get(this) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* renamed from: t1 */
    public final void m278871t1(long value) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f367015g;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(this);
            long j15 = 1152921504606846975L & j14;
            if (j15 >= value) {
                return;
            }
            C88746e<E> c88746e = this;
            if (f367015g.compareAndSet(c88746e, j14, C88747f.m278917w(j15, (int) (j14 >> 60)))) {
                return;
            } else {
                this = c88746e;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d6, code lost:
    
        r3 = (zv3.C88754m) r3.m61035f();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01dd, code lost:
    
        if (r3 != null) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 518
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zv3.C88746e.toString():java.lang.String");
    }

    /* renamed from: u1 */
    public final void m278872u1(long globalIndex) {
        C88746e<E> c88746e = this;
        if (c88746e.m278802C0()) {
            return;
        }
        while (c88746e.m278844e0() <= globalIndex) {
            c88746e = this;
        }
        int i14 = C88747f.f367046c;
        for (int i15 = 0; i15 < i14; i15++) {
            long jM278844e0 = c88746e.m278844e0();
            if (jM278844e0 == (4611686018427387903L & f367018j.get(c88746e)) && jM278844e0 == c88746e.m278844e0()) {
                return;
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f367018j;
        while (true) {
            long j14 = atomicLongFieldUpdater.get(c88746e);
            if (atomicLongFieldUpdater.compareAndSet(c88746e, j14, C88747f.m278916v(j14 & 4611686018427387903L, true))) {
                break;
            } else {
                c88746e = this;
            }
        }
        while (true) {
            long jM278844e02 = c88746e.m278844e0();
            long j15 = f367018j.get(c88746e);
            long j16 = j15 & 4611686018427387903L;
            boolean z14 = (4611686018427387904L & j15) != 0;
            if (jM278844e02 == j16 && jM278844e02 == c88746e.m278844e0()) {
                break;
            }
            if (z14) {
                c88746e = this;
            } else {
                c88746e = this;
                f367018j.compareAndSet(c88746e, j15, C88747f.m278916v(j16, true));
            }
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f367018j;
        while (true) {
            long j17 = atomicLongFieldUpdater2.get(c88746e);
            boolean zCompareAndSet = atomicLongFieldUpdater2.compareAndSet(c88746e, j17, C88747f.m278916v(j17 & 4611686018427387903L, false));
            AtomicLongFieldUpdater atomicLongFieldUpdater3 = atomicLongFieldUpdater2;
            if (zCompareAndSet) {
                return;
            }
            atomicLongFieldUpdater2 = atomicLongFieldUpdater3;
            c88746e = this;
        }
    }

    /* renamed from: v0 */
    public final void m278873v0() {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f367023o;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
        } while (!C56828b.m177246a(atomicReferenceFieldUpdater, this, obj, obj == null ? C88747f.f367060q : C88747f.f367061r));
        if (obj == null) {
            return;
        }
        ((Function1) obj).invoke(m278847g0());
    }

    /* renamed from: w0 */
    public final boolean m278874w0(C88754m<E> segment, int index, long globalIndex) {
        Object objM278943B;
        do {
            objM278943B = segment.m278943B(index);
            if (objM278943B != null && objM278943B != C88747f.f367048e) {
                if (objM278943B == C88747f.f367047d) {
                    return true;
                }
                if (objM278943B == C88747f.f367053j || objM278943B == C88747f.m278920z() || objM278943B == C88747f.f367052i || objM278943B == C88747f.f367051h) {
                    return false;
                }
                if (objM278943B == C88747f.f367050g) {
                    return true;
                }
                return objM278943B != C88747f.f367049f && globalIndex == m278856m0();
            }
        } while (!segment.m278949v(index, objM278943B, C88747f.f367051h));
        m278833Z();
        return false;
    }

    /* renamed from: x0 */
    public final boolean m278875x0(long sendersAndCloseStatusCur, boolean isClosedForReceive) {
        int i14 = (int) (sendersAndCloseStatusCur >> 60);
        if (i14 == 0 || i14 == 1) {
            return false;
        }
        if (i14 == 2) {
            m278829W(sendersAndCloseStatusCur & 1152921504606846975L);
            return (isClosedForReceive && m278868s0()) ? false : true;
        }
        if (i14 == 3) {
            m278827V(sendersAndCloseStatusCur & 1152921504606846975L);
            return true;
        }
        throw new IllegalStateException(("unexpected close status: " + i14).toString());
    }

    /* renamed from: y0 */
    public boolean m278876y0() {
        return m278877z0(f367015g.get(this));
    }

    /* renamed from: z0 */
    public final boolean m278877z0(long j14) {
        return m278875x0(j14, true);
    }

    /* renamed from: K0 */
    public void m278810K0() {
    }

    /* renamed from: Q0 */
    public void m278820Q0() {
    }

    /* renamed from: R0 */
    public void m278822R0() {
    }
}
