package zv3;

import hw3.InterfaceC33245f;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;

/* compiled from: Channel.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00028\u0000H¦@¢\u0006\u0004\b\u0003\u0010\u0004J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H¦@¢\u0006\u0004\b\u0006\u0010\u0004J\u0015\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005H&¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH¦\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\u000e\u001a\n\u0018\u00010\fj\u0004\u0018\u0001`\rH&¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128&X§\u0004¢\u0006\f\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R \u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u00178&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lzv3/v;", "E", "", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzv3/k;", "o", "n", "()Ljava/lang/Object;", "Lzv3/i;", "iterator", "()Lzv3/i;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "cause", "", "d", "(Ljava/util/concurrent/CancellationException;)V", "", "isEmpty", "()Z", "isEmpty$annotations", "()V", "Lhw3/f;", "k", "()Lhw3/f;", "onReceiveCatching", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zv3.v */
/* loaded from: classes11.dex */
public interface InterfaceC88763v<E> {
    /* renamed from: d */
    void mo278841d(CancellationException cause);

    /* renamed from: e */
    Object mo278843e(@NotNull Continuation<? super E> continuation);

    boolean isEmpty();

    @NotNull
    InterfaceC88750i<E> iterator();

    @NotNull
    /* renamed from: k */
    InterfaceC33245f<C88752k<E>> mo278853k();

    @NotNull
    /* renamed from: n */
    Object mo278858n();

    /* renamed from: o */
    Object mo278861o(@NotNull Continuation<? super C88752k<? extends E>> continuation);
}
