package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.graphics.drawable.DrawerArrowDrawable;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.C18818R;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.C18964b;
import com.google.android.material.internal.C18976n;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.FadeThroughDrawable;
import com.google.android.material.internal.TouchObserverFrameLayout;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import p167d3.C21209a;
import p423m3.C46023c1;
import ql3.C62640a;
import yl3.C85709g;

/* loaded from: classes10.dex */
public class SearchView extends FrameLayout implements CoordinatorLayout.InterfaceC3721b {

    /* renamed from: x */
    public static final int f62527x = C18818R.style.Widget_Material3_SearchView;

    /* renamed from: d */
    public final ClippableRoundedCornerLayout f62528d;

    /* renamed from: e */
    public final View f62529e;

    /* renamed from: f */
    public final View f62530f;

    /* renamed from: g */
    public final FrameLayout f62531g;

    /* renamed from: h */
    public final MaterialToolbar f62532h;

    /* renamed from: i */
    public final TextView f62533i;

    /* renamed from: j */
    public final EditText f62534j;

    /* renamed from: k */
    public final TouchObserverFrameLayout f62535k;

    /* renamed from: l */
    public final boolean f62536l;

    /* renamed from: m */
    public final C62640a f62537m;

    /* renamed from: n */
    public final Set<InterfaceC19001a> f62538n;

    /* renamed from: o */
    public SearchBar f62539o;

    /* renamed from: p */
    public int f62540p;

    /* renamed from: q */
    public boolean f62541q;

    /* renamed from: r */
    public boolean f62542r;

    /* renamed from: s */
    public boolean f62543s;

    /* renamed from: t */
    public boolean f62544t;

    /* renamed from: u */
    public boolean f62545u;

    /* renamed from: v */
    @NonNull
    public EnumC19002b f62546v;

    /* renamed from: w */
    public Map<View, Integer> f62547w;

