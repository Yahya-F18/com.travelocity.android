package com.quantummetric.instrument.internal;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;

/* renamed from: com.quantummetric.instrument.internal.cu */
/* loaded from: classes11.dex */
public final class C19981cu {

    /* renamed from: a */
    private InterfaceC19913ai f67228a;

    /* renamed from: b */
    private C19984cx f67229b;

    /* renamed from: c */
    private int f67230c = 0;

    /* renamed from: d */
    private int f67231d = 0;

    /* renamed from: e */
    private boolean f67232e = false;

    /* renamed from: f */
    private boolean f67233f = false;

    /* renamed from: g */
    private boolean f67234g;

    public C19981cu(C19984cx c19984cx, InterfaceC19913ai interfaceC19913ai) throws NullPointerException {
        c19984cx.getClass();
        this.f67228a = interfaceC19913ai;
        this.f67229b = c19984cx;
    }

    /* renamed from: a */
    public final void m56724a() {
        this.f67232e = true;
        m56721a(false);
        if (this.f67234g) {
            return;
        }
        C19911ag.m56196a(new Runnable() { // from class: com.quantummetric.instrument.internal.cu.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (C19981cu.this.f67231d != C19981cu.this.f67230c) {
                        C19981cu.this.m56721a(true);
                    }
                } catch (Exception unused) {
                }
            }
        }, 50);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.quantummetric.instrument.internal.cu$2] */
    /* renamed from: a */
    public final void m56725a(Bitmap bitmap, C19949bq c19949bq, final InterfaceC19990db<String> interfaceC19990db) {
        this.f67230c++;
        this.f67229b.m56793a(bitmap, c19949bq, (InterfaceC19990db<String>) new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.cu.2
            @Override // com.quantummetric.instrument.internal.InterfaceC19990db
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo56149a(String str) {
                C19981cu.this.m56720a(str, interfaceC19990db);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.quantummetric.instrument.internal.cu$1] */
    /* renamed from: a */
    public final void m56726a(C19963cc c19963cc, Drawable drawable, String str, final InterfaceC19990db<String> interfaceC19990db) {
        this.f67230c++;
        this.f67229b.m56794a(c19963cc, drawable, str, (InterfaceC19990db<String>) new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.cu.1
            @Override // com.quantummetric.instrument.internal.InterfaceC19990db
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ void mo56149a(String str2) {
                C19981cu.this.m56720a(str2, interfaceC19990db);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m56720a(String str, InterfaceC19990db<String> interfaceC19990db) {
        try {
            this.f67231d++;
            if (interfaceC19990db != null) {
                interfaceC19990db.mo56149a(str);
            }
            m56721a(false);
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m56721a(boolean z14) {
        try {
            if (!this.f67234g && (z14 || (!this.f67233f && this.f67232e && this.f67230c == this.f67231d))) {
                this.f67234g = true;
                InterfaceC19913ai interfaceC19913ai = this.f67228a;
                if (interfaceC19913ai != null) {
                    interfaceC19913ai.mo56202a();
                }
                this.f67233f = true;
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
