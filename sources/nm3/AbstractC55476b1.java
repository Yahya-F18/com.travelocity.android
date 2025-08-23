package nm3;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import mm3.C52609q;
import mm3.InterfaceC52616x;

/* compiled from: MultimapBuilder.java */
/* renamed from: nm3.b1 */
/* loaded from: classes10.dex */
public abstract class AbstractC55476b1<K0, V0> {

    /* compiled from: MultimapBuilder.java */
    /* renamed from: nm3.b1$a */
    public class a extends e<Object> {

        /* renamed from: a */
        public final /* synthetic */ int f219659a;

        public a(int i14) {
            this.f219659a = i14;
        }

        @Override // nm3.AbstractC55476b1.e
        /* renamed from: c */
        public <K, V> Map<K, Collection<V>> mo172755c() {
            return C55502j1.m172872c(this.f219659a);
        }
    }

    /* compiled from: MultimapBuilder.java */
    /* renamed from: nm3.b1$b */
    public class b extends e<K0> {

        /* renamed from: a */
        public final /* synthetic */ Comparator f219660a;

        public b(Comparator comparator) {
            this.f219660a = comparator;
        }

        @Override // nm3.AbstractC55476b1.e
        /* renamed from: c */
        public <K extends K0, V> Map<K, Collection<V>> mo172755c() {
            return new TreeMap(this.f219660a);
        }
    }

    /* compiled from: MultimapBuilder.java */
    /* renamed from: nm3.b1$c */
    public static final class c<V> implements InterfaceC52616x<List<V>>, Serializable {

        /* renamed from: d */
        public final int f219661d;

        public c(int i14) {
            this.f219661d = C55539w.m173097b(i14, "expectedValuesPerKey");
        }

        @Override // mm3.InterfaceC52616x
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<V> get() {
            return new ArrayList(this.f219661d);
        }
    }

    /* compiled from: MultimapBuilder.java */
    /* renamed from: nm3.b1$d */
    public static abstract class d<K0, V0> extends AbstractC55476b1<K0, V0> {
        public d() {
            super(null);
        }

        /* renamed from: e */
        public abstract <K extends K0, V extends V0> InterfaceC55534u0<K, V> mo172757e();
    }

    /* compiled from: MultimapBuilder.java */
    /* renamed from: nm3.b1$e */
    public static abstract class e<K0> {

        /* compiled from: MultimapBuilder.java */
        /* renamed from: nm3.b1$e$a */
        public class a extends d<K0, Object> {

            /* renamed from: a */
            public final /* synthetic */ int f219662a;

            /* renamed from: b */
            public final /* synthetic */ e f219663b;

            public a(e eVar, int i14) {
                this.f219662a = i14;
                this.f219663b = eVar;
            }

            @Override // nm3.AbstractC55476b1.d
            /* renamed from: e */
            public <K extends K0, V> InterfaceC55534u0<K, V> mo172757e() {
                return C55480c1.m172764b(this.f219663b.mo172755c(), new c(this.f219662a));
            }
        }

        /* renamed from: a */
        public d<K0, Object> m172758a() {
            return m172759b(2);
        }

        /* renamed from: b */
        public d<K0, Object> m172759b(int i14) {
            C55539w.m173097b(i14, "expectedValuesPerKey");
            return new a(this, i14);
        }

        /* renamed from: c */
        public abstract <K extends K0, V> Map<K, Collection<V>> mo172755c();
    }

    public /* synthetic */ AbstractC55476b1(a aVar) {
        this();
    }

    /* renamed from: a */
    public static e<Object> m172751a() {
        return m172752b(8);
    }

    /* renamed from: b */
    public static e<Object> m172752b(int i14) {
        C55539w.m173097b(i14, "expectedKeys");
        return new a(i14);
    }

    /* renamed from: c */
    public static e<Comparable> m172753c() {
        return m172754d(AbstractC55496h1.m172848d());
    }

    /* renamed from: d */
    public static <K0> e<K0> m172754d(Comparator<K0> comparator) {
        C52609q.m165296q(comparator);
        return new b(comparator);
    }

    public AbstractC55476b1() {
    }
}
