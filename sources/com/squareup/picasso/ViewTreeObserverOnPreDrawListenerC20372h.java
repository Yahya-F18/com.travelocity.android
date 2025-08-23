package com.squareup.picasso;

import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* compiled from: DeferredRequestCreator.java */
/* renamed from: com.squareup.picasso.h */
/* loaded from: classes11.dex */
public class ViewTreeObserverOnPreDrawListenerC20372h implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final C20386v f69791d;

    /* renamed from: e */
    public final WeakReference<ImageView> f69792e;

    /* renamed from: f */
    public InterfaceC20368e f69793f;

    public ViewTreeObserverOnPreDrawListenerC20372h(C20386v c20386v, ImageView imageView, InterfaceC20368e interfaceC20368e) {
        this.f69791d = c20386v;
        this.f69792e = new WeakReference<>(imageView);
        this.f69793f = interfaceC20368e;
        imageView.getViewTreeObserver().addOnPreDrawListener(this);
    }

    /* renamed from: a */
    public void m59205a() {
        this.f69793f = null;
        ImageView imageView = this.f69792e.get();
        if (imageView == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ImageView imageView = this.f69792e.get();
        if (imageView == null) {
            return true;
        }
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        if (width > 0 && height > 0) {
            viewTreeObserver.removeOnPreDrawListener(this);
            this.f69791d.m59287q().m59284n(width, height).m59278h(imageView, this.f69793f);
        }
        return true;
    }
}
