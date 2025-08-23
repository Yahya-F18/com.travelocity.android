package j42;

import a52.BadgePlacard;
import a52.FlightsBadgePlacardModel;
import a52.FlightsGraphicPlacardModel;
import a52.GraphicPlacard;
import as.FlightsIconFragment;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import defpackage.MoreInfoSheet;
import ge.EgdsParagraph;
import ge.EgdsStandardBadge;
import j42.AbstractC36125b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Mark;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.o81;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAction;
import p415lq.FlightsMoreInfoLinkFragment;
import p415lq.FlightsTextSection;
import p649up.FlightsInfoSiteMessagingCardQuery;
import p712wp.FlightsMessagingCardPlacardFields;
import p712wp.FlightsMessagingCardsFragment;
import p714wr.FlightsToggle;
import qz2.C63487b;
import sb3.EnumC68177b;

/* compiled from: MessagingCardMapper.kt */
@Metadata(m122959d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\b\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\f\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0017\u001a\u00020\u0016*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0019\u0010\u001f\u001a\u00020\u001e*\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010$\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010\"*\u00020!H\u0000¢\u0006\u0004\b$\u0010%\u001a!\u0010&\u001a\u0010\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#\u0018\u00010\"*\u00020!H\u0000¢\u0006\u0004\b&\u0010%\u001a\u001b\u0010)\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010'*\u00020!H\u0000¢\u0006\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lwp/e;", "Lj42/b;", "e", "(Lwp/e;)Lj42/b;", "Lwp/e$h;", "flightsIconPlacard", "Lwp/a;", "flightsPlacardFields", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwp/e$h;Lwp/a;)Lj42/b;", "Lwp/e$i;", "flightsImagePlacard", "b", "(Lwp/e$i;Lwp/a;)Lj42/b;", "Lwp/e$j;", "flightMarkPlacard", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwp/e$j;Lwp/a;)Lj42/b;", "Lup/b$d;", "Lj42/a;", "d", "(Lup/b$d;)Lj42/a;", "La52/l;", "j", "(Lwp/e$h;Lwp/a;)La52/l;", "Las/d1;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "h", "(Las/d1;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lwp/e$g;", "La52/k;", "i", "(Lwp/e$g;Lwp/a;)La52/k;", "Llq/fb;", "Lkotlin/Pair;", "", "k", "(Llq/fb;)Lkotlin/Pair;", "g", "", "Lge/i6;", PhoneLaunchActivity.TAG, "(Llq/fb;)Ljava/util/List;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: j42.d */
/* loaded from: classes19.dex */
public final class C36127d {
    /* renamed from: a */
    public static final AbstractC36125b m108157a(FlightsMessagingCardsFragment.OnFlightsIconPlacard onFlightsIconPlacard, FlightsMessagingCardPlacardFields flightsMessagingCardPlacardFields) {
        EnumC68177b enumC68177b;
        FlightsMessagingCardPlacardFields.Action action;
        FlightsMessagingCardPlacardFields.Action action2;
        FlightsMessagingCardPlacardFields.Action action3;
        FlightsAction flightsAction;
        FlightsMessagingCardPlacardFields.Action action4;
        FlightsAction flightsAction2;
        FlightsIconFragment flightsIconFragment;
        if (onFlightsIconPlacard.getHeadingWithMoreInfo() != null) {
            return new AbstractC36125b.GraphicMessagingCard(m108166j(onFlightsIconPlacard, flightsMessagingCardPlacardFields));
        }
        String heading = flightsMessagingCardPlacardFields.getHeading();
        String message = flightsMessagingCardPlacardFields.getMessage();
        FlightsMessagingCardsFragment.Icon icon = onFlightsIconPlacard.getIcon();
        FlightsAction flightsAction3 = null;
        String id4 = (icon == null || (flightsIconFragment = icon.getFlightsIconFragment()) == null) ? null : flightsIconFragment.getId();
        if (id4 == null) {
            id4 = "";
        }
        o81 backgroundTheme = flightsMessagingCardPlacardFields.getBackgroundTheme();
        if (backgroundTheme == null || (enumC68177b = (EnumC68177b) C63487b.m197654a(backgroundTheme, EnumC68177b.class)) == null) {
            enumC68177b = EnumC68177b.f272713e;
        }
        EnumC68177b enumC68177b2 = enumC68177b;
        List<FlightsMessagingCardPlacardFields.Action> listM253140a = flightsMessagingCardPlacardFields.m253140a();
        String displayAction = (listM253140a == null || (action4 = (FlightsMessagingCardPlacardFields.Action) CollectionsKt.m123365x0(listM253140a, 0)) == null || (flightsAction2 = action4.getFlightsAction()) == null) ? null : flightsAction2.getDisplayAction();
        List<FlightsMessagingCardPlacardFields.Action> listM253140a2 = flightsMessagingCardPlacardFields.m253140a();
        String displayAction2 = (listM253140a2 == null || (action3 = (FlightsMessagingCardPlacardFields.Action) CollectionsKt.m123365x0(listM253140a2, 1)) == null || (flightsAction = action3.getFlightsAction()) == null) ? null : flightsAction.getDisplayAction();
        List<FlightsMessagingCardPlacardFields.Action> listM253140a3 = flightsMessagingCardPlacardFields.m253140a();
        FlightsAction flightsAction4 = (listM253140a3 == null || (action2 = (FlightsMessagingCardPlacardFields.Action) CollectionsKt.m123365x0(listM253140a3, 0)) == null) ? null : action2.getFlightsAction();
        List<FlightsMessagingCardPlacardFields.Action> listM253140a4 = flightsMessagingCardPlacardFields.m253140a();
        if (listM253140a4 != null && (action = (FlightsMessagingCardPlacardFields.Action) CollectionsKt.m123365x0(listM253140a4, 1)) != null) {
            flightsAction3 = action.getFlightsAction();
        }
        return new AbstractC36125b.StandardMessagingCard(new SharedUIMessagingCardModel(heading, message, id4, null, enumC68177b2, displayAction, displayAction2, new MessagingCardAction(flightsAction4, flightsAction3)));
    }

    /* renamed from: b */
    public static final AbstractC36125b m108158b(FlightsMessagingCardsFragment.OnFlightsImagePlacard onFlightsImagePlacard, FlightsMessagingCardPlacardFields flightsMessagingCardPlacardFields) {
        EnumC68177b enumC68177b;
        FlightsMessagingCardPlacardFields.Action action;
        FlightsMessagingCardPlacardFields.Action action2;
        String heading = flightsMessagingCardPlacardFields.getHeading();
        String message = flightsMessagingCardPlacardFields.getMessage();
        String url = onFlightsImagePlacard.getImage().getUrl();
        o81 backgroundTheme = flightsMessagingCardPlacardFields.getBackgroundTheme();
        if (backgroundTheme == null || (enumC68177b = (EnumC68177b) C63487b.m197654a(backgroundTheme, EnumC68177b.class)) == null) {
            enumC68177b = EnumC68177b.f272713e;
        }
        EnumC68177b enumC68177b2 = enumC68177b;
        List<FlightsMessagingCardPlacardFields.Action> listM253140a = flightsMessagingCardPlacardFields.m253140a();
        FlightsAction flightsAction = null;
        FlightsAction flightsAction2 = (listM253140a == null || (action2 = (FlightsMessagingCardPlacardFields.Action) CollectionsKt.m123365x0(listM253140a, 0)) == null) ? null : action2.getFlightsAction();
        List<FlightsMessagingCardPlacardFields.Action> listM253140a2 = flightsMessagingCardPlacardFields.m253140a();
        if (listM253140a2 != null && (action = (FlightsMessagingCardPlacardFields.Action) CollectionsKt.m123365x0(listM253140a2, 1)) != null) {
            flightsAction = action.getFlightsAction();
        }
        return new AbstractC36125b.StandardMessagingCard(new SharedUIMessagingCardModel(heading, message, null, url, enumC68177b2, null, null, new MessagingCardAction(flightsAction2, flightsAction), 96, null));
    }

    /* renamed from: c */
    public static final AbstractC36125b m108159c(FlightsMessagingCardsFragment.OnFlightsMarkPlacard onFlightsMarkPlacard, FlightsMessagingCardPlacardFields flightsMessagingCardPlacardFields) {
        EnumC68177b enumC68177b;
        FlightsMessagingCardPlacardFields.Action action;
        FlightsMessagingCardPlacardFields.Action action2;
        Mark mark;
        String heading = flightsMessagingCardPlacardFields.getHeading();
        String message = flightsMessagingCardPlacardFields.getMessage();
        FlightsMessagingCardsFragment.Mark mark2 = onFlightsMarkPlacard.getMark();
        FlightsAction flightsAction = null;
        String token = (mark2 == null || (mark = mark2.getMark()) == null) ? null : mark.getToken();
        if (token == null) {
            token = "";
        }
        o81 backgroundTheme = flightsMessagingCardPlacardFields.getBackgroundTheme();
        if (backgroundTheme == null || (enumC68177b = (EnumC68177b) C63487b.m197654a(backgroundTheme, EnumC68177b.class)) == null) {
            enumC68177b = EnumC68177b.f272713e;
        }
        EnumC68177b enumC68177b2 = enumC68177b;
        List<FlightsMessagingCardPlacardFields.Action> listM253140a = flightsMessagingCardPlacardFields.m253140a();
        FlightsAction flightsAction2 = (listM253140a == null || (action2 = (FlightsMessagingCardPlacardFields.Action) CollectionsKt.m123365x0(listM253140a, 0)) == null) ? null : action2.getFlightsAction();
        List<FlightsMessagingCardPlacardFields.Action> listM253140a2 = flightsMessagingCardPlacardFields.m253140a();
        if (listM253140a2 != null && (action = (FlightsMessagingCardPlacardFields.Action) CollectionsKt.m123365x0(listM253140a2, 1)) != null) {
            flightsAction = action.getFlightsAction();
        }
        return new AbstractC36125b.StandardMessagingCard(new SharedUIMessagingCardModel(heading, message, token, null, enumC68177b2, null, null, new MessagingCardAction(flightsAction2, flightsAction), 96, null));
    }

    /* renamed from: d */
    public static final FlightInfoSiteExpandoMessagingCardModel m108160d(@NotNull FlightsInfoSiteMessagingCardQuery.BrandPolicies brandPolicies) {
        FlightsToggle flightsToggle;
        FlightsToggle.CollapseActionable collapseActionable;
        String action;
        FlightsToggle flightsToggle2;
        FlightsToggle.CollapseActionable collapseActionable2;
        FlightsToggle.Icon1 icon;
        Icon icon2;
        FlightsToggle flightsToggle3;
        FlightsToggle.ExpandActionable expandActionable;
        FlightsToggle.Icon icon3;
        Icon icon4;
        Intrinsics.checkNotNullParameter(brandPolicies, "<this>");
        FlightsTextSection.DisplayAction displayAction = brandPolicies.getFlightsTextSection().getDisplayAction();
        String token = null;
        if (displayAction == null || (flightsToggle = displayAction.getFlightsToggle()) == null || (collapseActionable = flightsToggle.getCollapseActionable()) == null || (action = collapseActionable.getAction()) == null) {
            return null;
        }
        List<FlightsTextSection.Message> listM141791b = brandPolicies.getFlightsTextSection().m141791b();
        FlightsTextSection.DisplayAction displayAction2 = brandPolicies.getFlightsTextSection().getDisplayAction();
        String token2 = (displayAction2 == null || (flightsToggle3 = displayAction2.getFlightsToggle()) == null || (expandActionable = flightsToggle3.getExpandActionable()) == null || (icon3 = expandActionable.getIcon()) == null || (icon4 = icon3.getIcon()) == null) ? null : icon4.getToken();
        if (token2 == null) {
            token2 = "";
        }
        FlightsTextSection.DisplayAction displayAction3 = brandPolicies.getFlightsTextSection().getDisplayAction();
        if (displayAction3 != null && (flightsToggle2 = displayAction3.getFlightsToggle()) != null && (collapseActionable2 = flightsToggle2.getCollapseActionable()) != null && (icon = collapseActionable2.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
            token = icon2.getToken();
        }
        return new FlightInfoSiteExpandoMessagingCardModel(action, listM141791b, token2, token != null ? token : "");
    }

    @NotNull
    /* renamed from: e */
    public static final AbstractC36125b m108161e(@NotNull FlightsMessagingCardsFragment flightsMessagingCardsFragment) {
        Intrinsics.checkNotNullParameter(flightsMessagingCardsFragment, "<this>");
        FlightsMessagingCardsFragment.OnFlightsIconPlacard onFlightsIconPlacard = flightsMessagingCardsFragment.getOnFlightsIconPlacard();
        FlightsMessagingCardsFragment.OnFlightsImagePlacard onFlightsImagePlacard = flightsMessagingCardsFragment.getOnFlightsImagePlacard();
        FlightsMessagingCardPlacardFields flightsMessagingCardPlacardFields = flightsMessagingCardsFragment.getFlightsMessagingCardPlacardFields();
        FlightsMessagingCardsFragment.OnFlightsMarkPlacard onFlightsMarkPlacard = flightsMessagingCardsFragment.getOnFlightsMarkPlacard();
        FlightsMessagingCardsFragment.OnFlightsBadgePlacard onFlightsBadgePlacard = flightsMessagingCardsFragment.getOnFlightsBadgePlacard();
        return (onFlightsIconPlacard != null ? onFlightsIconPlacard.getIcon() : null) != null ? m108157a(onFlightsIconPlacard, flightsMessagingCardPlacardFields) : onFlightsImagePlacard != null ? m108158b(onFlightsImagePlacard, flightsMessagingCardPlacardFields) : onFlightsMarkPlacard != null ? m108159c(onFlightsMarkPlacard, flightsMessagingCardPlacardFields) : onFlightsBadgePlacard != null ? new AbstractC36125b.BadgeMessagingCard(m108165i(onFlightsBadgePlacard, flightsMessagingCardPlacardFields)) : AbstractC36125b.c.f138635a;
    }

    /* renamed from: f */
    public static final List<EgdsParagraph> m108162f(@NotNull FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment) {
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        List<FlightsMoreInfoLinkFragment.Content> listM140696b;
        Intrinsics.checkNotNullParameter(flightsMoreInfoLinkFragment, "<this>");
        FlightsMoreInfoLinkFragment.Sheet sheet = flightsMoreInfoLinkFragment.getSheet();
        if (sheet == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null || (listM140696b = onFlightsExpandableBottomSheet.m140696b()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM140696b.iterator();
        while (it.hasNext()) {
            EgdsParagraph egdsParagraph = ((FlightsMoreInfoLinkFragment.Content) it.next()).getEgdsParagraph();
            if (egdsParagraph != null) {
                arrayList.add(egdsParagraph);
            }
        }
        return arrayList;
    }

    /* renamed from: g */
    public static final Pair<String, String> m108163g(@NotNull FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment) {
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        FlightsMoreInfoLinkFragment.CollapseAnalytics collapseAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(flightsMoreInfoLinkFragment, "<this>");
        FlightsMoreInfoLinkFragment.Sheet sheet = flightsMoreInfoLinkFragment.getSheet();
        if (sheet == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null || (collapseAnalytics = onFlightsExpandableBottomSheet.getCollapseAnalytics()) == null || (clientSideAnalytics = collapseAnalytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new Pair<>(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName());
    }

    /* renamed from: h */
    public static final Icon m108164h(FlightsIconFragment flightsIconFragment) {
        return new Icon(flightsIconFragment.getId(), "", flightsIconFragment.getSize(), flightsIconFragment.getToken(), flightsIconFragment.getTheme(), flightsIconFragment.getTitle(), null);
    }

    @NotNull
    /* renamed from: i */
    public static final FlightsBadgePlacardModel m108165i(@NotNull FlightsMessagingCardsFragment.OnFlightsBadgePlacard onFlightsBadgePlacard, @NotNull FlightsMessagingCardPlacardFields flightsPlacardFields) {
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment2;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment3;
        FlightsMoreInfoLinkFragment.Sheet sheet;
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment4;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment5;
        FlightsMoreInfoLinkFragment.Text text;
        Intrinsics.checkNotNullParameter(onFlightsBadgePlacard, "<this>");
        Intrinsics.checkNotNullParameter(flightsPlacardFields, "flightsPlacardFields");
        FlightsMessagingCardsFragment.HeadingWithMoreInfo1 headingWithMoreInfo = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        Pair<String, String> pairM108163g = null;
        String text2 = (headingWithMoreInfo == null || (flightsMoreInfoLinkFragment5 = headingWithMoreInfo.getFlightsMoreInfoLinkFragment()) == null || (text = flightsMoreInfoLinkFragment5.getText()) == null) ? null : text.getText();
        String message = flightsPlacardFields.getMessage();
        EgdsStandardBadge egdsStandardBadge = onFlightsBadgePlacard.getBadge().getEgdsStandardBadge();
        FlightsMessagingCardsFragment.HeadingWithMoreInfo1 headingWithMoreInfo2 = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        BadgePlacard badgePlacard = new BadgePlacard(text2, message, egdsStandardBadge, false, (headingWithMoreInfo2 == null || (flightsMoreInfoLinkFragment4 = headingWithMoreInfo2.getFlightsMoreInfoLinkFragment()) == null) ? null : m108167k(flightsMoreInfoLinkFragment4));
        FlightsMessagingCardsFragment.HeadingWithMoreInfo1 headingWithMoreInfo3 = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        String title = (headingWithMoreInfo3 == null || (flightsMoreInfoLinkFragment3 = headingWithMoreInfo3.getFlightsMoreInfoLinkFragment()) == null || (sheet = flightsMoreInfoLinkFragment3.getSheet()) == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null) ? null : onFlightsExpandableBottomSheet.getTitle();
        FlightsMessagingCardsFragment.HeadingWithMoreInfo1 headingWithMoreInfo4 = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        List<EgdsParagraph> listM108162f = (headingWithMoreInfo4 == null || (flightsMoreInfoLinkFragment2 = headingWithMoreInfo4.getFlightsMoreInfoLinkFragment()) == null) ? null : m108162f(flightsMoreInfoLinkFragment2);
        FlightsMessagingCardsFragment.HeadingWithMoreInfo1 headingWithMoreInfo5 = onFlightsBadgePlacard.getHeadingWithMoreInfo();
        if (headingWithMoreInfo5 != null && (flightsMoreInfoLinkFragment = headingWithMoreInfo5.getFlightsMoreInfoLinkFragment()) != null) {
            pairM108163g = m108163g(flightsMoreInfoLinkFragment);
        }
        return new FlightsBadgePlacardModel(badgePlacard, new MoreInfoSheet(title, listM108162f, pairM108163g));
    }

    @NotNull
    /* renamed from: j */
    public static final FlightsGraphicPlacardModel m108166j(@NotNull FlightsMessagingCardsFragment.OnFlightsIconPlacard onFlightsIconPlacard, @NotNull FlightsMessagingCardPlacardFields flightsPlacardFields) {
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment2;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment3;
        FlightsMoreInfoLinkFragment.Sheet sheet;
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment4;
        FlightsIconFragment flightsIconFragment;
        FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment5;
        FlightsMoreInfoLinkFragment.Text text;
        Intrinsics.checkNotNullParameter(onFlightsIconPlacard, "<this>");
        Intrinsics.checkNotNullParameter(flightsPlacardFields, "flightsPlacardFields");
        FlightsMessagingCardsFragment.HeadingWithMoreInfo headingWithMoreInfo = onFlightsIconPlacard.getHeadingWithMoreInfo();
        Pair<String, String> pairM108163g = null;
        String text2 = (headingWithMoreInfo == null || (flightsMoreInfoLinkFragment5 = headingWithMoreInfo.getFlightsMoreInfoLinkFragment()) == null || (text = flightsMoreInfoLinkFragment5.getText()) == null) ? null : text.getText();
        String message = flightsPlacardFields.getMessage();
        FlightsMessagingCardsFragment.Icon icon = onFlightsIconPlacard.getIcon();
        Icon iconM108164h = (icon == null || (flightsIconFragment = icon.getFlightsIconFragment()) == null) ? null : m108164h(flightsIconFragment);
        FlightsMessagingCardsFragment.HeadingWithMoreInfo headingWithMoreInfo2 = onFlightsIconPlacard.getHeadingWithMoreInfo();
        GraphicPlacard graphicPlacard = new GraphicPlacard(text2, message, null, null, true, iconM108164h, (headingWithMoreInfo2 == null || (flightsMoreInfoLinkFragment4 = headingWithMoreInfo2.getFlightsMoreInfoLinkFragment()) == null) ? null : m108167k(flightsMoreInfoLinkFragment4), 8, null);
        FlightsMessagingCardsFragment.HeadingWithMoreInfo headingWithMoreInfo3 = onFlightsIconPlacard.getHeadingWithMoreInfo();
        String title = (headingWithMoreInfo3 == null || (flightsMoreInfoLinkFragment3 = headingWithMoreInfo3.getFlightsMoreInfoLinkFragment()) == null || (sheet = flightsMoreInfoLinkFragment3.getSheet()) == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null) ? null : onFlightsExpandableBottomSheet.getTitle();
        FlightsMessagingCardsFragment.HeadingWithMoreInfo headingWithMoreInfo4 = onFlightsIconPlacard.getHeadingWithMoreInfo();
        List<EgdsParagraph> listM108162f = (headingWithMoreInfo4 == null || (flightsMoreInfoLinkFragment2 = headingWithMoreInfo4.getFlightsMoreInfoLinkFragment()) == null) ? null : m108162f(flightsMoreInfoLinkFragment2);
        FlightsMessagingCardsFragment.HeadingWithMoreInfo headingWithMoreInfo5 = onFlightsIconPlacard.getHeadingWithMoreInfo();
        if (headingWithMoreInfo5 != null && (flightsMoreInfoLinkFragment = headingWithMoreInfo5.getFlightsMoreInfoLinkFragment()) != null) {
            pairM108163g = m108163g(flightsMoreInfoLinkFragment);
        }
        return new FlightsGraphicPlacardModel(graphicPlacard, new MoreInfoSheet(title, listM108162f, pairM108163g));
    }

    /* renamed from: k */
    public static final Pair<String, String> m108167k(@NotNull FlightsMoreInfoLinkFragment flightsMoreInfoLinkFragment) {
        FlightsMoreInfoLinkFragment.OnFlightsExpandableBottomSheet onFlightsExpandableBottomSheet;
        FlightsMoreInfoLinkFragment.ExpandAnalytics expandAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(flightsMoreInfoLinkFragment, "<this>");
        FlightsMoreInfoLinkFragment.Sheet sheet = flightsMoreInfoLinkFragment.getSheet();
        if (sheet == null || (onFlightsExpandableBottomSheet = sheet.getOnFlightsExpandableBottomSheet()) == null || (expandAnalytics = onFlightsExpandableBottomSheet.getExpandAnalytics()) == null || (clientSideAnalytics = expandAnalytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new Pair<>(clientSideAnalytics.getReferrerId(), clientSideAnalytics.getLinkName());
    }
}
