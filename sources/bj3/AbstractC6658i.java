package bj3;

import ej3.C24961b;
import io.ably.lib.util.AgentHeaderCreator;

/* compiled from: JsonStreamContext.java */
/* renamed from: bj3.i */
/* loaded from: classes9.dex */
public abstract class AbstractC6658i {

    /* renamed from: a */
    public int f34975a;

    /* renamed from: b */
    public int f34976b;

    public AbstractC6658i() {
    }

    /* renamed from: a */
    public final int m28951a() {
        int i14 = this.f34976b;
        if (i14 < 0) {
            return 0;
        }
        return i14;
    }

    /* renamed from: b */
    public abstract String mo4160b();

    /* renamed from: c */
    public abstract Object mo4161c();

    /* renamed from: d */
    public final int m28952d() {
        return this.f34976b + 1;
    }

    /* renamed from: e */
    public abstract AbstractC6658i mo4162e();

    /* renamed from: f */
    public final boolean m28953f() {
        return this.f34975a == 1;
    }

    /* renamed from: g */
    public final boolean m28954g() {
        return this.f34975a == 2;
    }

    /* renamed from: h */
    public final boolean m28955h() {
        return this.f34975a == 0;
    }

    /* renamed from: i */
    public abstract void mo4163i(Object obj);

    /* renamed from: j */
    public String m28956j() {
        int i14 = this.f34975a;
        return i14 != 0 ? i14 != 1 ? i14 != 2 ? "?" : "Object" : "Array" : "root";
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder(64);
        int i14 = this.f34975a;
        if (i14 == 0) {
            sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        } else if (i14 != 1) {
            sb4.append('{');
            String strMo4160b = mo4160b();
            if (strMo4160b != null) {
                sb4.append('\"');
                C24961b.m74131a(sb4, strMo4160b);
                sb4.append('\"');
            } else {
                sb4.append('?');
            }
            sb4.append('}');
        } else {
            sb4.append('[');
            sb4.append(m28951a());
            sb4.append(']');
        }
        return sb4.toString();
    }

    public AbstractC6658i(AbstractC6658i abstractC6658i) {
        this.f34975a = abstractC6658i.f34975a;
        this.f34976b = abstractC6658i.f34976b;
    }

    public AbstractC6658i(int i14, int i15) {
        this.f34975a = i14;
        this.f34976b = i15;
    }
}
