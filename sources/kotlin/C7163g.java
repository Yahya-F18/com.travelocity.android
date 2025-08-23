package kotlin;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;

/* compiled from: ChannelFlow.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001e\u0010\u0015\u001a\u00020\u00142\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u0012H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lbw3/g;", "T", "Lbw3/f;", "Law3/i;", CancelUrlParams.flow, "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(Law3/i;Lkotlin/coroutines/CoroutineContext;ILzv3/a;)V", "Lbw3/d;", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Lbw3/d;", "j", "()Law3/i;", "Law3/j;", "collector", "", "q", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw3.g */
/* loaded from: classes11.dex */
public final class C7163g<T> extends AbstractC7162f<T, T> {
    public /* synthetic */ C7163g(InterfaceC5604i interfaceC5604i, CoroutineContext coroutineContext, int i14, EnumC88742a enumC88742a, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC5604i, (i15 & 2) != 0 ? EmptyCoroutineContext.f160155d : coroutineContext, (i15 & 4) != 0 ? -3 : i14, (i15 & 8) != 0 ? EnumC88742a.f367004d : enumC88742a);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: f */
    public AbstractC7160d<T> mo25588f(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return new C7163g(this.flow, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: j */
    public InterfaceC5604i<T> mo25605j() {
        return (InterfaceC5604i<T>) this.flow;
    }

    @Override // kotlin.AbstractC7162f
    /* renamed from: q */
    public Object mo30395q(@NotNull InterfaceC5606j<? super T> interfaceC5606j, @NotNull Continuation<? super Unit> continuation) {
        Object objCollect = this.flow.collect(interfaceC5606j, continuation);
        return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
    }

    public C7163g(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        super(interfaceC5604i, coroutineContext, i14, enumC88742a);
    }
}
