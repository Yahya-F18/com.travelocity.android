package androidx.customview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.annotation.NonNull;
import androidx.collection.C1742b1;
import androidx.customview.widget.C3857b;
import com.expedia.bookings.utils.Constants;
import java.util.ArrayList;
import java.util.List;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53637b;
import p438n3.C53645j;
import p438n3.C53646k;
import p438n3.C53647l;

/* compiled from: ExploreByTouchHelper.java */
/* renamed from: androidx.customview.widget.a */
/* loaded from: classes.dex */
public abstract class AbstractC3856a extends C46013a {
    private static final String DEFAULT_CLASS_NAME = "android.view.View";
    public static final int HOST_ID = -1;
    public static final int INVALID_ID = Integer.MIN_VALUE;
    private static final Rect INVALID_PARENT_BOUNDS = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
    private static final C3857b.a<C53645j> NODE_ADAPTER = new a();
    private static final C3857b.b<C1742b1<C53645j>, C53645j> SPARSE_VALUES_ADAPTER = new b();
    private final View mHost;
    private final AccessibilityManager mManager;
    private c mNodeProvider;
    private final Rect mTempScreenRect = new Rect();
    private final Rect mTempParentRect = new Rect();
    private final Rect mTempVisibleRect = new Rect();
    private final int[] mTempGlobalRect = new int[2];
    int mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
    int mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
    private int mHoveredVirtualViewId = Integer.MIN_VALUE;

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: androidx.customview.widget.a$a */
    public class a implements C3857b.a<C53645j> {
        @Override // androidx.customview.widget.C3857b.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void mo16874a(C53645j c53645j, Rect rect) {
            c53645j.m168192k(rect);
        }
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: androidx.customview.widget.a$b */
    public class b implements C3857b.b<C1742b1<C53645j>, C53645j> {
        @Override // androidx.customview.widget.C3857b.b
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public C53645j mo16876a(C1742b1<C53645j> c1742b1, int i14) {
            return c1742b1.m6003p(i14);
        }

        @Override // androidx.customview.widget.C3857b.b
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public int mo16877b(C1742b1<C53645j> c1742b1) {
            return c1742b1.m6002o();
        }
    }

    /* compiled from: ExploreByTouchHelper.java */
    /* renamed from: androidx.customview.widget.a$c */
    public class c extends C53646k {
        public c() {
        }

        @Override // p438n3.C53646k
        /* renamed from: b */
        public C53645j mo15324b(int i14) {
            return C53645j.m168123W(AbstractC3856a.this.obtainAccessibilityNodeInfo(i14));
        }

        @Override // p438n3.C53646k
        /* renamed from: d */
        public C53645j mo15325d(int i14) {
            int i15 = i14 == 2 ? AbstractC3856a.this.mAccessibilityFocusedVirtualViewId : AbstractC3856a.this.mKeyboardFocusedVirtualViewId;
            if (i15 == Integer.MIN_VALUE) {
                return null;
            }
            return mo15324b(i15);
        }

        @Override // p438n3.C53646k
        /* renamed from: f */
        public boolean mo15326f(int i14, int i15, Bundle bundle) {
            return AbstractC3856a.this.performAction(i14, i15, bundle);
        }
    }

    public AbstractC3856a(@NonNull View view) {
        if (view == null) {
            throw new IllegalArgumentException("View may not be null");
        }
        this.mHost = view;
        this.mManager = (AccessibilityManager) view.getContext().getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        view.setFocusable(true);
        if (C46023c1.m145040x(view) == 0) {
            C46023c1.m145043y0(view, 1);
        }
    }

    private boolean clearAccessibilityFocus(int i14) {
        if (this.mAccessibilityFocusedVirtualViewId != i14) {
            return false;
        }
        this.mAccessibilityFocusedVirtualViewId = Integer.MIN_VALUE;
        this.mHost.invalidate();
        sendEventForVirtualView(i14, 65536);
        return true;
    }

    private boolean clickKeyboardFocusedVirtualView() {
        int i14 = this.mKeyboardFocusedVirtualViewId;
        return i14 != Integer.MIN_VALUE && onPerformActionForVirtualView(i14, 16, null);
    }

