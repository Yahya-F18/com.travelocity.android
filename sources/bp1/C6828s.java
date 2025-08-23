package bp1;

import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import dl2.C22370s;
import dl2.DisclaimerGrid;
import dl2.DisclaimerGridLineItem;
import dl2.Footer;
import dl2.FooterLineItem;
import dl2.InformationPopover;
import dl2.PriceDetailsData;
import dl2.PriceDetailsLineItem;
import dl2.SubText;
import ge.EgdsLoyaltyBadge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Mark;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.sn3;
import md0.tn3;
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
import p587rx.PricePresentationAdditionalInformationDialog;
import p587rx.PricePresentationAdditionalInformationPopover;
import p643ui.CheckOutPricePresentationLineItem;
import p643ui.CheckoutPriceLineBadge;
import p643ui.CheckoutPricePresentation;
import p643ui.CheckoutPricePresentationFooter;
import p643ui.CheckoutPricePresentationLineItemEntry;
import p643ui.CheckoutPricePresentationLineItemMessage;
import p643ui.CheckoutPricePresentationSection;
import p643ui.CheckoutPricePresentationSubSection;
import p643ui.CheckoutPricePresentationTitle;
import s72.C68037m;
import s72.C68038n;
import sy.FreeCancellation;

/* compiled from: PriceDetailsContentMapper.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a=\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aG\u0010$\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010#\u001a\u00020\fH\u0001¢\u0006\u0004\b$\u0010%\u001a\u001f\u0010(\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010)\u001a\u001b\u0010*\u001a\u00020\u0004*\u00020\u001d2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010+\u001a\u001b\u0010/\u001a\u00020.2\n\b\u0002\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b/\u00100\u001a3\u00105\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001903\u0012\n\u0012\b\u0012\u0004\u0012\u0002040302*\u000201H\u0001¢\u0006\u0004\b5\u00106\u001a\u0017\u00109\u001a\u0002042\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\b9\u0010:\u001a\u0015\u0010;\u001a\u0004\u0018\u00010\u0019*\u00020\u0000H\u0002¢\u0006\u0004\b;\u0010<\u001a\u0015\u0010>\u001a\u0004\u0018\u00010=*\u00020\u0000H\u0002¢\u0006\u0004\b>\u0010?\u001a\u0017\u0010B\u001a\u00020A2\u0006\u0010@\u001a\u00020\u0000H\u0002¢\u0006\u0004\bB\u0010C\u001a\u0017\u0010G\u001a\u00020F2\u0006\u0010E\u001a\u00020DH\u0002¢\u0006\u0004\bG\u0010H¨\u0006I"}, m122960d2 = {"Lui/j;", "Lsy/f3;", "freeCancellation", "Lkotlin/Function0;", "", "bottomInfoSection", "Ldl2/r;", "p", "(Lui/j;Lsy/f3;Lkotlin/jvm/functions/Function2;)Ldl2/r;", "Lui/j$c;", "section", "", "Ldl2/u;", "priceDetailsLineItems", "priceDetailsTotalItems", "", "shouldUsePriceLineHeading", "j", "(Lui/j$c;Ljava/util/List;Ljava/util/List;Z)V", "Lui/a;", "item", "g", "(Lui/a;Z)Ldl2/u;", "h", "(Lui/a;)Ldl2/u;", "", "priceLine", "Lrx/q6;", "info", "Lrx/mc$b;", "additionalInformation", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lke/n2;", "mark", "priceDetailItem", "k", "(Ljava/lang/String;Lrx/q6;Lrx/mc$b;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lke/n2;Ldl2/u;)V", "Lui/s;", "nameItem", "m", "(Lui/s;Ldl2/u;)V", "i", "(Lrx/mc$b;Ldl2/u;)V", "Lrx/cd;", "additionalInformationPopover", "Ldl2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrx/cd;)Ldl2/h;", "Lrx/w7;", "Lkotlin/Triple;", "", "Ldl2/c;", "o", "(Lrx/w7;)Lkotlin/Triple;", "Lrx/r6$u;", "subSection", "d", "(Lrx/r6$u;)Ldl2/c;", "e", "(Lui/j;)Ljava/lang/String;", "Lge/d5;", PhoneLaunchActivity.TAG, "(Lui/j;)Lge/d5;", "pricePresentation", "Ldl2/e;", "b", "(Lui/j;)Ldl2/e;", "Lrx/mc;", "priceLineText", "Ldl2/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrx/mc;)Ldl2/f;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bp1.s */
/* loaded from: classes18.dex */
public final class C6828s {
    /* renamed from: a */
    public static final InformationPopover m29427a(PricePresentationAdditionalInformationPopover pricePresentationAdditionalInformationPopover) {
        List<PricePresentationAdditionalInformationPopover.EnrichedSecondary> listM208042c;
        String primary;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        if (pricePresentationAdditionalInformationPopover != null && (primary = pricePresentationAdditionalInformationPopover.getPrimary()) != null) {
            arrayList.add(primary);
        }
        if (pricePresentationAdditionalInformationPopover != null && (listM208042c = pricePresentationAdditionalInformationPopover.m208042c()) != null) {
            Iterator<T> it = listM208042c.iterator();
            while (it.hasNext()) {
                Triple<String, List<String>, List<DisclaimerGrid>> tripleM29441o = m29441o(((PricePresentationAdditionalInformationPopover.EnrichedSecondary) it.next()).getAdditionalInformationPopoverSection());
                String strM122985a = tripleM29441o.m122985a();
                List<String> listM122986b = tripleM29441o.m122986b();
                List<DisclaimerGrid> listM122987c = tripleM29441o.m122987c();
                if (strM122985a != null) {
                    arrayList.add(strM122985a);
                }
                arrayList2.addAll(listM122986b);
                arrayList3.addAll(listM122987c);
            }
        }
        return new InformationPopover(arrayList, arrayList2, arrayList3);
    }

