package ue0;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import ve0.InterfaceC77716b;

/* compiled from: ImageViewTarget.java */
/* renamed from: ue0.e */
/* loaded from: classes17.dex */
public abstract class AbstractC75548e<Z> extends AbstractC75552i<ImageView, Z> implements InterfaceC77716b.a {

    /* renamed from: k */
    public Animatable f306100k;

    public AbstractC75548e(ImageView imageView) {
        super(imageView);
    }

    @Override // ue0.AbstractC75552i, ue0.AbstractC75544a, ue0.InterfaceC75551h
    /* renamed from: c */
    public void mo35363c(Drawable drawable) {
        super.mo35363c(drawable);
        Animatable animatable = this.f306100k;
        if (animatable != null) {
            animatable.stop();
        }
        m236765q(null);
        m236764o(drawable);
    }

    @Override // ue0.InterfaceC75551h
    /* renamed from: d */
    public void mo35364d(@NonNull Z z14, InterfaceC77716b<? super Z> interfaceC77716b) {
        if (interfaceC77716b == null || !interfaceC77716b.mo243800a(z14, this)) {
            m236765q(z14);
        } else {
            m236763n(z14);
        }
    }

    @Override // ue0.AbstractC75552i, ue0.AbstractC75544a, ue0.InterfaceC75551h
    /* renamed from: f */
    public void mo236754f(Drawable drawable) {
        super.mo236754f(drawable);
        m236765q(null);
        m236764o(drawable);
    }

    @Override // ue0.AbstractC75544a, ue0.InterfaceC75551h
    /* renamed from: h */
    public void mo236755h(Drawable drawable) {
        super.mo236755h(drawable);
        m236765q(null);
        m236764o(drawable);
    }

    /* renamed from: n */
    public final void m236763n(Z z14) {
        if (!(z14 instanceof Animatable)) {
            this.f306100k = null;
            return;
        }
        Animatable animatable = (Animatable) z14;
        this.f306100k = animatable;
        animatable.start();
    }

    /* renamed from: o */
    public void m236764o(Drawable drawable) {
        ((ImageView) this.f306103d).setImageDrawable(drawable);
    }

    @Override // ue0.AbstractC75544a, com.bumptech.glide.manager.InterfaceC8832n
    public void onStart() {
        Animatable animatable = this.f306100k;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // ue0.AbstractC75544a, com.bumptech.glide.manager.InterfaceC8832n
    public void onStop() {
        Animatable animatable = this.f306100k;
        if (animatable != null) {
            animatable.stop();
        }
    }

    /* renamed from: p */
    public abstract void mo236756p(Z z14);

    /* renamed from: q */
    public final void m236765q(Z z14) {
        mo236756p(z14);
        m236763n(z14);
    }
}
