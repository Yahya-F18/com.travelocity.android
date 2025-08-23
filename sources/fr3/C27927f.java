package fr3;

import cr3.AbstractC20581x;
import cr3.C20573p;
import cr3.C20578u;
import cr3.C20580w;
import cr3.EnumC20577t;
import dr3.C23051j;
import er3.C25558d;
import er3.C25559e;
import er3.C25560f;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okio.ByteString;
import okio.ForwardingSource;
import okio.Okio;
import okio.Sink;
import okio.Source;
import okio.Timeout;

/* compiled from: Http2xStream.java */
/* renamed from: fr3.f */
/* loaded from: classes11.dex */
public final class C27927f implements InterfaceC27931j {

    /* renamed from: e */
    public static final ByteString f103400e;

    /* renamed from: f */
    public static final ByteString f103401f;

    /* renamed from: g */
    public static final ByteString f103402g;

    /* renamed from: h */
    public static final ByteString f103403h;

    /* renamed from: i */
    public static final ByteString f103404i;

    /* renamed from: j */
    public static final ByteString f103405j;

    /* renamed from: k */
    public static final ByteString f103406k;

    /* renamed from: l */
    public static final ByteString f103407l;

    /* renamed from: m */
    public static final List<ByteString> f103408m;

    /* renamed from: n */
    public static final List<ByteString> f103409n;

    /* renamed from: o */
    public static final List<ByteString> f103410o;

    /* renamed from: p */
    public static final List<ByteString> f103411p;

    /* renamed from: a */
    public final C27938q f103412a;

    /* renamed from: b */
    public final C25558d f103413b;

    /* renamed from: c */
    public C27929h f103414c;

    /* renamed from: d */
    public C25559e f103415d;

    /* compiled from: Http2xStream.java */
    /* renamed from: fr3.f$a */
    public class a extends ForwardingSource {
        public a(Source source) {
            super(source);
        }

