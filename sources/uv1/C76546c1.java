package uv1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import p699wb.ShortJourneyLandingNotificationQuery;
import re.PhraseParts;
import re.RafLandingFragment;

/* compiled from: ShortJourneyDataProvider.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\u000b\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\u0006\u001a\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0007*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\r\u0010\n\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0011\u0010\u0006\u001a\u001d\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0007*\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\n\u001a\u0013\u0010\u0014\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0014\u0010\u0006\u001a\u0013\u0010\u0015\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0015\u0010\u0006\u001a\u0013\u0010\u0016\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0016\u0010\u0006\u001a\u0013\u0010\u0017\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0017\u0010\u0006\u001a\u0013\u0010\u0018\u001a\u00020\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0018\u0010\u0006¨\u0006\u0019"}, m122960d2 = {"Lwb/h1$b;", "Lre/nb0;", "k", "(Lwb/h1$b;)Lre/nb0;", "", "m", "(Lwb/h1$b;)Ljava/lang/String;", "", "Lre/nb0$d;", "b", "(Lwb/h1$b;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lre/nb0$j;", "l", "Lre/nb0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwb/h1$b;)Lre/nb0$b;", "j", "Lre/ra0$b;", "d", "e", "h", "i", PhoneLaunchActivity.TAG, "g", "customer_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uv1.c1 */
/* loaded from: classes18.dex */
public final class C76546c1 {
    /* renamed from: a */
    public static final RafLandingFragment.BackgroundImage m239844a(ShortJourneyLandingNotificationQuery.Data data) {
        RafLandingFragment rafLandingFragmentM239854k = m239854k(data);
        if (rafLandingFragmentM239854k != null) {
            return rafLandingFragmentM239854k.getBackgroundImage();
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public static final List<RafLandingFragment.Body> m239845b(ShortJourneyLandingNotificationQuery.Data data) {
        RafLandingFragment rafLandingFragmentM239854k = m239854k(data);
        List<RafLandingFragment.Body> listM201843b = rafLandingFragmentM239854k != null ? rafLandingFragmentM239854k.m201843b() : null;
        return listM201843b == null ? C41063f.m123527n() : listM201843b;
    }

    @NotNull
    /* renamed from: c */
    public static final String m239846c(ShortJourneyLandingNotificationQuery.Data data) {
        PhraseParts phraseParts;
        List<PhraseParts.Item> listM202648a;
        PhraseParts.Item item;
        RafLandingFragment.Body body = (RafLandingFragment.Body) CollectionsKt.m123361v0(m239845b(data));
        String text = (body == null || (phraseParts = body.getPhraseParts()) == null || (listM202648a = phraseParts.m202648a()) == null || (item = (PhraseParts.Item) CollectionsKt.m123361v0(listM202648a)) == null) ? null : item.getText();
        return text == null ? "" : text;
    }

    /* renamed from: d */
    public static final List<PhraseParts.Item> m239847d(ShortJourneyLandingNotificationQuery.Data data) {
        RafLandingFragment.LegalText legalText;
        PhraseParts phraseParts;
        RafLandingFragment rafLandingFragmentM239854k = m239854k(data);
        if (rafLandingFragmentM239854k == null || (legalText = rafLandingFragmentM239854k.getLegalText()) == null || (phraseParts = legalText.getPhraseParts()) == null) {
            return null;
        }
        return phraseParts.m202648a();
    }

    @NotNull
    /* renamed from: e */
    public static final String m239848e(ShortJourneyLandingNotificationQuery.Data data) {
        PhraseParts.Item item;
        List<PhraseParts.Item> listM239847d = m239847d(data);
        String text = (listM239847d == null || (item = (PhraseParts.Item) CollectionsKt.m123361v0(listM239847d)) == null) ? null : item.getText();
        return text == null ? "" : text;
    }

    @NotNull
    /* renamed from: f */
    public static final String m239849f(ShortJourneyLandingNotificationQuery.Data data) {
        PhraseParts.Item item;
        List<PhraseParts.Item> listM239847d = m239847d(data);
        String text = (listM239847d == null || (item = (PhraseParts.Item) CollectionsKt.m123304G0(listM239847d)) == null) ? null : item.getText();
        return text == null ? "" : text;
    }

    @NotNull
    /* renamed from: g */
    public static final String m239850g(ShortJourneyLandingNotificationQuery.Data data) {
        PhraseParts.Item item;
        PhraseParts.OnNotificationPhraseLinkNode onNotificationPhraseLinkNode;
        PhraseParts.Uri uri;
        List<PhraseParts.Item> listM239847d = m239847d(data);
        String value = (listM239847d == null || (item = (PhraseParts.Item) CollectionsKt.m123304G0(listM239847d)) == null || (onNotificationPhraseLinkNode = item.getOnNotificationPhraseLinkNode()) == null || (uri = onNotificationPhraseLinkNode.getUri()) == null) ? null : uri.getValue();
        return value == null ? "" : value;
    }

    @NotNull
    /* renamed from: h */
    public static final String m239851h(ShortJourneyLandingNotificationQuery.Data data) {
        PhraseParts.Item item;
        List<PhraseParts.Item> listM239847d = m239847d(data);
        String text = (listM239847d == null || (item = (PhraseParts.Item) CollectionsKt.m123304G0(listM239847d)) == null) ? null : item.getText();
        return text == null ? "" : text;
    }

    @NotNull
    /* renamed from: i */
    public static final String m239852i(ShortJourneyLandingNotificationQuery.Data data) {
        PhraseParts.Item item;
        PhraseParts.OnNotificationPhraseLinkNode onNotificationPhraseLinkNode;
        PhraseParts.Uri uri;
        List<PhraseParts.Item> listM239847d = m239847d(data);
        String value = (listM239847d == null || (item = (PhraseParts.Item) CollectionsKt.m123304G0(listM239847d)) == null || (onNotificationPhraseLinkNode = item.getOnNotificationPhraseLinkNode()) == null || (uri = onNotificationPhraseLinkNode.getUri()) == null) ? null : uri.getValue();
        return value == null ? "" : value;
    }

    @NotNull
    /* renamed from: j */
    public static final String m239853j(ShortJourneyLandingNotificationQuery.Data data) {
        List<RafLandingFragment.Link> listM201845d;
        RafLandingFragment.Link link;
        RafLandingFragment rafLandingFragmentM239854k = m239854k(data);
        String text = (rafLandingFragmentM239854k == null || (listM201845d = rafLandingFragmentM239854k.m201845d()) == null || (link = (RafLandingFragment.Link) CollectionsKt.m123361v0(listM201845d)) == null) ? null : link.getText();
        return text == null ? "" : text;
    }

    /* renamed from: k */
    public static final RafLandingFragment m239854k(ShortJourneyLandingNotificationQuery.Data data) {
        ShortJourneyLandingNotificationQuery.Notification notification;
        ShortJourneyLandingNotificationQuery.InlineNotification inlineNotification;
        if (data == null || (notification = data.getNotification()) == null || (inlineNotification = notification.getInlineNotification()) == null) {
            return null;
        }
        return inlineNotification.getRafLandingFragment();
    }

    @NotNull
    /* renamed from: l */
    public static final List<RafLandingFragment.SubBody> m239855l(ShortJourneyLandingNotificationQuery.Data data) {
        RafLandingFragment rafLandingFragmentM239854k = m239854k(data);
        List<RafLandingFragment.SubBody> listM201848g = rafLandingFragmentM239854k != null ? rafLandingFragmentM239854k.m201848g() : null;
        return listM201848g == null ? C41063f.m123527n() : listM201848g;
    }

    @NotNull
    /* renamed from: m */
    public static final String m239856m(ShortJourneyLandingNotificationQuery.Data data) {
        RafLandingFragment.Title title;
        PhraseParts phraseParts;
        List<PhraseParts.Item> listM202648a;
        PhraseParts.Item item;
        RafLandingFragment rafLandingFragmentM239854k = m239854k(data);
        String text = (rafLandingFragmentM239854k == null || (title = rafLandingFragmentM239854k.getTitle()) == null || (phraseParts = title.getPhraseParts()) == null || (listM202648a = phraseParts.m202648a()) == null || (item = (PhraseParts.Item) CollectionsKt.m123361v0(listM202648a)) == null) ? null : item.getText();
        return text == null ? "" : text;
    }
}
