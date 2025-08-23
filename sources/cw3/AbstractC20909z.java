package cw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw3.AbstractC20909z;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84105o2;

/* compiled from: ConcurrentLinkedList.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u00022\u00020\u0003B!\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00018\u0000\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\u000e\u0010\rJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\u0012H&¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\rR\u000b\u0010!\u001a\u00020 8\u0002X\u0082\u0004¨\u0006\""}, m122960d2 = {"Lcw3/z;", "S", "Lcw3/b;", "Lxv3/o2;", "", "id", "prev", "", "pointers", "<init>", "(JLcw3/z;I)V", "", "u", "()Z", "p", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "cause", "Lkotlin/coroutines/CoroutineContext;", "context", "", "s", "(ILjava/lang/Throwable;Lkotlin/coroutines/CoroutineContext;)V", "t", "()V", PhoneLaunchActivity.TAG, "J", "r", "()I", "numberOfSlots", "k", "isRemoved", "", "cleanedAndPointers", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.z */
/* loaded from: classes11.dex */
public abstract class AbstractC20909z<S extends AbstractC20909z<S>> extends AbstractC20872b<S> implements InterfaceC84105o2 {

    /* renamed from: g */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f71995g = AtomicIntegerFieldUpdater.newUpdater(AbstractC20909z.class, "cleanedAndPointers$volatile");
    private volatile /* synthetic */ int cleanedAndPointers$volatile;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    public final long id;

    public AbstractC20909z(long j14, S s14, int i14) {
        super(s14);
        this.id = j14;
        this.cleanedAndPointers$volatile = i14 << 16;
    }

    @Override // cw3.AbstractC20872b
    /* renamed from: k */
    public boolean mo61038k() {
        return f71995g.get(this) == mo61179r() && !m61039l();
    }

    /* renamed from: p */
    public final boolean m61178p() {
        return f71995g.addAndGet(this, -65536) == mo61179r() && !m61039l();
    }

    /* renamed from: r */
    public abstract int mo61179r();

    /* renamed from: s */
    public abstract void mo61180s(int index, Throwable cause, @NotNull CoroutineContext context);

    /* renamed from: t */
    public final void m61181t() {
        if (f71995g.incrementAndGet(this) == mo61179r()) {
            m61041n();
        }
    }

    /* renamed from: u */
    public final boolean m61182u() {
        int i14;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f71995g;
        do {
            i14 = atomicIntegerFieldUpdater.get(this);
            if (i14 == mo61179r() && !m61039l()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i14, 65536 + i14));
        return true;
    }
}
