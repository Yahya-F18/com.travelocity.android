package rh0;

import bf0.InterfaceC6448a;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import ff0.C27080e;
import ff0.EnumC27078c;
import ff0.InterfaceC27076a;
import ff0.InterfaceC27077b;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import nh0.InterfaceC55128b;
import org.jetbrains.annotations.NotNull;
import zg0.C87222a;
import zg0.InterfaceC87227f;

/* compiled from: SdkCoreExt.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0000\u0018\u0000 -2\u00020\u0001:\u0001 B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ4\u0010\u0014\u001a\u00020\u00002%\u0010\u0013\u001a!\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\bj\u0002`\u0012¢\u0006\u0004\b\u0014\u0010\u0015J4\u0010\u0016\u001a\u00020\u00002%\u0010\u0013\u001a!\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\bj\u0002`\u0012¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u00112\u0010\b\u0002\u0010\u001b\u001a\n\u0018\u00010\u0019j\u0004\u0018\u0001`\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R \u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010(\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R5\u0010*\u001a!\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\bj\u0002`\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010%R5\u0010,\u001a!\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00110\bj\u0002`\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010%¨\u0006."}, m122960d2 = {"Lrh0/f;", "", "Ldf0/e;", "sdkCore", "Lff0/a;", "rumDataWriter", "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "Lkotlin/Function1;", "Lcf0/a;", "eventSource", "<init>", "(Ldf0/e;Lff0/a;Lff0/c;Lkotlin/jvm/functions/Function1;)V", "Lnh0/b;", "Lkotlin/ParameterName;", "name", "rumMonitor", "", "Lcom/datadog/android/rum/internal/utils/EventOutcomeAction;", "action", "k", "(Lkotlin/jvm/functions/Function1;)Lrh0/f;", "l", "m", "()V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "i", "(Ljava/lang/Exception;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldf0/e;", "b", "Lff0/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lff0/c;", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lnh0/b;", "advancedRumMonitor", PhoneLaunchActivity.TAG, "onError", "g", "onSuccess", "h", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: rh0.f */
/* loaded from: classes17.dex */
public final class C65441f {

    /* renamed from: i */
    @NotNull
    public static final Function1<InterfaceC55128b, Unit> f262269i = a.f262277d;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e sdkCore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC27076a<Object> rumDataWriter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EnumC27078c eventType;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<DatadogContext, Object> eventSource;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC55128b advancedRumMonitor;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC55128b, Unit> onError;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public Function1<? super InterfaceC55128b, Unit> onSuccess;

    /* compiled from: SdkCoreExt.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lnh0/b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lnh0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: rh0.f$a */
    public static final class a extends Lambda implements Function1<InterfaceC55128b, Unit> {

        /* renamed from: d */
        public static final a f262277d = new a();

        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m204723a(@NotNull InterfaceC55128b it) {
            Intrinsics.checkNotNullParameter(it, "it");
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC55128b interfaceC55128b) {
            m204723a(interfaceC55128b);
            return Unit.f159932a;
        }
    }

