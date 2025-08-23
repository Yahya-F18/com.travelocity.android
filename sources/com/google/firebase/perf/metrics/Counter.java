package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes10.dex */
public class Counter implements Parcelable {
    public static final Parcelable.Creator<Counter> CREATOR = new C19401a();

    /* renamed from: d */
    public final String f64088d;

    /* renamed from: e */
    public final AtomicLong f64089e;

    /* renamed from: com.google.firebase.perf.metrics.Counter$a */
    public class C19401a implements Parcelable.Creator<Counter> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Counter createFromParcel(Parcel parcel) {
            return new Counter(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Counter[] newArray(int i14) {
            return new Counter[i14];
        }
    }

    public /* synthetic */ Counter(Parcel parcel, C19401a c19401a) {
        this(parcel);
    }

    /* renamed from: a */
    public long m53661a() {
        return this.f64089e.get();
    }

    @NonNull
    /* renamed from: b */
    public String m53662b() {
        return this.f64088d;
    }

    /* renamed from: c */
    public void m53663c(long j14) {
        this.f64089e.addAndGet(j14);
    }

    /* renamed from: d */
    public void m53664d(long j14) {
        this.f64089e.set(j14);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeString(this.f64088d);
        parcel.writeLong(this.f64089e.get());
    }

    public Counter(@NonNull String str) {
        this.f64088d = str;
        this.f64089e = new AtomicLong(0L);
    }

    public Counter(Parcel parcel) {
        this.f64088d = parcel.readString();
        this.f64089e = new AtomicLong(parcel.readLong());
    }
}
