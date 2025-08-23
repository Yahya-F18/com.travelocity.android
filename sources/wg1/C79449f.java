package wg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import td0.UpdatePaymentMethodMutation;
import wg1.AbstractC79446c;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;
import yd0.ContextInput;
import yd0.UpdatePaymentMethodMutationRequestInput;
import yg1.InterfaceC85381a;

/* compiled from: UpdatePaymentMethodService.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0017"}, m122960d2 = {"Lwg1/f;", "", "Lyg1/a;", "clientProvider", "Lokhttp3/OkHttpClient;", "okHttpClient", "Lxv3/k0;", "dispatcher", "<init>", "(Lyg1/a;Lokhttp3/OkHttpClient;Lxv3/k0;)V", "Lyd0/h;", "contextInput", "Lyd0/v0;", "updatePaymentMethodRequestInput", "Lwg1/c;", "Ltd0/b$b;", "b", "(Lyd0/h;Lyd0/v0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/k0;", "Lla/c;", "Lla/c;", "client", "network_productionRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wg1.f */
/* loaded from: classes17.dex */
public final class C79449f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C43325c client;

    /* compiled from: UpdatePaymentMethodService.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lxv3/o0;", "Lwg1/c;", "Ltd0/b$b;", "<anonymous>", "(Lxv3/o0;)Lwg1/c;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.eg.securepaymentnetwork.network.UpdatePaymentMethodService$getCardType$2", m123675f = "UpdatePaymentMethodService.kt", m123676l = {31}, m123677m = "invokeSuspend")
    /* renamed from: wg1.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AbstractC79446c<? extends UpdatePaymentMethodMutation.Data>>, Object> {

        /* renamed from: d */
        public int f327661d;

        /* renamed from: e */
        public final /* synthetic */ UpdatePaymentMethodMutationRequestInput f327662e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f327663f;

        /* renamed from: g */
        public final /* synthetic */ C79449f f327664g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(UpdatePaymentMethodMutationRequestInput updatePaymentMethodMutationRequestInput, ContextInput contextInput, C79449f c79449f, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f327662e = updatePaymentMethodMutationRequestInput;
            this.f327663f = contextInput;
            this.f327664g = c79449f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f327662e, this.f327663f, this.f327664g, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC79446c<? extends UpdatePaymentMethodMutation.Data>> continuation) {
            return invoke2(interfaceC84103o0, (Continuation<? super AbstractC79446c<UpdatePaymentMethodMutation.Data>>) continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f327661d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C43323a c43323aM136656v = this.f327664g.client.m136656v(new UpdatePaymentMethodMutation(this.f327662e, this.f327663f));
                    this.f327661d = 1;
                    obj = c43323aM136656v.m136637f(this);
                    if (obj == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                C46469e c46469e = (C46469e) obj;
                UpdatePaymentMethodMutation.Data data = (UpdatePaymentMethodMutation.Data) c46469e.data;
                if (data != null && !c46469e.m146408a()) {
                    return new AbstractC79446c.Success(data, C79447d.m250560a(c46469e.errors));
                }
                return new AbstractC79446c.Error(null, C79447d.m250561b(c46469e.errors), C79447d.m250560a(c46469e.errors));
            } catch (Exception e14) {
                return new AbstractC79446c.Error(null, e14, null, 4, null);
            }
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC79446c<UpdatePaymentMethodMutation.Data>> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C79449f(@NotNull InterfaceC85381a clientProvider, @NotNull OkHttpClient okHttpClient, @NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(clientProvider, "clientProvider");
        Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
        this.client = InterfaceC85381a.a.m268283a(clientProvider, null, okHttpClient, 1, null);
    }

    /* renamed from: b */
    public final Object m250565b(@NotNull ContextInput contextInput, @NotNull UpdatePaymentMethodMutationRequestInput updatePaymentMethodMutationRequestInput, @NotNull Continuation<? super AbstractC79446c<UpdatePaymentMethodMutation.Data>> continuation) {
        return C84078i.m264606g(this.dispatcher, new a(updatePaymentMethodMutationRequestInput, contextInput, this, null), continuation);
    }
}
