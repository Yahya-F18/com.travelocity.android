package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18977o;
import java.util.Calendar;
import p397l3.C42822e;
import p423m3.C46013a;
import p423m3.C46023c1;
import p438n3.C53645j;

/* loaded from: classes10.dex */
final class MaterialCalendarGridView extends GridView {

    /* renamed from: d */
    public final Calendar f61950d;

    /* renamed from: e */
    public final boolean f61951e;

    /* renamed from: com.google.android.material.datepicker.MaterialCalendarGridView$a */
    public class C18917a extends C46013a {
        public C18917a() {
        }

        @Override // p423m3.C46013a
        public void onInitializeAccessibilityNodeInfo(View view, @NonNull C53645j c53645j) {
            super.onInitializeAccessibilityNodeInfo(view, c53645j);
            c53645j.m168189i0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    public static int m50653d(@NonNull View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    /* renamed from: e */
    public static boolean m50654e(Long l14, Long l15, Long l16, Long l17) {
        return l14 == null || l15 == null || l16 == null || l17 == null || l16.longValue() > l15.longValue() || l17.longValue() < l14.longValue();
    }

    /* renamed from: a */
    public final void m50655a(int i14, Rect rect) {
        if (i14 == 33) {
            setSelection(getAdapter().m50780m());
        } else if (i14 == 130) {
            setSelection(getAdapter().m50769b());
        } else {
            super.onFocusChanged(true, i14, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C18936m getAdapter() {
        return (C18936m) super.getAdapter();
    }

    /* renamed from: c */
    public final View m50657c(int i14) {
        return getChildAt(i14 - getFirstVisiblePosition());
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    public final void onDraw(@NonNull Canvas canvas) {
        int iM50768a;
        int iM50653d;
        int iM50768a2;
        int iM50653d2;
        int width;
        int i14;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        C18936m adapter = materialCalendarGridView.getAdapter();
        DateSelector<?> dateSelector = adapter.f62095e;
        C18925b c18925b = adapter.f62097g;
        int iMax = Math.max(adapter.m50769b(), materialCalendarGridView.getFirstVisiblePosition());
        int iMin = Math.min(adapter.m50780m(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(iMax);
        Long item2 = adapter.getItem(iMin);
        for (C42822e<Long, Long> c42822e : dateSelector.getSelectedRanges()) {
            Long l14 = c42822e.f170659a;
            if (l14 == null) {
                materialCalendarGridView = this;
            } else if (c42822e.f170660b != null) {
                Long l15 = l14;
                long jLongValue = l15.longValue();
                Long l16 = c42822e.f170660b;
                long jLongValue2 = l16.longValue();
                if (!m50654e(item, item2, l15, l16)) {
                    boolean zM51125i = C18977o.m51125i(materialCalendarGridView);
                    if (jLongValue < item.longValue()) {
                        iM50653d = adapter.m50775h(iMax) ? 0 : !zM51125i ? materialCalendarGridView.m50657c(iMax - 1).getRight() : materialCalendarGridView.m50657c(iMax - 1).getLeft();
                        iM50768a = iMax;
                    } else {
                        materialCalendarGridView.f61950d.setTimeInMillis(jLongValue);
                        iM50768a = adapter.m50768a(materialCalendarGridView.f61950d.get(5));
                        iM50653d = m50653d(materialCalendarGridView.m50657c(iM50768a));
                    }
                    if (jLongValue2 > item2.longValue()) {
                        iM50653d2 = adapter.m50776i(iMin) ? materialCalendarGridView.getWidth() : !zM51125i ? materialCalendarGridView.m50657c(iMin).getRight() : materialCalendarGridView.m50657c(iMin).getLeft();
                        iM50768a2 = iMin;
                    } else {
                        materialCalendarGridView.f61950d.setTimeInMillis(jLongValue2);
                        iM50768a2 = adapter.m50768a(materialCalendarGridView.f61950d.get(5));
                        iM50653d2 = m50653d(materialCalendarGridView.m50657c(iM50768a2));
                    }
                    int itemId = (int) adapter.getItemId(iM50768a);
                    int i15 = iMax;
                    int i16 = iMin;
                    int itemId2 = (int) adapter.getItemId(iM50768a2);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View viewM50657c = materialCalendarGridView.m50657c(numColumns);
                        int top = viewM50657c.getTop() + c18925b.f61988a.m50695c();
                        C18936m c18936m = adapter;
                        int bottom = viewM50657c.getBottom() - c18925b.f61988a.m50694b();
                        if (zM51125i) {
                            int i17 = iM50768a2 > numColumns2 ? 0 : iM50653d2;
                            width = numColumns > iM50768a ? getWidth() : iM50653d;
                            i14 = i17;
                        } else {
                            i14 = numColumns > iM50768a ? 0 : iM50653d;
                            width = iM50768a2 > numColumns2 ? getWidth() : iM50653d2;
                        }
                        canvas.drawRect(i14, top, width, bottom, c18925b.f61995h);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = c18936m;
                    }
                    materialCalendarGridView = this;
                    iMax = i15;
                    iMin = i16;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onFocusChanged(boolean z14, int i14, Rect rect) {
        if (z14) {
            m50655a(i14, rect);
        } else {
            super.onFocusChanged(false, i14, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i14, KeyEvent keyEvent) {
        if (!super.onKeyDown(i14, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().m50769b()) {
            return true;
        }
        if (19 != i14) {
            return false;
        }
        setSelection(getAdapter().m50769b());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i14, int i15) {
        if (!this.f61951e) {
            super.onMeasure(i14, i15);
            return;
        }
        super.onMeasure(i14, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i14) {
        if (i14 < getAdapter().m50769b()) {
            super.setSelection(getAdapter().m50769b());
        } else {
            super.setSelection(i14);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        this.f61950d = C18942s.m50806l();
        if (C18933j.m50755v(getContext())) {
            setNextFocusLeftId(C18818R.id.cancel_button);
            setNextFocusRightId(C18818R.id.confirm_button);
        }
        this.f61951e = C18933j.isNestedScrollable(getContext());
        C46023c1.m145021n0(this, new C18917a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof C18936m)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), C18936m.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