    /* renamed from: b */
    public static final Footer m29428b(CheckoutPricePresentation checkoutPricePresentation) {
        List<CheckoutPricePresentationFooter.Message> listM237144b;
        CheckoutPricePresentation.Footer footer = checkoutPricePresentation.getFooter();
        CheckoutPricePresentationFooter checkoutPricePresentationFooter = footer != null ? footer.getCheckoutPricePresentationFooter() : null;
        String header = checkoutPricePresentationFooter != null ? checkoutPricePresentationFooter.getHeader() : null;
        ArrayList arrayList = new ArrayList();
        if (checkoutPricePresentationFooter != null && (listM237144b = checkoutPricePresentationFooter.m237144b()) != null) {
            List<CheckoutPricePresentationFooter.Message> list = listM237144b;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (CheckoutPricePresentationFooter.Message message : list) {
                InlinePriceLineText inlinePriceLineText = message.getCheckoutPricePresentationLineItemMessage().getInlinePriceLineText();
                if (inlinePriceLineText != null) {
                    Iterator<T> it = inlinePriceLineText.m209044a().iterator();
                    while (it.hasNext()) {
                        arrayList.add(m29429c(((InlinePriceLineText.InlineItem) it.next()).getPriceLineText()));
                    }
                }
                PriceLineText priceLineText = message.getCheckoutPricePresentationLineItemMessage().getPriceLineText();
                arrayList2.add(priceLineText != null ? Boolean.valueOf(arrayList.add(m29429c(priceLineText))) : null);
            }
        }
        return new Footer(header, arrayList);
    }

    /* renamed from: c */
    public static final FooterLineItem m29429c(PriceLineText priceLineText) {
        AdditionalInformationPopover additionalInformationPopover;
        Icon icon;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        Mark mark;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment.OnIcon onIcon;
        Icon icon2;
        String primary = priceLineText.getPrimary();
        tn3 weight = priceLineText.getWeight();
        if (weight == null) {
            weight = tn3.f201666i;
        }
        FooterLineItem footerLineItem = new FooterLineItem(primary, null, null, weight, null, null, 54, null);
        PriceLineText.Graphic graphic = priceLineText.getGraphic();
        if (graphic != null && (uIGraphicFragment2 = graphic.getUIGraphicFragment()) != null && (onIcon = uIGraphicFragment2.getOnIcon()) != null && (icon2 = onIcon.getIcon()) != null) {
            footerLineItem.m65267g(new dl2.Icon(icon2.getId(), icon2.getDescription()));
        }
        PriceLineText.Graphic graphic2 = priceLineText.getGraphic();
        if (graphic2 != null && (uIGraphicFragment = graphic2.getUIGraphicFragment()) != null && (onMark = uIGraphicFragment.getOnMark()) != null && (mark = onMark.getMark()) != null) {
            footerLineItem.m65268h(new dl2.Icon(mark.getToken(), mark.getDescription()));
        }
        PriceLineText.AdditionalInfo additionalInfo = priceLineText.getAdditionalInfo();
        if (additionalInfo != null && (additionalInformationPopover = additionalInfo.getAdditionalInformationPopover()) != null) {
            AdditionalInformationPopover.Icon icon3 = additionalInformationPopover.getIcon();
            if (icon3 != null && (icon = icon3.getIcon()) != null) {
                footerLineItem.m65265e(new dl2.Icon(icon.getId(), icon.getDescription()));
            }
            footerLineItem.m65266f(additionalInformationPopover.getPrimary());
        }
        return footerLineItem;
    }

