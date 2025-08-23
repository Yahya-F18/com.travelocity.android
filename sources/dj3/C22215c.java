package dj3;

import bj3.AbstractC6658i;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.JsonProcessingException;
import io.ably.lib.util.AgentHeaderCreator;

/* compiled from: TokenFilterContext.java */
/* renamed from: dj3.c */
/* loaded from: classes9.dex */
public class C22215c extends AbstractC6658i {

    /* renamed from: c */
    public final C22215c f76767c;

    /* renamed from: d */
    public C22215c f76768d;

    /* renamed from: e */
    public String f76769e;

    /* renamed from: f */
    public C22214b f76770f;

    /* renamed from: g */
    public boolean f76771g;

    /* renamed from: h */
    public boolean f76772h;

    public C22215c(int i14, C22215c c22215c, C22214b c22214b, boolean z14) {
        this.f34975a = i14;
        this.f76767c = c22215c;
        this.f76770f = c22214b;
        this.f34976b = -1;
        this.f76771g = z14;
        this.f76772h = false;
    }

    /* renamed from: o */
    public static C22215c m65041o(C22214b c22214b) {
        return new C22215c(0, null, c22214b, true);
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: b */
    public final String mo4160b() {
        return this.f76769e;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: c */
    public Object mo4161c() {
        return null;
    }

    /* renamed from: k */
    public void m65042k(StringBuilder sb4) {
        C22215c c22215c = this.f76767c;
        if (c22215c != null) {
            c22215c.m65042k(sb4);
        }
        int i14 = this.f34975a;
        if (i14 != 2) {
            if (i14 != 1) {
                sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
                return;
            }
            sb4.append('[');
            sb4.append(m28951a());
            sb4.append(']');
            return;
        }
        sb4.append('{');
        if (this.f76769e != null) {
            sb4.append('\"');
            sb4.append(this.f76769e);
            sb4.append('\"');
        } else {
            sb4.append('?');
        }
        sb4.append('}');
    }

    /* renamed from: l */
    public C22214b m65043l(C22214b c22214b) {
        int i14 = this.f34975a;
        if (i14 == 2) {
            return c22214b;
        }
        int i15 = this.f34976b + 1;
        this.f34976b = i15;
        return i14 == 1 ? c22214b.m65037e(i15) : c22214b.m65039g(i15);
    }

    /* renamed from: m */
    public C22215c m65044m(C22214b c22214b, boolean z14) {
        C22215c c22215c = this.f76768d;
        if (c22215c != null) {
            return c22215c.m65051u(1, c22214b, z14);
        }
        C22215c c22215c2 = new C22215c(1, this, c22214b, z14);
        this.f76768d = c22215c2;
        return c22215c2;
    }

    /* renamed from: n */
    public C22215c m65045n(C22214b c22214b, boolean z14) {
        C22215c c22215c = this.f76768d;
        if (c22215c != null) {
            return c22215c.m65051u(2, c22214b, z14);
        }
        C22215c c22215c2 = new C22215c(2, this, c22214b, z14);
        this.f76768d = c22215c2;
        return c22215c2;
    }

    /* renamed from: p */
    public C22215c m65046p(C22215c c22215c) {
        C22215c c22215c2 = this.f76767c;
        if (c22215c2 == c22215c) {
            return this;
        }
        while (c22215c2 != null) {
            C22215c c22215c3 = c22215c2.f76767c;
            if (c22215c3 == c22215c) {
                return c22215c2;
            }
            c22215c2 = c22215c3;
        }
        return null;
    }

    /* renamed from: q */
    public C22214b m65047q() {
        return this.f76770f;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final C22215c mo4162e() {
        return this.f76767c;
    }

    /* renamed from: s */
    public boolean m65049s() {
        return this.f76771g;
    }

    /* renamed from: t */
    public EnumC6659j m65050t() {
        if (!this.f76771g) {
            this.f76771g = true;
            return this.f34975a == 2 ? EnumC6659j.START_OBJECT : EnumC6659j.START_ARRAY;
        }
        if (!this.f76772h || this.f34975a != 2) {
            return null;
        }
        this.f76772h = false;
        return EnumC6659j.FIELD_NAME;
    }

    @Override // bj3.AbstractC6658i
    public String toString() {
        StringBuilder sb4 = new StringBuilder(64);
        m65042k(sb4);
        return sb4.toString();
    }

    /* renamed from: u */
    public C22215c m65051u(int i14, C22214b c22214b, boolean z14) {
        this.f34975a = i14;
        this.f76770f = c22214b;
        this.f34976b = -1;
        this.f76769e = null;
        this.f76771g = z14;
        this.f76772h = false;
        return this;
    }

    /* renamed from: v */
    public C22214b m65052v(String str) throws JsonProcessingException {
        this.f76769e = str;
        this.f76772h = true;
        return this.f76770f;
    }

    @Override // bj3.AbstractC6658i
    /* renamed from: i */
    public void mo4163i(Object obj) {
    }
}
