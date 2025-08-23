package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.NonNull;
import cm3.C8393a;
import com.google.android.material.C18818R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.C18975m;
import com.google.android.material.internal.C18977o;
import com.google.android.material.shape.C19006a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46100w;
import p438n3.C53645j;
import yl3.C85703a;
import yl3.InterfaceC85705c;

/* loaded from: classes10.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: n */
    public static final int f61679n = C18818R.style.Widget_MaterialComponents_MaterialButtonToggleGroup;

    /* renamed from: d */
    public final List<C18880c> f61680d;

    /* renamed from: e */
    public final C18882e f61681e;

    /* renamed from: f */
    public final LinkedHashSet<InterfaceC18881d> f61682f;

    /* renamed from: g */
    public final Comparator<MaterialButton> f61683g;

    /* renamed from: h */
    public Integer[] f61684h;

    /* renamed from: i */
    public boolean f61685i;

    /* renamed from: j */
    public boolean f61686j;

    /* renamed from: k */
    public boolean f61687k;

    /* renamed from: l */
    public final int f61688l;

    /* renamed from: m */
    public Set<Integer> f61689m;

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    public class C18878a implements Comparator<MaterialButton> {
        public C18878a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    public class C18879b extends C46013a {
        public C18879b() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168191j0(C53645j.f.m168253a(0, 1, MaterialButtonToggleGroup.this.m50213i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    public static class C18880c {

        /* renamed from: e */
        public static final InterfaceC85705c f61692e = new C85703a(0.0f);

        /* renamed from: a */
        public InterfaceC85705c f61693a;

        /* renamed from: b */
        public InterfaceC85705c f61694b;

        /* renamed from: c */
        public InterfaceC85705c f61695c;

        /* renamed from: d */
        public InterfaceC85705c f61696d;

        public C18880c(InterfaceC85705c interfaceC85705c, InterfaceC85705c interfaceC85705c2, InterfaceC85705c interfaceC85705c3, InterfaceC85705c interfaceC85705c4) {
            this.f61693a = interfaceC85705c;
            this.f61694b = interfaceC85705c3;
            this.f61695c = interfaceC85705c4;
            this.f61696d = interfaceC85705c2;
        }

        /* renamed from: a */
        public static C18880c m50225a(C18880c c18880c) {
            InterfaceC85705c interfaceC85705c = f61692e;
            return new C18880c(interfaceC85705c, c18880c.f61696d, interfaceC85705c, c18880c.f61695c);
        }

        /* renamed from: b */
        public static C18880c m50226b(C18880c c18880c, View view) {
            return C18977o.m51125i(view) ? m50227c(c18880c) : m50228d(c18880c);
        }

        /* renamed from: c */
        public static C18880c m50227c(C18880c c18880c) {
            InterfaceC85705c interfaceC85705c = c18880c.f61693a;
            InterfaceC85705c interfaceC85705c2 = c18880c.f61696d;
            InterfaceC85705c interfaceC85705c3 = f61692e;
            return new C18880c(interfaceC85705c, interfaceC85705c2, interfaceC85705c3, interfaceC85705c3);
        }

        /* renamed from: d */
        public static C18880c m50228d(C18880c c18880c) {
            InterfaceC85705c interfaceC85705c = f61692e;
            return new C18880c(interfaceC85705c, interfaceC85705c, c18880c.f61694b, c18880c.f61695c);
        }

        /* renamed from: e */
        public static C18880c m50229e(C18880c c18880c, View view) {
            return C18977o.m51125i(view) ? m50228d(c18880c) : m50227c(c18880c);
        }

        /* renamed from: f */
        public static C18880c m50230f(C18880c c18880c) {
            InterfaceC85705c interfaceC85705c = c18880c.f61693a;
            InterfaceC85705c interfaceC85705c2 = f61692e;
            return new C18880c(interfaceC85705c, interfaceC85705c2, c18880c.f61694b, interfaceC85705c2);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    public interface InterfaceC18881d {
        /* renamed from: a */
        void mo50231a(MaterialButtonToggleGroup materialButtonToggleGroup, int i14, boolean z14);
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    public class C18882e implements MaterialButton.InterfaceC18877b {
        public C18882e() {
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC18877b
        /* renamed from: a */
        public void mo50203a(@NonNull MaterialButton materialButton, boolean z14) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        public /* synthetic */ C18882e(MaterialButtonToggleGroup materialButtonToggleGroup, C18878a c18878a) {
            this();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.materialButtonToggleGroupStyle);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            if (m50215k(i14)) {
                return i14;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m50215k(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i14 = 0;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            if ((getChildAt(i15) instanceof MaterialButton) && m50215k(i15)) {
                i14++;
            }
        }
        return i14;
    }

    /* renamed from: p */
    public static void m50205p(C19006a.b bVar, C18880c c18880c) {
        if (c18880c == null) {
            bVar.m51366o(0.0f);
        } else {
            bVar.m51360B(c18880c.f61693a).m51371t(c18880c.f61696d).m51364F(c18880c.f61694b).m51375x(c18880c.f61695c);
        }
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(C46023c1.m145014k());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f61681e);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i14, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        m50209e(materialButton.getId(), materialButton.isChecked());
        C19006a shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f61680d.add(new C18880c(shapeAppearanceModel.m51338r(), shapeAppearanceModel.m51331j(), shapeAppearanceModel.m51340t(), shapeAppearanceModel.m51333l()));
        materialButton.setEnabled(isEnabled());
        C46023c1.m145021n0(materialButton, new C18879b());
    }

    /* renamed from: b */
    public void m50206b(@NonNull InterfaceC18881d interfaceC18881d) {
        this.f61682f.add(interfaceC18881d);
    }

    /* renamed from: c */
    public final void m50207c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i14 = firstVisibleChildIndex + 1; i14 < getChildCount(); i14++) {
            MaterialButton materialButtonM50212h = m50212h(i14);
            int iMin = Math.min(materialButtonM50212h.getStrokeWidth(), m50212h(i14 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsM50208d = m50208d(materialButtonM50212h);
            if (getOrientation() == 0) {
                C46100w.m145460c(layoutParamsM50208d, 0);
                C46100w.m145461d(layoutParamsM50208d, -iMin);
                layoutParamsM50208d.topMargin = 0;
            } else {
                layoutParamsM50208d.bottomMargin = 0;
                layoutParamsM50208d.topMargin = -iMin;
                C46100w.m145461d(layoutParamsM50208d, 0);
            }
            materialButtonM50212h.setLayoutParams(layoutParamsM50208d);
        }
        m50218n(firstVisibleChildIndex);
    }

    @NonNull
    /* renamed from: d */
    public final LinearLayout.LayoutParams m50208d(@NonNull View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NonNull Canvas canvas) {
        m50221r();
        super.dispatchDraw(canvas);
    }

    /* renamed from: e */
    public final void m50209e(int i14, boolean z14) {
        if (i14 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i14);
            return;
        }
        HashSet hashSet = new HashSet(this.f61689m);
        if (z14 && !hashSet.contains(Integer.valueOf(i14))) {
            if (this.f61686j && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i14));
        } else {
            if (z14 || !hashSet.contains(Integer.valueOf(i14))) {
                return;
            }
            if (!this.f61687k || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i14));
            }
        }
        m50220q(hashSet);
    }

    /* renamed from: f */
    public void m50210f() {
        m50220q(new HashSet());
    }

    /* renamed from: g */
    public final void m50211g(int i14, boolean z14) {
        Iterator<InterfaceC18881d> it = this.f61682f.iterator();
        while (it.hasNext()) {
            it.next().mo50231a(this, i14, z14);
        }
    }

    public int getCheckedButtonId() {
        if (!this.f61686j || this.f61689m.isEmpty()) {
            return -1;
        }
        return this.f61689m.iterator().next().intValue();
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            int id4 = m50212h(i14).getId();
            if (this.f61689m.contains(Integer.valueOf(id4))) {
                arrayList.add(Integer.valueOf(id4));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i14, int i15) {
        Integer[] numArr = this.f61684h;
        if (numArr != null && i15 < numArr.length) {
            return numArr[i15].intValue();
        }
        Log.w("MButtonToggleGroup", "Child order wasn't updated");
        return i15;
    }

    /* renamed from: h */
    public final MaterialButton m50212h(int i14) {
        return (MaterialButton) getChildAt(i14);
    }

    /* renamed from: i */
    public final int m50213i(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i14 = 0;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            if (getChildAt(i15) == view) {
                return i14;
            }
            if ((getChildAt(i15) instanceof MaterialButton) && m50215k(i15)) {
                i14++;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public final C18880c m50214j(int i14, int i15, int i16) {
        C18880c c18880c = this.f61680d.get(i14);
        if (i15 == i16) {
            return c18880c;
        }
        boolean z14 = getOrientation() == 0;
        if (i14 == i15) {
            return z14 ? C18880c.m50229e(c18880c, this) : C18880c.m50230f(c18880c);
        }
        if (i14 == i16) {
            return z14 ? C18880c.m50226b(c18880c, this) : C18880c.m50225a(c18880c);
        }
        return null;
    }

    /* renamed from: k */
    public final boolean m50215k(int i14) {
        return getChildAt(i14).getVisibility() != 8;
    }

    /* renamed from: l */
    public boolean m50216l() {
        return this.f61686j;
    }

    /* renamed from: m */
    public void m50217m(@NonNull MaterialButton materialButton, boolean z14) {
        if (this.f61685i) {
            return;
        }
        m50209e(materialButton.getId(), z14);
    }

    /* renamed from: n */
    public final void m50218n(int i14) {
        if (getChildCount() == 0 || i14 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m50212h(i14).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            C46100w.m145460c(layoutParams, 0);
            C46100w.m145461d(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* renamed from: o */
    public final void m50219o(int i14, boolean z14) {
        View viewFindViewById = findViewById(i14);
        if (viewFindViewById instanceof MaterialButton) {
            this.f61685i = true;
            ((MaterialButton) viewFindViewById).setChecked(z14);
            this.f61685i = false;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i14 = this.f61688l;
        if (i14 != -1) {
            m50220q(Collections.singleton(Integer.valueOf(i14)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(@NonNull AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C53645j.m168124W0(accessibilityNodeInfo).m168189i0(C53645j.e.m168252a(1, getVisibleButtonCount(), false, m50216l() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i14, int i15) {
        m50222s();
        m50207c();
        super.onMeasure(i14, i15);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f61680d.remove(iIndexOfChild);
        }
        m50222s();
        m50207c();
    }

    /* renamed from: q */
    public final void m50220q(Set<Integer> set) {
        Set<Integer> set2 = this.f61689m;
        this.f61689m = new HashSet(set);
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            int id4 = m50212h(i14).getId();
            m50219o(id4, set.contains(Integer.valueOf(id4)));
            if (set2.contains(Integer.valueOf(id4)) != set.contains(Integer.valueOf(id4))) {
                m50211g(id4, set.contains(Integer.valueOf(id4)));
            }
        }
        invalidate();
    }

    /* renamed from: r */
    public final void m50221r() {
        TreeMap treeMap = new TreeMap(this.f61683g);
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            treeMap.put(m50212h(i14), Integer.valueOf(i14));
        }
        this.f61684h = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    /* renamed from: s */
    public void m50222s() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i14 = 0; i14 < childCount; i14++) {
            MaterialButton materialButtonM50212h = m50212h(i14);
            if (materialButtonM50212h.getVisibility() != 8) {
                C19006a.b bVarM51342v = materialButtonM50212h.getShapeAppearanceModel().m51342v();
                m50205p(bVarM51342v, m50214j(i14, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonM50212h.setShapeAppearanceModel(bVarM51342v.m51365m());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z14) {
        super.setEnabled(z14);
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            m50212h(i14).setEnabled(z14);
        }
    }

    public void setSelectionRequired(boolean z14) {
        this.f61687k = z14;
    }

    public void setSingleSelection(boolean z14) {
        if (this.f61686j != z14) {
            this.f61686j = z14;
            m50210f();
        }
        m50223t();
    }

    /* renamed from: t */
    public final void m50223t() {
        for (int i14 = 0; i14 < getChildCount(); i14++) {
            m50212h(i14).setA11yClassName((this.f61686j ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(@NonNull Context context, AttributeSet attributeSet, int i14) {
        int i15 = f61679n;
        super(C8393a.m34298c(context, attributeSet, i14, i15), attributeSet, i14);
        this.f61680d = new ArrayList();
        this.f61681e = new C18882e(this, null);
        this.f61682f = new LinkedHashSet<>();
        this.f61683g = new C18878a();
        this.f61685i = false;
        this.f61689m = new HashSet();
        TypedArray typedArrayM51108i = C18975m.m51108i(getContext(), attributeSet, C18818R.styleable.MaterialButtonToggleGroup, i14, i15, new int[0]);
        setSingleSelection(typedArrayM51108i.getBoolean(C18818R.styleable.MaterialButtonToggleGroup_singleSelection, false));
        this.f61688l = typedArrayM51108i.getResourceId(C18818R.styleable.MaterialButtonToggleGroup_checkedButton, -1);
        this.f61687k = typedArrayM51108i.getBoolean(C18818R.styleable.MaterialButtonToggleGroup_selectionRequired, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM51108i.getBoolean(C18818R.styleable.MaterialButtonToggleGroup_android_enabled, true));
        typedArrayM51108i.recycle();
        C46023c1.m145043y0(this, 1);
    }

    public void setSingleSelection(int i14) {
        setSingleSelection(getResources().getBoolean(i14));
    }
}
