package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.material.C18818R;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.internal.C18975m;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;
import pl3.C60556a;
import vl3.C78028c;
import vl3.C78029d;

/* loaded from: classes10.dex */
public final class BadgeState {

    /* renamed from: a */
    public final State f61439a;

    /* renamed from: b */
    public final State f61440b;

    /* renamed from: c */
    public final float f61441c;

    /* renamed from: d */
    public final float f61442d;

    /* renamed from: e */
    public final float f61443e;

    /* renamed from: f */
    public final float f61444f;

    /* renamed from: g */
    public final float f61445g;

    /* renamed from: h */
    public final float f61446h;

    /* renamed from: i */
    public final float f61447i;

    /* renamed from: j */
    public final int f61448j;

    /* renamed from: k */
    public final int f61449k;

    /* renamed from: l */
    public int f61450l;

    public BadgeState(Context context, int i14, int i15, int i16, State state) throws XmlPullParserException, Resources.NotFoundException, IOException {
        State state2 = new State();
        this.f61440b = state2;
        state = state == null ? new State() : state;
        if (i14 != 0) {
            state.f61451d = i14;
        }
        TypedArray typedArrayM49919a = m49919a(context, state.f61451d, i15, i16);
        Resources resources = context.getResources();
        this.f61441c = typedArrayM49919a.getDimensionPixelSize(C18818R.styleable.Badge_badgeRadius, -1);
        this.f61447i = typedArrayM49919a.getDimensionPixelSize(C18818R.styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(C18818R.dimen.mtrl_badge_long_text_horizontal_padding));
        this.f61448j = context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_badge_horizontal_edge_offset);
        this.f61449k = context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.f61442d = typedArrayM49919a.getDimensionPixelSize(C18818R.styleable.Badge_badgeWithTextRadius, -1);
        this.f61443e = typedArrayM49919a.getDimension(C18818R.styleable.Badge_badgeWidth, resources.getDimension(C18818R.dimen.m3_badge_size));
        this.f61445g = typedArrayM49919a.getDimension(C18818R.styleable.Badge_badgeWithTextWidth, resources.getDimension(C18818R.dimen.m3_badge_with_text_size));
        this.f61444f = typedArrayM49919a.getDimension(C18818R.styleable.Badge_badgeHeight, resources.getDimension(C18818R.dimen.m3_badge_size));
        this.f61446h = typedArrayM49919a.getDimension(C18818R.styleable.Badge_badgeWithTextHeight, resources.getDimension(C18818R.dimen.m3_badge_with_text_size));
        boolean z14 = true;
        this.f61450l = typedArrayM49919a.getInt(C18818R.styleable.Badge_offsetAlignmentMode, 1);
        state2.f61459l = state.f61459l == -2 ? SuggestionResultType.REGION : state.f61459l;
        state2.f61463p = state.f61463p == null ? context.getString(C18818R.string.mtrl_badge_numberless_content_description) : state.f61463p;
        state2.f61464q = state.f61464q == 0 ? C18818R.plurals.mtrl_badge_content_description : state.f61464q;
        state2.f61465r = state.f61465r == 0 ? C18818R.string.mtrl_exceed_max_badge_number_content_description : state.f61465r;
        if (state.f61467t != null && !state.f61467t.booleanValue()) {
            z14 = false;
        }
        state2.f61467t = Boolean.valueOf(z14);
        state2.f61461n = state.f61461n == -2 ? typedArrayM49919a.getInt(C18818R.styleable.Badge_maxCharacterCount, 4) : state.f61461n;
        if (state.f61460m != -2) {
            state2.f61460m = state.f61460m;
        } else if (typedArrayM49919a.hasValue(C18818R.styleable.Badge_number)) {
            state2.f61460m = typedArrayM49919a.getInt(C18818R.styleable.Badge_number, 0);
        } else {
            state2.f61460m = -1;
        }
        state2.f61455h = Integer.valueOf(state.f61455h == null ? typedArrayM49919a.getResourceId(C18818R.styleable.Badge_badgeShapeAppearance, C18818R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.f61455h.intValue());
        state2.f61456i = Integer.valueOf(state.f61456i == null ? typedArrayM49919a.getResourceId(C18818R.styleable.Badge_badgeShapeAppearanceOverlay, 0) : state.f61456i.intValue());
        state2.f61457j = Integer.valueOf(state.f61457j == null ? typedArrayM49919a.getResourceId(C18818R.styleable.Badge_badgeWithTextShapeAppearance, C18818R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.f61457j.intValue());
        state2.f61458k = Integer.valueOf(state.f61458k == null ? typedArrayM49919a.getResourceId(C18818R.styleable.Badge_badgeWithTextShapeAppearanceOverlay, 0) : state.f61458k.intValue());
        state2.f61452e = Integer.valueOf(state.f61452e == null ? m49918y(context, typedArrayM49919a, C18818R.styleable.Badge_backgroundColor) : state.f61452e.intValue());
        state2.f61454g = Integer.valueOf(state.f61454g == null ? typedArrayM49919a.getResourceId(C18818R.styleable.Badge_badgeTextAppearance, C18818R.style.TextAppearance_MaterialComponents_Badge) : state.f61454g.intValue());
        if (state.f61453f != null) {
            state2.f61453f = state.f61453f;
        } else if (typedArrayM49919a.hasValue(C18818R.styleable.Badge_badgeTextColor)) {
            state2.f61453f = Integer.valueOf(m49918y(context, typedArrayM49919a, C18818R.styleable.Badge_badgeTextColor));
        } else {
            state2.f61453f = Integer.valueOf(new C78029d(context, state2.f61454g.intValue()).m245208i().getDefaultColor());
        }
        state2.f61466s = Integer.valueOf(state.f61466s == null ? typedArrayM49919a.getInt(C18818R.styleable.Badge_badgeGravity, MaterialCardView.CHECKED_ICON_GRAVITY_TOP_END) : state.f61466s.intValue());
        state2.f61468u = Integer.valueOf(state.f61468u == null ? typedArrayM49919a.getDimensionPixelOffset(C18818R.styleable.Badge_horizontalOffset, 0) : state.f61468u.intValue());
        state2.f61469v = Integer.valueOf(state.f61469v == null ? typedArrayM49919a.getDimensionPixelOffset(C18818R.styleable.Badge_verticalOffset, 0) : state.f61469v.intValue());
        state2.f61470w = Integer.valueOf(state.f61470w == null ? typedArrayM49919a.getDimensionPixelOffset(C18818R.styleable.Badge_horizontalOffsetWithText, state2.f61468u.intValue()) : state.f61470w.intValue());
        state2.f61471x = Integer.valueOf(state.f61471x == null ? typedArrayM49919a.getDimensionPixelOffset(C18818R.styleable.Badge_verticalOffsetWithText, state2.f61469v.intValue()) : state.f61471x.intValue());
        state2.f61472y = Integer.valueOf(state.f61472y == null ? 0 : state.f61472y.intValue());
        state2.f61473z = Integer.valueOf(state.f61473z != null ? state.f61473z.intValue() : 0);
        typedArrayM49919a.recycle();
        if (state.f61462o == null) {
            state2.f61462o = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state2.f61462o = state.f61462o;
        }
        this.f61439a = state;
    }

    /* renamed from: y */
    public static int m49918y(Context context, @NonNull TypedArray typedArray, int i14) {
        return C78028c.m245190a(context, typedArray, i14).getDefaultColor();
    }

    /* renamed from: a */
    public final TypedArray m49919a(Context context, int i14, int i15, int i16) throws XmlPullParserException, Resources.NotFoundException, IOException {
        AttributeSet attributeSetM189142e;
        int styleAttribute;
        if (i14 != 0) {
            attributeSetM189142e = C60556a.m189142e(context, i14, "badge");
            styleAttribute = attributeSetM189142e.getStyleAttribute();
        } else {
            attributeSetM189142e = null;
            styleAttribute = 0;
        }
        return C18975m.m51108i(context, attributeSetM189142e, C18818R.styleable.Badge, i15, styleAttribute == 0 ? i16 : styleAttribute, new int[0]);
    }

    /* renamed from: b */
    public int m49920b() {
        return this.f61440b.f61472y.intValue();
    }

    /* renamed from: c */
    public int m49921c() {
        return this.f61440b.f61473z.intValue();
    }

    /* renamed from: d */
    public int m49922d() {
        return this.f61440b.f61459l;
    }

    /* renamed from: e */
    public int m49923e() {
        return this.f61440b.f61452e.intValue();
    }

    /* renamed from: f */
    public int m49924f() {
        return this.f61440b.f61466s.intValue();
    }

    /* renamed from: g */
    public int m49925g() {
        return this.f61440b.f61456i.intValue();
    }

    /* renamed from: h */
    public int m49926h() {
        return this.f61440b.f61455h.intValue();
    }

    /* renamed from: i */
    public int m49927i() {
        return this.f61440b.f61453f.intValue();
    }

    /* renamed from: j */
    public int m49928j() {
        return this.f61440b.f61458k.intValue();
    }

    /* renamed from: k */
    public int m49929k() {
        return this.f61440b.f61457j.intValue();
    }

    /* renamed from: l */
    public int m49930l() {
        return this.f61440b.f61465r;
    }

    /* renamed from: m */
    public CharSequence m49931m() {
        return this.f61440b.f61463p;
    }

    /* renamed from: n */
    public int m49932n() {
        return this.f61440b.f61464q;
    }

    /* renamed from: o */
    public int m49933o() {
        return this.f61440b.f61470w.intValue();
    }

    /* renamed from: p */
    public int m49934p() {
        return this.f61440b.f61468u.intValue();
    }

    /* renamed from: q */
    public int m49935q() {
        return this.f61440b.f61461n;
    }

    /* renamed from: r */
    public int m49936r() {
        return this.f61440b.f61460m;
    }

    /* renamed from: s */
    public Locale m49937s() {
        return this.f61440b.f61462o;
    }

    /* renamed from: t */
    public int m49938t() {
        return this.f61440b.f61454g.intValue();
    }

    /* renamed from: u */
    public int m49939u() {
        return this.f61440b.f61471x.intValue();
    }

    /* renamed from: v */
    public int m49940v() {
        return this.f61440b.f61469v.intValue();
    }

    /* renamed from: w */
    public boolean m49941w() {
        return this.f61440b.f61460m != -1;
    }

    /* renamed from: x */
    public boolean m49942x() {
        return this.f61440b.f61467t.booleanValue();
    }

    /* renamed from: z */
    public void m49943z(int i14) {
        this.f61439a.f61459l = i14;
        this.f61440b.f61459l = i14;
    }

    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new C18846a();

        /* renamed from: d */
        public int f61451d;

        /* renamed from: e */
        public Integer f61452e;

        /* renamed from: f */
        public Integer f61453f;

        /* renamed from: g */
        public Integer f61454g;

        /* renamed from: h */
        public Integer f61455h;

        /* renamed from: i */
        public Integer f61456i;

        /* renamed from: j */
        public Integer f61457j;

        /* renamed from: k */
        public Integer f61458k;

        /* renamed from: l */
        public int f61459l;

        /* renamed from: m */
        public int f61460m;

        /* renamed from: n */
        public int f61461n;

        /* renamed from: o */
        public Locale f61462o;

        /* renamed from: p */
        public CharSequence f61463p;

        /* renamed from: q */
        public int f61464q;

        /* renamed from: r */
        public int f61465r;

        /* renamed from: s */
        public Integer f61466s;

        /* renamed from: t */
        public Boolean f61467t;

        /* renamed from: u */
        public Integer f61468u;

        /* renamed from: v */
        public Integer f61469v;

        /* renamed from: w */
        public Integer f61470w;

        /* renamed from: x */
        public Integer f61471x;

        /* renamed from: y */
        public Integer f61472y;

        /* renamed from: z */
        public Integer f61473z;

        /* renamed from: com.google.android.material.badge.BadgeState$State$a */
        public class C18846a implements Parcelable.Creator<State> {
            @Override // android.os.Parcelable.Creator
            @NonNull
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public State createFromParcel(@NonNull Parcel parcel) {
                return new State(parcel);
            }

            @Override // android.os.Parcelable.Creator
            @NonNull
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public State[] newArray(int i14) {
                return new State[i14];
            }
        }

        public State() {
            this.f61459l = SuggestionResultType.REGION;
            this.f61460m = -2;
            this.f61461n = -2;
            this.f61467t = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            parcel.writeInt(this.f61451d);
            parcel.writeSerializable(this.f61452e);
            parcel.writeSerializable(this.f61453f);
            parcel.writeSerializable(this.f61454g);
            parcel.writeSerializable(this.f61455h);
            parcel.writeSerializable(this.f61456i);
            parcel.writeSerializable(this.f61457j);
            parcel.writeSerializable(this.f61458k);
            parcel.writeInt(this.f61459l);
            parcel.writeInt(this.f61460m);
            parcel.writeInt(this.f61461n);
            CharSequence charSequence = this.f61463p;
            parcel.writeString(charSequence == null ? null : charSequence.toString());
            parcel.writeInt(this.f61464q);
            parcel.writeSerializable(this.f61466s);
            parcel.writeSerializable(this.f61468u);
            parcel.writeSerializable(this.f61469v);
            parcel.writeSerializable(this.f61470w);
            parcel.writeSerializable(this.f61471x);
            parcel.writeSerializable(this.f61472y);
            parcel.writeSerializable(this.f61473z);
            parcel.writeSerializable(this.f61467t);
            parcel.writeSerializable(this.f61462o);
        }

        public State(@NonNull Parcel parcel) {
            this.f61459l = SuggestionResultType.REGION;
            this.f61460m = -2;
            this.f61461n = -2;
            this.f61467t = Boolean.TRUE;
            this.f61451d = parcel.readInt();
            this.f61452e = (Integer) parcel.readSerializable();
            this.f61453f = (Integer) parcel.readSerializable();
            this.f61454g = (Integer) parcel.readSerializable();
            this.f61455h = (Integer) parcel.readSerializable();
            this.f61456i = (Integer) parcel.readSerializable();
            this.f61457j = (Integer) parcel.readSerializable();
            this.f61458k = (Integer) parcel.readSerializable();
            this.f61459l = parcel.readInt();
            this.f61460m = parcel.readInt();
            this.f61461n = parcel.readInt();
            this.f61463p = parcel.readString();
            this.f61464q = parcel.readInt();
            this.f61466s = (Integer) parcel.readSerializable();
            this.f61468u = (Integer) parcel.readSerializable();
            this.f61469v = (Integer) parcel.readSerializable();
            this.f61470w = (Integer) parcel.readSerializable();
            this.f61471x = (Integer) parcel.readSerializable();
            this.f61472y = (Integer) parcel.readSerializable();
            this.f61473z = (Integer) parcel.readSerializable();
            this.f61467t = (Boolean) parcel.readSerializable();
            this.f61462o = (Locale) parcel.readSerializable();
        }
    }
}
