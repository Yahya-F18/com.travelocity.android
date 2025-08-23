package com.google.android.play.core.appupdate;

import androidx.annotation.NonNull;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.d */
/* loaded from: classes10.dex */
public abstract class AbstractC19121d {

    /* compiled from: com.google.android.play:app-update@@2.1.0 */
    /* renamed from: com.google.android.play.core.appupdate.d$a */
    public static abstract class a {
        @NonNull
        /* renamed from: a */
        public abstract AbstractC19121d mo52133a();

        @NonNull
        /* renamed from: b */
        public abstract a mo52134b(boolean z14);
    }

    @NonNull
    /* renamed from: c */
    public static AbstractC19121d m52129c(int i14) {
        return m52130d(i14).mo52133a();
    }

    @NonNull
    /* renamed from: d */
    public static a m52130d(int i14) {
        C19170x c19170x = new C19170x();
        c19170x.m52201c(i14);
        c19170x.mo52134b(false);
        return c19170x;
    }

    /* renamed from: a */
    public abstract boolean mo52131a();

    /* renamed from: b */
    public abstract int mo52132b();
}
