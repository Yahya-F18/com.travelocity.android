package p401l7;

import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.C84078i;
import xv3.InterfaceC84103o0;

/* compiled from: SuspendingPagingSourceFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u0004J\u001f\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR&\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m122960d2 = {"Ll7/w0;", "", "Key", "Value", "Lkotlin/Function0;", "Ll7/n0;", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "()Ll7/n0;", "Lxv3/k0;", "d", "Lxv3/k0;", "dispatcher", "e", "Lkotlin/jvm/functions/Function0;", "delegate", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.w0 */
/* loaded from: classes12.dex */
public final class C43197w0<Key, Value> implements Function0<AbstractC43179n0<Key, Value>> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function0<AbstractC43179n0<Key, Value>> delegate;

    /* compiled from: SuspendingPagingSourceFactory.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "Key", "Value", "Lxv3/o0;", "Ll7/n0;", "<anonymous>", "(Lxv3/o0;)Ll7/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.SuspendingPagingSourceFactory$create$2", m123675f = "SuspendingPagingSourceFactory.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l7.w0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super AbstractC43179n0<Key, Value>>, Object> {

        /* renamed from: d */
        public int f172696d;

        /* renamed from: e */
        public final /* synthetic */ C43197w0<Key, Value> f172697e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C43197w0<Key, Value> c43197w0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f172697e = c43197w0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f172697e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f172696d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return this.f172697e.delegate.invoke();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super AbstractC43179n0<Key, Value>> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: g */
    public final Object m136357g(@NotNull Continuation<? super AbstractC43179n0<Key, Value>> continuation) {
        return C84078i.m264606g(this.dispatcher, new a(this, null), continuation);
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC43179n0<Key, Value> invoke() {
        return this.delegate.invoke();
    }
}
