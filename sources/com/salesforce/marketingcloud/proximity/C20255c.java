package com.salesforce.marketingcloud.proximity;

import android.os.Parcel;
import android.os.Parcelable;
import com.salesforce.marketingcloud.messages.Region;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.proximity.c */
/* loaded from: classes11.dex */
public final class C20255c implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<C20255c> CREATOR = new a();

    /* renamed from: a */
    @NotNull
    private final String f69319a;

    /* renamed from: b */
    @NotNull
    private final String f69320b;

    /* renamed from: c */
    private final int f69321c;

    /* renamed from: d */
    private final int f69322d;

    /* renamed from: com.salesforce.marketingcloud.proximity.c$a */
    public static final class a implements Parcelable.Creator<C20255c> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C20255c createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new C20255c(parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C20255c[] newArray(int i14) {
            return new C20255c[i14];
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C20255c(@NotNull Region region) throws IllegalArgumentException {
        Intrinsics.checkNotNullParameter(region, "region");
        String strM58355id = region.m58355id();
        String strProximityUuid = region.proximityUuid();
        if (strProximityUuid == null) {
            throw new IllegalArgumentException("Not a beacon region");
        }
        this(strM58355id, strProximityUuid, region.major(), region.minor());
    }

    @NotNull
    /* renamed from: a */
    public final String m58627a() {
        return this.f69319a;
    }

    @NotNull
    /* renamed from: b */
    public final String m58628b() {
        return this.f69320b;
    }

    /* renamed from: c */
    public final int m58629c() {
        return this.f69321c;
    }

    /* renamed from: d */
    public final int m58630d() {
        return this.f69322d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    /* renamed from: e */
    public final String m58631e() {
        return this.f69320b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20255c)) {
            return false;
        }
        C20255c c20255c = (C20255c) obj;
        return Intrinsics.m123810e(this.f69319a, c20255c.f69319a) && Intrinsics.m123810e(this.f69320b, c20255c.f69320b) && this.f69321c == c20255c.f69321c && this.f69322d == c20255c.f69322d;
    }

    @NotNull
    /* renamed from: f */
    public final String m58632f() {
        return this.f69319a;
    }

    /* renamed from: g */
    public final int m58633g() {
        return this.f69321c;
    }

    /* renamed from: h */
    public final int m58634h() {
        return this.f69322d;
    }

    public int hashCode() {
        return (((((this.f69319a.hashCode() * 31) + this.f69320b.hashCode()) * 31) + Integer.hashCode(this.f69321c)) * 31) + Integer.hashCode(this.f69322d);
    }

    @NotNull
    public String toString() {
        return "BeaconRegion(id=" + this.f69319a + ", guid=" + this.f69320b + ", major=" + this.f69321c + ", minor=" + this.f69322d + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i14) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.f69319a);
        out.writeString(this.f69320b);
        out.writeInt(this.f69321c);
        out.writeInt(this.f69322d);
    }

    public C20255c(@NotNull String id4, @NotNull String guid, int i14, int i15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(guid, "guid");
        this.f69319a = id4;
        this.f69320b = guid;
        this.f69321c = i14;
        this.f69322d = i15;
    }

    @NotNull
    /* renamed from: a */
    public final C20255c m58626a(@NotNull String id4, @NotNull String guid, int i14, int i15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(guid, "guid");
        return new C20255c(id4, guid, i14, i15);
    }

    /* renamed from: a */
    public static /* synthetic */ C20255c m58625a(C20255c c20255c, String str, String str2, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = c20255c.f69319a;
        }
        if ((i16 & 2) != 0) {
            str2 = c20255c.f69320b;
        }
        if ((i16 & 4) != 0) {
            i14 = c20255c.f69321c;
        }
        if ((i16 & 8) != 0) {
            i15 = c20255c.f69322d;
        }
        return c20255c.m58626a(str, str2, i14, i15);
    }
}
