package gp2;

import android.content.res.Resources;
import ap2.C5052g;
import ap2.PeriodAndDuration;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.searchtools.C9454R;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C27808y1;
import kotlin.IconData;
import kotlin.ImageData;
import kotlin.LinkData;
import kotlin.Metadata;
import kotlin.SearchLocationItem;
import kotlin.SearchLocationItemsGroup;
import kotlin.SearchLocationSubItem;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import l10.DateFragment;
import org.jetbrains.annotations.NotNull;
import q00.SearchLocationQuery;
import s00.BasicIconFragment;
import s00.BasicImageFragment;
import s00.SearchLocationBasicItemFragment;
import s00.SearchLocationButtonFragment;
import s00.SearchLocationGraphicFragment;
import s00.SearchLocationItemFragment;
import s00.SearchLocationItemWithLinkFragment;
import s00.SearchLocationItemWithSubItemsFragment;
import s00.SearchLocationRecentSearchFragment;

/* compiled from: SearchLocationResponseToSearchLocationItemsMapper.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\u00182\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b%\u0010&J#\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u000e2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0\u000eH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020)2\u0006\u0010,\u001a\u00020'H\u0002¢\u0006\u0004\b-\u0010.J\u001f\u00101\u001a\u00020\u00182\u0006\u00100\u001a\u00020/2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b1\u00102J!\u00104\u001a\u0004\u0018\u00010\f2\u0006\u00103\u001a\u00020/2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b4\u00105J3\u0010;\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u0001062\u0006\u00109\u001a\u00020\f2\u0006\u0010:\u001a\u00020\fH\u0002¢\u0006\u0004\b;\u0010<JC\u0010?\u001a\u00020\f2\b\u00107\u001a\u0004\u0018\u0001062\b\u00108\u001a\u0004\u0018\u0001062\u0006\u00109\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f2\u0006\u0010=\u001a\u0002062\u0006\u0010>\u001a\u00020\u0004H\u0002¢\u0006\u0004\b?\u0010@J!\u0010A\u001a\u0004\u0018\u00010\f2\u0006\u00103\u001a\u00020/2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\bA\u00105J\u0015\u0010D\u001a\u0004\u0018\u00010C*\u00020BH\u0002¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010FR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u0010GR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u0010HR\u0014\u0010K\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010JR\u001a\u0010O\u001a\u0004\u0018\u00010L*\u00020\u001f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006P"}, m122960d2 = {"Lgp2/h;", "", "Lfp2/y1;", "stringComposer", "", "isFullDetailsRecentSearchesReformatOn", "Lgp2/b;", "searchLocationContextWrapper", "<init>", "(Lfp2/y1;ZLgp2/b;)V", "Lq00/c$f;", "searchLocationResults", "", "dateFormat", "", "Lfp2/e0;", "k", "(Lq00/c$f;Ljava/lang/String;)Ljava/util/List;", "Lq00/c$e;", "itemsGroup", "i", "(Lq00/c$e;Ljava/lang/String;)Lfp2/e0;", "Lq00/c$d;", "items", "Lfp2/d0;", "l", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Ls00/b0;", "itemWithLinkFragment", "g", "(Ls00/b0;)Lfp2/d0;", "Ls00/l;", "basicItemFragment", PhoneLaunchActivity.TAG, "(Ls00/l;)Lfp2/d0;", "Ls00/h0;", "itemWithSubItems", "h", "(Ls00/h0;)Lfp2/d0;", "Ls00/h0$b;", "subItems", "Lfp2/w1;", "m", "(Ljava/util/List;)Ljava/util/List;", "subItem", "n", "(Ls00/h0$b;)Lfp2/w1;", "Ls00/l0;", "recentSearchItem", "j", "(Ls00/l0;Ljava/lang/String;)Lfp2/d0;", "recentSearchFragment", "b", "(Ls00/l0;Ljava/lang/String;)Ljava/lang/String;", "", "roomCount", "travelersCount", "startDate", "endDate", "d", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "nights", "withoutRoom", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;IZ)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ll10/e;", "Ljava/time/LocalDate;", "o", "(Ll10/e;)Ljava/time/LocalDate;", "Lfp2/y1;", "Z", "Lgp2/b;", "Lap2/g;", "Lap2/g;", "dateUtils", "Ls00/h;", "e", "(Ls00/l;)Ls00/h;", "basicIconFragment", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gp2.h */
/* loaded from: classes2.dex */
public final class C30546h {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C27808y1 stringComposer;

