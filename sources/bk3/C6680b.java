package bk3;

import ck3.C8326b;
import ck3.C8340p;
import ck3.C8343s;
import ck3.C8344t;
import ck3.C8345u;
import ck3.C8346v;
import ck3.C8347w;
import ck3.C8348x;
import ck3.C8349y;
import ck3.C8350z;
import dk3.C22239a;
import dk3.C22241c;
import dk3.C22243e;
import dk3.C22244f;
import dk3.C22245g;
import dk3.C22246h;
import dk3.C22247i;
import dk3.C22248j;
import dk3.C22249k;
import dk3.C22250l;
import dk3.C22251m;
import dk3.C22252n;
import dk3.C22253o;
import dk3.C22254p;
import ek3.C24998a;
import ek3.C25002e;
import ek3.C25006i;
import ek3.C25007j;
import ek3.C25008k;
import ek3.C25009l;
import ek3.C25013p;
import ek3.C25014q;
import ek3.C25015r;
import ek3.C25016s;
import ek3.C25017t;
import ek3.C25021x;
import fk3.C27441a;
import ij3.AbstractC34814c;
import ij3.AbstractC34829r;
import ij3.C34817f;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.MonthDay;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.Year;
import java.time.YearMonth;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import lj3.AbstractC44150w;
import lj3.InterfaceC44151x;
import nj3.C55325g0;
import pj3.C60339d;
import pj3.C60341e;
import pj3.C60353k;
import uj3.C75818c;
import yj3.C85633n0;

/* compiled from: JavaTimeModule.java */
/* renamed from: bk3.b */
/* loaded from: classes10.dex */
public final class C6680b extends C75818c {
    private static final long serialVersionUID = 1;

    /* compiled from: JavaTimeModule.java */
    /* renamed from: bk3.b$a */
    public class a extends InterfaceC44151x.a {
        public a() {
        }

        @Override // lj3.InterfaceC44151x
        /* renamed from: a */
        public AbstractC44150w mo29010a(C34817f c34817f, AbstractC34814c abstractC34814c, AbstractC44150w abstractC44150w) {
            C60353k c60353kM29009m;
            Class<?> clsM104054r = abstractC34814c.m103892z().m104054r();
            if (ZoneId.class.isAssignableFrom(clsM104054r) && (abstractC44150w instanceof C55325g0)) {
                C55325g0 c55325g0 = (C55325g0) abstractC44150w;
                C60339d c60339dMo103885s = clsM104054r == ZoneId.class ? abstractC34814c.mo103885s() : C60341e.m188365i(c34817f, c34817f.m121995e(ZoneId.class), c34817f);
                if (!c55325g0.mo138966h() && (c60353kM29009m = C6680b.this.m29009m(c60339dMo103885s, "of", String.class)) != null) {
                    c55325g0.m172233Q(c60353kM29009m);
                }
            }
            return abstractC44150w;
        }
    }

    public C6680b() {
        super(C6681c.f35045a);
        m237489g(Instant.class, C8340p.f42662s);
        m237489g(OffsetDateTime.class, C8340p.f42663t);
        m237489g(ZonedDateTime.class, C8340p.f42664u);
        m237489g(Duration.class, C8326b.f42656j);
        m237489g(LocalDateTime.class, C8345u.f42687l);
        m237489g(LocalDate.class, C8344t.f42685l);
        m237489g(LocalTime.class, C8346v.f42689l);
        m237489g(MonthDay.class, C8347w.f42690k);
        m237489g(OffsetTime.class, C8348x.f42691k);
        m237489g(Period.class, C8343s.f42680j);
        m237489g(Year.class, C8349y.f42692k);
        m237489g(YearMonth.class, C8350z.f42693k);
        m237489g(ZoneId.class, C8343s.f42681k);
        m237489g(ZoneOffset.class, C8343s.f42682l);
        m237492j(Duration.class, C24998a.f89926k);
        m237492j(Instant.class, C25002e.f89928n);
        m237492j(LocalDateTime.class, C25007j.f89939j);
        m237492j(LocalDate.class, C25006i.f89937j);
        m237492j(LocalTime.class, C25008k.f89940j);
        m237492j(MonthDay.class, C25009l.f89941j);
        m237492j(OffsetDateTime.class, C25013p.f89942n);
        m237492j(OffsetTime.class, C25014q.f89943j);
        m237492j(Period.class, new C85633n0(Period.class));
        m237492j(Year.class, C25016s.f89945j);
        m237492j(YearMonth.class, C25015r.f89944j);
        m237492j(ZonedDateTime.class, C25021x.f89946o);
        m237492j(ZoneId.class, new C25017t());
        m237492j(ZoneOffset.class, new C85633n0(ZoneOffset.class));
        m237491i(ZonedDateTime.class, C27441a.f100964d);
        m237490h(Duration.class, C22239a.f76859d);
        m237490h(Instant.class, C22241c.f76860d);
        m237490h(LocalDateTime.class, C22244f.f76862d);
        m237490h(LocalDate.class, C22243e.f76861d);
        m237490h(LocalTime.class, C22245g.f76863d);
        m237490h(MonthDay.class, C22246h.f76864d);
        m237490h(OffsetDateTime.class, C22247i.f76866d);
        m237490h(OffsetTime.class, C22248j.f76867d);
        m237490h(Period.class, C22249k.f76868d);
        m237490h(Year.class, C22250l.f76869d);
        m237490h(YearMonth.class, C22251m.f76870d);
        m237490h(ZonedDateTime.class, C22254p.f76874d);
        m237490h(ZoneId.class, C22252n.f76872d);
        m237490h(ZoneOffset.class, C22253o.f76873d);
    }

    @Override // uj3.C75818c, ij3.AbstractC34829r
    /* renamed from: d */
    public void mo29008d(AbstractC34829r.a aVar) {
        super.mo29008d(aVar);
        aVar.mo104100j(new a());
    }

    /* renamed from: m */
    public C60353k m29009m(C60339d c60339d, String str, Class<?>... clsArr) {
        int length = clsArr.length;
        for (C60353k c60353k : c60339d.m188318s()) {
            if (str.equals(c60353k.mo188295d()) && c60353k.mo188385w() == length) {
                for (int i14 = 0; i14 < length; i14++) {
                    c60353k.m188525u(i14).mo188296e().isAssignableFrom(clsArr[i14]);
                }
                return c60353k;
            }
        }
        return null;
    }
}
