package du2;

import android.webkit.URLUtil;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import k50.TripsUIEGClickstreamEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import qp0.Event;
import qp0.SearchRequest;
import qp0.TripMessagePresented;
import rp0.TripMessageSelected;

/* compiled from: TripItemContextualCardsUtils.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001d\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\u00012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lk50/g;", "", "currentLocationSearchBool", "Lqp0/c;", "b", "(Lk50/g;Ljava/lang/Boolean;)Lqp0/c;", "Lrp0/c;", "d", "(Lk50/g;Ljava/lang/Boolean;)Lrp0/c;", "", "url", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Z", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du2.o */
/* loaded from: classes2.dex */
public final class C23265o {
    /* renamed from: a */
    public static final boolean m68181a(String str) {
        return (str == null || StringsKt.m130339n0(str) || !URLUtil.isValidUrl(str)) ? false : true;
    }

    @NotNull
    /* renamed from: b */
    public static final TripMessagePresented m68182b(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent, Boolean bool) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new TripMessagePresented(new Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null), new SearchRequest(bool));
    }

    /* renamed from: c */
    public static /* synthetic */ TripMessagePresented m68183c(TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = null;
        }
        return m68182b(tripsUIEGClickstreamEvent, bool);
    }

    @NotNull
    /* renamed from: d */
    public static final TripMessageSelected m68184d(@NotNull TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent, Boolean bool) {
        Intrinsics.checkNotNullParameter(tripsUIEGClickstreamEvent, "<this>");
        return new TripMessageSelected(new rp0.Event(tripsUIEGClickstreamEvent.getEventType(), tripsUIEGClickstreamEvent.getEventCategory(), tripsUIEGClickstreamEvent.getEventName(), tripsUIEGClickstreamEvent.getEventVersion(), tripsUIEGClickstreamEvent.getActionLocation(), tripsUIEGClickstreamEvent.getActionReason(), null, null, 192, null), new rp0.SearchRequest(bool));
    }

    /* renamed from: e */
    public static /* synthetic */ TripMessageSelected m68185e(TripsUIEGClickstreamEvent tripsUIEGClickstreamEvent, Boolean bool, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            bool = null;
        }
        return m68184d(tripsUIEGClickstreamEvent, bool);
    }
}
