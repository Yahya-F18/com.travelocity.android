package com.google.android.material.datepicker;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.google.android.material.C18818R;
import com.google.android.material.datepicker.CalendarConstraints;
import com.google.android.material.internal.C18966d;
import com.google.android.material.internal.C18977o;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import ol3.ViewOnTouchListenerC57926a;
import p273h.C31123a;
import p423m3.C46013a;
import p423m3.C46023c1;
import p423m3.C46032e2;
import p423m3.InterfaceC46050j0;
import p438n3.C53645j;
import vl3.C78027b;

/* compiled from: MaterialDatePicker.java */
/* renamed from: com.google.android.material.datepicker.j */
/* loaded from: classes10.dex */
public final class C18933j<S> extends DialogInterfaceOnCancelListenerC4017l {

    /* renamed from: D */
    public static final Object f62050D = "CONFIRM_BUTTON_TAG";

    /* renamed from: E */
    public static final Object f62051E = "CANCEL_BUTTON_TAG";

    /* renamed from: F */
    public static final Object f62052F = "TOGGLE_BUTTON_TAG";

    /* renamed from: A */
    public boolean f62053A;

    /* renamed from: B */
    public CharSequence f62054B;

    /* renamed from: C */
    public CharSequence f62055C;

    /* renamed from: d */
    public final LinkedHashSet<InterfaceC18934k<? super S>> f62056d = new LinkedHashSet<>();

    /* renamed from: e */
    public final LinkedHashSet<View.OnClickListener> f62057e = new LinkedHashSet<>();

    /* renamed from: f */
    public final LinkedHashSet<DialogInterface.OnCancelListener> f62058f = new LinkedHashSet<>();

    /* renamed from: g */
    public final LinkedHashSet<DialogInterface.OnDismissListener> f62059g = new LinkedHashSet<>();

    /* renamed from: h */
    public int f62060h;

    /* renamed from: i */
    public DateSelector<S> f62061i;

    /* renamed from: j */
    public AbstractC18939p<S> f62062j;

    /* renamed from: k */
    public CalendarConstraints f62063k;

    /* renamed from: l */
    public DayViewDecorator f62064l;

    /* renamed from: m */
    public C18932i<S> f62065m;

    /* renamed from: n */
    public int f62066n;

    /* renamed from: o */
    public CharSequence f62067o;

    /* renamed from: p */
    public boolean f62068p;

    /* renamed from: q */
    public int f62069q;

    /* renamed from: r */
    public int f62070r;

    /* renamed from: s */
    public CharSequence f62071s;

    /* renamed from: t */
    public int f62072t;

    /* renamed from: u */
    public CharSequence f62073u;

    /* renamed from: v */
    public TextView f62074v;

    /* renamed from: w */
    public TextView f62075w;

    /* renamed from: x */
    public CheckableImageButton f62076x;

    /* renamed from: y */
    public MaterialShapeDrawable f62077y;

