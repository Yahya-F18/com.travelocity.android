package p203e8;

import android.graphics.drawable.Animatable2;
import android.graphics.drawable.Drawable;

/* compiled from: Animatable2Compat.java */
/* renamed from: e8.b */
/* loaded from: classes12.dex */
public abstract class AbstractC24302b {

    /* renamed from: a */
    public Animatable2.AnimationCallback f86205a;

    /* compiled from: Animatable2Compat.java */
    /* renamed from: e8.b$a */
    public class a extends Animatable2.AnimationCallback {
        public a() {
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationEnd(Drawable drawable) {
            AbstractC24302b.this.mo50424b(drawable);
        }

        @Override // android.graphics.drawable.Animatable2.AnimationCallback
        public void onAnimationStart(Drawable drawable) {
            AbstractC24302b.this.mo50425c(drawable);
        }
    }

    /* renamed from: a */
    public Animatable2.AnimationCallback m71719a() {
        if (this.f86205a == null) {
            this.f86205a = new a();
        }
        return this.f86205a;
    }

    /* renamed from: b */
    public void mo50424b(Drawable drawable) {
    }

    /* renamed from: c */
    public void mo50425c(Drawable drawable) {
    }
}
