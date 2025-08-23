package kotlin;

import androidx.compose.p019ui.focus.C3143y;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import ef3.EGDSTeamTypeaheadCustomList;
import ef3.EGDSTeamTypeaheadCustomListItem;
import ef3.EGDSTeamTypeaheadCustomNestedListItem;
import ef3.InterfaceC24699c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ke.ClientSideAnalytics;
import kotlin.EnumC27729c0;
import kotlin.EnumC27775n2;
import kotlin.InterfaceC27756j;
import kotlin.InterfaceC27760k;
import kotlin.Metadata;
import kotlin.SearchLocationBasicItem;
import kotlin.collections.C41064g;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import l10.ClientSideImpressionEventAnalyticsFragment;
import md0.vr0;
import od3.EGDSTypeaheadList;
import od3.EGDSTypeaheadListItem;
import od3.EGDSTypeaheadNestedListItem;
import od3.InterfaceC57374c;
import org.jetbrains.annotations.NotNull;
import q10.SearchFormClientSideAnalyticsFragment;
import re.EgdsBasicPillFragment;
import vx3.C78546a;
import yp2.C85872a;
import z10.LodgingSearchFormAnalyticsFragment;
import z10.LodgingSearchFormFragment;

/* compiled from: SearchToolsUtils.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0005\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\t\u001a\u00020\b*\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u000b*\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001d\u0010 \u001a\u00020\u0001*\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!\"\u001a\u0010%\u001a\u0004\u0018\u00010\u0001*\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006&"}, m122960d2 = {"Lq10/u1;", "Lke/l;", "d", "(Lq10/u1;)Lke/l;", "Lre/hs$d;", "e", "(Lre/hs$d;)Lke/l;", "Lef3/c;", "Lod3/c;", "g", "(Lef3/c;)Lod3/c;", "", "Lef3/d;", "Lod3/d;", "h", "(Ljava/util/List;)Ljava/util/List;", "Landroidx/compose/ui/focus/y;", "", "j", "(Landroidx/compose/ui/focus/y;)V", "Lfp2/j;", "Lfp2/k;", "i", "(Lfp2/j;)Lfp2/k;", "", "name", "", "b", "(Ljava/lang/String;)I", "Ll10/c;", "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll10/c;Lmd0/vr0;)Lke/l;", "Lz10/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz10/q;)Lke/l;", "datePrefillAnalytics", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: to2.t */
/* loaded from: classes2.dex */
public final class C73824t {
    /* renamed from: a */
    public static final ClientSideAnalytics m232869a(@NotNull LodgingSearchFormFragment lodgingSearchFormFragment) {
        LodgingSearchFormAnalyticsFragment lodgingSearchFormAnalyticsFragment;
        LodgingSearchFormAnalyticsFragment.DatePrefillImpression datePrefillImpression;
        Intrinsics.checkNotNullParameter(lodgingSearchFormFragment, "<this>");
        LodgingSearchFormFragment.SearchFormAnalytics searchFormAnalytics = lodgingSearchFormFragment.getSearchFormAnalytics();
        if (searchFormAnalytics == null || (lodgingSearchFormAnalyticsFragment = searchFormAnalytics.getLodgingSearchFormAnalyticsFragment()) == null || (datePrefillImpression = lodgingSearchFormAnalyticsFragment.getDatePrefillImpression()) == null) {
            return null;
        }
        return datePrefillImpression.getClientSideAnalytics();
    }

    /* renamed from: b */
    public static final int m232870b(String str) throws NoSuchFieldException {
        if (str == null || StringsKt.m130339n0(str)) {
            return EnumC27775n2.f102705f.getId();
        }
        EnumEntries<EnumC27775n2> enumEntriesM82747b = EnumC27775n2.m82747b();
        if (enumEntriesM82747b == null || !enumEntriesM82747b.isEmpty()) {
            Iterator<EnumC27775n2> it = enumEntriesM82747b.iterator();
            while (it.hasNext()) {
                if (Intrinsics.m123810e(it.next().name(), str)) {
                    return EnumC27775n2.valueOf(str).getId();
                }
            }
        }
        EnumEntries<EnumC27729c0> enumEntriesM82664b = EnumC27729c0.m82664b();
        if (enumEntriesM82664b == null || !enumEntriesM82664b.isEmpty()) {
            Iterator<EnumC27729c0> it4 = enumEntriesM82664b.iterator();
            while (it4.hasNext()) {
                String strName = it4.next().name();
                Locale locale = Locale.ROOT;
                String upperCase = str.toUpperCase(locale);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (Intrinsics.m123810e(strName, upperCase)) {
                    String upperCase2 = str.toUpperCase(locale);
                    Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                    return EnumC27729c0.valueOf(upperCase2).getId();
                }
            }
        }
        EnumEntries<EnumC27775n2> enumEntriesM82747b2 = EnumC27775n2.m82747b();
        if (enumEntriesM82747b2 == null || !enumEntriesM82747b2.isEmpty()) {
            Iterator<EnumC27775n2> it5 = enumEntriesM82747b2.iterator();
            while (it5.hasNext()) {
                int id4 = it5.next().getId();
                Integer numM269595c = C85872a.m269595c(str);
                if (numM269595c != null && id4 == numM269595c.intValue()) {
                    Integer numM269595c2 = C85872a.m269595c(str);
                    return numM269595c2 != null ? numM269595c2.intValue() : EnumC27775n2.f102705f.getId();
                }
            }
        }
        return EnumC27775n2.f102705f.getId();
    }

