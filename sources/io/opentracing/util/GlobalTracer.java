package io.opentracing.util;

import fs3.InterfaceC27988c;
import fs3.InterfaceC27989d;
import gs3.C30638h;
import hs3.InterfaceC32968a;
import java.util.concurrent.Callable;

/* loaded from: classes11.dex */
public final class GlobalTracer implements InterfaceC27989d {

    /* renamed from: d */
    public static final GlobalTracer f134171d = new GlobalTracer();

    /* renamed from: e */
    public static volatile InterfaceC27989d f134172e = C30638h.m91472a();

    /* renamed from: f */
    public static volatile boolean f134173f = false;

    /* renamed from: io.opentracing.util.GlobalTracer$a */
    public static class CallableC35166a implements Callable<InterfaceC27989d> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC27989d f134174d;

        public CallableC35166a(InterfaceC27989d interfaceC27989d) {
            this.f134174d = interfaceC27989d;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InterfaceC27989d call() {
            return this.f134174d;
        }
    }

    /* renamed from: a */
    public static InterfaceC27989d m105270a() {
        return f134171d;
    }

    /* renamed from: b */
    public static synchronized boolean m105271b(InterfaceC27989d interfaceC27989d) {
        m105273d(interfaceC27989d, "Cannot register GlobalTracer. Tracer is null");
        return m105272c(new CallableC35166a(interfaceC27989d));
    }

    /* renamed from: c */
    public static synchronized boolean m105272c(Callable<InterfaceC27989d> callable) {
        m105273d(callable, "Cannot register GlobalTracer from provider <null>.");
        if (!isRegistered()) {
            try {
                try {
                    InterfaceC27989d interfaceC27989d = (InterfaceC27989d) m105273d(callable.call(), "Cannot register GlobalTracer <null>.");
                    if (!(interfaceC27989d instanceof GlobalTracer)) {
                        f134172e = interfaceC27989d;
                        f134173f = true;
                        return true;
                    }
                } catch (Exception e14) {
                    throw new IllegalStateException("Exception obtaining tracer from provider: " + e14.getMessage(), e14);
                }
            } catch (RuntimeException e15) {
                throw e15;
            }
        }
        return false;
    }

    /* renamed from: d */
    public static <T> T m105273d(T t14, String str) {
        if (t14 != null) {
            return t14;
        }
        throw new NullPointerException(str);
    }

    public static boolean isRegistered() {
        return f134173f;
    }

    @Override // fs3.InterfaceC27989d
    /* renamed from: N */
    public <C> InterfaceC27988c mo83373N(InterfaceC32968a<C> interfaceC32968a, C c14) {
        return f134172e.mo83373N(interfaceC32968a, c14);
    }

    @Override // fs3.InterfaceC27989d
    /* renamed from: O0 */
    public <C> void mo83374O0(InterfaceC27988c interfaceC27988c, InterfaceC32968a<C> interfaceC32968a, C c14) {
        f134172e.mo83374O0(interfaceC27988c, interfaceC32968a, c14);
    }

    @Override // fs3.InterfaceC27989d, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        f134172e.close();
    }

    @Override // fs3.InterfaceC27989d
    /* renamed from: k */
    public InterfaceC27989d.a mo28643k(String str) {
        return f134172e.mo28643k(str);
    }

    public String toString() {
        return GlobalTracer.class.getSimpleName() + '{' + f134172e + '}';
    }
}
