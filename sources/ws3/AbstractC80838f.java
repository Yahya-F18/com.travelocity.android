package ws3;

import bt3.C7014a;
import bt3.C7015b;
import gt3.C30670c;
import gt3.C30671d;
import gt3.C30673f;
import gt3.C30675h;
import gt3.C30676i;
import gt3.C30677j;
import gt3.C30678k;
import gt3.C30680m;
import gt3.C30681n;
import gt3.C30682o;
import gt3.EnumC30674g;
import java.util.Objects;
import jt3.C38034h1;
import nt3.C56030c;
import nt3.C56031d;
import rx3.InterfaceC66730a;
import rx3.InterfaceC66731b;
import tt3.C74134a;
import xs3.InterfaceC83962c;
import ys3.C86095a;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: Flowable.java */
/* renamed from: ws3.f */
/* loaded from: classes11.dex */
public abstract class AbstractC80838f<T> implements InterfaceC66730a<T> {

    /* renamed from: d */
    public static final int f334014d = Math.max(1, Integer.getInteger("rx3.buffer-size", 128).intValue());

    /* renamed from: b */
    public static int m255792b() {
        return f334014d;
    }

    /* renamed from: c */
    public static <T> AbstractC80838f<T> m255793c(InterfaceC80840h<T> interfaceC80840h, EnumC80831a enumC80831a) {
        Objects.requireNonNull(interfaceC80840h, "source is null");
        Objects.requireNonNull(enumC80831a, "mode is null");
        return C74134a.m233749n(new C30670c(interfaceC80840h, enumC80831a));
    }

    /* renamed from: f */
    public static <T> AbstractC80838f<T> m255794f(InterfaceC66730a<? extends T> interfaceC66730a) {
        if (interfaceC66730a instanceof AbstractC80838f) {
            return C74134a.m233749n((AbstractC80838f) interfaceC66730a);
        }
        Objects.requireNonNull(interfaceC66730a, "publisher is null");
        return C74134a.m233749n(new C30673f(interfaceC66730a));
    }

    @Override // rx3.InterfaceC66730a
    /* renamed from: a */
    public final void mo76686a(InterfaceC66731b<? super T> interfaceC66731b) {
        if (interfaceC66731b instanceof InterfaceC80841i) {
            m255806p((InterfaceC80841i) interfaceC66731b);
        } else {
            Objects.requireNonNull(interfaceC66731b, "subscriber is null");
            m255806p(new C56031d(interfaceC66731b));
        }
    }

    /* renamed from: d */
    public final <R> AbstractC80838f<R> m255795d(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o) {
        return m255796e(interfaceC88525o, false, Integer.MAX_VALUE);
    }

    /* renamed from: e */
    public final <R> AbstractC80838f<R> m255796e(InterfaceC88525o<? super T, ? extends InterfaceC80844l<? extends R>> interfaceC88525o, boolean z14, int i14) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        C7015b.m29942b(i14, "maxConcurrency");
        return C74134a.m233749n(new C30671d(this, interfaceC88525o, z14, i14));
    }

    /* renamed from: g */
    public final <R> AbstractC80838f<R> m255797g(InterfaceC88525o<? super T, ? extends R> interfaceC88525o) {
        Objects.requireNonNull(interfaceC88525o, "mapper is null");
        return C74134a.m233749n(new C30675h(this, interfaceC88525o));
    }

    /* renamed from: h */
    public final AbstractC80838f<T> m255798h(AbstractC80857y abstractC80857y) {
        return m255799i(abstractC80857y, false, m255792b());
    }

    /* renamed from: i */
    public final AbstractC80838f<T> m255799i(AbstractC80857y abstractC80857y, boolean z14, int i14) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        C7015b.m29942b(i14, "bufferSize");
        return C74134a.m233749n(new C30676i(this, abstractC80857y, z14, i14));
    }

    /* renamed from: j */
    public final AbstractC80838f<T> m255800j() {
        return m255801k(m255792b(), false, true);
    }

    /* renamed from: k */
    public final AbstractC80838f<T> m255801k(int i14, boolean z14, boolean z15) {
        C7015b.m29942b(i14, "capacity");
        return C74134a.m233749n(new C30677j(this, i14, z15, z14, C7014a.f36614c));
    }

    /* renamed from: l */
    public final AbstractC80838f<T> m255802l() {
        return C74134a.m233749n(new C30678k(this));
    }

    /* renamed from: m */
    public final AbstractC80838f<T> m255803m() {
        return C74134a.m233749n(new C30680m(this));
    }

    /* renamed from: n */
    public final InterfaceC83962c m255804n(InterfaceC88517g<? super T> interfaceC88517g) {
        return m255805o(interfaceC88517g, C7014a.f36617f, C7014a.f36614c);
    }

    /* renamed from: o */
    public final InterfaceC83962c m255805o(InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88517g, "onNext is null");
        Objects.requireNonNull(interfaceC88517g2, "onError is null");
        Objects.requireNonNull(interfaceC88511a, "onComplete is null");
        C56030c c56030c = new C56030c(interfaceC88517g, interfaceC88517g2, interfaceC88511a, EnumC30674g.INSTANCE);
        m255806p(c56030c);
        return c56030c;
    }

    /* renamed from: p */
    public final void m255806p(InterfaceC80841i<? super T> interfaceC80841i) {
        Objects.requireNonNull(interfaceC80841i, "subscriber is null");
        try {
            InterfaceC66731b<? super T> interfaceC66731bM233759x = C74134a.m233759x(this, interfaceC80841i);
            Objects.requireNonNull(interfaceC66731bM233759x, "The RxJavaPlugins.onSubscribe hook returned a null FlowableSubscriber. Please check the handler provided to RxJavaPlugins.setOnFlowableSubscribe for invalid null returns. Further reading: https://github.com/ReactiveX/RxJava/wiki/Plugins");
            mo91543q(interfaceC66731bM233759x);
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

    /* renamed from: q */
    public abstract void mo91543q(InterfaceC66731b<? super T> interfaceC66731b);

    /* renamed from: r */
    public final AbstractC80838f<T> m255807r(AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return m255808s(abstractC80857y, !(this instanceof C30670c));
    }

    /* renamed from: s */
    public final AbstractC80838f<T> m255808s(AbstractC80857y abstractC80857y, boolean z14) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233749n(new C30681n(this, abstractC80857y, z14));
    }

    /* renamed from: t */
    public final AbstractC80849q<T> m255809t() {
        return C74134a.m233751p(new C38034h1(this));
    }

    /* renamed from: u */
    public final AbstractC80838f<T> m255810u(AbstractC80857y abstractC80857y) {
        Objects.requireNonNull(abstractC80857y, "scheduler is null");
        return C74134a.m233749n(new C30682o(this, abstractC80857y));
    }
}
