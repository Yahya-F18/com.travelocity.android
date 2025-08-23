package sk3;

import co3.InterfaceC8478d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pk3.AbstractC60509m;

/* compiled from: ClientMetrics.java */
/* renamed from: sk3.a */
/* loaded from: classes10.dex */
public final class C69025a {

    /* renamed from: e */
    public static final C69025a f276854e = new a().m215923b();

    /* renamed from: a */
    public final C69030f f276855a;

    /* renamed from: b */
    public final List<C69028d> f276856b;

    /* renamed from: c */
    public final C69026b f276857c;

    /* renamed from: d */
    public final String f276858d;

    /* compiled from: ClientMetrics.java */
    /* renamed from: sk3.a$a */
    public static final class a {

        /* renamed from: a */
        public C69030f f276859a = null;

        /* renamed from: b */
        public List<C69028d> f276860b = new ArrayList();

        /* renamed from: c */
        public C69026b f276861c = null;

        /* renamed from: d */
        public String f276862d = "";

        /* renamed from: a */
        public a m215922a(C69028d c69028d) {
            this.f276860b.add(c69028d);
            return this;
        }

        /* renamed from: b */
        public C69025a m215923b() {
            return new C69025a(this.f276859a, Collections.unmodifiableList(this.f276860b), this.f276861c, this.f276862d);
        }

        /* renamed from: c */
        public a m215924c(String str) {
            this.f276862d = str;
            return this;
        }

        /* renamed from: d */
        public a m215925d(C69026b c69026b) {
            this.f276861c = c69026b;
            return this;
        }

        /* renamed from: e */
        public a m215926e(C69030f c69030f) {
            this.f276859a = c69030f;
            return this;
        }
    }

    public C69025a(C69030f c69030f, List<C69028d> list, C69026b c69026b, String str) {
        this.f276855a = c69030f;
        this.f276856b = list;
        this.f276857c = c69026b;
        this.f276858d = str;
    }

    /* renamed from: e */
    public static a m215916e() {
        return new a();
    }

    @InterfaceC8478d(tag = 4)
    /* renamed from: a */
    public String m215917a() {
        return this.f276858d;
    }

    @InterfaceC8478d(tag = 3)
    /* renamed from: b */
    public C69026b m215918b() {
        return this.f276857c;
    }

    @InterfaceC8478d(tag = 2)
    /* renamed from: c */
    public List<C69028d> m215919c() {
        return this.f276856b;
    }

    @InterfaceC8478d(tag = 1)
    /* renamed from: d */
    public C69030f m215920d() {
        return this.f276855a;
    }

    /* renamed from: f */
    public byte[] m215921f() {
        return AbstractC60509m.m189050a(this);
    }
}
