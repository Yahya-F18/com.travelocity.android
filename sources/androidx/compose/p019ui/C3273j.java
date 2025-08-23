package androidx.compose.p019ui;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.C76896e1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import xv3.C84056d2;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: SessionMutex.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0001\u0003B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B1\b\u0002\u0012&\u0010\b\u001a\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\u0005j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006`\u0007¢\u0006\u0004\b\t\u0010\nJ]\u0010\u0015\u001a\u00028\u0001\"\u0004\b\u0001\u0010\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\f21\u0010\u0014\u001a-\b\u0001\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000fH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0019\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\u0088\u0001\b\u0092\u0001\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00060\u0005j\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006`\u0007¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/j;", "T", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "Landroidx/compose/ui/j$a;", "Landroidx/compose/ui/AtomicReference;", "currentSessionHolder", "b", "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/util/concurrent/atomic/AtomicReference;", "R", "Lkotlin/Function1;", "Lxv3/o0;", "sessionInitializer", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "data", "Lkotlin/coroutines/Continuation;", "session", "d", "(Ljava/util/concurrent/atomic/AtomicReference;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Object;", "currentSession", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmInline
/* renamed from: androidx.compose.ui.j */
/* loaded from: classes.dex */
public final class C3273j<T> {

    /* compiled from: SessionMutex.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0001¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/j$a;", "T", "", "Lxv3/b2;", "job", "value", "<init>", "(Lxv3/b2;Ljava/lang/Object;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/b2;", "()Lxv3/b2;", "b", "Ljava/lang/Object;", "()Ljava/lang/Object;", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.j$a */
    public static final class a<T> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC84046b2 job;

        /* renamed from: b, reason: from kotlin metadata */
        public final T value;

        public a(@NotNull InterfaceC84046b2 interfaceC84046b2, T t14) {
            this.job = interfaceC84046b2;
            this.value = t14;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC84046b2 getJob() {
            return this.job;
        }

        /* renamed from: b */
        public final T m13891b() {
            return this.value;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SessionMutex.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0003\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\u00020\u0002H\u008a@"}, m122960d2 = {"R", "T", "Lxv3/o0;", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.SessionMutex$withSessionCancellingPrevious$2", m123675f = "SessionMutex.kt", m123676l = {67, 69}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.ui.j$b */
    public static final class b<R> extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super R>, Object> {

        /* renamed from: d */
        public int f18708d;

        /* renamed from: e */
        public /* synthetic */ Object f18709e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC84103o0, T> f18710f;

        /* renamed from: g */
        public final /* synthetic */ AtomicReference<a<T>> f18711g;

        /* renamed from: h */
        public final /* synthetic */ Function2<T, Continuation<? super R>, Object> f18712h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super InterfaceC84103o0, ? extends T> function1, AtomicReference<a<T>> atomicReference, Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f18710f = function1;
            this.f18711g = atomicReference;
            this.f18712h = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f18710f, this.f18711g, this.f18712h, continuation);
            bVar.f18709e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            a<T> aVar;
            InterfaceC84046b2 job;
            a<T> aVar2;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f18708d;
            try {
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f18709e;
                    aVar = new a<>(C84056d2.m264476m(interfaceC84103o0.getCoroutineContext()), this.f18710f.invoke(interfaceC84103o0));
                    a<T> andSet = this.f18711g.getAndSet(aVar);
                    if (andSet != null && (job = andSet.getJob()) != null) {
                        this.f18709e = aVar;
                        this.f18708d = 1;
                        if (C84056d2.m264470g(job, this) != objM68194g) {
                        }
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar2 = (a) this.f18709e;
                        try {
                            ResultKt.m122984b(obj);
                            C76896e1.m240924a(this.f18711g, aVar2, null);
                            return obj;
                        } catch (Throwable th4) {
                            th = th4;
                            C76896e1.m240924a(this.f18711g, aVar2, null);
                            throw th;
                        }
                    }
                    aVar = (a) this.f18709e;
                    ResultKt.m122984b(obj);
                }
                Function2<T, Continuation<? super R>, Object> function2 = this.f18712h;
                T tM13891b = aVar.m13891b();
                this.f18709e = aVar;
                this.f18708d = 2;
                obj = function2.invoke(tM13891b, this);
                if (obj != objM68194g) {
                    aVar2 = aVar;
                    C76896e1.m240924a(this.f18711g, aVar2, null);
                    return obj;
                }
                return objM68194g;
            } catch (Throwable th5) {
                th = th5;
                aVar2 = aVar;
                C76896e1.m240924a(this.f18711g, aVar2, null);
                throw th;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super R> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    @NotNull
    /* renamed from: a */
    public static <T> AtomicReference<a<T>> m13886a() {
        return m13887b(new AtomicReference(null));
    }

    /* renamed from: c */
    public static final T m13888c(AtomicReference<a<T>> atomicReference) {
        a<T> aVar = atomicReference.get();
        if (aVar != null) {
            return aVar.m13891b();
        }
        return null;
    }

    /* renamed from: d */
    public static final <R> Object m13889d(AtomicReference<a<T>> atomicReference, @NotNull Function1<? super InterfaceC84103o0, ? extends T> function1, @NotNull Function2<? super T, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        return C84107p0.m264718e(new b(function1, atomicReference, function2, null), continuation);
    }

    /* renamed from: b */
    public static <T> AtomicReference<a<T>> m13887b(AtomicReference<a<T>> atomicReference) {
        return atomicReference;
    }
}