    /* renamed from: z */
    public Button f62078z;

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: com.google.android.material.datepicker.j$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C18933j.this.f62056d.iterator();
            while (it.hasNext()) {
                ((InterfaceC18934k) it.next()).onPositiveButtonClick(C18933j.this.getSelection());
            }
            C18933j.this.dismiss();
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: com.google.android.material.datepicker.j$b */
    public class b extends C46013a {
        public b() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(@NonNull View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168193k0(C18933j.this.m50752p().mo50638l() + ", " + ((Object) c53645j.m168219y()));
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: com.google.android.material.datepicker.j$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = C18933j.this.f62057e.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            C18933j.this.dismiss();
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: com.google.android.material.datepicker.j$d */
    public class d implements InterfaceC46050j0 {

        /* renamed from: d */
        public final /* synthetic */ int f62082d;

        /* renamed from: e */
        public final /* synthetic */ View f62083e;

        /* renamed from: f */
        public final /* synthetic */ int f62084f;

        public d(int i14, View view, int i15) {
            this.f62082d = i14;
            this.f62083e = view;
            this.f62084f = i15;
        }

        @Override // p423m3.InterfaceC46050j0
        public C46032e2 onApplyWindowInsets(View view, C46032e2 c46032e2) {
            int i14 = c46032e2.m145178f(C46032e2.l.m145242i()).f38453b;
            if (this.f62082d >= 0) {
                this.f62083e.getLayoutParams().height = this.f62082d + i14;
                View view2 = this.f62083e;
                view2.setLayoutParams(view2.getLayoutParams());
            }
            View view3 = this.f62083e;
            view3.setPadding(view3.getPaddingLeft(), this.f62084f + i14, this.f62083e.getPaddingRight(), this.f62083e.getPaddingBottom());
            return c46032e2;
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: com.google.android.material.datepicker.j$e */
    public class e extends AbstractC18938o<S> {
        public e() {
        }

        @Override // com.google.android.material.datepicker.AbstractC18938o
        /* renamed from: a */
        public void mo50765a() {
            C18933j.this.f62078z.setEnabled(false);
        }

        @Override // com.google.android.material.datepicker.AbstractC18938o
        /* renamed from: b */
        public void mo50766b(S s14) {
            C18933j c18933j = C18933j.this;
            c18933j.m50757B(c18933j.m50762s());
            C18933j.this.f62078z.setEnabled(C18933j.this.m50752p().isSelectionComplete());
        }
    }

    /* compiled from: MaterialDatePicker.java */
    /* renamed from: com.google.android.material.datepicker.j$f */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C18933j.this.f62078z.setEnabled(C18933j.this.m50752p().isSelectionComplete());
            C18933j.this.f62076x.toggle();
            C18933j c18933j = C18933j.this;
            c18933j.m50759N(c18933j.f62076x);
            C18933j.this.startPickerFragment();
        }
    }

    public static boolean isNestedScrollable(@NonNull Context context) {
        return m50756y(context, C18818R.attr.nestedScrollable);
    }

    @NonNull
    /* renamed from: n */
    public static Drawable m50751n(Context context) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_checked}, C31123a.m92802b(context, C18818R.drawable.material_ic_calendar_black_24dp));
        stateListDrawable.addState(new int[0], C31123a.m92802b(context, C18818R.drawable.material_ic_edit_black_24dp));
        return stateListDrawable;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: p */
    public DateSelector<S> m50752p() {
        if (this.f62061i == null) {
            this.f62061i = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f62061i;
    }

    /* renamed from: q */
    public static CharSequence m50753q(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String[] strArrSplit = TextUtils.split(String.valueOf(charSequence), "\n");
        return strArrSplit.length > 1 ? strArrSplit[0] : charSequence;
    }

    /* renamed from: t */
    public static int m50754t(@NonNull Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(C18818R.dimen.mtrl_calendar_content_padding);
        int i14 = Month.m50660k().f61956g;
        return (dimensionPixelOffset * 2) + (resources.getDimensionPixelSize(C18818R.dimen.mtrl_calendar_day_width) * i14) + ((i14 - 1) * resources.getDimensionPixelOffset(C18818R.dimen.mtrl_calendar_month_horizontal_padding));
    }

    /* renamed from: v */
    public static boolean m50755v(@NonNull Context context) {
        return m50756y(context, R.attr.windowFullscreen);
    }

    /* renamed from: y */
    public static boolean m50756y(@NonNull Context context, int i14) throws Resources.NotFoundException {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C78027b.m245187d(context, C18818R.attr.materialCalendarStyle, C18932i.class.getCanonicalName()), new int[]{i14});
        boolean z14 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z14;
    }

    /* renamed from: B */
    public void m50757B(String str) {
        this.f62075w.setContentDescription(m50761r());
        this.f62075w.setText(str);
    }

    /* renamed from: F */
    public final void m50758F(boolean z14) {
        this.f62074v.setText((z14 && m50764w()) ? this.f62055C : this.f62054B);
    }

