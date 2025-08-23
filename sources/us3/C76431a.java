package us3;

import java.util.concurrent.Callable;
import ws3.AbstractC80857y;
import ys3.C86095a;
import zs3.InterfaceC88525o;

/* compiled from: RxAndroidPlugins.java */
/* renamed from: us3.a */
/* loaded from: classes11.dex */
public final class C76431a {

    /* renamed from: a */
    public static volatile InterfaceC88525o<Callable<AbstractC80857y>, AbstractC80857y> f309972a;

    /* renamed from: b */
    public static volatile InterfaceC88525o<AbstractC80857y, AbstractC80857y> f309973b;

    /* renamed from: a */
    public static <T, R> R m239472a(InterfaceC88525o<T, R> interfaceC88525o, T t14) {
        try {
            return interfaceC88525o.apply(t14);
        } catch (Throwable th4) {
            throw C86095a.m270325a(th4);
        }
    }

    /* renamed from: b */
    public static AbstractC80857y m239473b(InterfaceC88525o<Callable<AbstractC80857y>, AbstractC80857y> interfaceC88525o, Callable<AbstractC80857y> callable) {
        AbstractC80857y abstractC80857y = (AbstractC80857y) m239472a(interfaceC88525o, callable);
        if (abstractC80857y != null) {
            return abstractC80857y;
        }
        throw new NullPointerException("Scheduler Callable returned null");
    }

    /* renamed from: c */
    public static AbstractC80857y m239474c(Callable<AbstractC80857y> callable) {
        try {
            AbstractC80857y abstractC80857yCall = callable.call();
            if (abstractC80857yCall != null) {
                return abstractC80857yCall;
            }
            throw new NullPointerException("Scheduler Callable returned null");
        } catch (Throwable th4) {
            throw C86095a.m270325a(th4);
        }
    }

    /* renamed from: d */
    public static AbstractC80857y m239475d(Callable<AbstractC80857y> callable) {
        if (callable == null) {
            throw new NullPointerException("scheduler == null");
        }
        InterfaceC88525o<Callable<AbstractC80857y>, AbstractC80857y> interfaceC88525o = f309972a;
        return interfaceC88525o == null ? m239474c(callable) : m239473b(interfaceC88525o, callable);
    }

    /* renamed from: e */
    public static AbstractC80857y m239476e(AbstractC80857y abstractC80857y) {
        if (abstractC80857y == null) {
            throw new NullPointerException("scheduler == null");
        }
        InterfaceC88525o<AbstractC80857y, AbstractC80857y> interfaceC88525o = f309973b;
        return interfaceC88525o == null ? abstractC80857y : (AbstractC80857y) m239472a(interfaceC88525o, abstractC80857y);
    }
}
