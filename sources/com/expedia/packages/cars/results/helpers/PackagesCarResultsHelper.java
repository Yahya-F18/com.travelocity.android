package com.expedia.packages.cars.results.helpers;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringTemplate;
import com.expedia.bookings.data.packages.BooleanValue;
import com.expedia.bookings.data.packages.CarRentalDateTime;
import com.expedia.bookings.data.packages.CarRentalLocation;
import com.expedia.bookings.data.packages.CarSearchCriteria;
import com.expedia.bookings.data.packages.PrimaryCarSearchCriteria;
import com.expedia.bookings.data.packages.SecondaryCarSearchCriteria;
import com.expedia.bookings.data.packages.SelectedValue;
import com.expedia.cars.search.Action;
import com.expedia.cars.search.CarSearchResultsStateKt;
import com.expedia.cars.search.CarsErrorContent;
import com.expedia.cars.search.CarsErrorType;
import com.expedia.cars.utils.ShoppingSearchCriteria;
import com.expedia.packages.C16389R;
import com.expedia.packages.cars.results.viewmodel.PackagesCarToolbarData;
import com.expedia.packages.data.PackagesConstants;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.BooleanValueInput;
import md0.CarRentalLocationInput;
import md0.DateTimeInput;
import md0.MultiItemContextInput;
import md0.PrimaryCarCriteriaInput;
import md0.SelectedValueInput;
import md0.ShoppingContextInput;
import md0.ShoppingSearchCriteriaInput;
import md0.ak2;
import org.jetbrains.annotations.NotNull;
import p579rl.C65668f;

