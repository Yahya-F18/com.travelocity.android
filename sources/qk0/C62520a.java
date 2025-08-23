package qk0;

import aw3.InterfaceC5606j;
import com.expedia.bookings.apollographql.Checkout.AbandonBookingMutation;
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

/* compiled from: AbandonBookingNetworkService.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0086@¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lqk0/a;", "", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "graphqlClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "sessionId", "sessionToken", "Lcom/expedia/bookings/apollographql/Checkout/AbandonBookingMutation$AbandonBooking;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "b", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.a */
/* loaded from: classes17.dex */
public final class C62520a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GraphqlClient graphqlClient;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BexApiContextInputProvider contextProvider;

    /* compiled from: AbandonBookingNetworkService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.network.AbandonBookingNetworkService", m123675f = "AbandonBookingNetworkService.kt", m123676l = {25}, m123677m = AbandonBookingMutation.OPERATION_NAME)
    /* renamed from: qk0.a$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f249067d;

        /* renamed from: e */
        public /* synthetic */ Object f249068e;

        /* renamed from: g */
        public int f249070g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f249068e = obj;
            this.f249070g |= Integer.MIN_VALUE;
            return C62520a.this.m194689a(null, null, this);
        }
    }

    /* compiled from: AbandonBookingNetworkService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qk0.a$b */
    public static final class b<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<AbandonBookingMutation.AbandonBooking> f249071d;

        public b(Ref.ObjectRef<AbandonBookingMutation.AbandonBooking> objectRef) {
            this.f249071d = objectRef;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(C46469e<AbandonBookingMutation.Data> c46469e, Continuation<? super Unit> continuation) {
            Ref.ObjectRef<AbandonBookingMutation.AbandonBooking> objectRef = this.f249071d;
            AbandonBookingMutation.Data data = (AbandonBookingMutation.Data) c46469e.data;
            objectRef.f160328d = data != null ? (T) data.getAbandonBooking() : null;
            return Unit.f159932a;
        }
    }

    public C62520a(@NotNull GraphqlClient graphqlClient, @NotNull BexApiContextInputProvider contextProvider) {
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
    public final java.lang.Object m194689a(@org.jetbrains.annotations.NotNull java.lang.String r11, java.lang.String r12, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.apollographql.Checkout.AbandonBookingMutation.AbandonBooking> r13) {
        /*
            r10 = this;
            boolean r0 = r13 instanceof qk0.C62520a.a
            if (r0 == 0) goto L13
            r0 = r13
            qk0.a$a r0 = (qk0.C62520a.a) r0
            int r1 = r0.f249070g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f249070g = r1
            goto L18
        L13:
            qk0.a$a r0 = new qk0.a$a
            r0.<init>(r13)
        L18:
            java.lang.Object r13 = r0.f249068e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f249070g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.f249067d
            kotlin.jvm.internal.Ref$ObjectRef r10 = (kotlin.jvm.internal.Ref.ObjectRef) r10
            kotlin.ResultKt.m122984b(r13)
            goto L66
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            kotlin.ResultKt.m122984b(r13)
            com.expedia.bookings.services.graphql.BexApiContextInputProvider r13 = r10.contextProvider
            md0.u40 r13 = r13.getContextInput()
            com.expedia.bookings.apollographql.type.ContextInput r13 = com.expedia.tempGraphQLDataConverters.CommonGraphQLMapperKt.toMapped(r13)
            com.expedia.bookings.apollographql.Checkout.AbandonBookingMutation r5 = qk0.C62521b.m194691a(r11, r12, r13)
            kotlin.jvm.internal.Ref$ObjectRef r11 = new kotlin.jvm.internal.Ref$ObjectRef
            r11.<init>()
            com.expedia.bookings.services.graphql.GraphqlClient r4 = r10.graphqlClient
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            aw3.i r10 = com.expedia.bookings.services.graphql.GraphqlClient.DefaultImpls.mutate$default(r4, r5, r6, r7, r8, r9)
            qk0.a$b r12 = new qk0.a$b
            r12.<init>(r11)
            r0.f249067d = r11
            r0.f249070g = r3
            java.lang.Object r10 = r10.collect(r12, r0)
            if (r10 != r1) goto L65
            return r1
        L65:
            r10 = r11
        L66:
            T r10 = r10.f160328d
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: qk0.C62520a.m194689a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
