package androidx.appcompat.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.app.AbstractC1559a;
import androidx.appcompat.view.menu.C1594e;
import androidx.appcompat.view.menu.C1596g;
import androidx.appcompat.view.menu.InterfaceC1598i;
import androidx.appcompat.view.menu.SubMenuC1601l;
import androidx.appcompat.widget.ActionMenuView;
import androidx.customview.view.AbsSavedState;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4149x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p273h.C31123a;
import p330j.C35850g;
import p330j.InterfaceC35846c;
import p423m3.C46014a0;
import p423m3.C46023c1;
import p423m3.C46089t;
import p423m3.InterfaceC46022c0;
import p423m3.InterfaceC46103x;

/* loaded from: classes.dex */
public class Toolbar extends ViewGroup implements InterfaceC46103x {
    private static final String TAG = "Toolbar";
    private InterfaceC1598i.a mActionMenuPresenterCallback;
    private OnBackInvokedCallback mBackInvokedCallback;
    private boolean mBackInvokedCallbackEnabled;
    private OnBackInvokedDispatcher mBackInvokedDispatcher;
    int mButtonGravity;
    ImageButton mCollapseButtonView;
    private CharSequence mCollapseDescription;
    private Drawable mCollapseIcon;
    private boolean mCollapsible;
    private int mContentInsetEndWithActions;
    private int mContentInsetStartWithNavigation;
    private C1716y mContentInsets;
    private boolean mEatingHover;
    private boolean mEatingTouch;
    View mExpandedActionView;
    private C1674f mExpandedMenuPresenter;
    private int mGravity;
    private final ArrayList<View> mHiddenViews;
    private ImageView mLogoView;
    private int mMaxButtonHeight;
    C1594e.a mMenuBuilderCallback;
    final C46014a0 mMenuHostHelper;
    ActionMenuView mMenuView;
    private final ActionMenuView.InterfaceC1622e mMenuViewItemClickListener;
    private ImageButton mNavButtonView;
    InterfaceC1676h mOnMenuItemClickListener;
    private ActionMenuPresenter mOuterActionMenuPresenter;
    private Context mPopupContext;
    private int mPopupTheme;
    private ArrayList<MenuItem> mProvidedMenuItems;
    private final Runnable mShowOverflowMenuRunnable;
    private CharSequence mSubtitleText;
    private int mSubtitleTextAppearance;
    private ColorStateList mSubtitleTextColor;
    private TextView mSubtitleTextView;
    private final int[] mTempMargins;
    private final ArrayList<View> mTempViews;
    private int mTitleMarginBottom;
    private int mTitleMarginEnd;
    private int mTitleMarginStart;
    private int mTitleMarginTop;
    private CharSequence mTitleText;
    private int mTitleTextAppearance;
    private ColorStateList mTitleTextColor;
    private TextView mTitleTextView;
    private C1697j0 mWrapper;

    /* renamed from: androidx.appcompat.widget.Toolbar$a */
    public class C1669a implements ActionMenuView.InterfaceC1622e {
        public C1669a() {
        }

        @Override // androidx.appcompat.widget.ActionMenuView.InterfaceC1622e
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (Toolbar.this.mMenuHostHelper.m144920h(menuItem)) {
                return true;
            }
            InterfaceC1676h interfaceC1676h = Toolbar.this.mOnMenuItemClickListener;
            if (interfaceC1676h != null) {
                return interfaceC1676h.onMenuItemClick(menuItem);
            }
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$b */
    public class RunnableC1670b implements Runnable {
        public RunnableC1670b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Toolbar.this.showOverflowMenu();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$c */
    public class C1671c implements C1594e.a {
        public C1671c() {
        }

        @Override // androidx.appcompat.view.menu.C1594e.a
        /* renamed from: a */
        public boolean mo4912a(@NonNull C1594e c1594e, @NonNull MenuItem menuItem) {
            C1594e.a aVar = Toolbar.this.mMenuBuilderCallback;
            return aVar != null && aVar.mo4912a(c1594e, menuItem);
        }

