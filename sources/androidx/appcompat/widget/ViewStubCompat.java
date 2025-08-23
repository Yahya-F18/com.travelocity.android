package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public final class ViewStubCompat extends View {

    /* renamed from: d */
    public int f8238d;

    /* renamed from: e */
    public int f8239e;

    /* renamed from: f */
    public WeakReference<View> f8240f;

    /* renamed from: g */
    public LayoutInflater f8241g;

    /* renamed from: androidx.appcompat.widget.ViewStubCompat$a */
    public interface InterfaceC1677a {
    }

    public ViewStubCompat(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: a */
    public View m5586a() {
        ViewParent parent = getParent();
        if (!(parent instanceof ViewGroup)) {
            throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
        }
        if (this.f8238d == 0) {
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        ViewGroup viewGroup = (ViewGroup) parent;
        LayoutInflater layoutInflaterFrom = this.f8241g;
        if (layoutInflaterFrom == null) {
            layoutInflaterFrom = LayoutInflater.from(getContext());
        }
        View viewInflate = layoutInflaterFrom.inflate(this.f8238d, viewGroup, false);
        int i14 = this.f8239e;
        if (i14 != -1) {
            viewInflate.setId(i14);
        }
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(viewInflate, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(viewInflate, iIndexOfChild);
        }
        this.f8240f = new WeakReference<>(viewInflate);
        return viewInflate;
    }

    public int getInflatedId() {
        return this.f8239e;
    }

    public LayoutInflater getLayoutInflater() {
        return this.f8241g;
    }

    public int getLayoutResource() {
        return this.f8238d;
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        setMeasuredDimension(0, 0);
    }

    public void setInflatedId(int i14) {
        this.f8239e = i14;
    }

    public void setLayoutInflater(LayoutInflater layoutInflater) {
        this.f8241g = layoutInflater;
    }

    public void setLayoutResource(int i14) {
        this.f8238d = i14;
    }

    @Override // android.view.View
    public void setVisibility(int i14) {
        WeakReference<View> weakReference = this.f8240f;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view == null) {
                throw new IllegalStateException("setVisibility called on un-referenced view");
            }
            view.setVisibility(i14);
            return;
        }
        super.setVisibility(i14);
        if (i14 == 0 || i14 == 4) {
            m5586a();
        }
    }

    public ViewStubCompat(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f8238d = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C1533R.styleable.ViewStubCompat, i14, 0);
        this.f8239e = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.ViewStubCompat_android_inflatedId, -1);
        this.f8238d = typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.ViewStubCompat_android_layout, 0);
        setId(typedArrayObtainStyledAttributes.getResourceId(C1533R.styleable.ViewStubCompat_android_id, -1));
        typedArrayObtainStyledAttributes.recycle();
        setVisibility(8);
        setWillNotDraw(true);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(@NonNull Canvas canvas) {
    }

    public void setOnInflateListener(InterfaceC1677a interfaceC1677a) {
    }
}
