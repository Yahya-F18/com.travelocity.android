package androidx.preference;

import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.List;
import p034b3.C5942k;

/* loaded from: classes12.dex */
public class Preference implements Comparable<Preference> {

    /* renamed from: A */
    public int f25580A;

    /* renamed from: B */
    public int f25581B;

    /* renamed from: C */
    public List<Preference> f25582C;

    /* renamed from: D */
    public final View.OnClickListener f25583D;

    /* renamed from: d */
    public Context f25584d;

    /* renamed from: e */
    public int f25585e;

    /* renamed from: f */
    public int f25586f;

    /* renamed from: g */
    public CharSequence f25587g;

    /* renamed from: h */
    public CharSequence f25588h;

    /* renamed from: i */
    public int f25589i;

    /* renamed from: j */
    public String f25590j;

    /* renamed from: k */
    public Intent f25591k;

    /* renamed from: l */
    public String f25592l;

    /* renamed from: m */
    public boolean f25593m;

    /* renamed from: n */
    public boolean f25594n;

    /* renamed from: o */
    public boolean f25595o;

    /* renamed from: p */
    public String f25596p;

    /* renamed from: q */
    public Object f25597q;

    /* renamed from: r */
    public boolean f25598r;

    /* renamed from: s */
    public boolean f25599s;

    /* renamed from: t */
    public boolean f25600t;

    /* renamed from: u */
    public boolean f25601u;

    /* renamed from: v */
    public boolean f25602v;

    /* renamed from: w */
    public boolean f25603w;

    /* renamed from: x */
    public boolean f25604x;

    /* renamed from: y */
    public boolean f25605y;

    /* renamed from: z */
    public boolean f25606z;

    public static class BaseSavedState extends AbsSavedState {
        public static final Parcelable.Creator<BaseSavedState> CREATOR = new C4624a();

        /* renamed from: androidx.preference.Preference$BaseSavedState$a */
        public static class C4624a implements Parcelable.Creator<BaseSavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public BaseSavedState createFromParcel(Parcel parcel) {
                return new BaseSavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public BaseSavedState[] newArray(int i14) {
                return new BaseSavedState[i14];
            }
        }

        public BaseSavedState(Parcel parcel) {
            super(parcel);
        }
    }

