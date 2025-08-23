package p236fb;

import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import du3.C23268a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import na.C53887i;
import na.C53889k;
import na.C53891m;
import na.EnumC53886h;
import na.HttpHeader;
import na.InterfaceC53883e;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import xv3.C84106p;

/* compiled from: DefaultHttpEngine.jvm.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0005\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001b\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lfb/j;", "Lfb/c;", "Lkotlin/Function0;", "Lokhttp3/Call$Factory;", "httpCallFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "(Lokhttp3/Call$Factory;)V", "", "timeoutMillis", "(J)V", "connectTimeoutMillis", "readTimeoutMillis", "(JJ)V", "Lna/i;", ReqResponseLog.KEY_REQUEST, "Lna/k;", "D0", "(Lna/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "close", "()V", "d", "Lkotlin/jvm/functions/Function0;", "e", "Lkotlin/Lazy;", "()Lokhttp3/Call$Factory;", "callFactory", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fb.j */
/* loaded from: classes12.dex */
public final class C26714j implements InterfaceC26707c {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function0<Call.Factory> httpCallFactory;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy callFactory;

    /* compiled from: DefaultHttpEngine.jvm.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000b\u001a\u00020\n*\u00020\b2\u0006\u0010\t\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\u0011\u0010\u000e\u001a\u00020\r*\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lfb/j$a;", "", "<init>", "()V", "Lna/i;", "Lokhttp3/Request;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lna/i;)Lokhttp3/Request;", "Lokhttp3/Call$Factory;", ReqResponseLog.KEY_REQUEST, "Lokhttp3/Response;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokhttp3/Call$Factory;Lokhttp3/Request;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lna/k;", "b", "(Lokhttp3/Response;)Lna/k;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fb.j$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: DefaultHttpEngine.jvm.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fb.j$a$a, reason: collision with other inner class name */
        public static final class C89691a implements Function1<Throwable, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Call f97682d;

            public C89691a(Call call) {
                this.f97682d = call;
            }

