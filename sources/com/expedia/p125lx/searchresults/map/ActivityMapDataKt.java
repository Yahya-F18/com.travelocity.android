package com.expedia.p125lx.searchresults.map;

import com.expedia.p125lx.common.MapConstants;
import ge.EgdsParagraph;
import ge.EgdsPlainText;
import ge.EgdsPriceLockup;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p475of.Activity;
import p707wk.ActivityDisclaimerDialogObject;
import p813zj.Coordinates;

/* compiled from: ActivityMapData.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0004*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lof/a;", "Lcom/expedia/lx/searchresults/map/ActivityItem;", "toActivityItem", "(Lof/a;)Lcom/expedia/lx/searchresults/map/ActivityItem;", "Lcom/expedia/lx/searchresults/map/DetailSection;", "toDetailSection", "(Lof/a;)Lcom/expedia/lx/searchresults/map/DetailSection;", "Lcom/expedia/lx/searchresults/map/PriceSection;", "toPriceSection", "(Lof/a;)Lcom/expedia/lx/searchresults/map/PriceSection;", "Lwk/v0;", "disclaimer", "", "getDisclaimerIconDialogText", "(Lwk/v0;)Ljava/lang/String;", "", "Lke/n0$g;", "toMarkerList", "(Ljava/util/List;)Ljava/util/List;", "lx_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ActivityMapDataKt {
    public static final String getDisclaimerIconDialogText(@NotNull ActivityDisclaimerDialogObject disclaimer) {
        EgdsPlainText egdsPlainText;
        EgdsParagraph egdsParagraph;
        String text;
        Intrinsics.checkNotNullParameter(disclaimer, "disclaimer");
        ActivityDisclaimerDialogObject.Content content = (ActivityDisclaimerDialogObject.Content) CollectionsKt.firstOrNull(disclaimer.m252052a());
        if (content != null && (egdsParagraph = content.getEgdsParagraph()) != null && (text = egdsParagraph.getText()) != null) {
            return text;
        }
        ActivityDisclaimerDialogObject.Content content2 = (ActivityDisclaimerDialogObject.Content) CollectionsKt.firstOrNull(disclaimer.m252052a());
        if (content2 == null || (egdsPlainText = content2.getEgdsPlainText()) == null) {
            return null;
        }
        return egdsPlainText.getText();
    }

    @NotNull
    public static final ActivityItem toActivityItem(@NotNull Activity activity) {
        Coordinates coordinates;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        String id4 = activity.getId();
        Activity.Location location = activity.getLocation();
        if (location == null || (coordinates = location.getCoordinates()) == null) {
            coordinates = new Coordinates(MapConstants.DEFAULT_COORDINATE, MapConstants.DEFAULT_COORDINATE);
        }
        Coordinates coordinates2 = coordinates;
        Activity.Image image = activity.getImage();
        String url = image != null ? image.getUrl() : null;
        if (url == null) {
            url = "";
        }
        return new ActivityItem(id4, coordinates2, url, toPriceSection(activity), toDetailSection(activity));
    }

    @NotNull
    public static final DetailSection toDetailSection(@NotNull Activity activity) {
        Activity.Score score;
        String total;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        String name = activity.getName();
        Activity.ReviewSummary reviewSummary = activity.getReviewSummary();
        String description = activity.getDescription();
        if (description == null) {
            description = "";
        }
        String str = description;
        Activity.ReviewSummary reviewSummary2 = activity.getReviewSummary();
        int i14 = (reviewSummary2 == null || (total = reviewSummary2.getTotal()) == null) ? 0 : Integer.parseInt(total);
        Activity.ReviewSummary reviewSummary3 = activity.getReviewSummary();
        return new DetailSection(name, reviewSummary, str, i14, (reviewSummary3 == null || (score = reviewSummary3.getScore()) == null) ? MapConstants.DEFAULT_COORDINATE : score.getRaw());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<ke.EgdsBasicMap.Marker> toMarkerList(@org.jetbrains.annotations.NotNull java.util.List<com.expedia.p125lx.searchresults.map.ActivityItem> r24) {
        /*
            r0 = r24
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r1)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.C41064g.m123540y(r0, r2)
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
        L18:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L9b
            java.lang.Object r2 = r0.next()
            com.expedia.lx.searchresults.map.ActivityItem r2 = (com.expedia.p125lx.searchresults.map.ActivityItem) r2
            r3 = 0
            if (r2 == 0) goto L8e
            com.expedia.lx.searchresults.map.PriceSection r4 = r2.getPriceSection()
            if (r4 == 0) goto L8e
            java.lang.String r4 = r4.getLockupPrice()
            if (r4 == 0) goto L8e
            boolean r5 = kotlin.text.StringsKt.m130339n0(r4)
            if (r5 != 0) goto L3a
            goto L3b
        L3a:
            r4 = r3
        L3b:
            if (r4 == 0) goto L8e
            ke.n0$i r4 = new ke.n0$i
            zj.n r5 = r2.getCoordinates()
            double r5 = r5.getLongitude()
            zj.n r7 = r2.getCoordinates()
            double r7 = r7.getLatitude()
            zj.n r9 = new zj.n
            r9.<init>(r7, r5)
            ke.d1$b r11 = new ke.d1$b
            java.lang.String r5 = "Coordinates"
            r11.<init>(r5, r9)
            java.lang.String r5 = "lob_activities"
            java.util.List r20 = kotlin.collections.C41062e.m123518e(r5)
            java.lang.String r15 = r2.getActivityId()
            md0.qn0 r12 = md0.qn0.f198493g
            com.expedia.lx.searchresults.map.DetailSection r5 = r2.getDetailSection()
            java.lang.String r16 = r5.getTitle()
            md0.nn0 r22 = md0.nn0.f196486h
            com.expedia.lx.searchresults.map.PriceSection r2 = r2.getPriceSection()
            java.lang.String r23 = r2.getLockupPrice()
            ke.d1 r10 = new ke.d1
            r19 = 0
            r21 = 0
            r13 = 0
            r14 = 0
            java.lang.String r17 = ""
            java.lang.String r18 = ""
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)
            java.lang.String r2 = "EgdsMapFeature"
            r4.<init>(r2, r10)
            goto L8f
        L8e:
            r4 = r3
        L8f:
            ke.n0$g r2 = new ke.n0$g
            java.lang.String r5 = "OnEGDSMapFeature"
            r2.<init>(r5, r4, r3)
            r1.add(r2)
            goto L18
        L9b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.p125lx.searchresults.map.ActivityMapDataKt.toMarkerList(java.util.List):java.util.List");
    }

    @NotNull
    public static final PriceSection toPriceSection(@NotNull Activity activity) {
        ActivityDisclaimerDialogObject activityDisclaimerDialogObject;
        EgdsPriceLockup egdsPriceLockup;
        List<String> listM88148g;
        EgdsPriceLockup egdsPriceLockup2;
        EgdsPriceLockup egdsPriceLockup3;
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Activity.PriceLockup priceLockup = activity.getLeadTicketPrice().getPriceLockup();
        String disclaimerIconDialogText = null;
        String lockupPrice = (priceLockup == null || (egdsPriceLockup3 = priceLockup.getEgdsPriceLockup()) == null) ? null : egdsPriceLockup3.getLockupPrice();
        Activity.PriceLockup priceLockup2 = activity.getLeadTicketPrice().getPriceLockup();
        String strikeThroughPrice = (priceLockup2 == null || (egdsPriceLockup2 = priceLockup2.getEgdsPriceLockup()) == null) ? null : egdsPriceLockup2.getStrikeThroughPrice();
        Activity.PriceLockup priceLockup3 = activity.getLeadTicketPrice().getPriceLockup();
        String str = (priceLockup3 == null || (egdsPriceLockup = priceLockup3.getEgdsPriceLockup()) == null || (listM88148g = egdsPriceLockup.m88148g()) == null) ? null : (String) CollectionsKt.m123365x0(listM88148g, 0);
        Activity.Disclaimer1 disclaimer = activity.getLeadTicketPrice().getDisclaimer();
        if (disclaimer != null && (activityDisclaimerDialogObject = disclaimer.getActivityDisclaimerDialogObject()) != null) {
            disclaimerIconDialogText = getDisclaimerIconDialogText(activityDisclaimerDialogObject);
        }
        return new PriceSection(lockupPrice, strikeThroughPrice, str, disclaimerIconDialogText);
    }
}
