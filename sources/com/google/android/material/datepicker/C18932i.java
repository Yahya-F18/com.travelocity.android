package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C4712r;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.C18818R;
import com.google.android.material.button.MaterialButton;
import java.util.Calendar;
import java.util.Iterator;
import p397l3.C42822e;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* compiled from: MaterialCalendar.java */
/* renamed from: com.google.android.material.datepicker.i */
/* loaded from: classes10.dex */
public final class C18932i<S> extends AbstractC18939p<S> {

    /* renamed from: r */
    public static final Object f62011r = "MONTHS_VIEW_GROUP_TAG";

    /* renamed from: s */
    public static final Object f62012s = "NAVIGATION_PREV_TAG";

    /* renamed from: t */
    public static final Object f62013t = "NAVIGATION_NEXT_TAG";

    /* renamed from: u */
    public static final Object f62014u = "SELECTOR_TOGGLE_TAG";

    /* renamed from: e */
    public int f62015e;

    /* renamed from: f */
    public DateSelector<S> f62016f;

    /* renamed from: g */
    public CalendarConstraints f62017g;

    /* renamed from: h */
    public DayViewDecorator f62018h;

    /* renamed from: i */
    public Month f62019i;

    /* renamed from: j */
    public l f62020j;

    /* renamed from: k */
    public C18925b f62021k;

    /* renamed from: l */
    public RecyclerView f62022l;

    /* renamed from: m */
    public RecyclerView f62023m;

    /* renamed from: n */
    public View f62024n;

    /* renamed from: o */
    public View f62025o;

    /* renamed from: p */
    public View f62026p;

    /* renamed from: q */
    public View f62027q;

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$a */
    public class a implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ C18937n f62028d;

