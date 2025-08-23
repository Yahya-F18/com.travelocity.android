package com.expedia.hotels.extensions;

import com.expedia.bookings.data.hotels.DisclaimerGridLineItem;
import com.expedia.bookings.data.hotels.Icon;
import com.expedia.bookings.data.hotels.LineItem;
import com.expedia.bookings.data.hotels.PriceDetails;
import com.expedia.bookings.data.hotels.PriceDetailsLineItem;
import dl2.DisclaimerGrid;
import dl2.Footer;
import dl2.FooterLineItem;
import dl2.InformationPopover;
import dl2.PriceDetailsData;
import dl2.SubText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDataModelsToSharedUIConvertExtensions.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u001b\u001a\u00060\u0019j\u0002`\u001a*\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0013\u0010#\u001a\u00020\"*\u00020!H\u0000¢\u0006\u0004\b#\u0010$*\n\u0010%\"\u00020\u00192\u00020\u0019¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/PriceSummary;", "Lcom/eg/shareduicomponents/pricesummary/c;", "toPriceSummaryData", "(Lcom/expedia/bookings/data/hotels/PriceSummary;)Lcom/eg/shareduicomponents/pricesummary/c;", "Lcom/expedia/bookings/data/hotels/DisclaimerGridLineItem;", "Ldl2/d;", "toSharedUIDisclaimerGridLineItem", "(Lcom/expedia/bookings/data/hotels/DisclaimerGridLineItem;)Ldl2/d;", "Lcom/expedia/bookings/data/hotels/DisclaimerGrid;", "Ldl2/c;", "toSharedUIDisclaimerGrid", "(Lcom/expedia/bookings/data/hotels/DisclaimerGrid;)Ldl2/c;", "Lcom/expedia/bookings/data/hotels/InformationPopover;", "Ldl2/h;", "toSharedUIInformationPopover", "(Lcom/expedia/bookings/data/hotels/InformationPopover;)Ldl2/h;", "Lcom/expedia/bookings/data/hotels/Icon;", "Ldl2/g;", "toSharedUIIcon", "(Lcom/expedia/bookings/data/hotels/Icon;)Ldl2/g;", "Lcom/expedia/bookings/data/hotels/PriceDetailsLineItem;", "Ldl2/u;", "toSharedUIPriceDetailsLineItem", "(Lcom/expedia/bookings/data/hotels/PriceDetailsLineItem;)Ldl2/u;", "Lcom/expedia/bookings/data/hotels/LineItem;", "Ldl2/f;", "Lcom/expedia/hotels/extensions/FooterLineItemDataClass;", "toFooterLineItem", "(Lcom/expedia/bookings/data/hotels/LineItem;)Ldl2/f;", "Lcom/expedia/bookings/data/hotels/Footer;", "Ldl2/e;", "toSharedUIFooter", "(Lcom/expedia/bookings/data/hotels/Footer;)Ldl2/e;", "Lcom/expedia/bookings/data/hotels/PriceDetails;", "Ldl2/r;", "toPriceDetailsData", "(Lcom/expedia/bookings/data/hotels/PriceDetails;)Ldl2/r;", "FooterLineItemDataClass", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceDataModelsToSharedUIConvertExtensionsKt {
    @NotNull
    public static final FooterLineItem toFooterLineItem(@NotNull LineItem lineItem) {
        Intrinsics.checkNotNullParameter(lineItem, "<this>");
        String title = lineItem.getTitle();
        Icon icon = lineItem.getIcon();
        dl2.Icon sharedUIIcon = icon != null ? toSharedUIIcon(icon) : null;
        Icon mark = lineItem.getMark();
        dl2.Icon sharedUIIcon2 = mark != null ? toSharedUIIcon(mark) : null;
        String disclaimerText = lineItem.getDisclaimerText();
        Icon disclaimerIcon = lineItem.getDisclaimerIcon();
        return new FooterLineItem(title, sharedUIIcon, sharedUIIcon2, null, disclaimerText, disclaimerIcon != null ? toSharedUIIcon(disclaimerIcon) : null, 8, null);
    }

    @NotNull
    public static final PriceDetailsData toPriceDetailsData(@NotNull PriceDetails priceDetails) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(priceDetails, "<this>");
        String priceLinkTitle = priceDetails.getPriceLinkTitle();
        List<PriceDetailsLineItem> lineItems = priceDetails.getLineItems();
        ArrayList arrayList2 = null;
        if (lineItems != null) {
            List<PriceDetailsLineItem> list = lineItems;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toSharedUIPriceDetailsLineItem((PriceDetailsLineItem) it.next()));
            }
        } else {
            arrayList = null;
        }
        List<PriceDetailsLineItem> totalItems = priceDetails.getTotalItems();
        if (totalItems != null) {
            List<PriceDetailsLineItem> list2 = totalItems;
            arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                arrayList2.add(toSharedUIPriceDetailsLineItem((PriceDetailsLineItem) it4.next()));
            }
        }
        return new PriceDetailsData(priceLinkTitle, arrayList, arrayList2, priceDetails.getHeader(), toSharedUIFooter(priceDetails.getFooter()), null, null, null, 192, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.p063eg.shareduicomponents.pricesummary.PriceSummaryData toPriceSummaryData(@org.jetbrains.annotations.NotNull com.expedia.bookings.data.hotels.PriceSummary r24) {
        /*
            java.lang.String r0 = "<this>"
            r1 = r24
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r2 = r1.getLead()
            java.lang.String r3 = r1.getLeadAccessibilityLabel()
            java.lang.String r5 = r1.getStrikeOut()
            java.lang.String r7 = r1.getStrikeOutAccessibilityLabel()
            java.lang.String r11 = r1.getDisclaimerText()
            java.util.List r0 = r1.getSecondaryMessages()
            if (r0 == 0) goto L5b
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r4 = 10
            int r4 = kotlin.collections.C41064g.m123540y(r0, r4)
            r1.<init>(r4)
            java.util.Iterator r0 = r0.iterator()
        L32:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto L52
            java.lang.Object r4 = r0.next()
            r13 = r4
            java.lang.String r13 = (java.lang.String) r13
            com.eg.shareduicomponents.pricesummary.l3 r12 = new com.eg.shareduicomponents.pricesummary.l3
            r18 = 30
            r19 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r1.add(r12)
            goto L32
        L52:
            java.util.List r0 = kotlin.collections.CollectionsKt.m123358t1(r1)
            if (r0 != 0) goto L59
            goto L5b
        L59:
            r13 = r0
            goto L61
        L5b:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L59
        L61:
            com.eg.shareduicomponents.pricesummary.c r1 = new com.eg.shareduicomponents.pricesummary.c
            r4 = 0
            r6 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 1041876(0xfe5d4, float:1.459979E-39)
            r23 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.hotels.extensions.PriceDataModelsToSharedUIConvertExtensionsKt.toPriceSummaryData(com.expedia.bookings.data.hotels.PriceSummary):com.eg.shareduicomponents.pricesummary.c");
    }

    @NotNull
    public static final DisclaimerGrid toSharedUIDisclaimerGrid(@NotNull com.expedia.bookings.data.hotels.DisclaimerGrid disclaimerGrid) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(disclaimerGrid, "<this>");
        String header = disclaimerGrid.getHeader();
        List<DisclaimerGridLineItem> lineItems = disclaimerGrid.getLineItems();
        if (lineItems != null) {
            List<DisclaimerGridLineItem> list = lineItems;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toSharedUIDisclaimerGridLineItem((DisclaimerGridLineItem) it.next()));
            }
        } else {
            arrayList = null;
        }
        return new DisclaimerGrid(header, arrayList);
    }

    @NotNull
    public static final dl2.DisclaimerGridLineItem toSharedUIDisclaimerGridLineItem(@NotNull DisclaimerGridLineItem disclaimerGridLineItem) {
        Intrinsics.checkNotNullParameter(disclaimerGridLineItem, "<this>");
        return new dl2.DisclaimerGridLineItem(disclaimerGridLineItem.getTitle(), disclaimerGridLineItem.getValue());
    }

    @NotNull
    public static final Footer toSharedUIFooter(@NotNull com.expedia.bookings.data.hotels.Footer footer) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(footer, "<this>");
        String title = footer.getTitle();
        List<LineItem> lineItems = footer.getLineItems();
        if (lineItems != null) {
            List<LineItem> list = lineItems;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toFooterLineItem((LineItem) it.next()));
            }
        } else {
            arrayList = null;
        }
        return new Footer(title, arrayList);
    }

    @NotNull
    public static final dl2.Icon toSharedUIIcon(@NotNull Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        return new dl2.Icon(icon.getId(), icon.getDescription());
    }

    @NotNull
    public static final InformationPopover toSharedUIInformationPopover(@NotNull com.expedia.bookings.data.hotels.InformationPopover informationPopover) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(informationPopover, "<this>");
        List<String> disclaimerText = informationPopover.getDisclaimerText();
        List<String> disclaimerList = informationPopover.getDisclaimerList();
        List<com.expedia.bookings.data.hotels.DisclaimerGrid> disclaimerGrid = informationPopover.getDisclaimerGrid();
        if (disclaimerGrid != null) {
            List<com.expedia.bookings.data.hotels.DisclaimerGrid> list = disclaimerGrid;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(toSharedUIDisclaimerGrid((com.expedia.bookings.data.hotels.DisclaimerGrid) it.next()));
            }
        } else {
            arrayList = null;
        }
        return new InformationPopover(disclaimerText, disclaimerList, arrayList);
    }

    @NotNull
    public static final dl2.PriceDetailsLineItem toSharedUIPriceDetailsLineItem(@NotNull PriceDetailsLineItem priceDetailsLineItem) {
        Intrinsics.checkNotNullParameter(priceDetailsLineItem, "<this>");
        String title = priceDetailsLineItem.getTitle();
        List listM123518e = C41062e.m123518e(new SubText(priceDetailsLineItem.getTitleSubText(), null, null, null, 14, null));
        String value = priceDetailsLineItem.getValue();
        String valueSubText = priceDetailsLineItem.getValueSubText();
        Icon icon = priceDetailsLineItem.getIcon();
        dl2.Icon sharedUIIcon = icon != null ? toSharedUIIcon(icon) : null;
        Icon mark = priceDetailsLineItem.getMark();
        dl2.Icon sharedUIIcon2 = mark != null ? toSharedUIIcon(mark) : null;
        Icon disclaimerIcon = priceDetailsLineItem.getDisclaimerIcon();
        dl2.Icon sharedUIIcon3 = disclaimerIcon != null ? toSharedUIIcon(disclaimerIcon) : null;
        com.expedia.bookings.data.hotels.InformationPopover informationPopover = priceDetailsLineItem.getInformationPopover();
        return new dl2.PriceDetailsLineItem(title, listM123518e, null, value, valueSubText, null, sharedUIIcon, sharedUIIcon2, sharedUIIcon3, informationPopover != null ? toSharedUIInformationPopover(informationPopover) : null, null, null, null, null, 15396, null);
    }
}
