package ws3;

import bt3.C7014a;
import bt3.C7015b;
import dt3.C23151b;
import dt3.C23152c;
import dt3.C23153d;
import dt3.C23154e;
import dt3.C23155f;
import dt3.C23156g;
import dt3.C23157h;
import dt3.C23158i;
import et3.C25665f;
import et3.C25666g;
import et3.C25672m;
import et3.C25674o;
import et3.C25678s;
import et3.FutureC25675p;
import gt3.C30672e;
import gt3.C30679l;
import ht3.C33020c;
import io.reactivex.rxjava3.observers.C35181e;
import io.reactivex.rxjava3.observers.C35183g;
import it3.C35576b;
import it3.C35577c;
import it3.C35578d;
import it3.C35579e;
import it3.C35580f;
import it3.C35581g;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Optional;
import java.util.Spliterators;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collector;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import jt3.C37991a0;
import jt3.C37992a1;
import jt3.C37993a2;
import jt3.C37994a3;
import jt3.C37995a4;
import jt3.C37996b;
import jt3.C37997b0;
import jt3.C37998b1;
import jt3.C37999b2;
import jt3.C38000b3;
import jt3.C38001b4;
import jt3.C38002c;
import jt3.C38003c0;
import jt3.C38004c1;
import jt3.C38005c2;
import jt3.C38006c3;
import jt3.C38007c4;
import jt3.C38008d;
import jt3.C38009d0;
import jt3.C38010d1;
import jt3.C38011d2;
import jt3.C38012d3;
import jt3.C38013d4;
import jt3.C38014e;
import jt3.C38015e0;
import jt3.C38016e1;
import jt3.C38017e2;
import jt3.C38021f0;
import jt3.C38022f1;
import jt3.C38023f2;
import jt3.C38024f3;
import jt3.C38025f4;
import jt3.C38026g;
import jt3.C38027g0;
import jt3.C38028g1;
import jt3.C38029g2;
import jt3.C38030g3;
import jt3.C38031g4;
import jt3.C38032h;
import jt3.C38033h0;
import jt3.C38034h1;
import jt3.C38035h2;
import jt3.C38036h3;
import jt3.C38037h4;
import jt3.C38039i0;
import jt3.C38040i1;
import jt3.C38041i2;
import jt3.C38042i3;
import jt3.C38043i4;
import jt3.C38044j;
import jt3.C38045j0;
import jt3.C38046j1;
import jt3.C38047j2;
import jt3.C38048j3;
import jt3.C38049j4;
import jt3.C38050k;
import jt3.C38051k0;
import jt3.C38052k1;
import jt3.C38053k2;
import jt3.C38054k3;
import jt3.C38055k4;
import jt3.C38056l;
import jt3.C38057l0;
import jt3.C38058l1;
import jt3.C38059l2;
import jt3.C38060l3;
import jt3.C38062m;
import jt3.C38063m0;
import jt3.C38064m1;
import jt3.C38065m2;
import jt3.C38066m3;
import jt3.C38067m4;
import jt3.C38068n;
import jt3.C38069n0;
import jt3.C38070n1;
import jt3.C38071n2;
import jt3.C38072n3;
import jt3.C38073n4;
import jt3.C38074o;
import jt3.C38075o0;
import jt3.C38076o1;
import jt3.C38077o2;
import jt3.C38078o3;
import jt3.C38079o4;
import jt3.C38080p;
import jt3.C38082p1;
import jt3.C38083p2;
import jt3.C38084p3;
import jt3.C38085p4;
import jt3.C38087q0;
import jt3.C38088q1;
import jt3.C38089q2;
import jt3.C38090q3;
import jt3.C38091q4;
import jt3.C38092r;
import jt3.C38093r0;
import jt3.C38094r1;
import jt3.C38096r3;
import jt3.C38098s;
import jt3.C38099s0;
import jt3.C38100s1;
import jt3.C38101s2;
import jt3.C38102s3;
import jt3.C38103t;
import jt3.C38104t0;
import jt3.C38105t1;
import jt3.C38106t2;
import jt3.C38107t3;
import jt3.C38108u;
import jt3.C38109u0;
import jt3.C38110u1;
import jt3.C38111u2;
import jt3.C38112u3;
import jt3.C38113v;
import jt3.C38114v0;
import jt3.C38115v1;
import jt3.C38116v2;
import jt3.C38117v3;
import jt3.C38118w;
import jt3.C38120w1;
import jt3.C38121w2;
import jt3.C38122w3;
import jt3.C38123x;
import jt3.C38124x0;
import jt3.C38125x1;
import jt3.C38126x2;
import jt3.C38127x3;
import jt3.C38128y;
import jt3.C38129y0;
import jt3.C38130y1;
import jt3.C38131y2;
import jt3.C38132y3;
import jt3.C38134z0;
import jt3.C38135z1;
import jt3.C38136z2;
import jt3.C38137z3;
import kt3.C41825o;
import pt3.C60986j;
import pt3.EnumC60978b;
import pt3.EnumC60985i;
import pt3.EnumC60988l;
import rt3.AbstractC65979a;
import rt3.AbstractC65980b;
import rx3.InterfaceC66730a;
import st3.InterfaceC69714e;
import tt3.C74134a;
import ut3.C76443a;
import ut3.C76444b;
import xs3.InterfaceC83962c;
import xs3.InterfaceC83963d;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88512b;
import zs3.InterfaceC88513c;
import zs3.InterfaceC88514d;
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
import zs3.InterfaceC88527q;
import zs3.InterfaceC88528r;

/* compiled from: Observable.java */
/* renamed from: ws3.q */
/* loaded from: classes11.dex */
public abstract class AbstractC80849q<T> implements InterfaceC80854v<T> {

