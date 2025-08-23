package mm3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: Splitter.java */
/* renamed from: mm3.u */
/* loaded from: classes10.dex */
public final class C52613u {

    /* renamed from: a */
    public final AbstractC52596d f210611a;

    /* renamed from: b */
    public final boolean f210612b;

    /* renamed from: c */
    public final d f210613c;

    /* renamed from: d */
    public final int f210614d;

    /* compiled from: Splitter.java */
    /* renamed from: mm3.u$a */
    public class a implements d {

        /* renamed from: a */
        public final /* synthetic */ AbstractC52596d f210615a;

        /* compiled from: Splitter.java */
        /* renamed from: mm3.u$a$a, reason: collision with other inner class name */
        public class C89978a extends c {
            public C89978a(C52613u c52613u, CharSequence charSequence) {
                super(c52613u, charSequence);
            }

            @Override // mm3.C52613u.c
            /* renamed from: f */
            public int mo165323f(int i14) {
                return i14 + 1;
            }

            @Override // mm3.C52613u.c
            /* renamed from: g */
            public int mo165324g(int i14) {
                return a.this.f210615a.mo165230c(this.f210619f, i14);
            }
        }

        public a(AbstractC52596d abstractC52596d) {
            this.f210615a = abstractC52596d;
        }

        @Override // mm3.C52613u.d
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public c mo165321a(C52613u c52613u, CharSequence charSequence) {
            return new C89978a(c52613u, charSequence);
        }
    }

    /* compiled from: Splitter.java */
    /* renamed from: mm3.u$b */
    public class b implements Iterable<String> {

        /* renamed from: d */
        public final /* synthetic */ CharSequence f210617d;

        /* renamed from: e */
        public final /* synthetic */ C52613u f210618e;

        public b(C52613u c52613u, CharSequence charSequence) {
            this.f210617d = charSequence;
            this.f210618e = c52613u;
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.f210618e.m165318i(this.f210617d);
        }

        public String toString() {
            C52602j c52602jM165240h = C52602j.m165240h(", ");
            StringBuilder sb4 = new StringBuilder();
            sb4.append('[');
            StringBuilder sbM165242c = c52602jM165240h.m165242c(sb4, this);
            sbM165242c.append(']');
            return sbM165242c.toString();
        }
    }

    /* compiled from: Splitter.java */
    /* renamed from: mm3.u$c */
    public static abstract class c extends AbstractC52592b<String> {

        /* renamed from: f */
        public final CharSequence f210619f;

        /* renamed from: g */
        public final AbstractC52596d f210620g;

        /* renamed from: h */
        public final boolean f210621h;

        /* renamed from: i */
        public int f210622i = 0;

        /* renamed from: j */
        public int f210623j;

        public c(C52613u c52613u, CharSequence charSequence) {
            this.f210620g = c52613u.f210611a;
            this.f210621h = c52613u.f210612b;
            this.f210623j = c52613u.f210614d;
            this.f210619f = charSequence;
        }

        @Override // mm3.AbstractC52592b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public String mo165211a() {
            int iMo165324g;
            int i14 = this.f210622i;
            while (true) {
                int i15 = this.f210622i;
                if (i15 == -1) {
                    return m165212c();
                }
                iMo165324g = mo165324g(i15);
                if (iMo165324g == -1) {
                    iMo165324g = this.f210619f.length();
                    this.f210622i = -1;
                } else {
                    this.f210622i = mo165323f(iMo165324g);
                }
                int i16 = this.f210622i;
                if (i16 == i14) {
                    int i17 = i16 + 1;
                    this.f210622i = i17;
                    if (i17 > this.f210619f.length()) {
                        this.f210622i = -1;
                    }
                } else {
                    while (i14 < iMo165324g && this.f210620g.mo165231e(this.f210619f.charAt(i14))) {
                        i14++;
                    }
                    while (iMo165324g > i14 && this.f210620g.mo165231e(this.f210619f.charAt(iMo165324g - 1))) {
                        iMo165324g--;
                    }
                    if (!this.f210621h || i14 != iMo165324g) {
                        break;
                    }
                    i14 = this.f210622i;
                }
            }
            int i18 = this.f210623j;
            if (i18 == 1) {
                iMo165324g = this.f210619f.length();
                this.f210622i = -1;
                while (iMo165324g > i14 && this.f210620g.mo165231e(this.f210619f.charAt(iMo165324g - 1))) {
                    iMo165324g--;
                }
            } else {
                this.f210623j = i18 - 1;
            }
            return this.f210619f.subSequence(i14, iMo165324g).toString();
        }

        /* renamed from: f */
        public abstract int mo165323f(int i14);

        /* renamed from: g */
        public abstract int mo165324g(int i14);
    }

    /* compiled from: Splitter.java */
    /* renamed from: mm3.u$d */
    public interface d {
        /* renamed from: a */
        Iterator<String> mo165321a(C52613u c52613u, CharSequence charSequence);
    }

    public C52613u(d dVar) {
        this(dVar, false, AbstractC52596d.m165226f(), Integer.MAX_VALUE);
    }

    /* renamed from: e */
    public static C52613u m165314e(char c14) {
        return m165315f(AbstractC52596d.m165225d(c14));
    }

    /* renamed from: f */
    public static C52613u m165315f(AbstractC52596d abstractC52596d) {
        C52609q.m165296q(abstractC52596d);
        return new C52613u(new a(abstractC52596d));
    }

    /* renamed from: g */
    public Iterable<String> m165316g(CharSequence charSequence) {
        C52609q.m165296q(charSequence);
        return new b(this, charSequence);
    }

    /* renamed from: h */
    public List<String> m165317h(CharSequence charSequence) {
        C52609q.m165296q(charSequence);
        Iterator<String> itM165318i = m165318i(charSequence);
        ArrayList arrayList = new ArrayList();
        while (itM165318i.hasNext()) {
            arrayList.add(itM165318i.next());
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: i */
    public final Iterator<String> m165318i(CharSequence charSequence) {
        return this.f210613c.mo165321a(this, charSequence);
    }

    /* renamed from: j */
    public C52613u m165319j() {
        return m165320k(AbstractC52596d.m165228h());
    }

    /* renamed from: k */
    public C52613u m165320k(AbstractC52596d abstractC52596d) {
        C52609q.m165296q(abstractC52596d);
        return new C52613u(this.f210613c, this.f210612b, abstractC52596d, this.f210614d);
    }

    public C52613u(d dVar, boolean z14, AbstractC52596d abstractC52596d, int i14) {
        this.f210613c = dVar;
        this.f210612b = z14;
        this.f210611a = abstractC52596d;
        this.f210614d = i14;
    }
}