    @NotNull
    /* renamed from: c */
    public static final ClientSideAnalytics m232871c(@NotNull ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment, @NotNull vr0 eventType) {
        Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalyticsFragment, "<this>");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        String referrerId = clientSideImpressionEventAnalyticsFragment.getReferrerId();
        String linkName = clientSideImpressionEventAnalyticsFragment.getLinkName();
        if (linkName == null) {
            linkName = "";
        }
        return new ClientSideAnalytics(linkName, referrerId, eventType);
    }

    @NotNull
    /* renamed from: d */
    public static final ClientSideAnalytics m232872d(@NotNull SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment) {
        Intrinsics.checkNotNullParameter(searchFormClientSideAnalyticsFragment, "<this>");
        return new ClientSideAnalytics(searchFormClientSideAnalyticsFragment.getLinkName(), searchFormClientSideAnalyticsFragment.getReferrerId(), searchFormClientSideAnalyticsFragment.getEventType());
    }

    /* renamed from: e */
    public static final ClientSideAnalytics m232873e(EgdsBasicPillFragment.OnClientSideAnalytics onClientSideAnalytics) {
        if (onClientSideAnalytics == null) {
            return null;
        }
        return new ClientSideAnalytics(onClientSideAnalytics.getLinkName(), onClientSideAnalytics.getReferrerId(), onClientSideAnalytics.getEventType());
    }

    /* renamed from: f */
    public static /* synthetic */ ClientSideAnalytics m232874f(ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment, vr0 vr0Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            vr0Var = vr0.f205001h;
        }
        return m232871c(clientSideImpressionEventAnalyticsFragment, vr0Var);
    }

    @NotNull
    /* renamed from: g */
    public static final InterfaceC57374c m232875g(@NotNull InterfaceC24699c interfaceC24699c) {
        Intrinsics.checkNotNullParameter(interfaceC24699c, "<this>");
        return new EGDSTypeaheadListItem(interfaceC24699c.getText(), interfaceC24699c.getSubtext(), null, 4, null);
    }

    @NotNull
    /* renamed from: h */
    public static final List<EGDSTypeaheadList> m232876h(@NotNull List<EGDSTeamTypeaheadCustomList> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<EGDSTeamTypeaheadCustomList> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (EGDSTeamTypeaheadCustomList eGDSTeamTypeaheadCustomList : list2) {
            String listTitle = eGDSTeamTypeaheadCustomList.getListTitle();
            List<EGDSTeamTypeaheadCustomListItem> listM73057f = eGDSTeamTypeaheadCustomList.m73057f();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM73057f, 10));
            for (EGDSTeamTypeaheadCustomListItem eGDSTeamTypeaheadCustomListItem : listM73057f) {
                String text = eGDSTeamTypeaheadCustomListItem.getText();
                String subtext = eGDSTeamTypeaheadCustomListItem.getSubtext();
                List<EGDSTeamTypeaheadCustomNestedListItem> listM73065h = eGDSTeamTypeaheadCustomListItem.m73065h();
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM73065h, 10));
                for (EGDSTeamTypeaheadCustomNestedListItem eGDSTeamTypeaheadCustomNestedListItem : listM73065h) {
                    arrayList3.add(new EGDSTypeaheadNestedListItem(eGDSTeamTypeaheadCustomNestedListItem.getText(), eGDSTeamTypeaheadCustomNestedListItem.getSubtext()));
                }
                arrayList2.add(new EGDSTypeaheadListItem(text, subtext, arrayList3));
            }
            arrayList.add(new EGDSTypeaheadList(listTitle, arrayList2, eGDSTeamTypeaheadCustomList.getListItemIcon(), eGDSTeamTypeaheadCustomList.getListItemIconSize(), eGDSTeamTypeaheadCustomList.getListItemIconContentDescription()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: i */
    public static final InterfaceC27760k m232877i(@NotNull InterfaceC27756j interfaceC27756j) {
        Intrinsics.checkNotNullParameter(interfaceC27756j, "<this>");
        return new SearchLocationBasicItem(interfaceC27756j.getText(), interfaceC27756j.getSubtext(), null, 4, null);
    }

    /* renamed from: j */
    public static final void m232878j(@NotNull C3143y c3143y) {
        Intrinsics.checkNotNullParameter(c3143y, "<this>");
        try {
            c3143y.m13095g();
        } catch (Exception e14) {
            C78546a.INSTANCE.mo246644j(e14);
        }
    }
}
