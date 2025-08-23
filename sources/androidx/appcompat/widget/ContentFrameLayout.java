package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class ContentFrameLayout extends FrameLayout {

    /* renamed from: d */
    public TypedValue f8039d;

    /* renamed from: e */
    public TypedValue f8040e;

    /* renamed from: f */
    public TypedValue f8041f;

    /* renamed from: g */
    public TypedValue f8042g;

    /* renamed from: h */
    public TypedValue f8043h;

    /* renamed from: i */
    public TypedValue f8044i;

    /* renamed from: j */
    public final Rect f8045j;

    /* renamed from: k */
    public InterfaceC1636a f8046k;

    /* renamed from: androidx.appcompat.widget.ContentFrameLayout$a */
    public interface InterfaceC1636a {
        /* renamed from: a */
        void mo4977a();

        void onDetachedFromWindow();
    }

    public ContentFrameLayout(@NonNull Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public void m5451a(int i14, int i15, int i16, int i17) {
        this.f8045j.set(i14, i15, i16, i17);
        if (isLaidOut()) {
            requestLayout();
        }
    }

    public TypedValue getFixedHeightMajor() {
        if (this.f8043h == null) {
            this.f8043h = new TypedValue();
        }
        return this.f8043h;
    }

    public TypedValue getFixedHeightMinor() {
        if (this.f8044i == null) {
            this.f8044i = new TypedValue();
        }
        return this.f8044i;
    }

    public TypedValue getFixedWidthMajor() {
        if (this.f8041f == null) {
            this.f8041f = new TypedValue();
        }
        return this.f8041f;
    }

    public TypedValue getFixedWidthMinor() {
        if (this.f8042g == null) {
            this.f8042g = new TypedValue();
        }
        return this.f8042g;
    }

    public TypedValue getMinWidthMajor() {
        if (this.f8039d == null) {
            this.f8039d = new TypedValue();
        }
        return this.f8039d;
    }

    public TypedValue getMinWidthMinor() {
        if (this.f8040e == null) {
            this.f8040e = new TypedValue();
        }
        return this.f8040e;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC1636a interfaceC1636a = this.f8046k;
        if (interfaceC1636a != null) {
            interfaceC1636a.mo4977a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC1636a interfaceC1636a = this.f8046k;
        if (interfaceC1636a != null) {
            interfaceC1636a.onDetachedFromWindow();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ContentFrameLayout.onMeasure(int, int):void");
    }

    public void setAttachListener(InterfaceC1636a interfaceC1636a) {
        this.f8046k = interfaceC1636a;
    }

    public ContentFrameLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ContentFrameLayout(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f8045j = new Rect();
    }
}
