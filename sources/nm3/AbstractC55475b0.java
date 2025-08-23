package nm3;

import java.util.Comparator;

/* compiled from: ComparisonChain.java */
/* renamed from: nm3.b0 */
/* loaded from: classes10.dex */
public abstract class AbstractC55475b0 {

    /* renamed from: a */
    public static final AbstractC55475b0 f219655a = new a();

    /* renamed from: b */
    public static final AbstractC55475b0 f219656b = new b(-1);

    /* renamed from: c */
    public static final AbstractC55475b0 f219657c = new b(1);

    /* compiled from: ComparisonChain.java */
    /* renamed from: nm3.b0$a */
    public class a extends AbstractC55475b0 {
        public a() {
            super(null);
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: d */
        public AbstractC55475b0 mo172743d(int i14, int i15) {
            return m172750l(Integer.compare(i14, i15));
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: e */
        public AbstractC55475b0 mo172744e(long j14, long j15) {
            return m172750l(Long.compare(j14, j15));
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: f */
        public AbstractC55475b0 mo172745f(Comparable<?> comparable, Comparable<?> comparable2) {
            return m172750l(comparable.compareTo(comparable2));
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: g */
        public <T> AbstractC55475b0 mo172746g(T t14, T t15, Comparator<T> comparator) {
            return m172750l(comparator.compare(t14, t15));
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: h */
        public AbstractC55475b0 mo172747h(boolean z14, boolean z15) {
            return m172750l(Boolean.compare(z14, z15));
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: i */
        public AbstractC55475b0 mo172748i(boolean z14, boolean z15) {
            return m172750l(Boolean.compare(z15, z14));
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: j */
        public int mo172749j() {
            return 0;
        }

        /* renamed from: l */
        public AbstractC55475b0 m172750l(int i14) {
            return i14 < 0 ? AbstractC55475b0.f219656b : i14 > 0 ? AbstractC55475b0.f219657c : AbstractC55475b0.f219655a;
        }
    }

    public /* synthetic */ AbstractC55475b0(a aVar) {
        this();
    }

    /* renamed from: k */
    public static AbstractC55475b0 m172742k() {
        return f219655a;
    }

    /* renamed from: d */
    public abstract AbstractC55475b0 mo172743d(int i14, int i15);

    /* renamed from: e */
    public abstract AbstractC55475b0 mo172744e(long j14, long j15);

    /* renamed from: f */
    public abstract AbstractC55475b0 mo172745f(Comparable<?> comparable, Comparable<?> comparable2);

    /* renamed from: g */
    public abstract <T> AbstractC55475b0 mo172746g(T t14, T t15, Comparator<T> comparator);

    /* renamed from: h */
    public abstract AbstractC55475b0 mo172747h(boolean z14, boolean z15);

    /* renamed from: i */
    public abstract AbstractC55475b0 mo172748i(boolean z14, boolean z15);

    /* renamed from: j */
    public abstract int mo172749j();

    public AbstractC55475b0() {
    }

    /* compiled from: ComparisonChain.java */
    /* renamed from: nm3.b0$b */
    public static final class b extends AbstractC55475b0 {

        /* renamed from: d */
        public final int f219658d;

        public b(int i14) {
            super(null);
            this.f219658d = i14;
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: j */
        public int mo172749j() {
            return this.f219658d;
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: d */
        public AbstractC55475b0 mo172743d(int i14, int i15) {
            return this;
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: e */
        public AbstractC55475b0 mo172744e(long j14, long j15) {
            return this;
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: f */
        public AbstractC55475b0 mo172745f(Comparable<?> comparable, Comparable<?> comparable2) {
            return this;
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: h */
        public AbstractC55475b0 mo172747h(boolean z14, boolean z15) {
            return this;
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: i */
        public AbstractC55475b0 mo172748i(boolean z14, boolean z15) {
            return this;
        }

        @Override // nm3.AbstractC55475b0
        /* renamed from: g */
        public <T> AbstractC55475b0 mo172746g(T t14, T t15, Comparator<T> comparator) {
            return this;
        }
    }
}
