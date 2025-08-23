package com.expedia.bookings.launch.trip;

import com.expedia.bookings.androidcommon.uilistitem.SavedUpcomingTripItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import eb2.AbstractC24458p;
import eb2.EnumC24448j0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kb2.TripsHomeCardIcons;
import kb2.TripsHomeCardVM;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md0.uh1;
import md0.vr0;
import o30.SavedUpcomingTripCarouselQuery;
import q30.LinkFragment;
import q30.TripsAlbumCardFragment;
import q30.TripsAlbumCardIconFragment;
import qr1.C62959d;
import za2.AbstractC86996p;
import za2.ClientSideAnalytics;
import za2.ClientSideImpressionAnalytics;
import za2.UisPrimeClientSideAnalytics;

/* compiled from: SavedUpComingTripsItemFactory.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ!\u0010\n\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\n\u0010\tJ%\u0010\r\u001a\u0004\u0018\u00010\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactoryImpl;", "Lcom/expedia/bookings/launch/trip/SavedUpComingTripsItemFactory;", "<init>", "()V", "", "Lq30/g$b;", "icons", "Lkb2/u0;", "getLobIcons", "(Ljava/util/List;)Lkb2/u0;", "getFavoriteIcons", "", "addPrefix", "prepareIcons", "(Lq30/g$b;Z)Lkb2/u0;", "Lo30/f$h;", "savedUpComingTripsCollection", "Lcom/expedia/bookings/androidcommon/uilistitem/SavedUpcomingTripItem;", "createSavedUpComingItem", "(Lo30/f$h;)Lcom/expedia/bookings/androidcommon/uilistitem/SavedUpcomingTripItem;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SavedUpComingTripsItemFactoryImpl implements SavedUpComingTripsItemFactory {
    public static final int $stable = 0;

    private final TripsHomeCardIcons getFavoriteIcons(List<TripsAlbumCardFragment.Icon> icons) {
        Object next;
        if (icons != null) {
            Iterator<T> it = icons.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List<TripsAlbumCardIconFragment.Icon> listM193116a = ((TripsAlbumCardFragment.Icon) next).getTripsAlbumCardIconFragment().m193116a();
                if (!(listM193116a instanceof Collection) || !listM193116a.isEmpty()) {
                    Iterator<T> it4 = listM193116a.iterator();
                    while (it4.hasNext()) {
                        if (C41405k.m130411N(((TripsAlbumCardIconFragment.Icon) it4.next()).getAPIIcon().getToken(), "lob", true)) {
                            break;
                        }
                    }
                    break loop0;
                }
                break;
            }
            TripsAlbumCardFragment.Icon icon = (TripsAlbumCardFragment.Icon) next;
            if (icon != null) {
                return prepareIcons$default(this, icon, false, 2, null);
            }
        }
        return null;
    }

    private final TripsHomeCardIcons getLobIcons(List<TripsAlbumCardFragment.Icon> icons) {
        Object next;
        if (icons != null) {
            Iterator<T> it = icons.iterator();
            loop0: while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                List<TripsAlbumCardIconFragment.Icon> listM193116a = ((TripsAlbumCardFragment.Icon) next).getTripsAlbumCardIconFragment().m193116a();
                if (!(listM193116a instanceof Collection) || !listM193116a.isEmpty()) {
                    Iterator<T> it4 = listM193116a.iterator();
                    while (it4.hasNext()) {
                        if (C41405k.m130411N(((TripsAlbumCardIconFragment.Icon) it4.next()).getAPIIcon().getToken(), "lob", true)) {
                            break loop0;
                        }
                    }
                }
            }
            TripsAlbumCardFragment.Icon icon = (TripsAlbumCardFragment.Icon) next;
            if (icon != null) {
                return prepareIcons(icon, true);
            }
        }
        return null;
    }

    private final TripsHomeCardIcons prepareIcons(TripsAlbumCardFragment.Icon icons, boolean addPrefix) {
        if (icons == null) {
            return null;
        }
        List<TripsAlbumCardIconFragment.Icon> listM193116a = icons.getTripsAlbumCardIconFragment().m193116a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM193116a, 10));
        for (TripsAlbumCardIconFragment.Icon icon : listM193116a) {
            String token = icon.getAPIIcon().getToken();
            if (addPrefix) {
                token = "icon__" + token;
            }
            String description = icon.getAPIIcon().getDescription();
            uh1 iconSize = icon.getAPIIcon().getIconSize();
            if (iconSize == null) {
                iconSize = uh1.SMALL;
            }
            arrayList.add(new C62959d(token, description, iconSize, null, null, null, 56, null));
        }
        return new TripsHomeCardIcons(arrayList, icons.getTripsAlbumCardIconFragment().getLabel());
    }

    public static /* synthetic */ TripsHomeCardIcons prepareIcons$default(SavedUpComingTripsItemFactoryImpl savedUpComingTripsItemFactoryImpl, TripsAlbumCardFragment.Icon icon, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = false;
        }
        return savedUpComingTripsItemFactoryImpl.prepareIcons(icon, z14);
    }

    @Override // com.expedia.bookings.launch.trip.SavedUpComingTripsItemFactory
    public SavedUpcomingTripItem createSavedUpComingItem(SavedUpcomingTripCarouselQuery.TripsCollection savedUpComingTripsCollection) {
        SavedUpcomingTripCarouselQuery.TripsAlbumCarousel tripsAlbumCarousel;
        LinkFragment linkFragment;
        LinkFragment.Action action;
        LinkFragment.Analytics analytics;
        String referrerId;
        LinkFragment linkFragment2;
        LinkFragment.Action action2;
        LinkFragment.Analytics analytics2;
        String linkName;
        LinkFragment linkFragment3;
        LinkFragment.Action action3;
        LinkFragment.Resource resource;
        LinkFragment linkFragment4;
        SavedUpComingTripsItemFactoryImpl savedUpComingTripsItemFactoryImpl = this;
        if (savedUpComingTripsCollection == null || (tripsAlbumCarousel = savedUpComingTripsCollection.getTripsAlbumCarousel()) == null) {
            return null;
        }
        String header = tripsAlbumCarousel.getCarousel().getHeader();
        String str = header == null ? "" : header;
        List<SavedUpcomingTripCarouselQuery.Content> listM177377b = tripsAlbumCarousel.m177377b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM177377b, 10));
        for (SavedUpcomingTripCarouselQuery.Content content : listM177377b) {
            String primary = content.getTripsAlbumCardFragment().getPrimary();
            List<String> listM193096g = content.getTripsAlbumCardFragment().m193096g();
            String str2 = listM193096g != null ? (String) CollectionsKt.firstOrNull(listM193096g) : null;
            TripsAlbumCardFragment.Image image = content.getTripsAlbumCardFragment().getImage();
            String url = image != null ? image.getUrl() : null;
            TripsHomeCardIcons lobIcons = savedUpComingTripsItemFactoryImpl.getLobIcons(content.getTripsAlbumCardFragment().m193092c());
            TripsHomeCardIcons favoriteIcons = savedUpComingTripsItemFactoryImpl.getFavoriteIcons(content.getTripsAlbumCardFragment().m193092c());
            AbstractC24458p.LinkAction linkAction = new AbstractC24458p.LinkAction(new ClientSideAnalytics(content.getTripsAlbumCardFragment().getAction().getUILinkActionFragment().getAnalytics().getLinkName(), content.getTripsAlbumCardFragment().getAction().getUILinkActionFragment().getAnalytics().getReferrerId()), new AbstractC86996p.Http(content.getTripsAlbumCardFragment().getAction().getUILinkActionFragment().getResource().getValue(), ""), EnumC24448j0.f86990e);
            String accessibility = content.getTripsAlbumCardFragment().getAccessibility();
            ke.ClientSideAnalytics clientSideAnalytics = content.getTripsAlbumCardFragment().getImpressionTracking().getClientSideAnalytics();
            vr0.Companion companion = vr0.INSTANCE;
            vr0 eventType = clientSideAnalytics.getEventType();
            String rawValue = eventType != null ? eventType.getRawValue() : null;
            if (rawValue == null) {
                rawValue = "";
            }
            arrayList.add(new TripsHomeCardVM(primary, str2, url, lobIcons, favoriteIcons, linkAction, new ClientSideImpressionAnalytics(companion.m161354b(rawValue), new UisPrimeClientSideAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), C41063f.m123527n())), accessibility));
            savedUpComingTripsItemFactoryImpl = this;
            tripsAlbumCarousel = tripsAlbumCarousel;
        }
        SavedUpcomingTripCarouselQuery.TripsAlbumCarousel tripsAlbumCarousel2 = tripsAlbumCarousel;
        SDUIAnalytics sDUIAnalytics = new SDUIAnalytics(tripsAlbumCarousel2.getCarousel().getAnalytics().getLinkName(), tripsAlbumCarousel2.getCarousel().getAnalytics().getReferrerId(), (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null);
        SavedUpcomingTripCarouselQuery.MoreInfoLink moreInfoLink = tripsAlbumCarousel2.getMoreInfoLink();
        String text = (moreInfoLink == null || (linkFragment4 = moreInfoLink.getLinkFragment()) == null) ? null : linkFragment4.getText();
        SavedUpcomingTripCarouselQuery.MoreInfoLink moreInfoLink2 = tripsAlbumCarousel2.getMoreInfoLink();
        String value = (moreInfoLink2 == null || (linkFragment3 = moreInfoLink2.getLinkFragment()) == null || (action3 = linkFragment3.getAction()) == null || (resource = action3.getResource()) == null) ? null : resource.getValue();
        SavedUpcomingTripCarouselQuery.MoreInfoLink moreInfoLink3 = tripsAlbumCarousel2.getMoreInfoLink();
        String str3 = (moreInfoLink3 == null || (linkFragment2 = moreInfoLink3.getLinkFragment()) == null || (action2 = linkFragment2.getAction()) == null || (analytics2 = action2.getAnalytics()) == null || (linkName = analytics2.getLinkName()) == null) ? "" : linkName;
        SavedUpcomingTripCarouselQuery.MoreInfoLink moreInfoLink4 = tripsAlbumCarousel2.getMoreInfoLink();
        return new SavedUpcomingTripItem(str, arrayList, text, value, new SDUIAnalytics(str3, (moreInfoLink4 == null || (linkFragment = moreInfoLink4.getLinkFragment()) == null || (action = linkFragment.getAction()) == null || (analytics = action.getAnalytics()) == null || (referrerId = analytics.getReferrerId()) == null) ? "" : referrerId, (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null), sDUIAnalytics, null, 64, null);
    }
}
