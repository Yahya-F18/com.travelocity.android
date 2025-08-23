package nh0;

import android.os.Handler;
import bh0.C6531d;
import bh0.EnumC6538k;
import com.datadog.android.rum.DdRumContentProvider;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import dh0.C21819e;
import dh0.RumContext;
import dh0.Time;
import eh0.ResourceTiming;
import ff0.InterfaceC27076a;
import fh0.AbstractC27265e;
import fh0.C27263c;
import fh0.C27269i;
import fh0.InterfaceC27267g;
import fh0.RumScopeKey;
import gg0.C29924b;
import hf0.InterfaceC32015a;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import jh0.InterfaceC36629d;
import kf0.ThreadDump;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import mh0.InterfaceC52252a;
import nh0.AbstractC55134h;
import org.jetbrains.annotations.NotNull;
import pg0.AbstractC60023a;
import sf0.InterfaceC68649b;
import sh0.InterfaceC68724m;
import th0.InterfaceC72564a;
import uh0.InterfaceC75626a;
import wh0.C79469a;
import zg0.C87233l;
import zg0.EnumC87224c;
import zg0.EnumC87226e;
import zg0.EnumC87230i;
import zg0.EnumC87231j;
import zg0.InterfaceC87227f;
import zg0.InterfaceC87232k;
import zh0.C87338b;

