package com.quantummetric.instrument.internal;

import android.util.Log;
import android.view.View;
import com.quantummetric.instrument.CriticalErrorListener;
import com.quantummetric.instrument.EventListener;
import com.quantummetric.instrument.QMMaskingMap;
import com.quantummetric.instrument.SessionCookieOnChangeListener;
import java.util.Arrays;
import java.util.HashSet;

/* renamed from: com.quantummetric.instrument.internal.do */
/* loaded from: classes11.dex */
public final class C20003do {

    /* renamed from: a */
    private final C19985cy f67616a;

    public C20003do(C19985cy c19985cy) {
        this.f67616a = c19985cy;
    }

    /* renamed from: a */
    public final String m57026a() {
        if (this.f67616a.m56816b()) {
            this.f67616a.m56809C().m56706a();
            return C19994df.m56888d(this.f67616a.m56819e().m57148d());
        }
        Log.d("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        return "";
    }

    /* renamed from: b */
    public final void m57036b(View view) {
        if (this.f67616a.m56816b()) {
            C19966cf.m56629d(view);
        }
    }

    /* renamed from: c */
    public final void m57041c(View view) {
        if (this.f67616a.m56816b()) {
            C19966cf.m56630e(view);
        }
    }

    /* renamed from: a */
    public final void m57027a(View view) {
        if (this.f67616a.m56816b()) {
            C19966cf.m56627c(view);
        }
    }

    /* renamed from: b */
    public final void m57037b(EventListener<?> eventListener) {
        if (this.f67616a.m56816b()) {
            this.f67616a.m56819e().f67712a.m57366b(eventListener);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    /* renamed from: a */
    public final void m57028a(CriticalErrorListener criticalErrorListener) {
        this.f67616a.m56813a(criticalErrorListener);
    }

    /* renamed from: b */
    public final void m57038b(String str) {
        if (this.f67616a.m56816b()) {
            C20044t.m57439b(str);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    /* renamed from: a */
    public final void m57029a(EventListener<View> eventListener) {
        if (this.f67616a.m56816b()) {
            this.f67616a.m56819e().f67712a.m57364a(eventListener);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    /* renamed from: b */
    public final void m57039b(String... strArr) {
        if (this.f67616a.m56816b()) {
            this.f67616a.m56829o().m56451b(strArr);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    /* renamed from: a */
    public final void m57030a(QMMaskingMap qMMaskingMap) {
        if (this.f67616a.m56816b()) {
            this.f67616a.m56819e().m57133a(qMMaskingMap);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    /* renamed from: b */
    public final boolean m57040b(SessionCookieOnChangeListener sessionCookieOnChangeListener) {
        if (this.f67616a.m56816b()) {
            return this.f67616a.m56819e().m57146b(sessionCookieOnChangeListener);
        }
        Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        return false;
    }

    /* renamed from: a */
    public final void m57031a(SessionCookieOnChangeListener sessionCookieOnChangeListener) {
        if (this.f67616a.m56816b()) {
            this.f67616a.m56819e().m57134a(sessionCookieOnChangeListener);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    /* renamed from: a */
    public final void m57032a(String str) {
        if (this.f67616a.m56816b()) {
            C20044t.m57431a(str);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }

    /* renamed from: a */
    public final void m57033a(boolean z14) {
        if (!this.f67616a.m56816b()) {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        } else {
            C19973cm.f67145a = true;
            C19973cm.f67146b = z14;
        }
    }

    /* renamed from: a */
    public final void m57034a(boolean z14, String... strArr) {
        if (!this.f67616a.m56816b()) {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
            return;
        }
        HashSet hashSet = strArr != null ? new HashSet(Arrays.asList(strArr)) : new HashSet();
        C20011dw c20011dwM56819e = this.f67616a.m56819e();
        c20011dwM56819e.m57153i().m57495a(z14);
        c20011dwM56819e.m57153i().m57494a(hashSet);
    }

    /* renamed from: a */
    public final void m57035a(String... strArr) {
        if (this.f67616a.m56816b()) {
            this.f67616a.m56829o().m56448a(strArr);
        } else {
            Log.w("QM Native SDK", "Capture is currently uninitialized. Please call initialize and start first.");
        }
    }
}
