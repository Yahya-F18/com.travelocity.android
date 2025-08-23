package com.expedia.bookings.androidcommon.bitmaps;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.C20383s;
import com.squareup.picasso.InterfaceC20361a0;
import com.squareup.picasso.InterfaceC20368e;

/* loaded from: classes3.dex */
public class PicassoTarget implements InterfaceC20361a0 {
    private InterfaceC20368e mCallBack;
    public boolean mIsFallbackImage = false;

    @Override // com.squareup.picasso.InterfaceC20361a0
    public void onBitmapFailed(Drawable drawable) {
        InterfaceC20368e interfaceC20368e = this.mCallBack;
        if (interfaceC20368e != null) {
            interfaceC20368e.onError();
        }
    }

    @Override // com.squareup.picasso.InterfaceC20361a0
    public void onBitmapLoaded(Bitmap bitmap, C20383s.e eVar) {
        InterfaceC20368e interfaceC20368e = this.mCallBack;
        if (interfaceC20368e != null) {
            interfaceC20368e.onSuccess();
        }
    }

    public void setCallBack(InterfaceC20368e interfaceC20368e) {
        this.mCallBack = interfaceC20368e;
    }

    @Override // com.squareup.picasso.InterfaceC20361a0
    public void onPrepareLoad(Drawable drawable) {
    }
}
