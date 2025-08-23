package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.C1684d;
import androidx.appcompat.widget.C1689f0;
import androidx.appcompat.widget.C1709r;
import androidx.core.widget.C3778i;
import androidx.customview.view.AbsSavedState;
import androidx.transition.C4803b;
import androidx.transition.C4808g;
import cm3.C8393a;
import com.google.android.gms.maps.model.PinConfig;
import com.google.android.material.C18818R;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.internal.C18963a;
import com.google.android.material.internal.C18965c;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.shape.C19006a;
import com.google.android.material.shape.MaterialShapeDrawable;
import hl3.C32369a;
import java.util.Iterator;
import java.util.LinkedHashSet;
import nl3.C55414a;
import p005a3.C0149a;
import p167d3.C21209a;
import p273h.C31123a;
import p369k3.C38632a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46100w;
import p438n3.C53645j;
import tl3.C73236a;
import vl3.C78028c;

/* loaded from: classes10.dex */
public class TextInputLayout extends LinearLayout {

    /* renamed from: T0 */
    public static final int f62960T0 = C18818R.style.Widget_Design_TextInputLayout;

    /* renamed from: U0 */
    public static final int[][] f62961U0 = {new int[]{R.attr.state_pressed}, new int[0]};

    /* renamed from: A */
    public C4803b f62962A;

    /* renamed from: A0 */
    public int f62963A0;

    /* renamed from: B */
    public ColorStateList f62964B;

    /* renamed from: B0 */
    public Drawable f62965B0;

    /* renamed from: C */
    public ColorStateList f62966C;

    /* renamed from: C0 */
    public ColorStateList f62967C0;

    /* renamed from: D */
    public boolean f62968D;

    /* renamed from: D0 */
    public ColorStateList f62969D0;

    /* renamed from: E */
    public CharSequence f62970E;

    /* renamed from: E0 */
    public int f62971E0;

    /* renamed from: F */
    public boolean f62972F;

    /* renamed from: F0 */
    public int f62973F0;

    /* renamed from: G */
    public MaterialShapeDrawable f62974G;

    /* renamed from: G0 */
    public int f62975G0;

    /* renamed from: H */
    public MaterialShapeDrawable f62976H;

    /* renamed from: H0 */
    public ColorStateList f62977H0;

    /* renamed from: I */
    public StateListDrawable f62978I;

    /* renamed from: I0 */
    public int f62979I0;

    /* renamed from: J */
    public boolean f62980J;

    /* renamed from: J0 */
    public int f62981J0;

    /* renamed from: K */
    public MaterialShapeDrawable f62982K;

    /* renamed from: K0 */
    public int f62983K0;

    /* renamed from: L */
    public MaterialShapeDrawable f62984L;

    /* renamed from: L0 */
    public int f62985L0;

    /* renamed from: M */
    @NonNull
    public C19006a f62986M;

    /* renamed from: M0 */
    public int f62987M0;

    /* renamed from: N */
    public boolean f62988N;

    /* renamed from: N0 */
    public boolean f62989N0;

    /* renamed from: O */
    public final int f62990O;

    /* renamed from: O0 */
    public boolean f62991O0;

    /* renamed from: P */
    public int f62992P;

    /* renamed from: P0 */
    public boolean f62993P0;

    /* renamed from: Q */
    public int f62994Q;

    /* renamed from: Q0 */
    public ValueAnimator f62995Q0;

    /* renamed from: R */
    public int f62996R;

    /* renamed from: R0 */
    public boolean f62997R0;

    /* renamed from: S */
    public int f62998S;

    /* renamed from: S0 */
    public boolean f62999S0;

    /* renamed from: T */
    public int f63000T;

    /* renamed from: U */
    public int f63001U;

    /* renamed from: V */
    public final Rect f63002V;

    /* renamed from: W */
    public final Rect f63003W;
    private int boxBackgroundMode;
    final C18963a collapsingTextHelper;

    /* renamed from: d */
    @NonNull
    public final FrameLayout f63004d;

    /* renamed from: e */
    @NonNull
    public final StartCompoundLayout f63005e;

    /* renamed from: f */
    @NonNull
    public final EndCompoundLayout f63006f;

    /* renamed from: g */
    public EditText f63007g;

    /* renamed from: h */
    public CharSequence f63008h;

    /* renamed from: i */
    public int f63009i;

    /* renamed from: j */
    public int f63010j;

    /* renamed from: k */
    public int f63011k;

    /* renamed from: l */
    public int f63012l;

    /* renamed from: m */
    public final C19085s f63013m;

    /* renamed from: n */
    public boolean f63014n;

    /* renamed from: o */
    public int f63015o;

    /* renamed from: p */
    public boolean f63016p;

    /* renamed from: q */
    @NonNull
    public InterfaceC19064f f63017q;

    /* renamed from: r */
    public TextView f63018r;

    /* renamed from: s */
    public int f63019s;

    /* renamed from: t */
    public int f63020t;

    /* renamed from: u */
    public CharSequence f63021u;

    /* renamed from: u0 */
    public final RectF f63022u0;

    /* renamed from: v */
    public boolean f63023v;

    /* renamed from: v0 */
    public Typeface f63024v0;

    /* renamed from: w */
    public TextView f63025w;

    /* renamed from: w0 */
    public Drawable f63026w0;

    /* renamed from: x */
    public ColorStateList f63027x;

    /* renamed from: x0 */
    public int f63028x0;

    /* renamed from: y */
    public int f63029y;

    /* renamed from: y0 */
    public final LinkedHashSet<InterfaceC19065g> f63030y0;

    /* renamed from: z */
    public C4803b f63031z;

    /* renamed from: z0 */
    public Drawable f63032z0;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C19058a();

        /* renamed from: f */
        public CharSequence f63033f;

        /* renamed from: g */
        public boolean f63034g;

        /* renamed from: com.google.android.material.textfield.TextInputLayout$SavedState$a */
        public class C19058a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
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

