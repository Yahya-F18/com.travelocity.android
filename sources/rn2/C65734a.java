package rn2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;
import w91.Event;
import w91.Experience;
import w91.ProductListItem;
import w91.QuestionAndAnswerOverlayPresented;
import x91.QuestionAndAnswerSearchInitiated;

/* compiled from: TrackTravelerQAEvents.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ltz2/v;", "Lke/a;", "analytics", "", "b", "(Ltz2/v;Lke/a;)V", "", "guestRatingCount", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lke/a;I)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rn2.a */
/* loaded from: classes2.dex */
public final class C65734a {
    /* renamed from: a */
    public static final void m206039a(@NotNull InterfaceC74590v interfaceC74590v, @NotNull ClickStreamEventFragment analytics, int i14) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        String eventType = analytics.getEventType();
        String eventVersion = analytics.getEventVersion();
        Event event = new Event(eventType, analytics.getEventCategory(), analytics.getEventName(), eventVersion, analytics.getActionLocation(), null, 32, null);
        Experience experienceM248046a = Experience.INSTANCE.m248047a("Product Details").m248046a();
        interfaceC74590v.track(QuestionAndAnswerOverlayPresented.INSTANCE.m248050a(event, experienceM248046a).m248049b(new ProductListItem[]{new ProductListItem(Integer.valueOf(i14))}).m248048a(), "");
    }

    /* renamed from: b */
    public static final void m206040b(@NotNull InterfaceC74590v interfaceC74590v, @NotNull ClickStreamEventFragment analytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        String eventType = analytics.getEventType();
        String eventVersion = analytics.getEventVersion();
        interfaceC74590v.track(QuestionAndAnswerSearchInitiated.INSTANCE.m259286a(new x91.Event(eventType, analytics.getEventCategory(), analytics.getEventName(), eventVersion, analytics.getActionLocation(), null, 32, null), x91.Experience.INSTANCE.m259284a("Product Details").m259283a()).m259285a(), "");
    }
}
