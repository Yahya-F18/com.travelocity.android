package ih2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.utils.ShoppingGraphqlBatchingKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.OTCCPAGeolocationConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import ge.EgdsText;
import hh2.C32107e;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC46996bm;
import md0.bm0;
import md0.u53;
import md0.uh1;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p556qy.ReviewsListQuery;
import sy.ReviewFlag;
import sy.ReviewFlagDialog;
import sy.ReviewItem;
import sy.ReviewsList;
import sy.TravelerSortAndFilter;
import sy.WriteReviewLink;

/* compiled from: ReviewMocks.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0015\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0014\u0010\u0015\u001a3\u0010\u001a\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\rH\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u001cH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u000f\u0010 \u001a\u00020\u001fH\u0000¢\u0006\u0004\b \u0010!\u001a\u0019\u0010$\u001a\u00020#2\b\b\u0002\u0010\"\u001a\u00020\tH\u0000¢\u0006\u0004\b$\u0010%\u001a_\u0010/\u001a\u00020.2\b\b\u0002\u0010&\u001a\u00020\r2\b\b\u0002\u0010'\u001a\u00020\t2\b\b\u0002\u0010(\u001a\u00020\t2\b\b\u0002\u0010)\u001a\u00020\t2\b\b\u0002\u0010*\u001a\u00020\t2\b\b\u0002\u0010+\u001a\u00020\t2\b\b\u0002\u0010,\u001a\u00020\t2\b\b\u0002\u0010-\u001a\u00020\tH\u0000¢\u0006\u0004\b/\u00100\u001a\u001f\u00104\u001a\u0002032\u0006\u00101\u001a\u00020\r2\u0006\u00102\u001a\u00020\tH\u0002¢\u0006\u0004\b4\u00105\u001a\u0019\u00107\u001a\u00020\u00042\b\b\u0002\u00106\u001a\u00020\tH\u0000¢\u0006\u0004\b7\u0010\f\u001a\u001f\u0010:\u001a\u0002092\u0006\u0010\u0017\u001a\u00020\r2\u0006\u00108\u001a\u00020\rH\u0002¢\u0006\u0004\b:\u0010;\u001a\u0015\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0003H\u0002¢\u0006\u0004\b=\u0010\u0006\u001a\u0017\u0010@\u001a\u00020?2\u0006\u0010>\u001a\u00020\rH\u0002¢\u0006\u0004\b@\u0010A\u001a\u0019\u0010D\u001a\u00020\u00042\b\b\u0002\u0010C\u001a\u00020BH\u0000¢\u0006\u0004\bD\u0010E\u001a!\u0010F\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0018\u001a\u00020\tH\u0000¢\u0006\u0004\bF\u0010G¨\u0006H"}, m122960d2 = {"Lhh2/e;", "p", "()Lhh2/e;", "", "Lsy/jz$g;", "q", "()Ljava/util/List;", "u", "()Lsy/jz$g;", "", "isDropdownEnabled", "x", "(Z)Lsy/jz$g;", "", "type", "Lsy/jz$a;", "e", "(Ljava/lang/String;)Lsy/jz$a;", "dropdownEnabled", "Lsy/jz$e;", "h", "(Z)Ljava/util/List;", DialogElement.JSON_PROPERTY_ARIA_LABEL, PillElement.JSON_PROPERTY_LABEL, "isSelected", "optionValue", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)Lsy/jz$e;", "Lsy/h00$e;", "r", "()Lsy/h00$e;", "Lqy/u$f;", "i", "()Lqy/u$f;", "showReviewFlag", "Lsy/nu$b;", "l", "(Z)Lsy/nu$b;", "id", "showTraveledWith", "showThemes", "showPhotos", "showInteractions", "showResponses", "includeHighlightedText", "showUnverifiedDisclaimer", "Lsy/lw$a;", "n", "(Ljava/lang/String;ZZZZZZZ)Lsy/lw$a;", TextNodeElement.JSON_PROPERTY_TEXT, "plainText", "Lsy/jv$i;", "d", "(Ljava/lang/String;Z)Lsy/jv$i;", "includeIcon", "s", IconElement.JSON_PROPERTY_ICON, "Lsy/jv$w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lsy/jv$w;", "Lsy/jv$p;", "b", "token", "Lsy/jv$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lsy/jv$e;", "", "optionCount", "j", "(I)Lsy/jz$g;", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Z)Lsy/jz$e;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih2.a */
/* loaded from: classes19.dex */
public final class C34622a {
    /* renamed from: a */
    public static final ReviewItem.Icon1 m103158a(String str) {
        return new ReviewItem.Icon1("", new Icon("", "", uh1.SMALL, str, null, null, null));
    }

