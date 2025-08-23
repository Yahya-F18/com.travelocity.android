package cw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cw3.AbstractC20872b;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;

/* compiled from: ConcurrentLinkedList.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0017\b \u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u00020\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\fR\u0013\u0010\u0012\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0014\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\u0003\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0017\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000eR\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u0004\u0018\u00018\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u0011R\u0014\u0010\u001e\u001a\u00028\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0011R\u0013\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00028\u0002X\u0082\u0004R\u0013\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00028\u0002X\u0082\u0004¨\u0006!"}, m122960d2 = {"Lcw3/b;", "N", "", "prev", "<init>", "(Lcw3/b;)V", "value", "", "o", "(Lcw3/b;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "m", "()Z", "n", PhoneLaunchActivity.TAG, "()Lcw3/b;", "next", "l", "isTail", "h", "k", "isRemoved", "g", "()Ljava/lang/Object;", "nextOrClosed", "d", "aliveSegmentLeft", "e", "aliveSegmentRight", "_next", "_prev", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw3.b */
/* loaded from: classes11.dex */
public abstract class AbstractC20872b<N extends AbstractC20872b<N>> {

    /* renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f71939d = AtomicReferenceFieldUpdater.newUpdater(AbstractC20872b.class, Object.class, "_next$volatile");

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f71940e = AtomicReferenceFieldUpdater.newUpdater(AbstractC20872b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public AbstractC20872b(N n14) {
        this._prev$volatile = n14;
    }

    /* renamed from: c */
    public final void m61032c() {
        f71940e.set(this, null);
    }

    /* renamed from: d */
    public final N m61033d() {
        N n14 = (N) m61037h();
        while (n14 != null && n14.mo61038k()) {
            n14 = (N) f71940e.get(n14);
        }
        return n14;
    }

    /* renamed from: e */
    public final N m61034e() {
        AbstractC20872b abstractC20872bM61035f;
        N n14 = (N) m61035f();
        Intrinsics.m123812g(n14);
        while (n14.mo61038k() && (abstractC20872bM61035f = n14.m61035f()) != null) {
            n14 = (N) abstractC20872bM61035f;
        }
        return n14;
    }

    /* renamed from: f */
    public final N m61035f() {
        Object objM61036g = m61036g();
        if (objM61036g == C20870a.f71938a) {
            return null;
        }
        return (N) objM61036g;
    }

    /* renamed from: g */
    public final Object m61036g() {
        return f71939d.get(this);
    }

    /* renamed from: h */
    public final N m61037h() {
        return (N) f71940e.get(this);
    }

    /* renamed from: k */
    public abstract boolean mo61038k();

    /* renamed from: l */
    public final boolean m61039l() {
        return m61035f() == null;
    }

    /* renamed from: m */
    public final boolean m61040m() {
        return C56828b.m177246a(f71939d, this, null, C20870a.f71938a);
    }

    /* renamed from: n */
    public final void m61041n() {
        Object obj;
        if (m61039l()) {
            return;
        }
        while (true) {
            AbstractC20872b abstractC20872bM61033d = m61033d();
            AbstractC20872b abstractC20872bM61034e = m61034e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71940e;
            do {
                obj = atomicReferenceFieldUpdater.get(abstractC20872bM61034e);
            } while (!C56828b.m177246a(atomicReferenceFieldUpdater, abstractC20872bM61034e, obj, ((AbstractC20872b) obj) == null ? null : abstractC20872bM61033d));
            if (abstractC20872bM61033d != null) {
                f71939d.set(abstractC20872bM61033d, abstractC20872bM61034e);
            }
            if (!abstractC20872bM61034e.mo61038k() || abstractC20872bM61034e.m61039l()) {
                if (abstractC20872bM61033d == null || !abstractC20872bM61033d.mo61038k()) {
                    return;
                }
            }
        }
    }

    /* renamed from: o */
    public final boolean m61042o(@NotNull N value) {
        return C56828b.m177246a(f71939d, this, null, value);
    }
}
