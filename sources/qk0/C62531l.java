package qk0;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PublishInteractionNetworkService.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lqk0/l;", "", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "Lqk0/i;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqk0/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "b", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qk0.l */
/* loaded from: classes17.dex */
public final class C62531l {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GraphQLCoroutinesClient client;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BexApiContextInputProvider contextInputProvider;

    /* compiled from: PublishInteractionNetworkService.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.network.PublishInteractionNetworkService", m123675f = "PublishInteractionNetworkService.kt", m123676l = {27}, m123677m = "publishInteractionEvent")
    /* renamed from: qk0.l$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f249113d;

        /* renamed from: f */
        public int f249115f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f249113d = obj;
            this.f249115f |= Integer.MIN_VALUE;
            return C62531l.this.m194711a(null, this);
        }
    }

    public C62531l(@NotNull GraphQLCoroutinesClient client, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.client = client;
        this.contextInputProvider = contextInputProvider;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m194711a(@org.jetbrains.annotations.NotNull qk0.InteractionEvent r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.String> r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof qk0.C62531l.a
            if (r0 == 0) goto L14
            r0 = r15
            qk0.l$a r0 = (qk0.C62531l.a) r0
            int r1 = r0.f249115f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f249115f = r1
        L12:
            r5 = r0
            goto L1a
        L14:
            qk0.l$a r0 = new qk0.l$a
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r5.f249113d
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r5.f249115f
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            kotlin.ResultKt.m122984b(r15)
            goto L9a
        L2b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L33:
            kotlin.ResultKt.m122984b(r15)
            com.expedia.bookings.apollographql.Checkout.CheckoutPublishInteractionMutation r6 = new com.expedia.bookings.apollographql.Checkout.CheckoutPublishInteractionMutation
            com.expedia.bookings.services.graphql.BexApiContextInputProvider r15 = r13.contextInputProvider
            md0.u40 r15 = r15.getContextInput()
            com.expedia.bookings.apollographql.type.ContextInput r7 = com.expedia.tempGraphQLDataConverters.CommonGraphQLMapperKt.toMapped(r15)
            ma.w0$b r15 = ma.AbstractC46506w0.INSTANCE
            java.lang.String r1 = r14.getErrorToken()
            ma.w0 r8 = r15.m146519c(r1)
            com.expedia.bookings.apollographql.type.InteractionEventName r9 = r14.getEventName()
            java.lang.String r1 = r14.getOrderId()
            ma.w0 r10 = r15.m146519c(r1)
            java.lang.String r1 = r14.getSessionId()
            ma.w0$c r11 = r15.m146518b(r1)
            java.lang.String r1 = r14.getTripId()
            ma.w0 r12 = r15.m146519c(r1)
            r6.<init>(r7, r8, r9, r10, r11, r12)
            com.expedia.bookings.services.graphql.GraphQLCoroutinesClient r1 = r13.client
            na.f r13 = new na.f
            java.lang.String r15 = "x-page-id"
            java.lang.String r3 = r14.getPageLocation()
            r13.<init>(r15, r3)
            na.f r15 = new na.f
            java.lang.String r3 = "x-hcom-origin-id"
            java.lang.String r14 = r14.getPageLocation()
            r15.<init>(r3, r14)
            na.f[] r13 = new na.HttpHeader[]{r13, r15}
            java.util.List r3 = kotlin.collections.C41063f.m123530q(r13)
            r5.f249115f = r2
            r4 = 0
            r2 = r6
            r6 = 4
            r7 = 0
            java.lang.Object r15 = com.expedia.bookings.services.graphql.GraphQLCoroutinesClient.DefaultImpls.mutation$default(r1, r2, r3, r4, r5, r6, r7)
            if (r15 != r0) goto L9a
            return r0
        L9a:
            ma.e r15 = (ma.C46469e) r15
            D extends ma.u0$a r13 = r15.data
            com.expedia.bookings.apollographql.Checkout.CheckoutPublishInteractionMutation$Data r13 = (com.expedia.bookings.apollographql.Checkout.CheckoutPublishInteractionMutation.Data) r13
            if (r13 == 0) goto Lb3
            com.expedia.bookings.apollographql.Checkout.CheckoutPublishInteractionMutation$PublishInteractionEvent r13 = r13.getPublishInteractionEvent()
            if (r13 == 0) goto Lb3
            com.expedia.bookings.apollographql.Checkout.CheckoutPublishInteractionMutation$FeedbackMessage r13 = r13.getFeedbackMessage()
            if (r13 == 0) goto Lb3
            java.lang.String r13 = r13.getText()
            return r13
        Lb3:
            r13 = 0
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: qk0.C62531l.m194711a(qk0.i, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
