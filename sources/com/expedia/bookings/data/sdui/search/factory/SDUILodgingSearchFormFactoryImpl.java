package com.expedia.bookings.data.sdui.search.factory;

import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.search.SDUILodgingSearchForm;
import com.expedia.bookings.data.sdui.search.SDUILodgingSearchFormInputIds;
import com.expedia.bookings.data.sdui.search.SDUISearchFormButton;
import com.expedia.bookings.data.sdui.search.SDUISearchFormElement;
import com.expedia.bookings.data.sdui.search.SDUISearchFormErrorSummary;
import ge.EgdsErrorSummary;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mg.LodgingSearchForm;
import mg.LodgingSearchFormInputIds;
import org.jetbrains.annotations.NotNull;
import p289hf.EgdsSearchForm;

/* compiled from: SDUILodgingSearchFormFactory.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/factory/SDUILodgingSearchFormFactoryImpl;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUILodgingSearchFormFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormElementFactory;", "elementFactory", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormButtonFactory;", "buttonFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormElementFactory;Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormButtonFactory;)V", "Lhf/f;", "egdsSearchForm", "Lmg/a;", "egdsLodgingSearchForm", "Lge/t2;", "errorSummary", "Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchForm;", "createSearchForm", "(Lhf/f;Lmg/a;Lge/t2;)Lcom/expedia/bookings/data/sdui/search/SDUILodgingSearchForm;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormElementFactory;", "Lcom/expedia/bookings/data/sdui/search/factory/SDUISearchFormButtonFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SDUILodgingSearchFormFactoryImpl implements SDUILodgingSearchFormFactory {

    @NotNull
    private final SDUISearchFormButtonFactory buttonFactory;

    @NotNull
    private final SDUISearchFormElementFactory elementFactory;

    public SDUILodgingSearchFormFactoryImpl(@NotNull SDUISearchFormElementFactory elementFactory, @NotNull SDUISearchFormButtonFactory buttonFactory) {
        Intrinsics.checkNotNullParameter(elementFactory, "elementFactory");
        Intrinsics.checkNotNullParameter(buttonFactory, "buttonFactory");
        this.elementFactory = elementFactory;
        this.buttonFactory = buttonFactory;
    }

    @Override // com.expedia.bookings.data.sdui.search.factory.SDUILodgingSearchFormFactory
    @NotNull
    public SDUILodgingSearchForm createSearchForm(@NotNull EgdsSearchForm egdsSearchForm, @NotNull LodgingSearchForm egdsLodgingSearchForm, EgdsErrorSummary errorSummary) {
        String linkName;
        String referrerId;
        EgdsErrorSummary.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        EgdsErrorSummary.ImpressionAnalytics impressionAnalytics2;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics2;
        EgdsErrorSummary.ImpressionAnalytics impressionAnalytics3;
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics3;
        EgdsErrorSummary.Body body;
        Intrinsics.checkNotNullParameter(egdsSearchForm, "egdsSearchForm");
        Intrinsics.checkNotNullParameter(egdsLodgingSearchForm, "egdsLodgingSearchForm");
        LodgingSearchForm.Button button = egdsLodgingSearchForm.getButton();
        List<EgdsSearchForm.Element> listM94709a = egdsSearchForm.m94709a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM94709a.iterator();
        while (it.hasNext()) {
            SDUISearchFormElement sDUISearchFormElementCreateSearchFormElement = this.elementFactory.createSearchFormElement(((EgdsSearchForm.Element) it.next()).getEgdsSearchFormElement());
            if (sDUISearchFormElementCreateSearchFormElement != null) {
                arrayList.add(sDUISearchFormElementCreateSearchFormElement);
            }
        }
        SDUISearchFormButton sDUISearchFormButtonCreateButton = this.buttonFactory.createButton(button.getEgdsButton(), button.getEgdsSearchFormButton());
        LodgingSearchFormInputIds lodgingSearchFormInputIds = egdsLodgingSearchForm.getLodgingSearchFormInputIds().getLodgingSearchFormInputIds();
        String dateRangeInputId = lodgingSearchFormInputIds.getDateRangeInputId();
        String destinationInputId = lodgingSearchFormInputIds.getDestinationInputId();
        String travelerSelectorId = lodgingSearchFormInputIds.getTravelerSelectorId();
        List<String> listM164224c = lodgingSearchFormInputIds.m164224c();
        if (listM164224c == null) {
            listM164224c = C41063f.m123527n();
        }
        SDUILodgingSearchFormInputIds sDUILodgingSearchFormInputIds = new SDUILodgingSearchFormInputIds(dateRangeInputId, destinationInputId, travelerSelectorId, listM164224c);
        String event = null;
        String egdsElementId = errorSummary != null ? errorSummary.getEgdsElementId() : null;
        String heading = errorSummary != null ? errorSummary.getHeading() : null;
        String text = (errorSummary == null || (body = errorSummary.getBody()) == null) ? null : body.getText();
        if (errorSummary == null || (impressionAnalytics3 = errorSummary.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics3 = impressionAnalytics3.getClientSideImpressionEventAnalytics()) == null || (linkName = clientSideImpressionEventAnalytics3.getLinkName()) == null) {
            linkName = "Error summary displayed on search form";
        }
        if (errorSummary == null || (impressionAnalytics2 = errorSummary.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalytics2 = impressionAnalytics2.getClientSideImpressionEventAnalytics()) == null || (referrerId = clientSideImpressionEventAnalytics2.getReferrerId()) == null) {
            referrerId = "App.Hotels.Search.Error.Summary.Displayed";
        }
        if (errorSummary != null && (impressionAnalytics = errorSummary.getImpressionAnalytics()) != null && (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) != null) {
            event = clientSideImpressionEventAnalytics.getEvent();
        }
        return new SDUILodgingSearchForm(arrayList, sDUISearchFormButtonCreateButton, sDUILodgingSearchFormInputIds, null, new SDUISearchFormErrorSummary(egdsElementId, heading, text, new SDUIImpressionEventTracking(event, referrerId, linkName)), 8, null);
    }
}
