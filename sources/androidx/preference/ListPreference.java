package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public class ListPreference extends DialogPreference {

    /* renamed from: K */
    public CharSequence[] f25570K;

    /* renamed from: L */
    public CharSequence[] f25571L;

    /* renamed from: M */
    public String f25572M;

    /* renamed from: N */
    public String f25573N;

    /* renamed from: O */
    public boolean f25574O;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4622a();

        /* renamed from: d */
        public String f25575d;

        /* renamed from: androidx.preference.ListPreference$SavedState$a */
        public static class C4622a implements Parcelable.Creator<SavedState> {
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
            this.f25575d = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeString(this.f25575d);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.ListPreference, i14, i15);
        this.f25570K = C5942k.m26658o(typedArrayObtainStyledAttributes, C4628R.styleable.ListPreference_entries, C4628R.styleable.ListPreference_android_entries);
        this.f25571L = C5942k.m26658o(typedArrayObtainStyledAttributes, C4628R.styleable.ListPreference_entryValues, C4628R.styleable.ListPreference_android_entryValues);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, C4628R.styleable.Preference, i14, i15);
        this.f25573N = C5942k.m26656m(typedArrayObtainStyledAttributes2, C4628R.styleable.Preference_summary, C4628R.styleable.Preference_android_summary);
        typedArrayObtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    /* renamed from: C */
    public Object mo22043C(TypedArray typedArray, int i14) {
        return typedArray.getString(i14);
    }

    /* renamed from: L */
    public int m22047L(String str) {
        CharSequence[] charSequenceArr;
        if (str == null || (charSequenceArr = this.f25571L) == null) {
            return -1;
        }
        for (int length = charSequenceArr.length - 1; length >= 0; length--) {
            if (this.f25571L[length].equals(str)) {
                return length;
            }
        }
        return -1;
    }

    /* renamed from: M */
    public CharSequence[] m22048M() {
        return this.f25570K;
    }

    /* renamed from: N */
    public CharSequence m22049N() {
        CharSequence[] charSequenceArr;
        int iM22052Q = m22052Q();
        if (iM22052Q < 0 || (charSequenceArr = this.f25570K) == null) {
            return null;
        }
        return charSequenceArr[iM22052Q];
    }

    /* renamed from: O */
    public CharSequence[] m22050O() {
        return this.f25571L;
    }

    /* renamed from: P */
    public String m22051P() {
        return this.f25572M;
    }

    /* renamed from: Q */
    public final int m22052Q() {
        return m22047L(this.f25572M);
    }

    /* renamed from: R */
    public void m22053R(String str) {
        boolean zEquals = TextUtils.equals(this.f25572M, str);
        if (zEquals && this.f25574O) {
            return;
        }
        this.f25572M = str;
        this.f25574O = true;
        m22064I(str);
        if (zEquals) {
            return;
        }
        mo22042y();
    }

    @Override // androidx.preference.Preference
    /* renamed from: u */
    public CharSequence mo22054u() {
        CharSequence charSequenceM22049N = m22049N();
        String str = this.f25573N;
        if (str == null) {
            return super.mo22054u();
        }
        if (charSequenceM22049N == null) {
            charSequenceM22049N = "";
        }
        return String.format(str, charSequenceM22049N);
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5942k.m26644a(context, C4628R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}
