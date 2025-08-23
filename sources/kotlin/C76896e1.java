package kotlin;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: R8$$SyntheticClass */
/* renamed from: v.e1 */
/* loaded from: classes.dex */
public final /* synthetic */ class C76896e1 {
    /* renamed from: a */
    public static /* synthetic */ boolean m240924a(AtomicReference atomicReference, Object obj, Object obj2) {
        while (!atomicReference.compareAndSet(obj, obj2)) {
            if (atomicReference.get() != obj) {
                return false;
            }
        }
        return true;
    }
}
