package com.android.volley.toolbox;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.widget.ImageView;
import com.android.volley.ParseError;
import p376ka.AbstractC38988i;
import p376ka.C38982c;
import p376ka.C38987h;
import p376ka.C38990k;
import p376ka.C38993n;

/* compiled from: ImageRequest.java */
/* renamed from: com.android.volley.toolbox.i */
/* loaded from: classes12.dex */
public class C8661i extends AbstractC38988i<Bitmap> {
    public static final float DEFAULT_IMAGE_BACKOFF_MULT = 2.0f;
    public static final int DEFAULT_IMAGE_MAX_RETRIES = 2;
    public static final int DEFAULT_IMAGE_TIMEOUT_MS = 1000;
    private static final Object sDecodeLock = new Object();
    private final Bitmap.Config mDecodeConfig;
    private C38990k.b<Bitmap> mListener;
    private final Object mLock;
    private final int mMaxHeight;
    private final int mMaxWidth;
    private final ImageView.ScaleType mScaleType;

    public C8661i(String str, C38990k.b<Bitmap> bVar, int i14, int i15, ImageView.ScaleType scaleType, Bitmap.Config config, C38990k.a aVar) {
        super(0, str, aVar);
        this.mLock = new Object();
        setRetryPolicy(new C38982c(1000, 2, 2.0f));
        this.mListener = bVar;
        this.mDecodeConfig = config;
        this.mMaxWidth = i14;
        this.mMaxHeight = i15;
        this.mScaleType = scaleType;
    }

    private C38990k<Bitmap> doParse(C38987h c38987h) {
        Bitmap bitmapCreateScaledBitmap;
        byte[] bArr = c38987h.f151084b;
        BitmapFactory.Options options = new BitmapFactory.Options();
        if (this.mMaxWidth == 0 && this.mMaxHeight == 0) {
            options.inPreferredConfig = this.mDecodeConfig;
            bitmapCreateScaledBitmap = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        } else {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            int i14 = options.outWidth;
            int i15 = options.outHeight;
            int resizedDimension = getResizedDimension(this.mMaxWidth, this.mMaxHeight, i14, i15, this.mScaleType);
            int resizedDimension2 = getResizedDimension(this.mMaxHeight, this.mMaxWidth, i15, i14, this.mScaleType);
            options.inJustDecodeBounds = false;
            options.inSampleSize = findBestSampleSize(i14, i15, resizedDimension, resizedDimension2);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
            if (bitmapDecodeByteArray == null || (bitmapDecodeByteArray.getWidth() <= resizedDimension && bitmapDecodeByteArray.getHeight() <= resizedDimension2)) {
                bitmapCreateScaledBitmap = bitmapDecodeByteArray;
            } else {
                bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, resizedDimension, resizedDimension2, true);
                bitmapDecodeByteArray.recycle();
            }
        }
        return bitmapCreateScaledBitmap == null ? C38990k.m116487a(new ParseError(c38987h)) : C38990k.m116488c(bitmapCreateScaledBitmap, C8657e.m34968e(c38987h));
    }

    public static int findBestSampleSize(int i14, int i15, int i16, int i17) {
        double dMin = Math.min(i14 / i16, i15 / i17);
        float f14 = 1.0f;
        while (true) {
            float f15 = 2.0f * f14;
            if (f15 > dMin) {
                return (int) f14;
            }
            f14 = f15;
        }
    }

    private static int getResizedDimension(int i14, int i15, int i16, int i17, ImageView.ScaleType scaleType) {
        if (i14 != 0 || i15 != 0) {
            if (scaleType != ImageView.ScaleType.FIT_XY) {
                if (i14 == 0) {
                    return (int) (i16 * (i15 / i17));
                }
                if (i15 == 0) {
                    return i14;
                }
                double d14 = i17 / i16;
                if (scaleType == ImageView.ScaleType.CENTER_CROP) {
                    double d15 = i15;
                    return ((double) i14) * d14 < d15 ? (int) (d15 / d14) : i14;
                }
                double d16 = i15;
                return ((double) i14) * d14 > d16 ? (int) (d16 / d14) : i14;
            }
            if (i14 != 0) {
                return i14;
            }
        }
        return i16;
    }

    @Override // p376ka.AbstractC38988i
    public void cancel() {
        super.cancel();
        synchronized (this.mLock) {
            this.mListener = null;
        }
    }

    @Override // p376ka.AbstractC38988i
    public AbstractC38988i.c getPriority() {
        return AbstractC38988i.c.LOW;
    }

    @Override // p376ka.AbstractC38988i
    public C38990k<Bitmap> parseNetworkResponse(C38987h c38987h) {
        C38990k<Bitmap> c38990kDoParse;
        synchronized (sDecodeLock) {
            try {
                try {
                    c38990kDoParse = doParse(c38987h);
                } catch (OutOfMemoryError e14) {
                    C38993n.m116492c("Caught OOM for %d byte image, url=%s", Integer.valueOf(c38987h.f151084b.length), this.getUrl());
                    return C38990k.m116487a(new ParseError(e14));
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c38990kDoParse;
    }

    @Override // p376ka.AbstractC38988i
    public void deliverResponse(Bitmap bitmap) {
        C38990k.b<Bitmap> bVar;
        synchronized (this.mLock) {
            bVar = this.mListener;
        }
        if (bVar != null) {
            bVar.onResponse(bitmap);
        }
    }

    @Deprecated
    public C8661i(String str, C38990k.b<Bitmap> bVar, int i14, int i15, Bitmap.Config config, C38990k.a aVar) {
        this(str, bVar, i14, i15, ImageView.ScaleType.CENTER_INSIDE, config, aVar);
    }
}
