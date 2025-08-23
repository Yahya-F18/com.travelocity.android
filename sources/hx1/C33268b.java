package hx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jx1.DealsSearchFormData;
import ke.ClientSideAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;
import q10.EGDSOpenTravelerSelectorActionFragment;
import q10.EgdsSearchFormTravelersField;
import q10.SearchFormClientSideAnalyticsFragment;
import tj.DealsGraphicText;
import tj.DealsLink;
import tj.DealsText;

/* compiled from: DealsSearchFormResponseMapper.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a%\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\f\u001a\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u0000*\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"", "Lke/m4$a;", "", "", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Ljava/util/Map;", "Ljx1/b;", "Ln10/a;", "d", "(Ljx1/b;)Ln10/a;", "Lke/l;", "e", "(Ljx1/b;)Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltj/d;", "Ltj/a;", "b", "(Ltj/d;)Ltj/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltj/d;)Ljava/util/List;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hx1.b */
/* loaded from: classes18.dex */
public final class C33268b {
    @NotNull
    /* renamed from: a */
    public static final List<ClientSideAnalytics> m98560a(@NotNull DealsLink dealsLink) {
        Intrinsics.checkNotNullParameter(dealsLink, "<this>");
        List<DealsLink.OnClickAnalytic> listM228803b = dealsLink.m228803b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM228803b, 10));
        Iterator<T> it = listM228803b.iterator();
        while (it.hasNext()) {
            arrayList.add(((DealsLink.OnClickAnalytic) it.next()).getClientSideAnalytics());
        }
        return arrayList;
    }

    /* renamed from: b */
    public static final DealsGraphicText m98561b(@NotNull DealsLink dealsLink) {
        Intrinsics.checkNotNullParameter(dealsLink, "<this>");
        DealsText.OnEGDSGraphicText onEGDSGraphicText = dealsLink.getText().getDealsText().getOnEGDSGraphicText();
        if (onEGDSGraphicText != null) {
            return onEGDSGraphicText.getDealsGraphicText();
        }
        return null;
    }

    /* renamed from: c */
    public static final ClientSideAnalytics m98562c(DealsSearchFormData dealsSearchFormData) {
        EgdsSearchFormLocationField locationField;
        EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        if (dealsSearchFormData == null || (locationField = dealsSearchFormData.getLocationField()) == null || (changeAnalytics = locationField.getChangeAnalytics()) == null || (searchFormClientSideAnalyticsFragment = changeAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return new ClientSideAnalytics(searchFormClientSideAnalyticsFragment.getLinkName(), searchFormClientSideAnalyticsFragment.getReferrerId(), searchFormClientSideAnalyticsFragment.getEventType());
    }

    /* renamed from: d */
    public static final EgdsSearchFormLocationField m98563d(DealsSearchFormData dealsSearchFormData) {
        if (dealsSearchFormData != null) {
            return dealsSearchFormData.getLocationField();
        }
        return null;
    }

    /* renamed from: e */
    public static final ClientSideAnalytics m98564e(DealsSearchFormData dealsSearchFormData) {
        EgdsSearchFormTravelersField travelersField;
        EgdsSearchFormTravelersField.Action action;
        EGDSOpenTravelerSelectorActionFragment eGDSOpenTravelerSelectorActionFragment;
        EGDSOpenTravelerSelectorActionFragment.Analytics analytics;
        if (dealsSearchFormData == null || (travelersField = dealsSearchFormData.getTravelersField()) == null || (action = travelersField.getAction()) == null || (eGDSOpenTravelerSelectorActionFragment = action.getEGDSOpenTravelerSelectorActionFragment()) == null || (analytics = eGDSOpenTravelerSelectorActionFragment.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: f */
    public static final Map<String, String> m98565f(@NotNull List<UisPrimeClientSideAnalytics.UisPrimeMessage> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list2, 10)), 16));
        for (UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage : list2) {
            Pair pairM122991a = TuplesKt.m122991a(uisPrimeMessage.getSchemaName(), uisPrimeMessage.getMessageContent());
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        return linkedHashMap;
    }
}
