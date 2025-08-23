package androidx.media3.exoplayer;

import androidx.media3.common.util.C4197k0;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p200e5.AbstractC23998b0;
import p200e5.C23999c;
import p632u5.AbstractC74792m;
import p632u5.InterfaceC74778d0;

/* compiled from: PlaylistTimeline.java */
/* renamed from: androidx.media3.exoplayer.h2 */
/* loaded from: classes.dex */
public final class C4351h2 extends AbstractC4237a {

    /* renamed from: i */
    public final int f23929i;

    /* renamed from: j */
    public final int f23930j;

    /* renamed from: k */
    public final int[] f23931k;

    /* renamed from: l */
    public final int[] f23932l;

    /* renamed from: m */
    public final AbstractC23998b0[] f23933m;

    /* renamed from: n */
    public final Object[] f23934n;

    /* renamed from: o */
    public final HashMap<Object, Integer> f23935o;

    /* compiled from: PlaylistTimeline.java */
    /* renamed from: androidx.media3.exoplayer.h2$a */
    public class a extends AbstractC74792m {

        /* renamed from: g */
        public final AbstractC23998b0.c f23936g;

        public a(AbstractC23998b0 abstractC23998b0) {
            super(abstractC23998b0);
            this.f23936g = new AbstractC23998b0.c();
        }

        @Override // p632u5.AbstractC74792m, p200e5.AbstractC23998b0
        /* renamed from: g */
        public AbstractC23998b0.b mo19574g(int i14, AbstractC23998b0.b bVar, boolean z14) {
            AbstractC23998b0.b bVarMo19574g = super.mo19574g(i14, bVar, z14);
            if (super.m70500n(bVarMo19574g.f84271c, this.f23936g).m70528f()) {
                bVarMo19574g.m70522t(bVar.f84269a, bVar.f84270b, bVar.f84271c, bVar.f84272d, bVar.f84273e, C23999c.f84310g, true);
                return bVarMo19574g;
            }
            bVarMo19574g.f84274f = true;
            return bVarMo19574g;
        }
    }

    public C4351h2(Collection<? extends InterfaceC4412q1> collection, InterfaceC74778d0 interfaceC74778d0) {
        this(m20389G(collection), m20390H(collection), interfaceC74778d0);
    }

    /* renamed from: G */
    public static AbstractC23998b0[] m20389G(Collection<? extends InterfaceC4412q1> collection) {
        AbstractC23998b0[] abstractC23998b0Arr = new AbstractC23998b0[collection.size()];
        Iterator<? extends InterfaceC4412q1> it = collection.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            abstractC23998b0Arr[i14] = it.next().mo20188b();
            i14++;
        }
        return abstractC23998b0Arr;
    }

    /* renamed from: H */
    public static Object[] m20390H(Collection<? extends InterfaceC4412q1> collection) {
        Object[] objArr = new Object[collection.size()];
        Iterator<? extends InterfaceC4412q1> it = collection.iterator();
        int i14 = 0;
        while (it.hasNext()) {
            objArr[i14] = it.next().mo20187a();
            i14++;
        }
        return objArr;
    }

    @Override // androidx.media3.exoplayer.AbstractC4237a
    /* renamed from: A */
    public int mo19566A(int i14) {
        return this.f23932l[i14];
    }

    @Override // androidx.media3.exoplayer.AbstractC4237a
    /* renamed from: D */
    public AbstractC23998b0 mo19569D(int i14) {
        return this.f23933m[i14];
    }

    /* renamed from: E */
    public C4351h2 m20391E(InterfaceC74778d0 interfaceC74778d0) {
        AbstractC23998b0[] abstractC23998b0Arr = new AbstractC23998b0[this.f23933m.length];
        int i14 = 0;
        while (true) {
            AbstractC23998b0[] abstractC23998b0Arr2 = this.f23933m;
            if (i14 >= abstractC23998b0Arr2.length) {
                return new C4351h2(abstractC23998b0Arr, this.f23934n, interfaceC74778d0);
            }
            abstractC23998b0Arr[i14] = new a(abstractC23998b0Arr2[i14]);
            i14++;
        }
    }

    /* renamed from: F */
    public List<AbstractC23998b0> m20392F() {
        return Arrays.asList(this.f23933m);
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: i */
    public int mo20393i() {
        return this.f23930j;
    }

    @Override // p200e5.AbstractC23998b0
    /* renamed from: p */
    public int mo20394p() {
        return this.f23929i;
    }

    @Override // androidx.media3.exoplayer.AbstractC4237a
    /* renamed from: s */
    public int mo19579s(Object obj) {
        Integer num = this.f23935o.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // androidx.media3.exoplayer.AbstractC4237a
    /* renamed from: t */
    public int mo19580t(int i14) {
        return C4197k0.m19254g(this.f23931k, i14 + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.AbstractC4237a
    /* renamed from: u */
    public int mo19581u(int i14) {
        return C4197k0.m19254g(this.f23932l, i14 + 1, false, false);
    }

    @Override // androidx.media3.exoplayer.AbstractC4237a
    /* renamed from: x */
    public Object mo19582x(int i14) {
        return this.f23934n[i14];
    }

    @Override // androidx.media3.exoplayer.AbstractC4237a
    /* renamed from: z */
    public int mo19583z(int i14) {
        return this.f23931k[i14];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4351h2(AbstractC23998b0[] abstractC23998b0Arr, Object[] objArr, InterfaceC74778d0 interfaceC74778d0) {
        super(false, interfaceC74778d0);
        int i14 = 0;
        int length = abstractC23998b0Arr.length;
        this.f23933m = abstractC23998b0Arr;
        this.f23931k = new int[length];
        this.f23932l = new int[length];
        this.f23934n = objArr;
        this.f23935o = new HashMap<>();
        int length2 = abstractC23998b0Arr.length;
        int iMo20394p = 0;
        int iMo20393i = 0;
        int i15 = 0;
        while (i14 < length2) {
            AbstractC23998b0 abstractC23998b0 = abstractC23998b0Arr[i14];
            this.f23933m[i15] = abstractC23998b0;
            this.f23932l[i15] = iMo20394p;
            this.f23931k[i15] = iMo20393i;
            iMo20394p += abstractC23998b0.mo20394p();
            iMo20393i += this.f23933m[i15].mo20393i();
            this.f23935o.put(objArr[i15], Integer.valueOf(i15));
            i14++;
            i15++;
        }
        this.f23929i = iMo20394p;
        this.f23930j = iMo20393i;
    }
}
