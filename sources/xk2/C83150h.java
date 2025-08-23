package xk2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Mark;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p587rx.AdditionalInformationPopover;
import p587rx.AdditionalInformationPopoverGridSection;
import p587rx.AdditionalInformationPopoverListSection;
import p587rx.AdditionalInformationPopoverSection;
import p587rx.AdditionalInformationPopoverTextSection;
import p587rx.InlinePriceLineText;
import p587rx.PriceLineHeading;
import p587rx.PriceLineText;
import p587rx.PricePresentation;
import p587rx.PricePresentationFooter;
import p587rx.PricePresentationLineItem;
import p587rx.PricePresentationLineItemEntry;
import p587rx.PricePresentationLineItemMessage;
import p587rx.PricePresentationSection;
import p587rx.PricePresentationSubSection;
import p587rx.PricePresentationTitle;
import s72.C68037m;
import sy.FreeCancellation;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\r0\f2\b\b\u0002\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\f2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a=\u0010-\u001a\u00020\u00122\u0006\u0010%\u001a\u00020$2\b\u0010'\u001a\u0004\u0018\u00010&2\b\u0010)\u001a\u0004\u0018\u00010(2\b\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Lrx/sc;", "Lsy/f3;", "freeCancellation", "Lxk2/g;", "h", "(Lrx/sc;Lsy/f3;)Lxk2/g;", "Lrx/ld$a;", "Lrx/mc;", PhoneLaunchActivity.TAG, "(Lrx/ld$a;)Lrx/mc;", "Lrx/sc$c;", "section", "", "Lxk2/i;", "priceDetailsLineItems", "priceDetailsTotalItems", "", "shouldUsePriceLineHeading", "", "e", "(Lrx/sc$c;Ljava/util/List;Ljava/util/List;Z)V", "pricePresentation", "Lxk2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrx/sc;)Lxk2/c;", "Lrx/td;", "item", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrx/td;)Lxk2/i;", "b", "(Lrx/td;Z)Lxk2/i;", "Lrx/ud;", "nameItem", "Lxk2/j;", "d", "(Lrx/ud;)Ljava/util/List;", "", "priceLine", "Lrx/q6;", "info", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lke/n2;", "mark", "priceDetailItem", "g", "(Ljava/lang/String;Lrx/q6;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lke/n2;Lxk2/i;)V", "packages_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xk2.h */
/* loaded from: classes2.dex */
public final class C83150h {
    /* renamed from: a */
    public static final Footer m262388a(PricePresentation pricePresentation) {
        List<PricePresentationFooter.Message> listM208546b;
        PriceLineText.AdditionalInfo additionalInfo;
        AdditionalInformationPopover additionalInformationPopover;
        Icon icon;
        PriceLineText.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        Mark mark;
        PriceLineText.Graphic graphic2;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment.OnIcon onIcon;
        Icon icon2;
        PricePresentation.Footer footer = pricePresentation.getFooter();
        PricePresentationFooter pricePresentationFooter = footer != null ? footer.getPricePresentationFooter() : null;
        String header = pricePresentationFooter != null ? pricePresentationFooter.getHeader() : null;
        ArrayList arrayList = new ArrayList();
        if (pricePresentationFooter != null && (listM208546b = pricePresentationFooter.m208546b()) != null) {
            List<PricePresentationFooter.Message> list = listM208546b;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (PricePresentationFooter.Message message : list) {
                PriceLineText priceLineTextM262393f = m262393f(message);
                FooterLineItem footerLineItem = new FooterLineItem(priceLineTextM262393f != null ? priceLineTextM262393f.getPrimary() : null, null, null, null, null, 30, null);
                PriceLineText priceLineTextM262393f2 = m262393f(message);
                if (priceLineTextM262393f2 != null && (graphic2 = priceLineTextM262393f2.getGraphic()) != null && (uIGraphicFragment2 = graphic2.getUIGraphicFragment()) != null && (onIcon = uIGraphicFragment2.getOnIcon()) != null && (icon2 = onIcon.getIcon()) != null) {
                    footerLineItem.m262376f(new Icon(icon2.getId(), icon2.getDescription()));
                }
                PriceLineText priceLineTextM262393f3 = m262393f(message);
                if (priceLineTextM262393f3 != null && (graphic = priceLineTextM262393f3.getGraphic()) != null && (uIGraphicFragment = graphic.getUIGraphicFragment()) != null && (onMark = uIGraphicFragment.getOnMark()) != null && (mark = onMark.getMark()) != null) {
                    footerLineItem.m262377g(new Icon(mark.getToken(), mark.getDescription()));
                }
                PriceLineText priceLineTextM262393f4 = m262393f(message);
                if (priceLineTextM262393f4 != null && (additionalInfo = priceLineTextM262393f4.getAdditionalInfo()) != null && (additionalInformationPopover = additionalInfo.getAdditionalInformationPopover()) != null) {
                    AdditionalInformationPopover.Icon icon3 = additionalInformationPopover.getIcon();
                    if (icon3 != null && (icon = icon3.getIcon()) != null) {
                        footerLineItem.m262374d(new Icon(icon.getId(), icon.getDescription()));
                    }
                    footerLineItem.m262375e(additionalInformationPopover.getPrimary());
                }
                arrayList2.add(Boolean.valueOf(arrayList.add(footerLineItem)));
            }
        }
        return new Footer(header, arrayList);
    }

