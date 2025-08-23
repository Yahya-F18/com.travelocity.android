package com.bumptech.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import com.bumptech.glide.C8783e;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.manager.C8824f;
import com.bumptech.glide.manager.C8836r;
import com.bumptech.glide.manager.InterfaceC8822d;
import ee0.C24620k;
import fe0.C27042e;
import fe0.C27046i;
import fe0.C27047j;
import fe0.InterfaceC27039b;
import fe0.InterfaceC27041d;
import ge0.C29715f;
import ge0.C29716g;
import ge0.C29718i;
import ge0.InterfaceC29710a;
import ge0.InterfaceC29717h;
import he0.ExecutorServiceC31967a;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import re0.AbstractC65304a;
import re0.InterfaceC65305b;
import te0.C72488g;
import te0.InterfaceC72487f;

/* compiled from: GlideBuilder.java */
/* renamed from: com.bumptech.glide.c */
/* loaded from: classes17.dex */
public final class C8781c {

    /* renamed from: c */
    public C24620k f43982c;

    /* renamed from: d */
    public InterfaceC27041d f43983d;

    /* renamed from: e */
    public InterfaceC27039b f43984e;

    /* renamed from: f */
    public InterfaceC29717h f43985f;

    /* renamed from: g */
    public ExecutorServiceC31967a f43986g;

    /* renamed from: h */
    public ExecutorServiceC31967a f43987h;

    /* renamed from: i */
    public InterfaceC29710a.a f43988i;

    /* renamed from: j */
    public C29718i f43989j;

    /* renamed from: k */
    public InterfaceC8822d f43990k;

    /* renamed from: n */
    public C8836r.b f43993n;

    /* renamed from: o */
    public ExecutorServiceC31967a f43994o;

    /* renamed from: p */
    public boolean f43995p;

    /* renamed from: q */
    public List<InterfaceC72487f<Object>> f43996q;

    /* renamed from: a */
    public final Map<Class<?>, AbstractC8790k<?, ?>> f43980a = new C1737a();

    /* renamed from: b */
    public final C8783e.a f43981b = new C8783e.a();

    /* renamed from: l */
    public int f43991l = 4;

    /* renamed from: m */
    public ComponentCallbacks2C8780b.a f43992m = new a();

    /* compiled from: GlideBuilder.java */
    /* renamed from: com.bumptech.glide.c$a */
    public class a implements ComponentCallbacks2C8780b.a {
        public a() {
        }

        @Override // com.bumptech.glide.ComponentCallbacks2C8780b.a
        @NonNull
        public C72488g build() {
            return new C72488g();
        }
    }

    /* compiled from: GlideBuilder.java */
    /* renamed from: com.bumptech.glide.c$b */
    public static final class b {
    }

    /* compiled from: GlideBuilder.java */
    /* renamed from: com.bumptech.glide.c$c */
    public static final class c {
    }

    /* compiled from: GlideBuilder.java */
    /* renamed from: com.bumptech.glide.c$d */
    public static final class d {
    }

    @NonNull
    /* renamed from: a */
    public ComponentCallbacks2C8780b m35176a(@NonNull Context context, List<InterfaceC65305b> list, AbstractC65304a abstractC65304a) {
        if (this.f43986g == null) {
            this.f43986g = ExecutorServiceC31967a.m94661h();
        }
        if (this.f43987h == null) {
            this.f43987h = ExecutorServiceC31967a.m94659f();
        }
        if (this.f43994o == null) {
            this.f43994o = ExecutorServiceC31967a.m94657d();
        }
        if (this.f43989j == null) {
            this.f43989j = new C29718i.a(context).m88615a();
        }
        if (this.f43990k == null) {
            this.f43990k = new C8824f();
        }
        if (this.f43983d == null) {
            int iM88612b = this.f43989j.m88612b();
            if (iM88612b > 0) {
                this.f43983d = new C27047j(iM88612b);
            } else {
                this.f43983d = new C27042e();
            }
        }
        if (this.f43984e == null) {
            this.f43984e = new C27046i(this.f43989j.m88611a());
        }
        if (this.f43985f == null) {
            this.f43985f = new C29716g(this.f43989j.m88613d());
        }
        if (this.f43988i == null) {
            this.f43988i = new C29715f(context);
        }
        if (this.f43982c == null) {
            this.f43982c = new C24620k(this.f43985f, this.f43988i, this.f43987h, this.f43986g, ExecutorServiceC31967a.m94662i(), this.f43994o, this.f43995p);
        }
        List<InterfaceC72487f<Object>> list2 = this.f43996q;
        if (list2 == null) {
            this.f43996q = Collections.EMPTY_LIST;
        } else {
            this.f43996q = Collections.unmodifiableList(list2);
        }
        C8783e c8783eM35189b = this.f43981b.m35189b();
        return new ComponentCallbacks2C8780b(context, this.f43982c, this.f43985f, this.f43983d, this.f43984e, new C8836r(this.f43993n, c8783eM35189b), this.f43990k, this.f43991l, this.f43992m, this.f43980a, this.f43996q, list, abstractC65304a, c8783eM35189b);
    }

    /* renamed from: b */
    public void m35177b(C8836r.b bVar) {
        this.f43993n = bVar;
    }
}
