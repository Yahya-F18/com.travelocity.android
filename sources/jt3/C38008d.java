package jt3;

import io.reactivex.rxjava3.observers.AbstractC35178b;
import java.util.Iterator;
import java.util.NoSuchElementException;
import pt3.C60986j;
import pt3.EnumC60989m;
import ws3.InterfaceC80854v;

/* compiled from: BlockingObservableMostRecent.java */
/* renamed from: jt3.d */
/* loaded from: classes11.dex */
public final class C38008d<T> implements Iterable<T> {

    /* renamed from: d */
    public final InterfaceC80854v<T> f146354d;

    /* renamed from: e */
    public final T f146355e;

    /* compiled from: BlockingObservableMostRecent.java */
    /* renamed from: jt3.d$a */
    public static final class a<T> extends AbstractC35178b<T> {

        /* renamed from: e */
        public volatile Object f146356e;

        /* compiled from: BlockingObservableMostRecent.java */
        /* renamed from: jt3.d$a$a, reason: collision with other inner class name */
        public final class C89854a implements Iterator<T> {

            /* renamed from: d */
            public Object f146357d;

            public C89854a() {
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                this.f146357d = a.this.f146356e;
                return !EnumC60989m.m190475r(r0);
            }

            @Override // java.util.Iterator
            public T next() {
                try {
                    if (this.f146357d == null) {
                        this.f146357d = a.this.f146356e;
                    }
                    if (EnumC60989m.m190475r(this.f146357d)) {
                        throw new NoSuchElementException();
                    }
                    if (EnumC60989m.m190476s(this.f146357d)) {
                        throw C60986j.m190459g(EnumC60989m.m190473p(this.f146357d));
                    }
                    T t14 = (T) EnumC60989m.m190474q(this.f146357d);
                    this.f146357d = null;
                    return t14;
                } catch (Throwable th4) {
                    this.f146357d = null;
                    throw th4;
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }

        public a(T t14) {
            this.f146356e = EnumC60989m.m190477t(t14);
        }

        /* renamed from: b */
        public a<T>.C89854a m114016b() {
            return new C89854a();
        }

        @Override // ws3.InterfaceC80856x
        public void onComplete() {
            this.f146356e = EnumC60989m.m190470i();
        }

        @Override // ws3.InterfaceC80856x
        public void onError(Throwable th4) {
            this.f146356e = EnumC60989m.m190472m(th4);
        }

        @Override // ws3.InterfaceC80856x
        public void onNext(T t14) {
            this.f146356e = EnumC60989m.m190477t(t14);
        }
    }

    public C38008d(InterfaceC80854v<T> interfaceC80854v, T t14) {
        this.f146354d = interfaceC80854v;
        this.f146355e = t14;
    }

    @Override // java.lang.Iterable
    public Iterator<T> iterator() {
        a aVar = new a(this.f146355e);
        this.f146354d.subscribe(aVar);
        return aVar.m114016b();
    }
}
