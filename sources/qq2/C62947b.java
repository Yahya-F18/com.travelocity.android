package qq2;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.share.sheet.model.SocialShareModel;
import ge.EgdsHeading;
import ge.EgdsInlineLink;
import ge.EgdsPlainText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l20.SocialShareActionQuery;
import md0.cn0;
import md0.mo0;
import md0.tm0;
import org.jetbrains.annotations.NotNull;
import s20.FullAnalytics;
import s20.ShareContent;
import s72.UISPrimePageIdentity;

/* compiled from: SocialShareModel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Ll20/a$k;", "Ls72/s;", CarConstants.KEY_PAGE_IDENTITY, "Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;", "d", "(Ll20/a$k;Ls72/s;)Lcom/eg/shareduicomponents/share/sheet/model/SocialShareModel;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll20/a$k;)Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qq2.b */
/* loaded from: classes2.dex */
public final class C62947b {
    /* renamed from: a */
    public static final String m195932a(SocialShareActionQuery.SocialShareAction socialShareAction) {
        ArrayList arrayList;
        ShareContent.InlineContent inlineContent;
        ShareContent.OnEGDSInlineLink onEGDSInlineLink;
        EgdsInlineLink egdsInlineLink;
        EgdsInlineLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Resource resource;
        Uri uri;
        SocialShareActionQuery.OnEGDSSpannableText onEGDSSpannableText;
        ShareContent shareContent;
        List<ShareContent.InlineContent> listM210393b;
        SocialShareActionQuery.ShareContent shareContent2 = socialShareAction.getShareContent();
        String value = null;
        if (shareContent2 == null || (onEGDSSpannableText = shareContent2.getOnEGDSSpannableText()) == null || (shareContent = onEGDSSpannableText.getShareContent()) == null || (listM210393b = shareContent.m210393b()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : listM210393b) {
                if (Intrinsics.m123810e(((ShareContent.InlineContent) obj).get__typename(), cn0.INSTANCE.m148408a().getName())) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null && (inlineContent = (ShareContent.InlineContent) CollectionsKt.m123361v0(arrayList)) != null && (onEGDSInlineLink = inlineContent.getOnEGDSInlineLink()) != null && (egdsInlineLink = onEGDSInlineLink.getEgdsInlineLink()) != null && (linkAction = egdsInlineLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null && (resource = uiLinkAction.getResource()) != null && (uri = resource.getUri()) != null) {
            value = uri.getValue();
        }
        return String.valueOf(value);
    }

    /* renamed from: b */
    public static final String m195933b(SocialShareActionQuery.SocialShareAction socialShareAction) {
        SocialShareActionQuery.OnEGDSSpannableText onEGDSSpannableText;
        ShareContent shareContent;
        List<ShareContent.InlineContent> listM210393b;
        EgdsPlainText egdsPlainText;
        SocialShareActionQuery.ShareContent shareContent2 = socialShareAction.getShareContent();
        String str = "";
        if (shareContent2 != null && (onEGDSSpannableText = shareContent2.getOnEGDSSpannableText()) != null && (shareContent = onEGDSSpannableText.getShareContent()) != null && (listM210393b = shareContent.m210393b()) != null) {
            for (ShareContent.InlineContent inlineContent : listM210393b) {
                if (Intrinsics.m123810e(inlineContent.get__typename(), mo0.INSTANCE.m153949a().getName())) {
                    ShareContent.OnEGDSPlainText onEGDSPlainText = inlineContent.getOnEGDSPlainText();
                    str = ((Object) str) + ((onEGDSPlainText == null || (egdsPlainText = onEGDSPlainText.getEgdsPlainText()) == null) ? null : egdsPlainText.getText()) + "\n";
                }
            }
        }
        return str;
    }

    /* renamed from: c */
    public static final String m195934c(SocialShareActionQuery.SocialShareAction socialShareAction) {
        SocialShareActionQuery.OnEGDSSpannableText onEGDSSpannableText;
        ShareContent shareContent;
        List<ShareContent.InlineContent> listM210393b;
        Object next;
        ShareContent.OnEGDSHeading onEGDSHeading;
        EgdsHeading egdsHeading;
        String text;
        SocialShareActionQuery.ShareContent shareContent2 = socialShareAction.getShareContent();
        if (shareContent2 == null || (onEGDSSpannableText = shareContent2.getOnEGDSSpannableText()) == null || (shareContent = onEGDSSpannableText.getShareContent()) == null || (listM210393b = shareContent.m210393b()) == null) {
            return "";
        }
        Iterator<T> it = listM210393b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (Intrinsics.m123810e(((ShareContent.InlineContent) next).get__typename(), tm0.INSTANCE.m158659a().getName())) {
                break;
            }
        }
        ShareContent.InlineContent inlineContent = (ShareContent.InlineContent) next;
        return (inlineContent == null || (onEGDSHeading = inlineContent.getOnEGDSHeading()) == null || (egdsHeading = onEGDSHeading.getEgdsHeading()) == null || (text = egdsHeading.getText()) == null) ? "" : text;
    }

    @NotNull
    /* renamed from: d */
    public static final SocialShareModel m195935d(@NotNull SocialShareActionQuery.SocialShareAction socialShareAction, UISPrimePageIdentity uISPrimePageIdentity) {
        FullAnalytics.SuccessAnalytics successAnalytics;
        FullAnalytics.OnClientSideAnalytics3 onClientSideAnalytics;
        FullAnalytics.CloseAnalytics closeAnalytics;
        FullAnalytics.OnClientSideAnalytics1 onClientSideAnalytics2;
        FullAnalytics.ImpressionAnalytics impressionAnalytics;
        FullAnalytics.OnClientSideAnalytics2 onClientSideAnalytics3;
        FullAnalytics.ClickAnalytics clickAnalytics;
        FullAnalytics.OnClientSideAnalytics onClientSideAnalytics4;
        SocialShareActionQuery.OnSocialShareAnalytics onSocialShareAnalytics;
        Intrinsics.checkNotNullParameter(socialShareAction, "<this>");
        String strM195934c = m195934c(socialShareAction);
        String strM195933b = m195933b(socialShareAction);
        String str = ((Object) strM195933b) + m195932a(socialShareAction);
        SocialShareActionQuery.Analytics analytics = socialShareAction.getAnalytics();
        ClientSideAnalytics clientSideAnalytics = null;
        FullAnalytics fullAnalytics = (analytics == null || (onSocialShareAnalytics = analytics.getOnSocialShareAnalytics()) == null) ? null : onSocialShareAnalytics.getFullAnalytics();
        ClientSideAnalytics clientSideAnalytics2 = (fullAnalytics == null || (clickAnalytics = fullAnalytics.getClickAnalytics()) == null || (onClientSideAnalytics4 = clickAnalytics.getOnClientSideAnalytics()) == null) ? null : onClientSideAnalytics4.getClientSideAnalytics();
        ClientSideAnalytics clientSideAnalytics3 = (fullAnalytics == null || (impressionAnalytics = fullAnalytics.getImpressionAnalytics()) == null || (onClientSideAnalytics3 = impressionAnalytics.getOnClientSideAnalytics()) == null) ? null : onClientSideAnalytics3.getClientSideAnalytics();
        ClientSideAnalytics clientSideAnalytics4 = (fullAnalytics == null || (closeAnalytics = fullAnalytics.getCloseAnalytics()) == null || (onClientSideAnalytics2 = closeAnalytics.getOnClientSideAnalytics()) == null) ? null : onClientSideAnalytics2.getClientSideAnalytics();
        if (fullAnalytics != null && (successAnalytics = fullAnalytics.getSuccessAnalytics()) != null && (onClientSideAnalytics = successAnalytics.getOnClientSideAnalytics()) != null) {
            clientSideAnalytics = onClientSideAnalytics.getClientSideAnalytics();
        }
        return new SocialShareModel(strM195934c, str, uISPrimePageIdentity, clientSideAnalytics2, clientSideAnalytics3, clientSideAnalytics4, clientSideAnalytics);
    }
}
