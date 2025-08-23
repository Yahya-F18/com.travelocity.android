package com.expedia.search.p140ui.component.factory;

import b33.EGErrorSummaryViewModel;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import j23.AbstractC36062d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormErrorSummaryFactory.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/search/ui/component/factory/SearchFormErrorSummaryFactoryImpl;", "Lcom/expedia/search/ui/component/factory/SearchFormErrorSummaryFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lj23/d$z;", "createErrorField", "()Lj23/d$z;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class SearchFormErrorSummaryFactoryImpl implements SearchFormErrorSummaryFactory {
    public static final int $stable = 8;

    @NotNull
    private final StringSource stringSource;

    public SearchFormErrorSummaryFactoryImpl(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.stringSource = stringSource;
    }

    @Override // com.expedia.search.p140ui.component.factory.SearchFormErrorSummaryFactory
    @NotNull
    public AbstractC36062d.ErrorSummary createErrorField() {
        return new AbstractC36062d.ErrorSummary(new EGErrorSummaryViewModel(this.stringSource.fetch(C10001R.string.fix_lodging_search_error_singular), null));
    }
}
