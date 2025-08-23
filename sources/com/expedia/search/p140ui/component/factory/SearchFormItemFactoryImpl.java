package com.expedia.search.p140ui.component.factory;

import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectionInfo;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.SuggestionV4;
import com.expedia.bookings.data.sdui.SDUIOpenDatePickerAction;
import com.expedia.bookings.data.sdui.SDUIOpenTravelerSelectorAction;
import com.expedia.bookings.data.sdui.SDUIOpenTypeAheadAction;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import com.expedia.bookings.data.sdui.SDUISubmitSearchFormAction;
import com.expedia.bookings.data.sdui.search.SDUISearchFormElement;
import com.expedia.bookings.data.sdui.search.SDUISearchFormInputField;
import com.expedia.bookings.utils.StrUtils;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ModuleResponse;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchFormItemFactory.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ5\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00100\u00192\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJM\u0010#\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\"0 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00170 2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010'R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010)¨\u0006*"}, m122960d2 = {"Lcom/expedia/search/ui/component/factory/SearchFormItemFactoryImpl;", "Lcom/expedia/search/ui/component/factory/SearchFormItemFactory;", "Lcom/expedia/search/ui/component/factory/SearchFormInputFieldFactory;", "inputFieldFactory", "Lcom/expedia/search/ui/component/factory/SearchFormDateFieldFactory;", "dateFieldFactory", "Lcom/expedia/search/ui/component/factory/SearchFormErrorSummaryFactory;", "errorSummary", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "<init>", "(Lcom/expedia/search/ui/component/factory/SearchFormInputFieldFactory;Lcom/expedia/search/ui/component/factory/SearchFormDateFieldFactory;Lcom/expedia/search/ui/component/factory/SearchFormErrorSummaryFactory;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;", "travelers", "", "getTravelers", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;)Ljava/lang/String;", "", "submitButtonClicked", "Lcom/expedia/bookings/data/SuggestionV4;", "destination", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", ModuleResponse.JSON_PROPERTY_ELEMENT, "Lkotlin/Pair;", "getTypeAheadError", "(ZLcom/expedia/bookings/data/SuggestionV4;Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;)Lkotlin/Pair;", "Lkotlin/ranges/LongRange;", "selectedDates", "getDatePickerError", "(ZLkotlin/ranges/LongRange;Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;)Lkotlin/Pair;", "", "elements", "Lj23/d;", "createEGCItems", "(Ljava/util/List;Lkotlin/ranges/LongRange;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectionInfo;Lcom/expedia/bookings/data/SuggestionV4;Z)Ljava/util/List;", "Lcom/expedia/search/ui/component/factory/SearchFormInputFieldFactory;", "Lcom/expedia/search/ui/component/factory/SearchFormDateFieldFactory;", "Lcom/expedia/search/ui/component/factory/SearchFormErrorSummaryFactory;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SearchFormItemFactoryImpl implements SearchFormItemFactory {
    public static final int $stable = 8;

    @NotNull
    private final SearchFormDateFieldFactory dateFieldFactory;

    @NotNull
    private final SearchFormErrorSummaryFactory errorSummary;

    @NotNull
    private final SearchFormInputFieldFactory inputFieldFactory;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final StringSource stringSource;

    public SearchFormItemFactoryImpl(@NotNull SearchFormInputFieldFactory inputFieldFactory, @NotNull SearchFormDateFieldFactory dateFieldFactory, @NotNull SearchFormErrorSummaryFactory errorSummary, @NotNull StringSource stringSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(inputFieldFactory, "inputFieldFactory");
        Intrinsics.checkNotNullParameter(dateFieldFactory, "dateFieldFactory");
        Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.inputFieldFactory = inputFieldFactory;
        this.dateFieldFactory = dateFieldFactory;
        this.errorSummary = errorSummary;
        this.stringSource = stringSource;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.Pair<java.lang.Boolean, java.lang.String> getDatePickerError(boolean r5, kotlin.ranges.LongRange r6, com.expedia.bookings.data.sdui.search.SDUISearchFormElement r7) {
        /*
            r4 = this;
            if (r5 == 0) goto L87
            r5 = 0
            java.lang.String r0 = "null cannot be cast to non-null type com.expedia.bookings.data.sdui.search.SDUISearchFormInputField"
            r1 = 1
            if (r6 != 0) goto L44
            com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig r6 = r4.productFlavourFeatureConfig
            boolean r6 = r6.shouldAllowDateless()
            if (r6 != 0) goto L87
            kotlin.jvm.internal.Intrinsics.m123813h(r7, r0)
            com.expedia.bookings.data.sdui.search.SDUISearchFormInputField r7 = (com.expedia.bookings.data.sdui.search.SDUISearchFormInputField) r7
            java.util.List r6 = r7.getValidations()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L1f:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L31
            java.lang.Object r7 = r6.next()
            r0 = r7
            com.expedia.bookings.data.sdui.form.SDUIValidation r0 = (com.expedia.bookings.data.sdui.form.SDUIValidation) r0
            boolean r0 = r0 instanceof com.expedia.bookings.data.sdui.form.SDUIRequiredInputValidation
            if (r0 == 0) goto L1f
            r5 = r7
        L31:
            com.expedia.bookings.data.sdui.form.SDUIValidation r5 = (com.expedia.bookings.data.sdui.form.SDUIValidation) r5
            if (r5 == 0) goto L3b
            java.lang.String r5 = r5.getErrorMessage()
            if (r5 != 0) goto L8a
        L3b:
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r4 = r4.stringSource
            int r5 = com.expedia.bookings.androidcommon.C10001R.string.fix_lodging_search_error_no_dates
            java.lang.String r5 = r4.fetch(r5)
            goto L8a
        L44:
            kotlin.jvm.internal.Intrinsics.m123813h(r7, r0)
            com.expedia.bookings.data.sdui.search.SDUISearchFormInputField r7 = (com.expedia.bookings.data.sdui.search.SDUISearchFormInputField) r7
            java.util.List r4 = r7.getValidations()
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.Iterator r4 = r4.iterator()
        L53:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L65
            java.lang.Object r7 = r4.next()
            r0 = r7
            com.expedia.bookings.data.sdui.form.SDUIValidation r0 = (com.expedia.bookings.data.sdui.form.SDUIValidation) r0
            boolean r0 = r0 instanceof com.expedia.bookings.data.sdui.form.SDUIMaxLengthInputValidation
            if (r0 == 0) goto L53
            r5 = r7
        L65:
            com.expedia.bookings.data.sdui.form.SDUIValidation r5 = (com.expedia.bookings.data.sdui.form.SDUIValidation) r5
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.MILLISECONDS
            long r2 = r6.getLast()
            long r6 = r6.getFirst()
            long r2 = r2 - r6
            long r6 = r4.toDays(r2)
            int r4 = (int) r6
            int r4 = r4 + r1
            if (r5 == 0) goto L87
            com.expedia.bookings.data.sdui.form.SDUIMaxLengthInputValidation r5 = (com.expedia.bookings.data.sdui.form.SDUIMaxLengthInputValidation) r5
            int r6 = r5.getMaxLength()
            if (r4 <= r6) goto L87
            java.lang.String r5 = r5.getErrorMessage()
            goto L8a
        L87:
            java.lang.String r5 = ""
            r1 = 0
        L8a:
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r1)
            r4.<init>(r6, r5)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.search.p140ui.component.factory.SearchFormItemFactoryImpl.getDatePickerError(boolean, kotlin.ranges.LongRange, com.expedia.bookings.data.sdui.search.SDUISearchFormElement):kotlin.Pair");
    }

    private final String getTravelers(TravelerSelectionInfo travelers) {
        List<Room> rooms;
        if (travelers == null || (rooms = travelers.getRooms()) == null) {
            return null;
        }
        int totalTravelersInRoom = 0;
        if (this.productFlavourFeatureConfig.shouldRemoveRoomsTexts()) {
            StrUtils strUtils = StrUtils.INSTANCE;
            StringSource stringSource = this.stringSource;
            Iterator<T> it = rooms.iterator();
            while (it.hasNext()) {
                totalTravelersInRoom += ((Room) it.next()).getTotalTravelersInRoom();
            }
            return strUtils.formatTravelerStringV2(stringSource, totalTravelersInRoom);
        }
        StrUtils strUtils2 = StrUtils.INSTANCE;
        StringSource stringSource2 = this.stringSource;
        int size = rooms.size();
        Iterator<T> it4 = rooms.iterator();
        while (it4.hasNext()) {
            totalTravelersInRoom += ((Room) it4.next()).getTotalTravelersInRoom();
        }
        return strUtils2.formatTravelerAndRoomStringV2(stringSource2, size, totalTravelersInRoom);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.Pair<java.lang.Boolean, java.lang.String> getTypeAheadError(boolean r2, com.expedia.bookings.data.SuggestionV4 r3, com.expedia.bookings.data.sdui.search.SDUISearchFormElement r4) {
        /*
            r1 = this;
            if (r2 == 0) goto L3c
            java.lang.String r2 = "null cannot be cast to non-null type com.expedia.bookings.data.sdui.search.SDUISearchFormInputField"
            kotlin.jvm.internal.Intrinsics.m123813h(r4, r2)
            com.expedia.bookings.data.sdui.search.SDUISearchFormInputField r4 = (com.expedia.bookings.data.sdui.search.SDUISearchFormInputField) r4
            java.util.List r2 = r4.getValidations()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        L13:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L25
            java.lang.Object r4 = r2.next()
            r0 = r4
            com.expedia.bookings.data.sdui.form.SDUIValidation r0 = (com.expedia.bookings.data.sdui.form.SDUIValidation) r0
            boolean r0 = r0 instanceof com.expedia.bookings.data.sdui.form.SDUIRequiredInputValidation
            if (r0 == 0) goto L13
            goto L26
        L25:
            r4 = 0
        L26:
            com.expedia.bookings.data.sdui.form.SDUIValidation r4 = (com.expedia.bookings.data.sdui.form.SDUIValidation) r4
            if (r3 != 0) goto L3c
            if (r4 == 0) goto L32
            java.lang.String r2 = r4.getErrorMessage()
            if (r2 != 0) goto L3a
        L32:
            com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource r1 = r1.stringSource
            int r2 = com.expedia.bookings.androidcommon.C10001R.string.fix_lodging_search_error_no_destination
            java.lang.String r2 = r1.fetch(r2)
        L3a:
            r1 = 1
            goto L3f
        L3c:
            java.lang.String r2 = ""
            r1 = 0
        L3f:
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r3.<init>(r1, r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.search.p140ui.component.factory.SearchFormItemFactoryImpl.getTypeAheadError(boolean, com.expedia.bookings.data.SuggestionV4, com.expedia.bookings.data.sdui.search.SDUISearchFormElement):kotlin.Pair");
    }

    @Override // com.expedia.search.p140ui.component.factory.SearchFormItemFactory
    @NotNull
    public List<AbstractC36062d<?>> createEGCItems(@NotNull List<? extends SDUISearchFormElement> elements, LongRange selectedDates, TravelerSelectionInfo travelers, SuggestionV4 destination, boolean submitButtonClicked) {
        SuggestionV4.RegionNames regionNames;
        Intrinsics.checkNotNullParameter(elements, "elements");
        ArrayList arrayList = new ArrayList();
        boolean z14 = false;
        for (SDUISearchFormElement sDUISearchFormElement : elements) {
            Intrinsics.m123813h(sDUISearchFormElement, "null cannot be cast to non-null type com.expedia.bookings.data.sdui.search.SDUISearchFormInputField");
            SDUISearchFormInputField sDUISearchFormInputField = (SDUISearchFormInputField) sDUISearchFormElement;
            SDUISearchFormAction action = sDUISearchFormInputField.getAction();
            if (action instanceof SDUIOpenDatePickerAction) {
                Pair<Boolean, String> datePickerError = getDatePickerError(submitButtonClicked, selectedDates, sDUISearchFormElement);
                boolean zBooleanValue = datePickerError.m122967a().booleanValue();
                String strM122968b = datePickerError.m122968b();
                if (zBooleanValue) {
                    z14 = true;
                }
                arrayList.add(this.dateFieldFactory.createDateField(sDUISearchFormInputField, selectedDates, (SDUIOpenDatePickerAction) action, strM122968b, zBooleanValue));
            } else if (action instanceof SDUIOpenTravelerSelectorAction) {
                String travelers2 = getTravelers(travelers);
                boolean z15 = submitButtonClicked && travelers == null;
                if (z15) {
                    z14 = true;
                }
                arrayList.add(this.inputFieldFactory.createInputField(sDUISearchFormInputField, travelers2, z15));
            } else if (action instanceof SDUIOpenTypeAheadAction) {
                String label = sDUISearchFormInputField.getLabel();
                String strFetch = (label == null || StringsKt.m130339n0(label)) ? this.stringSource.fetch(C10001R.string.sdui_search_destinations_hint_label) : sDUISearchFormInputField.getLabel();
                Pair<Boolean, String> typeAheadError = getTypeAheadError(submitButtonClicked, destination, sDUISearchFormElement);
                boolean zBooleanValue2 = typeAheadError.m122967a().booleanValue();
                String strM122968b2 = typeAheadError.m122968b();
                if (zBooleanValue2) {
                    z14 = true;
                }
                arrayList.add(this.inputFieldFactory.createInputField(SDUISearchFormInputField.copy$default(sDUISearchFormInputField, null, null, null, null, null, strM122968b2, null, SDUIOpenTypeAheadAction.copy$default((SDUIOpenTypeAheadAction) action, null, null, strFetch, 3, null), null, 351, null), (destination == null || (regionNames = destination.regionNames) == null) ? null : regionNames.displayName, zBooleanValue2));
            } else {
                if (!(action instanceof SDUISubmitSearchFormAction) && action != null) {
                    throw new NoWhenBranchMatchedException();
                }
                arrayList.add(this.inputFieldFactory.createInputField(sDUISearchFormInputField, "", false));
            }
        }
        if (z14) {
            arrayList.add(0, this.errorSummary.createErrorField());
        }
        return arrayList;
    }
}
