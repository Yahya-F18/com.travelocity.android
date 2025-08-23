package com.expedia.bookings.sdui.factory;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.apollographql.type.TextTheme;
import com.expedia.bookings.data.pricepresentation.AdditionalInformation;
import com.expedia.bookings.data.pricepresentation.PriceAdditionalInformationItem;
import com.expedia.bookings.data.pricepresentation.PriceLineBadge;
import com.expedia.bookings.data.pricepresentation.PriceLineText;
import com.expedia.bookings.data.pricepresentation.PriceLineTextFactoryKt;
import com.expedia.bookings.data.pricepresentation.PricePresentationFooter;
import com.expedia.bookings.data.pricepresentation.PricePresentationLineItem;
import com.expedia.bookings.data.pricepresentation.PricePresentationLineItemEntry;
import com.expedia.bookings.data.pricepresentation.PricePresentationSection;
import com.expedia.bookings.data.pricepresentation.PricePresentationSubSection;
import com.expedia.bookings.data.pricepresentation.PrimaryMessage;
import com.expedia.bookings.data.sdui.text.SDUIText;
import com.expedia.bookings.data.sdui.trips.SDUIPricePresentationCard;
import com.expedia.bookings.extensions.TextThemeExtensionsKt;
import com.expedia.bookings.sdui.TripsPriceTableViewModel;
import com.expedia.bookings.utils.StringExtKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import e43.PriceAdditionInformation;
import e43.PriceTableAdditionInformation;
import e43.PriceTableLineBadge;
import e43.PriceTableLineItem;
import e43.PriceTableLineItemEntry;
import e43.PriceTableLineText;
import e43.PriceTablePrimaryMessages;
import e43.PriceTableSection;
import e43.PriceTableSubsection;
import j23.AbstractC36062d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import org.jetbrains.annotations.NotNull;
import x23.IconInfo;

