package nf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gw0.CancellationPolicyViewed;
import gw0.Event;
import gw0.Experience;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: TrackCancellationPolicyTimeline.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\u0007\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ltz2/v;", "", "payload", "pageName", "", "b", "(Ltz2/v;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nf2.a */
/* loaded from: classes19.dex */
public final class C55047a {
    /* renamed from: a */
    public static final void m171261a(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.HIS.CancellationPolicy.Seen", null, null, null, 14, null);
    }

    /* renamed from: b */
    public static final void m171262b(@NotNull InterfaceC74590v interfaceC74590v, String str, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Event eventM91962a = Event.INSTANCE.m91963a().m91962a();
        if (str == null || !StringsKt.m130301U(str, eventM91962a.getEventName(), false, 2, null)) {
            return;
        }
        interfaceC74590v.track(CancellationPolicyViewed.INSTANCE.m91960a(eventM91962a, Experience.INSTANCE.m91965a(pageName).m91964a()).m91959a(), str);
    }

    /* renamed from: c */
    public static /* synthetic */ void m171263c(InterfaceC74590v interfaceC74590v, String str, String str2, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str2 = "Product Details";
        }
        m171262b(interfaceC74590v, str, str2);
    }
}
