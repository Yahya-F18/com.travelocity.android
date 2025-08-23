package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import androidx.collection.C1739a1;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.List;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public abstract class PreferenceGroup extends Preference {

    /* renamed from: E */
    public List<Preference> f25608E;

    /* renamed from: F */
    public boolean f25609F;

    /* renamed from: G */
    public int f25610G;

    /* renamed from: H */
    public boolean f25611H;

    /* renamed from: I */
    public int f25612I;

    /* renamed from: J */
    public final C1739a1<String, Long> f25613J;

    /* renamed from: K */
    public final Handler f25614K;

    /* renamed from: L */
    public final Runnable f25615L;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4626a();

        /* renamed from: d */
        public int f25616d;

        /* renamed from: androidx.preference.PreferenceGroup$SavedState$a */
        public static class C4626a implements Parcelable.Creator<SavedState> {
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
            this.f25616d = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f25616d);
        }
    }

    /* renamed from: androidx.preference.PreferenceGroup$a */
    public class RunnableC4627a implements Runnable {
        public RunnableC4627a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.f25613J.clear();
            }
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        this.f25609F = true;
        this.f25610G = 0;
        this.f25611H = false;
        this.f25612I = Integer.MAX_VALUE;
        this.f25613J = new C1739a1<>();
        this.f25614K = new Handler();
        this.f25615L = new RunnableC4627a();
        this.f25608E = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.PreferenceGroup, i14, i15);
        int i16 = C4628R.styleable.PreferenceGroup_orderingFromXml;
        this.f25609F = C5942k.m26645b(typedArrayObtainStyledAttributes, i16, i16, true);
        if (typedArrayObtainStyledAttributes.hasValue(C4628R.styleable.PreferenceGroup_initialExpandedChildrenCount)) {
            int i17 = C4628R.styleable.PreferenceGroup_initialExpandedChildrenCount;
            m22085N(C5942k.m26647d(typedArrayObtainStyledAttributes, i17, i17, Integer.MAX_VALUE));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: L */
    public Preference m22083L(int i14) {
        return this.f25608E.get(i14);
    }

    /* renamed from: M */
    public int m22084M() {
        return this.f25608E.size();
    }

    /* renamed from: N */
    public void m22085N(int i14) {
        if (i14 != Integer.MAX_VALUE && !m22078w()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.f25612I = i14;
    }

    @Override // androidx.preference.Preference
    /* renamed from: z */
    public void mo22080z(boolean z14) {
        super.mo22080z(z14);
        int iM22084M = m22084M();
        for (int i14 = 0; i14 < iM22084M; i14++) {
            m22083L(i14).m22060D(this, z14);
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