    public static class Behavior extends CoordinatorLayout.AbstractC3722c<SearchView> {
        public Behavior() {
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC3722c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean onDependentViewChanged(@NonNull CoordinatorLayout coordinatorLayout, @NonNull SearchView searchView, @NonNull View view) {
            if (searchView.m51244b() || !(view instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view);
            return false;
        }

        public Behavior(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C19000a();

        /* renamed from: f */
        public String f62548f;

        /* renamed from: g */
        public int f62549g;

        /* renamed from: com.google.android.material.search.SearchView$SavedState$a */
        public class C19000a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i14) {
                return new SavedState[i14];
            }
        }

        public SavedState(Parcel parcel) {
            this(parcel, null);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeString(this.f62548f);
            parcel.writeInt(this.f62549g);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f62548f = parcel.readString();
            this.f62549g = parcel.readInt();
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* renamed from: com.google.android.material.search.SearchView$a */
    public interface InterfaceC19001a {
        /* renamed from: a */
        void m51252a(@NonNull SearchView searchView, @NonNull EnumC19002b enumC19002b, @NonNull EnumC19002b enumC19002b2);
    }

    /* renamed from: com.google.android.material.search.SearchView$b */
    public enum EnumC19002b {
        HIDING,
        HIDDEN,
        SHOWING,
        SHOWN
    }

    private Window getActivityWindow() {
        Activity activityM51064a = C18964b.m51064a(getContext());
        if (activityM51064a == null) {
            return null;
        }
        return activityM51064a.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f62539o;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(C18818R.dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z14) {
        this.f62530f.setVisibility(z14 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f14) {
        C62640a c62640a = this.f62537m;
        if (c62640a == null || this.f62529e == null) {
            return;
        }
        this.f62529e.setBackgroundColor(c62640a.m194961d(f14));
    }

    private void setUpHeaderLayout(int i14) {
        if (i14 != -1) {
            m51243a(LayoutInflater.from(getContext()).inflate(i14, (ViewGroup) this.f62531g, false));
        }
    }

    private void setUpStatusBarSpacer(int i14) {
        if (this.f62530f.getLayoutParams().height != i14) {
            this.f62530f.getLayoutParams().height = i14;
            this.f62530f.requestLayout();
        }
    }

    /* renamed from: a */
    public void m51243a(@NonNull View view) {
        this.f62531g.addView(view);
        this.f62531g.setVisibility(0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i14, ViewGroup.LayoutParams layoutParams) {
        if (this.f62536l) {
            this.f62535k.addView(view, i14, layoutParams);
        } else {
            super.addView(view, i14, layoutParams);
        }
    }

    /* renamed from: b */
    public boolean m51244b() {
        return this.f62539o != null;
    }

    @SuppressLint({"InlinedApi"})
    /* renamed from: c */
    public final void m51245c(ViewGroup viewGroup, boolean z14) {
        for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
            View childAt = viewGroup.getChildAt(i14);
            if (childAt != this) {
                if (childAt.findViewById(this.f62528d.getId()) != null) {
                    m51245c((ViewGroup) childAt, z14);
                } else if (z14) {
                    this.f62547w.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    C46023c1.m145043y0(childAt, 4);
                } else {
                    Map<View, Integer> map = this.f62547w;
                    if (map != null && map.containsKey(childAt)) {
                        C46023c1.m145043y0(childAt, this.f62547w.get(childAt).intValue());
                    }
                }
            }
        }
    }

    /* renamed from: d */
    public final void m51246d() {
        ImageButton imageButtonM51112c = C18976n.m51112c(this.f62532h);
        if (imageButtonM51112c == null) {
            return;
        }
        int i14 = this.f62528d.getVisibility() == 0 ? 1 : 0;
        Drawable drawableM62334q = C21209a.m62334q(imageButtonM51112c.getDrawable());
        if (drawableM62334q instanceof DrawerArrowDrawable) {
            ((DrawerArrowDrawable) drawableM62334q).setProgress(i14);
        }
        if (drawableM62334q instanceof FadeThroughDrawable) {
            ((FadeThroughDrawable) drawableM62334q).m50956a(i14);
        }
    }

    /* renamed from: e */
    public void m51247e() {
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f62540p = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.InterfaceC3721b
    @NonNull
    public CoordinatorLayout.AbstractC3722c<SearchView> getBehavior() {
        return new Behavior();
    }

    @NonNull
    public EnumC19002b getCurrentTransitionState() {
        return this.f62546v;
    }

    @NonNull
    public EditText getEditText() {
        return this.f62534j;
    }

    public CharSequence getHint() {
        return this.f62534j.getHint();
    }

    @NonNull
    public TextView getSearchPrefix() {
        return this.f62533i;
    }

    public CharSequence getSearchPrefixText() {
        return this.f62533i.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f62540p;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f62534j.getText();
    }

    @NonNull
    public Toolbar getToolbar() {
        return this.f62532h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        C85709g.m269167e(this);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        m51247e();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        setText(savedState.f62548f);
        setVisible(savedState.f62549g == 0);
    }

    @Override // android.view.View
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.f62548f = text == null ? null : text.toString();
        savedState.f62549g = this.f62528d.getVisibility();
        return savedState;
    }

    public void setAnimatedNavigationIcon(boolean z14) {
        this.f62541q = z14;
    }

    public void setAutoShowKeyboard(boolean z14) {
        this.f62543s = z14;
    }

    @Override // android.view.View
    public void setElevation(float f14) {
        super.setElevation(f14);
        setUpBackgroundViewElevationOverlay(f14);
    }

    public void setHint(CharSequence charSequence) {
        this.f62534j.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z14) {
        this.f62542r = z14;
    }

    public void setModalForAccessibility(boolean z14) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z14) {
            this.f62547w = new HashMap(viewGroup.getChildCount());
        }
        m51245c(viewGroup, z14);
        if (z14) {
            return;
        }
        this.f62547w = null;
    }

    public void setOnMenuItemClickListener(Toolbar.InterfaceC1676h interfaceC1676h) {
        this.f62532h.setOnMenuItemClickListener(interfaceC1676h);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        this.f62533i.setText(charSequence);
        this.f62533i.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z14) {
        this.f62545u = true;
        setStatusBarSpacerEnabledInternal(z14);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f62534j.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z14) {
        this.f62532h.setTouchscreenBlocksFocus(z14);
    }

    public void setTransitionState(@NonNull EnumC19002b enumC19002b) {
        if (this.f62546v.equals(enumC19002b)) {
            return;
        }
        EnumC19002b enumC19002b2 = this.f62546v;
        this.f62546v = enumC19002b;
        Iterator it = new LinkedHashSet(this.f62538n).iterator();
        while (it.hasNext()) {
            ((InterfaceC19001a) it.next()).m51252a(this, enumC19002b2, enumC19002b);
        }
    }

    public void setUseWindowInsetsController(boolean z14) {
        this.f62544t = z14;
    }

    public void setVisible(boolean z14) {
        boolean z15 = this.f62528d.getVisibility() == 0;
        this.f62528d.setVisibility(z14 ? 0 : 8);
        m51246d();
        if (z15 != z14) {
            setModalForAccessibility(z14);
        }
        setTransitionState(z14 ? EnumC19002b.SHOWN : EnumC19002b.HIDDEN);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f62539o = searchBar;
        throw null;
    }

    public void setHint(int i14) {
        this.f62534j.setHint(i14);
    }

    public void setText(int i14) {
        this.f62534j.setText(i14);
    }
}