        @Override // androidx.appcompat.view.menu.C1594e.a
        /* renamed from: b */
        public void mo4915b(@NonNull C1594e c1594e) {
            if (!Toolbar.this.mMenuView.m5399H()) {
                Toolbar.this.mMenuHostHelper.m144921i(c1594e);
            }
            C1594e.a aVar = Toolbar.this.mMenuBuilderCallback;
            if (aVar != null) {
                aVar.mo4915b(c1594e);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$d */
    public class ViewOnClickListenerC1672d implements View.OnClickListener {
        public ViewOnClickListenerC1672d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Toolbar.this.collapseActionView();
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$e */
    public static class C1673e {
        /* renamed from: a */
        public static OnBackInvokedDispatcher m5581a(@NonNull View view) {
            return view.findOnBackInvokedDispatcher();
        }

        @NonNull
        /* renamed from: b */
        public static OnBackInvokedCallback m5582b(@NonNull final Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new OnBackInvokedCallback() { // from class: androidx.appcompat.widget.i0
                public final void onBackInvoked() {
                    runnable.run();
                }
            };
        }

        /* renamed from: c */
        public static void m5583c(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, (OnBackInvokedCallback) obj2);
        }

        /* renamed from: d */
        public static void m5584d(@NonNull Object obj, @NonNull Object obj2) {
            ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback((OnBackInvokedCallback) obj2);
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$h */
    public interface InterfaceC1676h {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public Toolbar(@NonNull Context context) {
        this(context, null);
    }

    private void addCustomViewsWithGravity(List<View> list, int i14) {
        boolean z14 = getLayoutDirection() == 1;
        int childCount = getChildCount();
        int iM145446b = C46089t.m145446b(i14, getLayoutDirection());
        list.clear();
        if (!z14) {
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt = getChildAt(i15);
                C1675g c1675g = (C1675g) childAt.getLayoutParams();
                if (c1675g.f8237b == 0 && shouldLayout(childAt) && getChildHorizontalGravity(c1675g.f7543a) == iM145446b) {
                    list.add(childAt);
                }
            }
            return;
        }
        for (int i16 = childCount - 1; i16 >= 0; i16--) {
            View childAt2 = getChildAt(i16);
            C1675g c1675g2 = (C1675g) childAt2.getLayoutParams();
            if (c1675g2.f8237b == 0 && shouldLayout(childAt2) && getChildHorizontalGravity(c1675g2.f7543a) == iM145446b) {
                list.add(childAt2);
            }
        }
    }

    private void addSystemView(View view, boolean z14) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C1675g c1675gGenerateDefaultLayoutParams = layoutParams == null ? generateDefaultLayoutParams() : !checkLayoutParams(layoutParams) ? generateLayoutParams(layoutParams) : (C1675g) layoutParams;
        c1675gGenerateDefaultLayoutParams.f8237b = 1;
        if (!z14 || this.mExpandedActionView == null) {
            addView(view, c1675gGenerateDefaultLayoutParams);
        } else {
            view.setLayoutParams(c1675gGenerateDefaultLayoutParams);
            this.mHiddenViews.add(view);
        }
    }

    private void ensureContentInsets() {
        if (this.mContentInsets == null) {
            this.mContentInsets = new C1716y();
        }
    }

    private void ensureLogoView() {
        if (this.mLogoView == null) {
            this.mLogoView = new AppCompatImageView(getContext());
        }
    }

    private void ensureMenu() {
        ensureMenuView();
        if (this.mMenuView.m5402L() == null) {
            C1594e c1594e = (C1594e) this.mMenuView.getMenu();
            if (this.mExpandedMenuPresenter == null) {
                this.mExpandedMenuPresenter = new C1674f();
            }
            this.mMenuView.setExpandedActionViewsExclusive(true);
            c1594e.m5255c(this.mExpandedMenuPresenter, this.mPopupContext);
            updateBackInvokedCallbackState();
        }
    }

    private void ensureMenuView() {
        if (this.mMenuView == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.mMenuView = actionMenuView;
            actionMenuView.setPopupTheme(this.mPopupTheme);
            this.mMenuView.setOnMenuItemClickListener(this.mMenuViewItemClickListener);
            this.mMenuView.m5403M(this.mActionMenuPresenterCallback, new C1671c());
            C1675g c1675gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c1675gGenerateDefaultLayoutParams.f7543a = (this.mButtonGravity & 112) | 8388613;
            this.mMenuView.setLayoutParams(c1675gGenerateDefaultLayoutParams);
            addSystemView(this.mMenuView, false);
        }
    }

    private void ensureNavButtonView() {
        if (this.mNavButtonView == null) {
            this.mNavButtonView = new AppCompatImageButton(getContext(), null, C1533R.attr.toolbarNavigationButtonStyle);
            C1675g c1675gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c1675gGenerateDefaultLayoutParams.f7543a = (this.mButtonGravity & 112) | 8388611;
            this.mNavButtonView.setLayoutParams(c1675gGenerateDefaultLayoutParams);
        }
    }

    private int getChildHorizontalGravity(int i14) {
        int layoutDirection = getLayoutDirection();
        int iM145446b = C46089t.m145446b(i14, layoutDirection) & 7;
        return (iM145446b == 1 || iM145446b == 3 || iM145446b == 5) ? iM145446b : layoutDirection == 1 ? 5 : 3;
    }

    private int getChildTop(View view, int i14) {
        C1675g c1675g = (C1675g) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i15 = i14 > 0 ? (measuredHeight - i14) / 2 : 0;
        int childVerticalGravity = getChildVerticalGravity(c1675g.f7543a);
        if (childVerticalGravity == 48) {
            return getPaddingTop() - i15;
        }
        if (childVerticalGravity == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) c1675g).bottomMargin) - i15;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i16 = ((ViewGroup.MarginLayoutParams) c1675g).topMargin;
        if (iMax < i16) {
            iMax = i16;
        } else {
            int i17 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i18 = ((ViewGroup.MarginLayoutParams) c1675g).bottomMargin;
            if (i17 < i18) {
                iMax = Math.max(0, iMax - (i18 - i17));
            }
        }
        return paddingTop + iMax;
    }

    private int getChildVerticalGravity(int i14) {
        int i15 = i14 & 112;
        return (i15 == 16 || i15 == 48 || i15 == 80) ? i15 : this.mGravity & 112;
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i14 = 0; i14 < menu.size(); i14++) {
            arrayList.add(menu.getItem(i14));
        }
        return arrayList;
    }

    private int getHorizontalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    private MenuInflater getMenuInflater() {
        return new C35850g(getContext());
    }

    private int getVerticalMargins(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    private int getViewListMeasuredWidth(List<View> list, int[] iArr) {
        int i14 = iArr[0];
        int i15 = iArr[1];
        int size = list.size();
        int i16 = 0;
        int measuredWidth = 0;
        while (i16 < size) {
            View view = list.get(i16);
            C1675g c1675g = (C1675g) view.getLayoutParams();
            int i17 = ((ViewGroup.MarginLayoutParams) c1675g).leftMargin - i14;
            int i18 = ((ViewGroup.MarginLayoutParams) c1675g).rightMargin - i15;
            int iMax = Math.max(0, i17);
            int iMax2 = Math.max(0, i18);
            int iMax3 = Math.max(0, -i17);
            int iMax4 = Math.max(0, -i18);
            measuredWidth += iMax + view.getMeasuredWidth() + iMax2;
            i16++;
            i15 = iMax4;
            i14 = iMax3;
        }
        return measuredWidth;
    }

    private boolean isChildOrHidden(View view) {
        return view.getParent() == this || this.mHiddenViews.contains(view);
    }

    private int layoutChildLeft(View view, int i14, int[] iArr, int i15) {
        C1675g c1675g = (C1675g) view.getLayoutParams();
        int i16 = ((ViewGroup.MarginLayoutParams) c1675g).leftMargin - iArr[0];
        int iMax = i14 + Math.max(0, i16);
        iArr[0] = Math.max(0, -i16);
        int childTop = getChildTop(view, i15);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, childTop, iMax + measuredWidth, view.getMeasuredHeight() + childTop);
        return iMax + measuredWidth + ((ViewGroup.MarginLayoutParams) c1675g).rightMargin;
    }

