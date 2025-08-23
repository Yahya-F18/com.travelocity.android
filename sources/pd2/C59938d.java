package pd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStandardLink;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.LodgingCardFooterAction;
import p497oy.LodgingCardShoppingButton;
import p497oy.ShoppingLink;
import p497oy.ShoppingProductCardFooterSection;

/* compiled from: LodgingPropertyListingFooterActionsData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u00020\u0002*\u00020\bH\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Loy/c1;", "", "Lpd2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Loy/c1;)Ljava/util/List;", "Loy/c1$s;", "b", "(Loy/c1$s;)Ljava/util/List;", "Loy/c1$t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loy/c1$t;)Lpd2/b;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pd2.d */
/* loaded from: classes19.dex */
public final class C59938d {
    @NotNull
    /* renamed from: a */
    public static final List<InterfaceC59936b> m187296a(@NotNull LodgingCard lodgingCard) {
        Intrinsics.checkNotNullParameter(lodgingCard, "<this>");
        List<LodgingCard.FooterAction> listM183012m = lodgingCard.m183012m();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM183012m, 10));
        Iterator<T> it = listM183012m.iterator();
        while (it.hasNext()) {
            arrayList.add(m187298c((LodgingCard.FooterAction) it.next()));
        }
        return CollectionsKt.m123319V0(arrayList, m187297b(lodgingCard.getFooter()));
    }

    @NotNull
    /* renamed from: b */
    public static final List<InterfaceC59936b> m187297b(LodgingCard.Footer footer) {
        ShoppingProductCardFooterSection shoppingProductCardFooterSection;
        List<ShoppingProductCardFooterSection.Content> listM183514b;
        InterfaceC59936b shoppingLinkContent;
        ArrayList arrayList = null;
        if (footer != null && (shoppingProductCardFooterSection = footer.getShoppingProductCardFooterSection()) != null && (listM183514b = shoppingProductCardFooterSection.m183514b()) != null) {
            ArrayList<ShoppingProductCardFooterSection.Item> arrayList2 = new ArrayList();
            Iterator<T> it = listM183514b.iterator();
            while (it.hasNext()) {
                List<ShoppingProductCardFooterSection.Item> listM183515a = ((ShoppingProductCardFooterSection.Content) it.next()).m183515a();
                if (listM183515a == null) {
                    listM183515a = C41063f.m123527n();
                }
                C41068k.m123544E(arrayList2, listM183515a);
            }
            ArrayList arrayList3 = new ArrayList();
            for (ShoppingProductCardFooterSection.Item item : arrayList2) {
                EgdsStylizedText egdsStylizedText = item.getEgdsStylizedText();
                if (egdsStylizedText != null) {
                    shoppingLinkContent = new ShoppingContent(egdsStylizedText);
                } else {
                    ShoppingLink shoppingLink = item.getShoppingLink();
                    shoppingLinkContent = shoppingLink != null ? new ShoppingLinkContent(shoppingLink) : null;
                }
                if (shoppingLinkContent != null) {
                    arrayList3.add(shoppingLinkContent);
                }
            }
            arrayList = arrayList3;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC59936b m187298c(@NotNull LodgingCard.FooterAction footerAction) {
        Intrinsics.checkNotNullParameter(footerAction, "<this>");
        LodgingCardFooterAction.OnLodgingCardLinkAction onLodgingCardLinkAction = footerAction.getLodgingCardFooterAction().getOnLodgingCardLinkAction();
        if (onLodgingCardLinkAction != null) {
            EgdsStandardLink egdsStandardLink = onLodgingCardLinkAction.getLodgingCardLinkAction().getLink().getEgdsStandardLink();
            return new LodgingCardLinkAction(egdsStandardLink.getText(), new Action(egdsStandardLink.getLinkAction().getUiLinkAction().getTarget(), egdsStandardLink.getLinkAction().getUiLinkAction().getResource().getUri().getValue()));
        }
        LodgingCardFooterAction.OnShoppingButton onShoppingButton = footerAction.getLodgingCardFooterAction().getOnShoppingButton();
        if (onShoppingButton == null) {
            return new LodgingCardLinkAction(null, null, 3, null);
        }
        LodgingCardShoppingButton lodgingCardShoppingButton = onShoppingButton.getLodgingCardShoppingButton();
        return new ShoppingButton(lodgingCardShoppingButton.getAccessibility(), lodgingCardShoppingButton.getActionId(), lodgingCardShoppingButton.getButtonType(), lodgingCardShoppingButton.getDisabled(), null, lodgingCardShoppingButton.getPrimary(), 16, null);
    }
}
