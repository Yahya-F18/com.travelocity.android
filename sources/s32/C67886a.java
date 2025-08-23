package s32;

import c32.FlightEGDSImageRemoteData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.cl0;
import md0.s11;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailAdditionalInformationFragment;
import p296hp.FlightsDetailClientActionFragment;
import p296hp.FlightsDetailClientSideAnalytics;
import p296hp.FlightsDetailConnectionInformationFragment;
import p296hp.FlightsDetailCoordinateInformationSearch;
import p296hp.FlightsDetailDetailPills;
import p296hp.FlightsDetailDialogTriggerTypeFragment;
import p296hp.FlightsDetailEGDSPlainText;
import p296hp.FlightsDetailInterlineFragment;
import p296hp.FlightsDetailJourneyDetailsBadgeFragment;
import p296hp.FlightsDetailJourneyDetailsFragment;
import p296hp.FlightsDetailJourneyInformationFragment;
import p296hp.FlightsDetailJourneySectionFragment;
import p296hp.FlightsDetailLabelAndValueFragment;
import p296hp.FlightsDetailMarkPhrasesFragment;
import p296hp.FlightsDetailStandardFareWithNoFareDetailsFragment;
import p32.ActionButtonData;
import p32.AirLineInfo;
import p32.AirlineDetail;
import p32.AirportDetails;
import p32.DetailList;
import p32.FlightsConnection;
import p32.FlightsIconAndLabel;
import p32.FlightsLabelAndValue;
import p32.FlightsLinkAndLabel;
import p32.Icon;
import p32.InterLineMessage;
import p32.JourneyAmenities;
import p32.JourneyConnectionInformation;
import p32.JourneyDateAndTime;
import p32.JourneyInfoSection;
import p32.JourneySections;
import p32.Pill;
import p32.SubText;
import p32.TimeLineInfo;
import p714wr.EGDSStylizedTextFragment;
import p714wr.FlightExperienceActionLinkFragment;
import p714wr.FlightResourceLinkActionFragment;
import p714wr.FlightsIconAndLabelFragment;
import re.IconFragment;

