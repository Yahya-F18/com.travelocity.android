package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.g */
/* loaded from: classes11.dex */
public class ViewTreeObserverOnPreDrawListenerC20186g implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: a */
    final WeakReference<ImageView> f68916a;

    /* renamed from: b */
    private final C20199t f68917b;

    /* renamed from: c */
    InterfaceC20185f f68918c;

    public ViewTreeObserverOnPreDrawListenerC20186g(C20199t c20199t, ImageView imageView, InterfaceC20185f interfaceC20185f) {
        this.f68917b = c20199t;
        this.f68916a = new WeakReference<>(imageView);
        this.f68918c = interfaceC20185f;
        imageView.addOnAttachStateChangeListener(this);
        if (imageView.getWindowToken() != null) {
            imageView.getViewTreeObserver().addOnPreDrawListener(this);
        }
    }

    /* renamed from: a */
    public void m58249a() {
        this.f68918c = null;
        ImageView imageView = this.f68916a.get();
        if (imageView == null) {
            return;
        }
        this.f68916a.clear();
        imageView.removeOnAttachStateChangeListener(this);
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ImageView imageView = this.f68916a.get();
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
            imageView.removeOnAttachStateChangeListener(this);
            viewTreeObserver.removeOnPreDrawListener(this);
            this.f68916a.clear();
            this.f68917b.m58330a(width, height).m58334a(imageView, this.f68918c);
        }
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        view.getViewTreeObserver().addOnPreDrawListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        view.getViewTreeObserver().removeOnPreDrawListener(this);
    }
}
