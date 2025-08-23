package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.C20383s;

/* compiled from: TargetAction.java */
/* renamed from: com.squareup.picasso.b0 */
/* loaded from: classes11.dex */
public final class C20363b0 extends AbstractC20360a<InterfaceC20361a0> {
    public C20363b0(C20383s c20383s, InterfaceC20361a0 interfaceC20361a0, C20385u c20385u, int i14, int i15, Drawable drawable, String str, Object obj, int i16) {
        super(c20383s, interfaceC20361a0, c20385u, i14, i15, i16, drawable, str, obj, false);
    }

    @Override // com.squareup.picasso.AbstractC20360a
    /* renamed from: b */
    public void mo59127b(Bitmap bitmap, C20383s.e eVar) {
        if (bitmap == null) {
            throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", this));
        }
        InterfaceC20361a0 interfaceC20361a0M59136k = m59136k();
        if (interfaceC20361a0M59136k != null) {
            interfaceC20361a0M59136k.onBitmapLoaded(bitmap, eVar);
            if (bitmap.isRecycled()) {
                throw new IllegalStateException("Target callback must not recycle bitmap!");
            }
        }
    }

    @Override // com.squareup.picasso.AbstractC20360a
    /* renamed from: c */
    public void mo59128c() {
        InterfaceC20361a0 interfaceC20361a0M59136k = m59136k();
        if (interfaceC20361a0M59136k != null) {
            if (this.f69746g != 0) {
                interfaceC20361a0M59136k.onBitmapFailed(this.f69740a.f69831d.getResources().getDrawable(this.f69746g));
            } else {
                interfaceC20361a0M59136k.onBitmapFailed(this.f69747h);
            }
        }
    }
}
