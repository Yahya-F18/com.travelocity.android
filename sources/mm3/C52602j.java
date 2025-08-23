package mm3;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* compiled from: Joiner.java */
/* renamed from: mm3.j */
/* loaded from: classes10.dex */
public class C52602j {

    /* renamed from: a */
    public final String f210596a;

    /* compiled from: Joiner.java */
    /* renamed from: mm3.j$a */
    public class a extends C52602j {
        public a(C52602j c52602j) {
            super(c52602j, null);
        }

        @Override // mm3.C52602j
        /* renamed from: b */
        public <A extends Appendable> A mo165241b(A a14, Iterator<? extends Object> it) throws IOException {
            C52609q.m165297r(a14, "appendable");
            C52609q.m165297r(it, "parts");
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (next != null) {
                    a14.append(C52602j.this.m165247j(next));
                    break;
                }
            }
            while (it.hasNext()) {
                Object next2 = it.next();
                if (next2 != null) {
                    a14.append(C52602j.this.f210596a);
                    a14.append(C52602j.this.m165247j(next2));
                }
            }
            return a14;
        }

        @Override // mm3.C52602j
        /* renamed from: k */
        public b mo165248k(String str) {
            throw new UnsupportedOperationException("can't use .skipNulls() with maps");
        }
    }

    /* compiled from: Joiner.java */
    /* renamed from: mm3.j$b */
    public static final class b {

        /* renamed from: a */
        public final C52602j f210598a;

        /* renamed from: b */
        public final String f210599b;

        public /* synthetic */ b(C52602j c52602j, String str, C52601i c52601i) {
            this(c52602j, str);
        }

        /* renamed from: a */
        public <A extends Appendable> A m165249a(A a14, Iterator<? extends Map.Entry<?, ?>> it) throws IOException {
            C52609q.m165296q(a14);
            if (it.hasNext()) {
                Map.Entry<?, ?> next = it.next();
                a14.append(this.f210598a.m165247j(next.getKey()));
                a14.append(this.f210599b);
                a14.append(this.f210598a.m165247j(next.getValue()));
                while (it.hasNext()) {
                    a14.append(this.f210598a.f210596a);
                    Map.Entry<?, ?> next2 = it.next();
                    a14.append(this.f210598a.m165247j(next2.getKey()));
                    a14.append(this.f210599b);
                    a14.append(this.f210598a.m165247j(next2.getValue()));
                }
            }
            return a14;
        }

        /* renamed from: b */
        public StringBuilder m165250b(StringBuilder sb4, Iterator<? extends Map.Entry<?, ?>> it) {
            try {
                m165249a(sb4, it);
                return sb4;
            } catch (IOException e14) {
                throw new AssertionError(e14);
            }
        }

        /* renamed from: c */
        public String m165251c(Iterable<? extends Map.Entry<?, ?>> iterable) {
            return m165252d(iterable.iterator());
        }

        /* renamed from: d */
        public String m165252d(Iterator<? extends Map.Entry<?, ?>> it) {
            return m165250b(new StringBuilder(), it).toString();
        }

        /* renamed from: e */
        public String m165253e(Map<?, ?> map) {
            return m165251c(map.entrySet());
        }

        public b(C52602j c52602j, String str) {
            this.f210598a = c52602j;
            this.f210599b = (String) C52609q.m165296q(str);
        }
    }

    public /* synthetic */ C52602j(C52602j c52602j, C52601i c52601i) {
        this(c52602j);
    }

    /* renamed from: g */
    public static C52602j m165239g(char c14) {
        return new C52602j(String.valueOf(c14));
    }

    /* renamed from: h */
    public static C52602j m165240h(String str) {
        return new C52602j(str);
    }

    /* renamed from: b */
    public <A extends Appendable> A mo165241b(A a14, Iterator<? extends Object> it) throws IOException {
        C52609q.m165296q(a14);
        if (it.hasNext()) {
            a14.append(m165247j(it.next()));
            while (it.hasNext()) {
                a14.append(this.f210596a);
                a14.append(m165247j(it.next()));
            }
        }
        return a14;
    }

    /* renamed from: c */
    public final StringBuilder m165242c(StringBuilder sb4, Iterable<? extends Object> iterable) {
        return m165243d(sb4, iterable.iterator());
    }

    /* renamed from: d */
    public final StringBuilder m165243d(StringBuilder sb4, Iterator<? extends Object> it) {
        try {
            mo165241b(sb4, it);
            return sb4;
        } catch (IOException e14) {
            throw new AssertionError(e14);
        }
    }

    /* renamed from: e */
    public final String m165244e(Iterable<? extends Object> iterable) {
        return m165245f(iterable.iterator());
    }

    /* renamed from: f */
    public final String m165245f(Iterator<? extends Object> it) {
        return m165243d(new StringBuilder(), it).toString();
    }

    /* renamed from: i */
    public C52602j m165246i() {
        return new a(this);
    }

    /* renamed from: j */
    public CharSequence m165247j(Object obj) {
        Objects.requireNonNull(obj);
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }

    /* renamed from: k */
    public b mo165248k(String str) {
        return new b(this, str, null);
    }

    public C52602j(String str) {
        this.f210596a = (String) C52609q.m165296q(str);
    }

    public C52602j(C52602j c52602j) {
        this.f210596a = c52602j.f210596a;
    }
}