/* compiled from: PackagesCarResultsHelper.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010!\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lcom/expedia/packages/cars/results/helpers/PackagesCarResultsHelper;", "", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "sharedViewModel", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Lcom/expedia/packages/shared/PackagesSharedViewModel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "Lmd0/wv2;", "getPrimaryCarCriteriaInput", "()Lmd0/wv2;", "Lmd0/ge3;", "getShoppingSearchCriteriaInput", "()Lmd0/ge3;", "", "sessionId", "Lmd0/ak2;", "packageType", "Lmd0/db3;", "getShoppingContextInput", "(Ljava/lang/String;Lmd0/ak2;)Lmd0/db3;", "Lcom/expedia/cars/search/CarsErrorContent;", "packageError", "()Lcom/expedia/cars/search/CarsErrorContent;", "carError", "Lcom/expedia/packages/cars/results/viewmodel/PackagesCarToolbarData;", "getToolbarData", "()Lcom/expedia/packages/cars/results/viewmodel/PackagesCarToolbarData;", "Lcom/expedia/packages/shared/PackagesSharedViewModel;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "", "isStepIndicatorEmpty", "Z", "stepIndicatorToolbarTitle", "Ljava/lang/String;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesCarResultsHelper {
    public static final int $stable = 8;
    private final boolean isStepIndicatorEmpty;

    @NotNull
    private final PackagesSharedViewModel sharedViewModel;

    @NotNull
    private final String stepIndicatorToolbarTitle;

    @NotNull
    private final StringSource stringSource;

    public PackagesCarResultsHelper(@NotNull PackagesSharedViewModel sharedViewModel, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(sharedViewModel, "sharedViewModel");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.sharedViewModel = sharedViewModel;
        this.stringSource = stringSource;
        this.stepIndicatorToolbarTitle = stringSource.fetch(C16389R.string.packages_csr_toolbar_title_header);
    }

    @NotNull
    public final CarsErrorContent carError() {
        return CarSearchResultsStateKt.defaultError(this.stringSource);
    }

    public final PrimaryCarCriteriaInput getPrimaryCarCriteriaInput() {
        PrimaryCarSearchCriteria primary;
        CarSearchCriteria carSearchContext = this.sharedViewModel.getCarSearchContext();
        if (carSearchContext == null || (primary = carSearchContext.getPrimary()) == null) {
            return null;
        }
        DateTimeInput dateTimeInput = PackagesCarResultsHelperKt.toDateTimeInput(primary.getPickUpDateTime());
        CarRentalLocationInput carRentalLocationInput = PackagesCarResultsHelperKt.toCarRentalLocationInput(primary.getPickUpLocation());
        DateTimeInput dateTimeInput2 = PackagesCarResultsHelperKt.toDateTimeInput(primary.getDropOffDateTime());
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        CarRentalLocation dropOffLocation = primary.getDropOffLocation();
        return new PrimaryCarCriteriaInput(dateTimeInput2, companion.m146519c(dropOffLocation != null ? PackagesCarResultsHelperKt.toCarRentalLocationInput(dropOffLocation) : null), dateTimeInput, carRentalLocationInput);
    }

    @NotNull
    public final ShoppingContextInput getShoppingContextInput(@NotNull String sessionId, @NotNull ak2 packageType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        return new ShoppingContextInput(AbstractC46506w0.INSTANCE.m146518b(new MultiItemContextInput(sessionId, packageType, null, 4, null)));
    }

    @NotNull
    public final ShoppingSearchCriteriaInput getShoppingSearchCriteriaInput() {
        SecondaryCarSearchCriteria secondary;
        ArrayList arrayList;
        CarSearchCriteria carSearchContext = this.sharedViewModel.getCarSearchContext();
        if (carSearchContext == null || (secondary = carSearchContext.getSecondary()) == null) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            return new ShoppingSearchCriteriaInput(companion.m146518b(C41062e.m123518e(new BooleanValueInput(ShoppingSearchCriteria.SALES_UNLOCKED_KEY, false))), null, null, null, companion.m146518b(C41062e.m123518e(new SelectedValueInput("useRewards", ShoppingSearchCriteria.NOT_APPLY_REWARD_VALUE))), 14, null);
        }
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        List<BooleanValue> booleans = secondary.getBooleans();
        ArrayList arrayList2 = null;
        if (booleans != null) {
            List<BooleanValue> list = booleans;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (BooleanValue booleanValue : list) {
                arrayList.add(new BooleanValueInput(booleanValue.getId(), booleanValue.getValue()));
            }
        } else {
            arrayList = null;
        }
        AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c(arrayList);
        AbstractC46506w0.Companion companion3 = AbstractC46506w0.INSTANCE;
        List<SelectedValue> selections = secondary.getSelections();
        if (selections != null) {
            List<SelectedValue> list2 = selections;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            for (SelectedValue selectedValue : list2) {
                arrayList2.add(new SelectedValueInput(selectedValue.getId(), selectedValue.getValue()));
            }
        }
        return new ShoppingSearchCriteriaInput(abstractC46506w0M146519c, null, null, null, companion3.m146519c(arrayList2), 14, null);
    }

    public final PackagesCarToolbarData getToolbarData() {
        CarRentalLocation pickUpLocation;
        CarSearchCriteria carSearchContext = this.sharedViewModel.getCarSearchContext();
        PrimaryCarSearchCriteria primary = carSearchContext != null ? carSearchContext.getPrimary() : null;
        CarRentalDateTime pickUpDateTime = primary != null ? primary.getPickUpDateTime() : null;
        CarRentalDateTime dropOffDateTime = primary != null ? primary.getDropOffDateTime() : null;
        String airportCode = (primary == null || (pickUpLocation = primary.getPickUpLocation()) == null) ? null : pickUpLocation.getAirportCode();
        if (pickUpDateTime == null || dropOffDateTime == null || airportCode == null) {
            return null;
        }
        LocalDateTime localDateTime = PackagesCarResultsHelperKt.toLocalDateTime(pickUpDateTime);
        LocalDateTime localDateTime2 = PackagesCarResultsHelperKt.toLocalDateTime(dropOffDateTime);
        DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern("MMM d");
        DateTimeFormatter dateTimeFormatterOfPattern2 = DateTimeFormatter.ofPattern(PackagesConstants.PACKAGES_CSR_TOOLBAR_TIME_FORMATTER);
        String string = this.stringSource.template(C16389R.string.packages_csr_toolbar_title).put("airport_code", airportCode).format().toString();
        StringTemplate stringTemplateTemplate = this.stringSource.template(C16389R.string.packages_csr_toolbar_subtitle_TEMPLATE);
        String str = dateTimeFormatterOfPattern.format(localDateTime);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        StringTemplate stringTemplatePut = stringTemplateTemplate.put(C20312i.a.f69505h, str);
        String str2 = dateTimeFormatterOfPattern2.format(localDateTime);
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        StringTemplate stringTemplatePut2 = stringTemplatePut.put("start_time", str2);
        String str3 = dateTimeFormatterOfPattern.format(localDateTime2);
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        StringTemplate stringTemplatePut3 = stringTemplatePut2.put(C20312i.a.f69506i, str3);
        String str4 = dateTimeFormatterOfPattern2.format(localDateTime2);
        Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
        String string2 = stringTemplatePut3.put("end_time", str4).format().toString();
        return new PackagesCarToolbarData(this.stepIndicatorToolbarTitle, string + ", " + string2);
    }

    @NotNull
    public final CarsErrorContent packageError() {
        return new CarsErrorContent(this.stringSource.fetch(C10001R.string.default_results_screen_error_heading), this.stringSource.fetch(C16389R.string.packages_default_error_body), new C65668f.Icon("", new Icon(ClickstreamConstants.SEARCH_CATEGORY, ClickstreamConstants.SEARCH_CATEGORY, null, "icon__search", null, null, null)), new Action(this.stringSource.fetch(C16389R.string.back_to_search), this.stringSource.fetch(C16389R.string.back_to_search), null), null, null, CarsErrorType.PACKAGE_INPUT_ERROR, null, 176, null);
    }
}
