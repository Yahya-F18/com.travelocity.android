package p376ka;

import android.text.TextUtils;

/* compiled from: Header.java */
/* renamed from: ka.e */
/* loaded from: classes12.dex */
public final class C38984e {

    /* renamed from: a */
    public final String f151076a;

    /* renamed from: b */
    public final String f151077b;

    public C38984e(String str, String str2) {
        this.f151076a = str;
        this.f151077b = str2;
    }

    /* renamed from: a */
    public final String m116466a() {
        return this.f151076a;
    }

    /* renamed from: b */
    public final String m116467b() {
        return this.f151077b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C38984e.class == obj.getClass()) {
            C38984e c38984e = (C38984e) obj;
            if (TextUtils.equals(this.f151076a, c38984e.f151076a) && TextUtils.equals(this.f151077b, c38984e.f151077b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.f151076a.hashCode() * 31) + this.f151077b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f151076a + ",value=" + this.f151077b + "]";
    }
}
