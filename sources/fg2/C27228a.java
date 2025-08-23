package fg2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.map_choose_room_selected_v1_0_0.Event;
import com.p063eg.clickstream.schema_v5.map_choose_room_selected_v1_0_0.Experience;
import com.p063eg.clickstream.schema_v5.map_choose_room_selected_v1_0_0.Identifiers;
import com.p063eg.clickstream.schema_v5.map_choose_room_selected_v1_0_0.MapChooseRoomSelected;
import ir1.EnumC35430a;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ke.ClickStreamEventFragment;
import ke.EgdsBasicMap;
import ke.EgdsMapFeature;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.nn0;
import org.jetbrains.annotations.NotNull;
import p302hy.PropertyMapQuery;
import p497oy.LodgingCard;
import sy.PropertyEGDSImageCard;
import sy.PropertyMapCallToAction;
import tz2.InterfaceC74590v;

/* compiled from: LodgingPropertyMapExtensions.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0001H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\tH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u0011\u001a\u00020\u000f2\b\u0010\r\u001a\u0004\u0018\u00010\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a'\u0010\u0015\u001a\u00020\u000f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00132\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001d\u0010\u001d\u001a\u00020\u0018*\u00020\u001b2\b\b\u0002\u0010\u001c\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\n*\u00020\u001bH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a!\u0010$\u001a\u00020\u0018*\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0000¢\u0006\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Ltz2/v;", "Lsy/cm$b;", "event", "", "i", "(Ltz2/v;Lsy/cm$b;)V", "Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Event;", "g", "(Lsy/cm$b;)Lcom/eg/clickstream/schema_v5/map_choose_room_selected_v1_0_0/Event;", "Lke/n0;", "", "b", "(Lke/n0;)Ljava/lang/String;", "imgUrl", "description", "", "maxCardHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;F)F", "", "qualifiers", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Set;Ljava/lang/String;)F", "Lsy/bj;", "", "e", "(Lsy/bj;)Z", "Lhy/a$j;", "hideActions", "h", "(Lhy/a$j;Z)Z", "d", "(Lhy/a$j;)Ljava/lang/String;", "", "Lke/n0$g;", "markers", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/util/List;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fg2.a */
/* loaded from: classes19.dex */
public final class C27228a {
    /* renamed from: a */
    public static final float m80698a(@NotNull Set<String> qualifiers, String str) {
        Intrinsics.checkNotNullParameter(qualifiers, "qualifiers");
        return (qualifiers.contains(EnumC35430a.f135364y.getValue()) || qualifiers.contains(EnumC35430a.f135353n.getValue()) || str == null || str.length() == 0) ? 0.13f : 0.3f;
    }

