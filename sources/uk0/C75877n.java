package uk0;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphqlClient;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;
import p207ed.ConfirmationSummaryQuery;

/* compiled from: ConfirmationSummaryRepo.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u0004\u0018\u00010\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Luk0/n;", "", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "apolloClient", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "<init>", "(Lcom/expedia/bookings/services/graphql/GraphqlClient;Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;)V", "", "orderId", "Law3/i;", "b", "(Ljava/lang/String;)Law3/i;", "Led/a$e;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Led/a$e;)Ljava/lang/String;", "", "Led/a$d;", "items", "d", "(Ljava/util/List;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uk0.n */
/* loaded from: classes17.dex */
public final class C75877n {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final GraphqlClient apolloClient;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BexApiContextInputProvider contextInputProvider;

    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uk0.n$a */
    public static final class a implements InterfaceC5604i<String> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5604i f307324d;

        /* renamed from: e */
        public final /* synthetic */ C75877n f307325e;

        /* compiled from: Emitters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: uk0.n$a$a, reason: collision with other inner class name */
        public static final class C90188a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5606j f307326d;

            /* renamed from: e */
            public final /* synthetic */ C75877n f307327e;

            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @DebugMetadata(m123674c = "com.eg.checkout.presentation.confirmation.ConfirmationSummaryRepo$getConfirmationSummaryData$$inlined$map$1$2", m123675f = "ConfirmationSummaryRepo.kt", m123676l = {50}, m123677m = "emit")
            /* renamed from: uk0.n$a$a$a, reason: collision with other inner class name */
            public static final class C90189a extends ContinuationImpl {

                /* renamed from: d */
                public /* synthetic */ Object f307328d;

                /* renamed from: e */
                public int f307329e;

                public C90189a(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f307328d = obj;
                    this.f307329e |= Integer.MIN_VALUE;
                    return C90188a.this.emit(null, this);
                }
            }

            public C90188a(InterfaceC5606j interfaceC5606j, C75877n c75877n) {
                this.f307326d = interfaceC5606j;
                this.f307327e = c75877n;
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
                    boolean r0 = r6 instanceof uk0.C75877n.a.C90188a.C90189a
                    if (r0 == 0) goto L13
                    r0 = r6
                    uk0.n$a$a$a r0 = (uk0.C75877n.a.C90188a.C90189a) r0
                    int r1 = r0.f307329e
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.f307329e = r1
                    goto L18
                L13:
                    uk0.n$a$a$a r0 = new uk0.n$a$a$a
                    r0.<init>(r6)
                L18:
                    java.lang.Object r6 = r0.f307328d
                    java.lang.Object r1 = du3.C23268a.m68194g()
                    int r2 = r0.f307329e
                    r3 = 1
                    if (r2 == 0) goto L31
                    if (r2 != r3) goto L29
                    kotlin.ResultKt.m122984b(r6)
                    goto L4b
                L29:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L31:
                    kotlin.ResultKt.m122984b(r6)
                    aw3.j r6 = r4.f307326d
                    ma.e r5 = (ma.C46469e) r5
                    uk0.n r4 = r4.f307327e
                    D extends ma.u0$a r5 = r5.data
                    ed.a$e r5 = (p207ed.ConfirmationSummaryQuery.Data) r5
                    java.lang.String r4 = uk0.C75877n.m237689a(r4, r5)
                    r0.f307329e = r3
                    java.lang.Object r4 = r6.emit(r4, r0)
                    if (r4 != r1) goto L4b
                    return r1
                L4b:
                    kotlin.Unit r4 = kotlin.Unit.f159932a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: uk0.C75877n.a.C90188a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public a(InterfaceC5604i interfaceC5604i, C75877n c75877n) {
            this.f307324d = interfaceC5604i;
            this.f307325e = c75877n;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super String> interfaceC5606j, Continuation continuation) {
            Object objCollect = this.f307324d.collect(new C90188a(interfaceC5606j, this.f307325e), continuation);
            return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
        }
    }

    /* compiled from: ConfirmationSummaryRepo.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Law3/j;", "", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.presentation.confirmation.ConfirmationSummaryRepo$getConfirmationSummaryData$2", m123675f = "ConfirmationSummaryRepo.kt", m123676l = {25}, m123677m = "invokeSuspend")
    /* renamed from: uk0.n$b */
    public static final class b extends SuspendLambda implements Function3<InterfaceC5606j<? super String>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f307331d;

        /* renamed from: e */
        public /* synthetic */ Object f307332e;

        public b(Continuation<? super b> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(InterfaceC5606j<? super String> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            b bVar = new b(continuation);
            bVar.f307332e = interfaceC5606j;
            return bVar.invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f307331d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5606j interfaceC5606j = (InterfaceC5606j) this.f307332e;
                this.f307331d = 1;
                if (interfaceC5606j.emit(null, this) == objM68194g) {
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

    public C75877n(@NotNull GraphqlClient apolloClient, @NotNull BexApiContextInputProvider contextInputProvider) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        this.apolloClient = apolloClient;
        this.contextInputProvider = contextInputProvider;
    }

    @NotNull
    /* renamed from: b */
    public final InterfaceC5604i<String> m237690b(@NotNull String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        return C5608k.m25688g(new a(GraphqlClient.DefaultImpls.query$default(this.apolloClient, new ConfirmationSummaryQuery(this.contextInputProvider.createContextInput(C41063f.m123527n()), orderId, null, 4, null), null, null, 6, null), this), new b(null));
    }

    /* renamed from: c */
    public final String m237691c(ConfirmationSummaryQuery.Data data) {
        ConfirmationSummaryQuery.ConfirmationSummary cVarM72643a;
        List<ConfirmationSummaryQuery.ConfirmationSummarySection> listM72636c;
        if (data == null || (cVarM72643a = data.getConfirmationSummary()) == null || (listM72636c = cVarM72643a.m72636c()) == null) {
            return null;
        }
        return m237692d(listM72636c);
    }

    /* renamed from: d */
    public final String m237692d(List<ConfirmationSummaryQuery.ConfirmationSummarySection> items) {
        for (ConfirmationSummaryQuery.ConfirmationSummarySection dVar : items) {
            String strM72642c = dVar.getConfirmationSummarySectionValue();
            int i14 = 0;
            while (true) {
                if (i14 < strM72642c.length()) {
                    if (!Character.isDigit(strM72642c.charAt(i14))) {
                        break;
                    }
                    i14++;
                } else if (C41405k.m130413P(dVar.getConfirmationSummarySectionValue(), "7", false, 2, null)) {
                    return dVar.getConfirmationSummarySectionValue();
                }
            }
        }
        return null;
    }
}
