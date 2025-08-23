package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import gn3.InterfaceC30411a;
import gn3.InterfaceC30412b;
import gn3.InterfaceC30413c;
import gn3.InterfaceC30414d;
import go3.InterfaceC30523b;
import hn3.C32499a0;
import hn3.C32502c;
import hn3.C32519t;
import hn3.InterfaceC32503d;
import hn3.InterfaceC32506g;
import in3.ScheduledExecutorServiceC35050o;
import in3.ThreadFactoryC35037b;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes10.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* renamed from: a */
    public static final C32519t<ScheduledExecutorService> f63830a = new C32519t<>(new InterfaceC30523b() { // from class: in3.q
        @Override // go3.InterfaceC30523b
        public final Object get() {
            return ExecutorsRegistrar.m53307m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.m53305k("Firebase Background", 10, ExecutorsRegistrar.m53303i())));
        }
    });

    /* renamed from: b */
    public static final C32519t<ScheduledExecutorService> f63831b = new C32519t<>(new InterfaceC30523b() { // from class: in3.r
        @Override // go3.InterfaceC30523b
        public final Object get() {
            return ExecutorsRegistrar.m53307m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.m53305k("Firebase Lite", 0, ExecutorsRegistrar.m53306l())));
        }
    });

    /* renamed from: c */
    public static final C32519t<ScheduledExecutorService> f63832c = new C32519t<>(new InterfaceC30523b() { // from class: in3.s
        @Override // go3.InterfaceC30523b
        public final Object get() {
            return ExecutorsRegistrar.m53307m(Executors.newCachedThreadPool(ExecutorsRegistrar.m53304j("Firebase Blocking", 11)));
        }
    });

    /* renamed from: d */
    public static final C32519t<ScheduledExecutorService> f63833d = new C32519t<>(new InterfaceC30523b() { // from class: in3.t
        @Override // go3.InterfaceC30523b
        public final Object get() {
            return Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.m53304j("Firebase Scheduler", 0));
        }
    });

    /* renamed from: i */
    public static StrictMode.ThreadPolicy m53303i() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return builderDetectNetwork.penaltyLog().build();
    }

    /* renamed from: j */
    public static ThreadFactory m53304j(String str, int i14) {
        return new ThreadFactoryC35037b(str, i14, null);
    }

    /* renamed from: k */
    public static ThreadFactory m53305k(String str, int i14, StrictMode.ThreadPolicy threadPolicy) {
        return new ThreadFactoryC35037b(str, i14, threadPolicy);
    }

    /* renamed from: l */
    public static StrictMode.ThreadPolicy m53306l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* renamed from: m */
    public static ScheduledExecutorService m53307m(ExecutorService executorService) {
        return new ScheduledExecutorServiceC35050o(executorService, f63833d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C32502c<?>> getComponents() {
        return Arrays.asList(C32502c.m96208d(C32499a0.m96195a(InterfaceC30411a.class, ScheduledExecutorService.class), C32499a0.m96195a(InterfaceC30411a.class, ExecutorService.class), C32499a0.m96195a(InterfaceC30411a.class, Executor.class)).m96228f(new InterfaceC32506g() { // from class: in3.u
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return ExecutorsRegistrar.f63830a.get();
            }
        }).m96226d(), C32502c.m96208d(C32499a0.m96195a(InterfaceC30412b.class, ScheduledExecutorService.class), C32499a0.m96195a(InterfaceC30412b.class, ExecutorService.class), C32499a0.m96195a(InterfaceC30412b.class, Executor.class)).m96228f(new InterfaceC32506g() { // from class: in3.v
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return ExecutorsRegistrar.f63832c.get();
            }
        }).m96226d(), C32502c.m96208d(C32499a0.m96195a(InterfaceC30413c.class, ScheduledExecutorService.class), C32499a0.m96195a(InterfaceC30413c.class, ExecutorService.class), C32499a0.m96195a(InterfaceC30413c.class, Executor.class)).m96228f(new InterfaceC32506g() { // from class: in3.w
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return ExecutorsRegistrar.f63831b.get();
            }
        }).m96226d(), C32502c.m96207c(C32499a0.m96195a(InterfaceC30414d.class, Executor.class)).m96228f(new InterfaceC32506g() { // from class: in3.x
            @Override // hn3.InterfaceC32506g
            /* renamed from: a */
            public final Object mo34350a(InterfaceC32503d interfaceC32503d) {
                return EnumC35036a0.INSTANCE;
            }
        }).m96226d());
    }
}
