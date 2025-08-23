package p401l7;

import aw3.InterfaceC5604i;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Pager.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u00020\u0001BM\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u0007\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n0\t¢\u0006\u0004\b\f\u0010\rB7\b\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\n0\t¢\u0006\u0004\b\f\u0010\u000eR)\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00100\u000f8\u0006¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0017"}, m122960d2 = {"Ll7/j0;", "", "Key", "Value", "Ll7/k0;", "config", "initialKey", "Ll7/p0;", "remoteMediator", "Lkotlin/Function0;", "Ll7/n0;", "pagingSourceFactory", "<init>", "(Ll7/k0;Ljava/lang/Object;Ll7/p0;Lkotlin/jvm/functions/Function0;)V", "(Ll7/k0;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)V", "Law3/i;", "Ll7/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/i;", "()Law3/i;", "getFlow$annotations", "()V", CancelUrlParams.flow, "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.j0 */
/* loaded from: classes12.dex */
public final class C43171j0<Key, Value> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<C43175l0<Value>> flow;

    /* compiled from: Pager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.j0$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<Continuation<? super AbstractC43179n0<Key, Value>>, Object>, SuspendFunction {
        public a(Object obj) {
            super(1, obj, C43197w0.class, "create", "create(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(@NotNull Continuation<? super AbstractC43179n0<Key, Value>> continuation) {
            return ((C43197w0) this.receiver).m136357g(continuation);
        }
    }

    /* compiled from: Pager.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "Key", "Value", "Ll7/n0;", "<anonymous>", "()Ll7/n0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.Pager$flow$2", m123675f = "Pager.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: l7.j0$b */
    public static final class b extends SuspendLambda implements Function1<Continuation<? super AbstractC43179n0<Key, Value>>, Object> {

        /* renamed from: d */
        public int f172457d;

        /* renamed from: e */
        public final /* synthetic */ Function0<AbstractC43179n0<Key, Value>> f172458e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function0<? extends AbstractC43179n0<Key, Value>> function0, Continuation<? super b> continuation) {
            super(1, continuation);
            this.f172458e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
            return new b(this.f172458e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f172457d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            return this.f172458e.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super AbstractC43179n0<Key, Value>> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C43171j0(@NotNull C43173k0 config, Key key, AbstractC43183p0<Key, Value> abstractC43183p0, @NotNull Function0<? extends AbstractC43179n0<Key, Value>> pagingSourceFactory) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
        this.flow = new C43161e0(pagingSourceFactory instanceof C43197w0 ? new a(pagingSourceFactory) : new b(pagingSourceFactory, null), key, config, abstractC43183p0).m136118i();
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5604i<C43175l0<Value>> m136234a() {
        return this.flow;
    }

    public /* synthetic */ C43171j0(C43173k0 c43173k0, Object obj, Function0 function0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c43173k0, (i14 & 2) != 0 ? null : obj, function0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C43171j0(@NotNull C43173k0 config, Key key, @NotNull Function0<? extends AbstractC43179n0<Key, Value>> pagingSourceFactory) {
        this(config, key, null, pagingSourceFactory);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(pagingSourceFactory, "pagingSourceFactory");
    }
}
