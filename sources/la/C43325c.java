package la;

import aw3.C5608k;
import aw3.C5618p;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import bb.C6284c;
import bb.C6285d;
import bb.C6287f;
import bb.C6289h;
import bb.InterfaceC6282a;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import gb.AbstractC29220j;
import gb.C29218h;
import gb.InterfaceC29217g;
import io.ably.lib.transport.Defaults;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43325c;
import ma.C46466c0;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46484l0;
import ma.InterfaceC46492p0;
import ma.InterfaceC46494q0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46510y0;
import na.EnumC53886h;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p059cb.C7816e;
import p059cb.InterfaceC7813b;
import p206eb.InterfaceC24400b;
import p236fb.C26711g;
import p236fb.InterfaceC26707c;
import p236fb.InterfaceC26709e;
import xv3.AbstractC84087k0;
import xv3.C84060e1;
import xv3.C84078i;
import xv3.C84107p0;
import xv3.InterfaceC84103o0;
import zv3.InterfaceC88761t;

/* compiled from: ApolloClient.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00122\u00020\u00012\u00060\u0002j\u0002`\u0003:\u0002bcB\u0011\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\b\b\u0000\u0010\t*\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J;\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001c\"\b\b\u0000\u0010\t*\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b\u001e\u0010\u001fJ;\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001d0\u001c\"\b\b\u0000\u0010\t*\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0000¢\u0006\u0004\b \u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010.\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b,\u0010(\u001a\u0004\b-\u0010*R\u001d\u00105\u001a\b\u0012\u0004\u0012\u0002000/8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0017\u0010;\u001a\u0002068\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R&\u0010?\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0018\u0012\u0004\u0012\u00020\u001a\u0018\u00010<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010B\u001a\u0004\u0018\u0001008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010E\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020F0/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u001a\u0010L\u001a\u00020H8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\b,\u0010KR\u001c\u0010Q\u001a\u0004\u0018\u00010M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bC\u0010PR\"\u0010T\u001a\n\u0012\u0004\u0012\u00020R\u0018\u00010/8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bS\u00102\u001a\u0004\b1\u00104R\u001c\u0010X\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010D\u001a\u0004\bV\u0010WR\u001c\u0010Z\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bV\u0010D\u001a\u0004\bY\u0010WR\u001c\u0010[\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bY\u0010D\u001a\u0004\b'\u0010WR\u001c\u0010]\u001a\u0004\u0018\u00010\u001a8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010D\u001a\u0004\b#\u0010WR\u0014\u0010a\u001a\u00020^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006d"}, m122960d2 = {"Lla/c;", "", "Ljava/io/Closeable;", "Lokio/Closeable;", "Lla/c$a;", "builder", "<init>", "(Lla/c$a;)V", "Lma/y0$a;", "D", "Lma/y0;", "query", "Lla/a;", "x", "(Lma/y0;)Lla/a;", "Lma/q0$a;", "Lma/q0;", "mutation", Defaults.ABLY_VERSION_PARAM, "(Lma/q0;)Lla/a;", "", "close", "()V", "Lma/u0$a;", "Lma/d;", "apolloRequest", "", "throwing", "Law3/i;", "Lma/e;", "d", "(Lma/d;Z)Law3/i;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lla/c$a;", "Lla/f;", "e", "Lla/f;", "concurrencyInfo", "Leb/b;", PhoneLaunchActivity.TAG, "Leb/b;", "getNetworkTransport", "()Leb/b;", "networkTransport", "g", "getSubscriptionNetworkTransport", "subscriptionNetworkTransport", "", "Lbb/a;", "h", "Ljava/util/List;", "m", "()Ljava/util/List;", "interceptors", "Lma/c0;", "i", "Lma/c0;", "getCustomScalarAdapters", "()Lma/c0;", "customScalarAdapters", "Lkotlin/Function1;", "j", "Lkotlin/jvm/functions/Function1;", "retryOnError", "k", "Lbb/a;", "retryOnErrorInterceptor", "l", "Ljava/lang/Boolean;", "failFastIfOffline", "Lcb/b;", "listeners", "Lma/l0;", "n", "Lma/l0;", "()Lma/l0;", "executionContext", "Lna/h;", "o", "Lna/h;", "()Lna/h;", "httpMethod", "Lna/f;", "p", "httpHeaders", "q", "r", "()Ljava/lang/Boolean;", "sendApqExtensions", "s", "sendDocument", "enableAutoPersistedQueries", "t", "canBeBatched", "Lbb/f;", "u", "Lbb/f;", "networkInterceptor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: la.c */
/* loaded from: classes12.dex */
public final class C43325c implements Closeable {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final a builder;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C43328f concurrencyInfo;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24400b networkTransport;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC24400b subscriptionNetworkTransport;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC6282a> interceptors;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C46466c0 customScalarAdapters;

    /* renamed from: j, reason: from kotlin metadata */
    public final Function1<C46467d<?>, Boolean> retryOnError;

    /* renamed from: k, reason: from kotlin metadata */
    public final InterfaceC6282a retryOnErrorInterceptor;

    /* renamed from: l, reason: from kotlin metadata */
    public final Boolean failFastIfOffline;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final List<InterfaceC7813b> listeners;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46484l0 executionContext;

    /* renamed from: o, reason: from kotlin metadata */
    public final EnumC53886h httpMethod;

    /* renamed from: p, reason: from kotlin metadata */
    public final List<HttpHeader> httpHeaders;

    /* renamed from: q, reason: from kotlin metadata */
    public final Boolean sendApqExtensions;

    /* renamed from: r, reason: from kotlin metadata */
    public final Boolean sendDocument;

    /* renamed from: s, reason: from kotlin metadata */
    public final Boolean enableAutoPersistedQueries;

    /* renamed from: t, reason: from kotlin metadata */
    public final Boolean canBeBatched;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C6287f networkInterceptor;

