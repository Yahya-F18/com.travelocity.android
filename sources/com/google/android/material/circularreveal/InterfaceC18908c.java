package com.google.android.material.circularreveal;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
import androidx.annotation.NonNull;
import sl3.C69304a;

/* compiled from: CircularRevealWidget.java */
/* renamed from: com.google.android.material.circularreveal.c */
/* loaded from: classes10.dex */
public interface InterfaceC18908c {

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.c$b */
    public static class b implements TypeEvaluator<e> {

        /* renamed from: b */
        public static final TypeEvaluator<e> f61923b = new b();

        /* renamed from: a */
        public final e f61924a = new e();

        @Override // android.animation.TypeEvaluator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e evaluate(float f14, @NonNull e eVar, @NonNull e eVar2) {
            this.f61924a.m50612a(C69304a.m216515c(eVar.f61927a, eVar2.f61927a, f14), C69304a.m216515c(eVar.f61928b, eVar2.f61928b, f14), C69304a.m216515c(eVar.f61929c, eVar2.f61929c, f14));
            return this.f61924a;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.c$c */
    public static class c extends Property<InterfaceC18908c, e> {

        /* renamed from: a */
        public static final Property<InterfaceC18908c, e> f61925a = new c("circularReveal");

        public c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public e get(@NonNull InterfaceC18908c interfaceC18908c) {
            return interfaceC18908c.getRevealInfo();
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull InterfaceC18908c interfaceC18908c, e eVar) {
            interfaceC18908c.setRevealInfo(eVar);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.c$d */
    public static class d extends Property<InterfaceC18908c, Integer> {

        /* renamed from: a */
        public static final Property<InterfaceC18908c, Integer> f61926a = new d("circularRevealScrimColor");

        public d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer get(@NonNull InterfaceC18908c interfaceC18908c) {
            return Integer.valueOf(interfaceC18908c.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void set(@NonNull InterfaceC18908c interfaceC18908c, @NonNull Integer num) {
            interfaceC18908c.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: com.google.android.material.circularreveal.c$e */
    public static class e {

        /* renamed from: a */
        public float f61927a;

        /* renamed from: b */
        public float f61928b;

        /* renamed from: c */
        public float f61929c;

        /* renamed from: a */
        public void m50612a(float f14, float f15, float f16) {
            this.f61927a = f14;
            this.f61928b = f15;
            this.f61929c = f16;
        }

        public e() {
        }

        public e(float f14, float f15, float f16) {
            this.f61927a = f14;
            this.f61928b = f15;
            this.f61929c = f16;
        }
    }

    /* renamed from: a */
    void mo50603a();

    /* renamed from: b */
    void mo50604b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i14);

    void setRevealInfo(e eVar);
}
