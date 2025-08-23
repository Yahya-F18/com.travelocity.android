package vz2;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.Extensions;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.quantummetric.instrument.BuildConfig;
import com.salesforce.marketingcloud.config.C20116a;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p236fb.InterfaceC26709e;
import p236fb.InterfaceC26710f;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import xv3.AbstractC84087k0;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84091l0;
import xv3.InterfaceC84103o0;
import yz2.EnumC86408b;
import yz2.SystemEvent;

/* compiled from: KeyBatchingInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u001bH\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010\"\u001a\u00020\u001b2\u0006\u0010!\u001a\u00020 H\u0082@¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00107R\u0018\u0010;\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010:R\u0016\u0010<\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00101R\u0018\u0010?\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R&\u0010E\u001a\u0014\u0012\u0004\u0012\u00020 \u0012\n\u0012\b\u0012\u0004\u0012\u00020B0A0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006F"}, m122960d2 = {"Lvz2/g;", "Lfb/e;", "Lvz2/a;", "batchRequestParser", "Lvz2/c;", "batchedResponseHandler", "", "batchIntervalMillis", "", C20116a.f68533k, "Lxv3/k0;", "dispatcher", "Ltz2/u;", "logger", "Ltz2/o;", "experimentation", "", "inDebugMode", "<init>", "(Lvz2/a;Lvz2/c;JILxv3/k0;Ltz2/u;Ltz2/o;Z)V", "Lna/i;", ReqResponseLog.KEY_REQUEST, "Lfb/f;", Constants.HOTEL_FILTER_CHAIN, "Lna/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lna/i;Lfb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "dispose", "()V", "i", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "batchKey", "j", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "Lvz2/a;", "b", "Lvz2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "d", "I", "e", "Ltz2/u;", PhoneLaunchActivity.TAG, "Ltz2/o;", "g", "Z", "Lxv3/o0;", "h", "Lxv3/o0;", "scope", "Liw3/a;", "Liw3/a;", "mutex", "Lxv3/b2;", "Lxv3/b2;", "job", "isTimerRunning", "l", "Lfb/f;", "interceptorChain", "", "", "Lvz2/i;", "m", "Ljava/util/Map;", "pendingRequests", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vz2.g */
/* loaded from: classes2.dex */
public final class C78636g implements InterfaceC26709e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C78630a batchRequestParser;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C78632c batchedResponseHandler;

    /* renamed from: c, reason: from kotlin metadata */
    public final long batchIntervalMillis;

    /* renamed from: d, reason: from kotlin metadata */
    public final int maxBatchSize;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74589u logger;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentation;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean inDebugMode;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a mutex;

    /* renamed from: j, reason: from kotlin metadata */
    public InterfaceC84046b2 job;

    /* renamed from: k, reason: from kotlin metadata */
    public boolean isTimerRunning;

    /* renamed from: l, reason: from kotlin metadata */
    public InterfaceC26710f interceptorChain;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final Map<String, List<C78638i>> pendingRequests;

    /* compiled from: KeyBatchingInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.batching.KeyBatchingInterceptor", m123675f = "KeyBatchingInterceptor.kt", m123676l = {118}, m123677m = "executeAllPendingRequests")
    /* renamed from: vz2.g$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f322222d;

        /* renamed from: e */
        public Object f322223e;

        /* renamed from: f */
        public /* synthetic */ Object f322224f;

        /* renamed from: h */
        public int f322226h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f322224f = obj;
            this.f322226h |= Integer.MIN_VALUE;
            return C78636g.this.m246960i(this);
        }
    }

    /* compiled from: KeyBatchingInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.batching.KeyBatchingInterceptor", m123675f = "KeyBatchingInterceptor.kt", m123676l = {241, BuildConfig.VERSION_CODE}, m123677m = "executePendingRequests")
    /* renamed from: vz2.g$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f322227d;

        /* renamed from: e */
        public Object f322228e;

        /* renamed from: f */
        public Object f322229f;

        /* renamed from: g */
        public /* synthetic */ Object f322230g;

        /* renamed from: i */
        public int f322232i;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f322230g = obj;
            this.f322232i |= Integer.MIN_VALUE;
            return C78636g.this.m246961j(null, this);
        }
    }

    /* compiled from: KeyBatchingInterceptor.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.batching.KeyBatchingInterceptor", m123675f = "KeyBatchingInterceptor.kt", m123676l = {86, 241, 252, 263, 107, OTUIDisplayReasonCode.UIShownCode.BANNER_SHOWN_NEW_GROUP_ADDED, 113}, m123677m = "intercept")
    /* renamed from: vz2.g$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f322233d;

        /* renamed from: e */
        public Object f322234e;

        /* renamed from: f */
        public Object f322235f;

        /* renamed from: g */
        public Object f322236g;

        /* renamed from: h */
        public Object f322237h;

        /* renamed from: i */
        public Object f322238i;

        /* renamed from: j */
        public /* synthetic */ Object f322239j;

        /* renamed from: l */
        public int f322241l;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f322239j = obj;
            this.f322241l |= Integer.MIN_VALUE;
            return C78636g.this.mo79207a(null, null, this);
        }
    }

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"vz2/g$d", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lxv3/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vz2.g$d */
    public static final class d extends AbstractCoroutineContextElement implements InterfaceC84091l0 {

        /* renamed from: d */
        public final /* synthetic */ C78636g f322242d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC84091l0.Companion companion, C78636g c78636g) {
            super(companion);
            this.f322242d = c78636g;
        }

        @Override // xv3.InterfaceC84091l0
        public void handleException(CoroutineContext context, Throwable exception) {
            StringWriter stringWriter = new StringWriter();
            exception.printStackTrace(new PrintWriter(stringWriter));
            InterfaceC74589u interfaceC74589u = this.f322242d.logger;
            SystemEvent systemEvent = new SystemEvent("batching_error", EnumC86408b.f356602g);
            Pair pairM122991a = TuplesKt.m122991a("type", String.valueOf(Reflection.m123839c(exception.getClass()).mo123794y()));
            String message = exception.getMessage();
            if (message == null) {
                message = "";
            }
            InterfaceC74589u.a.m234666c(interfaceC74589u, systemEvent, C41077t.m123594n(pairM122991a, TuplesKt.m122991a(GrowthMobileProviderImpl.MESSAGE, message), TuplesKt.m122991a(Extensions.KEY_TRACE, stringWriter.toString())), null, null, 12, null);
        }
    }

    /* compiled from: KeyBatchingInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.batching.KeyBatchingInterceptor$startBatchingTimer$1", m123675f = "KeyBatchingInterceptor.kt", m123676l = {188, 189, 241, 252}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: vz2.g$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f322243d;

        /* renamed from: e */
        public Object f322244e;

        /* renamed from: f */
        public int f322245f;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C78636g.this.new e(continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
        /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0074 A[EXC_TOP_SPLITTER, PHI: r1 r7
  0x0074: PHI (r1v2 vz2.g) = (r1v1 vz2.g), (r1v5 vz2.g) binds: [B:22:0x0071, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]
  0x0074: PHI (r7v2 iw3.a) = (r7v0 iw3.a), (r7v4 iw3.a) binds: [B:22:0x0071, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0071 -> B:43:0x0074). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r9.f322245f
                r2 = 4
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r1 == 0) goto L3e
                if (r1 == r5) goto L3a
                if (r1 == r4) goto L36
                if (r1 == r3) goto L2a
                if (r1 != r2) goto L22
                java.lang.Object r0 = r9.f322244e
                vz2.g r0 = (vz2.C78636g) r0
                java.lang.Object r9 = r9.f322243d
                iw3.a r9 = (iw3.InterfaceC35699a) r9
                kotlin.ResultKt.m122984b(r10)
                goto L98
            L22:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L2a:
                java.lang.Object r1 = r9.f322244e
                vz2.g r1 = (vz2.C78636g) r1
                java.lang.Object r7 = r9.f322243d
                iw3.a r7 = (iw3.InterfaceC35699a) r7
                kotlin.ResultKt.m122984b(r10)
                goto L74
            L36:
                kotlin.ResultKt.m122984b(r10)
                goto L5f
            L3a:
                kotlin.ResultKt.m122984b(r10)
                goto L54
            L3e:
                kotlin.ResultKt.m122984b(r10)
            L41:
                vz2.g r10 = vz2.C78636g.this
                long r7 = vz2.C78636g.m246955d(r10)
                r9.f322243d = r6
                r9.f322244e = r6
                r9.f322245f = r5
                java.lang.Object r10 = xv3.C84143y0.m264760b(r7, r9)
                if (r10 != r0) goto L54
                goto L95
            L54:
                vz2.g r10 = vz2.C78636g.this
                r9.f322245f = r4
                java.lang.Object r10 = vz2.C78636g.m246953b(r10, r9)
                if (r10 != r0) goto L5f
                goto L95
            L5f:
                vz2.g r10 = vz2.C78636g.this
                iw3.a r7 = vz2.C78636g.m246957f(r10)
                vz2.g r1 = vz2.C78636g.this
                r9.f322243d = r7
                r9.f322244e = r1
                r9.f322245f = r3
                java.lang.Object r10 = r7.mo106785d(r6, r9)
                if (r10 != r0) goto L74
                goto L95
            L74:
                java.util.Map r10 = vz2.C78636g.m246958g(r1)     // Catch: java.lang.Throwable -> La9
                int r10 = r10.size()     // Catch: java.lang.Throwable -> La9
                r7.mo106786e(r6)
                if (r10 > 0) goto L41
                vz2.g r10 = vz2.C78636g.this
                iw3.a r10 = vz2.C78636g.m246957f(r10)
                vz2.g r1 = vz2.C78636g.this
                r9.f322243d = r10
                r9.f322244e = r1
                r9.f322245f = r2
                java.lang.Object r9 = r10.mo106785d(r6, r9)
                if (r9 != r0) goto L96
            L95:
                return r0
            L96:
                r9 = r10
                r0 = r1
            L98:
                r10 = 0
                vz2.C78636g.m246959h(r0, r10)     // Catch: java.lang.Throwable -> La4
                kotlin.Unit r10 = kotlin.Unit.f159932a     // Catch: java.lang.Throwable -> La4
                r9.mo106786e(r6)
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            La4:
                r10 = move-exception
                r9.mo106786e(r6)
                throw r10
            La9:
                r9 = move-exception
                r7.mo106786e(r6)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: vz2.C78636g.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @JvmOverloads
    public C78636g(@NotNull C78630a batchRequestParser, @NotNull C78632c batchedResponseHandler, long j14, int i14, @NotNull AbstractC84087k0 dispatcher, @NotNull InterfaceC74589u logger, @NotNull AbstractC74583o experimentation, boolean z14) {
        Intrinsics.checkNotNullParameter(batchRequestParser, "batchRequestParser");
        Intrinsics.checkNotNullParameter(batchedResponseHandler, "batchedResponseHandler");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(experimentation, "experimentation");
        this.batchRequestParser = batchRequestParser;
        this.batchedResponseHandler = batchedResponseHandler;
        this.batchIntervalMillis = j14;
        this.maxBatchSize = i14;
        this.logger = logger;
        this.experimentation = experimentation;
        this.inDebugMode = z14;
        this.scope = C84107p0.m264714a(dispatcher);
        this.mutex = C35705g.m106817b(false, 1, null);
        this.pendingRequests = new LinkedHashMap();
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x0194, code lost:
    
        if (r6.m246961j(r12, r0) == r1) goto L92;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0161 A[Catch: all -> 0x0167, TryCatch #2 {all -> 0x0167, blocks: (B:51:0x0157, B:53:0x0161, B:56:0x016a), top: B:98:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f0 A[RETURN] */
    @Override // p236fb.InterfaceC26709e
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo79207a(@org.jetbrains.annotations.NotNull na.C53887i r10, @org.jetbrains.annotations.NotNull p236fb.InterfaceC26710f r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super na.C53889k> r12) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vz2.C78636g.mo79207a(na.i, fb.f, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p236fb.InterfaceC26709e
    public void dispose() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this.interceptorChain = null;
        if (C84107p0.m264720g(this.scope)) {
            C84107p0.m264717d(this.scope, null, 1, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m246960i(kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof vz2.C78636g.a
            if (r0 == 0) goto L13
            r0 = r6
            vz2.g$a r0 = (vz2.C78636g.a) r0
            int r1 = r0.f322226h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f322226h = r1
            goto L18
        L13:
            vz2.g$a r0 = new vz2.g$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f322224f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f322226h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r5 = r0.f322223e
            java.util.Iterator r5 = (java.util.Iterator) r5
            java.lang.Object r2 = r0.f322222d
            vz2.g r2 = (vz2.C78636g) r2
            kotlin.ResultKt.m122984b(r6)
            r6 = r2
            goto L52
        L32:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3a:
            kotlin.ResultKt.m122984b(r6)
            java.util.Map<java.lang.String, java.util.List<vz2.i>> r6 = r5.pendingRequests
            java.util.Set r6 = r6.keySet()
            java.util.Collection r6 = (java.util.Collection) r6
            java.util.List r6 = kotlin.collections.CollectionsKt.m123358t1(r6)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
            r4 = r6
            r6 = r5
            r5 = r4
        L52:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L6b
            java.lang.Object r2 = r5.next()
            java.lang.String r2 = (java.lang.String) r2
            r0.f322222d = r6
            r0.f322223e = r5
            r0.f322226h = r3
            java.lang.Object r2 = r6.m246961j(r2, r0)
            if (r2 != r1) goto L52
            return r1
        L6b:
            kotlin.Unit r5 = kotlin.Unit.f159932a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: vz2.C78636g.m246960i(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m246961j(java.lang.String r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vz2.C78636g.m246961j(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: k */
    public final void m246962k() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        CoroutineContext dVar = new d(InterfaceC84091l0.INSTANCE, this);
        if (this.inDebugMode) {
            dVar = EmptyCoroutineContext.f160155d;
        }
        this.job = C84086k.m264625d(this.scope, dVar, null, new e(null), 2, null);
    }
}
