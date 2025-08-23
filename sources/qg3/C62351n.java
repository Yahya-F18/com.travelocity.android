package qg3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ez1.DestinationContent;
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

/* compiled from: WishlistUtil.kt */
@Metadata(m122959d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0010\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0010\u0010\u0003\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0011\u0010\u0006\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\u0012\u0010\t\u001a\u0015\u0010\u0014\u001a\u00020\u0001*\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001d\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u0017*\u0004\u0018\u00010\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c*\u0004\u0018\u00010\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u001fH\u0000¢\u0006\u0004\b \u0010!\u001a\u0017\u0010$\u001a\u0004\u0018\u00010#*\u0004\u0018\u00010\"H\u0000¢\u0006\u0004\b$\u0010%\u001a!\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u0017*\n\u0012\u0004\u0012\u00020&\u0018\u00010\u0017H\u0000¢\u0006\u0004\b(\u0010)\u001a\u0015\u0010,\u001a\u0004\u0018\u00010+*\u00020*H\u0000¢\u0006\u0004\b,\u0010-\u001a\u0017\u00100\u001a\u0004\u0018\u00010/*\u0004\u0018\u00010.H\u0000¢\u0006\u0004\b0\u00101\u001a\u0017\u00104\u001a\u0004\u0018\u000103*\u0004\u0018\u000102H\u0000¢\u0006\u0004\b4\u00105\u001a\u0015\u00107\u001a\u00020\u0004*\u0004\u0018\u000106H\u0000¢\u0006\u0004\b7\u00108\u001a\u0017\u00109\u001a\u0004\u0018\u00010+*\u0004\u0018\u00010\rH\u0000¢\u0006\u0004\b9\u0010:\u001a\u0015\u0010;\u001a\u00020\u0001*\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b;\u0010\u0015\u001a\u0017\u0010>\u001a\u0004\u0018\u00010=*\u0004\u0018\u00010<H\u0000¢\u0006\u0004\b>\u0010?¨\u0006@"}, m122960d2 = {"Ldn/v4;", "Lez1/o;", "d", "(Ldn/v4;)Lez1/o;", "Lez1/m;", "b", "(Ldn/v4;)Lez1/m;", "Ldn/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldn/v4;)Ldn/k2;", "Ldn/t6$k;", "g", "(Ldn/v4;)Ldn/t6$k;", "Ldn/t6$j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ldn/v4;)Ldn/t6$j;", "h", PhoneLaunchActivity.TAG, "e", "Ldn/v4$c;", "t", "(Ldn/v4$c;)Lez1/o;", "Ldn/l1;", "", "Lez1/h;", "i", "(Ldn/l1;)Ljava/util/List;", "Ldn/s4$a;", "Lez1/d;", "j", "(Ldn/s4$a;)Lez1/d;", "Lke/l;", "p", "(Lke/l;)Ldn/k2;", "Ldn/g0$g;", "Lez1/i;", "r", "(Ldn/g0$g;)Lez1/i;", "Ldn/p0$c;", "Lez1/k;", "n", "(Ljava/util/List;)Ljava/util/List;", "Ldn/p0$g;", "Lez1/j;", "l", "(Ldn/p0$g;)Lez1/j;", "Ldn/p0$d;", "Lez1/a;", "o", "(Ldn/p0$d;)Lez1/a;", "Ldn/t6$a;", "Lez1/f;", "m", "(Ldn/t6$a;)Lez1/f;", "Ldn/v4$b;", "s", "(Ldn/v4$b;)Lez1/m;", "k", "(Ldn/t6$j;)Lez1/j;", "u", "Ldn/t6$g;", "Lez1/g;", "q", "(Ldn/t6$g;)Lez1/g;", "discover_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qg3.n */
/* loaded from: classes6.dex */
public final class C62351n {
    /* renamed from: a */
    public static final DestinationRecommendationAnalytics m194298a(@NotNull DestinationWishListResponse destinationWishListResponse) {
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        return m194313p(destinationWishListResponse.getAnalytics().getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: b */
    public static final WishlistContent m194299b(@NotNull DestinationWishListResponse destinationWishListResponse) {
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        return m194316s(destinationWishListResponse.getContent());
    }

    /* renamed from: c */
    public static final HeadingFragment.OnInfoWishlistHeading m194300c(@NotNull DestinationWishListResponse destinationWishListResponse) {
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        return destinationWishListResponse.getHeading().getHeadingFragment().getOnInfoWishlistHeading();
    }

    @NotNull
    /* renamed from: d */
    public static final WishlistHeadingContent m194301d(@NotNull DestinationWishListResponse destinationWishListResponse) {
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        return m194317t(destinationWishListResponse.getHeading());
    }

    /* renamed from: e */
    public static final DestinationRecommendationAnalytics m194302e(@NotNull DestinationWishListResponse destinationWishListResponse) {
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        return m194313p(destinationWishListResponse.getAnalytics().getClientSideAnalytics());
    }

    @NotNull
    /* renamed from: f */
    public static final WishlistContent m194303f(@NotNull DestinationWishListResponse destinationWishListResponse) {
        ContentFragment.SeeAllButton seeAllButton;
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton;
        ContentFragment.Action action;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ContentFragment.SeeAllButton seeAllButton2;
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton2;
        ContentFragment.Action action2;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        ContentFragment.SeeAllButton seeAllButton3;
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton3;
        ContentFragment.SeeAllButton seeAllButton4;
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton4;
        ContentFragment.Analytics analytics2;
        ContentFragment.SeeAllButton seeAllButton5;
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton5;
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        ContentFragment.OnImage onImage = destinationWishListResponse.getContent().getContentFragment().getOnImage();
        String url = onImage != null ? onImage.getUrl() : null;
        ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent = destinationWishListResponse.getContent().getContentFragment().getOnDestinationWishlistContent();
        String accessibility = (onDestinationWishlistContent == null || (seeAllButton5 = onDestinationWishlistContent.getSeeAllButton()) == null || (onUIPrimaryButton5 = seeAllButton5.getOnUIPrimaryButton()) == null) ? null : onUIPrimaryButton5.getAccessibility();
        ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent2 = destinationWishListResponse.getContent().getContentFragment().getOnDestinationWishlistContent();
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM194313p = m194313p((onDestinationWishlistContent2 == null || (seeAllButton4 = onDestinationWishlistContent2.getSeeAllButton()) == null || (onUIPrimaryButton4 = seeAllButton4.getOnUIPrimaryButton()) == null || (analytics2 = onUIPrimaryButton4.getAnalytics()) == null) ? null : analytics2.getClientSideAnalytics());
        ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent3 = destinationWishListResponse.getContent().getContentFragment().getOnDestinationWishlistContent();
        String primary = (onDestinationWishlistContent3 == null || (seeAllButton3 = onDestinationWishlistContent3.getSeeAllButton()) == null || (onUIPrimaryButton3 = seeAllButton3.getOnUIPrimaryButton()) == null) ? null : onUIPrimaryButton3.getPrimary();
        ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent4 = destinationWishListResponse.getContent().getContentFragment().getOnDestinationWishlistContent();
        String value = (onDestinationWishlistContent4 == null || (seeAllButton2 = onDestinationWishlistContent4.getSeeAllButton()) == null || (onUIPrimaryButton2 = seeAllButton2.getOnUIPrimaryButton()) == null || (action2 = onUIPrimaryButton2.getAction()) == null || (uiLinkAction2 = action2.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null) ? null : uri.getValue();
        ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent5 = destinationWishListResponse.getContent().getContentFragment().getOnDestinationWishlistContent();
        WishListButton wishListButton = new WishListButton(accessibility, destinationRecommendationAnalyticsM194313p, primary, value, m194313p((onDestinationWishlistContent5 == null || (seeAllButton = onDestinationWishlistContent5.getSeeAllButton()) == null || (onUIPrimaryButton = seeAllButton.getOnUIPrimaryButton()) == null || (action = onUIPrimaryButton.getAction()) == null || (uiLinkAction = action.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics()));
        ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent6 = destinationWishListResponse.getContent().getContentFragment().getOnDestinationWishlistContent();
        return new WishlistContent(url, new DestinationContent(wishListButton, m194311n(onDestinationWishlistContent6 != null ? onDestinationWishlistContent6.m66301a() : null)));
    }

    /* renamed from: g */
    public static final HeadingFragment.OnPersonalWishlistHeading m194304g(@NotNull DestinationWishListResponse destinationWishListResponse) {
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        return destinationWishListResponse.getHeading().getHeadingFragment().getOnPersonalWishlistHeading();
    }

    @NotNull
    /* renamed from: h */
    public static final WishlistHeadingContent m194305h(@NotNull DestinationWishListResponse destinationWishListResponse) {
        Intrinsics.checkNotNullParameter(destinationWishListResponse, "<this>");
        return m194318u(destinationWishListResponse.getHeading());
    }

    /* renamed from: i */
    public static final List<UserActionItem> m194306i(DestinationCardUserActionFragment destinationCardUserActionFragment) {
        List<DestinationCardUserActionFragment.UserActionItem> listM66135c;
        if (destinationCardUserActionFragment == null || (listM66135c = destinationCardUserActionFragment.m66135c()) == null) {
            return null;
        }
        List<DestinationCardUserActionFragment.UserActionItem> list = listM66135c;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new UserActionItem(null, m194307j(((DestinationCardUserActionFragment.UserActionItem) it.next()).getDestinationUserActionFragment().getMenuItem())));
        }
        return arrayList;
    }

    /* renamed from: j */
    public static final MenuItemContent m194307j(DestinationUserActionFragment.MenuItem menuItem) {
        DestinationMenuItemFragment destinationMenuItemFragment;
        if (menuItem == null || (destinationMenuItemFragment = menuItem.getDestinationMenuItemFragment()) == null) {
            return null;
        }
        return new MenuItemContent(m194313p(destinationMenuItemFragment.getAnalytics().getClientSideAnalytics()), destinationMenuItemFragment.getIcon().getIcon().getToken(), destinationMenuItemFragment.getTitle());
    }

    /* renamed from: k */
    public static final WishListButton m194308k(HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading) {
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
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM194313p = m194313p(analytics != null ? analytics.getClientSideAnalytics() : null);
        HeadingFragment.OnUIPrimaryButton onUIPrimaryButton = button.getOnUIPrimaryButton();
        String primary = onUIPrimaryButton != null ? onUIPrimaryButton.getPrimary() : null;
        HeadingFragment.Action action = button.getAction();
        if (action != null && (uiLinkAction = action.getUiLinkAction()) != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null) {
            value = uri.getValue();
        }
        return new WishListButton(accessibility, destinationRecommendationAnalyticsM194313p, primary, value, null, 16, null);
    }

    /* renamed from: l */
    public static final WishListButton m194309l(@NotNull ContentFragment.SeeAllButton seeAllButton) {
        ContentFragment.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(seeAllButton, "<this>");
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton = seeAllButton.getOnUIPrimaryButton();
        String accessibility = onUIPrimaryButton != null ? onUIPrimaryButton.getAccessibility() : null;
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton2 = seeAllButton.getOnUIPrimaryButton();
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM194313p = (onUIPrimaryButton2 == null || (analytics = onUIPrimaryButton2.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) ? null : m194313p(clientSideAnalytics);
        ContentFragment.OnUIPrimaryButton onUIPrimaryButton3 = seeAllButton.getOnUIPrimaryButton();
        return new WishListButton(accessibility, destinationRecommendationAnalyticsM194313p, onUIPrimaryButton3 != null ? onUIPrimaryButton3.getPrimary() : null, null, null, 16, null);
    }

    /* renamed from: m */
    public static final PersonalWishlistAction m194310m(HeadingFragment.Action1 action1) {
        if (action1 == null) {
            return null;
        }
        String accessibility = action1.getAccessibility();
        DestinationRecommendationAnalytics destinationRecommendationAnalyticsM194313p = m194313p(action1.getAnalytics().getClientSideAnalytics());
        HeadingFragment.OnHttpURI onHttpURI = action1.getResource().getOnHttpURI();
        return new PersonalWishlistAction(accessibility, destinationRecommendationAnalyticsM194313p, onHttpURI != null ? onHttpURI.getValue() : null);
    }

    @NotNull
    /* renamed from: n */
    public static final List<WishListCards> m194311n(List<ContentFragment.Card> list) {
        String url;
        MediaFragment.Image image;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ContentFragment.Card card : list) {
                DestinationRecommendationAnalytics destinationRecommendationAnalyticsM194313p = m194313p(card.getCardFragment().getAnalytics().getClientSideAnalytics());
                CardFragment.Heading heading = card.getCardFragment().getHeading();
                String title = heading != null ? heading.getTitle() : null;
                CardFragment.Heading heading2 = card.getCardFragment().getHeading();
                String subTitle = heading2 != null ? heading2.getSubTitle() : null;
                CardFragment.Heading heading3 = card.getCardFragment().getHeading();
                String superTitle = heading3 != null ? heading3.getSuperTitle() : null;
                MediaFragment.OnDestinationRecommendationCardImage onDestinationRecommendationCardImage = card.getCardFragment().getMedia().getMediaFragment().getOnDestinationRecommendationCardImage();
                if (onDestinationRecommendationCardImage == null || (image = onDestinationRecommendationCardImage.getImage()) == null || (url = image.getUrl()) == null) {
                    url = "";
                }
                arrayList.add(new WishListCards(destinationRecommendationAnalyticsM194313p, title, subTitle, superTitle, url, card.getCardFragment().getAction().getResource().getValue(), m194313p(card.getCardFragment().getAction().getAnalytics().getClientSideAnalytics()), StringsKt.m130322e1(card.getCardFragment().getAction().getResource().getValue(), "=", null, 2, null), m194315r(card.getCardFragment().getUserAction())));
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public static final DestinationContent m194312o(ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent) {
        if (onDestinationWishlistContent == null) {
            return null;
        }
        ContentFragment.SeeAllButton seeAllButton = onDestinationWishlistContent.getSeeAllButton();
        return new DestinationContent(seeAllButton != null ? m194309l(seeAllButton) : null, m194311n(onDestinationWishlistContent.m66301a()));
    }

    /* renamed from: p */
    public static final DestinationRecommendationAnalytics m194313p(ClientSideAnalytics clientSideAnalytics) {
        if (clientSideAnalytics != null) {
            return new DestinationRecommendationAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), clientSideAnalytics.getEventType(), C41063f.m123527n());
        }
        return null;
    }

    /* renamed from: q */
    public static final PersonalWishlistLink m194314q(HeadingFragment.Link link) {
        String text;
        if (link == null || (text = link.getText()) == null) {
            return null;
        }
        return new PersonalWishlistLink(text, m194310m(link.getAction()));
    }

    /* renamed from: r */
    public static final UserCardAction m194315r(CardFragment.UserAction userAction) {
        DestinationCardUserActionFragment destinationCardUserActionFragment;
        if (userAction == null || (destinationCardUserActionFragment = userAction.getDestinationCardUserActionFragment()) == null) {
            return null;
        }
        return new UserCardAction(m194313p(destinationCardUserActionFragment.getAnalytics().getClientSideAnalytics()), destinationCardUserActionFragment.getIcon().getIcon().getToken(), m194306i(destinationCardUserActionFragment));
    }

    @NotNull
    /* renamed from: s */
    public static final WishlistContent m194316s(DestinationWishListResponse.Content content) {
        String url;
        ContentFragment contentFragment;
        ContentFragment.OnDestinationWishlistContent onDestinationWishlistContent;
        ContentFragment contentFragment2;
        ContentFragment.OnImage onImage;
        if (content == null || (contentFragment2 = content.getContentFragment()) == null || (onImage = contentFragment2.getOnImage()) == null || (url = onImage.getUrl()) == null) {
            url = "";
        }
        return new WishlistContent(url, (content == null || (contentFragment = content.getContentFragment()) == null || (onDestinationWishlistContent = contentFragment.getOnDestinationWishlistContent()) == null) ? null : m194312o(onDestinationWishlistContent));
    }

    @NotNull
    /* renamed from: t */
    public static final WishlistHeadingContent m194317t(DestinationWishListResponse.Heading heading) {
        String accessibility;
        String title;
        HeadingFragment headingFragment;
        HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading;
        HeadingFragment.Badge badge;
        HeadingFragment.OnEGDSStandardBadge onEGDSStandardBadge;
        HeadingFragment headingFragment2;
        HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading2;
        HeadingFragment.Badge badge2;
        HeadingFragment headingFragment3;
        HeadingFragment headingFragment4;
        HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading3;
        String subtitle;
        HeadingFragment headingFragment5;
        HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading4;
        HeadingFragment headingFragment6;
        HeadingFragment.OnInfoWishlistHeading onInfoWishlistHeading5;
        String str = "";
        if (heading == null || (headingFragment6 = heading.getHeadingFragment()) == null || (onInfoWishlistHeading5 = headingFragment6.getOnInfoWishlistHeading()) == null || (accessibility = onInfoWishlistHeading5.getAccessibility()) == null) {
            accessibility = "";
        }
        if (heading == null || (headingFragment5 = heading.getHeadingFragment()) == null || (onInfoWishlistHeading4 = headingFragment5.getOnInfoWishlistHeading()) == null || (title = onInfoWishlistHeading4.getTitle()) == null) {
            title = "";
        }
        if (heading != null && (headingFragment4 = heading.getHeadingFragment()) != null && (onInfoWishlistHeading3 = headingFragment4.getOnInfoWishlistHeading()) != null && (subtitle = onInfoWishlistHeading3.getSubtitle()) != null) {
            str = subtitle;
        }
        return new WishlistHeadingContent(new InfoWishListHeading(accessibility, title, str, m194308k((heading == null || (headingFragment3 = heading.getHeadingFragment()) == null) ? null : headingFragment3.getOnInfoWishlistHeading()), new WishlistBadge((heading == null || (headingFragment2 = heading.getHeadingFragment()) == null || (onInfoWishlistHeading2 = headingFragment2.getOnInfoWishlistHeading()) == null || (badge2 = onInfoWishlistHeading2.getBadge()) == null) ? null : badge2.getAccessibility(), (heading == null || (headingFragment = heading.getHeadingFragment()) == null || (onInfoWishlistHeading = headingFragment.getOnInfoWishlistHeading()) == null || (badge = onInfoWishlistHeading.getBadge()) == null || (onEGDSStandardBadge = badge.getOnEGDSStandardBadge()) == null) ? null : onEGDSStandardBadge.getText())), null);
    }

    @NotNull
    /* renamed from: u */
    public static final WishlistHeadingContent m194318u(DestinationWishListResponse.Heading heading) {
        String title;
        HeadingFragment headingFragment;
        HeadingFragment.OnPersonalWishlistHeading onPersonalWishlistHeading;
        HeadingFragment headingFragment2;
        HeadingFragment.OnPersonalWishlistHeading onPersonalWishlistHeading2;
        HeadingFragment headingFragment3;
        HeadingFragment.OnPersonalWishlistHeading onPersonalWishlistHeading3;
        String subtitle;
        HeadingFragment headingFragment4;
        HeadingFragment.OnPersonalWishlistHeading onPersonalWishlistHeading4;
        String str = "";
        if (heading == null || (headingFragment4 = heading.getHeadingFragment()) == null || (onPersonalWishlistHeading4 = headingFragment4.getOnPersonalWishlistHeading()) == null || (title = onPersonalWishlistHeading4.getTitle()) == null) {
            title = "";
        }
        if (heading != null && (headingFragment3 = heading.getHeadingFragment()) != null && (onPersonalWishlistHeading3 = headingFragment3.getOnPersonalWishlistHeading()) != null && (subtitle = onPersonalWishlistHeading3.getSubtitle()) != null) {
            str = subtitle;
        }
        return new WishlistHeadingContent(null, new PersonalWishlist(title, str, (heading == null || (headingFragment2 = heading.getHeadingFragment()) == null || (onPersonalWishlistHeading2 = headingFragment2.getOnPersonalWishlistHeading()) == null) ? null : onPersonalWishlistHeading2.getAccessibility(), m194314q((heading == null || (headingFragment = heading.getHeadingFragment()) == null || (onPersonalWishlistHeading = headingFragment.getOnPersonalWishlistHeading()) == null) ? null : onPersonalWishlistHeading.getLink())));
    }
}
