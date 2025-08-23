package lf0;

import af0.C0755b;
import android.app.Application;
import android.content.Context;
import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import cf0.NetworkInfo;
import cf0.TimeInfo;
import cg0.InterfaceC8154c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.gson.C19435m;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import df0.InterfaceC21721a;
import df0.InterfaceC21722b;
import df0.InterfaceC21723c;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import eg0.C24715c;
import eg0.InterfaceC24719g;
import gg0.C29924b;
import hf0.InterfaceC32015a;
import if0.Configuration;
import if0.EnumC34189d;
import if0.EnumC34192g;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import lg0.InterfaceExecutorServiceC43844a;
import mg0.C52197a;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import pf0.C59973a;
import pf0.C59974b;
import pg0.AbstractC60023a;
import qf0.C62292b;
import rg0.InterfaceC65401d;
import sf0.InterfaceC68649b;
import yg0.EnumC85379a;

/* compiled from: DatadogCore.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u0000 ©\u00012\u00020\u0001:\u0001mBK\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J#\u0010\u001b\u001a\u00020\u00112\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020!2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010\u0013J\u000f\u0010'\u001a\u00020\u0011H\u0002¢\u0006\u0004\b'\u0010\u0013J\u0017\u0010(\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u0004\u0018\u00010/2\u0006\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00112\u0006\u00103\u001a\u000202H\u0017¢\u0006\u0004\b4\u00105JC\u00109\u001a\u00020\u00112\b\u00106\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\b\u00107\u001a\u0004\u0018\u00010\u00042\u0014\u00108\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0017¢\u0006\u0004\b9\u0010:JH\u0010>\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00042/\u0010=\u001a+\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190;¢\u0006\f\b<\u0012\b\b\u0006\u0012\u0004\b\b(\u0003\u0012\u0004\u0012\u00020\u00110\u0007H\u0016¢\u0006\u0004\b>\u0010?J%\u0010@\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010D\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00042\u0006\u0010C\u001a\u00020BH\u0016¢\u0006\u0004\bD\u0010EJ\u001f\u0010H\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bH\u0010IJ\u001f\u0010J\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u00042\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bJ\u0010IJ\u0017\u0010K\u001a\u00020\u00112\u0006\u0010.\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020N2\u0006\u0010M\u001a\u00020\u0004H\u0016¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020Q2\u0006\u0010M\u001a\u00020\u0004H\u0016¢\u0006\u0004\bR\u0010SJ\u0019\u0010V\u001a\u00020\u00112\b\u0010U\u001a\u0004\u0018\u00010TH\u0016¢\u0006\u0004\bV\u0010WJ\u0017\u0010Z\u001a\u00020\u00112\u0006\u0010Y\u001a\u00020XH\u0017¢\u0006\u0004\bZ\u0010[J\u0017\u0010^\u001a\u00020\u00112\u0006\u0010]\u001a\u00020\\H\u0017¢\u0006\u0004\b^\u0010_J\u000f\u0010`\u001a\u00020NH\u0016¢\u0006\u0004\b`\u0010aJ\u0015\u0010c\u001a\b\u0012\u0004\u0012\u00020/0bH\u0016¢\u0006\u0004\bc\u0010dJ\u0011\u0010f\u001a\u0004\u0018\u00010eH\u0016¢\u0006\u0004\bf\u0010gJ\u0017\u0010h\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\bh\u0010)J\u000f\u0010i\u001a\u00020\u0011H\u0000¢\u0006\u0004\bi\u0010\u0013R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b@\u0010j\u001a\u0004\bk\u0010lR\u001a\u0010\u0006\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\bm\u0010j\u001a\u0004\bn\u0010lR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bc\u0010oR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010pR\"\u0010w\u001a\u00020q8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bV\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\u0016\u0010z\u001a\u00020x8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b^\u0010yR'\u0010\u0080\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020{0;8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR\u001e\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0088\u0001\u001a\u0005\u0018\u00010\u0085\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001d\u0010\u008b\u0001\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\u000e\n\u0005\b9\u0010\u0089\u0001\u001a\u0005\b|\u0010\u008a\u0001R2\u0010\u0093\u0001\u001a\u00020!2\u0007\u0010\u008c\u0001\u001a\u00020!8\u0016@PX\u0096\u000e¢\u0006\u0018\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R\u001a\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0017\u0010\u0099\u0001\u001a\u00020!8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0090\u0001R\u0018\u0010\u009c\u0001\u001a\u00030\u009a\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u009b\u0001R\u0016\u0010\u009d\u0001\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u008d\u0001\u0010lR\u0018\u0010 \u0001\u001a\u00030\u009e\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0081\u0001\u0010\u009f\u0001R\u0018\u0010¤\u0001\u001a\u00030¡\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¢\u0001\u0010£\u0001R\u001a\u0010¨\u0001\u001a\u0005\u0018\u00010¥\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\b¦\u0001\u0010§\u0001R\u0019\u0010«\u0001\u001a\u0004\u0018\u00010\\8WX\u0096\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001R\u0016\u0010\u00ad\u0001\u001a\u00020\\8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\bm\u0010¬\u0001¨\u0006®\u0001"}, m122960d2 = {"Llf0/i;", "Lhf0/a;", "Landroid/content/Context;", "context", "", "instanceId", "name", "Lkotlin/Function1;", "Ldf0/e;", "Lbf0/a;", "internalLoggerProvider", "Llg0/a$a;", "executorServiceFactory", "Lcg0/c;", "buildSdkVersionProvider", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Llg0/a$a;Lcg0/c;)V", "", "H", "()V", "Lif0/e;", "configuration", "L", "(Lif0/e;)Lif0/e;", "", "", "additionalConfiguration", "D", "(Ljava/util/Map;)V", "appContext", "R", "(Landroid/content/Context;)V", "envName", "", "K", "(Ljava/lang/String;)Z", "J", "(Landroid/content/Context;)Z", "S", "M", "N", "(Lif0/e;)V", "Ldf0/a;", "feature", "p", "(Ldf0/a;)V", "featureName", "Ldf0/d;", "getFeature", "(Ljava/lang/String;)Ldf0/d;", "Lyg0/a;", OTVendorUtils.CONSENT_TYPE, "w", "(Lyg0/a;)V", "id", "email", "extraInfo", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "", "Lkotlin/ParameterName;", "updateCallback", "r", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/util/Map;", "Ldf0/c;", "receiver", "o", "(Ljava/lang/String;Ldf0/c;)V", "Ldf0/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "d", "(Ljava/lang/String;Ldf0/b;)V", "s", "n", "(Ljava/lang/String;)V", "executorContext", "Ljava/util/concurrent/ExecutorService;", "q", "(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "m", "(Ljava/lang/String;)Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/UUID;", "anonymousId", "e", "(Ljava/util/UUID;)V", "", "data", "x", "([B)V", "", "anrTimestamp", PhoneLaunchActivity.TAG, "(J)V", "y", "()Ljava/util/concurrent/ExecutorService;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lcf0/a;", "z", "()Lcf0/a;", "G", "U", "Ljava/lang/String;", "getInstanceId$dd_sdk_android_core_release", "()Ljava/lang/String;", "b", "getName", "Llg0/a$a;", "Lcg0/c;", "Llf0/e;", "Llf0/e;", "F", "()Llf0/e;", "P", "(Llf0/e;)V", "coreFeature", "Ljava/lang/Thread;", "Ljava/lang/Thread;", "shutdownHook", "Llf0/n;", "g", "Ljava/util/Map;", "getFeatures$dd_sdk_android_core_release", "()Ljava/util/Map;", "features", "h", "Landroid/content/Context;", "getContext$dd_sdk_android_core_release", "()Landroid/content/Context;", "Lpf0/b;", "i", "Lpf0/b;", "processLifecycleMonitor", "Lbf0/a;", "()Lbf0/a;", "internalLogger", "<set-?>", "k", "Z", Defaults.ABLY_VERSION_PARAM, "()Z", "Q", "(Z)V", "isDeveloperModeEnabled", "Llf0/a;", "E", "()Llf0/a;", "contextProvider", "I", "isActive", "Lcf0/f;", "()Lcf0/f;", "time", "service", "Lsf0/b;", "()Lsf0/b;", "firstPartyHostResolver", "Lcf0/d;", "t", "()Lcf0/d;", "networkInfo", "Lcom/google/gson/m;", "u", "()Lcom/google/gson/m;", "lastViewEvent", "l", "()Ljava/lang/Long;", "lastFatalAnrSent", "()J", "appStartTimeNs", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf0.i */
/* loaded from: classes17.dex */
public final class C43740i implements InterfaceC32015a {

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: m */
    public static final long f175200m = TimeUnit.SECONDS.toMillis(5);

