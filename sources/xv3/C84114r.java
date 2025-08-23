package xv3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.C20882g;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CancellableContinuation.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\"\u0004\b\u0000\u0010\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001f\u0010\u000e\u001a\u00020\u0004*\u0006\u0012\u0002\b\u00030\u00012\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"T", "Lxv3/n;", "Lxv3/m;", "handler", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lxv3/n;Lxv3/m;)V", "Lkotlin/coroutines/Continuation;", "delegate", "Lxv3/p;", "b", "(Lkotlin/coroutines/Continuation;)Lxv3/p;", "Lxv3/g1;", "handle", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxv3/n;Lxv3/g1;)V", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.r */
/* loaded from: classes11.dex */
public final class C84114r {
    /* renamed from: a */
    public static final void m264726a(@NotNull InterfaceC84098n<?> interfaceC84098n, @NotNull InterfaceC84070g1 interfaceC84070g1) {
        m264728c(interfaceC84098n, new C84075h1(interfaceC84070g1));
    }

    @NotNull
    /* renamed from: b */
    public static final <T> C84106p<T> m264727b(@NotNull Continuation<? super T> continuation) {
        if (!(continuation instanceof C20882g)) {
            return new C84106p<>(continuation, 1);
        }
        C84106p<T> c84106pM61069j = ((C20882g) continuation).m61069j();
        if (c84106pM61069j != null) {
            if (!c84106pM61069j.m264697N()) {
                c84106pM61069j = null;
            }
            if (c84106pM61069j != null) {
                return c84106pM61069j;
            }
        }
        return new C84106p<>(continuation, 2);
    }

    /* renamed from: c */
    public static final <T> void m264728c(@NotNull InterfaceC84098n<? super T> interfaceC84098n, @NotNull InterfaceC84094m interfaceC84094m) {
        if (!(interfaceC84098n instanceof C84106p)) {
            throw new UnsupportedOperationException("third-party implementation of CancellableContinuation is not supported");
        }
        ((C84106p) interfaceC84098n).m264692E(interfaceC84094m);
    }
}
