package eq3;

import java.nio.charset.StandardCharsets;
import yp3.C85884b;

/* compiled from: EncoderContext.java */
/* renamed from: eq3.h */
/* loaded from: classes11.dex */
public final class C25474h {

    /* renamed from: a */
    public final String f91854a;

    /* renamed from: b */
    public EnumC25478l f91855b;

    /* renamed from: c */
    public C85884b f91856c;

    /* renamed from: d */
    public C85884b f91857d;

    /* renamed from: e */
    public final StringBuilder f91858e;

    /* renamed from: f */
    public int f91859f;

    /* renamed from: g */
    public int f91860g;

    /* renamed from: h */
    public C25477k f91861h;

    /* renamed from: i */
    public int f91862i;

    public C25474h(String str) {
        byte[] bytes = str.getBytes(StandardCharsets.ISO_8859_1);
        StringBuilder sb4 = new StringBuilder(bytes.length);
        int length = bytes.length;
        for (int i14 = 0; i14 < length; i14++) {
            char c14 = (char) (bytes[i14] & 255);
            if (c14 == '?' && str.charAt(i14) != '?') {
                throw new IllegalArgumentException("Message contains characters outside ISO-8859-1 encoding.");
            }
            sb4.append(c14);
        }
        this.f91854a = sb4.toString();
        this.f91855b = EnumC25478l.FORCE_NONE;
        this.f91858e = new StringBuilder(str.length());
        this.f91860g = -1;
    }

    /* renamed from: a */
    public int m75527a() {
        return this.f91858e.length();
    }

    /* renamed from: b */
    public StringBuilder m75528b() {
        return this.f91858e;
    }

    /* renamed from: c */
    public char m75529c() {
        return this.f91854a.charAt(this.f91859f);
    }

    /* renamed from: d */
    public String m75530d() {
        return this.f91854a;
    }

    /* renamed from: e */
    public int m75531e() {
        return this.f91860g;
    }

    /* renamed from: f */
    public int m75532f() {
        return m75534h() - this.f91859f;
    }

    /* renamed from: g */
    public C25477k m75533g() {
        return this.f91861h;
    }

    /* renamed from: h */
    public final int m75534h() {
        return this.f91854a.length() - this.f91862i;
    }

    /* renamed from: i */
    public boolean m75535i() {
        return this.f91859f < m75534h();
    }

    /* renamed from: j */
    public void m75536j() {
        this.f91860g = -1;
    }

    /* renamed from: k */
    public void m75537k() {
        this.f91861h = null;
    }

    /* renamed from: l */
    public void m75538l(C85884b c85884b, C85884b c85884b2) {
        this.f91856c = c85884b;
        this.f91857d = c85884b2;
    }

    /* renamed from: m */
    public void m75539m(int i14) {
        this.f91862i = i14;
    }

    /* renamed from: n */
    public void m75540n(EnumC25478l enumC25478l) {
        this.f91855b = enumC25478l;
    }

    /* renamed from: o */
    public void m75541o(int i14) {
        this.f91860g = i14;
    }

    /* renamed from: p */
    public void m75542p() {
        m75543q(m75527a());
    }

    /* renamed from: q */
    public void m75543q(int i14) {
        C25477k c25477k = this.f91861h;
        if (c25477k == null || i14 > c25477k.m75565a()) {
            this.f91861h = C25477k.m75564l(i14, this.f91855b, this.f91856c, this.f91857d, true);
        }
    }

    /* renamed from: r */
    public void m75544r(char c14) {
        this.f91858e.append(c14);
    }

    /* renamed from: s */
    public void m75545s(String str) {
        this.f91858e.append(str);
    }
}
