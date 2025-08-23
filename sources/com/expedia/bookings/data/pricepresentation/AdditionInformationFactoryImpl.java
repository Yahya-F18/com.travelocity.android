package com.expedia.bookings.data.pricepresentation;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.data.sdui.text.SDUIText;
import com.expedia.bookings.data.sdui.text.SDUITextFactory;
import ge.EgdsText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p587rx.AdditionalInformationPopover;
import p587rx.AdditionalInformationPopoverGridSection;
import p587rx.AdditionalInformationPopoverListSection;
import p587rx.AdditionalInformationPopoverTextSection;

/* compiled from: AdditionInformationFactory.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J/\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\u0012\u0010\fJ+\u0010\u0016\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\t\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/data/pricepresentation/AdditionInformationFactoryImpl;", "Lcom/expedia/bookings/data/pricepresentation/AdditionInformationFactory;", "Lcom/expedia/bookings/data/sdui/text/SDUITextFactory;", "sduiTextFactory", "<init>", "(Lcom/expedia/bookings/data/sdui/text/SDUITextFactory;)V", "", "Lrx/q6$b;", "enrichedSecondaries", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/sdui/text/SDUIText;", "transformEnrichedSecondaryPair", "(Ljava/util/List;)Ljava/util/List;", "Lrx/q6;", "additionInfo", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "create", "(Lrx/q6;)Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "transformEnrichedSecondary", "Lrx/q6$a;", "analytics", "", "infoIconAnalytics", "(Lrx/q6$a;)Ljava/util/List;", "Lcom/expedia/bookings/data/sdui/text/SDUITextFactory;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class AdditionInformationFactoryImpl implements AdditionInformationFactory {

    @NotNull
    private final SDUITextFactory sduiTextFactory;

    public AdditionInformationFactoryImpl(@NotNull SDUITextFactory sduiTextFactory) {
        Intrinsics.checkNotNullParameter(sduiTextFactory, "sduiTextFactory");
        this.sduiTextFactory = sduiTextFactory;
    }

    private final List<Pair<SDUIText, SDUIText>> transformEnrichedSecondaryPair(List<AdditionalInformationPopover.EnrichedSecondary> enrichedSecondaries) {
        Unit unit;
        String primary;
        AdditionalInformationPopoverGridSection.PrimaryMessage2 primaryMessage;
        AdditionalInformationPopoverGridSection.OnPriceLineText3 onPriceLineText;
        String primary2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = enrichedSecondaries.iterator();
        while (it.hasNext()) {
            AdditionalInformationPopoverGridSection additionalInformationPopoverGridSection = ((AdditionalInformationPopover.EnrichedSecondary) it.next()).getAdditionalInformationPopoverSection().getAdditionalInformationPopoverGridSection();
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

    @Override // com.expedia.bookings.data.pricepresentation.AdditionInformationFactory
    @NotNull
    public AdditionalInformation create(@NotNull AdditionalInformationPopover additionInfo) {
        Icon icon;
        Icon icon2;
        Intrinsics.checkNotNullParameter(additionInfo, "additionInfo");
        String primary = additionInfo.getPrimary();
        if (primary == null) {
            primary = "";
        }
        AdditionalInformationPopover.Icon icon3 = additionInfo.getIcon();
        String description = null;
        String id4 = (icon3 == null || (icon2 = icon3.getIcon()) == null) ? null : icon2.getId();
        AdditionalInformationPopover.Icon icon4 = additionInfo.getIcon();
        if (icon4 != null && (icon = icon4.getIcon()) != null) {
            description = icon.getDescription();
        }
        String closeLabel = additionInfo.getCloseLabel();
        if (closeLabel == null) {
            closeLabel = "";
        }
        return new AdditionalInformation(primary, id4, description, closeLabel, additionInfo.m208776f(), transformEnrichedSecondaryPair(additionInfo.m208773c()), transformEnrichedSecondary(additionInfo.m208773c()), infoIconAnalytics(additionInfo.getAnalytics()));
    }

    public final List<Pair<String, String>> infoIconAnalytics(AdditionalInformationPopover.Analytics analytics) {
        if (analytics == null) {
            return null;
        }
        return C41062e.m123518e(TuplesKt.m122991a(analytics.getClientSideAnalytics().getReferrerId(), analytics.getClientSideAnalytics().getLinkName()));
    }

    @NotNull
    public final List<SDUIText> transformEnrichedSecondary(@NotNull List<AdditionalInformationPopover.EnrichedSecondary> enrichedSecondaries) {
        Intrinsics.checkNotNullParameter(enrichedSecondaries, "enrichedSecondaries");
        ArrayList arrayList = new ArrayList();
        List<AdditionalInformationPopover.EnrichedSecondary> list = enrichedSecondaries;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            Boolean boolValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            AdditionalInformationPopoverListSection additionalInformationPopoverListSection = ((AdditionalInformationPopover.EnrichedSecondary) it.next()).getAdditionalInformationPopoverSection().getAdditionalInformationPopoverListSection();
            if (additionalInformationPopoverListSection != null) {
                List<AdditionalInformationPopoverListSection.Item> listM208949c = additionalInformationPopoverListSection.getContent().m208949c();
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM208949c, 10));
                Iterator<T> it4 = listM208949c.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(this.sduiTextFactory.create(new EgdsText(((AdditionalInformationPopoverListSection.Item) it4.next()).getText())));
                }
                boolValueOf = Boolean.valueOf(arrayList.addAll(arrayList3));
            }
            if (boolValueOf != null) {
                arrayList2.add(boolValueOf);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator<T> it5 = list.iterator();
        while (it5.hasNext()) {
            AdditionalInformationPopoverTextSection additionalInformationPopoverTextSection = ((AdditionalInformationPopover.EnrichedSecondary) it5.next()).getAdditionalInformationPopoverSection().getAdditionalInformationPopoverTextSection();
            Boolean boolValueOf2 = additionalInformationPopoverTextSection != null ? Boolean.valueOf(arrayList.add(this.sduiTextFactory.create(additionalInformationPopoverTextSection.getText().getEgdsText()))) : null;
            if (boolValueOf2 != null) {
                arrayList4.add(boolValueOf2);
            }
        }
        return arrayList;
    }
}
