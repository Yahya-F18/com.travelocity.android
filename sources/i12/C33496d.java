package i12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p410ll.EGDSPlainText;
import p410ll.EgMagazineCards;
import p410ll.EgMagazineResponse;
import p714wr.EGDSHeadingFragment;
import p714wr.EGDSParagraphFragment;

/* compiled from: EgMagazineExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lll/q1;", "Li12/c;", "b", "(Lll/q1;)Li12/c;", "", "Li12/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lll/q1;)Ljava/util/List;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: i12.d */
/* loaded from: classes19.dex */
public final class C33496d {
    @NotNull
    /* renamed from: a */
    public static final List<EGMagazineCards> m99385a(@NotNull EgMagazineResponse egMagazineResponse) {
        Intrinsics.checkNotNullParameter(egMagazineResponse, "<this>");
        List<EgMagazineResponse.Card> listM139418b = egMagazineResponse.m139418b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM139418b, 10));
        Iterator<T> it = listM139418b.iterator();
        while (it.hasNext()) {
            EgMagazineCards egMagazineCards = ((EgMagazineResponse.Card) it.next()).getEgMagazineCards();
            EgMagazineCards.Media media = egMagazineCards.getMedia();
            Image image = media != null ? media.getImage() : null;
            EGDSHeadingFragment eGDSHeadingFragment = egMagazineCards.getHeading().getEGDSHeadingFragment();
            EgMagazineCards.SubTitle subTitle = egMagazineCards.getSubTitle();
            EGDSPlainText eGDSPlainText = subTitle != null ? subTitle.getEGDSPlainText() : null;
            EgMagazineCards.Description description = egMagazineCards.getDescription();
            EGDSParagraphFragment eGDSParagraphFragment = description != null ? description.getEGDSParagraphFragment() : null;
            UiLinkAction uiLinkAction = egMagazineCards.getAction().getUiLinkAction();
            List<EgMagazineCards.Badge> listM139158b = egMagazineCards.m139158b();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM139158b, 10));
            Iterator<T> it4 = listM139158b.iterator();
            while (it4.hasNext()) {
                arrayList2.add(new EGMagazineBadges(((EgMagazineCards.Badge) it4.next()).getEgdsStandardBadge()));
            }
            arrayList.add(new EGMagazineCards(image, arrayList2, eGDSHeadingFragment, eGDSPlainText, eGDSParagraphFragment, uiLinkAction, egMagazineCards.getImpression().getClientSideAnalytics()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final EGMagazineData m99386b(@NotNull EgMagazineResponse egMagazineResponse) {
        Intrinsics.checkNotNullParameter(egMagazineResponse, "<this>");
        ClientSideAnalytics clientSideAnalytics = egMagazineResponse.getImpression().getClientSideAnalytics();
        String text = egMagazineResponse.getHeading().getEGDSHeadingFragment().getText();
        EgMagazineResponse.BottomLink bottomLink = egMagazineResponse.getBottomLink();
        return new EGMagazineData(clientSideAnalytics, text, bottomLink != null ? bottomLink.getEgdsStandardLink() : null, m99385a(egMagazineResponse));
    }
}
