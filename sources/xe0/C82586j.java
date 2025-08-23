package xe0;

import androidx.annotation.NonNull;

/* compiled from: MultiClassKey.java */
/* renamed from: xe0.j */
/* loaded from: classes17.dex */
public class C82586j {

    /* renamed from: a */
    public Class<?> f340886a;

    /* renamed from: b */
    public Class<?> f340887b;

    /* renamed from: c */
    public Class<?> f340888c;

    public C82586j() {
    }

    /* renamed from: a */
    public void m260872a(@NonNull Class<?> cls, @NonNull Class<?> cls2, Class<?> cls3) {
        this.f340886a = cls;
        this.f340887b = cls2;
        this.f340888c = cls3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C82586j c82586j = (C82586j) obj;
        return this.f340886a.equals(c82586j.f340886a) && this.f340887b.equals(c82586j.f340887b) && C82588l.m260880c(this.f340888c, c82586j.f340888c);
    }

    public int hashCode() {
        int iHashCode = ((this.f340886a.hashCode() * 31) + this.f340887b.hashCode()) * 31;
        Class<?> cls = this.f340888c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public String toString() {
        return "MultiClassKey{first=" + this.f340886a + ", second=" + this.f340887b + '}';
    }

    public C82586j(@NonNull Class<?> cls, @NonNull Class<?> cls2, Class<?> cls3) {
        m260872a(cls, cls2, cls3);
    }
}
