package ej1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fj1.ActivityAssortedCard;
import fj1.ActivityCard;
import fj1.ActivityListGroup;
import fj1.ActivityListTile;
import fj1.ActivityMessageCard;
import fj1.ActivitySearchResult;
import fj1.ActivitySearchSummary;
import fj1.Duration;
import fj1.LeadTicketPrice;
import fj1.ReviewSummary;
import ge.EgdsBadge;
import ge.EgdsHeading;
import ge.EgdsIconText;
import ge.EgdsPriceLockup;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh1.LXBadgeRating;
import ke.Image;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.EnumC50810u1;
import p707wk.ActivityAssortedTile;
import p707wk.ActivityMessageTile;
import p707wk.ActivityTile;
import r72.InterfaceC63813b;
import s30.TripsSaveItem;
import sk.ActivityNewSearchResultsQuery;

/* compiled from: LXSearchResultMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\u0003*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010\"\u001a\u00020!*\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010&\u001a\u00020%*\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\u0004\u0018\u00010(*\u00020$H\u0002¢\u0006\u0004\b)\u0010*J\u0013\u0010-\u001a\u00020,*\u00020+H\u0002¢\u0006\u0004\b-\u0010.J\u0013\u00101\u001a\u000200*\u00020/H\u0002¢\u0006\u0004\b1\u00102¨\u00063"}, m122960d2 = {"Lej1/a;", "Lr72/b;", "Lsk/d$g;", "Lfj1/f;", "<init>", "()V", "remote", "l", "(Lsk/d$g;)Lfj1/f;", "Lsk/d$c;", "m", "(Lsk/d$c;)Lfj1/f;", "Lsk/d$b;", "Lfj1/c;", "e", "(Lsk/d$b;)Lfj1/c;", "Lsk/d$d;", "Lfj1/d;", PhoneLaunchActivity.TAG, "(Lsk/d$d;)Lfj1/d;", "Lwk/s4;", "Lfj1/e;", "g", "(Lwk/s4;)Lfj1/e;", "Lwk/p;", "Lfj1/a;", "b", "(Lwk/p;)Lfj1/a;", "Lwk/p8;", "Lfj1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwk/p8;)Lfj1/b;", "Lwk/p8$a;", "Lfj1/h;", "d", "(Lwk/p8$a;)Lfj1/h;", "Lwk/p8$p;", "Lfj1/m;", "k", "(Lwk/p8$p;)Lfj1/m;", "Ljh1/d;", "i", "(Lwk/p8$p;)Ljh1/d;", "Lwk/p8$k;", "Lfj1/l;", "j", "(Lwk/p8$k;)Lfj1/l;", "Lsk/d$h;", "Lfj1/g;", "h", "(Lsk/d$h;)Lfj1/g;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ej1.a */
/* loaded from: classes18.dex */
public final class C24952a implements InterfaceC63813b<ActivityNewSearchResultsQuery.Data, ActivitySearchResult> {
    /* renamed from: b */
    public final ActivityAssortedCard m74092b(ActivityAssortedTile activityAssortedTile) {
        ActivityAssortedTile.ClickAction clickAction;
        ActivityAssortedTile.SortDisclaimer sortDisclaimer = activityAssortedTile.getSortDisclaimer();
        ActivityAssortedTile.OnActivityLinkClickAction onActivityLinkClickAction = null;
        String text = sortDisclaimer != null ? sortDisclaimer.getText() : null;
        ActivityAssortedTile.SortDisclaimer sortDisclaimer2 = activityAssortedTile.getSortDisclaimer();
        if (sortDisclaimer2 != null && (clickAction = sortDisclaimer2.getClickAction()) != null) {
            onActivityLinkClickAction = clickAction.getOnActivityLinkClickAction();
        }
        return new ActivityAssortedCard(text, onActivityLinkClickAction);
    }

