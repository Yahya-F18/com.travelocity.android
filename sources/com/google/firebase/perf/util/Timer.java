package com.google.firebase.perf.util;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import java.util.concurrent.TimeUnit;

/* loaded from: classes10.dex */
public class Timer implements Parcelable {
    public static final Parcelable.Creator<Timer> CREATOR = new C19406a();

    /* renamed from: d */
    public long f64109d;

    /* renamed from: e */
    public long f64110e;

    /* renamed from: com.google.firebase.perf.util.Timer$a */
    public class C19406a implements Parcelable.Creator<Timer> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Timer createFromParcel(Parcel parcel) {
            return new Timer(parcel, (C19406a) null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Timer[] newArray(int i14) {
            return new Timer[i14];
        }
    }

    public /* synthetic */ Timer(Parcel parcel, C19406a c19406a) {
        this(parcel);
    }

    /* renamed from: a */
    public static long m53714a() {
        return TimeUnit.NANOSECONDS.toMicros(SystemClock.elapsedRealtimeNanos());
    }

    /* renamed from: f */
    public static Timer m53715f(long j14) {
        long micros = TimeUnit.MILLISECONDS.toMicros(j14);
        return new Timer(m53716h() + (micros - m53714a()), micros);
    }

    /* renamed from: h */
    public static long m53716h() {
        return TimeUnit.MILLISECONDS.toMicros(System.currentTimeMillis());
    }

    /* renamed from: b */
    public long m53717b() {
        return this.f64109d + m53718c();
    }

    /* renamed from: c */
    public long m53718c() {
        return m53719d(new Timer());
    }

    /* renamed from: d */
    public long m53719d(@NonNull Timer timer) {
        return timer.f64110e - this.f64110e;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public long m53720e() {
        return this.f64109d;
    }

    /* renamed from: g */
    public void m53721g() {
        this.f64109d = m53716h();
        this.f64110e = m53714a();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeLong(this.f64109d);
        parcel.writeLong(this.f64110e);
    }

    public Timer() {
        this(m53716h(), m53714a());
    }

    public Timer(long j14, long j15) {
        this.f64109d = j14;
        this.f64110e = j15;
    }

    public Timer(Parcel parcel) {
        this(parcel.readLong(), parcel.readLong());
    }
}