    /* compiled from: Observable.java */
    /* renamed from: ws3.q$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f334018a;

        static {
            int[] iArr = new int[EnumC80831a.values().length];
            f334018a = iArr;
            try {
                iArr[EnumC80831a.DROP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f334018a[EnumC80831a.LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f334018a[EnumC80831a.MISSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f334018a[EnumC80831a.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static <T> AbstractC80849q<T> amb(Iterable<? extends InterfaceC80854v<? extends T>> iterable) {
        Objects.requireNonNull(iterable, "sources is null");
        return C74134a.m233751p(new C38032h(null, iterable));
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> ambArray(InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        Objects.requireNonNull(interfaceC80854vArr, "sources is null");
        int length = interfaceC80854vArr.length;
        return length == 0 ? empty() : length == 1 ? wrap(interfaceC80854vArr[0]) : C74134a.m233751p(new C38032h(interfaceC80854vArr, null));
    }

    public static int bufferSize() {
        return AbstractC80838f.m255792b();
    }

    public static <T, R> AbstractC80849q<R> combineLatest(Iterable<? extends InterfaceC80854v<? extends T>> iterable, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o) {
        return combineLatest(iterable, interfaceC88525o, bufferSize());
    }

    public static <T, R> AbstractC80849q<R> combineLatestArray(InterfaceC80854v<? extends T>[] interfaceC80854vArr, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o) {
        return combineLatestArray(interfaceC80854vArr, interfaceC88525o, bufferSize());
    }

    public static <T, R> AbstractC80849q<R> combineLatestArrayDelayError(InterfaceC80854v<? extends T>[] interfaceC80854vArr, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o) {
        return combineLatestArrayDelayError(interfaceC80854vArr, interfaceC88525o, bufferSize());
    }

    public static <T, R> AbstractC80849q<R> combineLatestDelayError(Iterable<? extends InterfaceC80854v<? extends T>> iterable, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o) {
        return combineLatestDelayError(iterable, interfaceC88525o, bufferSize());
    }

    public static <T> AbstractC80849q<T> concat(Iterable<? extends InterfaceC80854v<? extends T>> iterable) {
        Objects.requireNonNull(iterable, "sources is null");
        return fromIterable(iterable).concatMapDelayError(C7014a.m29905j(), false, bufferSize());
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> concatArray(InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        Objects.requireNonNull(interfaceC80854vArr, "sources is null");
        return interfaceC80854vArr.length == 0 ? empty() : interfaceC80854vArr.length == 1 ? wrap(interfaceC80854vArr[0]) : C74134a.m233751p(new C38103t(fromArray(interfaceC80854vArr), C7014a.m29905j(), bufferSize(), EnumC60985i.BOUNDARY));
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> concatArrayDelayError(InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        Objects.requireNonNull(interfaceC80854vArr, "sources is null");
        return interfaceC80854vArr.length == 0 ? empty() : interfaceC80854vArr.length == 1 ? wrap(interfaceC80854vArr[0]) : concatDelayError(fromArray(interfaceC80854vArr));
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> concatArrayEager(InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        return concatArrayEager(bufferSize(), bufferSize(), interfaceC80854vArr);
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> concatArrayEagerDelayError(InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        return concatArrayEagerDelayError(bufferSize(), bufferSize(), interfaceC80854vArr);
    }

    public static <T> AbstractC80849q<T> concatDelayError(Iterable<? extends InterfaceC80854v<? extends T>> iterable) {
        Objects.requireNonNull(iterable, "sources is null");
        return concatDelayError(fromIterable(iterable));
    }

    public static <T> AbstractC80849q<T> concatEager(Iterable<? extends InterfaceC80854v<? extends T>> iterable) {
        return concatEager(iterable, bufferSize(), bufferSize());
    }

    public static <T> AbstractC80849q<T> concatEagerDelayError(Iterable<? extends InterfaceC80854v<? extends T>> iterable) {
        return concatEagerDelayError(iterable, bufferSize(), bufferSize());
    }

    public static <T> AbstractC80849q<T> create(InterfaceC80852t<T> interfaceC80852t) {
        Objects.requireNonNull(interfaceC80852t, "source is null");
        return C74134a.m233751p(new C37997b0(interfaceC80852t));
    }

    public static <T> AbstractC80849q<T> defer(InterfaceC88528r<? extends InterfaceC80854v<? extends T>> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "supplier is null");
        return C74134a.m233751p(new C38015e0(interfaceC88528r));
    }

    private AbstractC80849q<T> doOnEach(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a, InterfaceC88511a interfaceC88511a2) {
        Objects.requireNonNull(interfaceC88517g, "onNext is null");
        Objects.requireNonNull(interfaceC88517g2, "onError is null");
        Objects.requireNonNull(interfaceC88511a, "onComplete is null");
        Objects.requireNonNull(interfaceC88511a2, "onAfterTerminate is null");
        return C74134a.m233751p(new C38069n0(this, interfaceC88517g, interfaceC88517g2, interfaceC88511a, interfaceC88511a2));
    }

    public static <T> AbstractC80849q<T> empty() {
        return C74134a.m233751p(C38099s0.f147160d);
    }

    public static <T> AbstractC80849q<T> error(InterfaceC88528r<? extends Throwable> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "supplier is null");
        return C74134a.m233751p(new C38104t0(interfaceC88528r));
    }

    public static <T> AbstractC80849q<T> fromAction(InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88511a, "action is null");
        return C74134a.m233751p(new C37998b1(interfaceC88511a));
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> fromArray(T... tArr) {
        Objects.requireNonNull(tArr, "items is null");
        return tArr.length == 0 ? empty() : tArr.length == 1 ? just(tArr[0]) : C74134a.m233751p(new C38004c1(tArr));
    }

    public static <T> AbstractC80849q<T> fromCallable(Callable<? extends T> callable) {
        Objects.requireNonNull(callable, "callable is null");
        return C74134a.m233751p(new C38010d1(callable));
    }

    public static <T> AbstractC80849q<T> fromCompletable(InterfaceC80836d interfaceC80836d) {
        Objects.requireNonNull(interfaceC80836d, "completableSource is null");
        return C74134a.m233751p(new C38016e1(interfaceC80836d));
    }

    public static <T> AbstractC80849q<T> fromCompletionStage(CompletionStage<T> completionStage) {
        Objects.requireNonNull(completionStage, "stage is null");
        return C74134a.m233751p(new C23154e(completionStage));
    }

    public static <T> AbstractC80849q<T> fromFuture(Future<? extends T> future) {
        Objects.requireNonNull(future, "future is null");
        return C74134a.m233751p(new C38022f1(future, 0L, null));
    }

    public static <T> AbstractC80849q<T> fromIterable(Iterable<? extends T> iterable) {
        Objects.requireNonNull(iterable, "source is null");
        return C74134a.m233751p(new C38028g1(iterable));
    }

    public static <T> AbstractC80849q<T> fromMaybe(InterfaceC80844l<T> interfaceC80844l) {
        Objects.requireNonNull(interfaceC80844l, "maybe is null");
        return C74134a.m233751p(new C33020c(interfaceC80844l));
    }

    public static <T> AbstractC80849q<T> fromOptional(Optional<T> optional) {
        Objects.requireNonNull(optional, "optional is null");
        return (AbstractC80849q) optional.map(new Function() { // from class: ws3.n
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return AbstractC80849q.just(obj);
            }
        }).orElseGet(new Supplier() { // from class: ws3.o
            @Override // java.util.function.Supplier
            public final Object get() {
                return AbstractC80849q.empty();
            }
        });
    }

    public static <T> AbstractC80849q<T> fromPublisher(InterfaceC66730a<? extends T> interfaceC66730a) {
        Objects.requireNonNull(interfaceC66730a, "publisher is null");
        return C74134a.m233751p(new C38034h1(interfaceC66730a));
    }

    public static <T> AbstractC80849q<T> fromRunnable(Runnable runnable) {
        Objects.requireNonNull(runnable, "run is null");
        return C74134a.m233751p(new C38040i1(runnable));
    }

    public static <T> AbstractC80849q<T> fromSingle(InterfaceC80834b0<T> interfaceC80834b0) {
        Objects.requireNonNull(interfaceC80834b0, "source is null");
        return C74134a.m233751p(new C41825o(interfaceC80834b0));
    }

    public static <T> AbstractC80849q<T> fromStream(Stream<T> stream) {
        Objects.requireNonNull(stream, "stream is null");
        return C74134a.m233751p(new C23155f(stream));
    }

    public static <T> AbstractC80849q<T> fromSupplier(InterfaceC88528r<? extends T> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "supplier is null");
        return C74134a.m233751p(new C38046j1(interfaceC88528r));
    }

    public static <T> AbstractC80849q<T> generate(InterfaceC88517g<InterfaceC80837e<T>> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88517g, "generator is null");
        return generate(C7014a.m29914s(), C38094r1.m114153l(interfaceC88517g), C7014a.m29902g());
    }

    public static AbstractC80849q<Long> interval(long j14, long j15, TimeUnit timeUnit) {
        return interval(j14, j15, timeUnit, C76443a.m239497a());
    }

    public static AbstractC80849q<Long> intervalRange(long j14, long j15, long j16, long j17, TimeUnit timeUnit) {
        return intervalRange(j14, j15, j16, j17, timeUnit, C76443a.m239497a());
    }

    public static <T> AbstractC80849q<T> just(T t14) {
        Objects.requireNonNull(t14, "item is null");
        return C74134a.m233751p(new C38115v1(t14));
    }

    public static <T> AbstractC80849q<T> merge(Iterable<? extends InterfaceC80854v<? extends T>> iterable, int i14, int i15) {
        return fromIterable(iterable).flatMap(C7014a.m29905j(), false, i14, i15);
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> mergeArray(int i14, int i15, InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        return fromArray(interfaceC80854vArr).flatMap(C7014a.m29905j(), false, i14, i15);
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> mergeArrayDelayError(int i14, int i15, InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        return fromArray(interfaceC80854vArr).flatMap(C7014a.m29905j(), true, i14, i15);
    }

    public static <T> AbstractC80849q<T> mergeDelayError(Iterable<? extends InterfaceC80854v<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(C7014a.m29905j(), true);
    }

    public static <T> AbstractC80849q<T> never() {
        return C74134a.m233751p(C38023f2.f146469d);
    }

    public static AbstractC80849q<Integer> range(int i14, int i15) {
        if (i15 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + i15);
        }
        if (i15 == 0) {
            return empty();
        }
        if (i15 == 1) {
            return just(Integer.valueOf(i14));
        }
        if (i14 + (i15 - 1) <= 2147483647L) {
            return C74134a.m233751p(new C38065m2(i14, i15));
        }
        throw new IllegalArgumentException("Integer overflow");
    }

    public static AbstractC80849q<Long> rangeLong(long j14, long j15) {
        if (j15 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j15);
        }
        if (j15 == 0) {
            return empty();
        }
        if (j15 == 1) {
            return just(Long.valueOf(j14));
        }
        long j16 = (j15 - 1) + j14;
        if (j14 <= 0 || j16 >= 0) {
            return C74134a.m233751p(new C38071n2(j14, j15));
        }
        throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
    }

    public static <T> AbstractC80858z<Boolean> sequenceEqual(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2) {
        return sequenceEqual(interfaceC80854v, interfaceC80854v2, C7015b.m29941a(), bufferSize());
    }

    public static <T> AbstractC80849q<T> switchOnNext(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v, int i14) {
        Objects.requireNonNull(interfaceC80854v, "sources is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38090q3(interfaceC80854v, C7014a.m29905j(), i14, false));
    }

    public static <T> AbstractC80849q<T> switchOnNextDelayError(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v) {
        return switchOnNextDelayError(interfaceC80854v, bufferSize());
    }

    private AbstractC80849q<T> timeout0(long j14, TimeUnit timeUnit, InterfaceC80854v<? extends T> interfaceC80854v, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38007c4(this, j14, timeUnit, abstractC80857y, interfaceC80854v));
    }

    public static AbstractC80849q<Long> timer(long j14, TimeUnit timeUnit) {
        return timer(j14, timeUnit, C76443a.m239497a());
    }

    public static <T> AbstractC80849q<T> unsafeCreate(InterfaceC80854v<T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "onSubscribe is null");
        if (interfaceC80854v instanceof AbstractC80849q) {
            throw new IllegalArgumentException("unsafeCreate(Observable) should be upgraded");
        }
        return C74134a.m233751p(new C38052k1(interfaceC80854v));
    }

    public static <T, D> AbstractC80849q<T> using(InterfaceC88528r<? extends D> interfaceC88528r, InterfaceC88525o<? super D, ? extends InterfaceC80854v<? extends T>> interfaceC88525o, InterfaceC88517g<? super D> interfaceC88517g) {
        return using(interfaceC88528r, interfaceC88525o, interfaceC88517g, true);
    }

    public static <T> AbstractC80849q<T> wrap(InterfaceC80854v<T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "source is null");
        return interfaceC80854v instanceof AbstractC80849q ? C74134a.m233751p((AbstractC80849q) interfaceC80854v) : C74134a.m233751p(new C38052k1(interfaceC80854v));
    }

    public static <T, R> AbstractC80849q<R> zip(Iterable<? extends InterfaceC80854v<? extends T>> iterable, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "zipper is null");
        Objects.requireNonNull(iterable, "sources is null");
        return C74134a.m233751p(new C38085p4(null, iterable, interfaceC88525o, bufferSize(), false));
    }

    @SafeVarargs
    public static <T, R> AbstractC80849q<R> zipArray(InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, boolean z14, int i14, InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        Objects.requireNonNull(interfaceC80854vArr, "sources is null");
        if (interfaceC80854vArr.length == 0) {
            return empty();
        }
        Objects.requireNonNull(interfaceC88525o, "zipper is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38085p4(interfaceC80854vArr, null, interfaceC88525o, i14, z14));
    }

    public final AbstractC80858z<Boolean> all(InterfaceC88527q<? super T> interfaceC88527q) {
        Objects.requireNonNull(interfaceC88527q, "predicate is null");
        return C74134a.m233752q(new C38026g(this, interfaceC88527q));
    }

    public final AbstractC80849q<T> ambWith(InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        return ambArray(this, interfaceC80854v);
    }

    public final AbstractC80858z<Boolean> any(InterfaceC88527q<? super T> interfaceC88527q) {
        Objects.requireNonNull(interfaceC88527q, "predicate is null");
        return C74134a.m233752q(new C38044j(this, interfaceC88527q));
    }

    public final T blockingFirst() throws InterruptedException {
        C25665f c25665f = new C25665f();
        subscribe(c25665f);
        T tM76283a = c25665f.m76283a();
        if (tM76283a != null) {
            return tM76283a;
        }
        throw new NoSuchElementException();
    }

    public final void blockingForEach(InterfaceC88517g<? super T> interfaceC88517g) {
        blockingForEach(interfaceC88517g, bufferSize());
    }

    public final Iterable<T> blockingIterable() {
        return blockingIterable(bufferSize());
    }

    public final T blockingLast() throws InterruptedException {
        C25666g c25666g = new C25666g();
        subscribe(c25666g);
        T tM76283a = c25666g.m76283a();
        if (tM76283a != null) {
            return tM76283a;
        }
        throw new NoSuchElementException();
    }

    public final Iterable<T> blockingLatest() {
        return new C38002c(this);
    }

    public final Iterable<T> blockingMostRecent(T t14) {
        Objects.requireNonNull(t14, "initialItem is null");
        return new C38008d(this, t14);
    }

    public final Iterable<T> blockingNext() {
        return new C38014e(this);
    }

    public final T blockingSingle() {
        T tM255814c = singleElement().m255814c();
        if (tM255814c != null) {
            return tM255814c;
        }
        throw new NoSuchElementException();
    }

    public final Stream<T> blockingStream() {
        return blockingStream(bufferSize());
    }

    public final void blockingSubscribe() {
        C38050k.m114056a(this);
    }

    public final AbstractC80849q<List<T>> buffer(int i14) {
        return buffer(i14, i14);
    }

    public final AbstractC80849q<T> cache() {
        return cacheWithInitialCapacity(16);
    }

    public final AbstractC80849q<T> cacheWithInitialCapacity(int i14) {
        C7015b.m29942b(i14, "initialCapacity");
        return C74134a.m233751p(new C38080p(this, i14));
    }

    public final <U> AbstractC80849q<U> cast(Class<U> cls) {
        Objects.requireNonNull(cls, "clazz is null");
        return (AbstractC80849q<U>) map(C7014a.m29899d(cls));
    }

    public final <U> AbstractC80858z<U> collect(InterfaceC88528r<? extends U> interfaceC88528r, InterfaceC88512b<? super U, ? super T> interfaceC88512b) {
        Objects.requireNonNull(interfaceC88528r, "initialItemSupplier is null");
        Objects.requireNonNull(interfaceC88512b, "collector is null");
        return C74134a.m233752q(new C38092r(this, interfaceC88528r, interfaceC88512b));
    }

    public final <U> AbstractC80858z<U> collectInto(U u14, InterfaceC88512b<? super U, ? super T> interfaceC88512b) {
        Objects.requireNonNull(u14, "initialItem is null");
        return collect(C7014a.m29908m(u14), interfaceC88512b);
    }

    public final <R> AbstractC80849q<R> compose(InterfaceC80855w<? super T, ? extends R> interfaceC80855w) {
        Objects.requireNonNull(interfaceC80855w, "composer is null");
        return wrap(interfaceC80855w.m255826a(this));
    }

    public final <R> AbstractC80849q<R> concatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o) {
        return concatMap(interfaceC88525o, 2);
    }

    public final AbstractC80833b concatMapCompletable(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o) {
        return concatMapCompletable(interfaceC88525o, 2);
    }

    public final AbstractC80833b concatMapCompletableDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o) {
        return concatMapCompletableDelayError(interfaceC88525o, true, 2);
    }

    public final <R> AbstractC80849q<R> concatMapDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o) {
        return concatMapDelayError(interfaceC88525o, true, bufferSize());
    }

    public final <R> AbstractC80849q<R> concatMapEager(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o) {
        return concatMapEager(interfaceC88525o, Integer.MAX_VALUE, bufferSize());
    }

    public final <R> AbstractC80849q<R> concatMapEagerDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, boolean z14) {
        return concatMapEagerDelayError(interfaceC88525o, z14, Integer.MAX_VALUE, bufferSize());
    }

    public final <U> AbstractC80849q<U> concatMapIterable(InterfaceC88525o<? super T, ? extends Iterable<? extends U>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C37992a1(this, interfaceC88525o));
    }

    public final <R> AbstractC80849q<R> concatMapMaybe(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o) {
        return concatMapMaybe(interfaceC88525o, 2);
    }

    public final <R> AbstractC80849q<R> concatMapMaybeDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o) {
        return concatMapMaybeDelayError(interfaceC88525o, true, 2);
    }

    public final <R> AbstractC80849q<R> concatMapSingle(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o) {
        return concatMapSingle(interfaceC88525o, 2);
    }

    public final <R> AbstractC80849q<R> concatMapSingleDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o) {
        return concatMapSingleDelayError(interfaceC88525o, true, 2);
    }

    public final <R> AbstractC80849q<R> concatMapStream(InterfaceC88525o<? super T, ? extends Stream<? extends R>> interfaceC88525o) {
        return flatMapStream(interfaceC88525o);
    }

    public final AbstractC80849q<T> concatWith(InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        return concat(this, interfaceC80854v);
    }

    public final AbstractC80858z<Boolean> contains(Object obj) {
        Objects.requireNonNull(obj, "item is null");
        return any(C7014a.m29903h(obj));
    }

    public final AbstractC80858z<Long> count() {
        return C74134a.m233752q(new C37991a0(this));
    }

    public final <U> AbstractC80849q<T> debounce(InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "debounceIndicator is null");
        return C74134a.m233751p(new C38003c0(this, interfaceC88525o));
    }

    public final AbstractC80849q<T> defaultIfEmpty(T t14) {
        Objects.requireNonNull(t14, "defaultItem is null");
        return switchIfEmpty(just(t14));
    }

    public final <U> AbstractC80849q<T> delay(InterfaceC88525o<? super T, ? extends InterfaceC80854v<U>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "itemDelayIndicator is null");
        return (AbstractC80849q<T>) flatMap(C38094r1.m114144c(interfaceC88525o));
    }

    public final <U> AbstractC80849q<T> delaySubscription(InterfaceC80854v<U> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "subscriptionIndicator is null");
        return C74134a.m233751p(new C38027g0(this, interfaceC80854v));
    }

    public final <R> AbstractC80849q<R> dematerialize(InterfaceC88525o<? super T, C80845m<R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        return C74134a.m233751p(new C38033h0(this, interfaceC88525o));
    }

    public final AbstractC80849q<T> distinct() {
        return distinct(C7014a.m29905j(), C7014a.m29901f());
    }

    public final AbstractC80849q<T> distinctUntilChanged() {
        return distinctUntilChanged(C7014a.m29905j());
    }

    public final AbstractC80849q<T> doAfterNext(InterfaceC88517g<? super T> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88517g, "onAfterNext is null");
        return C74134a.m233751p(new C38057l0(this, interfaceC88517g));
    }

    public final AbstractC80849q<T> doAfterTerminate(InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88511a, "onAfterTerminate is null");
        return doOnEach(C7014a.m29902g(), C7014a.m29902g(), C7014a.f36614c, interfaceC88511a);
    }

    public final AbstractC80849q<T> doFinally(InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88511a, "onFinally is null");
        return C74134a.m233751p(new C38063m0(this, interfaceC88511a));
    }

    public final AbstractC80849q<T> doOnComplete(InterfaceC88511a interfaceC88511a) {
        return doOnEach(C7014a.m29902g(), C7014a.m29902g(), interfaceC88511a, C7014a.f36614c);
    }

    public final AbstractC80849q<T> doOnDispose(InterfaceC88511a interfaceC88511a) {
        return doOnLifecycle(C7014a.m29902g(), interfaceC88511a);
    }

    public final AbstractC80849q<T> doOnError(InterfaceC88517g<? super Throwable> interfaceC88517g) {
        InterfaceC88517g<? super T> interfaceC88517gM29902g = C7014a.m29902g();
        InterfaceC88511a interfaceC88511a = C7014a.f36614c;
        return doOnEach(interfaceC88517gM29902g, interfaceC88517g, interfaceC88511a, interfaceC88511a);
    }

    public final AbstractC80849q<T> doOnLifecycle(InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g, InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88517g, "onSubscribe is null");
        Objects.requireNonNull(interfaceC88511a, "onDispose is null");
        return C74134a.m233751p(new C38075o0(this, interfaceC88517g, interfaceC88511a));
    }

    public final AbstractC80849q<T> doOnNext(InterfaceC88517g<? super T> interfaceC88517g) {
        InterfaceC88517g<? super Throwable> interfaceC88517gM29902g = C7014a.m29902g();
        InterfaceC88511a interfaceC88511a = C7014a.f36614c;
        return doOnEach(interfaceC88517g, interfaceC88517gM29902g, interfaceC88511a, interfaceC88511a);
    }

    public final AbstractC80849q<T> doOnSubscribe(InterfaceC88517g<? super InterfaceC83962c> interfaceC88517g) {
        return doOnLifecycle(interfaceC88517g, C7014a.f36614c);
    }

    public final AbstractC80849q<T> doOnTerminate(InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88511a, "onTerminate is null");
        return doOnEach(C7014a.m29902g(), C7014a.m29896a(interfaceC88511a), interfaceC88511a, C7014a.f36614c);
    }

    public final AbstractC80842j<T> elementAt(long j14) {
        if (j14 >= 0) {
            return C74134a.m233750o(new C38087q0(this, j14));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j14);
    }

    public final AbstractC80858z<T> elementAtOrError(long j14) {
        if (j14 >= 0) {
            return C74134a.m233752q(new C38093r0(this, j14, null));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j14);
    }

    public final AbstractC80849q<T> filter(InterfaceC88527q<? super T> interfaceC88527q) {
        Objects.requireNonNull(interfaceC88527q, "predicate is null");
        return C74134a.m233751p(new C38109u0(this, interfaceC88527q));
    }

    public final AbstractC80858z<T> first(T t14) {
        return elementAt(0L, t14);
    }

    public final AbstractC80842j<T> firstElement() {
        return elementAt(0L);
    }

    public final AbstractC80858z<T> firstOrError() {
        return elementAtOrError(0L);
    }

    public final CompletionStage<T> firstOrErrorStage() {
        return (CompletionStage) subscribeWith(new C23152c(false, null));
    }

    public final CompletionStage<T> firstStage(T t14) {
        return (CompletionStage) subscribeWith(new C23152c(true, t14));
    }

    public final <R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o) {
        return flatMap((InterfaceC88525o) interfaceC88525o, false);
    }

    public final AbstractC80833b flatMapCompletable(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o) {
        return flatMapCompletable(interfaceC88525o, false);
    }

    public final <U> AbstractC80849q<U> flatMapIterable(InterfaceC88525o<? super T, ? extends Iterable<? extends U>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C37992a1(this, interfaceC88525o));
    }

    public final <R> AbstractC80849q<R> flatMapMaybe(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o) {
        return flatMapMaybe(interfaceC88525o, false);
    }

    public final <R> AbstractC80849q<R> flatMapSingle(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o) {
        return flatMapSingle(interfaceC88525o, false);
    }

    public final <R> AbstractC80849q<R> flatMapStream(InterfaceC88525o<? super T, ? extends Stream<? extends R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C23153d(this, interfaceC88525o));
    }

    public final InterfaceC83962c forEach(InterfaceC88517g<? super T> interfaceC88517g) {
        return subscribe(interfaceC88517g);
    }

    public final InterfaceC83962c forEachWhile(InterfaceC88527q<? super T> interfaceC88527q) {
        return forEachWhile(interfaceC88527q, C7014a.f36617f, C7014a.f36614c);
    }

    public final <K> AbstractC80849q<AbstractC65980b<K, T>> groupBy(InterfaceC88525o<? super T, ? extends K> interfaceC88525o) {
        return (AbstractC80849q<AbstractC65980b<K, T>>) groupBy(interfaceC88525o, C7014a.m29905j(), false, bufferSize());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC80849q<R> groupJoin(InterfaceC80854v<? extends TRight> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<TLeftEnd>> interfaceC88525o, InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> interfaceC88525o2, InterfaceC88513c<? super T, ? super AbstractC80849q<TRight>, ? extends R> interfaceC88513c) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        Objects.requireNonNull(interfaceC88525o, "leftEnd is null");
        Objects.requireNonNull(interfaceC88525o2, "rightEnd is null");
        Objects.requireNonNull(interfaceC88513c, "resultSelector is null");
        return C74134a.m233751p(new C38070n1(this, interfaceC80854v, interfaceC88525o, interfaceC88525o2, interfaceC88513c));
    }

    public final AbstractC80849q<T> hide() {
        return C74134a.m233751p(new C38076o1(this));
    }

    public final AbstractC80833b ignoreElements() {
        return C74134a.m233748m(new C38088q1(this));
    }

    public final AbstractC80858z<Boolean> isEmpty() {
        return all(C7014a.m29897b());
    }

    public final <TRight, TLeftEnd, TRightEnd, R> AbstractC80849q<R> join(InterfaceC80854v<? extends TRight> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<TLeftEnd>> interfaceC88525o, InterfaceC88525o<? super TRight, ? extends InterfaceC80854v<TRightEnd>> interfaceC88525o2, InterfaceC88513c<? super T, ? super TRight, ? extends R> interfaceC88513c) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        Objects.requireNonNull(interfaceC88525o, "leftEnd is null");
        Objects.requireNonNull(interfaceC88525o2, "rightEnd is null");
        Objects.requireNonNull(interfaceC88513c, "resultSelector is null");
        return C74134a.m233751p(new C38110u1(this, interfaceC80854v, interfaceC88525o, interfaceC88525o2, interfaceC88513c));
    }

    public final AbstractC80858z<T> last(T t14) {
        Objects.requireNonNull(t14, "defaultItem is null");
        return C74134a.m233752q(new C38125x1(this, t14));
    }

    public final AbstractC80842j<T> lastElement() {
        return C74134a.m233750o(new C38120w1(this));
    }

    public final AbstractC80858z<T> lastOrError() {
        return C74134a.m233752q(new C38125x1(this, null));
    }

    public final CompletionStage<T> lastOrErrorStage() {
        return (CompletionStage) subscribeWith(new C23156g(false, null));
    }

    public final CompletionStage<T> lastStage(T t14) {
        return (CompletionStage) subscribeWith(new C23156g(true, t14));
    }

    public final <R> AbstractC80849q<R> lift(InterfaceC80853u<? extends R, ? super T> interfaceC80853u) {
        Objects.requireNonNull(interfaceC80853u, "lifter is null");
        return C74134a.m233751p(new C38130y1(this, interfaceC80853u));
    }

    public final <R> AbstractC80849q<R> map(InterfaceC88525o<? super T, ? extends R> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C38135z1(this, interfaceC88525o));
    }

    public final <R> AbstractC80849q<R> mapOptional(InterfaceC88525o<? super T, Optional<? extends R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C23157h(this, interfaceC88525o));
    }

    public final AbstractC80849q<C80845m<T>> materialize() {
        return C74134a.m233751p(new C37999b2(this));
    }

    public final AbstractC80849q<T> mergeWith(InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        return merge(this, interfaceC80854v);
    }

    public final AbstractC80849q<T> observeOn(AbstractC80857y abstractC80857y) {
        return observeOn(abstractC80857y, false, bufferSize());
    }

    public final <U> AbstractC80849q<U> ofType(Class<U> cls) {
        Objects.requireNonNull(cls, "clazz is null");
        return filter(C7014a.m29906k(cls)).cast(cls);
    }

    public final AbstractC80849q<T> onErrorComplete() {
        return onErrorComplete(C7014a.m29898c());
    }

    public final AbstractC80849q<T> onErrorResumeNext(InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends T>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "fallbackSupplier is null");
        return C74134a.m233751p(new C38041i2(this, interfaceC88525o));
    }

    public final AbstractC80849q<T> onErrorResumeWith(InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "fallback is null");
        return onErrorResumeNext(C7014a.m29907l(interfaceC80854v));
    }

    public final AbstractC80849q<T> onErrorReturn(InterfaceC88525o<? super Throwable, ? extends T> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "itemSupplier is null");
        return C74134a.m233751p(new C38047j2(this, interfaceC88525o));
    }

    public final AbstractC80849q<T> onErrorReturnItem(T t14) {
        Objects.requireNonNull(t14, "item is null");
        return onErrorReturn(C7014a.m29907l(t14));
    }

    public final AbstractC80849q<T> onTerminateDetach() {
        return C74134a.m233751p(new C38039i0(this));
    }

    public final AbstractC65979a<T> publish() {
        return C74134a.m233747l(new C38053k2(this));
    }

    public final AbstractC80842j<T> reduce(InterfaceC88513c<T, T, T> interfaceC88513c) {
        Objects.requireNonNull(interfaceC88513c, "reducer is null");
        return C74134a.m233750o(new C38077o2(this, interfaceC88513c));
    }

    public final <R> AbstractC80858z<R> reduceWith(InterfaceC88528r<R> interfaceC88528r, InterfaceC88513c<R, ? super T, R> interfaceC88513c) {
        Objects.requireNonNull(interfaceC88528r, "seedSupplier is null");
        Objects.requireNonNull(interfaceC88513c, "reducer is null");
        return C74134a.m233752q(new C38089q2(this, interfaceC88528r, interfaceC88513c));
    }

    public final AbstractC80849q<T> repeat() {
        return repeat(Long.MAX_VALUE);
    }

    public final AbstractC80849q<T> repeatUntil(InterfaceC88515e interfaceC88515e) {
        Objects.requireNonNull(interfaceC88515e, "stop is null");
        return C74134a.m233751p(new C38106t2(this, interfaceC88515e));
    }

    public final AbstractC80849q<T> repeatWhen(InterfaceC88525o<? super AbstractC80849q<Object>, ? extends InterfaceC80854v<?>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "handler is null");
        return C74134a.m233751p(new C38111u2(this, interfaceC88525o));
    }

    public final AbstractC65979a<T> replay() {
        return C38116v2.m114218h(this);
    }

    public final AbstractC80849q<T> retry() {
        return retry(Long.MAX_VALUE, C7014a.m29898c());
    }

    public final AbstractC80849q<T> retryUntil(InterfaceC88515e interfaceC88515e) {
        Objects.requireNonNull(interfaceC88515e, "stop is null");
        return retry(Long.MAX_VALUE, C7014a.m29915t(interfaceC88515e));
    }

    public final AbstractC80849q<T> retryWhen(InterfaceC88525o<? super AbstractC80849q<Throwable>, ? extends InterfaceC80854v<?>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "handler is null");
        return C74134a.m233751p(new C38131y2(this, interfaceC88525o));
    }

    public final void safeSubscribe(InterfaceC80856x<? super T> interfaceC80856x) {
        Objects.requireNonNull(interfaceC80856x, "observer is null");
        if (interfaceC80856x instanceof C35181e) {
            subscribe(interfaceC80856x);
        } else {
            subscribe(new C35181e(interfaceC80856x));
        }
    }

    public final AbstractC80849q<T> sample(long j14, TimeUnit timeUnit) {
        return sample(j14, timeUnit, C76443a.m239497a());
    }

    public final AbstractC80849q<T> scan(InterfaceC88513c<T, T, T> interfaceC88513c) {
        Objects.requireNonNull(interfaceC88513c, "accumulator is null");
        return C74134a.m233751p(new C38006c3(this, interfaceC88513c));
    }

    public final <R> AbstractC80849q<R> scanWith(InterfaceC88528r<R> interfaceC88528r, InterfaceC88513c<R, ? super T, R> interfaceC88513c) {
        Objects.requireNonNull(interfaceC88528r, "seedSupplier is null");
        Objects.requireNonNull(interfaceC88513c, "accumulator is null");
        return C74134a.m233751p(new C38012d3(this, interfaceC88528r, interfaceC88513c));
    }

    public final AbstractC80849q<T> serialize() {
        return C74134a.m233751p(new C38030g3(this));
    }

    public final AbstractC80849q<T> share() {
        return publish().m207045b();
    }

    public final AbstractC80858z<T> single(T t14) {
        Objects.requireNonNull(t14, "defaultItem is null");
        return C74134a.m233752q(new C38042i3(this, t14));
    }

    public final AbstractC80842j<T> singleElement() {
        return C74134a.m233750o(new C38036h3(this));
    }

    public final AbstractC80858z<T> singleOrError() {
        return C74134a.m233752q(new C38042i3(this, null));
    }

    public final CompletionStage<T> singleOrErrorStage() {
        return (CompletionStage) subscribeWith(new C23158i(false, null));
    }

    public final CompletionStage<T> singleStage(T t14) {
        return (CompletionStage) subscribeWith(new C23158i(true, t14));
    }

    public final AbstractC80849q<T> skip(long j14) {
        if (j14 >= 0) {
            return j14 == 0 ? C74134a.m233751p(this) : C74134a.m233751p(new C38048j3(this, j14));
        }
        throw new IllegalArgumentException("count >= 0 expected but it was " + j14);
    }

    public final AbstractC80849q<T> skipLast(int i14) {
        if (i14 >= 0) {
            return i14 == 0 ? C74134a.m233751p(this) : C74134a.m233751p(new C38054k3(this, i14));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + i14);
    }

    public final <U> AbstractC80849q<T> skipUntil(InterfaceC80854v<U> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        return C74134a.m233751p(new C38066m3(this, interfaceC80854v));
    }

    public final AbstractC80849q<T> skipWhile(InterfaceC88527q<? super T> interfaceC88527q) {
        Objects.requireNonNull(interfaceC88527q, "predicate is null");
        return C74134a.m233751p(new C38072n3(this, interfaceC88527q));
    }

    public final AbstractC80849q<T> sorted() {
        return toList().m255849t().map(C7014a.m29909n(C7014a.m29910o())).flatMapIterable(C7014a.m29905j());
    }

    public final AbstractC80849q<T> startWith(InterfaceC80836d interfaceC80836d) {
        Objects.requireNonNull(interfaceC80836d, "other is null");
        return concat(AbstractC80833b.m255784o(interfaceC80836d).m255790n(), this);
    }

    @SafeVarargs
    public final AbstractC80849q<T> startWithArray(T... tArr) {
        AbstractC80849q abstractC80849qFromArray = fromArray(tArr);
        return abstractC80849qFromArray == empty() ? C74134a.m233751p(this) : concatArray(abstractC80849qFromArray, this);
    }

    public final AbstractC80849q<T> startWithItem(T t14) {
        return concatArray(just(t14), this);
    }

    public final AbstractC80849q<T> startWithIterable(Iterable<? extends T> iterable) {
        return concatArray(fromIterable(iterable), this);
    }

    public final InterfaceC83962c subscribe() {
        return subscribe(C7014a.m29902g(), C7014a.f36617f, C7014a.f36614c);
    }

    public abstract void subscribeActual(InterfaceC80856x<? super T> interfaceC80856x);

    public final AbstractC80849q<T> subscribeOn(AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38078o3(this, abstractC80857y));
    }

    public final <E extends InterfaceC80856x<? super T>> E subscribeWith(E e14) {
        subscribe(e14);
        return e14;
    }

    public final AbstractC80849q<T> switchIfEmpty(InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        return C74134a.m233751p(new C38084p3(this, interfaceC80854v));
    }

    public final <R> AbstractC80849q<R> switchMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o) {
        return switchMap(interfaceC88525o, bufferSize());
    }

    public final AbstractC80833b switchMapCompletable(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233748m(new C35579e(this, interfaceC88525o, false));
    }

    public final AbstractC80833b switchMapCompletableDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233748m(new C35579e(this, interfaceC88525o, true));
    }

    public final <R> AbstractC80849q<R> switchMapDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o) {
        return switchMapDelayError(interfaceC88525o, bufferSize());
    }

    public final <R> AbstractC80849q<R> switchMapMaybe(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C35580f(this, interfaceC88525o, false));
    }

    public final <R> AbstractC80849q<R> switchMapMaybeDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C35580f(this, interfaceC88525o, true));
    }

    public final <R> AbstractC80849q<R> switchMapSingle(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C35581g(this, interfaceC88525o, false));
    }

    public final <R> AbstractC80849q<R> switchMapSingleDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C35581g(this, interfaceC88525o, true));
    }

    public final AbstractC80849q<T> take(long j14) {
        if (j14 >= 0) {
            return C74134a.m233751p(new C38096r3(this, j14));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j14);
    }

    public final AbstractC80849q<T> takeLast(int i14) {
        if (i14 >= 0) {
            return i14 == 0 ? C74134a.m233751p(new C38082p1(this)) : i14 == 1 ? C74134a.m233751p(new C38107t3(this)) : C74134a.m233751p(new C38102s3(this, i14));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + i14);
    }

    public final <U> AbstractC80849q<T> takeUntil(InterfaceC80854v<U> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        return C74134a.m233751p(new C38117v3(this, interfaceC80854v));
    }

    public final AbstractC80849q<T> takeWhile(InterfaceC88527q<? super T> interfaceC88527q) {
        Objects.requireNonNull(interfaceC88527q, "predicate is null");
        return C74134a.m233751p(new C38127x3(this, interfaceC88527q));
    }

    public final C35183g<T> test() {
        C35183g<T> c35183g = new C35183g<>();
        subscribe(c35183g);
        return c35183g;
    }

    public final AbstractC80849q<T> throttleFirst(long j14, TimeUnit timeUnit) {
        return throttleFirst(j14, timeUnit, C76443a.m239497a());
    }

    public final AbstractC80849q<T> throttleLast(long j14, TimeUnit timeUnit) {
        return sample(j14, timeUnit);
    }

    public final AbstractC80849q<T> throttleLatest(long j14, TimeUnit timeUnit) {
        return throttleLatest(j14, timeUnit, C76443a.m239497a(), false);
    }

    public final AbstractC80849q<T> throttleWithTimeout(long j14, TimeUnit timeUnit) {
        return debounce(j14, timeUnit);
    }

    public final AbstractC80849q<C76444b<T>> timeInterval() {
        return timeInterval(TimeUnit.MILLISECONDS, C76443a.m239497a());
    }

    public final <V> AbstractC80849q<T> timeout(InterfaceC88525o<? super T, ? extends InterfaceC80854v<V>> interfaceC88525o) {
        return timeout0(null, interfaceC88525o, null);
    }

    public final AbstractC80849q<C76444b<T>> timestamp() {
        return timestamp(TimeUnit.MILLISECONDS, C76443a.m239497a());
    }

    /* renamed from: to */
    public final <R> R m255824to(InterfaceC80850r<T, ? extends R> interfaceC80850r) {
        Objects.requireNonNull(interfaceC80850r, "converter is null");
        return interfaceC80850r.m255825a(this);
    }