    /* renamed from: N */
    public final void m50759N(@NonNull CheckableImageButton checkableImageButton) {
        this.f62076x.setContentDescription(this.f62076x.isChecked() ? checkableImageButton.getContext().getString(C18818R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(C18818R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    public final S getSelection() {
        return m50752p().getSelection();
    }

    public final int getThemeResId(Context context) {
        int i14 = this.f62060h;
        return i14 != 0 ? i14 : m50752p().getDefaultThemeResId(context);
    }

    /* renamed from: o */
    public final void m50760o(Window window) {
        if (this.f62053A) {
            return;
        }
        View viewFindViewById = requireView().findViewById(C18818R.id.fullscreen_header);
        C18966d.m51068a(window, true, C18977o.m51120d(viewFindViewById), null);
        C46023c1.m144960C0(viewFindViewById, new d(viewFindViewById.getLayoutParams().height, viewFindViewById, viewFindViewById.getPaddingTop()));
        this.f62053A = true;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.f62058f.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f62060h = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f62061i = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f62063k = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f62064l = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f62066n = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f62067o = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f62069q = bundle.getInt("INPUT_MODE_KEY");
        this.f62070r = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f62071s = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f62072t = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f62073u = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence text = this.f62067o;
        if (text == null) {
            text = requireContext().getResources().getText(this.f62066n);
        }
        this.f62054B = text;
        this.f62055C = m50753q(text);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NonNull
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), getThemeResId(requireContext()));
        Context context = dialog.getContext();
        this.f62068p = m50755v(context);
        int iM245187d = C78027b.m245187d(context, C18818R.attr.colorSurface, C18933j.class.getCanonicalName());
        MaterialShapeDrawable materialShapeDrawable = new MaterialShapeDrawable(context, null, C18818R.attr.materialCalendarStyle, C18818R.style.Widget_MaterialComponents_MaterialCalendar);
        this.f62077y = materialShapeDrawable;
        materialShapeDrawable.m51275Q(context);
        this.f62077y.m51285b0(ColorStateList.valueOf(iM245187d));
        this.f62077y.m51284a0(C46023c1.m145034u(dialog.getWindow().getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public final View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.f62068p ? C18818R.layout.mtrl_picker_fullscreen : C18818R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        DayViewDecorator dayViewDecorator = this.f62064l;
        if (dayViewDecorator != null) {
            dayViewDecorator.m50652g(context);
        }
        if (this.f62068p) {
            viewInflate.findViewById(C18818R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(m50754t(context), -2));
        } else {
            viewInflate.findViewById(C18818R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(m50754t(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(C18818R.id.mtrl_picker_header_selection_text);
        this.f62075w = textView;
        C46023c1.m145025p0(textView, 1);
        this.f62076x = (CheckableImageButton) viewInflate.findViewById(C18818R.id.mtrl_picker_header_toggle);
        this.f62074v = (TextView) viewInflate.findViewById(C18818R.id.mtrl_picker_title_text);
        m50763u(context);
        this.f62078z = (Button) viewInflate.findViewById(C18818R.id.confirm_button);
        if (m50752p().isSelectionComplete()) {
            this.f62078z.setEnabled(true);
        } else {
            this.f62078z.setEnabled(false);
        }
        this.f62078z.setTag(f62050D);
        CharSequence charSequence = this.f62071s;
        if (charSequence != null) {
            this.f62078z.setText(charSequence);
        } else {
            int i14 = this.f62070r;
            if (i14 != 0) {
                this.f62078z.setText(i14);
            }
        }
        this.f62078z.setOnClickListener(new a());
        C46023c1.m145021n0(this.f62078z, new b());
        Button button = (Button) viewInflate.findViewById(C18818R.id.cancel_button);
        button.setTag(f62051E);
        CharSequence charSequence2 = this.f62073u;
        if (charSequence2 != null) {
            button.setText(charSequence2);
        } else {
            int i15 = this.f62072t;
            if (i15 != 0) {
                button.setText(i15);
            }
        }
        button.setOnClickListener(new c());
        return viewInflate;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NonNull DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.f62059g.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f62060h);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f62061i);
        CalendarConstraints.C18910b c18910b = new CalendarConstraints.C18910b(this.f62063k);
        C18932i<S> c18932i = this.f62065m;
        Month monthM50740s = c18932i == null ? null : c18932i.m50740s();
        if (monthM50740s != null) {
            c18910b.m50630b(monthM50740s.f61958i);
        }
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", c18910b.m50629a());
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f62064l);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f62066n);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f62067o);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f62070r);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f62071s);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f62072t);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f62073u);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onStart() throws Resources.NotFoundException {
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.f62068p) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f62077y);
            m50760o(window);
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(C18818R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f62077y, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new ViewOnTouchListenerC57926a(requireDialog(), rect));
        }
        startPickerFragment();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onStop() {
        this.f62062j.clearOnSelectionChangedListeners();
        super.onStop();
    }

    /* renamed from: r */
    public final String m50761r() {
        return m50752p().mo50639l0(requireContext());
    }

    /* renamed from: s */
    public String m50762s() {
        return m50752p().mo50640y0(getContext());
    }

    public final void startPickerFragment() {
        int themeResId = getThemeResId(requireContext());
        this.f62065m = C18932i.m50730w(m50752p(), themeResId, this.f62063k, this.f62064l);
        boolean zIsChecked = this.f62076x.isChecked();
        this.f62062j = zIsChecked ? C18935l.m50767d(m50752p(), themeResId, this.f62063k) : this.f62065m;
        m50758F(zIsChecked);
        m50757B(m50762s());
        AbstractC4020m0 abstractC4020m0M18184r = getChildFragmentManager().m18184r();
        abstractC4020m0M18184r.m18387r(C18818R.id.mtrl_calendar_frame, this.f62062j);
        abstractC4020m0M18184r.mo18252k();
        this.f62062j.mo50735c(new e());
    }

    /* renamed from: u */
    public final void m50763u(Context context) {
        this.f62076x.setTag(f62052F);
        this.f62076x.setImageDrawable(m50751n(context));
        this.f62076x.setChecked(this.f62069q != 0);
        C46023c1.m145021n0(this.f62076x, null);
        m50759N(this.f62076x);
        this.f62076x.setOnClickListener(new f());
    }

    /* renamed from: w */
    public final boolean m50764w() {
        return getResources().getConfiguration().orientation == 2;
    }
}