    /* renamed from: androidx.preference.Preference$a */
    public class ViewOnClickListenerC4625a implements View.OnClickListener {
        public ViewOnClickListenerC4625a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Preference.this.mo22036F(view);
        }
    }

    public Preference(Context context, AttributeSet attributeSet, int i14, int i15) {
        this.f25585e = Integer.MAX_VALUE;
        this.f25586f = 0;
        this.f25593m = true;
        this.f25594n = true;
        this.f25595o = true;
        this.f25598r = true;
        this.f25599s = true;
        this.f25600t = true;
        this.f25601u = true;
        this.f25602v = true;
        this.f25604x = true;
        this.f25606z = true;
        this.f25580A = C4628R.layout.preference;
        this.f25583D = new ViewOnClickListenerC4625a();
        this.f25584d = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C4628R.styleable.Preference, i14, i15);
        this.f25589i = C5942k.m26655l(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_icon, C4628R.styleable.Preference_android_icon, 0);
        this.f25590j = C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_key, C4628R.styleable.Preference_android_key);
        this.f25587g = C5942k.m26657n(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_title, C4628R.styleable.Preference_android_title);
        this.f25588h = C5942k.m26657n(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_summary, C4628R.styleable.Preference_android_summary);
        this.f25585e = C5942k.m26647d(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_order, C4628R.styleable.Preference_android_order, Integer.MAX_VALUE);
        this.f25592l = C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_fragment, C4628R.styleable.Preference_android_fragment);
        this.f25580A = C5942k.m26655l(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_layout, C4628R.styleable.Preference_android_layout, C4628R.layout.preference);
        this.f25581B = C5942k.m26655l(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_widgetLayout, C4628R.styleable.Preference_android_widgetLayout, 0);
        this.f25593m = C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_enabled, C4628R.styleable.Preference_android_enabled, true);
        this.f25594n = C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_selectable, C4628R.styleable.Preference_android_selectable, true);
        this.f25595o = C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_persistent, C4628R.styleable.Preference_android_persistent, true);
        this.f25596p = C5942k.m26656m(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_dependency, C4628R.styleable.Preference_android_dependency);
        int i16 = C4628R.styleable.Preference_allowDividerAbove;
        this.f25601u = C5942k.m26645b(typedArrayObtainStyledAttributes, i16, i16, this.f25594n);
        int i17 = C4628R.styleable.Preference_allowDividerBelow;
        this.f25602v = C5942k.m26645b(typedArrayObtainStyledAttributes, i17, i17, this.f25594n);
        if (typedArrayObtainStyledAttributes.hasValue(C4628R.styleable.Preference_defaultValue)) {
            this.f25597q = mo22043C(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_defaultValue);
        } else if (typedArrayObtainStyledAttributes.hasValue(C4628R.styleable.Preference_android_defaultValue)) {
            this.f25597q = mo22043C(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_android_defaultValue);
        }
        this.f25606z = C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_shouldDisableView, C4628R.styleable.Preference_android_shouldDisableView, true);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(C4628R.styleable.Preference_singleLineTitle);
        this.f25603w = zHasValue;
        if (zHasValue) {
            this.f25604x = C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_singleLineTitle, C4628R.styleable.Preference_android_singleLineTitle, true);
        }
        this.f25605y = C5942k.m26645b(typedArrayObtainStyledAttributes, C4628R.styleable.Preference_iconSpaceReserved, C4628R.styleable.Preference_android_iconSpaceReserved, false);
        int i18 = C4628R.styleable.Preference_isPreferenceVisible;
        this.f25600t = C5942k.m26645b(typedArrayObtainStyledAttributes, i18, i18, true);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: B */
    public void m22059B(Preference preference, boolean z14) {
        if (this.f25598r == z14) {
            this.f25598r = !z14;
            mo22080z(mo22044J());
            mo22042y();
        }
    }

    /* renamed from: C */
    public Object mo22043C(TypedArray typedArray, int i14) {
        return null;
    }

    /* renamed from: D */
    public void m22060D(Preference preference, boolean z14) {
        if (this.f25599s == z14) {
            this.f25599s = !z14;
            mo22080z(mo22044J());
            mo22042y();
        }
    }

    /* renamed from: E */
    public void m22061E() {
        if (mo22079x()) {
            mo22039A();
            m22076t();
            if (this.f25591k != null) {
                m22068i().startActivity(this.f25591k);
            }
        }
    }

    /* renamed from: F */
    public void mo22036F(View view) {
        m22061E();
    }

    /* renamed from: G */
    public boolean m22062G(boolean z14) {
        if (!m22065K()) {
            return false;
        }
        if (z14 == m22072p(!z14)) {
            return true;
        }
        m22075s();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: H */
    public boolean m22063H(int i14) {
        if (!m22065K()) {
            return false;
        }
        if (i14 == m22073q(~i14)) {
            return true;
        }
        m22075s();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: I */
    public boolean m22064I(String str) {
        if (!m22065K()) {
            return false;
        }
        Object obj = null;
        if (TextUtils.equals(str, m22074r(null))) {
            return true;
        }
        m22075s();
        obj.getClass();
        throw null;
    }

    /* renamed from: J */
    public boolean mo22044J() {
        return !mo22079x();
    }

    /* renamed from: K */
    public boolean m22065K() {
        return false;
    }

    /* renamed from: a */
    public boolean m22066a(Object obj) {
        return true;
    }

    @Override // java.lang.Comparable
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull Preference preference) {
        int i14 = this.f25585e;
        int i15 = preference.f25585e;
        if (i14 != i15) {
            return i14 - i15;
        }
        CharSequence charSequence = this.f25587g;
        CharSequence charSequence2 = preference.f25587g;
        if (charSequence == charSequence2) {
            return 0;
        }
        if (charSequence == null) {
            return 1;
        }
        if (charSequence2 == null) {
            return -1;
        }
        return charSequence.toString().compareToIgnoreCase(preference.f25587g.toString());
    }

    /* renamed from: i */
    public Context m22068i() {
        return this.f25584d;
    }

    /* renamed from: k */
    public StringBuilder m22069k() {
        StringBuilder sb4 = new StringBuilder();
        CharSequence charSequenceM22077v = m22077v();
        if (!TextUtils.isEmpty(charSequenceM22077v)) {
            sb4.append(charSequenceM22077v);
            sb4.append(' ');
        }
        CharSequence charSequenceMo22054u = mo22054u();
        if (!TextUtils.isEmpty(charSequenceMo22054u)) {
            sb4.append(charSequenceMo22054u);
            sb4.append(' ');
        }
        if (sb4.length() > 0) {
            sb4.setLength(sb4.length() - 1);
        }
        return sb4;
    }

    /* renamed from: l */
    public String m22070l() {
        return this.f25592l;
    }

    /* renamed from: m */
    public Intent m22071m() {
        return this.f25591k;
    }

    /* renamed from: p */
    public boolean m22072p(boolean z14) {
        if (!m22065K()) {
            return z14;
        }
        m22075s();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: q */
    public int m22073q(int i14) {
        if (!m22065K()) {
            return i14;
        }
        m22075s();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: r */
    public String m22074r(String str) {
        if (!m22065K()) {
            return str;
        }
        m22075s();
        Object obj = null;
        obj.getClass();
        throw null;
    }

    /* renamed from: s */
    public AbstractC4635a m22075s() {
        return null;
    }

    /* renamed from: t */
    public C4636b m22076t() {
        return null;
    }

    public String toString() {
        return m22069k().toString();
    }

    /* renamed from: u */
    public CharSequence mo22054u() {
        return this.f25588h;
    }

    /* renamed from: v */
    public CharSequence m22077v() {
        return this.f25587g;
    }

    /* renamed from: w */
    public boolean m22078w() {
        return !TextUtils.isEmpty(this.f25590j);
    }

    /* renamed from: x */
    public boolean mo22079x() {
        return this.f25593m && this.f25598r && this.f25599s;
    }

    /* renamed from: z */
    public void mo22080z(boolean z14) {
        List<Preference> list = this.f25582C;
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            list.get(i14).m22059B(this, z14);
        }
    }

    /* renamed from: A */
    public void mo22039A() {
    }

    /* renamed from: y */
    public void mo22042y() {
    }

    public Preference(Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, 0);
    }

    public Preference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C5942k.m26644a(context, C4628R.attr.preferenceStyle, android.R.attr.preferenceStyle));
    }
}
