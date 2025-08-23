package androidx.media3.p022ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.p022ui.InterfaceC4576k0;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;
import okio.Segment;

/* loaded from: classes12.dex */
public class DefaultTimeBar extends View implements InterfaceC4576k0 {

    /* renamed from: A */
    public final CopyOnWriteArraySet<InterfaceC4576k0.a> f25176A;

    /* renamed from: B */
    public final Point f25177B;

    /* renamed from: C */
    public final float f25178C;

    /* renamed from: D */
    public int f25179D;

    /* renamed from: E */
    public long f25180E;

    /* renamed from: F */
    public int f25181F;

    /* renamed from: G */
    public Rect f25182G;

    /* renamed from: H */
    public ValueAnimator f25183H;

    /* renamed from: I */
    public float f25184I;

    /* renamed from: J */
    public boolean f25185J;

    /* renamed from: K */
    public boolean f25186K;

    /* renamed from: L */
    public long f25187L;

    /* renamed from: M */
    public long f25188M;

    /* renamed from: N */
    public long f25189N;

    /* renamed from: O */
    public long f25190O;

    /* renamed from: P */
    public int f25191P;

    /* renamed from: Q */
    public long[] f25192Q;

    /* renamed from: R */
    public boolean[] f25193R;

    /* renamed from: d */
    public final Rect f25194d;

    /* renamed from: e */
    public final Rect f25195e;

    /* renamed from: f */
    public final Rect f25196f;

    /* renamed from: g */
    public final Rect f25197g;

    /* renamed from: h */
    public final Paint f25198h;

    /* renamed from: i */
    public final Paint f25199i;

    /* renamed from: j */
    public final Paint f25200j;

    /* renamed from: k */
    public final Paint f25201k;

    /* renamed from: l */
    public final Paint f25202l;

    /* renamed from: m */
    public final Paint f25203m;

    /* renamed from: n */
    public final Drawable f25204n;

    /* renamed from: o */
    public final int f25205o;

    /* renamed from: p */
    public final int f25206p;

    /* renamed from: q */
    public final int f25207q;

    /* renamed from: r */
    public final int f25208r;

    /* renamed from: s */
    public final int f25209s;

    /* renamed from: t */
    public final int f25210t;

    /* renamed from: u */
    public final int f25211u;

    /* renamed from: v */
    public final int f25212v;

    /* renamed from: w */
    public final int f25213w;

    /* renamed from: x */
    public final StringBuilder f25214x;

    /* renamed from: y */
    public final Formatter f25215y;

    /* renamed from: z */
    public final Runnable f25216z;

    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public static /* synthetic */ void m21673c(DefaultTimeBar defaultTimeBar, ValueAnimator valueAnimator) {
        defaultTimeBar.getClass();
        defaultTimeBar.f25184I = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        defaultTimeBar.invalidate(defaultTimeBar.f25194d);
    }

    /* renamed from: e */
    public static int m21675e(float f14, int i14) {
        return (int) ((i14 * f14) + 0.5f);
    }

    private long getPositionIncrement() {
        long j14 = this.f25180E;
        if (j14 != -9223372036854775807L) {
            return j14;
        }
        long j15 = this.f25188M;
        if (j15 == -9223372036854775807L) {
            return 0L;
        }
        return j15 / this.f25179D;
    }

    private String getProgressText() {
        return C4197k0.m19285q0(this.f25214x, this.f25215y, this.f25189N);
    }

    private long getScrubberPosition() {
        if (this.f25195e.width() <= 0 || this.f25188M == -9223372036854775807L) {
            return 0L;
        }
        return (this.f25197g.width() * this.f25188M) / this.f25195e.width();
    }

    /* renamed from: l */
    public static int m21676l(float f14, int i14) {
        return (int) (i14 / f14);
    }

    /* renamed from: p */
    public static boolean m21677p(Drawable drawable, int i14) {
        return C4197k0.f23020a >= 23 && drawable.setLayoutDirection(i14);
    }

    @Override // androidx.media3.p022ui.InterfaceC4576k0
    /* renamed from: a */
    public void mo21678a(long[] jArr, boolean[] zArr, int i14) {
        C4176a.m19070a(i14 == 0 || !(jArr == null || zArr == null));
        this.f25191P = i14;
        this.f25192Q = jArr;
        this.f25193R = zArr;
        m21694v();
    }

    @Override // androidx.media3.p022ui.InterfaceC4576k0
    /* renamed from: b */
    public void mo21679b(InterfaceC4576k0.a aVar) {
        C4176a.m19074e(aVar);
        this.f25176A.add(aVar);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        m21695w();
    }

