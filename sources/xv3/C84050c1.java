package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20882g;
import cw3.C20889j0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: DispatchedTask.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00072\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u0001H\u0002¢\u0006\u0004\b\r\u0010\u000e\"\u0018\u0010\u0011\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0013\u001a\u00020\t*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m122960d2 = {"T", "Lxv3/b1;", "", "mode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/b1;I)V", "Lkotlin/coroutines/Continuation;", "delegate", "", "undispatched", "d", "(Lxv3/b1;Lkotlin/coroutines/Continuation;Z)V", "e", "(Lxv3/b1;)V", "b", "(I)Z", "isCancellableMode", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "isReusableMode", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.c1 */
/* loaded from: classes11.dex */
public final class C84050c1 {
    /* renamed from: a */
    public static final <T> void m264453a(@NotNull AbstractC84045b1<? super T> abstractC84045b1, int i14) {
        Continuation<? super T> continuationMo61066c = abstractC84045b1.mo61066c();
        boolean z14 = i14 == 4;
        if (z14 || !(continuationMo61066c instanceof C20882g) || m264454b(i14) != m264454b(abstractC84045b1.resumeMode)) {
            m264456d(abstractC84045b1, continuationMo61066c, z14);
            return;
        }
        C20882g c20882g = (C20882g) continuationMo61066c;
        AbstractC84087k0 abstractC84087k0 = c20882g.dispatcher;
        CoroutineContext f93709d = c20882g.getContext();
        if (abstractC84087k0.mo61167w0(f93709d)) {
            abstractC84087k0.mo15152q0(f93709d, abstractC84045b1);
        } else {
            m264457e(abstractC84045b1);
        }
    }

    /* renamed from: b */
    public static final boolean m264454b(int i14) {
        return i14 == 1 || i14 == 2;
    }

    /* renamed from: c */
    public static final boolean m264455c(int i14) {
        return i14 == 2;
    }

    /* renamed from: d */
    public static final <T> void m264456d(@NotNull AbstractC84045b1<? super T> abstractC84045b1, @NotNull Continuation<? super T> continuation, boolean z14) {
        Object objMo264429f;
        Object objMo61067h = abstractC84045b1.mo61067h();
        Throwable thMo264428e = abstractC84045b1.mo264428e(objMo61067h);
        if (thMo264428e != null) {
            Result.Companion companion = Result.INSTANCE;
            objMo264429f = ResultKt.m122983a(thMo264428e);
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            objMo264429f = abstractC84045b1.mo264429f(objMo61067h);
        }
        Object objM122974b = Result.m122974b(objMo264429f);
        if (!z14) {
            continuation.resumeWith(objM122974b);
            return;
        }
        Intrinsics.m123813h(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        C20882g c20882g = (C20882g) continuation;
        Continuation<T> continuation2 = c20882g.continuation;
        Object obj = c20882g.countOrElement;
        CoroutineContext f93709d = continuation2.getContext();
        Object objM61099i = C20889j0.m61099i(f93709d, obj);
        C84057d3<?> c84057d3M264619m = objM61099i != C20889j0.f71964a ? C84079i0.m264619m(continuation2, f93709d, objM61099i) : null;
        try {
            c20882g.continuation.resumeWith(objM122974b);
            Unit unit = Unit.f159932a;
            if (c84057d3M264619m == null || c84057d3M264619m.m264480b1()) {
                C20889j0.m61096f(f93709d, objM61099i);
            }
        } catch (Throwable th4) {
            if (c84057d3M264619m == null || c84057d3M264619m.m264480b1()) {
                C20889j0.m61096f(f93709d, objM61099i);
            }
            throw th4;
        }
    }

    /* renamed from: e */
    public static final void m264457e(AbstractC84045b1<?> abstractC84045b1) {
        AbstractC84088k1 abstractC84088k1M264769b = C84145y2.f346831a.m264769b();
        if (abstractC84088k1M264769b.m264638Z0()) {
            abstractC84088k1M264769b.m264635L0(abstractC84045b1);
            return;
        }
        abstractC84088k1M264769b.m264637V0(true);
        try {
            m264456d(abstractC84045b1, abstractC84045b1.mo61066c(), true);
            do {
            } while (abstractC84088k1M264769b.m264641d1());
        } finally {
            try {
            } finally {
            }
        }
    }
}
