package androidx.appcompat.widget;

import android.R;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.DataSetObserver;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.ThemedSpinnerAdapter;
import androidx.annotation.NonNull;
import androidx.appcompat.C1533R;
import androidx.appcompat.app.DialogInterfaceC1561c;
import p273h.C31123a;
import p365k.InterfaceC38512e;
import p397l3.C42821d;

/* loaded from: classes.dex */
public class AppCompatSpinner extends Spinner {

    @SuppressLint({"ResourceType"})
    private static final int[] ATTRS_ANDROID_SPINNERMODE = {R.attr.spinnerMode};
    private static final int MAX_ITEMS_MEASURED = 15;
    private static final int MODE_DIALOG = 0;
    private static final int MODE_DROPDOWN = 1;
    private static final int MODE_THEME = -1;
    private static final String TAG = "AppCompatSpinner";
    private final C1678a mBackgroundTintHelper;
    int mDropDownWidth;
    private AbstractViewOnTouchListenerC1711t mForwardingListener;
    private InterfaceC1631g mPopup;
    private final Context mPopupContext;
    private final boolean mPopupSet;
    private SpinnerAdapter mTempAdapter;
    final Rect mTempRect;

    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new C1624a();

        /* renamed from: d */
        public boolean f8010d;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$SavedState$a */
        public class C1624a implements Parcelable.Creator<SavedState> {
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

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            super.writeToParcel(parcel, i14);
            parcel.writeByte(this.f8010d ? (byte) 1 : (byte) 0);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.f8010d = parcel.readByte() != 0;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$a */
    public class C1625a extends AbstractViewOnTouchListenerC1711t {

