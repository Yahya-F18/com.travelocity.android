package com.expedia.bookings.androidcommon.utils.network.client;

import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.services.graphql.GraphqlClient;
import du3.C23268a;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import ma.Error;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: FakeGraphqlClient.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0010\b\u0002\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b¢\u0006\u0004\b\n\u0010\u000bJW\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u0015\"\b\b\u0000\u0010\r*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0017\u0010\u0018JW\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00160\u0015\"\b\b\u0000\u0010\r*\u00020\u00192\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00042\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001fR\u001c\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 ¨\u0006!"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/network/client/FakeGraphqlClient;", "Lcom/expedia/bookings/services/graphql/GraphqlClient;", "", "data", "", "Lma/h0;", "errors", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Object;Ljava/util/List;Ljava/lang/Exception;)V", "Lma/y0$a;", "D", "Lma/y0;", "q", "Lna/f;", "headers", "", "", "additionalData", "Law3/i;", "Lma/e;", "query", "(Lma/y0;Ljava/util/List;Ljava/util/Map;)Law3/i;", "Lma/q0$a;", "Lma/q0;", "mutation", "mutate", "(Lma/q0;Ljava/util/List;Ljava/util/Map;)Law3/i;", "Ljava/lang/Object;", "Ljava/util/List;", "Ljava/lang/Exception;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FakeGraphqlClient implements GraphqlClient {
    public static final int $stable = 8;
    private final Object data;
    private final List<Error> errors;
    private final Exception exception;

    /* JADX INFO: Add missing generic type declarations: [D] */
    /* compiled from: FakeGraphqlClient.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"Lma/y0$a;", "D", "Law3/j;", "Lma/e;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.expedia.bookings.androidcommon.utils.network.client.FakeGraphqlClient$query$1", m123675f = "FakeGraphqlClient.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: com.expedia.bookings.androidcommon.utils.network.client.FakeGraphqlClient$query$1 */
    public static final class C106511<D> extends SuspendLambda implements Function2<InterfaceC5606j<? super C46469e<D>>, Continuation<? super Unit>, Object> {
        int label;

        public C106511(Continuation<? super C106511> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C106511(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC5606j<? super C46469e<D>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((C106511) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Exception {
            C23268a.m68194g();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            throw new Exception();
        }
    }

    public FakeGraphqlClient() {
        this(null, null, null, 7, null);
    }

    @Override // com.expedia.bookings.services.graphql.GraphqlClient
    @NotNull
    public <D extends InterfaceC46494q0.a> InterfaceC5604i<C46469e<D>> mutate(@NotNull InterfaceC46494q0<D> mutation, @NotNull List<HttpHeader> headers, Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(mutation, "mutation");
        Intrinsics.checkNotNullParameter(headers, "headers");
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        Object obj = this.data;
        return C5608k.m25661L(new C46469e.a(mutation, uuidRandomUUID, obj instanceof InterfaceC46494q0.a ? (InterfaceC46494q0.a) obj : null).m146413d(this.errors).m146411b());
    }

    @Override // com.expedia.bookings.services.graphql.GraphqlClient
    @NotNull
    public <D extends InterfaceC46510y0.a> InterfaceC5604i<C46469e<D>> query(@NotNull InterfaceC46510y0<D> q14, @NotNull List<HttpHeader> headers, Map<String, String> additionalData) {
        Intrinsics.checkNotNullParameter(q14, "q");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (this.exception != null) {
            return C5608k.m25659J(new C106511(null));
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
        Object obj = this.data;
        return C5608k.m25661L(new C46469e.a(q14, uuidRandomUUID, obj instanceof InterfaceC46510y0.a ? (InterfaceC46510y0.a) obj : null).m146413d(this.errors).m146411b());
    }

    public FakeGraphqlClient(Object obj, List<Error> list, Exception exc) {
        this.data = obj;
        this.errors = list;
        this.exception = exc;
    }

    public /* synthetic */ FakeGraphqlClient(Object obj, List list, Exception exc, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : obj, (i14 & 2) != 0 ? null : list, (i14 & 4) != 0 ? null : exc);
    }
}
