package p634u7;

import androidx.annotation.NonNull;
import androidx.room.AbstractC4758x;
import androidx.room.C4750q;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import ut3.C76443a;
import ws3.AbstractC80838f;
import ws3.AbstractC80842j;
import ws3.AbstractC80857y;
import ws3.EnumC80831a;
import ws3.InterfaceC80839g;
import ws3.InterfaceC80840h;
import ws3.InterfaceC80844l;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88511a;
import zs3.InterfaceC88525o;

/* compiled from: RxRoom.java */
/* renamed from: u7.d */
/* loaded from: classes12.dex */
public final class C74909d {

    /* renamed from: a */
    @NonNull
    public static final Object f302872a = new Object();

    /* compiled from: RxRoom.java */
    /* renamed from: u7.d$a */
    public class a extends C4750q.c {

        /* renamed from: b */
        public final /* synthetic */ InterfaceC80839g f302873b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String[] strArr, InterfaceC80839g interfaceC80839g) {
            super(strArr);
            this.f302873b = interfaceC80839g;
        }

        @Override // androidx.room.C4750q.c
        /* renamed from: c */
        public void mo22713c(@NonNull Set<String> set) {
            if (this.f302873b.isCancelled()) {
                return;
            }
            this.f302873b.onNext(C74909d.f302872a);
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m235237a(String[] strArr, final AbstractC4758x abstractC4758x, InterfaceC80839g interfaceC80839g) {
        final a aVar = new a(strArr, interfaceC80839g);
        if (!interfaceC80839g.isCancelled()) {
            abstractC4758x.getInvalidationTracker().m22745c(aVar);
            interfaceC80839g.mo91544c(InterfaceC83962c.m264286l(new InterfaceC88511a() { // from class: u7.c
                @Override // zs3.InterfaceC88511a
                public final void run() {
                    abstractC4758x.getInvalidationTracker().m22758p(aVar);
                }
            }));
        }
        if (interfaceC80839g.isCancelled()) {
            return;
        }
        interfaceC80839g.onNext(f302872a);
    }

    @NonNull
    /* renamed from: d */
    public static <T> AbstractC80838f<T> m235240d(@NonNull AbstractC4758x abstractC4758x, boolean z14, @NonNull String[] strArr, @NonNull Callable<T> callable) {
        AbstractC80857y abstractC80857yM239498b = C76443a.m239498b(m235242f(abstractC4758x, z14));
        final AbstractC80842j abstractC80842jM255811d = AbstractC80842j.m255811d(callable);
        return (AbstractC80838f<T>) m235241e(abstractC4758x, strArr).m255807r(abstractC80857yM239498b).m255810u(abstractC80857yM239498b).m255798h(abstractC80857yM239498b).m255795d(new InterfaceC88525o() { // from class: u7.a
            @Override // zs3.InterfaceC88525o
            public final Object apply(Object obj) {
                return C74909d.m235239c(abstractC80842jM255811d, obj);
            }
        });
    }

    @NonNull
    /* renamed from: e */
    public static AbstractC80838f<Object> m235241e(@NonNull final AbstractC4758x abstractC4758x, @NonNull final String... strArr) {
        return AbstractC80838f.m255793c(new InterfaceC80840h() { // from class: u7.b
            @Override // ws3.InterfaceC80840h
            /* renamed from: a */
            public final void mo235236a(InterfaceC80839g interfaceC80839g) {
                C74909d.m235237a(strArr, abstractC4758x, interfaceC80839g);
            }
        }, EnumC80831a.LATEST);
    }

    /* renamed from: f */
    public static Executor m235242f(@NonNull AbstractC4758x abstractC4758x, boolean z14) {
        return z14 ? abstractC4758x.getTransactionExecutor() : abstractC4758x.getQueryExecutor();
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC80844l m235239c(AbstractC80842j abstractC80842j, Object obj) {
        return abstractC80842j;
    }
}