    /* renamed from: b */
    public static final String m80699b(@NotNull EgdsBasicMap egdsBasicMap) {
        Object next;
        EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature;
        EgdsMapFeature egdsMapFeature;
        EgdsMapFeature egdsMapFeature2;
        Intrinsics.checkNotNullParameter(egdsBasicMap, "<this>");
        Iterator<T> it = egdsBasicMap.m120770i().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature2 = ((EgdsBasicMap.Marker) next).getOnEGDSMapFeature();
            nn0 type = (onEGDSMapFeature2 == null || (egdsMapFeature2 = onEGDSMapFeature2.getEgdsMapFeature()) == null) ? null : egdsMapFeature2.getType();
            if (type == nn0.f196487i || type == nn0.f196486h) {
                break;
            }
        }
        EgdsBasicMap.Marker marker = (EgdsBasicMap.Marker) next;
        if (marker == null || (onEGDSMapFeature = marker.getOnEGDSMapFeature()) == null || (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) == null) {
            return null;
        }
        return egdsMapFeature.getId();
    }

    /* renamed from: c */
    public static final float m80700c(String str, String str2, float f14) {
        if (str == null || str.length() == 0) {
            return 0.05f;
        }
        return (str2 == null || str2.length() == 0 || f14 == 0.13f) ? 0.35f : 0.425f;
    }

    /* renamed from: d */
    public static final String m80701d(@NotNull PropertyMapQuery.Summary summary) {
        Object next;
        PropertyMapQuery.OnLodgingCard onLodgingCard;
        LodgingCard lodgingCard;
        LodgingCard lodgingCard2;
        Intrinsics.checkNotNullParameter(summary, "<this>");
        if (summary.getMap() == null) {
            return null;
        }
        Iterator<T> it = summary.getMap().m98592c().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            PropertyMapQuery.OnLodgingCard onLodgingCard2 = ((PropertyMapQuery.MapCard) next).getOnLodgingCard();
            if (Intrinsics.m123810e((onLodgingCard2 == null || (lodgingCard2 = onLodgingCard2.getLodgingCard()) == null) ? null : lodgingCard2.getId(), summary.getId())) {
                break;
            }
        }
        PropertyMapQuery.MapCard mapCard = (PropertyMapQuery.MapCard) next;
        if (mapCard == null || (onLodgingCard = mapCard.getOnLodgingCard()) == null || (lodgingCard = onLodgingCard.getLodgingCard()) == null) {
            return null;
        }
        return lodgingCard.getId();
    }

    /* renamed from: e */
    public static final boolean m80702e(@NotNull PropertyEGDSImageCard propertyEGDSImageCard) {
        Intrinsics.checkNotNullParameter(propertyEGDSImageCard, "<this>");
        return propertyEGDSImageCard.getTitle() == null && propertyEGDSImageCard.getSubTitle() == null && propertyEGDSImageCard.getDescription() == null && propertyEGDSImageCard.getImage() == null;
    }

    /* renamed from: f */
    public static final boolean m80703f(@NotNull String str, @NotNull List<EgdsBasicMap.Marker> markers) {
        nn0 type;
        Object next;
        EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature;
        EgdsMapFeature egdsMapFeature;
        EgdsMapFeature egdsMapFeature2;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(markers, "markers");
        Iterator<T> it = markers.iterator();
        while (true) {
            type = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            EgdsBasicMap.OnEGDSMapFeature onEGDSMapFeature2 = ((EgdsBasicMap.Marker) next).getOnEGDSMapFeature();
            if (Intrinsics.m123810e(str, (onEGDSMapFeature2 == null || (egdsMapFeature2 = onEGDSMapFeature2.getEgdsMapFeature()) == null) ? null : egdsMapFeature2.getId())) {
                break;
            }
        }
        EgdsBasicMap.Marker marker = (EgdsBasicMap.Marker) next;
        if (marker != null && (onEGDSMapFeature = marker.getOnEGDSMapFeature()) != null && (egdsMapFeature = onEGDSMapFeature.getEgdsMapFeature()) != null) {
            type = egdsMapFeature.getType();
        }
        return type == nn0.f196485g;
    }

    @NotNull
    /* renamed from: g */
    public static final Event m80704g(@NotNull PropertyMapCallToAction.Event event) {
        Intrinsics.checkNotNullParameter(event, "<this>");
        ClickStreamEventFragment clickStreamEventFragment = event.getClickStreamEventFragment();
        return new Event(clickStreamEventFragment.getEventType(), clickStreamEventFragment.getEventCategory(), clickStreamEventFragment.getEventName(), clickStreamEventFragment.getEventVersion(), clickStreamEventFragment.getActionLocation(), null, 32, null);
    }

    /* renamed from: h */
    public static final boolean m80705h(@NotNull PropertyMapQuery.Summary summary, boolean z14) {
        PropertyMapQuery.CallToAction callToAction;
        Intrinsics.checkNotNullParameter(summary, "<this>");
        if (z14) {
            return false;
        }
        PropertyMapQuery.Map map = summary.getMap();
        return ((map == null || (callToAction = map.getCallToAction()) == null) ? null : callToAction.getPropertyMapCallToAction()) != null && m80701d(summary) == null;
    }

    /* renamed from: i */
    public static final void m80706i(@NotNull InterfaceC74590v interfaceC74590v, PropertyMapCallToAction.Event event) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        if (event != null) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, MapChooseRoomSelected.INSTANCE.builder(m80704g(event), new Identifiers(null), new Experience("lodging.Details.Map", null, 2, null)).build(), null, 2, null);
        }
    }
}