    private AccessibilityEvent createEvent(int i14, int i15) {
        return i14 != -1 ? createEventForChild(i14, i15) : createEventForHost(i15);
    }

    private AccessibilityEvent createEventForChild(int i14, int i15) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i15);
        C53645j c53645jObtainAccessibilityNodeInfo = obtainAccessibilityNodeInfo(i14);
        accessibilityEventObtain.getText().add(c53645jObtainAccessibilityNodeInfo.m168219y());
        accessibilityEventObtain.setContentDescription(c53645jObtainAccessibilityNodeInfo.m168205r());
        accessibilityEventObtain.setScrollable(c53645jObtainAccessibilityNodeInfo.m168158P());
        accessibilityEventObtain.setPassword(c53645jObtainAccessibilityNodeInfo.m168156O());
        accessibilityEventObtain.setEnabled(c53645jObtainAccessibilityNodeInfo.m168144I());
        accessibilityEventObtain.setChecked(c53645jObtainAccessibilityNodeInfo.m168138F());
        onPopulateEventForVirtualView(i14, accessibilityEventObtain);
        if (accessibilityEventObtain.getText().isEmpty() && accessibilityEventObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain.setClassName(c53645jObtainAccessibilityNodeInfo.m168200o());
        C53647l.m168259c(accessibilityEventObtain, this.mHost, i14);
        accessibilityEventObtain.setPackageName(this.mHost.getContext().getPackageName());
        return accessibilityEventObtain;
    }

    private AccessibilityEvent createEventForHost(int i14) {
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i14);
        this.mHost.onInitializeAccessibilityEvent(accessibilityEventObtain);
        return accessibilityEventObtain;
    }

    @NonNull
    private C53645j createNodeForChild(int i14) {
        C53645j c53645jM168121U = C53645j.m168121U();
        c53645jM168121U.m168201o0(true);
        c53645jM168121U.m168204q0(true);
        c53645jM168121U.m168186g0(DEFAULT_CLASS_NAME);
        Rect rect = INVALID_PARENT_BOUNDS;
        c53645jM168121U.m168178c0(rect);
        c53645jM168121U.m168180d0(rect);
        c53645jM168121U.m168133C0(this.mHost);
        onPopulateNodeForVirtualView(i14, c53645jM168121U);
        if (c53645jM168121U.m168219y() == null && c53645jM168121U.m168205r() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        c53645jM168121U.m168192k(this.mTempParentRect);
        if (this.mTempParentRect.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int iM168188i = c53645jM168121U.m168188i();
        if ((iM168188i & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((iM168188i & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        c53645jM168121U.m168129A0(this.mHost.getContext().getPackageName());
        c53645jM168121U.m168151L0(this.mHost, i14);
        if (this.mAccessibilityFocusedVirtualViewId == i14) {
            c53645jM168121U.m168174a0(true);
            c53645jM168121U.m168173a(128);
        } else {
            c53645jM168121U.m168174a0(false);
            c53645jM168121U.m168173a(64);
        }
        boolean z14 = this.mKeyboardFocusedVirtualViewId == i14;
        if (z14) {
            c53645jM168121U.m168173a(2);
        } else if (c53645jM168121U.m168146J()) {
            c53645jM168121U.m168173a(1);
        }
        c53645jM168121U.m168206r0(z14);
        this.mHost.getLocationOnScreen(this.mTempGlobalRect);
        c53645jM168121U.m168194l(this.mTempScreenRect);
        if (this.mTempScreenRect.equals(rect)) {
            c53645jM168121U.m168192k(this.mTempScreenRect);
            if (c53645jM168121U.f214857b != -1) {
                C53645j c53645jM168121U2 = C53645j.m168121U();
                for (int i15 = c53645jM168121U.f214857b; i15 != -1; i15 = c53645jM168121U2.f214857b) {
                    c53645jM168121U2.m168135D0(this.mHost, -1);
                    c53645jM168121U2.m168178c0(INVALID_PARENT_BOUNDS);
                    onPopulateNodeForVirtualView(i15, c53645jM168121U2);
                    c53645jM168121U2.m168192k(this.mTempParentRect);
                    Rect rect2 = this.mTempScreenRect;
                    Rect rect3 = this.mTempParentRect;
                    rect2.offset(rect3.left, rect3.top);
                }
                c53645jM168121U2.m168171Y();
            }
            this.mTempScreenRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
        }
        if (this.mHost.getLocalVisibleRect(this.mTempVisibleRect)) {
            this.mTempVisibleRect.offset(this.mTempGlobalRect[0] - this.mHost.getScrollX(), this.mTempGlobalRect[1] - this.mHost.getScrollY());
            if (this.mTempScreenRect.intersect(this.mTempVisibleRect)) {
                c53645jM168121U.m168180d0(this.mTempScreenRect);
                if (isVisibleToUser(this.mTempScreenRect)) {
                    c53645jM168121U.m168168U0(true);
                }
            }
        }
        return c53645jM168121U;
    }

    @NonNull
    private C53645j createNodeForHost() {
        C53645j c53645jM168122V = C53645j.m168122V(this.mHost);
        C46023c1.m144995a0(this.mHost, c53645jM168122V);
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        if (c53645jM168122V.m168198n() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            c53645jM168122V.m168179d(this.mHost, ((Integer) arrayList.get(i14)).intValue());
        }
        return c53645jM168122V;
    }

    private C1742b1<C53645j> getAllNodes() {
        ArrayList arrayList = new ArrayList();
        getVisibleVirtualViews(arrayList);
        C1742b1<C53645j> c1742b1 = new C1742b1<>();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            c1742b1.m5999l(arrayList.get(i14).intValue(), createNodeForChild(arrayList.get(i14).intValue()));
        }
        return c1742b1;
    }

    private void getBoundsInParent(int i14, Rect rect) {
        obtainAccessibilityNodeInfo(i14).m168192k(rect);
    }

    private static Rect guessPreviouslyFocusedRect(@NonNull View view, int i14, @NonNull Rect rect) {
        int width = view.getWidth();
        int height = view.getHeight();
        if (i14 == 17) {
            rect.set(width, 0, width, height);
            return rect;
        }
        if (i14 == 33) {
            rect.set(0, height, width, height);
            return rect;
        }
        if (i14 == 66) {
            rect.set(-1, 0, -1, height);
            return rect;
        }
        if (i14 != 130) {
            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
        }
        rect.set(0, -1, width, -1);
        return rect;
    }

    private boolean isVisibleToUser(Rect rect) {
        if (rect == null || rect.isEmpty() || this.mHost.getWindowVisibility() != 0) {
            return false;
        }
        Object parent = this.mHost.getParent();
        while (parent instanceof View) {
            View view = (View) parent;
            if (view.getAlpha() <= 0.0f || view.getVisibility() != 0) {
                return false;
            }
            parent = view.getParent();
        }
        return parent != null;
    }

    private static int keyToDirection(int i14) {
        if (i14 == 19) {
            return 33;
        }
        if (i14 != 21) {
            return i14 != 22 ? 130 : 66;
        }
        return 17;
    }

    private boolean moveFocus(int i14, Rect rect) {
        C53645j c53645j;
        C1742b1<C53645j> allNodes = getAllNodes();
        int i15 = this.mKeyboardFocusedVirtualViewId;
        C53645j c53645jM5994g = i15 == Integer.MIN_VALUE ? null : allNodes.m5994g(i15);
        if (i14 == 1 || i14 == 2) {
            c53645j = (C53645j) C3857b.m16883d(allNodes, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, c53645jM5994g, i14, C46023c1.m145044z(this.mHost) == 1, false);
        } else {
            if (i14 != 17 && i14 != 33 && i14 != 66 && i14 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect2 = new Rect();
            int i16 = this.mKeyboardFocusedVirtualViewId;
            if (i16 != Integer.MIN_VALUE) {
                getBoundsInParent(i16, rect2);
            } else if (rect != null) {
                rect2.set(rect);
            } else {
                guessPreviouslyFocusedRect(this.mHost, i14, rect2);
            }
            c53645j = (C53645j) C3857b.m16882c(allNodes, SPARSE_VALUES_ADAPTER, NODE_ADAPTER, c53645jM5994g, rect2, i14);
        }
        return requestKeyboardFocusForVirtualView(c53645j != null ? allNodes.m5998k(allNodes.m5996i(c53645j)) : Integer.MIN_VALUE);
    }

    private boolean performActionForChild(int i14, int i15, Bundle bundle) {
        return i15 != 1 ? i15 != 2 ? i15 != 64 ? i15 != 128 ? onPerformActionForVirtualView(i14, i15, bundle) : clearAccessibilityFocus(i14) : requestAccessibilityFocus(i14) : clearKeyboardFocusForVirtualView(i14) : requestKeyboardFocusForVirtualView(i14);
    }

    private boolean performActionForHost(int i14, Bundle bundle) {
        return C46023c1.m144999c0(this.mHost, i14, bundle);
    }

    private boolean requestAccessibilityFocus(int i14) {
        int i15;
        if (!this.mManager.isEnabled() || !this.mManager.isTouchExplorationEnabled() || (i15 = this.mAccessibilityFocusedVirtualViewId) == i14) {
            return false;
        }
        if (i15 != Integer.MIN_VALUE) {
            clearAccessibilityFocus(i15);
        }
        this.mAccessibilityFocusedVirtualViewId = i14;
        this.mHost.invalidate();
        sendEventForVirtualView(i14, 32768);
        return true;
    }

    private void updateHoveredVirtualView(int i14) {
        int i15 = this.mHoveredVirtualViewId;
        if (i15 == i14) {
            return;
        }
        this.mHoveredVirtualViewId = i14;
        sendEventForVirtualView(i14, 128);
        sendEventForVirtualView(i15, 256);
    }

    public final boolean clearKeyboardFocusForVirtualView(int i14) {
        if (this.mKeyboardFocusedVirtualViewId != i14) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = Integer.MIN_VALUE;
        onVirtualViewKeyboardFocusChanged(i14, false);
        sendEventForVirtualView(i14, 8);
        return true;
    }

    public final boolean dispatchHoverEvent(@NonNull MotionEvent motionEvent) {
        if (this.mManager.isEnabled() && this.mManager.isTouchExplorationEnabled()) {
            int action = motionEvent.getAction();
            if (action != 7 && action != 9) {
                if (action != 10 || this.mHoveredVirtualViewId == Integer.MIN_VALUE) {
                    return false;
                }
                updateHoveredVirtualView(Integer.MIN_VALUE);
                return true;
            }
            int virtualViewAt = getVirtualViewAt(motionEvent.getX(), motionEvent.getY());
            updateHoveredVirtualView(virtualViewAt);
            if (virtualViewAt != Integer.MIN_VALUE) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchKeyEvent(@androidx.annotation.NonNull android.view.KeyEvent r7) {
        /*
            r6 = this;
            int r0 = r7.getAction()
            r1 = 0
            r2 = 1
            if (r0 == r2) goto L5d
            int r0 = r7.getKeyCode()
            r3 = 61
            r4 = 0
            if (r0 == r3) goto L46
            r3 = 66
            if (r0 == r3) goto L36
            switch(r0) {
                case 19: goto L19;
                case 20: goto L19;
                case 21: goto L19;
                case 22: goto L19;
                case 23: goto L36;
                default: goto L18;
            }
        L18:
            goto L5d
        L19:
            boolean r3 = r7.hasNoModifiers()
            if (r3 == 0) goto L5d
            int r0 = keyToDirection(r0)
            int r7 = r7.getRepeatCount()
            int r7 = r7 + r2
            r3 = r1
        L29:
            if (r1 >= r7) goto L35
            boolean r5 = r6.moveFocus(r0, r4)
            if (r5 == 0) goto L35
            int r1 = r1 + 1
            r3 = r2
            goto L29
        L35:
            return r3
        L36:
            boolean r0 = r7.hasNoModifiers()
            if (r0 == 0) goto L5d
            int r7 = r7.getRepeatCount()
            if (r7 != 0) goto L5d
            r6.clickKeyboardFocusedVirtualView()
            return r2
        L46:
            boolean r0 = r7.hasNoModifiers()
            if (r0 == 0) goto L52
            r7 = 2
            boolean r6 = r6.moveFocus(r7, r4)
            return r6
        L52:
            boolean r7 = r7.hasModifiers(r2)
            if (r7 == 0) goto L5d
            boolean r6 = r6.moveFocus(r2, r4)
            return r6
        L5d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.customview.widget.AbstractC3856a.dispatchKeyEvent(android.view.KeyEvent):boolean");
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.mAccessibilityFocusedVirtualViewId;
    }

    @Override // p423m3.C46013a
    public C53646k getAccessibilityNodeProvider(View view) {
        if (this.mNodeProvider == null) {
            this.mNodeProvider = new c();
        }
        return this.mNodeProvider;
    }

    @Deprecated
    public int getFocusedVirtualView() {
        return getAccessibilityFocusedVirtualViewId();
    }

    public final int getKeyboardFocusedVirtualViewId() {
        return this.mKeyboardFocusedVirtualViewId;
    }

    public abstract int getVirtualViewAt(float f14, float f15);

    public abstract void getVisibleVirtualViews(List<Integer> list);

    public final void invalidateRoot() {
        invalidateVirtualView(-1, 1);
    }

    public final void invalidateVirtualView(int i14) {
        invalidateVirtualView(i14, 0);
    }

    @NonNull
    public C53645j obtainAccessibilityNodeInfo(int i14) {
        return i14 == -1 ? createNodeForHost() : createNodeForChild(i14);
    }

    public final void onFocusChanged(boolean z14, int i14, Rect rect) {
        int i15 = this.mKeyboardFocusedVirtualViewId;
        if (i15 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i15);
        }
        if (z14) {
            moveFocus(i14, rect);
        }
    }

    @Override // p423m3.C46013a
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        onPopulateEventForHost(accessibilityEvent);
    }

    @Override // p423m3.C46013a
    public void onInitializeAccessibilityNodeInfo(View view, C53645j c53645j) {
        super.onInitializeAccessibilityNodeInfo(view, c53645j);
        onPopulateNodeForHost(c53645j);
    }

    public abstract boolean onPerformActionForVirtualView(int i14, int i15, Bundle bundle);

    public abstract void onPopulateNodeForVirtualView(int i14, @NonNull C53645j c53645j);

    public boolean performAction(int i14, int i15, Bundle bundle) {
        return i14 != -1 ? performActionForChild(i14, i15, bundle) : performActionForHost(i15, bundle);
    }

    public final boolean requestKeyboardFocusForVirtualView(int i14) {
        int i15;
        if ((!this.mHost.isFocused() && !this.mHost.requestFocus()) || (i15 = this.mKeyboardFocusedVirtualViewId) == i14) {
            return false;
        }
        if (i15 != Integer.MIN_VALUE) {
            clearKeyboardFocusForVirtualView(i15);
        }
        if (i14 == Integer.MIN_VALUE) {
            return false;
        }
        this.mKeyboardFocusedVirtualViewId = i14;
        onVirtualViewKeyboardFocusChanged(i14, true);
        sendEventForVirtualView(i14, 8);
        return true;
    }

    public final boolean sendEventForVirtualView(int i14, int i15) {
        ViewParent parent;
        if (i14 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return false;
        }
        return parent.requestSendAccessibilityEvent(this.mHost, createEvent(i14, i15));
    }

    public final void invalidateVirtualView(int i14, int i15) {
        ViewParent parent;
        if (i14 == Integer.MIN_VALUE || !this.mManager.isEnabled() || (parent = this.mHost.getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventCreateEvent = createEvent(i14, 2048);
        C53637b.m168112b(accessibilityEventCreateEvent, i15);
        parent.requestSendAccessibilityEvent(this.mHost, accessibilityEventCreateEvent);
    }

    public void onPopulateEventForHost(@NonNull AccessibilityEvent accessibilityEvent) {
    }

    public void onPopulateNodeForHost(@NonNull C53645j c53645j) {
    }

    public void onPopulateEventForVirtualView(int i14, @NonNull AccessibilityEvent accessibilityEvent) {
    }

    public void onVirtualViewKeyboardFocusChanged(int i14, boolean z14) {
    }
}