    /* renamed from: b */
    public static final List<ReviewItem.Photo> m103159b() {
        EnumC46996bm enumC46996bm = EnumC46996bm.f188596h;
        return C41063f.m123530q(new ReviewItem.Photo("", enumC46996bm, "example", null), new ReviewItem.Photo("", enumC46996bm, "example", null), new ReviewItem.Photo("", enumC46996bm, "example", null), new ReviewItem.Photo("", enumC46996bm, "example", null), new ReviewItem.Photo("", enumC46996bm, "example", null), new ReviewItem.Photo("", enumC46996bm, "example", null));
    }

    /* renamed from: c */
    public static final ReviewItem.Theme m103160c(String str, String str2) {
        return new ReviewItem.Theme(str, new ReviewItem.Icon("", new Icon("", "", null, str2, null, null, null)));
    }

    /* renamed from: d */
    public static final ReviewItem.InlineContent m103161d(String str, boolean z14) {
        return new ReviewItem.InlineContent("", z14 ? null : new ReviewItem.OnEGDSStylizedText(str, bm0.f188608g), z14 ? new ReviewItem.OnEGDSPlainText(str) : null);
    }

    @NotNull
    /* renamed from: e */
    public static final TravelerSortAndFilter.ClickAnalytics1 m103162e(@NotNull String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new TravelerSortAndFilter.ClickAnalytics1("", new ClientSideAnalytics("Filter dropdown clicked - " + type, "HOT.HIS.Review.Filter.Dropdown clicked", null));
    }

    @NotNull
    /* renamed from: f */
    public static final TravelerSortAndFilter.Option m103163f(@NotNull String ariaLabel, @NotNull String label, boolean z14, @NotNull String optionValue) {
        Intrinsics.checkNotNullParameter(ariaLabel, "ariaLabel");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(optionValue, "optionValue");
        return new TravelerSortAndFilter.Option(ariaLabel, label, z14, optionValue, null, new TravelerSortAndFilter.ClickAnalytics("", new ClientSideAnalytics("Option selected - " + label, "HOT.HIS.Reviews.Filter." + optionValue + ".True", null)));
    }

