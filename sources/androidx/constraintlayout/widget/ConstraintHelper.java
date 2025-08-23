package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.C3711R;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p660v2.C77131e;
import p660v2.InterfaceC77135i;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: d */
    public int[] f20667d;

    /* renamed from: e */
    public int f20668e;

    /* renamed from: f */
    public Context f20669f;

    /* renamed from: g */
    public InterfaceC77135i f20670g;

    /* renamed from: h */
    public boolean f20671h;

    /* renamed from: i */
    public String f20672i;

    /* renamed from: j */
    public String f20673j;

    /* renamed from: k */
    public View[] f20674k;

    /* renamed from: l */
    public HashMap<Integer, String> f20675l;

    public ConstraintHelper(Context context) {
        super(context);
        this.f20667d = new int[32];
        this.f20671h = false;
        this.f20674k = null;
        this.f20675l = new HashMap<>();
        this.f20669f = context;
        mo15805n(null);
    }

    /* renamed from: e */
    public final void m16020e(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (str == null || str.length() == 0 || this.f20669f == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM16027l = m16027l(strTrim);
        if (iM16027l != 0) {
            this.f20675l.put(Integer.valueOf(iM16027l), strTrim);
            m16021f(iM16027l);
            return;
        }
        Log.w("ConstraintHelper", "Could not find id of \"" + strTrim + "\"");
    }

    /* renamed from: f */
    public final void m16021f(int i14) {
        if (i14 == getId()) {
            return;
        }
        int i15 = this.f20668e + 1;
        int[] iArr = this.f20667d;
        if (i15 > iArr.length) {
            this.f20667d = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f20667d;
        int i16 = this.f20668e;
        iArr2[i16] = i14;
        this.f20668e = i16 + 1;
    }

    /* renamed from: g */
    public final void m16022g(String str) {
        if (str == null || str.length() == 0 || this.f20669f == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            Log.w("ConstraintHelper", "Parent not a ConstraintLayout");
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = constraintLayout.getChildAt(i14);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.C3708b) && strTrim.equals(((ConstraintLayout.C3708b) layoutParams).f20708c0)) {
                if (childAt.getId() == -1) {
                    Log.w("ConstraintHelper", "to use ConstraintTag view " + childAt.getClass().getSimpleName() + " must have an ID");
                } else {
                    m16021f(childAt.getId());
                }
            }
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f20667d, this.f20668e);
    }

    /* renamed from: h */
    public void m16023h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m16024i((ConstraintLayout) parent);
    }

    /* renamed from: i */
    public void m16024i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i14 = 0; i14 < this.f20668e; i14++) {
            View viewById = constraintLayout.getViewById(this.f20667d[i14]);
            if (viewById != null) {
                viewById.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* renamed from: k */
    public final int m16026k(ConstraintLayout constraintLayout, String str) throws Resources.NotFoundException {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f20669f.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = constraintLayout.getChildAt(i14);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* renamed from: l */
    public final int m16027l(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM16026k = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object designInformation = constraintLayout.getDesignInformation(0, str);
            if (designInformation instanceof Integer) {
                iM16026k = ((Integer) designInformation).intValue();
            }
        }
        if (iM16026k == 0 && constraintLayout != null) {
            iM16026k = m16026k(constraintLayout, str);
        }
        if (iM16026k == 0) {
            try {
                iM16026k = C3711R.id.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM16026k == 0 ? this.f20669f.getResources().getIdentifier(str, "id", this.f20669f.getPackageName()) : iM16026k;
    }

    /* renamed from: m */
    public View[] m16028m(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f20674k;
        if (viewArr == null || viewArr.length != this.f20668e) {
            this.f20674k = new View[this.f20668e];
        }
        for (int i14 = 0; i14 < this.f20668e; i14++) {
            this.f20674k[i14] = constraintLayout.getViewById(this.f20667d[i14]);
        }
        return this.f20674k;
    }

    /* renamed from: n */
    public void mo15805n(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C3711R.styleable.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i14 = 0; i14 < indexCount; i14++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i14);
                if (index == C3711R.styleable.ConstraintLayout_Layout_constraint_referenced_ids) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f20672i = string;
                    setIds(string);
                } else if (index == C3711R.styleable.ConstraintLayout_Layout_constraint_referenced_tags) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f20673j = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        super.onAttachedToWindow();
        String str = this.f20672i;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f20673j;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        if (this.f20671h) {
            super.onMeasure(i14, i15);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* renamed from: s */
    public void m16032s(ConstraintLayout constraintLayout) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        String str;
        int iM16026k;
        if (isInEditMode()) {
            setIds(this.f20672i);
        }
        InterfaceC77135i interfaceC77135i = this.f20670g;
        if (interfaceC77135i == null) {
            return;
        }
        interfaceC77135i.mo242160a();
        for (int i14 = 0; i14 < this.f20668e; i14++) {
            int i15 = this.f20667d[i14];
            View viewById = constraintLayout.getViewById(i15);
            if (viewById == null && (iM16026k = m16026k(constraintLayout, (str = this.f20675l.get(Integer.valueOf(i15))))) != 0) {
                this.f20667d[i14] = iM16026k;
                this.f20675l.put(Integer.valueOf(iM16026k), str);
                viewById = constraintLayout.getViewById(iM16026k);
            }
            if (viewById != null) {
                this.f20670g.mo242161b(constraintLayout.getViewWidget(viewById));
            }
        }
        this.f20670g.mo242162c(constraintLayout.mLayoutWidget);
    }

    public void setIds(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        this.f20672i = str;
        if (str == null) {
            return;
        }
        int i14 = 0;
        this.f20668e = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i14);
            if (iIndexOf == -1) {
                m16020e(str.substring(i14));
                return;
            } else {
                m16020e(str.substring(i14, iIndexOf));
                i14 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f20673j = str;
        if (str == null) {
            return;
        }
        int i14 = 0;
        this.f20668e = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i14);
            if (iIndexOf == -1) {
                m16022g(str.substring(i14));
                return;
            } else {
                m16022g(str.substring(i14, iIndexOf));
                i14 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f20672i = null;
        this.f20668e = 0;
        for (int i14 : iArr) {
            m16021f(i14);
        }
    }

    @Override // android.view.View
    public void setTag(int i14, Object obj) {
        super.setTag(i14, obj);
        if (obj == null && this.f20672i == null) {
            m16021f(i14);
        }
    }

    /* renamed from: t */
    public void m16033t() {
        if (this.f20670g == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C3708b) {
            ((ConstraintLayout.C3708b) layoutParams).f20746v0 = (C77131e) this.f20670g;
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20667d = new int[32];
        this.f20671h = false;
        this.f20674k = null;
        this.f20675l = new HashMap<>();
        this.f20669f = context;
        mo15805n(attributeSet);
    }

    /* renamed from: j */
    public void mo16025j(ConstraintLayout constraintLayout) {
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    /* renamed from: p */
    public void mo16029p(ConstraintLayout constraintLayout) {
    }

    /* renamed from: q */
    public void m16030q(ConstraintLayout constraintLayout) {
    }

    /* renamed from: r */
    public void m16031r(ConstraintLayout constraintLayout) {
    }

    /* renamed from: o */
    public void mo15806o(C77131e c77131e, boolean z14) {
    }
}