        public a(C18937n c18937n) {
            this.f62028d = c18937n;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindLastVisibleItemPosition = C18932i.this.m50742v().findLastVisibleItemPosition() - 1;
            if (iFindLastVisibleItemPosition >= 0) {
                C18932i.this.m50731B(this.f62028d.m50787b(iFindLastVisibleItemPosition));
            }
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$b */
    public class b implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ int f62030d;

        public b(int i14) {
            this.f62030d = i14;
        }

        @Override // java.lang.Runnable
        public void run() {
            C18932i.this.f62023m.smoothScrollToPosition(this.f62030d);
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$c */
    public class c extends C46013a {
        public c() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168189i0(null);
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$d */
    public class d extends C18940q {

        /* renamed from: d */
        public final /* synthetic */ int f62033d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, int i14, boolean z14, int i15) {
            super(context, i14, z14);
            this.f62033d = i15;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager
        public void calculateExtraLayoutSpace(@NonNull RecyclerView.C4659a0 c4659a0, @NonNull int[] iArr) {
            if (this.f62033d == 0) {
                iArr[0] = C18932i.this.f62023m.getWidth();
                iArr[1] = C18932i.this.f62023m.getWidth();
            } else {
                iArr[0] = C18932i.this.f62023m.getHeight();
                iArr[1] = C18932i.this.f62023m.getHeight();
            }
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$e */
    public class e implements m {
        public e() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.android.material.datepicker.C18932i.m
        public void onDayClick(long j14) {
            if (C18932i.this.f62017g.m50619g().isValid(j14)) {
                C18932i.this.f62016f.select(j14);
                Iterator<AbstractC18938o<S>> it = C18932i.this.f62109d.iterator();
                while (it.hasNext()) {
                    it.next().mo50766b(C18932i.this.f62016f.getSelection());
                }
                C18932i.this.f62023m.getAdapter().notifyDataSetChanged();
                if (C18932i.this.f62022l != null) {
                    C18932i.this.f62022l.getAdapter().notifyDataSetChanged();
                }
            }
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$f */
    public class f extends C46013a {
        public f() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168145I0(false);
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$g */
    public class g extends RecyclerView.AbstractC4677o {

        /* renamed from: a */
        public final Calendar f62037a = C18942s.m50806l();

        /* renamed from: b */
        public final Calendar f62038b = C18942s.m50806l();

        public g() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4677o
        public void onDraw(@NonNull Canvas canvas, @NonNull RecyclerView recyclerView, @NonNull RecyclerView.C4659a0 c4659a0) {
            if ((recyclerView.getAdapter() instanceof C18943t) && (recyclerView.getLayoutManager() instanceof GridLayoutManager)) {
                C18943t c18943t = (C18943t) recyclerView.getAdapter();
                GridLayoutManager gridLayoutManager = (GridLayoutManager) recyclerView.getLayoutManager();
                for (C42822e<Long, Long> c42822e : C18932i.this.f62016f.getSelectedRanges()) {
                    Long l14 = c42822e.f170659a;
                    if (l14 != null && c42822e.f170660b != null) {
                        this.f62037a.setTimeInMillis(l14.longValue());
                        this.f62038b.setTimeInMillis(c42822e.f170660b.longValue());
                        int iM50813c = c18943t.m50813c(this.f62037a.get(1));
                        int iM50813c2 = c18943t.m50813c(this.f62038b.get(1));
                        View viewFindViewByPosition = gridLayoutManager.findViewByPosition(iM50813c);
                        View viewFindViewByPosition2 = gridLayoutManager.findViewByPosition(iM50813c2);
                        int iM22171v = iM50813c / gridLayoutManager.m22171v();
                        int iM22171v2 = iM50813c2 / gridLayoutManager.m22171v();
                        int i14 = iM22171v;
                        while (i14 <= iM22171v2) {
                            if (gridLayoutManager.findViewByPosition(gridLayoutManager.m22171v() * i14) != null) {
                                canvas.drawRect((i14 != iM22171v || viewFindViewByPosition == null) ? 0 : viewFindViewByPosition.getLeft() + (viewFindViewByPosition.getWidth() / 2), r9.getTop() + C18932i.this.f62021k.f61991d.m50695c(), (i14 != iM22171v2 || viewFindViewByPosition2 == null) ? recyclerView.getWidth() : viewFindViewByPosition2.getLeft() + (viewFindViewByPosition2.getWidth() / 2), r9.getBottom() - C18932i.this.f62021k.f61991d.m50694b(), C18932i.this.f62021k.f61995h);
                            }
                            i14++;
                        }
                    }
                }
            }
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$h */
    public class h extends C46013a {
        public h() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168210t0(C18932i.this.f62027q.getVisibility() == 0 ? C18932i.this.getString(C18818R.string.mtrl_picker_toggle_to_year_selection) : C18932i.this.getString(C18818R.string.mtrl_picker_toggle_to_day_selection));
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$i */
    public class i extends RecyclerView.AbstractC4683u {

        /* renamed from: c */
        public final /* synthetic */ C18937n f62041c;

        /* renamed from: d */
        public final /* synthetic */ MaterialButton f62042d;

        public i(C18937n c18937n, MaterialButton materialButton) {
            this.f62041c = c18937n;
            this.f62042d = materialButton;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
        public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int i14) {
            if (i14 == 0) {
                recyclerView.announceForAccessibility(this.f62042d.getText());
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4683u
        public void onScrolled(@NonNull RecyclerView recyclerView, int i14, int i15) {
            int iFindFirstVisibleItemPosition = i14 < 0 ? C18932i.this.m50742v().findFirstVisibleItemPosition() : C18932i.this.m50742v().findLastVisibleItemPosition();
            C18932i.this.f62019i = this.f62041c.m50787b(iFindFirstVisibleItemPosition);
            this.f62042d.setText(this.f62041c.m50788c(iFindFirstVisibleItemPosition));
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$j */
    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C18932i.this.m50734U();
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$k */
    public class k implements View.OnClickListener {

        /* renamed from: d */
        public final /* synthetic */ C18937n f62045d;

        public k(C18937n c18937n) {
            this.f62045d = c18937n;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iFindFirstVisibleItemPosition = C18932i.this.m50742v().findFirstVisibleItemPosition() + 1;
            if (iFindFirstVisibleItemPosition < C18932i.this.f62023m.getAdapter().getItemCount()) {
                C18932i.this.m50731B(this.f62045d.m50787b(iFindFirstVisibleItemPosition));
            }
        }
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$l */
    public enum l {
        DAY,
        YEAR
    }

    /* compiled from: MaterialCalendar.java */
    /* renamed from: com.google.android.material.datepicker.i$m */
    public interface m {
        void onDayClick(long j14);
    }

    public static int getDayHeight(@NonNull Context context) {
        return context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_calendar_day_height);
    }

    /* renamed from: u */
    public static int m50729u(@NonNull Context context) throws Resources.NotFoundException {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(C18818R.dimen.mtrl_calendar_navigation_height) + resources.getDimensionPixelOffset(C18818R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelOffset(C18818R.dimen.mtrl_calendar_navigation_bottom_padding);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C18818R.dimen.mtrl_calendar_days_of_week_height);
        int i14 = C18936m.f62092j;
        return dimensionPixelSize + dimensionPixelSize2 + (resources.getDimensionPixelSize(C18818R.dimen.mtrl_calendar_day_height) * i14) + ((i14 - 1) * resources.getDimensionPixelOffset(C18818R.dimen.mtrl_calendar_month_vertical_padding)) + resources.getDimensionPixelOffset(C18818R.dimen.mtrl_calendar_bottom_padding);
    }

    @NonNull
    /* renamed from: w */
    public static <T> C18932i<T> m50730w(@NonNull DateSelector<T> dateSelector, int i14, @NonNull CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        C18932i<T> c18932i = new C18932i<>();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i14);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.m50623k());
        c18932i.setArguments(bundle);
        return c18932i;
    }

    /* renamed from: B */
    public void m50731B(Month month) {
        C18937n c18937n = (C18937n) this.f62023m.getAdapter();
        int iM50789d = c18937n.m50789d(month);
        int iM50789d2 = iM50789d - c18937n.m50789d(this.f62019i);
        boolean z14 = Math.abs(iM50789d2) > 3;
        boolean z15 = iM50789d2 > 0;
        this.f62019i = month;
        if (z14 && z15) {
            this.f62023m.scrollToPosition(iM50789d - 3);
            m50743y(iM50789d);
        } else if (!z14) {
            m50743y(iM50789d);
        } else {
            this.f62023m.scrollToPosition(iM50789d + 3);
            m50743y(iM50789d);
        }
    }

    /* renamed from: F */
    public void m50732F(l lVar) {
        this.f62020j = lVar;
        if (lVar == l.YEAR) {
            this.f62022l.getLayoutManager().scrollToPosition(((C18943t) this.f62022l.getAdapter()).m50813c(this.f62019i.f61955f));
            this.f62026p.setVisibility(0);
            this.f62027q.setVisibility(8);
            this.f62024n.setVisibility(8);
            this.f62025o.setVisibility(8);
            return;
        }
        if (lVar == l.DAY) {
            this.f62026p.setVisibility(8);
            this.f62027q.setVisibility(0);
            this.f62024n.setVisibility(0);
            this.f62025o.setVisibility(0);
            m50731B(this.f62019i);
        }
    }

    /* renamed from: N */
    public final void m50733N() {
        C46023c1.m145021n0(this.f62023m, new f());
    }

    /* renamed from: U */
    public void m50734U() {
        l lVar = this.f62020j;
        l lVar2 = l.YEAR;
        if (lVar == lVar2) {
            m50732F(l.DAY);
        } else if (lVar == l.DAY) {
            m50732F(lVar2);
        }
    }

    @Override // com.google.android.material.datepicker.AbstractC18939p
    /* renamed from: c */
    public boolean mo50735c(@NonNull AbstractC18938o<S> abstractC18938o) {
        return super.mo50735c(abstractC18938o);
    }

    /* renamed from: o */
    public final void m50736o(@NonNull View view, @NonNull C18937n c18937n) {
        MaterialButton materialButton = (MaterialButton) view.findViewById(C18818R.id.month_navigation_fragment_toggle);
        materialButton.setTag(f62014u);
        C46023c1.m145021n0(materialButton, new h());
        View viewFindViewById = view.findViewById(C18818R.id.month_navigation_previous);
        this.f62024n = viewFindViewById;
        viewFindViewById.setTag(f62012s);
        View viewFindViewById2 = view.findViewById(C18818R.id.month_navigation_next);
        this.f62025o = viewFindViewById2;
        viewFindViewById2.setTag(f62013t);
        this.f62026p = view.findViewById(C18818R.id.mtrl_calendar_year_selector_frame);
        this.f62027q = view.findViewById(C18818R.id.mtrl_calendar_day_selector_frame);
        m50732F(l.DAY);
        materialButton.setText(this.f62019i.m50665s());
        this.f62023m.addOnScrollListener(new i(c18937n, materialButton));
        materialButton.setOnClickListener(new j());
        this.f62025o.setOnClickListener(new k(c18937n));
        this.f62024n.setOnClickListener(new a(c18937n));
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f62015e = bundle.getInt("THEME_RES_ID_KEY");
        this.f62016f = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f62017g = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f62018h = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f62019i = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    @NonNull
    public View onCreateView(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws IllegalStateException, Resources.NotFoundException {
        int i14;
        int i15;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f62015e);
        this.f62021k = new C18925b(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month monthM50624n = this.f62017g.m50624n();
        if (C18933j.m50755v(contextThemeWrapper)) {
            i14 = C18818R.layout.mtrl_calendar_vertical;
            i15 = 1;
        } else {
            i14 = C18818R.layout.mtrl_calendar_horizontal;
            i15 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i14, viewGroup, false);
        viewInflate.setMinimumHeight(m50729u(requireContext()));
        GridView gridView = (GridView) viewInflate.findViewById(C18818R.id.mtrl_calendar_days_of_week);
        C46023c1.m145021n0(gridView, new c());
        int iM50621i = this.f62017g.m50621i();
        gridView.setAdapter((ListAdapter) (iM50621i > 0 ? new C18931h(iM50621i) : new C18931h()));
        gridView.setNumColumns(monthM50624n.f61956g);
        gridView.setEnabled(false);
        this.f62023m = (RecyclerView) viewInflate.findViewById(C18818R.id.mtrl_calendar_months);
        this.f62023m.setLayoutManager(new d(getContext(), i15, false, i15));
        this.f62023m.setTag(f62011r);
        C18937n c18937n = new C18937n(contextThemeWrapper, this.f62016f, this.f62017g, this.f62018h, new e());
        this.f62023m.setAdapter(c18937n);
        int integer = contextThemeWrapper.getResources().getInteger(C18818R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(C18818R.id.mtrl_calendar_year_selector_frame);
        this.f62022l = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f62022l.setLayoutManager(new GridLayoutManager((Context) contextThemeWrapper, integer, 1, false));
            this.f62022l.setAdapter(new C18943t(this));
            this.f62022l.addItemDecoration(m50737p());
        }
        if (viewInflate.findViewById(C18818R.id.month_navigation_fragment_toggle) != null) {
            m50736o(viewInflate, c18937n);
        }
        if (!C18933j.m50755v(contextThemeWrapper)) {
            new C4712r().m22607b(this.f62023m);
        }
        this.f62023m.scrollToPosition(c18937n.m50789d(this.f62019i));
        m50733N();
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f62015e);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f62016f);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f62017g);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f62018h);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f62019i);
    }

    @NonNull
    /* renamed from: p */
    public final RecyclerView.AbstractC4677o m50737p() {
        return new g();
    }

    /* renamed from: q */
    public CalendarConstraints m50738q() {
        return this.f62017g;
    }

    /* renamed from: r */
    public C18925b m50739r() {
        return this.f62021k;
    }

    /* renamed from: s */
    public Month m50740s() {
        return this.f62019i;
    }

    /* renamed from: t */
    public DateSelector<S> m50741t() {
        return this.f62016f;
    }

    @NonNull
    /* renamed from: v */
    public LinearLayoutManager m50742v() {
        return (LinearLayoutManager) this.f62023m.getLayoutManager();
    }

    /* renamed from: y */
    public final void m50743y(int i14) {
        this.f62023m.post(new b(i14));
    }
}
