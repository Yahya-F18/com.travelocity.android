package p200e5;

import androidx.media3.common.util.C4197k0;
import java.util.Collections;
import java.util.List;
import nm3.AbstractC55507l0;

/* compiled from: TrackSelectionOverride.java */
/* renamed from: e5.d0 */
/* loaded from: classes.dex */
public final class C24002d0 {

    /* renamed from: c */
    public static final String f84369c = C4197k0.m19193E0(0);

    /* renamed from: d */
    public static final String f84370d = C4197k0.m19193E0(1);

    /* renamed from: e */
    @Deprecated
    public static final InterfaceC24009h<C24002d0> f84371e = new C23997b();

    /* renamed from: a */
    public final C24000c0 f84372a;

    /* renamed from: b */
    public final AbstractC55507l0<Integer> f84373b;

    public C24002d0(C24000c0 c24000c0, List<Integer> list) {
        if (!list.isEmpty() && (((Integer) Collections.min(list)).intValue() < 0 || ((Integer) Collections.max(list)).intValue() >= c24000c0.f84345a)) {
            throw new IndexOutOfBoundsException();
        }
        this.f84372a = c24000c0;
        this.f84373b = AbstractC55507l0.m172900u(list);
    }

    /* renamed from: a */
    public int m70554a() {
        return this.f84372a.f84347c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C24002d0.class == obj.getClass()) {
            C24002d0 c24002d0 = (C24002d0) obj;
            if (this.f84372a.equals(c24002d0.f84372a) && this.f84373b.equals(c24002d0.f84373b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f84372a.hashCode() + (this.f84373b.hashCode() * 31);
    }
}
