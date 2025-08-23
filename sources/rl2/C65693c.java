package rl2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClickStreamEventFragment;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oa1.AdditionalContext;
import oa1.C57214e;
import oa1.C57215f;
import oa1.C57217h;
import oa1.Event;
import oa1.Experience;
import oa1.ImageGallery;
import oa1.ReserveRoomSelected;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: ProductAmenitiesEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ltz2/v;", "Lke/a;", "analytics", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Lke/a;)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rl2.c */
/* loaded from: classes2.dex */
public final class C65693c {
    /* renamed from: a */
    public static final void m205885a(@NotNull InterfaceC74590v interfaceC74590v, @NotNull ClickStreamEventFragment analytics) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        String eventType = analytics.getEventType();
        String eventVersion = analytics.getEventVersion();
        interfaceC74590v.track(ReserveRoomSelected.INSTANCE.m178394a(new Event(eventType, analytics.getEventCategory(), analytics.getEventName(), eventVersion, analytics.getActionLocation(), null, 32, null), Experience.INSTANCE.m178392a("Product Details").m178391a(), new C57215f[0], AdditionalContext.INSTANCE.m178390a(new C57214e[0], new ImageGallery("Product Details", 0)).m178389a(), new C57217h[0]).m178393a(), "");
    }
}
