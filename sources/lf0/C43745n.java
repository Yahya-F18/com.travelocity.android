package lf0;

import ag0.C0814b;
import android.app.Application;
import android.content.Context;
import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.libraries.places.api.model.PlaceTypes;
import df0.InterfaceC21721a;
import df0.InterfaceC21722b;
import df0.InterfaceC21723c;
import df0.InterfaceC21724d;
import df0.InterfaceC21726f;
import ef0.InterfaceC24677c;
import ff0.FeatureStorageConfiguration;
import ff0.InterfaceC27077b;
import gf0.InterfaceC29783a;
import if0.InterfaceC34193h;
import ig0.InterfaceC34214b;
import io.ably.lib.transport.Defaults;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import lg0.InterfaceExecutorServiceC43844a;
import nf0.DataUploadConfiguration;
import of0.C57451a;
import of0.C57453c;
import of0.C57455e;
import of0.C57457g;
import of0.C57458h;
import of0.InterfaceC57454d;
import of0.InterfaceC57460j;
import og0.C57476g;
import og0.InterfaceC57473d;
import org.jetbrains.annotations.NotNull;
import pf0.C59974b;
import rf0.C65342b;
import rf0.C65346f;
import rf0.InterfaceC65345e;
import uf0.C75578c;
import uf0.C75583h;
import uf0.C75589n;
import uf0.InterfaceC75590o;
import vf0.C77741d;
import vf0.C77742e;
import vf0.C77743f;
import vf0.C77744g;
import vf0.C77745h;
import wf0.C79366c;
import wf0.C79372i;
import wf0.FilePersistenceConfig;
import wf0.InterfaceC79367d;
import wf0.InterfaceC79370g;
import xf0.C82663f;
import yf0.InterfaceC85329c;
import yg0.InterfaceC85380b;
import yh0.InterfaceC85432a;

