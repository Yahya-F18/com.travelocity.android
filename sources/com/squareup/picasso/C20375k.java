package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.squareup.picasso.C20383s;

/* compiled from: ImageViewAction.java */
/* renamed from: com.squareup.picasso.k */
/* loaded from: classes11.dex */
public class C20375k extends AbstractC20360a<ImageView> {

    /* renamed from: m */
    public InterfaceC20368e f69794m;

    public C20375k(C20383s c20383s, ImageView imageView, C20385u c20385u, int i14, int i15, int i16, Drawable drawable, String str, Object obj, InterfaceC20368e interfaceC20368e, boolean z14) {
        super(c20383s, imageView, c20385u, i14, i15, i16, drawable, str, obj, z14);
        this.f69794m = interfaceC20368e;
    }

    @Override // com.squareup.picasso.AbstractC20360a
    /* renamed from: a */
    public void mo59126a() {
        super.mo59126a();
        if (this.f69794m != null) {
            this.f69794m = null;
        }
    }

    @Override // com.squareup.picasso.AbstractC20360a
    /* renamed from: b */
    public void mo59127b(Bitmap bitmap, C20383s.e eVar) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        ImageView imageView = (ImageView) this.f69742c.get();
        if (imageView == null) {
            return;
        }
        C20383s c20383s = this.f69740a;
        PicassoDrawable.m59123c(imageView, c20383s.f69831d, bitmap, eVar, this.f69743d, c20383s.f69838k);
        InterfaceC20368e interfaceC20368e = this.f69794m;
        if (interfaceC20368e != null) {
            interfaceC20368e.onSuccess();
        }
    }

    @Override // com.squareup.picasso.AbstractC20360a
    /* renamed from: c */
    public void mo59128c() {
        ImageView imageView = (ImageView) this.f69742c.get();
        if (imageView == null) {
            return;
        }
        int i14 = this.f69746g;
        if (i14 != 0) {
            imageView.setImageResource(i14);
        } else {
            Drawable drawable = this.f69747h;
            if (drawable != null) {
                imageView.setImageDrawable(drawable);
            }
        }
        InterfaceC20368e interfaceC20368e = this.f69794m;
        if (interfaceC20368e != null) {
            interfaceC20368e.onError();
        }
    }
}
