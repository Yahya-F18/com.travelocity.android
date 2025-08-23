package wk3;

import android.content.Context;
import java.util.concurrent.Executor;
import qk3.InterfaceC62593e;
import rk3.InterfaceC65660b;
import xk3.InterfaceC83157c;
import xk3.InterfaceC83159d;
import xt3.InterfaceC83974a;
import yk3.InterfaceC85694a;
import zk3.InterfaceC87970a;

/* compiled from: Uploader_Factory.java */
/* renamed from: wk3.s */
/* loaded from: classes10.dex */
public final class C80015s implements InterfaceC65660b<C80014r> {

    /* renamed from: a */
    public final InterfaceC83974a<Context> f330162a;

    /* renamed from: b */
    public final InterfaceC83974a<InterfaceC62593e> f330163b;

    /* renamed from: c */
    public final InterfaceC83974a<InterfaceC83159d> f330164c;

    /* renamed from: d */
    public final InterfaceC83974a<InterfaceC80020x> f330165d;

    /* renamed from: e */
    public final InterfaceC83974a<Executor> f330166e;

    /* renamed from: f */
    public final InterfaceC83974a<InterfaceC85694a> f330167f;

    /* renamed from: g */
    public final InterfaceC83974a<InterfaceC87970a> f330168g;

    /* renamed from: h */
    public final InterfaceC83974a<InterfaceC87970a> f330169h;

    /* renamed from: i */
    public final InterfaceC83974a<InterfaceC83157c> f330170i;

    public C80015s(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC62593e> interfaceC83974a2, InterfaceC83974a<InterfaceC83159d> interfaceC83974a3, InterfaceC83974a<InterfaceC80020x> interfaceC83974a4, InterfaceC83974a<Executor> interfaceC83974a5, InterfaceC83974a<InterfaceC85694a> interfaceC83974a6, InterfaceC83974a<InterfaceC87970a> interfaceC83974a7, InterfaceC83974a<InterfaceC87970a> interfaceC83974a8, InterfaceC83974a<InterfaceC83157c> interfaceC83974a9) {
        this.f330162a = interfaceC83974a;
        this.f330163b = interfaceC83974a2;
        this.f330164c = interfaceC83974a3;
        this.f330165d = interfaceC83974a4;
        this.f330166e = interfaceC83974a5;
        this.f330167f = interfaceC83974a6;
        this.f330168g = interfaceC83974a7;
        this.f330169h = interfaceC83974a8;
        this.f330170i = interfaceC83974a9;
    }

    /* renamed from: a */
    public static C80015s m252379a(InterfaceC83974a<Context> interfaceC83974a, InterfaceC83974a<InterfaceC62593e> interfaceC83974a2, InterfaceC83974a<InterfaceC83159d> interfaceC83974a3, InterfaceC83974a<InterfaceC80020x> interfaceC83974a4, InterfaceC83974a<Executor> interfaceC83974a5, InterfaceC83974a<InterfaceC85694a> interfaceC83974a6, InterfaceC83974a<InterfaceC87970a> interfaceC83974a7, InterfaceC83974a<InterfaceC87970a> interfaceC83974a8, InterfaceC83974a<InterfaceC83157c> interfaceC83974a9) {
        return new C80015s(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9);
    }

    /* renamed from: c */
    public static C80014r m252380c(Context context, InterfaceC62593e interfaceC62593e, InterfaceC83159d interfaceC83159d, InterfaceC80020x interfaceC80020x, Executor executor, InterfaceC85694a interfaceC85694a, InterfaceC87970a interfaceC87970a, InterfaceC87970a interfaceC87970a2, InterfaceC83157c interfaceC83157c) {
        return new C80014r(context, interfaceC62593e, interfaceC83159d, interfaceC80020x, executor, interfaceC85694a, interfaceC87970a, interfaceC87970a2, interfaceC83157c);
    }

    @Override // xt3.InterfaceC83974a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C80014r get() {
        return m252380c(this.f330162a.get(), this.f330163b.get(), this.f330164c.get(), this.f330165d.get(), this.f330166e.get(), this.f330167f.get(), this.f330168g.get(), this.f330169h.get(), this.f330170i.get());
    }
}
