package di0;

import android.content.Context;
import bf0.InterfaceC6448a;
import ci0.InterfaceC8224b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import df0.InterfaceC21726f;
import ef0.InterfaceC24677c;
import ff0.FeatureStorageConfiguration;
import fi0.C27313a;
import fi0.C27314b;
import fi0.C27315c;
import fi0.C27316d;
import gi0.C30147d;
import gi0.C30148e;
import gi0.C30149f;
import gi0.C30150g;
import ii0.C34628a;
import ij0.InterfaceC34718a;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import xi0.InterfaceC83018b;

/* compiled from: TracingFeature.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0001\u001aB)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\n\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010 \u001a\u0004\b!\u0010\"R\"\u0010)\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010/\u001a\u00020\u00178\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001a\u00104\u001a\u0002008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0018\u00101\u001a\u0004\b2\u00103R\u001a\u00108\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b%\u00105\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b#\u0010<R\u001a\u0010B\u001a\u00020>8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\b\u001a\u0010A¨\u0006D"}, m122960d2 = {"Ldi0/a;", "", "Ldf0/f;", "Ldf0/e;", "sdkCore", "", "customEndpointUrl", "Lci0/b;", "spanEventMapper", "", "networkInfoEnabled", "<init>", "(Ldf0/e;Ljava/lang/String;Lci0/b;Z)V", "Landroid/content/Context;", "appContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)V", "onStop", "()V", "Lxi0/b;", "e", "(Ldf0/e;)Lxi0/b;", "Lij0/a;", PhoneLaunchActivity.TAG, "(Ldf0/e;)Lij0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "b", "Lci0/b;", "getSpanEventMapper$dd_sdk_android_trace_release", "()Lci0/b;", "Z", "getNetworkInfoEnabled$dd_sdk_android_trace_release", "()Z", "d", "Lxi0/b;", "g", "()Lxi0/b;", "setLegacyTracerWriter$dd_sdk_android_trace_release", "(Lxi0/b;)V", "legacyTracerWriter", "Lij0/a;", "getCoreTracerDataWriter$dd_sdk_android_trace_release", "()Lij0/a;", "setCoreTracerDataWriter$dd_sdk_android_trace_release", "(Lij0/a;)V", "coreTracerDataWriter", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "getInitialized$dd_sdk_android_trace_release", "()Ljava/util/concurrent/atomic/AtomicBoolean;", "initialized", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "Lef0/c;", "h", "Lkotlin/Lazy;", "()Lef0/c;", "requestFactory", "Lff0/d;", "i", "Lff0/d;", "()Lff0/d;", "storageConfiguration", "j", "dd-sdk-android-trace_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: di0.a */
/* loaded from: classes17.dex */
public final class C21885a implements InterfaceC21726f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC8224b spanEventMapper;

    /* renamed from: c, reason: from kotlin metadata */
    public final boolean networkInfoEnabled;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC83018b legacyTracerWriter;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public InterfaceC34718a coreTracerDataWriter;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean initialized;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String name;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy requestFactory;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final FeatureStorageConfiguration storageConfiguration;

    /* compiled from: TracingFeature.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lii0/a;", "g", "()Lii0/a;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: di0.a$b */
    public static final class b extends Lambda implements Function0<C34628a> {

        /* renamed from: d */
        public final /* synthetic */ String f75725d;

        /* renamed from: e */
        public final /* synthetic */ C21885a f75726e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, C21885a c21885a) {
            super(0);
            this.f75725d = str;
            this.f75726e = c21885a;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final C34628a invoke() {
            return new C34628a(this.f75725d, this.f75726e.sdkCore.getInternalLogger());
        }
    }

    public C21885a(@NotNull InterfaceC21725e sdkCore, String str, @NotNull InterfaceC8224b spanEventMapper, boolean z14) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(spanEventMapper, "spanEventMapper");
        this.sdkCore = sdkCore;
        this.spanEventMapper = spanEventMapper;
        this.networkInfoEnabled = z14;
        this.legacyTracerWriter = new C27314b();
        this.coreTracerDataWriter = new C27313a();
        this.initialized = new AtomicBoolean(false);
        this.name = "tracing";
        this.requestFactory = LazyKt__LazyJVMKt.m122956b(new b(str, this));
        this.storageConfiguration = FeatureStorageConfiguration.INSTANCE.m80399a();
    }

    @Override // df0.InterfaceC21726f
    @NotNull
    /* renamed from: a, reason: from getter */
    public FeatureStorageConfiguration getStorageConfiguration() {
        return this.storageConfiguration;
    }

    @Override // df0.InterfaceC21721a
    /* renamed from: c */
    public void mo28489c(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.legacyTracerWriter = m64269e(this.sdkCore);
        this.coreTracerDataWriter = m64270f(this.sdkCore);
        this.initialized.set(true);
    }

    @Override // df0.InterfaceC21726f
    @NotNull
    /* renamed from: d */
    public InterfaceC24677c getRequestFactory() {
        return (InterfaceC24677c) this.requestFactory.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public final InterfaceC83018b m64269e(InterfaceC21725e sdkCore) {
        InterfaceC6448a internalLogger = sdkCore.getInternalLogger();
        return new C27316d(sdkCore, new C30148e(this.networkInfoEnabled, null, 2, null), new C30149f(this.spanEventMapper, internalLogger), new C30150g(internalLogger, null, 2, 0 == true ? 1 : 0), internalLogger);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: f */
    public final InterfaceC34718a m64270f(InterfaceC21725e sdkCore) {
        InterfaceC6448a internalLogger = sdkCore.getInternalLogger();
        return new C27315c(sdkCore, new C30147d(this.networkInfoEnabled), new C30149f(this.spanEventMapper, internalLogger), new C30150g(internalLogger, null, 2, 0 == true ? 1 : 0), internalLogger);
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final InterfaceC83018b getLegacyTracerWriter() {
        return this.legacyTracerWriter;
    }

    @Override // df0.InterfaceC21721a
    @NotNull
    public String getName() {
        return this.name;
    }

    @Override // df0.InterfaceC21721a
    public void onStop() {
        this.legacyTracerWriter = new C27314b();
        this.initialized.set(false);
    }
}
