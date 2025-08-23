package com.expedia.android.design.component.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.AbstractC4020m0;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.android.design.component.datepicker.CalendarConstraints;
import com.expedia.android.design.component.datepicker.MaterialCalendar;
import com.expedia.android.design.component.datepicker.utils.MaterialAttributes;
import com.expedia.android.design.databinding.UdsPickerFullscreenBinding;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.material.snackbar.Snackbar;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import gk0.C30306b;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import p397l3.C42822e;
import p423m3.C46023c1;

/* compiled from: UDSDatePicker.kt */
@Metadata(m122959d1 = {"\u0000Ô\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 \u007f*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0003\u0080\u0001\u007fB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u0005J\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0005J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\u001c2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ+\u0010$\u001a\u00020#2\u0006\u0010 \u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\u0005J\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\u0005J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u0005J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020)H\u0016¢\u0006\u0004\b.\u0010,R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00028\u00000/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101R*\u00103\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001028\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R*\u0010:\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u0001098\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R$\u0010A\u001a\u0004\u0018\u00010@8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010D\"\u0004\bE\u0010FR*\u0010H\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010G8\u0016@\u0016X\u0097\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0016\u0010N\u001a\u00020\b8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020P8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010UR\u0018\u0010W\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010X8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010[\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\R\u001e\u0010^\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u0018\u0010a\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010c\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010dR\u0016\u0010f\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bf\u0010gR\u0016\u0010h\u001a\u00020e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bh\u0010gR\u0016\u0010i\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010dR\u0016\u0010j\u001a\u00020#8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bj\u0010dR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bo\u0010pR\u0018\u0010r\u001a\u0004\u0018\u00010q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0014\u0010v\u001a\u00020`8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bt\u0010uR\u0011\u0010y\u001a\u00020S8F¢\u0006\u0006\u001a\u0004\bw\u0010xR\u0011\u0010{\u001a\u00020S8F¢\u0006\u0006\u001a\u0004\bz\u0010xR\u0013\u0010~\u001a\u0004\u0018\u00018\u00008F¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006\u0081\u0001"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "S", "Landroidx/fragment/app/l;", "Lcom/expedia/android/design/component/datepicker/UDSDatePickerListeners;", "<init>", "()V", "Landroid/content/Context;", "context", "", "getThemeResId", "(Landroid/content/Context;)I", "", "updateHeader", "updateHighlightedDateField", "", "enabled", "changeClearButtonStatus", "(Z)V", "", "stylizedStartDate", "(Landroid/content/Context;)Ljava/lang/CharSequence;", "stylizedEndDate", "startPickerFragment", "Landroid/os/Bundle;", "bundle", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "onCreate", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Landroid/view/LayoutInflater;", "layoutInflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onStart", "onStop", "onDestroyView", "Landroid/content/DialogInterface;", "dialogInterface", "onDismiss", "(Landroid/content/DialogInterface;)V", "dialog", "onCancel", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "dateSelector", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;", "positiveButtonClickListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;", "getPositiveButtonClickListener", "()Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;", "setPositiveButtonClickListener", "(Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;)V", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;", "negativeButtonClickListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;", "getNegativeButtonClickListener", "()Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;", "setNegativeButtonClickListener", "(Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;)V", "Landroid/content/DialogInterface$OnDismissListener;", "onDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "getOnDismissListener", "()Landroid/content/DialogInterface$OnDismissListener;", "setOnDismissListener", "(Landroid/content/DialogInterface$OnDismissListener;)V", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "onCancelListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "getOnCancelListener", "()Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "setOnCancelListener", "(Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;)V", "overrideThemeResId", "I", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "calendarConstraints", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "", "positiveButtonText", "Ljava/lang/String;", "bottomMessage", "maxDateRangeExceededMessage", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "customDateTitleProvider", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "shouldAllowDateless", "Z", "Lcom/expedia/android/design/component/datepicker/MaterialCalendar;", "calendar", "Lcom/expedia/android/design/component/datepicker/MaterialCalendar;", "Lcom/expedia/android/design/databinding/UdsPickerFullscreenBinding;", "_binding", "Lcom/expedia/android/design/databinding/UdsPickerFullscreenBinding;", "header", "Landroid/view/View;", "Landroid/widget/TextView;", "startDateSelectionText", "Landroid/widget/TextView;", "endDateSelectionText", "startDateSelectionIndicator", "endDateSelectionIndicator", "Landroid/widget/ImageView;", "arrowIcon", "Landroid/widget/ImageView;", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "calendarTracking", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "getBinding", "()Lcom/expedia/android/design/databinding/UdsPickerFullscreenBinding;", "binding", "getStartDateText", "()Ljava/lang/String;", "startDateText", "getEndDateText", "endDateText", "getSelection", "()Ljava/lang/Object;", "selection", "Companion", "Builder", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UDSDatePicker<S> extends DialogInterfaceOnCancelListenerC4017l implements UDSDatePickerListeners<S> {

    @NotNull
    private static final String BOTTOM_MESSAGE_KEY = "BOTTOM_MESSAGE_KEY";

    @NotNull
    private static final String CALENDAR_CONSTRAINTS_KEY = "CALENDAR_CONSTRAINTS_KEY";

    @NotNull
    private static final String CALENDAR_TRACKING_KEY = "CALENDAR_TRACKING_KEY";

    @NotNull
    private static final String CUSTOM_DATE_TITLE_PROVIDER_KEY = "CUSTOM_DATE_TITLE_PROVIDER_KEY";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final String DATE_SELECTOR_KEY = "DATE_SELECTOR_KEY";

    @NotNull
    private static final String OVERRIDE_THEME_RES_ID = "OVERRIDE_THEME_RES_ID";

    @NotNull
    private static final String OVER_MAX_RANGE_MESSAGE_KEY = "OVER_MAX_RANGE_MESSAGE_KEY";

    @NotNull
    private static final String POSITIVE_BUTTON_TEXT_KEY = "POSITIVE_BUTTON_TEXT_KEY";

    @NotNull
    private static final String SHOULD_ALLOW_DATELESS = "SHOULD_ALLOW_DATELESS";
    private UdsPickerFullscreenBinding _binding;
    private ImageView arrowIcon;
    private String bottomMessage;
    private MaterialCalendar<S> calendar;
    private CalendarConstraints calendarConstraints;
    private CalendarTracking calendarTracking;
    private CustomDateTitleProvider customDateTitleProvider;
    private DateSelector<S> dateSelector;
    private View endDateSelectionIndicator;
    private TextView endDateSelectionText;
    private View header;
    private String maxDateRangeExceededMessage;
    private UDSPickerOnNegativeButtonClickListener<S> negativeButtonClickListener;
    private UDSPickerOnCancelListener<S> onCancelListener;
    private DialogInterface.OnDismissListener onDismissListener;
    private int overrideThemeResId;
    private UDSPickerOnPositiveButtonClickListener<S> positiveButtonClickListener;
    private String positiveButtonText;
    private boolean shouldAllowDateless;
    private View startDateSelectionIndicator;
    private TextView startDateSelectionText;
    private UDSToolbar toolbar;

    /* compiled from: UDSDatePicker.kt */
    @Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 X*\u0004\b\u0001\u0010\u00012\u00020\u0002:\u0001XB\u0017\b\u0002\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010A\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0015\u001a\u00028\u0001¢\u0006\u0002\u0010BJ\u0016\u0010C\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\b\u0001\u0010D\u001a\u00020\nJ\u0016\u0010E\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010F\u001a\u0004\u0018\u00010\u0010J&\u0010G\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\u001c2\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00010.J\u000e\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u001cJ\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u000100J\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\f\u0010I\u001a\b\u0012\u0004\u0012\u00028\u000102J\u0014\u0010O\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010I\u001a\u000204J\u0016\u0010P\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010Q\u001a\u0004\u0018\u00010(J\u0014\u0010R\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010S\u001a\u00020<J\f\u0010T\u001a\b\u0012\u0004\u0012\u00028\u00010UJ\b\u0010V\u001a\u00020WH\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u0004\u0018\u00018\u0001X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u001a\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010!\u001a\u0004\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\u001c\u0010$\u001a\u0004\u0018\u00010\u001cX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0016\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010/\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u00101\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u00105\u001a\u000206X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010;\u001a\u00020<X\u0080.¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@¨\u0006Y"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;", "S", "", "dateSelector", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "<init>", "(Lcom/expedia/android/design/component/datepicker/DateSelector;)V", "getDateSelector$design_release", "()Lcom/expedia/android/design/component/datepicker/DateSelector;", "overrideThemeResId", "", "getOverrideThemeResId$design_release", "()I", "setOverrideThemeResId$design_release", "(I)V", "calendarConstraints", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "getCalendarConstraints$design_release", "()Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "setCalendarConstraints$design_release", "(Lcom/expedia/android/design/component/datepicker/CalendarConstraints;)V", "selection", "getSelection$design_release", "()Ljava/lang/Object;", "setSelection$design_release", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "positiveButtonText", "", "getPositiveButtonText$design_release", "()Ljava/lang/String;", "setPositiveButtonText$design_release", "(Ljava/lang/String;)V", "bottomMessage", "getBottomMessage$design_release", "setBottomMessage$design_release", "maxDateRangeExceededMessage", "getMaxDateRangeExceededMessage$design_release", "setMaxDateRangeExceededMessage$design_release", "customDateTitleProvider", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "getCustomDateTitleProvider$design_release", "()Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "setCustomDateTitleProvider$design_release", "(Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;)V", "positiveButtonListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnPositiveButtonClickListener;", "onNegativeButtonClickListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnNegativeButtonClickListener;", "onCancelListener", "Lcom/expedia/android/design/component/datepicker/UDSPickerOnCancelListener;", "onDismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "shouldAllowDateless", "", "getShouldAllowDateless$design_release", "()Z", "setShouldAllowDateless$design_release", "(Z)V", "calendarTracking", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "getCalendarTracking$design_release", "()Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "setCalendarTracking$design_release", "(Lcom/expedia/android/design/component/datepicker/CalendarTracking;)V", "setSelection", "(Ljava/lang/Object;)Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;", "setTheme", "themeResId", "setCalendarConstraints", "bounds", "setPositiveButton", TextNodeElement.JSON_PROPERTY_TEXT, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setBottomMessage", "", GrowthMobileProviderImpl.MESSAGE, "setNegativeButtonClickListener", "setOnCancelListener", "setOnDismissListener", "setCustomDateTitleProvider", "provider", "setCalendarTracking", "tracking", "build", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "createDefaultOpenAt", "Lcom/expedia/android/design/component/datepicker/Month;", "Companion", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @UDSCalendarMarker
    public static final class Builder<S> {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private String bottomMessage;
        private CalendarConstraints calendarConstraints;
        public CalendarTracking calendarTracking;
        private CustomDateTitleProvider customDateTitleProvider;

        @NotNull
        private final DateSelector<S> dateSelector;
        private String maxDateRangeExceededMessage;
        private UDSPickerOnCancelListener<S> onCancelListener;
        private DialogInterface.OnDismissListener onDismissListener;
        private UDSPickerOnNegativeButtonClickListener<S> onNegativeButtonClickListener;
        private int overrideThemeResId;
        private UDSPickerOnPositiveButtonClickListener<S> positiveButtonListener;
        private String positiveButtonText;
        private S selection;
        private boolean shouldAllowDateless;

        /* compiled from: UDSDatePicker.kt */
        @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJq\u0010\u0013\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00120\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder$Companion;", "", "<init>", "()V", "", "startDatePlaceHolderText", "", "verifySelectionComplete", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;", "", "datePicker", "(Ljava/lang/String;Z)Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;", "endDatePlaceHolderText", "maxSelectionDuration", "isSameDaySelectedEnabled", "requireEndDate", "maxDateRangeExceededMessage", "shouldAllowDateless", "Ll3/e;", "dateRangePicker", "(Ljava/lang/String;Ljava/lang/String;JZZZLjava/lang/String;Z)Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public static /* synthetic */ Builder datePicker$default(Companion companion, String str, boolean z14, int i14, Object obj) {
                if ((i14 & 2) != 0) {
                    z14 = false;
                }
                return companion.datePicker(str, z14);
            }

            @NotNull
            public final Builder<Long> datePicker(@NotNull String startDatePlaceHolderText, boolean verifySelectionComplete) {
                Intrinsics.checkNotNullParameter(startDatePlaceHolderText, "startDatePlaceHolderText");
                return new Builder<>(new SingleDateSelector(startDatePlaceHolderText, verifySelectionComplete, null), null);
            }

            @NotNull
            public final Builder<C42822e<Long, Long>> dateRangePicker(@NotNull String startDatePlaceHolderText, @NotNull String endDatePlaceHolderText, long maxSelectionDuration, boolean isSameDaySelectedEnabled, boolean requireEndDate, boolean verifySelectionComplete, String maxDateRangeExceededMessage, boolean shouldAllowDateless) {
                Intrinsics.checkNotNullParameter(startDatePlaceHolderText, "startDatePlaceHolderText");
                Intrinsics.checkNotNullParameter(endDatePlaceHolderText, "endDatePlaceHolderText");
                Builder<C42822e<Long, Long>> builder = new Builder<>(new RangeDateSelector(startDatePlaceHolderText, endDatePlaceHolderText, maxSelectionDuration, isSameDaySelectedEnabled, requireEndDate, verifySelectionComplete, null, null, null, 256, null), null);
                builder.setMaxDateRangeExceededMessage$design_release(maxDateRangeExceededMessage);
                builder.setShouldAllowDateless$design_release(shouldAllowDateless);
                return builder;
            }

            private Companion() {
            }
        }

        public /* synthetic */ Builder(DateSelector dateSelector, DefaultConstructorMarker defaultConstructorMarker) {
            this(dateSelector);
        }

        private final Month createDefaultOpenAt() {
            CalendarConstraints calendarConstraints = this.calendarConstraints;
            Intrinsics.m123812g(calendarConstraints);
            long j14 = calendarConstraints.getStart().timeInMillis;
            CalendarConstraints calendarConstraints2 = this.calendarConstraints;
            Intrinsics.m123812g(calendarConstraints2);
            long j15 = calendarConstraints2.getEnd().timeInMillis;
            if (!this.dateSelector.getSelectedDays().isEmpty()) {
                Long next = this.dateSelector.getSelectedDays().iterator().next();
                Intrinsics.m123812g(next);
                long jLongValue = next.longValue();
                if (j14 <= jLongValue && jLongValue <= j15) {
                    Month monthCreate = Month.create(jLongValue);
                    Intrinsics.checkNotNullExpressionValue(monthCreate, "create(...)");
                    return monthCreate;
                }
            }
            long jThisMonthInUtcMilliseconds = UDSDatePicker.INSTANCE.thisMonthInUtcMilliseconds();
            if (j14 <= jThisMonthInUtcMilliseconds && jThisMonthInUtcMilliseconds <= j15) {
                j14 = jThisMonthInUtcMilliseconds;
            }
            Month monthCreate2 = Month.create(j14);
            Intrinsics.checkNotNullExpressionValue(monthCreate2, "create(...)");
            return monthCreate2;
        }

        public static /* synthetic */ Builder setPositiveButton$default(Builder builder, String str, UDSPickerOnPositiveButtonClickListener uDSPickerOnPositiveButtonClickListener, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = null;
            }
            return builder.setPositiveButton(str, uDSPickerOnPositiveButtonClickListener);
        }

        @NotNull
        public final UDSDatePicker<S> build() {
            if (this.calendarConstraints == null) {
                this.calendarConstraints = new CalendarConstraints.Builder().build();
            }
            S s14 = this.selection;
            if (s14 != null) {
                DateSelector<S> dateSelector = this.dateSelector;
                Intrinsics.m123812g(s14);
                dateSelector.setSelection(s14);
            }
            CalendarConstraints calendarConstraints = this.calendarConstraints;
            Intrinsics.m123812g(calendarConstraints);
            if (calendarConstraints.getOpenAt() == null) {
                CalendarConstraints calendarConstraints2 = this.calendarConstraints;
                Intrinsics.m123812g(calendarConstraints2);
                calendarConstraints2.setOpenAt$design_release(createDefaultOpenAt());
            }
            return UDSDatePicker.INSTANCE.newInstance$design_release(this, new DatePickerLifecycleObserver<>(this.positiveButtonListener, this.onNegativeButtonClickListener, this.onCancelListener, this.onDismissListener));
        }

        /* renamed from: getBottomMessage$design_release, reason: from getter */
        public final String getBottomMessage() {
            return this.bottomMessage;
        }

        /* renamed from: getCalendarConstraints$design_release, reason: from getter */
        public final CalendarConstraints getCalendarConstraints() {
            return this.calendarConstraints;
        }

        @NotNull
        public final CalendarTracking getCalendarTracking$design_release() {
            CalendarTracking calendarTracking = this.calendarTracking;
            if (calendarTracking != null) {
                return calendarTracking;
            }
            Intrinsics.m123828w("calendarTracking");
            return null;
        }

        /* renamed from: getCustomDateTitleProvider$design_release, reason: from getter */
        public final CustomDateTitleProvider getCustomDateTitleProvider() {
            return this.customDateTitleProvider;
        }

        @NotNull
        public final DateSelector<S> getDateSelector$design_release() {
            return this.dateSelector;
        }

        /* renamed from: getMaxDateRangeExceededMessage$design_release, reason: from getter */
        public final String getMaxDateRangeExceededMessage() {
            return this.maxDateRangeExceededMessage;
        }

        /* renamed from: getOverrideThemeResId$design_release, reason: from getter */
        public final int getOverrideThemeResId() {
            return this.overrideThemeResId;
        }

        /* renamed from: getPositiveButtonText$design_release, reason: from getter */
        public final String getPositiveButtonText() {
            return this.positiveButtonText;
        }

        public final S getSelection$design_release() {
            return this.selection;
        }

        /* renamed from: getShouldAllowDateless$design_release, reason: from getter */
        public final boolean getShouldAllowDateless() {
            return this.shouldAllowDateless;
        }

        public final void setBottomMessage(@NotNull String message) {
            Intrinsics.checkNotNullParameter(message, "message");
            this.bottomMessage = message;
        }

        public final void setBottomMessage$design_release(String str) {
            this.bottomMessage = str;
        }

        @NotNull
        public final Builder<S> setCalendarConstraints(CalendarConstraints bounds) {
            this.calendarConstraints = bounds;
            return this;
        }

        public final void setCalendarConstraints$design_release(CalendarConstraints calendarConstraints) {
            this.calendarConstraints = calendarConstraints;
        }

        @NotNull
        public final Builder<S> setCalendarTracking(@NotNull CalendarTracking tracking) {
            Intrinsics.checkNotNullParameter(tracking, "tracking");
            setCalendarTracking$design_release(tracking);
            return this;
        }

        public final void setCalendarTracking$design_release(@NotNull CalendarTracking calendarTracking) {
            Intrinsics.checkNotNullParameter(calendarTracking, "<set-?>");
            this.calendarTracking = calendarTracking;
        }

        @NotNull
        public final Builder<S> setCustomDateTitleProvider(CustomDateTitleProvider provider) {
            this.customDateTitleProvider = provider;
            return this;
        }

        public final void setCustomDateTitleProvider$design_release(CustomDateTitleProvider customDateTitleProvider) {
            this.customDateTitleProvider = customDateTitleProvider;
        }

        public final void setMaxDateRangeExceededMessage$design_release(String str) {
            this.maxDateRangeExceededMessage = str;
        }

        @NotNull
        public final Builder<S> setNegativeButtonClickListener(@NotNull UDSPickerOnNegativeButtonClickListener<S> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onNegativeButtonClickListener = listener;
            return this;
        }

        @NotNull
        public final Builder<S> setOnCancelListener(@NotNull UDSPickerOnCancelListener<S> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onCancelListener = listener;
            return this;
        }

        @NotNull
        public final Builder<S> setOnDismissListener(@NotNull DialogInterface.OnDismissListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.onDismissListener = listener;
            return this;
        }

        public final void setOverrideThemeResId$design_release(int i14) {
            this.overrideThemeResId = i14;
        }

        @NotNull
        public final Builder<S> setPositiveButton(String text, @NotNull UDSPickerOnPositiveButtonClickListener<S> listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.positiveButtonText = text;
            this.positiveButtonListener = listener;
            return this;
        }

        public final void setPositiveButtonText$design_release(String str) {
            this.positiveButtonText = str;
        }

        @NotNull
        public final Builder<S> setSelection(S selection) {
            this.selection = selection;
            return this;
        }

        public final void setSelection$design_release(S s14) {
            this.selection = s14;
        }

        public final void setShouldAllowDateless$design_release(boolean z14) {
            this.shouldAllowDateless = z14;
        }

        @NotNull
        public final Builder<S> setTheme(int themeResId) {
            this.overrideThemeResId = themeResId;
            return this;
        }

        private Builder(DateSelector<S> dateSelector) {
            this.dateSelector = dateSelector;
        }
    }

    /* compiled from: UDSDatePicker.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ5\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0012\"\u0004\b\u0001\u0010\u00132\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00130\u00152\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00130\u0017H\u0000¢\u0006\u0002\b\u0018J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0007J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006 "}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Companion;", "", "<init>", "()V", UDSDatePicker.OVERRIDE_THEME_RES_ID, "", UDSDatePicker.DATE_SELECTOR_KEY, UDSDatePicker.CALENDAR_CONSTRAINTS_KEY, UDSDatePicker.POSITIVE_BUTTON_TEXT_KEY, UDSDatePicker.BOTTOM_MESSAGE_KEY, UDSDatePicker.CUSTOM_DATE_TITLE_PROVIDER_KEY, UDSDatePicker.CALENDAR_TRACKING_KEY, UDSDatePicker.OVER_MAX_RANGE_MESSAGE_KEY, UDSDatePicker.SHOULD_ALLOW_DATELESS, "todayInUtcMilliseconds", "", "thisMonthInUtcMilliseconds", "newInstance", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "S", UrlParamsAndKeys.optionsParam, "Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;", "observer", "Lcom/expedia/android/design/component/datepicker/DatePickerLifecycleObserver;", "newInstance$design_release", "isNestedScrollable", "", "context", "Landroid/content/Context;", "readMaterialCalendarStyleBoolean", "attributeResId", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final boolean readMaterialCalendarStyleBoolean(Context context, int attributeResId) throws Resources.NotFoundException {
            int i14 = C18376R.attr.materialCalendarStyle;
            String canonicalName = MaterialCalendar.class.getCanonicalName();
            Intrinsics.m123812g(canonicalName);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(MaterialAttributes.resolveOrThrow(context, i14, canonicalName), new int[]{attributeResId});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            boolean z14 = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            return z14;
        }

        @JvmStatic
        public final boolean isNestedScrollable(@NotNull Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return readMaterialCalendarStyleBoolean(context, C18376R.attr.nestedScrollable);
        }

        @NotNull
        public final <S> UDSDatePicker<S> newInstance$design_release(@NotNull Builder<S> options, @NotNull DatePickerLifecycleObserver<S> observer) {
            Intrinsics.checkNotNullParameter(options, "options");
            Intrinsics.checkNotNullParameter(observer, "observer");
            UDSDatePicker<S> uDSDatePicker = new UDSDatePicker<>();
            uDSDatePicker.setArguments(C33545c.m99648b(TuplesKt.m122991a(UDSDatePicker.OVERRIDE_THEME_RES_ID, Integer.valueOf(options.getOverrideThemeResId())), TuplesKt.m122991a(UDSDatePicker.DATE_SELECTOR_KEY, options.getDateSelector$design_release()), TuplesKt.m122991a(UDSDatePicker.CALENDAR_CONSTRAINTS_KEY, options.getCalendarConstraints()), TuplesKt.m122991a(UDSDatePicker.POSITIVE_BUTTON_TEXT_KEY, options.getPositiveButtonText()), TuplesKt.m122991a(UDSDatePicker.BOTTOM_MESSAGE_KEY, options.getBottomMessage()), TuplesKt.m122991a(UDSDatePicker.CUSTOM_DATE_TITLE_PROVIDER_KEY, options.getCustomDateTitleProvider()), TuplesKt.m122991a(UDSDatePicker.CALENDAR_TRACKING_KEY, options.getCalendarTracking$design_release()), TuplesKt.m122991a(UDSDatePicker.OVER_MAX_RANGE_MESSAGE_KEY, options.getMaxDateRangeExceededMessage()), TuplesKt.m122991a(UDSDatePicker.SHOULD_ALLOW_DATELESS, Boolean.valueOf(options.getShouldAllowDateless()))));
            uDSDatePicker.getLifecycle().mo18743a(observer);
            return uDSDatePicker;
        }

        public final long thisMonthInUtcMilliseconds() {
            return Month.current().timeInMillis;
        }

        public final long todayInUtcMilliseconds() {
            return UtcDates.getTodayCalendar().getTimeInMillis();
        }

        private Companion() {
        }
    }

    private final void changeClearButtonStatus(boolean enabled) {
        UDSToolbar uDSToolbar = this.toolbar;
        if (uDSToolbar == null) {
            Intrinsics.m123828w("toolbar");
            uDSToolbar = null;
        }
        uDSToolbar.setRightActionEnable(enabled);
    }

    private final UdsPickerFullscreenBinding getBinding() {
        UdsPickerFullscreenBinding udsPickerFullscreenBinding = this._binding;
        Intrinsics.m123812g(udsPickerFullscreenBinding);
        return udsPickerFullscreenBinding;
    }

    private final int getThemeResId(Context context) {
        int i14 = this.overrideThemeResId;
        if (i14 != 0) {
            return i14;
        }
        DateSelector<S> dateSelector = this.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        return dateSelector.getDefaultThemeResId(context);
    }

    @JvmStatic
    public static final boolean isNestedScrollable(@NotNull Context context) {
        return INSTANCE.isNestedScrollable(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$0(UDSDatePicker uDSDatePicker, View view) {
        DateSelector<S> dateSelector = uDSDatePicker.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        dateSelector.setDateSelectionIndicatorField(DateSelectionIndicatorField.START_DATE);
        uDSDatePicker.updateHighlightedDateField();
        CalendarTracking calendarTracking = uDSDatePicker.calendarTracking;
        if (calendarTracking != null) {
            calendarTracking.trackCalendarStartDateTabClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$1(UDSDatePicker uDSDatePicker, View view) {
        DateSelector<S> dateSelector = uDSDatePicker.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        dateSelector.setDateSelectionIndicatorField(DateSelectionIndicatorField.END_DATE);
        uDSDatePicker.updateHighlightedDateField();
        CalendarTracking calendarTracking = uDSDatePicker.calendarTracking;
        if (calendarTracking != null) {
            calendarTracking.trackCalendarEndDateTabClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$4(UDSDatePicker uDSDatePicker, View view) {
        UDSPickerOnPositiveButtonClickListener positiveButtonClickListener;
        DateSelector<S> dateSelector = uDSDatePicker.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        S selection = dateSelector.getSelectedItem();
        if (selection != null && (positiveButtonClickListener = uDSDatePicker.getPositiveButtonClickListener()) != null) {
            positiveButtonClickListener.onPositiveButtonClick(selection);
        }
        CalendarTracking calendarTracking = uDSDatePicker.calendarTracking;
        if (calendarTracking != null) {
            calendarTracking.trackCalendarDoneClicked();
        }
        uDSDatePicker.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$5(UDSDatePicker uDSDatePicker, View view) {
        UDSPickerOnNegativeButtonClickListener negativeButtonClickListener = uDSDatePicker.getNegativeButtonClickListener();
        if (negativeButtonClickListener != null) {
            DateSelector<S> dateSelector = uDSDatePicker.dateSelector;
            if (dateSelector == null) {
                Intrinsics.m123828w("dateSelector");
                dateSelector = null;
            }
            negativeButtonClickListener.onNegativeButtonClick(dateSelector.getSelectedItem());
        }
        CalendarTracking calendarTracking = uDSDatePicker.calendarTracking;
        if (calendarTracking != null) {
            calendarTracking.trackCalendarCloseClicked();
        }
        uDSDatePicker.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreateView$lambda$6(UDSDatePicker uDSDatePicker, View view) {
        DateSelector<S> dateSelector = uDSDatePicker.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        dateSelector.deleteSelection();
        uDSDatePicker.updateHeader();
        MaterialCalendar<S> materialCalendar = uDSDatePicker.calendar;
        Intrinsics.m123812g(materialCalendar);
        materialCalendar.updateCalendar();
        uDSDatePicker.changeClearButtonStatus(false);
    }

    private final void startPickerFragment() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        int themeResId = getThemeResId(contextRequireContext);
        ImageView imageView = this.arrowIcon;
        CalendarConstraints calendarConstraints = null;
        if (imageView == null) {
            Intrinsics.m123828w("arrowIcon");
            imageView = null;
        }
        DateSelector<S> dateSelector = this.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        imageView.setVisibility(dateSelector instanceof RangeDateSelector ? 0 : 8);
        MaterialCalendar.Companion companion = MaterialCalendar.INSTANCE;
        DateSelector<S> dateSelector2 = this.dateSelector;
        if (dateSelector2 == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector2 = null;
        }
        CalendarConstraints calendarConstraints2 = this.calendarConstraints;
        if (calendarConstraints2 == null) {
            Intrinsics.m123828w("calendarConstraints");
        } else {
            calendarConstraints = calendarConstraints2;
        }
        MaterialCalendar<S> materialCalendarNewInstance$design_release = companion.newInstance$design_release(dateSelector2, themeResId, calendarConstraints, new CalendarStyle(requireContext()));
        this.calendar = materialCalendarNewInstance$design_release;
        updateHeader();
        updateHighlightedDateField();
        AbstractC4020m0 abstractC4020m0M18184r = getChildFragmentManager().m18184r();
        Intrinsics.checkNotNullExpressionValue(abstractC4020m0M18184r, "beginTransaction(...)");
        abstractC4020m0M18184r.m18387r(C9671R.id.mtrl_calendar_frame, materialCalendarNewInstance$design_release);
        abstractC4020m0M18184r.mo18252k();
        materialCalendarNewInstance$design_release.addOnSelectionChangedListener(new OnSelectionChangedListener() { // from class: com.expedia.android.design.component.datepicker.h
            @Override // com.expedia.android.design.component.datepicker.OnSelectionChangedListener
            public final void onSelectionChanged(Object obj) {
                UDSDatePicker.startPickerFragment$lambda$8(this.f46694a, obj);
            }
        });
        materialCalendarNewInstance$design_release.addOnInvalidSelectionListener(new OnInvalidSelectionListener() { // from class: com.expedia.android.design.component.datepicker.i
            @Override // com.expedia.android.design.component.datepicker.OnInvalidSelectionListener
            public final void onMaxDateRangeExceeded(long j14, Object obj) {
                UDSDatePicker.startPickerFragment$lambda$9(this.f46695a, j14, obj);
            }
        });
        CalendarTracking calendarTracking = this.calendarTracking;
        if (calendarTracking != null) {
            calendarTracking.trackCalendarDisplayed();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPickerFragment$lambda$8(UDSDatePicker uDSDatePicker, Object obj) {
        uDSDatePicker.updateHeader();
        uDSDatePicker.updateHighlightedDateField();
        UDSButton uDSButton = uDSDatePicker.getBinding().confirmButton;
        DateSelector<S> dateSelector = uDSDatePicker.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        uDSButton.setEnabled(dateSelector.isSelectionComplete());
        uDSDatePicker.changeClearButtonStatus(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startPickerFragment$lambda$9(UDSDatePicker uDSDatePicker, long j14, Object obj) {
        String str = uDSDatePicker.maxDateRangeExceededMessage;
        if (str == null) {
            return;
        }
        Snackbar.m51575o0(uDSDatePicker.requireView(), str, 0).m51539V(uDSDatePicker.getBinding().confirmButton).mo51544a0();
    }

    private final CharSequence stylizedEndDate(Context context) {
        DateSelector<S> dateSelector = this.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        return dateSelector.getEndDateDisplayText(context, this.customDateTitleProvider);
    }

    private final CharSequence stylizedStartDate(Context context) {
        DateSelector<S> dateSelector = this.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        return dateSelector.getStartDateDisplayText(context, this.customDateTitleProvider);
    }

    private final void updateHeader() {
        View view = this.header;
        TextView textView = null;
        if (view == null) {
            Intrinsics.m123828w("header");
            view = null;
        }
        view.setContentDescription(C37921a.m113651c(getContext(), C9671R.string.date_picker_header_cont_desc_TEMPLATE).m113662l(C20312i.a.f69505h, getStartDateText()).m113662l(C20312i.a.f69506i, getEndDateText()).m113657b());
        TextView textView2 = this.startDateSelectionText;
        if (textView2 == null) {
            Intrinsics.m123828w("startDateSelectionText");
            textView2 = null;
        }
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView2.setText(stylizedStartDate(contextRequireContext));
        TextView textView3 = this.endDateSelectionText;
        if (textView3 == null) {
            Intrinsics.m123828w("endDateSelectionText");
        } else {
            textView = textView3;
        }
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        textView.setText(stylizedEndDate(contextRequireContext2));
    }

    private final void updateHighlightedDateField() {
        DateSelector<S> dateSelector = this.dateSelector;
        View view = null;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        boolean z14 = dateSelector.getSelectedField() == DateSelectionIndicatorField.START_DATE;
        View view2 = this.startDateSelectionIndicator;
        if (view2 == null) {
            Intrinsics.m123828w("startDateSelectionIndicator");
            view2 = null;
        }
        view2.setVisibility(z14 ? 0 : 8);
        View view3 = this.endDateSelectionIndicator;
        if (view3 == null) {
            Intrinsics.m123828w("endDateSelectionIndicator");
        } else {
            view = view3;
        }
        view.setVisibility(z14 ? 8 : 0);
    }

    @NotNull
    public final String getEndDateText() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return stylizedEndDate(contextRequireContext).toString();
    }

    @Override // com.expedia.android.design.component.datepicker.UDSDatePickerListeners
    public UDSPickerOnNegativeButtonClickListener<S> getNegativeButtonClickListener() {
        return this.negativeButtonClickListener;
    }

    @Override // com.expedia.android.design.component.datepicker.UDSDatePickerListeners
    public UDSPickerOnCancelListener<S> getOnCancelListener() {
        return this.onCancelListener;
    }

    @Override // com.expedia.android.design.component.datepicker.UDSDatePickerListeners
    public DialogInterface.OnDismissListener getOnDismissListener() {
        return this.onDismissListener;
    }

    @Override // com.expedia.android.design.component.datepicker.UDSDatePickerListeners
    public UDSPickerOnPositiveButtonClickListener<S> getPositiveButtonClickListener() {
        return this.positiveButtonClickListener;
    }

    public final S getSelection() {
        DateSelector<S> dateSelector = this.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        return dateSelector.getSelectedItem();
    }

    @NotNull
    public final String getStartDateText() {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return stylizedStartDate(contextRequireContext).toString();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, android.content.DialogInterface.OnCancelListener
    public void onCancel(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        UDSPickerOnCancelListener<S> onCancelListener = getOnCancelListener();
        if (onCancelListener != null) {
            onCancelListener.onCancel(dialog, getSelection());
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Object obj;
        Object obj2;
        Object serializable;
        Object serializable2;
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        Intrinsics.m123812g(bundle);
        this.overrideThemeResId = bundle.getInt(OVERRIDE_THEME_RES_ID);
        int i14 = Build.VERSION.SDK_INT;
        if (i14 >= 33) {
            obj = (Parcelable) bundle.getParcelable(DATE_SELECTOR_KEY, DateSelector.class);
        } else {
            Parcelable parcelable = bundle.getParcelable(DATE_SELECTOR_KEY);
            if (!(parcelable instanceof DateSelector)) {
                parcelable = null;
            }
            obj = (DateSelector) parcelable;
        }
        Intrinsics.m123812g(obj);
        this.dateSelector = (DateSelector) obj;
        if (i14 >= 33) {
            obj2 = (Parcelable) bundle.getParcelable(CALENDAR_CONSTRAINTS_KEY, CalendarConstraints.class);
        } else {
            Parcelable parcelable2 = bundle.getParcelable(CALENDAR_CONSTRAINTS_KEY);
            if (!(parcelable2 instanceof CalendarConstraints)) {
                parcelable2 = null;
            }
            obj2 = (CalendarConstraints) parcelable2;
        }
        Intrinsics.m123812g(obj2);
        this.calendarConstraints = (CalendarConstraints) obj2;
        this.positiveButtonText = bundle.getString(POSITIVE_BUTTON_TEXT_KEY);
        this.bottomMessage = bundle.getString(BOTTOM_MESSAGE_KEY);
        this.maxDateRangeExceededMessage = bundle.getString(OVER_MAX_RANGE_MESSAGE_KEY);
        this.shouldAllowDateless = bundle.getBoolean(SHOULD_ALLOW_DATELESS);
        if (i14 >= 33) {
            serializable = bundle.getSerializable(CUSTOM_DATE_TITLE_PROVIDER_KEY, CustomDateTitleProvider.class);
        } else {
            Object serializable3 = bundle.getSerializable(CUSTOM_DATE_TITLE_PROVIDER_KEY);
            if (!(serializable3 instanceof CustomDateTitleProvider)) {
                serializable3 = null;
            }
            serializable = (CustomDateTitleProvider) serializable3;
        }
        this.customDateTitleProvider = (CustomDateTitleProvider) serializable;
        if (i14 >= 33) {
            serializable2 = bundle.getSerializable(CALENDAR_TRACKING_KEY, CalendarTracking.class);
        } else {
            Object serializable4 = bundle.getSerializable(CALENDAR_TRACKING_KEY);
            serializable2 = (CalendarTracking) (serializable4 instanceof CalendarTracking ? serializable4 : null);
        }
        this.calendarTracking = (CalendarTracking) serializable2;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l
    @NotNull
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        return new Dialog(contextRequireContext, getThemeResId(contextRequireContext2));
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater layoutInflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "layoutInflater");
        this._binding = UdsPickerFullscreenBinding.inflate(layoutInflater, container, false);
        ConstraintLayout root = getBinding().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        this.header = root.findViewById(C9671R.id.date_selection_header);
        TextView textView = (TextView) root.findViewById(C9671R.id.date_picker_start_date_title);
        this.startDateSelectionText = textView;
        UDSToolbar uDSToolbar = null;
        if (textView == null) {
            Intrinsics.m123828w("startDateSelectionText");
            textView = null;
        }
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.datepicker.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSDatePicker.onCreateView$lambda$0(this.f46696d, view);
            }
        });
        TextView textView2 = (TextView) root.findViewById(C9671R.id.date_picker_end_date_title);
        this.endDateSelectionText = textView2;
        if (textView2 == null) {
            Intrinsics.m123828w("endDateSelectionText");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.datepicker.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UDSDatePicker.onCreateView$lambda$1(this.f46697d, view);
            }
        });
        this.startDateSelectionIndicator = root.findViewById(C9671R.id.startDateSelectionIndicator);
        this.endDateSelectionIndicator = root.findViewById(C9671R.id.endDateSelectionIndicator);
        this.arrowIcon = (ImageView) root.findViewById(C9671R.id.arrowIcon);
        View view = this.header;
        if (view == null) {
            Intrinsics.m123828w("header");
            view = null;
        }
        C46023c1.m145025p0(view, 1);
        UDSButton uDSButton = getBinding().confirmButton;
        DateSelector<S> dateSelector = this.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        uDSButton.setEnabled(dateSelector.isSelectionComplete());
        String str = this.positiveButtonText;
        if (str != null) {
            getBinding().confirmButton.setText(str);
        }
        com.p063eg.android.p064ui.components.TextView bottomMessageTextView = getBinding().bottomMessageTextView;
        Intrinsics.checkNotNullExpressionValue(bottomMessageTextView, "bottomMessageTextView");
        C30306b.m90561a(bottomMessageTextView, this.bottomMessage);
        if (this.bottomMessage != null) {
            getBinding().buttonScrim.setVisibility(8);
            getBinding().positiveButtonContainer.setElevation(requireContext().getResources().getDimension(C18515R.dimen.elevation__8));
            getBinding().positiveButtonContainer.setBackgroundColor(requireContext().getColor(C18515R.color.toolbar__background_color));
        } else {
            getBinding().buttonScrim.setVisibility(0);
            getBinding().positiveButtonContainer.setElevation(0.0f);
            getBinding().positiveButtonContainer.setBackground(null);
        }
        getBinding().confirmButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.datepicker.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UDSDatePicker.onCreateView$lambda$4(this.f46698d, view2);
            }
        });
        UDSToolbar uDSToolbar2 = (UDSToolbar) root.findViewById(C9671R.id.picker_toolbar);
        this.toolbar = uDSToolbar2;
        if (uDSToolbar2 == null) {
            Intrinsics.m123828w("toolbar");
            uDSToolbar2 = null;
        }
        uDSToolbar2.setElevation(0.0f);
        UDSToolbar uDSToolbar3 = this.toolbar;
        if (uDSToolbar3 == null) {
            Intrinsics.m123828w("toolbar");
            uDSToolbar3 = null;
        }
        uDSToolbar3.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.datepicker.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UDSDatePicker.onCreateView$lambda$5(this.f46699d, view2);
            }
        });
        if (this.shouldAllowDateless) {
            UDSToolbar uDSToolbar4 = this.toolbar;
            if (uDSToolbar4 == null) {
                Intrinsics.m123828w("toolbar");
                uDSToolbar4 = null;
            }
            uDSToolbar4.setRightActionText(getResources().getString(C18376R.string.clear_text_input_cont_desc));
            DateSelector<S> dateSelector2 = this.dateSelector;
            if (dateSelector2 == null) {
                Intrinsics.m123828w("dateSelector");
                dateSelector2 = null;
            }
            changeClearButtonStatus(!dateSelector2.getSelectedRanges().isEmpty());
            UDSToolbar uDSToolbar5 = this.toolbar;
            if (uDSToolbar5 == null) {
                Intrinsics.m123828w("toolbar");
            } else {
                uDSToolbar = uDSToolbar5;
            }
            uDSToolbar.setRightActionClickListener(new View.OnClickListener() { // from class: com.expedia.android.design.component.datepicker.n
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UDSDatePicker.onCreateView$lambda$6(this.f46700d, view2);
                }
            });
        }
        return root;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this._binding = null;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
        DialogInterface.OnDismissListener onDismissListener = getOnDismissListener();
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        super.onSaveInstanceState(bundle);
        bundle.putInt(OVERRIDE_THEME_RES_ID, this.overrideThemeResId);
        DateSelector<S> dateSelector = this.dateSelector;
        if (dateSelector == null) {
            Intrinsics.m123828w("dateSelector");
            dateSelector = null;
        }
        bundle.putParcelable(DATE_SELECTOR_KEY, dateSelector);
        CalendarConstraints calendarConstraints = this.calendarConstraints;
        if (calendarConstraints == null) {
            Intrinsics.m123828w("calendarConstraints");
            calendarConstraints = null;
        }
        CalendarConstraints.Builder builder = new CalendarConstraints.Builder(calendarConstraints);
        MaterialCalendar<S> materialCalendar = this.calendar;
        Month currentMonth$design_release = materialCalendar != null ? materialCalendar.getCurrentMonth() : null;
        if (currentMonth$design_release != null) {
            builder.setOpenAt(currentMonth$design_release.timeInMillis);
        }
        bundle.putParcelable(CALENDAR_CONSTRAINTS_KEY, builder.build());
        bundle.putString(POSITIVE_BUTTON_TEXT_KEY, this.positiveButtonText);
        bundle.putString(BOTTOM_MESSAGE_KEY, this.bottomMessage);
        bundle.putString(OVER_MAX_RANGE_MESSAGE_KEY, this.maxDateRangeExceededMessage);
        bundle.putSerializable(CUSTOM_DATE_TITLE_PROVIDER_KEY, this.customDateTitleProvider);
        bundle.putSerializable(CALENDAR_TRACKING_KEY, this.calendarTracking);
        bundle.putBoolean(SHOULD_ALLOW_DATELESS, this.shouldAllowDateless);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        Window window = requireDialog().getWindow();
        Intrinsics.m123812g(window);
        window.setLayout(-1, -1);
        window.setBackgroundDrawableResource(C18376R.color.date_picker__calendar__background_color);
        startPickerFragment();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC4017l, androidx.fragment.app.Fragment
    public void onStop() {
        MaterialCalendar<S> materialCalendar = this.calendar;
        if (materialCalendar != null) {
            materialCalendar.clearOnSelectionChangedListeners();
        }
        MaterialCalendar<S> materialCalendar2 = this.calendar;
        if (materialCalendar2 != null) {
            materialCalendar2.clearOnInvalidSelectionListeners();
        }
        super.onStop();
    }

    @Override // com.expedia.android.design.component.datepicker.UDSDatePickerListeners
    public void setNegativeButtonClickListener(UDSPickerOnNegativeButtonClickListener<S> uDSPickerOnNegativeButtonClickListener) {
        this.negativeButtonClickListener = uDSPickerOnNegativeButtonClickListener;
    }

    @Override // com.expedia.android.design.component.datepicker.UDSDatePickerListeners
    public void setOnCancelListener(UDSPickerOnCancelListener<S> uDSPickerOnCancelListener) {
        this.onCancelListener = uDSPickerOnCancelListener;
    }

    @Override // com.expedia.android.design.component.datepicker.UDSDatePickerListeners
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
    }

    @Override // com.expedia.android.design.component.datepicker.UDSDatePickerListeners
    public void setPositiveButtonClickListener(UDSPickerOnPositiveButtonClickListener<S> uDSPickerOnPositiveButtonClickListener) {
        this.positiveButtonClickListener = uDSPickerOnPositiveButtonClickListener;
    }
}