    private int layoutChildRight(View view, int i14, int[] iArr, int i15) {
        C1675g c1675g = (C1675g) view.getLayoutParams();
        int i16 = ((ViewGroup.MarginLayoutParams) c1675g).rightMargin - iArr[1];
        int iMax = i14 - Math.max(0, i16);
        iArr[1] = Math.max(0, -i16);
        int childTop = getChildTop(view, i15);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, childTop, iMax, view.getMeasuredHeight() + childTop);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) c1675g).leftMargin);
    }

    private int measureChildCollapseMargins(View view, int i14, int i15, int i16, int i17, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i18 = marginLayoutParams.leftMargin - iArr[0];
        int i19 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i18) + Math.max(0, i19);
        iArr[0] = Math.max(0, -i18);
        iArr[1] = Math.max(0, -i19);
        view.measure(ViewGroup.getChildMeasureSpec(i14, getPaddingLeft() + getPaddingRight() + iMax + i15, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i16, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i17, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    private void measureChildConstrained(View view, int i14, int i15, int i16, int i17, int i18) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i14, getPaddingLeft() + getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i15, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i16, getPaddingTop() + getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i17, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i18 >= 0) {
            if (mode != 0) {
                i18 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i18);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i18, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    private void onCreateMenu() {
        Menu menu = getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        this.mMenuHostHelper.m144918f(menu, getMenuInflater());
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.mProvidedMenuItems = currentMenuItems2;
    }

    private void postShowOverflowMenu() {
        removeCallbacks(this.mShowOverflowMenuRunnable);
        post(this.mShowOverflowMenuRunnable);
    }

    private boolean shouldCollapse() {
        if (!this.mCollapsible) {
            return false;
        }
        int childCount = getChildCount();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (shouldLayout(childAt) && childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean shouldLayout(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public void addChildrenForExpandedActionView() {
        for (int size = this.mHiddenViews.size() - 1; size >= 0; size--) {
            addView(this.mHiddenViews.get(size));
        }
        this.mHiddenViews.clear();
    }

    @Override // p423m3.InterfaceC46103x
    public void addMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0) {
        this.mMenuHostHelper.m144915c(interfaceC46022c0);
    }

    public boolean canShowOverflowMenu() {
        ActionMenuView actionMenuView;
        return getVisibility() == 0 && (actionMenuView = this.mMenuView) != null && actionMenuView.m5400I();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof C1675g);
    }

    public void collapseActionView() {
        C1674f c1674f = this.mExpandedMenuPresenter;
        C1596g c1596g = c1674f == null ? null : c1674f.f8235e;
        if (c1596g != null) {
            c1596g.collapseActionView();
        }
    }

    public void dismissPopupMenus() {
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView != null) {
            actionMenuView.m5408z();
        }
    }

    public void ensureCollapseButtonView() {
        if (this.mCollapseButtonView == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, C1533R.attr.toolbarNavigationButtonStyle);
            this.mCollapseButtonView = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.mCollapseIcon);
            this.mCollapseButtonView.setContentDescription(this.mCollapseDescription);
            C1675g c1675gGenerateDefaultLayoutParams = generateDefaultLayoutParams();
            c1675gGenerateDefaultLayoutParams.f7543a = (this.mButtonGravity & 112) | 8388611;
            c1675gGenerateDefaultLayoutParams.f8237b = 2;
            this.mCollapseButtonView.setLayoutParams(c1675gGenerateDefaultLayoutParams);
            this.mCollapseButtonView.setOnClickListener(new ViewOnClickListenerC1672d());
        }
    }

    public CharSequence getCollapseContentDescription() {
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        C1716y c1716y = this.mContentInsets;
        if (c1716y != null) {
            return c1716y.m5901a();
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i14 = this.mContentInsetEndWithActions;
        return i14 != Integer.MIN_VALUE ? i14 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        C1716y c1716y = this.mContentInsets;
        if (c1716y != null) {
            return c1716y.m5902b();
        }
        return 0;
    }

    public int getContentInsetRight() {
        C1716y c1716y = this.mContentInsets;
        if (c1716y != null) {
            return c1716y.m5903c();
        }
        return 0;
    }

    public int getContentInsetStart() {
        C1716y c1716y = this.mContentInsets;
        if (c1716y != null) {
            return c1716y.m5904d();
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i14 = this.mContentInsetStartWithNavigation;
        return i14 != Integer.MIN_VALUE ? i14 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        C1594e c1594eM5402L;
        ActionMenuView actionMenuView = this.mMenuView;
        return (actionMenuView == null || (c1594eM5402L = actionMenuView.m5402L()) == null || !c1594eM5402L.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.mContentInsetEndWithActions, 0));
    }

    public int getCurrentContentInsetLeft() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return getLayoutDirection() == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.mContentInsetStartWithNavigation, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            return imageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        ensureMenu();
        return this.mMenuView.getMenu();
    }

    public View getNavButtonView() {
        return this.mNavButtonView;
    }

    public CharSequence getNavigationContentDescription() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            return imageButton.getDrawable();
        }
        return null;
    }

    public ActionMenuPresenter getOuterActionMenuPresenter() {
        return this.mOuterActionMenuPresenter;
    }

    public Drawable getOverflowIcon() {
        ensureMenu();
        return this.mMenuView.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.mPopupContext;
    }

    public int getPopupTheme() {
        return this.mPopupTheme;
    }

    public CharSequence getSubtitle() {
        return this.mSubtitleText;
    }

    public final TextView getSubtitleTextView() {
        return this.mSubtitleTextView;
    }

    public CharSequence getTitle() {
        return this.mTitleText;
    }

    public int getTitleMarginBottom() {
        return this.mTitleMarginBottom;
    }

    public int getTitleMarginEnd() {
        return this.mTitleMarginEnd;
    }

    public int getTitleMarginStart() {
        return this.mTitleMarginStart;
    }

    public int getTitleMarginTop() {
        return this.mTitleMarginTop;
    }

    public final TextView getTitleTextView() {
        return this.mTitleTextView;
    }

    public InterfaceC1708q getWrapper() {
        if (this.mWrapper == null) {
            this.mWrapper = new C1697j0(this, true);
        }
        return this.mWrapper;
    }

    public boolean hasExpandedActionView() {
        C1674f c1674f = this.mExpandedMenuPresenter;
        return (c1674f == null || c1674f.f8235e == null) ? false : true;
    }

    public boolean hideOverflowMenu() {
        ActionMenuView actionMenuView = this.mMenuView;
        return actionMenuView != null && actionMenuView.m5397F();
    }

    public void inflateMenu(int i14) {
        getMenuInflater().inflate(i14, getMenu());
    }

    public void invalidateMenu() {
        Iterator<MenuItem> it = this.mProvidedMenuItems.iterator();
        while (it.hasNext()) {
            getMenu().removeItem(it.next().getItemId());
        }
        onCreateMenu();
    }

    public boolean isBackInvokedCallbackEnabled() {
        return this.mBackInvokedCallbackEnabled;
    }

    public boolean isOverflowMenuShowPending() {
        ActionMenuView actionMenuView = this.mMenuView;
        return actionMenuView != null && actionMenuView.m5398G();
    }

    public boolean isOverflowMenuShowing() {
        ActionMenuView actionMenuView = this.mMenuView;
        return actionMenuView != null && actionMenuView.m5399H();
    }

    public boolean isTitleTruncated() {
        Layout layout;
        TextView textView = this.mTitleTextView;
        if (textView == null || (layout = textView.getLayout()) == null) {
            return false;
        }
        int lineCount = layout.getLineCount();
        for (int i14 = 0; i14 < lineCount; i14++) {
            if (layout.getEllipsisCount(i14) > 0) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        updateBackInvokedCallbackState();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.mShowOverflowMenuRunnable);
        updateBackInvokedCallbackState();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.mEatingHover = false;
        }
        if (!this.mEatingHover) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.mEatingHover = true;
            }
        }
        if (actionMasked == 10 || actionMasked == 3) {
            this.mEatingHover = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0297 A[LOOP:0: B:104:0x0295->B:105:0x0297, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02b5 A[LOOP:1: B:107:0x02b3->B:108:0x02b5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02ec A[LOOP:2: B:116:0x02ea->B:117:0x02ec, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021e  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r20, int r21, int r22, int r23, int r24) {
        /*
            Method dump skipped, instructions count: 769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.Toolbar.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public void onMeasure(int i14, int i15) {
        int measuredWidth;
        int iMax;
        int iCombineMeasuredStates;
        int measuredWidth2;
        int[] iArr;
        int iMax2;
        int iCombineMeasuredStates2;
        int measuredHeight;
        int[] iArr2 = this.mTempMargins;
        boolean zM5752b = C1703m0.m5752b(this);
        int i16 = !zM5752b ? 1 : 0;
        if (shouldLayout(this.mNavButtonView)) {
            measureChildConstrained(this.mNavButtonView, i14, 0, i15, 0, this.mMaxButtonHeight);
            measuredWidth = this.mNavButtonView.getMeasuredWidth() + getHorizontalMargins(this.mNavButtonView);
            iMax = Math.max(0, this.mNavButtonView.getMeasuredHeight() + getVerticalMargins(this.mNavButtonView));
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.mNavButtonView.getMeasuredState());
        } else {
            measuredWidth = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (shouldLayout(this.mCollapseButtonView)) {
            measureChildConstrained(this.mCollapseButtonView, i14, 0, i15, 0, this.mMaxButtonHeight);
            measuredWidth = this.mCollapseButtonView.getMeasuredWidth() + getHorizontalMargins(this.mCollapseButtonView);
            iMax = Math.max(iMax, this.mCollapseButtonView.getMeasuredHeight() + getVerticalMargins(this.mCollapseButtonView));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mCollapseButtonView.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, measuredWidth);
        iArr2[zM5752b ? 1 : 0] = Math.max(0, currentContentInsetStart - measuredWidth);
        if (shouldLayout(this.mMenuView)) {
            measureChildConstrained(this.mMenuView, i14, iMax3, i15, 0, this.mMaxButtonHeight);
            measuredWidth2 = this.mMenuView.getMeasuredWidth() + getHorizontalMargins(this.mMenuView);
            iMax = Math.max(iMax, this.mMenuView.getMeasuredHeight() + getVerticalMargins(this.mMenuView));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mMenuView.getMeasuredState());
        } else {
            measuredWidth2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax4 = iMax3 + Math.max(currentContentInsetEnd, measuredWidth2);
        iArr2[i16] = Math.max(0, currentContentInsetEnd - measuredWidth2);
        if (shouldLayout(this.mExpandedActionView)) {
            iArr = iArr2;
            iMax4 += measureChildCollapseMargins(this.mExpandedActionView, i14, iMax4, i15, 0, iArr);
            iMax = Math.max(iMax, this.mExpandedActionView.getMeasuredHeight() + getVerticalMargins(this.mExpandedActionView));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mExpandedActionView.getMeasuredState());
        } else {
            iArr = iArr2;
        }
        if (shouldLayout(this.mLogoView)) {
            iMax4 += measureChildCollapseMargins(this.mLogoView, i14, iMax4, i15, 0, iArr);
            iMax = Math.max(iMax, this.mLogoView.getMeasuredHeight() + getVerticalMargins(this.mLogoView));
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.mLogoView.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i17 = 0; i17 < childCount; i17++) {
            View childAt = getChildAt(i17);
            if (((C1675g) childAt.getLayoutParams()).f8237b == 0 && shouldLayout(childAt)) {
                iMax4 += measureChildCollapseMargins(childAt, i14, iMax4, i15, 0, iArr);
                int iMax5 = Math.max(iMax, childAt.getMeasuredHeight() + getVerticalMargins(childAt));
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax5;
            } else {
                iMax4 = iMax4;
            }
        }
        int i18 = iMax4;
        int i19 = this.mTitleMarginTop + this.mTitleMarginBottom;
        int i24 = this.mTitleMarginStart + this.mTitleMarginEnd;
        if (shouldLayout(this.mTitleTextView)) {
            measureChildCollapseMargins(this.mTitleTextView, i14, i18 + i24, i15, i19, iArr);
            int measuredWidth3 = this.mTitleTextView.getMeasuredWidth() + getHorizontalMargins(this.mTitleTextView);
            int measuredHeight2 = this.mTitleTextView.getMeasuredHeight() + getVerticalMargins(this.mTitleTextView);
            iMax2 = measuredWidth3;
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.mTitleTextView.getMeasuredState());
            measuredHeight = measuredHeight2;
        } else {
            iMax2 = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            measuredHeight = 0;
        }
        if (shouldLayout(this.mSubtitleTextView)) {
            iMax2 = Math.max(iMax2, measureChildCollapseMargins(this.mSubtitleTextView, i14, i18 + i24, i15, i19 + measuredHeight, iArr));
            measuredHeight += this.mSubtitleTextView.getMeasuredHeight() + getVerticalMargins(this.mSubtitleTextView);
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.mSubtitleTextView.getMeasuredState());
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(i18 + iMax2 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i14, (-16777216) & iCombineMeasuredStates2), shouldCollapse() ? 0 : View.resolveSizeAndState(Math.max(Math.max(iMax, measuredHeight) + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i15, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m16870a());
        ActionMenuView actionMenuView = this.mMenuView;
        C1594e c1594eM5402L = actionMenuView != null ? actionMenuView.m5402L() : null;
        int i14 = savedState.f8228f;
        if (i14 != 0 && this.mExpandedMenuPresenter != null && c1594eM5402L != null && (menuItemFindItem = c1594eM5402L.findItem(i14)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f8229g) {
            postShowOverflowMenu();
        }
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i14) {
        super.onRtlPropertiesChanged(i14);
        ensureContentInsets();
        this.mContentInsets.m5906f(i14 == 1);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        C1596g c1596g;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        C1674f c1674f = this.mExpandedMenuPresenter;
        if (c1674f != null && (c1596g = c1674f.f8235e) != null) {
            savedState.f8228f = c1596g.getItemId();
        }
        savedState.f8229g = isOverflowMenuShowing();
        return savedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.mEatingTouch = false;
        }
        if (!this.mEatingTouch) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.mEatingTouch = true;
            }
        }
        if (actionMasked == 1 || actionMasked == 3) {
            this.mEatingTouch = false;
        }
        return true;
    }

    public void removeChildrenForExpandedActionView() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = getChildAt(childCount);
            if (((C1675g) childAt.getLayoutParams()).f8237b != 2 && childAt != this.mMenuView) {
                removeViewAt(childCount);
                this.mHiddenViews.add(childAt);
            }
        }
    }

    @Override // p423m3.InterfaceC46103x
    public void removeMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0) {
        this.mMenuHostHelper.m144922j(interfaceC46022c0);
    }

    public void setBackInvokedCallbackEnabled(boolean z14) {
        if (this.mBackInvokedCallbackEnabled != z14) {
            this.mBackInvokedCallbackEnabled = z14;
            updateBackInvokedCallbackState();
        }
    }

    public void setCollapseContentDescription(int i14) {
        setCollapseContentDescription(i14 != 0 ? getContext().getText(i14) : null);
    }

    public void setCollapseIcon(int i14) {
        setCollapseIcon(C31123a.m92802b(getContext(), i14));
    }

    public void setCollapsible(boolean z14) {
        this.mCollapsible = z14;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i14) {
        if (i14 < 0) {
            i14 = Integer.MIN_VALUE;
        }
        if (i14 != this.mContentInsetEndWithActions) {
            this.mContentInsetEndWithActions = i14;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i14) {
        if (i14 < 0) {
            i14 = Integer.MIN_VALUE;
        }
        if (i14 != this.mContentInsetStartWithNavigation) {
            this.mContentInsetStartWithNavigation = i14;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetsAbsolute(int i14, int i15) {
        ensureContentInsets();
        this.mContentInsets.m5905e(i14, i15);
    }

    public void setContentInsetsRelative(int i14, int i15) {
        ensureContentInsets();
        this.mContentInsets.m5907g(i14, i15);
    }

    public void setLogo(int i14) {
        setLogo(C31123a.m92802b(getContext(), i14));
    }

    public void setLogoDescription(int i14) {
        setLogoDescription(getContext().getText(i14));
    }

    public void setMenu(C1594e c1594e, ActionMenuPresenter actionMenuPresenter) {
        if (c1594e == null && this.mMenuView == null) {
            return;
        }
        ensureMenuView();
        C1594e c1594eM5402L = this.mMenuView.m5402L();
        if (c1594eM5402L == c1594e) {
            return;
        }
        if (c1594eM5402L != null) {
            c1594eM5402L.m5240P(this.mOuterActionMenuPresenter);
            c1594eM5402L.m5240P(this.mExpandedMenuPresenter);
        }
        if (this.mExpandedMenuPresenter == null) {
            this.mExpandedMenuPresenter = new C1674f();
        }
        actionMenuPresenter.m5381G(true);
        if (c1594e != null) {
            c1594e.m5255c(actionMenuPresenter, this.mPopupContext);
            c1594e.m5255c(this.mExpandedMenuPresenter, this.mPopupContext);
        } else {
            actionMenuPresenter.mo5183h(this.mPopupContext, null);
            this.mExpandedMenuPresenter.mo5183h(this.mPopupContext, null);
            actionMenuPresenter.mo5181e(true);
            this.mExpandedMenuPresenter.mo5181e(true);
        }
        this.mMenuView.setPopupTheme(this.mPopupTheme);
        this.mMenuView.setPresenter(actionMenuPresenter);
        this.mOuterActionMenuPresenter = actionMenuPresenter;
        updateBackInvokedCallbackState();
    }

    public void setMenuCallbacks(InterfaceC1598i.a aVar, C1594e.a aVar2) {
        this.mActionMenuPresenterCallback = aVar;
        this.mMenuBuilderCallback = aVar2;
        ActionMenuView actionMenuView = this.mMenuView;
        if (actionMenuView != null) {
            actionMenuView.m5403M(aVar, aVar2);
        }
    }

    public void setNavigationContentDescription(int i14) {
        setNavigationContentDescription(i14 != 0 ? getContext().getText(i14) : null);
    }

    public void setNavigationIcon(int i14) {
        setNavigationIcon(C31123a.m92802b(getContext(), i14));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        ensureNavButtonView();
        this.mNavButtonView.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(InterfaceC1676h interfaceC1676h) {
        this.mOnMenuItemClickListener = interfaceC1676h;
    }

    public void setOverflowIcon(Drawable drawable) {
        ensureMenu();
        this.mMenuView.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i14) {
        if (this.mPopupTheme != i14) {
            this.mPopupTheme = i14;
            if (i14 == 0) {
                this.mPopupContext = getContext();
            } else {
                this.mPopupContext = new ContextThemeWrapper(getContext(), i14);
            }
        }
    }

    public void setSubtitle(int i14) {
        setSubtitle(getContext().getText(i14));
    }

    public void setSubtitleTextAppearance(Context context, int i14) {
        this.mSubtitleTextAppearance = i14;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i14);
        }
    }

    public void setSubtitleTextColor(int i14) {
        setSubtitleTextColor(ColorStateList.valueOf(i14));
    }

    public void setTitle(int i14) {
        setTitle(getContext().getText(i14));
    }

    public void setTitleMargin(int i14, int i15, int i16, int i17) {
        this.mTitleMarginStart = i14;
        this.mTitleMarginTop = i15;
        this.mTitleMarginEnd = i16;
        this.mTitleMarginBottom = i17;
        requestLayout();
    }

    public void setTitleMarginBottom(int i14) {
        this.mTitleMarginBottom = i14;
        requestLayout();
    }

    public void setTitleMarginEnd(int i14) {
        this.mTitleMarginEnd = i14;
        requestLayout();
    }

    public void setTitleMarginStart(int i14) {
        this.mTitleMarginStart = i14;
        requestLayout();
    }

    public void setTitleMarginTop(int i14) {
        this.mTitleMarginTop = i14;
        requestLayout();
    }

    public void setTitleTextAppearance(Context context, int i14) {
        this.mTitleTextAppearance = i14;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextAppearance(context, i14);
        }
    }

    public void setTitleTextColor(int i14) {
        setTitleTextColor(ColorStateList.valueOf(i14));
    }

    public boolean showOverflowMenu() {
        ActionMenuView actionMenuView = this.mMenuView;
        return actionMenuView != null && actionMenuView.m5404N();
    }

    public void updateBackInvokedCallbackState() {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherM5581a = C1673e.m5581a(this);
            boolean z14 = hasExpandedActionView() && onBackInvokedDispatcherM5581a != null && isAttachedToWindow() && this.mBackInvokedCallbackEnabled;
            if (z14 && this.mBackInvokedDispatcher == null) {
                if (this.mBackInvokedCallback == null) {
                    this.mBackInvokedCallback = C1673e.m5582b(new Runnable() { // from class: androidx.appcompat.widget.g0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f8295d.collapseActionView();
                        }
                    });
                }
                C1673e.m5583c(onBackInvokedDispatcherM5581a, this.mBackInvokedCallback);
                this.mBackInvokedDispatcher = onBackInvokedDispatcherM5581a;
                return;
            }
            if (z14 || (onBackInvokedDispatcher = this.mBackInvokedDispatcher) == null) {
                return;
            }
            C1673e.m5584d(onBackInvokedDispatcher, this.mBackInvokedCallback);
            this.mBackInvokedDispatcher = null;
        }
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$g */
    public static class C1675g extends AbstractC1559a.a {

        /* renamed from: b */
        public int f8237b;

        public C1675g(@NonNull Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f8237b = 0;
        }

        /* renamed from: a */
        public void m5585a(ViewGroup.MarginLayoutParams marginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
        }

        public C1675g(int i14, int i15) {
            super(i14, i15);
            this.f8237b = 0;
            this.f7543a = 8388627;
        }

        public C1675g(int i14, int i15, int i16) {
            super(i14, i15);
            this.f8237b = 0;
            this.f7543a = i16;
        }

        public C1675g(C1675g c1675g) {
            super((AbstractC1559a.a) c1675g);
            this.f8237b = 0;
            this.f8237b = c1675g.f8237b;
        }

        public C1675g(AbstractC1559a.a aVar) {
            super(aVar);
            this.f8237b = 0;
        }

        public C1675g(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f8237b = 0;
            m5585a(marginLayoutParams);
        }

        public C1675g(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f8237b = 0;
        }
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.toolbarStyle);
    }

    public void addMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0, @NonNull InterfaceC4149x interfaceC4149x) {
        this.mMenuHostHelper.m144916d(interfaceC46022c0, interfaceC4149x);
    }

    @Override // android.view.ViewGroup
    public C1675g generateDefaultLayoutParams() {
        return new C1675g(-2, -2);
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureCollapseButtonView();
        }
        ImageButton imageButton = this.mCollapseButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            ensureCollapseButtonView();
            this.mCollapseButtonView.setImageDrawable(drawable);
        } else {
            ImageButton imageButton = this.mCollapseButtonView;
            if (imageButton != null) {
                imageButton.setImageDrawable(this.mCollapseIcon);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            ensureLogoView();
            if (!isChildOrHidden(this.mLogoView)) {
                addSystemView(this.mLogoView, true);
            }
        } else {
            ImageView imageView = this.mLogoView;
            if (imageView != null && isChildOrHidden(imageView)) {
                removeView(this.mLogoView);
                this.mHiddenViews.remove(this.mLogoView);
            }
        }
        ImageView imageView2 = this.mLogoView;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureLogoView();
        }
        ImageView imageView = this.mLogoView;
        if (imageView != null) {
            imageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            ensureNavButtonView();
        }
        ImageButton imageButton = this.mNavButtonView;
        if (imageButton != null) {
            imageButton.setContentDescription(charSequence);
            C1699k0.m5742a(this.mNavButtonView, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            ensureNavButtonView();
            if (!isChildOrHidden(this.mNavButtonView)) {
                addSystemView(this.mNavButtonView, true);
            }
        } else {
            ImageButton imageButton = this.mNavButtonView;
            if (imageButton != null && isChildOrHidden(imageButton)) {
                removeView(this.mNavButtonView);
                this.mHiddenViews.remove(this.mNavButtonView);
            }
        }
        ImageButton imageButton2 = this.mNavButtonView;
        if (imageButton2 != null) {
            imageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mSubtitleTextView;
            if (textView != null && isChildOrHidden(textView)) {
                removeView(this.mSubtitleTextView);
                this.mHiddenViews.remove(this.mSubtitleTextView);
            }
        } else {
            if (this.mSubtitleTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.mSubtitleTextView = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.mSubtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i14 = this.mSubtitleTextAppearance;
                if (i14 != 0) {
                    this.mSubtitleTextView.setTextAppearance(context, i14);
                }
                ColorStateList colorStateList = this.mSubtitleTextColor;
                if (colorStateList != null) {
                    this.mSubtitleTextView.setTextColor(colorStateList);
                }
            }
            if (!isChildOrHidden(this.mSubtitleTextView)) {
                addSystemView(this.mSubtitleTextView, true);
            }
        }
        TextView textView2 = this.mSubtitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.mSubtitleText = charSequence;
    }

    public void setSubtitleTextColor(@NonNull ColorStateList colorStateList) {
        this.mSubtitleTextColor = colorStateList;
        TextView textView = this.mSubtitleTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            TextView textView = this.mTitleTextView;
            if (textView != null && isChildOrHidden(textView)) {
                removeView(this.mTitleTextView);
                this.mHiddenViews.remove(this.mTitleTextView);
            }
        } else {
            if (this.mTitleTextView == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView = new AppCompatTextView(context);
                this.mTitleTextView = appCompatTextView;
                appCompatTextView.setSingleLine();
                this.mTitleTextView.setEllipsize(TextUtils.TruncateAt.END);
                int i14 = this.mTitleTextAppearance;
                if (i14 != 0) {
                    this.mTitleTextView.setTextAppearance(context, i14);
                }
                ColorStateList colorStateList = this.mTitleTextColor;
                if (colorStateList != null) {
                    this.mTitleTextView.setTextColor(colorStateList);
                }
            }
            if (!isChildOrHidden(this.mTitleTextView)) {
                addSystemView(this.mTitleTextView, true);
            }
        }
        TextView textView2 = this.mTitleTextView;
        if (textView2 != null) {
            textView2.setText(charSequence);
        }
        this.mTitleText = charSequence;
    }

    public void setTitleTextColor(@NonNull ColorStateList colorStateList) {
        this.mTitleTextColor = colorStateList;
        TextView textView = this.mTitleTextView;
        if (textView != null) {
            textView.setTextColor(colorStateList);
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1668a();

        /* renamed from: f */
        public int f8228f;

        /* renamed from: g */
        public boolean f8229g;

        /* renamed from: androidx.appcompat.widget.Toolbar$SavedState$a */
        public class C1668a implements Parcelable.ClassLoaderCreator<SavedState> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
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

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f8228f = parcel.readInt();
            this.f8229g = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeInt(this.f8228f);
            parcel.writeInt(this.f8229g ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public Toolbar(@NonNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.mGravity = 8388627;
        this.mTempViews = new ArrayList<>();
        this.mHiddenViews = new ArrayList<>();
        this.mTempMargins = new int[2];
        this.mMenuHostHelper = new C46014a0(new Runnable() { // from class: androidx.appcompat.widget.h0
            @Override // java.lang.Runnable
            public final void run() {
                this.f8301d.invalidateMenu();
            }
        });
        this.mProvidedMenuItems = new ArrayList<>();
        this.mMenuViewItemClickListener = new C1669a();
        this.mShowOverflowMenuRunnable = new RunnableC1670b();
        C1689f0 c1689f0M5657v = C1689f0.m5657v(getContext(), attributeSet, C1533R.styleable.Toolbar, i14, 0);
        C46023c1.m145017l0(this, context, C1533R.styleable.Toolbar, attributeSet, c1689f0M5657v.m5675r(), i14, 0);
        this.mTitleTextAppearance = c1689f0M5657v.m5671n(C1533R.styleable.Toolbar_titleTextAppearance, 0);
        this.mSubtitleTextAppearance = c1689f0M5657v.m5671n(C1533R.styleable.Toolbar_subtitleTextAppearance, 0);
        this.mGravity = c1689f0M5657v.m5669l(C1533R.styleable.Toolbar_android_gravity, this.mGravity);
        this.mButtonGravity = c1689f0M5657v.m5669l(C1533R.styleable.Toolbar_buttonGravity, 48);
        int iM5662e = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_titleMargin, 0);
        iM5662e = c1689f0M5657v.m5676s(C1533R.styleable.Toolbar_titleMargins) ? c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_titleMargins, iM5662e) : iM5662e;
        this.mTitleMarginBottom = iM5662e;
        this.mTitleMarginTop = iM5662e;
        this.mTitleMarginEnd = iM5662e;
        this.mTitleMarginStart = iM5662e;
        int iM5662e2 = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_titleMarginStart, -1);
        if (iM5662e2 >= 0) {
            this.mTitleMarginStart = iM5662e2;
        }
        int iM5662e3 = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_titleMarginEnd, -1);
        if (iM5662e3 >= 0) {
            this.mTitleMarginEnd = iM5662e3;
        }
        int iM5662e4 = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_titleMarginTop, -1);
        if (iM5662e4 >= 0) {
            this.mTitleMarginTop = iM5662e4;
        }
        int iM5662e5 = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_titleMarginBottom, -1);
        if (iM5662e5 >= 0) {
            this.mTitleMarginBottom = iM5662e5;
        }
        this.mMaxButtonHeight = c1689f0M5657v.m5663f(C1533R.styleable.Toolbar_maxButtonHeight, -1);
        int iM5662e6 = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_contentInsetStart, Integer.MIN_VALUE);
        int iM5662e7 = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_contentInsetEnd, Integer.MIN_VALUE);
        int iM5663f = c1689f0M5657v.m5663f(C1533R.styleable.Toolbar_contentInsetLeft, 0);
        int iM5663f2 = c1689f0M5657v.m5663f(C1533R.styleable.Toolbar_contentInsetRight, 0);
        ensureContentInsets();
        this.mContentInsets.m5905e(iM5663f, iM5663f2);
        if (iM5662e6 != Integer.MIN_VALUE || iM5662e7 != Integer.MIN_VALUE) {
            this.mContentInsets.m5907g(iM5662e6, iM5662e7);
        }
        this.mContentInsetStartWithNavigation = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_contentInsetStartWithNavigation, Integer.MIN_VALUE);
        this.mContentInsetEndWithActions = c1689f0M5657v.m5662e(C1533R.styleable.Toolbar_contentInsetEndWithActions, Integer.MIN_VALUE);
        this.mCollapseIcon = c1689f0M5657v.m5664g(C1533R.styleable.Toolbar_collapseIcon);
        this.mCollapseDescription = c1689f0M5657v.m5673p(C1533R.styleable.Toolbar_collapseContentDescription);
        CharSequence charSequenceM5673p = c1689f0M5657v.m5673p(C1533R.styleable.Toolbar_title);
        if (!TextUtils.isEmpty(charSequenceM5673p)) {
            setTitle(charSequenceM5673p);
        }
        CharSequence charSequenceM5673p2 = c1689f0M5657v.m5673p(C1533R.styleable.Toolbar_subtitle);
        if (!TextUtils.isEmpty(charSequenceM5673p2)) {
            setSubtitle(charSequenceM5673p2);
        }
        this.mPopupContext = getContext();
        setPopupTheme(c1689f0M5657v.m5671n(C1533R.styleable.Toolbar_popupTheme, 0));
        Drawable drawableM5664g = c1689f0M5657v.m5664g(C1533R.styleable.Toolbar_navigationIcon);
        if (drawableM5664g != null) {
            setNavigationIcon(drawableM5664g);
        }
        CharSequence charSequenceM5673p3 = c1689f0M5657v.m5673p(C1533R.styleable.Toolbar_navigationContentDescription);
        if (!TextUtils.isEmpty(charSequenceM5673p3)) {
            setNavigationContentDescription(charSequenceM5673p3);
        }
        Drawable drawableM5664g2 = c1689f0M5657v.m5664g(C1533R.styleable.Toolbar_logo);
        if (drawableM5664g2 != null) {
            setLogo(drawableM5664g2);
        }
        CharSequence charSequenceM5673p4 = c1689f0M5657v.m5673p(C1533R.styleable.Toolbar_logoDescription);
        if (!TextUtils.isEmpty(charSequenceM5673p4)) {
            setLogoDescription(charSequenceM5673p4);
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.Toolbar_titleTextColor)) {
            setTitleTextColor(c1689f0M5657v.m5660c(C1533R.styleable.Toolbar_titleTextColor));
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.Toolbar_subtitleTextColor)) {
            setSubtitleTextColor(c1689f0M5657v.m5660c(C1533R.styleable.Toolbar_subtitleTextColor));
        }
        if (c1689f0M5657v.m5676s(C1533R.styleable.Toolbar_menu)) {
            inflateMenu(c1689f0M5657v.m5671n(C1533R.styleable.Toolbar_menu, 0));
        }
        c1689f0M5657v.m5678x();
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(@NonNull InterfaceC46022c0 interfaceC46022c0, @NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.b bVar) {
        this.mMenuHostHelper.m144917e(interfaceC46022c0, interfaceC4149x, bVar);
    }

    @Override // android.view.ViewGroup
    public C1675g generateLayoutParams(AttributeSet attributeSet) {
        return new C1675g(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    public C1675g generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof C1675g) {
            return new C1675g((C1675g) layoutParams);
        }
        if (layoutParams instanceof AbstractC1559a.a) {
            return new C1675g((AbstractC1559a.a) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new C1675g((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new C1675g(layoutParams);
    }

    /* renamed from: androidx.appcompat.widget.Toolbar$f */
    public class C1674f implements InterfaceC1598i {

        /* renamed from: d */
        public C1594e f8234d;

        /* renamed from: e */
        public C1596g f8235e;

        public C1674f() {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i
        /* renamed from: d */
        public boolean mo5180d(C1594e c1594e, C1596g c1596g) {
            Toolbar.this.ensureCollapseButtonView();
            ViewParent parent = Toolbar.this.mCollapseButtonView.getParent();
            Toolbar toolbar = Toolbar.this;
            if (parent != toolbar) {
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(toolbar.mCollapseButtonView);
                }
                Toolbar toolbar2 = Toolbar.this;
                toolbar2.addView(toolbar2.mCollapseButtonView);
            }
            Toolbar.this.mExpandedActionView = c1596g.getActionView();
            this.f8235e = c1596g;
            ViewParent parent2 = Toolbar.this.mExpandedActionView.getParent();
            Toolbar toolbar3 = Toolbar.this;
            if (parent2 != toolbar3) {
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(toolbar3.mExpandedActionView);
                }
                C1675g c1675gGenerateDefaultLayoutParams = Toolbar.this.generateDefaultLayoutParams();
                Toolbar toolbar4 = Toolbar.this;
                c1675gGenerateDefaultLayoutParams.f7543a = (toolbar4.mButtonGravity & 112) | 8388611;
                c1675gGenerateDefaultLayoutParams.f8237b = 2;
                toolbar4.mExpandedActionView.setLayoutParams(c1675gGenerateDefaultLayoutParams);
                Toolbar toolbar5 = Toolbar.this;
                toolbar5.addView(toolbar5.mExpandedActionView);
            }
            Toolbar.this.removeChildrenForExpandedActionView();
            Toolbar.this.requestLayout();
            c1596g.m5302r(true);
            KeyEvent.Callback callback = Toolbar.this.mExpandedActionView;
            if (callback instanceof InterfaceC35846c) {
                ((InterfaceC35846c) callback).onActionViewExpanded();
            }
            Toolbar.this.updateBackInvokedCallbackState();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i
        /* renamed from: e */
        public void mo5181e(boolean z14) {
            if (this.f8235e != null) {
                C1594e c1594e = this.f8234d;
                if (c1594e != null) {
                    int size = c1594e.size();
                    for (int i14 = 0; i14 < size; i14++) {
                        if (this.f8234d.getItem(i14) == this.f8235e) {
                            return;
                        }
                    }
                }
                mo5182g(this.f8234d, this.f8235e);
            }
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i
        /* renamed from: f */
        public boolean mo5201f() {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i
        /* renamed from: g */
        public boolean mo5182g(C1594e c1594e, C1596g c1596g) {
            KeyEvent.Callback callback = Toolbar.this.mExpandedActionView;
            if (callback instanceof InterfaceC35846c) {
                ((InterfaceC35846c) callback).onActionViewCollapsed();
            }
            Toolbar toolbar = Toolbar.this;
            toolbar.removeView(toolbar.mExpandedActionView);
            Toolbar toolbar2 = Toolbar.this;
            toolbar2.removeView(toolbar2.mCollapseButtonView);
            Toolbar toolbar3 = Toolbar.this;
            toolbar3.mExpandedActionView = null;
            toolbar3.addChildrenForExpandedActionView();
            this.f8235e = null;
            Toolbar.this.requestLayout();
            c1596g.m5302r(false);
            Toolbar.this.updateBackInvokedCallbackState();
            return true;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i
        /* renamed from: h */
        public void mo5183h(Context context, C1594e c1594e) {
            C1596g c1596g;
            C1594e c1594e2 = this.f8234d;
            if (c1594e2 != null && (c1596g = this.f8235e) != null) {
                c1594e2.mo5261f(c1596g);
            }
            this.f8234d = c1594e;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i
        /* renamed from: j */
        public boolean mo5185j(SubMenuC1601l subMenuC1601l) {
            return false;
        }

        @Override // androidx.appcompat.view.menu.InterfaceC1598i
        /* renamed from: b */
        public void mo5178b(C1594e c1594e, boolean z14) {
        }
    }
}
