package dl2;

import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import p497oy.LodgingDialogToolbar;
import p587rx.AdditionalInformationPopover;
import p587rx.AdditionalInformationPopoverGridSection;
import p587rx.AdditionalInformationPopoverListSection;
import p587rx.AdditionalInformationPopoverSection;
import p587rx.AdditionalInformationPopoverTextSection;
import p587rx.InlinePriceLineText;
import p587rx.PriceLineHeading;
import p587rx.PriceLineText;
import p587rx.PricePresentation;
import p587rx.PricePresentationAdditionalInformationDialog;
import p587rx.PricePresentationAdditionalInformationPopover;
import p587rx.PricePresentationDialog;
import p587rx.PricePresentationFooter;
import p587rx.PricePresentationLineItem;
import p587rx.PricePresentationLineItemEntry;
import p587rx.PricePresentationLineItemMessage;
import p587rx.PricePresentationSection;
import p587rx.PricePresentationSubSection;
import p587rx.PricePresentationTitle;
import s72.C68037m;
import s72.C68038n;
import sy.FreeCancellation;
import sy.Offer;

/* compiled from: PriceDetailsData.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\n\u001a\u00020\t*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a-\u0010\u000f\u001a\u00020\t*\u00020\u00002\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a=\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010&\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010(\u001a\u00020\u00142\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010-\u001a\u00020\r2\u0006\u0010+\u001a\u00020*2\u0006\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010.\u001aG\u00108\u001a\u00020\r2\u0006\u0010/\u001a\u00020\u00012\b\u00101\u001a\u0004\u0018\u0001002\b\u00103\u001a\u0004\u0018\u0001022\b\u00105\u001a\u0004\u0018\u0001042\b\u00107\u001a\u0004\u0018\u0001062\u0006\u0010,\u001a\u00020\u0014H\u0001¢\u0006\u0004\b8\u00109\u001a\u001b\u0010:\u001a\u00020\r*\u0002022\u0006\u0010,\u001a\u00020\u0014H\u0002¢\u0006\u0004\b:\u0010;\u001a\u001b\u0010?\u001a\u00020>2\n\b\u0002\u0010=\u001a\u0004\u0018\u00010<H\u0002¢\u0006\u0004\b?\u0010@\u001a\u0017\u0010A\u001a\u00020>2\u0006\u0010 \u001a\u00020\u001fH\u0007¢\u0006\u0004\bA\u0010B\u001a\u0017\u0010F\u001a\u00020E2\u0006\u0010D\u001a\u00020CH\u0000¢\u0006\u0004\bF\u0010G\u001a3\u0010K\u001a\"\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010J\u0012\n\u0012\b\u0012\u0004\u0012\u00020E0J0I*\u00020HH\u0001¢\u0006\u0004\bK\u0010L¨\u0006M"}, m122960d2 = {"Lrx/sc;", "", "g", "(Lrx/sc;)Ljava/lang/String;", "Lsy/ca$r;", "Lsy/ca$s;", "pricePresentationDialog", "Lsy/f3;", "freeCancellation", "Ldl2/r;", "s", "(Lsy/ca$r;Lsy/ca$s;Lsy/f3;)Ldl2/r;", "Lkotlin/Function0;", "", "bottomInfoSection", "r", "(Lrx/sc;Lsy/f3;Lkotlin/jvm/functions/Function2;)Ldl2/r;", "Lrx/sc$c;", "section", "", "Ldl2/u;", "priceDetailsLineItems", "priceDetailsTotalItems", "", "shouldUsePriceLineHeading", "k", "(Lrx/sc$c;Ljava/util/List;Ljava/util/List;Z)V", "pricePresentation", "Ldl2/e;", "d", "(Lrx/sc;)Ldl2/e;", "Lrx/mc;", "priceLineText", "Ldl2/f;", "e", "(Lrx/mc;)Ldl2/f;", "Lrx/td;", "item", "i", "(Lrx/td;)Ldl2/u;", "h", "(Lrx/td;Z)Ldl2/u;", "Lrx/ud;", "nameItem", "priceDetailItem", "o", "(Lrx/ud;Ldl2/u;)V", "priceLine", "Lrx/q6;", "info", "Lrx/mc$b;", "additionalInformation", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lke/n2;", "mark", "m", "(Ljava/lang/String;Lrx/q6;Lrx/mc$b;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lke/n2;Ldl2/u;)V", "j", "(Lrx/mc$b;Ldl2/u;)V", "Lrx/cd;", "additionalInformationPopover", "Ldl2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrx/cd;)Ldl2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrx/mc;)Ldl2/h;", "Lrx/r6$u;", "subSection", "Ldl2/c;", PhoneLaunchActivity.TAG, "(Lrx/r6$u;)Ldl2/c;", "Lrx/w7;", "Lkotlin/Triple;", "", "q", "(Lrx/w7;)Lkotlin/Triple;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dl2.s */
/* loaded from: classes2.dex */
public final class C22370s {
    @NotNull
    /* renamed from: a */
    public static final InformationPopover m65438a(@NotNull PriceLineText priceLineText) {
        PricePresentationAdditionalInformationPopover pricePresentationAdditionalInformationPopover;
        List<PricePresentationAdditionalInformationPopover.EnrichedSecondary> listM208042c;
        Intrinsics.checkNotNullParameter(priceLineText, "priceLineText");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        PriceLineText.AdditionalInformation additionalInformation = priceLineText.getAdditionalInformation();
        if (additionalInformation != null && (pricePresentationAdditionalInformationPopover = additionalInformation.getPricePresentationAdditionalInformationPopover()) != null && (listM208042c = pricePresentationAdditionalInformationPopover.m208042c()) != null) {
            for (PricePresentationAdditionalInformationPopover.EnrichedSecondary enrichedSecondary : listM208042c) {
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
                        arrayList3.add(m65439b(arrayList4, (AdditionalInformationPopoverGridSection.SubSection) it4.next()));
                    }
                }
            }
        }
        return new InformationPopover(arrayList, arrayList2, arrayList3);
    }

    /* renamed from: b */
    public static final DisclaimerGrid m65439b(List<DisclaimerGridLineItem> list, AdditionalInformationPopoverGridSection.SubSection subSection) {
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

    /* renamed from: c */
    public static final InformationPopover m65440c(PricePresentationAdditionalInformationPopover pricePresentationAdditionalInformationPopover) {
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
                Triple<String, List<String>, List<DisclaimerGrid>> tripleM65454q = m65454q(((PricePresentationAdditionalInformationPopover.EnrichedSecondary) it.next()).getAdditionalInformationPopoverSection());
                String strM122985a = tripleM65454q.m122985a();
                List<String> listM122986b = tripleM65454q.m122986b();
                List<DisclaimerGrid> listM122987c = tripleM65454q.m122987c();
                if (strM122985a != null) {
                    arrayList.add(strM122985a);
                }
                arrayList2.addAll(listM122986b);
                arrayList3.addAll(listM122987c);
            }
        }
        return new InformationPopover(arrayList, arrayList2, arrayList3);
    }

    /* renamed from: d */
    public static final Footer m65441d(PricePresentation pricePresentation) {
        List<PricePresentationFooter.Message> listM208546b;
        PricePresentation.Footer footer = pricePresentation.getFooter();
        PricePresentationFooter pricePresentationFooter = footer != null ? footer.getPricePresentationFooter() : null;
        String header = pricePresentationFooter != null ? pricePresentationFooter.getHeader() : null;
        ArrayList arrayList = new ArrayList();
        if (pricePresentationFooter != null && (listM208546b = pricePresentationFooter.m208546b()) != null) {
            List<PricePresentationFooter.Message> list = listM208546b;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (PricePresentationFooter.Message message : list) {
                InlinePriceLineText inlinePriceLineText = message.getPricePresentationLineItemMessage().getInlinePriceLineText();
                if (inlinePriceLineText != null) {
                    Iterator<T> it = inlinePriceLineText.m209044a().iterator();
                    while (it.hasNext()) {
                        arrayList.add(m65442e(((InlinePriceLineText.InlineItem) it.next()).getPriceLineText()));
                    }
                }
                PriceLineText priceLineText = message.getPricePresentationLineItemMessage().getPriceLineText();
                arrayList2.add(priceLineText != null ? Boolean.valueOf(arrayList.add(m65442e(priceLineText))) : null);
            }
        }
        return new Footer(header, arrayList);
    }

    /* renamed from: e */
    public static final FooterLineItem m65442e(PriceLineText priceLineText) {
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
            footerLineItem.m65267g(new Icon(icon2.getId(), icon2.getDescription()));
        }
        PriceLineText.Graphic graphic2 = priceLineText.getGraphic();
        if (graphic2 != null && (uIGraphicFragment = graphic2.getUIGraphicFragment()) != null && (onMark = uIGraphicFragment.getOnMark()) != null && (mark = onMark.getMark()) != null) {
            footerLineItem.m65268h(new Icon(mark.getToken(), mark.getDescription()));
        }
        PriceLineText.AdditionalInfo additionalInfo = priceLineText.getAdditionalInfo();
        if (additionalInfo != null && (additionalInformationPopover = additionalInfo.getAdditionalInformationPopover()) != null) {
            AdditionalInformationPopover.Icon icon3 = additionalInformationPopover.getIcon();
            if (icon3 != null && (icon = icon3.getIcon()) != null) {
                footerLineItem.m65265e(new Icon(icon.getId(), icon.getDescription()));
            }
            footerLineItem.m65266f(additionalInformationPopover.getPrimary());
        }
        return footerLineItem;
    }

    @NotNull
    /* renamed from: f */
    public static final DisclaimerGrid m65443f(@NotNull AdditionalInformationPopoverGridSection.SubSection subSection) {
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

    /* renamed from: g */
    public static final String m65444g(PricePresentation pricePresentation) {
        PricePresentationSection pricePresentationSection;
        List<PricePresentationSection.SubSection> listM208118b;
        PricePresentationSection.SubSection subSection;
        PricePresentationSubSection pricePresentationSubSection;
        PricePresentationSubSection.Header header;
        PricePresentationLineItem pricePresentationLineItem;
        PricePresentationLineItem.Name name;
        PricePresentationLineItemEntry pricePresentationLineItemEntry;
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage;
        PriceLineText priceLineText;
        PricePresentation.Section section = (PricePresentation.Section) CollectionsKt.firstOrNull(pricePresentation.m208973c());
        if (section == null || (pricePresentationSection = section.getPricePresentationSection()) == null || (listM208118b = pricePresentationSection.m208118b()) == null || (subSection = (PricePresentationSection.SubSection) CollectionsKt.firstOrNull(listM208118b)) == null || (pricePresentationSubSection = subSection.getPricePresentationSubSection()) == null || (header = pricePresentationSubSection.getHeader()) == null || (pricePresentationLineItem = header.getPricePresentationLineItem()) == null || (name = pricePresentationLineItem.getName()) == null || (pricePresentationLineItemEntry = name.getPricePresentationLineItemEntry()) == null || (primaryMessage = pricePresentationLineItemEntry.getPrimaryMessage()) == null || (pricePresentationLineItemMessage = primaryMessage.getPricePresentationLineItemMessage()) == null || (priceLineText = pricePresentationLineItemMessage.getPriceLineText()) == null) {
            return null;
        }
        return priceLineText.getPrimary();
    }

    /* renamed from: h */
    public static final PriceDetailsLineItem m65445h(PricePresentationLineItem pricePresentationLineItem, boolean z14) {
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage;
        PriceLineText priceLineText;
        AdditionalInformationPopover additionalInformationPopover;
        Icon icon;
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
        PriceDetailsLineItem priceDetailsLineItem = new PriceDetailsLineItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        PricePresentationLineItemEntry pricePresentationLineItemEntry = pricePresentationLineItem.getName().getPricePresentationLineItemEntry();
        PricePresentationLineItem.EnrichedValue enrichedValue = pricePresentationLineItem.getEnrichedValue();
        PricePresentationLineItemEntry pricePresentationLineItemEntry2 = enrichedValue != null ? enrichedValue.getPricePresentationLineItemEntry() : null;
        if (z14) {
            PriceLineHeading priceLineHeading2 = pricePresentationLineItemEntry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineHeading();
            if (priceLineHeading2 != null) {
                String primary2 = priceLineHeading2.getPrimary();
                PriceLineHeading.AdditionalInfo additionalInfo = priceLineHeading2.getAdditionalInfo();
                AdditionalInformationPopover additionalInformationPopover2 = additionalInfo != null ? additionalInfo.getAdditionalInformationPopover() : null;
                PriceLineHeading.Icon icon2 = priceLineHeading2.getIcon();
                m65450m(primary2, additionalInformationPopover2, null, icon2 != null ? icon2.getIcon() : null, null, priceDetailsLineItem);
                priceDetailsLineItem = priceDetailsLineItem;
            }
            if (pricePresentationLineItemEntry2 != null && (primaryMessage2 = pricePresentationLineItemEntry2.getPrimaryMessage()) != null && (pricePresentationLineItemMessage2 = primaryMessage2.getPricePresentationLineItemMessage()) != null && (priceLineHeading = pricePresentationLineItemMessage2.getPriceLineHeading()) != null) {
                priceDetailsLineItem.m65508y(priceLineHeading.getPrimary());
            }
        } else {
            PriceLineText priceLineText3 = pricePresentationLineItemEntry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineText();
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
                m65450m(primary3, additionalInformationPopover, additionalInformation, icon3 != null ? icon3.getIcon() : icon, null, priceDetailsLineItem);
                priceDetailsLineItem = priceDetailsLineItem;
            }
            if (pricePresentationLineItemEntry2 != null && (primaryMessage = pricePresentationLineItemEntry2.getPrimaryMessage()) != null && (pricePresentationLineItemMessage = primaryMessage.getPricePresentationLineItemMessage()) != null && (priceLineText = pricePresentationLineItemMessage.getPriceLineText()) != null) {
                priceDetailsLineItem.m65508y(priceLineText.getPrimary());
            }
        }
        m65452o(pricePresentationLineItemEntry, priceDetailsLineItem);
        if (pricePresentationLineItemEntry2 != null && (listM209069b = pricePresentationLineItemEntry2.m209069b()) != null && (secondaryMessage = (PricePresentationLineItemEntry.SecondaryMessage) CollectionsKt.firstOrNull(listM209069b)) != null && (inlinePriceLineText = secondaryMessage.getPricePresentationLineItemMessage().getInlinePriceLineText()) != null && (listM209044a = inlinePriceLineText.m209044a()) != null && (inlineItem = (InlinePriceLineText.InlineItem) CollectionsKt.firstOrNull(listM209044a)) != null && (priceLineText2 = inlineItem.getPriceLineText()) != null && (primary = priceLineText2.getPrimary()) != null) {
            priceDetailsLineItem.m65509z(primary);
        }
        return priceDetailsLineItem;
    }

    /* renamed from: i */
    public static final PriceDetailsLineItem m65446i(PricePresentationLineItem pricePresentationLineItem) {
        List<PricePresentationLineItemEntry.SecondaryMessage> listM209069b;
        PricePresentationLineItemEntry.SecondaryMessage secondaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage;
        PriceLineText priceLineText;
        String primary;
        List<PricePresentationLineItemEntry.SecondaryMessage> listM209069b2;
        PricePresentationLineItemEntry.SecondaryMessage secondaryMessage2;
        PricePresentationLineItemMessage pricePresentationLineItemMessage2;
        InlinePriceLineText inlinePriceLineText;
        List<InlinePriceLineText.InlineItem> listM209044a;
        InlinePriceLineText.InlineItem inlineItem;
        PriceLineText priceLineText2;
        String primary2;
        PricePresentationLineItemEntry.PrimaryMessage primaryMessage;
        PricePresentationLineItemMessage pricePresentationLineItemMessage3;
        PriceLineText priceLineText3;
        AdditionalInformationPopover additionalInformationPopover;
        Mark mark;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment.OnIcon onIcon;
        PriceDetailsLineItem priceDetailsLineItem = new PriceDetailsLineItem(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 16383, null);
        PricePresentationLineItemEntry pricePresentationLineItemEntry = pricePresentationLineItem.getName().getPricePresentationLineItemEntry();
        PricePresentationLineItem.EnrichedValue enrichedValue = pricePresentationLineItem.getEnrichedValue();
        PricePresentationLineItemEntry pricePresentationLineItemEntry2 = enrichedValue != null ? enrichedValue.getPricePresentationLineItemEntry() : null;
        PriceLineText priceLineText4 = pricePresentationLineItemEntry.getPrimaryMessage().getPricePresentationLineItemMessage().getPriceLineText();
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
            m65450m(primary3, additionalInformationPopover, additionalInformation, icon, mark, priceDetailsLineItem);
            priceDetailsLineItem = priceDetailsLineItem;
            priceDetailsLineItem.m65504u(C68037m.m213518a(priceLineText4.getTheme()));
            priceDetailsLineItem.m65483B(C68038n.m213519a(priceLineText4.getWeight()));
        }
        m65452o(pricePresentationLineItemEntry, priceDetailsLineItem);
        if (pricePresentationLineItemEntry2 != null && (primaryMessage = pricePresentationLineItemEntry2.getPrimaryMessage()) != null && (pricePresentationLineItemMessage3 = primaryMessage.getPricePresentationLineItemMessage()) != null && (priceLineText3 = pricePresentationLineItemMessage3.getPriceLineText()) != null) {
            priceDetailsLineItem.m65508y(priceLineText3.getPrimary());
        }
        if (pricePresentationLineItemEntry2 != null && (listM209069b2 = pricePresentationLineItemEntry2.m209069b()) != null && (secondaryMessage2 = (PricePresentationLineItemEntry.SecondaryMessage) CollectionsKt.firstOrNull(listM209069b2)) != null && (pricePresentationLineItemMessage2 = secondaryMessage2.getPricePresentationLineItemMessage()) != null && (inlinePriceLineText = pricePresentationLineItemMessage2.getInlinePriceLineText()) != null && (listM209044a = inlinePriceLineText.m209044a()) != null && (inlineItem = (InlinePriceLineText.InlineItem) CollectionsKt.firstOrNull(listM209044a)) != null && (priceLineText2 = inlineItem.getPriceLineText()) != null && (primary2 = priceLineText2.getPrimary()) != null) {
            priceDetailsLineItem.m65509z(primary2);
        }
        if (pricePresentationLineItemEntry2 != null && (listM209069b = pricePresentationLineItemEntry2.m209069b()) != null && (secondaryMessage = (PricePresentationLineItemEntry.SecondaryMessage) CollectionsKt.firstOrNull(listM209069b)) != null && (pricePresentationLineItemMessage = secondaryMessage.getPricePresentationLineItemMessage()) != null && (priceLineText = pricePresentationLineItemMessage.getPriceLineText()) != null && (primary = priceLineText.getPrimary()) != null) {
            priceDetailsLineItem.m65482A(primary);
        }
        return priceDetailsLineItem;
    }

    /* renamed from: j */
    public static final void m65447j(PriceLineText.AdditionalInformation additionalInformation, PriceDetailsLineItem priceDetailsLineItem) {
        PricePresentationAdditionalInformationPopover pricePresentationAdditionalInformationPopover = additionalInformation.getPricePresentationAdditionalInformationPopover();
        if (pricePresentationAdditionalInformationPopover != null) {
            priceDetailsLineItem.m65499p(m65440c(pricePresentationAdditionalInformationPopover));
        }
        priceDetailsLineItem.m65498o(additionalInformation.getPricePresentationAdditionalInformationDialog());
    }

    /* renamed from: k */
    public static final void m65448k(PricePresentation.Section section, List<PriceDetailsLineItem> list, List<PriceDetailsLineItem> list2, boolean z14) {
        PricePresentationLineItem pricePresentationLineItem;
        PricePresentationSection.Header header = section.getPricePresentationSection().getHeader();
        if (header != null && (pricePresentationLineItem = header.getPricePresentationLineItem()) != null) {
            list2.add(m65445h(pricePresentationLineItem, z14));
        }
        Iterator<T> it = section.getPricePresentationSection().m208118b().iterator();
        while (it.hasNext()) {
            for (PricePresentationSubSection.Item item : ((PricePresentationSection.SubSection) it.next()).getPricePresentationSubSection().m208355b()) {
                if (header != null) {
                    list2.add(m65446i(item.getPricePresentationLineItem()));
                } else {
                    list.add(m65446i(item.getPricePresentationLineItem()));
                }
            }
        }
    }

    /* renamed from: l */
    public static /* synthetic */ void m65449l(PricePresentation.Section section, List list, List list2, boolean z14, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            z14 = true;
        }
        m65448k(section, list, list2, z14);
    }

    /* renamed from: m */
    public static final void m65450m(@NotNull String priceLine, AdditionalInformationPopover additionalInformationPopover, PriceLineText.AdditionalInformation additionalInformation, Icon icon, Mark mark, @NotNull PriceDetailsLineItem priceDetailItem) {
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
                        arrayList3.add(m65451n(arrayList4, (AdditionalInformationPopoverGridSection.SubSection) it4.next()));
                    }
                }
            }
        }
        if (additionalInformation != null) {
            m65447j(additionalInformation, priceDetailItem);
        }
        priceDetailItem.m65502s(new InformationPopover(arrayList, arrayList2, arrayList3));
        PricePresentationAdditionalInformationDialog additionalInformationDialog = priceDetailItem.getAdditionalInformationDialog();
        if (additionalInformationDialog != null && (icon4 = additionalInformationDialog.getIcon()) != null && (icon5 = icon4.getIcon()) != null) {
            priceDetailItem.m65500q(new Icon(icon5.getId(), icon5.getDescription()));
        }
        if (additionalInformationPopover != null && (icon2 = additionalInformationPopover.getIcon()) != null && (icon3 = icon2.getIcon()) != null) {
            priceDetailItem.m65500q(new Icon(icon3.getId(), icon3.getDescription()));
        }
        if (icon != null) {
            priceDetailItem.m65501r(new Icon(icon.getId(), icon.getDescription()));
        }
        if (mark != null) {
            priceDetailItem.m65503t(new Icon(mark.getToken(), mark.getDescription()));
        }
    }

    /* renamed from: n */
    public static final DisclaimerGrid m65451n(List<DisclaimerGridLineItem> list, AdditionalInformationPopoverGridSection.SubSection subSection) {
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

    /* renamed from: o */
    public static final void m65452o(PricePresentationLineItemEntry pricePresentationLineItemEntry, PriceDetailsLineItem priceDetailsLineItem) {
        List<InlinePriceLineText.InlineItem> listM209044a;
        ArrayList arrayList = new ArrayList();
        for (PricePresentationLineItemEntry.SecondaryMessage secondaryMessage : pricePresentationLineItemEntry.m209069b()) {
            SubText subText = new SubText(null, null, null, null, 15, null);
            PriceLineText priceLineText = secondaryMessage.getPricePresentationLineItemMessage().getPriceLineText();
            if (priceLineText != null) {
                m65453p(priceLineText, subText, priceDetailsLineItem);
            }
            InlinePriceLineText inlinePriceLineText = secondaryMessage.getPricePresentationLineItemMessage().getInlinePriceLineText();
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

    /* renamed from: p */
    public static final void m65453p(PriceLineText priceLineText, SubText subText, PriceDetailsLineItem priceDetailsLineItem) {
        if (priceLineText.getAdditionalInformation() != null) {
            priceDetailsLineItem.m65506w(priceLineText.getPrimary());
            priceDetailsLineItem.m65502s(m65438a(priceLineText));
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
    /* renamed from: q */
    public static final Triple<String, List<String>, List<DisclaimerGrid>> m65454q(@NotNull AdditionalInformationPopoverSection additionalInformationPopoverSection) {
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
                arrayList2.add(m65443f((AdditionalInformationPopoverGridSection.SubSection) it4.next()));
            }
        }
        return new Triple<>(text, arrayList, arrayList2);
    }

    @NotNull
    /* renamed from: r */
    public static final PriceDetailsData m65455r(@NotNull PricePresentation pricePresentation, FreeCancellation freeCancellation, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> bottomInfoSection) {
        PricePresentationTitle pricePresentationTitle;
        Intrinsics.checkNotNullParameter(pricePresentation, "<this>");
        Intrinsics.checkNotNullParameter(bottomInfoSection, "bottomInfoSection");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strM65444g = m65444g(pricePresentation);
        Iterator<T> it = pricePresentation.m208973c().iterator();
        while (it.hasNext()) {
            m65448k((PricePresentation.Section) it.next(), arrayList, arrayList2, false);
        }
        PricePresentation.Title title = pricePresentation.getTitle();
        return new PriceDetailsData((title == null || (pricePresentationTitle = title.getPricePresentationTitle()) == null) ? null : pricePresentationTitle.getPrimary(), arrayList, arrayList2, strM65444g, m65441d(pricePresentation), freeCancellation, bottomInfoSection, null, 128, null);
    }

    @NotNull
    /* renamed from: s */
    public static final PriceDetailsData m65456s(@NotNull Offer.PricePresentation pricePresentation, Offer.PricePresentationDialog pricePresentationDialog, FreeCancellation freeCancellation) {
        PricePresentationDialog pricePresentationDialog2;
        PricePresentationDialog.Toolbar toolbar;
        LodgingDialogToolbar lodgingDialogToolbar;
        Intrinsics.checkNotNullParameter(pricePresentation, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String strM65444g = m65444g(pricePresentation.getPricePresentation());
        Iterator<T> it = pricePresentation.getPricePresentation().m208973c().iterator();
        while (it.hasNext()) {
            m65449l((PricePresentation.Section) it.next(), arrayList, arrayList2, false, 8, null);
        }
        return new PriceDetailsData((pricePresentationDialog == null || (pricePresentationDialog2 = pricePresentationDialog.getPricePresentationDialog()) == null || (toolbar = pricePresentationDialog2.getToolbar()) == null || (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) == null) ? null : lodgingDialogToolbar.getTitle(), arrayList, arrayList2, strM65444g, m65441d(pricePresentation.getPricePresentation()), freeCancellation, null, null, 192, null);
    }

    /* renamed from: t */
    public static /* synthetic */ PriceDetailsData m65457t(PricePresentation pricePresentation, FreeCancellation freeCancellation, Function2 function2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            freeCancellation = null;
        }
        if ((i14 & 2) != 0) {
            function2 = C22304a.f77084a.m65238b();
        }
        return m65455r(pricePresentation, freeCancellation, function2);
    }

    /* renamed from: u */
    public static /* synthetic */ PriceDetailsData m65458u(Offer.PricePresentation pricePresentation, Offer.PricePresentationDialog pricePresentationDialog, FreeCancellation freeCancellation, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            freeCancellation = null;
        }
        return m65456s(pricePresentation, pricePresentationDialog, freeCancellation);
    }
}
