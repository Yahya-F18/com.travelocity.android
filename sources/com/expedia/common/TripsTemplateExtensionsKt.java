package com.expedia.common;

import com.expedia.bookings.androidcommon.extensions.MapExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.Template;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.data.template.TemplateComponentMetadata;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.p063eg.android.core.template.models.TemplateResponse;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import defpackage.C86409z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsTemplateExtensions.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\f\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0000\u001a\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n*\b\u0012\u0004\u0012\u00020\f0\nH\u0002\u001a\f\u0010\r\u001a\u00020\u000b*\u00020\fH\u0002\u001a\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u0004\u0018\u00010\u0010H\u0002\u001a\u0012\u0010\u0011\u001a\u00020\u0002*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0002\u001a\u001a\u0010\u0018\u001a\u00020\u0002*\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0002\" \u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u000e\u0010\u0005\u001a\u00020\u0002X\u0080T¢\u0006\u0002\n\u0000\"\u0018\u0010\u0014\u001a\u00020\u0002*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"coreTemplateHeaders", "", "", "getCoreTemplateHeaders", "()Ljava/util/Map;", "TRIPS_TEMPLATE_ID", "toBexTemplate", "Lcom/expedia/bookings/data/template/Template;", "Lcom/eg/android/core/template/models/TemplateResponse;", "toBexTemplateComponents", "", "Lcom/expedia/bookings/data/template/TemplateComponent;", "Lcom/eg/android/core/template/models/TemplateComponent;", "toBexTemplateComponent", "toBexTemplateComponentMetadata", "Lcom/expedia/bookings/data/template/TemplateComponentMetadata;", "Lcom/eg/android/core/template/models/TemplateComponentMetadata;", "buildTripsPlatformURL", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "expUserId", "viewType", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;", "getViewType", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$ItemDetails;)Ljava/lang/String;", "mapToQuery", "trips_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class TripsTemplateExtensionsKt {

    @NotNull
    public static final String TRIPS_TEMPLATE_ID = "trips-template-redirect";

    @NotNull
    private static final Map<String, String> coreTemplateHeaders = C41077t.m123594n(TuplesKt.m122991a("client-platform", "ANDROID"), TuplesKt.m122991a("X-EXTRAS", InterfaceC20301b.a.f69438p));

    @NotNull
    public static final String buildTripsPlatformURL(@NotNull TripsViewArgs tripsViewArgs, @NotNull String expUserId) {
        Intrinsics.checkNotNullParameter(tripsViewArgs, "<this>");
        Intrinsics.checkNotNullParameter(expUserId, "expUserId");
        String strM271146b = C86409z.m271146b(expUserId);
        if (tripsViewArgs instanceof TripsViewArgs.Overview) {
            TripsViewArgs.Overview overview = (TripsViewArgs.Overview) tripsViewArgs;
            return "eg:///trips/overview?tripId=" + overview.getTripViewId() + mapToQuery(overview.getDeepLinkQueryParams()) + "&c=" + strM271146b;
        }
        if (tripsViewArgs instanceof TripsViewArgs.TripAssist) {
            return "eg:///trips/assist?tripId=" + ((TripsViewArgs.TripAssist) tripsViewArgs).getTripViewId() + "&c=" + strM271146b;
        }
        if (tripsViewArgs instanceof TripsViewArgs.ItemDetails) {
            TripsViewArgs.ItemDetails itemDetails = (TripsViewArgs.ItemDetails) tripsViewArgs;
            return "eg:///trips/details?tripId=" + itemDetails.getTripViewId() + "&itemId=" + itemDetails.getItemId() + getViewType(itemDetails) + "&c=" + strM271146b;
        }
        if (tripsViewArgs instanceof TripsViewArgs.Invite) {
            return "eg:///trips/pending-invite?inviteId=" + ((TripsViewArgs.Invite) tripsViewArgs).getInviteId() + "&c=" + strM271146b;
        }
        if (tripsViewArgs instanceof TripsViewArgs.Trips) {
            return "eg:///trips?c=" + strM271146b + TripsViewArgsExtensionsKt.getDestination((TripsViewArgs.Trips) tripsViewArgs);
        }
        if (!(tripsViewArgs instanceof TripsViewArgs.RideShare)) {
            return "";
        }
        TripsViewArgs.RideShare rideShare = (TripsViewArgs.RideShare) tripsViewArgs;
        return "eg:///trips/rideshare?tripId=" + rideShare.getTripViewId() + "&itemId=" + rideShare.getItemId();
    }

    @NotNull
    public static final Map<String, String> getCoreTemplateHeaders() {
        return coreTemplateHeaders;
    }

    private static final String getViewType(TripsViewArgs.ItemDetails itemDetails) {
        boolean showConfirmationView = itemDetails.getShowConfirmationView();
        Boolean boolValueOf = Boolean.valueOf(showConfirmationView);
        if (!showConfirmationView) {
            boolValueOf = null;
        }
        String str = boolValueOf != null ? "&viewType=booking_confirmation_view" : null;
        return str == null ? "" : str;
    }

    private static final String mapToQuery(Map<String, String> map) {
        Map<String, String> map2 = !map.isEmpty() ? map : null;
        String strJoinToString$default = map2 != null ? MapExtensionsKt.joinToString$default(map2, "&", "=", "&", null, 8, null) : null;
        return strJoinToString$default == null ? "" : strJoinToString$default;
    }

    @NotNull
    public static final Template toBexTemplate(@NotNull TemplateResponse templateResponse) {
        Intrinsics.checkNotNullParameter(templateResponse, "<this>");
        return new Template(templateResponse.getId(), templateResponse.getVersion(), toBexTemplateComponents(templateResponse.getComponents()));
    }

    private static final TemplateComponent toBexTemplateComponent(com.p063eg.android.core.template.models.TemplateComponent templateComponent) {
        Map mapM123602v;
        String type = templateComponent.getType();
        TemplateComponentMetadata bexTemplateComponentMetadata = toBexTemplateComponentMetadata(templateComponent.getMetadata());
        List<TemplateComponent> bexTemplateComponents = toBexTemplateComponents(templateComponent.getChildren());
        Map<String, Object> config = templateComponent.getConfig();
        if (config != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : config.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                arrayList.add(TuplesKt.m122991a((String) entry2.getKey(), String.valueOf(entry2.getValue())));
            }
            mapM123602v = C41077t.m123602v(arrayList);
        } else {
            mapM123602v = null;
        }
        return new TemplateComponent(type, bexTemplateComponentMetadata, bexTemplateComponents, mapM123602v);
    }

    private static final TemplateComponentMetadata toBexTemplateComponentMetadata(com.p063eg.android.core.template.models.TemplateComponentMetadata templateComponentMetadata) {
        if (templateComponentMetadata != null) {
            return new TemplateComponentMetadata(templateComponentMetadata.getId());
        }
        return null;
    }

    private static final List<TemplateComponent> toBexTemplateComponents(List<com.p063eg.android.core.template.models.TemplateComponent> list) {
        List<com.p063eg.android.core.template.models.TemplateComponent> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toBexTemplateComponent((com.p063eg.android.core.template.models.TemplateComponent) it.next()));
        }
        return arrayList;
    }
}
