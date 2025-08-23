package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Checkable;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.customview.view.AbsSavedState;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* loaded from: classes10.dex */
public class CheckableImageButton extends AppCompatImageButton implements Checkable {

    /* renamed from: j */
    public static final int[] f62265j = {R.attr.state_checked};

    /* renamed from: g */
    public boolean f62266g;

    /* renamed from: h */
    public boolean f62267h;

    /* renamed from: i */
    public boolean f62268i;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C18957a();

        /* renamed from: f */
        public boolean f62269f;

        /* renamed from: com.google.android.material.internal.CheckableImageButton$SavedState$a */
        public class C18957a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@NonNull Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            @NonNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(@NonNull Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        /* renamed from: b */
        private void m50952b(@NonNull Parcel parcel) {
            this.f62269f = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f62269f ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            m50952b(parcel);
        }
    }

    /* renamed from: com.google.android.material.internal.CheckableImageButton$a */
    public class C18958a extends C46013a {
        public C18958a() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityEvent(View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
            accessibilityEvent.setChecked(CheckableImageButton.this.isChecked());
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168182e0(CheckableImageButton.this.m50951a());
            c53645j.m168184f0(CheckableImageButton.this.isChecked());
        }
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.imageButtonStyle);
    }

    /* renamed from: a */
    public boolean m50951a() {
        return this.f62267h;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f62266g;
    }

    @Override // android.widget.ImageView, android.view.View
    public int[] onCreateDrawableState(int i14) {
        if (!this.f62266g) {
            return super.onCreateDrawableState(i14);
        }
        int[] iArr = f62265j;
        return View.mergeDrawableStates(super.onCreateDrawableState(i14 + iArr.length), iArr);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        setChecked(savedState.f62269f);
    }

    @Override // android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f62269f = this.f62266g;
        return savedState;
    }

    public void setCheckable(boolean z14) {
        if (this.f62267h != z14) {
            this.f62267h = z14;
            sendAccessibilityEvent(0);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z14) {
        if (!this.f62267h || this.f62266g == z14) {
            return;
        }
        this.f62266g = z14;
        refreshDrawableState();
        sendAccessibilityEvent(2048);
    }

    public void setPressable(boolean z14) {
        this.f62268i = z14;
    }

    @Override // android.view.View
    public void setPressed(boolean z14) {
        if (this.f62268i) {
            super.setPressed(z14);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f62266g);
    }

    public CheckableImageButton(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f62267h = true;
        this.f62268i = true;
        C46023c1.m145021n0(this, new C18958a());
    }
}
