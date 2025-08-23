package fw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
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
import ws3.InterfaceC80832a0;
import ws3.InterfaceC80834b0;
import xs3.InterfaceC83962c;
import xv3.C84106p;
import xv3.InterfaceC84098n;

/* compiled from: RxAwait.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a%\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0001H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u0007*\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b9¨\u0006\n"}, m122960d2 = {"T", "Lws3/b0;", "b", "(Lws3/b0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lxv3/n;", "Lxs3/c;", "d", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/n;Lxs3/c;)V", "kotlinx-coroutines-rx3"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fw3.e */
/* loaded from: classes11.dex */
public final class C28464e {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: RxAwait.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\b\u00028\u00000\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\b\u00028\u0000H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rø\u0001\u0000\u0082\u0002\u0004\n\u0002\b9¨\u0006\u000e"}, m122960d2 = {"fw3/e$a", "Lws3/a0;", "Lxs3/c;", "d", "", "onSubscribe", "(Lxs3/c;)V", "t", "onSuccess", "(Ljava/lang/Object;)V", "", "error", "onError", "(Ljava/lang/Throwable;)V", "kotlinx-coroutines-rx3"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fw3.e$a */
    public static final class a<T> implements InterfaceC80832a0<T> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84098n<T> f105566d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC84098n<? super T> interfaceC84098n) {
            this.f105566d = interfaceC84098n;
        }

        @Override // ws3.InterfaceC80832a0
        public void onError(Throwable error) {
            InterfaceC84098n<T> interfaceC84098n = this.f105566d;
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098n.resumeWith(Result.m122974b(ResultKt.m122983a(error)));
        }

        @Override // ws3.InterfaceC80832a0
        public void onSubscribe(InterfaceC83962c d14) {
            C28464e.m84796c(this.f105566d, d14);
        }

        @Override // ws3.InterfaceC80832a0
        public void onSuccess(T t14) {
            this.f105566d.resumeWith(Result.m122974b(t14));
        }
    }

    /* renamed from: b */
    public static final <T> Object m84795b(@NotNull InterfaceC80834b0<T> interfaceC80834b0, @NotNull Continuation<? super T> continuation) {
        C84106p c84106p = new C84106p(IntrinsicsKt__IntrinsicsJvmKt.m123666d(continuation), 1);
        c84106p.m264689B();
        interfaceC80834b0.mo255791a(new a(c84106p));
        Object objM264711u = c84106p.m264711u();
        if (objM264711u == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM264711u;
    }

    /* renamed from: c */
    public static final void m84796c(@NotNull InterfaceC84098n<?> interfaceC84098n, @NotNull final InterfaceC83962c interfaceC83962c) {
        interfaceC84098n.mo106807O(new Function1() { // from class: fw3.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C28464e.m84797d(interfaceC83962c, (Throwable) obj);
            }
        });
    }

    /* renamed from: d */
    public static final Unit m84797d(InterfaceC83962c interfaceC83962c, Throwable th4) {
        interfaceC83962c.dispose();
        return Unit.f159932a;
    }
}