/* compiled from: TripsPriceTableFactory.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0017\u001a\u00020\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\u001f\u001a\u00020\"*\u00020!H\u0002¢\u0006\u0004\b\u001f\u0010#J!\u0010)\u001a\u00020(2\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010.\u001a\u00020-2\u0006\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00101¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/sdui/factory/TripsPriceTableFactoryImpl;", "Lcom/expedia/bookings/sdui/factory/TripsPriceTableFactory;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "resourceSource", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;)V", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationSection;", "section", "Le43/t0;", "sections", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationSection;)Le43/t0;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "Le43/v;", "toPriceTableLineItem", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;)Le43/v;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "Le43/w;", "toPriceTableLineItemEntry", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;)Le43/w;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "Le43/i0;", "toPriceTableLineText", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineText;)Le43/i0;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;", "Le43/u;", "toPriceLineBadge", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;)Le43/u;", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "Le43/l;", "toAdditionalInfo", "(Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;)Le43/l;", "Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "Le43/g;", "(Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;)Le43/g;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "", "getSpannableString", "(Ljava/lang/String;Lmd0/sn3;)Ljava/lang/CharSequence;", "Lcom/expedia/bookings/data/sdui/trips/SDUIPricePresentationCard;", "pricePresentation", "Lj23/d$v0;", "create", "(Lcom/expedia/bookings/data/sdui/trips/SDUIPricePresentationCard;)Lj23/d$v0;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsPriceTableFactoryImpl implements TripsPriceTableFactory {
    public static final int $stable = 8;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final IFetchResources resourceSource;

    public TripsPriceTableFactoryImpl(@NotNull IFetchResources resourceSource, @NotNull NamedDrawableFinder namedDrawableFinder) {
        Intrinsics.checkNotNullParameter(resourceSource, "resourceSource");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        this.resourceSource = resourceSource;
        this.namedDrawableFinder = namedDrawableFinder;
    }

    private final CharSequence getSpannableString(String text, sn3 theme) {
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new ForegroundColorSpan(this.resourceSource.color(TextThemeExtensionsKt.getTextColorFromTheme(theme))), 0, text.length(), 33);
        return spannableString;
    }

    private final PriceTableSection sections(PricePresentationSection section) {
        PricePresentationLineItem header = section.getHeader();
        PriceTableLineItem priceTableLineItem = header != null ? toPriceTableLineItem(header) : null;
        List<PricePresentationSubSection> subSections = section.getSubSections();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(subSections, 10));
        for (PricePresentationSubSection pricePresentationSubSection : subSections) {
            PricePresentationLineItem header2 = pricePresentationSubSection.getHeader();
            PriceTableLineItem priceTableLineItem2 = header2 != null ? toPriceTableLineItem(header2) : null;
            List<PricePresentationLineItem> items = pricePresentationSubSection.getItems();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                PriceTableLineItem priceTableLineItem3 = toPriceTableLineItem((PricePresentationLineItem) it.next());
                if (priceTableLineItem3 != null) {
                    arrayList2.add(priceTableLineItem3);
                }
            }
            arrayList.add(new PriceTableSubsection(priceTableLineItem2, arrayList2));
        }
        return new PriceTableSection(priceTableLineItem, arrayList);
    }

    private final PriceTableAdditionInformation toAdditionalInfo(AdditionalInformation additionalInformation) {
        ArrayList arrayList;
        String primary = additionalInformation.getPrimary();
        Drawable iconDrawableFromName = this.namedDrawableFinder.getIconDrawableFromName(additionalInformation.getIconId());
        String iconDescription = additionalInformation.getIconDescription();
        String closeLabel = additionalInformation.getCloseLabel();
        List<String> secondaries = additionalInformation.getSecondaries();
        List<Pair<SDUIText, SDUIText>> enrichedSecondariesPair = additionalInformation.getEnrichedSecondariesPair();
        if (enrichedSecondariesPair != null) {
            List<Pair<SDUIText, SDUIText>> list = enrichedSecondariesPair;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(TuplesKt.m122991a(((SDUIText) pair.m122970e()).getText(), ((SDUIText) pair.m122971f()).getText()));
            }
        } else {
            arrayList = null;
        }
        List<SDUIText> enrichedSecondaries = additionalInformation.getEnrichedSecondaries();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(enrichedSecondaries, 10));
        Iterator<T> it4 = enrichedSecondaries.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((SDUIText) it4.next()).getText());
        }
        return new PriceTableAdditionInformation(primary, iconDrawableFromName, iconDescription, closeLabel, secondaries, arrayList, arrayList2, null, 128, null);
    }

    private final PriceTableLineBadge toPriceLineBadge(PriceLineBadge priceLineBadge) {
        return new PriceTableLineBadge(priceLineBadge.getText(), priceLineBadge.getAccessibility(), new IconInfo(this.namedDrawableFinder.getIconDrawableIdFromName(priceLineBadge.getIcon()), null, 2, null), priceLineBadge.getTheme());
    }

    private final PriceTableLineItem toPriceTableLineItem(PricePresentationLineItem pricePresentationLineItem) {
        PriceTableLineItemEntry priceTableLineItemEntry = toPriceTableLineItemEntry(pricePresentationLineItem.getName());
        if (priceTableLineItemEntry == null) {
            return null;
        }
        PricePresentationLineItemEntry enrichedValue = pricePresentationLineItem.getEnrichedValue();
        return new PriceTableLineItem(priceTableLineItemEntry, enrichedValue != null ? toPriceTableLineItemEntry(enrichedValue) : null);
    }

    private final PriceTableLineItemEntry toPriceTableLineItemEntry(PricePresentationLineItemEntry pricePresentationLineItemEntry) {
        PrimaryMessage primaryMessage = pricePresentationLineItemEntry.getPrimaryMessage();
        if (primaryMessage == null) {
            return null;
        }
        PriceLineText priceLineText = primaryMessage.getPriceLineText();
        PriceTableLineText priceTableLineText = priceLineText != null ? toPriceTableLineText(priceLineText) : null;
        PriceLineBadge priceLineBadge = primaryMessage.getPriceLineBadge();
        PriceTablePrimaryMessages priceTablePrimaryMessages = new PriceTablePrimaryMessages(priceTableLineText, priceLineBadge != null ? toPriceLineBadge(priceLineBadge) : null);
        List<PriceLineText> secondaryMessages = pricePresentationLineItemEntry.getSecondaryMessages();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(secondaryMessages, 10));
        for (PriceLineText priceLineText2 : secondaryMessages) {
            String primary = priceLineText2.getPrimary();
            TextTheme theme = priceLineText2.getTheme();
            arrayList.add(getSpannableString(primary, theme != null ? PriceLineTextFactoryKt.getGraphQlThemeType(theme) : null));
        }
        return new PriceTableLineItemEntry(priceTablePrimaryMessages, arrayList);
    }

    private final PriceTableLineText toPriceTableLineText(PriceLineText priceLineText) {
        String primary = priceLineText.getPrimary();
        TextTheme theme = priceLineText.getTheme();
        CharSequence spannableString = getSpannableString(primary, theme != null ? PriceLineTextFactoryKt.getGraphQlThemeType(theme) : null);
        AdditionalInformation additionalInfo = priceLineText.getAdditionalInfo();
        PriceTableAdditionInformation additionalInfo2 = additionalInfo != null ? toAdditionalInfo(additionalInfo) : null;
        PriceAdditionalInformationItem additionalInformation = priceLineText.getAdditionalInformation();
        return new PriceTableLineText(spannableString, additionalInfo2, additionalInformation != null ? toAdditionalInfo(additionalInformation) : null, null);
    }

    @Override // com.expedia.bookings.sdui.factory.TripsPriceTableFactory
    @NotNull
    public AbstractC36062d.PriceTable create(@NotNull SDUIPricePresentationCard pricePresentation) {
        List<PriceLineText> messages;
        PriceLineText priceLineText;
        Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
        String strNullIfBlank = StringExtKt.nullIfBlank(pricePresentation.getPricePresentation().getHeader());
        List<PricePresentationSection> sections = pricePresentation.getPricePresentation().getSections();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(sections, 10));
        Iterator<T> it = sections.iterator();
        while (it.hasNext()) {
            arrayList.add(sections((PricePresentationSection) it.next()));
        }
        PricePresentationFooter footer = pricePresentation.getPricePresentation().getFooter();
        return new AbstractC36062d.PriceTable(new TripsPriceTableViewModel(strNullIfBlank, arrayList, (footer == null || (messages = footer.getMessages()) == null || (priceLineText = (PriceLineText) CollectionsKt.firstOrNull(messages)) == null) ? null : toPriceTableLineText(priceLineText)));
    }

    private final PriceAdditionInformation toAdditionalInfo(PriceAdditionalInformationItem priceAdditionalInformationItem) {
        ArrayList arrayList;
        Drawable iconDrawableFromName = this.namedDrawableFinder.getIconDrawableFromName(priceAdditionalInformationItem.getIconId());
        String iconDescription = priceAdditionalInformationItem.getIconDescription();
        String closeLabel = priceAdditionalInformationItem.getCloseLabel();
        if (closeLabel == null) {
            closeLabel = "";
        }
        String str = closeLabel;
        List listM123527n = C41063f.m123527n();
        List<Pair<SDUIText, SDUIText>> enrichedSecondaries = priceAdditionalInformationItem.getEnrichedSecondaries();
        if (enrichedSecondaries != null) {
            List<Pair<SDUIText, SDUIText>> list = enrichedSecondaries;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                arrayList.add(TuplesKt.m122991a(((SDUIText) pair.m122970e()).getText(), ((SDUIText) pair.m122971f()).getText()));
            }
        } else {
            arrayList = null;
        }
        return new PriceAdditionInformation("", iconDrawableFromName, iconDescription, str, listM123527n, arrayList, null, 64, null);
    }
}
