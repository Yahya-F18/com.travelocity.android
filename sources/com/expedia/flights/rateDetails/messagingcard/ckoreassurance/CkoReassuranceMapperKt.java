package com.expedia.flights.rateDetails.messagingcard.ckoreassurance;

import a52.BadgePlacard;
import a52.FlightsBadgePlacardModel;
import a52.FlightsGraphicPlacardModel;
import a52.GraphicPlacard;
import com.expedia.flights.rateDetails.messagingcard.ckoreassurance.CkoReassuranceModel;
import com.expediagroup.egds.tokens.C18515R;
import defpackage.MoreInfoSheet;
import ge.EgdsParagraph;
import ge.EgdsStandardBadge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsMoreInfoLinkFragment;
import p415lq.FlightsPlacard;
import p415lq.FlightsPlacardFields;
import rr1.IconVO;

/* compiled from: CkoReassuranceMapper.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a1\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0016\u0010\u0006\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\b\u001a\u00020\u0007*\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\b\u0010\u000b\u001a!\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a!\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\r*\u00020\fH\u0000¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001b\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011*\u00020\fH\u0000¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Llq/pc$h;", "Llq/qc;", "flightsPlacardFields", "Lkotlin/Function1;", "", "", "getDrawable", "Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoMessagingCardItem;", "toUiModel", "(Llq/pc$h;Llq/qc;Lkotlin/jvm/functions/Function1;)Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoMessagingCardItem;", "Llq/pc$g;", "(Llq/pc$g;Llq/qc;)Lcom/expedia/flights/rateDetails/messagingcard/ckoreassurance/CkoMessagingCardItem;", "Llq/fb;", "Lkotlin/Pair;", "toTriggerAnalytics", "(Llq/fb;)Lkotlin/Pair;", "toDismissAnalytics", "", "Lge/i6;", "toContentParagraph", "(Llq/fb;)Ljava/util/List;", "flights_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CkoReassuranceMapperKt {
    public static final List<EgdsParagraph> toContentParagraph(@NotNull FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment) {
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        List<FlightsMoreInfoLinkFragment.Content> listM140696b;
        Intrinsics.checkNotNullParameter(flightsMoreInfoLinkFragment, "<this>");
        FlightsMoreInfoLinkFragment.Sheet sheet = flightsMoreInfoLinkFragment.getSheet();
        if (sheet == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null || (listM140696b = onFlightsExpandableBottomSheet.m140696b()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM140696b.iterator();
        while (it.hasNext()) {
            EgdsParagraph egdsParagraph = ((FlightsMoreInfoLinkFragment.Content) it.next()).getEgdsParagraph();
            if (egdsParagraph != null) {
                arrayList.add(egdsParagraph);
            }
        }
        return arrayList;
    }

    public static final Pair<String, String> toDismissAnalytics(@NotNull FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment) {
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        FlightsMoreInfoLinkFragment.CollapseAnalytics collapseAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(flightsMoreInfoLinkFragment, "<this>");
        FlightsMoreInfoLinkFragment.Sheet sheet = flightsMoreInfoLinkFragment.getSheet();
        if (sheet == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null || (collapseAnalytics = onFlightsExpandableBottomSheet.getCollapseAnalytics()) == null || (clientSideAnalytics = collapseAnalytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new Pair<>(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName());
    }

    public static final Pair<String, String> toTriggerAnalytics(@NotNull FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment) {
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        FlightsMoreInfoLinkFragment.ExpandAnalytics expandAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(flightsMoreInfoLinkFragment, "<this>");
        FlightsMoreInfoLinkFragment.Sheet sheet = flightsMoreInfoLinkFragment.getSheet();
        if (sheet == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null || (expandAnalytics = onFlightsExpandableBottomSheet.getExpandAnalytics()) == null || (clientSideAnalytics = expandAnalytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new Pair<>(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName());
    }

    @NotNull
    public static final CkoMessagingCardItem toUiModel(@NotNull FlightsPlacard.OnFlightsIconPlacard onFlightsIconPlacard, @NotNull FlightsPlacardFields flightsPlacardFields, @NotNull Function1<? super String, Integer> getDrawable) {
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment2;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment3;
        FlightsMoreInfoLinkFragment.Sheet sheet;
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment4;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment5;
        FlightsMoreInfoLinkFragment.Text text;
        Intrinsics.checkNotNullParameter(onFlightsIconPlacard, "<this>");
        Intrinsics.checkNotNullParameter(flightsPlacardFields, "flightsPlacardFields");
        Intrinsics.checkNotNullParameter(getDrawable, "getDrawable");
        FlightsPlacard.HeadingWithMoreInfo headingWithMoreInfo = onFlightsIconPlacard.getHeadingWithMoreInfo();
        String text2 = (headingWithMoreInfo == null || (flightsMoreInfoLinkFragment5 = headingWithMoreInfo.getFlightsMoreInfoLinkFragment()) == null || (text = flightsMoreInfoLinkFragment5.getText()) == null) ? null : text.getText();
        String message = flightsPlacardFields.getMessage();
        FlightsPlacard.Icon icon = onFlightsIconPlacard.getIcon();
        Integer numInvoke = getDrawable.invoke(icon != null ? icon.getId() : null);
        IconVO iconVO = new IconVO(numInvoke != null ? numInvoke.intValue() : C18515R.drawable.icon__flight, null, Integer.valueOf(C18515R.color.neutral__1__200), Integer.valueOf(C18515R.color.icon__spotlight__icon__fill_color), null, null, 48, null);
        FlightsPlacard.HeadingWithMoreInfo headingWithMoreInfo2 = onFlightsIconPlacard.getHeadingWithMoreInfo();
        GraphicPlacard graphicPlacard = new GraphicPlacard(text2, message, iconVO, null, true, null, (headingWithMoreInfo2 == null || (flightsMoreInfoLinkFragment4 = headingWithMoreInfo2.getFlightsMoreInfoLinkFragment()) == null) ? null : toTriggerAnalytics(flightsMoreInfoLinkFragment4), 40, null);
        FlightsPlacard.HeadingWithMoreInfo headingWithMoreInfo3 = onFlightsIconPlacard.getHeadingWithMoreInfo();
        String title = (headingWithMoreInfo3 == null || (flightsMoreInfoLinkFragment3 = headingWithMoreInfo3.getFlightsMoreInfoLinkFragment()) == null || (sheet = flightsMoreInfoLinkFragment3.getSheet()) == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null) ? null : onFlightsExpandableBottomSheet.getTitle();
        FlightsPlacard.HeadingWithMoreInfo headingWithMoreInfo4 = onFlightsIconPlacard.getHeadingWithMoreInfo();
        List<EgdsParagraph> contentParagraph = (headingWithMoreInfo4 == null || (flightsMoreInfoLinkFragment2 = headingWithMoreInfo4.getFlightsMoreInfoLinkFragment()) == null) ? null : toContentParagraph(flightsMoreInfoLinkFragment2);
        FlightsPlacard.HeadingWithMoreInfo headingWithMoreInfo5 = onFlightsIconPlacard.getHeadingWithMoreInfo();
        return new CkoMessagingCardItem(null, new CkoReassuranceModel.Graphic(new FlightsGraphicPlacardModel(graphicPlacard, new MoreInfoSheet(title, contentParagraph, (headingWithMoreInfo5 == null || (flightsMoreInfoLinkFragment = headingWithMoreInfo5.getFlightsMoreInfoLinkFragment()) == null) ? null : toDismissAnalytics(flightsMoreInfoLinkFragment)))), 1, null);
    }

    @NotNull
    public static final CkoMessagingCardItem toUiModel(@NotNull FlightsPlacard.OnFlightsBadgePlacard onFlightsBadgePlacard, @NotNull FlightsPlacardFields flightsPlacardFields) {
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment2;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment3;
        FlightsMoreInfoLinkFragment.Sheet sheet;
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment4;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment5;
        FlightsMoreInfoLinkFragment.Text text;
        Intrinsics.checkNotNullParameter(onFlightsBadgePlacard, "<this>");
        Intrinsics.checkNotNullParameter(flightsPlacardFields, "flightsPlacardFields");
        FlightsPlacard.HeadingWithMoreInfo1 headingWithMoreInfo = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        String text2 = (headingWithMoreInfo == null || (flightsMoreInfoLinkFragment5 = headingWithMoreInfo.getFlightsMoreInfoLinkFragment()) == null || (text = flightsMoreInfoLinkFragment5.getText()) == null) ? null : text.getText();
        String message = flightsPlacardFields.getMessage();
        EgdsStandardBadge egdsStandardBadge = onFlightsBadgePlacard.getBadge().getEgdsStandardBadge();
        FlightsPlacard.HeadingWithMoreInfo1 headingWithMoreInfo2 = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        BadgePlacard badgePlacard = new BadgePlacard(text2, message, egdsStandardBadge, false, (headingWithMoreInfo2 == null || (flightsMoreInfoLinkFragment4 = headingWithMoreInfo2.getFlightsMoreInfoLinkFragment()) == null) ? null : toTriggerAnalytics(flightsMoreInfoLinkFragment4));
        FlightsPlacard.HeadingWithMoreInfo1 headingWithMoreInfo3 = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        String title = (headingWithMoreInfo3 == null || (flightsMoreInfoLinkFragment3 = headingWithMoreInfo3.getFlightsMoreInfoLinkFragment()) == null || (sheet = flightsMoreInfoLinkFragment3.getSheet()) == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null) ? null : onFlightsExpandableBottomSheet.getTitle();
        FlightsPlacard.HeadingWithMoreInfo1 headingWithMoreInfo4 = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        List<EgdsParagraph> contentParagraph = (headingWithMoreInfo4 == null || (flightsMoreInfoLinkFragment2 = headingWithMoreInfo4.getFlightsMoreInfoLinkFragment()) == null) ? null : toContentParagraph(flightsMoreInfoLinkFragment2);
        FlightsPlacard.HeadingWithMoreInfo1 headingWithMoreInfo5 = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        return new CkoMessagingCardItem(null, new CkoReassuranceModel.Badge(new FlightsBadgePlacardModel(badgePlacard, new MoreInfoSheet(title, contentParagraph, (headingWithMoreInfo5 == null || (flightsMoreInfoLinkFragment = headingWithMoreInfo5.getFlightsMoreInfoLinkFragment()) == null) ? null : toDismissAnalytics(flightsMoreInfoLinkFragment)))), 1, null);
    }
}
