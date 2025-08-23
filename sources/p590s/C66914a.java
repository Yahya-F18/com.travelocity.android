package p590s;

import androidx.annotation.NonNull;
import p590s.InterfaceC66917d;

/* compiled from: AutoValue_Config_Option.java */
/* renamed from: s.a */
/* loaded from: classes.dex */
public final class C66914a<T> extends InterfaceC66917d.a<T> {

    /* renamed from: a */
    public final String f267909a;

    /* renamed from: b */
    public final Class<T> f267910b;

    /* renamed from: c */
    public final Object f267911c;

    public C66914a(String str, Class<T> cls, Object obj) {
        if (str == null) {
            throw new NullPointerException("Null id");
        }
        this.f267909a = str;
        if (cls == null) {
            throw new NullPointerException("Null valueClass");
        }
        this.f267910b = cls;
        this.f267911c = obj;
    }

    @Override // p590s.InterfaceC66917d.a
    @NonNull
    /* renamed from: c */
    public String mo209749c() {
        return this.f267909a;
    }

    @Override // p590s.InterfaceC66917d.a
    /* renamed from: d */
    public Object mo209750d() {
        return this.f267911c;
    }

    @Override // p590s.InterfaceC66917d.a
    @NonNull
    /* renamed from: e */
    public Class<T> mo209751e() {
        return this.f267910b;
    }

    public boolean equals(Object obj) {
        Object obj2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof InterfaceC66917d.a) {
            InterfaceC66917d.a aVar = (InterfaceC66917d.a) obj;
            if (this.f267909a.equals(aVar.mo209749c()) && this.f267910b.equals(aVar.mo209751e()) && ((obj2 = this.f267911c) != null ? obj2.equals(aVar.mo209750d()) : aVar.mo209750d() == null)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f267909a.hashCode() ^ 1000003) * 1000003) ^ this.f267910b.hashCode()) * 1000003;
        Object obj = this.f267911c;
        return (obj == null ? 0 : obj.hashCode()) ^ iHashCode;
    }

    public String toString() {
        return "Option{id=" + this.f267909a + ", valueClass=" + this.f267910b + ", token=" + this.f267911c + "}";
    }
}
