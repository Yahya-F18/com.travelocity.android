package com.expedia.bookings.interceptors;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bb.InterfaceC6282a;
import bb.InterfaceC6283b;
import com.expedia.bookings.platformfeatures.firebase.FirebaseCrashlyticsLogger;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.offline.events.ConstantsKt;
import com.qualtrics.digital.RequestInterceptor;
import du3.C23268a;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41081x;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p236fb.C26708d;
import po3.C60766e;
import sa.C68114o;
import vo3.C78151g;

/* compiled from: FirebasePerformanceInterceptor.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0010\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/interceptors/FirebasePerformanceInterceptor;", "Lbb/a;", "Lpo3/e;", "performanceInstance", "Lcom/expedia/bookings/interceptors/FirebaseHttpTraceUrlProvider;", "traceUrlProvider", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "logger", "<init>", "(Lpo3/e;Lcom/expedia/bookings/interceptors/FirebaseHttpTraceUrlProvider;Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "Lpo3/e;", "Lcom/expedia/bookings/interceptors/FirebaseHttpTraceUrlProvider;", "Lcom/expedia/bookings/platformfeatures/firebase/FirebaseCrashlyticsLogger;", "", "", "trackedOperations", "Ljava/util/Set;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FirebasePerformanceInterceptor implements InterfaceC6282a {
    public static final int $stable = 8;

    @NotNull
    private final FirebaseCrashlyticsLogger logger;

    @NotNull
    private final C60766e performanceInstance;

    @NotNull
    private final FirebaseHttpTraceUrlProvider traceUrlProvider;

    @NotNull
    private final Set<String> trackedOperations;

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: FirebasePerformanceInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/e;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.interceptors.FirebasePerformanceInterceptor$intercept$1", m123675f = "FirebasePerformanceInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.interceptors.FirebasePerformanceInterceptor$intercept$1 */
    public static final class C113321<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isTrackedOperation;
        final /* synthetic */ String $operationName;
        final /* synthetic */ String $operationType;
        final /* synthetic */ C78151g $trace;
        final /* synthetic */ String $url;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FirebasePerformanceInterceptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113321(String str, boolean z14, FirebasePerformanceInterceptor firebasePerformanceInterceptor, String str2, String str3, C78151g c78151g, Continuation<? super C113321> continuation) {
            super(2, continuation);
            this.$url = str;
            this.$isTrackedOperation = z14;
            this.this$0 = firebasePerformanceInterceptor;
            this.$operationName = str2;
            this.$operationType = str3;
            this.$trace = c78151g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C113321 c113321 = new C113321(this.$url, this.$isTrackedOperation, this.this$0, this.$operationName, this.$operationType, this.$trace, continuation);
            c113321.L$0 = obj;
            return c113321;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C46469e c46469e = (C46469e) this.L$0;
            FirebasePerformanceInterceptorKt.log("Response: isLast=" + c46469e.isLast + " isFromCache=" + C68114o.m213808u(c46469e));
            C26708d c26708d = (C26708d) c46469e.executionContext.mo146420b(C26708d.INSTANCE);
            if (c26708d != null) {
                C78151g c78151g = this.$trace;
                Iterator<T> it = c26708d.m79205f().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (C41405k.m130398A(((HttpHeader) next).getName(), RequestInterceptor.CONTENT_TYPE, true)) {
                        break;
                    }
                }
                HttpHeader httpHeader = (HttpHeader) next;
                c78151g.m245498c(c26708d.getStatusCode());
                String value = httpHeader != null ? httpHeader.getValue() : null;
                if (value == null) {
                    value = "";
                }
                c78151g.m245500e(value);
                FirebasePerformanceInterceptorKt.log("Status=" + c26708d.getStatusCode() + "  ContentType=" + (httpHeader != null ? httpHeader.getValue() : null));
            }
            FirebasePerformanceInterceptorKt.log("Trace stopped (SUCCESS) for " + this.$url);
            if (this.$isTrackedOperation) {
                this.this$0.logger.logMessage(this.$operationName + " " + this.$operationType + ": SUCCESS");
            }
            this.$trace.m245502g();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((C113321) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: FirebasePerformanceInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.interceptors.FirebasePerformanceInterceptor$intercept$2", m123675f = "FirebasePerformanceInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.interceptors.FirebasePerformanceInterceptor$intercept$2 */
    public static final class C113332<D> extends SuspendLambda implements Function3<InterfaceC5606j<? super C46469e<D>>, Throwable, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $operationName;
        final /* synthetic */ String $operationType;
        final /* synthetic */ C78151g $trace;
        final /* synthetic */ String $url;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FirebasePerformanceInterceptor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C113332(String str, FirebasePerformanceInterceptor firebasePerformanceInterceptor, String str2, String str3, C78151g c78151g, Continuation<? super C113332> continuation) {
            super(3, continuation);
            this.$url = str;
            this.this$0 = firebasePerformanceInterceptor;
            this.$operationName = str2;
            this.$operationType = str3;
            this.$trace = c78151g;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            C113332 c113332 = new C113332(this.$url, this.this$0, this.$operationName, this.$operationType, this.$trace, continuation);
            c113332.L$0 = th4;
            return c113332.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            Throwable th4 = (Throwable) this.L$0;
            FirebasePerformanceInterceptorKt.log("Trace stopped (ERROR) for " + this.$url);
            this.this$0.logger.logMessage(this.$operationName + " " + this.$operationType + ": ERROR");
            this.$trace.m245502g();
            throw th4;
        }
    }

    public FirebasePerformanceInterceptor(@NotNull C60766e performanceInstance, @NotNull FirebaseHttpTraceUrlProvider traceUrlProvider, @NotNull FirebaseCrashlyticsLogger logger) {
        Intrinsics.checkNotNullParameter(performanceInstance, "performanceInstance");
        Intrinsics.checkNotNullParameter(traceUrlProvider, "traceUrlProvider");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.performanceInstance = performanceInstance;
        this.traceUrlProvider = traceUrlProvider;
        this.logger = logger;
        this.trackedOperations = C41081x.m123634j("PropertySearchQuery", "PropertySearchMap", "propertySearchFilter", "androidFlightsResultsFlightsSearch");
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        long length;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (!this.performanceInstance.m189714d()) {
            return chain.mo27580a(request);
        }
        FirebasePerformanceInterceptorKt.log("Intercepting request");
        String strUrl = this.traceUrlProvider.url(request);
        FirebasePerformanceInterceptorKt.log("Built custom url: " + strUrl);
        InterfaceC46502u0<D> interfaceC46502u0M146376g = request.m146376g();
        Pair pairM122991a = interfaceC46502u0M146376g instanceof InterfaceC46510y0 ? TuplesKt.m122991a("GET", "query") : interfaceC46502u0M146376g instanceof InterfaceC46494q0 ? TuplesKt.m122991a("POST", "mutation") : TuplesKt.m122991a("CONNECT", "connection");
        String str = (String) pairM122991a.m122967a();
        String str2 = (String) pairM122991a.m122968b();
        String strName = request.m146376g().name();
        boolean zContains = this.trackedOperations.contains(strName);
        if (zContains) {
            this.logger.logMessage(strName + " " + str2 + ": STARTED");
        }
        try {
            length = request.m146376g().getDocument().length();
        } catch (Exception unused) {
            this.logger.logMessage(strName + " " + str2 + ": ERROR Operation.document returned null");
            length = 0;
        }
        FirebasePerformanceInterceptorKt.log("Determined method: " + str);
        FirebasePerformanceInterceptorKt.log("Determined operation size: " + length);
        C78151g c78151gM189715e = this.performanceInstance.m189715e(strUrl, str);
        c78151gM189715e.m245497b(ConstantsKt.OPERATION, request.m146376g().name());
        Intrinsics.checkNotNullExpressionValue(c78151gM189715e, "apply(...)");
        c78151gM189715e.m245501f();
        c78151gM189715e.m245499d(length);
        FirebasePerformanceInterceptorKt.log("Started trace for " + strUrl);
        return C5608k.m25688g(C5608k.m25669T(chain.mo27580a(request), new C113321(strUrl, zContains, this, strName, str2, c78151gM189715e, null)), new C113332(strUrl, this, strName, str2, c78151gM189715e, null));
    }
}
