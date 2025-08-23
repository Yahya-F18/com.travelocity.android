package bt3;

import io.reactivex.rxjava3.exceptions.OnErrorNotImplementedException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import rx3.InterfaceC66732c;
import tt3.C74134a;
import ut3.C76444b;
import ws3.AbstractC80857y;
import ws3.C80845m;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88512b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88515e;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88518h;
import zs3.InterfaceC88519i;
import zs3.InterfaceC88520j;
import zs3.InterfaceC88521k;
import zs3.InterfaceC88522l;
import zs3.InterfaceC88523m;
import zs3.InterfaceC88524n;
import zs3.InterfaceC88525o;
import zs3.InterfaceC88526p;
import zs3.InterfaceC88527q;
import zs3.InterfaceC88528r;

/* compiled from: Functions.java */
/* renamed from: bt3.a */
/* loaded from: classes11.dex */
public final class C7014a {

    /* renamed from: a */
    public static final InterfaceC88525o<Object, Object> f36612a = new w();

    /* renamed from: b */
    public static final Runnable f36613b = new q();

    /* renamed from: c */
    public static final InterfaceC88511a f36614c = new n();

    /* renamed from: d */
    public static final InterfaceC88517g<Object> f36615d = new o();

    /* renamed from: e */
    public static final InterfaceC88517g<Throwable> f36616e = new s();

    /* renamed from: f */
    public static final InterfaceC88517g<Throwable> f36617f = new f0();

    /* renamed from: g */
    public static final InterfaceC88526p f36618g = new p();

    /* renamed from: h */
    public static final InterfaceC88527q<Object> f36619h = new k0();

    /* renamed from: i */
    public static final InterfaceC88527q<Object> f36620i = new t();

    /* renamed from: j */
    public static final InterfaceC88528r<Object> f36621j = new e0();

    /* renamed from: k */
    public static final InterfaceC88517g<InterfaceC66732c> f36622k = new z();

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$a */
    public static final class a<T> implements InterfaceC88517g<T> {

        /* renamed from: d */
        public final InterfaceC88511a f36623d;

        public a(InterfaceC88511a interfaceC88511a) {
            this.f36623d = interfaceC88511a;
        }

