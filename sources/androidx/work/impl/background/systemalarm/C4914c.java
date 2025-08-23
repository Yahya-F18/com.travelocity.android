package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.InterfaceC4892b;
import androidx.work.impl.background.systemalarm.C4918g;
import java.util.ArrayList;
import java.util.List;
import p635u8.C75058e;
import p731x8.C81815u;
import p731x8.C81818x;

/* compiled from: ConstraintsCommandHandler.java */
/* renamed from: androidx.work.impl.background.systemalarm.c */
/* loaded from: classes12.dex */
public class C4914c {

    /* renamed from: f */
    public static final String f26925f = AbstractC4957v.m23600i("ConstraintsCmdHandler");

    /* renamed from: a */
    public final Context f26926a;

    /* renamed from: b */
    public final InterfaceC4892b f26927b;

    /* renamed from: c */
    public final int f26928c;

    /* renamed from: d */
    public final C4918g f26929d;

    /* renamed from: e */
    public final C75058e f26930e;

    public C4914c(@NonNull Context context, InterfaceC4892b interfaceC4892b, int i14, @NonNull C4918g c4918g) {
        this.f26926a = context;
        this.f26927b = interfaceC4892b;
        this.f26928c = i14;
        this.f26929d = c4918g;
        this.f26930e = new C75058e(c4918g.m23502g().m198613x());
    }

    /* renamed from: a */
    public void m23487a() {
        List<C81815u> listMo259183t = this.f26929d.m23502g().m198614y().mo23441f().mo259183t();
        ConstraintProxy.updateAll(this.f26926a, listMo259183t);
        ArrayList<C81815u> arrayList = new ArrayList(listMo259183t.size());
        long jCurrentTimeMillis = this.f26927b.currentTimeMillis();
        for (C81815u c81815u : listMo259183t) {
            if (jCurrentTimeMillis >= c81815u.m259140c() && (!c81815u.m259147k() || this.f26930e.m235297a(c81815u))) {
                arrayList.add(c81815u);
            }
        }
        for (C81815u c81815u2 : arrayList) {
            String str = c81815u2.id;
            Intent intentM23471b = C4913b.m23471b(this.f26926a, C81818x.m259199a(c81815u2));
            AbstractC4957v.m23598e().mo23601a(f26925f, "Creating a delay_met command for workSpec with id (" + str + ")");
            this.f26929d.m23501f().mo954c().execute(new C4918g.b(this.f26929d, intentM23471b, this.f26928c));
        }
    }
}