    /* compiled from: SdkCoreExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rh0.f$c */
    public static final class c extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final c f262278d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Write operation failed.";
        }
    }

    /* compiled from: SdkCoreExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: rh0.f$d */
    public static final class d extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final d f262279d = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Write operation failed, but no onError callback was provided.";
        }
    }

    /* compiled from: SdkCoreExt.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lcf0/a;", "datadogContext", "Lff0/b;", "eventBatchWriter", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcf0/a;Lff0/b;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    @SourceDebugExtension
    /* renamed from: rh0.f$e */
    public static final class e extends Lambda implements Function2<DatadogContext, InterfaceC27077b, Unit> {

        /* compiled from: SdkCoreExt.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
        /* renamed from: rh0.f$e$a */
        public static final class a extends Lambda implements Function0<String> {

            /* renamed from: d */
            public static final a f262281d = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return "Write operation ignored, session is expired or RUM feature is disabled.";
            }
        }

        public e() {
            super(2);
        }

        /* renamed from: a */
        public final void m204724a(@NotNull DatadogContext datadogContext, @NotNull InterfaceC27077b eventBatchWriter) {
            Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
            Intrinsics.checkNotNullParameter(eventBatchWriter, "eventBatchWriter");
            if (C65441f.this.rumDataWriter instanceof C27080e) {
                InterfaceC6448a.b.m28025a(C65441f.this.sdkCore.mo63813g(), InterfaceC6448a.c.INFO, InterfaceC6448a.d.USER, a.f262281d, null, false, null, 56, null);
                InterfaceC55128b interfaceC55128b = C65441f.this.advancedRumMonitor;
                if (interfaceC55128b != null) {
                    C65441f.this.onError.invoke(interfaceC55128b);
                    return;
                }
                return;
            }
            try {
                if (!C65441f.this.rumDataWriter.mo64080a(eventBatchWriter, C65441f.this.eventSource.invoke(datadogContext), C65441f.this.eventType)) {
                    C65441f.m204718j(C65441f.this, null, 1, null);
                    return;
                }
                InterfaceC55128b interfaceC55128b2 = C65441f.this.advancedRumMonitor;
                if (interfaceC55128b2 != null) {
                    C65441f.this.onSuccess.invoke(interfaceC55128b2);
                }
            } catch (Exception e14) {
                C65441f.this.m204719i(e14);
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(DatadogContext datadogContext, InterfaceC27077b interfaceC27077b) {
            m204724a(datadogContext, interfaceC27077b);
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C65441f(@NotNull InterfaceC21725e sdkCore, @NotNull InterfaceC27076a<Object> rumDataWriter, @NotNull EnumC27078c eventType, @NotNull Function1<? super DatadogContext, ? extends Object> eventSource) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(rumDataWriter, "rumDataWriter");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventSource, "eventSource");
        this.sdkCore = sdkCore;
        this.rumDataWriter = rumDataWriter;
        this.eventType = eventType;
        this.eventSource = eventSource;
        InterfaceC87227f interfaceC87227fM274015a = C87222a.m274015a(sdkCore);
        this.advancedRumMonitor = interfaceC87227fM274015a instanceof InterfaceC55128b ? (InterfaceC55128b) interfaceC87227fM274015a : null;
        Function1<InterfaceC55128b, Unit> function1 = f262269i;
        this.onError = function1;
        this.onSuccess = function1;
    }

    /* renamed from: j */
    public static /* synthetic */ void m204718j(C65441f c65441f, Exception exc, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            exc = null;
        }
        c65441f.m204719i(exc);
    }

    /* renamed from: i */
    public final void m204719i(Exception exception) {
        List listM123533t = C41063f.m123533t(InterfaceC6448a.d.USER);
        if (exception != null) {
            listM123533t.add(InterfaceC6448a.d.TELEMETRY);
        }
        InterfaceC6448a.b.m28026b(this.sdkCore.mo63813g(), InterfaceC6448a.c.ERROR, listM123533t, c.f262278d, exception, false, null, 48, null);
        InterfaceC55128b interfaceC55128b = this.advancedRumMonitor;
        if (interfaceC55128b != null) {
            if (Intrinsics.m123810e(this.onError, f262269i)) {
                InterfaceC6448a.b.m28025a(this.sdkCore.mo63813g(), InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, d.f262279d, null, false, null, 56, null);
            }
            this.onError.invoke(interfaceC55128b);
        }
    }

    @NotNull
    /* renamed from: k */
    public final C65441f m204720k(@NotNull Function1<? super InterfaceC55128b, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.onError = action;
        return this;
    }

    @NotNull
    /* renamed from: l */
    public final C65441f m204721l(@NotNull Function1<? super InterfaceC55128b, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.onSuccess = action;
        return this;
    }

    /* renamed from: m */
    public final void m204722m() {
        InterfaceC21724d feature = this.sdkCore.getFeature("rum");
        if (feature != null) {
            InterfaceC21724d.a.m63809a(feature, false, new e(), 1, null);
        }
    }
}
