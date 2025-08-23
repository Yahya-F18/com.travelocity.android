package gb;

import aw3.C5608k;
import aw3.C5609k0;
import aw3.InterfaceC5595d0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import du3.C23268a;
import gb.AbstractC29220j;
import gb.C29215e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46502u0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p059cb.C7814c;
import p059cb.C7817f;
import p206eb.InterfaceC24400b;
import p285hb.C31666c;
import p285hb.C31668e;
import p285hb.C31670g;
import p285hb.C31671h;
import p285hb.C31672i;
import p285hb.C31673j;
import p285hb.C31675l;
import p285hb.C31676m;
import p285hb.InterfaceC31667d;
import p285hb.InterfaceC31669f;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import zv3.C88751j;
import zv3.EnumC88742a;
import zv3.InterfaceC88748g;

/* compiled from: WebSocketNetworkTransport.kt */
@Metadata(m122959d1 = {"\u0000¹\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0005*\u0001Q\u0018\u00002\u00020\u0001:\u0001-B\u008e\u0001\b\u0002\u0012\u001c\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e\u00129\u0010\u0016\u001a5\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0010¢\u0006\u0004\b\u0017\u0010\u0018J3\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d\"\b\b\u0000\u0010\u001a*\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0018\u0010&\u001a\u00020!2\u0006\u0010%\u001a\u00020$H\u0082@¢\u0006\u0004\b&\u0010'J5\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\b\b\u0000\u0010\u001a*\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+R*\u0010\u0006\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010,R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104RG\u0010\u0016\u001a5\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\u0013\u0012\u00110\f¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000208078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00109R\u001a\u0010>\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010=R\u001a\u0010B\u001a\b\u0012\u0004\u0012\u00020<0?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001d\u0010I\u001a\b\u0012\u0004\u0012\u00020D0C8\u0006¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u0014\u0010M\u001a\u00020J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010P\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006U"}, m122960d2 = {"Lgb/h;", "Leb/b;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "", "serverUrl", "", "Lna/f;", "headers", "Lgb/g;", "webSocketEngine", "", "idleTimeoutMillis", "Lgb/j$a;", "protocolFactory", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "attempt", "", "reopenWhen", "<init>", "(Lkotlin/jvm/functions/Function1;Ljava/util/List;Lgb/g;JLgb/j$a;Lkotlin/jvm/functions/Function3;)V", "Lma/u0$a;", "D", "Lma/d;", ReqResponseLog.KEY_REQUEST, "Law3/i;", "Lma/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/d;)Law3/i;", "", "dispose", "()V", "Lxv3/o0;", "scope", "h", "(Lxv3/o0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/apollographql/apollo/exception/ApolloException;", "apolloException", "g", "(Lma/d;Lcom/apollographql/apollo/exception/ApolloException;)Lma/e;", "Lkotlin/jvm/functions/Function1;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgb/g;", "d", "J", "e", "Lgb/j$a;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function3;", "Lzv3/g;", "Lhb/f;", "Lzv3/g;", C20312i.f69494e, "Law3/d0;", "Lhb/d;", "Law3/d0;", "mutableEvents", "Law3/i0;", "i", "Law3/i0;", Key.EVENTS, "Law3/s0;", "", "j", "Law3/s0;", "getSubscriptionCount", "()Law3/s0;", "subscriptionCount", "Lxv3/k0;", "k", "Lxv3/k0;", "backgroundDispatcher", "l", "Lxv3/o0;", "coroutineScope", "gb/h$i", "m", "Lgb/h$i;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gb.h */
/* loaded from: classes12.dex */
public final class C29218h implements InterfaceC24400b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<Continuation<? super String>, Object> serverUrl;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<HttpHeader> headers;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29217g webSocketEngine;

    /* renamed from: d, reason: from kotlin metadata */
    public final long idleTimeoutMillis;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final AbstractC29220j.a protocolFactory;

    /* renamed from: f, reason: from kotlin metadata */
    public final Function3<Throwable, Long, Continuation<? super Boolean>, Object> reopenWhen;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC88748g<InterfaceC31669f> messages;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5595d0<InterfaceC31667d> mutableEvents;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5605i0<InterfaceC31667d> events;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<Integer> subscriptionCount;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 backgroundDispatcher;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final i listener;

    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$1", m123675f = "WebSocketNetworkTransport.kt", m123676l = {94}, m123677m = "invokeSuspend")
    /* renamed from: gb.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108449d;

        /* renamed from: e */
        public /* synthetic */ Object f108450e;

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C29218h.this.new a(continuation);
            aVar.f108450e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108449d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f108450e;
                C29218h c29218h = C29218h.this;
                this.f108449d = 1;
                if (c29218h.m86933h(interfaceC84103o0, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\n\u001a\u00020\u00002\u001e\u0010\u0005\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017JH\u0010\u001f\u001a\u00020\u000029\u0010\u001e\u001a5\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u0018¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#R.\u0010\u0005\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010$R\u001c\u0010(\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010'R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010)R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010*R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010+RI\u0010\u001e\u001a5\b\u0001\u0012\u0004\u0012\u00020\u0019\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\b(\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\t\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010,¨\u0006-"}, m122960d2 = {"Lgb/h$b;", "", "<init>", "()V", "", "serverUrl", "e", "(Ljava/lang/String;)Lgb/h$b;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function1;)Lgb/h$b;", "Lgb/g;", "webSocketEngine", "g", "(Lgb/g;)Lgb/h$b;", "", "idleTimeoutMillis", "b", "(J)Lgb/h$b;", "Lgb/j$a;", "protocolFactory", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lgb/j$a;)Lgb/h$b;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "attempt", "", "reopenWhen", "d", "(Lkotlin/jvm/functions/Function3;)Lgb/h$b;", "Lgb/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgb/h;", "Lkotlin/jvm/functions/Function1;", "", "Lna/f;", "Ljava/util/List;", "headers", "Lgb/g;", "Ljava/lang/Long;", "Lgb/j$a;", "Lkotlin/jvm/functions/Function3;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb.h$b */
    public static final class b {

        /* renamed from: a, reason: from kotlin metadata */
        public Function1<? super Continuation<? super String>, ? extends Object> serverUrl;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public List<HttpHeader> headers = new ArrayList();

        /* renamed from: c, reason: from kotlin metadata */
        public InterfaceC29217g webSocketEngine;

        /* renamed from: d, reason: from kotlin metadata */
        public Long idleTimeoutMillis;

        /* renamed from: e, reason: from kotlin metadata */
        public AbstractC29220j.a protocolFactory;

        /* renamed from: f, reason: from kotlin metadata */
        public Function3<? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> reopenWhen;

        /* compiled from: WebSocketNetworkTransport.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$Builder$serverUrl$1$1", m123675f = "WebSocketNetworkTransport.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: gb.h$b$a */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super String>, Object> {

            /* renamed from: d */
            public int f108458d;

            /* renamed from: e */
            public final /* synthetic */ String f108459e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f108459e = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Continuation<?> continuation) {
                return new a(this.f108459e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f108458d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return this.f108459e;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super String> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        @NotNull
        /* renamed from: a */
        public final C29218h m86934a() {
            Function1<? super Continuation<? super String>, ? extends Object> function1 = this.serverUrl;
            if (function1 == null) {
                throw new IllegalStateException("No serverUrl specified");
            }
            List<HttpHeader> list = this.headers;
            InterfaceC29217g c29214d = this.webSocketEngine;
            if (c29214d == null) {
                c29214d = new C29214d();
            }
            Long l14 = this.idleTimeoutMillis;
            long jLongValue = l14 != null ? l14.longValue() : 60000L;
            AbstractC29220j.a aVar = this.protocolFactory;
            if (aVar == null) {
                aVar = new C29215e.a(0L, null, null, 7, null);
            }
            return new C29218h(function1, list, c29214d, jLongValue, aVar, this.reopenWhen, null);
        }

        @NotNull
        /* renamed from: b */
        public final b m86935b(long idleTimeoutMillis) {
            this.idleTimeoutMillis = Long.valueOf(idleTimeoutMillis);
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final b m86936c(@NotNull AbstractC29220j.a protocolFactory) {
            Intrinsics.checkNotNullParameter(protocolFactory, "protocolFactory");
            this.protocolFactory = protocolFactory;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final b m86937d(Function3<? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> reopenWhen) {
            this.reopenWhen = reopenWhen;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final b m86938e(@NotNull String serverUrl) {
            Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
            this.serverUrl = new a(serverUrl, null);
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final b m86939f(Function1<? super Continuation<? super String>, ? extends Object> serverUrl) {
            this.serverUrl = serverUrl;
            return this;
        }

        @NotNull
        /* renamed from: g */
        public final b m86940g(@NotNull InterfaceC29217g webSocketEngine) {
            Intrinsics.checkNotNullParameter(webSocketEngine, "webSocketEngine");
            this.webSocketEngine = webSocketEngine;
            return this;
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gb.h$c */
    public static final class c implements InterfaceC5604i<InterfaceC31667d> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f108460d;

        /* renamed from: e */
        public final /* synthetic */ C46467d f108461e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: gb.h$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f108462d;

            /* renamed from: e */
            public final /* synthetic */ C46467d f108463e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$execute$$inlined$filter$1$2", m123675f = "WebSocketNetworkTransport.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: gb.h$c$a$a, reason: collision with other inner class name */
            public static final class C89720a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f108464d;

                /* renamed from: e */
                public int f108465e;

                public C89720a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f108464d = obj;
                    this.f108465e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C46467d c46467d) {
                this.f108462d = interfaceC5606j;
                this.f108463e = c46467d;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof gb.C29218h.c.a.C89720a
                    if (r0 == 0) goto L13
                    r0 = r7
                    gb.h$c$a$a r0 = (gb.C29218h.c.a.C89720a) r0
                    int r1 = r0.f108465e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f108465e = r1
                    goto L18
                L13:
                    gb.h$c$a$a r0 = new gb.h$c$a$a
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.f108464d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f108465e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r7)
                    goto L5c
                L29:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L31:
                    kotlin.ResultKt.m122984b(r7)
                    aw3.j r7 = r5.f108462d
                    r2 = r6
                    hb.d r2 = (p285hb.InterfaceC31667d) r2
                    java.lang.String r4 = r2.getId()
                    ma.d r5 = r5.f108463e
                    java.util.UUID r5 = r5.getRequestUuid()
                    java.lang.String r5 = r5.toString()
                    boolean r5 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
                    if (r5 != 0) goto L53
                    java.lang.String r5 = r2.getId()
                    if (r5 != 0) goto L5c
                L53:
                    r0.f108465e = r3
                    java.lang.Object r5 = r7.emit(r6, r0)
                    if (r5 != r1) goto L5c
                    return r1
                L5c:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: gb.C29218h.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(InterfaceC5604i interfaceC5604i, C46467d c46467d) {
            this.f108460d = interfaceC5604i;
            this.f108461e = c46467d;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super InterfaceC31667d> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f108460d.collect(new a(interfaceC5606j, this.f108461e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gb.h$d */
    public static final class d<D> implements InterfaceC5604i<C46469e<D>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f108467d;

        /* renamed from: e */
        public final /* synthetic */ C7814c f108468e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: gb.h$d$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f108469d;

            /* renamed from: e */
            public final /* synthetic */ C7814c f108470e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$execute$$inlined$filterNot$1$2", m123675f = "WebSocketNetworkTransport.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: gb.h$d$a$a, reason: collision with other inner class name */
            public static final class C89721a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f108471d;

                /* renamed from: e */
                public int f108472e;

                public C89721a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f108471d = obj;
                    this.f108472e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C7814c c7814c) {
                this.f108469d = interfaceC5606j;
                this.f108470e = c7814c;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                /*
                    r4 = this;
                    boolean r0 = r6 instanceof gb.C29218h.d.a.C89721a
                    if (r0 == 0) goto L13
                    r0 = r6
                    gb.h$d$a$a r0 = (gb.C29218h.d.a.C89721a) r0
                    int r1 = r0.f108472e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f108472e = r1
                    goto L18
                L13:
                    gb.h$d$a$a r0 = new gb.h$d$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f108471d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f108472e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L4a
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r6 = r4.f108469d
                    r2 = r5
                    ma.e r2 = (ma.C46469e) r2
                    cb.c r4 = r4.f108470e
                    boolean r4 = r4.getIsEmptyPayload()
                    if (r4 != 0) goto L4a
                    r0.f108472e = r3
                    java.lang.Object r4 = r6.emit(r5, r0)
                    if (r4 != r1) goto L4a
                    return r1
                L4a:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: gb.C29218h.d.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public d(InterfaceC5604i interfaceC5604i, C7814c c7814c) {
            this.f108467d = interfaceC5604i;
            this.f108468e = c7814c;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f108467d.collect(new a(interfaceC5606j, this.f108468e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gb.h$e */
    public static final class e<D> implements InterfaceC5604i<C46469e<D>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f108474d;

        /* renamed from: e */
        public final /* synthetic */ C46467d f108475e;

        /* renamed from: f */
        public final /* synthetic */ C7814c f108476f;

        /* renamed from: g */
        public final /* synthetic */ C29218h f108477g;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: gb.h$e$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f108478d;

            /* renamed from: e */
            public final /* synthetic */ C46467d f108479e;

            /* renamed from: f */
            public final /* synthetic */ C7814c f108480f;

            /* renamed from: g */
            public final /* synthetic */ C29218h f108481g;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$execute$$inlined$map$1$2", m123675f = "WebSocketNetworkTransport.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: gb.h$e$a$a, reason: collision with other inner class name */
            public static final class C89722a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f108482d;

                /* renamed from: e */
                public int f108483e;

                public C89722a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f108482d = obj;
                    this.f108483e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C46467d c46467d, C7814c c7814c, C29218h c29218h) {
                this.f108478d = interfaceC5606j;
                this.f108479e = c46467d;
                this.f108480f = c7814c;
                this.f108481g = c29218h;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
                /*
                    Method dump skipped, instructions count: 300
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: gb.C29218h.e.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public e(InterfaceC5604i interfaceC5604i, C46467d c46467d, C7814c c7814c, C29218h c29218h) {
            this.f108474d = interfaceC5604i;
            this.f108475e = c46467d;
            this.f108476f = c7814c;
            this.f108477g = c29218h;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f108474d.collect(new a(interfaceC5606j, this.f108475e, this.f108476f, this.f108477g), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Law3/j;", "Lhb/d;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$execute$1", m123675f = "WebSocketNetworkTransport.kt", m123676l = {269}, m123677m = "invokeSuspend")
    /* renamed from: gb.h$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC5606j<? super InterfaceC31667d>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108485d;

        /* renamed from: f */
        public final /* synthetic */ C46467d<D> f108487f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C46467d<D> c46467d, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f108487f = c46467d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C29218h.this.new f(this.f108487f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super InterfaceC31667d> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108485d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = C29218h.this.messages;
                C31675l c31675l = new C31675l(this.f108487f);
                this.f108485d = 1;
                if (interfaceC88748g.mo136340t(c31675l, this) == objM68194g) {
                    return objM68194g;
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

    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Lhb/d;", "it", "", "<anonymous>", "(Law3/j;Lhb/d;)Z"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$execute$3", m123675f = "WebSocketNetworkTransport.kt", m123676l = {284, 297}, m123677m = "invokeSuspend")
    /* renamed from: gb.h$g */
    public static final class g extends SuspendLambda implements Function3<InterfaceC5606j<? super InterfaceC31667d>, InterfaceC31667d, Continuation<? super Boolean>, Object> {

        /* renamed from: d */
        public int f108488d;

        /* renamed from: e */
        public /* synthetic */ Object f108489e;

        /* renamed from: f */
        public /* synthetic */ Object f108490f;

        /* renamed from: g */
        public final /* synthetic */ C46467d<D> f108491g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C46467d<D> c46467d, Continuation<? super g> continuation) {
            super(3, continuation);
            this.f108491g = c46467d;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0041, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        
            if (r8.emit(r1, r7) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f108488d
                r2 = 2
                r3 = 0
                r4 = 1
                if (r1 == 0) goto L1f
                if (r1 == r4) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r8)
                goto L76
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                kotlin.ResultKt.m122984b(r8)
                goto L83
            L1f:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = r7.f108489e
                aw3.j r8 = (aw3.InterfaceC5606j) r8
                java.lang.Object r1 = r7.f108490f
                hb.d r1 = (p285hb.InterfaceC31667d) r1
                boolean r5 = r1 instanceof p285hb.C31671h
                if (r5 == 0) goto L2f
                goto L83
            L2f:
                boolean r5 = r1 instanceof p285hb.C31665b
                if (r5 == 0) goto L34
                goto L83
            L34:
                boolean r5 = r1 instanceof p285hb.C31670g
                r6 = 0
                if (r5 == 0) goto L44
                r7.f108489e = r6
                r7.f108488d = r4
                java.lang.Object r7 = r8.emit(r1, r7)
                if (r7 != r0) goto L83
                goto L82
            L44:
                boolean r3 = r1 instanceof p285hb.C31668e
                if (r3 == 0) goto L78
                ma.d<D> r7 = r7.f108491g
                ma.u0 r7 = r7.m146376g()
                java.lang.String r7 = r7.name()
                hb.e r1 = (p285hb.C31668e) r1
                java.util.Map r8 = r1.m94077a()
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r1 = "Received general error while executing operation "
                r0.append(r1)
                r0.append(r7)
                java.lang.String r7 = ": "
                r0.append(r7)
                r0.append(r8)
                java.lang.String r7 = r0.toString()
                java.io.PrintStream r8 = java.lang.System.out
                r8.println(r7)
            L76:
                r3 = r4
                goto L83
            L78:
                r7.f108489e = r6
                r7.f108488d = r2
                java.lang.Object r7 = r8.emit(r1, r7)
                if (r7 != r0) goto L76
            L82:
                return r0
            L83:
                java.lang.Boolean r7 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: gb.C29218h.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC5606j<? super InterfaceC31667d> interfaceC5606j, InterfaceC31667d interfaceC31667d, Continuation<? super Boolean> continuation) {
            g gVar = new g(this.f108491g, continuation);
            gVar.f108489e = interfaceC5606j;
            gVar.f108490f = interfaceC31667d;
            return gVar.invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"Lma/u0$a;", "D", "Law3/j;", "Lma/e;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$execute$6", m123675f = "WebSocketNetworkTransport.kt", m123676l = {334}, m123677m = "invokeSuspend")
    /* renamed from: gb.h$h */
    public static final class h<D> extends SuspendLambda implements Function3<InterfaceC5606j<? super C46469e<D>>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108492d;

        /* renamed from: f */
        public final /* synthetic */ C46467d<D> f108494f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C46467d<D> c46467d, Continuation<? super h> continuation) {
            super(3, continuation);
            this.f108494f = c46467d;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return C29218h.this.new h(this.f108494f, continuation).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108492d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC88748g interfaceC88748g = C29218h.this.messages;
                C31676m c31676m = new C31676m(this.f108494f);
                this.f108492d = 1;
                if (interfaceC88748g.mo136340t(c31676m, this) == objM68194g) {
                    return objM68194g;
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

    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ'\u0010\r\u001a\u00020\u00072\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"gb/h$i", "Lgb/j$b;", "", "id", "", "", "payload", "", "d", "(Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)V", "b", "(Ljava/util/Map;)V", "", "cause", "e", "(Ljava/lang/Throwable;)V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gb.h$i */
    public static final class i implements AbstractC29220j.b {
        public i() {
        }

        @Override // gb.AbstractC29220j.b
        /* renamed from: a */
        public void mo86942a(String id4, Map<String, ? extends Object> payload) {
            Intrinsics.checkNotNullParameter(id4, "id");
            C29218h.this.messages.mo136338j(new C31672i(id4, payload));
        }

        @Override // gb.AbstractC29220j.b
        /* renamed from: b */
        public void mo86943b(Map<String, ? extends Object> payload) {
            C29218h.this.messages.mo136338j(new C31668e(payload));
        }

        @Override // gb.AbstractC29220j.b
        /* renamed from: c */
        public void mo86944c(String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            C29218h.this.messages.mo136338j(new C31671h(id4));
        }

        @Override // gb.AbstractC29220j.b
        /* renamed from: d */
        public void mo86945d(String id4, Map<String, ? extends Object> payload) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(payload, "payload");
            C29218h.this.messages.mo136338j(new C31673j(id4, payload));
        }

        @Override // gb.AbstractC29220j.b
        /* renamed from: e */
        public void mo86946e(Throwable cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            C29218h.this.messages.mo136338j(new C31670g(cause));
        }
    }

    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport", m123675f = "WebSocketNetworkTransport.kt", m123676l = {149, 154, 156, 191, 190, 200, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED, 214, 241}, m123677m = "supervise")
    /* renamed from: gb.h$j */
    public static final class j extends ContinuationImpl {

        /* renamed from: d */
        public Object f108496d;

        /* renamed from: e */
        public Object f108497e;

        /* renamed from: f */
        public Object f108498f;

        /* renamed from: g */
        public Object f108499g;

        /* renamed from: h */
        public Object f108500h;

        /* renamed from: i */
        public Object f108501i;

        /* renamed from: j */
        public Object f108502j;

        /* renamed from: k */
        public Object f108503k;

        /* renamed from: l */
        public long f108504l;

        /* renamed from: m */
        public /* synthetic */ Object f108505m;

        /* renamed from: o */
        public int f108507o;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f108505m = obj;
            this.f108507o |= Integer.MIN_VALUE;
            return C29218h.this.m86933h(null, this);
        }
    }

    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$supervise$3", m123675f = "WebSocketNetworkTransport.kt", m123676l = {225}, m123677m = "invokeSuspend")
    /* renamed from: gb.h$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108508d;

        /* renamed from: e */
        public final /* synthetic */ Ref.ObjectRef<AbstractC29220j> f108509e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Ref.ObjectRef<AbstractC29220j> objectRef, Continuation<? super k> continuation) {
            super(2, continuation);
            this.f108509e = objectRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(this.f108509e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108508d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                AbstractC29220j abstractC29220j = this.f108509e.f160328d;
                Intrinsics.m123812g(abstractC29220j);
                this.f108508d = 1;
                if (abstractC29220j.m86952f(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: WebSocketNetworkTransport.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.network.ws.WebSocketNetworkTransport$supervise$4", m123675f = "WebSocketNetworkTransport.kt", m123676l = {251}, m123677m = "invokeSuspend")
    /* renamed from: gb.h$l */
    public static final class l extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f108510d;

        /* renamed from: f */
        public final /* synthetic */ Ref.ObjectRef<AbstractC29220j> f108512f;

        /* renamed from: g */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC84046b2> f108513g;

        /* renamed from: h */
        public final /* synthetic */ Ref.ObjectRef<InterfaceC84046b2> f108514h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Ref.ObjectRef<AbstractC29220j> objectRef, Ref.ObjectRef<InterfaceC84046b2> objectRef2, Ref.ObjectRef<InterfaceC84046b2> objectRef3, Continuation<? super l> continuation) {
            super(2, continuation);
            this.f108512f = objectRef;
            this.f108513g = objectRef2;
            this.f108514h = objectRef3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C29218h.this.new l(this.f108512f, this.f108513g, this.f108514h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f108510d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                long j14 = C29218h.this.idleTimeoutMillis;
                this.f108510d = 1;
                if (C84143y0.m264760b(j14, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C29218h.m86931i(this.f108512f, this.f108513g, this.f108514h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((l) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C29218h(Function1 function1, List list, InterfaceC29217g interfaceC29217g, long j14, AbstractC29220j.a aVar, Function3 function3, DefaultConstructorMarker defaultConstructorMarker) {
        this(function1, list, interfaceC29217g, j14, aVar, function3);
    }

    /* renamed from: i */
    public static final void m86931i(Ref.ObjectRef<AbstractC29220j> objectRef, Ref.ObjectRef<InterfaceC84046b2> objectRef2, Ref.ObjectRef<InterfaceC84046b2> objectRef3) {
        AbstractC29220j abstractC29220j = objectRef.f160328d;
        if (abstractC29220j != null) {
            abstractC29220j.m86949a();
        }
        objectRef.f160328d = null;
        InterfaceC84046b2 interfaceC84046b2 = objectRef2.f160328d;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        objectRef2.f160328d = null;
        InterfaceC84046b2 interfaceC84046b22 = objectRef3.f160328d;
        if (interfaceC84046b22 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b22, null, 1, null);
        }
        objectRef3.f160328d = null;
    }

    @Override // p206eb.InterfaceC24400b
    @NotNull
    /* renamed from: a */
    public <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> mo72136a(@NotNull C46467d<D> request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C7814c c7814c = new C7814c();
        return C5608k.m25668S(new d(new e(C7817f.m32241a(new c(C5608k.m25672W(this.events, new f(request, null)), request), new g(request, null)), request, c7814c, this), c7814c), new h(request, null));
    }

    @Override // p206eb.InterfaceC24400b
    public void dispose() {
        this.messages.mo136338j(C31666c.f119089a);
    }

    /* renamed from: g */
    public final <D extends InterfaceC46502u0.a> C46469e<D> m86932g(C46467d<D> request, ApolloException apolloException) {
        return new C46469e.a(request.m146376g(), request.getRequestUuid()).m146414e(apolloException).m146416g(true).m146411b();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:86|(1:172)|87|88|(3:95|(3:98|(5:177|100|104|105|(6:108|162|109|110|168|111))(1:178)|96)|176)(1:92)|101|102|170|103|104|105|(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:108|162|109|110|168|111) */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x03b4, code lost:
    
        if (r0.mo86921b(r1) != r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x03db, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x03dc, code lost:
    
        r2 = r4;
        r4 = r12;
        r12 = r13;
        r13 = r14;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x041a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x041b, code lost:
    
        r3 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0328, code lost:
    
        r2 = r11;
        r10 = r12;
        r11 = r13;
        r12 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:90:0x031d, B:95:0x032e], limit reached: 171 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0406  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x047e  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0338 A[Catch: Exception -> 0x0327, TryCatch #7 {Exception -> 0x0327, blocks: (B:87:0x0311, B:90:0x031d, B:101:0x034d, B:95:0x032e, B:96:0x0332, B:98:0x0338, B:100:0x0348), top: B:172:0x0311 }] */
    /* JADX WARN: Type inference failed for: r0v34, types: [T, xv3.b2] */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, gb.j, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v88, types: [T, xv3.b2] */
    /* JADX WARN: Type inference failed for: r10v12, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v23, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v55, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v13, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.util.Map] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:144:0x04c5 -> B:145:0x04cc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:147:0x04d6 -> B:146:0x04d3). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x027d -> B:36:0x01cc). Please report as a decompilation issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m86933h(xv3.InterfaceC84103o0 r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) {
        /*
            Method dump skipped, instructions count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gb.C29218h.m86933h(xv3.o0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C29218h(Function1<? super Continuation<? super String>, ? extends Object> function1, List<HttpHeader> list, InterfaceC29217g interfaceC29217g, long j14, AbstractC29220j.a aVar, Function3<? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> function3) {
        this.serverUrl = function1;
        this.headers = list;
        this.webSocketEngine = interfaceC29217g;
        this.idleTimeoutMillis = j14;
        this.protocolFactory = aVar;
        this.reopenWhen = function3;
        this.messages = C88751j.m278926b(Integer.MAX_VALUE, null, null, 6, null);
        InterfaceC5595d0<InterfaceC31667d> interfaceC5595d0M25714a = C5609k0.m25714a(0, Integer.MAX_VALUE, EnumC88742a.f367004d);
        this.mutableEvents = interfaceC5595d0M25714a;
        this.events = C5608k.m25676a(interfaceC5595d0M25714a);
        this.subscriptionCount = interfaceC5595d0M25714a.m25602i();
        AbstractC84087k0 abstractC84087k0M264627C0 = AbstractC84087k0.m264627C0(C84060e1.m264494a(), 1, null, 2, null);
        this.backgroundDispatcher = abstractC84087k0M264627C0;
        InterfaceC84103o0 interfaceC84103o0M264714a = C84107p0.m264714a(abstractC84087k0M264627C0);
        this.coroutineScope = interfaceC84103o0M264714a;
        C84086k.m264625d(interfaceC84103o0M264714a, null, null, new a(null), 3, null);
        this.listener = new i();
    }
}
