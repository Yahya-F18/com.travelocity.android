package com.expedia.packages.psr.search.p132vm.results;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import md0.uh1;
import md0.vh1;
import md0.wh1;
import oj2.InterfaceC57818k;
import oj2.PackagesError;
import oj2.PackagesErrorButton;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: PackagesSearchResultsState.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Loj2/i;", "defaultError", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Loj2/i;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesSearchResultsStateKt {
    @NotNull
    public static final PackagesError defaultError(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new PackagesError(InterfaceC57818k.b.f229947f, stringSource.fetch(C10001R.string.st_error_state_message), C41062e.m123518e(stringSource.fetch(C10001R.string.st_error_state_title_call_failure)), new PackagesErrorButton(stringSource.fetch(C10001R.string.edit_search), new AbstractC82441k.Primary(EnumC82438h.f340253g), null, null), new Icon(ClickstreamConstants.SEARCH_CATEGORY, ClickstreamConstants.SEARCH_CATEGORY, uh1.MEDIUM, "icon__search", wh1.UNKNOWN__, null, vh1.WARNING));
    }
}
