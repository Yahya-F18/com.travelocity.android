package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private final C1678a mBackgroundTintHelper;
    private boolean mHasLevel;
    private final C1692h mImageHelper;

    public AppCompatImageView(@NonNull Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5588b();
        }
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null) {
            c1692h.m5682c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            return c1678a.m5589c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            return c1678a.m5590d();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null) {
            return c1692h.m5683d();
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null) {
            return c1692h.m5684e();
        }
        return null;
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        return this.mImageHelper.m5685f() && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5592f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i14) {
        super.setBackgroundResource(i14);
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5593g(i14);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null) {
            c1692h.m5682c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null && drawable != null && !this.mHasLevel) {
            c1692h.m5687h(drawable);
        }
        super.setImageDrawable(drawable);
        C1692h c1692h2 = this.mImageHelper;
        if (c1692h2 != null) {
            c1692h2.m5682c();
            if (this.mHasLevel) {
                return;
            }
            this.mImageHelper.m5681b();
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i14) {
        super.setImageLevel(i14);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i14) {
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null) {
            c1692h.m5688i(i14);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null) {
            c1692h.m5682c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5595i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5596j(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null) {
            c1692h.m5689j(colorStateList);
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        C1692h c1692h = this.mImageHelper;
        if (c1692h != null) {
            c1692h.m5690k(mode);
        }
    }

    public AppCompatImageView(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AppCompatImageView(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(C1683c0.m5619b(context), attributeSet, i14);
        this.mHasLevel = false;
        C1679a0.m5598a(this, getContext());
        C1678a c1678a = new C1678a(this);
        this.mBackgroundTintHelper = c1678a;
        c1678a.m5591e(attributeSet, i14);
        C1692h c1692h = new C1692h(this);
        this.mImageHelper = c1692h;
        c1692h.m5686g(attributeSet, i14);
    }
}
