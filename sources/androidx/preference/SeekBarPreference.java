package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.preference.Preference;

/* loaded from: classes12.dex */
public class SeekBarPreference extends Preference {

    /* renamed from: E */
    public int f25620E;

    /* renamed from: F */
    public int f25621F;

    /* renamed from: G */
    public int f25622G;

    /* renamed from: H */
    public int f25623H;

    /* renamed from: I */
    public boolean f25624I;

    /* renamed from: J */
    public SeekBar f25625J;

    /* renamed from: K */
    public TextView f25626K;

    /* renamed from: L */
    public boolean f25627L;

    /* renamed from: M */
    public boolean f25628M;

    /* renamed from: N */
    public SeekBar.OnSeekBarChangeListener f25629N;

    /* renamed from: O */
    public View.OnKeyListener f25630O;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4629a();

        /* renamed from: d */
        public int f25631d;

        /* renamed from: e */
        public int f25632e;

        /* renamed from: f */
        public int f25633f;

        /* renamed from: androidx.preference.SeekBarPreference$SavedState$a */
        public static class C4629a implements Parcelable.Creator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f25631d = parcel.readInt();
            this.f25632e = parcel.readInt();
            this.f25633f = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f25631d);
            parcel.writeInt(this.f25632e);
            parcel.writeInt(this.f25633f);
        }
    }

    /* renamed from: androidx.preference.SeekBarPreference$a */
    public class C4630a implements SeekBar.OnSeekBarChangeListener {
        public C4630a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i14, boolean z14) {
            if (z14) {
                SeekBarPreference seekBarPreference = SeekBarPreference.this;
                if (seekBarPreference.f25624I) {
                    return;
                }
                seekBarPreference.m22091O(seekBar);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f25624I = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f25624I = false;
            int progress = seekBar.getProgress();
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (progress + seekBarPreference.f25621F != seekBarPreference.f25620E) {
                seekBarPreference.m22091O(seekBar);
            }
        }
    }

    /* renamed from: androidx.preference.SeekBarPreference$b */
    public class ViewOnKeyListenerC4631b implements View.OnKeyListener {
        public ViewOnKeyListenerC4631b() {
        }

        @Override // android.view.View.OnKeyListener
        public boolean onKey(View view, int i14, KeyEvent keyEvent) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.f25627L && (i14 == 21 || i14 == 22)) || i14 == 23 || i14 == 66) {
                return false;
            }
            SeekBar seekBar = seekBarPreference.f25625J;
            if (seekBar != null) {
                return seekBar.onKeyDown(i14, keyEvent);
            }
            Log.e("SeekBarPreference", "SeekBar view is null and hence cannot be adjusted.");
            return false;
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f25629N = new C4630a();
        this.f25630O = new ViewOnKeyListenerC4631b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.SeekBarPreference, i14, i15);
        this.f25621F = typedArrayObtainStyledAttributes.getInt(C4628R.styleable.SeekBarPreference_min, 0);
        m22088L(typedArrayObtainStyledAttributes.getInt(C4628R.styleable.SeekBarPreference_android_max, 100));
        m22089M(typedArrayObtainStyledAttributes.getInt(C4628R.styleable.SeekBarPreference_seekBarIncrement, 0));
        this.f25627L = typedArrayObtainStyledAttributes.getBoolean(C4628R.styleable.SeekBarPreference_adjustable, true);
        this.f25628M = typedArrayObtainStyledAttributes.getBoolean(C4628R.styleable.SeekBarPreference_showSeekBarValue, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* renamed from: C */
    public Object mo22043C(TypedArray typedArray, int i14) {
        return Integer.valueOf(typedArray.getInt(i14, 0));
    }

    /* renamed from: L */
    public final void m22088L(int i14) {
        int i15 = this.f25621F;
        if (i14 < i15) {
            i14 = i15;
        }
        if (i14 != this.f25622G) {
            this.f25622G = i14;
            mo22042y();
        }
    }

    /* renamed from: M */
    public final void m22089M(int i14) {
        if (i14 != this.f25623H) {
            this.f25623H = Math.min(this.f25622G - this.f25621F, Math.abs(i14));
            mo22042y();
        }
    }

    /* renamed from: N */
    public final void m22090N(int i14, boolean z14) {
        int i15 = this.f25621F;
        if (i14 < i15) {
            i14 = i15;
        }
        int i16 = this.f25622G;
        if (i14 > i16) {
            i14 = i16;
        }
        if (i14 != this.f25620E) {
            this.f25620E = i14;
            TextView textView = this.f25626K;
            if (textView != null) {
                textView.setText(String.valueOf(i14));
            }
            m22063H(i14);
            if (z14) {
                mo22042y();
            }
        }
    }

    /* renamed from: O */
    public void m22091O(SeekBar seekBar) {
        int progress = this.f25621F + seekBar.getProgress();
        if (progress != this.f25620E) {
            if (m22066a(Integer.valueOf(progress))) {
                m22090N(progress, false);
            } else {
                seekBar.setProgress(this.f25620E - this.f25621F);
            }
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C4628R.attr.seekBarPreferenceStyle);
    }
}
