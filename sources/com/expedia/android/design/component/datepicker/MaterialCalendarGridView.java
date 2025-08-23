package com.expedia.android.design.component.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.p063eg.android.p064ui.components.C8877R;
import java.util.Calendar;
import java.util.Iterator;
import p005a3.C0149a;
import p397l3.C42822e;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* loaded from: classes3.dex */
public final class MaterialCalendarGridView extends GridView {
    private final Calendar dayCompute;
    private Paint gradientPaint;
    private final boolean nestedScrollable;

    public MaterialCalendarGridView(Context context) {
        this(context, null);
    }

    private void gainFocus(int i14, Rect rect) {
        if (i14 == 33) {
            setSelection(getAdapter().lastPositionInMonth());
        } else if (i14 == 130) {
            setSelection(getAdapter().firstPositionInMonth());
        } else {
            super.onFocusChanged(true, i14, rect);
        }
    }

    private static int horizontalMidPoint(@NonNull View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean isLayoutRtl(View view) {
        return C46023c1.m145044z(view) == 1;
    }

    private static boolean skipMonth(Long l14, Long l15, Long l16, Long l17) {
        return l14 == null || l15 == null || l16 == null || l17 == null || l16.longValue() > l15.longValue() || l17.longValue() < l14.longValue();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        int iDayToPosition;
        int iHorizontalMidPoint;
        int left;
        int iDayToPosition2;
        int iHorizontalMidPoint2;
        int right;
        int width;
        int i14;
        Long l14;
        boolean z14;
        super.onDraw(canvas);
        MonthAdapter adapter = getAdapter();
        DateSelector<?> dateSelector = adapter.dateSelector;
        CalendarStyle calendarStyle = adapter.calendarStyle;
        Long item = adapter.getItem(adapter.firstPositionInMonth());
        Long item2 = adapter.getItem(adapter.lastPositionInMonth());
        Iterator<C42822e<Long, Long>> it = dateSelector.getSelectedRanges().iterator();
        while (it.hasNext()) {
            C42822e<Long, Long> next = it.next();
            Long l15 = next.f170659a;
            if (l15 != null && next.f170660b != null) {
                Long l16 = l15;
                long jLongValue = l16.longValue();
                Long l17 = next.f170660b;
                long jLongValue2 = l17.longValue();
                if (!skipMonth(item, item2, l16, l17)) {
                    boolean zIsLayoutRtl = isLayoutRtl(this);
                    if (jLongValue < item.longValue()) {
                        iDayToPosition = adapter.firstPositionInMonth();
                        iHorizontalMidPoint = horizontalMidPoint(getChildAt(iDayToPosition));
                        left = !zIsLayoutRtl ? getChildAt(iDayToPosition).getLeft() : getChildAt(iDayToPosition).getRight();
                    } else {
                        this.dayCompute.setTimeInMillis(jLongValue);
                        iDayToPosition = adapter.dayToPosition(this.dayCompute.get(5));
                        iHorizontalMidPoint = horizontalMidPoint(getChildAt(iDayToPosition));
                        left = -1;
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iDayToPosition2 = Math.min(adapter.lastPositionInMonth(), getChildCount() - 1);
                        iHorizontalMidPoint2 = horizontalMidPoint(getChildAt(iDayToPosition2));
                        right = !zIsLayoutRtl ? getChildAt(iDayToPosition2).getRight() : getChildAt(iDayToPosition2).getLeft();
                    } else {
                        this.dayCompute.setTimeInMillis(jLongValue2);
                        iDayToPosition2 = adapter.dayToPosition(this.dayCompute.get(5));
                        iHorizontalMidPoint2 = horizontalMidPoint(getChildAt(iDayToPosition2));
                        right = -1;
                    }
                    int itemId = (int) adapter.getItemId(iDayToPosition);
                    boolean z15 = true;
                    int itemId2 = (int) adapter.getItemId(iDayToPosition2);
                    int i15 = itemId;
                    while (i15 <= itemId2) {
                        boolean z16 = z15;
                        int numColumns = i15 * getNumColumns();
                        int numColumns2 = (numColumns + getNumColumns()) - 1;
                        View childAt = getChildAt(numColumns);
                        MonthAdapter monthAdapter = adapter;
                        int top = childAt.getTop() + calendarStyle.day.getTopInset();
                        Iterator<C42822e<Long, Long>> it4 = it;
                        int bottom = childAt.getBottom() - calendarStyle.day.getBottomInset();
                        if (zIsLayoutRtl) {
                            int i16 = iDayToPosition2 > numColumns2 ? 0 : iHorizontalMidPoint2;
                            width = numColumns > iDayToPosition ? getWidth() : iHorizontalMidPoint;
                            i14 = i16;
                        } else {
                            i14 = numColumns > iDayToPosition ? 0 : iHorizontalMidPoint;
                            width = iDayToPosition2 > numColumns2 ? getWidth() : iHorizontalMidPoint2;
                        }
                        Long l18 = item;
                        if (left == -1 || i15 != itemId) {
                            l14 = item2;
                            z14 = zIsLayoutRtl;
                        } else {
                            l14 = item2;
                            z14 = zIsLayoutRtl;
                            float f14 = left;
                            float f15 = iHorizontalMidPoint;
                            this.gradientPaint.setShader(new LinearGradient(f14, 0.0f, f15, 0.0f, new int[]{C0149a.getColor(getContext(), C8877R.color.date_picker__calendar__background_color), C0149a.getColor(getContext(), C8877R.color.f44321x18458534)}, new float[]{0.0f, 0.5f}, Shader.TileMode.CLAMP));
                            canvas.drawRect(f14, top, f15, bottom, this.gradientPaint);
                        }
                        float f16 = top;
                        float f17 = bottom;
                        canvas.drawRect(i14, f16, width, f17, calendarStyle.rangeFill);
                        int i17 = right;
                        if (i17 != -1 && i15 == itemId2) {
                            float f18 = iHorizontalMidPoint2;
                            float f19 = i17;
                            this.gradientPaint.setShader(new LinearGradient(f18, 0.0f, f19, 0.0f, new int[]{C0149a.getColor(getContext(), C8877R.color.f44321x18458534), C0149a.getColor(getContext(), C8877R.color.date_picker__calendar__background_color)}, new float[]{0.5f, 1.0f}, Shader.TileMode.CLAMP));
                            canvas.drawRect(f18, f16, f19, f17, this.gradientPaint);
                        }
                        i15++;
                        right = i17;
                        item = l18;
                        z15 = z16;
                        it = it4;
                        adapter = monthAdapter;
                        item2 = l14;
                        zIsLayoutRtl = z14;
                    }
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z14, int i14, Rect rect) {
        if (z14) {
            gainFocus(i14, rect);
        } else {
            super.onFocusChanged(false, i14, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i14, KeyEvent keyEvent) {
        if (!super.onKeyDown(i14, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().firstPositionInMonth()) {
            return true;
        }
        if (19 != i14) {
            return false;
        }
        setSelection(getAdapter().firstPositionInMonth());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i14, int i15) {
        if (!this.nestedScrollable) {
            super.onMeasure(i14, i15);
            return;
        }
        super.onMeasure(i14, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i14) {
        super.setSelection(Math.max(i14, getAdapter().firstPositionInMonth()));
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof MonthAdapter)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), MonthAdapter.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.dayCompute = UtcDates.getUtcCalendar();
        this.gradientPaint = new Paint();
        setNextFocusLeftId(C8877R.id.cancel_button);
        setNextFocusRightId(C9671R.id.confirmButton);
        this.nestedScrollable = UDSDatePicker.isNestedScrollable(getContext());
        C46023c1.m145021n0(this, new C46013a() { // from class: com.expedia.android.design.component.datepicker.MaterialCalendarGridView.1
            @Override // p423m3.C46013a
            public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
                super.onInitializeAccessibilityNodeInfo(view, c53645j);
                c53645j.m168189i0(null);
            }
        });
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public MonthAdapter getAdapter() {
        return (MonthAdapter) super.getAdapter();
    }
}
