package sk3;

import co3.InterfaceC8478d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: LogSourceMetrics.java */
/* renamed from: sk3.d */
/* loaded from: classes10.dex */
public final class C69028d {

    /* renamed from: c */
    public static final C69028d f276880c = new a().m215940a();

    /* renamed from: a */
    public final String f276881a;

    /* renamed from: b */
    public final List<C69027c> f276882b;

    /* compiled from: LogSourceMetrics.java */
    /* renamed from: sk3.d$a */
    public static final class a {

        /* renamed from: a */
        public String f276883a = "";

        /* renamed from: b */
        public List<C69027c> f276884b = new ArrayList();

        /* renamed from: a */
        public C69028d m215940a() {
            return new C69028d(this.f276883a, Collections.unmodifiableList(this.f276884b));
        }

        /* renamed from: b */
        public a m215941b(List<C69027c> list) {
            this.f276884b = list;
            return this;
        }

        /* renamed from: c */
        public a m215942c(String str) {
            this.f276883a = str;
            return this;
        }
    }

    public C69028d(String str, List<C69027c> list) {
        this.f276881a = str;
        this.f276882b = list;
    }

    /* renamed from: c */
    public static a m215937c() {
        return new a();
    }

    @InterfaceC8478d(tag = 2)
    /* renamed from: a */
    public List<C69027c> m215938a() {
        return this.f276882b;
    }

    @InterfaceC8478d(tag = 1)
    /* renamed from: b */
    public String m215939b() {
        return this.f276881a;
    }
}
