package com.expedia.legacy.search.recentSearch.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.AttributeSet;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.SpannableStringBuilderProvider;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: DateFormatterTextView.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016J\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\tR\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/legacy/search/recentSearch/view/DateFormatterTextView;", "Lcom/eg/android/ui/components/TextView;", "context", "Landroid/content/Context;", "attr", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "normal", "", "italic", "invalidStyle", "getInvalidStyle", "()I", "setInvalidStyle", "(I)V", "invalidColor", "getInvalidColor", "setInvalidColor", "setDate", "", "startDate", "Lorg/joda/time/LocalDate;", "endDate", "getTypeface", "Landroid/text/style/StyleSpan;", "styleType", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DateFormatterTextView extends TextView {
    public static final int $stable = 8;
    private int invalidColor;
    private int invalidStyle;
    private final int italic;
    private final int normal;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DateFormatterTextView(@NotNull Context context, @NotNull AttributeSet attr) {
        super(context, attr);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attr, "attr");
        this.italic = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attr, C10001R.styleable.DateFormatterTextView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.invalidStyle = typedArrayObtainStyledAttributes.getInt(C10001R.styleable.DateFormatterTextView_invalidStyle, this.normal);
        this.invalidColor = typedArrayObtainStyledAttributes.getColor(C10001R.styleable.DateFormatterTextView_invalidColor, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void setDate$default(DateFormatterTextView dateFormatterTextView, LocalDate localDate, LocalDate localDate2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            localDate2 = null;
        }
        dateFormatterTextView.setDate(localDate, localDate2);
    }

    public final int getInvalidColor() {
        return this.invalidColor;
    }

    public final int getInvalidStyle() {
        return this.invalidStyle;
    }

    @NotNull
    public final StyleSpan getTypeface(int styleType) {
        return styleType == this.italic ? new StyleSpan(2) : new StyleSpan(0);
    }

    public final void setDate(@NotNull LocalDate startDate, LocalDate endDate) {
        Intrinsics.checkNotNullParameter(startDate, "startDate");
        LocalDate localDateNow = LocalDate.now();
        String strLocalDateToMMMd = LocaleBasedDateFormatUtils.localDateToMMMd(startDate);
        SpannableStringBuilderProvider spannableStringBuilderProvider = new SpannableStringBuilderProvider();
        if (startDate.isBefore(localDateNow)) {
            spannableStringBuilderProvider.append(strLocalDateToMMMd, getTypeface(this.invalidStyle), new ForegroundColorSpan(this.invalidColor));
        } else {
            spannableStringBuilderProvider.append(strLocalDateToMMMd, new StyleSpan(0));
        }
        if (endDate != null) {
            String strLocalDateToMMMd2 = LocaleBasedDateFormatUtils.localDateToMMMd(endDate);
            if (endDate.isBefore(localDateNow)) {
                spannableStringBuilderProvider.append("  -  " + strLocalDateToMMMd2, getTypeface(this.invalidStyle), new ForegroundColorSpan(this.invalidColor));
            } else {
                spannableStringBuilderProvider.append("  -  " + strLocalDateToMMMd2, new StyleSpan(0));
            }
        }
        setText(spannableStringBuilderProvider.build());
    }

    public final void setInvalidColor(int i14) {
        this.invalidColor = i14;
    }

    public final void setInvalidStyle(int i14) {
        this.invalidStyle = i14;
    }
}
