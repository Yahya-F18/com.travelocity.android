package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76979g;
import p658v0.C76980h;

/* compiled from: ActualJvm.jvm.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\t\u0010\nR$\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0018\u0010\u0013\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m122960d2 = {"Ln0/y2;", "T", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Object;", "value", "", "b", "(Ljava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Lv0/g;", "Landroidx/compose/runtime/AtomicReference;", "Ljava/util/concurrent/atomic/AtomicReference;", "map", "Ljava/lang/Object;", "writeMutex", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "mainThreadValue", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n0.y2 */
/* loaded from: classes.dex */
public final class C53517y2<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AtomicReference<C76979g> map = new AtomicReference<>(C76980h.m241331a());

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Object writeMutex = new Object();

    /* renamed from: c, reason: from kotlin metadata */
    public T mainThreadValue;

    /* renamed from: a */
    public final T m167692a() {
        long id4 = Thread.currentThread().getId();
        return id4 == C53407a.m167360e() ? this.mainThreadValue : (T) this.map.get().m241328b(id4);
    }

    /* renamed from: b */
    public final void m167693b(T value) {
        long id4 = Thread.currentThread().getId();
        if (id4 == C53407a.m167360e()) {
            this.mainThreadValue = value;
            return;
        }
        synchronized (this.writeMutex) {
            C76979g c76979g = this.map.get();
            if (c76979g.m241330d(id4, value)) {
                return;
            }
            this.map.set(c76979g.m241329c(id4, value));
            Unit unit = Unit.f159932a;
        }
    }
}
