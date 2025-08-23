package cw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p462o2.C56828b;

/* compiled from: LockFreeTaskQueue.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\r\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u00018\u0002X\u0082\u0004¨\u0006\u0015"}, m122960d2 = {"Lcw3/o;", "", "E", "", "singleConsumer", "<init>", "(Z)V", "", "b", "()V", ModuleResponse.JSON_PROPERTY_ELEMENT, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Z", "e", "()Ljava/lang/Object;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()I", "size", "Lcw3/p;", "_cur", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cw3.o */
/* loaded from: classes11.dex */
public class C20898o<E> {

    /* renamed from: a */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f71978a = AtomicReferenceFieldUpdater.newUpdater(C20898o.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile;

    public C20898o(boolean z14) {
        this._cur$volatile = new C20899p(8, z14);
    }

    /* renamed from: a */
    public final boolean m61139a(@NotNull E element) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71978a;
        while (true) {
            C20899p c20899p = (C20899p) atomicReferenceFieldUpdater.get(this);
            int iM61145a = c20899p.m61145a(element);
            if (iM61145a == 0) {
                return true;
            }
            if (iM61145a == 1) {
                C56828b.m177246a(f71978a, this, c20899p, c20899p.m61154l());
            } else if (iM61145a == 2) {
                return false;
            }
        }
    }

    /* renamed from: b */
    public final void m61140b() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71978a;
        while (true) {
            C20899p c20899p = (C20899p) atomicReferenceFieldUpdater.get(this);
            if (c20899p.m61148d()) {
                return;
            } else {
                C56828b.m177246a(f71978a, this, c20899p, c20899p.m61154l());
            }
        }
    }

    /* renamed from: c */
    public final int m61141c() {
        return ((C20899p) f71978a.get(this)).m61151g();
    }

    /* renamed from: e */
    public final E m61142e() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f71978a;
        while (true) {
            C20899p c20899p = (C20899p) atomicReferenceFieldUpdater.get(this);
            E e14 = (E) c20899p.m61155m();
            if (e14 != C20899p.f71982h) {
                return e14;
            }
            C56828b.m177246a(f71978a, this, c20899p, c20899p.m61154l());
        }
    }
}
