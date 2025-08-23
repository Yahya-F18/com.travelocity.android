package j03;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import du3.C23268a;
import j03.CreateSocialSessionMutation;
import j03.IdentityFormSubmitMutation;
import j03.IdentityLayoutQuery;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l03.InterfaceC42626a;
import ma.AbstractC46506w0;
import n03.C53531e;
import n03.InterfaceC53527a;
import n03.InterfaceC53528b;
import o03.SessionAction;
import org.jetbrains.annotations.NotNull;
import t03.AbstractC71317s;
import t03.InterfaceC71304f;
import v03.C76996b;
import v03.EventData;
import v03.InterfaceC76995a;
import v03.InterfaceC76999e;
import v03.InterfaceC77001g;
import v03.InterfaceC77010p;
import x03.ContextInput;
import x03.EnumC81292f2;
import x03.EnumC81306i1;
import x03.EnumC81326m1;
import x03.IdentityClientInfoInput;
import x03.OpenIdConnectInput;

/* compiled from: NetworkingModuleImp.kt */
@Metadata(m122959d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ$\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u00162\u0006\u0010\u0013\u001a\u00020\u0012H\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ4\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020#0\u00170\u00162\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0096@¢\u0006\u0004\b$\u0010%JZ\u00101\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00170\u00162\u0006\u0010'\u001a\u00020&2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0(2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020+0*2\b\u0010.\u001a\u0004\u0018\u00010-2\b\u0010/\u001a\u0004\u0018\u00010&H\u0096@¢\u0006\u0004\b1\u00102J\u0017\u00106\u001a\u0002052\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b6\u00107J\u001f\u00109\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00172\u0006\u00108\u001a\u00020\u0012H\u0016¢\u0006\u0004\b9\u0010:J\u0010\u0010<\u001a\u00020;H\u0096@¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u000205H\u0016¢\u0006\u0004\b>\u0010?J%\u0010A\u001a\u0002052\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\bA\u0010BJ\u0019\u0010E\u001a\u0002052\b\u0010D\u001a\u0004\u0018\u00010CH\u0002¢\u0006\u0004\bE\u0010FJ\u001f\u0010H\u001a\b\u0012\u0004\u0012\u00020G0**\b\u0012\u0004\u0012\u00020G0*H\u0002¢\u0006\u0004\bH\u0010IR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b>\u0010N\u001a\u0004\bJ\u0010OR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b6\u0010P\u001a\u0004\bQ\u0010RR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b1\u0010S\u001a\u0004\bT\u0010UR\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010V\u001a\u0004\bW\u0010XR\u0016\u0010\r\u001a\u0004\u0018\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010YR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001b\u0010Z\u001a\u0004\b[\u0010\\R<\u0010`\u001a*\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170]j\u0014\u0012\u0004\u0012\u00020\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017`^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010_¨\u0006a"}, m122960d2 = {"Lj03/f;", "Lj03/e;", "Ll03/a;", "dataSource", "Lv03/g;", "contextInputProvider", "Lv03/e;", "clientInfoInputProvider", "Lt03/f;", "cacheLatencyProvider", "Ln03/a;", "networkingEmitter", "Lv03/a;", "analyticsProvider", "Lv03/p;", "pageLocationProvider", "<init>", "(Ll03/a;Lv03/g;Lv03/e;Lt03/f;Ln03/a;Lv03/a;Lv03/p;)V", "Lx03/i1;", "layout", "Lt03/o;", "ulMigrationInputs", "Law3/i;", "Lt03/s;", "Lj03/c$b;", "e", "(Lx03/i1;Lt03/o;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "g", "(Lx03/i1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx03/f2;", "identitySocialType", "Lx03/e3;", "openIdConnectInput", "Lx03/m1;", "identityLoginType", "Lj03/a$c;", "i", "(Lx03/f2;Lx03/e3;Lx03/m1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "context", "", "inputIds", "", "Lx03/p0;", "atoActions", "Lx03/b2;", "socialInput", "migrationContext", "Lj03/b$b;", "d", "(Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Lx03/b2;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ln03/b;", "networkingEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln03/b;)V", "experience", PhoneLaunchActivity.TAG, "(Lx03/i1;)Lt03/s;", "Lt03/r;", "refreshSession", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "()V", ReqResponseLog.KEY_RESPONSE, "o", "(Lx03/i1;Lt03/s;)V", "Lv03/l;", "event", "n", "(Lv03/l;)V", "Lo03/x8$b;", "l", "(Ljava/util/List;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll03/a;", "getDataSource", "()Ll03/a;", "Lv03/g;", "()Lv03/g;", "Lv03/e;", "getClientInfoInputProvider", "()Lv03/e;", "Lt03/f;", "getCacheLatencyProvider", "()Lt03/f;", "Ln03/a;", "m", "()Ln03/a;", "Lv03/a;", "Lv03/p;", "h", "()Lv03/p;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "identityQueriesCache", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j03.f */
/* loaded from: classes3.dex */
public final class C35907f implements InterfaceC35906e {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC42626a dataSource;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77001g contextInputProvider;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76999e clientInfoInputProvider;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC71304f cacheLatencyProvider;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53527a networkingEmitter;

    /* renamed from: f, reason: from kotlin metadata */
    public final InterfaceC76995a analyticsProvider;

    /* renamed from: g, reason: from kotlin metadata */
    public final InterfaceC77010p pageLocationProvider;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final HashMap<EnumC81306i1, AbstractC71317s<IdentityLayoutQuery.Data>> identityQueriesCache;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: j03.f$a */
    public static final class a implements InterfaceC5604i<AbstractC71317s<? extends IdentityLayoutQuery.Data>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f137510d;

        /* renamed from: e */
        public final /* synthetic */ C35907f f137511e;

        /* renamed from: f */
        public final /* synthetic */ EnumC81306i1 f137512f;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: j03.f$a$a, reason: collision with other inner class name */
        public static final class C89824a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f137513d;

            /* renamed from: e */
            public final /* synthetic */ C35907f f137514e;

            /* renamed from: f */
            public final /* synthetic */ EnumC81306i1 f137515f;

            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.universal_login.networking.NetworkingModuleImp$getIdentityLayoutQuery$$inlined$map$1$2", m123675f = "NetworkingModuleImp.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: j03.f$a$a$a, reason: collision with other inner class name */
            public static final class C89825a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f137516d;

                /* renamed from: e */
                public int f137517e;

                public C89825a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f137516d = obj;
                    this.f137517e |= Integer.MIN_VALUE;
                    return C89824a.this.emit(null, this);
                }
            }

            public C89824a(InterfaceC5606j interfaceC5606j, C35907f c35907f, EnumC81306i1 enumC81306i1) {
                this.f137513d = interfaceC5606j;
                this.f137514e = c35907f;
                this.f137515f = enumC81306i1;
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
                    boolean r0 = r6 instanceof j03.C35907f.a.C89824a.C89825a
                    if (r0 == 0) goto L13
                    r0 = r6
                    j03.f$a$a$a r0 = (j03.C35907f.a.C89824a.C89825a) r0
                    int r1 = r0.f137517e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f137517e = r1
                    goto L18
                L13:
                    j03.f$a$a$a r0 = new j03.f$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f137516d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f137517e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L48
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r6 = r4.f137513d
                    t03.s r5 = (t03.AbstractC71317s) r5
                    j03.f r2 = r4.f137514e
                    x03.i1 r4 = r4.f137515f
                    j03.C35907f.m107341k(r2, r4, r5)
                    r0.f137517e = r3
                    java.lang.Object r4 = r6.emit(r5, r0)
                    if (r4 != r1) goto L48
                    return r1
                L48:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: j03.C35907f.a.C89824a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i, C35907f c35907f, EnumC81306i1 enumC81306i1) {
            this.f137510d = interfaceC5604i;
            this.f137511e = c35907f;
            this.f137512f = enumC81306i1;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC71317s<? extends IdentityLayoutQuery.Data>> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f137510d.collect(new C89824a(interfaceC5606j, this.f137511e, this.f137512f), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: NetworkingModuleImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.universal_login.networking.NetworkingModuleImp", m123675f = "NetworkingModuleImp.kt", m123676l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH}, m123677m = "getIdentityLayoutQuery")
    /* renamed from: j03.f$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f137519d;

        /* renamed from: e */
        public Object f137520e;

        /* renamed from: f */
        public /* synthetic */ Object f137521f;

        /* renamed from: h */
        public int f137523h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f137521f = obj;
            this.f137523h |= Integer.MIN_VALUE;
            return C35907f.this.mo107335e(null, null, this);
        }
    }

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: j03.f$c */
    public static final class c implements InterfaceC5604i<AbstractC71317s<? extends IdentityFormSubmitMutation.Data>> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f137524d;

        /* renamed from: e */
        public final /* synthetic */ C35907f f137525e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: j03.f$c$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f137526d;

            /* renamed from: e */
            public final /* synthetic */ C35907f f137527e;

            @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.universal_login.networking.NetworkingModuleImp$performIdentityMutation$$inlined$map$1$2", m123675f = "NetworkingModuleImp.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: j03.f$c$a$a, reason: collision with other inner class name */
            public static final class C89826a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f137528d;

                /* renamed from: e */
                public int f137529e;

                public C89826a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f137528d = obj;
                    this.f137529e |= Integer.MIN_VALUE;
                    return a.this.emit(null, this);
                }
            }

            public a(InterfaceC5606j interfaceC5606j, C35907f c35907f) {
                this.f137526d = interfaceC5606j;
                this.f137527e = c35907f;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
            @Override // aw3.InterfaceC5606j
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.lang.Object r18, kotlin.coroutines.Continuation r19) {
                /*
                    Method dump skipped, instructions count: 285
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: j03.C35907f.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public c(InterfaceC5604i interfaceC5604i, C35907f c35907f) {
            this.f137524d = interfaceC5604i;
            this.f137525e = c35907f;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super AbstractC71317s<? extends IdentityFormSubmitMutation.Data>> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f137524d.collect(new a(interfaceC5606j, this.f137525e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: NetworkingModuleImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.universal_login.networking.NetworkingModuleImp", m123675f = "NetworkingModuleImp.kt", m123676l = {132}, m123677m = "performIdentityMutation")
    /* renamed from: j03.f$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public Object f137531d;

        /* renamed from: e */
        public /* synthetic */ Object f137532e;

        /* renamed from: g */
        public int f137534g;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f137532e = obj;
            this.f137534g |= Integer.MIN_VALUE;
            return C35907f.this.mo107334d(null, null, null, null, null, this);
        }
    }

    /* compiled from: NetworkingModuleImp.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.universal_login.networking.NetworkingModuleImp", m123675f = "NetworkingModuleImp.kt", m123676l = {213}, m123677m = "refreshSession")
    /* renamed from: j03.f$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f137535d;

        /* renamed from: f */
        public int f137537f;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f137535d = obj;
            this.f137537f |= Integer.MIN_VALUE;
            return C35907f.this.refreshSession(this);
        }
    }

    public C35907f(@NotNull InterfaceC42626a dataSource, @NotNull InterfaceC77001g contextInputProvider, @NotNull InterfaceC76999e clientInfoInputProvider, @NotNull InterfaceC71304f cacheLatencyProvider, @NotNull InterfaceC53527a networkingEmitter, InterfaceC76995a interfaceC76995a, InterfaceC77010p interfaceC77010p) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(clientInfoInputProvider, "clientInfoInputProvider");
        Intrinsics.checkNotNullParameter(cacheLatencyProvider, "cacheLatencyProvider");
        Intrinsics.checkNotNullParameter(networkingEmitter, "networkingEmitter");
        this.dataSource = dataSource;
        this.contextInputProvider = contextInputProvider;
        this.clientInfoInputProvider = clientInfoInputProvider;
        this.cacheLatencyProvider = cacheLatencyProvider;
        this.networkingEmitter = networkingEmitter;
        this.analyticsProvider = interfaceC76995a;
        this.pageLocationProvider = interfaceC77010p;
        this.identityQueriesCache = new HashMap<>();
    }

    @Override // j03.InterfaceC35906e
    @NotNull
    /* renamed from: a, reason: from getter */
    public InterfaceC77001g getContextInputProvider() {
        return this.contextInputProvider;
    }

    @Override // j03.InterfaceC35906e
    /* renamed from: b */
    public void mo107332b() {
        this.identityQueriesCache.clear();
        getNetworkingEmitter().mo69936b(C53531e.f214377a);
    }

    @Override // j03.InterfaceC35906e
    /* renamed from: c */
    public void mo107333c(@NotNull InterfaceC53528b networkingEvent) {
        Intrinsics.checkNotNullParameter(networkingEvent, "networkingEvent");
        getNetworkingEmitter().mo69936b(networkingEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    @Override // j03.InterfaceC35906e
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo107334d(@org.jetbrains.annotations.NotNull java.lang.String r12, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.String> r13, @org.jetbrains.annotations.NotNull java.util.List<x03.IdentityAccountTakeOverInput> r14, x03.IdentitySocialInput r15, java.lang.String r16, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends t03.AbstractC71317s<j03.IdentityFormSubmitMutation.Data>>> r17) {
        /*
            r11 = this;
            r0 = r17
            boolean r1 = r0 instanceof j03.C35907f.d
            if (r1 == 0) goto L15
            r1 = r0
            j03.f$d r1 = (j03.C35907f.d) r1
            int r2 = r1.f137534g
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f137534g = r2
            goto L1a
        L15:
            j03.f$d r1 = new j03.f$d
            r1.<init>(r0)
        L1a:
            java.lang.Object r0 = r1.f137532e
            java.lang.Object r2 = du3.C23268a.m68194g()
            int r3 = r1.f137534g
            r4 = 1
            if (r3 == 0) goto L37
            if (r3 != r4) goto L2f
            java.lang.Object r11 = r1.f137531d
            j03.f r11 = (j03.C35907f) r11
            kotlin.ResultKt.m122984b(r0)
            goto L71
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.m122984b(r0)
            java.util.List r8 = r03.C63533f.m197858a(r13)
            ma.w0$c r10 = new ma.w0$c
            r10.<init>(r15)
            ma.w0$c r9 = new ma.w0$c
            r13 = r16
            r9.<init>(r13)
            x03.j2 r5 = new x03.j2
            r7 = r12
            r6 = r14
            r5.<init>(r6, r7, r8, r9, r10)
            l03.a r12 = r11.dataSource
            v03.g r13 = r11.getContextInputProvider()
            x03.i r13 = r13.contextInput()
            v03.e r14 = r11.clientInfoInputProvider
            ma.w0 r14 = r14.mo241379a()
            j03.b r0 = new j03.b
            r0.<init>(r13, r14, r5)
            r1.f137531d = r11
            r1.f137534g = r4
            java.lang.Object r0 = r12.mo134299b(r0, r1)
            if (r0 != r2) goto L71
            return r2
        L71:
            aw3.i r0 = (aw3.InterfaceC5604i) r0
            j03.f$c r12 = new j03.f$c
            r12.<init>(r0, r11)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: j03.C35907f.mo107334d(java.lang.String, java.util.Map, java.util.List, x03.b2, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j03.InterfaceC35906e
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo107335e(@org.jetbrains.annotations.NotNull x03.EnumC81306i1 r12, t03.ULMigrationInputs r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends t03.AbstractC71317s<j03.IdentityLayoutQuery.Data>>> r14) {
        /*
            r11 = this;
            boolean r0 = r14 instanceof j03.C35907f.b
            if (r0 == 0) goto L13
            r0 = r14
            j03.f$b r0 = (j03.C35907f.b) r0
            int r1 = r0.f137523h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f137523h = r1
            goto L18
        L13:
            j03.f$b r0 = new j03.f$b
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f137521f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f137523h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r11 = r0.f137520e
            r12 = r11
            x03.i1 r12 = (x03.EnumC81306i1) r12
            java.lang.Object r11 = r0.f137519d
            j03.f r11 = (j03.C35907f) r11
            kotlin.ResultKt.m122984b(r14)
            goto L8b
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            kotlin.ResultKt.m122984b(r14)
            l03.a r14 = r11.dataSource
            j03.c r4 = new j03.c
            v03.g r2 = r11.getContextInputProvider()
            x03.i r5 = r2.contextInput()
            v03.e r2 = r11.clientInfoInputProvider
            ma.w0 r6 = r2.mo241379a()
            ma.w0$c r8 = new ma.w0$c
            v03.p r2 = r11.getPageLocationProvider()
            r7 = 0
            if (r2 == 0) goto L5d
            x03.f3 r2 = r2.getCurrentPageLocation()
            goto L5e
        L5d:
            r2 = r7
        L5e:
            r8.<init>(r2)
            ma.w0$c r9 = new ma.w0$c
            if (r13 == 0) goto L6a
            java.lang.String r2 = r13.getMigrationContext()
            goto L6b
        L6a:
            r2 = r7
        L6b:
            r9.<init>(r2)
            ma.w0$c r10 = new ma.w0$c
            if (r13 == 0) goto L76
            java.lang.String r7 = r13.getMigrationStepIdentifier()
        L76:
            r10.<init>(r7)
            r7 = r12
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r0.f137519d = r11
            r0.f137520e = r7
            r0.f137523h = r3
            java.lang.Object r14 = r14.mo134298a(r4, r0)
            if (r14 != r1) goto L8a
            return r1
        L8a:
            r12 = r7
        L8b:
            aw3.i r14 = (aw3.InterfaceC5604i) r14
            j03.f$a r13 = new j03.f$a
            r13.<init>(r14, r11, r12)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: j03.C35907f.mo107335e(x03.i1, t03.o, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053 A[RETURN] */
    @Override // j03.InterfaceC35906e
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public t03.AbstractC71317s<j03.IdentityLayoutQuery.Data> mo107336f(@org.jetbrains.annotations.NotNull x03.EnumC81306i1 r7) {
        /*
            r6 = this;
            java.lang.String r0 = "experience"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.HashMap<x03.i1, t03.s<j03.c$b>> r0 = r6.identityQueriesCache
            java.lang.Object r0 = r0.get(r7)
            t03.s r0 = (t03.AbstractC71317s) r0
            r1 = 0
            if (r0 == 0) goto L5a
            boolean r2 = r0 instanceof t03.AbstractC71317s.Success
            if (r2 == 0) goto L46
            v03.a r2 = r6.analyticsProvider
            if (r2 == 0) goto L2c
            r2 = r0
            t03.s$c r2 = (t03.AbstractC71317s.Success) r2
            java.lang.Object r2 = r2.mo223021a()
            j03.c$b r2 = (j03.IdentityLayoutQuery.Data) r2
            j03.c$c r2 = r2.getIdentityLayout()
            v03.l r2 = r03.C63530c.m197849u(r2)
            r6.m107344n(r2)
        L2c:
            r2 = r0
            t03.s$c r2 = (t03.AbstractC71317s.Success) r2
            java.lang.Long r3 = r2.getTtl()
            if (r3 == 0) goto L4f
            java.lang.Long r2 = r2.getTtl()
            long r2 = r2.longValue()
            long r4 = java.lang.System.currentTimeMillis()
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L4f
            goto L50
        L46:
            boolean r2 = r0 instanceof t03.AbstractC71317s.Loading
            if (r2 == 0) goto L4b
            goto L4f
        L4b:
            boolean r0 = r0 instanceof t03.AbstractC71317s.Error
            if (r0 == 0) goto L54
        L4f:
            r0 = r1
        L50:
            if (r0 != 0) goto L53
            goto L5a
        L53:
            return r0
        L54:
            kotlin.NoWhenBranchMatchedException r6 = new kotlin.NoWhenBranchMatchedException
            r6.<init>()
            throw r6
        L5a:
            java.util.HashMap<x03.i1, t03.s<j03.c$b>> r6 = r6.identityQueriesCache
            r6.remove(r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j03.C35907f.mo107336f(x03.i1):t03.s");
    }

    @Override // j03.InterfaceC35906e
    /* renamed from: g */
    public Object mo107337g(@NotNull EnumC81306i1 enumC81306i1, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC71317s<IdentityLayoutQuery.Data>>> continuation) {
        InterfaceC42626a interfaceC42626a = this.dataSource;
        ContextInput contextInput = getContextInputProvider().contextInput();
        AbstractC46506w0<IdentityClientInfoInput> abstractC46506w0Mo241379a = this.clientInfoInputProvider.mo241379a();
        InterfaceC77010p pageLocationProvider = getPageLocationProvider();
        return interfaceC42626a.mo134298a(new IdentityLayoutQuery(contextInput, abstractC46506w0Mo241379a, enumC81306i1, new AbstractC46506w0.Present(pageLocationProvider != null ? pageLocationProvider.getCurrentPageLocation() : null), null, null, 48, null), continuation);
    }

    @Override // j03.InterfaceC35906e
    /* renamed from: h, reason: from getter */
    public InterfaceC77010p getPageLocationProvider() {
        return this.pageLocationProvider;
    }

    @Override // j03.InterfaceC35906e
    /* renamed from: i */
    public Object mo107339i(@NotNull EnumC81292f2 enumC81292f2, @NotNull OpenIdConnectInput openIdConnectInput, @NotNull EnumC81326m1 enumC81326m1, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC71317s<CreateSocialSessionMutation.Data>>> continuation) {
        return this.dataSource.mo134299b(new CreateSocialSessionMutation(getContextInputProvider().contextInput(), new AbstractC46506w0.Present(enumC81326m1), new AbstractC46506w0.Present(enumC81292f2), new AbstractC46506w0.Present(openIdConnectInput)), continuation);
    }

    /* renamed from: l */
    public final List<SessionAction.Session> m107342l(List<SessionAction.Session> list) {
        Object next;
        List<SessionAction.Session> listT1 = CollectionsKt.m123358t1(list);
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((SessionAction.Session) next).getName(), "EG_SESSIONTOKEN_STAGE")) {
                break;
            }
        }
        SessionAction.Session session = (SessionAction.Session) next;
        SessionAction.Session sessionM177090b = session != null ? SessionAction.Session.m177090b(session, "EG_SESSIONTOKEN", null, null, null, false, null, null, false, 254, null) : null;
        if (sessionM177090b != null) {
            listT1.add(sessionM177090b);
        }
        return listT1;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public InterfaceC53527a getNetworkingEmitter() {
        return this.networkingEmitter;
    }

    /* renamed from: n */
    public final void m107344n(EventData event) {
        if (event != null) {
            event.m241391d(C76996b.m241364a(true));
            InterfaceC76995a interfaceC76995a = this.analyticsProvider;
            if (interfaceC76995a != null) {
                C76996b.m241365b(interfaceC76995a, event);
            }
        }
    }

    /* renamed from: o */
    public final void m107345o(EnumC81306i1 layout, AbstractC71317s<IdentityLayoutQuery.Data> response) {
        if (!(response instanceof AbstractC71317s.Success)) {
            this.identityQueriesCache.remove(layout);
        } else {
            AbstractC71317s.Success success = (AbstractC71317s.Success) response;
            this.identityQueriesCache.put(layout, AbstractC71317s.Success.m223023c(success, success.mo223021a(), true, Long.valueOf(this.cacheLatencyProvider.mo222990a()), null, null, 24, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // j03.InterfaceC35906e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object refreshSession(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super t03.ULRefreshResult> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof j03.C35907f.e
            if (r0 == 0) goto L13
            r0 = r5
            j03.f$e r0 = (j03.C35907f.e) r0
            int r1 = r0.f137537f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f137537f = r1
            goto L18
        L13:
            j03.f$e r0 = new j03.f$e
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f137535d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f137537f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r5)
            goto L4c
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r5)
            l03.a r5 = r4.dataSource
            j03.d r2 = new j03.d
            v03.g r4 = r4.getContextInputProvider()
            x03.i r4 = r4.contextInput()
            r2.<init>(r4)
            r0.f137537f = r3
            java.lang.Object r5 = r5.mo134300c(r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            t03.s r5 = (t03.AbstractC71317s) r5
            boolean r4 = r5 instanceof t03.AbstractC71317s.Success
            r0 = 0
            if (r4 == 0) goto L9f
            t03.s$c r5 = (t03.AbstractC71317s.Success) r5
            java.lang.Object r4 = r5.mo223021a()
            j03.d$b r4 = (j03.IdentityRefreshQuery.Data) r4
            j03.d$c r4 = r4.getIdentityRefresh()
            if (r4 == 0) goto L6c
            j03.d$e r5 = r4.getProfile()
            if (r5 == 0) goto L6c
            o03.na r5 = r5.getTravelerProfile()
            goto L6d
        L6c:
            r5 = r0
        L6d:
            if (r4 == 0) goto L7a
            j03.d$d r1 = r4.getLoyaltyMembershipInfo()
            if (r1 == 0) goto L7a
            o03.ia r1 = r1.getTravelerLoyaltyMembershipInfo()
            goto L7b
        L7a:
            r1 = r0
        L7b:
            t03.r r2 = new t03.r
            if (r4 == 0) goto L8b
            x03.k3 r4 = r4.getAction()
            if (r4 == 0) goto L8b
            t03.q r4 = r03.C63534g.m197859a(r4)
            if (r4 != 0) goto L8d
        L8b:
            t03.q r4 = t03.EnumC71315q.f285721e
        L8d:
            if (r5 == 0) goto L94
            t03.p r5 = r03.C63535h.m197871l(r5)
            goto L95
        L94:
            r5 = r0
        L95:
            if (r1 == 0) goto L9b
            t03.l r0 = r03.C63535h.m197870k(r1)
        L9b:
            r2.<init>(r4, r5, r0)
            return r2
        L9f:
            t03.r r4 = new t03.r
            t03.q r5 = t03.EnumC71315q.f285721e
            r4.<init>(r5, r0, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: j03.C35907f.refreshSession(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