            /* renamed from: a */
            public final void m79235a(Throwable th4) {
                this.f97682d.cancel();
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
                m79235a(th4);
                return Unit.f159932a;
            }
        }

        /* compiled from: DefaultHttpEngine.jvm.kt */
        @Metadata(m122959d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"fb/j$a$b", "Lokhttp3/RequestBody;", "Lokhttp3/MediaType;", "contentType", "()Lokhttp3/MediaType;", "", "contentLength", "()J", "", "isOneShot", "()Z", "Lokio/BufferedSink;", "sink", "", "writeTo", "(Lokio/BufferedSink;)V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fb.j$a$b */
        public static final class b extends RequestBody {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC53883e f97683a;

            public b(InterfaceC53883e interfaceC53883e) {
                this.f97683a = interfaceC53883e;
            }

            @Override // okhttp3.RequestBody
            /* renamed from: contentLength */
            public long getContentLength() {
                return this.f97683a.mo168822b();
            }

            @Override // okhttp3.RequestBody
            /* renamed from: contentType */
            public MediaType getContentType() {
                return MediaType.INSTANCE.get(this.f97683a.getContentType());
            }

            @Override // okhttp3.RequestBody
            public boolean isOneShot() {
                return this.f97683a instanceof C53891m;
            }

            @Override // okhttp3.RequestBody
            public void writeTo(BufferedSink sink) {
                Intrinsics.checkNotNullParameter(sink, "sink");
                this.f97683a.mo168821a(sink);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Object m79232a(@NotNull Call.Factory factory, @NotNull Request request, @NotNull Continuation<? super Response> continuation) throws IOException {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            Call callNewCall = factory.newCall(request);
            c84106p.mo106807O(new C89691a(callNewCall));
            Response responseExecute = null;
            try {
                responseExecute = FirebasePerfOkHttpClient.execute(callNewCall);
                e = null;
            } catch (IOException e14) {
                e = e14;
            }
            if (e != null) {
                Result.Companion companion = Result.INSTANCE;
                c84106p.resumeWith(Result.m122974b(ResultKt.m122983a(new ApolloNetworkException("Failed to execute GraphQL http network request", e))));
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                Intrinsics.m123812g(responseExecute);
                c84106p.resumeWith(Result.m122974b(responseExecute));
            }
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u;
        }

        @NotNull
        /* renamed from: b */
        public final C53889k m79233b(@NotNull Response response) {
            Intrinsics.checkNotNullParameter(response, "<this>");
            C53889k.a aVar = new C53889k.a(response.code());
            ResponseBody responseBodyBody = response.body();
            Intrinsics.m123812g(responseBodyBody);
            C53889k.a aVarM168859b = aVar.m168859b(responseBodyBody.getBodySource());
            Headers headers = response.headers();
            IntRange intRangeM123966D = C41123b.m123966D(0, headers.size());
            ArrayList arrayList = new ArrayList(C41064g.m123540y(intRangeM123966D, 10));
            Iterator<Integer> it = intRangeM123966D.iterator();
            while (it.hasNext()) {
                int iNextInt = ((IntIterator) it).nextInt();
                arrayList.add(new HttpHeader(headers.name(iNextInt), headers.value(iNextInt)));
            }
            return aVarM168859b.m168858a(arrayList).m168861d();
        }

        @NotNull
        /* renamed from: c */
        public final Request m79234c(@NotNull C53887i c53887i) {
            Intrinsics.checkNotNullParameter(c53887i, "<this>");
            Request.Builder builderHeaders = new Request.Builder().url(c53887i.getUrl()).headers(C24402d.m72141e(c53887i.m168845b()));
            if (c53887i.getMethod() == EnumC53886h.f215976d) {
                builderHeaders.get();
            } else {
                InterfaceC53883e body = c53887i.getBody();
                if (body == null) {
                    throw new IllegalStateException("HTTP POST requires a request body");
                }
                builderHeaders.post(new b(body));
            }
            return builderHeaders.build();
        }

        public Companion() {
        }
    }

    /* compiled from: DefaultHttpEngine.jvm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.http.JvmHttpEngine", m123675f = "DefaultHttpEngine.jvm.kt", m123676l = {53}, m123677m = "execute")
    /* renamed from: fb.j$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f97684d;

        /* renamed from: e */
        public /* synthetic */ Object f97685e;

        /* renamed from: g */
        public int f97687g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f97685e = obj;
            this.f97687g |= Integer.MIN_VALUE;
            return C26714j.this.mo79204D0(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C26714j(@NotNull Function0<? extends Call.Factory> httpCallFactory) {
        Intrinsics.checkNotNullParameter(httpCallFactory, "httpCallFactory");
        this.httpCallFactory = httpCallFactory;
        this.callFactory = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: fb.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C26714j.m79230d(this.f97678d);
            }
        });
    }

    /* renamed from: d */
    public static final Call.Factory m79230d(C26714j c26714j) {
        return c26714j.httpCallFactory.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // p236fb.InterfaceC26707c
    /* renamed from: D0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo79204D0(@org.jetbrains.annotations.NotNull na.C53887i r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super na.C53889k> r7) throws java.io.IOException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof p236fb.C26714j.b
            if (r0 == 0) goto L13
            r0 = r7
            fb.j$b r0 = (p236fb.C26714j.b) r0
            int r1 = r0.f97687g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f97687g = r1
            goto L18
        L13:
            fb.j$b r0 = new fb.j$b
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f97685e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f97687g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r5 = r0.f97684d
            fb.j$a r5 = (p236fb.C26714j.Companion) r5
            kotlin.ResultKt.m122984b(r7)
            goto L50
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.m122984b(r7)
            fb.j$a r7 = p236fb.C26714j.INSTANCE
            okhttp3.Call$Factory r5 = r5.m79231e()
            okhttp3.Request r6 = r7.m79234c(r6)
            r0.f97684d = r7
            r0.f97687g = r3
            java.lang.Object r5 = r7.m79232a(r5, r6, r0)
            if (r5 != r1) goto L4d
            return r1
        L4d:
            r4 = r7
            r7 = r5
            r5 = r4
        L50:
            okhttp3.Response r7 = (okhttp3.Response) r7
            na.k r5 = r5.m79233b(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p236fb.C26714j.mo79204D0(na.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: e */
    public final Call.Factory m79231e() {
        return (Call.Factory) this.callFactory.getValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C26714j(@NotNull final Call.Factory httpCallFactory) {
        this((Function0<? extends Call.Factory>) new Function0() { // from class: fb.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C26714j.m79229c(httpCallFactory);
            }
        });
        Intrinsics.checkNotNullParameter(httpCallFactory, "httpCallFactory");
    }

    public C26714j(long j14) {
        this(j14, j14);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C26714j(long j14, long j15) {
        OkHttpClient.Builder builderM72139c = C24402d.m72139c();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this(builderM72139c.connectTimeout(j14, timeUnit).readTimeout(j15, timeUnit).build());
    }

    @Override // p236fb.InterfaceC26707c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    /* renamed from: c */
    public static final Call.Factory m79229c(Call.Factory factory) {
        return factory;
    }
}