    /* renamed from: f */
    public final void m21680f(Canvas canvas) {
        if (this.f25188M <= 0) {
            return;
        }
        Rect rect = this.f25197g;
        int iM19281p = C4197k0.m19281p(rect.right, rect.left, this.f25195e.right);
        int iCenterY = this.f25197g.centerY();
        if (this.f25204n == null) {
            canvas.drawCircle(iM19281p, iCenterY, (int) ((((this.f25186K || isFocused()) ? this.f25211u : isEnabled() ? this.f25209s : this.f25210t) * this.f25184I) / 2.0f), this.f25203m);
            return;
        }
        int intrinsicWidth = ((int) (r2.getIntrinsicWidth() * this.f25184I)) / 2;
        int intrinsicHeight = ((int) (this.f25204n.getIntrinsicHeight() * this.f25184I)) / 2;
        this.f25204n.setBounds(iM19281p - intrinsicWidth, iCenterY - intrinsicHeight, iM19281p + intrinsicWidth, iCenterY + intrinsicHeight);
        this.f25204n.draw(canvas);
    }

    /* renamed from: g */
    public final void m21681g(Canvas canvas) {
        int iHeight = this.f25195e.height();
        int iCenterY = this.f25195e.centerY() - (iHeight / 2);
        int i14 = iHeight + iCenterY;
        if (this.f25188M <= 0) {
            Rect rect = this.f25195e;
            canvas.drawRect(rect.left, iCenterY, rect.right, i14, this.f25200j);
            return;
        }
        Rect rect2 = this.f25196f;
        int i15 = rect2.left;
        int i16 = rect2.right;
        int iMax = Math.max(Math.max(this.f25195e.left, i16), this.f25197g.right);
        int i17 = this.f25195e.right;
        if (iMax < i17) {
            canvas.drawRect(iMax, iCenterY, i17, i14, this.f25200j);
        }
        int iMax2 = Math.max(i15, this.f25197g.right);
        if (i16 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i16, i14, this.f25199i);
        }
        if (this.f25197g.width() > 0) {
            Rect rect3 = this.f25197g;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i14, this.f25198h);
        }
        if (this.f25191P == 0) {
            return;
        }
        long[] jArr = (long[]) C4176a.m19074e(this.f25192Q);
        boolean[] zArr = (boolean[]) C4176a.m19074e(this.f25193R);
        int i18 = this.f25208r / 2;
        for (int i19 = 0; i19 < this.f25191P; i19++) {
            int iWidth = ((int) ((this.f25195e.width() * C4197k0.m19284q(jArr[i19], 0L, this.f25188M)) / this.f25188M)) - i18;
            Rect rect4 = this.f25195e;
            canvas.drawRect(rect4.left + Math.min(rect4.width() - this.f25208r, Math.max(0, iWidth)), iCenterY, r10 + this.f25208r, i14, zArr[i19] ? this.f25202l : this.f25201k);
        }
    }

    @Override // androidx.media3.p022ui.InterfaceC4576k0
    public long getPreferredUpdateDelay() {
        int iM21676l = m21676l(this.f25178C, this.f25195e.width());
        if (iM21676l == 0) {
            return Long.MAX_VALUE;
        }
        long j14 = this.f25188M;
        if (j14 == 0 || j14 == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j14 / iM21676l;
    }

    /* renamed from: h */
    public void m21682h(long j14) {
        if (this.f25183H.isStarted()) {
            this.f25183H.cancel();
        }
        this.f25183H.setFloatValues(this.f25184I, 0.0f);
        this.f25183H.setDuration(j14);
        this.f25183H.start();
    }

    /* renamed from: i */
    public void m21683i(boolean z14) {
        if (this.f25183H.isStarted()) {
            this.f25183H.cancel();
        }
        this.f25185J = z14;
        this.f25184I = 0.0f;
        invalidate(this.f25194d);
    }

    /* renamed from: j */
    public final boolean m21684j(float f14, float f15) {
        return this.f25194d.contains((int) f14, (int) f15);
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f25204n;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* renamed from: k */
    public final void m21685k(float f14) {
        Rect rect = this.f25197g;
        Rect rect2 = this.f25195e;
        rect.right = C4197k0.m19281p((int) f14, rect2.left, rect2.right);
    }

    /* renamed from: m */
    public final Point m21686m(MotionEvent motionEvent) {
        this.f25177B.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.f25177B;
    }

    /* renamed from: n */
    public final boolean m21687n(long j14) {
        long j15 = this.f25188M;
        if (j15 <= 0) {
            return false;
        }
        long j16 = this.f25186K ? this.f25187L : this.f25189N;
        long jM19284q = C4197k0.m19284q(j16 + j14, 0L, j15);
        if (jM19284q == j16) {
            return false;
        }
        if (this.f25186K) {
            m21696x(jM19284q);
        } else {
            m21692t(jM19284q);
        }
        m21694v();
        return true;
    }

    /* renamed from: o */
    public final boolean m21688o(Drawable drawable) {
        return C4197k0.f23020a >= 23 && m21677p(drawable, getLayoutDirection());
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        m21681g(canvas);
        m21680f(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z14, int i14, Rect rect) {
        super.onFocusChanged(z14, i14, rect);
        if (!this.f25186K || z14) {
            return;
        }
        m21693u(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.f25188M <= 0) {
            return;
        }
        if (C4197k0.f23020a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(Segment.SIZE);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L30
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L27
            switch(r5) {
                case 21: goto L13;
                case 22: goto L14;
                case 23: goto L27;
                default: goto L12;
            }
        L12:
            goto L30
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.m21687n(r0)
            if (r0 == 0) goto L30
            java.lang.Runnable r5 = r4.f25216z
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.f25216z
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.f25186K
            if (r0 == 0) goto L30
            r5 = 0
            r4.m21693u(r5)
            return r3
        L30:
            boolean r4 = super.onKeyDown(r5, r6)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.p022ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        int paddingBottom;
        int iMax;
        int i18 = i16 - i14;
        int i19 = i17 - i15;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i18 - getPaddingRight();
        int i24 = this.f25185J ? 0 : this.f25212v;
        if (this.f25207q == 1) {
            paddingBottom = (i19 - getPaddingBottom()) - this.f25206p;
            int paddingBottom2 = i19 - getPaddingBottom();
            int i25 = this.f25205o;
            iMax = (paddingBottom2 - i25) - Math.max(i24 - (i25 / 2), 0);
        } else {
            paddingBottom = (i19 - this.f25206p) / 2;
            iMax = (i19 - this.f25205o) / 2;
        }
        this.f25194d.set(paddingLeft, paddingBottom, paddingRight, this.f25206p + paddingBottom);
        Rect rect = this.f25195e;
        Rect rect2 = this.f25194d;
        rect.set(rect2.left + i24, iMax, rect2.right - i24, this.f25205o + iMax);
        if (C4197k0.f23020a >= 29) {
            m21689q(i18, i19);
        }
        m21694v();
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        int mode = View.MeasureSpec.getMode(i15);
        int size = View.MeasureSpec.getSize(i15);
        if (mode == 0) {
            size = this.f25206p;
        } else if (mode != 1073741824) {
            size = Math.min(this.f25206p, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i14), size);
        m21695w();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i14) {
        Drawable drawable = this.f25204n;
        if (drawable == null || !m21677p(drawable, i14)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            r1 = 0
            if (r0 == 0) goto L76
            long r2 = r7.f25188M
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L10
            goto L76
        L10:
            android.graphics.Point r0 = r7.m21686m(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L5d
            r5 = 3
            if (r3 == r4) goto L4e
            r6 = 2
            if (r3 == r6) goto L28
            if (r3 == r5) goto L4e
            goto L76
        L28:
            boolean r8 = r7.f25186K
            if (r8 == 0) goto L76
            int r8 = r7.f25213w
            if (r0 >= r8) goto L3a
            int r8 = r7.f25181F
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.m21685k(r8)
            goto L40
        L3a:
            r7.f25181F = r2
            float r8 = (float) r2
            r7.m21685k(r8)
        L40:
            long r0 = r7.getScrubberPosition()
            r7.m21696x(r0)
            r7.m21694v()
            r7.invalidate()
            return r4
        L4e:
            boolean r0 = r7.f25186K
            if (r0 == 0) goto L76
            int r8 = r8.getAction()
            if (r8 != r5) goto L59
            r1 = r4
        L59:
            r7.m21693u(r1)
            return r4
        L5d:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.m21684j(r8, r0)
            if (r0 == 0) goto L76
            r7.m21685k(r8)
            long r0 = r7.getScrubberPosition()
            r7.m21692t(r0)
            r7.m21694v()
            r7.invalidate()
            return r4
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.media3.p022ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i14, Bundle bundle) {
        if (super.performAccessibilityAction(i14, bundle)) {
            return true;
        }
        if (this.f25188M <= 0) {
            return false;
        }
        if (i14 == 8192) {
            if (m21687n(-getPositionIncrement())) {
                m21693u(false);
            }
        } else {
            if (i14 != 4096) {
                return false;
            }
            if (m21687n(getPositionIncrement())) {
                m21693u(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    /* renamed from: q */
    public final void m21689q(int i14, int i15) {
        Rect rect = this.f25182G;
        if (rect != null && rect.width() == i14 && this.f25182G.height() == i15) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i14, i15);
        this.f25182G = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    /* renamed from: r */
    public void m21690r() {
        if (this.f25183H.isStarted()) {
            this.f25183H.cancel();
        }
        this.f25185J = false;
        this.f25184I = 1.0f;
        invalidate(this.f25194d);
    }

    /* renamed from: s */
    public void m21691s(long j14) {
        if (this.f25183H.isStarted()) {
            this.f25183H.cancel();
        }
        this.f25185J = false;
        this.f25183H.setFloatValues(this.f25184I, 1.0f);
        this.f25183H.setDuration(j14);
        this.f25183H.start();
    }

    public void setAdMarkerColor(int i14) {
        this.f25201k.setColor(i14);
        invalidate(this.f25194d);
    }

    public void setBufferedColor(int i14) {
        this.f25199i.setColor(i14);
        invalidate(this.f25194d);
    }

    @Override // androidx.media3.p022ui.InterfaceC4576k0
    public void setBufferedPosition(long j14) {
        if (this.f25190O == j14) {
            return;
        }
        this.f25190O = j14;
        m21694v();
    }

    @Override // androidx.media3.p022ui.InterfaceC4576k0
    public void setDuration(long j14) {
        if (this.f25188M == j14) {
            return;
        }
        this.f25188M = j14;
        if (this.f25186K && j14 == -9223372036854775807L) {
            m21693u(true);
        }
        m21694v();
    }

    @Override // android.view.View, androidx.media3.p022ui.InterfaceC4576k0
    public void setEnabled(boolean z14) {
        super.setEnabled(z14);
        if (!this.f25186K || z14) {
            return;
        }
        m21693u(true);
    }

    public void setKeyCountIncrement(int i14) {
        C4176a.m19070a(i14 > 0);
        this.f25179D = i14;
        this.f25180E = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j14) {
        C4176a.m19070a(j14 > 0);
        this.f25179D = -1;
        this.f25180E = j14;
    }

    public void setPlayedAdMarkerColor(int i14) {
        this.f25202l.setColor(i14);
        invalidate(this.f25194d);
    }

    public void setPlayedColor(int i14) {
        this.f25198h.setColor(i14);
        invalidate(this.f25194d);
    }

    @Override // androidx.media3.p022ui.InterfaceC4576k0
    public void setPosition(long j14) {
        if (this.f25189N == j14) {
            return;
        }
        this.f25189N = j14;
        setContentDescription(getProgressText());
        m21694v();
    }

    public void setScrubberColor(int i14) {
        this.f25203m.setColor(i14);
        invalidate(this.f25194d);
    }

    public void setUnplayedColor(int i14) {
        this.f25200j.setColor(i14);
        invalidate(this.f25194d);
    }

    /* renamed from: t */
    public final void m21692t(long j14) {
        this.f25187L = j14;
        this.f25186K = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<InterfaceC4576k0.a> it = this.f25176A.iterator();
        while (it.hasNext()) {
            it.next().mo21786y(this, j14);
        }
    }

    /* renamed from: u */
    public final void m21693u(boolean z14) {
        removeCallbacks(this.f25216z);
        this.f25186K = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<InterfaceC4576k0.a> it = this.f25176A.iterator();
        while (it.hasNext()) {
            it.next().mo21785l0(this, this.f25187L, z14);
        }
    }

    /* renamed from: v */
    public final void m21694v() {
        this.f25196f.set(this.f25195e);
        this.f25197g.set(this.f25195e);
        long j14 = this.f25186K ? this.f25187L : this.f25189N;
        if (this.f25188M > 0) {
            int iWidth = (int) ((this.f25195e.width() * this.f25190O) / this.f25188M);
            Rect rect = this.f25196f;
            Rect rect2 = this.f25195e;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((this.f25195e.width() * j14) / this.f25188M);
            Rect rect3 = this.f25197g;
            Rect rect4 = this.f25195e;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f25196f;
            int i14 = this.f25195e.left;
            rect5.right = i14;
            this.f25197g.right = i14;
        }
        invalidate(this.f25194d);
    }

    /* renamed from: w */
    public final void m21695w() {
        Drawable drawable = this.f25204n;
        if (drawable != null && drawable.isStateful() && this.f25204n.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* renamed from: x */
    public final void m21696x(long j14) {
        if (this.f25187L == j14) {
            return;
        }
        this.f25187L = j14;
        Iterator<InterfaceC4576k0.a> it = this.f25176A.iterator();
        while (it.hasNext()) {
            it.next().mo21784F(this, j14);
        }
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i14, AttributeSet attributeSet2) {
        this(context, attributeSet, i14, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i14, AttributeSet attributeSet2, int i15) {
        super(context, attributeSet, i14);
        this.f25194d = new Rect();
        this.f25195e = new Rect();
        this.f25196f = new Rect();
        this.f25197g = new Rect();
        Paint paint = new Paint();
        this.f25198h = paint;
        Paint paint2 = new Paint();
        this.f25199i = paint2;
        Paint paint3 = new Paint();
        this.f25200j = paint3;
        Paint paint4 = new Paint();
        this.f25201k = paint4;
        Paint paint5 = new Paint();
        this.f25202l = paint5;
        Paint paint6 = new Paint();
        this.f25203m = paint6;
        paint6.setAntiAlias(true);
        this.f25176A = new CopyOnWriteArraySet<>();
        this.f25177B = new Point();
        float f14 = context.getResources().getDisplayMetrics().density;
        this.f25178C = f14;
        this.f25213w = m21675e(f14, -50);
        int iM21675e = m21675e(f14, 4);
        int iM21675e2 = m21675e(f14, 26);
        int iM21675e3 = m21675e(f14, 4);
        int iM21675e4 = m21675e(f14, 12);
        int iM21675e5 = m21675e(f14, 0);
        int iM21675e6 = m21675e(f14, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, C4548R.styleable.DefaultTimeBar, i14, i15);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(C4548R.styleable.DefaultTimeBar_scrubber_drawable);
                this.f25204n = drawable;
                if (drawable != null) {
                    m21688o(drawable);
                    iM21675e2 = Math.max(drawable.getMinimumHeight(), iM21675e2);
                }
                this.f25205o = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4548R.styleable.DefaultTimeBar_bar_height, iM21675e);
                this.f25206p = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4548R.styleable.DefaultTimeBar_touch_target_height, iM21675e2);
                this.f25207q = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.DefaultTimeBar_bar_gravity, 0);
                this.f25208r = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4548R.styleable.DefaultTimeBar_ad_marker_width, iM21675e3);
                this.f25209s = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4548R.styleable.DefaultTimeBar_scrubber_enabled_size, iM21675e4);
                this.f25210t = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4548R.styleable.DefaultTimeBar_scrubber_disabled_size, iM21675e5);
                this.f25211u = typedArrayObtainStyledAttributes.getDimensionPixelSize(C4548R.styleable.DefaultTimeBar_scrubber_dragged_size, iM21675e6);
                int i16 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.DefaultTimeBar_played_color, -1);
                int i17 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.DefaultTimeBar_scrubber_color, -1);
                int i18 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.DefaultTimeBar_buffered_color, -855638017);
                int i19 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.DefaultTimeBar_unplayed_color, 872415231);
                int i24 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.DefaultTimeBar_ad_marker_color, -1291845888);
                int i25 = typedArrayObtainStyledAttributes.getInt(C4548R.styleable.DefaultTimeBar_played_ad_marker_color, 872414976);
                paint.setColor(i16);
                paint6.setColor(i17);
                paint2.setColor(i18);
                paint3.setColor(i19);
                paint4.setColor(i24);
                paint5.setColor(i25);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th4) {
                typedArrayObtainStyledAttributes.recycle();
                throw th4;
            }
        } else {
            this.f25205o = iM21675e;
            this.f25206p = iM21675e2;
            this.f25207q = 0;
            this.f25208r = iM21675e3;
            this.f25209s = iM21675e4;
            this.f25210t = iM21675e5;
            this.f25211u = iM21675e6;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.f25204n = null;
        }
        StringBuilder sb4 = new StringBuilder();
        this.f25214x = sb4;
        this.f25215y = new Formatter(sb4, Locale.getDefault());
        this.f25216z = new Runnable() { // from class: androidx.media3.ui.b
            @Override // java.lang.Runnable
            public final void run() {
                this.f25385d.m21693u(false);
            }
        };
        Drawable drawable2 = this.f25204n;
        if (drawable2 != null) {
            this.f25212v = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.f25212v = (Math.max(this.f25210t, Math.max(this.f25209s, this.f25211u)) + 1) / 2;
        }
        this.f25184I = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.f25183H = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.media3.ui.c
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                DefaultTimeBar.m21673c(this.f25427d, valueAnimator2);
            }
        });
        this.f25188M = -9223372036854775807L;
        this.f25180E = -9223372036854775807L;
        this.f25179D = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
