package s32;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l10.ClientSideImpressionEventAnalyticsFragment;
import p296hp.FlightsDetailConnectionInformationFragment;
import p296hp.FlightsDetailEGDSBadgeFragment;
import p296hp.FlightsDetailEGDSStandardLinkFragment;
import p296hp.FlightsDetailEgdsTextFragment;
import p296hp.FlightsDetailJourneyDetailsBadgeFragment;
import p32.Action;
import p32.Amenity;
import p32.Analytics;
import p32.BadgeData;
import p32.ClientSideImpressionEventAnalytics;
import p32.Icon;
import p32.JourneyAmenities;
import p32.JourneyDetailsBadge;
import p32.LinkData;
import p32.Resource;
import p714wr.FlightsDetailJourneyAmenitiesFragment;

/* compiled from: FlightsDetailsMapperExtension.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u00020\t*\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhp/u1;", "Lp32/w;", PhoneLaunchActivity.TAG, "(Lhp/u1;)Lp32/w;", "Lhp/f1;", "Lp32/z;", "e", "(Lhp/f1;)Lp32/z;", "Lhp/v0;", "Lp32/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lhp/v0;)Lp32/h;", "Lhp/r;", "Lp32/t;", "d", "(Lhp/r;)Lp32/t;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s32.b */
/* loaded from: classes19.dex */
public final class C67887b {
    /* renamed from: c */
    public static final BadgeData m213152c(FlightsDetailEGDSBadgeFragment flightsDetailEGDSBadgeFragment) {
        String str;
        FlightsDetailEGDSBadgeFragment.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment;
        FlightsDetailEGDSBadgeFragment.ImpressionAnalytics impressionAnalytics2;
        ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment2;
        FlightsDetailEGDSBadgeFragment.ImpressionAnalytics impressionAnalytics3;
        ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment3;
        String linkName = null;
        String text = flightsDetailEGDSBadgeFragment != null ? flightsDetailEGDSBadgeFragment.getText() : null;
        String str2 = text == null ? "" : text;
        if (flightsDetailEGDSBadgeFragment != null && (text = flightsDetailEGDSBadgeFragment.getAccessibility()) != null) {
            str = text;
        } else if (flightsDetailEGDSBadgeFragment != null) {
            String text2 = flightsDetailEGDSBadgeFragment.getText();
            str = text2;
        } else {
            str = null;
        }
        String theme = flightsDetailEGDSBadgeFragment != null ? flightsDetailEGDSBadgeFragment.getTheme() : null;
        String str3 = theme == null ? "" : theme;
        String size = flightsDetailEGDSBadgeFragment != null ? flightsDetailEGDSBadgeFragment.getSize() : null;
        String str4 = size == null ? "" : size;
        String event = (flightsDetailEGDSBadgeFragment == null || (impressionAnalytics3 = flightsDetailEGDSBadgeFragment.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalyticsFragment3 = impressionAnalytics3.getClientSideImpressionEventAnalyticsFragment()) == null) ? null : clientSideImpressionEventAnalyticsFragment3.getEvent();
        if (event == null) {
            event = "";
        }
        String referrerId = (flightsDetailEGDSBadgeFragment == null || (impressionAnalytics2 = flightsDetailEGDSBadgeFragment.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalyticsFragment2 = impressionAnalytics2.getClientSideImpressionEventAnalyticsFragment()) == null) ? null : clientSideImpressionEventAnalyticsFragment2.getReferrerId();
        String str5 = referrerId != null ? referrerId : "";
        if (flightsDetailEGDSBadgeFragment != null && (impressionAnalytics = flightsDetailEGDSBadgeFragment.getImpressionAnalytics()) != null && (clientSideImpressionEventAnalyticsFragment = impressionAnalytics.getClientSideImpressionEventAnalyticsFragment()) != null) {
            linkName = clientSideImpressionEventAnalyticsFragment.getLinkName();
        }
        return new BadgeData(str2, str3, str, str4, new ClientSideImpressionEventAnalytics(event, str5, linkName));
    }

