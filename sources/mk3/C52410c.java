package mk3;

import androidx.annotation.NonNull;

/* compiled from: Encoding.java */
/* renamed from: mk3.c */
/* loaded from: classes10.dex */
public final class C52410c {

    /* renamed from: a */
    public final String f209860a;

    public C52410c(@NonNull String str) {
        if (str == null) {
            throw new NullPointerException("name is null");
        }
        this.f209860a = str;
    }

    /* renamed from: b */
    public static C52410c m164858b(@NonNull String str) {
        return new C52410c(str);
    }

    /* renamed from: a */
    public String m164859a() {
        return this.f209860a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C52410c) {
            return this.f209860a.equals(((C52410c) obj).f209860a);
        }
        return false;
    }

    public int hashCode() {
        return this.f209860a.hashCode() ^ 1000003;
    }

    @NonNull
    public String toString() {
        return "Encoding{name=\"" + this.f209860a + "\"}";
    }
}