        @Override // zs3.InterfaceC88517g
        public void accept(T t14) throws Throwable {
            this.f36623d.run();
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$a0 */
    public enum a0 implements Comparator<Object> {
        INSTANCE;

        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            return ((Comparable) obj).compareTo(obj2);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$b */
    public static final class b<T1, T2, R> implements InterfaceC88525o<Object[], R> {

        /* renamed from: d */
        public final InterfaceC88513c<? super T1, ? super T2, ? extends R> f36626d;

        public b(InterfaceC88513c<? super T1, ? super T2, ? extends R> interfaceC88513c) {
            this.f36626d = interfaceC88513c;
        }

        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 2) {
                return this.f36626d.apply(objArr[0], objArr[1]);
            }
            throw new IllegalArgumentException("Array of size 2 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$b0 */
    public static final class b0<T> implements InterfaceC88511a {

        /* renamed from: d */
        public final InterfaceC88517g<? super C80845m<T>> f36627d;

        public b0(InterfaceC88517g<? super C80845m<T>> interfaceC88517g) {
            this.f36627d = interfaceC88517g;
        }

        @Override // zs3.InterfaceC88511a
        public void run() throws Throwable {
            this.f36627d.accept(C80845m.m255816a());
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$c */
    public static final class c<T1, T2, T3, R> implements InterfaceC88525o<Object[], R> {

        /* renamed from: d */
        public final InterfaceC88518h<T1, T2, T3, R> f36628d;

        public c(InterfaceC88518h<T1, T2, T3, R> interfaceC88518h) {
            this.f36628d = interfaceC88518h;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 3) {
                return (R) this.f36628d.apply(objArr[0], objArr[1], objArr[2]);
            }
            throw new IllegalArgumentException("Array of size 3 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$c0 */
    public static final class c0<T> implements InterfaceC88517g<Throwable> {

        /* renamed from: d */
        public final InterfaceC88517g<? super C80845m<T>> f36629d;

        public c0(InterfaceC88517g<? super C80845m<T>> interfaceC88517g) {
            this.f36629d = interfaceC88517g;
        }

        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th4) throws Throwable {
            this.f36629d.accept(C80845m.m255817b(th4));
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$d */
    public static final class d<T1, T2, T3, T4, R> implements InterfaceC88525o<Object[], R> {

        /* renamed from: d */
        public final InterfaceC88519i<T1, T2, T3, T4, R> f36630d;

        public d(InterfaceC88519i<T1, T2, T3, T4, R> interfaceC88519i) {
            this.f36630d = interfaceC88519i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 4) {
                return (R) this.f36630d.apply(objArr[0], objArr[1], objArr[2], objArr[3]);
            }
            throw new IllegalArgumentException("Array of size 4 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$d0 */
    public static final class d0<T> implements InterfaceC88517g<T> {

        /* renamed from: d */
        public final InterfaceC88517g<? super C80845m<T>> f36631d;

        public d0(InterfaceC88517g<? super C80845m<T>> interfaceC88517g) {
            this.f36631d = interfaceC88517g;
        }

        @Override // zs3.InterfaceC88517g
        public void accept(T t14) throws Throwable {
            this.f36631d.accept(C80845m.m255818c(t14));
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$e */
    public static final class e<T1, T2, T3, T4, T5, R> implements InterfaceC88525o<Object[], R> {

        /* renamed from: d */
        public final InterfaceC88520j<T1, T2, T3, T4, T5, R> f36632d;

        public e(InterfaceC88520j<T1, T2, T3, T4, T5, R> interfaceC88520j) {
            this.f36632d = interfaceC88520j;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 5) {
                return (R) this.f36632d.apply(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4]);
            }
            throw new IllegalArgumentException("Array of size 5 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$e0 */
    public static final class e0 implements InterfaceC88528r<Object> {
        @Override // zs3.InterfaceC88528r
        public Object get() {
            return null;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$f */
    public static final class f<T1, T2, T3, T4, T5, T6, R> implements InterfaceC88525o<Object[], R> {

        /* renamed from: d */
        public final InterfaceC88521k<T1, T2, T3, T4, T5, T6, R> f36633d;

        public f(InterfaceC88521k<T1, T2, T3, T4, T5, T6, R> interfaceC88521k) {
            this.f36633d = interfaceC88521k;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 6) {
                return (R) this.f36633d.mo40996a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5]);
            }
            throw new IllegalArgumentException("Array of size 6 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$f0 */
    public static final class f0 implements InterfaceC88517g<Throwable> {
        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th4) {
            C74134a.m233755t(new OnErrorNotImplementedException(th4));
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$g */
    public static final class g<T1, T2, T3, T4, T5, T6, T7, R> implements InterfaceC88525o<Object[], R> {

        /* renamed from: d */
        public final InterfaceC88522l<T1, T2, T3, T4, T5, T6, T7, R> f36634d;

        public g(InterfaceC88522l<T1, T2, T3, T4, T5, T6, T7, R> interfaceC88522l) {
            this.f36634d = interfaceC88522l;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 7) {
                return (R) this.f36634d.apply(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6]);
            }
            throw new IllegalArgumentException("Array of size 7 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$g0 */
    public static final class g0<T> implements InterfaceC88525o<T, C76444b<T>> {

        /* renamed from: d */
        public final TimeUnit f36635d;

        /* renamed from: e */
        public final AbstractC80857y f36636e;

        public g0(TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
            this.f36635d = timeUnit;
            this.f36636e = abstractC80857y;
        }

        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C76444b<T> apply(T t14) {
            return new C76444b<>(t14, this.f36636e.m255829d(this.f36635d), this.f36635d);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$h */
    public static final class h<T1, T2, T3, T4, T5, T6, T7, T8, R> implements InterfaceC88525o<Object[], R> {

        /* renamed from: d */
        public final InterfaceC88523m<T1, T2, T3, T4, T5, T6, T7, T8, R> f36637d;

        public h(InterfaceC88523m<T1, T2, T3, T4, T5, T6, T7, T8, R> interfaceC88523m) {
            this.f36637d = interfaceC88523m;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length == 8) {
                return (R) this.f36637d.mo40995a(objArr[0], objArr[1], objArr[2], objArr[3], objArr[4], objArr[5], objArr[6], objArr[7]);
            }
            throw new IllegalArgumentException("Array of size 8 expected but got " + objArr.length);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$h0 */
    public static final class h0<K, T> implements InterfaceC88512b<Map<K, T>, T> {

        /* renamed from: a */
        public final InterfaceC88525o<? super T, ? extends K> f36638a;

        public h0(InterfaceC88525o<? super T, ? extends K> interfaceC88525o) {
            this.f36638a = interfaceC88525o;
        }

        @Override // zs3.InterfaceC88512b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, T> map, T t14) throws Throwable {
            map.put(this.f36638a.apply(t14), t14);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$i */
    public static final class i<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> implements InterfaceC88525o<Object[], R> {
        public i(InterfaceC88524n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> interfaceC88524n) {
        }

        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public R apply(Object[] objArr) throws Throwable {
            if (objArr.length != 9) {
                throw new IllegalArgumentException("Array of size 9 expected but got " + objArr.length);
            }
            Object obj = objArr[0];
            Object obj2 = objArr[1];
            Object obj3 = objArr[2];
            Object obj4 = objArr[3];
            Object obj5 = objArr[4];
            Object obj6 = objArr[5];
            Object obj7 = objArr[6];
            Object obj8 = objArr[7];
            Object obj9 = objArr[8];
            throw null;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$i0 */
    public static final class i0<K, V, T> implements InterfaceC88512b<Map<K, V>, T> {

        /* renamed from: a */
        public final InterfaceC88525o<? super T, ? extends V> f36639a;

        /* renamed from: b */
        public final InterfaceC88525o<? super T, ? extends K> f36640b;

        public i0(InterfaceC88525o<? super T, ? extends V> interfaceC88525o, InterfaceC88525o<? super T, ? extends K> interfaceC88525o2) {
            this.f36639a = interfaceC88525o;
            this.f36640b = interfaceC88525o2;
        }

        @Override // zs3.InterfaceC88512b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, V> map, T t14) throws Throwable {
            map.put(this.f36640b.apply(t14), this.f36639a.apply(t14));
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$j */
    public static final class j<T> implements InterfaceC88528r<List<T>> {

        /* renamed from: d */
        public final int f36641d;

        public j(int i14) {
            this.f36641d = i14;
        }

        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> get() {
            return new ArrayList(this.f36641d);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$j0 */
    public static final class j0<K, V, T> implements InterfaceC88512b<Map<K, Collection<V>>, T> {

        /* renamed from: a */
        public final InterfaceC88525o<? super K, ? extends Collection<? super V>> f36642a;

        /* renamed from: b */
        public final InterfaceC88525o<? super T, ? extends V> f36643b;

        /* renamed from: c */
        public final InterfaceC88525o<? super T, ? extends K> f36644c;

        public j0(InterfaceC88525o<? super K, ? extends Collection<? super V>> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, InterfaceC88525o<? super T, ? extends K> interfaceC88525o3) {
            this.f36642a = interfaceC88525o;
            this.f36643b = interfaceC88525o2;
            this.f36644c = interfaceC88525o3;
        }

        @Override // zs3.InterfaceC88512b
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Map<K, Collection<V>> map, T t14) throws Throwable {
            K kApply = this.f36644c.apply(t14);
            Collection<? super V> collectionApply = (Collection) map.get(kApply);
            if (collectionApply == null) {
                collectionApply = this.f36642a.apply(kApply);
                map.put(kApply, collectionApply);
            }
            collectionApply.add(this.f36643b.apply(t14));
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$k */
    public static final class k<T> implements InterfaceC88527q<T> {
        public k(InterfaceC88515e interfaceC88515e) {
        }

        @Override // zs3.InterfaceC88527q
        public boolean test(T t14) throws Throwable {
            throw null;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$k0 */
    public static final class k0 implements InterfaceC88527q<Object> {
        @Override // zs3.InterfaceC88527q
        public boolean test(Object obj) {
            return true;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$l */
    public static final class l<T, U> implements InterfaceC88525o<T, U> {

        /* renamed from: d */
        public final Class<U> f36645d;

        public l(Class<U> cls) {
            this.f36645d = cls;
        }

        @Override // zs3.InterfaceC88525o
        public U apply(T t14) {
            return this.f36645d.cast(t14);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$m */
    public static final class m<T, U> implements InterfaceC88527q<T> {

        /* renamed from: d */
        public final Class<U> f36646d;

        public m(Class<U> cls) {
            this.f36646d = cls;
        }

        @Override // zs3.InterfaceC88527q
        public boolean test(T t14) {
            return this.f36646d.isInstance(t14);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$p */
    public static final class p implements InterfaceC88526p {
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$r */
    public static final class r<T> implements InterfaceC88527q<T> {

        /* renamed from: d */
        public final T f36647d;

        public r(T t14) {
            this.f36647d = t14;
        }

        @Override // zs3.InterfaceC88527q
        public boolean test(T t14) {
            return Objects.equals(t14, this.f36647d);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$s */
    public static final class s implements InterfaceC88517g<Throwable> {
        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Throwable th4) {
            C74134a.m233755t(th4);
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$t */
    public static final class t implements InterfaceC88527q<Object> {
        @Override // zs3.InterfaceC88527q
        public boolean test(Object obj) {
            return false;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$u */
    public static final class u implements InterfaceC88511a {

        /* renamed from: d */
        public final Future<?> f36648d;

        public u(Future<?> future) {
            this.f36648d = future;
        }

        @Override // zs3.InterfaceC88511a
        public void run() throws Exception {
            this.f36648d.get();
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$v */
    public enum v implements InterfaceC88528r<Set<Object>> {
        INSTANCE;

        @Override // zs3.InterfaceC88528r
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Set<Object> get() {
            return new HashSet();
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$x */
    public static final class x<T, U> implements Callable<U>, InterfaceC88528r<U>, InterfaceC88525o<T, U> {

        /* renamed from: d */
        public final U f36651d;

        public x(U u14) {
            this.f36651d = u14;
        }

        @Override // zs3.InterfaceC88525o
        public U apply(T t14) {
            return this.f36651d;
        }

        @Override // java.util.concurrent.Callable
        public U call() {
            return this.f36651d;
        }

        @Override // zs3.InterfaceC88528r
        public U get() {
            return this.f36651d;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$y */
    public static final class y<T> implements InterfaceC88525o<List<T>, List<T>> {

        /* renamed from: d */
        public final Comparator<? super T> f36652d;

        public y(Comparator<? super T> comparator) {
            this.f36652d = comparator;
        }

        @Override // zs3.InterfaceC88525o
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<T> apply(List<T> list) {
            Collections.sort(list, this.f36652d);
            return list;
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$z */
    public static final class z implements InterfaceC88517g<InterfaceC66732c> {
        @Override // zs3.InterfaceC88517g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(InterfaceC66732c interfaceC66732c) {
            interfaceC66732c.request(Long.MAX_VALUE);
        }
    }

    /* renamed from: A */
    public static <T1, T2, T3, T4, T5, T6, T7, R> InterfaceC88525o<Object[], R> m29890A(InterfaceC88522l<T1, T2, T3, T4, T5, T6, T7, R> interfaceC88522l) {
        return new g(interfaceC88522l);
    }

    /* renamed from: B */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> InterfaceC88525o<Object[], R> m29891B(InterfaceC88523m<T1, T2, T3, T4, T5, T6, T7, T8, R> interfaceC88523m) {
        return new h(interfaceC88523m);
    }

    /* renamed from: C */
    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> InterfaceC88525o<Object[], R> m29892C(InterfaceC88524n<T1, T2, T3, T4, T5, T6, T7, T8, T9, R> interfaceC88524n) {
        return new i(interfaceC88524n);
    }

    /* renamed from: D */
    public static <T, K> InterfaceC88512b<Map<K, T>, T> m29893D(InterfaceC88525o<? super T, ? extends K> interfaceC88525o) {
        return new h0(interfaceC88525o);
    }

    /* renamed from: E */
    public static <T, K, V> InterfaceC88512b<Map<K, V>, T> m29894E(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2) {
        return new i0(interfaceC88525o2, interfaceC88525o);
    }

    /* renamed from: F */
    public static <T, K, V> InterfaceC88512b<Map<K, Collection<V>>, T> m29895F(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, InterfaceC88525o<? super K, ? extends Collection<? super V>> interfaceC88525o3) {
        return new j0(interfaceC88525o3, interfaceC88525o2, interfaceC88525o);
    }

    /* renamed from: a */
    public static <T> InterfaceC88517g<T> m29896a(InterfaceC88511a interfaceC88511a) {
        return new a(interfaceC88511a);
    }

    /* renamed from: b */
    public static <T> InterfaceC88527q<T> m29897b() {
        return (InterfaceC88527q<T>) f36620i;
    }

    /* renamed from: c */
    public static <T> InterfaceC88527q<T> m29898c() {
        return (InterfaceC88527q<T>) f36619h;
    }

    /* renamed from: d */
    public static <T, U> InterfaceC88525o<T, U> m29899d(Class<U> cls) {
        return new l(cls);
    }

    /* renamed from: e */
    public static <T> InterfaceC88528r<List<T>> m29900e(int i14) {
        return new j(i14);
    }

    /* renamed from: f */
    public static <T> InterfaceC88528r<Set<T>> m29901f() {
        return v.INSTANCE;
    }

    /* renamed from: g */
    public static <T> InterfaceC88517g<T> m29902g() {
        return (InterfaceC88517g<T>) f36615d;
    }

    /* renamed from: h */
    public static <T> InterfaceC88527q<T> m29903h(T t14) {
        return new r(t14);
    }

    /* renamed from: i */
    public static InterfaceC88511a m29904i(Future<?> future) {
        return new u(future);
    }

    /* renamed from: j */
    public static <T> InterfaceC88525o<T, T> m29905j() {
        return (InterfaceC88525o<T, T>) f36612a;
    }

    /* renamed from: k */
    public static <T, U> InterfaceC88527q<T> m29906k(Class<U> cls) {
        return new m(cls);
    }

    /* renamed from: l */
    public static <T, U> InterfaceC88525o<T, U> m29907l(U u14) {
        return new x(u14);
    }

    /* renamed from: m */
    public static <T> InterfaceC88528r<T> m29908m(T t14) {
        return new x(t14);
    }

    /* renamed from: n */
    public static <T> InterfaceC88525o<List<T>, List<T>> m29909n(Comparator<? super T> comparator) {
        return new y(comparator);
    }

    /* renamed from: o */
    public static <T> Comparator<T> m29910o() {
        return a0.INSTANCE;
    }

    /* renamed from: p */
    public static <T> InterfaceC88511a m29911p(InterfaceC88517g<? super C80845m<T>> interfaceC88517g) {
        return new b0(interfaceC88517g);
    }

    /* renamed from: q */
    public static <T> InterfaceC88517g<Throwable> m29912q(InterfaceC88517g<? super C80845m<T>> interfaceC88517g) {
        return new c0(interfaceC88517g);
    }

    /* renamed from: r */
    public static <T> InterfaceC88517g<T> m29913r(InterfaceC88517g<? super C80845m<T>> interfaceC88517g) {
        return new d0(interfaceC88517g);
    }

    /* renamed from: s */
    public static <T> InterfaceC88528r<T> m29914s() {
        return (InterfaceC88528r<T>) f36621j;
    }

    /* renamed from: t */
    public static <T> InterfaceC88527q<T> m29915t(InterfaceC88515e interfaceC88515e) {
        return new k(interfaceC88515e);
    }

    /* renamed from: u */
    public static <T> InterfaceC88525o<T, C76444b<T>> m29916u(TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return new g0(timeUnit, abstractC80857y);
    }

    /* renamed from: v */
    public static <T1, T2, R> InterfaceC88525o<Object[], R> m29917v(InterfaceC88513c<? super T1, ? super T2, ? extends R> interfaceC88513c) {
        return new b(interfaceC88513c);
    }

    /* renamed from: w */
    public static <T1, T2, T3, R> InterfaceC88525o<Object[], R> m29918w(InterfaceC88518h<T1, T2, T3, R> interfaceC88518h) {
        return new c(interfaceC88518h);
    }

    /* renamed from: x */
    public static <T1, T2, T3, T4, R> InterfaceC88525o<Object[], R> m29919x(InterfaceC88519i<T1, T2, T3, T4, R> interfaceC88519i) {
        return new d(interfaceC88519i);
    }

    /* renamed from: y */
    public static <T1, T2, T3, T4, T5, R> InterfaceC88525o<Object[], R> m29920y(InterfaceC88520j<T1, T2, T3, T4, T5, R> interfaceC88520j) {
        return new e(interfaceC88520j);
    }

    /* renamed from: z */
    public static <T1, T2, T3, T4, T5, T6, R> InterfaceC88525o<Object[], R> m29921z(InterfaceC88521k<T1, T2, T3, T4, T5, T6, R> interfaceC88521k) {
        return new f(interfaceC88521k);
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$n */
    public static final class n implements InterfaceC88511a {
        public String toString() {
            return "EmptyAction";
        }

        @Override // zs3.InterfaceC88511a
        public void run() {
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$q */
    public static final class q implements Runnable {
        public String toString() {
            return "EmptyRunnable";
        }

        @Override // java.lang.Runnable
        public void run() {
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$o */
    public static final class o implements InterfaceC88517g<Object> {
        public String toString() {
            return "EmptyConsumer";
        }

        @Override // zs3.InterfaceC88517g
        public void accept(Object obj) {
        }
    }

    /* compiled from: Functions.java */
    /* renamed from: bt3.a$w */
    public static final class w implements InterfaceC88525o<Object, Object> {
        public String toString() {
            return "IdentityFunction";
        }

        @Override // zs3.InterfaceC88525o
        public Object apply(Object obj) {
            return obj;
        }
    }
}
