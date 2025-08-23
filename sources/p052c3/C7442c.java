package p052c3;

import android.graphics.Insets;
import android.graphics.Rect;
import androidx.annotation.NonNull;

/* compiled from: Insets.java */
/* renamed from: c3.c */
/* loaded from: classes.dex */
public final class C7442c {

    /* renamed from: e */
    @NonNull
    public static final C7442c f38451e = new C7442c(0, 0, 0, 0);

    /* renamed from: a */
    public final int f38452a;

    /* renamed from: b */
    public final int f38453b;

    /* renamed from: c */
    public final int f38454c;

    /* renamed from: d */
    public final int f38455d;

    /* compiled from: Insets.java */
    /* renamed from: c3.c$a */
    public static class a {
        /* renamed from: a */
        public static Insets m31285a(int i14, int i15, int i16, int i17) {
            return Insets.of(i14, i15, i16, i17);
        }
    }

    public C7442c(int i14, int i15, int i16, int i17) {
        this.f38452a = i14;
        this.f38453b = i15;
        this.f38454c = i16;
        this.f38455d = i17;
    }

    @NonNull
    /* renamed from: a */
    public static C7442c m31280a(@NonNull C7442c c7442c, @NonNull C7442c c7442c2) {
        return m31281b(Math.max(c7442c.f38452a, c7442c2.f38452a), Math.max(c7442c.f38453b, c7442c2.f38453b), Math.max(c7442c.f38454c, c7442c2.f38454c), Math.max(c7442c.f38455d, c7442c2.f38455d));
    }

    @NonNull
    /* renamed from: b */
    public static C7442c m31281b(int i14, int i15, int i16, int i17) {
        return (i14 == 0 && i15 == 0 && i16 == 0 && i17 == 0) ? f38451e : new C7442c(i14, i15, i16, i17);
    }

    @NonNull
    /* renamed from: c */
    public static C7442c m31282c(@NonNull Rect rect) {
        return m31281b(rect.left, rect.top, rect.right, rect.bottom);
    }

    @NonNull
    /* renamed from: d */
    public static C7442c m31283d(@NonNull Insets insets) {
        return m31281b(insets.left, insets.top, insets.right, insets.bottom);
    }

    @NonNull
    /* renamed from: e */
    public Insets m31284e() {
        return a.m31285a(this.f38452a, this.f38453b, this.f38454c, this.f38455d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7442c.class != obj.getClass()) {
            return false;
        }
        C7442c c7442c = (C7442c) obj;
        return this.f38455d == c7442c.f38455d && this.f38452a == c7442c.f38452a && this.f38454c == c7442c.f38454c && this.f38453b == c7442c.f38453b;
    }

    public int hashCode() {
        return (((((this.f38452a * 31) + this.f38453b) * 31) + this.f38454c) * 31) + this.f38455d;
    }

    @NonNull
    public String toString() {
        return "Insets{left=" + this.f38452a + ", top=" + this.f38453b + ", right=" + this.f38454c + ", bottom=" + this.f38455d + '}';
    }
}