    /* renamed from: c */
    public final ActivityCard m74093c(ActivityTile activityTile) {
        ActivityTile.FeaturedMedia featuredMedia;
        String id4 = activityTile.getId();
        EgdsHeading egdsHeading = activityTile.getPrimary().getEgdsHeading();
        ActivityTile.ActivityDuration activityDuration = activityTile.getActivityDuration();
        Image image = null;
        Duration durationM74094d = activityDuration != null ? m74094d(activityDuration) : null;
        ActivityTile.ReviewSummary reviewSummary = activityTile.getReviewSummary();
        ReviewSummary reviewSummaryM74101k = reviewSummary != null ? m74101k(reviewSummary) : null;
        LeadTicketPrice leadTicketPriceM74100j = m74100j(activityTile.getLeadTicketPrice());
        ActivityTile.SaveItem saveItem = activityTile.getSaveItem();
        TripsSaveItem tripsSaveItem = saveItem != null ? saveItem.getTripsSaveItem() : null;
        ActivityTile.Features features = activityTile.getFeatures();
        ActivityTile.Gallery gallery = activityTile.getGallery();
        if (gallery != null && (featuredMedia = gallery.getFeaturedMedia()) != null) {
            image = featuredMedia.getImage();
        }
        return new ActivityCard(id4, egdsHeading, image, activityTile.getCardBadges(), durationM74094d, reviewSummaryM74101k, leadTicketPriceM74100j, tripsSaveItem, features);
    }