    /* renamed from: b */
    public static final PriceDetailsLineItem m262389b(PricePresentationLineItem pricePresentationLineItem, boolean z14) {
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage;
        PriceLineText priceLineText;
        List<PricePresentationLineItemEntry.SecondaryMessage> listM209069b;
        PricePresentationLineItemEntry.SecondaryMessage secondaryMessage;
        InlinePriceLineText inlinePriceLineText;
        List<InlinePriceLineText.InlineItem> listM209044a;
        InlinePriceLineText.InlineItem inlineItem;
        PriceLineText priceLineText2;
        String primary;
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage2;
        PricePresentationLineItemMessage pricePresentationLineItemMessage2;
        PriceLineHeading priceLineHeading;
        PriceDetailsLineItem priceDetailsLineItem = new PriceDetailsLineItem(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        PricePresentationLineItemEntry pricePresentationLineItemEntry = pricePresentationLineItem.getName().getPricePresentationLineItemEntry();
        PricePresentationLineItem.EnrichedValue enrichedValue = pricePresentationLineItem.getEnrichedValue();
        PricePresentationLineItemEntry pricePresentationLineItemEntry2 = enrichedValue != null ? enrichedValue.getPricePresentationLineItemEntry() : null;
        if (z14) {
            PriceLineHeading priceLineHeading2 = pricePresentationLineItemEntry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineHeading();
            if (priceLineHeading2 != null) {
                String primary2 = priceLineHeading2.getPrimary();
                PriceLineHeading.AdditionalInfo additionalInfo = priceLineHeading2.getAdditionalInfo();
                AdditionalInformationPopover additionalInformationPopover = additionalInfo != null ? additionalInfo.getAdditionalInformationPopover() : null;
                PriceLineHeading.Icon icon = priceLineHeading2.getIcon();
                m262394g(primary2, additionalInformationPopover, icon != null ? icon.getIcon() : null, null, priceDetailsLineItem);
            }
            if (pricePresentationLineItemEntry2 != null && (primaryMessage2 = pricePresentationLineItemEntry2.getPrimaryMessage()) != null && (pricePresentationLineItemMessage2 = primaryMessage2.getPricePresentationLineItemMessage()) != null && (priceLineHeading = pricePresentationLineItemMessage2.getPriceLineHeading()) != null) {
                priceDetailsLineItem.m262416t(priceLineHeading.getPrimary());
            }
        } else {
            PriceLineText priceLineText3 = pricePresentationLineItemEntry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineText();
            if (priceLineText3 != null) {
                String primary3 = priceLineText3.getPrimary();
                PriceLineText.AdditionalInfo additionalInfo2 = priceLineText3.getAdditionalInfo();
                AdditionalInformationPopover additionalInformationPopover2 = additionalInfo2 != null ? additionalInfo2.getAdditionalInformationPopover() : null;
                PriceLineText.Icon icon2 = priceLineText3.getIcon();
                m262394g(primary3, additionalInformationPopover2, icon2 != null ? icon2.getIcon() : null, null, priceDetailsLineItem);
            }
            if (pricePresentationLineItemEntry2 != null && (primaryMessage = pricePresentationLineItemEntry2.getPrimaryMessage()) != null && (pricePresentationLineItemMessage = primaryMessage.getPricePresentationLineItemMessage()) != null && (priceLineText = pricePresentationLineItemMessage.getPriceLineText()) != null) {
                priceDetailsLineItem.m262416t(priceLineText.getPrimary());
            }
        }
        priceDetailsLineItem.m262415s(m262391d(pricePresentationLineItemEntry));
        if (pricePresentationLineItemEntry2 != null && (listM209069b = pricePresentationLineItemEntry2.m209069b()) != null && (secondaryMessage = (PricePresentationLineItemEntry.SecondaryMessage) CollectionsKt.firstOrNull(listM209069b)) != null && (inlinePriceLineText = secondaryMessage.getPricePresentationLineItemMessage().getInlinePriceLineText()) != null && (listM209044a = inlinePriceLineText.m209044a()) != null && (inlineItem = (InlinePriceLineText.InlineItem) CollectionsKt.firstOrNull(listM209044a)) != null && (priceLineText2 = inlineItem.getPriceLineText()) != null && (primary = priceLineText2.getPrimary()) != null) {
            priceDetailsLineItem.m262417u(primary);
        }
        return priceDetailsLineItem;
    }

    /* renamed from: c */
    public static final PriceDetailsLineItem m262390c(PricePresentationLineItem pricePresentationLineItem) {
        List<PricePresentationLineItemEntry.SecondaryMessage> listM209069b;
        PricePresentationLineItemEntry.SecondaryMessage secondaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage;
        InlinePriceLineText inlinePriceLineText;
        List<InlinePriceLineText.InlineItem> listM209044a;
        InlinePriceLineText.InlineItem inlineItem;
        PriceLineText priceLineText;
        String primary;
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage2;
        PriceLineText priceLineText2;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment.OnIcon onIcon;
        Mark mark = null;
        PriceDetailsLineItem priceDetailsLineItem = new PriceDetailsLineItem(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        PricePresentationLineItemEntry pricePresentationLineItemEntry = pricePresentationLineItem.getName().getPricePresentationLineItemEntry();
        PricePresentationLineItem.EnrichedValue enrichedValue = pricePresentationLineItem.getEnrichedValue();
        PricePresentationLineItemEntry pricePresentationLineItemEntry2 = enrichedValue != null ? enrichedValue.getPricePresentationLineItemEntry() : null;
        PriceLineText priceLineText3 = pricePresentationLineItemEntry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineText();
        if (priceLineText3 != null) {
            String primary2 = priceLineText3.getPrimary();
            PriceLineText.AdditionalInfo additionalInfo = priceLineText3.getAdditionalInfo();
            AdditionalInformationPopover additionalInformationPopover = additionalInfo != null ? additionalInfo.getAdditionalInformationPopover() : null;
            PriceLineText.Graphic graphic = priceLineText3.getGraphic();
            Icon icon = (graphic == null || (uIGraphicFragment2 = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment2.getOnIcon()) == null) ? null : onIcon.getIcon();
            PriceLineText.Graphic graphic2 = priceLineText3.getGraphic();
            if (graphic2 != null && (uIGraphicFragment = graphic2.getUIGraphicFragment()) != null && (onMark = uIGraphicFragment.getOnMark()) != null) {
                mark = onMark.getMark();
            }
            m262394g(primary2, additionalInformationPopover, icon, mark, priceDetailsLineItem);
            priceDetailsLineItem.m262413q(C68037m.m213518a(priceLineText3.getTheme()));
        }
        priceDetailsLineItem.m262415s(m262391d(pricePresentationLineItemEntry));
        if (pricePresentationLineItemEntry2 != null && (primaryMessage = pricePresentationLineItemEntry2.getPrimaryMessage()) != null && (pricePresentationLineItemMessage2 = primaryMessage.getPricePresentationLineItemMessage()) != null && (priceLineText2 = pricePresentationLineItemMessage2.getPriceLineText()) != null) {
            priceDetailsLineItem.m262416t(priceLineText2.getPrimary());
            priceDetailsLineItem.m262418v(C68037m.m213518a(priceLineText2.getTheme()));
        }
        if (pricePresentationLineItemEntry2 != null && (listM209069b = pricePresentationLineItemEntry2.m209069b()) != null && (secondaryMessage = (PricePresentationLineItemEntry.SecondaryMessage) CollectionsKt.firstOrNull(listM209069b)) != null && (pricePresentationLineItemMessage = secondaryMessage.getPricePresentationLineItemMessage()) != null && (inlinePriceLineText = pricePresentationLineItemMessage.getInlinePriceLineText()) != null && (listM209044a = inlinePriceLineText.m209044a()) != null && (inlineItem = (InlinePriceLineText.InlineItem) CollectionsKt.firstOrNull(listM209044a)) != null && (priceLineText = inlineItem.getPriceLineText()) != null && (primary = priceLineText.getPrimary()) != null) {
            priceDetailsLineItem.m262417u(primary);
        }
        return priceDetailsLineItem;
    }

    /* renamed from: d */
    public static final List<SubText> m262391d(PricePresentationLineItemEntry pricePresentationLineItemEntry) {
        List<InlinePriceLineText.InlineItem> listM209044a;
        ArrayList arrayList = new ArrayList();
        for (PricePresentationLineItemEntry.SecondaryMessage secondaryMessage : pricePresentationLineItemEntry.m209069b()) {
            SubText subText = new SubText(null, null, null, 7, null);
            InlinePriceLineText inlinePriceLineText = secondaryMessage.getPricePresentationLineItemMessage().getInlinePriceLineText();
            if (inlinePriceLineText != null && (listM209044a = inlinePriceLineText.m209044a()) != null) {
                Iterator<T> it = listM209044a.iterator();
                while (it.hasNext()) {
                    PriceLineText priceLineText = ((InlinePriceLineText.InlineItem) it.next()).getPriceLineText();
                    if (priceLineText.getTheme() == sn3.f200934k) {
                        subText.m262422d(priceLineText.getPrimary());
                    } else {
                        subText.m262423e(priceLineText.getPrimary());
                        sn3 theme = priceLineText.getTheme();
                        if (theme == null) {
                            theme = sn3.f200935l;
                        }
                        subText.m262424f(theme);
                    }
                }
            }
            arrayList.add(subText);
        }
        return arrayList;
    }

    /* renamed from: e */
    public static final void m262392e(PricePresentation.Section section, List<PriceDetailsLineItem> list, List<PriceDetailsLineItem> list2, boolean z14) {
        PricePresentationLineItem pricePresentationLineItem;
        PricePresentationSection.Header header = section.getPricePresentationSection().getHeader();
        if (header != null && (pricePresentationLineItem = header.getPricePresentationLineItem()) != null) {
            list2.add(m262389b(pricePresentationLineItem, z14));
        }
        Iterator<T> it = section.getPricePresentationSection().m208118b().iterator();
        while (it.hasNext()) {
            for (PricePresentationSubSection.Item item : ((PricePresentationSection.SubSection) it.next()).getPricePresentationSubSection().m208355b()) {
                if (header != null) {
                    list2.add(m262390c(item.getPricePresentationLineItem()));
                } else {
                    list.add(m262390c(item.getPricePresentationLineItem()));
                }
            }
        }
    }

    /* renamed from: f */
    public static final PriceLineText m262393f(@NotNull PricePresentationFooter.Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        return message.getPricePresentationLineItemMessage().getPriceLineText();
    }

    /* renamed from: g */
    public static final void m262394g(String str, AdditionalInformationPopover additionalInformationPopover, Icon icon, Mark mark, PriceDetailsLineItem priceDetailsLineItem) {
        AdditionalInformationPopover.Icon icon2;
        Icon icon3;
        AdditionalInformationPopover.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        List<AdditionalInformationPopover.EnrichedSecondary> listM208773c;
        List<AdditionalInformationPopoverGridSection.SubSection> listM208836a;
        AdditionalInformationPopoverGridSection.PrimaryMessage2 primaryMessage;
        AdditionalInformationPopoverGridSection.OnPriceLineHeading3 onPriceLineHeading;
        AdditionalInformationPopoverGridSection.Name name;
        AdditionalInformationPopoverGridSection.PrimaryMessage primaryMessage2;
        AdditionalInformationPopoverGridSection.OnPriceLineHeading onPriceLineHeading2;
        AdditionalInformationPopoverListSection.Content content;
        List<AdditionalInformationPopoverListSection.Item> listM208949c;
        AdditionalInformationPopoverTextSection.Text text;
        EgdsText egdsText;
        priceDetailsLineItem.m262414r(str);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (additionalInformationPopover != null && (listM208773c = additionalInformationPopover.m208773c()) != null) {
            for (AdditionalInformationPopover.EnrichedSecondary enrichedSecondary : listM208773c) {
                ArrayList arrayList4 = new ArrayList();
                AdditionalInformationPopoverSection additionalInformationPopoverSection = enrichedSecondary.getAdditionalInformationPopoverSection();
                AdditionalInformationPopoverTextSection additionalInformationPopoverTextSection = additionalInformationPopoverSection.getAdditionalInformationPopoverTextSection();
                String text2 = (additionalInformationPopoverTextSection == null || (text = additionalInformationPopoverTextSection.getText()) == null || (egdsText = text.getEgdsText()) == null) ? null : egdsText.getText();
                if (text2 != null) {
                    arrayList3.add(text2);
                }
                AdditionalInformationPopoverListSection additionalInformationPopoverListSection = additionalInformationPopoverSection.getAdditionalInformationPopoverListSection();
                if (additionalInformationPopoverListSection != null && (content = additionalInformationPopoverListSection.getContent()) != null && (listM208949c = content.m208949c()) != null) {
                    Iterator<T> it = listM208949c.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((AdditionalInformationPopoverListSection.Item) it.next()).getText());
                    }
                }
                AdditionalInformationPopoverGridSection additionalInformationPopoverGridSection = additionalInformationPopoverSection.getAdditionalInformationPopoverGridSection();
                if (additionalInformationPopoverGridSection != null && (listM208836a = additionalInformationPopoverGridSection.m208836a()) != null) {
                    for (AdditionalInformationPopoverGridSection.SubSection subSection : listM208836a) {
                        AdditionalInformationPopoverGridSection.Header header = subSection.getHeader();
                        String primary = (header == null || (name = header.getName()) == null || (primaryMessage2 = name.getPrimaryMessage()) == null || (onPriceLineHeading2 = primaryMessage2.getOnPriceLineHeading()) == null) ? null : onPriceLineHeading2.getPrimary();
                        for (AdditionalInformationPopoverGridSection.Item item : subSection.m208881b()) {
                            AdditionalInformationPopoverGridSection.OnPriceLineHeading1 onPriceLineHeading3 = item.getName().getPrimaryMessage().getOnPriceLineHeading();
                            String primary2 = onPriceLineHeading3 != null ? onPriceLineHeading3.getPrimary() : null;
                            AdditionalInformationPopoverGridSection.EnrichedValue enrichedValue = item.getEnrichedValue();
                            arrayList4.add(new DisclaimerGridLineItem(primary2, (enrichedValue == null || (primaryMessage = enrichedValue.getPrimaryMessage()) == null || (onPriceLineHeading = primaryMessage.getOnPriceLineHeading()) == null) ? null : onPriceLineHeading.getPrimary()));
                        }
                        arrayList2.add(new DisclaimerGrid(primary, arrayList4));
                    }
                }
            }
        }
        priceDetailsLineItem.m262411o(new InformationPopover(CollectionsKt.m123302E0(arrayList3, "\n", null, null, 0, null, null, 62, null), arrayList, arrayList2));
        if (additionalInformationPopover != null && (analytics = additionalInformationPopover.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            priceDetailsLineItem.m262409m(clientSideAnalytics);
        }
        if (additionalInformationPopover != null && (icon2 = additionalInformationPopover.getIcon()) != null && (icon3 = icon2.getIcon()) != null) {
            priceDetailsLineItem.m262408l(new Icon(icon3.getId(), icon3.getDescription()));
        }
        if (icon != null) {
            priceDetailsLineItem.m262410n(new Icon(icon.getId(), icon.getDescription()));
        }
        if (mark != null) {
            priceDetailsLineItem.m262412p(new Icon(mark.getToken(), mark.getDescription()));
        }
    }

    @NotNull
    /* renamed from: h */
    public static final PriceDetailsData m262395h(@NotNull PricePresentation pricePresentation, FreeCancellation freeCancellation) {
        PricePresentationTitle pricePresentationTitle;
        PricePresentationLineItem pricePresentationLineItem;
        PricePresentationLineItem.Name name;
        PricePresentationLineItemEntry pricePresentationLineItemEntry;
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage;
        PriceLineText priceLineText;
        Intrinsics.checkNotNullParameter(pricePresentation, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        PricePresentationSubSection.Header header = pricePresentation.m208973c().get(0).getPricePresentationSection().m208118b().get(0).getPricePresentationSubSection().getHeader();
        String primary = null;
        String primary2 = (header == null || (pricePresentationLineItem = header.getPricePresentationLineItem()) == null || (name = pricePresentationLineItem.getName()) == null || (pricePresentationLineItemEntry = name.getPricePresentationLineItemEntry()) == null || (primaryMessage = pricePresentationLineItemEntry.getPrimaryMessage()) == null || (pricePresentationLineItemMessage = primaryMessage.getPricePresentationLineItemMessage()) == null || (priceLineText = pricePresentationLineItemMessage.getPriceLineText()) == null) ? null : priceLineText.getPrimary();
        Iterator<T> it = pricePresentation.m208973c().iterator();
        while (it.hasNext()) {
            m262392e((PricePresentation.Section) it.next(), arrayList, arrayList2, false);
        }
        PricePresentation.Title title = pricePresentation.getTitle();
        if (title != null && (pricePresentationTitle = title.getPricePresentationTitle()) != null) {
            primary = pricePresentationTitle.getPrimary();
        }
        return new PriceDetailsData(primary, arrayList, arrayList2, primary2, m262388a(pricePresentation), freeCancellation);
    }

    /* renamed from: i */
    public static /* synthetic */ PriceDetailsData m262396i(PricePresentation pricePresentation, FreeCancellation freeCancellation, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            freeCancellation = null;
        }
        return m262395h(pricePresentation, freeCancellation);
    }
}
