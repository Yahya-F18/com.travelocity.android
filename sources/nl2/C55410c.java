package nl2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.wh1;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p587rx.APIIcon;
import p587rx.APIPriceInsightLegendLabel;
import p587rx.APIPriceInsightsCard;
import p587rx.APIPriceInsightsCardMessage;
import p587rx.APIPriceInsightsGraphBasedContent;
import p587rx.APIPriceInsightsGraphDataDottedLine;
import p587rx.APIPriceInsightsGraphDataMarker;
import p587rx.APIPriceInsightsGraphDataSolidLine;
import p587rx.APIPriceInsightsGraphPoint;
import p587rx.APIPriceInsightsLegendData;
import p587rx.APIPriceInsightsTextBasedContent;
import p587rx.APIPriceInsightsToggleActionData;
import pc3.EnumC59867a;
import qr1.C62963h;
import s72.C68031g;
import s72.C68037m;
import s72.C68038n;
import xe3.ChartLineData;
import xe3.IconTextMessage;
import xe3.Legend;
import xe3.LegendLabel;
import xe3.TimeSeriesGraphBubble;
import xe3.TimeSeriesGraphPoint;

/* compiled from: PriceInsightsTimeSeriesChartExtensions.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0010\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000e0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a)\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u000e0\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0003¢\u0006\u0004\b\u0019\u0010\u0018\u001a#\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010#\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0010\b\u0002\u0010 \u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u000e2\u0010\b\u0002\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u000eH\u0003¢\u0006\u0004\b#\u0010$\u001a\u001d\u0010'\u001a\u00020&*\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0001H\u0007¢\u0006\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lrx/x0$j;", "", "isOptIn", "Lxe3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lrx/x0$j;Ljava/lang/Boolean;Landroidx/compose/runtime/a;II)Lxe3/a;", "Lrx/l5;", "d", "(Lrx/x0$j;)Lrx/l5;", "Lrx/h3$c;", "legend", "Lxe3/d;", "e", "(Lrx/h3$c;)Lxe3/d;", "", "Lrx/h3$b;", "data", "Lxe3/j;", "j", "(Ljava/util/List;)Lxe3/j;", "Lxe3/g;", PhoneLaunchActivity.TAG, "(Lrx/h3$c;)Lxe3/g;", "k", "(Ljava/util/List;)Ljava/util/List;", "g", "Lrx/o2;", "cardMessage", "Lxe3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lrx/o2;Ljava/lang/Boolean;Landroidx/compose/runtime/a;I)Lxe3/c;", "Lrx/j4$b;", "horizontalLegends", "Lrx/j4$d;", "verticalLabels", "h", "(Ljava/util/List;Ljava/util/List;)Ljava/util/List;", "isChecked", "", "b", "(Lrx/x0$j;Ljava/lang/Boolean;)Ljava/lang/String;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nl2.c */
/* loaded from: classes2.dex */
public final class C55410c {
    @NoTestCoverageGenerated
    /* renamed from: a */
    public static final ChartLineData m172575a(@NotNull APIPriceInsightsCard.Content content, Boolean bool, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        APIPriceInsightsCardMessage aPIPriceInsightsCardMessage;
        ChartLineData chartLineData;
        Intrinsics.checkNotNullParameter(content, "<this>");
        interfaceC3048a.mo12271u(497616795);
        ChartLineData chartLineData2 = null;
        Boolean bool2 = (i15 & 1) != 0 ? null : bool;
        if (C3049b.m12463J()) {
            C3049b.m12472S(497616795, i14, -1, "com.eg.shareduicomponents.priceinsights.util.chartLineData (PriceInsightsTimeSeriesChartExtensions.kt:29)");
        }
        APIPriceInsightsTextBasedContent aPIPriceInsightsTextBasedContent = content.getAPIPriceInsightsTextBasedContent();
        if (aPIPriceInsightsTextBasedContent == null) {
            chartLineData = null;
        } else {
            List<APIPriceInsightsLegendData.HorizontalLabel> listM208446b = aPIPriceInsightsTextBasedContent.getLegend().getAPIPriceInsightsLegendData().m208446b();
            if (listM208446b == null) {
                listM208446b = C41063f.m123527n();
            }
            List<APIPriceInsightsLegendData.VerticalLabel> listM208448d = aPIPriceInsightsTextBasedContent.getLegend().getAPIPriceInsightsLegendData().m208448d();
            APIPriceInsightsTextBasedContent.InitialCardMessage initialCardMessage = aPIPriceInsightsTextBasedContent.getInitialCardMessage();
            APIPriceInsightsTextBasedContent.OptInCardMessage optInCardMessage = aPIPriceInsightsTextBasedContent.getOptInCardMessage();
            APIPriceInsightsTextBasedContent.OptOutCardMessage optOutCardMessage = aPIPriceInsightsTextBasedContent.getOptOutCardMessage();
            if (Intrinsics.m123810e(bool2, Boolean.TRUE)) {
                aPIPriceInsightsCardMessage = optInCardMessage.getAPIPriceInsightsCardMessage();
            } else if (Intrinsics.m123810e(bool2, Boolean.FALSE)) {
                aPIPriceInsightsCardMessage = optOutCardMessage.getAPIPriceInsightsCardMessage();
            } else {
                if (bool2 != null) {
                    throw new NoWhenBranchMatchedException();
                }
                aPIPriceInsightsCardMessage = initialCardMessage.getAPIPriceInsightsCardMessage();
            }
            chartLineData = new ChartLineData(m172583i(listM208446b, null, 2, null), m172583i(null, listM208448d, 1, null), null, null, null, null, null, null, 0, m172577c(aPIPriceInsightsCardMessage, bool2, interfaceC3048a, i14 & 112), null, 1532, null);
        }
        if (chartLineData == null) {
            APIPriceInsightsGraphBasedContent aPIPriceInsightsGraphBasedContent = content.getAPIPriceInsightsGraphBasedContent();
            if (aPIPriceInsightsGraphBasedContent != null) {
                chartLineData2 = new ChartLineData(m172583i(aPIPriceInsightsGraphBasedContent.getLegend().getAPIPriceInsightsLegendData().m208446b(), null, 2, null), m172583i(null, aPIPriceInsightsGraphBasedContent.getLegend().getAPIPriceInsightsLegendData().m208448d(), 1, null), m172579e(aPIPriceInsightsGraphBasedContent.getLegend()), null, null, m172585k(aPIPriceInsightsGraphBasedContent.m208309b()), m172581g(aPIPriceInsightsGraphBasedContent.m208309b()), m172584j(aPIPriceInsightsGraphBasedContent.m208309b()), aPIPriceInsightsGraphBasedContent.getTotalHorizontalPoints(), null, m172580f(aPIPriceInsightsGraphBasedContent.getLegend()), 536, null);
            }
        } else {
            chartLineData2 = chartLineData;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return chartLineData2;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006d A[RETURN] */
    @com.eg.sharedui.NoTestCoverageGenerated
    @org.jetbrains.annotations.NotNull
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String m172576b(@org.jetbrains.annotations.NotNull p587rx.APIPriceInsightsCard.Content r3, java.lang.Boolean r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            rx.e5 r0 = r3.getAPIPriceInsightsTextBasedContent()
            r1 = 0
            if (r0 == 0) goto L74
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r2)
            if (r2 == 0) goto L2f
            rx.e5$c r4 = r0.getOptInCardMessage()
            rx.o2 r4 = r4.getAPIPriceInsightsCardMessage()
            rx.o2$a r4 = r4.getAccessibility()
            if (r4 == 0) goto L2d
            rx.a r4 = r4.getAPIClientAccessibility()
            if (r4 == 0) goto L2d
            java.lang.String r4 = r4.getText()
            goto L6a
        L2d:
            r4 = r1
            goto L6a
        L2f:
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            boolean r2 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r2)
            if (r2 == 0) goto L50
            rx.e5$d r4 = r0.getOptOutCardMessage()
            rx.o2 r4 = r4.getAPIPriceInsightsCardMessage()
            rx.o2$a r4 = r4.getAccessibility()
            if (r4 == 0) goto L2d
            rx.a r4 = r4.getAPIClientAccessibility()
            if (r4 == 0) goto L2d
            java.lang.String r4 = r4.getText()
            goto L6a
        L50:
            if (r4 != 0) goto L6e
            rx.e5$a r4 = r0.getInitialCardMessage()
            rx.o2 r4 = r4.getAPIPriceInsightsCardMessage()
            rx.o2$a r4 = r4.getAccessibility()
            if (r4 == 0) goto L2d
            rx.a r4 = r4.getAPIClientAccessibility()
            if (r4 == 0) goto L2d
            java.lang.String r4 = r4.getText()
        L6a:
            if (r4 != 0) goto L6d
            goto L74
        L6d:
            return r4
        L6e:
            kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
            r3.<init>()
            throw r3
        L74:
            rx.h3 r3 = r3.getAPIPriceInsightsGraphBasedContent()
            if (r3 == 0) goto L8a
            rx.h3$a r3 = r3.getAccessibility()
            if (r3 == 0) goto L8a
            rx.a r3 = r3.getAPIClientAccessibility()
            if (r3 == 0) goto L8a
            java.lang.String r1 = r3.getText()
        L8a:
            if (r1 != 0) goto L8f
            java.lang.String r3 = ""
            return r3
        L8f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: nl2.C55410c.m172576b(rx.x0$j, java.lang.Boolean):java.lang.String");
    }

