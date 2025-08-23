package com.airbnb.lottie;

import android.animation.Animator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import ba.C6262e;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import p273h.C31123a;
import p315ia.C33940d;
import p315ia.C33944h;
import p341ja.C36310c;

/* loaded from: classes12.dex */
public class LottieAnimationView extends AppCompatImageView {

    /* renamed from: r */
    public static final String f43529r = "LottieAnimationView";

    /* renamed from: s */
    public static final InterfaceC8620h0<Throwable> f43530s = new InterfaceC8620h0() { // from class: com.airbnb.lottie.e
        @Override // com.airbnb.lottie.InterfaceC8620h0
        public final void onResult(Object obj) {
            LottieAnimationView.m34717d((Throwable) obj);
        }
    };

    /* renamed from: d */
    public final InterfaceC8620h0<C8619h> f43531d;

    /* renamed from: e */
    public final InterfaceC8620h0<Throwable> f43532e;

    /* renamed from: f */
    public InterfaceC8620h0<Throwable> f43533f;

    /* renamed from: g */
    public int f43534g;

    /* renamed from: h */
    public final LottieDrawable f43535h;

    /* renamed from: i */
    public String f43536i;

    /* renamed from: j */
    public int f43537j;

    /* renamed from: k */
    public boolean f43538k;

    /* renamed from: l */
    public boolean f43539l;

    /* renamed from: m */
    public boolean f43540m;

    /* renamed from: n */
    public final Set<EnumC8599b> f43541n;

    /* renamed from: o */
    public final Set<InterfaceC8624j0> f43542o;

    /* renamed from: p */
    public C8632n0<C8619h> f43543p;

    /* renamed from: q */
    public C8619h f43544q;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C8597a();

        /* renamed from: d */
        public String f43545d;

        /* renamed from: e */
        public int f43546e;

        /* renamed from: f */
        public float f43547f;

        /* renamed from: g */
        public boolean f43548g;

        /* renamed from: h */
        public String f43549h;

        /* renamed from: i */
        public int f43550i;

        /* renamed from: j */
        public int f43551j;