    /* renamed from: b, reason: from kotlin metadata */
    public final boolean isFullDetailsRecentSearchesReformatOn;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final C30540b searchLocationContextWrapper;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C5052g dateUtils;

    public C30546h(@NotNull C27808y1 stringComposer, boolean z14, @NotNull C30540b searchLocationContextWrapper) {
        Intrinsics.checkNotNullParameter(stringComposer, "stringComposer");
        Intrinsics.checkNotNullParameter(searchLocationContextWrapper, "searchLocationContextWrapper");
        this.stringComposer = stringComposer;
        this.isFullDetailsRecentSearchesReformatOn = z14;
        this.searchLocationContextWrapper = searchLocationContextWrapper;
        this.dateUtils = new C5052g();
    }

    /* renamed from: a */
    public final String m91153a(SearchLocationRecentSearchFragment recentSearchFragment, String dateFormat) {
        String strM91108b;
        SearchLocationRecentSearchFragment.End end;
        DateFragment dateFragment;
        SearchLocationRecentSearchFragment.Start start;
        DateFragment dateFragment2;
        String primaryText = recentSearchFragment.getItem().getSearchLocationBasicItemFragment().getPrimaryText();
        String secondaryText = recentSearchFragment.getItem().getSearchLocationBasicItemFragment().getSecondaryText();
        SearchLocationRecentSearchFragment.DateRange dateRange = recentSearchFragment.getDateRange();
        if (primaryText.length() != 0 && secondaryText != null && secondaryText.length() != 0) {
            PeriodAndDuration periodAndDurationM23924c = this.dateUtils.m23924c((dateRange == null || (start = dateRange.getStart()) == null || (dateFragment2 = start.getDateFragment()) == null) ? null : m91167o(dateFragment2), (dateRange == null || (end = dateRange.getEnd()) == null || (dateFragment = end.getDateFragment()) == null) ? null : m91167o(dateFragment), dateFormat);
            String startDateTime = periodAndDurationM23924c.getStartDateTime();
            String endDateTime = periodAndDurationM23924c.getEndDateTime();
            if (startDateTime != null && startDateTime.length() != 0 && endDateTime != null && endDateTime.length() != 0 && (strM91108b = this.searchLocationContextWrapper.m91108b(startDateTime, endDateTime)) != null) {
                return primaryText + " " + C41405k.m130407J(secondaryText, this.searchLocationContextWrapper.m91107a(startDateTime, endDateTime), strM91108b, false, 4, null);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012e A[RETURN] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m91154b(s00.SearchLocationRecentSearchFragment r10, java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gp2.C30546h.m91154b(s00.l0, java.lang.String):java.lang.String");
    }

    /* renamed from: c */
    public final String m91155c(Integer roomCount, Integer travelersCount, String startDate, String endDate, int nights, boolean withoutRoom) throws Resources.NotFoundException {
        if (travelersCount == null || !withoutRoom) {
            if (travelersCount == null || roomCount == null) {
                return this.searchLocationContextWrapper.m91107a(startDate, endDate);
            }
            return this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_multirooms_TEMPL), C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("nights", this.searchLocationContextWrapper.m91110d(nights)), TuplesKt.m122991a("travelers", this.searchLocationContextWrapper.m91113g(travelersCount.intValue())), TuplesKt.m122991a(ShareLogConstants.ROOMS, this.searchLocationContextWrapper.m91111e(roomCount.intValue()))));
        }
        return this.searchLocationContextWrapper.m91107a(startDate, endDate) + " | " + this.searchLocationContextWrapper.m91110d(nights) + " | " + this.searchLocationContextWrapper.m91113g(travelersCount.intValue());
    }