/* compiled from: FlightsDetailsMapperExtension.kt */
@Metadata(m122959d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\b\u0012\u0004\u0012\u00020\r0\u0004¢\u0006\u0004\b\u000e\u0010\bJ\u0011\u0010\u0011\u001a\u00020\u0010*\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0015\u001a\u00020\u0014*\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u0006*\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u0006*\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010 \u001a\u00020\u0018*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\u0004*\b\u0012\u0004\u0012\u00020\"0\u0004H\u0002¢\u0006\u0004\b$\u0010\bJ\u001b\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0004*\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b'\u0010(J\u0015\u0010+\u001a\u0004\u0018\u00010**\u00020)H\u0002¢\u0006\u0004\b+\u0010,J\u0013\u0010/\u001a\u00020.*\u00020-H\u0002¢\u0006\u0004\b/\u00100J\u0013\u00103\u001a\u000202*\u000201H\u0002¢\u0006\u0004\b3\u00104J\u0013\u00106\u001a\u000205*\u00020%H\u0002¢\u0006\u0004\b6\u00107J\u0013\u00109\u001a\u000208*\u00020%H\u0002¢\u0006\u0004\b9\u0010:J\u001f\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u0004*\b\u0012\u0004\u0012\u00020;0\u0004H\u0002¢\u0006\u0004\b=\u0010\bJ\u0013\u0010@\u001a\u00020?*\u00020>H\u0002¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020**\u0004\u0018\u00010BH\u0002¢\u0006\u0004\bC\u0010DJ\u0013\u0010F\u001a\u00020E*\u00020%H\u0002¢\u0006\u0004\bF\u0010GJ\u0013\u0010J\u001a\u00020I*\u00020HH\u0002¢\u0006\u0004\bJ\u0010K¨\u0006L"}, m122960d2 = {"Ls32/a;", "", "<init>", "()V", "", "Lhp/z1$c;", "Lp32/y;", "g", "(Ljava/util/List;)Ljava/util/List;", "Lhp/h0;", "Lp32/a0;", "s", "(Lhp/h0;)Lp32/a0;", "Lhp/j2$d;", PhoneLaunchActivity.TAG, "Lhp/z1$e;", "Lp32/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lhp/z1$e;)Lp32/b;", "Lhp/q1;", "Lp32/s;", "n", "(Lhp/q1;)Lp32/s;", "Lhp/h0$c;", "Lke/l;", "i", "(Lhp/h0$c;)Lke/l;", "q", "(Lhp/z1$c;)Lp32/y;", "r", "(Lhp/j2$d;)Lp32/y;", "Lhp/o;", "h", "(Lhp/o;)Lke/l;", "Lhp/r2$a;", "Lp32/u;", "o", "Lhp/r;", "Lp32/p;", "l", "(Lhp/r;)Ljava/util/List;", "Lhp/c;", "Lp32/n;", "b", "(Lhp/c;)Lp32/n;", "Lwr/h1;", "Lp32/c0;", "t", "(Lwr/h1;)Lp32/c0;", "Lwr/v8$b;", "Lp32/r;", "m", "(Lwr/v8$b;)Lp32/r;", "Lp32/x;", "p", "(Lhp/r;)Lp32/x;", "Lp32/m;", "j", "(Lhp/r;)Lp32/m;", "Lhp/r$e;", "Lp32/k;", "e", "Lhp/r$g;", "Lp32/d0;", "u", "(Lhp/r$g;)Lp32/d0;", "Lwr/v8;", "k", "(Lwr/v8;)Lp32/n;", "Lp32/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lhp/r;)Lp32/c;", "Lhp/x2;", "Lp32/d;", "d", "(Lhp/x2;)Lp32/d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s32.a */
/* loaded from: classes19.dex */
public final class C67886a {

    /* renamed from: a */
    @NotNull
    public static final C67886a f271430a = new C67886a();

    @NotNull
    /* renamed from: a */
    public final ActionButtonData m213129a(@NotNull FlightsDetailJourneyDetailsFragment.Trigger trigger) {
        String accessibility;
        cl0 style;
        s11 width;
        FlightsDetailDialogTriggerTypeFragment.ClientAction clientAction;
        FlightsDetailClientActionFragment flightsDetailClientActionFragment;
        List<FlightsDetailClientActionFragment.AnalyticsList> listM96605b;
        FlightsDetailClientActionFragment.AnalyticsList analyticsList;
        FlightsDetailClientSideAnalytics flightsDetailClientSideAnalytics;
        Intrinsics.checkNotNullParameter(trigger, "<this>");
        FlightsDetailDialogTriggerTypeFragment.OnFlightsExperienceActionButton onFlightsExperienceActionButton = trigger.getFlightsDetailExperienceDialogTriggerFragment().getTrigger().getFlightsDetailDialogTriggerTypeFragment().getOnFlightsExperienceActionButton();
        ClientSideAnalytics clientSideAnalyticsM213136h = (onFlightsExperienceActionButton == null || (clientAction = onFlightsExperienceActionButton.getClientAction()) == null || (flightsDetailClientActionFragment = clientAction.getFlightsDetailClientActionFragment()) == null || (listM96605b = flightsDetailClientActionFragment.m96605b()) == null || (analyticsList = (FlightsDetailClientActionFragment.AnalyticsList) CollectionsKt.m123365x0(listM96605b, 0)) == null || (flightsDetailClientSideAnalytics = analyticsList.getFlightsDetailClientSideAnalytics()) == null) ? null : m213136h(flightsDetailClientSideAnalytics);
        String primary = onFlightsExperienceActionButton != null ? onFlightsExperienceActionButton.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        if (onFlightsExperienceActionButton == null || (accessibility = onFlightsExperienceActionButton.getAccessibility()) == null) {
            String primary2 = onFlightsExperienceActionButton != null ? onFlightsExperienceActionButton.getPrimary() : null;
            accessibility = primary2 == null ? "" : primary2;
        }
        Boolean bool = Boolean.FALSE;
        if (onFlightsExperienceActionButton == null || (style = onFlightsExperienceActionButton.getStyle()) == null) {
            style = cl0.f189242g;
        }
        cl0 cl0Var = style;
        if (onFlightsExperienceActionButton == null || (width = onFlightsExperienceActionButton.getWidth()) == null) {
            width = s11.f199553h;
        }
        return new ActionButtonData(primary, accessibility, bool, cl0Var, width, clientSideAnalyticsM213136h);
    }

    /* renamed from: b */
    public final FlightsIconAndLabel m213130b(FlightsDetailAdditionalInformationFragment flightsDetailAdditionalInformationFragment) {
        FlightsIconAndLabelFragment flightsIconAndLabelFragment;
        EGDSStylizedTextFragment eGDSStylizedTextFragment;
        FlightsDetailAdditionalInformationFragment.LayoverInfo layoverInfo = flightsDetailAdditionalInformationFragment.getLayoverInfo();
        SubText subTextM213148t = null;
        if (layoverInfo == null || (flightsIconAndLabelFragment = layoverInfo.getFlightsIconAndLabelFragment()) == null) {
            return null;
        }
        C67886a c67886a = f271430a;
        Icon iconM213141m = c67886a.m213141m(flightsIconAndLabelFragment.getIcon());
        String label = flightsIconAndLabelFragment.getLabel();
        FlightsIconAndLabelFragment.SubText subText = flightsIconAndLabelFragment.getSubText();
        if (subText != null && (eGDSStylizedTextFragment = subText.getEGDSStylizedTextFragment()) != null) {
            subTextM213148t = c67886a.m213148t(eGDSStylizedTextFragment);
        }
        return new FlightsIconAndLabel(flightsIconAndLabelFragment.getAccessibility(), iconM213141m, label, subTextM213148t);
    }

    /* renamed from: c */
    public final AirLineInfo m213131c(FlightsDetailConnectionInformationFragment flightsDetailConnectionInformationFragment) {
        ArrayList arrayList;
        FlightsDetailMarkPhrasesFragment flightsDetailMarkPhrasesFragment;
        List<FlightsDetailMarkPhrasesFragment.Text> listM96480c;
        FlightsDetailMarkPhrasesFragment.Text text;
        List<FlightsDetailMarkPhrasesFragment.Text> listM96480c2;
        FlightsDetailConnectionInformationFragment.AirlineDetails airlineDetails = flightsDetailConnectionInformationFragment.getFlightsConnection().getAirlineDetails();
        String accessibility = null;
        FlightsDetailMarkPhrasesFragment flightsDetailMarkPhrasesFragment2 = airlineDetails != null ? airlineDetails.getFlightsDetailMarkPhrasesFragment() : null;
        if (flightsDetailMarkPhrasesFragment2 == null || (listM96480c2 = flightsDetailMarkPhrasesFragment2.m96480c()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            Iterator<T> it = listM96480c2.iterator();
            while (it.hasNext()) {
                List<FlightsDetailMarkPhrasesFragment.Item> listM96487c = ((FlightsDetailMarkPhrasesFragment.Text) it.next()).m96487c();
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM96487c, 10));
                Iterator<T> it4 = listM96487c.iterator();
                while (it4.hasNext()) {
                    arrayList2.add(((FlightsDetailMarkPhrasesFragment.Item) it4.next()).getFlightsDetailPhrasePartFragment().getText());
                }
                C41068k.m123544E(arrayList, arrayList2);
            }
        }
        String str = arrayList != null ? (String) CollectionsKt.m123365x0(arrayList, 0) : null;
        String str2 = str == null ? "" : str;
        String str3 = arrayList != null ? (String) CollectionsKt.m123365x0(arrayList, 1) : null;
        String str4 = str3 == null ? "" : str3;
        FlightsDetailMarkPhrasesFragment.Mark mark = flightsDetailMarkPhrasesFragment2 != null ? flightsDetailMarkPhrasesFragment2.getMark() : null;
        String completeText = (flightsDetailMarkPhrasesFragment2 == null || (listM96480c = flightsDetailMarkPhrasesFragment2.m96480c()) == null || (text = (FlightsDetailMarkPhrasesFragment.Text) CollectionsKt.m123365x0(listM96480c, 1)) == null) ? null : text.getCompleteText();
        List<FlightsDetailConnectionInformationFragment.DetailList> listM96715f = flightsDetailConnectionInformationFragment.getFlightsConnection().m96715f();
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM96715f, 10));
        Iterator<T> it5 = listM96715f.iterator();
        while (it5.hasNext()) {
            arrayList3.add(f271430a.m213132d(((FlightsDetailConnectionInformationFragment.DetailList) it5.next()).getFlightsDetailLabelAndValueFragment()));
        }
        FlightsDetailConnectionInformationFragment.AirlineDetails airlineDetails2 = flightsDetailConnectionInformationFragment.getFlightsConnection().getAirlineDetails();
        if (airlineDetails2 != null && (flightsDetailMarkPhrasesFragment = airlineDetails2.getFlightsDetailMarkPhrasesFragment()) != null) {
            accessibility = flightsDetailMarkPhrasesFragment.getAccessibility();
        }
        return new AirLineInfo(str2, str4, mark, completeText, arrayList3, accessibility);
    }

    /* renamed from: d */
    public final AirlineDetail m213132d(FlightsDetailLabelAndValueFragment flightsDetailLabelAndValueFragment) {
        return new AirlineDetail(new FlightsLabelAndValue(flightsDetailLabelAndValueFragment.getLabel(), flightsDetailLabelAndValueFragment.getValue(), flightsDetailLabelAndValueFragment.getAccessibilityMessage()));
    }

    /* renamed from: e */
    public final List<DetailList> m213133e(List<FlightsDetailConnectionInformationFragment.DetailList> list) {
        List<FlightsDetailConnectionInformationFragment.DetailList> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (FlightsDetailConnectionInformationFragment.DetailList detailList : list2) {
            arrayList.add(new DetailList(detailList.getFlightsDetailLabelAndValueFragment().getLabel(), detailList.getFlightsDetailLabelAndValueFragment().getValue(), detailList.getFlightsDetailLabelAndValueFragment().getAccessibilityMessage()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f */
    public final List<JourneySections> m213134f(@NotNull List<FlightsDetailJourneyInformationFragment.JourneySection> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<FlightsDetailJourneyInformationFragment.JourneySection> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(f271430a.m213146r((FlightsDetailJourneyInformationFragment.JourneySection) it.next()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g */
    public final List<JourneySections> m213135g(@NotNull List<FlightsDetailJourneyDetailsFragment.JourneySection> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<FlightsDetailJourneyDetailsFragment.JourneySection> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(f271430a.m213145q((FlightsDetailJourneyDetailsFragment.JourneySection) it.next()));
        }
        return arrayList;
    }

    /* renamed from: h */
    public final ClientSideAnalytics m213136h(FlightsDetailClientSideAnalytics flightsDetailClientSideAnalytics) {
        return new ClientSideAnalytics(flightsDetailClientSideAnalytics.getLinkName(), flightsDetailClientSideAnalytics.getReferrerId(), vr0.f205000g);
    }

    /* renamed from: i */
    public final ClientSideAnalytics m213137i(FlightsDetailDetailPills.SelectAnalytic selectAnalytic) {
        return new ClientSideAnalytics(selectAnalytic.getFlightsClientSideAnalyticsFragment().getLinkName(), selectAnalytic.getFlightsClientSideAnalyticsFragment().getReferrerId(), selectAnalytic.getFlightsClientSideAnalyticsFragment().getEventType());
    }

    /* renamed from: j */
    public final FlightsConnection m213138j(FlightsDetailConnectionInformationFragment flightsDetailConnectionInformationFragment) {
        FlightsDetailJourneyDetailsBadgeFragment flightsDetailJourneyDetailsBadgeFragment;
        List<DetailList> listM213133e = m213133e(flightsDetailConnectionInformationFragment.getFlightsConnection().m96715f());
        FlightsDetailConnectionInformationFragment.Badge badge = (FlightsDetailConnectionInformationFragment.Badge) CollectionsKt.m123365x0(flightsDetailConnectionInformationFragment.getFlightsConnection().m96712c(), 0);
        return new FlightsConnection(listM213133e, m213140l(flightsDetailConnectionInformationFragment), (badge == null || (flightsDetailJourneyDetailsBadgeFragment = badge.getFlightsDetailJourneyDetailsBadgeFragment()) == null) ? null : C67887b.m213155f(flightsDetailJourneyDetailsBadgeFragment));
    }

    /* renamed from: k */
    public final FlightsIconAndLabel m213139k(FlightsIconAndLabelFragment flightsIconAndLabelFragment) {
        FlightsIconAndLabelFragment.SubText subText;
        EGDSStylizedTextFragment eGDSStylizedTextFragment;
        FlightsIconAndLabelFragment.Icon icon;
        SubText subTextM213148t = null;
        Icon iconM213141m = (flightsIconAndLabelFragment == null || (icon = flightsIconAndLabelFragment.getIcon()) == null) ? null : m213141m(icon);
        String accessibility = flightsIconAndLabelFragment != null ? flightsIconAndLabelFragment.getAccessibility() : null;
        String label = flightsIconAndLabelFragment != null ? flightsIconAndLabelFragment.getLabel() : null;
        if (label == null) {
            label = "";
        }
        if (flightsIconAndLabelFragment != null && (subText = flightsIconAndLabelFragment.getSubText()) != null && (eGDSStylizedTextFragment = subText.getEGDSStylizedTextFragment()) != null) {
            subTextM213148t = m213148t(eGDSStylizedTextFragment);
        }
        return new FlightsIconAndLabel(accessibility, iconM213141m, label, subTextM213148t);
    }

    /* renamed from: l */
    public final List<FlightsLinkAndLabel> m213140l(FlightsDetailConnectionInformationFragment flightsDetailConnectionInformationFragment) {
        FlightsDetailConnectionInformationFragment.FlightsConnection flightsConnection;
        List<FlightsDetailConnectionInformationFragment.FlightInfoLink> listM96718i;
        IconFragment iconFragment;
        FlightResourceLinkActionFragment.Resource resource;
        if (flightsDetailConnectionInformationFragment == null || (flightsConnection = flightsDetailConnectionInformationFragment.getFlightsConnection()) == null || (listM96718i = flightsConnection.m96718i()) == null) {
            return C41063f.m123527n();
        }
        List<FlightsDetailConnectionInformationFragment.FlightInfoLink> list = listM96718i;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (FlightsDetailConnectionInformationFragment.FlightInfoLink flightInfoLink : list) {
            String text = flightInfoLink.getFlightsLabelAndLinkFragment().getLabel().getEgdsSpannableText().getText();
            FlightResourceLinkActionFragment flightResourceLinkActionFragment = flightInfoLink.getFlightsLabelAndLinkFragment().getLinkInfo().getFlightExperienceActionLinkFragment().getClientAction().getFlightResourceLinkActionFragment();
            String value = (flightResourceLinkActionFragment == null || (resource = flightResourceLinkActionFragment.getResource()) == null) ? null : resource.getValue();
            String str = value == null ? "" : value;
            String text2 = flightInfoLink.getFlightsLabelAndLinkFragment().getLabel().getEgdsSpannableText().getText();
            String accessibility = flightInfoLink.getFlightsLabelAndLinkFragment().getLinkInfo().getFlightExperienceActionLinkFragment().getAccessibility();
            String str2 = accessibility == null ? "" : accessibility;
            List<FlightExperienceActionLinkFragment.EgcsOnClickAnalytic> listM254983d = flightInfoLink.getFlightsLabelAndLinkFragment().getLinkInfo().getFlightExperienceActionLinkFragment().m254983d();
            String primary = flightInfoLink.getFlightsLabelAndLinkFragment().getLinkInfo().getFlightExperienceActionLinkFragment().getPrimary();
            String str3 = primary == null ? "" : primary;
            FlightExperienceActionLinkFragment.Icon icon = flightInfoLink.getFlightsLabelAndLinkFragment().getLinkInfo().getFlightExperienceActionLinkFragment().getIcon();
            String token = (icon == null || (iconFragment = icon.getIconFragment()) == null) ? null : iconFragment.getToken();
            if (token == null) {
                token = "";
            }
            FlightResourceLinkActionFragment flightResourceLinkActionFragment2 = flightInfoLink.getFlightsLabelAndLinkFragment().getLinkInfo().getFlightExperienceActionLinkFragment().getClientAction().getFlightResourceLinkActionFragment();
            List<FlightResourceLinkActionFragment.EgcsAnalytic> listM254135b = flightResourceLinkActionFragment2 != null ? flightResourceLinkActionFragment2.m254135b() : null;
            if (listM254135b == null) {
                listM254135b = C41063f.m123527n();
            }
            arrayList.add(new FlightsLinkAndLabel(text, text2, str, token, str3, str2, listM254983d, listM254135b));
        }
        return arrayList;
    }

    /* renamed from: m */
    public final Icon m213141m(FlightsIconAndLabelFragment.Icon icon) {
        return new Icon(icon.getIcon().getId(), icon.getIcon().getSize(), icon.getIcon().getToken(), icon.getIcon().getDescription(), null, false, null, null, 32, null);
    }

    @NotNull
    /* renamed from: n */
    public final InterLineMessage m213142n(@NotNull FlightsDetailInterlineFragment flightsDetailInterlineFragment) {
        Intrinsics.checkNotNullParameter(flightsDetailInterlineFragment, "<this>");
        String heading = flightsDetailInterlineFragment.getHeading();
        if (heading == null) {
            heading = "";
        }
        FlightEGDSImageRemoteData flightEGDSImageRemoteData = new FlightEGDSImageRemoteData(flightsDetailInterlineFragment.getImage().getImage().m120543g(), flightsDetailInterlineFragment.getImageSize().getRawValue(), null, 4, null);
        List<FlightsDetailInterlineFragment.OnViewedAnalyticsList> listM96688d = flightsDetailInterlineFragment.m96688d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM96688d, 10));
        Iterator<T> it = listM96688d.iterator();
        while (it.hasNext()) {
            arrayList.add(((FlightsDetailInterlineFragment.OnViewedAnalyticsList) it.next()).getClientSideAnalytics());
        }
        return new InterLineMessage(heading, flightEGDSImageRemoteData, arrayList);
    }

    /* renamed from: o */
    public final List<JourneyConnectionInformation> m213143o(List<FlightsDetailJourneySectionFragment.JourneyConnectionInformation> list) {
        FlightsDetailAdditionalInformationFragment flightsDetailAdditionalInformationFragment;
        FlightsDetailConnectionInformationFragment flightsDetailConnectionInformationFragment;
        FlightsDetailConnectionInformationFragment flightsDetailConnectionInformationFragment2;
        FlightsDetailConnectionInformationFragment flightsDetailConnectionInformationFragment3;
        List<FlightsDetailJourneySectionFragment.JourneyConnectionInformation> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (FlightsDetailJourneySectionFragment.JourneyConnectionInformation journeyConnectionInformation : list2) {
            FlightsDetailJourneySectionFragment.OnFlightsConnectionInformation onFlightsConnectionInformation = journeyConnectionInformation.getOnFlightsConnectionInformation();
            FlightsIconAndLabel flightsIconAndLabelM213130b = null;
            JourneyInfoSection journeyInfoSectionM213144p = (onFlightsConnectionInformation == null || (flightsDetailConnectionInformationFragment3 = onFlightsConnectionInformation.getFlightsDetailConnectionInformationFragment()) == null) ? null : f271430a.m213144p(flightsDetailConnectionInformationFragment3);
            FlightsDetailJourneySectionFragment.OnFlightsConnectionInformation onFlightsConnectionInformation2 = journeyConnectionInformation.getOnFlightsConnectionInformation();
            FlightsConnection flightsConnectionM213138j = (onFlightsConnectionInformation2 == null || (flightsDetailConnectionInformationFragment2 = onFlightsConnectionInformation2.getFlightsDetailConnectionInformationFragment()) == null) ? null : f271430a.m213138j(flightsDetailConnectionInformationFragment2);
            FlightsDetailJourneySectionFragment.OnFlightsConnectionInformation onFlightsConnectionInformation3 = journeyConnectionInformation.getOnFlightsConnectionInformation();
            JourneyAmenities journeyAmenitiesM213153d = (onFlightsConnectionInformation3 == null || (flightsDetailConnectionInformationFragment = onFlightsConnectionInformation3.getFlightsDetailConnectionInformationFragment()) == null) ? null : C67887b.m213153d(flightsDetailConnectionInformationFragment);
            FlightsDetailJourneySectionFragment.OnAdditionalInformation onAdditionalInformation = journeyConnectionInformation.getOnAdditionalInformation();
            if (onAdditionalInformation != null && (flightsDetailAdditionalInformationFragment = onAdditionalInformation.getFlightsDetailAdditionalInformationFragment()) != null) {
                flightsIconAndLabelM213130b = f271430a.m213130b(flightsDetailAdditionalInformationFragment);
            }
            arrayList.add(new JourneyConnectionInformation(journeyInfoSectionM213144p, flightsConnectionM213138j, journeyAmenitiesM213153d, flightsIconAndLabelM213130b));
        }
        return arrayList;
    }

    /* renamed from: p */
    public final JourneyInfoSection m213144p(FlightsDetailConnectionInformationFragment flightsDetailConnectionInformationFragment) {
        return new JourneyInfoSection(m213131c(flightsDetailConnectionInformationFragment), m213149u(flightsDetailConnectionInformationFragment.getFlightsConnection()));
    }

    /* renamed from: q */
    public final JourneySections m213145q(FlightsDetailJourneyDetailsFragment.JourneySection journeySection) {
        FlightsDetailEGDSPlainText flightsDetailEGDSPlainText;
        FlightsDetailJourneySectionFragment.SectionLabel sectionLabel = journeySection.getFlightsDetailJourneySectionFragment().getSectionLabel();
        return new JourneySections((sectionLabel == null || (flightsDetailEGDSPlainText = sectionLabel.getFlightsDetailEGDSPlainText()) == null) ? null : flightsDetailEGDSPlainText.getText(), m213143o(journeySection.getFlightsDetailJourneySectionFragment().m96726a()));
    }

    /* renamed from: r */
    public final JourneySections m213146r(FlightsDetailJourneyInformationFragment.JourneySection journeySection) {
        FlightsDetailEGDSPlainText flightsDetailEGDSPlainText;
        FlightsDetailJourneySectionFragment.SectionLabel sectionLabel = journeySection.getFlightsDetailJourneySectionFragment().getSectionLabel();
        return new JourneySections((sectionLabel == null || (flightsDetailEGDSPlainText = sectionLabel.getFlightsDetailEGDSPlainText()) == null) ? null : flightsDetailEGDSPlainText.getText(), m213143o(journeySection.getFlightsDetailJourneySectionFragment().m96726a()));
    }

    /* renamed from: s */
    public final Pill m213147s(@NotNull FlightsDetailDetailPills flightsDetailDetailPills) {
        List<FlightsDetailJourneyInformationFragment.JourneySection> listM96580c;
        List<JourneySections> listM213134f;
        FlightsDetailInterlineFragment flightsDetailInterlineFragment;
        FlightsDetailStandardFareWithNoFareDetailsFragment.FlightsJourneyInformation flightsJourneyInformation;
        FlightsDetailJourneyInformationFragment flightsDetailJourneyInformationFragment;
        Intrinsics.checkNotNullParameter(flightsDetailDetailPills, "<this>");
        FlightsDetailStandardFareWithNoFareDetailsFragment flightsDetailStandardFareWithNoFareDetailsFragment = flightsDetailDetailPills.getContent().getFlightsDetailSelectedJourneyDetailsFragment().getFlightsDetailStandardFareWithNoFareDetailsFragment();
        FlightsDetailJourneyInformationFragment.FlightJourneyDetails flightJourneyDetails = (flightsDetailStandardFareWithNoFareDetailsFragment == null || (flightsJourneyInformation = flightsDetailStandardFareWithNoFareDetailsFragment.getFlightsJourneyInformation()) == null || (flightsDetailJourneyInformationFragment = flightsJourneyInformation.getFlightsDetailJourneyInformationFragment()) == null) ? null : flightsDetailJourneyInformationFragment.getFlightJourneyDetails();
        if (flightJourneyDetails == null || (listM96580c = flightJourneyDetails.m96580c()) == null || (listM213134f = m213134f(listM96580c)) == null) {
            return null;
        }
        String id4 = flightsDetailDetailPills.getId();
        String completeText = ((FlightsDetailMarkPhrasesFragment.Text) CollectionsKt.m123361v0(flightsDetailDetailPills.getPrimary().getFlightsDetailMarkPhrasesFragment().m96480c())).getCompleteText();
        FlightsDetailMarkPhrasesFragment.Mark mark = flightsDetailDetailPills.getPrimary().getFlightsDetailMarkPhrasesFragment().getMark();
        String accessibility = flightsDetailDetailPills.getPrimary().getFlightsDetailMarkPhrasesFragment().getAccessibility();
        C67886a c67886a = f271430a;
        ClientSideAnalytics clientSideAnalyticsM213137i = c67886a.m213137i((FlightsDetailDetailPills.SelectAnalytic) CollectionsKt.m123361v0(flightsDetailDetailPills.m96536e()));
        FlightsDetailJourneyInformationFragment.InterlineBannerDetails interlineBannerDetails = flightJourneyDetails.getInterlineBannerDetails();
        InterLineMessage interLineMessageM213142n = (interlineBannerDetails == null || (flightsDetailInterlineFragment = interlineBannerDetails.getFlightsDetailInterlineFragment()) == null) ? null : c67886a.m213142n(flightsDetailInterlineFragment);
        FlightsDetailJourneyInformationFragment.SustainabilityInfo sustainabilityInfo = flightJourneyDetails.getSustainabilityInfo();
        return new Pill(listM213134f, id4, completeText, mark, accessibility, clientSideAnalyticsM213137i, interLineMessageM213142n, sustainabilityInfo != null ? sustainabilityInfo.getFlightsSustainabilityCard() : null);
    }

    /* renamed from: t */
    public final SubText m213148t(EGDSStylizedTextFragment eGDSStylizedTextFragment) {
        return new SubText(eGDSStylizedTextFragment.getText(), eGDSStylizedTextFragment.getTheme(), eGDSStylizedTextFragment.getWeight());
    }

    /* renamed from: u */
    public final TimeLineInfo m213149u(FlightsDetailConnectionInformationFragment.FlightsConnection flightsConnection) {
        FlightsDetailEGDSPlainText flightsDetailEGDSPlainText;
        FlightsDetailEGDSPlainText flightsDetailEGDSPlainText2;
        String text = flightsConnection.getConnectionArrival().getFlightsDetailCoordinateInformationSearch().getTitleAndAccessibilityMessage().getText();
        String subtitle = flightsConnection.getConnectionArrival().getFlightsDetailCoordinateInformationSearch().getSubtitle();
        FlightsDetailCoordinateInformationSearch.Terminal terminal = flightsConnection.getConnectionArrival().getFlightsDetailCoordinateInformationSearch().getTerminal();
        String text2 = (terminal == null || (flightsDetailEGDSPlainText2 = terminal.getFlightsDetailEGDSPlainText()) == null) ? null : flightsDetailEGDSPlainText2.getText();
        boolean isLayoverAirport = flightsConnection.getConnectionArrival().getFlightsDetailCoordinateInformationSearch().getIsLayoverAirport();
        List<FlightsDetailCoordinateInformationSearch.JourneyDateTime> listM96439b = flightsConnection.getConnectionArrival().getFlightsDetailCoordinateInformationSearch().m96439b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM96439b, 10));
        Iterator<T> it = listM96439b.iterator();
        while (it.hasNext()) {
            arrayList.add(((FlightsDetailCoordinateInformationSearch.JourneyDateTime) it.next()).getFlightDetailEGDSStylizedText());
        }
        JourneyDateAndTime journeyDateAndTime = new JourneyDateAndTime(arrayList);
        String flightsMessageAndAccessibilityA11yMessage = flightsConnection.getConnectionArrival().getFlightsDetailCoordinateInformationSearch().getTitleAndAccessibilityMessage().getFlightsMessageAndAccessibilityA11yMessage();
        FlightsDetailCoordinateInformationSearch.FlightDetailsWarningInfo flightDetailsWarningInfo = flightsConnection.getConnectionArrival().getFlightsDetailCoordinateInformationSearch().getFlightDetailsWarningInfo();
        AirportDetails airportDetails = new AirportDetails(text, subtitle, text2, isLayoverAirport, flightsMessageAndAccessibilityA11yMessage, journeyDateAndTime, m213139k(flightDetailsWarningInfo != null ? flightDetailsWarningInfo.getFlightsIconAndLabelFragment() : null));
        String text3 = flightsConnection.getConnectionDeparture().getFlightsDetailCoordinateInformationSearch().getTitleAndAccessibilityMessage().getText();
        String subtitle2 = flightsConnection.getConnectionDeparture().getFlightsDetailCoordinateInformationSearch().getSubtitle();
        FlightsDetailCoordinateInformationSearch.Terminal terminal2 = flightsConnection.getConnectionDeparture().getFlightsDetailCoordinateInformationSearch().getTerminal();
        String text4 = (terminal2 == null || (flightsDetailEGDSPlainText = terminal2.getFlightsDetailEGDSPlainText()) == null) ? null : flightsDetailEGDSPlainText.getText();
        boolean isLayoverAirport2 = flightsConnection.getConnectionDeparture().getFlightsDetailCoordinateInformationSearch().getIsLayoverAirport();
        List<FlightsDetailCoordinateInformationSearch.JourneyDateTime> listM96439b2 = flightsConnection.getConnectionDeparture().getFlightsDetailCoordinateInformationSearch().m96439b();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM96439b2, 10));
        Iterator<T> it4 = listM96439b2.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((FlightsDetailCoordinateInformationSearch.JourneyDateTime) it4.next()).getFlightDetailEGDSStylizedText());
        }
        JourneyDateAndTime journeyDateAndTime2 = new JourneyDateAndTime(arrayList2);
        String flightsMessageAndAccessibilityA11yMessage2 = flightsConnection.getConnectionDeparture().getFlightsDetailCoordinateInformationSearch().getTitleAndAccessibilityMessage().getFlightsMessageAndAccessibilityA11yMessage();
        FlightsDetailCoordinateInformationSearch.FlightDetailsWarningInfo flightDetailsWarningInfo2 = flightsConnection.getConnectionDeparture().getFlightsDetailCoordinateInformationSearch().getFlightDetailsWarningInfo();
        return new TimeLineInfo(airportDetails, new AirportDetails(text3, subtitle2, text4, isLayoverAirport2, flightsMessageAndAccessibilityA11yMessage2, journeyDateAndTime2, m213139k(flightDetailsWarningInfo2 != null ? flightDetailsWarningInfo2.getFlightsIconAndLabelFragment() : null)), flightsConnection.getDuration(), flightsConnection.getDurationAccessibilityMessage());
    }
}
