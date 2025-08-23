package rt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.C84060e1;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84091l0;
import xv3.InterfaceC84103o0;

/* compiled from: TimeoutHandler.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b!\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R$\u0010\r\u001a\u0004\u0018\u00010\u00068\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0013\u001a\u00020\u000e8\u0004X\u0084D¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0017R\u001a\u0010\u001c\u001a\u00020\u00198\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u000f\u0010\u001b¨\u0006\u001d"}, m122960d2 = {"Lrt1/b;", "", "", "startCountDownTimerFromInSeconds", "<init>", "(I)V", "Lxv3/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/b2;", "e", "()Lxv3/b2;", PhoneLaunchActivity.TAG, "(Lxv3/b2;)V", "timerJob", "", "b", "J", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "countDownInterval", "d", "initialTime", "Lxv3/l0;", "Lxv3/l0;", "coroutineExceptionHandler", "Lxv3/o0;", "Lxv3/o0;", "()Lxv3/o0;", "coroutineScope", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rt1.b */
/* loaded from: classes18.dex */
public abstract class AbstractC65965b {

    /* renamed from: a, reason: from kotlin metadata */
    public InterfaceC84046b2 timerJob;

    /* renamed from: b, reason: from kotlin metadata */
    public final long countDownInterval = 1000;

    /* renamed from: c, reason: from kotlin metadata */
    public final long initialTime;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84091l0 coroutineExceptionHandler;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    public AbstractC65965b(int i14) {
        this.initialTime = 1000 * i14;
        a aVar = new a(InterfaceC84091l0.INSTANCE);
        this.coroutineExceptionHandler = aVar;
        this.coroutineScope = C84107p0.m264714a(C84060e1.m264494a().plus(aVar));
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InterfaceC84103o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    /* renamed from: c, reason: from getter */
    public final long getCountDownInterval() {
        return this.countDownInterval;
    }

    /* renamed from: d, reason: from getter */
    public final long getInitialTime() {
        return this.initialTime;
    }

    /* renamed from: e, reason: from getter */
    public final InterfaceC84046b2 getTimerJob() {
        return this.timerJob;
    }

    /* renamed from: f */
    public final void m207017f(InterfaceC84046b2 interfaceC84046b2) {
        this.timerJob = interfaceC84046b2;
    }

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"rt1/b$a", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lxv3/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rt1.b$a */
    public static final class a extends AbstractCoroutineContextElement implements InterfaceC84091l0 {
        public a(InterfaceC84091l0.Companion companion) {
            super(companion);
        }

        @Override // xv3.InterfaceC84091l0
        public void handleException(CoroutineContext context, Throwable exception) {
        }
    }
}
