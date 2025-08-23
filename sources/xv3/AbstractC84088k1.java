package xv3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.deeplink.cars.CarResultsDeepLinkParserKt;
import cw3.C20890k;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EventLoop.common.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\n\b \u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000e\u001a\u00020\r2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010\"\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\"\u0010&\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000b\u0018\u00010#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010(\u001a\u00020\u00048TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b'\u0010\u0006R\u0011\u0010*\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b)\u0010\tR\u0011\u0010,\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b+\u0010\t¨\u0006-"}, m122960d2 = {"Lxv3/k1;", "Lxv3/k0;", "<init>", "()V", "", "c1", "()J", "", CarResultsDeepLinkParserKt.CARS_SEARCH_PARAMS_PICK_UP_DATE_FORMAT_2, "()Z", "e1", "Lxv3/b1;", "task", "", "L0", "(Lxv3/b1;)V", "unconfined", "V0", "(Z)V", "E0", "", "parallelism", "", "name", "z0", "(ILjava/lang/String;)Lxv3/k0;", "shutdown", "K0", "(Z)J", "e", "J", "useCount", PhoneLaunchActivity.TAG, "Z", "shared", "Lkotlin/collections/ArrayDeque;", "g", "Lkotlin/collections/ArrayDeque;", "unconfinedQueue", "N0", "nextTime", "Z0", "isUnconfinedLoopActive", "b1", "isUnconfinedQueueEmpty", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xv3.k1 */
/* loaded from: classes11.dex */
public abstract class AbstractC84088k1 extends AbstractC84087k0 {

    /* renamed from: e, reason: from kotlin metadata */
    public long useCount;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean shared;

    /* renamed from: g, reason: from kotlin metadata */
    public ArrayDeque<AbstractC84045b1<?>> unconfinedQueue;

    /* renamed from: J0 */
    public static /* synthetic */ void m264631J0(AbstractC84088k1 abstractC84088k1, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decrementUseCount");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        abstractC84088k1.m264633E0(z14);
    }

    /* renamed from: W0 */
    public static /* synthetic */ void m264632W0(AbstractC84088k1 abstractC84088k1, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: incrementUseCount");
        }
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        abstractC84088k1.m264637V0(z14);
    }

    /* renamed from: E0 */
    public final void m264633E0(boolean unconfined) {
        long jM264634K0 = this.useCount - m264634K0(unconfined);
        this.useCount = jM264634K0;
        if (jM264634K0 <= 0 && this.shared) {
            shutdown();
        }
    }

    /* renamed from: K0 */
    public final long m264634K0(boolean unconfined) {
        return unconfined ? 4294967296L : 1L;
    }

    /* renamed from: L0 */
    public final void m264635L0(@NotNull AbstractC84045b1<?> task) {
        ArrayDeque<AbstractC84045b1<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null) {
            arrayDeque = new ArrayDeque<>();
            this.unconfinedQueue = arrayDeque;
        }
        arrayDeque.addLast(task);
    }

    /* renamed from: N0 */
    public long mo264636N0() {
        ArrayDeque<AbstractC84045b1<?>> arrayDeque = this.unconfinedQueue;
        return (arrayDeque == null || arrayDeque.isEmpty()) ? Long.MAX_VALUE : 0L;
    }

    /* renamed from: V0 */
    public final void m264637V0(boolean unconfined) {
        this.useCount += m264634K0(unconfined);
        if (unconfined) {
            return;
        }
        this.shared = true;
    }

    /* renamed from: Z0 */
    public final boolean m264638Z0() {
        return this.useCount >= m264634K0(true);
    }

    /* renamed from: b1 */
    public final boolean m264639b1() {
        ArrayDeque<AbstractC84045b1<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque != null) {
            return arrayDeque.isEmpty();
        }
        return true;
    }

    /* renamed from: c1 */
    public long mo264640c1() {
        return !m264641d1() ? Long.MAX_VALUE : 0L;
    }

    /* renamed from: d1 */
    public final boolean m264641d1() {
        AbstractC84045b1<?> abstractC84045b1M123124B;
        ArrayDeque<AbstractC84045b1<?>> arrayDeque = this.unconfinedQueue;
        if (arrayDeque == null || (abstractC84045b1M123124B = arrayDeque.m123124B()) == null) {
            return false;
        }
        abstractC84045b1M123124B.run();
        return true;
    }

    /* renamed from: e1 */
    public boolean m264642e1() {
        return false;
    }

    @Override // xv3.AbstractC84087k0
    @NotNull
    /* renamed from: z0 */
    public final AbstractC84087k0 mo61090z0(int parallelism, String name) {
        C20890k.m61100a(parallelism);
        return C20890k.m61101b(this, name);
    }

    public void shutdown() {
    }
}
