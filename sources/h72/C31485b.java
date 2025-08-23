package h72;

import a21.HelpCenterPresented;
import a21.VirtualAgent;
import com.expedia.analytics.clickstream.ClickstreamConstants;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt.ArticleByIDContent;
import lt.HelpArticleClickStreamAnalytics;
import org.jetbrains.annotations.NotNull;
import r11.Article;
import r11.ContentCardListItem;
import r11.Event;
import r11.Experience;
import r11.HelpArticleCategorySelected;
import s11.HelpArticleClosed;
import t11.HelpArticleLinkSelected;
import tz2.InterfaceC74590v;
import u11.HelpArticleMoreDialogClosed;
import v11.HelpArticleMoreSelected;
import w11.HelpArticleNavigationSelected;
import x11.HelpArticlePresented;
import x11.WorkFlowList;
import x11.WorkFlowListItem;
import y11.HelpArticleSearchInputted;
import z11.HelpArticleSearchSubmitted;

/* compiled from: ArticleViewClickStreamEvents.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0014\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0007\u0010\u0006\u001a'\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u001b\u0010\r\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u001b\u0010\u000f\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\f\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000f\u0010\u000e\u001a+\u0010\u0012\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a7\u0010\u0015\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0010\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0014\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u000e\u001a\u001d\u0010\u0019\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\u0019\u0010\u000e\u001a\u0013\u0010\u001a\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ltz2/v;", "tracking", "Llt/i$c;", "data", "", "g", "(Ltz2/v;Llt/i$c;)V", PhoneLaunchActivity.TAG, "", "cardCategoryName", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Llt/i$c;Ljava/lang/String;)V", "productId", "e", "(Ltz2/v;Ljava/lang/String;)V", "d", "articleID", "articleName", "b", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "articleLink", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "searchTerm", "i", "h", "j", "(Ltz2/v;)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h72.b */
/* loaded from: classes19.dex */
public final class C31485b {
    /* renamed from: a */
    public static final void m93677a(@NotNull InterfaceC74590v tracking, @NotNull ArticleByIDContent.HelpArticleClickStreamAnalytics data, @NotNull String cardCategoryName) {
        String articleName;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload2;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload3;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload4;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(cardCategoryName, "cardCategoryName");
        Event event = new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
        HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics = data.getHelpArticleClickStreamAnalytics();
        if (Intrinsics.m123810e(helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventName(), event.getEventName())) {
            Event event2 = new Event(helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventType(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventCategory(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventName(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventVersion(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getActionLocation(), null, null, null, 224, null);
            Experience experience = new Experience(helpArticleClickStreamAnalytics.getExperience().getOnExperience().getPageName(), helpArticleClickStreamAnalytics.getExperience().getOnExperience().getPageNameDetailed());
            HelpArticleClickStreamAnalytics.Article article = helpArticleClickStreamAnalytics.getArticle();
            if (article == null || (onHelpArticleEventPayload4 = article.getOnHelpArticleEventPayload()) == null || (articleName = onHelpArticleEventPayload4.getArticleName()) == null) {
                articleName = "";
            }
            HelpArticleClickStreamAnalytics.Article article2 = helpArticleClickStreamAnalytics.getArticle();
            String articleGroup = (article2 == null || (onHelpArticleEventPayload3 = article2.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload3.getArticleGroup();
            HelpArticleClickStreamAnalytics.Article article3 = helpArticleClickStreamAnalytics.getArticle();
            String documentId = (article3 == null || (onHelpArticleEventPayload2 = article3.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload2.getDocumentId();
            HelpArticleClickStreamAnalytics.Article article4 = helpArticleClickStreamAnalytics.getArticle();
            InterfaceC74590v.a.m234668b(tracking, new HelpArticleCategorySelected(event2, experience, new Article(documentId, articleName, articleGroup, (article4 == null || (onHelpArticleEventPayload = article4.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload.getSearchTerm()), new ContentCardListItem[]{new ContentCardListItem(cardCategoryName)}), null, 2, null);
        }
    }

    /* renamed from: b */
    public static final void m93678b(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String articleID, @NotNull String productId, @NotNull String articleName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(articleID, "articleID");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(articleName, "articleName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpArticleClosed(new s11.Event(null, "help_center", null, null, EnumC31484a.f118062e.getAction(), null, null, null, 237, null), new s11.Experience("Help Articles", "Help Articles"), new s11.Article(articleID, articleName, productId, null, 8, null)), null, 2, null);
    }

    /* renamed from: c */
    public static final void m93679c(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String articleID, String str, String str2, @NotNull String articleLink) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(articleID, "articleID");
        Intrinsics.checkNotNullParameter(articleLink, "articleLink");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpArticleLinkSelected(new t11.Event(null, "help_center", null, null, EnumC31484a.f118062e.getAction(), null, null, null, 237, null), new t11.Experience("Help Articles", "Help Articles"), new t11.Article(null, str == null ? articleID : str, str2, articleLink, null, null, null, 113, null)), null, 2, null);
    }

    /* renamed from: d */
    public static final void m93680d(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(productId, "productId");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpArticleMoreDialogClosed(new u11.Event(null, "help_center", null, null, EnumC31484a.f118062e.getAction(), null, null, null, 237, null), new u11.Experience("Help Articles", "Help Articles"), new u11.Article(productId, "")), null, 2, null);
    }

    /* renamed from: e */
    public static final void m93681e(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(productId, "productId");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpArticleMoreSelected(new v11.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new v11.Experience("Help Articles", null, 2, null), new v11.Article(productId)), null, 2, null);
    }

    /* renamed from: f */
    public static final void m93682f(@NotNull InterfaceC74590v tracking, @NotNull ArticleByIDContent.HelpArticleClickStreamAnalytics data) {
        String articleName;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload2;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload3;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload4;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(data, "data");
        w11.Event event = new w11.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
        HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics = data.getHelpArticleClickStreamAnalytics();
        if (Intrinsics.m123810e(helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventName(), event.getEventName())) {
            w11.Event event2 = new w11.Event(helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventType(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventCategory(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventName(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventVersion(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getActionLocation(), null, null, null, 224, null);
            w11.Experience experience = new w11.Experience(helpArticleClickStreamAnalytics.getExperience().getOnExperience().getPageName(), helpArticleClickStreamAnalytics.getExperience().getOnExperience().getPageNameDetailed());
            HelpArticleClickStreamAnalytics.Article article = helpArticleClickStreamAnalytics.getArticle();
            if (article == null || (onHelpArticleEventPayload4 = article.getOnHelpArticleEventPayload()) == null || (articleName = onHelpArticleEventPayload4.getArticleName()) == null) {
                articleName = "";
            }
            HelpArticleClickStreamAnalytics.Article article2 = helpArticleClickStreamAnalytics.getArticle();
            String articleGroup = (article2 == null || (onHelpArticleEventPayload3 = article2.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload3.getArticleGroup();
            HelpArticleClickStreamAnalytics.Article article3 = helpArticleClickStreamAnalytics.getArticle();
            String documentId = (article3 == null || (onHelpArticleEventPayload2 = article3.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload2.getDocumentId();
            HelpArticleClickStreamAnalytics.Article article4 = helpArticleClickStreamAnalytics.getArticle();
            InterfaceC74590v.a.m234668b(tracking, new HelpArticleNavigationSelected(event2, experience, new w11.Article(documentId, articleName, articleGroup, (article4 == null || (onHelpArticleEventPayload = article4.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload.getSearchTerm())), null, 2, null);
        }
    }

    /* renamed from: g */
    public static final void m93683g(@NotNull InterfaceC74590v tracking, @NotNull ArticleByIDContent.HelpArticleClickStreamAnalytics data) {
        String articleName;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload2;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload3;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload4;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload5;
        HelpArticleClickStreamAnalytics.OnHelpArticleEventPayload onHelpArticleEventPayload6;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(data, "data");
        x11.Event event = new x11.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null);
        HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics = data.getHelpArticleClickStreamAnalytics();
        if (Intrinsics.m123810e(helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventName(), event.getEventName())) {
            for (HelpArticleClickStreamAnalytics.WorkFlowList workFlowList : helpArticleClickStreamAnalytics.m142816d()) {
                x11.Event event2 = new x11.Event(helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventType(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventCategory(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventName(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getEventVersion(), helpArticleClickStreamAnalytics.getEvent().getOnEGClickstreamEvent().getActionLocation(), null, null, null, 224, null);
                x11.Experience experience = new x11.Experience(helpArticleClickStreamAnalytics.getExperience().getOnExperience().getPageName(), helpArticleClickStreamAnalytics.getExperience().getOnExperience().getPageNameDetailed());
                HelpArticleClickStreamAnalytics.Article article = helpArticleClickStreamAnalytics.getArticle();
                if (article == null || (onHelpArticleEventPayload6 = article.getOnHelpArticleEventPayload()) == null || (articleName = onHelpArticleEventPayload6.getArticleName()) == null) {
                    articleName = "";
                }
                String str = articleName;
                HelpArticleClickStreamAnalytics.Article article2 = helpArticleClickStreamAnalytics.getArticle();
                String articleGroup = (article2 == null || (onHelpArticleEventPayload5 = article2.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload5.getArticleGroup();
                HelpArticleClickStreamAnalytics.Article article3 = helpArticleClickStreamAnalytics.getArticle();
                String articleLink = (article3 == null || (onHelpArticleEventPayload4 = article3.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload4.getArticleLink();
                HelpArticleClickStreamAnalytics.Article article4 = helpArticleClickStreamAnalytics.getArticle();
                String articleLinkType = (article4 == null || (onHelpArticleEventPayload3 = article4.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload3.getArticleLinkType();
                HelpArticleClickStreamAnalytics.Article article5 = helpArticleClickStreamAnalytics.getArticle();
                String documentId = (article5 == null || (onHelpArticleEventPayload2 = article5.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload2.getDocumentId();
                HelpArticleClickStreamAnalytics.Article article6 = helpArticleClickStreamAnalytics.getArticle();
                InterfaceC74590v.a.m234668b(tracking, new HelpArticlePresented(event2, experience, new x11.Article(null, str, articleGroup, articleLink, articleLinkType, documentId, (article6 == null || (onHelpArticleEventPayload = article6.getOnHelpArticleEventPayload()) == null) ? null : onHelpArticleEventPayload.getSearchTerm(), 1, null), new WorkFlowList(new WorkFlowListItem[]{new WorkFlowListItem(workFlowList.getOnWorkFlowItem().getIntent(), workFlowList.getOnWorkFlowItem().getAutomationStatus(), workFlowList.getOnWorkFlowItem().getProduct(), workFlowList.getOnWorkFlowItem().getOrderLineId(), workFlowList.getOnWorkFlowItem().getChannel())})), null, 2, null);
            }
        }
    }

    /* renamed from: h */
    public static final void m93684h(@NotNull InterfaceC74590v interfaceC74590v, String str) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpArticleSearchInputted(new y11.Event(null, "help_center", null, null, EnumC31484a.f118063f.getAction(), null, null, null, 237, null), new y11.Experience("Help Articles", "Help Articles"), new y11.Article(ClickstreamConstants.SEARCH_CATEGORY, str)), null, 2, null);
    }

    /* renamed from: i */
    public static final void m93685i(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String searchTerm) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpArticleSearchSubmitted(new z11.Event(null, "help_center", null, null, EnumC31484a.f118063f.getAction(), null, null, null, 237, null), new z11.Experience("Help Articles", "Help Articles"), new z11.Article(searchTerm, ClickstreamConstants.SEARCH_CATEGORY)), null, 2, null);
    }

    /* renamed from: j */
    public static final void m93686j(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234668b(interfaceC74590v, new HelpCenterPresented(new a21.Event(null, "help_center", null, null, EnumC31484a.f118063f.getAction(), null, null, null, 237, null), new a21.Experience("Help Articles", null, 2, null), null, new VirtualAgent(null, null, 3, null), 4, null), null, 2, null);
    }
}
