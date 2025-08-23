package com.expedia.bookings.androidcommon.bitmaps;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.ImageView;
import com.squareup.picasso.C20376l;
import com.squareup.picasso.C20383s;
import com.squareup.picasso.C20386v;
import com.squareup.picasso.EnumC20379o;
import com.squareup.picasso.InterfaceC20361a0;
import com.squareup.picasso.InterfaceC20368e;
import java.util.List;

/* loaded from: classes3.dex */
public class PicassoHelper implements InterfaceC20361a0, InterfaceC20368e {
    public static C20376l mPicassoLruCache;
    public static int numImages;
    private boolean mCacheEnabled;
    private InterfaceC20368e mCallback;
    private boolean mCenterCrop;
    private Drawable mDefaultDrawable;
    private int mDefaultResId;
    private int mErrorResId;
    private boolean mFade;
    private boolean mFit;
    private int mIndex;
    private boolean mPalette;
    private C20383s mPicasso;
    private int mResId;
    private String mTag;
    private PicassoTarget mTarget;
    private String mUrl;
    private List<String> mUrls;
    private ImageView mView;

    private boolean canRetryImageRetrieval() {
        do {
            List<String> list = this.mUrls;
            if (list == null || this.mIndex + 1 >= list.size()) {
                return false;
            }
            this.mIndex++;
        } while (FailedUrlCache.getInstance().contains(getUrl()));
        return true;
    }

    public static void clearCache() {
        C20376l c20376l = mPicassoLruCache;
        if (c20376l != null) {
            c20376l.m59207d();
        }
    }

