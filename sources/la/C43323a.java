package la;

import aw3.InterfaceC5604i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.C46467d;
import ma.C46469e;
import ma.InterfaceC46484l0;
import ma.InterfaceC46492p0;
import ma.InterfaceC46502u0;
import ma.InterfaceC46502u0.a;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApolloCall.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00000\u0003B\u001f\b\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\tB\u001f\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\b\u0010\fJ*\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\r¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000e0\rH\u0007¢\u0006\u0004\b&\u0010%J\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0087@¢\u0006\u0004\b'\u0010(J\u0016\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00000\u000eH\u0086@¢\u0006\u0004\b)\u0010(R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n8F¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lla/a;", "Lma/u0$a;", "D", "Lma/p0;", "Lla/c;", "apolloClient", "Lma/d$a;", "requestBuilder", "<init>", "(Lla/c;Lma/d$a;)V", "Lma/u0;", "operation", "(Lla/c;Lma/u0;)V", "Law3/i;", "Lma/e;", CancelUrlParams.flow, "j", "(Law3/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/l0;", "executionContext", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/l0;)Lla/a;", "", "Lna/f;", "httpHeaders", "i", "(Ljava/util/List;)Lla/a;", "", "name", "value", "d", "(Ljava/lang/String;Ljava/lang/String;)Lla/a;", "", "enableAutoPersistedQueries", "e", "(Ljava/lang/Boolean;)Lla/a;", "k", "()Law3/i;", "l", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lla/c;", "getApolloClient$apollo_runtime_release", "()Lla/c;", "b", "Lma/d$a;", "h", "()Lma/u0;", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: la.a */
/* loaded from: classes12.dex */
public final class C43323a<D extends InterfaceC46502u0.a> implements InterfaceC46492p0<C43323a<D>> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43325c apolloClient;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C46467d.a<D> requestBuilder;

    /* compiled from: ApolloCall.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.apollographql.apollo.ApolloCall", m123675f = "ApolloCall.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF}, m123677m = "singleSuccessOrException")
    /* renamed from: la.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f173225d;

        /* renamed from: e */
        public final /* synthetic */ C43323a<D> f173226e;

        /* renamed from: f */
        public int f173227f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C43323a<D> c43323a, Continuation<? super a> continuation) {
            super(continuation);
            this.f173226e = c43323a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f173225d = obj;
            this.f173227f |= Integer.MIN_VALUE;
            return this.f173226e.m136641j(null, this);
        }
    }

    public C43323a(@NotNull C43325c apolloClient, @NotNull C46467d.a<D> requestBuilder) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(requestBuilder, "requestBuilder");
        this.apolloClient = apolloClient;
        this.requestBuilder = requestBuilder;
    }

    @Override // ma.InterfaceC46492p0
    @NotNull
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C43323a<D> mo136633a(@NotNull InterfaceC46484l0 executionContext) {
        Intrinsics.checkNotNullParameter(executionContext, "executionContext");
        this.requestBuilder.mo136633a(executionContext);
        return this;
    }

    @NotNull
    /* renamed from: d */
    public C43323a<D> m136635d(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.requestBuilder.m146384c(name, value);
        return this;
    }

    @NotNull
    /* renamed from: e */
    public C43323a<D> m136636e(Boolean enableAutoPersistedQueries) {
        this.requestBuilder.m146387f(enableAutoPersistedQueries);
        return this;
    }

    /* renamed from: f */
    public final Object m136637f(@NotNull Continuation<? super C46469e<D>> continuation) {
        return m136641j(m136642k(), continuation);
    }

    @Deprecated
    /* renamed from: g */
    public final Object m136638g(@NotNull Continuation<? super C46469e<D>> continuation) {
        return m136641j(m136643l(), continuation);
    }

    @NotNull
    /* renamed from: h */
    public final InterfaceC46502u0<D> m136639h() {
        return this.requestBuilder.m146397p();
    }

    @NotNull
    /* renamed from: i */
    public C43323a<D> m136640i(List<HttpHeader> httpHeaders) {
        this.requestBuilder.m146401t(httpHeaders);
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m136641j(aw3.InterfaceC5604i<ma.C46469e<D>> r5, kotlin.coroutines.Continuation<? super ma.C46469e<D>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof la.C43323a.a
            if (r0 == 0) goto L13
            r0 = r6
            la.a$a r0 = (la.C43323a.a) r0
            int r1 = r0.f173227f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f173227f = r1
            goto L18
        L13:
            la.a$a r0 = new la.a$a
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r4 = r0.f173225d
            java.lang.Object r6 = du3.C23268a.m68194g()
            int r1 = r0.f173227f
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L32
            if (r1 != r3) goto L2a
            kotlin.ResultKt.m122984b(r4)
            goto L3e
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.m122984b(r4)
            r0.f173227f = r3
            java.lang.Object r4 = aw3.C5608k.m25695j0(r5, r2, r0, r3, r2)
            if (r4 != r6) goto L3e
            return r6
        L3e:
            java.util.List r4 = (java.util.List) r4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r4.iterator()
        L50:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r4.next()
            r1 = r0
            ma.e r1 = (ma.C46469e) r1
            com.apollographql.apollo.exception.ApolloException r1 = r1.exception
            if (r1 == 0) goto L65
            r5.add(r0)
            goto L50
        L65:
            r6.add(r0)
            goto L50
        L69:
            kotlin.Pair r4 = new kotlin.Pair
            r4.<init>(r5, r6)
            java.lang.Object r5 = r4.m122967a()
            java.util.List r5 = (java.util.List) r5
            java.lang.Object r4 = r4.m122968b()
            java.util.List r4 = (java.util.List) r4
            int r6 = r4.size()
            r0 = 2
            if (r6 == 0) goto L92
            if (r6 != r3) goto L8a
            java.lang.Object r4 = kotlin.collections.CollectionsKt.m123361v0(r4)
            ma.e r4 = (ma.C46469e) r4
            return r4
        L8a:
            com.apollographql.apollo.exception.DefaultApolloException r4 = new com.apollographql.apollo.exception.DefaultApolloException
            java.lang.String r5 = "The operation returned multiple items, use .toFlow() instead of .execute()"
            r4.<init>(r5, r2, r0, r2)
            throw r4
        L92:
            int r4 = r5.size()
            if (r4 == 0) goto Lda
            if (r4 == r3) goto Ld3
            java.lang.Object r4 = kotlin.collections.CollectionsKt.m123361v0(r5)
            ma.e r4 = (ma.C46469e) r4
            ma.e$a r6 = r4.m146409b()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.List r5 = kotlin.collections.CollectionsKt.m123343m0(r5, r3)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            com.apollographql.apollo.exception.ApolloException r4 = r4.exception
            kotlin.jvm.internal.Intrinsics.m123812g(r4)
            java.util.Iterator r5 = r5.iterator()
        Lb5:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lca
            java.lang.Object r0 = r5.next()
            ma.e r0 = (ma.C46469e) r0
            com.apollographql.apollo.exception.ApolloException r0 = r0.exception
            kotlin.jvm.internal.Intrinsics.m123812g(r0)
            au3.C5427b.m25156a(r4, r0)
            goto Lb5
        Lca:
            ma.e$a r4 = r6.m146414e(r4)
            ma.e r4 = r4.m146411b()
            return r4
        Ld3:
            java.lang.Object r4 = kotlin.collections.CollectionsKt.m123361v0(r5)
            ma.e r4 = (ma.C46469e) r4
            return r4
        Lda:
            com.apollographql.apollo.exception.DefaultApolloException r4 = new com.apollographql.apollo.exception.DefaultApolloException
            java.lang.String r5 = "The operation did not emit any item, check your interceptor chain"
            r4.<init>(r5, r2, r0, r2)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: la.C43323a.m136641j(aw3.i, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: k */
    public final InterfaceC5604i<C46469e<D>> m136642k() {
        return this.apolloClient.m136647d(this.requestBuilder.m146385d(), false);
    }

    @Deprecated
    @NotNull
    /* renamed from: l */
    public final InterfaceC5604i<C46469e<D>> m136643l() {
        return ((C43323a) C43330h.m136726a(this, true)).apolloClient.m136647d(this.requestBuilder.m146385d(), true);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C43323a(@NotNull C43325c apolloClient, @NotNull InterfaceC46502u0<D> operation) {
        this(apolloClient, new C46467d.a(operation));
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(operation, "operation");
    }
}