    @NotNull
    /* renamed from: d */
    public static final DisclaimerGrid m29430d(@NotNull AdditionalInformationPopoverGridSection.SubSection subSection) {
        AdditionalInformationPopoverGridSection.PrimaryMessage2 primaryMessage;
        AdditionalInformationPopoverGridSection.OnPriceLineText3 onPriceLineText;
        AdditionalInformationPopoverGridSection.Name name;
        AdditionalInformationPopoverGridSection.PrimaryMessage primaryMessage2;
        AdditionalInformationPopoverGridSection.OnPriceLineHeading onPriceLineHeading;
        Intrinsics.checkNotNullParameter(subSection, "subSection");
        AdditionalInformationPopoverGridSection.Header header = subSection.getHeader();
        String primary = (header == null || (name = header.getName()) == null || (primaryMessage2 = name.getPrimaryMessage()) == null || (onPriceLineHeading = primaryMessage2.getOnPriceLineHeading()) == null) ? null : onPriceLineHeading.getPrimary();
        List<AdditionalInformationPopoverGridSection.Item> listM208881b = subSection.m208881b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM208881b, 10));
        for (AdditionalInformationPopoverGridSection.Item item : listM208881b) {
            AdditionalInformationPopoverGridSection.OnPriceLineText1 onPriceLineText2 = item.getName().getPrimaryMessage().getOnPriceLineText();
            String primary2 = onPriceLineText2 != null ? onPriceLineText2.getPrimary() : null;
            AdditionalInformationPopoverGridSection.EnrichedValue enrichedValue = item.getEnrichedValue();
            arrayList.add(new DisclaimerGridLineItem(primary2, (enrichedValue == null || (primaryMessage = enrichedValue.getPrimaryMessage()) == null || (onPriceLineText = primaryMessage.getOnPriceLineText()) == null) ? null : onPriceLineText.getPrimary()));
        }
        return new DisclaimerGrid(primary, arrayList);
    }

    /* renamed from: e */
    public static final String m29431e(CheckoutPricePresentation checkoutPricePresentation) {
        CheckoutPricePresentationSection checkoutPricePresentationSection;
        List<CheckoutPricePresentationSection.SubSection> listM237181b;
        CheckoutPricePresentationSection.SubSection subSection;
        CheckoutPricePresentationSubSection checkoutPricePresentationSubSection;
        CheckoutPricePresentationSubSection.Header header;
        CheckOutPricePresentationLineItem checkOutPricePresentationLineItem;
        CheckOutPricePresentationLineItem.Name name;
        CheckoutPricePresentationLineItemEntry checkoutPricePresentationLineItemEntry;
        CheckoutPricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        CheckoutPricePresentationLineItemMessage checkoutPricePresentationLineItemMessage;
        PriceLineText priceLineText;
        CheckoutPricePresentation.Section section = (CheckoutPricePresentation.Section) CollectionsKt.firstOrNull(checkoutPricePresentation.m237134c());
        if (section == null || (checkoutPricePresentationSection = section.getCheckoutPricePresentationSection()) == null || (listM237181b = checkoutPricePresentationSection.m237181b()) == null || (subSection = (CheckoutPricePresentationSection.SubSection) CollectionsKt.firstOrNull(listM237181b)) == null || (checkoutPricePresentationSubSection = subSection.getCheckoutPricePresentationSubSection()) == null || (header = checkoutPricePresentationSubSection.getHeader()) == null || (checkOutPricePresentationLineItem = header.getCheckOutPricePresentationLineItem()) == null || (name = checkOutPricePresentationLineItem.getName()) == null || (checkoutPricePresentationLineItemEntry = name.getCheckoutPricePresentationLineItemEntry()) == null || (primaryMessage = checkoutPricePresentationLineItemEntry.getPrimaryMessage()) == null || (checkoutPricePresentationLineItemMessage = primaryMessage.getCheckoutPricePresentationLineItemMessage()) == null || (priceLineText = checkoutPricePresentationLineItemMessage.getPriceLineText()) == null) {
            return null;
        }
        return priceLineText.getPrimary();
    }

    /* renamed from: f */
    public static final EgdsLoyaltyBadge m29432f(CheckoutPricePresentation checkoutPricePresentation) {
        CheckoutPricePresentationSection checkoutPricePresentationSection;
        List<CheckoutPricePresentationSection.SubSection> listM237181b;
        CheckoutPricePresentationSection.SubSection subSection;
        CheckoutPricePresentationSubSection checkoutPricePresentationSubSection;
        List<CheckoutPricePresentationSubSection.Item> listM237094b;
        CheckoutPricePresentationSubSection.Item item;
        CheckOutPricePresentationLineItem checkOutPricePresentationLineItem;
        CheckOutPricePresentationLineItem.Name name;
        CheckoutPricePresentationLineItemEntry checkoutPricePresentationLineItemEntry;
        List<CheckoutPricePresentationLineItemEntry.SecondaryMessage> listM237162b;
        CheckoutPriceLineBadge.LoyaltyBadge loyaltyBadge;
        CheckoutPricePresentation.Section section = (CheckoutPricePresentation.Section) CollectionsKt.firstOrNull(checkoutPricePresentation.m237134c());
        if (section != null && (checkoutPricePresentationSection = section.getCheckoutPricePresentationSection()) != null && (listM237181b = checkoutPricePresentationSection.m237181b()) != null && (subSection = (CheckoutPricePresentationSection.SubSection) CollectionsKt.firstOrNull(listM237181b)) != null && (checkoutPricePresentationSubSection = subSection.getCheckoutPricePresentationSubSection()) != null && (listM237094b = checkoutPricePresentationSubSection.m237094b()) != null && (item = (CheckoutPricePresentationSubSection.Item) CollectionsKt.firstOrNull(listM237094b)) != null && (checkOutPricePresentationLineItem = item.getCheckOutPricePresentationLineItem()) != null && (name = checkOutPricePresentationLineItem.getName()) != null && (checkoutPricePresentationLineItemEntry = name.getCheckoutPricePresentationLineItemEntry()) != null && (listM237162b = checkoutPricePresentationLineItemEntry.m237162b()) != null) {
            Iterator<T> it = listM237162b.iterator();
            while (it.hasNext()) {
                CheckoutPriceLineBadge checkoutPriceLineBadge = ((CheckoutPricePresentationLineItemEntry.SecondaryMessage) it.next()).getCheckoutPricePresentationLineItemMessage().getCheckoutPriceLineBadge();
                EgdsLoyaltyBadge egdsLoyaltyBadge = (checkoutPriceLineBadge == null || (loyaltyBadge = checkoutPriceLineBadge.getLoyaltyBadge()) == null) ? null : loyaltyBadge.getEgdsLoyaltyBadge();
                if (egdsLoyaltyBadge != null) {
                    return egdsLoyaltyBadge;
                }
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final PriceDetailsLineItem m29433g(CheckOutPricePresentationLineItem checkOutPricePresentationLineItem, boolean z14) {
        CheckoutPricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        CheckoutPricePresentationLineItemMessage checkoutPricePresentationLineItemMessage;
        PriceLineText priceLineText;
        AdditionalInformationPopover additionalInformationPopover;
        Icon icon;
        List<CheckoutPricePresentationLineItemEntry.SecondaryMessage> listM237162b;
        CheckoutPricePresentationLineItemEntry.SecondaryMessage secondaryMessage;
        InlinePriceLineText inlinePriceLineText;
        List<InlinePriceLineText.InlineItem> listM209044a;
        InlinePriceLineText.InlineItem inlineItem;
        PriceLineText priceLineText2;
        String primary;
        CheckoutPricePresentationLineItemEntry.PrimaryMessage primaryMessage2;
        CheckoutPricePresentationLineItemMessage checkoutPricePresentationLineItemMessage2;
        PriceLineHeading priceLineHeading;
        PriceDetailsLineItem priceDetailsLineItem = new PriceDetailsLineItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        CheckoutPricePresentationLineItemEntry checkoutPricePresentationLineItemEntry = checkOutPricePresentationLineItem.getName().getCheckoutPricePresentationLineItemEntry();
        CheckOutPricePresentationLineItem.EnrichedValue enrichedValue = checkOutPricePresentationLineItem.getEnrichedValue();
        CheckoutPricePresentationLineItemEntry checkoutPricePresentationLineItemEntry2 = enrichedValue != null ? enrichedValue.getCheckoutPricePresentationLineItemEntry() : null;
        if (z14) {
            PriceLineHeading priceLineHeading2 = checkoutPricePresentationLineItemEntry.getPrimaryMessage().getCheckoutPricePresentationLineItemMessage().getPriceLineHeading();
            if (priceLineHeading2 != null) {
                String primary2 = priceLineHeading2.getPrimary();
                PriceLineHeading.AdditionalInfo additionalInfo = priceLineHeading2.getAdditionalInfo();
                AdditionalInformationPopover additionalInformationPopover2 = additionalInfo != null ? additionalInfo.getAdditionalInformationPopover() : null;
                PriceLineHeading.Icon icon2 = priceLineHeading2.getIcon();
                m29437k(primary2, additionalInformationPopover2, null, icon2 != null ? icon2.getIcon() : null, null, priceDetailsLineItem);
                priceDetailsLineItem = priceDetailsLineItem;
            }
            if (checkoutPricePresentationLineItemEntry2 != null && (primaryMessage2 = checkoutPricePresentationLineItemEntry2.getPrimaryMessage()) != null && (checkoutPricePresentationLineItemMessage2 = primaryMessage2.getCheckoutPricePresentationLineItemMessage()) != null && (priceLineHeading = checkoutPricePresentationLineItemMessage2.getPriceLineHeading()) != null) {
                priceDetailsLineItem.m65508y(priceLineHeading.getPrimary());
            }
        } else {
            PriceLineText priceLineText3 = checkoutPricePresentationLineItemEntry.getPrimaryMessage().getCheckoutPricePresentationLineItemMessage().getPriceLineText();
            if (priceLineText3 != null) {
                String primary3 = priceLineText3.getPrimary();
                PriceLineText.AdditionalInfo additionalInfo2 = priceLineText3.getAdditionalInfo();
                if (additionalInfo2 != null) {
                    additionalInformationPopover = additionalInfo2.getAdditionalInformationPopover();
                    icon = null;
                } else {
                    additionalInformationPopover = null;
                    icon = null;
                }
                PriceLineText.AdditionalInformation additionalInformation = priceLineText3.getAdditionalInformation();
                PriceLineText.Icon icon3 = priceLineText3.getIcon();
                m29437k(primary3, additionalInformationPopover, additionalInformation, icon3 != null ? icon3.getIcon() : icon, null, priceDetailsLineItem);
                priceDetailsLineItem = priceDetailsLineItem;
            }
            if (checkoutPricePresentationLineItemEntry2 != null && (primaryMessage = checkoutPricePresentationLineItemEntry2.getPrimaryMessage()) != null && (checkoutPricePresentationLineItemMessage = primaryMessage.getCheckoutPricePresentationLineItemMessage()) != null && (priceLineText = checkoutPricePresentationLineItemMessage.getPriceLineText()) != null) {
                priceDetailsLineItem.m65508y(priceLineText.getPrimary());
            }
        }
        m29439m(checkoutPricePresentationLineItemEntry, priceDetailsLineItem);
        if (checkoutPricePresentationLineItemEntry2 != null && (listM237162b = checkoutPricePresentationLineItemEntry2.m237162b()) != null && (secondaryMessage = (CheckoutPricePresentationLineItemEntry.SecondaryMessage) CollectionsKt.firstOrNull(listM237162b)) != null && (inlinePriceLineText = secondaryMessage.getCheckoutPricePresentationLineItemMessage().getInlinePriceLineText()) != null && (listM209044a = inlinePriceLineText.m209044a()) != null && (inlineItem = (InlinePriceLineText.InlineItem) CollectionsKt.firstOrNull(listM209044a)) != null && (priceLineText2 = inlineItem.getPriceLineText()) != null && (primary = priceLineText2.getPrimary()) != null) {
            priceDetailsLineItem.m65509z(primary);
        }
        return priceDetailsLineItem;
    }

    /* renamed from: h */
    public static final PriceDetailsLineItem m29434h(CheckOutPricePresentationLineItem checkOutPricePresentationLineItem) {
        List<CheckoutPricePresentationLineItemEntry.SecondaryMessage> listM237162b;
        CheckoutPricePresentationLineItemEntry.SecondaryMessage secondaryMessage;
        CheckoutPricePresentationLineItemMessage checkoutPricePresentationLineItemMessage;
        PriceLineText priceLineText;
        String primary;
        List<CheckoutPricePresentationLineItemEntry.SecondaryMessage> listM237162b2;
        CheckoutPricePresentationLineItemEntry.SecondaryMessage secondaryMessage2;
        CheckoutPricePresentationLineItemMessage checkoutPricePresentationLineItemMessage2;
        InlinePriceLineText inlinePriceLineText;
        List<InlinePriceLineText.InlineItem> listM209044a;
        InlinePriceLineText.InlineItem inlineItem;
        PriceLineText priceLineText2;
        String primary2;
        CheckoutPricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        CheckoutPricePresentationLineItemMessage checkoutPricePresentationLineItemMessage3;
        PriceLineText priceLineText3;
        AdditionalInformationPopover additionalInformationPopover;
        Mark mark;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment.OnIcon onIcon;
        PriceDetailsLineItem priceDetailsLineItem = new PriceDetailsLineItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        CheckoutPricePresentationLineItemEntry checkoutPricePresentationLineItemEntry = checkOutPricePresentationLineItem.getName().getCheckoutPricePresentationLineItemEntry();
        CheckOutPricePresentationLineItem.EnrichedValue enrichedValue = checkOutPricePresentationLineItem.getEnrichedValue();
        CheckoutPricePresentationLineItemEntry checkoutPricePresentationLineItemEntry2 = enrichedValue != null ? enrichedValue.getCheckoutPricePresentationLineItemEntry() : null;
        PriceLineText priceLineText4 = checkoutPricePresentationLineItemEntry.getPrimaryMessage().getCheckoutPricePresentationLineItemMessage().getPriceLineText();
        if (priceLineText4 != null) {
            String primary3 = priceLineText4.getPrimary();
            PriceLineText.AdditionalInfo additionalInfo = priceLineText4.getAdditionalInfo();
            if (additionalInfo != null) {
                additionalInformationPopover = additionalInfo.getAdditionalInformationPopover();
                mark = null;
            } else {
                additionalInformationPopover = null;
                mark = null;
            }
            PriceLineText.AdditionalInformation additionalInformation = priceLineText4.getAdditionalInformation();
            PriceLineText.Graphic graphic = priceLineText4.getGraphic();
            Icon icon = (graphic == null || (uIGraphicFragment2 = graphic.getUIGraphicFragment()) == null || (onIcon = uIGraphicFragment2.getOnIcon()) == null) ? mark : onIcon.getIcon();
            PriceLineText.Graphic graphic2 = priceLineText4.getGraphic();
            if (graphic2 != null && (uIGraphicFragment = graphic2.getUIGraphicFragment()) != null && (onMark = uIGraphicFragment.getOnMark()) != null) {
                mark = onMark.getMark();
            }
            m29437k(primary3, additionalInformationPopover, additionalInformation, icon, mark, priceDetailsLineItem);
            priceDetailsLineItem = priceDetailsLineItem;
            priceDetailsLineItem.m65504u(C68037m.m213518a(priceLineText4.getTheme()));
            priceDetailsLineItem.m65483B(C68038n.m213519a(priceLineText4.getWeight()));
        }
        m29439m(checkoutPricePresentationLineItemEntry, priceDetailsLineItem);
        if (checkoutPricePresentationLineItemEntry2 != null && (primaryMessage = checkoutPricePresentationLineItemEntry2.getPrimaryMessage()) != null && (checkoutPricePresentationLineItemMessage3 = primaryMessage.getCheckoutPricePresentationLineItemMessage()) != null && (priceLineText3 = checkoutPricePresentationLineItemMessage3.getPriceLineText()) != null) {
            priceDetailsLineItem.m65508y(priceLineText3.getPrimary());
        }
        if (checkoutPricePresentationLineItemEntry2 != null && (listM237162b2 = checkoutPricePresentationLineItemEntry2.m237162b()) != null && (secondaryMessage2 = (CheckoutPricePresentationLineItemEntry.SecondaryMessage) CollectionsKt.firstOrNull(listM237162b2)) != null && (checkoutPricePresentationLineItemMessage2 = secondaryMessage2.getCheckoutPricePresentationLineItemMessage()) != null && (inlinePriceLineText = checkoutPricePresentationLineItemMessage2.getInlinePriceLineText()) != null && (listM209044a = inlinePriceLineText.m209044a()) != null && (inlineItem = (InlinePriceLineText.InlineItem) CollectionsKt.firstOrNull(listM209044a)) != null && (priceLineText2 = inlineItem.getPriceLineText()) != null && (primary2 = priceLineText2.getPrimary()) != null) {
            priceDetailsLineItem.m65509z(primary2);
        }
        if (checkoutPricePresentationLineItemEntry2 != null && (listM237162b = checkoutPricePresentationLineItemEntry2.m237162b()) != null && (secondaryMessage = (CheckoutPricePresentationLineItemEntry.SecondaryMessage) CollectionsKt.firstOrNull(listM237162b)) != null && (checkoutPricePresentationLineItemMessage = secondaryMessage.getCheckoutPricePresentationLineItemMessage()) != null && (priceLineText = checkoutPricePresentationLineItemMessage.getPriceLineText()) != null && (primary = priceLineText.getPrimary()) != null) {
            priceDetailsLineItem.m65482A(primary);
        }
        return priceDetailsLineItem;
    }

    /* renamed from: i */
    public static final void m29435i(PriceLineText.AdditionalInformation additionalInformation, PriceDetailsLineItem priceDetailsLineItem) {
        PricePresentationAdditionalInformationPopover pricePresentationAdditionalInformationPopover = additionalInformation.getPricePresentationAdditionalInformationPopover();
        if (pricePresentationAdditionalInformationPopover != null) {
            priceDetailsLineItem.m65499p(m29427a(pricePresentationAdditionalInformationPopover));
        }
        priceDetailsLineItem.m65498o(additionalInformation.getPricePresentationAdditionalInformationDialog());
    }

    /* renamed from: j */
    public static final void m29436j(CheckoutPricePresentation.Section section, List<PriceDetailsLineItem> list, List<PriceDetailsLineItem> list2, boolean z14) {
        CheckOutPricePresentationLineItem checkOutPricePresentationLineItem;
        CheckoutPricePresentationSection.Header header = section.getCheckoutPricePresentationSection().getHeader();
        if (header != null && (checkOutPricePresentationLineItem = header.getCheckOutPricePresentationLineItem()) != null) {
            list2.add(m29433g(checkOutPricePresentationLineItem, z14));
        }
        Iterator<T> it = section.getCheckoutPricePresentationSection().m237181b().iterator();
        while (it.hasNext()) {
            for (CheckoutPricePresentationSubSection.Item item : ((CheckoutPricePresentationSection.SubSection) it.next()).getCheckoutPricePresentationSubSection().m237094b()) {
                if (header != null) {
                    list2.add(m29434h(item.getCheckOutPricePresentationLineItem()));
                } else {
                    list.add(m29434h(item.getCheckOutPricePresentationLineItem()));
                }
            }
        }
    }

    /* renamed from: k */
    public static final void m29437k(@NotNull String priceLine, AdditionalInformationPopover additionalInformationPopover, PriceLineText.AdditionalInformation additionalInformation, Icon icon, Mark mark, @NotNull PriceDetailsLineItem priceDetailItem) {
        AdditionalInformationPopover.Icon icon2;
        Icon icon3;
        PricePresentationAdditionalInformationDialog.Icon icon4;
        Icon icon5;
        List<AdditionalInformationPopover.EnrichedSecondary> listM208773c;
        Intrinsics.checkNotNullParameter(priceLine, "priceLine");
        Intrinsics.checkNotNullParameter(priceDetailItem, "priceDetailItem");
        priceDetailItem.m65505v(priceLine);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        if (additionalInformationPopover != null && (listM208773c = additionalInformationPopover.m208773c()) != null) {
            for (AdditionalInformationPopover.EnrichedSecondary enrichedSecondary : listM208773c) {
                AdditionalInformationPopoverTextSection additionalInformationPopoverTextSection = enrichedSecondary.getAdditionalInformationPopoverSection().getAdditionalInformationPopoverTextSection();
                if (additionalInformationPopoverTextSection != null) {
                    arrayList.add(additionalInformationPopoverTextSection.getText().getEgdsText().getText());
                }
                AdditionalInformationPopoverListSection additionalInformationPopoverListSection = enrichedSecondary.getAdditionalInformationPopoverSection().getAdditionalInformationPopoverListSection();
                if (additionalInformationPopoverListSection != null) {
                    Iterator<T> it = additionalInformationPopoverListSection.getContent().m208949c().iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((AdditionalInformationPopoverListSection.Item) it.next()).getText());
                    }
                }
                AdditionalInformationPopoverGridSection additionalInformationPopoverGridSection = enrichedSecondary.getAdditionalInformationPopoverSection().getAdditionalInformationPopoverGridSection();
                if (additionalInformationPopoverGridSection != null) {
                    Iterator<T> it4 = additionalInformationPopoverGridSection.m208836a().iterator();
                    while (it4.hasNext()) {
                        arrayList3.add(m29438l(arrayList4, (AdditionalInformationPopoverGridSection.SubSection) it4.next()));
                    }
                }
            }
        }
        if (additionalInformation != null) {
            m29435i(additionalInformation, priceDetailItem);
        }
        priceDetailItem.m65502s(new InformationPopover(arrayList, arrayList2, arrayList3));
        PricePresentationAdditionalInformationDialog additionalInformationDialog = priceDetailItem.getAdditionalInformationDialog();
        if (additionalInformationDialog != null && (icon4 = additionalInformationDialog.getIcon()) != null && (icon5 = icon4.getIcon()) != null) {
            priceDetailItem.m65500q(new dl2.Icon(icon5.getId(), icon5.getDescription()));
        }
        if (additionalInformationPopover != null && (icon2 = additionalInformationPopover.getIcon()) != null && (icon3 = icon2.getIcon()) != null) {
            priceDetailItem.m65500q(new dl2.Icon(icon3.getId(), icon3.getDescription()));
        }
        if (icon != null) {
            priceDetailItem.m65501r(new dl2.Icon(icon.getId(), icon.getDescription()));
        }
        if (mark != null) {
            priceDetailItem.m65503t(new dl2.Icon(mark.getToken(), mark.getDescription()));
        }
    }

    /* renamed from: l */
    public static final DisclaimerGrid m29438l(List<DisclaimerGridLineItem> list, AdditionalInformationPopoverGridSection.SubSection subSection) {
        AdditionalInformationPopoverGridSection.PrimaryMessage2 primaryMessage;
        AdditionalInformationPopoverGridSection.OnPriceLineHeading3 onPriceLineHeading;
        AdditionalInformationPopoverGridSection.Name name;
        AdditionalInformationPopoverGridSection.PrimaryMessage primaryMessage2;
        AdditionalInformationPopoverGridSection.OnPriceLineHeading onPriceLineHeading2;
        AdditionalInformationPopoverGridSection.Header header = subSection.getHeader();
        String primary = (header == null || (name = header.getName()) == null || (primaryMessage2 = name.getPrimaryMessage()) == null || (onPriceLineHeading2 = primaryMessage2.getOnPriceLineHeading()) == null) ? null : onPriceLineHeading2.getPrimary();
        for (AdditionalInformationPopoverGridSection.Item item : subSection.m208881b()) {
            AdditionalInformationPopoverGridSection.OnPriceLineHeading1 onPriceLineHeading3 = item.getName().getPrimaryMessage().getOnPriceLineHeading();
            String primary2 = onPriceLineHeading3 != null ? onPriceLineHeading3.getPrimary() : null;
            AdditionalInformationPopoverGridSection.EnrichedValue enrichedValue = item.getEnrichedValue();
            list.add(new DisclaimerGridLineItem(primary2, (enrichedValue == null || (primaryMessage = enrichedValue.getPrimaryMessage()) == null || (onPriceLineHeading = primaryMessage.getOnPriceLineHeading()) == null) ? null : onPriceLineHeading.getPrimary()));
        }
        return new DisclaimerGrid(primary, list);
    }

    /* renamed from: m */
    public static final void m29439m(CheckoutPricePresentationLineItemEntry checkoutPricePresentationLineItemEntry, PriceDetailsLineItem priceDetailsLineItem) {
        List<InlinePriceLineText.InlineItem> listM209044a;
        ArrayList arrayList = new ArrayList();
        for (CheckoutPricePresentationLineItemEntry.SecondaryMessage secondaryMessage : checkoutPricePresentationLineItemEntry.m237162b()) {
            SubText subText = new SubText(null, null, null, null, 15, null);
            PriceLineText priceLineText = secondaryMessage.getCheckoutPricePresentationLineItemMessage().getPriceLineText();
            if (priceLineText != null) {
                m29440n(priceLineText, subText, priceDetailsLineItem);
            }
            InlinePriceLineText inlinePriceLineText = secondaryMessage.getCheckoutPricePresentationLineItemMessage().getInlinePriceLineText();
            if (inlinePriceLineText != null && (listM209044a = inlinePriceLineText.m209044a()) != null) {
                Iterator<T> it = listM209044a.iterator();
                while (it.hasNext()) {
                    PriceLineText priceLineText2 = ((InlinePriceLineText.InlineItem) it.next()).getPriceLineText();
                    if (priceLineText2.getTheme() == sn3.f200934k) {
                        subText.m65344e(priceLineText2.getPrimary());
                    } else {
                        subText.m65345f(priceLineText2.getPrimary());
                        sn3 theme = priceLineText2.getTheme();
                        if (theme == null) {
                            theme = sn3.f200935l;
                        }
                        subText.m65346g(theme);
                        tn3 weight = priceLineText2.getWeight();
                        if (weight == null) {
                            weight = tn3.f201666i;
                        }
                        subText.m65347h(weight);
                    }
                }
            }
            arrayList.add(subText);
        }
        priceDetailsLineItem.m65507x(arrayList);
    }

    /* renamed from: n */
    public static final void m29440n(PriceLineText priceLineText, SubText subText, PriceDetailsLineItem priceDetailsLineItem) {
        if (priceLineText.getAdditionalInformation() != null) {
            priceDetailsLineItem.m65506w(priceLineText.getPrimary());
            priceDetailsLineItem.m65502s(C22370s.m65438a(priceLineText));
        } else {
            if (priceLineText.getTheme() == sn3.f200934k) {
                subText.m65344e(priceLineText.getPrimary());
                return;
            }
            subText.m65345f(priceLineText.getPrimary());
            sn3 theme = priceLineText.getTheme();
            if (theme == null) {
                theme = sn3.f200935l;
            }
            subText.m65346g(theme);
        }
    }

    @NotNull
    /* renamed from: o */
    public static final Triple<String, List<String>, List<DisclaimerGrid>> m29441o(@NotNull AdditionalInformationPopoverSection additionalInformationPopoverSection) {
        Intrinsics.checkNotNullParameter(additionalInformationPopoverSection, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        AdditionalInformationPopoverTextSection additionalInformationPopoverTextSection = additionalInformationPopoverSection.getAdditionalInformationPopoverTextSection();
        String text = additionalInformationPopoverTextSection != null ? additionalInformationPopoverTextSection.getText().getEgdsText().getText() : null;
        AdditionalInformationPopoverListSection additionalInformationPopoverListSection = additionalInformationPopoverSection.getAdditionalInformationPopoverListSection();
        if (additionalInformationPopoverListSection != null) {
            Iterator<T> it = additionalInformationPopoverListSection.getContent().m208949c().iterator();
            while (it.hasNext()) {
                arrayList.add(((AdditionalInformationPopoverListSection.Item) it.next()).getText());
            }
        }
        AdditionalInformationPopoverGridSection additionalInformationPopoverGridSection = additionalInformationPopoverSection.getAdditionalInformationPopoverGridSection();
        if (additionalInformationPopoverGridSection != null) {
            Iterator<T> it4 = additionalInformationPopoverGridSection.m208836a().iterator();
            while (it4.hasNext()) {
                arrayList2.add(m29430d((AdditionalInformationPopoverGridSection.SubSection) it4.next()));
            }
        }
        return new Triple<>(text, arrayList, arrayList2);
    }

    @NotNull
    /* renamed from: p */
    public static final PriceDetailsData m29442p(@NotNull CheckoutPricePresentation checkoutPricePresentation, FreeCancellation freeCancellation, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> bottomInfoSection) {
        CheckoutPricePresentationTitle checkoutPricePresentationTitle;
        Intrinsics.checkNotNullParameter(checkoutPricePresentation, "<this>");
        Intrinsics.checkNotNullParameter(bottomInfoSection, "bottomInfoSection");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strM29431e = m29431e(checkoutPricePresentation);
        Iterator<T> it = checkoutPricePresentation.m237134c().iterator();
        while (it.hasNext()) {
            m29436j((CheckoutPricePresentation.Section) it.next(), arrayList, arrayList2, false);
        }
        CheckoutPricePresentation.Title title = checkoutPricePresentation.getTitle();
        String primary = (title == null || (checkoutPricePresentationTitle = title.getCheckoutPricePresentationTitle()) == null) ? null : checkoutPricePresentationTitle.getPrimary();
        Footer footerM29428b = m29428b(checkoutPricePresentation);
        EgdsLoyaltyBadge egdsLoyaltyBadgeM29432f = m29432f(checkoutPricePresentation);
        if (footerM29428b == null) {
            footerM29428b = new Footer(null, null, 2, null);
        }
        return new PriceDetailsData(primary, arrayList, arrayList2, strM29431e, footerM29428b, freeCancellation, bottomInfoSection, egdsLoyaltyBadgeM29432f);
    }

    /* renamed from: q */
    public static /* synthetic */ PriceDetailsData m29443q(CheckoutPricePresentation checkoutPricePresentation, FreeCancellation freeCancellation, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            freeCancellation = null;
        }
        if ((i14 & 2) != 0) {
            function2 = C6811b.f35611a.m29384a();
        }
        return m29442p(checkoutPricePresentation, freeCancellation, function2);
    }
}
