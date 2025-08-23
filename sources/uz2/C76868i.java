package uz2;

import aw3.InterfaceC5604i;
import bk0.C6672c;
import bk0.ViewMetadata;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import ma.InterfaceC46492p0;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;
import p616ta.C71937b;
import sa.C68114o;
import sa.EnumC68109j;
import tz2.InterfaceC74582n;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: GraphqlClient.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JT\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0097@¢\u0006\u0004\b\u0016\u0010\u0017J<\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bJF\u0010!\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\"\b\b\u0000\u0010\t*\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0010\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u001fH\u0097@¢\u0006\u0004\b!\u0010\"JP\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u0014\"\b\b\u0000\u0010\t*\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d2\u0010\u0010 \u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u001f2\b\u0010$\u001a\u0004\u0018\u00010#H\u0096@¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020*2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b+\u0010,JM\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b.\u0010/J5\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000-\"\b\b\u0000\u0010\t*\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b0\u00101J%\u00104\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u000103022\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b4\u00105J1\u00108\u001a\b\u0012\u0004\u0012\u0002070\u001f2\u001a\u00106\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u000103020\u001fH\u0002¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010:\u001a\u0004\b;\u0010<R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010=\u001a\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"Luz2/i;", "Luz2/h;", "Lla/c;", "client", "Ltz2/n;", "experienceApiProvider", "<init>", "(Lla/c;Ltz2/n;)V", "Lma/y0$a;", "D", "Lma/y0;", "query", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "enableAutoPersistedQueries", "Law3/i;", "Lma/e;", "b", "(Lma/y0;Lvz2/e;Lwz2/a;Luz2/f;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/j;", "queryConfig", "d", "(Lma/y0;Luz2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "Lma/q0;", "mutation", "", "refetchQueries", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/q0;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbk0/d;", "viewMetadata", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/q0;Ljava/util/List;Lbk0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lta/b;", "g", "(Lwz2/a;)Lta/b;", "Lsa/j;", PhoneLaunchActivity.TAG, "(Luz2/f;)Lsa/j;", "Lla/a;", "j", "(Lma/y0;Lvz2/e;Lwz2/a;Luz2/f;Z)Lla/a;", "i", "(Lma/y0;Luz2/j;)Lla/a;", "", "", "e", "(Lvz2/e;)Ljava/util/Map;", "headers", "Lna/f;", "h", "(Ljava/util/List;)Ljava/util/List;", "Lla/c;", "k", "()Lla/c;", "Ltz2/n;", "getExperienceApiProvider", "()Ltz2/n;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uz2.i */
/* loaded from: classes2.dex */
public final class C76868i implements InterfaceC76867h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43325c client;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74582n experienceApiProvider;

    /* compiled from: GraphqlClient.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz2.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f311922a;

        static {
            int[] iArr = new int[EnumC81214a.values().length];
            try {
                iArr[EnumC81214a.f335354d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC81214a.f335355e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC81214a.f335356f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f311922a = iArr;
        }
    }

    /* compiled from: GraphqlClient.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.GraphQLClientImpl", m123675f = "GraphqlClient.kt", m123676l = {124}, m123677m = "mutate")
    /* renamed from: uz2.i$b */
    public static final class b<D extends InterfaceC46494q0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f311923d;

        /* renamed from: e */
        public Object f311924e;

        /* renamed from: f */
        public /* synthetic */ Object f311925f;

        /* renamed from: h */
        public int f311927h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f311925f = obj;
            this.f311927h |= Integer.MIN_VALUE;
            return C76868i.this.mo89433c(null, null, this);
        }
    }

    /* compiled from: GraphqlClient.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.GraphQLClientImpl$mutate$2", m123675f = "GraphqlClient.kt", m123676l = {127}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: uz2.i$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f311928d;

        /* renamed from: e */
        public Object f311929e;

        /* renamed from: f */
        public int f311930f;

        /* renamed from: g */
        public final /* synthetic */ List<InterfaceC46510y0<?>> f311931g;

        /* renamed from: h */
        public final /* synthetic */ C76868i f311932h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends InterfaceC46510y0<?>> list, C76868i c76868i, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f311931g = list;
            this.f311932h = c76868i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f311931g, this.f311932h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C76868i c76868i;
            Iterator it;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f311930f;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                List<InterfaceC46510y0<?>> list = this.f311931g;
                c76868i = this.f311932h;
                it = list.iterator();
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f311929e;
                c76868i = (C76868i) this.f311928d;
                ResultKt.m122984b(obj);
            }
            while (it.hasNext()) {
                C43323a c43323aM136657x = c76868i.getClient().m136657x((InterfaceC46510y0) it.next());
                this.f311928d = c76868i;
                this.f311929e = it;
                this.f311930f = 1;
                if (c43323aM136657x.m136637f(this) == objM68194g) {
                    return objM68194g;
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: GraphqlClient.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.GraphQLClientImpl", m123675f = "GraphqlClient.kt", m123676l = {146}, m123677m = "mutate")
    /* renamed from: uz2.i$d */
    public static final class d<D extends InterfaceC46494q0.a> extends ContinuationImpl {

        /* renamed from: d */
        public Object f311933d;

        /* renamed from: e */
        public Object f311934e;

        /* renamed from: f */
        public Object f311935f;

        /* renamed from: g */
        public /* synthetic */ Object f311936g;

        /* renamed from: i */
        public int f311938i;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f311936g = obj;
            this.f311938i |= Integer.MIN_VALUE;
            return C76868i.this.mo89431a(null, null, null, this);
        }
    }

    /* compiled from: GraphqlClient.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicore.services.GraphQLClientImpl$mutate$4", m123675f = "GraphqlClient.kt", m123676l = {149}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: uz2.i$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f311939d;

        /* renamed from: e */
        public Object f311940e;

        /* renamed from: f */
        public Object f311941f;

        /* renamed from: g */
        public int f311942g;

        /* renamed from: h */
        public final /* synthetic */ List<InterfaceC46510y0<?>> f311943h;

        /* renamed from: i */
        public final /* synthetic */ C76868i f311944i;

        /* renamed from: j */
        public final /* synthetic */ List<HttpHeader> f311945j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(List<? extends InterfaceC46510y0<?>> list, C76868i c76868i, List<HttpHeader> list2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f311943h = list;
            this.f311944i = c76868i;
            this.f311945j = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f311943h, this.f311944i, this.f311945j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<HttpHeader> list;
            C76868i c76868i;
            Iterator it;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f311942g;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                List<InterfaceC46510y0<?>> list2 = this.f311943h;
                C76868i c76868i2 = this.f311944i;
                list = this.f311945j;
                c76868i = c76868i2;
                it = list2.iterator();
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) this.f311941f;
                list = (List) this.f311940e;
                c76868i = (C76868i) this.f311939d;
                ResultKt.m122984b(obj);
            }
            while (it.hasNext()) {
                C43323a c43323aM136640i = c76868i.getClient().m136657x((InterfaceC46510y0) it.next()).m136640i(list);
                this.f311939d = c76868i;
                this.f311940e = list;
                this.f311941f = it;
                this.f311942g = 1;
                if (c43323aM136640i.m136637f(this) == objM68194g) {
                    return objM68194g;
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C76868i(@NotNull C43325c client, @NotNull InterfaceC74582n experienceApiProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(experienceApiProvider, "experienceApiProvider");
        this.client = client;
        this.experienceApiProvider = experienceApiProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uz2.InterfaceC76867h
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46494q0.a> java.lang.Object mo89431a(@org.jetbrains.annotations.NotNull ma.InterfaceC46494q0<D> r11, @org.jetbrains.annotations.NotNull java.util.List<? extends ma.InterfaceC46510y0<?>> r12, bk0.ViewMetadata r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<ma.C46469e<D>>> r14) {
        /*
            r10 = this;
            boolean r0 = r14 instanceof uz2.C76868i.d
            if (r0 == 0) goto L13
            r0 = r14
            uz2.i$d r0 = (uz2.C76868i.d) r0
            int r1 = r0.f311938i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f311938i = r1
            goto L18
        L13:
            uz2.i$d r0 = new uz2.i$d
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f311936g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f311938i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 != r4) goto L39
            java.lang.Object r10 = r0.f311935f
            java.util.List r10 = (java.util.List) r10
            java.lang.Object r11 = r0.f311934e
            r12 = r11
            java.util.List r12 = (java.util.List) r12
            java.lang.Object r11 = r0.f311933d
            uz2.i r11 = (uz2.C76868i) r11
            kotlin.ResultKt.m122984b(r14)
            r13 = r10
            r10 = r11
            goto L76
        L39:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L41:
            kotlin.ResultKt.m122984b(r14)
            if (r13 == 0) goto L4b
            java.util.Map r13 = bk0.C6672c.m28990a(r13)
            goto L4c
        L4b:
            r13 = r3
        L4c:
            java.util.List r13 = kotlin.collections.C41063f.m123531r(r13)
            java.util.List r13 = r10.m240769h(r13)
            r14 = r12
            java.util.Collection r14 = (java.util.Collection) r14
            boolean r14 = r14.isEmpty()
            if (r14 != 0) goto L9f
            la.c r14 = r10.client
            la.a r11 = r14.m136656v(r11)
            la.a r11 = r11.m136640i(r13)
            r0.f311933d = r10
            r0.f311934e = r12
            r0.f311935f = r13
            r0.f311938i = r4
            java.lang.Object r14 = r11.m136638g(r0)
            if (r14 != r1) goto L76
            return r1
        L76:
            ma.e r14 = (ma.C46469e) r14
            la.c r11 = r10.client
            ma.l0 r11 = r11.getExecutionContext()
            la.f$a r0 = la.C43328f.INSTANCE
            ma.l0$b r11 = r11.mo146420b(r0)
            la.f r11 = (la.C43328f) r11
            if (r11 == 0) goto L9a
            xv3.o0 r4 = r11.getCoroutineScope()
            if (r4 == 0) goto L9a
            uz2.i$e r7 = new uz2.i$e
            r7.<init>(r12, r10, r13, r3)
            r8 = 3
            r9 = 0
            r5 = 0
            r6 = 0
            xv3.C84078i.m264603d(r4, r5, r6, r7, r8, r9)
        L9a:
            aw3.i r10 = aw3.C5608k.m25661L(r14)
            return r10
        L9f:
            la.c r10 = r10.client
            la.a r10 = r10.m136656v(r11)
            la.a r10 = r10.m136640i(r13)
            aw3.i r10 = r10.m136642k()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: uz2.C76868i.mo89431a(ma.q0, java.util.List, bk0.d, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // uz2.InterfaceC76867h
    @Deprecated
    /* renamed from: b */
    public <D extends InterfaceC46510y0.a> Object mo89432b(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull AbstractC78634e abstractC78634e, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, boolean z14, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation) {
        return m240771j(interfaceC46510y0, abstractC78634e, enumC81214a, enumC76865f, z14).m136642k();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uz2.InterfaceC76867h
    @kotlin.Deprecated
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <D extends ma.InterfaceC46494q0.a> java.lang.Object mo89433c(@org.jetbrains.annotations.NotNull ma.InterfaceC46494q0<D> r7, @org.jetbrains.annotations.NotNull java.util.List<? extends ma.InterfaceC46510y0<?>> r8, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<ma.C46469e<D>>> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof uz2.C76868i.b
            if (r0 == 0) goto L13
            r0 = r9
            uz2.i$b r0 = (uz2.C76868i.b) r0
            int r1 = r0.f311927h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f311927h = r1
            goto L18
        L13:
            uz2.i$b r0 = new uz2.i$b
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f311925f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f311927h
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r6 = r0.f311924e
            r8 = r6
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r6 = r0.f311923d
            uz2.i r6 = (uz2.C76868i) r6
            kotlin.ResultKt.m122984b(r9)
            goto L59
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            kotlin.ResultKt.m122984b(r9)
            r9 = r8
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r9 = r9.isEmpty()
            if (r9 != 0) goto L83
            la.c r9 = r6.client
            la.a r7 = r9.m136656v(r7)
            r0.f311923d = r6
            r0.f311924e = r8
            r0.f311927h = r3
            java.lang.Object r9 = r7.m136637f(r0)
            if (r9 != r1) goto L59
            return r1
        L59:
            ma.e r9 = (ma.C46469e) r9
            la.c r7 = r6.client
            ma.l0 r7 = r7.getExecutionContext()
            la.f$a r0 = la.C43328f.INSTANCE
            ma.l0$b r7 = r7.mo146420b(r0)
            la.f r7 = (la.C43328f) r7
            if (r7 == 0) goto L7e
            xv3.o0 r0 = r7.getCoroutineScope()
            if (r0 == 0) goto L7e
            uz2.i$c r3 = new uz2.i$c
            r7 = 0
            r3.<init>(r8, r6, r7)
            r4 = 3
            r5 = 0
            r1 = 0
            r2 = 0
            xv3.C84078i.m264603d(r0, r1, r2, r3, r4, r5)
        L7e:
            aw3.i r6 = aw3.C5608k.m25661L(r9)
            return r6
        L83:
            la.c r6 = r6.client
            la.a r6 = r6.m136656v(r7)
            aw3.i r6 = r6.m136642k()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: uz2.C76868i.mo89433c(ma.q0, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // uz2.InterfaceC76867h
    /* renamed from: d */
    public <D extends InterfaceC46510y0.a> Object mo89434d(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull C76869j c76869j, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation) {
        return m240770i(interfaceC46510y0, c76869j).m136642k();
    }

    @NotNull
    /* renamed from: e */
    public final Map<String, String> m240766e(@NotNull AbstractC78634e batching) {
        String batchKey;
        Intrinsics.checkNotNullParameter(batching, "batching");
        if (batching instanceof AbstractC78634e.b) {
            batchKey = null;
        } else if (batching instanceof AbstractC78634e.a) {
            batchKey = "timedOnlyBatch";
        } else {
            if (!(batching instanceof AbstractC78634e.Key)) {
                throw new NoWhenBranchMatchedException();
            }
            batchKey = ((AbstractC78634e.Key) batching).getBatchKey();
        }
        return C41076s.m123584f(TuplesKt.m122991a("batchKey", batchKey));
    }

    @NotNull
    /* renamed from: f */
    public final EnumC68109j m240767f(@NotNull EnumC76865f fetchStrategy) {
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        return C76866g.m240765a(fetchStrategy);
    }

    @NotNull
    /* renamed from: g */
    public final C71937b m240768g(@NotNull EnumC81214a cacheStrategy) {
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        C71937b.a aVarM224529a = C71937b.INSTANCE.m224529a();
        int i14 = a.f311922a[cacheStrategy.ordinal()];
        if (i14 == 1) {
            aVarM224529a.m224526a("do-not-store", InterfaceC20301b.a.f69438p);
        } else if (i14 == 2) {
            aVarM224529a.m224526a("skip_sql_cache", InterfaceC20301b.a.f69438p);
        } else {
            if (i14 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            Unit unit = Unit.f159932a;
        }
        return aVarM224529a.m224528c();
    }

    /* renamed from: h */
    public final List<HttpHeader> m240769h(List<? extends Map<String, String>> headers) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = headers.iterator();
        while (it.hasNext()) {
            Map map = (Map) it.next();
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                HttpHeader httpHeader = str2 != null ? new HttpHeader(str, str2) : null;
                if (httpHeader != null) {
                    arrayList2.add(httpHeader);
                }
            }
            C41068k.m123544E(arrayList, arrayList2);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: i */
    public final <D extends InterfaceC46510y0.a> C43323a<D> m240770i(@NotNull InterfaceC46510y0<D> query, @NotNull C76869j queryConfig) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(queryConfig, "queryConfig");
        C71937b c71937bM240768g = m240768g(queryConfig.getCacheStrategy());
        EnumC68109j enumC68109jM240767f = m240767f(queryConfig.getFetchStrategy());
        Map<String, String> mapM240766e = m240766e(queryConfig.getBatching());
        ViewMetadata viewMetadata = queryConfig.getViewMetadata();
        return ((C43323a) C68114o.m213788a((InterfaceC46492p0) C68114o.m213793f(this.client.m136657x(query), enumC68109jM240767f), c71937bM240768g)).m136640i(m240769h(C41063f.m123532s(mapM240766e, viewMetadata != null ? C6672c.m28990a(viewMetadata) : null))).m136636e(Boolean.valueOf(queryConfig.getEnableAutoPersistedQueries()));
    }

    @Deprecated
    @NotNull
    /* renamed from: j */
    public final <D extends InterfaceC46510y0.a> C43323a<D> m240771j(@NotNull InterfaceC46510y0<D> query, @NotNull AbstractC78634e batching, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, boolean enableAutoPersistedQueries) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(batching, "batching");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        C71937b c71937bM240768g = m240768g(cacheStrategy);
        EnumC68109j enumC68109jM240767f = m240767f(fetchStrategy);
        return ((C43323a) C68114o.m213788a((InterfaceC46492p0) C68114o.m213793f(this.client.m136657x(query), enumC68109jM240767f), c71937bM240768g)).m136640i(m240769h(C41063f.m123531r(m240766e(batching)))).m136636e(Boolean.valueOf(enableAutoPersistedQueries));
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final C43325c getClient() {
        return this.client;
    }
}