    public final AbstractC80838f<T> toFlowable(EnumC80831a enumC80831a) {
        Objects.requireNonNull(enumC80831a, "strategy is null");
        C30672e c30672e = new C30672e(this);
        int i14 = a.f334018a[enumC80831a.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? i14 != 4 ? c30672e.m255800j() : C74134a.m233749n(new C30679l(c30672e)) : c30672e : c30672e.m255803m() : c30672e.m255802l();
    }

    public final Future<T> toFuture() {
        return (Future) subscribeWith(new FutureC25675p());
    }

    public final AbstractC80858z<List<T>> toList() {
        return toList(16);
    }

    public final <K> AbstractC80858z<Map<K, T>> toMap(InterfaceC88525o<? super T, ? extends K> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "keySelector is null");
        return (AbstractC80858z<Map<K, T>>) collect(EnumC60988l.m190466a(), C7014a.m29893D(interfaceC88525o));
    }

    public final <K> AbstractC80858z<Map<K, Collection<T>>> toMultimap(InterfaceC88525o<? super T, ? extends K> interfaceC88525o) {
        return (AbstractC80858z<Map<K, Collection<T>>>) toMultimap(interfaceC88525o, C7014a.m29905j(), EnumC60988l.m190466a(), EnumC60978b.m190431b());
    }

