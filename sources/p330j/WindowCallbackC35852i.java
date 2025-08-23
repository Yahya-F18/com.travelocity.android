package p330j;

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
import java.util.List;

/* compiled from: WindowCallbackWrapper.java */
/* renamed from: j.i */
/* loaded from: classes.dex */
public class WindowCallbackC35852i implements Window.Callback {

    /* renamed from: d */
    public final Window.Callback f137268d;

    /* compiled from: WindowCallbackWrapper.java */
    /* renamed from: j.i$a */
    public static class a {
        /* renamed from: a */
        public static boolean m107209a(Window.Callback callback, SearchEvent searchEvent) {
            return callback.onSearchRequested(searchEvent);
        }

        /* renamed from: b */
        public static ActionMode m107210b(Window.Callback callback, ActionMode.Callback callback2, int i14) {
            return callback.onWindowStartingActionMode(callback2, i14);
        }
    }

    /* compiled from: WindowCallbackWrapper.java */
    /* renamed from: j.i$b */
    public static class b {
        /* renamed from: a */
        public static void m107211a(Window.Callback callback, List<KeyboardShortcutGroup> list, Menu menu, int i14) {
            callback.onProvideKeyboardShortcuts(list, menu, i14);
        }
    }

    /* compiled from: WindowCallbackWrapper.java */
    /* renamed from: j.i$c */
    public static class c {
        /* renamed from: a */
        public static void m107212a(Window.Callback callback, boolean z14) {
            callback.onPointerCaptureChanged(z14);
        }
    }

    public WindowCallbackC35852i(Window.Callback callback) {
        if (callback == null) {
            throw new IllegalArgumentException("Window callback may not be null");
        }
        this.f137268d = callback;
    }

    /* renamed from: a */
    public final Window.Callback m107208a() {
        return this.f137268d;
    }

    @Override // android.view.Window.Callback
    public boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.f137268d.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.f137268d.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.f137268d.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.f137268d.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.f137268d.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.f137268d.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public void onActionModeFinished(ActionMode actionMode) {
        this.f137268d.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onActionModeStarted(ActionMode actionMode) {
        this.f137268d.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public void onAttachedToWindow() {
        this.f137268d.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onCreatePanelMenu(int i14, Menu menu) {
        return this.f137268d.onCreatePanelMenu(i14, menu);
    }

    @Override // android.view.Window.Callback
    public View onCreatePanelView(int i14) {
        return this.f137268d.onCreatePanelView(i14);
    }

    @Override // android.view.Window.Callback
    public void onDetachedFromWindow() {
        this.f137268d.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public boolean onMenuItemSelected(int i14, MenuItem menuItem) {
        return this.f137268d.onMenuItemSelected(i14, menuItem);
    }

    @Override // android.view.Window.Callback
    public boolean onMenuOpened(int i14, Menu menu) {
        return this.f137268d.onMenuOpened(i14, menu);
    }

    @Override // android.view.Window.Callback
    public void onPanelClosed(int i14, Menu menu) {
        this.f137268d.onPanelClosed(i14, menu);
    }

    @Override // android.view.Window.Callback
    public void onPointerCaptureChanged(boolean z14) {
        c.m107212a(this.f137268d, z14);
    }

    @Override // android.view.Window.Callback
    public boolean onPreparePanel(int i14, View view, Menu menu) {
        return this.f137268d.onPreparePanel(i14, view, menu);
    }

    @Override // android.view.Window.Callback
    public void onProvideKeyboardShortcuts(List<KeyboardShortcutGroup> list, Menu menu, int i14) {
        b.m107211a(this.f137268d, list, menu, i14);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested(SearchEvent searchEvent) {
        return a.m107209a(this.f137268d, searchEvent);
    }

    @Override // android.view.Window.Callback
    public void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.f137268d.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public void onWindowFocusChanged(boolean z14) {
        this.f137268d.onWindowFocusChanged(z14);
    }

    @Override // android.view.Window.Callback
    public ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i14) {
        return a.m107210b(this.f137268d, callback, i14);
    }

    @Override // android.view.Window.Callback
    public boolean onSearchRequested() {
        return this.f137268d.onSearchRequested();
    }
}
