package com.expedia.bookings.data.pricepresentation;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.text.SDUIText;
import com.expedia.bookings.data.sdui.text.SDUITextFactory;
import ge.EgdsButton;
import ge.EgdsText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopoverGridSection;
import p587rx.EgdsDialogFooter;
import p587rx.EgdsStackedDialogFooter;
import p587rx.PricePresentationAdditionalInformationDialog;

/* compiled from: AdditionalInformationDialogFactory.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130\t0\u0006*\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/AdditionalInformationDialogFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformationDialogFactory;", "Lcom/expedia/bookings/data/sdui/text/SDUITextFactory;", "sduiTextFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/text/SDUITextFactory;)V", "", "Lrx/uc$b;", "enrichedSecondaries", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/sdui/text/SDUIText;", "transformEnrichedSecondary", "(Ljava/util/List;)Ljava/util/List;", "Lrx/uc;", "additionInfo", "Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "create", "(Lrx/uc;)Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "Lke/l;", "", "toAnalytics", "(Lke/l;)Ljava/util/List;", "Lcom/expedia/bookings/data/sdui/text/SDUITextFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AdditionalInformationDialogFactoryImpl implements AdditionalInformationDialogFactory {

    @NotNull
    private final SDUITextFactory sduiTextFactory;

    public AdditionalInformationDialogFactoryImpl(@NotNull SDUITextFactory sduiTextFactory) {
        Intrinsics.checkNotNullParameter(sduiTextFactory, "sduiTextFactory");
        this.sduiTextFactory = sduiTextFactory;
    }

    private final List<Pair<SDUIText, SDUIText>> transformEnrichedSecondary(List<PricePresentationAdditionalInformationDialog.EnrichedSecondary> enrichedSecondaries) {
        Unit unit;
        String primary;
        AdditionalInformationPopoverGridSection.PrimaryMessage2 primaryMessage;
        AdditionalInformationPopoverGridSection.OnPriceLineText3 onPriceLineText;
        String primary2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = enrichedSecondaries.iterator();
        while (it.hasNext()) {
            AdditionalInformationPopoverGridSection additionalInformationPopoverGridSection = ((PricePresentationAdditionalInformationDialog.EnrichedSecondary) it.next()).getAdditionalInformationPopoverSection().getAdditionalInformationPopoverGridSection();
            if (additionalInformationPopoverGridSection != null) {
                Iterator<T> it4 = additionalInformationPopoverGridSection.m208836a().iterator();
                while (it4.hasNext()) {
                    for (AdditionalInformationPopoverGridSection.Item item : ((AdditionalInformationPopoverGridSection.SubSection) it4.next()).m208881b()) {
                        SDUITextFactory sDUITextFactory = this.sduiTextFactory;
                        AdditionalInformationPopoverGridSection.OnPriceLineText1 onPriceLineText2 = item.getName().getPrimaryMessage().getOnPriceLineText();
                        String str = "";
                        if (onPriceLineText2 == null || (primary = onPriceLineText2.getPrimary()) == null) {
                            primary = "";
                        }
                        SDUIText sDUITextCreate = sDUITextFactory.create(new EgdsText(primary));
                        SDUITextFactory sDUITextFactory2 = this.sduiTextFactory;
                        AdditionalInformationPopoverGridSection.EnrichedValue enrichedValue = item.getEnrichedValue();
                        if (enrichedValue != null && (primaryMessage = enrichedValue.getPrimaryMessage()) != null && (onPriceLineText = primaryMessage.getOnPriceLineText()) != null && (primary2 = onPriceLineText.getPrimary()) != null) {
                            str = primary2;
                        }
                        arrayList.add(TuplesKt.m122991a(sDUITextCreate, sDUITextFactory2.create(new EgdsText(str))));
                    }
                }
                unit = Unit.f159932a;
            } else {
                unit = null;
            }
            if (unit != null) {
                arrayList2.add(unit);
            }
        }
        return arrayList;
    }

    @Override // com.expedia.bookings.data.pricepresentation.AdditionalInformationDialogFactory
    @NotNull
    public PriceAdditionalInformationItem create(@NotNull PricePresentationAdditionalInformationDialog additionInfo) {
        EgdsDialogFooter egdsDialogFooter;
        EgdsStackedDialogFooter egdsStackedDialogFooter;
        List<EgdsStackedDialogFooter.Button> listM208884a;
        EgdsStackedDialogFooter.Button button;
        EgdsButton egdsButton;
        ClientSideAnalytics clientSideAnalytics;
        ClientSideAnalytics clientSideAnalytics2;
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(additionInfo, "additionInfo");
        PricePresentationAdditionalInformationDialog.Icon icon3 = additionInfo.getIcon();
        String primary = null;
        String id4 = (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getId();
        PricePresentationAdditionalInformationDialog.Icon icon4 = additionInfo.getIcon();
        String description = (icon4 == null || (icon = icon4.getIcon()) == null) ? null : icon.getDescription();
        List<Pair<SDUIText, SDUIText>> listTransformEnrichedSecondary = transformEnrichedSecondary(additionInfo.m209054b());
        PricePresentationAdditionalInformationDialog.CloseAnalytics closeAnalytics = additionInfo.getCloseAnalytics();
        List<Pair<String, String>> analytics = (closeAnalytics == null || (clientSideAnalytics2 = closeAnalytics.getClientSideAnalytics()) == null) ? null : toAnalytics(clientSideAnalytics2);
        PricePresentationAdditionalInformationDialog.OpenAnalytics openAnalytics = additionInfo.getOpenAnalytics();
        List<Pair<String, String>> analytics2 = (openAnalytics == null || (clientSideAnalytics = openAnalytics.getClientSideAnalytics()) == null) ? null : toAnalytics(clientSideAnalytics);
        PricePresentationAdditionalInformationDialog.Footer footer = additionInfo.getFooter();
        if (footer != null && (egdsDialogFooter = footer.getEgdsDialogFooter()) != null && (egdsStackedDialogFooter = egdsDialogFooter.getEgdsStackedDialogFooter()) != null && (listM208884a = egdsStackedDialogFooter.m208884a()) != null && (button = (EgdsStackedDialogFooter.Button) CollectionsKt.m123361v0(listM208884a)) != null && (egdsButton = button.getEgdsButton()) != null) {
            primary = egdsButton.getPrimary();
        }
        return new PriceAdditionalInformationItem(id4, description, listTransformEnrichedSecondary, analytics, analytics2, primary);
    }

    @NotNull
    public final List<Pair<String, String>> toAnalytics(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return C41062e.m123518e(TuplesKt.m122991a(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName()));
    }
}
