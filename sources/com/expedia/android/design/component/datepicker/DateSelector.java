package com.expedia.android.design.component.datepicker;

import android.content.Context;
import android.os.Parcelable;
import java.util.Collection;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p397l3.C42822e;

/* compiled from: DateSelector.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0011\u0010\u0003\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H&¢\u0006\u0004\b\u0016\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH&¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001aH&¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010 \u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u001c\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R(\u0010(\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010&0\"8&X¦\u0004¢\u0006\u0006\u001a\u0004\b'\u0010$R\u0014\u0010)\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010!¨\u0006*"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/DateSelector;", "S", "Landroid/os/Parcelable;", "getSelection", "()Ljava/lang/Object;", "selection", "", "setSelection", "(Ljava/lang/Object;)V", "deleteSelection", "()V", "", "", "select", "(J)Z", "Landroid/content/Context;", "context", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "customDateTitleProvider", "", "getStartDateDisplayText", "(Landroid/content/Context;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;)Ljava/lang/CharSequence;", "getEndDateDisplayText", "", "getDefaultThemeResId", "(Landroid/content/Context;)I", "Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;", "getDateSelectionIndicatorField", "()Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;", "field", "setDateSelectionIndicatorField", "(Lcom/expedia/android/design/component/datepicker/DateSelectionIndicatorField;)V", "isSelectionComplete", "()Z", "", "getSelectedDays", "()Ljava/util/Collection;", "selectedDays", "Ll3/e;", "getSelectedRanges", "selectedRanges", "isSameDateSelected", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface DateSelector<S> extends Parcelable {
    void deleteSelection();

    @NotNull
    DateSelectionIndicatorField getDateSelectionIndicatorField();

    int getDefaultThemeResId(@NotNull Context context);

    @NotNull
    CharSequence getEndDateDisplayText(@NotNull Context context, CustomDateTitleProvider customDateTitleProvider);

    @NotNull
    Collection<Long> getSelectedDays();

    @NotNull
    Collection<C42822e<Long, Long>> getSelectedRanges();

    S getSelection();

    @NotNull
    CharSequence getStartDateDisplayText(@NotNull Context context, CustomDateTitleProvider customDateTitleProvider);

    boolean isSameDateSelected();

    boolean isSelectionComplete();

    boolean select(long selection);

    void setDateSelectionIndicatorField(@NotNull DateSelectionIndicatorField field);

    void setSelection(S selection);
}
