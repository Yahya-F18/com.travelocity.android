package com.expedia.packages.udp.priceSummary;

import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import com.expedia.bookings.apollographql.type.TextTheme;
import com.expedia.bookings.apollographql.type.TextWeight;
import com.expedia.bookings.data.DrawableResource;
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
import com.expedia.bookings.data.sdui.SDUIGraphic;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIMark;
import com.expedia.bookings.data.sdui.text.SDUIText;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.extensions.TextThemeExtensionsKt;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.StringExtKt;
import com.expedia.packages.data.PricePresentationDialogData;
import com.expedia.packages.udp.data.PackagesPriceTableViewModel;
import com.expedia.packages.udp.tracking.PackagesUDPTracking;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import e43.InterfaceC23962j;
import e43.PriceAdditionInformation;
import e43.PriceTableAdditionInformation;
import e43.PriceTableLineBadge;
import e43.PriceTableLineItem;
import e43.PriceTableLineItemEntry;
import e43.PriceTableLineText;
import e43.PriceTablePrimaryMessages;
import e43.PriceTableSection;
import e43.PriceTableSubsection;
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
import md0.tn3;
import org.jetbrains.annotations.NotNull;
import x23.IconInfo;

/* compiled from: PackagesPriceTableViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0013\u0010%\u001a\u00020$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010)\u001a\u00020(*\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010)\u001a\u00020,*\u00020+H\u0002¢\u0006\u0004\b)\u0010-J+\u00105\u001a\u0002042\u0006\u0010/\u001a\u00020.2\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b5\u00106J\u0017\u0010:\u001a\u0002092\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b:\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010=R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010>R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010?¨\u0006@"}, m122960d2 = {"Lcom/expedia/packages/udp/priceSummary/PackagesPriceTableViewModelFactoryImpl;", "Lcom/expedia/packages/udp/priceSummary/PackagesPriceTableViewModelFactory;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "fetchResources", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "namedDrawableFinder", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "pkgUDPTracking", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationSection;", "section", "Le43/t0;", "sections", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationSection;)Le43/t0;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;", "Le43/v;", "toPriceTableLineItem", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItem;)Le43/v;", "Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;", "Le43/w;", "toPriceTableLineItemEntry", "(Lcom/expedia/bookings/data/pricepresentation/PricePresentationLineItemEntry;)Le43/w;", "Lcom/expedia/bookings/data/sdui/SDUIGraphic;", "graphic", "Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "getLeadingGraphicForOneKeyMessage", "(Lcom/expedia/bookings/data/sdui/SDUIGraphic;)Lcom/expedia/bookings/data/DrawableResource$ResIdHolder;", "handlePriceLineTextGraphic", "Lcom/expedia/bookings/data/pricepresentation/PriceLineText;", "Le43/i0;", "toPriceTableLineText", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineText;)Le43/i0;", "Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;", "Le43/u;", "toPriceLineBadge", "(Lcom/expedia/bookings/data/pricepresentation/PriceLineBadge;)Le43/u;", "Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;", "Le43/l;", "toAdditionalInfo", "(Lcom/expedia/bookings/data/pricepresentation/AdditionalInformation;)Le43/l;", "Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;", "Le43/g;", "(Lcom/expedia/bookings/data/pricepresentation/PriceAdditionalInformationItem;)Le43/g;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lmd0/sn3;", "theme", "Lmd0/tn3;", TextElement.JSON_PROPERTY_WEIGHT, "", "getSpannableString", "(Ljava/lang/String;Lmd0/sn3;Lmd0/tn3;)Ljava/lang/CharSequence;", "Lcom/expedia/packages/data/PricePresentationDialogData;", "pricePresentation", "Lcom/expedia/packages/udp/data/PackagesPriceTableViewModel;", "create", "(Lcom/expedia/packages/data/PricePresentationDialogData;)Lcom/expedia/packages/udp/data/PackagesPriceTableViewModel;", "Lcom/expedia/bookings/androidcommon/utils/fetchresource/IFetchResources;", "Lcom/expedia/bookings/androidcommon/utils/NamedDrawableFinder;", "Lcom/expedia/packages/udp/tracking/PackagesUDPTracking;", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesPriceTableViewModelFactoryImpl implements PackagesPriceTableViewModelFactory {
    public static final int $stable = 8;

    @NotNull
    private final IFetchResources fetchResources;

    @NotNull
    private final NamedDrawableFinder namedDrawableFinder;

    @NotNull
    private final PackagesUDPTracking pkgUDPTracking;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public PackagesPriceTableViewModelFactoryImpl(@NotNull IFetchResources fetchResources, @NotNull NamedDrawableFinder namedDrawableFinder, @NotNull PackagesUDPTracking pkgUDPTracking, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(fetchResources, "fetchResources");
        Intrinsics.checkNotNullParameter(namedDrawableFinder, "namedDrawableFinder");
        Intrinsics.checkNotNullParameter(pkgUDPTracking, "pkgUDPTracking");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.fetchResources = fetchResources;
        this.namedDrawableFinder = namedDrawableFinder;
        this.pkgUDPTracking = pkgUDPTracking;
        this.tnLEvaluator = tnLEvaluator;
    }

    private final DrawableResource.ResIdHolder getLeadingGraphicForOneKeyMessage(SDUIGraphic graphic) {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.OneKeyLoyaltyFeatureToggle, false, 2, null)) {
            return handlePriceLineTextGraphic(graphic);
        }
        return null;
    }

    private final CharSequence getSpannableString(String text, sn3 theme, tn3 weight) {
        SpannableString spannableString = new SpannableString(text);
        spannableString.setSpan(new ForegroundColorSpan(this.fetchResources.color(TextThemeExtensionsKt.getTextColorFromTheme(theme))), 0, text.length(), 33);
        spannableString.setSpan(TextThemeExtensionsKt.getStyleSpanFromWeight(weight), 0, text.length(), 33);
        return spannableString;
    }

    private final DrawableResource.ResIdHolder handlePriceLineTextGraphic(SDUIGraphic graphic) {
        if (graphic.getIcon() != null) {
            NamedDrawableFinder namedDrawableFinder = this.namedDrawableFinder;
            SDUIIcon icon = graphic.getIcon();
            Integer iconDrawableIdFromName = namedDrawableFinder.getIconDrawableIdFromName(icon != null ? icon.getId() : null);
            if (iconDrawableIdFromName == null) {
                return null;
            }
            int iIntValue = iconDrawableIdFromName.intValue();
            SDUIIcon icon2 = graphic.getIcon();
            return new DrawableResource.ResIdHolder(iIntValue, icon2 != null ? icon2.getDescription() : null, false, 4, null);
        }
        if (graphic.getMark() != null) {
            NamedDrawableFinder namedDrawableFinder2 = this.namedDrawableFinder;
            SDUIMark mark = graphic.getMark();
            Integer markDrawableIdFromName = namedDrawableFinder2.getMarkDrawableIdFromName(mark != null ? mark.getToken() : null);
            if (markDrawableIdFromName != null) {
                int iIntValue2 = markDrawableIdFromName.intValue();
                SDUIMark mark2 = graphic.getMark();
                return new DrawableResource.ResIdHolder(iIntValue2, mark2 != null ? mark2.getDescription() : null, false, 4, null);
            }
        }
        return null;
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

    private final PriceTableAdditionInformation toAdditionalInfo(final AdditionalInformation additionalInformation) {
        ArrayList arrayList;
        InterfaceC23962j interfaceC23962j = new InterfaceC23962j() { // from class: com.expedia.packages.udp.priceSummary.PackagesPriceTableViewModelFactoryImpl$toAdditionalInfo$listener$1
            @Override // e43.InterfaceC23962j
            public void infoIconClicked() {
                if (additionalInformation.getAnalytics() != null) {
                    PackagesPriceTableViewModelFactoryImpl packagesPriceTableViewModelFactoryImpl = this;
                    AdditionalInformation additionalInformation2 = additionalInformation;
                    PackagesUDPTracking packagesUDPTracking = packagesPriceTableViewModelFactoryImpl.pkgUDPTracking;
                    List<Pair<String, String>> analytics = additionalInformation2.getAnalytics();
                    Intrinsics.m123812g(analytics);
                    packagesUDPTracking.trackClickEvent(analytics);
                }
            }
        };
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
        return new PriceTableAdditionInformation(primary, iconDrawableFromName, iconDescription, closeLabel, secondaries, arrayList, arrayList2, interfaceC23962j);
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
            sn3 graphQlThemeType = theme != null ? PriceLineTextFactoryKt.getGraphQlThemeType(theme) : null;
            TextWeight weight = priceLineText2.getWeight();
            arrayList.add(getSpannableString(primary, graphQlThemeType, weight != null ? PriceLineTextFactoryKt.getGraphQlWeightType(weight) : null));
        }
        return new PriceTableLineItemEntry(priceTablePrimaryMessages, arrayList);
    }

    private final PriceTableLineText toPriceTableLineText(PriceLineText priceLineText) {
        String primary = priceLineText.getPrimary();
        TextTheme theme = priceLineText.getTheme();
        sn3 graphQlThemeType = theme != null ? PriceLineTextFactoryKt.getGraphQlThemeType(theme) : null;
        TextWeight weight = priceLineText.getWeight();
        CharSequence spannableString = getSpannableString(primary, graphQlThemeType, weight != null ? PriceLineTextFactoryKt.getGraphQlWeightType(weight) : null);
        AdditionalInformation additionalInfo = priceLineText.getAdditionalInfo();
        PriceTableAdditionInformation additionalInfo2 = additionalInfo != null ? toAdditionalInfo(additionalInfo) : null;
        SDUIGraphic graphic = priceLineText.getGraphic();
        DrawableResource.ResIdHolder leadingGraphicForOneKeyMessage = graphic != null ? getLeadingGraphicForOneKeyMessage(graphic) : null;
        PriceAdditionalInformationItem additionalInformation = priceLineText.getAdditionalInformation();
        return new PriceTableLineText(spannableString, additionalInfo2, additionalInformation != null ? toAdditionalInfo(additionalInformation) : null, leadingGraphicForOneKeyMessage);
    }

    @Override // com.expedia.packages.udp.priceSummary.PackagesPriceTableViewModelFactory
    @NotNull
    public PackagesPriceTableViewModel create(@NotNull PricePresentationDialogData pricePresentation) {
        List<PriceLineText> messages;
        PriceLineText priceLineText;
        Intrinsics.checkNotNullParameter(pricePresentation, "pricePresentation");
        String strNullIfBlank = StringExtKt.nullIfBlank(pricePresentation.getContent().getHeader());
        List<PricePresentationSection> sections = pricePresentation.getContent().getSections();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(sections, 10));
        Iterator<T> it = sections.iterator();
        while (it.hasNext()) {
            arrayList.add(sections((PricePresentationSection) it.next()));
        }
        PricePresentationFooter footer = pricePresentation.getContent().getFooter();
        return new PackagesPriceTableViewModel(strNullIfBlank, arrayList, (footer == null || (messages = footer.getMessages()) == null || (priceLineText = (PriceLineText) CollectionsKt.firstOrNull(messages)) == null) ? null : toPriceTableLineText(priceLineText), pricePresentation.getTotalPrice());
    }

    private final PriceAdditionInformation toAdditionalInfo(final PriceAdditionalInformationItem priceAdditionalInformationItem) {
        ArrayList arrayList;
        InterfaceC23962j interfaceC23962j = new InterfaceC23962j() { // from class: com.expedia.packages.udp.priceSummary.PackagesPriceTableViewModelFactoryImpl$toAdditionalInfo$listener$2
            @Override // e43.InterfaceC23962j
            public void infoIconClicked() {
                if (priceAdditionalInformationItem.getOpenAnalytics() != null) {
                    PackagesPriceTableViewModelFactoryImpl packagesPriceTableViewModelFactoryImpl = this;
                    PriceAdditionalInformationItem priceAdditionalInformationItem2 = priceAdditionalInformationItem;
                    PackagesUDPTracking packagesUDPTracking = packagesPriceTableViewModelFactoryImpl.pkgUDPTracking;
                    List<Pair<String, String>> openAnalytics = priceAdditionalInformationItem2.getOpenAnalytics();
                    Intrinsics.m123812g(openAnalytics);
                    packagesUDPTracking.trackClickEvent(openAnalytics);
                }
            }
        };
        Drawable iconDrawableFromName = this.namedDrawableFinder.getIconDrawableFromName(priceAdditionalInformationItem.getIconId());
        String iconDescription = priceAdditionalInformationItem.getIconDescription();
        String closeLabel = priceAdditionalInformationItem.getCloseLabel();
        if (closeLabel == null) {
            closeLabel = "";
        }
        String str = closeLabel;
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
        return new PriceAdditionInformation("", iconDrawableFromName, iconDescription, str, C41063f.m123527n(), arrayList, interfaceC23962j);
    }
}
