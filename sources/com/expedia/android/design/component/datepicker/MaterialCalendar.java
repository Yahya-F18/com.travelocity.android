package com.expedia.android.design.component.datepicker;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.databinding.UdsCalendarVerticalBinding;
import com.expediagroup.egds.components.core.C18376R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p397l3.C42822e;

/* compiled from: MaterialCalendar.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 !*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002:\u0002 !B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\u0006\u0010\u001f\u001a\u00020\u0015R\u0012\u0010\u0005\u001a\u00020\u00068\u0002@\u0002X\u0083\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u000e@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/MaterialCalendar;", "S", "Lcom/expedia/android/design/component/datepicker/PickerFragment;", "<init>", "()V", "themeResId", "", "dateSelector", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "calendarConstraints", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "calendarStyle", "Lcom/expedia/android/design/component/datepicker/CalendarStyle;", "value", "Lcom/expedia/android/design/component/datepicker/Month;", "currentMonth", "getCurrentMonth$design_release", "()Lcom/expedia/android/design/component/datepicker/Month;", "binding", "Lcom/expedia/android/design/databinding/UdsCalendarVerticalBinding;", "onSaveInstanceState", "", "bundle", "Landroid/os/Bundle;", "onCreate", "onCreateView", "Landroid/view/View;", "layoutInflater", "Landroid/view/LayoutInflater;", "viewGroup", "Landroid/view/ViewGroup;", "updateCalendar", "OnDayClickListener", "Companion", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MaterialCalendar<S> extends PickerFragment<S> {

    @NotNull
    private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";

    @NotNull
    private static final String CURRENT_MONTH_KEY = "CURRENT_MONTH_KEY";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String GRID_SELECTOR_KEY = "GRID_SELECTOR_KEY";

    @NotNull
    private static final String THEME_RES_ID_KEY = "THEME_RES_ID_KEY";
    private UdsCalendarVerticalBinding binding;
    private CalendarConstraints calendarConstraints;
    private CalendarStyle calendarStyle;
    private Month currentMonth;
    private DateSelector<S> dateSelector;
    private int themeResId;

    /* compiled from: MaterialCalendar.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JA\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0001\u0010\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u000b0\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0000¢\u0006\u0002\b\u0014J\u0010\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/MaterialCalendar$Companion;", "", "<init>", "()V", MaterialCalendar.THEME_RES_ID_KEY, "", MaterialCalendar.GRID_SELECTOR_KEY, MaterialCalendar.CALENDAR_CONSTRAINTS_KEY, MaterialCalendar.CURRENT_MONTH_KEY, "newInstance", "Lcom/expedia/android/design/component/datepicker/MaterialCalendar;", "T", "dateSelector", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "themeResId", "", "calendarConstraints", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "calendarStyle", "Lcom/expedia/android/design/component/datepicker/CalendarStyle;", "newInstance$design_release", "getDayHeight", "context", "Landroid/content/Context;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int getDayHeight(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getResources().getDimensionPixelSize(C18376R.dimen.mtrl_calendar_day_height);
        }

        @NotNull
        public final <T> MaterialCalendar<T> newInstance$design_release(@NotNull DateSelector<T> dateSelector, int themeResId, @NotNull CalendarConstraints calendarConstraints, @NotNull CalendarStyle calendarStyle) {
            Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
            Intrinsics.checkNotNullParameter(calendarConstraints, "calendarConstraints");
            Intrinsics.checkNotNullParameter(calendarStyle, "calendarStyle");
            MaterialCalendar<T> materialCalendar = new MaterialCalendar<>();
            ((MaterialCalendar) materialCalendar).calendarStyle = calendarStyle;
            materialCalendar.setArguments(C33545c.m99648b(TuplesKt.m122991a(MaterialCalendar.THEME_RES_ID_KEY, Integer.valueOf(themeResId)), TuplesKt.m122991a(MaterialCalendar.GRID_SELECTOR_KEY, dateSelector), TuplesKt.m122991a(MaterialCalendar.CALENDAR_CONSTRAINTS_KEY, calendarConstraints), TuplesKt.m122991a(MaterialCalendar.CURRENT_MONTH_KEY, calendarConstraints.getOpenAt())));
            return materialCalendar;
        }

        private Companion() {
        }
    }

    /* compiled from: MaterialCalendar.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\bà\u0080\u0001\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/MaterialCalendar$OnDayClickListener;", "", "onDayClick", "", "day", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface OnDayClickListener {
        void onDayClick(long day);
    }

    @JvmStatic
    public static final int getDayHeight(@NotNull Context context) {
        return INSTANCE.getDayHeight(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$2(MaterialCalendar materialCalendar, long j14) {
        C42822e<Long, Long> selection;
        Long l14;
        CalendarConstraints calendarConstraints = materialCalendar.calendarConstraints;
        if (calendarConstraints == null) {
            Intrinsics.m123828w("calendarConstraints");
            calendarConstraints = null;
        }
        if (calendarConstraints.getDateValidator().isValid(j14)) {
            DateSelector<S> dateSelector = materialCalendar.dateSelector;
            if (dateSelector == null) {
                Intrinsics.m123828w("dateSelector");
                dateSelector = null;
            }
            if (!dateSelector.select(j14)) {
                DateSelector<S> dateSelector2 = materialCalendar.dateSelector;
                if (dateSelector2 == null) {
                    Intrinsics.m123828w("dateSelector");
                    dateSelector2 = null;
                }
                RangeDateSelector rangeDateSelector = dateSelector2 instanceof RangeDateSelector ? (RangeDateSelector) dateSelector2 : null;
                if (rangeDateSelector != null && (selection = rangeDateSelector.getSelection()) != null && (l14 = selection.f170660b) != null) {
                    long jLongValue = l14.longValue();
                    CalendarConstraints calendarConstraints2 = materialCalendar.calendarConstraints;
                    if (calendarConstraints2 == null) {
                        Intrinsics.m123828w("calendarConstraints");
                        calendarConstraints2 = null;
                    }
                    int iMonthsUntil = calendarConstraints2.getStart().monthsUntil(Month.create(jLongValue));
                    UdsCalendarVerticalBinding udsCalendarVerticalBinding = materialCalendar.binding;
                    if (udsCalendarVerticalBinding == null) {
                        Intrinsics.m123828w("binding");
                        udsCalendarVerticalBinding = null;
                    }
                    udsCalendarVerticalBinding.monthsRecyclerView.smoothScrollToPosition(Math.max(iMonthsUntil - 1, 0));
                    Iterator<T> it = materialCalendar.getOnInvalidSelectionListeners().iterator();
                    while (it.hasNext()) {
                        OnInvalidSelectionListener onInvalidSelectionListener = (OnInvalidSelectionListener) it.next();
                        DateSelector<S> dateSelector3 = materialCalendar.dateSelector;
                        if (dateSelector3 == null) {
                            Intrinsics.m123828w("dateSelector");
                            dateSelector3 = null;
                        }
                        onInvalidSelectionListener.onMaxDateRangeExceeded(j14, dateSelector3.getSelection());
                    }
                }
            }
            Iterator<OnSelectionChangedListener<S>> it4 = materialCalendar.getOnSelectionChangedListeners().iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                OnSelectionChangedListener<S> next = it4.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                OnSelectionChangedListener<S> onSelectionChangedListener = next;
                DateSelector<S> dateSelector4 = materialCalendar.dateSelector;
                if (dateSelector4 == null) {
                    Intrinsics.m123828w("dateSelector");
                    dateSelector4 = null;
                }
                S selection2 = dateSelector4.getSelection();
                Intrinsics.m123812g(selection2);
                onSelectionChangedListener.onSelectionChanged(selection2);
            }
            materialCalendar.updateCalendar();
        }
    }

    /* renamed from: getCurrentMonth$design_release, reason: from getter */
    public final Month getCurrentMonth() {
        return this.currentMonth;
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        Object obj2;
        Parcelable parcelable;
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = requireArguments();
            Intrinsics.checkNotNullExpressionValue(bundle, "requireArguments(...)");
        }
        this.themeResId = bundle.getInt(THEME_RES_ID_KEY);
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            obj = (Parcelable) bundle.getParcelable(GRID_SELECTOR_KEY, DateSelector.class);
        } else {
            Parcelable parcelable2 = bundle.getParcelable(GRID_SELECTOR_KEY);
            if (!(parcelable2 instanceof DateSelector)) {
                parcelable2 = null;
            }
            obj = (DateSelector) parcelable2;
        }
        Intrinsics.m123812g(obj);
        this.dateSelector = (DateSelector) obj;
        if (i14 >= 33) {
            obj2 = (Parcelable) bundle.getParcelable(CALENDAR_CONSTRAINTS_KEY, CalendarConstraints.class);
        } else {
            Parcelable parcelable3 = bundle.getParcelable(CALENDAR_CONSTRAINTS_KEY);
            if (!(parcelable3 instanceof CalendarConstraints)) {
                parcelable3 = null;
            }
            obj2 = (CalendarConstraints) parcelable3;
        }
        Intrinsics.m123812g(obj2);
        this.calendarConstraints = (CalendarConstraints) obj2;
        if (i14 >= 33) {
            parcelable = (Parcelable) bundle.getParcelable(CURRENT_MONTH_KEY, Month.class);
        } else {
            Parcelable parcelable4 = bundle.getParcelable(CURRENT_MONTH_KEY);
            parcelable = (Month) (parcelable4 instanceof Month ? parcelable4 : null);
        }
        this.currentMonth = (Month) parcelable;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        this.binding = UdsCalendarVerticalBinding.inflate(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.themeResId)), viewGroup, false);
        final Context context = getContext();
        SmoothCalendarLayoutManager smoothCalendarLayoutManager = new SmoothCalendarLayoutManager(this, context) { // from class: com.expedia.android.design.component.datepicker.MaterialCalendar$onCreateView$layoutManager$1
            final /* synthetic */ MaterialCalendar<S> this$0;

            {
                this.this$0 = this;
            }

            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public void calculateExtraLayoutSpace(RecyclerView.C4659a0 state, int[] ints) {
                Intrinsics.checkNotNullParameter(state, "state");
                Intrinsics.checkNotNullParameter(ints, "ints");
                UdsCalendarVerticalBinding udsCalendarVerticalBinding = ((MaterialCalendar) this.this$0).binding;
                UdsCalendarVerticalBinding udsCalendarVerticalBinding2 = null;
                if (udsCalendarVerticalBinding == null) {
                    Intrinsics.m123828w("binding");
                    udsCalendarVerticalBinding = null;
                }
                ints[0] = udsCalendarVerticalBinding.monthsRecyclerView.getHeight();
                UdsCalendarVerticalBinding udsCalendarVerticalBinding3 = ((MaterialCalendar) this.this$0).binding;
                if (udsCalendarVerticalBinding3 == null) {
                    Intrinsics.m123828w("binding");
                } else {
                    udsCalendarVerticalBinding2 = udsCalendarVerticalBinding3;
                }
                ints[1] = udsCalendarVerticalBinding2.monthsRecyclerView.getHeight();
            }
        };
        CalendarStyle calendarStyle = this.calendarStyle;
        if (calendarStyle == null) {
            calendarStyle = new CalendarStyle(requireContext());
        }
        DateSelector<S> dateSelector = this.dateSelector;
        UdsCalendarVerticalBinding udsCalendarVerticalBinding = null;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        CalendarConstraints calendarConstraints = this.calendarConstraints;
        if (calendarConstraints == null) {
            Intrinsics.m123828w("calendarConstraints");
            calendarConstraints = null;
        }
        MonthsPagerAdapter monthsPagerAdapter = new MonthsPagerAdapter(dateSelector, calendarStyle, calendarConstraints, new OnDayClickListener() { // from class: com.expedia.android.design.component.datepicker.e
            @Override // com.expedia.android.design.component.datepicker.MaterialCalendar.OnDayClickListener
            public final void onDayClick(long j14) {
                MaterialCalendar.onCreateView$lambda$2(this.f46691a, j14);
            }
        });
        UdsCalendarVerticalBinding udsCalendarVerticalBinding2 = this.binding;
        if (udsCalendarVerticalBinding2 == null) {
            Intrinsics.m123828w("binding");
            udsCalendarVerticalBinding2 = null;
        }
        RecyclerView recyclerView = udsCalendarVerticalBinding2.monthsRecyclerView;
        recyclerView.setLayoutManager(smoothCalendarLayoutManager);
        recyclerView.setAdapter(monthsPagerAdapter);
        Month month = this.currentMonth;
        Intrinsics.m123812g(month);
        recyclerView.scrollToPosition(monthsPagerAdapter.getPosition(month));
        UdsCalendarVerticalBinding udsCalendarVerticalBinding3 = this.binding;
        if (udsCalendarVerticalBinding3 == null) {
            Intrinsics.m123828w("binding");
        } else {
            udsCalendarVerticalBinding = udsCalendarVerticalBinding3;
        }
        RecyclerView root = udsCalendarVerticalBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        bundle.putInt(THEME_RES_ID_KEY, this.themeResId);
        DateSelector<S> dateSelector = this.dateSelector;
        CalendarConstraints calendarConstraints = null;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        bundle.putParcelable(GRID_SELECTOR_KEY, dateSelector);
        CalendarConstraints calendarConstraints2 = this.calendarConstraints;
        if (calendarConstraints2 == null) {
            Intrinsics.m123828w("calendarConstraints");
        } else {
            calendarConstraints = calendarConstraints2;
        }
        bundle.putParcelable(CALENDAR_CONSTRAINTS_KEY, calendarConstraints);
        bundle.putParcelable(CURRENT_MONTH_KEY, this.currentMonth);
    }

    public final void updateCalendar() {
        UdsCalendarVerticalBinding udsCalendarVerticalBinding = this.binding;
        if (udsCalendarVerticalBinding == null) {
            Intrinsics.m123828w("binding");
            udsCalendarVerticalBinding = null;
        }
        RecyclerView.AbstractC4670h adapter = udsCalendarVerticalBinding.monthsRecyclerView.getAdapter();
        Intrinsics.m123812g(adapter);
        adapter.notifyDataSetChanged();
    }
}