    /* renamed from: d */
    public final String m91156d(Integer roomCount, Integer travelersCount, String startDate, String endDate) {
        String strM91113g = travelersCount != null ? this.searchLocationContextWrapper.m91113g(travelersCount.intValue()) : null;
        String strM91111e = roomCount != null ? this.searchLocationContextWrapper.m91111e(roomCount.intValue()) : null;
        return (strM91113g == null || strM91113g.length() == 0 || strM91111e == null || strM91111e.length() == 0) ? (strM91113g == null || strM91113g.length() == 0) ? this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_date_TEMPL), C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate))) : this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_date_travelers_TEMPL), C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("travelers", strM91113g.toString()))) : this.stringComposer.m82910a(this.searchLocationContextWrapper.m91112f(C9454R.string.search_suggestion_subtext_date_travelers_rooms_TEMPL), C41077t.m123594n(TuplesKt.m122991a(C20312i.a.f69505h, startDate), TuplesKt.m122991a(C20312i.a.f69506i, endDate), TuplesKt.m122991a("travelers", strM91113g.toString()), TuplesKt.m122991a(ShareLogConstants.ROOMS, strM91111e.toString())));
    }

    /* renamed from: e */
    public final BasicIconFragment m91157e(SearchLocationBasicItemFragment searchLocationBasicItemFragment) {
        SearchLocationGraphicFragment searchLocationGraphicFragment;
        SearchLocationBasicItemFragment.Graphic graphic = searchLocationBasicItemFragment.getGraphic();
        if (graphic == null || (searchLocationGraphicFragment = graphic.getSearchLocationGraphicFragment()) == null) {
            return null;
        }
        return searchLocationGraphicFragment.getBasicIconFragment();
    }

    /* renamed from: f */
    public final SearchLocationItem m91158f(SearchLocationBasicItemFragment basicItemFragment) {
        String geoType;
        SearchLocationGraphicFragment searchLocationGraphicFragment;
        SearchLocationButtonFragment searchLocationButtonFragment;
        SearchLocationButtonFragment.Icon icon;
        SearchLocationBasicItemFragment.Remove remove = basicItemFragment.getRemove();
        BasicIconFragment basicIconFragment = (remove == null || (searchLocationButtonFragment = remove.getSearchLocationButtonFragment()) == null || (icon = searchLocationButtonFragment.getIcon()) == null) ? null : icon.getBasicIconFragment();
        BasicIconFragment basicIconFragmentM91157e = m91157e(basicItemFragment);
        SearchLocationBasicItemFragment.Graphic graphic = basicItemFragment.getGraphic();
        BasicImageFragment basicImageFragment = (graphic == null || (searchLocationGraphicFragment = graphic.getSearchLocationGraphicFragment()) == null) ? null : searchLocationGraphicFragment.getBasicImageFragment();
        String primaryText = basicItemFragment.getPrimaryText();
        String secondaryText = basicItemFragment.getSecondaryText();
        boolean z14 = basicItemFragment.getRemove() != null;
        IconData iconData = new IconData(basicIconFragment != null ? basicIconFragment.getId() : null, basicIconFragment != null ? basicIconFragment.getDescription() : null, basicIconFragment != null ? basicIconFragment.getSize() : null);
        if (basicIconFragmentM91157e == null || (geoType = basicIconFragmentM91157e.getId()) == null) {
            geoType = basicItemFragment.getGeoType();
        }
        return new SearchLocationItem(primaryText, secondaryText, z14, iconData, new IconData(geoType, basicIconFragmentM91157e != null ? basicIconFragmentM91157e.getDescription() : null, basicIconFragmentM91157e != null ? basicIconFragmentM91157e.getSize() : null), new ImageData(basicImageFragment != null ? basicImageFragment.getUrl() : null, basicImageFragment != null ? basicImageFragment.getDescription() : null), null, null, null, 448, null);
    }

    /* renamed from: g */
    public final SearchLocationItem m91159g(SearchLocationItemWithLinkFragment itemWithLinkFragment) {
        SearchLocationBasicItemFragment searchLocationBasicItemFragment = itemWithLinkFragment.getItem().getSearchLocationBasicItemFragment();
        SearchLocationItemWithLinkFragment.Link link = itemWithLinkFragment.getLink();
        String primaryText = searchLocationBasicItemFragment.getPrimaryText();
        String secondaryText = searchLocationBasicItemFragment.getSecondaryText();
        BasicIconFragment basicIconFragmentM91157e = m91157e(searchLocationBasicItemFragment);
        return new SearchLocationItem(primaryText, secondaryText, false, null, basicIconFragmentM91157e != null ? new IconData(basicIconFragmentM91157e.getId(), "", basicIconFragmentM91157e.getSize()) : null, null, null, null, new LinkData(link.getAccessibility()), 192, null);
    }

    /* renamed from: h */
    public final SearchLocationItem m91160h(SearchLocationItemWithSubItemsFragment itemWithSubItems) {
        String geoType;
        SearchLocationButtonFragment searchLocationButtonFragment;
        SearchLocationButtonFragment.Icon icon;
        SearchLocationBasicItemFragment searchLocationBasicItemFragment = itemWithSubItems.getItem().getSearchLocationBasicItemFragment();
        BasicIconFragment basicIconFragmentM91157e = m91157e(searchLocationBasicItemFragment);
        SearchLocationBasicItemFragment.Remove remove = searchLocationBasicItemFragment.getRemove();
        BasicIconFragment basicIconFragment = (remove == null || (searchLocationButtonFragment = remove.getSearchLocationButtonFragment()) == null || (icon = searchLocationButtonFragment.getIcon()) == null) ? null : icon.getBasicIconFragment();
        String primaryText = searchLocationBasicItemFragment.getPrimaryText();
        String secondaryText = searchLocationBasicItemFragment.getSecondaryText();
        boolean z14 = searchLocationBasicItemFragment.getRemove() != null;
        IconData iconData = new IconData(basicIconFragment != null ? basicIconFragment.getId() : null, basicIconFragment != null ? basicIconFragment.getDescription() : null, basicIconFragment != null ? basicIconFragment.getSize() : null);
        if (basicIconFragmentM91157e == null || (geoType = basicIconFragmentM91157e.getId()) == null) {
            geoType = searchLocationBasicItemFragment.getGeoType();
        }
        return new SearchLocationItem(primaryText, secondaryText, z14, iconData, new IconData(geoType, basicIconFragmentM91157e != null ? basicIconFragmentM91157e.getDescription() : null, basicIconFragmentM91157e != null ? basicIconFragmentM91157e.getSize() : null), null, null, m91165m(itemWithSubItems.m209937b()), null, 352, null);
    }

    /* renamed from: i */
    public final SearchLocationItemsGroup m91161i(SearchLocationQuery.ItemsGroup itemsGroup, String dateFormat) {
        return new SearchLocationItemsGroup(itemsGroup.getTitle(), m91164l(itemsGroup.m192554a(), dateFormat));
    }

    /* renamed from: j */
    public final SearchLocationItem m91162j(SearchLocationRecentSearchFragment recentSearchItem, String dateFormat) {
        String description;
        SearchLocationButtonFragment searchLocationButtonFragment;
        SearchLocationButtonFragment searchLocationButtonFragment2;
        SearchLocationButtonFragment.Icon icon;
        SearchLocationBasicItemFragment searchLocationBasicItemFragment = recentSearchItem.getItem().getSearchLocationBasicItemFragment();
        SearchLocationBasicItemFragment.Remove remove = searchLocationBasicItemFragment.getRemove();
        BasicIconFragment basicIconFragment = (remove == null || (searchLocationButtonFragment2 = remove.getSearchLocationButtonFragment()) == null || (icon = searchLocationButtonFragment2.getIcon()) == null) ? null : icon.getBasicIconFragment();
        BasicIconFragment basicIconFragmentM91157e = m91157e(searchLocationBasicItemFragment);
        String primaryText = searchLocationBasicItemFragment.getPrimaryText();
        String strM91154b = m91154b(recentSearchItem, dateFormat);
        boolean z14 = searchLocationBasicItemFragment.getRemove() != null;
        String id4 = basicIconFragment != null ? basicIconFragment.getId() : null;
        SearchLocationBasicItemFragment.Remove remove2 = searchLocationBasicItemFragment.getRemove();
        if (remove2 == null || (searchLocationButtonFragment = remove2.getSearchLocationButtonFragment()) == null || (description = searchLocationButtonFragment.getAccessibilityText()) == null) {
            description = basicIconFragment != null ? basicIconFragment.getDescription() : null;
        }
        return new SearchLocationItem(primaryText, strM91154b, z14, new IconData(id4, description, basicIconFragment != null ? basicIconFragment.getSize() : null), new IconData(basicIconFragmentM91157e != null ? basicIconFragmentM91157e.getId() : null, basicIconFragmentM91157e != null ? basicIconFragmentM91157e.getDescription() : null, basicIconFragmentM91157e != null ? basicIconFragmentM91157e.getSize() : null), null, m91153a(recentSearchItem, dateFormat), null, null, 416, null);
    }

    @NotNull
    /* renamed from: k */
    public final List<SearchLocationItemsGroup> m91163k(@NotNull SearchLocationQuery.SearchLocation searchLocationResults, @NotNull String dateFormat) {
        Intrinsics.checkNotNullParameter(searchLocationResults, "searchLocationResults");
        Intrinsics.checkNotNullParameter(dateFormat, "dateFormat");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = searchLocationResults.m192559d().iterator();
        while (it.hasNext()) {
            arrayList.add(m91161i((SearchLocationQuery.ItemsGroup) it.next(), dateFormat));
        }
        return arrayList;
    }

    /* renamed from: l */
    public final List<SearchLocationItem> m91164l(List<SearchLocationQuery.Item> items, String dateFormat) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            SearchLocationItemFragment searchLocationItemFragment = ((SearchLocationQuery.Item) it.next()).getSearchLocationItemFragment();
            if (searchLocationItemFragment.getSearchLocationBasicItemFragment() != null) {
                arrayList.add(m91158f(searchLocationItemFragment.getSearchLocationBasicItemFragment()));
            } else if (searchLocationItemFragment.getSearchLocationItemWithSubItemsFragment() != null) {
                arrayList.add(m91160h(searchLocationItemFragment.getSearchLocationItemWithSubItemsFragment()));
            } else if (searchLocationItemFragment.getSearchLocationRecentSearchFragment() != null) {
                arrayList.add(m91162j(searchLocationItemFragment.getSearchLocationRecentSearchFragment(), dateFormat));
            } else if (searchLocationItemFragment.getSearchLocationItemWithLinkFragment() != null) {
                arrayList.add(m91159g(searchLocationItemFragment.getSearchLocationItemWithLinkFragment()));
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public final List<SearchLocationSubItem> m91165m(List<SearchLocationItemWithSubItemsFragment.SubItem> subItems) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = subItems.iterator();
        while (it.hasNext()) {
            arrayList.add(m91166n((SearchLocationItemWithSubItemsFragment.SubItem) it.next()));
        }
        return arrayList;
    }

    /* renamed from: n */
    public final SearchLocationSubItem m91166n(SearchLocationItemWithSubItemsFragment.SubItem subItem) {
        SearchLocationButtonFragment searchLocationButtonFragment;
        SearchLocationButtonFragment.Icon icon;
        SearchLocationBasicItemFragment searchLocationBasicItemFragment = subItem.getSearchLocationBasicItemFragment();
        SearchLocationBasicItemFragment.Remove remove = searchLocationBasicItemFragment.getRemove();
        BasicIconFragment basicIconFragment = (remove == null || (searchLocationButtonFragment = remove.getSearchLocationButtonFragment()) == null || (icon = searchLocationButtonFragment.getIcon()) == null) ? null : icon.getBasicIconFragment();
        String primaryText = searchLocationBasicItemFragment.getPrimaryText();
        String secondaryText = searchLocationBasicItemFragment.getSecondaryText();
        if (secondaryText == null) {
            secondaryText = "";
        }
        return new SearchLocationSubItem(primaryText, secondaryText, searchLocationBasicItemFragment.getRemove() != null, new IconData(basicIconFragment != null ? basicIconFragment.getId() : null, basicIconFragment != null ? basicIconFragment.getDescription() : null, basicIconFragment != null ? basicIconFragment.getSize() : null));
    }

    /* renamed from: o */
    public final LocalDate m91167o(DateFragment dateFragment) {
        return LocalDate.of(dateFragment.getYear(), dateFragment.getMonth(), dateFragment.getDay());
    }

    public /* synthetic */ C30546h(C27808y1 c27808y1, boolean z14, C30540b c30540b, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C27808y1() : c27808y1, (i14 & 2) != 0 ? false : z14, c30540b);
    }
}
