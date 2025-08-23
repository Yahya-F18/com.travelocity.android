package com.salesforce.marketingcloud.location;

import android.annotation.SuppressLint;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@SuppressLint({"ShiftFlags"})
/* renamed from: com.salesforce.marketingcloud.location.b */
/* loaded from: classes11.dex */
public final class C20172b {

    /* renamed from: f */
    @NotNull
    public static final a f68849f = new a(null);

    /* renamed from: g */
    public static final int f68850g = 1;

    /* renamed from: h */
    public static final int f68851h = 2;

    /* renamed from: i */
    public static final int f68852i = 4;

    /* renamed from: a */
    @NotNull
    private final String f68853a;

    /* renamed from: b */
    private final float f68854b;

    /* renamed from: c */
    private final double f68855c;

    /* renamed from: d */
    private final double f68856d;

    /* renamed from: e */
    private final int f68857e;

    /* renamed from: com.salesforce.marketingcloud.location.b$a */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    /* renamed from: com.salesforce.marketingcloud.location.b$b */
    public @interface b {
    }

    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention
    /* renamed from: com.salesforce.marketingcloud.location.b$c */
    public @interface c {
    }

    public C20172b(@NotNull String id4, float f14, double d14, double d15, int i14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.f68853a = id4;
        this.f68854b = f14;
        this.f68855c = d14;
        this.f68856d = d15;
        this.f68857e = i14;
    }

    @NotNull
    /* renamed from: a */
    public final String m58190a() {
        return this.f68853a;
    }

    /* renamed from: b */
    public final float m58191b() {
        return this.f68854b;
    }

    /* renamed from: c */
    public final double m58192c() {
        return this.f68855c;
    }

    /* renamed from: d */
    public final double m58193d() {
        return this.f68856d;
    }

    /* renamed from: e */
    public final int m58194e() {
        return this.f68857e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20172b)) {
            return false;
        }
        C20172b c20172b = (C20172b) obj;
        return Intrinsics.m123810e(this.f68853a, c20172b.f68853a) && Float.compare(this.f68854b, c20172b.f68854b) == 0 && Double.compare(this.f68855c, c20172b.f68855c) == 0 && Double.compare(this.f68856d, c20172b.f68856d) == 0 && this.f68857e == c20172b.f68857e;
    }

    @NotNull
    /* renamed from: f */
    public final String m58195f() {
        return this.f68853a;
    }

    /* renamed from: g */
    public final double m58196g() {
        return this.f68855c;
    }

    /* renamed from: h */
    public final double m58197h() {
        return this.f68856d;
    }

    public int hashCode() {
        return (((((((this.f68853a.hashCode() * 31) + Float.hashCode(this.f68854b)) * 31) + Double.hashCode(this.f68855c)) * 31) + Double.hashCode(this.f68856d)) * 31) + Integer.hashCode(this.f68857e);
    }

    /* renamed from: i */
    public final float m58198i() {
        return this.f68854b;
    }

    /* renamed from: j */
    public final int m58199j() {
        return this.f68857e;
    }

    @NotNull
    public String toString() {
        return "GeofenceRegion(id=" + this.f68853a + ", radius=" + this.f68854b + ", latitude=" + this.f68855c + ", longitude=" + this.f68856d + ", transition=" + this.f68857e + ")";
    }

    @NotNull
    /* renamed from: a */
    public final C20172b m58189a(@NotNull String id4, float f14, double d14, double d15, int i14) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new C20172b(id4, f14, d14, d15, i14);
    }

    /* renamed from: a */
    public static /* synthetic */ C20172b m58188a(C20172b c20172b, String str, float f14, double d14, double d15, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = c20172b.f68853a;
        }
        if ((i15 & 2) != 0) {
            f14 = c20172b.f68854b;
        }
        if ((i15 & 4) != 0) {
            d14 = c20172b.f68855c;
        }
        if ((i15 & 8) != 0) {
            d15 = c20172b.f68856d;
        }
        if ((i15 & 16) != 0) {
            i14 = c20172b.f68857e;
        }
        int i16 = i14;
        double d16 = d15;
        return c20172b.m58189a(str, f14, d14, d16, i16);
    }
}
