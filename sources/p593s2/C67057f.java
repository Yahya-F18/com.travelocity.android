package p593s2;

import java.util.Iterator;

/* compiled from: CLObject.java */
/* renamed from: s2.f */
/* loaded from: classes.dex */
public class C67057f extends C67053b implements Iterable<C67055d> {

    /* compiled from: CLObject.java */
    /* renamed from: s2.f$a */
    public class a implements Iterator {

        /* renamed from: d */
        public C67057f f268445d;

        /* renamed from: e */
        public int f268446e = 0;

        public a(C67057f c67057f) {
            this.f268445d = c67057f;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f268446e < this.f268445d.size();
        }

        @Override // java.util.Iterator
        public Object next() {
            C67055d c67055d = (C67055d) this.f268445d.f268437i.get(this.f268446e);
            this.f268446e++;
            return c67055d;
        }
    }

    public C67057f(char[] cArr) {
        super(cArr);
    }

    /* renamed from: P */
    public static C67057f m210245P(char[] cArr) {
        return new C67057f(cArr);
    }

    @Override // java.lang.Iterable
    public Iterator<C67055d> iterator() {
        return new a(this);
    }

    @Override // p593s2.C67054c
    /* renamed from: t */
    public String mo210212t() {
        StringBuilder sb4 = new StringBuilder(m210232j() + "{ ");
        Iterator<C67054c> it = this.f268437i.iterator();
        boolean z14 = true;
        while (it.hasNext()) {
            C67054c next = it.next();
            if (z14) {
                z14 = false;
            } else {
                sb4.append(", ");
            }
            sb4.append(next.mo210212t());
        }
        sb4.append(" }");
        return sb4.toString();
    }
}