        /* renamed from: com.airbnb.lottie.LottieAnimationView$SavedState$a */
        public class C8597a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, C8598a c8598a) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeString(this.f43545d);
            parcel.writeFloat(this.f43547f);
            parcel.writeInt(this.f43548g ? 1 : 0);
            parcel.writeString(this.f43549h);
            parcel.writeInt(this.f43550i);
            parcel.writeInt(this.f43551j);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f43545d = parcel.readString();
            this.f43547f = parcel.readFloat();
            this.f43548g = parcel.readInt() == 1;
            this.f43549h = parcel.readString();
            this.f43550i = parcel.readInt();
            this.f43551j = parcel.readInt();
        }
    }

    /* renamed from: com.airbnb.lottie.LottieAnimationView$a */
    public class C8598a implements InterfaceC8620h0<Throwable> {
        public C8598a() {
        }

        @Override // com.airbnb.lottie.InterfaceC8620h0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onResult(Throwable th4) {
            if (LottieAnimationView.this.f43534g != 0) {
                LottieAnimationView lottieAnimationView = LottieAnimationView.this;
                lottieAnimationView.setImageResource(lottieAnimationView.f43534g);
            }
            (LottieAnimationView.this.f43533f == null ? LottieAnimationView.f43530s : LottieAnimationView.this.f43533f).onResult(th4);
        }
    }

    /* renamed from: com.airbnb.lottie.LottieAnimationView$b */
    public enum EnumC8599b {
        SET_ANIMATION,
        SET_PROGRESS,
        SET_REPEAT_MODE,
        SET_REPEAT_COUNT,
        SET_IMAGE_ASSETS,
        PLAY_OPTION
    }

    public LottieAnimationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f43531d = new InterfaceC8620h0() { // from class: com.airbnb.lottie.g
            @Override // com.airbnb.lottie.InterfaceC8620h0
            public final void onResult(Object obj) {
                this.f43633d.setComposition((C8619h) obj);
            }
        };
        this.f43532e = new C8598a();
        this.f43534g = 0;
        this.f43535h = new LottieDrawable();
        this.f43538k = false;
        this.f43539l = false;
        this.f43540m = true;
        this.f43541n = new HashSet();
        this.f43542o = new HashSet();
        m34730q(attributeSet, C8603R.attr.lottieAnimationViewStyle);
    }

    /* renamed from: c */
    public static /* synthetic */ C8628l0 m34716c(LottieAnimationView lottieAnimationView, String str) {
        return lottieAnimationView.f43540m ? C8640s.m34915n(lottieAnimationView.getContext(), str) : C8640s.m34916o(lottieAnimationView.getContext(), str, null);
    }

    /* renamed from: d */
    public static /* synthetic */ void m34717d(Throwable th4) {
        if (!C33944h.m101014k(th4)) {
            throw new IllegalStateException("Unable to parse composition", th4);
        }
        C33940d.m100967d("Unable to load composition.", th4);
    }

    /* renamed from: e */
    public static /* synthetic */ C8628l0 m34718e(LottieAnimationView lottieAnimationView, int i14) {
        return lottieAnimationView.f43540m ? C8640s.m34926y(lottieAnimationView.getContext(), i14) : C8640s.m34927z(lottieAnimationView.getContext(), i14, null);
    }

    private void setCompositionTask(C8632n0<C8619h> c8632n0) {
        this.f43541n.add(EnumC8599b.SET_ANIMATION);
        m34726m();
        m34725l();
        this.f43543p = c8632n0.m34878d(this.f43531d).m34877c(this.f43532e);
    }

    public boolean getClipToCompositionBounds() {
        return this.f43535h.m34767F();
    }

    public C8619h getComposition() {
        return this.f43544q;
    }

    public long getDuration() {
        C8619h c8619h = this.f43544q;
        if (c8619h != null) {
            return (long) c8619h.m34850d();
        }
        return 0L;
    }

    public int getFrame() {
        return this.f43535h.m34775J();
    }

    public String getImageAssetsFolder() {
        return this.f43535h.m34779L();
    }

    public boolean getMaintainOriginalImageBounds() {
        return this.f43535h.m34783N();
    }

    public float getMaxFrame() {
        return this.f43535h.m34784O();
    }

    public float getMinFrame() {
        return this.f43535h.m34785P();
    }

    public C8636p0 getPerformanceTracker() {
        return this.f43535h.m34786Q();
    }

    public float getProgress() {
        return this.f43535h.m34787R();
    }

    public EnumC8638q0 getRenderMode() {
        return this.f43535h.m34788S();
    }

    public int getRepeatCount() {
        return this.f43535h.m34789T();
    }

    public int getRepeatMode() {
        return this.f43535h.m34790U();
    }

    public float getSpeed() {
        return this.f43535h.m34791V();
    }

    /* renamed from: i */
    public void m34722i(Animator.AnimatorListener animatorListener) {
        this.f43535h.m34811p(animatorListener);
    }

    @Override // android.view.View
    public void invalidate() {
        super.invalidate();
        Drawable drawable = getDrawable();
        if ((drawable instanceof LottieDrawable) && ((LottieDrawable) drawable).m34788S() == EnumC8638q0.SOFTWARE) {
            this.f43535h.invalidateSelf();
        }
    }

    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(@NonNull Drawable drawable) {
        Drawable drawable2 = getDrawable();
        LottieDrawable lottieDrawable = this.f43535h;
        if (drawable2 == lottieDrawable) {
            super.invalidateDrawable(lottieDrawable);
        } else {
            super.invalidateDrawable(drawable);
        }
    }

    /* renamed from: j */
    public boolean m34723j(@NonNull InterfaceC8624j0 interfaceC8624j0) {
        C8619h c8619h = this.f43544q;
        if (c8619h != null) {
            interfaceC8624j0.mo34872a(c8619h);
        }
        return this.f43542o.add(interfaceC8624j0);
    }

    /* renamed from: k */
    public <T> void m34724k(C6262e c6262e, T t14, C36310c<T> c36310c) {
        this.f43535h.m34813q(c6262e, t14, c36310c);
    }

    /* renamed from: l */
    public final void m34725l() {
        C8632n0<C8619h> c8632n0 = this.f43543p;
        if (c8632n0 != null) {
            c8632n0.m34883i(this.f43531d);
            this.f43543p.m34882h(this.f43532e);
        }
    }

    /* renamed from: m */
    public final void m34726m() {
        this.f43544q = null;
        this.f43535h.m34819t();
    }

    /* renamed from: n */
    public void m34727n(boolean z14) {
        this.f43535h.m34831z(z14);
    }

    /* renamed from: o */
    public final C8632n0<C8619h> m34728o(final String str) {
        return isInEditMode() ? new C8632n0<>(new Callable() { // from class: com.airbnb.lottie.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.m34716c(this.f43623d, str);
            }
        }, true) : this.f43540m ? C8640s.m34913l(getContext(), str) : C8640s.m34914m(getContext(), str, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (isInEditMode() || !this.f43539l) {
            return;
        }
        this.f43535h.m34799d0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i14;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        this.f43536i = savedState.f43545d;
        Set<EnumC8599b> set = this.f43541n;
        EnumC8599b enumC8599b = EnumC8599b.SET_ANIMATION;
        if (!set.contains(enumC8599b) && !TextUtils.isEmpty(this.f43536i)) {
            setAnimation(this.f43536i);
        }
        this.f43537j = savedState.f43546e;
        if (!this.f43541n.contains(enumC8599b) && (i14 = this.f43537j) != 0) {
            setAnimation(i14);
        }
        if (!this.f43541n.contains(EnumC8599b.SET_PROGRESS)) {
            m34737x(savedState.f43547f, false);
        }
        if (!this.f43541n.contains(EnumC8599b.PLAY_OPTION) && savedState.f43548g) {
            m34733t();
        }
        if (!this.f43541n.contains(EnumC8599b.SET_IMAGE_ASSETS)) {
            setImageAssetsFolder(savedState.f43549h);
        }
        if (!this.f43541n.contains(EnumC8599b.SET_REPEAT_MODE)) {
            setRepeatMode(savedState.f43550i);
        }
        if (this.f43541n.contains(EnumC8599b.SET_REPEAT_COUNT)) {
            return;
        }
        setRepeatCount(savedState.f43551j);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f43545d = this.f43536i;
        savedState.f43546e = this.f43537j;
        savedState.f43547f = this.f43535h.m34787R();
        savedState.f43548g = this.f43535h.m34796a0();
        savedState.f43549h = this.f43535h.m34779L();
        savedState.f43550i = this.f43535h.m34790U();
        savedState.f43551j = this.f43535h.m34789T();
        return savedState;
    }

    /* renamed from: p */
    public final C8632n0<C8619h> m34729p(final int i14) {
        return isInEditMode() ? new C8632n0<>(new Callable() { // from class: com.airbnb.lottie.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return LottieAnimationView.m34718e(this.f43629d, i14);
            }
        }, true) : this.f43540m ? C8640s.m34924w(getContext(), i14) : C8640s.m34925x(getContext(), i14, null);
    }

    /* renamed from: q */
    public final void m34730q(AttributeSet attributeSet, int i14) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C8603R.styleable.LottieAnimationView, i14, 0);
        this.f43540m = typedArrayObtainStyledAttributes.getBoolean(C8603R.styleable.LottieAnimationView_lottie_cacheComposition, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_rawRes);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_fileName);
        boolean zHasValue3 = typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_url);
        if (zHasValue && zHasValue2) {
            throw new IllegalArgumentException("lottie_rawRes and lottie_fileName cannot be used at the same time. Please use only one at once.");
        }
        if (zHasValue) {
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(C8603R.styleable.LottieAnimationView_lottie_rawRes, 0);
            if (resourceId != 0) {
                setAnimation(resourceId);
            }
        } else if (zHasValue2) {
            String string2 = typedArrayObtainStyledAttributes.getString(C8603R.styleable.LottieAnimationView_lottie_fileName);
            if (string2 != null) {
                setAnimation(string2);
            }
        } else if (zHasValue3 && (string = typedArrayObtainStyledAttributes.getString(C8603R.styleable.LottieAnimationView_lottie_url)) != null) {
            setAnimationFromUrl(string);
        }
        setFallbackResource(typedArrayObtainStyledAttributes.getResourceId(C8603R.styleable.LottieAnimationView_lottie_fallbackRes, 0));
        if (typedArrayObtainStyledAttributes.getBoolean(C8603R.styleable.LottieAnimationView_lottie_autoPlay, false)) {
            this.f43539l = true;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(C8603R.styleable.LottieAnimationView_lottie_loop, false)) {
            this.f43535h.m34768F0(-1);
        }
        if (typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_repeatMode)) {
            setRepeatMode(typedArrayObtainStyledAttributes.getInt(C8603R.styleable.LottieAnimationView_lottie_repeatMode, 1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_repeatCount)) {
            setRepeatCount(typedArrayObtainStyledAttributes.getInt(C8603R.styleable.LottieAnimationView_lottie_repeatCount, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_speed)) {
            setSpeed(typedArrayObtainStyledAttributes.getFloat(C8603R.styleable.LottieAnimationView_lottie_speed, 1.0f));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_clipToCompositionBounds)) {
            setClipToCompositionBounds(typedArrayObtainStyledAttributes.getBoolean(C8603R.styleable.LottieAnimationView_lottie_clipToCompositionBounds, true));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_defaultFontFileExtension)) {
            setDefaultFontFileExtension(typedArrayObtainStyledAttributes.getString(C8603R.styleable.LottieAnimationView_lottie_defaultFontFileExtension));
        }
        setImageAssetsFolder(typedArrayObtainStyledAttributes.getString(C8603R.styleable.LottieAnimationView_lottie_imageAssetsFolder));
        m34737x(typedArrayObtainStyledAttributes.getFloat(C8603R.styleable.LottieAnimationView_lottie_progress, 0.0f), typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_progress));
        m34727n(typedArrayObtainStyledAttributes.getBoolean(C8603R.styleable.LottieAnimationView_lottie_enableMergePathsForKitKatAndAbove, false));
        if (typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_colorFilter)) {
            m34724k(new C6262e("**"), InterfaceC8626k0.f43672K, new C36310c(new SimpleColorFilter(C31123a.m92801a(getContext(), typedArrayObtainStyledAttributes.getResourceId(C8603R.styleable.LottieAnimationView_lottie_colorFilter, -1)).getDefaultColor())));
        }
        if (typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_renderMode)) {
            int i15 = C8603R.styleable.LottieAnimationView_lottie_renderMode;
            EnumC8638q0 enumC8638q0 = EnumC8638q0.AUTOMATIC;
            int iOrdinal = typedArrayObtainStyledAttributes.getInt(i15, enumC8638q0.ordinal());
            if (iOrdinal >= EnumC8638q0.values().length) {
                iOrdinal = enumC8638q0.ordinal();
            }
            setRenderMode(EnumC8638q0.values()[iOrdinal]);
        }
        setIgnoreDisabledSystemAnimations(typedArrayObtainStyledAttributes.getBoolean(C8603R.styleable.LottieAnimationView_lottie_ignoreDisabledSystemAnimations, false));
        if (typedArrayObtainStyledAttributes.hasValue(C8603R.styleable.LottieAnimationView_lottie_useCompositionFrameRate)) {
            setUseCompositionFrameRate(typedArrayObtainStyledAttributes.getBoolean(C8603R.styleable.LottieAnimationView_lottie_useCompositionFrameRate, false));
        }
        typedArrayObtainStyledAttributes.recycle();
        this.f43535h.m34776J0(Boolean.valueOf(C33944h.m101009f(getContext()) != 0.0f));
    }

    /* renamed from: r */
    public boolean m34731r() {
        return this.f43535h.m34795Z();
    }

    /* renamed from: s */
    public void m34732s() {
        this.f43539l = false;
        this.f43535h.m34798c0();
    }

    public void setAnimation(int i14) {
        this.f43537j = i14;
        this.f43536i = null;
        setCompositionTask(m34729p(i14));
    }

    @Deprecated
    public void setAnimationFromJson(String str) {
        m34735v(str, null);
    }

    public void setAnimationFromUrl(String str) {
        setCompositionTask(this.f43540m ? C8640s.m34892A(getContext(), str) : C8640s.m34893B(getContext(), str, null));
    }

    public void setApplyingOpacityToLayersEnabled(boolean z14) {
        this.f43535h.m34804i0(z14);
    }

    public void setCacheComposition(boolean z14) {
        this.f43540m = z14;
    }

    public void setClipToCompositionBounds(boolean z14) {
        this.f43535h.m34805j0(z14);
    }

    public void setComposition(@NonNull C8619h c8619h) {
        if (C8608c.f43606a) {
            Log.v(f43529r, "Set Composition \n" + c8619h);
        }
        this.f43535h.setCallback(this);
        this.f43544q = c8619h;
        this.f43538k = true;
        boolean zM34806k0 = this.f43535h.m34806k0(c8619h);
        this.f43538k = false;
        if (getDrawable() != this.f43535h || zM34806k0) {
            if (!zM34806k0) {
                m34736w();
            }
            onVisibilityChanged(this, getVisibility());
            requestLayout();
            Iterator<InterfaceC8624j0> it = this.f43542o.iterator();
            while (it.hasNext()) {
                it.next().mo34872a(c8619h);
            }
        }
    }

    public void setDefaultFontFileExtension(String str) {
        this.f43535h.m34807l0(str);
    }

    public void setFailureListener(InterfaceC8620h0<Throwable> interfaceC8620h0) {
        this.f43533f = interfaceC8620h0;
    }

    public void setFallbackResource(int i14) {
        this.f43534g = i14;
    }

    public void setFontAssetDelegate(C8604a c8604a) {
        this.f43535h.m34808m0(c8604a);
    }

    public void setFontMap(Map<String, Typeface> map) {
        this.f43535h.m34809n0(map);
    }

    public void setFrame(int i14) {
        this.f43535h.m34810o0(i14);
    }

    public void setIgnoreDisabledSystemAnimations(boolean z14) {
        this.f43535h.m34812p0(z14);
    }

    public void setImageAssetDelegate(InterfaceC8606b interfaceC8606b) {
        this.f43535h.m34814q0(interfaceC8606b);
    }

    public void setImageAssetsFolder(String str) {
        this.f43535h.m34816r0(str);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        m34725l();
        super.setImageBitmap(bitmap);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        m34725l();
        super.setImageDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i14) {
        m34725l();
        super.setImageResource(i14);
    }

    public void setMaintainOriginalImageBounds(boolean z14) {
        this.f43535h.m34818s0(z14);
    }

    public void setMaxFrame(int i14) {
        this.f43535h.m34820t0(i14);
    }

    public void setMaxProgress(float f14) {
        this.f43535h.m34824v0(f14);
    }

    public void setMinAndMaxFrame(String str) {
        this.f43535h.m34828x0(str);
    }

    public void setMinFrame(int i14) {
        this.f43535h.m34830y0(i14);
    }

    public void setMinProgress(float f14) {
        this.f43535h.m34758A0(f14);
    }

    public void setOutlineMasksAndMattes(boolean z14) {
        this.f43535h.m34760B0(z14);
    }

    public void setPerformanceTrackingEnabled(boolean z14) {
        this.f43535h.m34762C0(z14);
    }

    public void setProgress(float f14) {
        m34737x(f14, true);
    }

    public void setRenderMode(EnumC8638q0 enumC8638q0) {
        this.f43535h.m34766E0(enumC8638q0);
    }

    public void setRepeatCount(int i14) {
        this.f43541n.add(EnumC8599b.SET_REPEAT_COUNT);
        this.f43535h.m34768F0(i14);
    }

    public void setRepeatMode(int i14) {
        this.f43541n.add(EnumC8599b.SET_REPEAT_MODE);
        this.f43535h.m34770G0(i14);
    }

    public void setSafeMode(boolean z14) {
        this.f43535h.m34772H0(z14);
    }

    public void setSpeed(float f14) {
        this.f43535h.m34774I0(f14);
    }

    public void setTextDelegate(C8639r0 c8639r0) {
        this.f43535h.m34778K0(c8639r0);
    }

    public void setUseCompositionFrameRate(boolean z14) {
        this.f43535h.m34780L0(z14);
    }

    /* renamed from: t */
    public void m34733t() {
        this.f43541n.add(EnumC8599b.PLAY_OPTION);
        this.f43535h.m34799d0();
    }

    /* renamed from: u */
    public void m34734u(InputStream inputStream, String str) {
        setCompositionTask(C8640s.m34917p(inputStream, str));
    }

    @Override // android.view.View
    public void unscheduleDrawable(Drawable drawable) {
        LottieDrawable lottieDrawable;
        if (!this.f43538k && drawable == (lottieDrawable = this.f43535h) && lottieDrawable.m34795Z()) {
            m34732s();
        } else if (!this.f43538k && (drawable instanceof LottieDrawable)) {
            LottieDrawable lottieDrawable2 = (LottieDrawable) drawable;
            if (lottieDrawable2.m34795Z()) {
                lottieDrawable2.m34798c0();
            }
        }
        super.unscheduleDrawable(drawable);
    }

    /* renamed from: v */
    public void m34735v(String str, String str2) {
        m34734u(new ByteArrayInputStream(str.getBytes()), str2);
    }

    /* renamed from: w */
    public final void m34736w() {
        boolean zM34731r = m34731r();
        setImageDrawable(null);
        setImageDrawable(this.f43535h);
        if (zM34731r) {
            this.f43535h.m34802g0();
        }
    }

    /* renamed from: x */
    public final void m34737x(float f14, boolean z14) {
        if (z14) {
            this.f43541n.add(EnumC8599b.SET_PROGRESS);
        }
        this.f43535h.m34764D0(f14);
    }

    public void setMaxFrame(String str) {
        this.f43535h.m34822u0(str);
    }

    public void setMinFrame(String str) {
        this.f43535h.m34832z0(str);
    }

    public void setAnimation(String str) {
        this.f43536i = str;
        this.f43537j = 0;
        setCompositionTask(m34728o(str));
    }
}