    /* renamed from: d */
    public static final JourneyAmenities m213153d(FlightsDetailConnectionInformationFragment flightsDetailConnectionInformationFragment) {
        FlightsDetailJourneyAmenitiesFragment flightsDetailJourneyAmenitiesFragment;
        List<FlightsDetailJourneyAmenitiesFragment.Amenity> listM255248b;
        FlightsDetailJourneyAmenitiesFragment flightsDetailJourneyAmenitiesFragment2;
        FlightsDetailJourneyAmenitiesFragment.Title title;
        EgdsStylizedText egdsStylizedText;
        FlightsDetailConnectionInformationFragment.JourneyAmenities journeyAmenities = flightsDetailConnectionInformationFragment.getFlightsConnection().getJourneyAmenities();
        ArrayList arrayList = null;
        String text = (journeyAmenities == null || (flightsDetailJourneyAmenitiesFragment2 = journeyAmenities.getFlightsDetailJourneyAmenitiesFragment()) == null || (title = flightsDetailJourneyAmenitiesFragment2.getTitle()) == null || (egdsStylizedText = title.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        if (text == null) {
            text = "";
        }
        FlightsDetailConnectionInformationFragment.JourneyAmenities journeyAmenities2 = flightsDetailConnectionInformationFragment.getFlightsConnection().getJourneyAmenities();
        if (journeyAmenities2 != null && (flightsDetailJourneyAmenitiesFragment = journeyAmenities2.getFlightsDetailJourneyAmenitiesFragment()) != null && (listM255248b = flightsDetailJourneyAmenitiesFragment.m255248b()) != null) {
            List<FlightsDetailJourneyAmenitiesFragment.Amenity> list = listM255248b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (FlightsDetailJourneyAmenitiesFragment.Amenity amenity : list) {
                Icon icon = new Icon(amenity.getFlightsIconAndLabelFragment().getIcon().getIcon().getId(), null, amenity.getFlightsIconAndLabelFragment().getIcon().getIcon().getToken(), amenity.getFlightsIconAndLabelFragment().getIcon().getIcon().getDescription(), null, false, null, null);
                String title2 = amenity.getFlightsIconAndLabelFragment().getIcon().getIcon().getTitle();
                if (title2 == null) {
                    title2 = "";
                }
                arrayList.add(new Amenity(icon, title2, amenity.getFlightsIconAndLabelFragment().getIcon().getIcon().getDescription()));
            }
        }
        return new JourneyAmenities(text, arrayList);
    }

    /* renamed from: e */
    public static final LinkData m213154e(FlightsDetailEGDSStandardLinkFragment flightsDetailEGDSStandardLinkFragment) {
        com.bex.graphqlmodels.egds.fragment.Icon icon;
        FlightsDetailEGDSStandardLinkFragment.StandardLinkIcon standardLinkIcon = flightsDetailEGDSStandardLinkFragment.getStandardLinkIcon();
        String id4 = (standardLinkIcon == null || (icon = standardLinkIcon.getIcon()) == null) ? null : icon.getId();
        Intrinsics.m123812g(id4);
        return new LinkData(new Icon(id4, flightsDetailEGDSStandardLinkFragment.getStandardLinkIcon().getIcon().getSize(), flightsDetailEGDSStandardLinkFragment.getStandardLinkIcon().getIcon().getToken(), flightsDetailEGDSStandardLinkFragment.getStandardLinkIcon().getIcon().getDescription(), new Action(flightsDetailEGDSStandardLinkFragment.getAction().getUILinkActionFragment().getAccessibility(), new Analytics(flightsDetailEGDSStandardLinkFragment.getAction().getUILinkActionFragment().getAnalytics().getReferrerId(), flightsDetailEGDSStandardLinkFragment.getAction().getUILinkActionFragment().getAnalytics().getLinkName()), new Resource(flightsDetailEGDSStandardLinkFragment.getAction().getUILinkActionFragment().getResource().getValue()), flightsDetailEGDSStandardLinkFragment.getAction().getUILinkActionFragment().getTarget(), flightsDetailEGDSStandardLinkFragment.getAction().getUILinkActionFragment().getUseRelativePath()), flightsDetailEGDSStandardLinkFragment.getDisabled(), flightsDetailEGDSStandardLinkFragment.getText(), flightsDetailEGDSStandardLinkFragment.getIconPosition()), flightsDetailEGDSStandardLinkFragment.getSize());
    }

    /* renamed from: f */
    public static final JourneyDetailsBadge m213155f(FlightsDetailJourneyDetailsBadgeFragment flightsDetailJourneyDetailsBadgeFragment) {
        FlightsDetailEGDSStandardLinkFragment flightsDetailEGDSStandardLinkFragment;
        FlightsDetailEgdsTextFragment flightsDetailEgdsTextFragment;
        FlightsDetailEgdsTextFragment.OnEGDSPlainText onEGDSPlainText;
        FlightsDetailJourneyDetailsBadgeFragment.Label label = flightsDetailJourneyDetailsBadgeFragment.getLabel();
        LinkData linkDataM213154e = null;
        String text = (label == null || (flightsDetailEgdsTextFragment = label.getFlightsDetailEgdsTextFragment()) == null || (onEGDSPlainText = flightsDetailEgdsTextFragment.getOnEGDSPlainText()) == null) ? null : onEGDSPlainText.getText();
        if (text == null) {
            text = "";
        }
        FlightsDetailJourneyDetailsBadgeFragment.Link link = flightsDetailJourneyDetailsBadgeFragment.getLink();
        if (link != null && (flightsDetailEGDSStandardLinkFragment = link.getFlightsDetailEGDSStandardLinkFragment()) != null) {
            linkDataM213154e = m213154e(flightsDetailEGDSStandardLinkFragment);
        }
        return new JourneyDetailsBadge(text, linkDataM213154e, m213152c(flightsDetailJourneyDetailsBadgeFragment.getBadge().getFlightsDetailEGDSBadgeFragment()));
    }
}
