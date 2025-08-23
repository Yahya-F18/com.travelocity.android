package ew3;

import aw3.InterfaceC5604i;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;
import rx3.InterfaceC66730a;
import rx3.InterfaceC66731b;

/* compiled from: ReactiveFlow.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\r\u001a\u00020\f2\u0010\u0010\u000b\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lew3/b;", "", "T", "Lrx3/a;", "Law3/i;", CancelUrlParams.flow, "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Law3/i;Lkotlin/coroutines/CoroutineContext;)V", "Lrx3/b;", "subscriber", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrx3/b;)V", "d", "Law3/i;", "e", "Lkotlin/coroutines/CoroutineContext;", "kotlinx-coroutines-reactive"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ew3.b */
/* loaded from: classes11.dex */
public final class C25873b<T> implements InterfaceC66730a<T> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<T> flow;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final CoroutineContext context;

    /* JADX WARN: Multi-variable type inference failed */
    public C25873b(@NotNull InterfaceC5604i<? extends T> interfaceC5604i, @NotNull CoroutineContext coroutineContext) {
        this.flow = interfaceC5604i;
        this.context = coroutineContext;
    }

    @Override // rx3.InterfaceC66730a
    /* renamed from: a */
    public void mo76686a(InterfaceC66731b<? super T> subscriber) {
        subscriber.getClass();
        subscriber.mo91540a(new C25874c(this.flow, subscriber, this.context));
    }
}