    /* renamed from: g */
    public static /* synthetic */ TravelerSortAndFilter.Option m103164g(String str, String str2, boolean z14, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "";
        }
        if ((i14 & 4) != 0) {
            z14 = false;
        }
        return m103163f(str, str2, z14, str3);
    }

    @NotNull
    /* renamed from: h */
    public static final List<TravelerSortAndFilter.Option> m103165h(boolean z14) {
        ArrayList arrayList = new ArrayList();
        if (z14) {
            arrayList.add(m103164g(null, "All", true, OTCCPAGeolocationConstants.ALL, 1, null));
        }
        arrayList.addAll(C41063f.m123530q(m103164g(null, "Couples", false, "couples", 1, null), m103164g(null, "Business travelers", false, "business_travelers", 1, null), m103164g(null, "Solo travelers", false, "solo_travelers", 1, null), m103164g(null, "Families", false, "families", 1, null), m103164g(null, "Families with small children", false, "Families_with_small_children", 1, null), m103164g(null, "Groups", false, "groups", 1, null), m103164g(null, "Travelers with pets", false, "travelers_with_pets", 1, null)));
        return arrayList;
    }

    @NotNull
    /* renamed from: i */
    public static final ReviewsListQuery.ReviewsExpando m103166i() {
        return new ReviewsListQuery.ReviewsExpando("See more", "See less");
    }

    @NotNull
    /* renamed from: j */
    public static final TravelerSortAndFilter.SortAndFilter m103167j(int i14) {
        List listM123530q = C41063f.m123530q(m103179v("All reviews", true), m103180w("Beds", false, 2, null), m103180w("Breakfast", false, 2, null), m103180w("Corner Suite", false, 2, null), m103180w("Dinner", false, 2, null), m103180w("Game Room", false, 2, null), m103180w("Gym", false, 2, null), m103180w("Kitchen", false, 2, null), m103180w("Pool", false, 2, null), m103180w("Location", false, 2, null), m103180w("Parking", false, 2, null), m103180w("Pet-friendly", false, 2, null), m103180w("View", false, 2, null), m103180w("Washer", false, 2, null));
        return new TravelerSortAndFilter.SortAndFilter("popularMentions", "Popular Mentions", null, listM123530q.subList(0, Math.min(i14, listM123530q.size())), new TravelerSortAndFilter.ClickAnalytics1("", new ClientSideAnalytics("popular mentions selected", "HOT.HIS.PopularMentions", vr0.f205000g)), "initiatedAnalytics", "Popular Mentions Accessibility Label", "submittedAnalytics", new TravelerSortAndFilter.ShowListOptions("See Less", "See More"));
    }

    /* renamed from: k */
    public static /* synthetic */ TravelerSortAndFilter.SortAndFilter m103168k(int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = Integer.MAX_VALUE;
        }
        return m103167j(i14);
    }

    @NotNull
    /* renamed from: l */
    public static final ReviewFlag.ReviewFlag m103169l(boolean z14) {
        return new ReviewFlag.ReviewFlag(z14 ? new ReviewFlag.ReviewFlagDialog("", new ReviewFlag.Trigger(new ReviewFlag.Icon("", new Icon("", "", uh1.MEDIUM, "icon__flag", null, null, null)), "Report"), new ReviewFlagDialog(new ReviewFlagDialog.Toolbar("Report review", null, null), new ReviewFlagDialog.Content("Your feedback helps us create a community where everyone is respected.", "If you're the property owner or manager and want to dispute this review, please use this form.", new ReviewFlagDialog.PartnerLink("Partner dispute form", "", new ReviewFlagDialog.Icon1("", new Icon("", "", null, "icon__open_in_new", null, null, null)), new ReviewFlagDialog.Link(null, new ReviewFlagDialog.Uri("https://www.directword.io/dev_survey/domain=travelerreviews.expedia.com/locale=en-us/context=partner/"))), new ReviewFlagDialog.FlagOptions("What's the problem with this review?", C41063f.m123530q(new ReviewFlagDialog.Option("Profanity", "PRF", false), new ReviewFlagDialog.Option("Inappropriate", "IU", false), new ReviewFlagDialog.Option("Discriminatory Language", "RED", false))), new ReviewFlagDialog.PrimaryUIButton("Submit", null)))) : null, new ReviewFlag.ReviewFlagToast("Thanks! We removed this review and will assess it."));
    }

    /* renamed from: m */
    public static /* synthetic */ ReviewFlag.ReviewFlag m103170m(boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return m103169l(z14);
    }

    @NotNull
    /* renamed from: n */
    public static final ReviewsList.Review m103171n(@NotNull String id4, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24) {
        Intrinsics.checkNotNullParameter(id4, "id");
        ReviewItem.ReviewScoreWithDescription reviewScoreWithDescription = new ReviewItem.ReviewScoreWithDescription("", "2/5 Poor");
        ReviewItem.ReviewAuthorAttribution reviewAuthorAttribution = new ReviewItem.ReviewAuthorAttribution("", "William, Miami Springs");
        List listM123527n = !z14 ? C41063f.m123527n() : C41062e.m123518e("Traveled with partner");
        List listM123527n2 = !z15 ? C41063f.m123527n() : C41063f.m123530q(m103160c("Liked: Some stuff", "icon__sentiment_4"), m103160c("Disliked: Some other stuff", "icon__sentiment_2"));
        List<ReviewItem.Photo> listM123527n3 = !z16 ? C41063f.m123527n() : m103159b();
        ReviewItem.ReviewFooter reviewFooter = new ReviewItem.ReviewFooter(C41062e.m123518e(new ReviewItem.Message(new ReviewItem.Text("", new EgdsText("Stayed 3 nights in Feb 2022")))));
        List listM123527n4 = !z17 ? C41063f.m123527n() : C41063f.m123530q(new ReviewItem.ReviewInteractionSection("Primary", "", u53.f202039g, m103158a("icon__thumb_up"), null), new ReviewItem.ReviewInteractionSection("Report", "", u53.f202042j, m103158a("icon__flag"), null), new ReviewItem.ReviewInteractionSection("See More", "See More of William's Review", u53.f202041i, null, null), new ReviewItem.ReviewInteractionSection("See Less", "See Less of William's Review", u53.f202040h, null, null));
        List listM123527n5 = !z18 ? C41063f.m123527n() : C41062e.m123518e(new ReviewItem.ManagementResponse(new ReviewItem.Header("Response from Elizabeth on Feb 9, 2022"), "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Ut at dictum turpis, sed facilisis quam. Etiam nibh massa, sollicitudin vitae libero ac."));
        ReviewItem.TranslationInfo translationInfo = new ReviewItem.TranslationInfo("Loading translation...", "en_US", "See original", "Translate with Google", new ReviewItem.TranslatedBy("Translated by Google"));
        String str = z24 ? "This review came from trusted partner site and has not been verified" : "";
        ReviewItem.HighlightedText highlightedText = z19 ? new ReviewItem.HighlightedText(C41063f.m123530q(m103161d("The ", true), m103161d("pool", false), m103161d(" was very clean. The water was also ", true), m103161d("hot", false), m103161d(TypeaheadConstants.DOT_VALUE, true))) : null;
        ReviewItem.ImpressionAnalytics impressionAnalytics = new ReviewItem.ImpressionAnalytics("", new ClientSideImpressionEventAnalytics("Reviews Impression Event", "HOT.HIS.ReviewsOverlay.Review.Impression.1", "Reviews Impression"));
        ReviewItem.ExitAnalytics exitAnalytics = new ReviewItem.ExitAnalytics("", new ClientSideAnalytics("HOT.HIS.reviewsPage.CloseGuestImage", "Guest Image Module Close", vr0.f205000g));
        vr0 vr0Var = vr0.f205001h;
        return new ReviewsList.Review("", new ReviewItem(id4, "Expedia", str, reviewScoreWithDescription, "reviewAnalytics", reviewAuthorAttribution, listM123527n, "Mar 8, 2022", listM123527n2, "Great location", "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Ut at dictum turpis, sed facilisis quam. Etiam nibh massa, sollicitudin vitae libero ac.Lorem ipsum dolor sit amet, consectetur adipiscing elit. Ut at dictum turpis, sed facilisis quam. Etiam nibh massa, sollicitudin vitae libero ac.", new ReviewItem.PhotoSection(exitAnalytics, new ReviewItem.IntersectionAnalytics("", new ClientSideAnalytics("Guest Seeing the Image", "HOT.HIS.ReviewsOverlay.GuestImage.Impression", vr0Var)), null, new ReviewItem.NavClickAnalytics("", new ClientSideAnalytics("Traveller interacts with guest image arrow buttons", "HOT.HIS", vr0Var))), listM123527n3, reviewFooter, listM123527n4, listM123527n5, translationInfo, highlightedText, impressionAnalytics));
    }

    /* renamed from: o */
    public static /* synthetic */ ReviewsList.Review m103172o(String str, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "1234";
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        if ((i14 & 4) != 0) {
            z15 = true;
        }
        if ((i14 & 8) != 0) {
            z16 = true;
        }
        if ((i14 & 16) != 0) {
            z17 = true;
        }
        if ((i14 & 32) != 0) {
            z18 = true;
        }
        if ((i14 & 64) != 0) {
            z19 = false;
        }
        boolean z25 = (i14 & 128) != 0 ? true : z24;
        boolean z26 = z19;
        boolean z27 = z18;
        boolean z28 = z17;
        return m103171n(str, z14, z15, z16, z28, z27, z26, z25);
    }

    @NotNull
    /* renamed from: p */
    public static final C32107e m103173p() {
        return new C32107e(C41063f.m123530q(m103172o(null, false, false, false, false, false, false, false, SuggestionResultType.REGION, null).getReviewItem(), m103172o(null, false, false, false, false, false, false, false, SuggestionResultType.REGION, null).getReviewItem()), m103174q(), m103175r(), m103170m(false, 1, null), 1, null, null, false, null, m103166i(), false, null, null, false, null, 32096, null);
    }

    @NotNull
    /* renamed from: q */
    public static final List<TravelerSortAndFilter.SortAndFilter> m103174q() {
        return C41063f.m123530q(m103182y(false, 1, null), m103178u(), m103177t(false, 1, null), m103168k(0, 1, null));
    }

    @NotNull
    /* renamed from: r */
    public static final WriteReviewLink.WriteReviewLink m103175r() {
        return new WriteReviewLink.WriteReviewLink(new WriteReviewLink.Link(null, new WriteReviewLink.Uri("")), "Write a review", new WriteReviewLink.Icon("", new Icon("", "", uh1.MEDIUM, "icon__sentiment_2", null, null, null)), null);
    }

    @NotNull
    /* renamed from: s */
    public static final TravelerSortAndFilter.SortAndFilter m103176s(boolean z14) {
        return new TravelerSortAndFilter.SortAndFilter("reviewsSearch", "Search Label", new TravelerSortAndFilter.Graphic("", z14 ? new TravelerSortAndFilter.OnIcon(ShoppingGraphqlBatchingKeys.BATCHING_KEY_SEARCH, ClickstreamConstants.SEARCH_CATEGORY) : null), C41063f.m123527n(), null, "initiatedAnalytics", null, "submittedAnalytics", null);
    }

    /* renamed from: t */
    public static /* synthetic */ TravelerSortAndFilter.SortAndFilter m103177t(boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return m103176s(z14);
    }

    @NotNull
    /* renamed from: u */
    public static final TravelerSortAndFilter.SortAndFilter m103178u() {
        return new TravelerSortAndFilter.SortAndFilter(Constants.HOTEL_RECENT_REVIEWS_SORT_KEY, "Sort By", null, C41063f.m123530q(m103164g(null, "Most relevant", false, Constants.HOTEL_RECENT_REVIEWS_SORT_VALUE, 1, null), m103164g(null, "Most recent", false, "NEWEST_TO_OLDEST", 1, null), m103164g(null, "Highest guest rating", false, "HIGHEST_TO_LOWEST_RATED", 1, null), m103164g(null, "Lowest guest rating", false, "LOWEST_TO_HIGHEST_RATED", 1, null)), m103162e("sort by"), "initiatedAnalytics", null, "submittedAnalytics", null);
    }

    @NotNull
    /* renamed from: v */
    public static final TravelerSortAndFilter.Option m103179v(@NotNull String label, boolean z14) {
        Intrinsics.checkNotNullParameter(label, "label");
        return new TravelerSortAndFilter.Option("Filtering reviews for " + label, label, z14, label, null, new TravelerSortAndFilter.ClickAnalytics("", new ClientSideAnalytics("popular mentions filter", "HOT.HIS.PopularMentionsTrigger." + label + ".1", vr0.f205000g)));
    }

    /* renamed from: w */
    public static /* synthetic */ TravelerSortAndFilter.Option m103180w(String str, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return m103179v(str, z14);
    }

    @NotNull
    /* renamed from: x */
    public static final TravelerSortAndFilter.SortAndFilter m103181x(boolean z14) {
        return new TravelerSortAndFilter.SortAndFilter(Constants.HOTEL_FILTER_TRAVELER_TYPE, "Traveler type", null, m103165h(z14), m103162e("traveler type"), "initiatedAnalytics", null, "submittedAnalytics", null);
    }

    /* renamed from: y */
    public static /* synthetic */ TravelerSortAndFilter.SortAndFilter m103182y(boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m103181x(z14);
    }
}
