package kj3;

import ak3.C1279x;
import bj3.C6650a;
import ij3.AbstractC34813b;
import ij3.C34835x;
import java.io.Serializable;
import java.text.DateFormat;
import java.util.Locale;
import java.util.TimeZone;
import pj3.AbstractC60333a;
import pj3.AbstractC60363u;
import sj3.AbstractC68907c;
import sj3.InterfaceC68911g;
import zj3.C87928o;

/* compiled from: BaseSettings.java */
/* renamed from: kj3.a */
/* loaded from: classes10.dex */
public final class C40595a implements Serializable {

    /* renamed from: o */
    public static final TimeZone f158007o = TimeZone.getTimeZone("UTC");
    private static final long serialVersionUID = 1;

    /* renamed from: d */
    public final C87928o f158008d;

    /* renamed from: e */
    public final AbstractC60363u f158009e;

    /* renamed from: f */
    public final AbstractC34813b f158010f;

    /* renamed from: g */
    public final C34835x f158011g;

    /* renamed from: h */
    public final AbstractC60333a.a f158012h;

    /* renamed from: i */
    public final InterfaceC68911g<?> f158013i;

    /* renamed from: j */
    public final AbstractC68907c f158014j;

    /* renamed from: k */
    public final DateFormat f158015k;

    /* renamed from: l */
    public final Locale f158016l;

    /* renamed from: m */
    public final TimeZone f158017m;

    /* renamed from: n */
    public final C6650a f158018n;

    public C40595a(AbstractC60363u abstractC60363u, AbstractC34813b abstractC34813b, C34835x c34835x, C87928o c87928o, InterfaceC68911g<?> interfaceC68911g, DateFormat dateFormat, AbstractC40606l abstractC40606l, Locale locale, TimeZone timeZone, C6650a c6650a, AbstractC68907c abstractC68907c, AbstractC60333a.a aVar) {
        this.f158009e = abstractC60363u;
        this.f158010f = abstractC34813b;
        this.f158011g = c34835x;
        this.f158008d = c87928o;
        this.f158013i = interfaceC68911g;
        this.f158015k = dateFormat;
        this.f158016l = locale;
        this.f158017m = timeZone;
        this.f158018n = c6650a;
        this.f158014j = abstractC68907c;
        this.f158012h = aVar;
    }

    /* renamed from: a */
    public final DateFormat m121921a(DateFormat dateFormat, TimeZone timeZone) {
        if (dateFormat instanceof C1279x) {
            return ((C1279x) dateFormat).m4040z(timeZone);
        }
        DateFormat dateFormat2 = (DateFormat) dateFormat.clone();
        dateFormat2.setTimeZone(timeZone);
        return dateFormat2;
    }

    /* renamed from: b */
    public AbstractC60333a.a m121922b() {
        return this.f158012h;
    }

    /* renamed from: c */
    public AbstractC34813b m121923c() {
        return this.f158010f;
    }

    /* renamed from: d */
    public C6650a m121924d() {
        return this.f158018n;
    }

    /* renamed from: e */
    public AbstractC60363u m121925e() {
        return this.f158009e;
    }

    /* renamed from: f */
    public DateFormat m121926f() {
        return this.f158015k;
    }

    /* renamed from: g */
    public AbstractC40606l m121927g() {
        return null;
    }

    /* renamed from: h */
    public Locale m121928h() {
        return this.f158016l;
    }

    /* renamed from: i */
    public AbstractC68907c m121929i() {
        return this.f158014j;
    }

    /* renamed from: j */
    public C34835x m121930j() {
        return this.f158011g;
    }

    /* renamed from: l */
    public TimeZone m121931l() {
        TimeZone timeZone = this.f158017m;
        return timeZone == null ? f158007o : timeZone;
    }

    /* renamed from: m */
    public C87928o m121932m() {
        return this.f158008d;
    }

    /* renamed from: n */
    public InterfaceC68911g<?> m121933n() {
        return this.f158013i;
    }

    /* renamed from: o */
    public boolean m121934o() {
        return this.f158017m != null;
    }

    /* renamed from: p */
    public C40595a m121935p(AbstractC60363u abstractC60363u) {
        return this.f158009e == abstractC60363u ? this : new C40595a(abstractC60363u, this.f158010f, this.f158011g, this.f158008d, this.f158013i, this.f158015k, null, this.f158016l, this.f158017m, this.f158018n, this.f158014j, this.f158012h);
    }

    /* renamed from: q */
    public C40595a m121936q(DateFormat dateFormat) {
        if (this.f158015k == dateFormat) {
            return this;
        }
        if (dateFormat != null && m121934o()) {
            dateFormat = m121921a(dateFormat, this.f158017m);
        }
        return new C40595a(this.f158009e, this.f158010f, this.f158011g, this.f158008d, this.f158013i, dateFormat, null, this.f158016l, this.f158017m, this.f158018n, this.f158014j, this.f158012h);
    }

    /* renamed from: r */
    public C40595a m121937r(C34835x c34835x) {
        return this.f158011g == c34835x ? this : new C40595a(this.f158009e, this.f158010f, c34835x, this.f158008d, this.f158013i, this.f158015k, null, this.f158016l, this.f158017m, this.f158018n, this.f158014j, this.f158012h);
    }
}
