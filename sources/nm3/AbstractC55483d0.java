package nm3;

import io.ably.lib.util.AgentHeaderCreator;
import java.io.Serializable;
import java.lang.Comparable;
import mm3.C52609q;

/* compiled from: Cut.java */
/* renamed from: nm3.d0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55483d0<C extends Comparable> implements Comparable<AbstractC55483d0<C>>, Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final C f219701d;

    /* compiled from: Cut.java */
    /* renamed from: nm3.d0$a */
    public static final class a extends AbstractC55483d0<Comparable<?>> {

        /* renamed from: e */
        public static final a f219702e = new a();
        private static final long serialVersionUID = 0;

        public a() {
            super("");
        }

        private Object readResolve() {
            return f219702e;
        }

        @Override // nm3.AbstractC55483d0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // nm3.AbstractC55483d0, java.lang.Comparable
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public int compareTo(AbstractC55483d0<Comparable<?>> abstractC55483d0) {
            return abstractC55483d0 == this ? 0 : 1;
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: p */
        public void mo172826p(StringBuilder sb4) {
            throw new AssertionError();
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: q */
        public void mo172827q(StringBuilder sb4) {
            sb4.append("+∞)");
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: r */
        public boolean mo172828r(Comparable<?> comparable) {
            return false;
        }

        public String toString() {
            return "+∞";
        }
    }

    /* compiled from: Cut.java */
    /* renamed from: nm3.d0$b */
    public static final class b<C extends Comparable> extends AbstractC55483d0<C> {
        private static final long serialVersionUID = 0;

        public b(C c14) {
            super((Comparable) C52609q.m165296q(c14));
        }

        @Override // nm3.AbstractC55483d0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((AbstractC55483d0) obj);
        }

        @Override // nm3.AbstractC55483d0
        public int hashCode() {
            return ~this.f219701d.hashCode();
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: p */
        public void mo172826p(StringBuilder sb4) {
            sb4.append('(');
            sb4.append(this.f219701d);
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: q */
        public void mo172827q(StringBuilder sb4) {
            sb4.append(this.f219701d);
            sb4.append(']');
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: r */
        public boolean mo172828r(C c14) {
            return C55505k1.m172877f(this.f219701d, c14) < 0;
        }

        public String toString() {
            return AgentHeaderCreator.AGENT_DIVIDER + this.f219701d + "\\";
        }
    }

    /* compiled from: Cut.java */
    /* renamed from: nm3.d0$c */
    public static final class c extends AbstractC55483d0<Comparable<?>> {

        /* renamed from: e */
        public static final c f219703e = new c();
        private static final long serialVersionUID = 0;

        public c() {
            super("");
        }

        private Object readResolve() {
            return f219703e;
        }

        @Override // nm3.AbstractC55483d0
        public int hashCode() {
            return System.identityHashCode(this);
        }

        @Override // nm3.AbstractC55483d0, java.lang.Comparable
        /* renamed from: m */
        public int compareTo(AbstractC55483d0<Comparable<?>> abstractC55483d0) {
            return abstractC55483d0 == this ? 0 : -1;
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: p */
        public void mo172826p(StringBuilder sb4) {
            sb4.append("(-∞");
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: q */
        public void mo172827q(StringBuilder sb4) {
            throw new AssertionError();
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: r */
        public boolean mo172828r(Comparable<?> comparable) {
            return true;
        }

        public String toString() {
            return "-∞";
        }
    }

    /* compiled from: Cut.java */
    /* renamed from: nm3.d0$d */
    public static final class d<C extends Comparable> extends AbstractC55483d0<C> {
        private static final long serialVersionUID = 0;

        public d(C c14) {
            super((Comparable) C52609q.m165296q(c14));
        }

        @Override // nm3.AbstractC55483d0, java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Object obj) {
            return super.compareTo((AbstractC55483d0) obj);
        }

        @Override // nm3.AbstractC55483d0
        public int hashCode() {
            return this.f219701d.hashCode();
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: p */
        public void mo172826p(StringBuilder sb4) {
            sb4.append('[');
            sb4.append(this.f219701d);
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: q */
        public void mo172827q(StringBuilder sb4) {
            sb4.append(this.f219701d);
            sb4.append(')');
        }

        @Override // nm3.AbstractC55483d0
        /* renamed from: r */
        public boolean mo172828r(C c14) {
            return C55505k1.m172877f(this.f219701d, c14) <= 0;
        }

        public String toString() {
            return "\\" + this.f219701d + AgentHeaderCreator.AGENT_DIVIDER;
        }
    }

    public AbstractC55483d0(C c14) {
        this.f219701d = c14;
    }

    /* renamed from: a */
    public static <C extends Comparable> AbstractC55483d0<C> m172821a() {
        return a.f219702e;
    }

    /* renamed from: b */
    public static <C extends Comparable> AbstractC55483d0<C> m172822b(C c14) {
        return new b(c14);
    }

    /* renamed from: i */
    public static <C extends Comparable> AbstractC55483d0<C> m172823i() {
        return c.f219703e;
    }

    /* renamed from: l */
    public static <C extends Comparable> AbstractC55483d0<C> m172824l(C c14) {
        return new d(c14);
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC55483d0) {
            try {
                if (compareTo((AbstractC55483d0) obj) == 0) {
                    return true;
                }
            } catch (ClassCastException unused) {
            }
        }
        return false;
    }

    public abstract int hashCode();

    @Override // java.lang.Comparable
    /* renamed from: m */
    public int compareTo(AbstractC55483d0<C> abstractC55483d0) {
        if (abstractC55483d0 == m172823i()) {
            return 1;
        }
        if (abstractC55483d0 == m172821a()) {
            return -1;
        }
        int iM172877f = C55505k1.m172877f(this.f219701d, abstractC55483d0.f219701d);
        return iM172877f != 0 ? iM172877f : Boolean.compare(this instanceof b, abstractC55483d0 instanceof b);
    }

    /* renamed from: p */
    public abstract void mo172826p(StringBuilder sb4);

    /* renamed from: q */
    public abstract void mo172827q(StringBuilder sb4);

    /* renamed from: r */
    public abstract boolean mo172828r(C c14);
}
