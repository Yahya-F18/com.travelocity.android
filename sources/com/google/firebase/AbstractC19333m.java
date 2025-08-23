package com.google.firebase;

import android.os.SystemClock;
import androidx.annotation.NonNull;

/* compiled from: StartupTime.java */
/* renamed from: com.google.firebase.m */
/* loaded from: classes10.dex */
public abstract class AbstractC19333m {
    @NonNull
    /* renamed from: a */
    public static AbstractC19333m m53354a(long j14, long j15, long j16) {
        return new C19299a(j14, j15, j16);
    }

    @NonNull
    /* renamed from: e */
    public static AbstractC19333m m53355e() {
        return m53354a(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }

    /* renamed from: b */
    public abstract long mo53282b();

    /* renamed from: c */
    public abstract long mo53283c();

    /* renamed from: d */
    public abstract long mo53284d();
}
