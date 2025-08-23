package com.expedia.packages.psr.detailsPage.p131vm;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.packages.C16389R;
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

/* compiled from: PackageDetailsPageState.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Loj2/i;", "getDetailsNetworkError", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)Loj2/i;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackageDetailsPageStateKt {
    @NotNull
    public static final PackagesError getDetailsNetworkError(@NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        return new PackagesError(InterfaceC57818k.a.f229942e, null, C41062e.m123518e(stringSource.fetch(C16389R.string.package_details_network_error)), new PackagesErrorButton(stringSource.fetch(C16389R.string.package_details_error_button_text), new AbstractC82441k.Primary(EnumC82438h.f340253g), null, null), new Icon("icon__warning", stringSource.fetch(C16389R.string.package_details_network_error_icon_desc), uh1.MEDIUM, "icon__warning", wh1.UNKNOWN__, stringSource.fetch(C16389R.string.package_details_network_error_icon_desc), vh1.WARNING));
    }
}
