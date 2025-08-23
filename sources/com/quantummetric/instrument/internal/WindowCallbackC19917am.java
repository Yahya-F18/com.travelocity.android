package com.quantummetric.instrument.internal;

import android.annotation.TargetApi;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.KeyboardShortcutGroup;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import com.quantummetric.instrument.QuantumMetric;
import com.quantummetric.instrument.internal.C19931b;
import java.util.List;

/* renamed from: com.quantummetric.instrument.internal.am */
/* loaded from: classes11.dex */
public final class WindowCallbackC19917am implements Window.Callback {

    /* renamed from: a */
    private static int f66748a = 0;

    /* renamed from: b */
    private static int f66749b = 0;

    /* renamed from: c */
    private static float f66750c = 0.0f;

    /* renamed from: d */
    private static int f66751d = 0;

    /* renamed from: e */
    private static long f66752e = 0;

    /* renamed from: f */
    private static boolean f66753f = false;

    /* renamed from: g */
    private static String f66754g = "";

    /* renamed from: h */
    private static int f66755h;

    /* renamed from: i */
    private static long f66756i;

    /* renamed from: j */
    private static float f66757j;

    /* renamed from: k */
    private static float f66758k;

    /* renamed from: l */
    private static int f66759l;

    /* renamed from: n */
    private static long f66760n;

    /* renamed from: o */
    private static long f66761o;

    /* renamed from: p */
    private static long f66762p;

    /* renamed from: q */
    private final Window.Callback f66764q;

    /* renamed from: r */
    private final C19931b.AnonymousClass9 f66765r;

    /* renamed from: s */
    private final float[] f66766s = {-1.0f, -1.0f};

    /* renamed from: m */
    private final double f66763m = C20020ed.m57182a(40.0d);

    public WindowCallbackC19917am(Window window, C19931b.AnonymousClass9 anonymousClass9) {
        this.f66764q = window.getCallback();
        this.f66765r = anonymousClass9;
    }

    /* renamed from: a */
    public static void m56301a() {
        f66748a = 0;
        f66749b = 0;
        f66750c = 0.0f;
        f66760n = 0L;
        f66761o = 0L;
        f66762p = 0L;
    }

    /* renamed from: b */
    public static void m56305b() {
        m56304a(true);
        f66748a = 0;
        f66749b = 0;
        f66750c = 0.0f;
        f66760n = 0L;
        f66761o = 0L;
        f66762p = 0L;
        m56304a(false);
    }

    /* renamed from: c */
    public static void m56307c() {
        f66752e = System.currentTimeMillis();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.dispatchGenericMotionEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!C20014dz.m57169b() && keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 4) {
            C20012dx.m57161a(-30, "", null, new C19991dc[0]);
        }
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.dispatchKeyShortcutEvent(keyEvent);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f9 A[Catch: all -> 0x0189, TryCatch #0 {all -> 0x0189, blocks: (B:8:0x001b, B:10:0x0024, B:12:0x002a, B:14:0x0030, B:16:0x0036, B:18:0x0044, B:19:0x004a, B:29:0x00b2, B:31:0x00b6, B:33:0x00bc, B:35:0x00c4, B:37:0x00ca, B:40:0x00f1, B:42:0x00f9, B:44:0x010b, B:46:0x0120, B:49:0x012c, B:51:0x0132, B:53:0x0140, B:55:0x0152, B:57:0x0161, B:60:0x016c, B:62:0x0174, B:66:0x017b, B:68:0x0182, B:70:0x0186, B:59:0x016a, B:38:0x00ce, B:39:0x00d0, B:23:0x00a1, B:26:0x00aa), top: B:73:0x001b }] */
    @Override // android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.WindowCallbackC19917am.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.dispatchTrackballEvent(motionEvent);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onActionModeFinished(actionMode);
        }
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onActionModeStarted(actionMode);
        }
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onAttachedToWindow();
        }
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i14, Menu menu) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.onCreatePanelMenu(i14, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i14) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.onCreatePanelView(i14);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onDetachedFromWindow();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i14, MenuItem menuItem) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.onMenuItemSelected(i14, menuItem);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i14, Menu menu) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.onMenuOpened(i14, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i14, Menu menu) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onPanelClosed(i14, menu);
        }
    }

    @Override // android.view.Window.Callback
    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    public final void onPointerCaptureChanged(boolean z14) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onPointerCaptureChanged(z14);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i14, View view, Menu menu) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.onPreparePanel(i14, view, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    @TargetApi(24)
    public final void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i14) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onProvideKeyboardShortcuts(list, menu, i14);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.onSearchRequested();
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onWindowAttributesChanged(layoutParams);
        }
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z14) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            callback.onWindowFocusChanged(z14);
        }
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        Window.Callback callback2 = this.f66764q;
        if (callback2 != null) {
            return callback2.onWindowStartingActionMode(callback);
        }
        return null;
    }

    /* renamed from: a */
    public static void m56302a(int i14) {
        f66749b += i14;
        m56304a(false);
    }

    /* renamed from: b */
    public static void m56306b(boolean z14) {
        f66753f = z14;
    }

    @Override // android.view.Window.Callback
    @TargetApi(ConnectionResult.API_DISABLED)
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        Window.Callback callback = this.f66764q;
        if (callback != null) {
            return callback.onSearchRequested(searchEvent);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    @TargetApi(ConnectionResult.API_DISABLED)
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i14) {
        Window.Callback callback2 = this.f66764q;
        if (callback2 != null) {
            return callback2.onWindowStartingActionMode(callback, i14);
        }
        return null;
    }

    /* renamed from: a */
    public static void m56303a(int i14, int i15) {
        if (C20014dz.m57169b()) {
            return;
        }
        f66752e = System.currentTimeMillis();
        if (f66751d == 0) {
            f66751d = Math.max(C20020ed.m57185a(), C20020ed.m57221b());
        }
        f66750c += (Math.abs(i14) + Math.abs(i15)) / f66751d;
    }

    /* renamed from: a */
    public static void m56304a(boolean z14) {
        if (C20014dz.m57169b()) {
            return;
        }
        if (f66762p == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            f66762p = jCurrentTimeMillis;
            f66761o = jCurrentTimeMillis;
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j14 = f66761o;
        if (jCurrentTimeMillis2 - j14 < ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY) {
            f66760n += jCurrentTimeMillis2 - j14;
        }
        if (z14 || jCurrentTimeMillis2 - f66762p > ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY) {
            long j15 = f66760n / 1000;
            if (j15 > 0 || f66749b > 0) {
                f66762p = jCurrentTimeMillis2;
                QuantumMetric.sendOutOfBandData("e", Long.valueOf(j15));
                QuantumMetric.sendOutOfBandData("s", Float.valueOf(f66750c));
                QuantumMetric.sendOutOfBandData(PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, Integer.valueOf(f66748a));
                QuantumMetric.sendOutOfBandData("k", Integer.valueOf(f66749b));
            }
        }
        if (!z14) {
            f66761o = jCurrentTimeMillis2;
        } else {
            f66762p = 0L;
            f66761o = 0L;
        }
    }
}
