package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.NonNull;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.File;
import p235fa.C26633b;
import p235fa.C26638g;
import p235fa.C26639h;
import p235fa.InterfaceC26636e;
import p235fa.InterfaceC26637f;
import p308i3.C33558p;

/* compiled from: L.java */
/* renamed from: com.airbnb.lottie.c */
/* loaded from: classes12.dex */
public class C8608c {

    /* renamed from: a */
    public static boolean f43606a = false;

    /* renamed from: b */
    public static boolean f43607b = false;

    /* renamed from: c */
    public static boolean f43608c = true;

    /* renamed from: d */
    public static boolean f43609d = true;

    /* renamed from: e */
    public static String[] f43610e;

    /* renamed from: f */
    public static long[] f43611f;

    /* renamed from: g */
    public static int f43612g;

    /* renamed from: h */
    public static int f43613h;

    /* renamed from: i */
    public static InterfaceC26637f f43614i;

    /* renamed from: j */
    public static InterfaceC26636e f43615j;

    /* renamed from: k */
    public static volatile C26639h f43616k;

    /* renamed from: l */
    public static volatile C26638g f43617l;

    /* compiled from: L.java */
    /* renamed from: com.airbnb.lottie.c$a */
    public class a implements InterfaceC26636e {

        /* renamed from: a */
        public final /* synthetic */ Context f43618a;

        public a(Context context) {
            this.f43618a = context;
        }

        @Override // p235fa.InterfaceC26636e
        @NonNull
        /* renamed from: a */
        public File mo34840a() {
            return new File(this.f43618a.getCacheDir(), "lottie_network_cache");
        }
    }

    /* renamed from: a */
    public static void m34835a(String str) {
        if (f43607b) {
            int i14 = f43612g;
            if (i14 == 20) {
                f43613h++;
                return;
            }
            f43610e[i14] = str;
            f43611f[i14] = System.nanoTime();
            C33558p.m99682a(str);
            f43612g++;
        }
    }

    /* renamed from: b */
    public static float m34836b(String str) {
        int i14 = f43613h;
        if (i14 > 0) {
            f43613h = i14 - 1;
            return 0.0f;
        }
        if (!f43607b) {
            return 0.0f;
        }
        int i15 = f43612g - 1;
        f43612g = i15;
        if (i15 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f43610e[i15])) {
            C33558p.m99683b();
            return (System.nanoTime() - f43611f[f43612g]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f43610e[f43612g] + TypeaheadConstants.DOT_VALUE);
    }

    /* renamed from: c */
    public static boolean m34837c() {
        return f43609d;
    }

    /* renamed from: d */
    public static C26638g m34838d(@NonNull Context context) {
        C26638g c26638g;
        if (!f43608c) {
            return null;
        }
        Context applicationContext = context.getApplicationContext();
        C26638g c26638g2 = f43617l;
        if (c26638g2 != null) {
            return c26638g2;
        }
        synchronized (C26638g.class) {
            try {
                c26638g = f43617l;
                if (c26638g == null) {
                    InterfaceC26636e aVar = f43615j;
                    if (aVar == null) {
                        aVar = new a(applicationContext);
                    }
                    c26638g = new C26638g(aVar);
                    f43617l = c26638g;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c26638g;
    }

    @NonNull
    /* renamed from: e */
    public static C26639h m34839e(@NonNull Context context) {
        C26639h c26639h;
        C26639h c26639h2 = f43616k;
        if (c26639h2 != null) {
            return c26639h2;
        }
        synchronized (C26639h.class) {
            try {
                c26639h = f43616k;
                if (c26639h == null) {
                    C26638g c26638gM34838d = m34838d(context);
                    InterfaceC26637f c26633b = f43614i;
                    if (c26633b == null) {
                        c26633b = new C26633b();
                    }
                    c26639h = new C26639h(c26638gM34838d, c26633b);
                    f43616k = c26639h;
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c26639h;
    }
}
