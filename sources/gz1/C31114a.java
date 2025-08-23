package gz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ez1.DestinationContent;
import ez1.DestinationWishList;
import ez1.InfoWishListHeading;
import ez1.MenuItemContent;
import ez1.PersonalWishlist;
import ez1.PersonalWishlistAction;
import ez1.PersonalWishlistLink;
import ez1.UserActionItem;
import ez1.UserCardAction;
import ez1.WishListButton;
import ez1.WishListCards;
import ez1.WishlistBadge;
import ez1.WishlistContent;
import ez1.WishlistHeadingContent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p183dn.CardFragment;
import p183dn.ContentFragment;
import p183dn.DestinationCardUserActionFragment;
import p183dn.DestinationMenuItemFragment;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.DestinationUserActionFragment;
import p183dn.DestinationWishListResponse;
import p183dn.HeadingFragment;
import p183dn.MediaFragment;

/* compiled from: DestinationWishlistExtensions.kt */
@Metadata(m122959d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013*\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u0004\u0018\u00010\u001f*\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b \u0010!\u001a\u0017\u0010#\u001a\u0004\u0018\u00010\"*\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u0004\u0018\u00010\u0010*\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b%\u0010&\u001a\u0017\u0010)\u001a\u0004\u0018\u00010(*\u0004\u0018\u00010'H\u0000¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010,\u001a\u0004\u0018\u00010+*\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0017\u00100\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010.H\u0002¢\u0006\u0004\b0\u00101\u001a\u001d\u00104\u001a\n\u0012\u0004\u0012\u000203\u0018\u00010\u0013*\u0004\u0018\u000102H\u0002¢\u0006\u0004\b4\u00105\u001a\u0017\u00108\u001a\u0004\u0018\u000107*\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109¨\u0006:"}, m122960d2 = {"Ldn/v4;", "Lez1/b;", "h", "(Ldn/v4;)Lez1/b;", "Ldn/t6;", "Lez1/o;", "p", "(Ldn/t6;)Lez1/o;", "Ldn/p0;", "Lez1/m;", "n", "(Ldn/p0;)Lez1/m;", "Ldn/p0$d;", "Lez1/a;", "i", "(Ldn/p0$d;)Lez1/a;", "Lez1/j;", "e", "(Ldn/p0$d;)Lez1/j;", "", "Lez1/k;", "o", "(Ldn/p0$d;)Ljava/util/List;", "Ldn/t6$j;", "Lez1/c;", "j", "(Ldn/t6$j;)Lez1/c;", "Ldn/t6$k;", "Lez1/e;", "k", "(Ldn/t6$k;)Lez1/e;", "Lez1/g;", "l", "(Ldn/t6$k;)Lez1/g;", "Lez1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldn/t6$k;)Lez1/f;", PhoneLaunchActivity.TAG, "(Ldn/t6$j;)Lez1/j;", "Lke/l;", "Ldn/k2;", "g", "(Lke/l;)Ldn/k2;", "Lez1/l;", "b", "(Ldn/t6$j;)Lez1/l;", "Ldn/g0$g;", "Lez1/i;", "m", "(Ldn/g0$g;)Lez1/i;", "Ldn/l1;", "Lez1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldn/l1;)Ljava/util/List;", "Ldn/s4$a;", "Lez1/d;", "d", "(Ldn/s4$a;)Lez1/d;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gz1.a */
/* loaded from: classes18.dex */
public final class C31114a {
    /* renamed from: a */
    public static final PersonalWishlistAction m92766a(HeadingFragment.OnPersonalWishlistHeading onPersonalWishlistHeading) {
        HeadingFragment.Link link;
        HeadingFragment.Action1 action;
        if (onPersonalWishlistHeading == null || (link = onPersonalWishlistHeading.getLink()) == null || (action = link.getAction()) == null) {
            return null;
        }
        String accessibility = action.getAccessibility();
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM92772g = m92772g(action.getAnalytics().getClientSideAnalytics());
        HeadingFragment.OnHttpURI onHttpURI = action.getResource().getOnHttpURI();
        return new PersonalWishlistAction(accessibility, destinationRecommendationAnalyticsM92772g, onHttpURI != null ? onHttpURI.getValue() : null);
    }

    /* renamed from: b */
    public static final WishlistBadge m92767b(HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading) {
        HeadingFragment.Badge badge;
        if (onInfoWishlistHeading == null || (badge = onInfoWishlistHeading.getBadge()) == null) {
            return null;
        }
        String accessibility = badge.getAccessibility();
        HeadingFragment.OnEGDSStandardBadge onEGDSStandardBadge = badge.getOnEGDSStandardBadge();
        return new WishlistBadge(accessibility, onEGDSStandardBadge != null ? onEGDSStandardBadge.getText() : null);
    }

    /* renamed from: c */
    public static final List<UserActionItem> m92768c(DestinationCardUserActionFragment destinationCardUserActionFragment) {
        List<DestinationCardUserActionFragment.UserActionItem> listM66135c;
        if (destinationCardUserActionFragment == null || (listM66135c = destinationCardUserActionFragment.m66135c()) == null) {
            return null;
        }
        List<DestinationCardUserActionFragment.UserActionItem> list = listM66135c;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new UserActionItem(null, m92769d(((DestinationCardUserActionFragment.UserActionItem) it.next()).getDestinationUserActionFragment().getMenuItem())));
        }
        return arrayList;
    }

    /* renamed from: d */
    public static final MenuItemContent m92769d(DestinationUserActionFragment.MenuItem menuItem) {
        DestinationMenuItemFragment destinationMenuItemFragment;
        if (menuItem == null || (destinationMenuItemFragment = menuItem.getDestinationMenuItemFragment()) == null) {
            return null;
        }
        return new MenuItemContent(m92772g(destinationMenuItemFragment.getAnalytics().getClientSideAnalytics()), destinationMenuItemFragment.getIcon().getIcon().getToken(), destinationMenuItemFragment.getTitle());
    }

    /* renamed from: e */
    public static final WishListButton m92770e(ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent) {
        ContentFragment.SeeAllButton seeAllButton;
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        ClientSideAnalytics clientSideAnalytics = null;
        if (onDestinationWishlistContent == null || (seeAllButton = onDestinationWishlistContent.getSeeAllButton()) == null || (onUIPrimaryButton = seeAllButton.getOnUIPrimaryButton()) == null) {
            return null;
        }
        String accessibility = onUIPrimaryButton.getAccessibility();
        ContentFragment.Analytics analytics2 = onUIPrimaryButton.getAnalytics();
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM92772g = m92772g(analytics2 != null ? analytics2.getClientSideAnalytics() : null);
        String primary = onUIPrimaryButton.getPrimary();
        ContentFragment.Action action = onUIPrimaryButton.getAction();
        String value = (action == null || (uiLinkAction2 = action.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        ContentFragment.Action action2 = onUIPrimaryButton.getAction();
        if (action2 != null && (uiLinkAction = action2.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new WishListButton(accessibility, destinationRecommendationAnalyticsM92772g, primary, value, m92772g(clientSideAnalytics));
    }

    /* renamed from: f */
    public static final WishListButton m92771f(HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading) {
        HeadingFragment.Button button;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        String value = null;
        if (onInfoWishlistHeading == null || (button = onInfoWishlistHeading.getButton()) == null) {
            return null;
        }
        String accessibility = button.getAccessibility();
        HeadingFragment.Analytics analytics = button.getAnalytics();
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM92772g = m92772g(analytics != null ? analytics.getClientSideAnalytics() : null);
        HeadingFragment.OnUIPrimaryButton onUIPrimaryButton = button.getOnUIPrimaryButton();
        String primary = onUIPrimaryButton != null ? onUIPrimaryButton.getPrimary() : null;
        HeadingFragment.Action action = button.getAction();
        if (action != null && (uiLinkAction = action.getUiLinkAction()) != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null) {
            value = uri.getValue();
        }
        return new WishListButton(accessibility, destinationRecommendationAnalyticsM92772g, primary, value, null);
    }

    /* renamed from: g */
    public static final DestinationRecommendationAnalytics m92772g(ClientSideAnalytics clientSideAnalytics) {
        if (clientSideAnalytics != null) {
            return new DestinationRecommendationAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), clientSideAnalytics.getEventType(), C41063f.m123527n());
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public static final DestinationWishList m92773h(@NotNull DestinationWishListResponse destinationWishListResponse) {
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        return new DestinationWishList(m92772g(destinationWishListResponse.getAnalytics().getClientSideAnalytics()), m92781p(destinationWishListResponse.getHeading().getHeadingFragment()), m92779n(destinationWishListResponse.getContent().getContentFragment()));
    }

    /* renamed from: i */
    public static final DestinationContent m92774i(ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent) {
        if (onDestinationWishlistContent != null) {
            return new DestinationContent(m92770e(onDestinationWishlistContent), m92780o(onDestinationWishlistContent));
        }
        return null;
    }

    /* renamed from: j */
    public static final InfoWishListHeading m92775j(HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading) {
        if (onInfoWishlistHeading != null) {
            return new InfoWishListHeading(onInfoWishlistHeading.getAccessibility(), onInfoWishlistHeading.getTitle(), onInfoWishlistHeading.getSubtitle(), m92771f(onInfoWishlistHeading), m92767b(onInfoWishlistHeading));
        }
        return null;
    }

    /* renamed from: k */
    public static final PersonalWishlist m92776k(HeadingFragment.OnPersonalWishlistHeading onPersonalWishlistHeading) {
        if (onPersonalWishlistHeading != null) {
            return new PersonalWishlist(onPersonalWishlistHeading.getTitle(), onPersonalWishlistHeading.getSubtitle(), onPersonalWishlistHeading.getAccessibility(), m92777l(onPersonalWishlistHeading));
        }
        return null;
    }

    /* renamed from: l */
    public static final PersonalWishlistLink m92777l(HeadingFragment.OnPersonalWishlistHeading onPersonalWishlistHeading) {
        HeadingFragment.Link link;
        if (onPersonalWishlistHeading == null || (link = onPersonalWishlistHeading.getLink()) == null) {
            return null;
        }
        return new PersonalWishlistLink(link.getText(), m92766a(onPersonalWishlistHeading));
    }

    /* renamed from: m */
    public static final UserCardAction m92778m(CardFragment.UserAction userAction) {
        DestinationCardUserActionFragment destinationCardUserActionFragment;
        if (userAction == null || (destinationCardUserActionFragment = userAction.getDestinationCardUserActionFragment()) == null) {
            return null;
        }
        return new UserCardAction(m92772g(destinationCardUserActionFragment.getAnalytics().getClientSideAnalytics()), destinationCardUserActionFragment.getIcon().getIcon().getToken(), m92768c(destinationCardUserActionFragment));
    }

    /* renamed from: n */
    public static final WishlistContent m92779n(ContentFragment contentFragment) {
        ContentFragment.OnImage onImage = contentFragment.getOnImage();
        String url = onImage != null ? onImage.getUrl() : null;
        ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent = contentFragment.getOnDestinationWishlistContent();
        return new WishlistContent(url, onDestinationWishlistContent != null ? m92774i(onDestinationWishlistContent) : null);
    }

    /* renamed from: o */
    public static final List<WishListCards> m92780o(ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent) {
        List<ContentFragment.Card> listM66301a;
        MediaFragment.Image image;
        ArrayList arrayList = null;
        if (onDestinationWishlistContent != null && (listM66301a = onDestinationWishlistContent.m66301a()) != null) {
            List<ContentFragment.Card> list = listM66301a;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            for (ContentFragment.Card card : list) {
                DestinationRecommendationAnalytics destinationRecommendationAnalyticsM92772g = m92772g(card.getCardFragment().getAnalytics().getClientSideAnalytics());
                CardFragment.Heading heading = card.getCardFragment().getHeading();
                String title = heading != null ? heading.getTitle() : null;
                CardFragment.Heading heading2 = card.getCardFragment().getHeading();
                String subTitle = heading2 != null ? heading2.getSubTitle() : null;
                CardFragment.Heading heading3 = card.getCardFragment().getHeading();
                String superTitle = heading3 != null ? heading3.getSuperTitle() : null;
                MediaFragment.OnDestinationRecommendationCardImage onDestinationRecommendationCardImage = card.getCardFragment().getMedia().getMediaFragment().getOnDestinationRecommendationCardImage();
                String url = (onDestinationRecommendationCardImage == null || (image = onDestinationRecommendationCardImage.getImage()) == null) ? null : image.getUrl();
                String value = card.getCardFragment().getAction().getResource().getValue();
                DestinationRecommendationAnalytics destinationRecommendationAnalyticsM92772g2 = m92772g(card.getCardFragment().getAction().getAnalytics().getClientSideAnalytics());
                String strE1 = StringsKt.m130322e1(card.getCardFragment().getAction().getResource().getValue(), "=", null, 2, null);
                CardFragment.UserAction userAction = card.getCardFragment().getUserAction();
                arrayList2.add(new WishListCards(destinationRecommendationAnalyticsM92772g, title, subTitle, superTitle, url, value, destinationRecommendationAnalyticsM92772g2, strE1, userAction != null ? m92778m(userAction) : null));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: p */
    public static final WishlistHeadingContent m92781p(HeadingFragment headingFragment) {
        return new WishlistHeadingContent(m92775j(headingFragment.getOnInfoWishlistHeading()), m92776k(headingFragment.getOnPersonalWishlistHeading()));
    }
}
