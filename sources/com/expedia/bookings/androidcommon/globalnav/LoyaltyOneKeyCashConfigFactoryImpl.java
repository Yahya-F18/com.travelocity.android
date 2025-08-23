package com.expedia.bookings.androidcommon.globalnav;

import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import ge.EgdsInlineLink;
import ge.EgdsStandardBadge;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p699wb.LoyaltyAccountSummaryQuery;
import p813zj.LoyaltyAccountBadge;
import re.LoyaltyRewardsValueSection;
import re.LoyaltyViewRewardsLinkSection;
import v62.EnumC77319b;
import v62.LoyaltyOneKeyCashConfig;

/* compiled from: LoyaltyOneKeyCashConfigFactory.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ7\u0010\u0010\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J7\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactoryImpl;", "Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;", "<init>", "()V", "Lre/j10;", "loyaltyRewardsValueSection", "", "getLoyaltySubTitle", "(Lre/j10;)Ljava/lang/String;", "url", "Lke/l;", "clientSideAnalytics", "Lkotlin/Function1;", "", "", "onAction", "clickAction", "(Ljava/lang/String;Lke/l;Lkotlin/jvm/functions/Function1;)V", "Lv62/b;", "enabledExternalFeature", "Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;", "warmStartNameItem", "Lv62/a;", "getLoyaltyOneKeyCashConfig", "(Lv62/b;Lcom/expedia/bookings/androidcommon/uilistitem/WarmStartNameItem;Lkotlin/jvm/functions/Function1;)Lv62/a;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class LoyaltyOneKeyCashConfigFactoryImpl implements LoyaltyOneKeyCashConfigFactory {
    public static final int $stable = 0;

    @NoTestCoverageGenerated
    private final void clickAction(String url, ClientSideAnalytics clientSideAnalytics, Function1<Object, Unit> onAction) {
        if (url != null) {
            String linkName = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
            if (linkName == null) {
                linkName = "";
            }
            String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            onAction.invoke(new DeepLinkAction(url, new SDUIAnalytics(linkName, referrerId != null ? referrerId : "", SDUIEventType.CLICK, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getLoyaltyOneKeyCashConfig$lambda$0(LoyaltyOneKeyCashConfigFactoryImpl loyaltyOneKeyCashConfigFactoryImpl, Function1 function1, String str, ClientSideAnalytics clientSideAnalytics) {
        loyaltyOneKeyCashConfigFactoryImpl.clickAction(str, clientSideAnalytics, function1);
        return Unit.f159932a;
    }

    private final String getLoyaltySubTitle(LoyaltyRewardsValueSection loyaltyRewardsValueSection) {
        String rewardsAmount = loyaltyRewardsValueSection != null ? loyaltyRewardsValueSection.getRewardsAmount() : null;
        if (rewardsAmount == null) {
            rewardsAmount = "";
        }
        if (loyaltyRewardsValueSection == null || StringsKt.m130339n0(rewardsAmount)) {
            return null;
        }
        return rewardsAmount;
    }

    @Override // com.expedia.bookings.androidcommon.globalnav.LoyaltyOneKeyCashConfigFactory
    public LoyaltyOneKeyCashConfig getLoyaltyOneKeyCashConfig(@NotNull EnumC77319b enabledExternalFeature, WarmStartNameItem warmStartNameItem, @NotNull final Function1<Object, Unit> onAction) {
        LoyaltyViewRewardsLinkSection.ContainerLink containerLink;
        EgdsInlineLink egdsInlineLink;
        EgdsInlineLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary;
        LoyaltyAccountSummaryQuery.Badge badge;
        LoyaltyAccountBadge loyaltyAccountBadge;
        LoyaltyAccountBadge.Tier tier;
        LoyaltyViewRewardsLinkSection.ContainerLink containerLink2;
        EgdsInlineLink egdsInlineLink2;
        EgdsInlineLink.LinkAction linkAction2;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary2;
        LoyaltyAccountSummaryQuery.ViewRewardsLinkSection viewRewardsLinkSection;
        LoyaltyAccountSummaryQuery.LoyaltyAccountSummary loyaltyAccountSummary3;
        LoyaltyAccountSummaryQuery.AvailableValueSection availableValueSection;
        Intrinsics.checkNotNullParameter(enabledExternalFeature, "enabledExternalFeature");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        ClientSideAnalytics clientSideAnalytics = null;
        String loyaltySubTitle = getLoyaltySubTitle((warmStartNameItem == null || (loyaltyAccountSummary3 = warmStartNameItem.getLoyaltyAccountSummary()) == null || (availableValueSection = loyaltyAccountSummary3.getAvailableValueSection()) == null) ? null : availableValueSection.getLoyaltyRewardsValueSection());
        LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection = (warmStartNameItem == null || (loyaltyAccountSummary2 = warmStartNameItem.getLoyaltyAccountSummary()) == null || (viewRewardsLinkSection = loyaltyAccountSummary2.getViewRewardsLinkSection()) == null) ? null : viewRewardsLinkSection.getLoyaltyViewRewardsLinkSection();
        if (enabledExternalFeature != EnumC77319b.f314165d) {
            return null;
        }
        String value = (loyaltyViewRewardsLinkSection == null || (containerLink2 = loyaltyViewRewardsLinkSection.getContainerLink()) == null || (egdsInlineLink2 = containerLink2.getEgdsInlineLink()) == null || (linkAction2 = egdsInlineLink2.getLinkAction()) == null || (uiLinkAction2 = linkAction2.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        EgdsStandardBadge egdsStandardBadge = (warmStartNameItem == null || (loyaltyAccountSummary = warmStartNameItem.getLoyaltyAccountSummary()) == null || (badge = loyaltyAccountSummary.getBadge()) == null || (loyaltyAccountBadge = badge.getLoyaltyAccountBadge()) == null || (tier = loyaltyAccountBadge.getTier()) == null) ? null : tier.getEgdsStandardBadge();
        if (loyaltyViewRewardsLinkSection != null && (containerLink = loyaltyViewRewardsLinkSection.getContainerLink()) != null && (egdsInlineLink = containerLink.getEgdsInlineLink()) != null && (linkAction = egdsInlineLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new LoyaltyOneKeyCashConfig(loyaltySubTitle, value, egdsStandardBadge, clientSideAnalytics, new Function2() { // from class: com.expedia.bookings.androidcommon.globalnav.g
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LoyaltyOneKeyCashConfigFactoryImpl.getLoyaltyOneKeyCashConfig$lambda$0(this.f47677d, onAction, (String) obj, (ClientSideAnalytics) obj2);
            }
        });
    }
}