    /* compiled from: ApolloClient.kt */
    @Metadata(m122959d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\bC\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\u00020\u00002\u0018\u0010\n\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0018\u001a\u00020\u00002\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001b\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0007J\u0019\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0007J\u0019\u0010\u001f\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001f\u0010\u0007J\u0019\u0010!\u001a\u00020\u00002\b\u0010 \u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b!\u0010\u0007J\u0015\u0010$\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00002\b\u0010&\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b'\u0010%J\u0017\u0010*\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010(¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b-\u0010\u0007J\u001b\u00100\u001a\u00020\u00002\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u0015¢\u0006\u0004\b0\u0010\u0019J\u0015\u00102\u001a\u00020\u00002\u0006\u00101\u001a\u00020.¢\u0006\u0004\b2\u00103J\u0017\u00105\u001a\u00020\u00002\b\u00104\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b5\u0010%J-\u00108\u001a\u00020\u00002\u001e\u00104\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"06\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u00010\b¢\u0006\u0004\b8\u0010\fJ\u0017\u0010;\u001a\u00020\u00002\b\u0010:\u001a\u0004\u0018\u000109¢\u0006\u0004\b;\u0010<J\u0017\u0010?\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010=¢\u0006\u0004\b?\u0010@J\u0017\u0010C\u001a\u00020\u00002\b\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bC\u0010DJH\u0010K\u001a\u00020\u000029\u0010J\u001a5\b\u0001\u0012\u0004\u0012\u00020F\u0012\u0013\u0012\u001109¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000406\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u00010E¢\u0006\u0004\bK\u0010LJ\u0017\u0010O\u001a\u00020\u00002\b\u0010N\u001a\u0004\u0018\u00010M¢\u0006\u0004\bO\u0010PJ\u0017\u0010R\u001a\u00020\u00002\b\u0010Q\u001a\u0004\u0018\u00010M¢\u0006\u0004\bR\u0010PJ\u0015\u0010U\u001a\u00020\u00002\u0006\u0010T\u001a\u00020S¢\u0006\u0004\bU\u0010VJ\u001d\u0010Y\u001a\u00020\u00002\f\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u0015H\u0007¢\u0006\u0004\bY\u0010\u0019J\u0015\u0010[\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\r¢\u0006\u0004\b[\u0010\u0010J\u0015\u0010\\\u001a\u00020\u00002\u0006\u0010Z\u001a\u00020\r¢\u0006\u0004\b\\\u0010\u0010J\u001d\u0010^\u001a\u00020\u00002\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\r0\u0015H\u0007¢\u0006\u0004\b^\u0010\u0019J\u001b\u0010_\u001a\u00020\u00002\f\u0010]\u001a\b\u0012\u0004\u0012\u00020\r0\u0015¢\u0006\u0004\b_\u0010\u0019J\u0017\u0010b\u001a\u00020\u00002\b\u0010a\u001a\u0004\u0018\u00010`¢\u0006\u0004\bb\u0010cJ\u0017\u0010f\u001a\u00020\u00002\u0006\u0010e\u001a\u00020dH\u0016¢\u0006\u0004\bf\u0010gJ\u0015\u0010h\u001a\u00020\u00002\u0006\u0010e\u001a\u00020d¢\u0006\u0004\bh\u0010gJ-\u0010l\u001a\u00020\u00002\b\b\u0002\u0010i\u001a\u00020\u00112\b\b\u0002\u0010j\u001a\u00020\u00112\b\b\u0002\u0010k\u001a\u00020\u0004H\u0007¢\u0006\u0004\bl\u0010mJ\r\u0010o\u001a\u00020n¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\u0000¢\u0006\u0004\bq\u0010rR\u0014\u0010v\u001a\u00020s8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bt\u0010uR\u001a\u0010z\u001a\b\u0012\u0004\u0012\u00020\r0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bx\u0010yR\u001d\u0010]\u001a\b\u0012\u0004\u0012\u00020\r0\u00158\u0006¢\u0006\f\n\u0004\bf\u0010y\u001a\u0004\b{\u0010|R\u001a\u0010}\u001a\b\u0012\u0004\u0012\u00020.0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010yR\u001d\u0010/\u001a\b\u0012\u0004\u0012\u00020.0\u00158\u0006¢\u0006\f\n\u0004\b[\u0010y\u001a\u0004\b~\u0010|R\u001a\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020W0w8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010yR!\u0010X\u001a\b\u0012\u0004\u0012\u00020W0\u00158\u0000X\u0080\u0004¢\u0006\r\n\u0004\bl\u0010y\u001a\u0005\b\u0080\u0001\u0010|R)\u0010e\u001a\u00020d2\u0007\u0010\u0081\u0001\u001a\u00020d8\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00118\u0016@RX\u0096\u000e¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R6\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00152\u000f\u0010\u0081\u0001\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00158\u0016@RX\u0096\u000e¢\u0006\r\n\u0004\bo\u0010y\u001a\u0005\b\u008a\u0001\u0010|R,\u0010\u001a\u001a\u0004\u0018\u00010\u00042\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00048\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0005\b!\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R,\u0010\u001c\u001a\u0004\u0018\u00010\u00042\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00048\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0005\bq\u0010\u008b\u0001\u001a\u0006\b\u008e\u0001\u0010\u008d\u0001R,\u0010\u001e\u001a\u0004\u0018\u00010\u00042\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00048\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0005\bU\u0010\u008b\u0001\u001a\u0006\b\u008f\u0001\u0010\u008d\u0001R,\u0010 \u001a\u0004\u0018\u00010\u00042\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00048\u0016@RX\u0096\u000e¢\u0006\u000f\n\u0005\bb\u0010\u008b\u0001\u001a\u0006\b\u0090\u0001\u0010\u008d\u0001R,\u0010N\u001a\u0004\u0018\u00010M2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010M8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b\u001f\u0010\u0091\u0001\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R,\u0010Q\u001a\u0004\u0018\u00010M2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010M8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\bh\u0010\u0091\u0001\u001a\u0006\b\u0094\u0001\u0010\u0093\u0001R,\u0010a\u001a\u0004\u0018\u00010`2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010`8\u0006@BX\u0086\u000e¢\u0006\u000f\n\u0005\b\u0006\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R-\u0010&\u001a\u0004\u0018\u00010\"2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\"8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0090\u0001\u0010\u0098\u0001\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R-\u0010)\u001a\u0004\u0018\u00010(2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010(8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u009c\u0001\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R-\u00104\u001a\u0004\u0018\u00010\"2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\"8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0098\u0001\u001a\u0006\b\u009f\u0001\u0010\u009a\u0001R-\u0010:\u001a\u0004\u0018\u0001092\t\u0010\u0081\u0001\u001a\u0004\u0018\u0001098\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010 \u0001\u001a\u0006\b¡\u0001\u0010¢\u0001R-\u0010>\u001a\u0004\u0018\u00010=2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010=8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u0084\u0001\u0010£\u0001\u001a\u0006\b¤\u0001\u0010¥\u0001R-\u0010,\u001a\u0004\u0018\u00010\u00042\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b¦\u0001\u0010\u008b\u0001\u001a\u0006\b§\u0001\u0010\u008d\u0001R-\u0010B\u001a\u0004\u0018\u00010A2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010A8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u009d\u0001\u0010¨\u0001\u001a\u0006\b©\u0001\u0010ª\u0001R\u008f\u0001\u0010J\u001a5\b\u0001\u0012\u0004\u0012\u00020F\u0012\u0013\u0012\u001109¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000406\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u00010E2:\u0010\u0081\u0001\u001a5\b\u0001\u0012\u0004\u0012\u00020F\u0012\u0013\u0012\u001109¢\u0006\f\bG\u0012\b\bH\u0012\u0004\b\b(I\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000406\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u00010E8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b§\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001RZ\u0010±\u0001\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"06\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u00010\b2\u001f\u0010\u0081\u0001\u001a\u001a\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"06\u0012\u0006\u0012\u0004\u0018\u000107\u0018\u00010\b8\u0006@BX\u0086\u000e¢\u0006\u0010\n\u0006\b\u008a\u0001\u0010®\u0001\u001a\u0006\b¯\u0001\u0010°\u0001RS\u0010\n\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b2\u0019\u0010\u0081\u0001\u001a\u0014\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b8\u0006@BX\u0087\u000e¢\u0006\u0016\n\u0005\b~\u0010®\u0001\u0012\u0005\b³\u0001\u0010\u0003\u001a\u0006\b²\u0001\u0010°\u0001R4\u0010\u000e\u001a\u0004\u0018\u00010\r2\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\r8\u0006@BX\u0087\u000e¢\u0006\u0017\n\u0006\b\u0088\u0001\u0010´\u0001\u0012\u0005\b·\u0001\u0010\u0003\u001a\u0006\bµ\u0001\u0010¶\u0001R4\u0010\u0005\u001a\u0004\u0018\u00010\u00042\t\u0010\u0081\u0001\u001a\u0004\u0018\u00010\u00048\u0006@BX\u0087\u000e¢\u0006\u0017\n\u0006\b\u0099\u0001\u0010\u008b\u0001\u0012\u0005\b¸\u0001\u0010\u0003\u001a\u0006\b¦\u0001\u0010\u008d\u0001R\u0013\u0010T\u001a\u00020S8F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010¹\u0001¨\u0006º\u0001"}, m122960d2 = {"Lla/c$a;", "Lma/p0;", "<init>", "()V", "", "failFastIfOffline", "q", "(Ljava/lang/Boolean;)Lla/c$a;", "Lkotlin/Function1;", "Lma/d;", "retryOnError", "b0", "(Lkotlin/jvm/functions/Function1;)Lla/c$a;", "Lbb/a;", "retryOnErrorInterceptor", "c0", "(Lbb/a;)Lla/c$a;", "Lna/h;", "httpMethod", "V", "(Lna/h;)Lla/c$a;", "", "Lna/f;", "httpHeaders", "T", "(Ljava/util/List;)Lla/c$a;", "sendApqExtensions", "d0", "sendDocument", "e0", "enableAutoPersistedQueries", "o", "canBeBatched", "k", "", "serverUrl", "f0", "(Ljava/lang/String;)Lla/c$a;", "httpServerUrl", "W", "Lfb/c;", "httpEngine", "R", "(Lfb/c;)Lla/c$a;", "httpExposeErrorBody", "S", "Lfb/e;", "httpInterceptors", "U", "httpInterceptor", "d", "(Lfb/e;)Lla/c$a;", "webSocketServerUrl", "k0", "Lkotlin/coroutines/Continuation;", "", "l0", "", "webSocketIdleTimeoutMillis", "i0", "(Ljava/lang/Long;)Lla/c$a;", "Lgb/j$a;", "wsProtocolFactory", "m0", "(Lgb/j$a;)Lla/c$a;", "Lgb/g;", "webSocketEngine", "h0", "(Lgb/g;)Lla/c$a;", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "attempt", "webSocketReopenWhen", "j0", "(Lkotlin/jvm/functions/Function3;)Lla/c$a;", "Leb/b;", "networkTransport", "Z", "(Leb/b;)Lla/c$a;", "subscriptionNetworkTransport", "g0", "Lma/c0;", "customScalarAdapters", "m", "(Lma/c0;)Lla/c$a;", "Lcb/b;", "listeners", "Y", "interceptor", "e", "a0", "interceptors", PhoneLaunchActivity.TAG, "X", "Lxv3/k0;", "dispatcher", "n", "(Lxv3/k0;)Lla/c$a;", "Lma/l0;", "executionContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/l0;)Lla/c$a;", "p", "httpMethodForHashedQueries", "httpMethodForDocumentQueries", "enableByDefault", "g", "(Lna/h;Lna/h;Z)Lla/c$a;", "Lla/c;", "j", "()Lla/c;", "l", "()Lla/c$a;", "Lma/c0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/c0$a;", "_customScalarAdaptersBuilder", "", "b", "Ljava/util/List;", "_interceptors", "D", "()Ljava/util/List;", "_httpInterceptors", "A", "_listeners", "E", "value", "h", "Lma/l0;", Defaults.ABLY_VERSION_PARAM, "()Lma/l0;", "i", "Lna/h;", "B", "()Lna/h;", "z", "Ljava/lang/Boolean;", "I", "()Ljava/lang/Boolean;", "J", "u", "r", "Leb/b;", "F", "()Leb/b;", "K", "Lxv3/k0;", "t", "()Lxv3/k0;", "Ljava/lang/String;", "C", "()Ljava/lang/String;", "s", "Lfb/c;", "x", "()Lfb/c;", "P", "Ljava/lang/Long;", "M", "()Ljava/lang/Long;", "Lgb/j$a;", "Q", "()Lgb/j$a;", "w", "y", "Lgb/g;", "L", "()Lgb/g;", "Lkotlin/jvm/functions/Function3;", "O", "()Lkotlin/jvm/functions/Function3;", "Lkotlin/jvm/functions/Function1;", "N", "()Lkotlin/jvm/functions/Function1;", "webSocketReopenServerUrl", "G", "getRetryOnError$annotations", "Lbb/a;", "H", "()Lbb/a;", "getRetryOnErrorInterceptor$annotations", "getFailFastIfOffline$annotations", "()Lma/c0;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: la.c$a */
    public static final class a implements InterfaceC46492p0<a> {

        /* renamed from: A, reason: from kotlin metadata */
        public Function1<? super C46467d<?>, Boolean> retryOnError;

        /* renamed from: B, reason: from kotlin metadata */
        public InterfaceC6282a retryOnErrorInterceptor;

        /* renamed from: C, reason: from kotlin metadata */
        public Boolean failFastIfOffline;

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C46466c0.a _customScalarAdaptersBuilder = new C46466c0.a();

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC6282a> _interceptors;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC6282a> interceptors;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC26709e> _httpInterceptors;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC26709e> httpInterceptors;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC7813b> _listeners;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final List<InterfaceC7813b> listeners;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public InterfaceC46484l0 executionContext;

        /* renamed from: i, reason: from kotlin metadata */
        public EnumC53886h httpMethod;

        /* renamed from: j, reason: from kotlin metadata */
        public List<HttpHeader> httpHeaders;

        /* renamed from: k, reason: from kotlin metadata */
        public Boolean sendApqExtensions;

        /* renamed from: l, reason: from kotlin metadata */
        public Boolean sendDocument;

        /* renamed from: m, reason: from kotlin metadata */
        public Boolean enableAutoPersistedQueries;

        /* renamed from: n, reason: from kotlin metadata */
        public Boolean canBeBatched;

        /* renamed from: o, reason: from kotlin metadata */
        public InterfaceC24400b networkTransport;

        /* renamed from: p, reason: from kotlin metadata */
        public InterfaceC24400b subscriptionNetworkTransport;

        /* renamed from: q, reason: from kotlin metadata */
        public AbstractC84087k0 dispatcher;

        /* renamed from: r, reason: from kotlin metadata */
        public String httpServerUrl;

        /* renamed from: s, reason: from kotlin metadata */
        public InterfaceC26707c httpEngine;

        /* renamed from: t, reason: from kotlin metadata */
        public String webSocketServerUrl;

        /* renamed from: u, reason: from kotlin metadata */
        public Long webSocketIdleTimeoutMillis;

        /* renamed from: v, reason: from kotlin metadata */
        public AbstractC29220j.a wsProtocolFactory;

        /* renamed from: w, reason: from kotlin metadata */
        public Boolean httpExposeErrorBody;

        /* renamed from: x, reason: from kotlin metadata */
        public InterfaceC29217g webSocketEngine;

        /* renamed from: y, reason: from kotlin metadata */
        public Function3<? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> webSocketReopenWhen;

        /* renamed from: z, reason: from kotlin metadata */
        public Function1<? super Continuation<? super String>, ? extends Object> webSocketReopenServerUrl;

        public a() {
            ArrayList arrayList = new ArrayList();
            this._interceptors = arrayList;
            this.interceptors = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this._httpInterceptors = arrayList2;
            this.httpInterceptors = arrayList2;
            ArrayList arrayList3 = new ArrayList();
            this._listeners = arrayList3;
            this.listeners = arrayList3;
            this.executionContext = InterfaceC46484l0.f186507b;
        }

        /* renamed from: h */
        public static /* synthetic */ a m136659h(a aVar, EnumC53886h enumC53886h, EnumC53886h enumC53886h2, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                enumC53886h = EnumC53886h.f215976d;
            }
            if ((i14 & 2) != 0) {
                enumC53886h2 = EnumC53886h.f215977e;
            }
            if ((i14 & 4) != 0) {
                z14 = true;
            }
            return aVar.m136697g(enumC53886h, enumC53886h2, z14);
        }

        /* renamed from: i */
        public static final boolean m136660i(InterfaceC6282a it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it instanceof C6284c;
        }

        @NotNull
        /* renamed from: A */
        public final List<InterfaceC26709e> m136661A() {
            return this.httpInterceptors;
        }

        /* renamed from: B, reason: from getter */
        public EnumC53886h getHttpMethod() {
            return this.httpMethod;
        }

        /* renamed from: C, reason: from getter */
        public final String getHttpServerUrl() {
            return this.httpServerUrl;
        }

        @NotNull
        /* renamed from: D */
        public final List<InterfaceC6282a> m136664D() {
            return this.interceptors;
        }

        @NotNull
        /* renamed from: E */
        public final List<InterfaceC7813b> m136665E() {
            return this.listeners;
        }

        /* renamed from: F, reason: from getter */
        public final InterfaceC24400b getNetworkTransport() {
            return this.networkTransport;
        }

        /* renamed from: G */
        public final Function1<C46467d<?>, Boolean> m136667G() {
            return this.retryOnError;
        }

        /* renamed from: H, reason: from getter */
        public final InterfaceC6282a getRetryOnErrorInterceptor() {
            return this.retryOnErrorInterceptor;
        }

        /* renamed from: I, reason: from getter */
        public Boolean getSendApqExtensions() {
            return this.sendApqExtensions;
        }

        /* renamed from: J, reason: from getter */
        public Boolean getSendDocument() {
            return this.sendDocument;
        }

        /* renamed from: K, reason: from getter */
        public final InterfaceC24400b getSubscriptionNetworkTransport() {
            return this.subscriptionNetworkTransport;
        }

        /* renamed from: L, reason: from getter */
        public final InterfaceC29217g getWebSocketEngine() {
            return this.webSocketEngine;
        }

        /* renamed from: M, reason: from getter */
        public final Long getWebSocketIdleTimeoutMillis() {
            return this.webSocketIdleTimeoutMillis;
        }

        /* renamed from: N */
        public final Function1<Continuation<? super String>, Object> m136674N() {
            return this.webSocketReopenServerUrl;
        }

        /* renamed from: O */
        public final Function3<Throwable, Long, Continuation<? super Boolean>, Object> m136675O() {
            return this.webSocketReopenWhen;
        }

        /* renamed from: P, reason: from getter */
        public final String getWebSocketServerUrl() {
            return this.webSocketServerUrl;
        }

        /* renamed from: Q, reason: from getter */
        public final AbstractC29220j.a getWsProtocolFactory() {
            return this.wsProtocolFactory;
        }

        @NotNull
        /* renamed from: R */
        public final a m136678R(InterfaceC26707c httpEngine) {
            this.httpEngine = httpEngine;
            return this;
        }

        @NotNull
        /* renamed from: S */
        public final a m136679S(Boolean httpExposeErrorBody) {
            this.httpExposeErrorBody = httpExposeErrorBody;
            return this;
        }

        @NotNull
        /* renamed from: T */
        public a m136680T(List<HttpHeader> httpHeaders) {
            this.httpHeaders = httpHeaders;
            return this;
        }

        @NotNull
        /* renamed from: U */
        public final a m136681U(@NotNull List<? extends InterfaceC26709e> httpInterceptors) {
            Intrinsics.checkNotNullParameter(httpInterceptors, "httpInterceptors");
            this._httpInterceptors.clear();
            this._httpInterceptors.addAll(httpInterceptors);
            return this;
        }

        @NotNull
        /* renamed from: V */
        public a m136682V(EnumC53886h httpMethod) {
            this.httpMethod = httpMethod;
            return this;
        }

        @NotNull
        /* renamed from: W */
        public final a m136683W(String httpServerUrl) {
            this.httpServerUrl = httpServerUrl;
            return this;
        }

        @NotNull
        /* renamed from: X */
        public final a m136684X(@NotNull List<? extends InterfaceC6282a> interceptors) {
            Intrinsics.checkNotNullParameter(interceptors, "interceptors");
            this._interceptors.clear();
            C41068k.m123544E(this._interceptors, interceptors);
            return this;
        }

        @NotNull
        /* renamed from: Y */
        public final a m136685Y(@NotNull List<? extends InterfaceC7813b> listeners) {
            Intrinsics.checkNotNullParameter(listeners, "listeners");
            this._listeners.clear();
            this._listeners.addAll(listeners);
            return this;
        }

        @NotNull
        /* renamed from: Z */
        public final a m136686Z(InterfaceC24400b networkTransport) {
            this.networkTransport = networkTransport;
            return this;
        }

        @NotNull
        /* renamed from: a0 */
        public final a m136687a0(@NotNull InterfaceC6282a interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this._interceptors.remove(interceptor);
            return this;
        }

        @NotNull
        /* renamed from: b0 */
        public final a m136688b0(Function1<? super C46467d<?>, Boolean> retryOnError) {
            this.retryOnError = retryOnError;
            return this;
        }

        @Override // ma.InterfaceC46492p0
        @NotNull
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a mo136633a(@NotNull InterfaceC46484l0 executionContext) {
            Intrinsics.checkNotNullParameter(executionContext, "executionContext");
            this.executionContext = getExecutionContext().mo146421c(executionContext);
            return this;
        }

        @NotNull
        /* renamed from: c0 */
        public final a m136690c0(InterfaceC6282a retryOnErrorInterceptor) {
            this.retryOnErrorInterceptor = retryOnErrorInterceptor;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m136691d(@NotNull InterfaceC26709e httpInterceptor) {
            Intrinsics.checkNotNullParameter(httpInterceptor, "httpInterceptor");
            this._httpInterceptors.add(httpInterceptor);
            return this;
        }

        @NotNull
        /* renamed from: d0 */
        public a m136692d0(Boolean sendApqExtensions) {
            this.sendApqExtensions = sendApqExtensions;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a m136693e(@NotNull InterfaceC6282a interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this._interceptors.add(interceptor);
            return this;
        }

        @NotNull
        /* renamed from: e0 */
        public a m136694e0(Boolean sendDocument) {
            this.sendDocument = sendDocument;
            return this;
        }

        @Deprecated
        @NotNull
        /* renamed from: f */
        public final a m136695f(@NotNull List<? extends InterfaceC6282a> interceptors) {
            Intrinsics.checkNotNullParameter(interceptors, "interceptors");
            C41068k.m123544E(this._interceptors, interceptors);
            return this;
        }

        @NotNull
        /* renamed from: f0 */
        public final a m136696f0(@NotNull String serverUrl) {
            Intrinsics.checkNotNullParameter(serverUrl, "serverUrl");
            this.httpServerUrl = serverUrl;
            return this;
        }

        @JvmOverloads
        @NotNull
        /* renamed from: g */
        public final a m136697g(@NotNull EnumC53886h httpMethodForHashedQueries, @NotNull EnumC53886h httpMethodForDocumentQueries, boolean enableByDefault) {
            Intrinsics.checkNotNullParameter(httpMethodForHashedQueries, "httpMethodForHashedQueries");
            Intrinsics.checkNotNullParameter(httpMethodForDocumentQueries, "httpMethodForDocumentQueries");
            C41068k.m123551L(this._interceptors, new Function1() { // from class: la.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(C43325c.a.m136660i((InterfaceC6282a) obj));
                }
            });
            m136693e(new C6284c(httpMethodForHashedQueries, httpMethodForDocumentQueries));
            m136710o(Boolean.valueOf(enableByDefault));
            return this;
        }

        @NotNull
        /* renamed from: g0 */
        public final a m136698g0(InterfaceC24400b subscriptionNetworkTransport) {
            this.subscriptionNetworkTransport = subscriptionNetworkTransport;
            return this;
        }

        @NotNull
        /* renamed from: h0 */
        public final a m136699h0(InterfaceC29217g webSocketEngine) {
            this.webSocketEngine = webSocketEngine;
            return this;
        }

        @NotNull
        /* renamed from: i0 */
        public final a m136700i0(Long webSocketIdleTimeoutMillis) {
            this.webSocketIdleTimeoutMillis = webSocketIdleTimeoutMillis;
            return this;
        }

        @NotNull
        /* renamed from: j */
        public final C43325c m136701j() {
            return new C43325c(m136705l(), null);
        }

        @NotNull
        /* renamed from: j0 */
        public final a m136702j0(Function3<? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> webSocketReopenWhen) {
            this.webSocketReopenWhen = webSocketReopenWhen;
            return this;
        }

        @NotNull
        /* renamed from: k */
        public a m136703k(Boolean canBeBatched) {
            this.canBeBatched = canBeBatched;
            return this;
        }

        @NotNull
        /* renamed from: k0 */
        public final a m136704k0(String webSocketServerUrl) {
            this.webSocketServerUrl = webSocketServerUrl;
            return this;
        }

        @NotNull
        /* renamed from: l */
        public final a m136705l() {
            return new a().m136707m(this._customScalarAdaptersBuilder.m146364b()).m136684X(this.interceptors).m136709n(this.dispatcher).m136711p(getExecutionContext()).m136682V(getHttpMethod()).m136680T(m136721z()).m136683W(this.httpServerUrl).m136678R(this.httpEngine).m136679S(this.httpExposeErrorBody).m136681U(this.httpInterceptors).m136692d0(getSendApqExtensions()).m136694e0(getSendDocument()).m136710o(getEnableAutoPersistedQueries()).m136703k(getCanBeBatched()).m136686Z(this.networkTransport).m136698g0(this.subscriptionNetworkTransport).m136704k0(this.webSocketServerUrl).m136706l0(this.webSocketReopenServerUrl).m136699h0(this.webSocketEngine).m136702j0(this.webSocketReopenWhen).m136700i0(this.webSocketIdleTimeoutMillis).m136708m0(this.wsProtocolFactory).m136688b0(this.retryOnError).m136690c0(this.retryOnErrorInterceptor).m136712q(this.failFastIfOffline).m136685Y(this.listeners);
        }

        @NotNull
        /* renamed from: l0 */
        public final a m136706l0(Function1<? super Continuation<? super String>, ? extends Object> webSocketServerUrl) {
            this.webSocketReopenServerUrl = webSocketServerUrl;
            return this;
        }

        @NotNull
        /* renamed from: m */
        public final a m136707m(@NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            this._customScalarAdaptersBuilder.m146365c();
            this._customScalarAdaptersBuilder.m146363a(customScalarAdapters);
            return this;
        }

        @NotNull
        /* renamed from: m0 */
        public final a m136708m0(AbstractC29220j.a wsProtocolFactory) {
            this.wsProtocolFactory = wsProtocolFactory;
            return this;
        }

        @NotNull
        /* renamed from: n */
        public final a m136709n(AbstractC84087k0 dispatcher) {
            this.dispatcher = dispatcher;
            return this;
        }

        @NotNull
        /* renamed from: o */
        public a m136710o(Boolean enableAutoPersistedQueries) {
            this.enableAutoPersistedQueries = enableAutoPersistedQueries;
            return this;
        }

        @NotNull
        /* renamed from: p */
        public final a m136711p(@NotNull InterfaceC46484l0 executionContext) {
            Intrinsics.checkNotNullParameter(executionContext, "executionContext");
            this.executionContext = executionContext;
            return this;
        }

        @NotNull
        /* renamed from: q */
        public final a m136712q(Boolean failFastIfOffline) {
            this.failFastIfOffline = failFastIfOffline;
            return this;
        }

        /* renamed from: r, reason: from getter */
        public Boolean getCanBeBatched() {
            return this.canBeBatched;
        }

        @NotNull
        /* renamed from: s */
        public final C46466c0 m136714s() {
            return this._customScalarAdaptersBuilder.m146364b();
        }

        /* renamed from: t, reason: from getter */
        public final AbstractC84087k0 getDispatcher() {
            return this.dispatcher;
        }

        /* renamed from: u, reason: from getter */
        public Boolean getEnableAutoPersistedQueries() {
            return this.enableAutoPersistedQueries;
        }

        @NotNull
        /* renamed from: v, reason: from getter */
        public InterfaceC46484l0 getExecutionContext() {
            return this.executionContext;
        }

        /* renamed from: w, reason: from getter */
        public final Boolean getFailFastIfOffline() {
            return this.failFastIfOffline;
        }

        /* renamed from: x, reason: from getter */
        public final InterfaceC26707c getHttpEngine() {
            return this.httpEngine;
        }

        /* renamed from: y, reason: from getter */
        public final Boolean getHttpExposeErrorBody() {
            return this.httpExposeErrorBody;
        }

        /* renamed from: z */
        public List<HttpHeader> m136721z() {
            return this.httpHeaders;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: ApolloClient.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lma/e;", ReqResponseLog.KEY_RESPONSE, "", "<anonymous>", "(Lma/e;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.ApolloClient$apolloResponses$1$1", m123675f = "ApolloClient.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: la.c$c */
    public static final class c<D> extends SuspendLambda implements Function2<C46469e<D>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f173276d;

        /* renamed from: e */
        public /* synthetic */ Object f173277e;

        public c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(continuation);
            cVar.f173277e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f173276d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ApolloException apolloException = ((C46469e) this.f173277e).exception;
            if (apolloException == null) {
                return Unit.f159932a;
            }
            Intrinsics.m123812g(apolloException);
            throw apolloException;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
            return ((c) create(c46469e, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: ApolloClient.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/u0$a;", "D", "Lzv3/t;", "Lma/e;", "", "<anonymous>", "(Lzv3/t;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.apollographql.apollo.ApolloClient$executeAsFlowInternal$flow$1", m123675f = "ApolloClient.kt", m123676l = {259}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: la.c$d */
    public static final class d<D> extends SuspendLambda implements Function2<InterfaceC88761t<? super C46469e<D>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f173278d;

        /* renamed from: e */
        public /* synthetic */ Object f173279e;

        /* renamed from: g */
        public final /* synthetic */ C46467d<D> f173281g;

        /* renamed from: h */
        public final /* synthetic */ boolean f173282h;

        /* compiled from: ApolloClient.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.apollographql.apollo.ApolloClient$executeAsFlowInternal$flow$1$2", m123675f = "ApolloClient.kt", m123676l = {260}, m123677m = "invokeSuspend")
        /* renamed from: la.c$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f173283d;

            /* renamed from: e */
            public final /* synthetic */ C43325c f173284e;

            /* renamed from: f */
            public final /* synthetic */ C46467d<D> f173285f;

            /* renamed from: g */
            public final /* synthetic */ boolean f173286g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC88761t<C46469e<D>> f173287h;

            /* compiled from: ApolloClient.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: la.c$d$a$a, reason: collision with other inner class name */
            public static final class C89933a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC88761t<C46469e<D>> f173288d;

                /* JADX WARN: Multi-variable type inference failed */
                public C89933a(InterfaceC88761t<? super C46469e<D>> interfaceC88761t) {
                    this.f173288d = interfaceC88761t;
                }

                @Override // aw3.InterfaceC5606j
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object emit(C46469e<D> c46469e, Continuation<? super Unit> continuation) {
                    Object objMo136340t = this.f173288d.mo136340t(c46469e, continuation);
                    return objMo136340t == C23268a.m68194g() ? objMo136340t : Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(C43325c c43325c, C46467d<D> c46467d, boolean z14, InterfaceC88761t<? super C46469e<D>> interfaceC88761t, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f173284e = c43325c;
                this.f173285f = c46467d;
                this.f173286g = z14;
                this.f173287h = interfaceC88761t;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f173284e, this.f173285f, this.f173286g, this.f173287h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f173283d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC5604i interfaceC5604iM136646c = this.f173284e.m136646c(this.f173285f, this.f173286g);
                    C89933a c89933a = new C89933a(this.f173287h);
                    this.f173283d = 1;
                    if (interfaceC5604iM136646c.collect(c89933a, this) == objM68194g) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C46467d<D> c46467d, boolean z14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f173281g = c46467d;
            this.f173282h = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = C43325c.this.new d(this.f173281g, this.f173282h, continuation);
            dVar.f173279e = obj;
            return dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v3, types: [ma.d, ma.d<D>] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f173278d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC88761t interfaceC88761t = (InterfaceC88761t) this.f173279e;
                    List list = C43325c.this.listeners;
                    C46467d<D> c46467d = this.f173281g;
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((InterfaceC7813b) it.next()).m32228b(c46467d);
                    }
                    AbstractC84087k0 abstractC84087k0M136724g = C43325c.this.concurrencyInfo.getDispatcher();
                    a aVar = new a(C43325c.this, this.f173281g, this.f173282h, interfaceC88761t, null);
                    this.f173278d = 1;
                    if (C84078i.m264606g(abstractC84087k0M136724g, aVar, this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                List list2 = C43325c.this.listeners;
                this = this.f173281g;
                Iterator it4 = list2.iterator();
                while (it4.hasNext()) {
                    ((InterfaceC7813b) it4.next()).m32227a(this);
                }
                return Unit.f159932a;
            } catch (Throwable th4) {
                List list3 = C43325c.this.listeners;
                C46467d<D> c46467d2 = this.f173281g;
                Iterator it5 = list3.iterator();
                while (it5.hasNext()) {
                    ((InterfaceC7813b) it5.next()).m32227a(c46467d2);
                }
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC88761t<? super C46469e<D>> interfaceC88761t, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC88761t, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ C43325c(a aVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(aVar);
    }

    @NotNull
    /* renamed from: c */
    public final <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> m136646c(@NotNull C46467d<D> apolloRequest, boolean throwing) {
        Intrinsics.checkNotNullParameter(apolloRequest, "apolloRequest");
        C46467d.a<D> aVarM146381l = apolloRequest.m146381l();
        aVarM146381l.m146388g(this.concurrencyInfo.mo146421c(this.customScalarAdapters).mo146421c(getExecutionContext()).mo146421c(aVarM146381l.getExecutionContext()));
        EnumC53886h httpMethod = aVarM146381l.getHttpMethod();
        if (httpMethod == null) {
            httpMethod = getHttpMethod();
        }
        aVarM146381l.m146402u(httpMethod);
        Boolean sendApqExtensions = aVarM146381l.getSendApqExtensions();
        if (sendApqExtensions == null) {
            sendApqExtensions = getSendApqExtensions();
        }
        aVarM146381l.m146406y(sendApqExtensions);
        Boolean sendDocument = aVarM146381l.getSendDocument();
        if (sendDocument == null) {
            sendDocument = getSendDocument();
        }
        aVarM146381l.m146407z(sendDocument);
        Boolean enableAutoPersistedQueries = aVarM146381l.getEnableAutoPersistedQueries();
        if (enableAutoPersistedQueries == null) {
            enableAutoPersistedQueries = getEnableAutoPersistedQueries();
        }
        aVarM146381l.m146387f(enableAutoPersistedQueries);
        List listM123516c = C41062e.m123516c();
        if (!Intrinsics.m123810e(aVarM146381l.getIgnoreApolloClientHttpHeaders(), Boolean.TRUE)) {
            List<HttpHeader> listM136651h = m136651h();
            if (listM136651h == null) {
                listM136651h = C41063f.m123527n();
            }
            listM123516c.addAll(listM136651h);
        }
        List<HttpHeader> listM146394m = aVarM146381l.m146394m();
        if (listM146394m == null) {
            listM146394m = C41063f.m123527n();
        }
        listM123516c.addAll(listM146394m);
        aVarM146381l.m146401t(C41062e.m123514a(listM123516c));
        Boolean canBeBatched = aVarM146381l.getCanBeBatched();
        if (canBeBatched == null) {
            canBeBatched = getCanBeBatched();
        }
        if (canBeBatched != null) {
            aVarM146381l.m146384c("X-APOLLO-CAN-BE-BATCHED", canBeBatched.toString());
        }
        Boolean retryOnError = aVarM146381l.getRetryOnError();
        if (retryOnError == null) {
            Function1<C46467d<?>, Boolean> function1 = this.retryOnError;
            retryOnError = function1 != null ? function1.invoke(apolloRequest) : null;
        }
        aVarM146381l.m146405x(retryOnError);
        Boolean failFastIfOffline = aVarM146381l.getFailFastIfOffline();
        if (failFastIfOffline == null) {
            failFastIfOffline = this.failFastIfOffline;
        }
        aVarM146381l.m146389h(failFastIfOffline);
        C46467d<D> c46467dM146385d = aVarM146381l.m146385d();
        List listM123516c2 = C41062e.m123516c();
        listM123516c2.addAll(this.interceptors);
        InterfaceC6282a interfaceC6282aM27590a = this.retryOnErrorInterceptor;
        if (interfaceC6282aM27590a == null) {
            interfaceC6282aM27590a = C6289h.m27590a();
        }
        listM123516c2.add(interfaceC6282aM27590a);
        listM123516c2.add(this.networkInterceptor);
        InterfaceC5604i<C46469e<D>> interfaceC5604iMo27580a = new C6285d(C41062e.m123514a(listM123516c2), 0).mo27580a(c46467dM146385d);
        return throwing ? C5608k.m25669T(interfaceC5604iMo27580a, new c(null)) : interfaceC5604iMo27580a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        C84107p0.m264717d(this.concurrencyInfo.getCoroutineScope(), null, 1, null);
        this.networkTransport.dispose();
        this.subscriptionNetworkTransport.dispose();
    }

    @NotNull
    /* renamed from: d */
    public final <D extends InterfaceC46502u0.a> InterfaceC5604i<C46469e<D>> m136647d(@NotNull C46467d<D> apolloRequest, boolean throwing) {
        Intrinsics.checkNotNullParameter(apolloRequest, "apolloRequest");
        return C5618p.m25751b(C5608k.m25663N(C5608k.m25692i(new d(apolloRequest, throwing, null)), C84060e1.m264497d()), Integer.MAX_VALUE, null, 2, null);
    }

    /* renamed from: e, reason: from getter */
    public Boolean getCanBeBatched() {
        return this.canBeBatched;
    }

    /* renamed from: f, reason: from getter */
    public Boolean getEnableAutoPersistedQueries() {
        return this.enableAutoPersistedQueries;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public InterfaceC46484l0 getExecutionContext() {
        return this.executionContext;
    }

    /* renamed from: h */
    public List<HttpHeader> m136651h() {
        return this.httpHeaders;
    }

    /* renamed from: l, reason: from getter */
    public EnumC53886h getHttpMethod() {
        return this.httpMethod;
    }

    @NotNull
    /* renamed from: m */
    public final List<InterfaceC6282a> m136653m() {
        return this.interceptors;
    }

    /* renamed from: r, reason: from getter */
    public Boolean getSendApqExtensions() {
        return this.sendApqExtensions;
    }

    /* renamed from: s, reason: from getter */
    public Boolean getSendDocument() {
        return this.sendDocument;
    }

    @NotNull
    /* renamed from: v */
    public final <D extends InterfaceC46494q0.a> C43323a<D> m136656v(@NotNull InterfaceC46494q0<D> mutation) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        return new C43323a<>(this, mutation);
    }

    @NotNull
    /* renamed from: x */
    public final <D extends InterfaceC46510y0.a> C43323a<D> m136657x(@NotNull InterfaceC46510y0<D> query) {
        Intrinsics.checkNotNullParameter(query, "query");
        return new C43323a<>(this, query);
    }

    public C43325c(a aVar) {
        InterfaceC24400b interfaceC24400bM79222a;
        InterfaceC24400b interfaceC24400bM86934a;
        this.builder = aVar;
        this.interceptors = aVar.m136664D();
        this.customScalarAdapters = aVar.m136714s();
        this.retryOnError = aVar.m136667G();
        this.retryOnErrorInterceptor = aVar.getRetryOnErrorInterceptor();
        this.failFastIfOffline = aVar.getFailFastIfOffline();
        this.listeners = aVar.m136665E();
        this.executionContext = aVar.getExecutionContext();
        this.httpMethod = aVar.getHttpMethod();
        this.httpHeaders = aVar.m136721z();
        this.sendApqExtensions = aVar.getSendApqExtensions();
        this.sendDocument = aVar.getSendDocument();
        this.enableAutoPersistedQueries = aVar.getEnableAutoPersistedQueries();
        this.canBeBatched = aVar.getCanBeBatched();
        if (aVar.getNetworkTransport() != null) {
            if (aVar.getHttpServerUrl() != null) {
                throw new IllegalStateException("Apollo: 'httpServerUrl' has no effect if 'networkTransport' is set");
            }
            if (aVar.getHttpEngine() != null) {
                throw new IllegalStateException("Apollo: 'httpEngine' has no effect if 'networkTransport' is set");
            }
            if (!aVar.m136661A().isEmpty()) {
                throw new IllegalStateException("Apollo: 'addHttpInterceptor' has no effect if 'networkTransport' is set");
            }
            if (aVar.getHttpExposeErrorBody() != null) {
                throw new IllegalStateException("Apollo: 'httpExposeErrorBody' has no effect if 'networkTransport' is set");
            }
            interfaceC24400bM79222a = aVar.getNetworkTransport();
            Intrinsics.m123812g(interfaceC24400bM79222a);
        } else {
            if (aVar.getHttpServerUrl() == null) {
                throw new IllegalStateException("Apollo: 'serverUrl' is required");
            }
            C26711g.a aVar2 = new C26711g.a();
            String httpServerUrl = aVar.getHttpServerUrl();
            Intrinsics.m123812g(httpServerUrl);
            C26711g.a aVarM79226e = aVar2.m79226e(httpServerUrl);
            if (aVar.getHttpEngine() != null) {
                InterfaceC26707c httpEngine = aVar.getHttpEngine();
                Intrinsics.m123812g(httpEngine);
                aVarM79226e.m79224c(httpEngine);
            }
            if (aVar.getHttpExposeErrorBody() != null) {
                Boolean httpExposeErrorBody = aVar.getHttpExposeErrorBody();
                Intrinsics.m123812g(httpExposeErrorBody);
                aVarM79226e.m79223b(httpExposeErrorBody.booleanValue());
            }
            interfaceC24400bM79222a = aVarM79226e.m79225d(aVar.m136661A()).m79222a();
        }
        this.networkTransport = interfaceC24400bM79222a;
        if (aVar.getSubscriptionNetworkTransport() == null) {
            String webSocketServerUrl = aVar.getWebSocketServerUrl();
            webSocketServerUrl = webSocketServerUrl == null ? aVar.getHttpServerUrl() : webSocketServerUrl;
            if (webSocketServerUrl == null) {
                interfaceC24400bM86934a = interfaceC24400bM79222a;
            } else {
                C29218h.b bVarM86938e = new C29218h.b().m86938e(webSocketServerUrl);
                if (aVar.getWebSocketEngine() != null) {
                    InterfaceC29217g webSocketEngine = aVar.getWebSocketEngine();
                    Intrinsics.m123812g(webSocketEngine);
                    bVarM86938e.m86940g(webSocketEngine);
                }
                if (aVar.getWebSocketIdleTimeoutMillis() != null) {
                    Long webSocketIdleTimeoutMillis = aVar.getWebSocketIdleTimeoutMillis();
                    Intrinsics.m123812g(webSocketIdleTimeoutMillis);
                    bVarM86938e.m86935b(webSocketIdleTimeoutMillis.longValue());
                }
                if (aVar.getWsProtocolFactory() != null) {
                    AbstractC29220j.a wsProtocolFactory = aVar.getWsProtocolFactory();
                    Intrinsics.m123812g(wsProtocolFactory);
                    bVarM86938e.m86936c(wsProtocolFactory);
                }
                if (aVar.m136675O() != null) {
                    bVarM86938e.m86937d(aVar.m136675O());
                }
                if (aVar.m136674N() != null) {
                    bVarM86938e.m86939f(aVar.m136674N());
                }
                interfaceC24400bM86934a = bVarM86938e.m86934a();
            }
        } else {
            if (aVar.getWebSocketServerUrl() != null) {
                throw new IllegalStateException("Apollo: 'webSocketServerUrl' has no effect if 'subscriptionNetworkTransport' is set");
            }
            if (aVar.getWebSocketEngine() != null) {
                throw new IllegalStateException("Apollo: 'webSocketEngine' has no effect if 'subscriptionNetworkTransport' is set");
            }
            if (aVar.getWebSocketIdleTimeoutMillis() != null) {
                throw new IllegalStateException("Apollo: 'webSocketIdleTimeoutMillis' has no effect if 'subscriptionNetworkTransport' is set");
            }
            if (aVar.getWsProtocolFactory() != null) {
                throw new IllegalStateException("Apollo: 'wsProtocolFactory' has no effect if 'subscriptionNetworkTransport' is set");
            }
            if (aVar.m136675O() != null) {
                throw new IllegalStateException("Apollo: 'webSocketReopenWhen' has no effect if 'subscriptionNetworkTransport' is set");
            }
            if (aVar.m136674N() != null) {
                throw new IllegalStateException("Apollo: 'webSocketReopenServerUrl' has no effect if 'subscriptionNetworkTransport' is set");
            }
            interfaceC24400bM86934a = aVar.getSubscriptionNetworkTransport();
            Intrinsics.m123812g(interfaceC24400bM86934a);
        }
        this.subscriptionNetworkTransport = interfaceC24400bM86934a;
        AbstractC84087k0 dispatcher = aVar.getDispatcher();
        dispatcher = dispatcher == null ? C7816e.m32240a() : dispatcher;
        this.concurrencyInfo = new C43328f(dispatcher, C84107p0.m264714a(dispatcher));
        this.networkInterceptor = new C6287f(interfaceC24400bM79222a, interfaceC24400bM86934a);
    }
}
