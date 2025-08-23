package jt3;

import bt3.C7014a;
import et3.C25668i;
import et3.C25678s;
import java.util.Objects;
import java.util.concurrent.LinkedBlockingQueue;
import pt3.C60981e;
import pt3.C60982f;
import pt3.C60986j;
import pt3.EnumC60989m;
import ws3.InterfaceC80854v;
import ws3.InterfaceC80856x;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88517g;

/* compiled from: ObservableBlockingSubscribe.java */
/* renamed from: jt3.k */
/* loaded from: classes11.dex */
public final class C38050k {
    /* renamed from: a */
    public static <T> void m114056a(InterfaceC80854v<? extends T> interfaceC80854v) {
        C60982f c60982f = new C60982f();
        C25678s c25678s = new C25678s(C7014a.m29902g(), c60982f, c60982f, C7014a.m29902g());
        interfaceC80854v.subscribe(c25678s);
        C60981e.m190445a(c60982f, c25678s);
        Throwable th4 = c60982f.f242636d;
        if (th4 != null) {
            throw C60986j.m190459g(th4);
        }
    }

    /* renamed from: b */
    public static <T> void m114057b(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC80856x<? super T> interfaceC80856x) {
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        C25668i c25668i = new C25668i(linkedBlockingQueue);
        interfaceC80856x.onSubscribe(c25668i);
        interfaceC80854v.subscribe(c25668i);
        while (!c25668i.isDisposed()) {
            Object objPoll = linkedBlockingQueue.poll();
            if (objPoll == null) {
                try {
                    objPoll = linkedBlockingQueue.take();
                } catch (InterruptedException e14) {
                    c25668i.dispose();
                    interfaceC80856x.onError(e14);
                    return;
                }
            }
            if (c25668i.isDisposed() || objPoll == C25668i.f92774e || EnumC60989m.m190469b(objPoll, interfaceC80856x)) {
                return;
            }
        }
    }

    /* renamed from: c */
    public static <T> void m114058c(InterfaceC80854v<? extends T> interfaceC80854v, InterfaceC88517g<? super T> interfaceC88517g, InterfaceC88517g<? super Throwable> interfaceC88517g2, InterfaceC88511a interfaceC88511a) {
        Objects.requireNonNull(interfaceC88517g, "onNext is null");
        Objects.requireNonNull(interfaceC88517g2, "onError is null");
        Objects.requireNonNull(interfaceC88511a, "onComplete is null");
        m114057b(interfaceC80854v, new C25678s(interfaceC88517g, interfaceC88517g2, interfaceC88511a, C7014a.m29902g()));
    }
}
