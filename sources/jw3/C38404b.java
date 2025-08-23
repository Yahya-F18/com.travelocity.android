package jw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import du3.C23268a;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: Tasks.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a \u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0086@¢\u0006\u0004\b\u0002\u0010\u0003\u001a(\u0010\u0006\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0087@¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0082@¢\u0006\u0004\b\b\u0010\u0007¨\u0006\t"}, m122960d2 = {"T", "Lcom/google/android/gms/tasks/Task;", "b", "(Lcom/google/android/gms/tasks/Task;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/gms/tasks/CancellationTokenSource;", "cancellationTokenSource", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/CancellationTokenSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "kotlinx-coroutines-play-services"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jw3.b */
/* loaded from: classes11.dex */
public final class C38404b {

    /* compiled from: Tasks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jw3.b$a */
    public static final class a<TResult> implements OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC84098n<T> f148274a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC84098n<? super T> interfaceC84098n) {
            this.f148274a = interfaceC84098n;
        }

        @Override // com.google.android.gms.tasks.OnCompleteListener
        public final void onComplete(Task<T> task) {
            Exception exception = task.getException();
            if (exception != null) {
                Continuation continuation = this.f148274a;
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m122974b(ResultKt.m122983a(exception)));
                return;
            }
            boolean zIsCanceled = task.isCanceled();
            InterfaceC84098n<T> interfaceC84098n = this.f148274a;
            if (zIsCanceled) {
                InterfaceC84098n.a.m264674a(interfaceC84098n, null, 1, null);
            } else {
                Result.Companion companion2 = Result.INSTANCE;
                interfaceC84098n.resumeWith(Result.m122974b(task.getResult()));
            }
        }
    }

    /* compiled from: Tasks.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jw3.b$b */
    public static final class b implements Function1<Throwable, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CancellationTokenSource f148275d;

        public b(CancellationTokenSource cancellationTokenSource) {
            this.f148275d = cancellationTokenSource;
        }

        /* renamed from: a */
        public final void m114894a(Throwable th4) {
            this.f148275d.cancel();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            m114894a(th4);
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final <T> Object m114891a(@NotNull Task<T> task, @NotNull CancellationTokenSource cancellationTokenSource, @NotNull Continuation<? super T> continuation) {
        return m114893c(task, cancellationTokenSource, continuation);
    }

    /* renamed from: b */
    public static final <T> Object m114892b(@NotNull Task<T> task, @NotNull Continuation<? super T> continuation) {
        return m114893c(task, null, continuation);
    }

    /* renamed from: c */
    public static final <T> Object m114893c(Task<T> task, CancellationTokenSource cancellationTokenSource, Continuation<? super T> continuation) throws Exception {
        if (!task.isComplete()) {
            C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
            c84106p.m264689B();
            task.addOnCompleteListener(ExecutorC38403a.f148273d, new a(c84106p));
            if (cancellationTokenSource != null) {
                c84106p.mo106807O(new b(cancellationTokenSource));
            }
            Object objM264711u = c84106p.m264711u();
            if (objM264711u == C23268a.m68194g()) {
                DebugProbesKt.c(continuation);
            }
            return objM264711u;
        }
        Exception exception = task.getException();
        if (exception != null) {
            throw exception;
        }
        if (!task.isCanceled()) {
            return task.getResult();
        }
        throw new CancellationException("Task " + task + " was cancelled normally.");
    }
}
