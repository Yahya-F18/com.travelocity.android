package zv3;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: R8$$SyntheticClass */
/* renamed from: zv3.l */
/* loaded from: classes11.dex */
public final /* synthetic */ class C88753l {
    /* renamed from: a */
    public static /* synthetic */ boolean m278941a(AtomicReferenceArray atomicReferenceArray, int i14, Object obj, Object obj2) {
        while (!atomicReferenceArray.compareAndSet(i14, obj, obj2)) {
            if (atomicReferenceArray.get(i14) != obj) {
                return false;
            }
        }
        return true;
    }
}
