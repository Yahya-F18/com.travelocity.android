package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* loaded from: classes.dex */
class ActionBarBackgroundDrawable extends Drawable {

    /* renamed from: a */
    public final ActionBarContainer f7875a;

    /* renamed from: androidx.appcompat.widget.ActionBarBackgroundDrawable$a */
    public static class C1603a {
        /* renamed from: a */
        public static void m5335a(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }
    }

    public ActionBarBackgroundDrawable(ActionBarContainer actionBarContainer) {
        this.f7875a = actionBarContainer;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas canvas) {
        ActionBarContainer actionBarContainer = this.f7875a;
        if (actionBarContainer.f7883k) {
            Drawable drawable = actionBarContainer.f7882j;
            if (drawable != null) {
                drawable.draw(canvas);
                return;
            }
            return;
        }
        Drawable drawable2 = actionBarContainer.f7880h;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        ActionBarContainer actionBarContainer2 = this.f7875a;
        Drawable drawable3 = actionBarContainer2.f7881i;
        if (drawable3 == null || !actionBarContainer2.f7884l) {
            return;
        }
        drawable3.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(@NonNull Outline outline) {
        ActionBarContainer actionBarContainer = this.f7875a;
        if (actionBarContainer.f7883k) {
            if (actionBarContainer.f7882j != null) {
                C1603a.m5335a(actionBarContainer.f7880h, outline);
            }
        } else {
            Drawable drawable = actionBarContainer.f7880h;
            if (drawable != null) {
                C1603a.m5335a(drawable, outline);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i14) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