        @Override // okio.ForwardingSource, okio.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            C27927f.this.f103412a.m83252q(C27927f.this);
            super.close();
        }
    }

    static {
        ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8("connection");
        f103400e = byteStringEncodeUtf8;
        ByteString byteStringEncodeUtf82 = ByteString.encodeUtf8("host");
        f103401f = byteStringEncodeUtf82;
        ByteString byteStringEncodeUtf83 = ByteString.encodeUtf8("keep-alive");
        f103402g = byteStringEncodeUtf83;
        ByteString byteStringEncodeUtf84 = ByteString.encodeUtf8("proxy-connection");
        f103403h = byteStringEncodeUtf84;
        ByteString byteStringEncodeUtf85 = ByteString.encodeUtf8("transfer-encoding");
        f103404i = byteStringEncodeUtf85;
        ByteString byteStringEncodeUtf86 = ByteString.encodeUtf8("te");
        f103405j = byteStringEncodeUtf86;
        ByteString byteStringEncodeUtf87 = ByteString.encodeUtf8("encoding");
        f103406k = byteStringEncodeUtf87;
        ByteString byteStringEncodeUtf88 = ByteString.encodeUtf8("upgrade");
        f103407l = byteStringEncodeUtf88;
        ByteString byteString = C25560f.f92319e;
        ByteString byteString2 = C25560f.f92320f;
        ByteString byteString3 = C25560f.f92321g;
        ByteString byteString4 = C25560f.f92322h;
        ByteString byteString5 = C25560f.f92323i;
        ByteString byteString6 = C25560f.f92324j;
        f103408m = C23051j.m67556k(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf85, byteString, byteString2, byteString3, byteString4, byteString5, byteString6);
        f103409n = C23051j.m67556k(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf85);
        f103410o = C23051j.m67556k(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf86, byteStringEncodeUtf85, byteStringEncodeUtf87, byteStringEncodeUtf88, byteString, byteString2, byteString3, byteString4, byteString5, byteString6);
        f103411p = C23051j.m67556k(byteStringEncodeUtf8, byteStringEncodeUtf82, byteStringEncodeUtf83, byteStringEncodeUtf84, byteStringEncodeUtf86, byteStringEncodeUtf85, byteStringEncodeUtf87, byteStringEncodeUtf88);
    }

    public C27927f(C27938q c27938q, C25558d c25558d) {
        this.f103412a = c27938q;
        this.f103413b = c25558d;
    }

    /* renamed from: h */
    public static List<C25560f> m83160h(C20578u c20578u) {
        C20573p c20573pM60284i = c20578u.m60284i();
        ArrayList arrayList = new ArrayList(c20573pM60284i.m60164f() + 4);
        arrayList.add(new C25560f(C25560f.f92319e, c20578u.m60288m()));
        arrayList.add(new C25560f(C25560f.f92320f, C27934m.m83220c(c20578u.m60286k())));
        arrayList.add(new C25560f(C25560f.f92322h, C23051j.m67554i(c20578u.m60286k())));
        arrayList.add(new C25560f(C25560f.f92321g, c20578u.m60286k().m60197G()));
        int iM60164f = c20573pM60284i.m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(c20573pM60284i.m60162d(i14).toLowerCase(Locale.US));
            if (!f103410o.contains(byteStringEncodeUtf8)) {
                arrayList.add(new C25560f(byteStringEncodeUtf8, c20573pM60284i.m60165g(i14)));
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public static String m83161i(String str, String str2) {
        return str + (char) 0 + str2;
    }

    /* renamed from: j */
    public static C20580w.b m83162j(List<C25560f> list) throws NumberFormatException, IOException {
        C20573p.b bVar = new C20573p.b();
        int size = list.size();
        String str = null;
        for (int i14 = 0; i14 < size; i14++) {
            ByteString byteString = list.get(i14).f92325a;
            String strUtf8 = list.get(i14).f92326b.utf8();
            if (byteString.equals(C25560f.f92318d)) {
                str = strUtf8;
            } else if (!f103411p.contains(byteString)) {
                bVar.m60168b(byteString.utf8(), strUtf8);
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        C27937p c27937pM83235a = C27937p.m83235a("HTTP/1.1 " + str);
        return new C20580w.b().m60353x(EnumC20577t.HTTP_2).m60346q(c27937pM83235a.f103469b).m60350u(c27937pM83235a.f103470c).m60349t(bVar.m60171e());
    }

    /* renamed from: k */
    public static C20580w.b m83163k(List<C25560f> list) throws NumberFormatException, IOException {
        C20573p.b bVar = new C20573p.b();
        int size = list.size();
        String str = null;
        String str2 = "HTTP/1.1";
        for (int i14 = 0; i14 < size; i14++) {
            ByteString byteString = list.get(i14).f92325a;
            String strUtf8 = list.get(i14).f92326b.utf8();
            int i15 = 0;
            while (i15 < strUtf8.length()) {
                int iIndexOf = strUtf8.indexOf(0, i15);
                if (iIndexOf == -1) {
                    iIndexOf = strUtf8.length();
                }
                String strSubstring = strUtf8.substring(i15, iIndexOf);
                if (byteString.equals(C25560f.f92318d)) {
                    str = strSubstring;
                } else if (byteString.equals(C25560f.f92324j)) {
                    str2 = strSubstring;
                } else if (!f103409n.contains(byteString)) {
                    bVar.m60168b(byteString.utf8(), strSubstring);
                }
                i15 = iIndexOf + 1;
            }
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        C27937p c27937pM83235a = C27937p.m83235a(str2 + " " + str);
        return new C20580w.b().m60353x(EnumC20577t.SPDY_3).m60346q(c27937pM83235a.f103469b).m60350u(c27937pM83235a.f103470c).m60349t(bVar.m60171e());
    }

    /* renamed from: l */
    public static List<C25560f> m83164l(C20578u c20578u) {
        C20573p c20573pM60284i = c20578u.m60284i();
        ArrayList arrayList = new ArrayList(c20573pM60284i.m60164f() + 5);
        arrayList.add(new C25560f(C25560f.f92319e, c20578u.m60288m()));
        arrayList.add(new C25560f(C25560f.f92320f, C27934m.m83220c(c20578u.m60286k())));
        arrayList.add(new C25560f(C25560f.f92324j, "HTTP/1.1"));
        arrayList.add(new C25560f(C25560f.f92323i, C23051j.m67554i(c20578u.m60286k())));
        arrayList.add(new C25560f(C25560f.f92321g, c20578u.m60286k().m60197G()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int iM60164f = c20573pM60284i.m60164f();
        for (int i14 = 0; i14 < iM60164f; i14++) {
            ByteString byteStringEncodeUtf8 = ByteString.encodeUtf8(c20573pM60284i.m60162d(i14).toLowerCase(Locale.US));
            if (!f103408m.contains(byteStringEncodeUtf8)) {
                String strM60165g = c20573pM60284i.m60165g(i14);
                if (linkedHashSet.add(byteStringEncodeUtf8)) {
                    arrayList.add(new C25560f(byteStringEncodeUtf8, strM60165g));
                } else {
                    int i15 = 0;
                    while (true) {
                        if (i15 >= arrayList.size()) {
                            break;
                        }
                        if (((C25560f) arrayList.get(i15)).f92325a.equals(byteStringEncodeUtf8)) {
                            arrayList.set(i15, new C25560f(byteStringEncodeUtf8, m83161i(((C25560f) arrayList.get(i15)).f92326b.utf8(), strM60165g)));
                            break;
                        }
                        i15++;
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: a */
    public AbstractC20581x mo83140a(C20580w c20580w) throws IOException {
        return new C27933l(c20580w.m60324s(), Okio.buffer(new a(this.f103415d.m75924r())));
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: b */
    public C20580w.b mo83141b() throws IOException {
        return this.f103413b.m75881i0() == EnumC20577t.HTTP_2 ? m83162j(this.f103415d.m75922p()) : m83163k(this.f103415d.m75922p());
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: c */
    public Sink mo83142c(C20578u c20578u, long j14) throws IOException {
        return this.f103415d.m75923q();
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: d */
    public void mo83143d(C27929h c27929h) {
        this.f103414c = c27929h;
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: e */
    public void mo83144e(C27935n c27935n) throws IOException {
        c27935n.m83222b(this.f103415d.m75923q());
    }

    @Override // fr3.InterfaceC27931j
    /* renamed from: f */
    public void mo83145f(C20578u c20578u) throws IOException {
        if (this.f103415d != null) {
            return;
        }
        this.f103414c.m83176A();
        C25559e c25559eM75885n0 = this.f103413b.m75885n0(this.f103413b.m75881i0() == EnumC20577t.HTTP_2 ? m83160h(c20578u) : m83164l(c20578u), this.f103414c.m83185o(c20578u), true);
        this.f103415d = c25559eM75885n0;
        Timeout timeoutM75927u = c25559eM75885n0.m75927u();
        long jM60261t = this.f103414c.f103422a.m60261t();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeoutM75927u.timeout(jM60261t, timeUnit);
        this.f103415d.m75914A().timeout(this.f103414c.f103422a.m60265x(), timeUnit);
    }

    @Override // fr3.InterfaceC27931j
    public void finishRequest() throws IOException {
        this.f103415d.m75923q().close();
    }
}
