package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.preference.Preference;

/* loaded from: classes12.dex */
public abstract class TwoStatePreference extends Preference {

    /* renamed from: E */
    public CharSequence f25644E;

    /* renamed from: F */
    public CharSequence f25645F;

    /* renamed from: G */
    public boolean f25646G;

    /* renamed from: H */
    public boolean f25647H;

    /* renamed from: I */
    public boolean f25648I;

    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C4634a();

        /* renamed from: d */
        public boolean f25649d;

        /* renamed from: androidx.preference.TwoStatePreference$SavedState$a */
        public static class C4634a implements Parcelable.Creator<SavedState> {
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
            this.f25649d = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f25649d ? 1 : 0);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
    }

    @Override // androidx.preference.Preference
    /* renamed from: A */
    public void mo22039A() {
        super.mo22039A();
        boolean z14 = !m22102L();
        if (m22066a(Boolean.valueOf(z14))) {
            m22103M(z14);
        }
    }

    @Override // androidx.preference.Preference
    /* renamed from: C */
    public Object mo22043C(TypedArray typedArray, int i14) {
        return Boolean.valueOf(typedArray.getBoolean(i14, false));
    }

    @Override // androidx.preference.Preference
    /* renamed from: J */
    public boolean mo22044J() {
        return (this.f25648I ? this.f25646G : !this.f25646G) || super.mo22044J();
    }

    /* renamed from: L */
    public boolean m22102L() {
        return this.f25646G;
    }

    /* renamed from: M */
    public void m22103M(boolean z14) {
        boolean z15 = this.f25646G != z14;
        if (z15 || !this.f25647H) {
            this.f25646G = z14;
            this.f25647H = true;
            m22062G(z14);
            if (z15) {
                mo22080z(mo22044J());
                mo22042y();
            }
        }
    }

    /* renamed from: N */
    public void m22104N(boolean z14) {
        this.f25648I = z14;
    }

    /* renamed from: O */
    public void m22105O(CharSequence charSequence) {
        this.f25645F = charSequence;
        if (m22102L()) {
            return;
        }
        mo22042y();
    }

    /* renamed from: P */
    public void m22106P(CharSequence charSequence) {
        this.f25644E = charSequence;
        if (m22102L()) {
            mo22042y();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /* renamed from: Q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m22107Q(android.view.View r4) {
        /*
            r3 = this;
            boolean r0 = r4 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            goto L4c
        L5:
            android.widget.TextView r4 = (android.widget.TextView) r4
            boolean r0 = r3.f25646G
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r3.f25644E
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            java.lang.CharSequence r0 = r3.f25644E
            r4.setText(r0)
        L19:
            r0 = r1
            goto L2e
        L1b:
            boolean r0 = r3.f25646G
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r3.f25645F
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r3.f25645F
            r4.setText(r0)
            goto L19
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3e
            java.lang.CharSequence r3 = r3.mo22054u()
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L3e
            r4.setText(r3)
            r0 = r1
        L3e:
            if (r0 != 0) goto L41
            goto L43
        L41:
            r1 = 8
        L43:
            int r3 = r4.getVisibility()
            if (r1 == r3) goto L4c
            r4.setVisibility(r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.TwoStatePreference.m22107Q(android.view.View):void");
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
