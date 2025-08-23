package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.preference.Preference;
import androidx.preference.internal.AbstractMultiSelectListPreference;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public class MultiSelectListPreference extends AbstractMultiSelectListPreference {

    /* renamed from: K */
    public CharSequence[] f25576K;

    /* renamed from: L */
    public CharSequence[] f25577L;

    /* renamed from: M */
    public Set<String> f25578M;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4623a();

        /* renamed from: d */
        public Set<String> f25579d;

        /* renamed from: androidx.preference.MultiSelectListPreference$SavedState$a */
        public static class C4623a implements Parcelable.Creator<SavedState> {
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
            int i14 = parcel.readInt();
            this.f25579d = new HashSet();
            String[] strArr = new String[i14];
            parcel.readStringArray(strArr);
            Collections.addAll(this.f25579d, strArr);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f25579d.size());
            Set<String> set = this.f25579d;
            parcel.writeStringArray((String[]) set.toArray(new String[set.size()]));
        }
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f25578M = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.MultiSelectListPreference, i14, i15);
        this.f25576K = C5942k.m26658o(typedArrayObtainStyledAttributes, C4628R.styleable.MultiSelectListPreference_entries, C4628R.styleable.MultiSelectListPreference_android_entries);
        this.f25577L = C5942k.m26658o(typedArrayObtainStyledAttributes, C4628R.styleable.MultiSelectListPreference_entryValues, C4628R.styleable.MultiSelectListPreference_android_entryValues);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* renamed from: C */
    public Object mo22043C(TypedArray typedArray, int i14) {
        CharSequence[] textArray = typedArray.getTextArray(i14);
        HashSet hashSet = new HashSet();
        for (CharSequence charSequence : textArray) {
            hashSet.add(charSequence.toString());
        }
        return hashSet;
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public MultiSelectListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5942k.m26644a(context, C4628R.attr.dialogPreferenceStyle, android.R.attr.dialogPreferenceStyle));
    }
}
