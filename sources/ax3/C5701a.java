package ax3;

import dx3.C23660a;
import java.io.Serializable;
import zw3.InterfaceC88835e;

/* compiled from: BasicNameValuePair.java */
/* renamed from: ax3.a */
/* loaded from: classes11.dex */
public class C5701a implements InterfaceC88835e, Cloneable, Serializable {
    private static final long serialVersionUID = -6437800749411518984L;

    /* renamed from: d */
    public final String f30293d;

    /* renamed from: e */
    public final String f30294e;

    /* renamed from: a */
    public String m25966a() {
        return this.f30293d;
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InterfaceC88835e) {
            C5701a c5701a = (C5701a) obj;
            if (this.f30293d.equals(c5701a.f30293d) && C23660a.m69587a(this.f30294e, c5701a.f30294e)) {
                return true;
            }
        }
        return false;
    }

    @Override // zw3.InterfaceC88835e
    public String getValue() {
        return this.f30294e;
    }

    public int hashCode() {
        return C23660a.m69589c(C23660a.m69589c(17, this.f30293d), this.f30294e);
    }

    public String toString() {
        if (this.f30294e == null) {
            return this.f30293d;
        }
        StringBuilder sb4 = new StringBuilder(this.f30293d.length() + 1 + this.f30294e.length());
        sb4.append(this.f30293d);
        sb4.append("=");
        sb4.append(this.f30294e);
        return sb4.toString();
    }
}
