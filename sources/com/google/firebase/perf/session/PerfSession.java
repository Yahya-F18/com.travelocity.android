package com.google.firebase.perf.session;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import bp3.C6838a;
import com.expedia.flights.shared.FlightsConstants;
import com.google.firebase.perf.util.Timer;
import cp3.C20438k;
import cp3.EnumC20439l;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ro3.C65782a;

/* loaded from: classes10.dex */
public class PerfSession implements Parcelable {
    public static final Parcelable.Creator<PerfSession> CREATOR = new C19404a();

    /* renamed from: d */
    public final String f64105d;

    /* renamed from: e */
    public final Timer f64106e;

    /* renamed from: f */
    public boolean f64107f;

    /* renamed from: com.google.firebase.perf.session.PerfSession$a */
    public class C19404a implements Parcelable.Creator<PerfSession> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PerfSession createFromParcel(@NonNull Parcel parcel) {
            return new PerfSession(parcel, (C19404a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public PerfSession[] newArray(int i14) {
            return new PerfSession[i14];
        }
    }

    public /* synthetic */ PerfSession(Parcel parcel, C19404a c19404a) {
        this(parcel);
    }

    /* renamed from: b */
    public static C20438k[] m53697b(@NonNull List<PerfSession> list) {
        if (list.isEmpty()) {
            return null;
        }
        C20438k[] c20438kArr = new C20438k[list.size()];
        C20438k c20438kM53700a = list.get(0).m53700a();
        boolean z14 = false;
        for (int i14 = 1; i14 < list.size(); i14++) {
            C20438k c20438kM53700a2 = list.get(i14).m53700a();
            if (z14 || !list.get(i14).m53704g()) {
                c20438kArr[i14] = c20438kM53700a2;
            } else {
                c20438kArr[0] = c20438kM53700a2;
                c20438kArr[i14] = c20438kM53700a;
                z14 = true;
            }
        }
        if (!z14) {
            c20438kArr[0] = c20438kM53700a;
        }
        return c20438kArr;
    }

    /* renamed from: c */
    public static PerfSession m53698c(@NonNull String str) {
        PerfSession perfSession = new PerfSession(str.replace(FlightsConstants.MINUS_OPERATOR, ""), new C6838a());
        perfSession.m53706i(m53699j());
        return perfSession;
    }

    /* renamed from: j */
    public static boolean m53699j() {
        C65782a c65782aM206465g = C65782a.m206465g();
        return c65782aM206465g.m206476K() && Math.random() < c65782aM206465g.m206469D();
    }

    /* renamed from: a */
    public C20438k m53700a() {
        C20438k.c cVarM59603i = C20438k.m59596n().m59603i(this.f64105d);
        if (this.f64107f) {
            cVarM59603i.m59602h(EnumC20439l.GAUGES_AND_SYSTEM_EVENTS);
        }
        return cVarM59603i.build();
    }

    /* renamed from: d */
    public Timer m53701d() {
        return this.f64106e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public boolean m53702e() {
        return this.f64107f;
    }

    /* renamed from: f */
    public boolean m53703f() {
        return TimeUnit.MICROSECONDS.toMinutes(this.f64106e.m53718c()) > C65782a.m206465g().m206466A();
    }

    /* renamed from: g */
    public boolean m53704g() {
        return this.f64107f;
    }

    /* renamed from: h */
    public String m53705h() {
        return this.f64105d;
    }

    /* renamed from: i */
    public void m53706i(boolean z14) {
        this.f64107f = z14;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeString(this.f64105d);
        parcel.writeByte(this.f64107f ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f64106e, 0);
    }

    public PerfSession(String str, C6838a c6838a) {
        this.f64107f = false;
        this.f64105d = str;
        this.f64106e = c6838a.m29472a();
    }

    public PerfSession(@NonNull Parcel parcel) {
        this.f64107f = false;
        this.f64105d = parcel.readString();
        this.f64107f = parcel.readByte() != 0;
        this.f64106e = (Timer) parcel.readParcelable(Timer.class.getClassLoader());
    }
}
