package qk0;

import aw3.InterfaceC5606j;
import com.expedia.bookings.apollographql.Checkout.OKCCCheckoutSessionValidateMutation;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import ma.C46469e;
import org.jetbrains.annotations.NotNull;

/* compiled from: OKCCNetworkService.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lqk0/j;", "", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "graphqlClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "sessionId", "Lcom/expedia/bookings/apollographql/Checkout/OKCCCheckoutSessionValidateMutation$Data;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "b", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.j */
/* loaded from: classes17.dex */
public final class C62529j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GraphqlClient graphqlClient;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BexApiContextInputProvider contextProvider;

    /* compiled from: OKCCNetworkService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.network.OKCCNetworkService", m123675f = "OKCCNetworkService.kt", m123676l = {22}, m123677m = "validateCheckoutSession")
    /* renamed from: qk0.j$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f249106d;

        /* renamed from: e */
        public /* synthetic */ Object f249107e;

        /* renamed from: g */
        public int f249109g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f249107e = obj;
            this.f249109g |= Integer.MIN_VALUE;
            return C62529j.this.m194707a(null, this);
        }
    }

    /* compiled from: OKCCNetworkService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qk0.j$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<OKCCCheckoutSessionValidateMutation.Data> f249110d;

        public b(Ref.ObjectRef<OKCCCheckoutSessionValidateMutation.Data> objectRef) {
            this.f249110d = objectRef;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(C46469e<OKCCCheckoutSessionValidateMutation.Data> c46469e, Continuation<? super Unit> continuation) {
            this.f249110d.f160328d = (T) c46469e.data;
            return Unit.f159932a;
        }
    }

    public C62529j(@NotNull GraphqlClient graphqlClient, @NotNull BexApiContextInputProvider contextProvider) {
        Intrinsics.checkNotNullParameter(graphqlClient, "graphqlClient");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        this.graphqlClient = graphqlClient;
        this.contextProvider = contextProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m194707a(@org.jetbrains.annotations.NotNull java.lang.String r11, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.apollographql.Checkout.OKCCCheckoutSessionValidateMutation.Data> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof qk0.C62529j.a
            if (r0 == 0) goto L13
            r0 = r12
            qk0.j$a r0 = (qk0.C62529j.a) r0
            int r1 = r0.f249109g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f249109g = r1
            goto L18
        L13:
            qk0.j$a r0 = new qk0.j$a
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.f249107e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f249109g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.f249106d
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref.ObjectRef) r10
            kotlin.ResultKt.m122984b(r12)
            goto L66
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            kotlin.ResultKt.m122984b(r12)
            com.expedia.bookings.services.graphql.BexApiContextInputProvider r12 = r10.contextProvider
            md0.u40 r12 = r12.getContextInput()
            com.expedia.bookings.apollographql.type.ContextInput r12 = com.expedia.tempGraphQLDataConverters.CommonGraphQLMapperKt.toMapped(r12)
            com.expedia.bookings.apollographql.Checkout.OKCCCheckoutSessionValidateMutation r5 = qk0.C62530k.m194709a(r11, r12)
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            com.expedia.bookings.services.graphql.GraphqlClient r4 = r10.graphqlClient
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            aw3.i r10 = com.expedia.bookings.services.graphql.GraphqlClient.DefaultImpls.mutate$default(r4, r5, r6, r7, r8, r9)
            qk0.j$b r12 = new qk0.j$b
            r12.<init>(r11)
            r0.f249106d = r11
            r0.f249109g = r3
            java.lang.Object r10 = r10.collect(r12, r0)
            if (r10 != r1) goto L65
            return r1
        L65:
            r10 = r11
        L66:
            T r10 = r10.f160328d
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: qk0.C62529j.m194707a(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
