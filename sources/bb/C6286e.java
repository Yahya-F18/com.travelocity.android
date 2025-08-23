package bb;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import org.jetbrains.annotations.NotNull;
import p206eb.InterfaceC24399a;
import xv3.C84143y0;

/* compiled from: RetryOnErrorInterceptor.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J;\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\r0\f\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lbb/e;", "Lbb/a;", "Leb/a;", "networkMonitor", "<init>", "(Leb/a;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Lbb/b;", Constants.HOTEL_FILTER_CHAIN, "Law3/i;", "Lma/e;", "intercept", "(Lma/d;Lbb/b;)Law3/i;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bb.e */
/* loaded from: classes12.dex */
public final class C6286e implements InterfaceC6282a {

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: RetryOnErrorInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$1", m123675f = "RetryOnErrorInterceptor.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, 67}, m123677m = "invokeSuspend")
    /* renamed from: bb.e$a */
    public static final class a<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f32646d;

        /* renamed from: e */
        public /* synthetic */ Object f32647e;

        /* renamed from: f */
        public final /* synthetic */ boolean f32648f;

        /* renamed from: g */
        public final /* synthetic */ C6286e f32649g;

        /* renamed from: h */
        public final /* synthetic */ C46467d<D> f32650h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC5604i<C46469e<D>> f32651i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, C6286e c6286e, C46467d<D> c46467d, InterfaceC5604i<C46469e<D>> interfaceC5604i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f32648f = z14;
            this.f32649g = c6286e;
            this.f32650h = c46467d;
            this.f32651i = interfaceC5604i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f32648f, this.f32649g, this.f32650h, this.f32651i, continuation);
            aVar.f32647e = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f32646d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f32647e;
                if (this.f32648f) {
                    C6286e.m27589a(this.f32649g);
                }
                InterfaceC5604i<C46469e<D>> interfaceC5604i = this.f32651i;
                this.f32646d = 2;
                if (C5608k.m25712y(interfaceC5606j, interfaceC5604i, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1 && i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: RetryOnErrorInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/e;", "it", "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$2", m123675f = "RetryOnErrorInterceptor.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bb.e$b */
    public static final class b<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f32652d;

        /* renamed from: e */
        public /* synthetic */ Object f32653e;

        /* renamed from: f */
        public final /* synthetic */ boolean f32654f;

        /* renamed from: g */
        public final /* synthetic */ Ref.IntRef f32655g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, Ref.IntRef intRef, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f32654f = z14;
            this.f32655g = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f32654f, this.f32655g, continuation);
            bVar.f32653e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws C6288g {
            ApolloException apolloException;
            C23268a.m68194g();
            if (this.f32652d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C46469e c46469e = (C46469e) this.f32653e;
            if (this.f32654f && (apolloException = c46469e.exception) != null) {
                Intrinsics.m123812g(apolloException);
                if (C6289h.m27592c(apolloException)) {
                    throw C6288g.f32662d;
                }
            }
            this.f32655g.f160326d = 0;
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((b) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: RetryOnErrorInterceptor.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\n¢\u0006\u0004\b\t\u0010\n"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "cause", "", "<unused var>", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;J)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.interceptor.DefaultRetryOnErrorInterceptorImpl$intercept$3", m123675f = "RetryOnErrorInterceptor.kt", m123676l = {79, 81}, m123677m = "invokeSuspend")
    /* renamed from: bb.e$c */
    public static final class c<D> extends SuspendLambda implements Function4<InterfaceC5606j<? super C46469e<D>>, Throwable, Long, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f32656d;

        /* renamed from: e */
        public /* synthetic */ Object f32657e;

        /* renamed from: f */
        public final /* synthetic */ Ref.IntRef f32658f;

        /* renamed from: g */
        public final /* synthetic */ C6286e f32659g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.IntRef intRef, C6286e c6286e, Continuation<? super c> continuation) {
            super(4, continuation);
            this.f32658f = intRef;
            this.f32659g = c6286e;
        }

        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Throwable th4, long j14, Continuation<? super Boolean> continuation) {
            c cVar = new c(this.f32658f, this.f32659g, continuation);
            cVar.f32657e = th4;
            return cVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f32656d;
            boolean z14 = true;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (((Throwable) this.f32657e) instanceof C6288g) {
                    this.f32658f.f160326d++;
                    C6286e.m27589a(this.f32659g);
                    Duration.Companion companion = Duration.INSTANCE;
                    long jM130507r = DurationKt.m130507r(Math.pow(2.0d, this.f32658f.f160326d), DurationUnit.f164534h);
                    this.f32656d = 2;
                    if (C84143y0.m264761c(jM130507r, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    z14 = false;
                }
            } else {
                if (i14 != 1 && i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Boxing.m123669a(z14);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Throwable th4, Long l14, Continuation<? super Boolean> continuation) {
            return invoke((InterfaceC5606j) obj, th4, l14.longValue(), continuation);
        }
    }

    public C6286e(InterfaceC24399a interfaceC24399a) {
    }

    /* renamed from: a */
    public static final /* synthetic */ InterfaceC24399a m27589a(C6286e c6286e) {
        c6286e.getClass();
        return null;
    }

    @Override // bb.InterfaceC6282a
    @NotNull
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> intercept(@NotNull C46467d<D> request, @NotNull InterfaceC6283b chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Boolean failFastIfOffline = request.getFailFastIfOffline();
        boolean zBooleanValue = failFastIfOffline != null ? failFastIfOffline.booleanValue() : false;
        Boolean retryOnError = request.getRetryOnError();
        boolean zBooleanValue2 = retryOnError != null ? retryOnError.booleanValue() : false;
        if (!zBooleanValue && !zBooleanValue2) {
            return chain.mo27580a(request);
        }
        Ref.IntRef intRef = new Ref.IntRef();
        return C5608k.m25675Z(C5608k.m25669T(C5608k.m25659J(new a(zBooleanValue, this, request, chain.mo27580a(request), null)), new b(zBooleanValue2, intRef, null)), new c(intRef, this, null));
    }
}
