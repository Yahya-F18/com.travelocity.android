package com.egcomponents.timeline.views;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.C3714c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.egcomponents.C9494R;
import com.egcomponents.timeline.views.EGTimelineTextView;
import com.egcomponents.timeline.views.EGTimelineView;
import com.expediagroup.egds.tokens.C18515R;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import v43.C77262a;
import w43.EGTimelinePeriod;
import w43.EnumC78871l;

/* compiled from: EGTimelineView.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ>\u0010\u0017\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00000\u00122\u0017\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\r0\u0014¢\u0006\u0002\b\u0015¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00102\b\u0010\u001c\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b#\u0010$J'\u0010&\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\u00102\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b&\u0010$J'\u0010)\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b)\u0010*J/\u0010,\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b.\u0010*J\u001f\u00100\u001a\u00020\r2\u0006\u0010(\u001a\u00020'2\u0006\u0010/\u001a\u00020\u0006H\u0003¢\u0006\u0004\b0\u00101J/\u00102\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010+\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b2\u0010-J/\u00104\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00103\u001a\u00020'2\u0006\u0010+\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u0010H\u0002¢\u0006\u0004\b4\u0010-¨\u00065"}, m122960d2 = {"Lcom/egcomponents/timeline/views/EGTimelineView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "Lw43/a;", "periods", "", "setTimeline", "(Ljava/util/List;)V", "Landroid/view/View;", "T", "Ljava/lang/Class;", "viewType", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "s", "(Ljava/lang/Class;Lkotlin/jvm/functions/Function1;)Landroid/view/View;", "Landroidx/constraintlayout/widget/c;", "set", "newLine", "lastLine", "", "isFirst", "q", "(Landroidx/constraintlayout/widget/c;Landroid/view/View;Landroid/view/View;Z)V", "dot", "line", "o", "(Landroidx/constraintlayout/widget/c;Landroid/view/View;Landroid/view/View;)V", "lastDot", "p", "Landroid/widget/TextView;", "blankTimelineTextView", "l", "(Landroidx/constraintlayout/widget/c;Landroid/widget/TextView;Landroid/view/View;)V", "timelineLabel", "r", "(Landroidx/constraintlayout/widget/c;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V", "k", "lineCount", "F", "(Landroid/widget/TextView;I)V", "n", "checkInLabel", "m", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class EGTimelineView extends ConstraintLayout {
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGTimelineView(@NotNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* renamed from: A */
    public static final Unit m37181A(EGTimelinePeriod eGTimelinePeriod, EGTimelineView eGTimelineView, TextView createView) {
        Intrinsics.checkNotNullParameter(createView, "$this$createView");
        createView.setId(View.generateViewId());
        createView.setText(eGTimelinePeriod.getDateLabel());
        createView.setTextAppearance(C9494R.style.DateLabelStyle);
        createView.setGravity(8388613);
        ConstraintLayout.C3708b c3708b = new ConstraintLayout.C3708b(-2, -2);
        Resources resources = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM242521a = C77262a.m242521a(resources, C18515R.dimen.sizing__16x);
        Resources resources2 = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        c3708b.setMargins(iM242521a, 0, C77262a.m242521a(resources2, C18515R.dimen.sizing__4x__half), 0);
        eGTimelineView.addView(createView, c3708b);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m37182B(EGTimelinePeriod eGTimelinePeriod, EGTimelineView eGTimelineView, View createView) {
        Intrinsics.checkNotNullParameter(createView, "$this$createView");
        createView.setId(View.generateViewId());
        createView.setBackgroundResource(C9494R.drawable.bg_timeline_dot_key);
        createView.setSelected(eGTimelinePeriod.getState() == EnumC78871l.f323630d);
        Resources resources = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM242521a = C77262a.m242521a(resources, C18515R.dimen.sizing__7x);
        Resources resources2 = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        eGTimelineView.addView(createView, new ConstraintLayout.C3708b(iM242521a, C77262a.m242521a(resources2, C18515R.dimen.sizing__7x)));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m37183C(EGTimelinePeriod eGTimelinePeriod, EGTimelineView eGTimelineView, EGTimelineTextView createView) {
        Intrinsics.checkNotNullParameter(createView, "$this$createView");
        createView.setId(View.generateViewId());
        createView.m37179f(eGTimelinePeriod.getState());
        createView.setVisibility(4);
        ConstraintLayout.C3708b c3708b = new ConstraintLayout.C3708b(-2, -2);
        Resources resources = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM242521a = C77262a.m242521a(resources, C18515R.dimen.sizing__3x);
        Resources resources2 = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        c3708b.setMargins(iM242521a, 0, C77262a.m242521a(resources2, C18515R.dimen.sizing__5x), 0);
        eGTimelineView.addView(createView, c3708b);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m37184D(EGTimelinePeriod eGTimelinePeriod, EGTimelineView eGTimelineView, EGTimelineTextView createView) {
        Intrinsics.checkNotNullParameter(createView, "$this$createView");
        createView.setId(View.generateViewId());
        createView.setText(eGTimelinePeriod.getTimelineLabel());
        createView.m37179f(eGTimelinePeriod.getState());
        createView.setGravity(16);
        createView.setMaxLines(2);
        createView.setEllipsize(TextUtils.TruncateAt.END);
        ConstraintLayout.C3708b c3708b = new ConstraintLayout.C3708b(-2, -2);
        Resources resources = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM242521a = C77262a.m242521a(resources, C18515R.dimen.sizing__3x);
        Resources resources2 = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        c3708b.setMargins(iM242521a, 0, C77262a.m242521a(resources2, C18515R.dimen.sizing__5x), 0);
        eGTimelineView.addView(createView, c3708b);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m37185E(EGTimelineView eGTimelineView, TextView createView) {
        Intrinsics.checkNotNullParameter(createView, "$this$createView");
        createView.setId(View.generateViewId());
        createView.setVisibility(4);
        ConstraintLayout.C3708b c3708b = new ConstraintLayout.C3708b(-2, -2);
        Resources resources = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM242521a = C77262a.m242521a(resources, C18515R.dimen.sizing__16x);
        Resources resources2 = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        c3708b.setMargins(iM242521a, 0, C77262a.m242521a(resources2, C18515R.dimen.sizing__4x__half), 0);
        eGTimelineView.addView(createView, c3708b);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final boolean m37195t(int i14) {
        return i14 == 0;
    }

    /* renamed from: u */
    public static final boolean m37196u(List<EGTimelinePeriod> list, int i14) {
        return i14 == list.size() - 1;
    }

    /* renamed from: v */
    public static final boolean m37197v(List<EGTimelinePeriod> list, int i14) {
        return list.get(i14 - 1).getState() == EnumC78871l.f323630d;
    }

    /* renamed from: w */
    public static final Unit m37198w(EGTimelinePeriod eGTimelinePeriod, EGTimelineView eGTimelineView, View createView) {
        Intrinsics.checkNotNullParameter(createView, "$this$createView");
        createView.setId(View.generateViewId());
        createView.setBackgroundResource(eGTimelinePeriod.getState() == EnumC78871l.f323630d ? C9494R.drawable.bg_timeline_line_selected : C9494R.drawable.bg_timeline_line);
        Resources resources = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM242521a = C77262a.m242521a(resources, C18515R.dimen.sizing__16x);
        Resources resources2 = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        eGTimelineView.addView(createView, new ConstraintLayout.C3708b(C77262a.m242521a(resources2, C18515R.dimen.sizing__1x), iM242521a));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m37199x(int i14, EGTimelineView eGTimelineView, List list, View createView) {
        Intrinsics.checkNotNullParameter(createView, "$this$createView");
        createView.setId(View.generateViewId());
        createView.setBackgroundResource(C9494R.drawable.bg_timeline_dot);
        createView.setSelected(m37197v(list, i14));
        Resources resources = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM242521a = C77262a.m242521a(resources, C18515R.dimen.sizing__3x);
        Resources resources2 = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        eGTimelineView.addView(createView, new ConstraintLayout.C3708b(iM242521a, C77262a.m242521a(resources2, C18515R.dimen.sizing__3x)));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m37200y(EGTimelinePeriod eGTimelinePeriod, final EGTimelineView eGTimelineView, final TextView textView, final TextView createView) {
        Intrinsics.checkNotNullParameter(createView, "$this$createView");
        createView.setId(View.generateViewId());
        String date = eGTimelinePeriod.getDate();
        if (date == null) {
            date = eGTimelinePeriod.getTimelineLabel();
        }
        createView.setText(date);
        createView.setTextAppearance(C9494R.style.DateStyle);
        if (eGTimelinePeriod.getState() == EnumC78871l.f323631e) {
            createView.setTextAppearance(C9494R.style.DateStylePast);
        }
        createView.setGravity(8388613);
        createView.setMaxLines(2);
        createView.setEllipsize(TextUtils.TruncateAt.END);
        ConstraintLayout.C3708b c3708b = new ConstraintLayout.C3708b(-2, -2);
        Resources resources = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        int iM242521a = C77262a.m242521a(resources, C18515R.dimen.sizing__16x);
        Resources resources2 = createView.getResources();
        Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
        c3708b.setMargins(iM242521a, 0, C77262a.m242521a(resources2, C18515R.dimen.sizing__4x__half), 0);
        eGTimelineView.addView(createView, c3708b);
        createView.post(new Runnable() { // from class: w43.k
            @Override // java.lang.Runnable
            public final void run() {
                EGTimelineView.m37201z(this.f323627d, textView, createView);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m37201z(EGTimelineView eGTimelineView, TextView textView, TextView textView2) {
        eGTimelineView.m37202F(textView, textView2.getLineCount());
    }

    @SuppressLint({"ResourceType"})
    /* renamed from: F */
    public final void m37202F(TextView blankTimelineTextView, int lineCount) {
        if (lineCount > 1) {
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            blankTimelineTextView.setPadding(0, 0, 0, C77262a.m242521a(resources, C18515R.dimen.sizing__2x));
        }
    }

    /* renamed from: k */
    public final void m37203k(C3714c set, TextView blankTimelineTextView, View line) {
        set.m16093q(blankTimelineTextView.getId(), 3, line.getId(), 4);
        set.m16093q(blankTimelineTextView.getId(), 4, line.getId(), 4);
        set.m16093q(blankTimelineTextView.getId(), 7, line.getId(), 6);
        set.m16093q(blankTimelineTextView.getId(), 6, 0, 6);
    }

    /* renamed from: l */
    public final void m37204l(C3714c set, TextView blankTimelineTextView, View line) {
        set.m16093q(blankTimelineTextView.getId(), 3, line.getId(), 3);
        set.m16093q(blankTimelineTextView.getId(), 4, line.getId(), 4);
        set.m16093q(blankTimelineTextView.getId(), 6, line.getId(), 7);
        set.m16093q(blankTimelineTextView.getId(), 7, 0, 7);
    }

    /* renamed from: m */
    public final void m37205m(C3714c set, TextView checkInLabel, TextView timelineLabel, View line) {
        set.m16093q(checkInLabel.getId(), 3, timelineLabel.getId(), 4);
        set.m16093q(checkInLabel.getId(), 7, line.getId(), 6);
        set.m16093q(checkInLabel.getId(), 6, 0, 6);
        set.m16080N(checkInLabel.getId(), 1.0f);
        set.m16081O(checkInLabel.getId(), 2);
        set.m16096t(checkInLabel.getId(), true);
    }

    /* renamed from: n */
    public final void m37206n(C3714c set, TextView timelineLabel, TextView blankTimelineTextView, View line) {
        set.m16093q(timelineLabel.getId(), 3, blankTimelineTextView.getId(), 3);
        set.m16093q(timelineLabel.getId(), 7, line.getId(), 6);
        set.m16093q(timelineLabel.getId(), 6, 0, 6);
        set.m16080N(timelineLabel.getId(), 1.0f);
        set.m16081O(timelineLabel.getId(), 2);
        set.m16096t(timelineLabel.getId(), true);
    }

    /* renamed from: o */
    public final void m37207o(C3714c set, View dot, View line) {
        set.m16093q(dot.getId(), 3, line.getId(), 3);
        set.m16093q(dot.getId(), 4, line.getId(), 3);
        set.m16093q(dot.getId(), 6, line.getId(), 6);
        set.m16093q(dot.getId(), 7, line.getId(), 7);
    }

    /* renamed from: p */
    public final void m37208p(C3714c set, View lastDot, View line) {
        set.m16093q(lastDot.getId(), 3, line.getId(), 4);
        set.m16093q(lastDot.getId(), 4, line.getId(), 4);
        set.m16093q(lastDot.getId(), 6, line.getId(), 6);
        set.m16093q(lastDot.getId(), 7, line.getId(), 7);
    }

    /* renamed from: q */
    public final void m37209q(C3714c set, View newLine, View lastLine, boolean isFirst) {
        if (isFirst) {
            set.m16093q(newLine.getId(), 3, 0, 3);
        } else if (lastLine != null) {
            set.m16093q(newLine.getId(), 3, lastLine.getId(), 4);
        }
        set.m16093q(newLine.getId(), 6, 0, 6);
        set.m16093q(newLine.getId(), 7, 0, 7);
    }

    /* renamed from: r */
    public final void m37210r(C3714c set, TextView timelineLabel, TextView blankTimelineTextView, View line) {
        set.m16093q(timelineLabel.getId(), 3, blankTimelineTextView.getId(), 3);
        set.m16093q(timelineLabel.getId(), 6, line.getId(), 7);
        set.m16093q(timelineLabel.getId(), 7, 0, 7);
        set.m16080N(timelineLabel.getId(), 0.0f);
        set.m16081O(timelineLabel.getId(), 2);
        set.m16096t(timelineLabel.getId(), true);
    }

    @NotNull
    /* renamed from: s */
    public final <T extends View> T m37211s(@NotNull Class<T> viewType, @NotNull Function1<? super T, Unit> block) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Intrinsics.checkNotNullParameter(block, "block");
        T tNewInstance = viewType.getConstructor(Context.class).newInstance(getContext());
        Intrinsics.m123812g(tNewInstance);
        block.invoke(tNewInstance);
        return tNewInstance;
    }

    @SuppressLint({"ResourceType"})
    public final void setTimeline(@NotNull List<EGTimelinePeriod> periods) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        String date;
        String dateLabel;
        final List<EGTimelinePeriod> periods2 = periods;
        Intrinsics.checkNotNullParameter(periods2, "periods");
        removeAllViews();
        final int i14 = 0;
        View view = null;
        for (Object obj : periods2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            final EGTimelinePeriod eGTimelinePeriod = (EGTimelinePeriod) obj;
            C3714c c3714c = new C3714c();
            View viewM37211s = m37211s(View.class, new Function1() { // from class: w43.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGTimelineView.m37198w(eGTimelinePeriod, this, (View) obj2);
                }
            });
            View viewM37211s2 = !m37195t(i14) ? m37211s(View.class, new Function1() { // from class: w43.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGTimelineView.m37199x(i14, this, periods2, (View) obj2);
                }
            }) : null;
            View viewM37211s3 = m37196u(periods2, i14) ? m37211s(View.class, new Function1() { // from class: w43.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGTimelineView.m37182B(eGTimelinePeriod, this, (View) obj2);
                }
            }) : null;
            EGTimelineTextView eGTimelineTextView = (EGTimelineTextView) m37211s(EGTimelineTextView.class, new Function1() { // from class: w43.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGTimelineView.m37183C(eGTimelinePeriod, this, (EGTimelineTextView) obj2);
                }
            });
            EGTimelineTextView eGTimelineTextView2 = (EGTimelineTextView) m37211s(EGTimelineTextView.class, new Function1() { // from class: w43.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGTimelineView.m37184D(eGTimelinePeriod, this, (EGTimelineTextView) obj2);
                }
            });
            final TextView textView = (TextView) m37211s(TextView.class, new Function1() { // from class: w43.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGTimelineView.m37185E(this.f323621d, (TextView) obj2);
                }
            });
            TextView textView2 = (TextView) m37211s(TextView.class, new Function1() { // from class: w43.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGTimelineView.m37200y(eGTimelinePeriod, this, textView, (TextView) obj2);
                }
            });
            View viewM37211s4 = (!m37196u(periods2, i14) || (date = eGTimelinePeriod.getDate()) == null || date.length() == 0 || (dateLabel = eGTimelinePeriod.getDateLabel()) == null || dateLabel.length() == 0) ? null : m37211s(TextView.class, new Function1() { // from class: w43.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return EGTimelineView.m37181A(eGTimelinePeriod, this, (TextView) obj2);
                }
            });
            c3714c.m16090n(this);
            m37209q(c3714c, viewM37211s, view, m37195t(i14));
            if (viewM37211s2 != null) {
                m37207o(c3714c, viewM37211s2, viewM37211s);
            }
            if (viewM37211s3 != null) {
                m37208p(c3714c, viewM37211s3, viewM37211s);
            }
            m37204l(c3714c, eGTimelineTextView, viewM37211s);
            m37210r(c3714c, eGTimelineTextView2, eGTimelineTextView, viewM37211s);
            m37203k(c3714c, textView, viewM37211s);
            m37206n(c3714c, textView2, textView, viewM37211s);
            TextView textView3 = (TextView) viewM37211s4;
            if (textView3 != null) {
                m37205m(c3714c, textView3, textView2, viewM37211s);
            }
            c3714c.m16086i(this);
            periods2 = periods;
            i14 = i15;
            view = viewM37211s;
        }
    }

    public /* synthetic */ EGTimelineView(Context context, AttributeSet attributeSet, int i14, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i15 & 2) != 0 ? null : attributeSet, (i15 & 4) != 0 ? 0 : i14);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public EGTimelineView(@NotNull Context context, AttributeSet attributeSet, int i14) {
        super(context, attributeSet, i14);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
