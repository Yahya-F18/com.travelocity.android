package com.expedia.bookings.repo.priceinsight;

import com.expedia.bookings.androidcommon.extensions.IconExtensionsKt;
import com.expedia.bookings.androidcommon.uilistitem.Action;
import com.expedia.bookings.androidcommon.uilistitem.DisplayAnalytics;
import com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem;
import com.expedia.bookings.androidcommon.uilistitem.PriceInsightLivePriceItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import java.util.ArrayList;
import java.util.List;
import jl2.AbstractC37071a;
import jl2.C37102p0;
import jl2.LastSeenPriceLabel;
import jl2.LivePriceLabel;
import jl2.LivePriceSeenAction;
import jl2.LivePriceTextIcon;
import jl2.LivePriceUnavailableLabel;
import jl2.PriceInsightIcon;
import jl2.PriceInsightLivePriceContent;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.uq4;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p587rx.APIPriceInsightLivePriceDetail;
import p587rx.APIPriceInsightsSubscriptionDetail;
import p756xx.APIDealsTrackingCard;
import pc3.EnumC59867a;
import vx1.C78499a;
import wx1.C81032c;
import wx1.DealsTrackingCardData;

/* compiled from: PriceInsightRepoExtensions.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0011\u0010\n\u001a\u00020\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a\u0011\u0010\u000e\u001a\u00020\r*\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0012\u001a\u00020\u0011*\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0014¢\u0006\u0004\b\u0006\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0011\u0010\u001b\u001a\u00020\u0017*\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u001d¢\u0006\u0004\b\u0002\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u001d¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lrx/s4;", "Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "toSubscriptionDetails", "(Lrx/s4;)Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "Lrx/s4$e;", "Ljl2/p;", "toIcon", "(Lrx/s4$e;)Ljl2/p;", "Lrx/s4$c;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "toClickAnalytics", "(Lrx/s4$c;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "Lrx/j0;", "Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "toLivePriceDetails", "(Lrx/j0;)Lcom/expedia/bookings/androidcommon/uilistitem/PriceInsightLivePriceItem;", "Lrx/j0$i;", "Ljl2/f;", "toTextIcon", "(Lrx/j0$i;)Ljl2/f;", "Lrx/j0$c;", "(Lrx/j0$c;)Ljl2/p;", "Lmd0/wh1;", "", "toResourceId", "(Lmd0/wh1;)I", "Lmd0/uh1;", "toDimenRes", "(Lmd0/uh1;)I", "Lxx/a;", "(Lxx/a;)Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "Ljl2/a$a;", "toDealsInsightsCardContent", "(Lxx/a;)Ljl2/a$a;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class PriceInsightRepoExtensionsKt {

    /* compiled from: PriceInsightRepoExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[uh1.values().length];
            try {
                iArr[uh1.EXTRA_SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[uh1.SMALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[uh1.MEDIUM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[uh1.LARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[uh1.XLARGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @NotNull
    public static final SDUIAnalytics toClickAnalytics(@NotNull APIPriceInsightsSubscriptionDetail.Analytics cVar) {
        Intrinsics.checkNotNullParameter(cVar, "<this>");
        return new SDUIAnalytics(cVar.getLinkName(), cVar.getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final AbstractC37071a.DealsInsightsCardContent toDealsInsightsCardContent(@NotNull APIDealsTrackingCard c84309a) {
        Intrinsics.checkNotNullParameter(c84309a, "<this>");
        DealsTrackingCardData dealsTrackingCardDataM256290b = C81032c.m256290b(C78499a.m246429a(c84309a));
        return new AbstractC37071a.DealsInsightsCardContent(dealsTrackingCardDataM256290b.getPrimary(), dealsTrackingCardDataM256290b.m256317i(), dealsTrackingCardDataM256290b.getSubscriptionId(), dealsTrackingCardDataM256290b.getAccessibilityLabel(), dealsTrackingCardDataM256290b.getDealsBadge(), dealsTrackingCardDataM256290b.getShowNotification(), dealsTrackingCardDataM256290b.getPriceSection(), dealsTrackingCardDataM256290b.getDisplayEgcsAnalytics(), dealsTrackingCardDataM256290b.m256311c(), dealsTrackingCardDataM256290b.m256310b(), dealsTrackingCardDataM256290b.getRedirectionUrl());
    }

    public static final int toDimenRes(@NotNull uh1 uh1Var) {
        Intrinsics.checkNotNullParameter(uh1Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[uh1Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? (i14 == 4 || i14 == 5) ? EnumC59867a.f237979j.getSize() : EnumC59867a.f237977h.getSize() : EnumC59867a.f237977h.getSize() : EnumC59867a.f237976g.getSize() : EnumC59867a.f237975f.getSize();
    }

    @NotNull
    public static final PriceInsightIcon toIcon(@NotNull APIPriceInsightsSubscriptionDetail.Icon eVar) {
        Intrinsics.checkNotNullParameter(eVar, "<this>");
        String strM208928a = eVar.getId();
        String strValueOf = String.valueOf(eVar.getTitle());
        uh1 uh1VarM208929b = eVar.getSize();
        int dimenRes = uh1VarM208929b != null ? toDimenRes(uh1VarM208929b) : 0;
        wh1 wh1VarM208930c = eVar.getTheme();
        return new PriceInsightIcon(strM208928a, strValueOf, dimenRes, wh1VarM208930c != null ? IconExtensionsKt.getEGDSIconTheme(wh1VarM208930c) : 0);
    }

    @NotNull
    public static final PriceInsightLivePriceItem toLivePriceDetails(@NotNull APIPriceInsightLivePriceDetail aPIPriceInsightLivePriceDetail) {
        List listM123527n;
        List listM123527n2;
        APIPriceInsightLivePriceDetail.Icon1 icon;
        APIPriceInsightLivePriceDetail.OnEGDSStylizedText onEGDSStylizedText;
        APIPriceInsightLivePriceDetail.OnEGDSIconText onEGDSIconText;
        APIPriceInsightLivePriceDetail.OnEGDSText onEGDSText;
        Intrinsics.checkNotNullParameter(aPIPriceInsightLivePriceDetail, "<this>");
        List<APIPriceInsightLivePriceDetail.DisplayAnalyticsList> listM208402b = aPIPriceInsightLivePriceDetail.m208402b();
        if (listM208402b != null) {
            List<APIPriceInsightLivePriceDetail.DisplayAnalyticsList> list = listM208402b;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (APIPriceInsightLivePriceDetail.DisplayAnalyticsList displayAnalyticsList : list) {
                listM123527n.add(new DisplayAnalytics(displayAnalyticsList.getReferrerId(), displayAnalyticsList.getEvent()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List<APIPriceInsightLivePriceDetail.OnClickAnalyticsList> listM208406f = aPIPriceInsightLivePriceDetail.m208406f();
        if (listM208406f != null) {
            List<APIPriceInsightLivePriceDetail.OnClickAnalyticsList> list2 = listM208406f;
            listM123527n2 = new ArrayList(C41064g.m123540y(list2, 10));
            for (APIPriceInsightLivePriceDetail.OnClickAnalyticsList onClickAnalyticsList : list2) {
                listM123527n2.add(new SDUIAnalytics(onClickAnalyticsList.getLinkName(), onClickAnalyticsList.getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null));
            }
        } else {
            listM123527n2 = C41063f.m123527n();
        }
        APIPriceInsightLivePriceDetail.LastSeenPriceLabel lastSeenPriceLabel = aPIPriceInsightLivePriceDetail.getLastSeenPriceLabel();
        LastSeenPriceLabel lastSeenPriceLabel2 = new LastSeenPriceLabel(String.valueOf(lastSeenPriceLabel != null ? lastSeenPriceLabel.getText() : null));
        APIPriceInsightLivePriceDetail.LivePriceLabel livePriceLabel = aPIPriceInsightLivePriceDetail.getLivePriceLabel();
        String text = (livePriceLabel == null || (onEGDSText = livePriceLabel.getOnEGDSText()) == null) ? null : onEGDSText.getText();
        APIPriceInsightLivePriceDetail.LivePriceLabel livePriceLabel2 = aPIPriceInsightLivePriceDetail.getLivePriceLabel();
        LivePriceTextIcon textIcon = (livePriceLabel2 == null || (onEGDSIconText = livePriceLabel2.getOnEGDSIconText()) == null) ? null : toTextIcon(onEGDSIconText);
        APIPriceInsightLivePriceDetail.LivePriceLabel livePriceLabel3 = aPIPriceInsightLivePriceDetail.getLivePriceLabel();
        LivePriceLabel livePriceLabel4 = new LivePriceLabel(text, textIcon, (livePriceLabel3 == null || (onEGDSStylizedText = livePriceLabel3.getOnEGDSStylizedText()) == null) ? null : onEGDSStylizedText.getText());
        APIPriceInsightLivePriceDetail.LivePriceUnavailableLabel livePriceUnavailableLabel = aPIPriceInsightLivePriceDetail.getLivePriceUnavailableLabel();
        String strValueOf = String.valueOf(livePriceUnavailableLabel != null ? livePriceUnavailableLabel.getText() : null);
        APIPriceInsightLivePriceDetail.LivePriceUnavailableLabel livePriceUnavailableLabel2 = aPIPriceInsightLivePriceDetail.getLivePriceUnavailableLabel();
        PriceInsightIcon icon2 = (livePriceUnavailableLabel2 == null || (icon = livePriceUnavailableLabel2.getIcon()) == null) ? null : toIcon(icon);
        APIPriceInsightLivePriceDetail.LivePriceUnavailableLabel livePriceUnavailableLabel3 = aPIPriceInsightLivePriceDetail.getLivePriceUnavailableLabel();
        LivePriceUnavailableLabel livePriceUnavailableLabel4 = new LivePriceUnavailableLabel(strValueOf, icon2, String.valueOf(livePriceUnavailableLabel3 != null ? livePriceUnavailableLabel3.getText() : null));
        APIPriceInsightLivePriceDetail.SeenAction seenAction = aPIPriceInsightLivePriceDetail.getSeenAction();
        String strValueOf2 = String.valueOf(seenAction != null ? seenAction.getAccessibility() : null);
        APIPriceInsightLivePriceDetail.SeenAction seenAction2 = aPIPriceInsightLivePriceDetail.getSeenAction();
        String strValueOf3 = String.valueOf(seenAction2 != null ? seenAction2.getPriceValue() : null);
        APIPriceInsightLivePriceDetail.SeenAction seenAction3 = aPIPriceInsightLivePriceDetail.getSeenAction();
        return new PriceInsightLivePriceItem(listM123527n, listM123527n2, new PriceInsightLivePriceContent(lastSeenPriceLabel2, livePriceLabel4, livePriceUnavailableLabel4, new LivePriceSeenAction(strValueOf2, strValueOf3, String.valueOf(seenAction3 != null ? seenAction3.getSubscriptionId() : null)), aPIPriceInsightLivePriceDetail.getSubscriptionId(), aPIPriceInsightLivePriceDetail.getAccessibility().getAPIClientAccessibility().getText()));
    }

    @Deprecated
    public static final int toResourceId(@NotNull wh1 wh1Var) {
        Intrinsics.checkNotNullParameter(wh1Var, "<this>");
        return IconExtensionsKt.getEGDSIconTheme(wh1Var);
    }

    @NotNull
    public static final InsightCardContentItem toSubscriptionDetails(@NotNull APIPriceInsightsSubscriptionDetail c66599s4) {
        List listM123527n;
        List listM123527n2;
        APIPriceInsightsSubscriptionDetail.OnClickAnalyticsList iVar;
        uq4 uq4VarM208923d;
        APIPriceInsightsSubscriptionDetail.Resource jVarM208922c;
        Intrinsics.checkNotNullParameter(c66599s4, "<this>");
        AbstractC37071a.PriceInsightsCardContent priceInsightsCardContent = new AbstractC37071a.PriceInsightsCardContent(c66599s4.getPrimary(), c66599s4.m208916j(), c66599s4.getSubscriptionId(), c66599s4.getAccessibility().getAPIClientAccessibility().getText(), null, new C37102p0(c66599s4.getLivePriceUnavailableLabel().getText(), toIcon(c66599s4.getLivePriceUnavailableLabel().getIcon()), c66599s4.getLivePriceUnavailableAccessibility().getAPIClientAccessibility().getText()), false, c66599s4.getLoadingLivePriceAccessibility().getAPIClientAccessibility().getText());
        Integer numM208910d = c66599s4.getDisplayIndex();
        List<APIPriceInsightsSubscriptionDetail.DisplayAnalyticsList> listM208909c = c66599s4.m208909c();
        if (listM208909c != null) {
            List<APIPriceInsightsSubscriptionDetail.DisplayAnalyticsList> list = listM208909c;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            for (APIPriceInsightsSubscriptionDetail.DisplayAnalyticsList dVar : list) {
                listM123527n.add(new DisplayAnalytics(dVar.getReferrerId(), dVar.getEvent()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        List list2 = listM123527n;
        List<APIPriceInsightsSubscriptionDetail.OnClickAnalyticsList> listM208914h = c66599s4.m208914h();
        if (listM208914h != null) {
            List<APIPriceInsightsSubscriptionDetail.OnClickAnalyticsList> list3 = listM208914h;
            listM123527n2 = new ArrayList(C41064g.m123540y(list3, 10));
            for (APIPriceInsightsSubscriptionDetail.OnClickAnalyticsList iVar2 : list3) {
                listM123527n2.add(new SDUIAnalytics(iVar2.getLinkName(), iVar2.getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null));
            }
        } else {
            listM123527n2 = C41063f.m123527n();
        }
        List list4 = listM123527n2;
        APIPriceInsightsSubscriptionDetail.Action bVarM208908b = c66599s4.getAction();
        String strValueOf = String.valueOf(bVarM208908b != null ? bVarM208908b.getAccessibility() : null);
        APIPriceInsightsSubscriptionDetail.Action bVarM208908b2 = c66599s4.getAction();
        String strValueOf2 = String.valueOf((bVarM208908b2 == null || (jVarM208922c = bVarM208908b2.getResource()) == null) ? null : jVarM208922c.getValue());
        APIPriceInsightsSubscriptionDetail.Action bVarM208908b3 = c66599s4.getAction();
        String strValueOf3 = String.valueOf((bVarM208908b3 == null || (uq4VarM208923d = bVarM208908b3.getTarget()) == null) ? null : uq4VarM208923d.getRawValue());
        List<APIPriceInsightsSubscriptionDetail.OnClickAnalyticsList> listM208914h2 = c66599s4.m208914h();
        return new InsightCardContentItem(priceInsightsCardContent, numM208910d, list2, list4, new Action(strValueOf, strValueOf2, strValueOf3, (listM208914h2 == null || (iVar = (APIPriceInsightsSubscriptionDetail.OnClickAnalyticsList) CollectionsKt.firstOrNull(listM208914h2)) == null) ? null : new SDUIAnalytics(iVar.getLinkName(), iVar.getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null), c66599s4.getSubscriptionId()));
    }

    @NotNull
    public static final LivePriceTextIcon toTextIcon(@NotNull APIPriceInsightLivePriceDetail.OnEGDSIconText onEGDSIconText) {
        Intrinsics.checkNotNullParameter(onEGDSIconText, "<this>");
        String text = onEGDSIconText.getText();
        String token = onEGDSIconText.getIcon().getToken();
        String strValueOf = String.valueOf(onEGDSIconText.getIcon().getTitle());
        uh1 size = onEGDSIconText.getIcon().getSize();
        int dimenRes = size != null ? toDimenRes(size) : 0;
        wh1 theme = onEGDSIconText.getIcon().getTheme();
        return new LivePriceTextIcon(text, new PriceInsightIcon(token, strValueOf, dimenRes, theme != null ? IconExtensionsKt.getEGDSIconTheme(theme) : 0));
    }

    @NotNull
    public static final PriceInsightIcon toIcon(@NotNull APIPriceInsightLivePriceDetail.Icon1 icon1) {
        Intrinsics.checkNotNullParameter(icon1, "<this>");
        String token = icon1.getToken();
        String strValueOf = String.valueOf(icon1.getTitle());
        uh1 size = icon1.getSize();
        int dimenRes = size != null ? toDimenRes(size) : 0;
        wh1 theme = icon1.getTheme();
        return new PriceInsightIcon(token, strValueOf, dimenRes, theme != null ? IconExtensionsKt.getEGDSIconTheme(theme) : 0);
    }

    @NotNull
    public static final InsightCardContentItem toSubscriptionDetails(@NotNull APIDealsTrackingCard c84309a) {
        Intrinsics.checkNotNullParameter(c84309a, "<this>");
        AbstractC37071a.DealsInsightsCardContent dealsInsightsCardContent = toDealsInsightsCardContent(c84309a);
        String redirectionUrl = dealsInsightsCardContent.getRedirectionUrl();
        if (redirectionUrl == null) {
            redirectionUrl = "";
        }
        return new InsightCardContentItem(dealsInsightsCardContent, null, null, null, new Action("", redirectionUrl, "", null, c84309a.getSubscriptionId()), 14, null);
    }
}