    public final AbstractC80858z<List<T>> toSortedList() {
        return toSortedList(C7014a.m29910o());
    }

    public final AbstractC80849q<T> unsubscribeOn(AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38031g4(this, abstractC80857y));
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14) {
        return window(j14, j14, bufferSize());
    }

    public final <U, R> AbstractC80849q<R> withLatestFrom(InterfaceC80854v<? extends U> interfaceC80854v, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        Objects.requireNonNull(interfaceC88513c, "combiner is null");
        return C74134a.m233751p(new C38073n4(this, interfaceC88513c, interfaceC80854v));
    }

    public final <U, R> AbstractC80849q<R> zipWith(Iterable<U> iterable, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c) {
        Objects.requireNonNull(iterable, "other is null");
        Objects.requireNonNull(interfaceC88513c, "zipper is null");
        return C74134a.m233751p(new C38091q4(this, iterable, interfaceC88513c));
    }

    public static <T, R> AbstractC80849q<R> combineLatest(Iterable<? extends InterfaceC80854v<? extends T>> iterable, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, int i14) {
        Objects.requireNonNull(iterable, "sources is null");
        Objects.requireNonNull(interfaceC88525o, "combiner is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38098s(null, iterable, interfaceC88525o, i14 << 1, false));
    }

    public static <T, R> AbstractC80849q<R> combineLatestArray(InterfaceC80854v<? extends T>[] interfaceC80854vArr, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC80854vArr, "sources is null");
        if (interfaceC80854vArr.length == 0) {
            return empty();
        }
        Objects.requireNonNull(interfaceC88525o, "combiner is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38098s(interfaceC80854vArr, null, interfaceC88525o, i14 << 1, false));
    }

    public static <T, R> AbstractC80849q<R> combineLatestArrayDelayError(InterfaceC80854v<? extends T>[] interfaceC80854vArr, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC80854vArr, "sources is null");
        Objects.requireNonNull(interfaceC88525o, "combiner is null");
        C7015b.m29942b(i14, "bufferSize");
        return interfaceC80854vArr.length == 0 ? empty() : C74134a.m233751p(new C38098s(interfaceC80854vArr, null, interfaceC88525o, i14 << 1, true));
    }

    public static <T, R> AbstractC80849q<R> combineLatestDelayError(Iterable<? extends InterfaceC80854v<? extends T>> iterable, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, int i14) {
        Objects.requireNonNull(iterable, "sources is null");
        Objects.requireNonNull(interfaceC88525o, "combiner is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38098s(null, iterable, interfaceC88525o, i14 << 1, true));
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> concatArrayEager(int i14, int i15, InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        return fromArray(interfaceC80854vArr).concatMapEagerDelayError(C7014a.m29905j(), false, i14, i15);
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> concatArrayEagerDelayError(int i14, int i15, InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        return fromArray(interfaceC80854vArr).concatMapEagerDelayError(C7014a.m29905j(), true, i14, i15);
    }

    public static <T> AbstractC80849q<T> concatEager(Iterable<? extends InterfaceC80854v<? extends T>> iterable, int i14, int i15) {
        return fromIterable(iterable).concatMapEagerDelayError(C7014a.m29905j(), false, i14, i15);
    }

    public static <T> AbstractC80849q<T> concatEagerDelayError(Iterable<? extends InterfaceC80854v<? extends T>> iterable, int i14, int i15) {
        return fromIterable(iterable).concatMapEagerDelayError(C7014a.m29905j(), true, i14, i15);
    }

    public static AbstractC80849q<Long> interval(long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38100s1(Math.max(0L, j14), Math.max(0L, j15), timeUnit, abstractC80857y));
    }

    public static AbstractC80849q<Long> intervalRange(long j14, long j15, long j16, long j17, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        if (j15 < 0) {
            throw new IllegalArgumentException("count >= 0 required but it was " + j15);
        }
        if (j15 == 0) {
            return empty().delay(j16, timeUnit, abstractC80857y);
        }
        long j18 = (j15 - 1) + j14;
        if (j14 > 0 && j18 < 0) {
            throw new IllegalArgumentException("Overflow! start + count is bigger than Long.MAX_VALUE");
        }
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38105t1(j14, j18, Math.max(0L, j16), Math.max(0L, j17), timeUnit, abstractC80857y));
    }

    public static <T> AbstractC80849q<T> merge(Iterable<? extends InterfaceC80854v<? extends T>> iterable) {
        return fromIterable(iterable).flatMap(C7014a.m29905j());
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> mergeArray(InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        return fromArray(interfaceC80854vArr).flatMap(C7014a.m29905j(), interfaceC80854vArr.length);
    }

    @SafeVarargs
    public static <T> AbstractC80849q<T> mergeArrayDelayError(InterfaceC80854v<? extends T>... interfaceC80854vArr) {
        return fromArray(interfaceC80854vArr).flatMap(C7014a.m29905j(), true, interfaceC80854vArr.length);
    }

    public static <T> AbstractC80849q<T> mergeDelayError(Iterable<? extends InterfaceC80854v<? extends T>> iterable, int i14, int i15) {
        return fromIterable(iterable).flatMap(C7014a.m29905j(), true, i14, i15);
    }

    public static <T> AbstractC80858z<Boolean> sequenceEqual(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC88514d<? super T, ? super T> interfaceC88514d) {
        return sequenceEqual(interfaceC80854v, interfaceC80854v2, interfaceC88514d, bufferSize());
    }

    public static <T> AbstractC80849q<T> switchOnNextDelayError(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v, int i14) {
        Objects.requireNonNull(interfaceC80854v, "sources is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38090q3(interfaceC80854v, C7014a.m29905j(), i14, true));
    }

    public static AbstractC80849q<Long> timer(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38013d4(Math.max(j14, 0L), timeUnit, abstractC80857y));
    }

    public static <T, D> AbstractC80849q<T> using(InterfaceC88528r<? extends D> interfaceC88528r, InterfaceC88525o<? super D, ? extends InterfaceC80854v<? extends T>> interfaceC88525o, InterfaceC88517g<? super D> interfaceC88517g, boolean z14) {
        Objects.requireNonNull(interfaceC88528r, "resourceSupplier is null");
        Objects.requireNonNull(interfaceC88525o, "sourceSupplier is null");
        Objects.requireNonNull(interfaceC88517g, "resourceCleanup is null");
        return C74134a.m233751p(new C38037h4(interfaceC88528r, interfaceC88525o, interfaceC88517g, z14));
    }

    public final void blockingForEach(InterfaceC88517g<? super T> interfaceC88517g, int i14) {
        Objects.requireNonNull(interfaceC88517g, "onNext is null");
        Iterator<T> it = blockingIterable(i14).iterator();
        while (it.hasNext()) {
            try {
                interfaceC88517g.accept(it.next());
            } catch (Throwable th4) {
                C86095a.m270326b(th4);
                ((InterfaceC83962c) it).dispose();
                throw C60986j.m190459g(th4);
            }
        }
    }

    public final Iterable<T> blockingIterable(int i14) {
        C7015b.m29942b(i14, "capacityHint");
        return new C37996b(this, i14);
    }

    public final Stream<T> blockingStream(int i14) {
        Iterator<T> it = blockingIterable(i14).iterator();
        Stream stream = StreamSupport.stream(Spliterators.spliteratorUnknownSize(it, 0), false);
        final InterfaceC83962c interfaceC83962c = (InterfaceC83962c) it;
        interfaceC83962c.getClass();
        return (Stream) stream.onClose(new Runnable() { // from class: ws3.p
            @Override // java.lang.Runnable
            public final void run() {
                interfaceC83962c.dispose();
            }
        });
    }

    public final void blockingSubscribe(InterfaceC88517g<? super T> interfaceC88517g) {
        C38050k.m114058c(this, interfaceC88517g, C7014a.f36617f, C7014a.f36614c);
    }

    public final AbstractC80849q<List<T>> buffer(int i14, int i15) {
        return (AbstractC80849q<List<T>>) buffer(i14, i15, EnumC60978b.m190432i());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> AbstractC80849q<R> concatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        if (!(this instanceof InterfaceC69714e)) {
            return C74134a.m233751p(new C38103t(this, interfaceC88525o, i14, EnumC60985i.IMMEDIATE));
        }
        Object obj = ((InterfaceC69714e) this).get();
        return obj == null ? empty() : C38000b3.m114002a(obj, interfaceC88525o);
    }

    public final AbstractC80833b concatMapCompletable(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "capacityHint");
        return C74134a.m233748m(new C35576b(this, interfaceC88525o, EnumC60985i.IMMEDIATE, i14));
    }

    public final AbstractC80833b concatMapCompletableDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14) {
        return concatMapCompletableDelayError(interfaceC88525o, z14, 2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> AbstractC80849q<R> concatMapDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, boolean z14, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        if (!(this instanceof InterfaceC69714e)) {
            return C74134a.m233751p(new C38103t(this, interfaceC88525o, i14, z14 ? EnumC60985i.END : EnumC60985i.BOUNDARY));
        }
        Object obj = ((InterfaceC69714e) this).get();
        return obj == null ? empty() : C38000b3.m114002a(obj, interfaceC88525o);
    }

    public final <R> AbstractC80849q<R> concatMapEager(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14, int i15) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "maxConcurrency");
        C7015b.m29942b(i15, "bufferSize");
        return C74134a.m233751p(new C38108u(this, interfaceC88525o, EnumC60985i.IMMEDIATE, i14, i15));
    }

    public final <R> AbstractC80849q<R> concatMapEagerDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, boolean z14, int i14, int i15) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "maxConcurrency");
        C7015b.m29942b(i15, "bufferSize");
        return C74134a.m233751p(new C38108u(this, interfaceC88525o, z14 ? EnumC60985i.END : EnumC60985i.BOUNDARY, i14, i15));
    }

    public final <R> AbstractC80849q<R> concatMapMaybe(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C35577c(this, interfaceC88525o, EnumC60985i.IMMEDIATE, i14));
    }

    public final <R> AbstractC80849q<R> concatMapMaybeDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14) {
        return concatMapMaybeDelayError(interfaceC88525o, z14, 2);
    }

    public final <R> AbstractC80849q<R> concatMapSingle(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C35578d(this, interfaceC88525o, EnumC60985i.IMMEDIATE, i14));
    }

    public final <R> AbstractC80849q<R> concatMapSingleDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, boolean z14) {
        return concatMapSingleDelayError(interfaceC88525o, z14, 2);
    }

    public final <K> AbstractC80849q<T> distinct(InterfaceC88525o<? super T, K> interfaceC88525o) {
        return distinct(interfaceC88525o, C7014a.m29901f());
    }

    public final <K> AbstractC80849q<T> distinctUntilChanged(InterfaceC88525o<? super T, K> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "keySelector is null");
        return C74134a.m233751p(new C38051k0(this, interfaceC88525o, C7015b.m29941a()));
    }

    public final <R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, boolean z14) {
        return flatMap(interfaceC88525o, z14, Integer.MAX_VALUE);
    }

    public final AbstractC80833b flatMapCompletable(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233748m(new C38124x0(this, interfaceC88525o, z14));
    }

    public final <R> AbstractC80849q<R> flatMapMaybe(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C38129y0(this, interfaceC88525o, z14));
    }

    public final <R> AbstractC80849q<R> flatMapSingle(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, boolean z14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233751p(new C38134z0(this, interfaceC88525o, z14));
    }

    public final InterfaceC83962c forEachWhile(InterfaceC88527q<? super T> interfaceC88527q, InterfaceC88517g<? super Throwable> interfaceC88517g) {
        return forEachWhile(interfaceC88527q, interfaceC88517g, C7014a.f36614c);
    }

    public final <K> AbstractC80849q<AbstractC65980b<K, T>> groupBy(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, boolean z14) {
        return (AbstractC80849q<AbstractC65980b<K, T>>) groupBy(interfaceC88525o, C7014a.m29905j(), z14, bufferSize());
    }

    public final AbstractC80849q<T> observeOn(AbstractC80857y abstractC80857y, boolean z14) {
        return observeOn(abstractC80857y, z14, bufferSize());
    }

    public final AbstractC80849q<T> onErrorComplete(InterfaceC88527q<? super Throwable> interfaceC88527q) {
        Objects.requireNonNull(interfaceC88527q, "predicate is null");
        return C74134a.m233751p(new C38035h2(this, interfaceC88527q));
    }

    public final <R> AbstractC80849q<R> publish(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        return C74134a.m233751p(new C38059l2(this, interfaceC88525o));
    }

    public final AbstractC80849q<T> repeat(long j14) {
        if (j14 >= 0) {
            return j14 == 0 ? empty() : C74134a.m233751p(new C38101s2(this, j14));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j14);
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        return C38116v2.m114219j(C38094r1.m114148g(this), interfaceC88525o);
    }

    public final AbstractC80849q<T> retry(InterfaceC88514d<? super Integer, ? super Throwable> interfaceC88514d) {
        Objects.requireNonNull(interfaceC88514d, "predicate is null");
        return C74134a.m233751p(new C38121w2(this, interfaceC88514d));
    }

    public final AbstractC80849q<T> sample(long j14, TimeUnit timeUnit, boolean z14) {
        return sample(j14, timeUnit, C76443a.m239497a(), z14);
    }

    public final AbstractC80849q<T> sorted(Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return toList().m255849t().map(C7014a.m29909n(comparator)).flatMapIterable(C7014a.m29905j());
    }

    public final InterfaceC83962c subscribe(InterfaceC88517g<? super T> interfaceC88517g) {
        return subscribe(interfaceC88517g, C7014a.f36617f, C7014a.f36614c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> AbstractC80849q<R> switchMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        if (!(this instanceof InterfaceC69714e)) {
            return C74134a.m233751p(new C38090q3(this, interfaceC88525o, i14, false));
        }
        Object obj = ((InterfaceC69714e) this).get();
        return obj == null ? empty() : C38000b3.m114002a(obj, interfaceC88525o);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> AbstractC80849q<R> switchMapDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        if (!(this instanceof InterfaceC69714e)) {
            return C74134a.m233751p(new C38090q3(this, interfaceC88525o, i14, true));
        }
        Object obj = ((InterfaceC69714e) this).get();
        return obj == null ? empty() : C38000b3.m114002a(obj, interfaceC88525o);
    }

    public final AbstractC80849q<T> throttleFirst(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38132y3(this, j14, timeUnit, abstractC80857y, null));
    }

    public final AbstractC80849q<T> throttleLast(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
        return sample(j14, timeUnit, abstractC80857y, false, interfaceC88517g);
    }

    public final AbstractC80849q<T> throttleLatest(long j14, TimeUnit timeUnit, boolean z14) {
        return throttleLatest(j14, timeUnit, C76443a.m239497a(), z14);
    }

    public final AbstractC80849q<T> throttleWithTimeout(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return debounce(j14, timeUnit, abstractC80857y);
    }

    public final AbstractC80849q<C76444b<T>> timeInterval(AbstractC80857y abstractC80857y) {
        return timeInterval(TimeUnit.MILLISECONDS, abstractC80857y);
    }

    public final <V> AbstractC80849q<T> timeout(InterfaceC88525o<? super T, ? extends InterfaceC80854v<V>> interfaceC88525o, InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "fallback is null");
        return timeout0(null, interfaceC88525o, interfaceC80854v);
    }

    public final AbstractC80849q<C76444b<T>> timestamp(AbstractC80857y abstractC80857y) {
        return timestamp(TimeUnit.MILLISECONDS, abstractC80857y);
    }

    public final AbstractC80858z<List<T>> toList(int i14) {
        C7015b.m29942b(i14, "capacityHint");
        return C74134a.m233752q(new C38025f4(this, i14));
    }

    public final AbstractC80858z<List<T>> toSortedList(Comparator<? super T> comparator) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (AbstractC80858z<List<T>>) toList().m255843m(C7014a.m29909n(comparator));
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, long j15) {
        return window(j14, j15, bufferSize());
    }

    public static <T> AbstractC80849q<T> concat(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v) {
        return concat(interfaceC80854v, bufferSize());
    }

    public static <T> AbstractC80849q<T> concatDelayError(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v) {
        return concatDelayError(interfaceC80854v, bufferSize(), true);
    }

    public static <T> AbstractC80849q<T> concatEager(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v) {
        return concatEager(interfaceC80854v, bufferSize(), bufferSize());
    }

    public static <T> AbstractC80849q<T> concatEagerDelayError(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v) {
        return concatEagerDelayError(interfaceC80854v, bufferSize(), bufferSize());
    }

    public static <T> AbstractC80849q<T> error(Throwable th4) {
        Objects.requireNonNull(th4, "throwable is null");
        return error((InterfaceC88528r<? extends Throwable>) C7014a.m29908m(th4));
    }

    public static <T> AbstractC80849q<T> fromFuture(Future<? extends T> future, long j14, TimeUnit timeUnit) {
        Objects.requireNonNull(future, "future is null");
        Objects.requireNonNull(timeUnit, "unit is null");
        return C74134a.m233751p(new C38022f1(future, j14, timeUnit));
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        return fromArray(t14, t15);
    }

    public static <T> AbstractC80849q<T> merge(Iterable<? extends InterfaceC80854v<? extends T>> iterable, int i14) {
        return fromIterable(iterable).flatMap(C7014a.m29905j(), i14);
    }

    public static <T> AbstractC80849q<T> mergeDelayError(Iterable<? extends InterfaceC80854v<? extends T>> iterable, int i14) {
        return fromIterable(iterable).flatMap(C7014a.m29905j(), true, i14);
    }

    public static <T> AbstractC80858z<Boolean> sequenceEqual(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC88514d<? super T, ? super T> interfaceC88514d, int i14) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC88514d, "isEqual is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233752q(new C38024f3(interfaceC80854v, interfaceC80854v2, interfaceC88514d, i14));
    }

    public final T blockingSingle(T t14) {
        return single(t14).m255837c();
    }

    public final void blockingSubscribe(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2) {
        C38050k.m114058c(this, interfaceC88517g, interfaceC88517g2, C7014a.f36614c);
    }

    public final <U extends Collection<? super T>> AbstractC80849q<U> buffer(int i14, int i15, InterfaceC88528r<U> interfaceC88528r) {
        C7015b.m29942b(i14, "count");
        C7015b.m29942b(i15, "skip");
        Objects.requireNonNull(interfaceC88528r, "bufferSupplier is null");
        return C74134a.m233751p(new C38056l(this, i14, i15, interfaceC88528r));
    }

    public final AbstractC80833b concatMapCompletableDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80836d> interfaceC88525o, boolean z14, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233748m(new C35576b(this, interfaceC88525o, z14 ? EnumC60985i.END : EnumC60985i.BOUNDARY, i14));
    }

    public final <R> AbstractC80849q<R> concatMapMaybeDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C35577c(this, interfaceC88525o, z14 ? EnumC60985i.END : EnumC60985i.BOUNDARY, i14));
    }

    public final <R> AbstractC80849q<R> concatMapSingleDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80834b0<? extends R>> interfaceC88525o, boolean z14, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C35578d(this, interfaceC88525o, z14 ? EnumC60985i.END : EnumC60985i.BOUNDARY, i14));
    }

    public final AbstractC80849q<T> concatWith(InterfaceC80834b0<? extends T> interfaceC80834b0) {
        Objects.requireNonNull(interfaceC80834b0, "other is null");
        return C74134a.m233751p(new C38128y(this, interfaceC80834b0));
    }

    public final AbstractC80849q<T> debounce(long j14, TimeUnit timeUnit) {
        return debounce(j14, timeUnit, C76443a.m239497a());
    }

    public final AbstractC80849q<T> delay(long j14, TimeUnit timeUnit) {
        return delay(j14, timeUnit, C76443a.m239497a(), false);
    }

    public final AbstractC80849q<T> delaySubscription(long j14, TimeUnit timeUnit) {
        return delaySubscription(j14, timeUnit, C76443a.m239497a());
    }

    public final <K> AbstractC80849q<T> distinct(InterfaceC88525o<? super T, K> interfaceC88525o, InterfaceC88528r<? extends Collection<? super K>> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88525o, "keySelector is null");
        Objects.requireNonNull(interfaceC88528r, "collectionSupplier is null");
        return C74134a.m233751p(new C38045j0(this, interfaceC88525o, interfaceC88528r));
    }

    public final AbstractC80858z<T> elementAt(long j14, T t14) {
        if (j14 >= 0) {
            Objects.requireNonNull(t14, "defaultItem is null");
            return C74134a.m233752q(new C38093r0(this, j14, t14));
        }
        throw new IndexOutOfBoundsException("index >= 0 required but it was " + j14);
    }

    public final <R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, boolean z14, int i14) {
        return flatMap(interfaceC88525o, z14, i14, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U, V> AbstractC80849q<V> flatMapIterable(InterfaceC88525o<? super T, ? extends Iterable<? extends U>> interfaceC88525o, InterfaceC88513c<? super T, ? super U, ? extends V> interfaceC88513c) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        Objects.requireNonNull(interfaceC88513c, "combiner is null");
        return (AbstractC80849q<V>) flatMap(C38094r1.m114142a(interfaceC88525o), interfaceC88513c, false, bufferSize(), bufferSize());
    }

    public final InterfaceC83962c forEachWhile(InterfaceC88527q<? super T> interfaceC88527q, InterfaceC88517g<? super Throwable> interfaceC88517g, InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88527q, "onNext is null");
        Objects.requireNonNull(interfaceC88517g, "onError is null");
        Objects.requireNonNull(interfaceC88511a, "onComplete is null");
        C25674o c25674o = new C25674o(interfaceC88527q, interfaceC88517g, interfaceC88511a);
        subscribe(c25674o);
        return c25674o;
    }

    public final <K, V> AbstractC80849q<AbstractC65980b<K, V>> groupBy(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2) {
        return groupBy(interfaceC88525o, interfaceC88525o2, false, bufferSize());
    }

    public final AbstractC80849q<T> mergeWith(InterfaceC80834b0<? extends T> interfaceC80834b0) {
        Objects.requireNonNull(interfaceC80834b0, "other is null");
        return C74134a.m233751p(new C38017e2(this, interfaceC80834b0));
    }

    public final AbstractC80849q<T> observeOn(AbstractC80857y abstractC80857y, boolean z14, int i14) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38029g2(this, abstractC80857y, z14, i14));
    }

    public final <R> AbstractC80858z<R> reduce(R r14, InterfaceC88513c<R, ? super T, R> interfaceC88513c) {
        Objects.requireNonNull(r14, "seed is null");
        Objects.requireNonNull(interfaceC88513c, "reducer is null");
        return C74134a.m233752q(new C38083p2(this, r14, interfaceC88513c));
    }

    public final AbstractC80849q<T> sample(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38136z2(this, j14, timeUnit, abstractC80857y, false, null));
    }

    public final <R> AbstractC80849q<R> scan(R r14, InterfaceC88513c<R, ? super T, R> interfaceC88513c) {
        Objects.requireNonNull(r14, "initialValue is null");
        return scanWith(C7014a.m29908m(r14), interfaceC88513c);
    }

    public final AbstractC80849q<T> startWith(InterfaceC80834b0<T> interfaceC80834b0) {
        Objects.requireNonNull(interfaceC80834b0, "other is null");
        return concat(AbstractC80858z.m255836u(interfaceC80834b0).m255849t(), this);
    }

    public final InterfaceC83962c subscribe(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2) {
        return subscribe(interfaceC88517g, interfaceC88517g2, C7014a.f36614c);
    }

    public final AbstractC80849q<T> take(long j14, TimeUnit timeUnit) {
        return takeUntil(timer(j14, timeUnit));
    }

    public final AbstractC80849q<T> takeUntil(InterfaceC88527q<? super T> interfaceC88527q) {
        Objects.requireNonNull(interfaceC88527q, "stopPredicate is null");
        return C74134a.m233751p(new C38122w3(this, interfaceC88527q));
    }

    public final C35183g<T> test(boolean z14) {
        C35183g<T> c35183g = new C35183g<>();
        if (z14) {
            c35183g.dispose();
        }
        subscribe(c35183g);
        return c35183g;
    }

    public final AbstractC80849q<T> throttleLast(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return sample(j14, timeUnit, abstractC80857y);
    }

    public final AbstractC80849q<T> throttleLatest(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return throttleLatest(j14, timeUnit, abstractC80857y, false);
    }

    public final AbstractC80849q<T> throttleWithTimeout(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
        return debounce(j14, timeUnit, abstractC80857y, interfaceC88517g);
    }

    public final AbstractC80849q<C76444b<T>> timeInterval(TimeUnit timeUnit) {
        return timeInterval(timeUnit, C76443a.m239497a());
    }

    public final AbstractC80849q<C76444b<T>> timestamp(TimeUnit timeUnit) {
        return timestamp(timeUnit, C76443a.m239497a());
    }

    public final <K, V> AbstractC80858z<Map<K, V>> toMap(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2) {
        Objects.requireNonNull(interfaceC88525o, "keySelector is null");
        Objects.requireNonNull(interfaceC88525o2, "valueSelector is null");
        return (AbstractC80858z<Map<K, V>>) collect(EnumC60988l.m190466a(), C7014a.m29894E(interfaceC88525o, interfaceC88525o2));
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, long j15, int i14) {
        C7015b.m29943c(j14, "count");
        C7015b.m29943c(j15, "skip");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38043i4(this, j14, j15, i14));
    }

    public static <T> AbstractC80849q<T> concat(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v, int i14) {
        Objects.requireNonNull(interfaceC80854v, "sources is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38103t(interfaceC80854v, C7014a.m29905j(), i14, EnumC60985i.IMMEDIATE));
    }

    public static <T> AbstractC80849q<T> concatDelayError(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v, int i14, boolean z14) {
        Objects.requireNonNull(interfaceC80854v, "sources is null");
        C7015b.m29942b(i14, "bufferSize is null");
        return C74134a.m233751p(new C38103t(interfaceC80854v, C7014a.m29905j(), i14, z14 ? EnumC60985i.END : EnumC60985i.BOUNDARY));
    }

    public static <T> AbstractC80849q<T> concatEager(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v, int i14, int i15) {
        return wrap(interfaceC80854v).concatMapEager(C7014a.m29905j(), i14, i15);
    }

    public static <T> AbstractC80849q<T> concatEagerDelayError(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v, int i14, int i15) {
        return wrap(interfaceC80854v).concatMapEagerDelayError(C7014a.m29905j(), true, i14, i15);
    }

    public static <T> AbstractC80849q<T> merge(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "sources is null");
        return C74134a.m233751p(new C38114v0(interfaceC80854v, C7014a.m29905j(), false, Integer.MAX_VALUE, bufferSize()));
    }

    public static <T> AbstractC80849q<T> mergeDelayError(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "sources is null");
        return C74134a.m233751p(new C38114v0(interfaceC80854v, C7014a.m29905j(), true, Integer.MAX_VALUE, bufferSize()));
    }

    public static <T> AbstractC80849q<T> switchOnNext(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v) {
        return switchOnNext(interfaceC80854v, bufferSize());
    }

    private <U, V> AbstractC80849q<T> timeout0(InterfaceC80854v<U> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<V>> interfaceC88525o, InterfaceC80854v<? extends T> interfaceC80854v2) {
        Objects.requireNonNull(interfaceC88525o, "itemTimeoutIndicator is null");
        return C74134a.m233751p(new C38001b4(this, interfaceC80854v, interfaceC88525o, interfaceC80854v2));
    }

    public static <T, R> AbstractC80849q<R> zip(Iterable<? extends InterfaceC80854v<? extends T>> iterable, InterfaceC88525o<? super Object[], ? extends R> interfaceC88525o, boolean z14, int i14) {
        Objects.requireNonNull(interfaceC88525o, "zipper is null");
        Objects.requireNonNull(iterable, "sources is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38085p4(null, iterable, interfaceC88525o, i14, z14));
    }

    public final void blockingSubscribe(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a) {
        C38050k.m114058c(this, interfaceC88517g, interfaceC88517g2, interfaceC88511a);
    }

    public final <R, A> AbstractC80858z<R> collect(Collector<? super T, A, R> collector) {
        Objects.requireNonNull(collector, "collector is null");
        return C74134a.m233752q(new C23151b(this, collector));
    }

    public final AbstractC80849q<T> debounce(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38009d0(this, j14, timeUnit, abstractC80857y, null));
    }

    public final AbstractC80849q<T> delay(long j14, TimeUnit timeUnit, boolean z14) {
        return delay(j14, timeUnit, C76443a.m239497a(), z14);
    }

    public final AbstractC80849q<T> delaySubscription(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return delaySubscription(timer(j14, timeUnit, abstractC80857y));
    }

    public final AbstractC80849q<T> distinctUntilChanged(InterfaceC88514d<? super T, ? super T> interfaceC88514d) {
        Objects.requireNonNull(interfaceC88514d, "comparer is null");
        return C74134a.m233751p(new C38051k0(this, C7014a.m29905j(), interfaceC88514d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, boolean z14, int i14, int i15) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "maxConcurrency");
        C7015b.m29942b(i15, "bufferSize");
        if (this instanceof InterfaceC69714e) {
            Object obj = ((InterfaceC69714e) this).get();
            if (obj == null) {
                return empty();
            }
            return C38000b3.m114002a(obj, interfaceC88525o);
        }
        return C74134a.m233751p(new C38114v0(this, interfaceC88525o, z14, i14, i15));
    }

    public final <K, V> AbstractC80849q<AbstractC65980b<K, V>> groupBy(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, boolean z14) {
        return groupBy(interfaceC88525o, interfaceC88525o2, z14, bufferSize());
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        C7015b.m29942b(i14, "bufferSize");
        return C38116v2.m114219j(C38094r1.m114150i(this, i14, false), interfaceC88525o);
    }

    public final AbstractC80849q<T> retry(long j14) {
        return retry(j14, C7014a.m29898c());
    }

    public final AbstractC80849q<T> skip(long j14, TimeUnit timeUnit) {
        return skipUntil(timer(j14, timeUnit));
    }

    public final AbstractC80849q<T> skipLast(long j14, TimeUnit timeUnit) {
        return skipLast(j14, timeUnit, C76443a.m239502f(), false, bufferSize());
    }

    public final InterfaceC83962c subscribe(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88517g, "onNext is null");
        Objects.requireNonNull(interfaceC88517g2, "onError is null");
        Objects.requireNonNull(interfaceC88511a, "onComplete is null");
        C25678s c25678s = new C25678s(interfaceC88517g, interfaceC88517g2, interfaceC88511a, C7014a.m29902g());
        subscribe(c25678s);
        return c25678s;
    }

    public final AbstractC80849q<T> take(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return takeUntil(timer(j14, timeUnit, abstractC80857y));
    }

    public final AbstractC80849q<T> throttleLatest(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38137z3(this, j14, timeUnit, abstractC80857y, z14, null));
    }

    public final AbstractC80849q<C76444b<T>> timeInterval(TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C37995a4(this, timeUnit, abstractC80857y));
    }

    public final AbstractC80849q<T> timeout(long j14, TimeUnit timeUnit) {
        return timeout0(j14, timeUnit, null, C76443a.m239497a());
    }

    public final AbstractC80849q<C76444b<T>> timestamp(TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return (AbstractC80849q<C76444b<T>>) map(C7014a.m29916u(timeUnit, abstractC80857y));
    }

    public final <U extends Collection<? super T>> AbstractC80858z<U> toList(InterfaceC88528r<U> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88528r, "collectionSupplier is null");
        return C74134a.m233752q(new C38025f4(this, interfaceC88528r));
    }

    public final AbstractC80858z<List<T>> toSortedList(Comparator<? super T> comparator, int i14) {
        Objects.requireNonNull(comparator, "comparator is null");
        return (AbstractC80858z<List<T>>) toList(i14).m255843m(C7014a.m29909n(comparator));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T1, T2, R> AbstractC80849q<R> withLatestFrom(InterfaceC80854v<T1> interfaceC80854v, InterfaceC80854v<T2> interfaceC80854v2, InterfaceC88518h<? super T, ? super T1, ? super T2, R> interfaceC88518h) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC88518h, "combiner is null");
        return withLatestFrom((InterfaceC80854v<?>[]) new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2}, C7014a.m29918w(interfaceC88518h));
    }

    public final <U, R> AbstractC80849q<R> zipWith(InterfaceC80854v<? extends U> interfaceC80854v, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        return zip(this, interfaceC80854v, interfaceC88513c);
    }

    public static <T, S> AbstractC80849q<T> generate(InterfaceC88528r<S> interfaceC88528r, InterfaceC88512b<S, InterfaceC80837e<T>> interfaceC88512b) {
        Objects.requireNonNull(interfaceC88512b, "generator is null");
        return generate(interfaceC88528r, C38094r1.m114152k(interfaceC88512b), C7014a.m29902g());
    }

    public static AbstractC80849q<Long> interval(long j14, TimeUnit timeUnit) {
        return interval(j14, j14, timeUnit, C76443a.m239497a());
    }

    public final T blockingFirst(T t14) throws InterruptedException {
        Objects.requireNonNull(t14, "defaultItem is null");
        C25665f c25665f = new C25665f();
        subscribe(c25665f);
        T tM76283a = c25665f.m76283a();
        return tM76283a != null ? tM76283a : t14;
    }

    public final T blockingLast(T t14) throws InterruptedException {
        Objects.requireNonNull(t14, "defaultItem is null");
        C25666g c25666g = new C25666g();
        subscribe(c25666g);
        T tM76283a = c25666g.m76283a();
        return tM76283a != null ? tM76283a : t14;
    }

    public final void blockingSubscribe(InterfaceC80856x<? super T> interfaceC80856x) {
        Objects.requireNonNull(interfaceC80856x, "observer is null");
        C38050k.m114057b(this, interfaceC80856x);
    }

    public final AbstractC80849q<T> concatWith(InterfaceC80844l<? extends T> interfaceC80844l) {
        Objects.requireNonNull(interfaceC80844l, "other is null");
        return C74134a.m233751p(new C38123x(this, interfaceC80844l));
    }

    public final AbstractC80849q<T> delay(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return delay(j14, timeUnit, abstractC80857y, false);
    }

    public final <K, V> AbstractC80849q<AbstractC65980b<K, V>> groupBy(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, boolean z14, int i14) {
        Objects.requireNonNull(interfaceC88525o, "keySelector is null");
        Objects.requireNonNull(interfaceC88525o2, "valueSelector is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38064m1(this, interfaceC88525o, interfaceC88525o2, i14, z14));
    }

    public final AbstractC80849q<T> mergeWith(InterfaceC80844l<? extends T> interfaceC80844l) {
        Objects.requireNonNull(interfaceC80844l, "other is null");
        return C74134a.m233751p(new C38011d2(this, interfaceC80844l));
    }

    public final AbstractC80849q<T> retry(long j14, InterfaceC88527q<? super Throwable> interfaceC88527q) {
        if (j14 >= 0) {
            Objects.requireNonNull(interfaceC88527q, "predicate is null");
            return C74134a.m233751p(new C38126x2(this, j14, interfaceC88527q));
        }
        throw new IllegalArgumentException("times >= 0 required but it was " + j14);
    }

    public final AbstractC80849q<T> skip(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return skipUntil(timer(j14, timeUnit, abstractC80857y));
    }

    public final AbstractC80849q<T> skipLast(long j14, TimeUnit timeUnit, boolean z14) {
        return skipLast(j14, timeUnit, C76443a.m239502f(), z14, bufferSize());
    }

    public final AbstractC80849q<T> startWith(InterfaceC80844l<T> interfaceC80844l) {
        Objects.requireNonNull(interfaceC80844l, "other is null");
        return concat(AbstractC80842j.m255812g(interfaceC80844l).m255815f(), this);
    }

    public final AbstractC80849q<T> takeLast(long j14, long j15, TimeUnit timeUnit) {
        return takeLast(j14, j15, timeUnit, C76443a.m239502f(), false, bufferSize());
    }

    public final AbstractC80849q<T> throttleFirst(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        Objects.requireNonNull(interfaceC88517g, "onDropped is null");
        return C74134a.m233751p(new C38132y3(this, j14, timeUnit, abstractC80857y, interfaceC88517g));
    }

    public final AbstractC80849q<T> timeout(long j14, TimeUnit timeUnit, InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "fallback is null");
        return timeout0(j14, timeUnit, interfaceC80854v, C76443a.m239497a());
    }

    public final <K, V> AbstractC80858z<Map<K, Collection<V>>> toMultimap(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2) {
        return toMultimap(interfaceC88525o, interfaceC88525o2, EnumC60988l.m190466a(), EnumC60978b.m190431b());
    }

    public static <T1, T2, R> AbstractC80849q<R> combineLatest(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC88513c<? super T1, ? super T2, ? extends R> interfaceC88513c) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC88513c, "combiner is null");
        return combineLatestArray(new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2}, C7014a.m29917v(interfaceC88513c), bufferSize());
    }

    public static AbstractC80849q<Long> interval(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return interval(j14, j14, timeUnit, abstractC80857y);
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15, T t16) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        Objects.requireNonNull(t16, "item3 is null");
        return fromArray(t14, t15, t16);
    }

    public static <T> AbstractC80849q<T> merge(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v, int i14) {
        Objects.requireNonNull(interfaceC80854v, "sources is null");
        C7015b.m29942b(i14, "maxConcurrency");
        return C74134a.m233751p(new C38114v0(interfaceC80854v, C7014a.m29905j(), false, i14, bufferSize()));
    }

    public static <T> AbstractC80849q<T> mergeDelayError(InterfaceC80854v<? extends InterfaceC80854v<? extends T>> interfaceC80854v, int i14) {
        Objects.requireNonNull(interfaceC80854v, "sources is null");
        C7015b.m29942b(i14, "maxConcurrency");
        return C74134a.m233751p(new C38114v0(interfaceC80854v, C7014a.m29905j(), true, i14, bufferSize()));
    }

    public final AbstractC80849q<T> delay(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38021f0(this, j14, timeUnit, abstractC80857y, z14));
    }

    public final AbstractC80849q<T> doOnEach(InterfaceC88517g<? super C80845m<T>> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88517g, "onNotification is null");
        return doOnEach(C7014a.m29913r(interfaceC88517g), C7014a.m29912q(interfaceC88517g), C7014a.m29911p(interfaceC88517g), C7014a.f36614c);
    }

    public final AbstractC80849q<T> sample(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38136z2(this, j14, timeUnit, abstractC80857y, z14, null));
    }

    public final AbstractC80849q<T> skipLast(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return skipLast(j14, timeUnit, abstractC80857y, false, bufferSize());
    }

    public final AbstractC80849q<T> takeLast(long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return takeLast(j14, j15, timeUnit, abstractC80857y, false, bufferSize());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> AbstractC80858z<Map<K, V>> toMap(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, InterfaceC88528r<? extends Map<K, V>> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88525o, "keySelector is null");
        Objects.requireNonNull(interfaceC88525o2, "valueSelector is null");
        Objects.requireNonNull(interfaceC88528r, "mapSupplier is null");
        return (AbstractC80858z<Map<K, V>>) collect(interfaceC88528r, C7014a.m29894E(interfaceC88525o, interfaceC88525o2));
    }

    public final AbstractC80858z<List<T>> toSortedList(int i14) {
        return toSortedList(C7014a.m29910o(), i14);
    }

    public final <U, R> AbstractC80849q<R> zipWith(InterfaceC80854v<? extends U> interfaceC80854v, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, boolean z14) {
        return zip(this, interfaceC80854v, interfaceC88513c, z14);
    }

    public static <T> AbstractC80849q<T> concat(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        return concatArray(interfaceC80854v, interfaceC80854v2);
    }

    public static <T, S> AbstractC80849q<T> generate(InterfaceC88528r<S> interfaceC88528r, InterfaceC88512b<S, InterfaceC80837e<T>> interfaceC88512b, InterfaceC88517g<? super S> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88512b, "generator is null");
        return generate(interfaceC88528r, C38094r1.m114152k(interfaceC88512b), interfaceC88517g);
    }

    public final <U extends Collection<? super T>> AbstractC80849q<U> buffer(int i14, InterfaceC88528r<U> interfaceC88528r) {
        return buffer(i14, i14, interfaceC88528r);
    }

    public final AbstractC80849q<T> concatWith(InterfaceC80836d interfaceC80836d) {
        Objects.requireNonNull(interfaceC80836d, "other is null");
        return C74134a.m233751p(new C38118w(this, interfaceC80836d));
    }

    public final AbstractC80849q<T> debounce(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88517g<? super T> interfaceC88517g) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        Objects.requireNonNull(interfaceC88517g, "onDropped is null");
        return C74134a.m233751p(new C38009d0(this, j14, timeUnit, abstractC80857y, interfaceC88517g));
    }

    public final AbstractC80849q<T> mergeWith(InterfaceC80836d interfaceC80836d) {
        Objects.requireNonNull(interfaceC80836d, "other is null");
        return C74134a.m233751p(new C38005c2(this, interfaceC80836d));
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o, int i14, boolean z14) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        C7015b.m29942b(i14, "bufferSize");
        return C38116v2.m114219j(C38094r1.m114150i(this, i14, z14), interfaceC88525o);
    }

    public final AbstractC80849q<T> skipLast(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        return skipLast(j14, timeUnit, abstractC80857y, z14, bufferSize());
    }

    public final AbstractC80849q<T> startWith(InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "other is null");
        return concatArray(interfaceC80854v, this);
    }

    public final AbstractC80849q<T> takeLast(long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14, int i14) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        C7015b.m29942b(i14, "bufferSize");
        if (j14 >= 0) {
            return C74134a.m233751p(new C38112u3(this, j14, j15, timeUnit, abstractC80857y, i14, z14));
        }
        throw new IllegalArgumentException("count >= 0 required but it was " + j14);
    }

    public final AbstractC80849q<T> throttleLatest(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14, InterfaceC88517g<? super T> interfaceC88517g) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        Objects.requireNonNull(interfaceC88517g, "onDropped is null");
        return C74134a.m233751p(new C38137z3(this, j14, timeUnit, abstractC80857y, z14, interfaceC88517g));
    }

    public final AbstractC80849q<T> timeout(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC80854v<? extends T> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "fallback is null");
        return timeout0(j14, timeUnit, interfaceC80854v, abstractC80857y);
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, long j15, TimeUnit timeUnit) {
        return window(j14, j15, timeUnit, C76443a.m239497a(), bufferSize());
    }

    public final <U, R> AbstractC80849q<R> zipWith(InterfaceC80854v<? extends U> interfaceC80854v, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, boolean z14, int i14) {
        return zip(this, interfaceC80854v, interfaceC88513c, z14, i14);
    }

    public static <T> AbstractC80858z<Boolean> sequenceEqual(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, int i14) {
        return sequenceEqual(interfaceC80854v, interfaceC80854v2, C7015b.m29941a(), i14);
    }

    public static <T1, T2, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC88513c<? super T1, ? super T2, ? extends R> interfaceC88513c) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC88513c, "zipper is null");
        return zipArray(C7014a.m29917v(interfaceC88513c), false, bufferSize(), interfaceC80854v, interfaceC80854v2);
    }

    public final AbstractC80849q<List<T>> buffer(long j14, long j15, TimeUnit timeUnit) {
        return (AbstractC80849q<List<T>>) buffer(j14, j15, timeUnit, C76443a.m239497a(), EnumC60978b.m190432i());
    }

    public final AbstractC80849q<T> retry(InterfaceC88527q<? super Throwable> interfaceC88527q) {
        return retry(Long.MAX_VALUE, interfaceC88527q);
    }

    public final AbstractC80849q<T> skipLast(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14, int i14) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38060l3(this, j14, timeUnit, abstractC80857y, i14 << 1, z14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <K, V> AbstractC80858z<Map<K, Collection<V>>> toMultimap(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, InterfaceC88528r<? extends Map<K, Collection<V>>> interfaceC88528r, InterfaceC88525o<? super K, ? extends Collection<? super V>> interfaceC88525o3) {
        Objects.requireNonNull(interfaceC88525o, "keySelector is null");
        Objects.requireNonNull(interfaceC88525o2, "valueSelector is null");
        Objects.requireNonNull(interfaceC88528r, "mapSupplier is null");
        Objects.requireNonNull(interfaceC88525o3, "collectionFactory is null");
        return (AbstractC80858z<Map<K, Collection<V>>>) collect(interfaceC88528r, C7014a.m29895F(interfaceC88525o, interfaceC88525o2, interfaceC88525o3));
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return window(j14, j15, timeUnit, abstractC80857y, bufferSize());
    }

    public static <T, S> AbstractC80849q<T> generate(InterfaceC88528r<S> interfaceC88528r, InterfaceC88513c<S, InterfaceC80837e<T>, S> interfaceC88513c) {
        return generate(interfaceC88528r, interfaceC88513c, C7014a.m29902g());
    }

    public static <T> AbstractC80849q<T> merge(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        return fromArray(interfaceC80854v, interfaceC80854v2).flatMap(C7014a.m29905j(), false, 2);
    }

    public static <T> AbstractC80849q<T> mergeDelayError(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        return fromArray(interfaceC80854v, interfaceC80854v2).flatMap(C7014a.m29905j(), true, 2);
    }

    public final AbstractC80849q<List<T>> buffer(long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return (AbstractC80849q<List<T>>) buffer(j14, j15, timeUnit, abstractC80857y, EnumC60978b.m190432i());
    }

    public final <R> AbstractC80849q<R> concatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38113v(this, interfaceC88525o, i14, EnumC60985i.IMMEDIATE, abstractC80857y));
    }

    public final <R> AbstractC80849q<R> concatMapDelayError(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, boolean z14, int i14, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "bufferSize");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233751p(new C38113v(this, interfaceC88525o, i14, z14 ? EnumC60985i.END : EnumC60985i.BOUNDARY, abstractC80857y));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <U, V> AbstractC80849q<T> delay(InterfaceC80854v<U> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<V>> interfaceC88525o) {
        return delaySubscription(interfaceC80854v).delay(interfaceC88525o);
    }

    public final AbstractC80849q<T> sample(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14, InterfaceC88517g<? super T> interfaceC88517g) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        Objects.requireNonNull(interfaceC88517g, "onDropped is null");
        return C74134a.m233751p(new C38136z2(this, j14, timeUnit, abstractC80857y, z14, interfaceC88517g));
    }

    public final InterfaceC83962c subscribe(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a, InterfaceC83963d interfaceC83963d) {
        Objects.requireNonNull(interfaceC88517g, "onNext is null");
        Objects.requireNonNull(interfaceC88517g2, "onError is null");
        Objects.requireNonNull(interfaceC88511a, "onComplete is null");
        Objects.requireNonNull(interfaceC83963d, "container is null");
        C25672m c25672m = new C25672m(interfaceC83963d, interfaceC88517g, interfaceC88517g2, interfaceC88511a);
        interfaceC83963d.mo25118a(c25672m);
        subscribe(c25672m);
        return c25672m;
    }

    public final AbstractC80849q<T> timeout(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return timeout0(j14, timeUnit, null, abstractC80857y);
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14) {
        C7015b.m29943c(j14, "timespan");
        C7015b.m29943c(j15, "timeskip");
        C7015b.m29942b(i14, "bufferSize");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        Objects.requireNonNull(timeUnit, "unit is null");
        return C74134a.m233751p(new C38067m4(this, j14, j15, timeUnit, abstractC80857y, Long.MAX_VALUE, i14, false));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T1, T2, T3, R> AbstractC80849q<R> withLatestFrom(InterfaceC80854v<T1> interfaceC80854v, InterfaceC80854v<T2> interfaceC80854v2, InterfaceC80854v<T3> interfaceC80854v3, InterfaceC88519i<? super T, ? super T1, ? super T2, ? super T3, R> interfaceC88519i) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC88519i, "combiner is null");
        return withLatestFrom((InterfaceC80854v<?>[]) new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3}, C7014a.m29919x(interfaceC88519i));
    }

    public static <T1, T2, T3, R> AbstractC80849q<R> combineLatest(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC88518h<? super T1, ? super T2, ? super T3, ? extends R> interfaceC88518h) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC88518h, "combiner is null");
        return combineLatestArray(new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3}, C7014a.m29918w(interfaceC88518h), bufferSize());
    }

    public static <T> AbstractC80849q<T> concat(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC80854v<? extends T> interfaceC80854v3) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        return concatArray(interfaceC80854v, interfaceC80854v2, interfaceC80854v3);
    }

    public static <T, S> AbstractC80849q<T> generate(InterfaceC88528r<S> interfaceC88528r, InterfaceC88513c<S, InterfaceC80837e<T>, S> interfaceC88513c, InterfaceC88517g<? super S> interfaceC88517g) {
        Objects.requireNonNull(interfaceC88528r, "initialState is null");
        Objects.requireNonNull(interfaceC88513c, "generator is null");
        Objects.requireNonNull(interfaceC88517g, "disposeState is null");
        return C74134a.m233751p(new C38058l1(interfaceC88528r, interfaceC88513c, interfaceC88517g));
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15, T t16, T t17) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        Objects.requireNonNull(t16, "item3 is null");
        Objects.requireNonNull(t17, "item4 is null");
        return fromArray(t14, t15, t16, t17);
    }

    public final <U extends Collection<? super T>> AbstractC80849q<U> buffer(long j14, long j15, TimeUnit timeUnit, AbstractC80857y abstractC80857y, InterfaceC88528r<U> interfaceC88528r) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        Objects.requireNonNull(interfaceC88528r, "bufferSupplier is null");
        return C74134a.m233751p(new C38074o(this, j14, j15, timeUnit, abstractC80857y, interfaceC88528r, Integer.MAX_VALUE, false));
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o, int i14, long j14, TimeUnit timeUnit) {
        return replay(interfaceC88525o, i14, j14, timeUnit, C76443a.m239497a());
    }

    public final <U, V> AbstractC80849q<T> timeout(InterfaceC80854v<U> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<V>> interfaceC88525o) {
        Objects.requireNonNull(interfaceC80854v, "firstTimeoutIndicator is null");
        return timeout0(interfaceC80854v, interfaceC88525o, null);
    }

    public final AbstractC80849q<T> doOnEach(InterfaceC80856x<? super T> interfaceC80856x) {
        Objects.requireNonNull(interfaceC80856x, "observer is null");
        return doOnEach(C38094r1.m114147f(interfaceC80856x), C38094r1.m114146e(interfaceC80856x), C38094r1.m114145d(interfaceC80856x), C7014a.f36614c);
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o, int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        C7015b.m29942b(i14, "bufferSize");
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C38116v2.m114219j(C38094r1.m114149h(this, i14, j14, timeUnit, abstractC80857y, false), interfaceC88525o);
    }

    public static <T> AbstractC80849q<T> merge(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC80854v<? extends T> interfaceC80854v3) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        return fromArray(interfaceC80854v, interfaceC80854v2, interfaceC80854v3).flatMap(C7014a.m29905j(), false, 3);
    }

    public static <T> AbstractC80849q<T> mergeDelayError(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC80854v<? extends T> interfaceC80854v3) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        return fromArray(interfaceC80854v, interfaceC80854v2, interfaceC80854v3).flatMap(C7014a.m29905j(), true, 3);
    }

    public static <T1, T2, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC88513c<? super T1, ? super T2, ? extends R> interfaceC88513c, boolean z14) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC88513c, "zipper is null");
        return zipArray(C7014a.m29917v(interfaceC88513c), z14, bufferSize(), interfaceC80854v, interfaceC80854v2);
    }

    public final <R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, InterfaceC88525o<? super Throwable, ? extends InterfaceC80854v<? extends R>> interfaceC88525o2, InterfaceC88528r<? extends InterfaceC80854v<? extends R>> interfaceC88528r) {
        Objects.requireNonNull(interfaceC88525o, "onNextMapper is null");
        Objects.requireNonNull(interfaceC88525o2, "onErrorMapper is null");
        Objects.requireNonNull(interfaceC88528r, "onCompleteSupplier is null");
        return merge(new C37993a2(this, interfaceC88525o, interfaceC88525o2, interfaceC88528r));
    }

    public final AbstractC80849q<T> takeLast(long j14, TimeUnit timeUnit) {
        return takeLast(j14, timeUnit, C76443a.m239502f(), false, bufferSize());
    }

    public final <U, V> AbstractC80849q<T> timeout(InterfaceC80854v<U> interfaceC80854v, InterfaceC88525o<? super T, ? extends InterfaceC80854v<V>> interfaceC88525o, InterfaceC80854v<? extends T> interfaceC80854v2) {
        Objects.requireNonNull(interfaceC80854v, "firstTimeoutIndicator is null");
        Objects.requireNonNull(interfaceC80854v2, "fallback is null");
        return timeout0(interfaceC80854v, interfaceC88525o, interfaceC80854v2);
    }

    public final <U> AbstractC80849q<T> sample(InterfaceC80854v<U> interfaceC80854v) {
        Objects.requireNonNull(interfaceC80854v, "sampler is null");
        return C74134a.m233751p(new C37994a3(this, interfaceC80854v, false));
    }

    public final AbstractC80849q<T> takeLast(long j14, TimeUnit timeUnit, boolean z14) {
        return takeLast(j14, timeUnit, C76443a.m239502f(), z14, bufferSize());
    }

    public final <K, V> AbstractC80858z<Map<K, Collection<V>>> toMultimap(InterfaceC88525o<? super T, ? extends K> interfaceC88525o, InterfaceC88525o<? super T, ? extends V> interfaceC88525o2, InterfaceC88528r<Map<K, Collection<V>>> interfaceC88528r) {
        return toMultimap(interfaceC88525o, interfaceC88525o2, interfaceC88528r, EnumC60978b.m190431b());
    }

    public static <T> AbstractC80849q<T> concat(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC80854v<? extends T> interfaceC80854v3, InterfaceC80854v<? extends T> interfaceC80854v4) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        return concatArray(interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4);
    }

    public final AbstractC80849q<List<T>> buffer(long j14, TimeUnit timeUnit) {
        return buffer(j14, timeUnit, C76443a.m239497a(), Integer.MAX_VALUE);
    }

    public final AbstractC80849q<T> takeLast(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return takeLast(j14, timeUnit, abstractC80857y, false, bufferSize());
    }

    public static <T1, T2, T3, T4, R> AbstractC80849q<R> combineLatest(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC88519i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC88519i) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC88519i, "combiner is null");
        return combineLatestArray(new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4}, C7014a.m29919x(interfaceC88519i), bufferSize());
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15, T t16, T t17, T t18) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        Objects.requireNonNull(t16, "item3 is null");
        Objects.requireNonNull(t17, "item4 is null");
        Objects.requireNonNull(t18, "item5 is null");
        return fromArray(t14, t15, t16, t17, t18);
    }

    public final AbstractC80849q<List<T>> buffer(long j14, TimeUnit timeUnit, int i14) {
        return buffer(j14, timeUnit, C76443a.m239497a(), i14);
    }

    public final <U> AbstractC80849q<T> sample(InterfaceC80854v<U> interfaceC80854v, boolean z14) {
        Objects.requireNonNull(interfaceC80854v, "sampler is null");
        return C74134a.m233751p(new C37994a3(this, interfaceC80854v, z14));
    }

    public final AbstractC80849q<T> takeLast(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        return takeLast(j14, timeUnit, abstractC80857y, z14, bufferSize());
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, TimeUnit timeUnit) {
        return window(j14, timeUnit, C76443a.m239497a(), Long.MAX_VALUE, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T1, T2, T3, T4, R> AbstractC80849q<R> withLatestFrom(InterfaceC80854v<T1> interfaceC80854v, InterfaceC80854v<T2> interfaceC80854v2, InterfaceC80854v<T3> interfaceC80854v3, InterfaceC80854v<T4> interfaceC80854v4, InterfaceC88520j<? super T, ? super T1, ? super T2, ? super T3, ? super T4, R> interfaceC88520j) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC88520j, "combiner is null");
        return withLatestFrom((InterfaceC80854v<?>[]) new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4}, C7014a.m29920y(interfaceC88520j));
    }

    public static <T> AbstractC80849q<T> merge(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC80854v<? extends T> interfaceC80854v3, InterfaceC80854v<? extends T> interfaceC80854v4) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        return fromArray(interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4).flatMap(C7014a.m29905j(), false, 4);
    }

    public static <T> AbstractC80849q<T> mergeDelayError(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80854v<? extends T> interfaceC80854v2, InterfaceC80854v<? extends T> interfaceC80854v3, InterfaceC80854v<? extends T> interfaceC80854v4) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        return fromArray(interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4).flatMap(C7014a.m29905j(), true, 4);
    }

    public static <T1, T2, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC88513c<? super T1, ? super T2, ? extends R> interfaceC88513c, boolean z14, int i14) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC88513c, "zipper is null");
        return zipArray(C7014a.m29917v(interfaceC88513c), z14, i14, interfaceC80854v, interfaceC80854v2);
    }

    public final AbstractC80849q<List<T>> buffer(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14) {
        return (AbstractC80849q<List<T>>) buffer(j14, timeUnit, abstractC80857y, i14, EnumC60978b.m190432i(), false);
    }

    public final <R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, InterfaceC88525o<Throwable, ? extends InterfaceC80854v<? extends R>> interfaceC88525o2, InterfaceC88528r<? extends InterfaceC80854v<? extends R>> interfaceC88528r, int i14) {
        Objects.requireNonNull(interfaceC88525o, "onNextMapper is null");
        Objects.requireNonNull(interfaceC88525o2, "onErrorMapper is null");
        Objects.requireNonNull(interfaceC88528r, "onCompleteSupplier is null");
        return merge(new C37993a2(this, interfaceC88525o, interfaceC88525o2, interfaceC88528r), i14);
    }

    @Override // ws3.InterfaceC80854v
    public final void subscribe(InterfaceC80856x<? super T> interfaceC80856x) {
        Objects.requireNonNull(interfaceC80856x, "observer is null");
        try {
            InterfaceC80856x<? super T> interfaceC80856xM233732A = C74134a.m233732A(this, interfaceC80856x);
            Objects.requireNonNull(interfaceC80856xM233732A, "The RxJavaPlugins.onSubscribe hook returned a null Observer. Please change the handler provided to RxJavaPlugins.setOnObservableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            subscribeActual(interfaceC80856xM233732A);
        } catch (NullPointerException e14) {
            throw e14;
        } catch (Throwable th4) {
            C86095a.m270326b(th4);
            C74134a.m233755t(th4);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th4);
            throw nullPointerException;
        }
    }

    public final AbstractC80849q<T> takeLast(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14, int i14) {
        return takeLast(Long.MAX_VALUE, j14, timeUnit, abstractC80857y, z14, i14);
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, TimeUnit timeUnit, long j15) {
        return window(j14, timeUnit, C76443a.m239497a(), j15, false);
    }

    public final <U extends Collection<? super T>> AbstractC80849q<U> buffer(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, int i14, InterfaceC88528r<U> interfaceC88528r, boolean z14) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        Objects.requireNonNull(interfaceC88528r, "bufferSupplier is null");
        C7015b.m29942b(i14, "count");
        return C74134a.m233751p(new C38074o(this, j14, j14, timeUnit, abstractC80857y, interfaceC88528r, i14, z14));
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o, int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        C7015b.m29942b(i14, "bufferSize");
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C38116v2.m114219j(C38094r1.m114149h(this, i14, j14, timeUnit, abstractC80857y, z14), interfaceC88525o);
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, TimeUnit timeUnit, long j15, boolean z14) {
        return window(j14, timeUnit, C76443a.m239497a(), j15, z14);
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return window(j14, timeUnit, abstractC80857y, Long.MAX_VALUE, false);
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, long j15) {
        return window(j14, timeUnit, abstractC80857y, j15, false);
    }

    public static <T1, T2, T3, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC88518h<? super T1, ? super T2, ? super T3, ? extends R> interfaceC88518h) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC88518h, "zipper is null");
        return zipArray(C7014a.m29918w(interfaceC88518h), false, bufferSize(), interfaceC80854v, interfaceC80854v2, interfaceC80854v3);
    }

    public final <R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends R>> interfaceC88525o, int i14) {
        return flatMap((InterfaceC88525o) interfaceC88525o, false, i14, bufferSize());
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, long j15, boolean z14) {
        return window(j14, timeUnit, abstractC80857y, j15, z14, bufferSize());
    }

    public static <T1, T2, T3, T4, T5, R> AbstractC80849q<R> combineLatest(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC88520j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC88520j) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC88520j, "combiner is null");
        return combineLatestArray(new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5}, C7014a.m29920y(interfaceC88520j), bufferSize());
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15, T t16, T t17, T t18, T t19) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        Objects.requireNonNull(t16, "item3 is null");
        Objects.requireNonNull(t17, "item4 is null");
        Objects.requireNonNull(t18, "item5 is null");
        Objects.requireNonNull(t19, "item6 is null");
        return fromArray(t14, t15, t16, t17, t18, t19);
    }

    public final <U, R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c) {
        return flatMap(interfaceC88525o, interfaceC88513c, false, bufferSize(), bufferSize());
    }

    public final AbstractC80849q<AbstractC80849q<T>> window(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, long j15, boolean z14, int i14) {
        C7015b.m29942b(i14, "bufferSize");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        Objects.requireNonNull(timeUnit, "unit is null");
        C7015b.m29943c(j15, "count");
        return C74134a.m233751p(new C38067m4(this, j14, j14, timeUnit, abstractC80857y, j15, i14, z14));
    }

    public final AbstractC80849q<List<T>> buffer(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        return (AbstractC80849q<List<T>>) buffer(j14, timeUnit, abstractC80857y, Integer.MAX_VALUE, EnumC60978b.m190432i(), false);
    }

    public final <U, R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, boolean z14) {
        return flatMap(interfaceC88525o, interfaceC88513c, z14, bufferSize(), bufferSize());
    }

    public final <R> AbstractC80849q<R> withLatestFrom(InterfaceC80854v<?>[] interfaceC80854vArr, InterfaceC88525o<? super Object[], R> interfaceC88525o) {
        Objects.requireNonNull(interfaceC80854vArr, "others is null");
        Objects.requireNonNull(interfaceC88525o, "combiner is null");
        return C74134a.m233751p(new C38079o4(this, interfaceC80854vArr, interfaceC88525o));
    }

    public final <TOpening, TClosing> AbstractC80849q<List<T>> buffer(InterfaceC80854v<? extends TOpening> interfaceC80854v, InterfaceC88525o<? super TOpening, ? extends InterfaceC80854v<? extends TClosing>> interfaceC88525o) {
        return (AbstractC80849q<List<T>>) buffer(interfaceC80854v, interfaceC88525o, EnumC60978b.m190432i());
    }

    public final <U, R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, boolean z14, int i14) {
        return flatMap(interfaceC88525o, interfaceC88513c, z14, i14, bufferSize());
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o, long j14, TimeUnit timeUnit) {
        return replay(interfaceC88525o, j14, timeUnit, C76443a.m239497a());
    }

    public final <TOpening, TClosing, U extends Collection<? super T>> AbstractC80849q<U> buffer(InterfaceC80854v<? extends TOpening> interfaceC80854v, InterfaceC88525o<? super TOpening, ? extends InterfaceC80854v<? extends TClosing>> interfaceC88525o, InterfaceC88528r<U> interfaceC88528r) {
        Objects.requireNonNull(interfaceC80854v, "openingIndicator is null");
        Objects.requireNonNull(interfaceC88525o, "closingIndicator is null");
        Objects.requireNonNull(interfaceC88528r, "bufferSupplier is null");
        return C74134a.m233751p(new C38062m(this, interfaceC80854v, interfaceC88525o, interfaceC88528r));
    }

    public final <U, R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, boolean z14, int i14, int i15) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        Objects.requireNonNull(interfaceC88513c, "combiner is null");
        return flatMap(C38094r1.m114143b(interfaceC88525o, interfaceC88513c), z14, i14, i15);
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C38116v2.m114219j(C38094r1.m114151j(this, j14, timeUnit, abstractC80857y, false), interfaceC88525o);
    }

    public static <T1, T2, T3, T4, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC88519i<? super T1, ? super T2, ? super T3, ? super T4, ? extends R> interfaceC88519i) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC88519i, "zipper is null");
        return zipArray(C7014a.m29919x(interfaceC88519i), false, bufferSize(), interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4);
    }

    public final <R> AbstractC80849q<R> withLatestFrom(Iterable<? extends InterfaceC80854v<?>> iterable, InterfaceC88525o<? super Object[], R> interfaceC88525o) {
        Objects.requireNonNull(iterable, "others is null");
        Objects.requireNonNull(interfaceC88525o, "combiner is null");
        return C74134a.m233751p(new C38079o4(this, iterable, interfaceC88525o));
    }

    public final <B> AbstractC80849q<AbstractC80849q<T>> window(InterfaceC80854v<B> interfaceC80854v) {
        return window(interfaceC80854v, bufferSize());
    }

    public final <U, R> AbstractC80849q<R> flatMap(InterfaceC88525o<? super T, ? extends InterfaceC80854v<? extends U>> interfaceC88525o, InterfaceC88513c<? super T, ? super U, ? extends R> interfaceC88513c, int i14) {
        return flatMap(interfaceC88525o, interfaceC88513c, false, i14, bufferSize());
    }

    public final <B> AbstractC80849q<AbstractC80849q<T>> window(InterfaceC80854v<B> interfaceC80854v, int i14) {
        Objects.requireNonNull(interfaceC80854v, "boundaryIndicator is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38049j4(this, interfaceC80854v, i14));
    }

    public static <T1, T2, T3, T4, T5, T6, R> AbstractC80849q<R> combineLatest(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC80854v<? extends T6> interfaceC80854v6, InterfaceC88521k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC88521k) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC80854v6, "source6 is null");
        Objects.requireNonNull(interfaceC88521k, "combiner is null");
        return combineLatestArray(new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5, interfaceC80854v6}, C7014a.m29921z(interfaceC88521k), bufferSize());
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15, T t16, T t17, T t18, T t19, T t24) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        Objects.requireNonNull(t16, "item3 is null");
        Objects.requireNonNull(t17, "item4 is null");
        Objects.requireNonNull(t18, "item5 is null");
        Objects.requireNonNull(t19, "item6 is null");
        Objects.requireNonNull(t24, "item7 is null");
        return fromArray(t14, t15, t16, t17, t18, t19, t24);
    }

    public final <B> AbstractC80849q<List<T>> buffer(InterfaceC80854v<B> interfaceC80854v) {
        return (AbstractC80849q<List<T>>) buffer(interfaceC80854v, EnumC60978b.m190432i());
    }

    public final <R> AbstractC80849q<R> replay(InterfaceC88525o<? super AbstractC80849q<T>, ? extends InterfaceC80854v<R>> interfaceC88525o, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        Objects.requireNonNull(interfaceC88525o, "selector is null");
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C38116v2.m114219j(C38094r1.m114151j(this, j14, timeUnit, abstractC80857y, z14), interfaceC88525o);
    }

    public final <B> AbstractC80849q<List<T>> buffer(InterfaceC80854v<B> interfaceC80854v, int i14) {
        C7015b.m29942b(i14, "initialCapacity");
        return (AbstractC80849q<List<T>>) buffer(interfaceC80854v, C7014a.m29900e(i14));
    }

    public final <U, V> AbstractC80849q<AbstractC80849q<T>> window(InterfaceC80854v<U> interfaceC80854v, InterfaceC88525o<? super U, ? extends InterfaceC80854v<V>> interfaceC88525o) {
        return window(interfaceC80854v, interfaceC88525o, bufferSize());
    }

    public static <T1, T2, T3, T4, T5, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC88520j<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? extends R> interfaceC88520j) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC88520j, "zipper is null");
        return zipArray(C7014a.m29920y(interfaceC88520j), false, bufferSize(), interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5);
    }

    public final <B, U extends Collection<? super T>> AbstractC80849q<U> buffer(InterfaceC80854v<B> interfaceC80854v, InterfaceC88528r<U> interfaceC88528r) {
        Objects.requireNonNull(interfaceC80854v, "boundaryIndicator is null");
        Objects.requireNonNull(interfaceC88528r, "bufferSupplier is null");
        return C74134a.m233751p(new C38068n(this, interfaceC80854v, interfaceC88528r));
    }

    public final <U, V> AbstractC80849q<AbstractC80849q<T>> window(InterfaceC80854v<U> interfaceC80854v, InterfaceC88525o<? super U, ? extends InterfaceC80854v<V>> interfaceC88525o, int i14) {
        Objects.requireNonNull(interfaceC80854v, "openingIndicator is null");
        Objects.requireNonNull(interfaceC88525o, "closingIndicator is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233751p(new C38055k4(this, interfaceC80854v, interfaceC88525o, i14));
    }

    public final AbstractC65979a<T> replay(int i14) {
        C7015b.m29942b(i14, "bufferSize");
        return C38116v2.m114214d(this, i14, false);
    }

    public final AbstractC65979a<T> replay(int i14, boolean z14) {
        C7015b.m29942b(i14, "bufferSize");
        return C38116v2.m114214d(this, i14, z14);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC80849q<R> combineLatest(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC80854v<? extends T6> interfaceC80854v6, InterfaceC80854v<? extends T7> interfaceC80854v7, InterfaceC88522l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC88522l) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC80854v6, "source6 is null");
        Objects.requireNonNull(interfaceC80854v7, "source7 is null");
        Objects.requireNonNull(interfaceC88522l, "combiner is null");
        return combineLatestArray(new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5, interfaceC80854v6, interfaceC80854v7}, C7014a.m29890A(interfaceC88522l), bufferSize());
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15, T t16, T t17, T t18, T t19, T t24, T t25) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        Objects.requireNonNull(t16, "item3 is null");
        Objects.requireNonNull(t17, "item4 is null");
        Objects.requireNonNull(t18, "item5 is null");
        Objects.requireNonNull(t19, "item6 is null");
        Objects.requireNonNull(t24, "item7 is null");
        Objects.requireNonNull(t25, "item8 is null");
        return fromArray(t14, t15, t16, t17, t18, t19, t24, t25);
    }

    public final AbstractC65979a<T> replay(int i14, long j14, TimeUnit timeUnit) {
        return replay(i14, j14, timeUnit, C76443a.m239497a());
    }

    public final AbstractC65979a<T> replay(int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        C7015b.m29942b(i14, "bufferSize");
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C38116v2.m114215e(this, j14, timeUnit, abstractC80857y, i14, false);
    }

    public static <T1, T2, T3, T4, T5, T6, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC80854v<? extends T6> interfaceC80854v6, InterfaceC88521k<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? extends R> interfaceC88521k) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC80854v6, "source6 is null");
        Objects.requireNonNull(interfaceC88521k, "zipper is null");
        return zipArray(C7014a.m29921z(interfaceC88521k), false, bufferSize(), interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5, interfaceC80854v6);
    }

    public final AbstractC65979a<T> replay(int i14, long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        C7015b.m29942b(i14, "bufferSize");
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C38116v2.m114215e(this, j14, timeUnit, abstractC80857y, i14, z14);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC80849q<R> combineLatest(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC80854v<? extends T6> interfaceC80854v6, InterfaceC80854v<? extends T7> interfaceC80854v7, InterfaceC80854v<? extends T8> interfaceC80854v8, InterfaceC88523m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC88523m) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC80854v6, "source6 is null");
        Objects.requireNonNull(interfaceC80854v7, "source7 is null");
        Objects.requireNonNull(interfaceC80854v8, "source8 is null");
        Objects.requireNonNull(interfaceC88523m, "combiner is null");
        return combineLatestArray(new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5, interfaceC80854v6, interfaceC80854v7, interfaceC80854v8}, C7014a.m29891B(interfaceC88523m), bufferSize());
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15, T t16, T t17, T t18, T t19, T t24, T t25, T t26) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        Objects.requireNonNull(t16, "item3 is null");
        Objects.requireNonNull(t17, "item4 is null");
        Objects.requireNonNull(t18, "item5 is null");
        Objects.requireNonNull(t19, "item6 is null");
        Objects.requireNonNull(t24, "item7 is null");
        Objects.requireNonNull(t25, "item8 is null");
        Objects.requireNonNull(t26, "item9 is null");
        return fromArray(t14, t15, t16, t17, t18, t19, t24, t25, t26);
    }

    public final AbstractC65979a<T> replay(long j14, TimeUnit timeUnit) {
        return replay(j14, timeUnit, C76443a.m239497a());
    }

    public static <T1, T2, T3, T4, T5, T6, T7, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC80854v<? extends T6> interfaceC80854v6, InterfaceC80854v<? extends T7> interfaceC80854v7, InterfaceC88522l<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? extends R> interfaceC88522l) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC80854v6, "source6 is null");
        Objects.requireNonNull(interfaceC80854v7, "source7 is null");
        Objects.requireNonNull(interfaceC88522l, "zipper is null");
        return zipArray(C7014a.m29890A(interfaceC88522l), false, bufferSize(), interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5, interfaceC80854v6, interfaceC80854v7);
    }

    public final AbstractC65979a<T> replay(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C38116v2.m114216f(this, j14, timeUnit, abstractC80857y, false);
    }

    public final AbstractC65979a<T> replay(long j14, TimeUnit timeUnit, AbstractC80857y abstractC80857y, boolean z14) {
        Objects.requireNonNull(timeUnit, "unit is null");
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C38116v2.m114216f(this, j14, timeUnit, abstractC80857y, z14);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC80849q<R> combineLatest(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC80854v<? extends T6> interfaceC80854v6, InterfaceC80854v<? extends T7> interfaceC80854v7, InterfaceC80854v<? extends T8> interfaceC80854v8, InterfaceC80854v<? extends T9> interfaceC80854v9, InterfaceC88524n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC88524n) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC80854v6, "source6 is null");
        Objects.requireNonNull(interfaceC80854v7, "source7 is null");
        Objects.requireNonNull(interfaceC80854v8, "source8 is null");
        Objects.requireNonNull(interfaceC80854v9, "source9 is null");
        Objects.requireNonNull(interfaceC88524n, "combiner is null");
        return combineLatestArray(new InterfaceC80854v[]{interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5, interfaceC80854v6, interfaceC80854v7, interfaceC80854v8, interfaceC80854v9}, C7014a.m29892C(interfaceC88524n), bufferSize());
    }

    public static <T> AbstractC80849q<T> just(T t14, T t15, T t16, T t17, T t18, T t19, T t24, T t25, T t26, T t27) {
        Objects.requireNonNull(t14, "item1 is null");
        Objects.requireNonNull(t15, "item2 is null");
        Objects.requireNonNull(t16, "item3 is null");
        Objects.requireNonNull(t17, "item4 is null");
        Objects.requireNonNull(t18, "item5 is null");
        Objects.requireNonNull(t19, "item6 is null");
        Objects.requireNonNull(t24, "item7 is null");
        Objects.requireNonNull(t25, "item8 is null");
        Objects.requireNonNull(t26, "item9 is null");
        Objects.requireNonNull(t27, "item10 is null");
        return fromArray(t14, t15, t16, t17, t18, t19, t24, t25, t26, t27);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC80854v<? extends T6> interfaceC80854v6, InterfaceC80854v<? extends T7> interfaceC80854v7, InterfaceC80854v<? extends T8> interfaceC80854v8, InterfaceC88523m<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? extends R> interfaceC88523m) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC80854v6, "source6 is null");
        Objects.requireNonNull(interfaceC80854v7, "source7 is null");
        Objects.requireNonNull(interfaceC80854v8, "source8 is null");
        Objects.requireNonNull(interfaceC88523m, "zipper is null");
        return zipArray(C7014a.m29891B(interfaceC88523m), false, bufferSize(), interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5, interfaceC80854v6, interfaceC80854v7, interfaceC80854v8);
    }

    public static <T1, T2, T3, T4, T5, T6, T7, T8, T9, R> AbstractC80849q<R> zip(InterfaceC80854v<? extends T1> interfaceC80854v, InterfaceC80854v<? extends T2> interfaceC80854v2, InterfaceC80854v<? extends T3> interfaceC80854v3, InterfaceC80854v<? extends T4> interfaceC80854v4, InterfaceC80854v<? extends T5> interfaceC80854v5, InterfaceC80854v<? extends T6> interfaceC80854v6, InterfaceC80854v<? extends T7> interfaceC80854v7, InterfaceC80854v<? extends T8> interfaceC80854v8, InterfaceC80854v<? extends T9> interfaceC80854v9, InterfaceC88524n<? super T1, ? super T2, ? super T3, ? super T4, ? super T5, ? super T6, ? super T7, ? super T8, ? super T9, ? extends R> interfaceC88524n) {
        Objects.requireNonNull(interfaceC80854v, "source1 is null");
        Objects.requireNonNull(interfaceC80854v2, "source2 is null");
        Objects.requireNonNull(interfaceC80854v3, "source3 is null");
        Objects.requireNonNull(interfaceC80854v4, "source4 is null");
        Objects.requireNonNull(interfaceC80854v5, "source5 is null");
        Objects.requireNonNull(interfaceC80854v6, "source6 is null");
        Objects.requireNonNull(interfaceC80854v7, "source7 is null");
        Objects.requireNonNull(interfaceC80854v8, "source8 is null");
        Objects.requireNonNull(interfaceC80854v9, "source9 is null");
        Objects.requireNonNull(interfaceC88524n, "zipper is null");
        return zipArray(C7014a.m29892C(interfaceC88524n), false, bufferSize(), interfaceC80854v, interfaceC80854v2, interfaceC80854v3, interfaceC80854v4, interfaceC80854v5, interfaceC80854v6, interfaceC80854v7, interfaceC80854v8, interfaceC80854v9);
    }
}
