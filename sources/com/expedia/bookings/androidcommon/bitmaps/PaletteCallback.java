package com.expedia.bookings.androidcommon.bitmaps;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.ColorBuilder;
import com.squareup.picasso.InterfaceC20368e;

/* loaded from: classes3.dex */
public abstract class PaletteCallback implements InterfaceC20368e {
    private ImageView mImageView;

    public PaletteCallback(ImageView imageView) {
        this.mImageView = imageView;
    }

    @Override // com.squareup.picasso.InterfaceC20368e
    public void onError() {
        onFailed();
    }

    public abstract void onFailed();

    @Override // com.squareup.picasso.InterfaceC20368e
    public void onSuccess() throws Resources.NotFoundException {
        onSuccess(new ColorBuilder(PaletteTransformation.getPalette(((BitmapDrawable) this.mImageView.getDrawable()).getBitmap()).m168620i(this.mImageView.getContext().getResources().getColor(C10001R.color.black_50))).darkenBy(0.3f).build());
    }

    public abstract void onSuccess(int i14);
}