    /* renamed from: n */
    public static final long f175201n = System.nanoTime();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String instanceId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: c, reason: from kotlin metadata */
    public final InterfaceExecutorServiceC43844a.a executorServiceFactory;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8154c buildSdkVersionProvider;

    /* renamed from: e, reason: from kotlin metadata */
    public C43736e coreFeature;

    /* renamed from: f, reason: from kotlin metadata */
    public Thread shutdownHook;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Map<String, C43745n> features;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: i, reason: from kotlin metadata */
    public C59974b processLifecycleMonitor;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isDeveloperModeEnabled;

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ldf0/e;", "it", "Lqf0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;)Lqf0/b;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: lf0.i$a */
    public static final class a extends Lambda implements Function1<InterfaceC21725e, C62292b> {

        /* renamed from: d */
        public static final a f175213d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C62292b invoke(@NotNull InterfaceC21725e it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return new C62292b(it, null, null, 6, null);
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000b¨\u0006\u0012"}, m122960d2 = {"Llf0/i$b;", "", "<init>", "()V", "", "startupTimeNs", "J", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "", "ENV_NAME_VALIDATION_REG_EX", "Ljava/lang/String;", "EVENT_RECEIVER_ALREADY_EXISTS", "MESSAGE_ENV_NAME_NOT_VALID", "MISSING_FEATURE_FOR_CONTEXT_UPDATE_LISTENER", "MISSING_FEATURE_FOR_EVENT_RECEIVER", "NO_NEED_TO_WRITE_LAST_VIEW_EVENT", "SHUTDOWN_THREAD_NAME", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m137425a() {
            return C43740i.f175201n;
        }

        public Companion() {
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f175214d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to remove shutdown hook, Runtime is already shutting down";
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f175215d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Security Manager denied removing shutdown hook ";
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$e */
    public static final class e extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f175216d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f175216d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Cannot add event listener for feature \"%s\", it is not registered.", Arrays.copyOf(new Object[]{this.f175216d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$f */
    public static final class f extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f175217d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f175217d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Cannot add event receiver for feature \"%s\", it is not registered.", Arrays.copyOf(new Object[]{this.f175217d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$g */
    public static final class g extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ String f175218d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f175218d = str;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Feature \"%s\" already has event receiver registered, overwriting it.", Arrays.copyOf(new Object[]{this.f175218d}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$h */
    public static final class h extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final h f175219d = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unable to add shutdown hook, Runtime is already shutting down";
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$i */
    public static final class i extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final i f175220d = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Shutdown hook was rejected";
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$j */
    public static final class j extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final j f175221d = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Security Manager denied adding shutdown hook ";
        }
    }

    /* compiled from: DatadogCore.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.i$k */
    public static final class k extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final k f175222d = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "No need to write last RUM view event: NDK crash reports feature is not enabled and API is below 30.";
        }
    }

    public C43740i(@NotNull Context context, @NotNull String instanceId, @NotNull String name, @NotNull Function1<? super InterfaceC21725e, ? extends InterfaceC6448a> internalLoggerProvider, InterfaceExecutorServiceC43844a.a aVar, @NotNull InterfaceC8154c buildSdkVersionProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(internalLoggerProvider, "internalLoggerProvider");
        Intrinsics.checkNotNullParameter(buildSdkVersionProvider, "buildSdkVersionProvider");
        this.instanceId = instanceId;
        this.name = name;
        this.executorServiceFactory = aVar;
        this.buildSdkVersionProvider = buildSdkVersionProvider;
        this.features = new ConcurrentHashMap();
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.context = applicationContext;
        this.internalLogger = internalLoggerProvider.invoke(this);
    }

    /* renamed from: O */
    public static final void m137406O(C43740i this$0, Configuration configuration) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(configuration, "$configuration");
        InterfaceC21724d feature = this$0.getFeature("rum");
        if (feature == null) {
            return;
        }
        boolean crashReportsEnabled = configuration.getCrashReportsEnabled();
        long windowDurationMs = configuration.getCoreConfig().getBatchSize().getWindowDurationMs();
        boolean z14 = configuration.getCoreConfig().getProxy() != null;
        configuration.getCoreConfig().m101886g();
        feature.mo63805a(new AbstractC60023a.Configuration(crashReportsEnabled, windowDurationMs, configuration.getCoreConfig().getUploadFrequency().getBaseStepMs(), z14, false, configuration.getCoreConfig().getBatchProcessingLevel().getMaxBatchesPerUploadJob()));
    }

    /* renamed from: T */
    public static final void m137407T(C43740i this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m137423U();
    }

    /* renamed from: D */
    public final void m137408D(Map<String, ? extends Object> additionalConfiguration) {
        Object obj = additionalConfiguration.get("_dd.source");
        if (obj != null && (obj instanceof String) && !StringsKt.m130339n0((CharSequence) obj)) {
            m137410F().m137381r0((String) obj);
        }
        Object obj2 = additionalConfiguration.get("_dd.sdk_version");
        if (obj2 != null && (obj2 instanceof String) && !StringsKt.m130339n0((CharSequence) obj2)) {
            m137410F().m137379q0((String) obj2);
        }
        Object obj3 = additionalConfiguration.get("_dd.version");
        if (obj3 == null || !(obj3 instanceof String) || StringsKt.m130339n0((CharSequence) obj3)) {
            return;
        }
        m137410F().getPackageVersionProvider().mo33466a((String) obj3);
    }

    /* renamed from: E */
    public final InterfaceC43732a m137409E() {
        if (m137410F().getInitialized().get()) {
            return m137410F().getContextProvider();
        }
        return null;
    }

    @NotNull
    /* renamed from: F */
    public final C43736e m137410F() {
        C43736e c43736e = this.coreFeature;
        if (c43736e != null) {
            return c43736e;
        }
        Intrinsics.m123828w("coreFeature");
        return null;
    }

    /* renamed from: G */
    public final void m137411G(@NotNull Configuration configuration) {
        Configuration configurationM137416L;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        if (!m137415K(configuration.getEnv())) {
            throw new IllegalArgumentException("The environment name should contain maximum 196 of the following allowed characters [a-zA-Z0-9_:./-] and should never finish with a semicolon.In this case the Datadog SDK will not be initialised.");
        }
        if (m137414J(this.context) && configuration.getCoreConfig().getEnableDeveloperModeWhenDebuggable()) {
            configurationM137416L = m137416L(configuration);
            m137420Q(true);
            C0755b.m2496j(2);
        } else {
            configurationM137416L = configuration;
        }
        InterfaceExecutorServiceC43844a.a aVarM137398a = this.executorServiceFactory;
        if (aVarM137398a == null) {
            aVarM137398a = C43736e.INSTANCE.m137398a();
        }
        m137419P(new C43736e(getInternalLogger(), new C24715c(null, 1, null), aVarM137398a, C43736e.INSTANCE.m137399b()));
        m137410F().m137358c0(this.context, this.instanceId, configurationM137416L, EnumC85379a.PENDING);
        m137408D(configurationM137416L.m101867d());
        if (configurationM137416L.getCrashReportsEnabled()) {
            m137412H();
        }
        m137421R(this.context);
        m137422S();
        m137418N(configuration);
    }

    /* renamed from: H */
    public final void m137412H() {
        mo63817p(new C52197a(this));
    }

    /* renamed from: I */
    public final boolean m137413I() {
        return m137410F().getInitialized().get();
    }

    /* renamed from: J */
    public final boolean m137414J(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* renamed from: K */
    public final boolean m137415K(String envName) {
        return new Regex("[a-zA-Z0-9_:./-]{0,195}[a-zA-Z0-9_./-]").m130253h(envName);
    }

    /* renamed from: L */
    public final Configuration m137416L(Configuration configuration) {
        return Configuration.m101865c(configuration, Configuration.Core.m101880b(configuration.getCoreConfig(), false, false, null, EnumC34189d.SMALL, EnumC34192g.FREQUENT, null, null, null, null, null, null, null, null, 8167, null), null, null, null, null, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
    }

    /* renamed from: M */
    public final void m137417M() {
        if (this.shutdownHook != null) {
            try {
                Runtime runtime = Runtime.getRuntime();
                Thread thread = this.shutdownHook;
                if (thread == null) {
                    Intrinsics.m123828w("shutdownHook");
                    thread = null;
                }
                runtime.removeShutdownHook(thread);
            } catch (IllegalStateException e14) {
                InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, c.f175214d, e14, false, null, 48, null);
            } catch (SecurityException e15) {
                InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, d.f175215d, e15, false, null, 48, null);
            }
        }
    }

    /* renamed from: N */
    public final void m137418N(final Configuration configuration) {
        C29924b.m89289b(m137410F().m137354Y(), "Configuration telemetry", f175200m, TimeUnit.MILLISECONDS, getInternalLogger(), new Runnable() { // from class: lf0.g
            @Override // java.lang.Runnable
            public final void run() {
                C43740i.m137406O(this.f175196d, configuration);
            }
        });
    }

    /* renamed from: P */
    public final void m137419P(@NotNull C43736e c43736e) {
        Intrinsics.checkNotNullParameter(c43736e, "<set-?>");
        this.coreFeature = c43736e;
    }

    /* renamed from: Q */
    public void m137420Q(boolean z14) {
        this.isDeveloperModeEnabled = z14;
    }

    /* renamed from: R */
    public final void m137421R(Context appContext) {
        if (appContext instanceof Application) {
            C59974b c59974b = new C59974b(new C59973a(appContext, getName(), getInternalLogger()));
            ((Application) appContext).registerActivityLifecycleCallbacks(c59974b);
            this.processLifecycleMonitor = c59974b;
        }
    }

    /* renamed from: S */
    public final void m137422S() {
        try {
            this.shutdownHook = new Thread(new Runnable() { // from class: lf0.h
                @Override // java.lang.Runnable
                public final void run() {
                    C43740i.m137407T(this.f175198d);
                }
            }, "datadog_shutdown");
            Runtime runtime = Runtime.getRuntime();
            Thread thread = this.shutdownHook;
            if (thread == null) {
                Intrinsics.m123828w("shutdownHook");
                thread = null;
            }
            runtime.addShutdownHook(thread);
        } catch (IllegalArgumentException e14) {
            InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, i.f175220d, e14, false, null, 48, null);
        } catch (IllegalStateException e15) {
            InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, h.f175219d, e15, false, null, 48, null);
            m137423U();
        } catch (SecurityException e16) {
            InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.ERROR, InterfaceC6448a.d.MAINTAINER, j.f175221d, e16, false, null, 48, null);
        }
    }

    /* renamed from: U */
    public final void m137423U() {
        C59974b c59974b;
        Iterator<Map.Entry<String, C43745n>> it = this.features.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().m137448w();
        }
        this.features.clear();
        Context context = this.context;
        if ((context instanceof Application) && (c59974b = this.processLifecycleMonitor) != null) {
            ((Application) context).unregisterActivityLifecycleCallbacks(c59974b);
        }
        m137410F().m137328A0();
        m137420Q(false);
        m137417M();
    }

    @Override // df0.InterfaceC21725e
    @NotNull
    /* renamed from: a */
    public Map<String, Object> mo63810a(@NotNull String featureName) {
        Map<String, Object> mapMo137314a;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        InterfaceC43732a interfaceC43732aM137409E = m137409E();
        return (interfaceC43732aM137409E == null || (mapMo137314a = interfaceC43732aM137409E.mo137314a(featureName)) == null) ? C41077t.m123590j() : mapMo137314a;
    }

    @Override // hf0.InterfaceC32015a
    /* renamed from: b */
    public long mo94790b() {
        return m137410F().m137380r();
    }

    @Override // hf0.InterfaceC32015a
    @NotNull
    /* renamed from: c */
    public List<InterfaceC21724d> mo94791c() {
        return CollectionsKt.m123352q1(this.features.values());
    }

    @Override // df0.InterfaceC21725e
    /* renamed from: d */
    public void mo63811d(@NotNull String featureName, @NotNull InterfaceC21722b listener) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C43745n c43745n = this.features.get(featureName);
        if (c43745n == null) {
            InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new e(featureName), null, false, null, 56, null);
        } else {
            c43745n.m137444s(listener);
        }
    }

    @Override // df0.InterfaceC21725e
    /* renamed from: e */
    public void mo63812e(UUID anonymousId) {
        m137410F().getUserInfoProvider().mo80690b(anonymousId != null ? anonymousId.toString() : null);
    }

    @Override // hf0.InterfaceC32015a
    /* renamed from: f */
    public void mo94792f(long anrTimestamp) {
        m137410F().m137330B0(anrTimestamp);
    }

    @Override // df0.InterfaceC21725e
    @NotNull
    /* renamed from: g, reason: from getter */
    public InterfaceC6448a getInternalLogger() {
        return this.internalLogger;
    }

    @Override // df0.InterfaceC21725e
    public InterfaceC21724d getFeature(@NotNull String featureName) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return this.features.get(featureName);
    }

    @Override // bf0.InterfaceC6449b
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override // hf0.InterfaceC32015a
    @NotNull
    /* renamed from: h */
    public InterfaceC68649b mo94793h() {
        return m137410F().getFirstPartyHostHeaderTypeResolver();
    }

    @Override // bf0.InterfaceC6449b
    @NotNull
    /* renamed from: i */
    public TimeInfo mo28031i() {
        InterfaceC24719g interfaceC24719gM137352W = m137410F().getTimeProvider();
        long jMo73368b = interfaceC24719gM137352W.mo73368b();
        long jMo73367a = interfaceC24719gM137352W.mo73367a();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long j14 = jMo73367a - jMo73368b;
        return new TimeInfo(timeUnit.toNanos(jMo73368b), timeUnit.toNanos(jMo73367a), timeUnit.toNanos(j14), j14);
    }

    @Override // bf0.InterfaceC6449b
    /* renamed from: j */
    public void mo28032j(String id4, String name, String email, @NotNull Map<String, ? extends Object> extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        m137410F().getUserInfoProvider().mo80692j(id4, name, email, extraInfo);
    }

    @Override // bf0.InterfaceC6449b
    @NotNull
    /* renamed from: k */
    public String mo28033k() {
        return m137410F().getServiceName();
    }

    @Override // hf0.InterfaceC32015a
    /* renamed from: l */
    public Long mo94794l() {
        return m137410F().m137333D();
    }

    @Override // df0.InterfaceC21725e
    @NotNull
    /* renamed from: m */
    public ScheduledExecutorService mo63814m(@NotNull String executorContext) {
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        return m137410F().m137372n(executorContext);
    }

    @Override // df0.InterfaceC21725e
    /* renamed from: n */
    public void mo63815n(@NotNull String featureName) {
        AtomicReference<InterfaceC21723c> atomicReferenceM137434i;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C43745n c43745n = this.features.get(featureName);
        if (c43745n == null || (atomicReferenceM137434i = c43745n.m137434i()) == null) {
            return;
        }
        atomicReferenceM137434i.set(null);
    }

    @Override // df0.InterfaceC21725e
    /* renamed from: o */
    public void mo63816o(@NotNull String featureName, @NotNull InterfaceC21723c receiver) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        C43745n c43745n = this.features.get(featureName);
        if (c43745n == null) {
            InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new f(featureName), null, false, null, 56, null);
            return;
        }
        if (c43745n.m137434i().get() != null) {
            InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new g(featureName), null, false, null, 56, null);
        }
        c43745n.m137434i().set(receiver);
    }

    @Override // df0.InterfaceC21725e
    /* renamed from: p */
    public void mo63817p(@NotNull InterfaceC21721a feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        C43745n c43745n = new C43745n(m137410F(), feature, getInternalLogger(), null, 8, null);
        this.features.put(feature.getName(), c43745n);
        c43745n.m137439n(this.context, this.instanceId);
        String name = feature.getName();
        if (Intrinsics.m123810e(name, "logs")) {
            m137410F().getNdkCrashHandler().mo204602a(this, InterfaceC65401d.a.LOGS);
        } else if (Intrinsics.m123810e(name, "rum")) {
            m137410F().getNdkCrashHandler().mo204602a(this, InterfaceC65401d.a.RUM);
        }
    }

    @Override // df0.InterfaceC21725e
    @NotNull
    /* renamed from: q */
    public ExecutorService mo63818q(@NotNull String executorContext) {
        Intrinsics.checkNotNullParameter(executorContext, "executorContext");
        return m137410F().m137370m(executorContext);
    }

    @Override // df0.InterfaceC21725e
    /* renamed from: r */
    public void mo63819r(@NotNull String featureName, @NotNull Function1<? super Map<String, Object>, Unit> updateCallback) {
        InterfaceC43732a interfaceC43732aM137409E;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        C43745n c43745n = this.features.get(featureName);
        if (c43745n == null || (interfaceC43732aM137409E = m137409E()) == null) {
            return;
        }
        synchronized (c43745n) {
            try {
                HashMap map = new HashMap(interfaceC43732aM137409E.mo137314a(featureName));
                updateCallback.invoke(map);
                interfaceC43732aM137409E.mo137315b(featureName, map);
                for (Map.Entry<String, C43745n> entry : this.features.entrySet()) {
                    String key = entry.getKey();
                    C43745n value = entry.getValue();
                    if (!Intrinsics.m123810e(key, featureName)) {
                        value.m137440o(featureName, map);
                    }
                }
                Unit unit = Unit.f159932a;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // df0.InterfaceC21725e
    /* renamed from: s */
    public void mo63820s(@NotNull String featureName, @NotNull InterfaceC21722b listener) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C43745n c43745n = this.features.get(featureName);
        if (c43745n != null) {
            c43745n.m137443r(listener);
        }
    }

    @Override // hf0.InterfaceC32015a
    @NotNull
    /* renamed from: t */
    public NetworkInfo mo94795t() {
        return m137410F().getNetworkInfoProvider().getLastNetworkInfo();
    }

    @Override // hf0.InterfaceC32015a
    /* renamed from: u */
    public C19435m mo94796u() {
        return m137410F().m137334E();
    }

    @Override // hf0.InterfaceC32015a
    /* renamed from: v, reason: from getter */
    public boolean getIsDeveloperModeEnabled() {
        return this.isDeveloperModeEnabled;
    }

    @Override // bf0.InterfaceC6449b
    /* renamed from: w */
    public void mo28034w(@NotNull EnumC85379a consent) {
        Intrinsics.checkNotNullParameter(consent, "consent");
        m137410F().getTrackingConsentProvider().mo28320b(consent);
    }

    @Override // hf0.InterfaceC32015a
    /* renamed from: x */
    public void mo94798x(@NotNull byte[] data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.buildSdkVersionProvider.getVersion() >= 30 || this.features.containsKey("ndk-crash-reporting")) {
            m137410F().m137332C0(data);
        } else {
            InterfaceC6448a.b.m28025a(getInternalLogger(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.MAINTAINER, k.f175222d, null, false, null, 56, null);
        }
    }

    @Override // hf0.InterfaceC32015a
    @NotNull
    /* renamed from: y */
    public ExecutorService mo94799y() {
        return m137410F().m137343N();
    }

    @Override // hf0.InterfaceC32015a
    /* renamed from: z */
    public DatadogContext mo94800z() {
        InterfaceC43732a interfaceC43732aM137409E = m137409E();
        if (interfaceC43732aM137409E != null) {
            return interfaceC43732aM137409E.getContext();
        }
        return null;
    }

    public /* synthetic */ C43740i(Context context, String str, String str2, Function1 function1, InterfaceExecutorServiceC43844a.a aVar, InterfaceC8154c interfaceC8154c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, str, str2, (i14 & 8) != 0 ? a.f175213d : function1, (i14 & 16) != 0 ? null : aVar, (i14 & 32) != 0 ? InterfaceC8154c.INSTANCE.m33467a() : interfaceC8154c);
    }
}