    /* renamed from: d */
    public final Duration m74094d(ActivityTile.ActivityDuration activityDuration) {
        EgdsIconText.Icon icon;
        Icon icon2;
        EgdsIconText egdsIconText = activityDuration.getEgdsIconText();
        String token = null;
        String text = egdsIconText != null ? egdsIconText.getText() : null;
        if (text == null) {
            text = "";
        }
        EgdsIconText egdsIconText2 = activityDuration.getEgdsIconText();
        if (egdsIconText2 != null && (icon = egdsIconText2.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
            token = icon2.getToken();
        }
        return new Duration(text, token != null ? token : "");
    }

    /* renamed from: e */
    public final ActivityListGroup m74095e(ActivityNewSearchResultsQuery.ActivityGroup activityGroup) {
        EnumC50810u1 viewType = activityGroup.getViewType();
        List<ActivityNewSearchResultsQuery.ActivityTile> listM215379a = activityGroup.m215379a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM215379a, 10));
        Iterator<T> it = listM215379a.iterator();
        while (it.hasNext()) {
            arrayList.add(m74096f((ActivityNewSearchResultsQuery.ActivityTile) it.next()));
        }
        return new ActivityListGroup(viewType, arrayList);
    }

    /* renamed from: f */
    public final ActivityListTile m74096f(ActivityNewSearchResultsQuery.ActivityTile activityTile) {
        ActivityMessageTile activityMessageTile = activityTile.getActivityMessageTile();
        ActivityMessageCard activityMessageCardM74097g = activityMessageTile != null ? m74097g(activityMessageTile) : null;
        ActivityAssortedTile activityAssortedTile = activityTile.getActivityAssortedTile();
        ActivityAssortedCard activityAssortedCardM74092b = activityAssortedTile != null ? m74092b(activityAssortedTile) : null;
        ActivityTile activityTile2 = activityTile.getActivityTile();
        return new ActivityListTile(activityMessageCardM74097g, activityAssortedCardM74092b, activityTile2 != null ? m74093c(activityTile2) : null, null, 8, null);
    }

    /* renamed from: g */
    public final ActivityMessageCard m74097g(ActivityMessageTile activityMessageTile) {
        return new ActivityMessageCard(activityMessageTile.getIcon(), activityMessageTile.getMark(), activityMessageTile.getTitle(), activityMessageTile.getSubtitle(), activityMessageTile.getAction());
    }

    /* renamed from: h */
    public final ActivitySearchSummary m74098h(ActivityNewSearchResultsQuery.SearchSummary searchSummary) {
        return new ActivitySearchSummary(searchSummary.getActivitySize(), searchSummary.getAboveTheFold());
    }

    /* renamed from: i */
    public final LXBadgeRating m74099i(ActivityTile.ReviewSummary reviewSummary) {
        EgdsBadge egdsBadge;
        EgdsStandardBadge egdsStandardBadge;
        EgdsBadge egdsBadge2;
        ActivityTile.ReviewRatingBadge reviewRatingBadge = reviewSummary.getReviewRatingBadge();
        String accessibility = null;
        EgdsStandardBadge egdsStandardBadge2 = (reviewRatingBadge == null || (egdsBadge2 = reviewRatingBadge.getEgdsBadge()) == null) ? null : egdsBadge2.getEgdsStandardBadge();
        ActivityTile.ReviewSuperlative reviewSuperlative = reviewSummary.getReviewSuperlative();
        EgdsStylizedText egdsStylizedText = reviewSuperlative != null ? reviewSuperlative.getEgdsStylizedText() : null;
        String reviewCountMessage = reviewSummary.getReviewCountMessage();
        ActivityTile.ReviewRatingBadge reviewRatingBadge2 = reviewSummary.getReviewRatingBadge();
        if (reviewRatingBadge2 != null && (egdsBadge = reviewRatingBadge2.getEgdsBadge()) != null && (egdsStandardBadge = egdsBadge.getEgdsStandardBadge()) != null) {
            accessibility = egdsStandardBadge.getAccessibility();
        }
        return new LXBadgeRating(egdsStandardBadge2, egdsStylizedText, reviewCountMessage, null, null, accessibility, 24, null);
    }

    /* renamed from: j */
    public final LeadTicketPrice m74100j(ActivityTile.LeadTicketPrice leadTicketPrice) {
        ActivityTile.PriceLockup priceLockup = leadTicketPrice.getPriceLockup();
        EgdsPriceLockup egdsPriceLockup = priceLockup != null ? priceLockup.getEgdsPriceLockup() : null;
        ActivityTile.Disclaimer1 disclaimer = leadTicketPrice.getDisclaimer();
        return new LeadTicketPrice(egdsPriceLockup, disclaimer != null ? disclaimer.getActivityDisclaimerDialogObject() : null);
    }

    /* renamed from: k */
    public final ReviewSummary m74101k(ActivityTile.ReviewSummary reviewSummary) {
        ArrayList arrayList;
        String reviewCountMessage = reviewSummary.getReviewCountMessage();
        List<ActivityTile.AverageScorePhrasePart> listM251736b = reviewSummary.m251736b();
        if (listM251736b != null) {
            List<ActivityTile.AverageScorePhrasePart> list = listM251736b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((ActivityTile.AverageScorePhrasePart) it.next()).getEgdsStylizedText());
            }
        } else {
            arrayList = null;
        }
        ActivityTile.Disclaimer disclaimer = reviewSummary.getDisclaimer();
        return new ReviewSummary(reviewCountMessage, arrayList, disclaimer != null ? disclaimer.getActivityDisclaimerDialogObject() : null, m74099i(reviewSummary));
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public ActivitySearchResult mo28671a(ActivityNewSearchResultsQuery.Data remote) {
        ActivityNewSearchResultsQuery.ActivitySearch activitySearch;
        if (remote == null || (activitySearch = remote.getActivitySearch()) == null) {
            return null;
        }
        return m74103m(activitySearch);
    }

    /* renamed from: m */
    public final ActivitySearchResult m74103m(ActivityNewSearchResultsQuery.ActivitySearch activitySearch) {
        List<ActivityNewSearchResultsQuery.ActivityGroup> listM215381a = activitySearch.m215381a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM215381a, 10));
        Iterator<T> it = listM215381a.iterator();
        while (it.hasNext()) {
            arrayList.add(m74095e((ActivityNewSearchResultsQuery.ActivityGroup) it.next()));
        }
        return new ActivitySearchResult(arrayList, m74098h(activitySearch.getSearchSummary()));
    }
}