    @NoTestCoverageGenerated
    /* renamed from: c */
    public static final IconTextMessage m172577c(@NotNull APIPriceInsightsCardMessage cardMessage, Boolean bool, InterfaceC3048a interfaceC3048a, int i14) {
        EnumC59867a enumC59867aM213507b;
        Intrinsics.checkNotNullParameter(cardMessage, "cardMessage");
        interfaceC3048a.mo12271u(-2028070079);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2028070079, i14, -1, "com.eg.shareduicomponents.priceinsights.util.getIconTextMessage (PriceInsightsTimeSeriesChartExtensions.kt:156)");
        }
        APIIcon aPIIcon = cardMessage.getMessage().getIcon().getAPIIcon();
        IconTextMessage iconTextMessage = null;
        Integer numM195972m = C62963h.m195972m(aPIIcon.getToken(), null, interfaceC3048a, 0, 1);
        if (numM195972m != null) {
            int iIntValue = numM195972m.intValue();
            uh1 iconSize = aPIIcon.getIconSize();
            if (iconSize == null || (enumC59867aM213507b = C68031g.m213507b(iconSize)) == null) {
                enumC59867aM213507b = EnumC59867a.f237977h;
            }
            EnumC59867a enumC59867a = enumC59867aM213507b;
            wh1 theme = aPIIcon.getTheme();
            iconTextMessage = new IconTextMessage(iIntValue, theme != null ? C68031g.m213506a(theme) : Intrinsics.m123810e(bool, Boolean.TRUE) ? C18376R.color.accent__4__500 : C18376R.color.accent__1__500, enumC59867a, cardMessage.getMessage().getText(), new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99525a(), null, 11, null));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return iconTextMessage;
    }

    /* renamed from: d */
    public static final APIPriceInsightsToggleActionData m172578d(@NotNull APIPriceInsightsCard.Content content) {
        APIPriceInsightsGraphBasedContent.TrackingToggleActionData trackingToggleActionData;
        Intrinsics.checkNotNullParameter(content, "<this>");
        APIPriceInsightsTextBasedContent aPIPriceInsightsTextBasedContent = content.getAPIPriceInsightsTextBasedContent();
        if (aPIPriceInsightsTextBasedContent != null) {
            APIPriceInsightsTextBasedContent.TrackingToggleActionData trackingToggleActionData2 = aPIPriceInsightsTextBasedContent.getTrackingToggleActionData();
            APIPriceInsightsToggleActionData aPIPriceInsightsToggleActionData = trackingToggleActionData2 != null ? trackingToggleActionData2.getAPIPriceInsightsToggleActionData() : null;
            if (aPIPriceInsightsToggleActionData != null) {
                return aPIPriceInsightsToggleActionData;
            }
        }
        APIPriceInsightsGraphBasedContent aPIPriceInsightsGraphBasedContent = content.getAPIPriceInsightsGraphBasedContent();
        if (aPIPriceInsightsGraphBasedContent == null || (trackingToggleActionData = aPIPriceInsightsGraphBasedContent.getTrackingToggleActionData()) == null) {
            return null;
        }
        return trackingToggleActionData.getAPIPriceInsightsToggleActionData();
    }

    @NoTestCoverageGenerated
    /* renamed from: e */
    public static final Legend m172579e(APIPriceInsightsGraphBasedContent.Legend legend) {
        APIPriceInsightLegendLabel aPIPriceInsightLegendLabel;
        APIPriceInsightsLegendData.AveragePriceLabel averagePriceLabel = legend.getAPIPriceInsightsLegendData().getAveragePriceLabel();
        if (averagePriceLabel == null || (aPIPriceInsightLegendLabel = averagePriceLabel.getAPIPriceInsightLegendLabel()) == null) {
            return null;
        }
        return new Legend((float) aPIPriceInsightLegendLabel.getNormalisedPosition(), new LegendLabel(new AbstractC52073a.a(C68038n.m213519a(aPIPriceInsightLegendLabel.getContent().getWeight()), C68037m.m213518a(aPIPriceInsightLegendLabel.getContent().getTheme()), C33519j.INSTANCE.m99529e(), null, 8, null), aPIPriceInsightLegendLabel.getContent().getText()));
    }

    @NoTestCoverageGenerated
    /* renamed from: f */
    public static final TimeSeriesGraphBubble m172580f(APIPriceInsightsGraphBasedContent.Legend legend) {
        String text;
        APIPriceInsightsLegendData.PinLabel pinLabel = legend.getAPIPriceInsightsLegendData().getPinLabel();
        if (pinLabel == null || (text = pinLabel.getText()) == null) {
            return null;
        }
        return new TimeSeriesGraphBubble(text, null, 2, null);
    }

    @NoTestCoverageGenerated
    /* renamed from: g */
    public static final List<List<TimeSeriesGraphPoint>> m172581g(List<APIPriceInsightsGraphBasedContent.Data> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            APIPriceInsightsGraphDataDottedLine aPIPriceInsightsGraphDataDottedLine = ((APIPriceInsightsGraphBasedContent.Data) it.next()).getAPIPriceInsightsGraphData().getAPIPriceInsightsGraphDataDottedLine();
            if (aPIPriceInsightsGraphDataDottedLine != null) {
                arrayList.add(aPIPriceInsightsGraphDataDottedLine);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            List<APIPriceInsightsGraphDataDottedLine.Point> listM208701a = ((APIPriceInsightsGraphDataDottedLine) it4.next()).m208701a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM208701a, 10));
            Iterator<T> it5 = listM208701a.iterator();
            while (it5.hasNext()) {
                APIPriceInsightsGraphPoint aPIPriceInsightsGraphPoint = ((APIPriceInsightsGraphDataDottedLine.Point) it5.next()).getAPIPriceInsightsGraphPoint();
                arrayList3.add(new TimeSeriesGraphPoint((float) aPIPriceInsightsGraphPoint.getNormalizedValue(), aPIPriceInsightsGraphPoint.getOffsetHorizontal()));
            }
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NoTestCoverageGenerated
    /* renamed from: h */
    public static final List<Legend> m172582h(List<APIPriceInsightsLegendData.HorizontalLabel> list, List<APIPriceInsightsLegendData.VerticalLabel> list2) {
        APIPriceInsightLegendLabel aPIPriceInsightLegendLabel;
        if (list == null) {
            list = list2;
        }
        if (list == null) {
            return C41063f.m123527n();
        }
        List<APIPriceInsightsLegendData.HorizontalLabel> list3 = list;
        ArrayList<APIPriceInsightLegendLabel> arrayList = new ArrayList(C41064g.m123540y(list3, 10));
        for (Object obj : list3) {
            if (obj instanceof APIPriceInsightsLegendData.HorizontalLabel) {
                aPIPriceInsightLegendLabel = ((APIPriceInsightsLegendData.HorizontalLabel) obj).getAPIPriceInsightLegendLabel();
            } else {
                Intrinsics.m123813h(obj, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.pricing.fragment.APIPriceInsightsLegendData.VerticalLabel");
                aPIPriceInsightLegendLabel = ((APIPriceInsightsLegendData.VerticalLabel) obj).getAPIPriceInsightLegendLabel();
            }
            arrayList.add(aPIPriceInsightLegendLabel);
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (APIPriceInsightLegendLabel aPIPriceInsightLegendLabel2 : arrayList) {
            arrayList2.add(new Legend((float) aPIPriceInsightLegendLabel2.getNormalisedPosition(), new LegendLabel(new AbstractC52073a.a(C68038n.m213519a(aPIPriceInsightLegendLabel2.getContent().getWeight()), C68037m.m213518a(aPIPriceInsightLegendLabel2.getContent().getTheme()), 0, null, 12, null), aPIPriceInsightLegendLabel2.getContent().getText())));
        }
        return arrayList2;
    }

    /* renamed from: i */
    public static /* synthetic */ List m172583i(List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = null;
        }
        if ((i14 & 2) != 0) {
            list2 = null;
        }
        return m172582h(list, list2);
    }

    @NoTestCoverageGenerated
    /* renamed from: j */
    public static final TimeSeriesGraphPoint m172584j(List<APIPriceInsightsGraphBasedContent.Data> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            APIPriceInsightsGraphDataMarker aPIPriceInsightsGraphDataMarker = ((APIPriceInsightsGraphBasedContent.Data) it.next()).getAPIPriceInsightsGraphData().getAPIPriceInsightsGraphDataMarker();
            if (aPIPriceInsightsGraphDataMarker != null) {
                arrayList.add(aPIPriceInsightsGraphDataMarker);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            List<APIPriceInsightsGraphDataMarker.Point> listM208999a = ((APIPriceInsightsGraphDataMarker) it4.next()).m208999a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM208999a, 10));
            Iterator<T> it5 = listM208999a.iterator();
            while (it5.hasNext()) {
                APIPriceInsightsGraphPoint aPIPriceInsightsGraphPoint = ((APIPriceInsightsGraphDataMarker.Point) it5.next()).getAPIPriceInsightsGraphPoint();
                arrayList3.add(new TimeSeriesGraphPoint((float) aPIPriceInsightsGraphPoint.getNormalizedValue(), aPIPriceInsightsGraphPoint.getOffsetHorizontal()));
            }
            arrayList2.add(arrayList3);
        }
        List list2 = (List) CollectionsKt.firstOrNull(arrayList2);
        if (list2 != null) {
            return (TimeSeriesGraphPoint) CollectionsKt.firstOrNull(list2);
        }
        return null;
    }

    @NoTestCoverageGenerated
    /* renamed from: k */
    public static final List<List<TimeSeriesGraphPoint>> m172585k(List<APIPriceInsightsGraphBasedContent.Data> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            APIPriceInsightsGraphDataSolidLine aPIPriceInsightsGraphDataSolidLine = ((APIPriceInsightsGraphBasedContent.Data) it.next()).getAPIPriceInsightsGraphData().getAPIPriceInsightsGraphDataSolidLine();
            if (aPIPriceInsightsGraphDataSolidLine != null) {
                arrayList.add(aPIPriceInsightsGraphDataSolidLine);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            List<APIPriceInsightsGraphDataSolidLine.Point> listM209114a = ((APIPriceInsightsGraphDataSolidLine) it4.next()).m209114a();
            ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM209114a, 10));
            Iterator<T> it5 = listM209114a.iterator();
            while (it5.hasNext()) {
                APIPriceInsightsGraphPoint aPIPriceInsightsGraphPoint = ((APIPriceInsightsGraphDataSolidLine.Point) it5.next()).getAPIPriceInsightsGraphPoint();
                arrayList3.add(new TimeSeriesGraphPoint((float) aPIPriceInsightsGraphPoint.getNormalizedValue(), aPIPriceInsightsGraphPoint.getOffsetHorizontal()));
            }
            arrayList2.add(arrayList3);
        }
        return arrayList2;
    }
}
