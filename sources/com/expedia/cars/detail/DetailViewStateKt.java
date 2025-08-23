package com.expedia.cars.detail;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.cars.data.details.Icon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DetailViewState.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0000¨\u0006\u0004"}, m122960d2 = {"detailsDefaultError", "Lcom/expedia/cars/detail/DetailError;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DetailViewStateKt {
    @NotNull
    public static final DetailError detailsDefaultError(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new DetailError(stringSource.fetch(C10001R.string.st_error_state_message), stringSource.fetch(C10001R.string.st_error_state_title_call_failure), new Icon("Error", "error", "icon__error", null, Boolean.FALSE), stringSource.fetch(C10001R.string.retry));
    }
}
