package tb2;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.MessageResult;
import p497oy.MessagingAction;
import p497oy.MessagingResultTitle;
import pd2.Action;
import pd2.LodgingCardLinkAction;
import qr1.C62959d;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;

/* compiled from: LodgingMessagingResultData.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Loy/z9;", "Ltb2/e;", "b", "(Loy/z9;)Ltb2/e;", "Loy/la;", "Ltb2/z;", "e", "(Loy/la;)Ltb2/z;", "Loy/ha;", "Ltb2/g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loy/ha;)Ltb2/g;", "Loy/z9$b;", "Ltb2/y;", "d", "(Loy/z9$b;)Ltb2/y;", "Lpd2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltb2/g;)Lpd2/c;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tb2.f */
/* loaded from: classes19.dex */
public final class C72062f {
    /* renamed from: a */
    public static final LodgingCardLinkAction m224883a(@NotNull MessagingAction messagingAction) {
        Intrinsics.checkNotNullParameter(messagingAction, "<this>");
        String linkURL = messagingAction.getLinkURL();
        if (linkURL != null) {
            return new LodgingCardLinkAction(messagingAction.getText(), new Action(null, linkURL, 1, null));
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final LodgingMessagingResultData m224884b(@NotNull MessageResult messageResult) {
        MessageResult.Secondary secondary;
        MessagingAction messagingAction;
        MessageResult.Primary primary;
        MessagingAction messagingAction2;
        MessagingResultTitle messagingResultTitle;
        MessagingResultTitle messagingResultTitle2;
        Intrinsics.checkNotNullParameter(messageResult, "<this>");
        MessageResult.Title title = messageResult.getTitle();
        MessagingResultTitle messagingResultTitleM224887e = (title == null || (messagingResultTitle2 = title.getMessagingResultTitle()) == null) ? null : m224887e(messagingResultTitle2);
        MessageResult.Subtitle subtitle = messageResult.getSubtitle();
        MessagingResultTitle messagingResultTitleM224887e2 = (subtitle == null || (messagingResultTitle = subtitle.getMessagingResultTitle()) == null) ? null : m224887e(messagingResultTitle);
        MessageResult.Action action = messageResult.getAction();
        MessagingAction messagingActionM224885c = (action == null || (primary = action.getPrimary()) == null || (messagingAction2 = primary.getMessagingAction()) == null) ? null : m224885c(messagingAction2);
        MessageResult.Action action2 = messageResult.getAction();
        MessagingAction messagingActionM224885c2 = (action2 == null || (secondary = action2.getSecondary()) == null || (messagingAction = secondary.getMessagingAction()) == null) ? null : m224885c(messagingAction);
        Integer index = messageResult.getIndex();
        MessageResult.FeaturedImage featuredImage = messageResult.getFeaturedImage();
        return new LodgingMessagingResultData(messagingResultTitleM224887e, messagingResultTitleM224887e2, messagingActionM224885c, messagingActionM224885c2, index, featuredImage != null ? m224886d(featuredImage) : null, messageResult.getFooterText());
    }

    @NotNull
    /* renamed from: c */
    public static final MessagingAction m224885c(@NotNull MessagingAction messagingAction) {
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(messagingAction, "<this>");
        String linkUrl = messagingAction.getLinkUrl();
        String text = messagingAction.getText();
        MessagingAction.ActionDetails actionDetails = messagingAction.getActionDetails();
        String referrerId = null;
        String action = actionDetails != null ? actionDetails.getAction() : null;
        MessagingAction.ActionDetails actionDetails2 = messagingAction.getActionDetails();
        String details = actionDetails2 != null ? actionDetails2.getDetails() : null;
        MessagingAction.ActionDetails actionDetails3 = messagingAction.getActionDetails();
        String title = actionDetails3 != null ? actionDetails3.getTitle() : null;
        MessagingAction.ActionDetails actionDetails4 = messagingAction.getActionDetails();
        ActionDetails actionDetails5 = new ActionDetails(action, details, title, actionDetails4 != null ? actionDetails4.getAccessibilityLabel() : null);
        MessagingAction.Analytics analytics = messagingAction.getAnalytics();
        if (analytics != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            referrerId = clientSideAnalytics.getReferrerId();
        }
        return new MessagingAction(linkUrl, text, actionDetails5, referrerId);
    }

    @NotNull
    /* renamed from: d */
    public static final MessagingImage m224886d(@NotNull MessageResult.FeaturedImage featuredImage) {
        Intrinsics.checkNotNullParameter(featuredImage, "<this>");
        return new MessagingImage(featuredImage.getImage().m120540d(), featuredImage.getImage().m120541e(), featuredImage.getImage().m120543g());
    }

    @NotNull
    /* renamed from: e */
    public static final MessagingResultTitle m224887e(@NotNull MessagingResultTitle messagingResultTitle) {
        C62970o c62970oM195998i;
        Icon icon;
        Intrinsics.checkNotNullParameter(messagingResultTitle, "<this>");
        MessagingResultTitle.EgdsMark egdsMark = messagingResultTitle.getEgdsMark();
        C62959d c62959dM195969j = null;
        Mark mark = egdsMark != null ? egdsMark.getMark() : null;
        String text = messagingResultTitle.getText();
        if (mark != null) {
            String markSize = mark.getMarkSize();
            c62970oM195998i = C62974s.m195998i(mark, markSize != null ? C62974s.m195997h(markSize) : null);
        } else {
            c62970oM195998i = null;
        }
        MessagingResultTitle.Icon icon2 = messagingResultTitle.getIcon();
        if (icon2 != null && (icon = icon2.getIcon()) != null) {
            c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null);
        }
        return new MessagingResultTitle(text, c62970oM195998i, c62959dM195969j, null, 8, null);
    }
}
