package ex2;

import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import fp0.Event;
import fp0.SearchLocationClosed;
import fp0.Typeahead;
import gp0.SearchLocationOpened;
import hp0.Destination;
import hp0.SearchLocationSelected;
import hp0.SearchRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TypeaheadTracker.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\fJE\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lex2/p;", "", "Ltz2/v;", "tracking", "<init>", "(Ltz2/v;)V", "", "isDestination", "", ClickstreamPayload.JSON_PROPERTY_SERVER_PAYLOAD, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLjava/lang/String;)V", "b", "searchQuery", "name", "destinationType", "", "itemIndex", "d", "(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)Ljava/lang/String;", "Ltz2/v;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ex2.p */
/* loaded from: classes2.dex */
public final class C25965p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    public C25965p(@NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.tracking = tracking;
    }

    /* renamed from: e */
    public static /* synthetic */ void m76922e(C25965p c25965p, boolean z14, String str, String str2, String str3, String str4, Integer num, int i14, Object obj) {
        if ((i14 & 16) != 0) {
            str4 = null;
        }
        c25965p.m76926d(z14, str, str2, str3, str4, num);
    }

    /* renamed from: a */
    public final String m76923a(boolean isDestination) {
        return isDestination ? "DESTINATION" : "ORIGIN";
    }

    /* renamed from: b */
    public final void m76924b(boolean isDestination, String serverPayload) {
        this.tracking.track(new SearchLocationClosed(new Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new Typeahead(m76923a(isDestination))), serverPayload);
    }

    /* renamed from: c */
    public final void m76925c(boolean isDestination, String serverPayload) {
        this.tracking.track(new SearchLocationOpened(new gp0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new gp0.Typeahead(m76923a(isDestination))), serverPayload);
    }

    /* renamed from: d */
    public final void m76926d(boolean isDestination, String serverPayload, @NotNull String searchQuery, @NotNull String name, String destinationType, Integer itemIndex) {
        Intrinsics.checkNotNullParameter(searchQuery, "searchQuery");
        Intrinsics.checkNotNullParameter(name, "name");
        this.tracking.track(new SearchLocationSelected(new hp0.Event(null, null, null, null, null, null, null, null, SuggestionResultType.REGION, null), new SearchRequest(searchQuery), new Destination(name, destinationType), new hp0.Typeahead(m76923a(isDestination), itemIndex != null ? Integer.valueOf(itemIndex.intValue() + 1) : null, null, 4, null)), serverPayload);
    }
}
