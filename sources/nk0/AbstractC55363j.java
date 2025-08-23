package nk0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84103o0;

/* compiled from: UseCase.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0000*\u0006\b\u0001\u0010\u0002 \u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J \u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t2\b\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0086@¢\u0006\u0004\b\n\u0010\u000bJ\u001c\u0010\f\u001a\u0004\u0018\u00018\u00012\b\u0010\b\u001a\u0004\u0018\u00018\u0000H¦@¢\u0006\u0004\b\f\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lnk0/j;", "T", "P", "", "Lxv3/k0;", "dispatcher", "<init>", "(Lxv3/k0;)V", "input", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "b", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/k0;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nk0.j */
/* loaded from: classes17.dex */
public abstract class AbstractC55363j<T, P> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* compiled from: UseCase.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.checkout.domain.UseCase", m123675f = "UseCase.kt", m123676l = {13}, m123677m = "execute")
    /* renamed from: nk0.j$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f219218d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC55363j<T, P> f219219e;

        /* renamed from: f */
        public int f219220f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC55363j<? super T, ? extends P> abstractC55363j, Continuation<? super a> continuation) {
            super(continuation);
            this.f219219e = abstractC55363j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f219218d = obj;
            this.f219220f |= Integer.MIN_VALUE;
            return this.f219219e.m172449b(null, this);
        }
    }

    /* compiled from: UseCase.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010\u0000 \u0001*\u00020\u0001H\n"}, m122960d2 = {"P", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.checkout.domain.UseCase$execute$result$1", m123675f = "UseCase.kt", m123676l = {14}, m123677m = "invokeSuspend")
    /* renamed from: nk0.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super P>, Object> {

        /* renamed from: d */
        public int f219221d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC55363j<T, P> f219222e;

        /* renamed from: f */
        public final /* synthetic */ T f219223f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(AbstractC55363j<? super T, ? extends P> abstractC55363j, T t14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f219222e = abstractC55363j;
            this.f219223f = t14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f219222e, this.f219223f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f219221d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            AbstractC55363j<T, P> abstractC55363j = this.f219222e;
            T t14 = this.f219223f;
            this.f219221d = 1;
            Object objMo172434a = abstractC55363j.mo172434a(t14, this);
            return objMo172434a == objM68194g ? objM68194g : objMo172434a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super P> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public AbstractC55363j(@NotNull AbstractC84087k0 dispatcher) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        this.dispatcher = dispatcher;
    }

    /* renamed from: a */
    public abstract Object mo172434a(T t14, @NotNull Continuation<? super P> continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m172449b(T r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super com.expedia.bookings.platformfeatures.result.EGResult<? extends P>> r7) throws com.p063eg.checkout.domain.DataNotPresentException {
        /*
            r5 = this;
            boolean r0 = r7 instanceof nk0.AbstractC55363j.a
            if (r0 == 0) goto L13
            r0 = r7
            nk0.j$a r0 = (nk0.AbstractC55363j.a) r0
            int r1 = r0.f219220f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f219220f = r1
            goto L18
        L13:
            nk0.j$a r0 = new nk0.j$a
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f219218d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f219220f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            kotlin.ResultKt.m122984b(r7)     // Catch: java.lang.Exception -> L2a
            goto L47
        L2a:
            r5 = move-exception
            goto L52
        L2c:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L34:
            kotlin.ResultKt.m122984b(r7)
            xv3.k0 r7 = r5.dispatcher     // Catch: java.lang.Exception -> L2a
            nk0.j$b r2 = new nk0.j$b     // Catch: java.lang.Exception -> L2a
            r2.<init>(r5, r6, r3)     // Catch: java.lang.Exception -> L2a
            r0.f219220f = r4     // Catch: java.lang.Exception -> L2a
            java.lang.Object r7 = xv3.C84078i.m264606g(r7, r2, r0)     // Catch: java.lang.Exception -> L2a
            if (r7 != r1) goto L47
            return r1
        L47:
            if (r7 == 0) goto L4f
            com.expedia.bookings.platformfeatures.result.EGResult$Success r5 = new com.expedia.bookings.platformfeatures.result.EGResult$Success     // Catch: java.lang.Exception -> L2a
            r5.<init>(r7)     // Catch: java.lang.Exception -> L2a
            return r5
        L4f:
            com.eg.checkout.domain.DataNotPresentException r5 = com.p063eg.checkout.domain.DataNotPresentException.f44428d     // Catch: java.lang.Exception -> L2a
            throw r5     // Catch: java.lang.Exception -> L2a
        L52:
            com.expedia.bookings.platformfeatures.result.EGResult$Error r6 = new com.expedia.bookings.platformfeatures.result.EGResult$Error
            r6.<init>(r3, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: nk0.AbstractC55363j.m172449b(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