        @NonNull
        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f63033f) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            TextUtils.writeToParcel(this.f63033f, parcel, i14);
            parcel.writeInt(this.f63034g ? 1 : 0);
        }

        public SavedState(@NonNull Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f63033f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f63034g = parcel.readInt() == 1;
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$b */
    public class RunnableC19060b implements Runnable {
        public RunnableC19060b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f63006f.m51765h();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$c */
    public class RunnableC19061c implements Runnable {
        public RunnableC19061c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f63007g.requestLayout();
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$d */
    public class C19062d implements ValueAnimator.AnimatorUpdateListener {
        public C19062d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
            TextInputLayout.this.collapsingTextHelper.m51060y0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$e */
    public static class C19063e extends C46013a {

        /* renamed from: a */
        public final TextInputLayout f63039a;

        public C19063e(@NonNull TextInputLayout textInputLayout) {
            this.f63039a = textInputLayout;
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            EditText editText = this.f63039a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f63039a.getHint();
            CharSequence error = this.f63039a.getError();
            CharSequence placeholderText = this.f63039a.getPlaceholderText();
            int counterMaxLength = this.f63039a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f63039a.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zM51871O = this.f63039a.m51871O();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z14 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.f63039a.f63005e.m51847z(c53645j);
            if (!zIsEmpty) {
                c53645j.m168155N0(text);
            } else if (!TextUtils.isEmpty(string)) {
                c53645j.m168155N0(string);
                if (!zM51871O && placeholderText != null) {
                    c53645j.m168155N0(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                c53645j.m168155N0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                c53645j.m168210t0(string);
                c53645j.m168149K0(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            c53645j.m168220y0(counterMaxLength);
            if (z14) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                c53645j.m168202p0(error);
            }
            View viewM52023t = this.f63039a.f63013m.m52023t();
            if (viewM52023t != null) {
                c53645j.m168214v0(viewM52023t);
            }
            this.f63039a.f63006f.m51775m().mo51969o(view, c53645j);
        }

        @Override // p423m3.C46013a
        public void onPopulateAccessibilityEvent(@NonNull View view, @NonNull AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.f63039a.f63006f.m51775m().mo51970p(view, accessibilityEvent);
        }
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$f */
    public interface InterfaceC19064f {
        /* renamed from: a */
        int mo51925a(Editable editable);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$g */
    public interface InterfaceC19065g {
        /* renamed from: a */
        void mo51801a(@NonNull TextInputLayout textInputLayout);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$h */
    public interface InterfaceC19066h {
        /* renamed from: a */
        void m51926a(@NonNull TextInputLayout textInputLayout, int i14);
    }

    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.textInputStyle);
    }

    /* renamed from: G */
    public static Drawable m51848G(MaterialShapeDrawable materialShapeDrawable, int i14, int i15, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{C55414a.m172606i(i15, i14, 0.1f), i14}), materialShapeDrawable, materialShapeDrawable);
    }

    /* renamed from: J */
    public static Drawable m51849J(Context context, MaterialShapeDrawable materialShapeDrawable, int i14, int[][] iArr) {
        int iM172600c = C55414a.m172600c(context, C18818R.attr.colorSurface, "TextInputLayout");
        MaterialShapeDrawable materialShapeDrawable2 = new MaterialShapeDrawable(materialShapeDrawable.m51263E());
        int iM172606i = C55414a.m172606i(i14, iM172600c, 0.1f);
        materialShapeDrawable2.m51285b0(new ColorStateList(iArr, new int[]{iM172606i, 0}));
        materialShapeDrawable2.setTint(iM172600c);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iM172606i, iM172600c});
        MaterialShapeDrawable materialShapeDrawable3 = new MaterialShapeDrawable(materialShapeDrawable.m51263E());
        materialShapeDrawable3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, materialShapeDrawable2, materialShapeDrawable3), materialShapeDrawable});
    }

    /* renamed from: U */
    public static void m51850U(@NonNull ViewGroup viewGroup, boolean z14) {
        int childCount = viewGroup.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = viewGroup.getChildAt(i14);
            childAt.setEnabled(z14);
            if (childAt instanceof ViewGroup) {
                m51850U((ViewGroup) childAt, z14);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ int m51851a(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.f63007g;
        if (!(editText instanceof AutoCompleteTextView) || C19082p.m51972a(editText)) {
            return this.f62974G;
        }
        int iM172601d = C55414a.m172601d(this.f63007g, C18818R.attr.colorControlHighlight);
        int i14 = this.boxBackgroundMode;
        if (i14 == 2) {
            return m51849J(getContext(), this.f62974G, iM172601d, f62961U0);
        }
        if (i14 == 1) {
            return m51848G(this.f62974G, this.f63001U, iM172601d, f62961U0);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.f62978I == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.f62978I = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.f62978I.addState(new int[0], m51864F(false));
        }
        return this.f62978I;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.f62976H == null) {
            this.f62976H = m51864F(true);
        }
        return this.f62976H;
    }

    /* renamed from: h0 */
    public static void m51858h0(@NonNull Context context, @NonNull TextView textView, int i14, int i15, boolean z14) {
        textView.setContentDescription(context.getString(z14 ? C18818R.string.character_counter_overflowed_content_description : C18818R.string.character_counter_content_description, Integer.valueOf(i14), Integer.valueOf(i15)));
    }

    private void setEditText(EditText editText) {
        if (this.f63007g != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f63007g = editText;
        int i14 = this.f63009i;
        if (i14 != -1) {
            setMinEms(i14);
        } else {
            setMinWidth(this.f63011k);
        }
        int i15 = this.f63010j;
        if (i15 != -1) {
            setMaxEms(i15);
        } else {
            setMaxWidth(this.f63012l);
        }
        this.f62980J = false;
        m51874R();
        setTextInputAccessibilityDelegate(new C19063e(this));
        this.collapsingTextHelper.m51001N0(this.f63007g.getTypeface());
        this.collapsingTextHelper.m51054v0(this.f63007g.getTextSize());
        this.collapsingTextHelper.m51044q0(this.f63007g.getLetterSpacing());
        int gravity = this.f63007g.getGravity();
        this.collapsingTextHelper.m51030j0((gravity & (-113)) | 48);
        this.collapsingTextHelper.m51052u0(gravity);
        this.f63007g.addTextChangedListener(new C19059a());
        if (this.f62967C0 == null) {
            this.f62967C0 = this.f63007g.getHintTextColors();
        }
        if (this.f62968D) {
            if (TextUtils.isEmpty(this.f62970E)) {
                CharSequence hint = this.f63007g.getHint();
                this.f63008h = hint;
                setHint(hint);
                this.f63007g.setHint((CharSequence) null);
            }
            this.f62972F = true;
        }
        if (this.f63018r != null) {
            m51888g0(this.f63007g.getText());
        }
        m51897l0();
        this.f63013m.m52009f();
        this.f63005e.bringToFront();
        this.f63006f.bringToFront();
        m51860B();
        this.f63006f.m51796w0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        m51907q0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.f62970E)) {
            return;
        }
        this.f62970E = charSequence;
        this.collapsingTextHelper.m50995K0(charSequence);
        if (this.f62989N0) {
            return;
        }
        m51875S();
    }

    private void setPlaceholderTextEnabled(boolean z14) {
        if (this.f63023v == z14) {
            return;
        }
        if (z14) {
            m51890i();
        } else {
            m51878W();
            this.f63025w = null;
        }
        this.f63023v = z14;
    }

    /* renamed from: A */
    public final boolean m51859A() {
        return this.f62968D && !TextUtils.isEmpty(this.f62970E) && (this.f62974G instanceof CutoutDrawable);
    }

    /* renamed from: B */
    public final void m51860B() {
        Iterator<InterfaceC19065g> it = this.f63030y0.iterator();
        while (it.hasNext()) {
            it.next().mo51801a(this);
        }
    }

    /* renamed from: C */
    public final void m51861C(Canvas canvas) {
        MaterialShapeDrawable materialShapeDrawable;
        if (this.f62984L == null || (materialShapeDrawable = this.f62982K) == null) {
            return;
        }
        materialShapeDrawable.draw(canvas);
        if (this.f63007g.isFocused()) {
            Rect bounds = this.f62984L.getBounds();
            Rect bounds2 = this.f62982K.getBounds();
            float fM50984F = this.collapsingTextHelper.m50984F();
            int iCenterX = bounds2.centerX();
            bounds.left = C32369a.m95830c(iCenterX, bounds2.left, fM50984F);
            bounds.right = C32369a.m95830c(iCenterX, bounds2.right, fM50984F);
            this.f62984L.draw(canvas);
        }
    }

    /* renamed from: D */
    public final void m51862D(@NonNull Canvas canvas) {
        if (this.f62968D) {
            this.collapsingTextHelper.m51033l(canvas);
        }
    }

    /* renamed from: E */
    public final void m51863E(boolean z14) {
        ValueAnimator valueAnimator = this.f62995Q0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f62995Q0.cancel();
        }
        if (z14 && this.f62993P0) {
            m51894k(0.0f);
        } else {
            this.collapsingTextHelper.m51060y0(0.0f);
        }
        if (m51859A() && ((CutoutDrawable) this.f62974G).m51720r0()) {
            m51919x();
        }
        this.f62989N0 = true;
        m51867K();
        this.f63005e.m51832k(true);
        this.f63006f.m51737G(true);
    }

    /* renamed from: F */
    public final MaterialShapeDrawable m51864F(boolean z14) throws Resources.NotFoundException {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(C18818R.dimen.mtrl_shape_corner_size_small_component);
        float f14 = z14 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.f63007g;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(C18818R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(C18818R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        C19006a c19006aM51365m = C19006a.m51321a().m51359A(f14).m51363E(f14).m51370s(dimensionPixelOffset).m51374w(dimensionPixelOffset).m51365m();
        MaterialShapeDrawable materialShapeDrawableM51258m = MaterialShapeDrawable.m51258m(getContext(), popupElevation);
        materialShapeDrawableM51258m.setShapeAppearanceModel(c19006aM51365m);
        materialShapeDrawableM51258m.m51287d0(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return materialShapeDrawableM51258m;
    }

    /* renamed from: H */
    public final int m51865H(int i14, boolean z14) {
        int compoundPaddingLeft = i14 + this.f63007g.getCompoundPaddingLeft();
        return (getPrefixText() == null || z14) ? compoundPaddingLeft : (compoundPaddingLeft - getPrefixTextView().getMeasuredWidth()) + getPrefixTextView().getPaddingLeft();
    }

    /* renamed from: I */
    public final int m51866I(int i14, boolean z14) {
        int compoundPaddingRight = i14 - this.f63007g.getCompoundPaddingRight();
        return (getPrefixText() == null || !z14) ? compoundPaddingRight : compoundPaddingRight + (getPrefixTextView().getMeasuredWidth() - getPrefixTextView().getPaddingRight());
    }

    /* renamed from: K */
    public final void m51867K() {
        TextView textView = this.f63025w;
        if (textView == null || !this.f63023v) {
            return;
        }
        textView.setText((CharSequence) null);
        C4808g.m23032a(this.f63004d, this.f62962A);
        this.f63025w.setVisibility(4);
    }

    /* renamed from: L */
    public boolean m51868L() {
        return this.f63006f.m51735E();
    }

    /* renamed from: M */
    public boolean m51869M() {
        return this.f63013m.m51989A();
    }

    /* renamed from: N */
    public boolean m51870N() {
        return this.f63013m.m51990B();
    }

    /* renamed from: O */
    public final boolean m51871O() {
        return this.f62989N0;
    }

    /* renamed from: P */
    public boolean m51872P() {
        return this.f62972F;
    }

    /* renamed from: Q */
    public final boolean m51873Q() {
        return this.boxBackgroundMode == 1 && this.f63007g.getMinLines() <= 1;
    }

    /* renamed from: R */
    public final void m51874R() {
        m51902o();
        m51899m0();
        m51917v0();
        m51885d0();
        m51892j();
        if (this.boxBackgroundMode != 0) {
            m51903o0();
        }
        m51879X();
    }

    /* renamed from: S */
    public final void m51875S() {
        if (m51859A()) {
            RectF rectF = this.f63022u0;
            this.collapsingTextHelper.m51039o(rectF, this.f63007g.getWidth(), this.f63007g.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            m51900n(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.f62994Q);
            ((CutoutDrawable) this.f62974G).m51723u0(rectF);
        }
    }

    /* renamed from: T */
    public final void m51876T() {
        if (!m51859A() || this.f62989N0) {
            return;
        }
        m51919x();
        m51875S();
    }

    /* renamed from: V */
    public void m51877V() {
        this.f63005e.m51833l();
    }

    /* renamed from: W */
    public final void m51878W() {
        TextView textView = this.f63025w;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    /* renamed from: X */
    public final void m51879X() {
        EditText editText = this.f63007g;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i14 = this.boxBackgroundMode;
                if (i14 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i14 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* renamed from: Y */
    public void m51880Y(@NonNull TextView textView, int i14) {
        try {
            C3778i.m16639o(textView, i14);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        C3778i.m16639o(textView, C18818R.style.TextAppearance_AppCompat_Caption);
        textView.setTextColor(C0149a.getColor(getContext(), C18818R.color.design_error));
    }

    /* renamed from: Z */
    public boolean m51881Z() {
        return this.f63013m.m52015l();
    }

    /* renamed from: a0 */
    public final boolean m51882a0() {
        return (this.f63006f.m51736F() || ((this.f63006f.m51800z() && m51868L()) || this.f63006f.m51795w() != null)) && this.f63006f.getMeasuredWidth() > 0;
    }

    @Override // android.view.ViewGroup
    public void addView(@NonNull View view, int i14, @NonNull ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i14, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f63004d.addView(view, layoutParams2);
        this.f63004d.setLayoutParams(layoutParams);
        m51903o0();
        setEditText((EditText) view);
    }

    /* renamed from: b0 */
    public final boolean m51883b0() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.f63005e.getMeasuredWidth() > 0;
    }

    /* renamed from: c0 */
    public final void m51884c0() {
        if (this.f63025w == null || !this.f63023v || TextUtils.isEmpty(this.f63021u)) {
            return;
        }
        this.f63025w.setText(this.f63021u);
        C4808g.m23032a(this.f63004d, this.f63031z);
        this.f63025w.setVisibility(0);
        this.f63025w.bringToFront();
        announceForAccessibility(this.f63021u);
    }

    /* renamed from: d0 */
    public final void m51885d0() {
        if (this.boxBackgroundMode == 1) {
            if (C78028c.m245199j(getContext())) {
                this.f62992P = getResources().getDimensionPixelSize(C18818R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (C78028c.m245198i(getContext())) {
                this.f62992P = getResources().getDimensionPixelSize(C18818R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    @TargetApi(PinConfig.BITMAP_WIDTH_DP)
    public void dispatchProvideAutofillStructure(@NonNull ViewStructure viewStructure, int i14) {
        EditText editText = this.f63007g;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i14);
            return;
        }
        if (this.f63008h != null) {
            boolean z14 = this.f62972F;
            this.f62972F = false;
            CharSequence hint = editText.getHint();
            this.f63007g.setHint(this.f63008h);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i14);
                return;
            } finally {
                this.f63007g.setHint(hint);
                this.f62972F = z14;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i14);
        onProvideAutofillVirtualStructure(viewStructure, i14);
        viewStructure.setChildCount(this.f63004d.getChildCount());
        for (int i15 = 0; i15 < this.f63004d.getChildCount(); i15++) {
            View childAt = this.f63004d.getChildAt(i15);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i15);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i14);
            if (childAt == this.f63007g) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(@NonNull SparseArray<Parcelable> sparseArray) {
        this.f62999S0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f62999S0 = false;
    }

    @Override // android.view.View
    public void draw(@NonNull Canvas canvas) {
        super.draw(canvas);
        m51862D(canvas);
        m51861C(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f62997R0) {
            return;
        }
        this.f62997R0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C18963a c18963a = this.collapsingTextHelper;
        boolean zM50991I0 = c18963a != null ? c18963a.m50991I0(drawableState) : false;
        if (this.f63007g != null) {
            m51905p0(C46023c1.m144986S(this) && isEnabled());
        }
        m51897l0();
        m51917v0();
        if (zM50991I0) {
            invalidate();
        }
        this.f62997R0 = false;
    }

    /* renamed from: e0 */
    public final void m51886e0(@NonNull Rect rect) {
        MaterialShapeDrawable materialShapeDrawable = this.f62982K;
        if (materialShapeDrawable != null) {
            int i14 = rect.bottom;
            materialShapeDrawable.setBounds(rect.left, i14 - this.f62996R, rect.right, i14);
        }
        MaterialShapeDrawable materialShapeDrawable2 = this.f62984L;
        if (materialShapeDrawable2 != null) {
            int i15 = rect.bottom;
            materialShapeDrawable2.setBounds(rect.left, i15 - this.f62998S, rect.right, i15);
        }
    }

    /* renamed from: f0 */
    public final void m51887f0() {
        if (this.f63018r != null) {
            EditText editText = this.f63007g;
            m51888g0(editText == null ? null : editText.getText());
        }
    }

    /* renamed from: g0 */
    public void m51888g0(Editable editable) {
        int iMo51925a = this.f63017q.mo51925a(editable);
        boolean z14 = this.f63016p;
        int i14 = this.f63015o;
        if (i14 == -1) {
            this.f63018r.setText(String.valueOf(iMo51925a));
            this.f63018r.setContentDescription(null);
            this.f63016p = false;
        } else {
            this.f63016p = iMo51925a > i14;
            m51858h0(getContext(), this.f63018r, iMo51925a, this.f63015o, this.f63016p);
            if (z14 != this.f63016p) {
                m51891i0();
            }
            this.f63018r.setText(C38632a.m115516c().m115523j(getContext().getString(C18818R.string.character_counter_pattern, Integer.valueOf(iMo51925a), Integer.valueOf(this.f63015o))));
        }
        if (this.f63007g == null || z14 == this.f63016p) {
            return;
        }
        m51905p0(false);
        m51917v0();
        m51897l0();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f63007g;
        return editText != null ? editText.getBaseline() + getPaddingTop() + m51914u() : super.getBaseline();
    }

    @NonNull
    public MaterialShapeDrawable getBoxBackground() {
        int i14 = this.boxBackgroundMode;
        if (i14 == 1 || i14 == 2) {
            return this.f62974G;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.f63001U;
    }

    public int getBoxBackgroundMode() {
        return this.boxBackgroundMode;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.f62992P;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return C18977o.m51125i(this) ? this.f62986M.m51331j().mo269158a(this.f63022u0) : this.f62986M.m51333l().mo269158a(this.f63022u0);
    }

    public float getBoxCornerRadiusBottomStart() {
        return C18977o.m51125i(this) ? this.f62986M.m51333l().mo269158a(this.f63022u0) : this.f62986M.m51331j().mo269158a(this.f63022u0);
    }

    public float getBoxCornerRadiusTopEnd() {
        return C18977o.m51125i(this) ? this.f62986M.m51338r().mo269158a(this.f63022u0) : this.f62986M.m51340t().mo269158a(this.f63022u0);
    }

    public float getBoxCornerRadiusTopStart() {
        return C18977o.m51125i(this) ? this.f62986M.m51340t().mo269158a(this.f63022u0) : this.f62986M.m51338r().mo269158a(this.f63022u0);
    }

    public int getBoxStrokeColor() {
        return this.f62975G0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.f62977H0;
    }

    public int getBoxStrokeWidth() {
        return this.f62996R;
    }

    public int getBoxStrokeWidthFocused() {
        return this.f62998S;
    }

    public int getCounterMaxLength() {
        return this.f63015o;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f63014n && this.f63016p && (textView = this.f63018r) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f62966C;
    }

    public ColorStateList getCounterTextColor() {
        return this.f62964B;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f62967C0;
    }

    public EditText getEditText() {
        return this.f63007g;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f63006f.m51773l();
    }

    public Drawable getEndIconDrawable() {
        return this.f63006f.m51777n();
    }

    public int getEndIconMinSize() {
        return this.f63006f.m51779o();
    }

    public int getEndIconMode() {
        return this.f63006f.m51781p();
    }

    @NonNull
    public ImageView.ScaleType getEndIconScaleType() {
        return this.f63006f.m51783q();
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.f63006f.m51785r();
    }

    public CharSequence getError() {
        if (this.f63013m.m51989A()) {
            return this.f63013m.m52019p();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.f63013m.m52017n();
    }

    public CharSequence getErrorContentDescription() {
        return this.f63013m.m52018o();
    }

    public int getErrorCurrentTextColors() {
        return this.f63013m.m52020q();
    }

    public Drawable getErrorIconDrawable() {
        return this.f63006f.m51787s();
    }

    public CharSequence getHelperText() {
        if (this.f63013m.m51990B()) {
            return this.f63013m.m52022s();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f63013m.m52024u();
    }

    public CharSequence getHint() {
        if (this.f62968D) {
            return this.f62970E;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.collapsingTextHelper.m51045r();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.collapsingTextHelper.m51055w();
    }

    public ColorStateList getHintTextColor() {
        return this.f62969D0;
    }

    @NonNull
    public InterfaceC19064f getLengthCounter() {
        return this.f63017q;
    }

    public int getMaxEms() {
        return this.f63010j;
    }

    public int getMaxWidth() {
        return this.f63012l;
    }

    public int getMinEms() {
        return this.f63009i;
    }

    public int getMinWidth() {
        return this.f63011k;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f63006f.m51791u();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f63006f.m51793v();
    }

    public CharSequence getPlaceholderText() {
        if (this.f63023v) {
            return this.f63021u;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f63029y;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f63027x;
    }

    public CharSequence getPrefixText() {
        return this.f63005e.m51822a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.f63005e.m51823b();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.f63005e.m51824c();
    }

    @NonNull
    public C19006a getShapeAppearanceModel() {
        return this.f62986M;
    }

    public CharSequence getStartIconContentDescription() {
        return this.f63005e.m51825d();
    }

    public Drawable getStartIconDrawable() {
        return this.f63005e.m51826e();
    }

    public int getStartIconMinSize() {
        return this.f63005e.m51827f();
    }

    @NonNull
    public ImageView.ScaleType getStartIconScaleType() {
        return this.f63005e.m51828g();
    }

    public CharSequence getSuffixText() {
        return this.f63006f.m51795w();
    }

    public ColorStateList getSuffixTextColor() {
        return this.f63006f.m51797x();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.f63006f.m51799y();
    }

    public Typeface getTypeface() {
        return this.f63024v0;
    }

    /* renamed from: h */
    public void m51889h(@NonNull InterfaceC19065g interfaceC19065g) {
        this.f63030y0.add(interfaceC19065g);
        if (this.f63007g != null) {
            interfaceC19065g.mo51801a(this);
        }
    }

    /* renamed from: i */
    public final void m51890i() {
        TextView textView = this.f63025w;
        if (textView != null) {
            this.f63004d.addView(textView);
            this.f63025w.setVisibility(0);
        }
    }

    /* renamed from: i0 */
    public final void m51891i0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f63018r;
        if (textView != null) {
            m51880Y(textView, this.f63016p ? this.f63019s : this.f63020t);
            if (!this.f63016p && (colorStateList2 = this.f62964B) != null) {
                this.f63018r.setTextColor(colorStateList2);
            }
            if (!this.f63016p || (colorStateList = this.f62966C) == null) {
                return;
            }
            this.f63018r.setTextColor(colorStateList);
        }
    }

    /* renamed from: j */
    public final void m51892j() {
        if (this.f63007g == null || this.boxBackgroundMode != 1) {
            return;
        }
        if (C78028c.m245199j(getContext())) {
            EditText editText = this.f63007g;
            C46023c1.m144962D0(editText, C46023c1.m144963E(editText), getResources().getDimensionPixelSize(C18818R.dimen.material_filled_edittext_font_2_0_padding_top), C46023c1.m144961D(this.f63007g), getResources().getDimensionPixelSize(C18818R.dimen.material_filled_edittext_font_2_0_padding_bottom));
        } else if (C78028c.m245198i(getContext())) {
            EditText editText2 = this.f63007g;
            C46023c1.m144962D0(editText2, C46023c1.m144963E(editText2), getResources().getDimensionPixelSize(C18818R.dimen.material_filled_edittext_font_1_3_padding_top), C46023c1.m144961D(this.f63007g), getResources().getDimensionPixelSize(C18818R.dimen.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    @TargetApi(29)
    /* renamed from: j0 */
    public final void m51893j0(boolean z14) {
        ColorStateList colorStateListM172603f = C55414a.m172603f(getContext(), C18818R.attr.colorControlActivated);
        EditText editText = this.f63007g;
        if (editText == null || editText.getTextCursorDrawable() == null || colorStateListM172603f == null) {
            return;
        }
        Drawable textCursorDrawable = this.f63007g.getTextCursorDrawable();
        if (z14) {
            ColorStateList colorStateList = this.f62977H0;
            colorStateListM172603f = colorStateList != null ? colorStateList : ColorStateList.valueOf(this.f63000T);
        }
        C21209a.m62332o(textCursorDrawable, colorStateListM172603f);
    }

    /* renamed from: k */
    public void m51894k(float f14) {
        if (this.collapsingTextHelper.m50984F() == f14) {
            return;
        }
        if (this.f62995Q0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.f62995Q0 = valueAnimator;
            valueAnimator.setInterpolator(C73236a.m230852g(getContext(), C18818R.attr.motionEasingEmphasizedInterpolator, C32369a.f121741b));
            this.f62995Q0.setDuration(C73236a.m230851f(getContext(), C18818R.attr.motionDurationMedium4, 167));
            this.f62995Q0.addUpdateListener(new C19062d());
        }
        this.f62995Q0.setFloatValues(this.collapsingTextHelper.m50984F(), f14);
        this.f62995Q0.start();
    }

    /* renamed from: k0 */
    public boolean m51895k0() {
        boolean z14;
        if (this.f63007g == null) {
            return false;
        }
        boolean z15 = true;
        if (m51883b0()) {
            int measuredWidth = this.f63005e.getMeasuredWidth() - this.f63007g.getPaddingLeft();
            if (this.f63026w0 == null || this.f63028x0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f63026w0 = colorDrawable;
                this.f63028x0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrM16625a = C3778i.m16625a(this.f63007g);
            Drawable drawable = drawableArrM16625a[0];
            Drawable drawable2 = this.f63026w0;
            if (drawable != drawable2) {
                C3778i.m16633i(this.f63007g, drawable2, drawableArrM16625a[1], drawableArrM16625a[2], drawableArrM16625a[3]);
                z14 = true;
            }
            z14 = false;
        } else {
            if (this.f63026w0 != null) {
                Drawable[] drawableArrM16625a2 = C3778i.m16625a(this.f63007g);
                C3778i.m16633i(this.f63007g, null, drawableArrM16625a2[1], drawableArrM16625a2[2], drawableArrM16625a2[3]);
                this.f63026w0 = null;
                z14 = true;
            }
            z14 = false;
        }
        if (m51882a0()) {
            int measuredWidth2 = this.f63006f.m51799y().getMeasuredWidth() - this.f63007g.getPaddingRight();
            CheckableImageButton checkableImageButtonM51771k = this.f63006f.m51771k();
            if (checkableImageButtonM51771k != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonM51771k.getMeasuredWidth() + C46100w.m145459b((ViewGroup.MarginLayoutParams) checkableImageButtonM51771k.getLayoutParams());
            }
            Drawable[] drawableArrM16625a3 = C3778i.m16625a(this.f63007g);
            Drawable drawable3 = this.f63032z0;
            if (drawable3 != null && this.f62963A0 != measuredWidth2) {
                this.f62963A0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                C3778i.m16633i(this.f63007g, drawableArrM16625a3[0], drawableArrM16625a3[1], this.f63032z0, drawableArrM16625a3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.f63032z0 = colorDrawable2;
                this.f62963A0 = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrM16625a3[2];
            Drawable drawable5 = this.f63032z0;
            if (drawable4 != drawable5) {
                this.f62965B0 = drawable4;
                C3778i.m16633i(this.f63007g, drawableArrM16625a3[0], drawableArrM16625a3[1], drawable5, drawableArrM16625a3[3]);
                return true;
            }
        } else if (this.f63032z0 != null) {
            Drawable[] drawableArrM16625a4 = C3778i.m16625a(this.f63007g);
            if (drawableArrM16625a4[2] == this.f63032z0) {
                C3778i.m16633i(this.f63007g, drawableArrM16625a4[0], drawableArrM16625a4[1], this.f62965B0, drawableArrM16625a4[3]);
            } else {
                z15 = z14;
            }
            this.f63032z0 = null;
            return z15;
        }
        return z14;
    }

    /* renamed from: l */
    public final void m51896l() {
        MaterialShapeDrawable materialShapeDrawable = this.f62974G;
        if (materialShapeDrawable == null) {
            return;
        }
        C19006a c19006aM51263E = materialShapeDrawable.m51263E();
        C19006a c19006a = this.f62986M;
        if (c19006aM51263E != c19006a) {
            this.f62974G.setShapeAppearanceModel(c19006a);
        }
        if (m51916v()) {
            this.f62974G.m51294h0(this.f62994Q, this.f63000T);
        }
        int iM51904p = m51904p();
        this.f63001U = iM51904p;
        this.f62974G.m51285b0(ColorStateList.valueOf(iM51904p));
        m51898m();
        m51899m0();
    }

    /* renamed from: l0 */
    public void m51897l0() {
        Drawable background;
        TextView textView;
        EditText editText = this.f63007g;
        if (editText == null || this.boxBackgroundMode != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (C1709r.m5823a(background)) {
            background = background.mutate();
        }
        if (m51881Z()) {
            background.setColorFilter(C1684d.m5622e(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.f63016p && (textView = this.f63018r) != null) {
            background.setColorFilter(C1684d.m5622e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            C21209a.m62320c(background);
            this.f63007g.refreshDrawableState();
        }
    }

    /* renamed from: m */
    public final void m51898m() {
        if (this.f62982K == null || this.f62984L == null) {
            return;
        }
        if (m51918w()) {
            this.f62982K.m51285b0(this.f63007g.isFocused() ? ColorStateList.valueOf(this.f62971E0) : ColorStateList.valueOf(this.f63000T));
            this.f62984L.m51285b0(ColorStateList.valueOf(this.f63000T));
        }
        invalidate();
    }

    /* renamed from: m0 */
    public void m51899m0() {
        EditText editText = this.f63007g;
        if (editText == null || this.f62974G == null) {
            return;
        }
        if ((this.f62980J || editText.getBackground() == null) && this.boxBackgroundMode != 0) {
            C46023c1.m145029r0(this.f63007g, getEditTextBoxBackground());
            this.f62980J = true;
        }
    }

    /* renamed from: n */
    public final void m51900n(@NonNull RectF rectF) {
        float f14 = rectF.left;
        int i14 = this.f62990O;
        rectF.left = f14 - i14;
        rectF.right += i14;
    }

    /* renamed from: n0 */
    public final boolean m51901n0() {
        int iMax;
        if (this.f63007g == null || this.f63007g.getMeasuredHeight() >= (iMax = Math.max(this.f63006f.getMeasuredHeight(), this.f63005e.getMeasuredHeight()))) {
            return false;
        }
        this.f63007g.setMinimumHeight(iMax);
        return true;
    }

    /* renamed from: o */
    public final void m51902o() {
        int i14 = this.boxBackgroundMode;
        if (i14 == 0) {
            this.f62974G = null;
            this.f62982K = null;
            this.f62984L = null;
            return;
        }
        if (i14 == 1) {
            this.f62974G = new MaterialShapeDrawable(this.f62986M);
            this.f62982K = new MaterialShapeDrawable();
            this.f62984L = new MaterialShapeDrawable();
        } else {
            if (i14 != 2) {
                throw new IllegalArgumentException(this.boxBackgroundMode + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.f62968D || (this.f62974G instanceof CutoutDrawable)) {
                this.f62974G = new MaterialShapeDrawable(this.f62986M);
            } else {
                this.f62974G = CutoutDrawable.m51718p0(this.f62986M);
            }
            this.f62982K = null;
            this.f62984L = null;
        }
    }

    /* renamed from: o0 */
    public final void m51903o0() {
        if (this.boxBackgroundMode != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f63004d.getLayoutParams();
            int iM51914u = m51914u();
            if (iM51914u != layoutParams.topMargin) {
                layoutParams.topMargin = iM51914u;
                this.f63004d.requestLayout();
            }
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(@NonNull Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.collapsingTextHelper.m51011Y(configuration);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z14, int i14, int i15, int i16, int i17) {
        super.onLayout(z14, i14, i15, i16, i17);
        EditText editText = this.f63007g;
        if (editText != null) {
            Rect rect = this.f63002V;
            C18965c.m51065a(this, editText, rect);
            m51886e0(rect);
            if (this.f62968D) {
                this.collapsingTextHelper.m51054v0(this.f63007g.getTextSize());
                int gravity = this.f63007g.getGravity();
                this.collapsingTextHelper.m51030j0((gravity & (-113)) | 48);
                this.collapsingTextHelper.m51052u0(gravity);
                this.collapsingTextHelper.m51022f0(m51906q(rect));
                this.collapsingTextHelper.m51042p0(m51912t(rect));
                this.collapsingTextHelper.m51013a0();
                if (!m51859A() || this.f62989N0) {
                    return;
                }
                m51875S();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        boolean zM51901n0 = m51901n0();
        boolean zM51895k0 = m51895k0();
        if (zM51901n0 || zM51895k0) {
            this.f63007g.post(new RunnableC19061c());
        }
        m51909r0();
        this.f63006f.m51796w0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        setError(savedState.f63033f);
        if (savedState.f63034g) {
            post(new RunnableC19060b());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i14) {
        super.onRtlPropertiesChanged(i14);
        boolean z14 = i14 == 1;
        if (z14 != this.f62988N) {
            float fMo269158a = this.f62986M.m51338r().mo269158a(this.f63022u0);
            float fMo269158a2 = this.f62986M.m51340t().mo269158a(this.f63022u0);
            C19006a c19006aM51365m = C19006a.m51321a().m51377z(this.f62986M.m51339s()).m51362D(this.f62986M.m51337q()).m51369r(this.f62986M.m51332k()).m51373v(this.f62986M.m51330i()).m51359A(fMo269158a2).m51363E(fMo269158a).m51370s(this.f62986M.m51333l().mo269158a(this.f63022u0)).m51374w(this.f62986M.m51331j().mo269158a(this.f63022u0)).m51365m();
            this.f62988N = z14;
            setShapeAppearanceModel(c19006aM51365m);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (m51881Z()) {
            savedState.f63033f = getError();
        }
        savedState.f63034g = this.f63006f.m51734D();
        return savedState;
    }

    /* renamed from: p */
    public final int m51904p() {
        return this.boxBackgroundMode == 1 ? C55414a.m172605h(C55414a.m172602e(this, C18818R.attr.colorSurface, 0), this.f63001U) : this.f63001U;
    }

    /* renamed from: p0 */
    public void m51905p0(boolean z14) {
        m51907q0(z14, false);
    }

    @NonNull
    /* renamed from: q */
    public final Rect m51906q(@NonNull Rect rect) {
        if (this.f63007g == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f63003W;
        boolean zM51125i = C18977o.m51125i(this);
        rect2.bottom = rect.bottom;
        int i14 = this.boxBackgroundMode;
        if (i14 == 1) {
            rect2.left = m51865H(rect.left, zM51125i);
            rect2.top = rect.top + this.f62992P;
            rect2.right = m51866I(rect.right, zM51125i);
            return rect2;
        }
        if (i14 != 2) {
            rect2.left = m51865H(rect.left, zM51125i);
            rect2.top = getPaddingTop();
            rect2.right = m51866I(rect.right, zM51125i);
            return rect2;
        }
        rect2.left = rect.left + this.f63007g.getPaddingLeft();
        rect2.top = rect.top - m51914u();
        rect2.right = rect.right - this.f63007g.getPaddingRight();
        return rect2;
    }

    /* renamed from: q0 */
    public final void m51907q0(boolean z14, boolean z15) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f63007g;
        boolean z16 = false;
        boolean z17 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f63007g;
        if (editText2 != null && editText2.hasFocus()) {
            z16 = true;
        }
        ColorStateList colorStateList2 = this.f62967C0;
        if (colorStateList2 != null) {
            this.collapsingTextHelper.m51018d0(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.f62967C0;
            this.collapsingTextHelper.m51018d0(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.f62987M0) : this.f62987M0));
        } else if (m51881Z()) {
            this.collapsingTextHelper.m51018d0(this.f63013m.m52021r());
        } else if (this.f63016p && (textView = this.f63018r) != null) {
            this.collapsingTextHelper.m51018d0(textView.getTextColors());
        } else if (z16 && (colorStateList = this.f62969D0) != null) {
            this.collapsingTextHelper.m51028i0(colorStateList);
        }
        if (z17 || !this.f62991O0 || (isEnabled() && z16)) {
            if (z15 || this.f62989N0) {
                m51920y(z14);
                return;
            }
            return;
        }
        if (z15 || !this.f62989N0) {
            m51863E(z14);
        }
    }

    /* renamed from: r */
    public final int m51908r(@NonNull Rect rect, @NonNull Rect rect2, float f14) {
        return m51873Q() ? (int) (rect2.top + f14) : rect.bottom - this.f63007g.getCompoundPaddingBottom();
    }

    /* renamed from: r0 */
    public final void m51909r0() {
        EditText editText;
        if (this.f63025w == null || (editText = this.f63007g) == null) {
            return;
        }
        this.f63025w.setGravity(editText.getGravity());
        this.f63025w.setPadding(this.f63007g.getCompoundPaddingLeft(), this.f63007g.getCompoundPaddingTop(), this.f63007g.getCompoundPaddingRight(), this.f63007g.getCompoundPaddingBottom());
    }

    /* renamed from: s */
    public final int m51910s(@NonNull Rect rect, float f14) {
        return m51873Q() ? (int) (rect.centerY() - (f14 / 2.0f)) : rect.top + this.f63007g.getCompoundPaddingTop();
    }

    /* renamed from: s0 */
    public final void m51911s0() {
        EditText editText = this.f63007g;
        m51913t0(editText == null ? null : editText.getText());
    }

    public void setBoxBackgroundColor(int i14) {
        if (this.f63001U != i14) {
            this.f63001U = i14;
            this.f62979I0 = i14;
            this.f62983K0 = i14;
            this.f62985L0 = i14;
            m51896l();
        }
    }

    public void setBoxBackgroundColorResource(int i14) {
        setBoxBackgroundColor(C0149a.getColor(getContext(), i14));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f62979I0 = defaultColor;
        this.f63001U = defaultColor;
        this.f62981J0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.f62983K0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.f62985L0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        m51896l();
    }

    public void setBoxBackgroundMode(int i14) {
        if (i14 == this.boxBackgroundMode) {
            return;
        }
        this.boxBackgroundMode = i14;
        if (this.f63007g != null) {
            m51874R();
        }
    }

    public void setBoxCollapsedPaddingTop(int i14) {
        this.f62992P = i14;
    }

    public void setBoxCornerFamily(int i14) {
        this.f62986M = this.f62986M.m51342v().m51376y(i14, this.f62986M.m51338r()).m51361C(i14, this.f62986M.m51340t()).m51368q(i14, this.f62986M.m51331j()).m51372u(i14, this.f62986M.m51333l()).m51365m();
        m51896l();
    }

    public void setBoxStrokeColor(int i14) {
        if (this.f62975G0 != i14) {
            this.f62975G0 = i14;
            m51917v0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.f62971E0 = colorStateList.getDefaultColor();
            this.f62987M0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f62973F0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.f62975G0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.f62975G0 != colorStateList.getDefaultColor()) {
            this.f62975G0 = colorStateList.getDefaultColor();
        }
        m51917v0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.f62977H0 != colorStateList) {
            this.f62977H0 = colorStateList;
            m51917v0();
        }
    }

    public void setBoxStrokeWidth(int i14) {
        this.f62996R = i14;
        m51917v0();
    }

    public void setBoxStrokeWidthFocused(int i14) {
        this.f62998S = i14;
        m51917v0();
    }

    public void setBoxStrokeWidthFocusedResource(int i14) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i14));
    }

    public void setBoxStrokeWidthResource(int i14) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i14));
    }

    public void setCounterEnabled(boolean z14) {
        if (this.f63014n != z14) {
            if (z14) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.f63018r = appCompatTextView;
                appCompatTextView.setId(C18818R.id.textinput_counter);
                Typeface typeface = this.f63024v0;
                if (typeface != null) {
                    this.f63018r.setTypeface(typeface);
                }
                this.f63018r.setMaxLines(1);
                this.f63013m.m52008e(this.f63018r, 2);
                C46100w.m145461d((ViewGroup.MarginLayoutParams) this.f63018r.getLayoutParams(), getResources().getDimensionPixelOffset(C18818R.dimen.mtrl_textinput_counter_margin_start));
                m51891i0();
                m51887f0();
            } else {
                this.f63013m.m51991C(this.f63018r, 2);
                this.f63018r = null;
            }
            this.f63014n = z14;
        }
    }

    public void setCounterMaxLength(int i14) {
        if (this.f63015o != i14) {
            if (i14 > 0) {
                this.f63015o = i14;
            } else {
                this.f63015o = -1;
            }
            if (this.f63014n) {
                m51887f0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i14) {
        if (this.f63019s != i14) {
            this.f63019s = i14;
            m51891i0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f62966C != colorStateList) {
            this.f62966C = colorStateList;
            m51891i0();
        }
    }

    public void setCounterTextAppearance(int i14) {
        if (this.f63020t != i14) {
            this.f63020t = i14;
            m51891i0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f62964B != colorStateList) {
            this.f62964B = colorStateList;
            m51891i0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f62967C0 = colorStateList;
        this.f62969D0 = colorStateList;
        if (this.f63007g != null) {
            m51905p0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z14) {
        m51850U(this, z14);
        super.setEnabled(z14);
    }

    public void setEndIconActivated(boolean z14) {
        this.f63006f.m51743M(z14);
    }

    public void setEndIconCheckable(boolean z14) {
        this.f63006f.m51744N(z14);
    }

    public void setEndIconContentDescription(int i14) {
        this.f63006f.m51745O(i14);
    }

    public void setEndIconDrawable(int i14) {
        this.f63006f.m51747Q(i14);
    }

    public void setEndIconMinSize(int i14) {
        this.f63006f.m51749S(i14);
    }

    public void setEndIconMode(int i14) {
        this.f63006f.m51750T(i14);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.f63006f.m51751U(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f63006f.m51752V(onLongClickListener);
    }

    public void setEndIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f63006f.m51753W(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.f63006f.m51754X(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.f63006f.m51755Y(mode);
    }

    public void setEndIconVisible(boolean z14) {
        this.f63006f.m51756Z(z14);
    }

    public void setError(CharSequence charSequence) {
        if (!this.f63013m.m51989A()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f63013m.m52026w();
        } else {
            this.f63013m.m52005Q(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i14) {
        this.f63013m.m51993E(i14);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f63013m.m51994F(charSequence);
    }

    public void setErrorEnabled(boolean z14) {
        this.f63013m.m51995G(z14);
    }

    public void setErrorIconDrawable(int i14) {
        this.f63006f.m51757a0(i14);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.f63006f.m51759c0(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f63006f.m51760d0(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f63006f.m51761e0(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.f63006f.m51762f0(mode);
    }

    public void setErrorTextAppearance(int i14) {
        this.f63013m.m51996H(i14);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f63013m.m51997I(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z14) {
        if (this.f62991O0 != z14) {
            this.f62991O0 = z14;
            m51905p0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (m51870N()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!m51870N()) {
                setHelperTextEnabled(true);
            }
            this.f63013m.m52006R(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f63013m.m52000L(colorStateList);
    }

    public void setHelperTextEnabled(boolean z14) {
        this.f63013m.m51999K(z14);
    }

    public void setHelperTextTextAppearance(int i14) {
        this.f63013m.m51998J(i14);
    }

    public void setHint(CharSequence charSequence) {
        if (this.f62968D) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z14) {
        this.f62993P0 = z14;
    }

    public void setHintEnabled(boolean z14) {
        if (z14 != this.f62968D) {
            this.f62968D = z14;
            if (z14) {
                CharSequence hint = this.f63007g.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.f62970E)) {
                        setHint(hint);
                    }
                    this.f63007g.setHint((CharSequence) null);
                }
                this.f62972F = true;
            } else {
                this.f62972F = false;
                if (!TextUtils.isEmpty(this.f62970E) && TextUtils.isEmpty(this.f63007g.getHint())) {
                    this.f63007g.setHint(this.f62970E);
                }
                setHintInternal(null);
            }
            if (this.f63007g != null) {
                m51903o0();
            }
        }
    }

    public void setHintTextAppearance(int i14) {
        this.collapsingTextHelper.m51024g0(i14);
        this.f62969D0 = this.collapsingTextHelper.m51041p();
        if (this.f63007g != null) {
            m51905p0(false);
            m51903o0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f62969D0 != colorStateList) {
            if (this.f62967C0 == null) {
                this.collapsingTextHelper.m51028i0(colorStateList);
            }
            this.f62969D0 = colorStateList;
            if (this.f63007g != null) {
                m51905p0(false);
            }
        }
    }

    public void setLengthCounter(@NonNull InterfaceC19064f interfaceC19064f) {
        this.f63017q = interfaceC19064f;
    }

    public void setMaxEms(int i14) {
        this.f63010j = i14;
        EditText editText = this.f63007g;
        if (editText == null || i14 == -1) {
            return;
        }
        editText.setMaxEms(i14);
    }

    public void setMaxWidth(int i14) {
        this.f63012l = i14;
        EditText editText = this.f63007g;
        if (editText == null || i14 == -1) {
            return;
        }
        editText.setMaxWidth(i14);
    }

    public void setMaxWidthResource(int i14) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i14));
    }

    public void setMinEms(int i14) {
        this.f63009i = i14;
        EditText editText = this.f63007g;
        if (editText == null || i14 == -1) {
            return;
        }
        editText.setMinEms(i14);
    }

    public void setMinWidth(int i14) {
        this.f63011k = i14;
        EditText editText = this.f63007g;
        if (editText == null || i14 == -1) {
            return;
        }
        editText.setMinWidth(i14);
    }

    public void setMinWidthResource(int i14) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i14));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i14) {
        this.f63006f.m51766h0(i14);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i14) {
        this.f63006f.m51770j0(i14);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z14) {
        this.f63006f.m51774l0(z14);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f63006f.m51776m0(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f63006f.m51778n0(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f63025w == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.f63025w = appCompatTextView;
            appCompatTextView.setId(C18818R.id.textinput_placeholder);
            C46023c1.m145043y0(this.f63025w, 2);
            C4803b c4803bM51921z = m51921z();
            this.f63031z = c4803bM51921z;
            c4803bM51921z.mo23008c0(67L);
            this.f62962A = m51921z();
            setPlaceholderTextAppearance(this.f63029y);
            setPlaceholderTextColor(this.f63027x);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f63023v) {
                setPlaceholderTextEnabled(true);
            }
            this.f63021u = charSequence;
        }
        m51911s0();
    }

    public void setPlaceholderTextAppearance(int i14) {
        this.f63029y = i14;
        TextView textView = this.f63025w;
        if (textView != null) {
            C3778i.m16639o(textView, i14);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f63027x != colorStateList) {
            this.f63027x = colorStateList;
            TextView textView = this.f63025w;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f63005e.m51834m(charSequence);
    }

    public void setPrefixTextAppearance(int i14) {
        this.f63005e.m51835n(i14);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.f63005e.m51836o(colorStateList);
    }

    public void setShapeAppearanceModel(@NonNull C19006a c19006a) {
        MaterialShapeDrawable materialShapeDrawable = this.f62974G;
        if (materialShapeDrawable == null || materialShapeDrawable.m51263E() == c19006a) {
            return;
        }
        this.f62986M = c19006a;
        m51896l();
    }

    public void setStartIconCheckable(boolean z14) {
        this.f63005e.m51837p(z14);
    }

    public void setStartIconContentDescription(int i14) {
        setStartIconContentDescription(i14 != 0 ? getResources().getText(i14) : null);
    }

    public void setStartIconDrawable(int i14) {
        setStartIconDrawable(i14 != 0 ? C31123a.m92802b(getContext(), i14) : null);
    }

    public void setStartIconMinSize(int i14) {
        this.f63005e.m51840s(i14);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.f63005e.m51841t(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f63005e.m51842u(onLongClickListener);
    }

    public void setStartIconScaleType(@NonNull ImageView.ScaleType scaleType) {
        this.f63005e.m51843v(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.f63005e.m51844w(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.f63005e.m51845x(mode);
    }

    public void setStartIconVisible(boolean z14) {
        this.f63005e.m51846y(z14);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f63006f.m51780o0(charSequence);
    }

    public void setSuffixTextAppearance(int i14) {
        this.f63006f.m51782p0(i14);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.f63006f.m51784q0(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(C19063e c19063e) {
        EditText editText = this.f63007g;
        if (editText != null) {
            C46023c1.m145021n0(editText, c19063e);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.f63024v0) {
            this.f63024v0 = typeface;
            this.collapsingTextHelper.m51001N0(typeface);
            this.f63013m.m52002N(typeface);
            TextView textView = this.f63018r;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    @NonNull
    /* renamed from: t */
    public final Rect m51912t(@NonNull Rect rect) {
        if (this.f63007g == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.f63003W;
        float fM50978C = this.collapsingTextHelper.m50978C();
        rect2.left = rect.left + this.f63007g.getCompoundPaddingLeft();
        rect2.top = m51910s(rect, fM50978C);
        rect2.right = rect.right - this.f63007g.getCompoundPaddingRight();
        rect2.bottom = m51908r(rect, rect2, fM50978C);
        return rect2;
    }

    /* renamed from: t0 */
    public final void m51913t0(Editable editable) {
        if (this.f63017q.mo51925a(editable) != 0 || this.f62989N0) {
            m51867K();
        } else {
            m51884c0();
        }
    }

    /* renamed from: u */
    public final int m51914u() {
        float fM51045r;
        if (!this.f62968D) {
            return 0;
        }
        int i14 = this.boxBackgroundMode;
        if (i14 == 0) {
            fM51045r = this.collapsingTextHelper.m51045r();
        } else {
            if (i14 != 2) {
                return 0;
            }
            fM51045r = this.collapsingTextHelper.m51045r() / 2.0f;
        }
        return (int) fM51045r;
    }

    /* renamed from: u0 */
    public final void m51915u0(boolean z14, boolean z15) {
        int defaultColor = this.f62977H0.getDefaultColor();
        int colorForState = this.f62977H0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.f62977H0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z14) {
            this.f63000T = colorForState2;
        } else if (z15) {
            this.f63000T = colorForState;
        } else {
            this.f63000T = defaultColor;
        }
    }

    /* renamed from: v */
    public final boolean m51916v() {
        return this.boxBackgroundMode == 2 && m51918w();
    }

    /* renamed from: v0 */
    public void m51917v0() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.f62974G == null || this.boxBackgroundMode == 0) {
            return;
        }
        boolean z14 = false;
        boolean z15 = isFocused() || ((editText2 = this.f63007g) != null && editText2.hasFocus());
        boolean z16 = isHovered() || ((editText = this.f63007g) != null && editText.isHovered());
        if (m51881Z() || (this.f63018r != null && this.f63016p)) {
            z14 = true;
        }
        if (!isEnabled()) {
            this.f63000T = this.f62987M0;
        } else if (m51881Z()) {
            if (this.f62977H0 != null) {
                m51915u0(z15, z16);
            } else {
                this.f63000T = getErrorCurrentTextColors();
            }
        } else if (!this.f63016p || (textView = this.f63018r) == null) {
            if (z15) {
                this.f63000T = this.f62975G0;
            } else if (z16) {
                this.f63000T = this.f62973F0;
            } else {
                this.f63000T = this.f62971E0;
            }
        } else if (this.f62977H0 != null) {
            m51915u0(z15, z16);
        } else {
            this.f63000T = textView.getCurrentTextColor();
        }
        m51893j0(z14);
        this.f63006f.m51738H();
        m51877V();
        if (this.boxBackgroundMode == 2) {
            int i14 = this.f62994Q;
            if (z15 && isEnabled()) {
                this.f62994Q = this.f62998S;
            } else {
                this.f62994Q = this.f62996R;
            }
            if (this.f62994Q != i14) {
                m51876T();
            }
        }
        if (this.boxBackgroundMode == 1) {
            if (!isEnabled()) {
                this.f63001U = this.f62981J0;
            } else if (z16 && !z15) {
                this.f63001U = this.f62985L0;
            } else if (z15) {
                this.f63001U = this.f62983K0;
            } else {
                this.f63001U = this.f62979I0;
            }
        }
        m51896l();
    }

    /* renamed from: w */
    public final boolean m51918w() {
        return this.f62994Q > -1 && this.f63000T != 0;
    }

    /* renamed from: x */
    public final void m51919x() {
        if (m51859A()) {
            ((CutoutDrawable) this.f62974G).m51721s0();
        }
    }

    /* renamed from: y */
    public final void m51920y(boolean z14) {
        ValueAnimator valueAnimator = this.f62995Q0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f62995Q0.cancel();
        }
        if (z14 && this.f62993P0) {
            m51894k(1.0f);
        } else {
            this.collapsingTextHelper.m51060y0(1.0f);
        }
        this.f62989N0 = false;
        if (m51859A()) {
            m51875S();
        }
        m51911s0();
        this.f63005e.m51832k(false);
        this.f63006f.m51737G(false);
    }

    /* renamed from: z */
    public final C4803b m51921z() {
        C4803b c4803b = new C4803b();
        c4803b.mo23001X(C73236a.m230851f(getContext(), C18818R.attr.motionDurationShort2, 87));
        c4803b.mo23003Z(C73236a.m230852g(getContext(), C18818R.attr.motionEasingLinearInterpolator, C32369a.f121740a));
        return c4803b;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(@NonNull Context context, AttributeSet attributeSet, int i14) {
        int i15 = f62960T0;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f63009i = -1;
        this.f63010j = -1;
        this.f63011k = -1;
        this.f63012l = -1;
        this.f63013m = new C19085s(this);
        this.f63017q = new InterfaceC19064f() { // from class: com.google.android.material.textfield.w
            @Override // com.google.android.material.textfield.TextInputLayout.InterfaceC19064f
            /* renamed from: a */
            public final int mo51925a(Editable editable) {
                return TextInputLayout.m51851a(editable);
            }
        };
        this.f63002V = new Rect();
        this.f63003W = new Rect();
        this.f63022u0 = new RectF();
        this.f63030y0 = new LinkedHashSet<>();
        C18963a c18963a = new C18963a(this);
        this.collapsingTextHelper = c18963a;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f63004d = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = C32369a.f121740a;
        c18963a.m50997L0(timeInterpolator);
        c18963a.m50987G0(timeInterpolator);
        c18963a.m51030j0(MaterialCardView.CHECKED_ICON_GRAVITY_TOP_START);
        C1689f0 c1689f0M51109j = C18975m.m51109j(context2, attributeSet, C18818R.styleable.TextInputLayout, i14, i15, C18818R.styleable.TextInputLayout_counterTextAppearance, C18818R.styleable.TextInputLayout_counterOverflowTextAppearance, C18818R.styleable.TextInputLayout_errorTextAppearance, C18818R.styleable.TextInputLayout_helperTextTextAppearance, C18818R.styleable.TextInputLayout_hintTextAppearance);
        StartCompoundLayout startCompoundLayout = new StartCompoundLayout(this, c1689f0M51109j);
        this.f63005e = startCompoundLayout;
        this.f62968D = c1689f0M51109j.m5658a(C18818R.styleable.TextInputLayout_hintEnabled, true);
        setHint(c1689f0M51109j.m5673p(C18818R.styleable.TextInputLayout_android_hint));
        this.f62993P0 = c1689f0M51109j.m5658a(C18818R.styleable.TextInputLayout_hintAnimationEnabled, true);
        this.f62991O0 = c1689f0M51109j.m5658a(C18818R.styleable.TextInputLayout_expandedHintEnabled, true);
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_android_minEms)) {
            setMinEms(c1689f0M51109j.m5668k(C18818R.styleable.TextInputLayout_android_minEms, -1));
        } else if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_android_minWidth)) {
            setMinWidth(c1689f0M51109j.m5663f(C18818R.styleable.TextInputLayout_android_minWidth, -1));
        }
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_android_maxEms)) {
            setMaxEms(c1689f0M51109j.m5668k(C18818R.styleable.TextInputLayout_android_maxEms, -1));
        } else if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_android_maxWidth)) {
            setMaxWidth(c1689f0M51109j.m5663f(C18818R.styleable.TextInputLayout_android_maxWidth, -1));
        }
        this.f62986M = C19006a.m51325e(context2, attributeSet, i14, i15).m51365m();
        this.f62990O = context2.getResources().getDimensionPixelOffset(C18818R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.f62992P = c1689f0M51109j.m5662e(C18818R.styleable.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.f62996R = c1689f0M51109j.m5663f(C18818R.styleable.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_textinput_box_stroke_width_default));
        this.f62998S = c1689f0M51109j.m5663f(C18818R.styleable.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.f62994Q = this.f62996R;
        float fM5661d = c1689f0M51109j.m5661d(C18818R.styleable.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float fM5661d2 = c1689f0M51109j.m5661d(C18818R.styleable.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float fM5661d3 = c1689f0M51109j.m5661d(C18818R.styleable.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float fM5661d4 = c1689f0M51109j.m5661d(C18818R.styleable.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        C19006a.b bVarM51342v = this.f62986M.m51342v();
        if (fM5661d >= 0.0f) {
            bVarM51342v.m51359A(fM5661d);
        }
        if (fM5661d2 >= 0.0f) {
            bVarM51342v.m51363E(fM5661d2);
        }
        if (fM5661d3 >= 0.0f) {
            bVarM51342v.m51374w(fM5661d3);
        }
        if (fM5661d4 >= 0.0f) {
            bVarM51342v.m51370s(fM5661d4);
        }
        this.f62986M = bVarM51342v.m51365m();
        ColorStateList colorStateListM245191b = C78028c.m245191b(context2, c1689f0M51109j, C18818R.styleable.TextInputLayout_boxBackgroundColor);
        if (colorStateListM245191b != null) {
            int defaultColor = colorStateListM245191b.getDefaultColor();
            this.f62979I0 = defaultColor;
            this.f63001U = defaultColor;
            if (colorStateListM245191b.isStateful()) {
                this.f62981J0 = colorStateListM245191b.getColorForState(new int[]{-16842910}, -1);
                this.f62983K0 = colorStateListM245191b.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.f62985L0 = colorStateListM245191b.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.f62983K0 = this.f62979I0;
                ColorStateList colorStateListM92801a = C31123a.m92801a(context2, C18818R.color.mtrl_filled_background_color);
                this.f62981J0 = colorStateListM92801a.getColorForState(new int[]{-16842910}, -1);
                this.f62985L0 = colorStateListM92801a.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.f63001U = 0;
            this.f62979I0 = 0;
            this.f62981J0 = 0;
            this.f62983K0 = 0;
            this.f62985L0 = 0;
        }
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_android_textColorHint)) {
            ColorStateList colorStateListM5660c = c1689f0M51109j.m5660c(C18818R.styleable.TextInputLayout_android_textColorHint);
            this.f62969D0 = colorStateListM5660c;
            this.f62967C0 = colorStateListM5660c;
        }
        ColorStateList colorStateListM245191b2 = C78028c.m245191b(context2, c1689f0M51109j, C18818R.styleable.TextInputLayout_boxStrokeColor);
        this.f62975G0 = c1689f0M51109j.m5659b(C18818R.styleable.TextInputLayout_boxStrokeColor, 0);
        this.f62971E0 = C0149a.getColor(context2, C18818R.color.mtrl_textinput_default_box_stroke_color);
        this.f62987M0 = C0149a.getColor(context2, C18818R.color.mtrl_textinput_disabled_color);
        this.f62973F0 = C0149a.getColor(context2, C18818R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListM245191b2 != null) {
            setBoxStrokeColorStateList(colorStateListM245191b2);
        }
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_boxStrokeErrorColor)) {
            setBoxStrokeErrorColor(C78028c.m245191b(context2, c1689f0M51109j, C18818R.styleable.TextInputLayout_boxStrokeErrorColor));
        }
        if (c1689f0M51109j.m5671n(C18818R.styleable.TextInputLayout_hintTextAppearance, -1) != -1) {
            setHintTextAppearance(c1689f0M51109j.m5671n(C18818R.styleable.TextInputLayout_hintTextAppearance, 0));
        }
        int iM5671n = c1689f0M51109j.m5671n(C18818R.styleable.TextInputLayout_errorTextAppearance, 0);
        CharSequence charSequenceM5673p = c1689f0M51109j.m5673p(C18818R.styleable.TextInputLayout_errorContentDescription);
        int iM5668k = c1689f0M51109j.m5668k(C18818R.styleable.TextInputLayout_errorAccessibilityLiveRegion, 1);
        boolean zM5658a = c1689f0M51109j.m5658a(C18818R.styleable.TextInputLayout_errorEnabled, false);
        int iM5671n2 = c1689f0M51109j.m5671n(C18818R.styleable.TextInputLayout_helperTextTextAppearance, 0);
        boolean zM5658a2 = c1689f0M51109j.m5658a(C18818R.styleable.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequenceM5673p2 = c1689f0M51109j.m5673p(C18818R.styleable.TextInputLayout_helperText);
        int iM5671n3 = c1689f0M51109j.m5671n(C18818R.styleable.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence charSequenceM5673p3 = c1689f0M51109j.m5673p(C18818R.styleable.TextInputLayout_placeholderText);
        boolean zM5658a3 = c1689f0M51109j.m5658a(C18818R.styleable.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(c1689f0M51109j.m5668k(C18818R.styleable.TextInputLayout_counterMaxLength, -1));
        this.f63020t = c1689f0M51109j.m5671n(C18818R.styleable.TextInputLayout_counterTextAppearance, 0);
        this.f63019s = c1689f0M51109j.m5671n(C18818R.styleable.TextInputLayout_counterOverflowTextAppearance, 0);
        setBoxBackgroundMode(c1689f0M51109j.m5668k(C18818R.styleable.TextInputLayout_boxBackgroundMode, 0));
        setErrorContentDescription(charSequenceM5673p);
        setErrorAccessibilityLiveRegion(iM5668k);
        setCounterOverflowTextAppearance(this.f63019s);
        setHelperTextTextAppearance(iM5671n2);
        setErrorTextAppearance(iM5671n);
        setCounterTextAppearance(this.f63020t);
        setPlaceholderText(charSequenceM5673p3);
        setPlaceholderTextAppearance(iM5671n3);
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_errorTextColor)) {
            setErrorTextColor(c1689f0M51109j.m5660c(C18818R.styleable.TextInputLayout_errorTextColor));
        }
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_helperTextTextColor)) {
            setHelperTextColor(c1689f0M51109j.m5660c(C18818R.styleable.TextInputLayout_helperTextTextColor));
        }
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_hintTextColor)) {
            setHintTextColor(c1689f0M51109j.m5660c(C18818R.styleable.TextInputLayout_hintTextColor));
        }
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_counterTextColor)) {
            setCounterTextColor(c1689f0M51109j.m5660c(C18818R.styleable.TextInputLayout_counterTextColor));
        }
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_counterOverflowTextColor)) {
            setCounterOverflowTextColor(c1689f0M51109j.m5660c(C18818R.styleable.TextInputLayout_counterOverflowTextColor));
        }
        if (c1689f0M51109j.m5676s(C18818R.styleable.TextInputLayout_placeholderTextColor)) {
            setPlaceholderTextColor(c1689f0M51109j.m5660c(C18818R.styleable.TextInputLayout_placeholderTextColor));
        }
        EndCompoundLayout endCompoundLayout = new EndCompoundLayout(this, c1689f0M51109j);
        this.f63006f = endCompoundLayout;
        boolean zM5658a4 = c1689f0M51109j.m5658a(C18818R.styleable.TextInputLayout_android_enabled, true);
        c1689f0M51109j.m5678x();
        C46023c1.m145043y0(this, 2);
        C46023c1.m144956A0(this, 1);
        frameLayout.addView(startCompoundLayout);
        frameLayout.addView(endCompoundLayout);
        addView(frameLayout);
        setEnabled(zM5658a4);
        setHelperTextEnabled(zM5658a2);
        setErrorEnabled(zM5658a);
        setCounterEnabled(zM5658a3);
        setHelperText(charSequenceM5673p2);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.f63006f.m51746P(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f63006f.m51748R(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f63006f.m51758b0(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f63006f.m51768i0(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f63006f.m51772k0(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.f63005e.m51838q(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.f63005e.m51839r(drawable);
    }

    public void setHint(int i14) {
        setHint(i14 != 0 ? getResources().getText(i14) : null);
    }

    /* renamed from: com.google.android.material.textfield.TextInputLayout$a */
    public class C19059a implements TextWatcher {
        public C19059a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@NonNull Editable editable) {
            TextInputLayout.this.m51905p0(!r0.f62999S0);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f63014n) {
                textInputLayout.m51888g0(editable);
            }
            if (TextInputLayout.this.f63023v) {
                TextInputLayout.this.m51913t0(editable);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i14, int i15, int i16) {
        }
    }
}