/* compiled from: DatadogRumMonitor.kt */
@Metadata(m122959d1 = {"\u0000 \u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000 [2\u00020\u00012\u00020\u0002:\u0001zB¡\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0017\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J%\u0010*\u001a\u00020)2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0002¢\u0006\u0004\b*\u0010+J'\u0010,\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0002¢\u0006\u0004\b,\u0010-J%\u0010/\u001a\u00020.2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0002¢\u0006\u0004\b/\u00100J%\u00104\u001a\u0002022\u0014\u00103\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020201H\u0016¢\u0006\u0004\b4\u00105J5\u00108\u001a\u0002022\u0006\u00106\u001a\u00020\r2\u0006\u00107\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\b8\u00109J-\u0010:\u001a\u0002022\u0006\u00106\u001a\u00020\r2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\b:\u0010;J5\u0010>\u001a\u0002022\u0006\u0010=\u001a\u00020<2\u0006\u00107\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\b>\u0010?J5\u0010@\u001a\u0002022\u0006\u0010=\u001a\u00020<2\u0006\u00107\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\b@\u0010?J5\u0010A\u001a\u0002022\u0006\u0010=\u001a\u00020<2\u0006\u00107\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\bA\u0010?J=\u0010E\u001a\u0002022\u0006\u00106\u001a\u00020\u00032\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\bE\u0010FJI\u0010M\u001a\u0002022\u0006\u00106\u001a\u00020\u00032\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010L\u001a\u00020K2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\bM\u0010NJO\u0010T\u001a\u0002022\u0006\u00106\u001a\u00020\u00032\b\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010O\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\bT\u0010UJ=\u0010W\u001a\u0002022\u0006\u00106\u001a\u00020V2\u0006\u0010C\u001a\u00020B2\u0006\u0010D\u001a\u00020\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\bW\u0010XJI\u0010Y\u001a\u0002022\u0006\u00106\u001a\u00020V2\b\u0010H\u001a\u0004\u0018\u00010G2\b\u0010J\u001a\u0004\u0018\u00010I2\u0006\u0010L\u001a\u00020K2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\bY\u0010ZJO\u0010[\u001a\u0002022\u0006\u00106\u001a\u00020V2\b\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010O\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\b[\u0010\\J?\u0010]\u001a\u0002022\u0006\u0010O\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020P2\b\u0010S\u001a\u0004\u0018\u00010R2\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\b]\u0010^J?\u0010`\u001a\u0002022\u0006\u0010O\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020P2\b\u0010_\u001a\u0004\u0018\u00010\u00032\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\b`\u0010aJ#\u0010c\u001a\u0002022\u0012\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\r0'H\u0016¢\u0006\u0004\bc\u0010dJ!\u0010f\u001a\u0002022\u0006\u00106\u001a\u00020\u00032\b\u0010e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u0002022\u0006\u00106\u001a\u00020\u0003H\u0016¢\u0006\u0004\bh\u0010iJ\u001d\u0010j\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0'H\u0016¢\u0006\u0004\bj\u0010kJ\u000f\u0010l\u001a\u000202H\u0016¢\u0006\u0004\bl\u0010mJ\u000f\u0010n\u001a\u000202H\u0016¢\u0006\u0004\bn\u0010mJ\u0017\u0010o\u001a\u0002022\u0006\u00106\u001a\u00020\rH\u0016¢\u0006\u0004\bo\u0010pJ\u001f\u0010s\u001a\u0002022\u0006\u00106\u001a\u00020\r2\u0006\u0010r\u001a\u00020qH\u0016¢\u0006\u0004\bs\u0010tJ5\u0010x\u001a\u0002022\u0006\u0010O\u001a\u00020\u00032\u0006\u0010Q\u001a\u00020P2\u0006\u0010S\u001a\u00020R2\f\u0010w\u001a\b\u0012\u0004\u0012\u00020v0uH\u0016¢\u0006\u0004\bx\u0010yJ\u0017\u0010z\u001a\u0002022\u0006\u00107\u001a\u00020\u0003H\u0016¢\u0006\u0004\bz\u0010iJ\u001f\u0010}\u001a\u0002022\u0006\u0010{\u001a\u00020I2\u0006\u0010|\u001a\u00020\u0003H\u0016¢\u0006\u0004\b}\u0010~J$\u0010\u0082\u0001\u001a\u0002022\u0006\u0010\u007f\u001a\u00020\u00032\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0016¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J$\u0010\u0084\u0001\u001a\u0002022\u0006\u0010\u007f\u001a\u00020\u00032\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0083\u0001J\u0011\u0010\u0085\u0001\u001a\u000202H\u0016¢\u0006\u0005\b\u0085\u0001\u0010mJ\u0011\u0010\u0086\u0001\u001a\u000202H\u0016¢\u0006\u0005\b\u0086\u0001\u0010mJ$\u0010\u0089\u0001\u001a\u0002022\u0007\u0010\u0087\u0001\u001a\u00020\u00032\u0007\u0010\u0088\u0001\u001a\u00020\u0003H\u0016¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u0013\u0010\u008c\u0001\u001a\u00030\u008b\u0001H\u0016¢\u0006\u0006\b\u008c\u0001\u0010\u008d\u0001J\u001c\u0010\u0090\u0001\u001a\u0002022\b\u0010\u008f\u0001\u001a\u00030\u008e\u0001H\u0016¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0011\u0010\u0092\u0001\u001a\u000202H\u0000¢\u0006\u0005\b\u0092\u0001\u0010mJ\u001c\u0010\u0094\u0001\u001a\u0002022\b\u0010\u0081\u0001\u001a\u00030\u0093\u0001H\u0000¢\u0006\u0006\b\u0094\u0001\u0010\u0095\u0001J\u0011\u0010\u0096\u0001\u001a\u000202H\u0000¢\u0006\u0005\b\u0096\u0001\u0010mJ\u0011\u0010\u0097\u0001\u001a\u000202H\u0000¢\u0006\u0005\b\u0097\u0001\u0010mR\u0015\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010\u0098\u0001R\u001d\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b]\u0010\u0092\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001d\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bY\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001R\u001d\u0010\u000b\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bM\u0010\u009b\u0001\u001a\u0006\b\u009e\u0001\u0010\u009d\u0001R\u001b\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bW\u0010\u009f\u0001R\u001d\u0010\u0010\u001a\u00020\u000f8\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\b:\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R\u001d\u0010\u0012\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bx\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R\u0016\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010¦\u0001R\u001e\u0010\u001e\u001a\u00020\u001d8\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0089\u0001\u0010§\u0001\u001a\u0006\b¨\u0001\u0010©\u0001R)\u0010°\u0001\u001a\u00030ª\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b}\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001\"\u0006\b®\u0001\u0010¯\u0001R \u0010µ\u0001\u001a\u00030±\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0085\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001R\u0018\u0010·\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0082\u0001\u0010¶\u0001R&\u0010º\u0001\u001a\u0011\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\r0¸\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008c\u0001\u0010¹\u0001R\u0017\u0010½\u0001\u001a\u00030»\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b`\u0010¼\u0001¨\u0006¾\u0001"}, m122960d2 = {"Lnh0/f;", "Lzg0/f;", "Lnh0/b;", "", "applicationId", "Lhf0/a;", "sdkCore", "", "sampleRate", "", "backgroundTrackingEnabled", "trackFrustrations", "Lff0/a;", "", "writer", "Landroid/os/Handler;", "handler", "Lzh0/b;", "telemetryEventHandler", "Ljh0/d;", "sessionEndedMetricDispatcher", "Lsf0/b;", "firstPartyHostHeaderTypeResolver", "Lsh0/m;", "cpuVitalMonitor", "memoryVitalMonitor", "frameRateVitalMonitor", "Lzg0/k;", "sessionListener", "Ljava/util/concurrent/ExecutorService;", "executorService", "Luh0/a;", "initialResourceIdentifier", "Lth0/a;", "lastInteractionIdentifier", "Lmh0/a;", "slowFramesListener", "<init>", "(Ljava/lang/String;Lhf0/a;FZZLff0/a;Landroid/os/Handler;Lzh0/b;Ljh0/d;Lsf0/b;Lsh0/m;Lsh0/m;Lsh0/m;Lzg0/k;Ljava/util/concurrent/ExecutorService;Luh0/a;Lth0/a;Lmh0/a;)V", "", C20314k.a.f69536h, "Ldh0/d;", "K", "(Ljava/util/Map;)Ldh0/d;", "J", "(Ljava/util/Map;)Ljava/lang/String;", "Lbh0/k;", "I", "(Ljava/util/Map;)Lbh0/k;", "Lkotlin/Function1;", "", "callback", "G", "(Lkotlin/jvm/functions/Function1;)V", Element.JSON_PROPERTY_KEY, "name", "w", "(Ljava/lang/Object;Ljava/lang/String;Ljava/util/Map;)V", PhoneLaunchActivity.TAG, "(Ljava/lang/Object;Ljava/util/Map;)V", "Lzg0/c;", "type", "y", "(Lzg0/c;Ljava/lang/String;Ljava/util/Map;)V", "q", Defaults.ABLY_VERSION_PARAM, "Lzg0/j;", "method", "url", "r", "(Ljava/lang/String;Lzg0/j;Ljava/lang/String;Ljava/util/Map;)V", "", "statusCode", "", "size", "Lzg0/i;", "kind", "d", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;Lzg0/i;Ljava/util/Map;)V", GrowthMobileProviderImpl.MESSAGE, "Lzg0/e;", "source", "", "throwable", "s", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "Lwh0/a;", "e", "(Lwh0/a;Lzg0/j;Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwh0/a;Ljava/lang/Integer;Ljava/lang/Long;Lzg0/i;Ljava/util/Map;)V", "o", "(Lwh0/a;Ljava/lang/Integer;Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "b", "(Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/Map;)V", "stacktrace", "n", "(Ljava/lang/String;Lzg0/e;Ljava/lang/String;Ljava/util/Map;)V", "featureFlags", "p", "(Ljava/util/Map;)V", "value", "addAttribute", "(Ljava/lang/String;Ljava/lang/Object;)V", "removeAttribute", "(Ljava/lang/String;)V", "getAttributes", "()Ljava/util/Map;", "x", "()V", "Q", "t", "(Ljava/lang/Object;)V", "Leh0/a;", "timing", "A", "(Ljava/lang/Object;Leh0/a;)V", "", "Lkf0/b;", "threads", "g", "(Ljava/lang/String;Lzg0/e;Ljava/lang/Throwable;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "durationNs", "target", "j", "(JLjava/lang/String;)V", "viewId", "Lnh0/h;", "event", "l", "(Ljava/lang/String;Lnh0/h;)V", "u", "k", "h", "testId", "resultId", "i", "(Ljava/lang/String;Ljava/lang/String;)V", "Lzg0/l;", "m", "()Lzg0/l;", "Lpg0/a;", "telemetryEvent", "z", "(Lpg0/a;)V", "F", "Lfh0/e;", "M", "(Lfh0/e;)V", "R", "P", "Lhf0/a;", "getSampleRate$dd_sdk_android_rum_release", "()F", "Z", "getBackgroundTrackingEnabled$dd_sdk_android_rum_release", "()Z", "getTrackFrustrations$dd_sdk_android_rum_release", "Lff0/a;", "Landroid/os/Handler;", "getHandler$dd_sdk_android_rum_release", "()Landroid/os/Handler;", "Lzh0/b;", "getTelemetryEventHandler$dd_sdk_android_rum_release", "()Lzh0/b;", "Ljh0/d;", "Ljava/util/concurrent/ExecutorService;", "L", "()Ljava/util/concurrent/ExecutorService;", "Lfh0/g;", "Lfh0/g;", "getRootScope$dd_sdk_android_rum_release", "()Lfh0/g;", "setRootScope$dd_sdk_android_rum_release", "(Lfh0/g;)V", "rootScope", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "getKeepAliveRunnable$dd_sdk_android_rum_release", "()Ljava/lang/Runnable;", "keepAliveRunnable", "Lzg0/l;", "internalProxy", "", "Ljava/util/Map;", "globalAttributes", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isDebugEnabled", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nh0.f */
/* loaded from: classes17.dex */
public final class C55132f implements InterfaceC87227f, InterfaceC55128b {

    /* renamed from: p */
    public static final long f218207p = TimeUnit.MINUTES.toMillis(5);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC32015a sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    public final float sampleRate;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean backgroundTrackingEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean trackFrustrations;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27076a<Object> writer;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Handler handler;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C87338b telemetryEventHandler;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC36629d sessionEndedMetricDispatcher;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService executorService;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC27267g rootScope;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final Runnable keepAliveRunnable;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C87233l internalProxy;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Map<String, Object> globalAttributes;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean isDebugEnabled;

    /* compiled from: DatadogRumMonitor.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "sessionId", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: nh0.f$b */
    public static final class b extends Lambda implements Function1<String, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str) {
            if (str != null) {
                C55132f.this.sessionEndedMetricDispatcher.mo109453c(str);
            }
        }
    }

    public C55132f(@NotNull String applicationId, @NotNull InterfaceC32015a sdkCore, float f14, boolean z14, boolean z15, @NotNull InterfaceC27076a<Object> writer, @NotNull Handler handler, @NotNull C87338b telemetryEventHandler, @NotNull InterfaceC36629d sessionEndedMetricDispatcher, @NotNull InterfaceC68649b firstPartyHostHeaderTypeResolver, @NotNull InterfaceC68724m cpuVitalMonitor, @NotNull InterfaceC68724m memoryVitalMonitor, @NotNull InterfaceC68724m frameRateVitalMonitor, @NotNull InterfaceC87232k sessionListener, @NotNull ExecutorService executorService, @NotNull InterfaceC75626a initialResourceIdentifier, InterfaceC72564a interfaceC72564a, InterfaceC52252a interfaceC52252a) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(telemetryEventHandler, "telemetryEventHandler");
        Intrinsics.checkNotNullParameter(sessionEndedMetricDispatcher, "sessionEndedMetricDispatcher");
        Intrinsics.checkNotNullParameter(firstPartyHostHeaderTypeResolver, "firstPartyHostHeaderTypeResolver");
        Intrinsics.checkNotNullParameter(cpuVitalMonitor, "cpuVitalMonitor");
        Intrinsics.checkNotNullParameter(memoryVitalMonitor, "memoryVitalMonitor");
        Intrinsics.checkNotNullParameter(frameRateVitalMonitor, "frameRateVitalMonitor");
        Intrinsics.checkNotNullParameter(sessionListener, "sessionListener");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(initialResourceIdentifier, "initialResourceIdentifier");
        this.sdkCore = sdkCore;
        this.sampleRate = f14;
        this.backgroundTrackingEnabled = z14;
        this.trackFrustrations = z15;
        this.writer = writer;
        this.handler = handler;
        this.telemetryEventHandler = telemetryEventHandler;
        this.sessionEndedMetricDispatcher = sessionEndedMetricDispatcher;
        this.executorService = executorService;
        this.rootScope = new C27263c(applicationId, sdkCore, f14, z14, z15, firstPartyHostHeaderTypeResolver, cpuVitalMonitor, memoryVitalMonitor, frameRateVitalMonitor, sessionEndedMetricDispatcher, new C6531d(sessionListener, telemetryEventHandler), initialResourceIdentifier, interfaceC72564a, interfaceC52252a);
        Runnable runnable = new Runnable() { // from class: nh0.e
            @Override // java.lang.Runnable
            public final void run() {
                C55132f.m171550O(this.f218205d);
            }
        };
        this.keepAliveRunnable = runnable;
        this.internalProxy = new C87233l(this);
        handler.postDelayed(runnable, f218207p);
        this.globalAttributes = new ConcurrentHashMap();
        this.isDebugEnabled = new AtomicBoolean(false);
    }

    /* renamed from: H */
    public static final void m171548H(C55132f this$0, Function1 callback) {
        InterfaceC27267g interfaceC27267gM80827f;
        RumContext rumContextMo80806d;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        InterfaceC27267g interfaceC27267g = this$0.rootScope;
        String str = null;
        C27263c c27263c = interfaceC27267g instanceof C27263c ? (C27263c) interfaceC27267g : null;
        if (c27263c != null && (interfaceC27267gM80827f = c27263c.m80827f()) != null && (rumContextMo80806d = interfaceC27267gM80827f.getRumContext()) != null) {
            String sessionId = rumContextMo80806d.getSessionId();
            if (rumContextMo80806d.getSessionState() != C27269i.d.NOT_TRACKED && !Intrinsics.m123810e(sessionId, RumContext.INSTANCE.m64079b())) {
                str = sessionId;
            }
        }
        callback.invoke(str);
    }

    /* renamed from: N */
    public static final void m171549N(C55132f this$0, AbstractC27265e event) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(event, "$event");
        synchronized (this$0.rootScope) {
            this$0.rootScope.mo80805c(event, this$0.writer);
            this$0.m171558P();
            Unit unit = Unit.f159932a;
        }
        this$0.handler.postDelayed(this$0.keepAliveRunnable, f218207p);
    }

    /* renamed from: O */
    public static final void m171550O(C55132f this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m171557M(new AbstractC27265e.KeepAlive(null, 1, null));
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: A */
    public void mo171529A(@NotNull Object key, @NotNull ResourceTiming timing) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(timing, "timing");
        m171557M(new AbstractC27265e.AddResourceTiming(key, timing, null, 4, null));
    }

    /* renamed from: F */
    public final void m171551F() throws UnsupportedOperationException, InterruptedException {
        BlockingQueue<Runnable> queue;
        ArrayList arrayList = new ArrayList();
        ExecutorService executorService = this.executorService;
        ThreadPoolExecutor threadPoolExecutor = executorService instanceof ThreadPoolExecutor ? (ThreadPoolExecutor) executorService : null;
        if (threadPoolExecutor != null && (queue = threadPoolExecutor.getQueue()) != null) {
            queue.drainTo(arrayList);
        }
        this.executorService.shutdown();
        this.executorService.awaitTermination(10L, TimeUnit.SECONDS);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
    }

    /* renamed from: G */
    public void m171552G(@NotNull final Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C29924b.m89288a(this.executorService, "Get current session ID", this.sdkCore.getInternalLogger(), new Runnable() { // from class: nh0.d
            @Override // java.lang.Runnable
            public final void run() {
                C55132f.m171548H(this.f218203d, callback);
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: I */
    public final EnumC6538k m171553I(Map<String, ? extends Object> attributes) {
        Object obj = attributes.get("_dd.error.source_type");
        String lowerCase = null;
        String str = obj instanceof String ? (String) obj : null;
        if (str != null) {
            Locale US = Locale.US;
            Intrinsics.checkNotNullExpressionValue(US, "US");
            lowerCase = str.toLowerCase(US);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase != null) {
            switch (lowerCase.hashCode()) {
                case -861391249:
                    if (lowerCase.equals("android")) {
                        return EnumC6538k.ANDROID;
                    }
                    break;
                case -760334308:
                    if (lowerCase.equals("flutter")) {
                        return EnumC6538k.FLUTTER;
                    }
                    break;
                case -380982102:
                    if (lowerCase.equals("ndk+il2cpp")) {
                        return EnumC6538k.NDK_IL2CPP;
                    }
                    break;
                case 108917:
                    if (lowerCase.equals("ndk")) {
                        return EnumC6538k.NDK;
                    }
                    break;
                case 150940456:
                    if (lowerCase.equals("browser")) {
                        return EnumC6538k.BROWSER;
                    }
                    break;
                case 828638245:
                    if (lowerCase.equals("react-native")) {
                        return EnumC6538k.REACT_NATIVE;
                    }
                    break;
            }
        }
        return EnumC6538k.ANDROID;
    }

    /* renamed from: J */
    public final String m171554J(Map<String, ? extends Object> attributes) {
        Object obj = attributes.get("_dd.error_type");
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: K */
    public final Time m171555K(Map<String, ? extends Object> attributes) {
        Time timeM64084a;
        Object obj = attributes.get("_dd.timestamp");
        Long l14 = obj instanceof Long ? (Long) obj : null;
        return (l14 == null || (timeM64084a = C21819e.m64084a(l14.longValue())) == null) ? new Time(0L, 0L, 3, null) : timeM64084a;
    }

    @NotNull
    /* renamed from: L, reason: from getter */
    public final ExecutorService getExecutorService() {
        return this.executorService;
    }

    /* renamed from: M */
    public final void m171557M(@NotNull final AbstractC27265e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if ((event instanceof AbstractC27265e.AddError) && ((AbstractC27265e.AddError) event).getIsFatal()) {
            synchronized (this.rootScope) {
                this.rootScope.mo80805c(event, this.writer);
            }
        } else {
            if (event instanceof AbstractC27265e.TelemetryEventWrapper) {
                this.telemetryEventHandler.m274331t((AbstractC27265e.TelemetryEventWrapper) event, this.writer);
                return;
            }
            this.handler.removeCallbacks(this.keepAliveRunnable);
            if (this.executorService.isShutdown()) {
                return;
            }
            C29924b.m89288a(this.executorService, "Rum event handling", this.sdkCore.getInternalLogger(), new Runnable() { // from class: nh0.c
                @Override // java.lang.Runnable
                public final void run() {
                    C55132f.m171549N(this.f218201d, event);
                }
            });
        }
    }

    /* renamed from: Q */
    public void m171559Q() {
        m171557M(new AbstractC27265e.SdkInit(DdRumContentProvider.INSTANCE.m35487b() == 100, null, 2, null));
    }

    /* renamed from: R */
    public final void m171560R() {
        this.handler.removeCallbacks(this.keepAliveRunnable);
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: a */
    public void mo171561a(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        m171557M(new AbstractC27265e.AddCustomTiming(name, null, 2, null));
    }

    @Override // zg0.InterfaceC87227f
    public void addAttribute(@NotNull String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value == null) {
            this.globalAttributes.remove(key);
        } else {
            this.globalAttributes.put(key, value);
        }
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: b */
    public void mo171562b(@NotNull String message, @NotNull EnumC87226e source, Throwable throwable, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Time timeM171555K = m171555K(attributes);
        String strM171554J = m171554J(attributes);
        Map mapM123589B = C41077t.m123589B(attributes);
        Object objRemove = mapM123589B.remove("_dd.error.threads");
        List listM123527n = objRemove instanceof List ? (List) objRemove : null;
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        m171557M(new AbstractC27265e.AddError(message, source, throwable, null, false, mapM123589B, timeM171555K, strM171554J, null, listM123527n, null, 1280, null));
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: c */
    public void mo171530c(@NotNull C79469a key, Integer statusCode, Long size, @NotNull EnumC87230i kind, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StopResource(key, statusCode != null ? Long.valueOf(statusCode.intValue()) : null, size, kind, C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: d */
    public void mo171563d(@NotNull String key, Integer statusCode, Long size, @NotNull EnumC87230i kind, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StopResource(key, statusCode != null ? Long.valueOf(statusCode.intValue()) : null, size, kind, C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: e */
    public void mo171531e(@NotNull C79469a key, @NotNull EnumC87231j method, @NotNull String url, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StartResource(key, url, method, C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: f */
    public void mo171564f(@NotNull Object key, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StopView(RumScopeKey.Companion.m80980b(RumScopeKey.INSTANCE, key, null, 2, null), C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: g */
    public void mo171536g(@NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull List<ThreadDump> threads) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(threads, "threads");
        Time time = new Time(0L, 0L, 3, null);
        m171557M(new AbstractC27265e.AddError(message, source, throwable, null, true, C41077t.m123590j(), time, null, null, threads, Long.valueOf(time.getNanoTime() - this.sdkCore.mo94790b()), 384, null));
    }

    @Override // zg0.InterfaceC87227f
    @NotNull
    public Map<String, Object> getAttributes() {
        return this.globalAttributes;
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: h */
    public void mo171532h() {
        m171557M(new AbstractC27265e.TelemetryEventWrapper(AbstractC60023a.c.f238632a, null, 2, null));
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: i */
    public void mo171537i(@NotNull String testId, @NotNull String resultId) {
        Intrinsics.checkNotNullParameter(testId, "testId");
        Intrinsics.checkNotNullParameter(resultId, "resultId");
        m171557M(new AbstractC27265e.SetSyntheticsTestAttribute(testId, resultId, null, 4, null));
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: j */
    public void mo171538j(long durationNs, @NotNull String target) {
        Intrinsics.checkNotNullParameter(target, "target");
        m171557M(new AbstractC27265e.AddLongTask(durationNs, target, null, 4, null));
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: k */
    public void mo171539k() {
        m171552G(new b());
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: l */
    public void mo171540l(@NotNull String viewId, @NotNull AbstractC55134h event) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC55134h.Action) {
            AbstractC55134h.Action action = (AbstractC55134h.Action) event;
            m171557M(new AbstractC27265e.ActionSent(viewId, action.getFrustrationCount(), action.getType(), action.getEventEndTimestampInNanos(), null, 16, null));
            return;
        }
        if (event instanceof AbstractC55134h.Resource) {
            AbstractC55134h.Resource resource = (AbstractC55134h.Resource) event;
            m171557M(new AbstractC27265e.ResourceSent(viewId, resource.getResourceId(), resource.getResourceStopTimestampInNanos(), null, 8, null));
        } else if (event instanceof AbstractC55134h.Error) {
            AbstractC55134h.Error error = (AbstractC55134h.Error) event;
            m171557M(new AbstractC27265e.ErrorSent(viewId, error.getResourceId(), error.getResourceStopTimestampInNanos(), null, 8, null));
        } else if (event instanceof AbstractC55134h.d) {
            m171557M(new AbstractC27265e.LongTaskSent(viewId, false, null, 4, null));
        } else if (event instanceof AbstractC55134h.c) {
            m171557M(new AbstractC27265e.LongTaskSent(viewId, true, null, 4, null));
        }
    }

    @Override // zg0.InterfaceC87227f
    @NotNull
    /* renamed from: m, reason: from getter */
    public C87233l getInternalProxy() {
        return this.internalProxy;
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: n */
    public void mo171566n(@NotNull String message, @NotNull EnumC87226e source, String stacktrace, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.AddError(message, source, null, stacktrace, false, C41077t.m123604x(attributes), m171555K(attributes), m171554J(attributes), m171553I(attributes), C41063f.m123527n(), null, 1024, null));
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: o */
    public void mo171533o(@NotNull C79469a key, Integer statusCode, @NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StopResourceWithError(key, statusCode != null ? Long.valueOf(statusCode.intValue()) : null, message, source, throwable, C41077t.m123604x(attributes), null, 64, null));
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: p */
    public void mo171567p(@NotNull Map<String, ? extends Object> featureFlags) {
        Intrinsics.checkNotNullParameter(featureFlags, "featureFlags");
        m171557M(new AbstractC27265e.AddFeatureFlagEvaluations(featureFlags, null, 2, null));
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: q */
    public void mo171568q(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StartAction(type, name, true, C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: r */
    public void mo171569r(@NotNull String key, @NotNull EnumC87231j method, @NotNull String url, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StartResource(key, url, method, C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // zg0.InterfaceC87227f
    public void removeAttribute(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.globalAttributes.remove(key);
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: s */
    public void mo171570s(@NotNull String key, Integer statusCode, @NotNull String message, @NotNull EnumC87226e source, @NotNull Throwable throwable, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StopResourceWithError(key, statusCode != null ? Long.valueOf(statusCode.intValue()) : null, message, source, throwable, C41077t.m123604x(attributes), null, 64, null));
    }

    @Override // nh0.InterfaceC55127a
    /* renamed from: t */
    public void mo171534t(@NotNull Object key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m171557M(new AbstractC27265e.WaitForResourceTiming(key, null, 2, null));
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: u */
    public void mo171541u(@NotNull String viewId, @NotNull AbstractC55134h event) {
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof AbstractC55134h.Action) {
            m171557M(new AbstractC27265e.ActionDropped(viewId, null, 2, null));
            return;
        }
        if (event instanceof AbstractC55134h.Resource) {
            m171557M(new AbstractC27265e.ResourceDropped(viewId, ((AbstractC55134h.Resource) event).getResourceId(), null, 4, null));
            return;
        }
        if (event instanceof AbstractC55134h.Error) {
            m171557M(new AbstractC27265e.ErrorDropped(viewId, ((AbstractC55134h.Error) event).getResourceId(), null, 4, null));
        } else if (event instanceof AbstractC55134h.d) {
            m171557M(new AbstractC27265e.LongTaskDropped(viewId, false, null, 4, null));
        } else if (event instanceof AbstractC55134h.c) {
            m171557M(new AbstractC27265e.LongTaskDropped(viewId, true, null, 4, null));
        }
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: v */
    public void mo171571v(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StopAction(type, name, C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: w */
    public void mo171572w(@NotNull Object key, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StartView(RumScopeKey.INSTANCE.m80981a(key, name), C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: x */
    public void mo171542x() {
        m171557M(new AbstractC27265e.WebViewEvent(null, 1, null));
    }

    @Override // zg0.InterfaceC87227f
    /* renamed from: y */
    public void mo171573y(@NotNull EnumC87224c type, @NotNull String name, @NotNull Map<String, ? extends Object> attributes) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        m171557M(new AbstractC27265e.StartAction(type, name, false, C41077t.m123604x(attributes), m171555K(attributes)));
    }

    @Override // nh0.InterfaceC55128b
    /* renamed from: z */
    public void mo171543z(@NotNull AbstractC60023a telemetryEvent) {
        Intrinsics.checkNotNullParameter(telemetryEvent, "telemetryEvent");
        m171557M(new AbstractC27265e.TelemetryEventWrapper(telemetryEvent, null, 2, null));
    }

    /* renamed from: P */
    public final void m171558P() {
    }
}
