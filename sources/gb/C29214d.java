package gb;

import com.apollographql.apollo.exception.ApolloNetworkException;
import com.apollographql.apollo.exception.ApolloWebSocketClosedException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import p206eb.C24402d;
import xv3.InterfaceC84138x;
import zv3.InterfaceC88748g;
import zv3.InterfaceC88764w;

/* compiled from: OkHttpWebSocketEngine.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\bJ&\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0004\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lgb/d;", "Lgb/g;", "Lkotlin/Function0;", "Lokhttp3/WebSocket$Factory;", "webSocketFactory", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "(Lokhttp3/WebSocket$Factory;)V", "()V", "", "url", "", "Lna/f;", "headers", "Lgb/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Lazy;", PhoneLaunchActivity.TAG, "()Lokhttp3/WebSocket$Factory;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gb.d */
/* loaded from: classes12.dex */
public final class C29214d implements InterfaceC29217g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy webSocketFactory;

    /* compiled from: OkHttpWebSocketEngine.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.DefaultWebSocketEngine", m123675f = "OkHttpWebSocketEngine.kt", m123676l = {85}, m123677m = "open")
    /* renamed from: gb.d$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f108413d;

        /* renamed from: e */
        public Object f108414e;

        /* renamed from: f */
        public /* synthetic */ Object f108415f;

        /* renamed from: h */
        public int f108417h;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f108415f = obj;
            this.f108417h |= Integer.MIN_VALUE;
            return C29214d.this.mo86918a(null, null, this);
        }
    }

    /* compiled from: OkHttpWebSocketEngine.kt */
    @Metadata(m122959d1 = {"\u0000=\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000b\u0010\u000fJ)\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"gb/d$c", "Lokhttp3/WebSocketListener;", "Lokhttp3/WebSocket;", "webSocket", "Lokhttp3/Response;", ReqResponseLog.KEY_RESPONSE, "", "onOpen", "(Lokhttp3/WebSocket;Lokhttp3/Response;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "onMessage", "(Lokhttp3/WebSocket;Ljava/lang/String;)V", "Lokio/ByteString;", "bytes", "(Lokhttp3/WebSocket;Lokio/ByteString;)V", "", "t", "onFailure", "(Lokhttp3/WebSocket;Ljava/lang/Throwable;Lokhttp3/Response;)V", "", UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE, "reason", "onClosing", "(Lokhttp3/WebSocket;ILjava/lang/String;)V", "onClosed", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb.d$c */
    public static final class c extends WebSocketListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84138x<Unit> f108420a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC88748g<String> f108421b;

        public c(InterfaceC84138x<Unit> interfaceC84138x, InterfaceC88748g<String> interfaceC88748g) {
            this.f108420a = interfaceC84138x;
            this.f108421b = interfaceC88748g;
        }

        @Override // okhttp3.WebSocketListener
        public void onClosed(WebSocket webSocket, int code, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            InterfaceC88764w.a.m278969a(this.f108421b, null, 1, null);
        }

        @Override // okhttp3.WebSocketListener
        public void onClosing(WebSocket webSocket, int code, String reason) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.f108420a.mo264754A(Unit.f159932a);
            this.f108421b.mo136339q(new ApolloWebSocketClosedException(code, reason, null, 4, null));
        }

        @Override // okhttp3.WebSocketListener
        public void onFailure(WebSocket webSocket, Throwable t14, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(t14, "t");
            this.f108420a.mo264754A(Unit.f159932a);
            this.f108421b.mo136339q(new ApolloNetworkException("Web socket communication error", t14));
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, String text) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(text, "text");
            this.f108421b.mo136338j(text);
        }

        @Override // okhttp3.WebSocketListener
        public void onOpen(WebSocket webSocket, Response response) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(response, "response");
            this.f108420a.mo264754A(Unit.f159932a);
        }

        @Override // okhttp3.WebSocketListener
        public void onMessage(WebSocket webSocket, ByteString bytes) {
            Intrinsics.checkNotNullParameter(webSocket, "webSocket");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.f108421b.mo136338j(bytes.utf8());
        }
    }

    public C29214d(@NotNull final Function0<? extends WebSocket.Factory> webSocketFactory) {
        Intrinsics.checkNotNullParameter(webSocketFactory, "webSocketFactory");
        this.webSocketFactory = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: gb.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C29214d.m86917h(webSocketFactory);
            }
        });
    }

    /* renamed from: g */
    public static final Unit m86916g(WebSocket webSocket, Throwable th4) {
        webSocket.close(1001, null);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final WebSocket.Factory m86917h(Function0 function0) {
        return (WebSocket.Factory) function0.invoke();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // gb.InterfaceC29217g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo86918a(@org.jetbrains.annotations.NotNull java.lang.String r6, @org.jetbrains.annotations.NotNull java.util.List<na.HttpHeader> r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super gb.InterfaceC29216f> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof gb.C29214d.a
            if (r0 == 0) goto L13
            r0 = r8
            gb.d$a r0 = (gb.C29214d.a) r0
            int r1 = r0.f108417h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f108417h = r1
            goto L18
        L13:
            gb.d$a r0 = new gb.d$a
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f108415f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f108417h
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            java.lang.Object r5 = r0.f108414e
            okhttp3.WebSocket r5 = (okhttp3.WebSocket) r5
            java.lang.Object r6 = r0.f108413d
            zv3.g r6 = (zv3.InterfaceC88748g) r6
            kotlin.ResultKt.m122984b(r8)
            goto L79
        L31:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L39:
            kotlin.ResultKt.m122984b(r8)
            r8 = 2147483647(0x7fffffff, float:NaN)
            r2 = 6
            r4 = 0
            zv3.g r8 = zv3.C88751j.m278926b(r8, r4, r4, r2, r4)
            xv3.x r2 = xv3.C84146z.m264773b(r4, r3, r4)
            okhttp3.Request$Builder r4 = new okhttp3.Request$Builder
            r4.<init>()
            okhttp3.Request$Builder r6 = r4.url(r6)
            okhttp3.Headers r7 = p206eb.C24402d.m72141e(r7)
            okhttp3.Request$Builder r6 = r6.headers(r7)
            okhttp3.Request r6 = r6.build()
            okhttp3.WebSocket$Factory r5 = r5.m86919f()
            gb.d$c r7 = new gb.d$c
            r7.<init>(r2, r8)
            okhttp3.WebSocket r5 = r5.newWebSocket(r6, r7)
            r0.f108413d = r8
            r0.f108414e = r5
            r0.f108417h = r3
            java.lang.Object r6 = r2.mo264749l(r0)
            if (r6 != r1) goto L78
            return r1
        L78:
            r6 = r8
        L79:
            gb.b r7 = new gb.b
            r7.<init>()
            r6.mo278849i(r7)
            gb.d$b r7 = new gb.d$b
            r7.<init>(r6, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.C29214d.mo86918a(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final WebSocket.Factory m86919f() {
        return (WebSocket.Factory) this.webSocketFactory.getValue();
    }

    /* compiled from: OkHttpWebSocketEngine.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"gb/d$b", "Lgb/f;", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lokio/ByteString;", "data", "", "send", "(Lokio/ByteString;)V", "string", "(Ljava/lang/String;)V", "close", "()V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb.d$b */
    public static final class b implements InterfaceC29216f {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC88748g<String> f108418a;

        /* renamed from: b */
        public final /* synthetic */ WebSocket f108419b;

        public b(InterfaceC88748g<String> interfaceC88748g, WebSocket webSocket) {
            this.f108418a = interfaceC88748g;
            this.f108419b = webSocket;
        }

        @Override // gb.InterfaceC29216f
        public void close() {
            this.f108419b.close(1000, null);
        }

        @Override // gb.InterfaceC29216f
        /* renamed from: e */
        public Object mo86920e(Continuation<? super String> continuation) {
            return this.f108418a.mo278843e(continuation);
        }

        @Override // gb.InterfaceC29216f
        public void send(ByteString data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.f108419b.send(data)) {
                return;
            }
            InterfaceC88764w.a.m278969a(this.f108418a, null, 1, null);
        }

        @Override // gb.InterfaceC29216f
        public void send(String string) {
            Intrinsics.checkNotNullParameter(string, "string");
            if (this.f108419b.send(string)) {
                return;
            }
            InterfaceC88764w.a.m278969a(this.f108418a, null, 1, null);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C29214d(@NotNull final WebSocket.Factory webSocketFactory) {
        this((Function0<? extends WebSocket.Factory>) new Function0() { // from class: gb.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C29214d.m86915e(webSocketFactory);
            }
        });
        Intrinsics.checkNotNullParameter(webSocketFactory, "webSocketFactory");
    }

    public C29214d() {
        this(C24402d.m72139c().build());
    }

    /* renamed from: e */
    public static final WebSocket.Factory m86915e(WebSocket.Factory factory) {
        return factory;
    }
}