    private void loadImage(C20386v c20386v) {
        int i14 = this.mDefaultResId;
        if (i14 != 0) {
            c20386v = c20386v.m59282l(i14);
        } else {
            Drawable drawable = this.mDefaultDrawable;
            if (drawable != null) {
                c20386v = c20386v.m59283m(drawable);
            }
        }
        if (this.mPalette) {
            c20386v = c20386v.m59286p(PaletteTransformation.instance());
        }
        if (this.mFit) {
            c20386v = c20386v.m59274d();
        }
        if (this.mCenterCrop) {
            c20386v = c20386v.m59271a();
        }
        String str = this.mTag;
        if (str != null) {
            c20386v = c20386v.m59285o(str);
        }
        if (!this.mCacheEnabled) {
            c20386v = c20386v.m59280j(EnumC20379o.NO_CACHE, EnumC20379o.NO_STORE);
        }
        PicassoTarget picassoTarget = this.mTarget;
        if (picassoTarget != null) {
            c20386v.m59279i(picassoTarget);
        } else {
            if (this.mView == null) {
                c20386v.m59279i(this);
                return;
            }
            if (!this.mFade) {
                c20386v = c20386v.m59281k();
            }
            c20386v.m59278h(this.mView, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCacheEnabled(boolean z14) {
        this.mCacheEnabled = z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCallback(InterfaceC20368e interfaceC20368e) {
        this.mCallback = interfaceC20368e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCenterCrop(boolean z14) {
        this.mCenterCrop = z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setError(int i14) {
        this.mErrorResId = i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFade(boolean z14) {
        this.mFade = z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setFit(boolean z14) {
        this.mFit = z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setImageView(ImageView imageView) {
        this.mView = imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPaletteTransformation(boolean z14) {
        this.mPalette = z14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaceholder(int i14) {
        this.mDefaultResId = i14;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTag(String str) {
        this.mTag = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTarget(PicassoTarget picassoTarget) {
        this.mTarget = picassoTarget;
    }

    public void getDebugInfo() {
        this.mPicasso.m59236j().m59310a();
    }

    public String getUrl() {
        List<String> list = this.mUrls;
        return (list == null || this.mIndex >= list.size()) ? this.mUrl : this.mUrls.get(this.mIndex);
    }

    public boolean isLoggingEnabled() {
        return this.mPicasso.m59239m();
    }

    public void load(List<String> list) {
        this.mUrls = list;
        retrieveImage();
    }

    @Override // com.squareup.picasso.InterfaceC20361a0
    public void onBitmapFailed(Drawable drawable) {
        FailedUrlCache.getInstance().add(getUrl());
        if (canRetryImageRetrieval()) {
            retrieveImage();
            return;
        }
        int i14 = this.mErrorResId;
        if (i14 != 0) {
            load(i14);
        }
    }

    @Override // com.squareup.picasso.InterfaceC20368e
    public void onError() {
        FailedUrlCache.getInstance().add(getUrl());
        if (canRetryImageRetrieval()) {
            retrieveImage();
            return;
        }
        int i14 = this.mErrorResId;
        if (i14 != 0) {
            PicassoTarget picassoTarget = this.mTarget;
            if (picassoTarget != null) {
                picassoTarget.mIsFallbackImage = true;
            }
            load(i14);
        }
    }

    @Override // com.squareup.picasso.InterfaceC20368e
    public void onSuccess() {
        numImages++;
        InterfaceC20368e interfaceC20368e = this.mCallback;
        if (interfaceC20368e != null) {
            interfaceC20368e.onSuccess();
        }
    }

    public void pause(String str) {
        this.mPicasso.m59243q(str);
    }

    public void resume(String str) {
        this.mPicasso.m59246t(str);
    }

    public void retrieveImage() {
        int i14 = this.mResId;
        if (i14 != 0) {
            loadImage(i14);
            return;
        }
        String url = getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        loadImage(url);
    }

    public void setLoggingEnabled(boolean z14) {
        this.mPicasso.m59247u(z14);
    }

    private PicassoHelper(Context context) {
        this.mDefaultResId = 0;
        this.mDefaultDrawable = null;
        this.mPicasso = C20383s.m59227y(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPlaceholder(Drawable drawable) {
        this.mDefaultDrawable = drawable;
    }

    public static class Builder {
        private boolean mCacheEnabled;
        private InterfaceC20368e mCallback;
        private boolean mCenterCrop;
        private Context mContext;
        private Drawable mDefaultDrawable;
        private int mDefaultResId;
        private boolean mDisableFallback;
        private int mErrorResId;
        private boolean mFade;
        private boolean mFit;
        private boolean mPalette;
        private String mTag;
        private PicassoTarget mTarget;
        private ImageView mView;

        public Builder(Context context) {
            this.mDefaultResId = 0;
            this.mDefaultDrawable = null;
            this.mDisableFallback = false;
            this.mContext = context;
        }

        public Builder applyPaletteTransformation(PaletteCallback paletteCallback) {
            if (paletteCallback != null) {
                this.mPalette = true;
                this.mCallback = paletteCallback;
            }
            return this;
        }

        public PicassoHelper build() {
            PicassoHelper picassoHelper = new PicassoHelper(this.mContext);
            picassoHelper.setPlaceholder(this.mDefaultResId);
            picassoHelper.setPlaceholder(this.mDefaultDrawable);
            picassoHelper.setError(this.mErrorResId);
            picassoHelper.setFit(this.mFit);
            picassoHelper.setCenterCrop(this.mCenterCrop);
            picassoHelper.setPaletteTransformation(this.mPalette);
            PicassoTarget picassoTarget = this.mTarget;
            if (picassoTarget != null) {
                picassoTarget.mIsFallbackImage = false;
                picassoTarget.setCallBack(picassoHelper);
                picassoHelper.setTarget(this.mTarget);
            }
            picassoHelper.setCallback(this.mCallback);
            picassoHelper.setImageView(this.mView);
            picassoHelper.setFade(this.mFade);
            picassoHelper.setTag(this.mTag);
            picassoHelper.setCacheEnabled(this.mCacheEnabled);
            picassoHelper.setDisableFallback(this.mDisableFallback);
            return picassoHelper;
        }

        public Builder centerCrop() {
            this.mCenterCrop = true;
            return this;
        }

        public Builder disableFallback() {
            this.mDisableFallback = true;
            return this;
        }

        public Builder fade() {
            this.mFade = true;
            return this;
        }

        public Builder fit() {
            this.mFit = true;
            return this;
        }

        public Builder setCacheEnabled(boolean z14) {
            this.mCacheEnabled = z14;
            return this;
        }

        public Builder setCallback(InterfaceC20368e interfaceC20368e) {
            this.mCallback = interfaceC20368e;
            return this;
        }

        public Builder setError(int i14) {
            this.mErrorResId = i14;
            return this;
        }

        public Builder setImageView(ImageView imageView) {
            this.mView = imageView;
            return this;
        }

        public Builder setPlaceholder(int i14) {
            if (this.mDefaultDrawable != null) {
                throw new IllegalStateException("A placeholder drawable has already been set. Only one placeholder type is allowed.");
            }
            this.mDefaultResId = i14;
            return this;
        }

        public Builder setTag(String str) {
            this.mTag = str;
            return this;
        }

        public Builder setTarget(PicassoTarget picassoTarget) {
            this.mTarget = picassoTarget;
            return this;
        }

        public Builder setPlaceholder(Drawable drawable) {
            if (this.mDefaultResId == 0) {
                this.mDefaultDrawable = drawable;
                return this;
            }
            throw new IllegalStateException("A placeholder resource ID has already been set. Only one placeholder type is allowed.");
        }

        public Builder(ImageView imageView) {
            this(imageView.getContext());
            this.mView = imageView;
        }
    }

    public void load(String str) {
        this.mUrl = str;
        retrieveImage();
    }

    public void load(int i14) {
        this.mResId = i14;
        retrieveImage();
    }

    private void loadImage(int i14) {
        loadImage(this.mPicasso.m59240n(i14));
    }

    private void loadImage(String str) {
        loadImage(this.mPicasso.m59242p(str));
    }

    @Override // com.squareup.picasso.InterfaceC20361a0
    public void onPrepareLoad(Drawable drawable) {
    }

    public void setDisableFallback(boolean z14) {
    }

    @Override // com.squareup.picasso.InterfaceC20361a0
    public void onBitmapLoaded(Bitmap bitmap, C20383s.e eVar) {
    }
}