/* compiled from: SdkFeature.kt */
@Metadata(m122959d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 I2\u00020\u0001:\u0001CB)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0015\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ;\u0010$\u001a\u00020#2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J/\u0010)\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020#2\u0006\u0010&\u001a\u00020\u001f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b+\u0010,J\u0017\u00100\u001a\u00020/2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J\u0019\u00104\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105J\u001d\u00106\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010 \u001a\u00020\u001f¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\f¢\u0006\u0004\b8\u0010\u000eJ1\u0010?\u001a\u00020\f2\u0006\u0010:\u001a\u0002092\u0018\u0010>\u001a\u0014\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020=\u0012\u0004\u0012\u00020\f0;H\u0016¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\f2\u0006\u0010B\u001a\u00020AH\u0016¢\u0006\u0004\bC\u0010DJ\u0019\u0010F\u001a\u00028\u0000\"\b\b\u0000\u0010E*\u00020\u0004H\u0016¢\u0006\u0004\bF\u0010GJ-\u0010I\u001a\u00020\f2\u0006\u0010&\u001a\u00020\u001f2\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u001f\u0012\u0006\u0012\u0004\u0018\u00010A0HH\u0000¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\f2\u0006\u0010L\u001a\u00020KH\u0000¢\u0006\u0004\bM\u0010NJ\u0017\u0010O\u001a\u00020\f2\u0006\u0010L\u001a\u00020KH\u0000¢\u0006\u0004\bO\u0010NR\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010P\u001a\u0004\bQ\u0010RR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\bF\u0010S\u001a\u0004\bT\u0010GR\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010U\u001a\u0004\bV\u0010WR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\"\u0010_\u001a\u00020Z8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\r\u0010[\u001a\u0004\bX\u0010\\\"\u0004\b]\u0010^R\u001a\u0010d\u001a\u00020`8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u0010a\u001a\u0004\bb\u0010cRD\u0010l\u001a&\u0012\f\u0012\n f*\u0004\u0018\u00010K0K f*\u0012\u0012\f\u0012\n f*\u0004\u0018\u00010K0K\u0018\u00010g0e8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b+\u0010h\u0012\u0004\bk\u0010\u000e\u001a\u0004\bi\u0010jR \u0010r\u001a\b\u0012\u0004\u0012\u00020n0m8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b0\u0010o\u001a\u0004\bp\u0010qR\"\u0010x\u001a\u00020#8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bp\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR\"\u0010\u007f\u001a\u00020/8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R)\u0010\u0086\u0001\u001a\u00030\u0080\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bt\u0010\u0081\u0001\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u0006\b\u0084\u0001\u0010\u0085\u0001R(\u0010\u008c\u0001\u001a\u00030\u0087\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0016\n\u0005\b{\u0010\u0088\u0001\u001a\u0005\by\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R)\u0010\u0093\u0001\u001a\u00030\u008d\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\bT\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001\"\u0006\b\u0091\u0001\u0010\u0092\u0001R+\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0005\b6\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001¨\u0006\u009b\u0001"}, m122960d2 = {"Llf0/n;", "Ldf0/d;", "Llf0/e;", "coreFeature", "Ldf0/a;", "wrappedFeature", "Lbf0/a;", "internalLogger", "Log0/d;", "benchmarkSdkUploads", "<init>", "(Llf0/e;Ldf0/a;Lbf0/a;Log0/d;)V", "", "e", "()V", "Lnf0/a;", "dataUploadConfiguration", "Lwf0/e;", "filePersistenceConfig", "Landroid/content/Context;", "context", "u", "(Lnf0/a;Lwf0/e;Landroid/content/Context;)V", "Ldf0/f;", "feature", "Lif0/h;", "uploadSchedulerStrategy", "", "maxBatchesPerJob", Defaults.ABLY_VERSION_PARAM, "(Ldf0/f;Lif0/h;I)V", "", "instanceId", "Lig0/b$b;", "persistenceStrategyFactory", "Luf0/o;", "q", "(Lnf0/a;Ldf0/f;Landroid/content/Context;Ljava/lang/String;Lig0/b$b;)Luf0/o;", "featureName", "Lff0/d;", "storageConfiguration", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;Lff0/d;Lig0/b$b;)Luf0/o;", "g", "(Ljava/lang/String;Lwf0/e;)Luf0/o;", "Lef0/c;", "requestFactory", "Lof0/d;", "h", "(Lef0/c;)Lof0/d;", "Lyh0/a;", "encryption", "p", "(Lyh0/a;)V", "n", "(Landroid/content/Context;Ljava/lang/String;)V", "w", "", "forceNewBatch", "Lkotlin/Function2;", "Lcf0/a;", "Lff0/b;", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLkotlin/jvm/functions/Function2;)V", "", "event", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V", "T", "b", "()Ldf0/a;", "", "o", "(Ljava/lang/String;Ljava/util/Map;)V", "Ldf0/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "s", "(Ldf0/b;)V", "r", "Llf0/e;", "getCoreFeature$dd_sdk_android_core_release", "()Llf0/e;", "Ldf0/a;", "m", "Lbf0/a;", "getInternalLogger$dd_sdk_android_core_release", "()Lbf0/a;", "d", "Log0/d;", "Lgf0/a;", "Lgf0/a;", "()Lgf0/a;", "t", "(Lgf0/a;)V", "dataStore", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInitialized$dd_sdk_android_core_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "", "kotlin.jvm.PlatformType", "", "Ljava/util/Set;", "getContextUpdateListeners$dd_sdk_android_core_release", "()Ljava/util/Set;", "getContextUpdateListeners$dd_sdk_android_core_release$annotations", "contextUpdateListeners", "Ljava/util/concurrent/atomic/AtomicReference;", "Ldf0/c;", "Ljava/util/concurrent/atomic/AtomicReference;", "i", "()Ljava/util/concurrent/atomic/AtomicReference;", "eventReceiver", "Luf0/o;", "k", "()Luf0/o;", "setStorage$dd_sdk_android_core_release", "(Luf0/o;)V", PlaceTypes.STORAGE, "j", "Lof0/d;", "l", "()Lof0/d;", "setUploader$dd_sdk_android_core_release", "(Lof0/d;)V", "uploader", "Lof0/j;", "Lof0/j;", "getUploadScheduler$dd_sdk_android_core_release", "()Lof0/j;", "setUploadScheduler$dd_sdk_android_core_release", "(Lof0/j;)V", "uploadScheduler", "Lwf0/d;", "Lwf0/d;", "()Lwf0/d;", "setFileOrchestrator$dd_sdk_android_core_release", "(Lwf0/d;)V", "fileOrchestrator", "Lrf0/e;", "Lrf0/e;", "getMetricsDispatcher$dd_sdk_android_core_release", "()Lrf0/e;", "setMetricsDispatcher$dd_sdk_android_core_release", "(Lrf0/e;)V", "metricsDispatcher", "Lpf0/b;", "Lpf0/b;", "getProcessLifecycleMonitor$dd_sdk_android_core_release", "()Lpf0/b;", "setProcessLifecycleMonitor$dd_sdk_android_core_release", "(Lpf0/b;)V", "processLifecycleMonitor", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf0.n */
/* loaded from: classes17.dex */
public final class C43745n implements InterfaceC21724d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43736e coreFeature;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21721a wrappedFeature;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC57473d benchmarkSdkUploads;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC29783a dataStore;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean initialized;

    /* renamed from: g, reason: from kotlin metadata */
    public final Set<InterfaceC21722b> contextUpdateListeners;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<InterfaceC21723c> eventReceiver;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public InterfaceC75590o storage;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public InterfaceC57454d uploader;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public InterfaceC57460j uploadScheduler;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public InterfaceC79367d fileOrchestrator;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public InterfaceC65345e metricsDispatcher;

    /* renamed from: n, reason: from kotlin metadata */
    public C59974b processLifecycleMonitor;

    /* compiled from: SdkFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0006\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "g", "()Ljava/lang/Double;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: lf0.n$b */
    public static final class b extends Lambda implements Function0<Double> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Double invoke() {
            return Double.valueOf(C43745n.this.getFileOrchestrator().mo250206a().size());
        }
    }

    /* compiled from: SdkFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.n$c */
    public static final class c extends Lambda implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Feature \"%s\" has no event receiver registered, ignoring event.", Arrays.copyOf(new Object[]{C43745n.this.getWrappedFeature().getName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: SdkFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: lf0.n$d */
    public static final class d extends Lambda implements Function0<String> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "Feature \"%s\" already has this listener registered.", Arrays.copyOf(new Object[]{C43745n.this.getWrappedFeature().getName()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    /* compiled from: SdkFeature.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lff0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: lf0.n$e */
    public static final class e extends Lambda implements Function1<InterfaceC27077b, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<DatadogContext, InterfaceC27077b, Unit> f175248d;

        /* renamed from: e */
        public final /* synthetic */ DatadogContext f175249e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(Function2<? super DatadogContext, ? super InterfaceC27077b, Unit> function2, DatadogContext datadogContext) {
            super(1);
            this.f175248d = function2;
            this.f175249e = datadogContext;
        }

        /* renamed from: a */
        public final void m137450a(@NotNull InterfaceC27077b it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f175248d.invoke(this.f175249e, it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC27077b interfaceC27077b) {
            m137450a(interfaceC27077b);
            return Unit.f159932a;
        }
    }

    public C43745n(@NotNull C43736e coreFeature, @NotNull InterfaceC21721a wrappedFeature, @NotNull InterfaceC6448a internalLogger, @NotNull InterfaceC57473d benchmarkSdkUploads) {
        Intrinsics.checkNotNullParameter(coreFeature, "coreFeature");
        Intrinsics.checkNotNullParameter(wrappedFeature, "wrappedFeature");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(benchmarkSdkUploads, "benchmarkSdkUploads");
        this.coreFeature = coreFeature;
        this.wrappedFeature = wrappedFeature;
        this.internalLogger = internalLogger;
        this.benchmarkSdkUploads = benchmarkSdkUploads;
        this.dataStore = new C77745h();
        this.initialized = new AtomicBoolean(false);
        this.contextUpdateListeners = Collections.newSetFromMap(new ConcurrentHashMap());
        this.eventReceiver = new AtomicReference<>(null);
        this.storage = new C75589n();
        this.uploader = new C57457g();
        this.uploadScheduler = new C57458h();
        this.fileOrchestrator = new C79372i();
        this.metricsDispatcher = new C65346f();
    }

    @Override // df0.InterfaceC21724d
    /* renamed from: a */
    public void mo63805a(@NotNull Object event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC21723c interfaceC21723c = this.eventReceiver.get();
        if (interfaceC21723c == null) {
            InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, new c(), null, false, null, 56, null);
        } else {
            interfaceC21723c.mo28488b(event);
        }
    }

    @Override // df0.InterfaceC21724d
    @NotNull
    /* renamed from: b */
    public <T extends InterfaceC21721a> T mo63806b() {
        T t14 = (T) this.wrappedFeature;
        Intrinsics.m123813h(t14, "null cannot be cast to non-null type T of com.datadog.android.core.internal.SdkFeature.unwrap");
        return t14;
    }

    @Override // df0.InterfaceC21724d
    /* renamed from: c */
    public void mo63807c(boolean forceNewBatch, @NotNull Function2<? super DatadogContext, ? super InterfaceC27077b, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        InterfaceC43732a contextProvider = this.coreFeature.getContextProvider();
        if (contextProvider instanceof C43742k) {
            return;
        }
        DatadogContext context = contextProvider.getContext();
        this.storage.mo236841c(context, forceNewBatch, new e(callback, context));
    }

    @Override // df0.InterfaceC21724d
    @NotNull
    /* renamed from: d, reason: from getter */
    public InterfaceC29783a getDataStore() {
        return this.dataStore;
    }

    /* renamed from: e */
    public final void m137430e() {
        this.benchmarkSdkUploads.mo179541a("dd-sdk-android").mo179540b("android.benchmark.batch_count", C41076s.m123584f(TuplesKt.m122991a("track", this.wrappedFeature.getName())), new b());
    }

    /* renamed from: f */
    public final InterfaceC75590o m137431f(String instanceId, String featureName, FeatureStorageConfiguration storageConfiguration, InterfaceC34214b.b persistenceStrategyFactory) {
        return new C75578c(instanceId, featureName, persistenceStrategyFactory, this.coreFeature.m137343N(), this.internalLogger, storageConfiguration, this.coreFeature.getTrackingConsentProvider());
    }

    /* renamed from: g */
    public final InterfaceC75590o m137432g(String featureName, FilePersistenceConfig filePersistenceConfig) {
        C82663f c82663f = new C82663f(this.coreFeature.getTrackingConsentProvider(), this.coreFeature.m137350U(), featureName, this.coreFeature.m137343N(), filePersistenceConfig, this.internalLogger, this.metricsDispatcher);
        this.fileOrchestrator = c82663f;
        InterfaceExecutorServiceC43844a interfaceExecutorServiceC43844aM137343N = this.coreFeature.m137343N();
        InterfaceC79367d grantedOrchestrator = c82663f.getGrantedOrchestrator();
        InterfaceC79367d pendingOrchestrator = c82663f.getPendingOrchestrator();
        InterfaceC85329c.Companion companion = InterfaceC85329c.INSTANCE;
        InterfaceC6448a interfaceC6448a = this.internalLogger;
        this.coreFeature.m137337H();
        InterfaceC85329c interfaceC85329cM268143a = companion.m268143a(interfaceC6448a, null);
        InterfaceC79370g.Companion companion2 = InterfaceC79370g.INSTANCE;
        InterfaceC6448a interfaceC6448a2 = this.internalLogger;
        this.coreFeature.m137337H();
        return new C75583h(interfaceExecutorServiceC43844aM137343N, grantedOrchestrator, pendingOrchestrator, interfaceC85329cM268143a, companion2.m250222a(interfaceC6448a2, null), new C79366c(this.internalLogger), this.internalLogger, filePersistenceConfig, this.metricsDispatcher, this.coreFeature.getTrackingConsentProvider(), featureName, null, 2048, null);
    }

    /* renamed from: h */
    public final InterfaceC57454d m137433h(InterfaceC24677c requestFactory) {
        return new C57451a(requestFactory, this.internalLogger, this.coreFeature.m137340K(), this.coreFeature.getSdkVersion(), this.coreFeature.m137376p(), C57476g.f228413a.m179545a(this.wrappedFeature.getName()));
    }

    @NotNull
    /* renamed from: i */
    public final AtomicReference<InterfaceC21723c> m137434i() {
        return this.eventReceiver;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final InterfaceC79367d getFileOrchestrator() {
        return this.fileOrchestrator;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final InterfaceC75590o getStorage() {
        return this.storage;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final InterfaceC57454d getUploader() {
        return this.uploader;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final InterfaceC21721a getWrappedFeature() {
        return this.wrappedFeature;
    }

    /* renamed from: n */
    public final void m137439n(@NotNull Context context, @NotNull String instanceId) {
        C43745n c43745n;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        if (this.initialized.get()) {
            return;
        }
        InterfaceC21721a interfaceC21721a = this.wrappedFeature;
        if (interfaceC21721a instanceof InterfaceC21726f) {
            DataUploadConfiguration dataUploadConfiguration = new DataUploadConfiguration(this.coreFeature.getUploadFrequency(), this.coreFeature.getBatchProcessingLevel().getMaxBatchesPerUploadJob());
            InterfaceC34193h customUploadSchedulerStrategy = this.coreFeature.getCustomUploadSchedulerStrategy();
            if (customUploadSchedulerStrategy == null) {
                customUploadSchedulerStrategy = new C57455e(dataUploadConfiguration);
            }
            InterfaceC21726f interfaceC21726f = (InterfaceC21726f) this.wrappedFeature;
            this.coreFeature.m137344O();
            c43745n = this;
            c43745n.storage = c43745n.m137442q(dataUploadConfiguration, interfaceC21726f, context, instanceId, null);
            c43745n.wrappedFeature.mo28489c(context);
            c43745n.m137447v((InterfaceC21726f) c43745n.wrappedFeature, customUploadSchedulerStrategy, dataUploadConfiguration.getMaxBatchesPerUploadJob());
        } else {
            c43745n = this;
            interfaceC21721a.mo28489c(context);
        }
        if (c43745n.wrappedFeature instanceof InterfaceC85380b) {
            c43745n.coreFeature.getTrackingConsentProvider().mo28319a((InterfaceC85380b) c43745n.wrappedFeature);
        }
        c43745n.coreFeature.m137337H();
        c43745n.m137441p(null);
        c43745n.m137430e();
        c43745n.initialized.set(true);
        c43745n.uploadScheduler.mo179483b();
    }

    /* renamed from: o */
    public final void m137440o(@NotNull String featureName, @NotNull Map<String, ? extends Object> context) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(context, "context");
        Set<InterfaceC21722b> contextUpdateListeners = this.contextUpdateListeners;
        Intrinsics.checkNotNullExpressionValue(contextUpdateListeners, "contextUpdateListeners");
        Iterator<T> it = contextUpdateListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC21722b) it.next()).mo63804b(featureName, context);
        }
    }

    /* renamed from: p */
    public final void m137441p(InterfaceC85432a encryption) {
        InterfaceC79370g interfaceC79370gM250222a = InterfaceC79370g.INSTANCE.m250222a(this.internalLogger, encryption);
        C77742e c77742e = new C77742e(this.internalLogger);
        String name = this.wrappedFeature.getName();
        File fileM137350U = this.coreFeature.m137350U();
        m137445t(new C77741d(this.coreFeature.m137343N(), this.internalLogger, new C77743f(c77742e, name, fileM137350U, this.internalLogger, new C0814b(this.internalLogger, interfaceC79370gM250222a)), new C77744g(c77742e, name, fileM137350U, this.internalLogger, interfaceC79370gM250222a)));
    }

    /* renamed from: q */
    public final InterfaceC75590o m137442q(DataUploadConfiguration dataUploadConfiguration, InterfaceC21726f wrappedFeature, Context context, String instanceId, InterfaceC34214b.b persistenceStrategyFactory) {
        FeatureStorageConfiguration storageConfiguration = wrappedFeature.getStorageConfiguration();
        if (persistenceStrategyFactory != null) {
            return m137431f(instanceId, wrappedFeature.getName(), storageConfiguration, persistenceStrategyFactory);
        }
        long windowDurationMs = this.coreFeature.getBatchSize().getWindowDurationMs();
        FilePersistenceConfig filePersistenceConfigM137364j = this.coreFeature.m137364j();
        FilePersistenceConfig filePersistenceConfigM250214a = filePersistenceConfigM137364j.m250214a((96 & 1) != 0 ? filePersistenceConfigM137364j.recentDelayMs : windowDurationMs, (96 & 2) != 0 ? filePersistenceConfigM137364j.maxBatchSize : storageConfiguration.getMaxBatchSize(), (96 & 4) != 0 ? filePersistenceConfigM137364j.maxItemSize : storageConfiguration.getMaxItemSize(), (96 & 8) != 0 ? filePersistenceConfigM137364j.maxItemsPerBatch : storageConfiguration.getMaxItemsPerBatch(), (96 & 16) != 0 ? filePersistenceConfigM137364j.oldFileThreshold : storageConfiguration.getOldBatchThreshold(), (96 & 32) != 0 ? filePersistenceConfigM137364j.maxDiskSpace : 0L, (96 & 64) != 0 ? filePersistenceConfigM137364j.cleanupFrequencyThreshold : 0L);
        m137446u(dataUploadConfiguration, filePersistenceConfigM250214a, context);
        return m137432g(wrappedFeature.getName(), filePersistenceConfigM250214a);
    }

    /* renamed from: r */
    public final void m137443r(@NotNull InterfaceC21722b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<InterfaceC21722b> contextUpdateListeners = this.contextUpdateListeners;
        Intrinsics.checkNotNullExpressionValue(contextUpdateListeners, "contextUpdateListeners");
        synchronized (contextUpdateListeners) {
            this.contextUpdateListeners.remove(listener);
        }
    }

    /* renamed from: s */
    public final void m137444s(@NotNull InterfaceC21722b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<InterfaceC21722b> contextUpdateListeners = this.contextUpdateListeners;
        Intrinsics.checkNotNullExpressionValue(contextUpdateListeners, "contextUpdateListeners");
        synchronized (contextUpdateListeners) {
            try {
                if (this.contextUpdateListeners.contains(listener)) {
                    InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.USER, new d(), null, false, null, 56, null);
                }
                this.contextUpdateListeners.add(listener);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: t */
    public void m137445t(@NotNull InterfaceC29783a interfaceC29783a) {
        Intrinsics.checkNotNullParameter(interfaceC29783a, "<set-?>");
        this.dataStore = interfaceC29783a;
    }

    /* renamed from: u */
    public final void m137446u(DataUploadConfiguration dataUploadConfiguration, FilePersistenceConfig filePersistenceConfig, Context context) {
        C65342b c65342b = new C65342b(this.wrappedFeature.getName(), dataUploadConfiguration, filePersistenceConfig, this.internalLogger, this.coreFeature.getTimeProvider());
        if (context instanceof Application) {
            C59974b c59974b = new C59974b(c65342b);
            this.processLifecycleMonitor = c59974b;
            ((Application) context).registerActivityLifecycleCallbacks(c59974b);
        }
        this.metricsDispatcher = c65342b;
    }

    /* renamed from: v */
    public final void m137447v(InterfaceC21726f feature, InterfaceC34193h uploadSchedulerStrategy, int maxBatchesPerJob) {
        InterfaceC57460j c57458h;
        if (this.coreFeature.getIsMainProcess()) {
            this.uploader = m137433h(feature.getRequestFactory());
            c57458h = new C57453c(feature.getName(), this.storage, this.uploader, this.coreFeature.getContextProvider(), this.coreFeature.getNetworkInfoProvider(), this.coreFeature.getSystemInfoProvider(), uploadSchedulerStrategy, maxBatchesPerJob, this.coreFeature.m137354Y(), this.internalLogger);
        } else {
            c57458h = new C57458h();
        }
        this.uploadScheduler = c57458h;
    }

    /* renamed from: w */
    public final void m137448w() {
        if (this.initialized.get()) {
            this.wrappedFeature.onStop();
            if (this.wrappedFeature instanceof InterfaceC85380b) {
                this.coreFeature.getTrackingConsentProvider().mo28321c((InterfaceC85380b) this.wrappedFeature);
            }
            this.uploadScheduler.mo179482a();
            this.uploadScheduler = new C57458h();
            this.storage = new C75589n();
            m137445t(new C77745h());
            this.uploader = new C57457g();
            this.fileOrchestrator = new C79372i();
            this.metricsDispatcher = new C65346f();
            Context context = this.coreFeature.m137392x().get();
            Application application = context instanceof Application ? (Application) context : null;
            if (application != null) {
                application.unregisterActivityLifecycleCallbacks(this.processLifecycleMonitor);
            }
            this.processLifecycleMonitor = null;
            this.initialized.set(false);
        }
    }

    public /* synthetic */ C43745n(C43736e c43736e, InterfaceC21721a interfaceC21721a, InterfaceC6448a interfaceC6448a, InterfaceC57473d interfaceC57473d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c43736e, interfaceC21721a, interfaceC6448a, (i14 & 8) != 0 ? C57476g.f228413a.m179546b() : interfaceC57473d);
    }
}
