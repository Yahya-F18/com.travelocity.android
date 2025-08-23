package com.expedia.android.design.component.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.android.design.component.datepicker.CalendarConstraints;
import com.expedia.android.design.component.datepicker.utils.MaterialAttributes;
import com.expediagroup.egds.components.core.C18376R;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p397l3.C42822e;

/* compiled from: RangeDateSelector.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u001e\n\u0002\b\u0007\b\u0001\u0018\u00002\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00020\u0001Ba\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJ'\u0010\u001e\u001a\u00020\u00172\u0016\u0010\u0016\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\u0016¢\u0006\u0004\b\"\u0010#J\u0017\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020$H\u0017¢\u0006\u0004\b'\u0010(J!\u0010,\u001a\u00020+2\u0006\u0010%\u001a\u00020$2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b,\u0010-J!\u0010.\u001a\u00020+2\u0006\u0010%\u001a\u00020$2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b.\u0010-J\u000f\u0010/\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u00100J\u0017\u00102\u001a\u00020\u00172\u0006\u00101\u001a\u00020\u000eH\u0016¢\u0006\u0004\b2\u00103J\u001d\u00107\u001a\u00020\u00172\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020&¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020&¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010;R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010=R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010=R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010=R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010>R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010>R\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010?R\u0014\u0010@\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b@\u0010AR&\u0010E\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bC\u0010DR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00030B8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bF\u0010DR\u0014\u0010H\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bH\u0010A¨\u0006I"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/RangeDateSelector;", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "Ll3/e;", "", "", "startDatePlaceHolderText", "endDatePlaceHolderText", "maxSelectionDuration", "", "isSameDaySelectionEnabled", "requireEndDate", "verifySelectionComplete", "selectedStartItem", "selectedEndItem", "Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;", "selectedField", "<init>", "(Ljava/lang/String;Ljava/lang/String;JZZZLjava/lang/Long;Ljava/lang/Long;Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;)V", "start", "end", "isStartBeforeOrEqualEnd", "(JJ)Z", "selection", "", "setStartDateNullEndDate", "(J)V", "canonicalSelection", "handleSettingEndDateAfterStartDate", "(J)Z", "select", "setSelection", "(Ll3/e;)V", "deleteSelection", "()V", "getSelection", "()Ll3/e;", "Landroid/content/Context;", "context", "", "getDefaultThemeResId", "(Landroid/content/Context;)I", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "customDateTitleProvider", "", "getStartDateDisplayText", "(Landroid/content/Context;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;)Ljava/lang/CharSequence;", "getEndDateDisplayText", "getDateSelectionIndicatorField", "()Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;", "field", "setDateSelectionIndicatorField", "(Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "J", "Z", "Ljava/lang/Long;", "Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;", "isSelectionComplete", "()Z", "", "getSelectedRanges", "()Ljava/util/Collection;", "selectedRanges", "getSelectedDays", "selectedDays", "isSameDateSelected", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class RangeDateSelector implements DateSelector<C42822e<Long, Long>> {

    @NotNull
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new Creator();

    @NotNull
    private final String endDatePlaceHolderText;
    private final boolean isSameDaySelectionEnabled;
    private final long maxSelectionDuration;
    private final boolean requireEndDate;
    private Long selectedEndItem;

    @NotNull
    private DateSelectionIndicatorField selectedField;
    private Long selectedStartItem;

    @NotNull
    private final String startDatePlaceHolderText;
    private final boolean verifySelectionComplete;

    /* compiled from: RangeDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<RangeDateSelector> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RangeDateSelector createFromParcel(Parcel parcel) {
            boolean z14;
            boolean z15;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j14 = parcel.readLong();
            boolean z16 = false;
            boolean z17 = true;
            if (parcel.readInt() != 0) {
                z14 = false;
                z16 = true;
            } else {
                z14 = false;
            }
            if (parcel.readInt() != 0) {
                z15 = true;
            } else {
                z15 = true;
                z17 = z14;
            }
            if (parcel.readInt() == 0) {
                z15 = z14;
            }
            return new RangeDateSelector(string, string2, j14, z16, z17, z15, parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()), parcel.readInt() != 0 ? Long.valueOf(parcel.readLong()) : null, DateSelectionIndicatorField.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RangeDateSelector[] newArray(int i14) {
            return new RangeDateSelector[i14];
        }
    }

    public RangeDateSelector(@NotNull String startDatePlaceHolderText, @NotNull String endDatePlaceHolderText, long j14, boolean z14, boolean z15, boolean z16, Long l14, Long l15, @NotNull DateSelectionIndicatorField selectedField) {
        Intrinsics.checkNotNullParameter(startDatePlaceHolderText, "startDatePlaceHolderText");
        Intrinsics.checkNotNullParameter(endDatePlaceHolderText, "endDatePlaceHolderText");
        Intrinsics.checkNotNullParameter(selectedField, "selectedField");
        this.startDatePlaceHolderText = startDatePlaceHolderText;
        this.endDatePlaceHolderText = endDatePlaceHolderText;
        this.maxSelectionDuration = j14;
        this.isSameDaySelectionEnabled = z14;
        this.requireEndDate = z15;
        this.verifySelectionComplete = z16;
        this.selectedStartItem = l14;
        this.selectedEndItem = l15;
        this.selectedField = selectedField;
    }

    private final boolean handleSettingEndDateAfterStartDate(long canonicalSelection) {
        Long l14;
        Long l15 = this.selectedStartItem;
        Intrinsics.m123812g(l15);
        long jLongValue = l15.longValue() + this.maxSelectionDuration;
        if (canonicalSelection > jLongValue) {
            this.selectedEndItem = Long.valueOf(jLongValue);
            this.selectedField = DateSelectionIndicatorField.START_DATE;
            return false;
        }
        if (!this.isSameDaySelectionEnabled && (l14 = this.selectedStartItem) != null && l14.longValue() == canonicalSelection) {
            setStartDateNullEndDate(canonicalSelection);
            return true;
        }
        this.selectedEndItem = Long.valueOf(canonicalSelection);
        this.selectedField = DateSelectionIndicatorField.START_DATE;
        return true;
    }

    private final boolean isStartBeforeOrEqualEnd(long start, long end) {
        return start <= end;
    }

    private final void setStartDateNullEndDate(long selection) {
        this.selectedStartItem = Long.valueOf(selection);
        this.selectedEndItem = null;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public void deleteSelection() {
        this.selectedStartItem = null;
        this.selectedEndItem = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    /* renamed from: getDateSelectionIndicatorField, reason: from getter */
    public DateSelectionIndicatorField getSelectedField() {
        return this.selectedField;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public int getDefaultThemeResId(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i14 = C18376R.attr.materialCalendarFullscreenTheme;
        String canonicalName = UDSDatePicker.class.getCanonicalName();
        Intrinsics.m123812g(canonicalName);
        return MaterialAttributes.resolveOrThrow(context, i14, canonicalName);
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    public CharSequence getEndDateDisplayText(@NotNull Context context, CustomDateTitleProvider customDateTitleProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DateSelectorExtensionsKt.getDateDisplayText(this, context, customDateTitleProvider, this.selectedEndItem, this.endDatePlaceHolderText);
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    public Collection<Long> getSelectedDays() {
        ArrayList arrayList = new ArrayList();
        Long l14 = this.selectedStartItem;
        if (l14 != null) {
            Intrinsics.m123812g(l14);
            arrayList.add(l14);
        }
        Long l15 = this.selectedEndItem;
        if (l15 != null) {
            Intrinsics.m123812g(l15);
            arrayList.add(l15);
        }
        return arrayList;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    public Collection<C42822e<Long, Long>> getSelectedRanges() {
        Long l14 = this.selectedStartItem;
        Long l15 = this.selectedEndItem;
        if (l14 == null || l15 == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C42822e(l14, l15));
        return arrayList;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    public CharSequence getStartDateDisplayText(@NotNull Context context, CustomDateTitleProvider customDateTitleProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DateSelectorExtensionsKt.getDateDisplayText(this, context, customDateTitleProvider, this.selectedStartItem, this.startDatePlaceHolderText);
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public boolean isSameDateSelected() {
        Long l14;
        Long l15 = this.selectedStartItem;
        return (l15 == null || (l14 = this.selectedEndItem) == null || !Intrinsics.m123810e(l15, l14)) ? false : true;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public boolean isSelectionComplete() {
        if (!this.verifySelectionComplete) {
            return true;
        }
        if (!this.requireEndDate) {
            return this.selectedStartItem != null;
        }
        Long l14 = this.selectedStartItem;
        if (l14 == null || this.selectedEndItem == null) {
            return false;
        }
        Intrinsics.m123812g(l14);
        long jLongValue = l14.longValue();
        Long l15 = this.selectedEndItem;
        Intrinsics.m123812g(l15);
        return isStartBeforeOrEqualEnd(jLongValue, l15.longValue());
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public boolean select(long selection) {
        long jCanonicalYearMonthDay = UtcDates.canonicalYearMonthDay(selection);
        if (this.selectedField == DateSelectionIndicatorField.START_DATE) {
            setStartDateNullEndDate(jCanonicalYearMonthDay);
            this.selectedField = DateSelectionIndicatorField.END_DATE;
            return true;
        }
        Long l14 = this.selectedStartItem;
        if (l14 != null) {
            Intrinsics.m123812g(l14);
            if (isStartBeforeOrEqualEnd(l14.longValue(), jCanonicalYearMonthDay)) {
                return handleSettingEndDateAfterStartDate(jCanonicalYearMonthDay);
            }
        }
        setStartDateNullEndDate(jCanonicalYearMonthDay);
        return true;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public void setDateSelectionIndicatorField(@NotNull DateSelectionIndicatorField field) {
        Intrinsics.checkNotNullParameter(field, "field");
        this.selectedField = field;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.startDatePlaceHolderText);
        dest.writeString(this.endDatePlaceHolderText);
        dest.writeLong(this.maxSelectionDuration);
        dest.writeInt(this.isSameDaySelectionEnabled ? 1 : 0);
        dest.writeInt(this.requireEndDate ? 1 : 0);
        dest.writeInt(this.verifySelectionComplete ? 1 : 0);
        Long l14 = this.selectedStartItem;
        if (l14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l14.longValue());
        }
        Long l15 = this.selectedEndItem;
        if (l15 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l15.longValue());
        }
        dest.writeString(this.selectedField.name());
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    public C42822e<Long, Long> getSelection() {
        return new C42822e<>(this.selectedStartItem, this.selectedEndItem);
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public void setSelection(@NotNull C42822e<Long, Long> selection) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(selection, "selection");
        Long l14 = selection.f170659a;
        Long lValueOf2 = null;
        if (l14 != null) {
            if (selection.f170660b != null) {
                try {
                    Intrinsics.m123812g(l14);
                    long jLongValue = l14.longValue();
                    Long l15 = selection.f170660b;
                    Intrinsics.m123812g(l15);
                    if (!isStartBeforeOrEqualEnd(jLongValue, l15.longValue())) {
                        throw new IllegalArgumentException("Date range not valid");
                    }
                } catch (IllegalArgumentException unused) {
                    this.selectedStartItem = Long.valueOf(UtcDates.canonicalYearMonthDay(System.currentTimeMillis()));
                    this.selectedEndItem = null;
                    return;
                }
            } else {
                this.selectedField = DateSelectionIndicatorField.END_DATE;
            }
        }
        Long l16 = selection.f170659a;
        if (l16 == null) {
            lValueOf = null;
        } else {
            Intrinsics.m123812g(l16);
            lValueOf = Long.valueOf(UtcDates.canonicalYearMonthDay(l16.longValue()));
        }
        this.selectedStartItem = lValueOf;
        Long l17 = selection.f170660b;
        if (l17 != null) {
            Intrinsics.m123812g(l17);
            lValueOf2 = Long.valueOf(UtcDates.canonicalYearMonthDay(l17.longValue()));
        }
        this.selectedEndItem = lValueOf2;
    }

    public /* synthetic */ RangeDateSelector(String str, String str2, long j14, boolean z14, boolean z15, boolean z16, Long l14, Long l15, DateSelectionIndicatorField dateSelectionIndicatorField, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? CalendarConstraints.Builder.INSTANCE.getDEFAULT_MAX_SELECTION_DURATION() : j14, (i14 & 8) != 0 ? true : z14, (i14 & 16) != 0 ? false : z15, (i14 & 32) != 0 ? false : z16, (i14 & 64) != 0 ? null : l14, (i14 & 128) != 0 ? null : l15, (i14 & 256) != 0 ? DateSelectionIndicatorField.START_DATE : dateSelectionIndicatorField);
    }
}
