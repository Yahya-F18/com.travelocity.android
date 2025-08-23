package com.expedia.android.design.component.datepicker;

import android.content.DialogInterface;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.datepicker.CalendarConstraints;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p397l3.C42822e;

/* compiled from: CalendarBuilderExtensions.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a \u0001\u0010\u0012\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\r0\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\n\u001a\u00020\u00052-\u0010\u0010\u001a)\u0012\u001a\u0012\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\r0\f\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001aH\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00112\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00052\u001f\u0010\u0010\u001a\u001b\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\f\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0014\u0010\u0015\u001a6\u0010\u0018\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0002\b\u000f¢\u0006\u0004\b\u0018\u0010\u0019\u001a=\u0010\u001c\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00002\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b\u001c\u0010\u001d\u001a3\u0010\u001e\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b\u001e\u0010\u0019\u001a9\u0010\"\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\u001a\u0010!\u001a\u0016\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u000e0\u001f¢\u0006\u0004\b\"\u0010#\u001a1\u0010$\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000e0\u000b¢\u0006\u0004\b$\u0010\u0019\u001a'\u0010'\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0001\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(\u001a%\u0010*\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010)\u001a\u00028\u0000¢\u0006\u0004\b*\u0010+\u001a%\u0010-\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010,\u001a\u00020\u0000¢\u0006\u0004\b-\u0010.\u001a'\u00101\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102\u001a%\u00105\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106\u001a)\u00109\u001a\u00020\u000e*\u00020\u00172\n\b\u0002\u00107\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b9\u0010:\u001a\u0019\u00107\u001a\u00020\u000e*\u00020\u00172\u0006\u0010;\u001a\u00020\u0003¢\u0006\u0004\b7\u0010<\u001a\u0019\u00108\u001a\u00020\u000e*\u00020\u00172\u0006\u0010;\u001a\u00020\u0003¢\u0006\u0004\b8\u0010<\u001a\u0019\u0010=\u001a\u00020\u000e*\u00020\u00172\u0006\u0010;\u001a\u00020\u0003¢\u0006\u0004\b=\u0010<¨\u0006>"}, m122960d2 = {"", "startDatePlaceholderText", "endDatePlaceholderText", "", "maxSelectionDuration", "", "sameDaySelectedEnabled", "requireEndDate", "verifySelectionComplete", "maxDateRangeExceededMessage", "shouldAllowDateless", "Lkotlin/Function1;", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;", "Ll3/e;", "", "Lkotlin/ExtensionFunctionType;", "builderAction", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "dateRangePicker", "(Ljava/lang/String;Ljava/lang/String;JZZZLjava/lang/String;ZLkotlin/jvm/functions/Function1;)Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "singleDatePicker", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "S", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints$Builder;", "calendarConstraints", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;Lkotlin/jvm/functions/Function1;)V", TextNodeElement.JSON_PROPERTY_TEXT, "onClick", "positiveButton", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "onNegativeButtonClick", "Lkotlin/Function2;", "Landroid/content/DialogInterface;", "action", "onCancel", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;Lkotlin/jvm/functions/Function2;)V", "onDismiss", "", "themeResId", "theme", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;I)V", "s", "selection", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;Ljava/lang/Object;)V", GrowthMobileProviderImpl.MESSAGE, "bottomMessage", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;Ljava/lang/String;)V", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "provider", "customDateTitleProvider", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;)V", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "tracking", "calendarTracking", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;Lcom/expedia/android/design/component/datepicker/CalendarTracking;)V", "start", "end", "validDates", "(Lcom/expedia/android/design/component/datepicker/CalendarConstraints$Builder;Ljava/lang/Long;Ljava/lang/Long;)V", "month", "(Lcom/expedia/android/design/component/datepicker/CalendarConstraints$Builder;J)V", "openAt", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CalendarBuilderExtensionsKt {
    public static final <S> void bottomMessage(@NotNull UDSDatePicker.Builder<S> builder, @NotNull String message) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(message, "message");
        builder.setBottomMessage(message);
    }

    public static final <S> void calendarConstraints(@NotNull UDSDatePicker.Builder<S> builder, @NotNull Function1<? super CalendarConstraints.Builder, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        CalendarConstraints.Builder builder2 = new CalendarConstraints.Builder();
        builderAction.invoke(builder2);
        builder.setCalendarConstraints(builder2.build());
    }

    public static final <S> void calendarTracking(@NotNull UDSDatePicker.Builder<S> builder, @NotNull CalendarTracking tracking) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        builder.setCalendarTracking(tracking);
    }

    public static final <S> void customDateTitleProvider(@NotNull UDSDatePicker.Builder<S> builder, CustomDateTitleProvider customDateTitleProvider) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setCustomDateTitleProvider(customDateTitleProvider);
    }

    @NotNull
    public static final UDSDatePicker<C42822e<Long, Long>> dateRangePicker(@NotNull String startDatePlaceholderText, @NotNull String endDatePlaceholderText, long j14, boolean z14, boolean z15, boolean z16, String str, boolean z17, @NotNull Function1<? super UDSDatePicker.Builder<C42822e<Long, Long>>, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(endDatePlaceholderText, "endDatePlaceholderText");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        UDSDatePicker.Builder<C42822e<Long, Long>> builderDateRangePicker = UDSDatePicker.Builder.INSTANCE.dateRangePicker(startDatePlaceholderText, endDatePlaceholderText, j14, z14, z15, z16, str, z17);
        builderAction.invoke(builderDateRangePicker);
        return builderDateRangePicker.setTheme(C9671R.style.UDSFullScreenDialog_Normal).build();
    }

    public static final void end(@NotNull CalendarConstraints.Builder builder, long j14) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setEnd(j14);
    }

    public static final <S> void onCancel(@NotNull UDSDatePicker.Builder<S> builder, @NotNull Function2<? super DialogInterface, ? super S, Unit> action) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        builder.setOnCancelListener(new C9682xb0cb09a3(action));
    }

    public static final <S> void onDismiss(@NotNull UDSDatePicker.Builder<S> builder, @NotNull final Function1<? super DialogInterface, Unit> action) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        builder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.expedia.android.design.component.datepicker.a
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                action.invoke(dialogInterface);
            }
        });
    }

    public static final <S> void onNegativeButtonClick(@NotNull UDSDatePicker.Builder<S> builder, @NotNull Function1<? super S, Unit> onClick) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        builder.setNegativeButtonClickListener(new C9683xeba9ac78(onClick));
    }

    public static final void openAt(@NotNull CalendarConstraints.Builder builder, long j14) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setOpenAt(j14);
    }

    public static final <S> void positiveButton(@NotNull UDSDatePicker.Builder<S> builder, String str, @NotNull Function1<? super S, Unit> onClick) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        builder.setPositiveButton(str, new C9684x650b2134(onClick));
    }

    public static /* synthetic */ void positiveButton$default(UDSDatePicker.Builder builder, String str, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = null;
        }
        positiveButton(builder, str, function1);
    }

    public static final <S> void selection(@NotNull UDSDatePicker.Builder<S> builder, S s14) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setSelection(s14);
    }

    @NotNull
    public static final UDSDatePicker<Long> singleDatePicker(@NotNull String startDatePlaceholderText, boolean z14, @NotNull Function1<? super UDSDatePicker.Builder<Long>, Unit> builderAction) {
        Intrinsics.checkNotNullParameter(startDatePlaceholderText, "startDatePlaceholderText");
        Intrinsics.checkNotNullParameter(builderAction, "builderAction");
        UDSDatePicker.Builder<Long> builderDatePicker = UDSDatePicker.Builder.INSTANCE.datePicker(startDatePlaceholderText, z14);
        builderAction.invoke(builderDatePicker);
        return builderDatePicker.setTheme(C9671R.style.UDSFullScreenDialog_Normal).build();
    }

    public static /* synthetic */ UDSDatePicker singleDatePicker$default(String str, boolean z14, Function1 function1, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return singleDatePicker(str, z14, function1);
    }

    public static final void start(@NotNull CalendarConstraints.Builder builder, long j14) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setStart(j14);
    }

    public static final <S> void theme(@NotNull UDSDatePicker.Builder<S> builder, int i14) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.setTheme(i14);
    }

    public static final void validDates(@NotNull CalendarConstraints.Builder builder, Long l14, Long l15) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        DateValidatorPointForward dateValidatorPointForwardFrom = l14 != null ? DateValidatorPointForward.from(l14.longValue()) : null;
        DateValidatorPointBackward dateValidatorPointBackwardBefore = l15 != null ? DateValidatorPointBackward.before(l15.longValue()) : null;
        if (dateValidatorPointForwardFrom != null && dateValidatorPointBackwardBefore != null) {
            CalendarConstraints.DateValidator dateValidatorAllOf = CompositeDateValidator.allOf(C41063f.m123530q(dateValidatorPointForwardFrom, dateValidatorPointBackwardBefore));
            Intrinsics.checkNotNullExpressionValue(dateValidatorAllOf, "allOf(...)");
            builder.setValidator(dateValidatorAllOf);
        } else if (dateValidatorPointForwardFrom != null) {
            builder.setValidator(dateValidatorPointForwardFrom);
        } else if (dateValidatorPointBackwardBefore != null) {
            builder.setValidator(dateValidatorPointBackwardBefore);
        }
    }

    public static /* synthetic */ void validDates$default(CalendarConstraints.Builder builder, Long l14, Long l15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            l14 = null;
        }
        if ((i14 & 2) != 0) {
            l15 = null;
        }
        validDates(builder, l14, l15);
    }
}
