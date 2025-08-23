package aw3;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import java.util.List;
import kotlin.InterfaceC7171o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84046b2;
import zv3.EnumC88742a;

/* compiled from: Share.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004B\u001f\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001e\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096A¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a8\u0016X\u0096\u0005¨\u0006\u001c"}, m122960d2 = {"Law3/f0;", "T", "Law3/i0;", "Law3/c;", "Lbw3/o;", CancelUrlParams.flow, "Lxv3/b2;", "job", "<init>", "(Law3/i0;Lxv3/b2;)V", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "Law3/i;", "b", "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;)Ljava/lang/Void;", "e", "Lxv3/b2;", "", "replayCache", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.f0 */
/* loaded from: classes11.dex */
public final class C5599f0<T> implements InterfaceC5605i0<T>, InterfaceC5592c<T>, InterfaceC7171o<T> {

    /* renamed from: d */
    public final /* synthetic */ InterfaceC5605i0<T> f29791d;

    /* renamed from: e, reason: from kotlin metadata */
    public final InterfaceC84046b2 job;

    /* JADX WARN: Multi-variable type inference failed */
    public C5599f0(@NotNull InterfaceC5605i0<? extends T> interfaceC5605i0, InterfaceC84046b2 interfaceC84046b2) {
        this.f29791d = interfaceC5605i0;
        this.job = interfaceC84046b2;
    }

    @Override // aw3.InterfaceC5605i0
    @NotNull
    /* renamed from: a */
    public List<T> mo25609a() {
        return this.f29791d.mo25609a();
    }

    @Override // kotlin.InterfaceC7171o
    @NotNull
    /* renamed from: b */
    public InterfaceC5604i<T> mo25610b(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return C5609k0.m25718e(this, context, capacity, onBufferOverflow);
    }

    @Override // aw3.InterfaceC5605i0, aw3.InterfaceC5604i
    public Object collect(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<?> continuation) {
        return this.f29791d.collect(interfaceC5606j, continuation);
    }
}
