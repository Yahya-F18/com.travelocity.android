package com.google.firebase.remoteconfig.internal;

import ep3.C25408j;
import ep3.InterfaceC25407i;

/* compiled from: FirebaseRemoteConfigInfoImpl.java */
/* renamed from: com.google.firebase.remoteconfig.internal.f */
/* loaded from: classes10.dex */
public class C19414f implements InterfaceC25407i {

    /* renamed from: a */
    public final long f64203a;

    /* renamed from: b */
    public final int f64204b;

    /* renamed from: c */
    public final C25408j f64205c;

    /* compiled from: FirebaseRemoteConfigInfoImpl.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.f$b */
    public static class b {

        /* renamed from: a */
        public long f64206a;

        /* renamed from: b */
        public int f64207b;

        /* renamed from: c */
        public C25408j f64208c;

        /* renamed from: a */
        public C19414f m53855a() {
            return new C19414f(this.f64206a, this.f64207b, this.f64208c);
        }

        /* renamed from: b */
        public b m53856b(C25408j c25408j) {
            this.f64208c = c25408j;
            return this;
        }

        /* renamed from: c */
        public b m53857c(int i14) {
            this.f64207b = i14;
            return this;
        }

        /* renamed from: d */
        public b m53858d(long j14) {
            this.f64206a = j14;
            return this;
        }

        public b() {
        }
    }

    /* renamed from: b */
    public static b m53853b() {
        return new b();
    }

    @Override // ep3.InterfaceC25407i
    /* renamed from: a */
    public int mo53854a() {
        return this.f64204b;
    }

    public C19414f(long j14, int i14, C25408j c25408j) {
        this.f64203a = j14;
        this.f64204b = i14;
        this.f64205c = c25408j;
    }
}
