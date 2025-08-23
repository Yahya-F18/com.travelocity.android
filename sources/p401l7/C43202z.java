package p401l7;

import aw3.C5608k;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43159d0;
import xv3.InterfaceC84103o0;

/* compiled from: CachedPagingData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B)\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0015\u0010\fR\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, m122960d2 = {"Ll7/z;", "", "T", "Lxv3/o0;", "scope", "Ll7/l0;", LocalState.JSON_PROPERTY_PARENT, "Ll7/a;", "tracker", "<init>", "(Lxv3/o0;Ll7/l0;Ll7/a;)V", "b", "()Ll7/l0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/o0;", "getScope", "()Lxv3/o0;", "Ll7/l0;", "getParent", "Ll7/b;", "Ll7/b;", "accumulated", "Ll7/a;", "d", "()Ll7/a;", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: l7.z */
/* loaded from: classes12.dex */
public final class C43202z<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 scope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C43175l0<T> parent;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C43154b<T> accumulated;

    /* compiled from: CachedPagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"", "T", "Law3/j;", "Ll7/d0;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.MulticastedPagingData$asPagingData$1", m123675f = "CachedPagingData.kt", m123676l = {51}, m123677m = "invokeSuspend")
    /* renamed from: l7.z$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC43159d0<T>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172708d;

        /* renamed from: e */
        public final /* synthetic */ C43202z<T> f172709e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C43202z<T> c43202z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f172709e = c43202z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new a(this.f172709e, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC5606j<? super AbstractC43159d0<T>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            int i14 = this.f172708d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f172709e.m136371d();
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: CachedPagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m122960d2 = {"", "T", "Law3/j;", "Ll7/d0;", "", "it", "", "<anonymous>", "(Law3/j;Ljava/lang/Throwable;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.paging.MulticastedPagingData$asPagingData$2", m123675f = "CachedPagingData.kt", m123676l = {53}, m123677m = "invokeSuspend")
    /* renamed from: l7.z$b */
    public static final class b extends SuspendLambda implements Function3<InterfaceC5606j<? super AbstractC43159d0<T>>, Throwable, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172710d;

        /* renamed from: e */
        public final /* synthetic */ C43202z<T> f172711e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C43202z<T> c43202z, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f172711e = c43202z;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(@NotNull InterfaceC5606j<? super AbstractC43159d0<T>> interfaceC5606j, Throwable th4, Continuation<? super Unit> continuation) {
            return new b(this.f172711e, continuation).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            int i14 = this.f172710d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f172711e.m136371d();
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }
    }

    /* compiled from: CachedPagingData.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "T", "Ll7/d0$b;", "g", "()Ll7/d0$b;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: l7.z$c */
    public static final class c extends Lambda implements Function0<AbstractC43159d0.b<T>> {

        /* renamed from: d */
        public final /* synthetic */ C43202z<T> f172712d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C43202z<T> c43202z) {
            super(0);
            this.f172712d = c43202z;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final AbstractC43159d0.b<T> invoke() {
            return this.f172712d.accumulated.m136072f();
        }
    }

    public C43202z(@NotNull InterfaceC84103o0 scope, @NotNull C43175l0<T> parent, InterfaceC43151a interfaceC43151a) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.scope = scope;
        this.parent = parent;
        this.accumulated = new C43154b<>(parent.m136247d(), scope);
    }

    @NotNull
    /* renamed from: b */
    public final C43175l0<T> m136369b() {
        return new C43175l0<>(C5608k.m25668S(C5608k.m25671V(this.accumulated.m136073g(), new a(this, null)), new b(this, null)), this.parent.getUiReceiver(), this.parent.getHintReceiver(), new c(this));
    }

    /* renamed from: c */
    public final Object m136370c(@NotNull Continuation<? super Unit> continuation) {
        this.accumulated.m136071e();
        return Unit.f159932a;
    }

    /* renamed from: d */
    public final InterfaceC43151a m136371d() {
        return null;
    }
}
