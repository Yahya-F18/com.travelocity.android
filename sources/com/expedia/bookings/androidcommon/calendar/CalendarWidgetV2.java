package com.expedia.bookings.androidcommon.calendar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.Constants;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: CalendarWidgetV2.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0007¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0017\u0010\nJ\r\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0018\u0010\nJ\u000f\u0010\u0019\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0019\u0010\nR%\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001b*\u0004\u0018\u00010\b0\b0\u001a8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010!\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0016\u0010%\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/CalendarWidgetV2;", "Lcom/eg/android/ui/components/input/UDSFormField;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "setup", "()V", "Landroidx/fragment/app/l;", "dialogFragment", "showDialog", "(Landroidx/fragment/app/l;)V", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "getViewModel", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "vm", "setViewModel", "(Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;)V", "show", "hide", "onAttachedToWindow", "showCalendarDialog", "onDetachedFromWindow", "Lvt3/b;", "kotlin.jvm.PlatformType", "calendarWidgetClickObservable", "Lvt3/b;", "getCalendarWidgetClickObservable", "()Lvt3/b;", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "getCompositeDisposable", "()Lxs3/b;", "viewModel", "Lcom/expedia/bookings/androidcommon/calendar/CalendarViewModel;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class CalendarWidgetV2 extends UDSFormField {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Unit> calendarWidgetClickObservable;

    @NotNull
    private final C83961b compositeDisposable;
    private CalendarViewModel viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CalendarWidgetV2(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        C78332b<Unit> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.calendarWidgetClickObservable = c78332bM246056c;
        this.compositeDisposable = new C83961b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit onAttachedToWindow$lambda$0(CalendarWidgetV2 calendarWidgetV2, View view) {
        calendarWidgetV2.showCalendarDialog();
        C78332b<Unit> c78332b = calendarWidgetV2.calendarWidgetClickObservable;
        Unit unit = Unit.f159932a;
        c78332b.onNext(unit);
        return unit;
    }

    private final void setup() {
        CalendarViewModel calendarViewModel = this.viewModel;
        if (calendarViewModel != null) {
            CalendarViewModel calendarViewModel2 = null;
            if (calendarViewModel == null) {
                Intrinsics.m123828w("viewModel");
                calendarViewModel = null;
            }
            InterfaceC83962c interfaceC83962cSubscribe = calendarViewModel.getDateTextObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2.setup.1
                @Override // zs3.InterfaceC88517g
                public final void accept(CharSequence charSequence) {
                    CalendarWidgetV2.this.setText(charSequence);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, this.compositeDisposable);
            CalendarViewModel calendarViewModel3 = this.viewModel;
            if (calendarViewModel3 == null) {
                Intrinsics.m123828w("viewModel");
                calendarViewModel3 = null;
            }
            InterfaceC83962c interfaceC83962cSubscribe2 = calendarViewModel3.getLabelTextObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2.setup.2
                @Override // zs3.InterfaceC88517g
                public final void accept(CharSequence charSequence) {
                    CalendarWidgetV2.this.setLabel(charSequence);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, this.compositeDisposable);
            CalendarViewModel calendarViewModel4 = this.viewModel;
            if (calendarViewModel4 == null) {
                Intrinsics.m123828w("viewModel");
                calendarViewModel4 = null;
            }
            InterfaceC83962c interfaceC83962cSubscribe3 = calendarViewModel4.getDateAccessibilityObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2.setup.3
                @Override // zs3.InterfaceC88517g
                public final void accept(CharSequence charSequence) {
                    CalendarWidgetV2.this.setContentDescription(charSequence);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe3, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe3, this.compositeDisposable);
            CalendarViewModel calendarViewModel5 = this.viewModel;
            if (calendarViewModel5 == null) {
                Intrinsics.m123828w("viewModel");
            } else {
                calendarViewModel2 = calendarViewModel5;
            }
            InterfaceC83962c interfaceC83962cSubscribe4 = calendarViewModel2.getA11yFocusSelectDatesObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2.setup.4
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit unit) {
                    ViewExtensionsKt.setAccessibilityHoverFocus(CalendarWidgetV2.this);
                }
            });
            Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe4, "subscribe(...)");
            DisposableExtensionsKt.addTo(interfaceC83962cSubscribe4, this.compositeDisposable);
        }
    }

    private final void showDialog(DialogInterfaceOnCancelListenerC4017l dialogFragment) {
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        dialogFragment.show(supportFragmentManager, Constants.TAG_CALENDAR_DIALOG);
    }

    @NotNull
    public final C78332b<Unit> getCalendarWidgetClickObservable() {
        return this.calendarWidgetClickObservable;
    }

    @NotNull
    public final C83961b getCompositeDisposable() {
        return this.compositeDisposable;
    }

    @NotNull
    public final CalendarViewModel getViewModel() {
        CalendarViewModel calendarViewModel = this.viewModel;
        if (calendarViewModel != null) {
            return calendarViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    public final void hide() {
        onDetachedFromWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewOnClickExtensionsKt.setOnClickListenerWithDebounce(this, new Function1() { // from class: com.expedia.bookings.androidcommon.calendar.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CalendarWidgetV2.onAttachedToWindow$lambda$0(this.f47403d, (View) obj);
            }
        });
        setup();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewOnClickExtensionsKt.clearOnClickListener(this);
        this.compositeDisposable.m264282e();
        super.onDetachedFromWindow();
    }

    public final void setViewModel(@NotNull CalendarViewModel vm4) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        this.viewModel = vm4;
        if (isAttachedToWindow()) {
            setup();
        }
    }

    public final void show() {
        onAttachedToWindow();
    }

    public final void showCalendarDialog() {
        CalendarViewModel calendarViewModel = this.viewModel;
        if (calendarViewModel == null) {
            Intrinsics.m123828w("viewModel");
            calendarViewModel = null;
        }
        showDialog(calendarViewModel.getNewCalendar());
    }
}