        /* renamed from: m */
        public final /* synthetic */ C1630f f8011m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1625a(View view, C1630f c1630f) {
            super(view);
            this.f8011m = c1630f;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t
        /* renamed from: b */
        public InterfaceC38512e mo5155b() {
            return this.f8011m;
        }

        @Override // androidx.appcompat.widget.AbstractViewOnTouchListenerC1711t
        /* renamed from: c */
        public boolean mo5156c() {
            if (AppCompatSpinner.this.getInternalPopup().mo5421c()) {
                return true;
            }
            AppCompatSpinner.this.showPopup();
            return true;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$b */
    public class ViewTreeObserverOnGlobalLayoutListenerC1626b implements ViewTreeObserver.OnGlobalLayoutListener {
        public ViewTreeObserverOnGlobalLayoutListenerC1626b() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (!AppCompatSpinner.this.getInternalPopup().mo5421c()) {
                AppCompatSpinner.this.showPopup();
            }
            ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$c */
    public static final class C1627c {
        /* renamed from: a */
        public static void m5419a(@NonNull ThemedSpinnerAdapter themedSpinnerAdapter, Resources.Theme theme) {
            if (C42821d.m135045a(themedSpinnerAdapter.getDropDownViewTheme(), theme)) {
                return;
            }
            themedSpinnerAdapter.setDropDownViewTheme(theme);
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$d */
    public class DialogInterfaceOnClickListenerC1628d implements InterfaceC1631g, DialogInterface.OnClickListener {

        /* renamed from: d */
        public DialogInterfaceC1561c f8014d;

        /* renamed from: e */
        public ListAdapter f8015e;

        /* renamed from: f */
        public CharSequence f8016f;

        public DialogInterfaceOnClickListenerC1628d() {
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: b */
        public void mo5420b(Drawable drawable) {
            Log.e(AppCompatSpinner.TAG, "Cannot set popup background for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: c */
        public boolean mo5421c() {
            DialogInterfaceC1561c dialogInterfaceC1561c = this.f8014d;
            if (dialogInterfaceC1561c != null) {
                return dialogInterfaceC1561c.isShowing();
            }
            return false;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        public void dismiss() {
            DialogInterfaceC1561c dialogInterfaceC1561c = this.f8014d;
            if (dialogInterfaceC1561c != null) {
                dialogInterfaceC1561c.dismiss();
                this.f8014d = null;
            }
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: e */
        public Drawable mo5422e() {
            return null;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: f */
        public void mo5423f(int i14) {
            Log.e(AppCompatSpinner.TAG, "Cannot set vertical offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: g */
        public void mo5424g(int i14) {
            Log.e(AppCompatSpinner.TAG, "Cannot set horizontal (original) offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: h */
        public void mo5425h(int i14, int i15) {
            if (this.f8015e == null) {
                return;
            }
            DialogInterfaceC1561c.a aVar = new DialogInterfaceC1561c.a(AppCompatSpinner.this.getPopupContext());
            CharSequence charSequence = this.f8016f;
            if (charSequence != null) {
                aVar.setTitle(charSequence);
            }
            DialogInterfaceC1561c dialogInterfaceC1561cCreate = aVar.setSingleChoiceItems(this.f8015e, AppCompatSpinner.this.getSelectedItemPosition(), this).create();
            this.f8014d = dialogInterfaceC1561cCreate;
            ListView listViewM5033c = dialogInterfaceC1561cCreate.m5033c();
            listViewM5033c.setTextDirection(i14);
            listViewM5033c.setTextAlignment(i15);
            this.f8014d.show();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: i */
        public int mo5426i() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: l */
        public int mo5427l() {
            return 0;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: m */
        public void mo5428m(int i14) {
            Log.e(AppCompatSpinner.TAG, "Cannot set horizontal offset for MODE_DIALOG, ignoring");
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: n */
        public CharSequence mo5429n() {
            return this.f8016f;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: o */
        public void mo5430o(CharSequence charSequence) {
            this.f8016f = charSequence;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i14) {
            AppCompatSpinner.this.setSelection(i14);
            if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                AppCompatSpinner.this.performItemClick(null, i14, this.f8015e.getItemId(i14));
            }
            dismiss();
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: p */
        public void mo5431p(ListAdapter listAdapter) {
            this.f8015e = listAdapter;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$e */
    public static class C1629e implements ListAdapter, SpinnerAdapter {

        /* renamed from: d */
        public SpinnerAdapter f8018d;

        /* renamed from: e */
        public ListAdapter f8019e;

        public C1629e(SpinnerAdapter spinnerAdapter, Resources.Theme theme) {
            this.f8018d = spinnerAdapter;
            if (spinnerAdapter instanceof ListAdapter) {
                this.f8019e = (ListAdapter) spinnerAdapter;
            }
            if (theme != null) {
                if (spinnerAdapter instanceof ThemedSpinnerAdapter) {
                    C1627c.m5419a((ThemedSpinnerAdapter) spinnerAdapter, theme);
                } else if (spinnerAdapter instanceof InterfaceC1681b0) {
                    InterfaceC1681b0 interfaceC1681b0 = (InterfaceC1681b0) spinnerAdapter;
                    if (interfaceC1681b0.getDropDownViewTheme() == null) {
                        interfaceC1681b0.setDropDownViewTheme(theme);
                    }
                }
            }
        }

        @Override // android.widget.ListAdapter
        public boolean areAllItemsEnabled() {
            ListAdapter listAdapter = this.f8019e;
            if (listAdapter != null) {
                return listAdapter.areAllItemsEnabled();
            }
            return true;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            SpinnerAdapter spinnerAdapter = this.f8018d;
            if (spinnerAdapter == null) {
                return 0;
            }
            return spinnerAdapter.getCount();
        }

        @Override // android.widget.SpinnerAdapter
        public View getDropDownView(int i14, View view, ViewGroup viewGroup) {
            SpinnerAdapter spinnerAdapter = this.f8018d;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getDropDownView(i14, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i14) {
            SpinnerAdapter spinnerAdapter = this.f8018d;
            if (spinnerAdapter == null) {
                return null;
            }
            return spinnerAdapter.getItem(i14);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i14) {
            SpinnerAdapter spinnerAdapter = this.f8018d;
            if (spinnerAdapter == null) {
                return -1L;
            }
            return spinnerAdapter.getItemId(i14);
        }

        @Override // android.widget.Adapter
        public int getItemViewType(int i14) {
            return 0;
        }

        @Override // android.widget.Adapter
        public View getView(int i14, View view, ViewGroup viewGroup) {
            return getDropDownView(i14, view, viewGroup);
        }

        @Override // android.widget.Adapter
        public int getViewTypeCount() {
            return 1;
        }

        @Override // android.widget.Adapter
        public boolean hasStableIds() {
            SpinnerAdapter spinnerAdapter = this.f8018d;
            return spinnerAdapter != null && spinnerAdapter.hasStableIds();
        }

        @Override // android.widget.Adapter
        public boolean isEmpty() {
            return getCount() == 0;
        }

        @Override // android.widget.ListAdapter
        public boolean isEnabled(int i14) {
            ListAdapter listAdapter = this.f8019e;
            if (listAdapter != null) {
                return listAdapter.isEnabled(i14);
            }
            return true;
        }

        @Override // android.widget.Adapter
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f8018d;
            if (spinnerAdapter != null) {
                spinnerAdapter.registerDataSetObserver(dataSetObserver);
            }
        }

        @Override // android.widget.Adapter
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            SpinnerAdapter spinnerAdapter = this.f8018d;
            if (spinnerAdapter != null) {
                spinnerAdapter.unregisterDataSetObserver(dataSetObserver);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f */
    public class C1630f extends C1712u implements InterfaceC1631g {

        /* renamed from: J */
        public CharSequence f8020J;

        /* renamed from: K */
        public ListAdapter f8021K;

        /* renamed from: L */
        public final Rect f8022L;

        /* renamed from: M */
        public int f8023M;

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f$a */
        public class a implements AdapterView.OnItemClickListener {

            /* renamed from: d */
            public final /* synthetic */ AppCompatSpinner f8025d;

            public a(AppCompatSpinner appCompatSpinner) {
                this.f8025d = appCompatSpinner;
            }

            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i14, long j14) {
                AppCompatSpinner.this.setSelection(i14);
                if (AppCompatSpinner.this.getOnItemClickListener() != null) {
                    C1630f c1630f = C1630f.this;
                    AppCompatSpinner.this.performItemClick(view, i14, c1630f.f8021K.getItemId(i14));
                }
                C1630f.this.dismiss();
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f$b */
        public class b implements ViewTreeObserver.OnGlobalLayoutListener {
            public b() {
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                C1630f c1630f = C1630f.this;
                if (!c1630f.m5435V(AppCompatSpinner.this)) {
                    C1630f.this.dismiss();
                } else {
                    C1630f.this.m5433T();
                    C1630f.super.mo5199a();
                }
            }
        }

        /* renamed from: androidx.appcompat.widget.AppCompatSpinner$f$c */
        public class c implements PopupWindow.OnDismissListener {

            /* renamed from: d */
            public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener f8028d;

            public c(ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
                this.f8028d = onGlobalLayoutListener;
            }

            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                ViewTreeObserver viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.f8028d);
                }
            }
        }

        public C1630f(Context context, AttributeSet attributeSet, int i14) {
            super(context, attributeSet, i14);
            this.f8022L = new Rect();
            m5840D(AppCompatSpinner.this);
            m5846J(true);
            m5852P(0);
            m5848L(new a(AppCompatSpinner.this));
        }

        /* renamed from: T */
        public void m5433T() {
            int i14;
            Drawable drawableM5856e = m5856e();
            if (drawableM5856e != null) {
                drawableM5856e.getPadding(AppCompatSpinner.this.mTempRect);
                i14 = C1703m0.m5752b(AppCompatSpinner.this) ? AppCompatSpinner.this.mTempRect.right : -AppCompatSpinner.this.mTempRect.left;
            } else {
                Rect rect = AppCompatSpinner.this.mTempRect;
                rect.right = 0;
                rect.left = 0;
                i14 = 0;
            }
            int paddingLeft = AppCompatSpinner.this.getPaddingLeft();
            int paddingRight = AppCompatSpinner.this.getPaddingRight();
            int width = AppCompatSpinner.this.getWidth();
            AppCompatSpinner appCompatSpinner = AppCompatSpinner.this;
            int i15 = appCompatSpinner.mDropDownWidth;
            if (i15 == -2) {
                int iCompatMeasureContentWidth = appCompatSpinner.compatMeasureContentWidth((SpinnerAdapter) this.f8021K, m5856e());
                int i16 = AppCompatSpinner.this.getContext().getResources().getDisplayMetrics().widthPixels;
                Rect rect2 = AppCompatSpinner.this.mTempRect;
                int i17 = (i16 - rect2.left) - rect2.right;
                if (iCompatMeasureContentWidth > i17) {
                    iCompatMeasureContentWidth = i17;
                }
                m5842F(Math.max(iCompatMeasureContentWidth, (width - paddingLeft) - paddingRight));
            } else if (i15 == -1) {
                m5842F((width - paddingLeft) - paddingRight);
            } else {
                m5842F(i15);
            }
            m5860m(C1703m0.m5752b(AppCompatSpinner.this) ? i14 + (((width - paddingRight) - m5869z()) - m5434U()) : i14 + paddingLeft + m5434U());
        }

        /* renamed from: U */
        public int m5434U() {
            return this.f8023M;
        }

        /* renamed from: V */
        public boolean m5435V(View view) {
            return view.isAttachedToWindow() && view.getGlobalVisibleRect(this.f8022L);
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: g */
        public void mo5424g(int i14) {
            this.f8023M = i14;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: h */
        public void mo5425h(int i14, int i15) {
            ViewTreeObserver viewTreeObserver;
            boolean zMo5200c = mo5200c();
            m5433T();
            m5845I(2);
            super.mo5199a();
            ListView listViewMo5202k = mo5202k();
            listViewMo5202k.setChoiceMode(1);
            listViewMo5202k.setTextDirection(i14);
            listViewMo5202k.setTextAlignment(i15);
            m5853Q(AppCompatSpinner.this.getSelectedItemPosition());
            if (zMo5200c || (viewTreeObserver = AppCompatSpinner.this.getViewTreeObserver()) == null) {
                return;
            }
            b bVar = new b();
            viewTreeObserver.addOnGlobalLayoutListener(bVar);
            m5847K(new c(bVar));
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: n */
        public CharSequence mo5429n() {
            return this.f8020J;
        }

        @Override // androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: o */
        public void mo5430o(CharSequence charSequence) {
            this.f8020J = charSequence;
        }

        @Override // androidx.appcompat.widget.C1712u, androidx.appcompat.widget.AppCompatSpinner.InterfaceC1631g
        /* renamed from: p */
        public void mo5431p(ListAdapter listAdapter) {
            super.mo5431p(listAdapter);
            this.f8021K = listAdapter;
        }
    }

    /* renamed from: androidx.appcompat.widget.AppCompatSpinner$g */
    public interface InterfaceC1631g {
        /* renamed from: b */
        void mo5420b(Drawable drawable);

        /* renamed from: c */
        boolean mo5421c();

        void dismiss();

        /* renamed from: e */
        Drawable mo5422e();

        /* renamed from: f */
        void mo5423f(int i14);

        /* renamed from: g */
        void mo5424g(int i14);

        /* renamed from: h */
        void mo5425h(int i14, int i15);

        /* renamed from: i */
        int mo5426i();

        /* renamed from: l */
        int mo5427l();

        /* renamed from: m */
        void mo5428m(int i14);

        /* renamed from: n */
        CharSequence mo5429n();

        /* renamed from: o */
        void mo5430o(CharSequence charSequence);

        /* renamed from: p */
        void mo5431p(ListAdapter listAdapter);
    }

    public AppCompatSpinner(@NonNull Context context) {
        this(context, (AttributeSet) null);
    }

    public int compatMeasureContentWidth(SpinnerAdapter spinnerAdapter, Drawable drawable) {
        int i14 = 0;
        if (spinnerAdapter == null) {
            return 0;
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 0);
        int iMax = Math.max(0, getSelectedItemPosition());
        int iMin = Math.min(spinnerAdapter.getCount(), iMax + 15);
        View view = null;
        int iMax2 = 0;
        for (int iMax3 = Math.max(0, iMax - (15 - (iMin - iMax))); iMax3 < iMin; iMax3++) {
            int itemViewType = spinnerAdapter.getItemViewType(iMax3);
            if (itemViewType != i14) {
                view = null;
                i14 = itemViewType;
            }
            view = spinnerAdapter.getView(iMax3, view, this);
            if (view.getLayoutParams() == null) {
                view.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            }
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            iMax2 = Math.max(iMax2, view.getMeasuredWidth());
        }
        if (drawable == null) {
            return iMax2;
        }
        drawable.getPadding(this.mTempRect);
        Rect rect = this.mTempRect;
        return iMax2 + rect.left + rect.right;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5588b();
        }
    }

    @Override // android.widget.Spinner
    public int getDropDownHorizontalOffset() {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        return interfaceC1631g != null ? interfaceC1631g.mo5427l() : super.getDropDownHorizontalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownVerticalOffset() {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        return interfaceC1631g != null ? interfaceC1631g.mo5426i() : super.getDropDownVerticalOffset();
    }

    @Override // android.widget.Spinner
    public int getDropDownWidth() {
        return this.mPopup != null ? this.mDropDownWidth : super.getDropDownWidth();
    }

    public final InterfaceC1631g getInternalPopup() {
        return this.mPopup;
    }

    @Override // android.widget.Spinner
    public Drawable getPopupBackground() {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        return interfaceC1631g != null ? interfaceC1631g.mo5422e() : super.getPopupBackground();
    }

    @Override // android.widget.Spinner
    public Context getPopupContext() {
        return this.mPopupContext;
    }

    @Override // android.widget.Spinner
    public CharSequence getPrompt() {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        return interfaceC1631g != null ? interfaceC1631g.mo5429n() : super.getPrompt();
    }

    public ColorStateList getSupportBackgroundTintList() {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            return c1678a.m5589c();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            return c1678a.m5590d();
        }
        return null;
    }

    @Override // android.widget.Spinner, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC1631g interfaceC1631g = this.mPopup;
        if (interfaceC1631g == null || !interfaceC1631g.mo5421c()) {
            return;
        }
        this.mPopup.dismiss();
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onMeasure(int i14, int i15) {
        super.onMeasure(i14, i15);
        if (this.mPopup == null || View.MeasureSpec.getMode(i14) != Integer.MIN_VALUE) {
            return;
        }
        setMeasuredDimension(Math.min(Math.max(getMeasuredWidth(), compatMeasureContentWidth(getAdapter(), getBackground())), View.MeasureSpec.getSize(i14)), getMeasuredHeight());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        ViewTreeObserver viewTreeObserver;
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        if (!savedState.f8010d || (viewTreeObserver = getViewTreeObserver()) == null) {
            return;
        }
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC1626b());
    }

    @Override // android.widget.Spinner, android.widget.AbsSpinner, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        InterfaceC1631g interfaceC1631g = this.mPopup;
        savedState.f8010d = interfaceC1631g != null && interfaceC1631g.mo5421c();
        return savedState;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        AbstractViewOnTouchListenerC1711t abstractViewOnTouchListenerC1711t = this.mForwardingListener;
        if (abstractViewOnTouchListenerC1711t == null || !abstractViewOnTouchListenerC1711t.onTouch(this, motionEvent)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }

    @Override // android.widget.Spinner, android.view.View
    public boolean performClick() {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        if (interfaceC1631g == null) {
            return super.performClick();
        }
        if (interfaceC1631g.mo5421c()) {
            return true;
        }
        showPopup();
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5592f(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i14) {
        super.setBackgroundResource(i14);
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5593g(i14);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownHorizontalOffset(int i14) {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        if (interfaceC1631g == null) {
            super.setDropDownHorizontalOffset(i14);
        } else {
            interfaceC1631g.mo5424g(i14);
            this.mPopup.mo5428m(i14);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownVerticalOffset(int i14) {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        if (interfaceC1631g != null) {
            interfaceC1631g.mo5423f(i14);
        } else {
            super.setDropDownVerticalOffset(i14);
        }
    }

    @Override // android.widget.Spinner
    public void setDropDownWidth(int i14) {
        if (this.mPopup != null) {
            this.mDropDownWidth = i14;
        } else {
            super.setDropDownWidth(i14);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundDrawable(Drawable drawable) {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        if (interfaceC1631g != null) {
            interfaceC1631g.mo5420b(drawable);
        } else {
            super.setPopupBackgroundDrawable(drawable);
        }
    }

    @Override // android.widget.Spinner
    public void setPopupBackgroundResource(int i14) {
        setPopupBackgroundDrawable(C31123a.m92802b(getPopupContext(), i14));
    }

    @Override // android.widget.Spinner
    public void setPrompt(CharSequence charSequence) {
        InterfaceC1631g interfaceC1631g = this.mPopup;
        if (interfaceC1631g != null) {
            interfaceC1631g.mo5430o(charSequence);
        } else {
            super.setPrompt(charSequence);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5595i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        C1678a c1678a = this.mBackgroundTintHelper;
        if (c1678a != null) {
            c1678a.m5596j(mode);
        }
    }

    public void showPopup() {
        this.mPopup.mo5425h(getTextDirection(), getTextAlignment());
    }

    public AppCompatSpinner(@NonNull Context context, int i14) {
        this(context, null, C1533R.attr.spinnerStyle, i14);
    }

    @Override // android.widget.AdapterView
    public void setAdapter(SpinnerAdapter spinnerAdapter) {
        if (!this.mPopupSet) {
            this.mTempAdapter = spinnerAdapter;
            return;
        }
        super.setAdapter(spinnerAdapter);
        if (this.mPopup != null) {
            Context context = this.mPopupContext;
            if (context == null) {
                context = getContext();
            }
            this.mPopup.mo5431p(new C1629e(spinnerAdapter, context.getTheme()));
        }
    }

    public AppCompatSpinner(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C1533R.attr.spinnerStyle);
    }

    public AppCompatSpinner(@NonNull Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, -1);
    }

    public AppCompatSpinner(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        this(context, attributeSet, i14, i15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00db  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r6v0, types: [android.view.View, androidx.appcompat.widget.AppCompatSpinner] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AppCompatSpinner(@androidx.annotation.NonNull android.content.Context r7, android.util.AttributeSet r8, int r9, int r10, android.content.res.Resources.Theme r11) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.AppCompatSpinner.<init>(android.content.Context, android.util.AttributeSet, int, int, android.content.res.Resources$Theme):void");
    }
}
