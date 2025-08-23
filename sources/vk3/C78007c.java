package vk3;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import mk3.InterfaceC52418k;
import pk3.AbstractC60505i;
import pk3.AbstractC60512p;
import pk3.C60517u;
import qk3.InterfaceC62593e;
import qk3.InterfaceC62601m;
import wk3.InterfaceC80020x;
import xk3.InterfaceC83159d;
import yk3.InterfaceC85694a;

/* compiled from: DefaultScheduler.java */
/* renamed from: vk3.c */
/* loaded from: classes10.dex */
public class C78007c implements InterfaceC78009e {

    /* renamed from: f */
    public static final Logger f319419f = Logger.getLogger(C60517u.class.getName());

    /* renamed from: a */
    public final InterfaceC80020x f319420a;

    /* renamed from: b */
    public final Executor f319421b;

    /* renamed from: c */
    public final InterfaceC62593e f319422c;

    /* renamed from: d */
    public final InterfaceC83159d f319423d;

    /* renamed from: e */
    public final InterfaceC85694a f319424e;

    public C78007c(Executor executor, InterfaceC62593e interfaceC62593e, InterfaceC80020x interfaceC80020x, InterfaceC83159d interfaceC83159d, InterfaceC85694a interfaceC85694a) {
        this.f319421b = executor;
        this.f319422c = interfaceC62593e;
        this.f319420a = interfaceC80020x;
        this.f319423d = interfaceC83159d;
        this.f319424e = interfaceC85694a;
    }

    /* renamed from: b */
    public static /* synthetic */ Object m245155b(C78007c c78007c, AbstractC60512p abstractC60512p, AbstractC60505i abstractC60505i) {
        c78007c.f319423d.mo262446V(abstractC60512p, abstractC60505i);
        c78007c.f319420a.mo252351b(abstractC60512p, 1);
        return null;
    }

    /* renamed from: c */
    public static /* synthetic */ void m245156c(final C78007c c78007c, final AbstractC60512p abstractC60512p, InterfaceC52418k interfaceC52418k, AbstractC60505i abstractC60505i) {
        c78007c.getClass();
        try {
            InterfaceC62601m interfaceC62601m = c78007c.f319422c.get(abstractC60512p.mo189020b());
            if (interfaceC62601m == null) {
                String str = String.format("Transport backend '%s' is not registered", abstractC60512p.mo189020b());
                f319419f.warning(str);
                interfaceC52418k.mo164868a(new IllegalArgumentException(str));
            } else {
                final AbstractC60505i abstractC60505iMo172500a = interfaceC62601m.mo172500a(abstractC60505i);
                c78007c.f319424e.mo262511d(new InterfaceC85694a.a() { // from class: vk3.b
                    @Override // yk3.InterfaceC85694a.a
                    public final Object execute() {
                        return C78007c.m245155b(this.f319416a, abstractC60512p, abstractC60505iMo172500a);
                    }
                });
                interfaceC52418k.mo164868a(null);
            }
        } catch (Exception e14) {
            f319419f.warning("Error scheduling event " + e14.getMessage());
            interfaceC52418k.mo164868a(e14);
        }
    }

    @Override // vk3.InterfaceC78009e
    /* renamed from: a */
    public void mo245157a(final AbstractC60512p abstractC60512p, final AbstractC60505i abstractC60505i, final InterfaceC52418k interfaceC52418k) {
        this.f319421b.execute(new Runnable() { // from class: vk3.a
            @Override // java.lang.Runnable
            public final void run() {
                C78007c.m245156c(this.f319412d, abstractC60512p, interfaceC52418k, abstractC60505i);
            }
        });
    }
}
