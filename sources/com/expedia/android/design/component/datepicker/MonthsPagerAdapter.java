package com.expedia.android.design.component.datepicker;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.datepicker.MaterialCalendar;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* compiled from: MonthsPagerAdapter.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B+\u0012\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 R\u0018\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\"R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010#R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010$¨\u0006&"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/MonthsPagerAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/android/design/component/datepicker/MonthsPagerAdapter$ViewHolder;", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "dateSelector", "Lcom/expedia/android/design/component/datepicker/CalendarStyle;", "calendarStyle", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "calendarConstraints", "Lcom/expedia/android/design/component/datepicker/MaterialCalendar$OnDayClickListener;", "onDayClickListener", "<init>", "(Lcom/expedia/android/design/component/datepicker/DateSelector;Lcom/expedia/android/design/component/datepicker/CalendarStyle;Lcom/expedia/android/design/component/datepicker/CalendarConstraints;Lcom/expedia/android/design/component/datepicker/MaterialCalendar$OnDayClickListener;)V", "Landroid/view/ViewGroup;", "viewGroup", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/android/design/component/datepicker/MonthsPagerAdapter$ViewHolder;", "viewHolder", "position", "", "onBindViewHolder", "(Lcom/expedia/android/design/component/datepicker/MonthsPagerAdapter$ViewHolder;I)V", "", "getItemId", "(I)J", "getItemCount", "()I", "Lcom/expedia/android/design/component/datepicker/Month;", "month", "getPosition", "(Lcom/expedia/android/design/component/datepicker/Month;)I", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "Lcom/expedia/android/design/component/datepicker/CalendarStyle;", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "Lcom/expedia/android/design/component/datepicker/MaterialCalendar$OnDayClickListener;", "ViewHolder", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MonthsPagerAdapter extends RecyclerView.AbstractC4670h<ViewHolder> {

    @NotNull
    private final CalendarConstraints calendarConstraints;

    @NotNull
    private final CalendarStyle calendarStyle;

    @NotNull
    private final DateSelector<?> dateSelector;

    @NotNull
    private final MaterialCalendar.OnDayClickListener onDayClickListener;

    /* compiled from: MonthsPagerAdapter.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/MonthsPagerAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/widget/LinearLayout;", "container", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "calendarConstraints", "<init>", "(Landroid/widget/LinearLayout;Lcom/expedia/android/design/component/datepicker/CalendarConstraints;)V", "Landroid/widget/TextView;", "monthTitle", "Landroid/widget/TextView;", "getMonthTitle", "()Landroid/widget/TextView;", "Landroid/widget/GridView;", "daysOfWeek", "Landroid/widget/GridView;", "getDaysOfWeek", "()Landroid/widget/GridView;", "Lcom/expedia/android/design/component/datepicker/MaterialCalendarGridView;", "monthGrid", "Lcom/expedia/android/design/component/datepicker/MaterialCalendarGridView;", "getMonthGrid", "()Lcom/expedia/android/design/component/datepicker/MaterialCalendarGridView;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ViewHolder extends RecyclerView.AbstractC4667e0 {

        @NotNull
        private final GridView daysOfWeek;

        @NotNull
        private final MaterialCalendarGridView monthGrid;

        @NotNull
        private final TextView monthTitle;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull LinearLayout container, @NotNull CalendarConstraints calendarConstraints) {
            super(container);
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(calendarConstraints, "calendarConstraints");
            View viewFindViewById = container.findViewById(C9671R.id.month_title);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            TextView textView = (TextView) viewFindViewById;
            this.monthTitle = textView;
            View viewFindViewById2 = container.findViewById(C9671R.id.days_of_week);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            GridView gridView = (GridView) viewFindViewById2;
            this.daysOfWeek = gridView;
            View viewFindViewById3 = container.findViewById(C9671R.id.month_grid);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
            this.monthGrid = (MaterialCalendarGridView) viewFindViewById3;
            C46023c1.m145023o0(textView, true);
            C46023c1.m145021n0(gridView, new C46013a() { // from class: com.expedia.android.design.component.datepicker.MonthsPagerAdapter.ViewHolder.1
                @Override // p423m3.C46013a
                public void onInitializeAccessibilityNodeInfo(View view, C53645j accessibilityNodeInfoCompat) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(accessibilityNodeInfoCompat, "accessibilityNodeInfoCompat");
                    super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
                    accessibilityNodeInfoCompat.m168189i0(null);
                }
            });
            Month start = calendarConstraints.getStart();
            gridView.setAdapter((ListAdapter) new DaysOfWeekAdapter());
            gridView.setNumColumns(start.daysInWeek);
            gridView.setEnabled(false);
        }

        @NotNull
        public final GridView getDaysOfWeek() {
            return this.daysOfWeek;
        }

        @NotNull
        public final MaterialCalendarGridView getMonthGrid() {
            return this.monthGrid;
        }

        @NotNull
        public final TextView getMonthTitle() {
            return this.monthTitle;
        }
    }

    public MonthsPagerAdapter(@NotNull DateSelector<?> dateSelector, @NotNull CalendarStyle calendarStyle, @NotNull CalendarConstraints calendarConstraints, @NotNull MaterialCalendar.OnDayClickListener onDayClickListener) {
        Intrinsics.checkNotNullParameter(dateSelector, "dateSelector");
        Intrinsics.checkNotNullParameter(calendarStyle, "calendarStyle");
        Intrinsics.checkNotNullParameter(calendarConstraints, "calendarConstraints");
        Intrinsics.checkNotNullParameter(onDayClickListener, "onDayClickListener");
        this.dateSelector = dateSelector;
        this.calendarStyle = calendarStyle;
        this.calendarConstraints = calendarConstraints;
        this.onDayClickListener = onDayClickListener;
        Month openAt = calendarConstraints.getOpenAt();
        Intrinsics.m123812g(openAt);
        if (calendarConstraints.getStart().compareTo(openAt) > 0) {
            throw new IllegalArgumentException("firstPage cannot be after currentPage");
        }
        if (openAt.compareTo(calendarConstraints.getEnd()) > 0) {
            throw new IllegalArgumentException("currentPage cannot be after lastPage");
        }
        setHasStableIds(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$2(MaterialCalendarGridView materialCalendarGridView, MonthsPagerAdapter monthsPagerAdapter, AdapterView adapterView, View view, int i14, long j14) {
        if (materialCalendarGridView.getAdapter().withinMonth(i14)) {
            MaterialCalendar.OnDayClickListener onDayClickListener = monthsPagerAdapter.onDayClickListener;
            Long item = materialCalendarGridView.getAdapter().getItem(i14);
            Intrinsics.m123812g(item);
            onDayClickListener.onDayClick(item.longValue());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.calendarConstraints.getMonthSpan();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public long getItemId(int position) {
        return this.calendarConstraints.getStart().monthsLater(position).getStableId();
    }

    public final int getPosition(@NotNull Month month) {
        Intrinsics.checkNotNullParameter(month, "month");
        return this.calendarConstraints.getStart().monthsUntil(month);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull ViewHolder viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Month monthMonthsLater = this.calendarConstraints.getStart().monthsLater(position);
        Intrinsics.checkNotNullExpressionValue(monthMonthsLater, "monthsLater(...)");
        viewHolder.getMonthTitle().setText(monthMonthsLater.getLongName(viewHolder.itemView.getContext()));
        View viewFindViewById = viewHolder.getMonthGrid().findViewById(C9671R.id.month_grid);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        final MaterialCalendarGridView materialCalendarGridView = (MaterialCalendarGridView) viewFindViewById;
        MonthAdapter adapter = materialCalendarGridView.getAdapter();
        if (Intrinsics.m123810e(monthMonthsLater, adapter != null ? adapter.month : null)) {
            materialCalendarGridView.invalidate();
            materialCalendarGridView.getAdapter().updateSelectedStates(materialCalendarGridView);
        } else {
            materialCalendarGridView.setNumColumns(monthMonthsLater.daysInWeek);
            materialCalendarGridView.setAdapter((ListAdapter) new MonthAdapter(monthMonthsLater, this.dateSelector, this.calendarStyle, this.calendarConstraints));
        }
        materialCalendarGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.expedia.android.design.component.datepicker.f
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView adapterView, View view, int i14, long j14) {
                MonthsPagerAdapter.onBindViewHolder$lambda$2(materialCalendarGridView, this, adapterView, view, i14, j14);
            }
        });
        MaterialCalendar.Companion companion = MaterialCalendar.INSTANCE;
        Context context = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int dayHeight = companion.getDayHeight(context);
        viewHolder.itemView.setLayoutParams(new RecyclerView.C4679q(-1, viewHolder.itemView.getContext().getResources().getDimensionPixelSize(C18515R.dimen.spacing__4x) + dayHeight + dayHeight + ((((int) materialCalendarGridView.getAdapter().getItemId(materialCalendarGridView.getAdapter().lastPositionInMonth())) + 1) * dayHeight)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int viewType) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C9671R.layout.uds_calendar_month_labeled, viewGroup, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.widget.LinearLayout");
        return new ViewHolder((LinearLayout) viewInflate, this.calendarConstraints);
    }
}
