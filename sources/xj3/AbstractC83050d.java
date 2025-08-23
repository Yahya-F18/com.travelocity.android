package xj3;

import ak3.AbstractC1272q;
import bj3.AbstractC6655f;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import java.io.Serializable;
import wj3.C79575c;

/* compiled from: FilteredBeanPropertyWriter.java */
/* renamed from: xj3.d */
/* loaded from: classes10.dex */
public abstract class AbstractC83050d {

    /* compiled from: FilteredBeanPropertyWriter.java */
    /* renamed from: xj3.d$a */
    public static final class a extends C79575c implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: x */
        public final C79575c f342724x;

        /* renamed from: y */
        public final Class<?>[] f342725y;

        public a(C79575c c79575c, Class<?>[] clsArr) {
            super(c79575c);
            this.f342724x = c79575c;
            this.f342725y = clsArr;
        }

        /* renamed from: D */
        public final boolean m262209D(Class<?> cls) {
            if (cls == null) {
                return true;
            }
            int length = this.f342725y.length;
            for (int i14 = 0; i14 < length; i14++) {
                if (this.f342725y[i14].isAssignableFrom(cls)) {
                    return true;
                }
            }
            return false;
        }

        @Override // wj3.C79575c
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public a mo250810u(AbstractC1272q abstractC1272q) {
            return new a(this.f342724x.mo250810u(abstractC1272q), this.f342725y);
        }

        @Override // wj3.C79575c
        /* renamed from: h */
        public void mo250800h(AbstractC34825n<Object> abstractC34825n) {
            this.f342724x.mo250800h(abstractC34825n);
        }

        @Override // wj3.C79575c
        /* renamed from: j */
        public void mo250801j(AbstractC34825n<Object> abstractC34825n) {
            this.f342724x.mo250801j(abstractC34825n);
        }

        @Override // wj3.C79575c
        /* renamed from: v */
        public void mo250811v(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
            if (m262209D(abstractC34812a0.m103747X())) {
                this.f342724x.mo250811v(obj, abstractC6655f, abstractC34812a0);
            } else {
                this.f342724x.m250814y(obj, abstractC6655f, abstractC34812a0);
            }
        }

        @Override // wj3.C79575c
        /* renamed from: w */
        public void mo250812w(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
            if (m262209D(abstractC34812a0.m103747X())) {
                this.f342724x.mo250812w(obj, abstractC6655f, abstractC34812a0);
            } else {
                this.f342724x.m250813x(obj, abstractC6655f, abstractC34812a0);
            }
        }
    }

    /* compiled from: FilteredBeanPropertyWriter.java */
    /* renamed from: xj3.d$b */
    public static final class b extends C79575c implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: x */
        public final C79575c f342726x;

        /* renamed from: y */
        public final Class<?> f342727y;

        public b(C79575c c79575c, Class<?> cls) {
            super(c79575c);
            this.f342726x = c79575c;
            this.f342727y = cls;
        }

        @Override // wj3.C79575c
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo250810u(AbstractC1272q abstractC1272q) {
            return new b(this.f342726x.mo250810u(abstractC1272q), this.f342727y);
        }

        @Override // wj3.C79575c
        /* renamed from: h */
        public void mo250800h(AbstractC34825n<Object> abstractC34825n) {
            this.f342726x.mo250800h(abstractC34825n);
        }

        @Override // wj3.C79575c
        /* renamed from: j */
        public void mo250801j(AbstractC34825n<Object> abstractC34825n) {
            this.f342726x.mo250801j(abstractC34825n);
        }

        @Override // wj3.C79575c
        /* renamed from: v */
        public void mo250811v(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
            Class<?> clsM103747X = abstractC34812a0.m103747X();
            if (clsM103747X == null || this.f342727y.isAssignableFrom(clsM103747X)) {
                this.f342726x.mo250811v(obj, abstractC6655f, abstractC34812a0);
            } else {
                this.f342726x.m250814y(obj, abstractC6655f, abstractC34812a0);
            }
        }

        @Override // wj3.C79575c
        /* renamed from: w */
        public void mo250812w(Object obj, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws Exception {
            Class<?> clsM103747X = abstractC34812a0.m103747X();
            if (clsM103747X == null || this.f342727y.isAssignableFrom(clsM103747X)) {
                this.f342726x.mo250812w(obj, abstractC6655f, abstractC34812a0);
            } else {
                this.f342726x.m250813x(obj, abstractC6655f, abstractC34812a0);
            }
        }
    }

    /* renamed from: a */
    public static C79575c m262208a(C79575c c79575c, Class<?>[] clsArr) {
        return clsArr.length == 1 ? new b(c79575c, clsArr[0]) : new a(c79575c, clsArr);
    }
}
