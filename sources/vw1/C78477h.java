package vw1;

import ck.DealsShoppingNavigateToURI;
import ck.DealsShoppingProductJoinListContainer;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p474oe.DealsMessagingActionCard;
import xw1.C84267f;

/* compiled from: DealsEntryResponsMapper.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Loe/a;", "Lvw1/a;", "b", "(Loe/a;)Lvw1/a;", "", "actionId", "Lck/p$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loe/a;Ljava/lang/String;)Lck/p$a;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vw1.h */
/* loaded from: classes18.dex */
public final class C78477h {
    /* renamed from: a */
    public static final DealsShoppingProductJoinListContainer.Action m246369a(@NotNull DealsMessagingActionCard dealsMessagingActionCard, @NotNull String actionId) {
        DealsShoppingNavigateToURI dealsShoppingNavigateToURI;
        Intrinsics.checkNotNullParameter(dealsMessagingActionCard, "<this>");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        List<DealsShoppingProductJoinListContainer.Action> listM34105a = dealsMessagingActionCard.getShoppingJoinListContainer().getDealsShoppingProductJoinListContainer().m34105a();
        Object obj = null;
        if (listM34105a == null) {
            return null;
        }
        Iterator<T> it = listM34105a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DealsShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI = ((DealsShoppingProductJoinListContainer.Action) next).getOnShoppingNavigateToURI();
            if (Intrinsics.m123810e((onShoppingNavigateToURI == null || (dealsShoppingNavigateToURI = onShoppingNavigateToURI.getDealsShoppingNavigateToURI()) == null) ? null : dealsShoppingNavigateToURI.getActionId(), actionId)) {
                obj = next;
                break;
            }
        }
        return (DealsShoppingProductJoinListContainer.Action) obj;
    }

    /* renamed from: b */
    public static final DealsEntryCardData m246370b(@NotNull DealsMessagingActionCard dealsMessagingActionCard) {
        Pair<String, ClientSideAnalytics> pairM265172a;
        DealsMessagingActionCard.Action action;
        Intrinsics.checkNotNullParameter(dealsMessagingActionCard, "<this>");
        if (dealsMessagingActionCard.getContent().getHeadingSection() == null || dealsMessagingActionCard.getButton().getPrimary() == null || dealsMessagingActionCard.getContent().getGraphic() == null) {
            return null;
        }
        List<DealsMessagingActionCard.Action> listM179194b = dealsMessagingActionCard.getButton().m179194b();
        String actionId = (listM179194b == null || (action = (DealsMessagingActionCard.Action) CollectionsKt.firstOrNull(listM179194b)) == null) ? null : action.getActionId();
        if (actionId == null) {
            actionId = "";
        }
        DealsShoppingProductJoinListContainer.Action actionM246369a = m246369a(dealsMessagingActionCard, actionId);
        if (actionM246369a == null || (pairM265172a = C84267f.m265172a(actionM246369a)) == null) {
            return null;
        }
        String strM122967a = pairM265172a.m122967a();
        ClientSideAnalytics clientSideAnalyticsM122968b = pairM265172a.m122968b();
        if (strM122967a == null) {
            return null;
        }
        String text = dealsMessagingActionCard.getContent().getHeadingSection().getTitle().getText();
        String primary = dealsMessagingActionCard.getButton().getPrimary();
        UIGraphicFragment uIGraphicFragment = dealsMessagingActionCard.getContent().getGraphic().getUIGraphicFragment();
        List<DealsMessagingActionCard.DisplayAnalytic> listM179190c = dealsMessagingActionCard.m179190c();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM179190c, 10));
        Iterator<T> it = listM179190c.iterator();
        while (it.hasNext()) {
            arrayList.add(((DealsMessagingActionCard.DisplayAnalytic) it.next()).getClientSideAnalytics());
        }
        return new DealsEntryCardData(text, uIGraphicFragment, primary, strM122967a, clientSideAnalyticsM122968b, arrayList);
    }
}
