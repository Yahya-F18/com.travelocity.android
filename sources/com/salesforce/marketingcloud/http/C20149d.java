package com.salesforce.marketingcloud.http;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.salesforce.marketingcloud.http.d */
/* loaded from: classes11.dex */
public final class C20149d implements Parcelable {

    /* renamed from: a */
    private final int f68761a;

    /* renamed from: b */
    private final String f68762b;

    /* renamed from: c */
    private final String f68763c;

    /* renamed from: d */
    private final long f68764d;

    /* renamed from: e */
    private final long f68765e;

    /* renamed from: f */
    @NotNull
    private final Map<String, List<String>> f68766f;

    /* renamed from: g */
    @NotNull
    public static final b f68760g = new b(null);

    @NotNull
    public static final Parcelable.Creator<C20149d> CREATOR = new c();

    /* renamed from: com.salesforce.marketingcloud.http.d$a */
    public static final class a {

        /* renamed from: a */
        private int f68767a;

        /* renamed from: b */
        private String f68768b;

        /* renamed from: c */
        private String f68769c;

        /* renamed from: d */
        private long f68770d;

        /* renamed from: e */
        private long f68771e;

        /* renamed from: f */
        private Map<String, ? extends List<String>> f68772f;

        @NotNull
        /* renamed from: a */
        public final a m58032a(@NotNull String body) {
            Intrinsics.checkNotNullParameter(body, "body");
            this.f68768b = body;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final a m58036b(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.f68769c = message;
            return this;
        }

        @NotNull
        /* renamed from: a */
        public final C20149d m58034a() {
            int i14 = this.f68767a;
            String str = this.f68768b;
            String str2 = this.f68769c;
            long j14 = this.f68770d;
            long j15 = this.f68771e;
            Map<String, ? extends List<String>> mapM123590j = this.f68772f;
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            return new C20149d(i14, str, str2, j14, j15, mapM123590j);
        }

        @NotNull
        /* renamed from: b */
        public final a m58035b(long j14) {
            this.f68770d = j14;
            return this;
        }

        @NotNull
        /* renamed from: a */
        public final a m58030a(int i14) {
            this.f68767a = i14;
            return this;
        }

        @NotNull
        /* renamed from: a */
        public final a m58031a(long j14) {
            this.f68771e = j14;
            return this;
        }

        @NotNull
        /* renamed from: a */
        public final a m58033a(@NotNull Map<String, ? extends List<String>> headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.f68772f = headers;
            return this;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.http.d$b */
    public static final class b {
        private b() {
        }

        @NotNull
        /* renamed from: a */
        public final a m58037a() {
            return new a();
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C20149d m58038a(@NotNull String message, int i14) {
            Intrinsics.checkNotNullParameter(message, "message");
            long jCurrentTimeMillis = System.currentTimeMillis();
            return m58037a().m58030a(i14).m58036b(message).m58035b(jCurrentTimeMillis).m58031a(jCurrentTimeMillis).m58034a();
        }
    }

    /* renamed from: com.salesforce.marketingcloud.http.d$c */
    public static final class c implements Parcelable.Creator<C20149d> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C20149d createFromParcel(@NotNull Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i14 = parcel.readInt();
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j14 = parcel.readLong();
            long j15 = parcel.readLong();
            int i15 = parcel.readInt();
            LinkedHashMap linkedHashMap = new LinkedHashMap(i15);
            for (int i16 = 0; i16 != i15; i16++) {
                linkedHashMap.put(parcel.readString(), parcel.createStringArrayList());
            }
            return new C20149d(i14, string, string2, j14, j15, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C20149d[] newArray(int i14) {
            return new C20149d[i14];
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20149d(int i14, String str, String str2, long j14, long j15, @NotNull Map<String, ? extends List<String>> headers) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.f68761a = i14;
        this.f68762b = str;
        this.f68763c = str2;
        this.f68764d = j14;
        this.f68765e = j15;
        this.f68766f = headers;
    }

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final C20149d m58021a(@NotNull String str, int i14) {
        return f68760g.m58038a(str, i14);
    }

    /* renamed from: b */
    public final int m58023b() {
        return this.f68761a;
    }

    /* renamed from: c */
    public final long m58024c() {
        return this.f68765e;
    }

    @NotNull
    /* renamed from: d */
    public final Map<String, List<String>> m58025d() {
        return this.f68766f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public final String m58026e() {
        return this.f68763c;
    }

    /* renamed from: f */
    public final long m58027f() {
        return this.f68764d;
    }

    /* renamed from: g */
    public final boolean m58028g() {
        int i14 = this.f68761a;
        return 200 <= i14 && i14 < 300;
    }

    /* renamed from: h */
    public final long m58029h() {
        return this.f68765e - this.f68764d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i14) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.f68761a);
        out.writeString(this.f68762b);
        out.writeString(this.f68763c);
        out.writeLong(this.f68764d);
        out.writeLong(this.f68765e);
        Map<String, List<String>> map = this.f68766f;
        out.writeInt(map.size());
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            out.writeString(entry.getKey());
            out.writeStringList(entry.getValue());
        }
    }

    /* renamed from: a */
    public final String m58022a() {
        return this.f68762b;
    }
}
