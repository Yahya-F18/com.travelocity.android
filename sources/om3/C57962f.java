package om3;

import java.util.HashMap;
import java.util.Map;
import mm3.C52609q;

/* compiled from: Escapers.java */
/* renamed from: om3.f */
/* loaded from: classes10.dex */
public final class C57962f {

    /* renamed from: a */
    public static final AbstractC57961e f230485a = new a();

    /* compiled from: Escapers.java */
    /* renamed from: om3.f$a */
    public class a extends AbstractC57959c {
        @Override // om3.AbstractC57961e
        /* renamed from: a */
        public String mo181253a(String str) {
            return (String) C52609q.m165296q(str);
        }

        @Override // om3.AbstractC57959c
        /* renamed from: b */
        public char[] mo181254b(char c14) {
            return null;
        }
    }

    /* compiled from: Escapers.java */
    /* renamed from: om3.f$b */
    public static final class b {

        /* renamed from: a */
        public final Map<Character, String> f230486a;

        /* renamed from: b */
        public char f230487b;

        /* renamed from: c */
        public char f230488c;

        /* renamed from: d */
        public String f230489d;

        /* compiled from: Escapers.java */
        /* renamed from: om3.f$b$a */
        public class a extends AbstractC57957a {

            /* renamed from: f */
            public final char[] f230490f;

            public a(Map map, char c14, char c15) {
                super((Map<Character, String>) map, c14, c15);
                this.f230490f = b.this.f230489d != null ? b.this.f230489d.toCharArray() : null;
            }

            @Override // om3.AbstractC57957a
            /* renamed from: e */
            public char[] mo181255e(char c14) {
                return this.f230490f;
            }
        }

        public /* synthetic */ b(a aVar) {
            this();
        }

        /* renamed from: b */
        public b m181263b(char c14, String str) {
            C52609q.m165296q(str);
            this.f230486a.put(Character.valueOf(c14), str);
            return this;
        }

        /* renamed from: c */
        public AbstractC57961e m181264c() {
            return new a(this.f230486a, this.f230487b, this.f230488c);
        }

        public b() {
            this.f230486a = new HashMap();
            this.f230487b = (char) 0;
            this.f230488c = (char) 65535;
            this.f230489d = null;
        }
    }

    /* renamed from: a */
    public static b m181261a() {
        return new b(null);
    }
}
