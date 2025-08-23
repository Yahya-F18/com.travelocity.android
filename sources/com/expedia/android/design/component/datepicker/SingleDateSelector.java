package com.expedia.android.design.component.datepicker;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.android.design.component.datepicker.utils.MaterialAttributes;
import com.expediagroup.egds.components.core.C18376R;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p397l3.C42822e;

/* compiled from: SingleDateSelector.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\r2\u0006\u0010\"\u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010$J\u001d\u0010(\u001a\u00020\r2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u0016¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010-R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010.R2\u00101\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002000/8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b1\u00102\u0012\u0004\b5\u0010\u0011\u001a\u0004\b3\u00104R\u0014\u00106\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u001a\u00109\u001a\b\u0012\u0004\u0012\u00020\u00020/8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u00104R\u0014\u0010:\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u00107¨\u0006;"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/SingleDateSelector;", "Lcom/expedia/android/design/component/datepicker/DateSelector;", "", "", "datePlaceholderText", "", "verifySelectionComplete", "selectedItem", "<init>", "(Ljava/lang/String;ZLjava/lang/Long;)V", "selection", "select", "(J)Z", "", "setSelection", "(Ljava/lang/Long;)V", "deleteSelection", "()V", "getSelection", "()Ljava/lang/Long;", "Landroid/content/Context;", "context", "", "getDefaultThemeResId", "(Landroid/content/Context;)I", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "customDateTitleProvider", "", "getStartDateDisplayText", "(Landroid/content/Context;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;)Ljava/lang/CharSequence;", "getEndDateDisplayText", "Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;", "getDateSelectionIndicatorField", "()Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;", "field", "setDateSelectionIndicatorField", "(Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;)V", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Ljava/lang/String;", "Z", "Ljava/lang/Long;", "", "Ll3/e;", "selectedRanges", "Ljava/util/Collection;", "getSelectedRanges", "()Ljava/util/Collection;", "getSelectedRanges$annotations", "isSelectionComplete", "()Z", "getSelectedDays", "selectedDays", "isSameDateSelected", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SingleDateSelector implements DateSelector<Long> {

    @NotNull
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new Creator();

    @NotNull
    private final String datePlaceholderText;
    private Long selectedItem;

    @NotNull
    private final Collection<C42822e<Long, Long>> selectedRanges;
    private final boolean verifySelectionComplete;

    /* compiled from: SingleDateSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<SingleDateSelector> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SingleDateSelector createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new SingleDateSelector(parcel.readString(), parcel.readInt() != 0, parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SingleDateSelector[] newArray(int i14) {
            return new SingleDateSelector[i14];
        }
    }

    public SingleDateSelector(@NotNull String datePlaceholderText, boolean z14, Long l14) {
        Intrinsics.checkNotNullParameter(datePlaceholderText, "datePlaceholderText");
        this.datePlaceholderText = datePlaceholderText;
        this.verifySelectionComplete = z14;
        this.selectedItem = l14;
        this.selectedRanges = new ArrayList();
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public void deleteSelection() {
        this.selectedItem = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    /* renamed from: getDateSelectionIndicatorField */
    public DateSelectionIndicatorField getSelectedField() {
        return DateSelectionIndicatorField.START_DATE;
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
        return "";
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    public Collection<Long> getSelectedDays() {
        ArrayList arrayList = new ArrayList();
        Long l14 = this.selectedItem;
        if (l14 != null) {
            Intrinsics.m123812g(l14);
            arrayList.add(l14);
        }
        return arrayList;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    public Collection<C42822e<Long, Long>> getSelectedRanges() {
        return this.selectedRanges;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    @NotNull
    public CharSequence getStartDateDisplayText(@NotNull Context context, CustomDateTitleProvider customDateTitleProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        return DateSelectorExtensionsKt.getDateDisplayText(this, context, customDateTitleProvider, this.selectedItem, this.datePlaceholderText);
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public boolean isSameDateSelected() {
        return false;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public boolean isSelectionComplete() {
        return (this.verifySelectionComplete && this.selectedItem == null) ? false : true;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public boolean select(long selection) {
        this.selectedItem = Long.valueOf(selection);
        return true;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public void setDateSelectionIndicatorField(@NotNull DateSelectionIndicatorField field) {
        Intrinsics.checkNotNullParameter(field, "field");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.datePlaceholderText);
        dest.writeInt(this.verifySelectionComplete ? 1 : 0);
        Long l14 = this.selectedItem;
        if (l14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l14.longValue());
        }
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.expedia.android.design.component.datepicker.DateSelector
    /* renamed from: getSelection, reason: from getter */
    public Long getSelectedItem() {
        return this.selectedItem;
    }

    @Override // com.expedia.android.design.component.datepicker.DateSelector
    public void setSelection(Long selection) {
        this.selectedItem = selection == null ? null : Long.valueOf(UtcDates.canonicalYearMonthDay(selection.longValue()));
    }

    public /* synthetic */ SingleDateSelector(String str, boolean z14, Long l14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? null : l14);
    }

    public static /* synthetic */ void getSelectedRanges$annotations() {
    }
}
