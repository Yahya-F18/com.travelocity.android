package com.expedia.legacy.search.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.flights.C14424R;
import com.expedia.flights.search.params.FlightServiceClassType;
import com.expedia.legacy.tracking.FlightCabinClassTracking;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import jr3.C37921a;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightCabinClassWidget.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0011R\u001b\u0010\u0019\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\nR\u001b\u0010\u001e\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lcom/expedia/legacy/search/view/FlightCabinClassWidget;", "Lcom/eg/android/ui/components/input/UDSFormField;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/view/View;", "getFlightCabinClassSearchView", "()Landroid/view/View;", "", "showFlightCabinClassDialog", "()V", "Lcom/expedia/legacy/tracking/FlightCabinClassTracking;", "flightsTracking", "initDependencies", "(Lcom/expedia/legacy/tracking/FlightCabinClassTracking;)V", "Lcom/expedia/legacy/tracking/FlightCabinClassTracking;", "getFlightsTracking", "()Lcom/expedia/legacy/tracking/FlightCabinClassTracking;", "setFlightsTracking", "flightCabinClassDialogView$delegate", "Lkotlin/Lazy;", "getFlightCabinClassDialogView", "flightCabinClassDialogView", "Lcom/expedia/legacy/search/view/FlightCabinClassPickerView;", "flightCabinClassView$delegate", "getFlightCabinClassView", "()Lcom/expedia/legacy/search/view/FlightCabinClassPickerView;", "flightCabinClassView", "Landroidx/appcompat/app/c;", "dialog$delegate", "getDialog", "()Landroidx/appcompat/app/c;", "dialog", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightCabinClassWidget extends UDSFormField {
    public static final int $stable = 8;

    /* renamed from: dialog$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy dialog;

    /* renamed from: flightCabinClassDialogView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightCabinClassDialogView;

    /* renamed from: flightCabinClassView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy flightCabinClassView;
    public FlightCabinClassTracking flightsTracking;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightCabinClassWidget(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setOnClickListener(new View.OnClickListener() { // from class: com.expedia.legacy.search.view.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f53130d.showFlightCabinClassDialog();
            }
        });
        this.flightCabinClassDialogView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f53131d.getFlightCabinClassSearchView();
            }
        });
        this.flightCabinClassView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightCabinClassWidget.flightCabinClassView_delegate$lambda$2(this.f53132d, context);
            }
        });
        this.dialog = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.search.view.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FlightCabinClassWidget.dialog_delegate$lambda$6(context, this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogInterfaceC1561c dialog_delegate$lambda$6(Context context, final FlightCabinClassWidget flightCabinClassWidget) {
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setView(flightCabinClassWidget.getFlightCabinClassDialogView());
        uDSAlertDialogBuilder.setPositiveButton((CharSequence) context.getString(C10001R.string.DONE), new DialogInterface.OnClickListener() { // from class: com.expedia.legacy.search.view.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                FlightCabinClassWidget.dialog_delegate$lambda$6$lambda$3(this.f53126d, dialogInterface, i14);
            }
        });
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = uDSAlertDialogBuilder.create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        dialogInterfaceC1561cCreate.setCancelable(true);
        dialogInterfaceC1561cCreate.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.expedia.legacy.search.view.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                FlightCabinClassWidget.dialog_delegate$lambda$6$lambda$4(this.f53128d, dialogInterface);
            }
        });
        dialogInterfaceC1561cCreate.setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.expedia.legacy.search.view.c
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                FlightCabinClassWidget.dialog_delegate$lambda$6$lambda$5(this.f53129a, dialogInterface);
            }
        });
        return dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dialog_delegate$lambda$6$lambda$3(FlightCabinClassWidget flightCabinClassWidget, DialogInterface dialogInterface, int i14) {
        flightCabinClassWidget.getFlightCabinClassView().getManager().getFlightCabinClassObservable().onNext(flightCabinClassWidget.getFlightCabinClassView().getSelectedClass());
        flightCabinClassWidget.getFlightsTracking().trackFlightCabinClassSelect(flightCabinClassWidget.getFlightCabinClassView().getSelectedClass().name());
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dialog_delegate$lambda$6$lambda$4(FlightCabinClassWidget flightCabinClassWidget, DialogInterface dialogInterface) {
        C78332b<Integer> flightSelectedCabinClassIdObservable = flightCabinClassWidget.getFlightCabinClassView().getManager().getFlightSelectedCabinClassIdObservable();
        FlightCabinClassPickerView flightCabinClassView = flightCabinClassWidget.getFlightCabinClassView();
        FlightServiceClassType.CabinCode cabinCodeM246049e = flightCabinClassWidget.getFlightCabinClassView().getManager().getFlightCabinClassObservable().m246049e();
        Intrinsics.m123812g(cabinCodeM246049e);
        flightSelectedCabinClassIdObservable.onNext(Integer.valueOf(flightCabinClassView.getIdByClass(cabinCodeM246049e)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dialog_delegate$lambda$6$lambda$5(FlightCabinClassWidget flightCabinClassWidget, DialogInterface dialogInterface) {
        flightCabinClassWidget.getFlightsTracking().trackFlightCabinClassViewDisplayed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FlightCabinClassPickerView flightCabinClassView_delegate$lambda$2(final FlightCabinClassWidget flightCabinClassWidget, final Context context) {
        final FlightCabinClassPickerView flightCabinClassPickerView = (FlightCabinClassPickerView) flightCabinClassWidget.getFlightCabinClassDialogView().findViewById(C14424R.id.flight_class_view);
        flightCabinClassPickerView.getManager().getFlightCabinClassObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.FlightCabinClassWidget$flightCabinClassView$2$1
            @Override // zs3.InterfaceC88517g
            public final void accept(FlightServiceClassType.CabinCode cabinCode) throws Resources.NotFoundException {
                String string = context.getResources().getString(cabinCode.getResId());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                flightCabinClassWidget.setContentDescription(C37921a.m113653e(context.getResources().getString(C14424R.string.select_preferred_flight_class_cont_desc_TEMPLATE)).m113662l("seatingclass", string).m113657b().toString());
                flightCabinClassWidget.setText(string);
                C78332b<Integer> flightSelectedCabinClassIdObservable = flightCabinClassPickerView.getManager().getFlightSelectedCabinClassIdObservable();
                FlightCabinClassPickerView flightCabinClassPickerView2 = flightCabinClassPickerView;
                Intrinsics.m123812g(cabinCode);
                flightSelectedCabinClassIdObservable.onNext(Integer.valueOf(flightCabinClassPickerView2.getIdByClass(cabinCode)));
            }
        });
        flightCabinClassPickerView.getManager().getFlightSelectedCabinClassIdObservable().subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.search.view.FlightCabinClassWidget$flightCabinClassView$2$2
            @Override // zs3.InterfaceC88517g
            public final void accept(Integer num) {
                RadioGroup radioGroup = flightCabinClassPickerView.getRadioGroup();
                Intrinsics.m123812g(num);
                radioGroup.check(num.intValue());
            }
        });
        return flightCabinClassPickerView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"InflateParams"})
    public final View getFlightCabinClassSearchView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C14424R.layout.widget_flight_cabin_class_search, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @NotNull
    public final DialogInterfaceC1561c getDialog() {
        return (DialogInterfaceC1561c) this.dialog.getValue();
    }

    @NotNull
    public final View getFlightCabinClassDialogView() {
        return (View) this.flightCabinClassDialogView.getValue();
    }

    @NotNull
    public final FlightCabinClassPickerView getFlightCabinClassView() {
        Object value = this.flightCabinClassView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FlightCabinClassPickerView) value;
    }

    @NotNull
    public final FlightCabinClassTracking getFlightsTracking() {
        FlightCabinClassTracking flightCabinClassTracking = this.flightsTracking;
        if (flightCabinClassTracking != null) {
            return flightCabinClassTracking;
        }
        Intrinsics.m123828w("flightsTracking");
        return null;
    }

    public final void initDependencies(@NotNull FlightCabinClassTracking flightsTracking) {
        Intrinsics.checkNotNullParameter(flightsTracking, "flightsTracking");
        setFlightsTracking(flightsTracking);
    }

    public final void setFlightsTracking(@NotNull FlightCabinClassTracking flightCabinClassTracking) {
        Intrinsics.checkNotNullParameter(flightCabinClassTracking, "<set-?>");
        this.flightsTracking = flightCabinClassTracking;
    }

    public final void showFlightCabinClassDialog() {
        getDialog().show();
        View viewFindViewById = getDialog().findViewById(C14424R.id.flight_cabin_class_radioGroup);
        Intrinsics.m123812g(viewFindViewById);
        AccessibilityUtil.delayedFocusToView(viewFindViewById, 250L);
    }
}
