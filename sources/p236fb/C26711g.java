package p236fb;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.apollographql.apollo.exception.ApolloException;
import com.apollographql.apollo.exception.ApolloHttpException;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46466c0;
import ma.C46467d;
import ma.C46469e;
import ma.C46504v0;
import ma.InterfaceC46484l0;
import ma.InterfaceC46502u0;
import na.C53882d;
import na.C53887i;
import na.C53889k;
import na.HttpHeader;
import na.InterfaceC53888j;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import p059cb.C7818g;
import p175db.C21455a;
import p206eb.InterfaceC24400b;
import qa.C62139a;

/* compiled from: HttpNetworkTransport.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 ?2\u00020\u0001:\u00045\u001393B/\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0011\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014JA\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0011\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J;\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0011\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'JC\u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0011\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b(\u0010)JC\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u0011\"\b\b\u0000\u0010\u000e*\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b*\u0010)JG\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012\"\b\b\u0000\u0010\u000e*\u00020\r*\b\u0012\u0004\u0012\u00028\u00000\u00122\n\u0010-\u001a\u00060+j\u0002`,2\b\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010>\u001a\u00060;R\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006@"}, m122960d2 = {"Lfb/g;", "Leb/b;", "Lna/j;", "httpRequestComposer", "Lfb/c;", "engine", "", "Lfb/e;", "interceptors", "", "exposeErrorBody", "<init>", "(Lna/j;Lfb/c;Ljava/util/List;Z)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Law3/i;", "Lma/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/d;)Law3/i;", "Lna/i;", "httpRequest", "Lma/c0;", "customScalarAdapters", "k", "(Lma/d;Lna/i;Lma/c0;)Law3/i;", "", "dispose", "()V", "Lma/u0;", "operation", "", "throwable", "j", "(Lma/u0;Ljava/lang/Throwable;)Lma/e;", "Lna/k;", "httpResponse", "i", "(Lma/u0;Lna/k;)Law3/i;", "n", "(Lma/u0;Lma/c0;Lna/k;)Law3/i;", "m", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "requestUuid", "", "millisStart", "o", "(Lma/e;Ljava/util/UUID;Lna/k;J)Lma/e;", "Lna/j;", "b", "Lfb/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "l", "()Ljava/util/List;", "d", "Z", "Lfb/g$c;", "e", "Lfb/g$c;", "engineInterceptor", PhoneLaunchActivity.TAG, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fb.g */
/* loaded from: classes12.dex */
public final class C26711g implements InterfaceC24400b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53888j httpRequestComposer;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26707c engine;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC26709e> interceptors;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean exposeErrorBody;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final c engineInterceptor;

    /* compiled from: HttpNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00002\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001cR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001f¨\u0006$"}, m122960d2 = {"Lfb/g$a;", "", "<init>", "()V", "", "serverUrl", "e", "(Ljava/lang/String;)Lfb/g$a;", "", "exposeErrorBody", "b", "(Z)Lfb/g$a;", "Lfb/c;", "httpEngine", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lfb/c;)Lfb/g$a;", "", "Lfb/e;", "interceptors", "d", "(Ljava/util/List;)Lfb/g$a;", "Lfb/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lfb/g;", "Lna/j;", "Lna/j;", "httpRequestComposer", "Ljava/lang/String;", "Lfb/c;", "engine", "", "Ljava/util/List;", "Z", "Lna/f;", PhoneLaunchActivity.TAG, "headers", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fb.g$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public InterfaceC53888j httpRequestComposer;

        /* renamed from: b, reason: from kotlin metadata */
        public String serverUrl;

        /* renamed from: c, reason: from kotlin metadata */
        public InterfaceC26707c engine;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean exposeErrorBody;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC26709e> interceptors = new ArrayList();

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final List<HttpHeader> headers = new ArrayList();

        @NotNull
        /* renamed from: a */
        public final C26711g m79222a() {
            InterfaceC53888j c53882d = this.httpRequestComposer;
            if (c53882d != null && this.serverUrl != null) {
                throw new IllegalStateException("It is an error to set both 'httpRequestComposer' and 'serverUrl'");
            }
            if (c53882d == null) {
                String str = this.serverUrl;
                c53882d = str != null ? new C53882d(str) : null;
                if (c53882d == null) {
                    throw new IllegalStateException("No HttpRequestComposer found. Use 'httpRequestComposer' or 'serverUrl'");
                }
            }
            InterfaceC53888j interfaceC53888j = c53882d;
            if (!this.headers.isEmpty()) {
                this.interceptors.add(new d(this.headers));
            }
            InterfaceC26707c interfaceC26707cM79202c = this.engine;
            if (interfaceC26707cM79202c == null) {
                interfaceC26707cM79202c = C26705a.m79202c(0L, 1, null);
            }
            return new C26711g(interfaceC53888j, interfaceC26707cM79202c, this.interceptors, this.exposeErrorBody, null);
        }

        @NotNull
        /* renamed from: b */
        public final a m79223b(boolean exposeErrorBody) {
            this.exposeErrorBody = exposeErrorBody;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m79224c(@NotNull InterfaceC26707c httpEngine) {
            Intrinsics.checkNotNullParameter(httpEngine, "httpEngine");
            this.engine = httpEngine;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m79225d(@NotNull List<? extends InterfaceC26709e> interceptors) {
            Intrinsics.checkNotNullParameter(interceptors, "interceptors");
            this.interceptors.clear();
            this.interceptors.addAll(interceptors);
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a m79226e(@NotNull String serverUrl) {
            Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
            this.serverUrl = serverUrl;
            return this;
        }
    }

    /* compiled from: HttpNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lfb/g$c;", "Lfb/e;", "<init>", "(Lfb/g;)V", "Lna/i;", ReqResponseLog.KEY_REQUEST, "Lfb/f;", Constants.HOTEL_FILTER_CHAIN, "Lna/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lna/i;Lfb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fb.g$c */
    public final class c implements InterfaceC26709e {
        public c() {
        }

        @Override // p236fb.InterfaceC26709e
        /* renamed from: a */
        public Object mo79207a(@NotNull C53887i c53887i, @NotNull InterfaceC26710f interfaceC26710f, @NotNull Continuation<? super C53889k> continuation) {
            return C26711g.this.engine.mo79204D0(c53887i, continuation);
        }
    }

    /* compiled from: HttpNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J \u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lfb/g$d;", "Lfb/e;", "", "Lna/f;", "headers", "<init>", "(Ljava/util/List;)V", "Lna/i;", ReqResponseLog.KEY_REQUEST, "Lfb/f;", Constants.HOTEL_FILTER_CHAIN, "Lna/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lna/i;Lfb/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ljava/util/List;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fb.g$d */
    public static final class d implements InterfaceC26709e {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<HttpHeader> headers;

        public d(@NotNull List<HttpHeader> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = headers;
        }

        @Override // p236fb.InterfaceC26709e
        /* renamed from: a */
        public Object mo79207a(@NotNull C53887i c53887i, @NotNull InterfaceC26710f interfaceC26710f, @NotNull Continuation<? super C53889k> continuation) {
            return interfaceC26710f.mo79203a(C53887i.m168843f(c53887i, null, null, 3, null).m168851c(this.headers).m168853e(), continuation);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: HttpNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.http.HttpNetworkTransport$execute$1", m123675f = "HttpNetworkTransport.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT, 103}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fb.g$e */
    public static final class e<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public long f97640d;

        /* renamed from: e */
        public int f97641e;

        /* renamed from: f */
        public /* synthetic */ Object f97642f;

        /* renamed from: h */
        public final /* synthetic */ C53887i f97644h;

        /* renamed from: i */
        public final /* synthetic */ C46467d<D> f97645i;

        /* renamed from: j */
        public final /* synthetic */ C46466c0 f97646j;

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fb.g$e$a */
        public static final class a implements InterfaceC5604i<C46469e<D>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f97647d;

            /* renamed from: e */
            public final /* synthetic */ C26711g f97648e;

            /* renamed from: f */
            public final /* synthetic */ C46467d f97649f;

            /* renamed from: g */
            public final /* synthetic */ C53889k f97650g;

            /* renamed from: h */
            public final /* synthetic */ long f97651h;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: fb.g$e$a$a, reason: collision with other inner class name */
            public static final class C89688a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f97652d;

                /* renamed from: e */
                public final /* synthetic */ C26711g f97653e;

                /* renamed from: f */
                public final /* synthetic */ C46467d f97654f;

                /* renamed from: g */
                public final /* synthetic */ C53889k f97655g;

                /* renamed from: h */
                public final /* synthetic */ long f97656h;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.apollographql.apollo.network.http.HttpNetworkTransport$execute$1$invokeSuspend$$inlined$map$1$2", m123675f = "HttpNetworkTransport.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: fb.g$e$a$a$a, reason: collision with other inner class name */
                public static final class C89689a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f97657d;

                    /* renamed from: e */
                    public int f97658e;

                    public C89689a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f97657d = obj;
                        this.f97658e |= Integer.MIN_VALUE;
                        return C89688a.this.emit(null, this);
                    }
                }

                public C89688a(InterfaceC5606j interfaceC5606j, C26711g c26711g, C46467d c46467d, C53889k c53889k, long j14) {
                    this.f97652d = interfaceC5606j;
                    this.f97653e = c26711g;
                    this.f97654f = c46467d;
                    this.f97655g = c53889k;
                    this.f97656h = j14;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof p236fb.C26711g.e.a.C89688a.C89689a
                        if (r0 == 0) goto L13
                        r0 = r12
                        fb.g$e$a$a$a r0 = (p236fb.C26711g.e.a.C89688a.C89689a) r0
                        int r1 = r0.f97658e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f97658e = r1
                        goto L18
                    L13:
                        fb.g$e$a$a$a r0 = new fb.g$e$a$a$a
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.f97657d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f97658e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r12)
                        goto L52
                    L29:
                        java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                        java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                        r10.<init>(r11)
                        throw r10
                    L31:
                        kotlin.ResultKt.m122984b(r12)
                        aw3.j r12 = r10.f97652d
                        r5 = r11
                        ma.e r5 = (ma.C46469e) r5
                        fb.g r4 = r10.f97653e
                        ma.d r11 = r10.f97654f
                        java.util.UUID r6 = r11.getRequestUuid()
                        na.k r7 = r10.f97655g
                        long r8 = r10.f97656h
                        ma.e r10 = p236fb.C26711g.m79214h(r4, r5, r6, r7, r8)
                        r0.f97658e = r3
                        java.lang.Object r10 = r12.emit(r10, r0)
                        if (r10 != r1) goto L52
                        return r1
                    L52:
                        kotlin.Unit r10 = kotlin.Unit.f159932a
                        return r10
                    */
                    throw new UnsupportedOperationException("Method not decompiled: p236fb.C26711g.e.a.C89688a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public a(InterfaceC5604i interfaceC5604i, C26711g c26711g, C46467d c46467d, C53889k c53889k, long j14) {
                this.f97647d = interfaceC5604i;
                this.f97648e = c26711g;
                this.f97649f = c46467d;
                this.f97650g = c53889k;
                this.f97651h = j14;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f97647d.collect(new C89688a(interfaceC5606j, this.f97648e, this.f97649f, this.f97650g, this.f97651h), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C53887i c53887i, C46467d<D> c46467d, C46466c0 c46466c0, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f97644h = c53887i;
            this.f97645i = c46467d;
            this.f97646j = c46466c0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = C26711g.this.new e(this.f97644h, this.f97645i, this.f97646j, continuation);
            eVar.f97642f = obj;
            return eVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:41:0x00d6, code lost:
        
            if (aw3.C5608k.m25712y(r3, r7, r14) != r1) goto L43;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x006c  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0081  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 220
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p236fb.C26711g.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fb.g$f */
    public static final class f<D> implements InterfaceC5604i<C46469e<D>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f97660d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC46502u0 f97661e;

        /* renamed from: f */
        public final /* synthetic */ C46466c0 f97662f;

        /* renamed from: g */
        public final /* synthetic */ C26711g f97663g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef f97664h;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fb.g$f$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f97665d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC46502u0 f97666e;

            /* renamed from: f */
            public final /* synthetic */ C46466c0 f97667f;

            /* renamed from: g */
            public final /* synthetic */ C26711g f97668g;

            /* renamed from: h */
            public final /* synthetic */ Ref.ObjectRef f97669h;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.network.http.HttpNetworkTransport$multipleResponses$$inlined$mapNotNull$1$2", m123675f = "HttpNetworkTransport.kt", m123676l = {112}, m123677m = "emit")
            /* renamed from: fb.g$f$a$a, reason: collision with other inner class name */
            public static final class C89690a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f97670d;

                /* renamed from: e */
                public int f97671e;

                public C89690a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f97670d = obj;
                    this.f97671e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, InterfaceC46502u0 interfaceC46502u0, C46466c0 c46466c0, C26711g c26711g, Ref.ObjectRef objectRef) {
                this.f97665d = interfaceC5606j;
                this.f97666e = interfaceC46502u0;
                this.f97667f = c46466c0;
                this.f97668g = c26711g;
                this.f97669h = objectRef;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r12, kotlin.coroutines.Continuation r13) {
                /*
                    r11 = this;
                    boolean r0 = r13 instanceof p236fb.C26711g.f.a.C89690a
                    if (r0 == 0) goto L13
                    r0 = r13
                    fb.g$f$a$a r0 = (p236fb.C26711g.f.a.C89690a) r0
                    int r1 = r0.f97671e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f97671e = r1
                    goto L18
                L13:
                    fb.g$f$a$a r0 = new fb.g$f$a$a
                    r0.<init>(r13)
                L18:
                    java.lang.Object r13 = r0.f97670d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f97671e
                    r3 = 1
                    if (r2 == 0) goto L32
                    if (r2 != r3) goto L2a
                    kotlin.ResultKt.m122984b(r13)
                    goto La5
                L2a:
                    java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                    java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                    r11.<init>(r12)
                    throw r11
                L32:
                    kotlin.ResultKt.m122984b(r13)
                    aw3.j r13 = r11.f97665d
                    okio.BufferedSource r12 = (okio.BufferedSource) r12
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r11.f97669h
                    T r4 = r2.f160328d
                    if (r4 != 0) goto L46
                    cb.c r4 = new cb.c
                    r4.<init>()
                    r2.f160328d = r4
                L46:
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r11.f97669h
                    T r2 = r2.f160328d
                    kotlin.jvm.internal.Intrinsics.m123812g(r2)
                    cb.c r2 = (p059cb.C7814c) r2
                    java.util.Map r12 = r2.m32235g(r12)
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r11.f97669h
                    T r2 = r2.f160328d
                    kotlin.jvm.internal.Intrinsics.m123812g(r2)
                    cb.c r2 = (p059cb.C7814c) r2
                    java.util.Set r8 = r2.m32231c()
                    kotlin.jvm.internal.Ref$ObjectRef r2 = r11.f97669h
                    T r2 = r2.f160328d
                    kotlin.jvm.internal.Intrinsics.m123812g(r2)
                    cb.c r2 = (p059cb.C7814c) r2
                    boolean r2 = r2.getHasNext()
                    r2 = r2 ^ r3
                    kotlin.jvm.internal.Ref$ObjectRef r4 = r11.f97669h
                    T r4 = r4.f160328d
                    kotlin.jvm.internal.Intrinsics.m123812g(r4)
                    cb.c r4 = (p059cb.C7814c) r4
                    boolean r4 = r4.getIsEmptyPayload()
                    if (r4 == 0) goto L7f
                    r11 = 0
                    goto L9a
                L7f:
                    qa.f r4 = qa.C62139a.m193570b(r12)
                    ma.u0 r5 = r11.f97666e
                    ma.c0 r7 = r11.f97667f
                    r9 = 2
                    r10 = 0
                    r6 = 0
                    ma.e r11 = ma.C46504v0.m146512j(r4, r5, r6, r7, r8, r9, r10)
                    ma.e$a r11 = r11.m146409b()
                    ma.e$a r11 = r11.m146416g(r2)
                    ma.e r11 = r11.m146411b()
                L9a:
                    if (r11 == 0) goto La5
                    r0.f97671e = r3
                    java.lang.Object r11 = r13.emit(r11, r0)
                    if (r11 != r1) goto La5
                    return r1
                La5:
                    kotlin.Unit r11 = kotlin.Unit.f159932a
                    return r11
                */
                throw new UnsupportedOperationException("Method not decompiled: p236fb.C26711g.f.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public f(InterfaceC5604i interfaceC5604i, InterfaceC46502u0 interfaceC46502u0, C46466c0 c46466c0, C26711g c26711g, Ref.ObjectRef objectRef) {
            this.f97660d = interfaceC5604i;
            this.f97661e = interfaceC46502u0;
            this.f97662f = c46466c0;
            this.f97663g = c26711g;
            this.f97664h = objectRef;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f97660d.collect(new a(interfaceC5606j, this.f97661e, this.f97662f, this.f97663g, this.f97664h), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: HttpNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "throwable", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.http.HttpNetworkTransport$multipleResponses$2", m123675f = "HttpNetworkTransport.kt", m123676l = {232}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: fb.g$g */
    public static final class g<D> extends SuspendLambda implements Function3<InterfaceC5606j<? super C46469e<D>>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97673d;

        /* renamed from: e */
        public /* synthetic */ Object f97674e;

        /* renamed from: f */
        public /* synthetic */ Object f97675f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC46502u0<D> f97676g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC46502u0<D> interfaceC46502u0, Continuation<? super g> continuation) {
            super(3, continuation);
            this.f97676g = interfaceC46502u0;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            g gVar = new g(this.f97676g, continuation);
            gVar.f97674e = interfaceC5606j;
            gVar.f97675f = th4;
            return gVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f97673d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f97674e;
                Throwable th4 = (Throwable) this.f97675f;
                if (th4 instanceof ApolloException) {
                    InterfaceC46502u0<D> interfaceC46502u0 = this.f97676g;
                    UUID uuidRandomUUID = UUID.randomUUID();
                    Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
                    C46469e c46469eM146411b = new C46469e.a(interfaceC46502u0, uuidRandomUUID).m146414e((ApolloException) th4).m146411b();
                    this.f97674e = null;
                    this.f97673d = 1;
                    if (interfaceC5606j.emit(c46469eM146411b, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    public /* synthetic */ C26711g(InterfaceC53888j interfaceC53888j, InterfaceC26707c interfaceC26707c, List list, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC53888j, interfaceC26707c, list, z14);
    }

    @Override // p206eb.InterfaceC24400b
    @NotNull
    /* renamed from: a */
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> mo72136a(@NotNull C46467d<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        InterfaceC46484l0.b bVarMo146420b = request.getExecutionContext().mo146420b(C46466c0.INSTANCE);
        Intrinsics.m123812g(bVarMo146420b);
        return m79217k(request, this.httpRequestComposer.mo168824a(request), (C46466c0) bVarMo146420b);
    }

    @Override // p206eb.InterfaceC24400b
    public void dispose() {
        Iterator<T> it = this.interceptors.iterator();
        while (it.hasNext()) {
            ((InterfaceC26709e) it.next()).dispose();
        }
        this.engine.close();
    }

    /* renamed from: i */
    public final <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> m79215i(InterfaceC46502u0<D> operation, C53889k httpResponse) throws IOException {
        BufferedSource bufferedSourceM168855a;
        if (this.exposeErrorBody) {
            bufferedSourceM168855a = httpResponse.m168855a();
        } else {
            BufferedSource bufferedSourceM168855a2 = httpResponse.m168855a();
            if (bufferedSourceM168855a2 != null) {
                bufferedSourceM168855a2.close();
            }
            bufferedSourceM168855a = null;
        }
        BufferedSource bufferedSource = bufferedSourceM168855a;
        return C5608k.m25661L(m79216j(operation, new ApolloHttpException(httpResponse.getStatusCode(), httpResponse.m168856b(), bufferedSource, "Http request failed with status code `" + httpResponse.getStatusCode() + "`", null, 16, null)));
    }

    /* renamed from: j */
    public final <D extends InterfaceC46502u0.a> C46469e<D> m79216j(InterfaceC46502u0<D> operation, Throwable throwable) {
        ApolloException apolloNetworkException = throwable instanceof ApolloException ? (ApolloException) throwable : new ApolloNetworkException("Error while reading JSON response", throwable);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        return new C46469e.a(operation, uuidRandomUUID).m146414e(apolloNetworkException).m146416g(true).m146411b();
    }

    @NotNull
    /* renamed from: k */
    public final <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> m79217k(@NotNull C46467d<D> request, @NotNull C53887i httpRequest, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(httpRequest, "httpRequest");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        return C5608k.m25659J(new e(httpRequest, request, customScalarAdapters, null));
    }

    @NotNull
    /* renamed from: l */
    public final List<InterfaceC26709e> m79218l() {
        return this.interceptors;
    }

    /* renamed from: m */
    public final <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> m79219m(InterfaceC46502u0<D> operation, C46466c0 customScalarAdapters, C53889k httpResponse) {
        return C5608k.m25688g(new f(C7818g.m32246e(httpResponse), operation, customScalarAdapters, this, new Ref.ObjectRef()), new g(operation, null));
    }

    /* renamed from: n */
    public final <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> m79220n(InterfaceC46502u0<D> operation, C46466c0 customScalarAdapters, C53889k httpResponse) {
        BufferedSource bufferedSourceM168855a = httpResponse.m168855a();
        Intrinsics.m123812g(bufferedSourceM168855a);
        return C5608k.m25661L(C46504v0.m146512j(C62139a.m193571c(bufferedSourceM168855a), operation, null, customScalarAdapters, null, 2, null).m146409b().m146416g(true).m146411b());
    }

    /* renamed from: o */
    public final <D extends InterfaceC46502u0.a> C46469e<D> m79221o(C46469e<D> c46469e, UUID uuid, C53889k c53889k, long j14) {
        C46469e.a<D> aVarM146417h = c46469e.m146409b().m146417h(uuid);
        if (c53889k != null) {
            aVarM146417h.m146410a(new C26708d(j14, C21455a.m63002a(), c53889k.getStatusCode(), c53889k.m168856b()));
        }
        return aVarM146417h.m146411b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C26711g(InterfaceC53888j interfaceC53888j, InterfaceC26707c interfaceC26707c, List<? extends InterfaceC26709e> list, boolean z14) {
        this.httpRequestComposer = interfaceC53888j;
        this.engine = interfaceC26707c;
        this.interceptors = list;
        this.exposeErrorBody = z14;
        this.engineInterceptor = new c();
    }
}
