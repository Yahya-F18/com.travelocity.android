package wh2;

import ab1.Event;
import ab1.Experience;
import ab1.RoomUpgradeNudgePresented;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: UpgradeNudgeTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ltz2/v;", "", "pageName", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltz2/v;Ljava/lang/String;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wh2.q */
/* loaded from: classes19.dex */
public final class C79487q {
    /* renamed from: a */
    public static final void m250646a(@NotNull InterfaceC74590v interfaceC74590v, @NotNull String pageName) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        InterfaceC74590v.a.m234668b(interfaceC74590v, RoomUpgradeNudgePresented.INSTANCE.m1234a(new Event(null, null, null, null, null, 31, null), new Experience(pageName)).m1233a(), null, 2, null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m250647b(InterfaceC74590v interfaceC74590v, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = "Product Details";
        }
        m250646a(interfaceC74590v, str);
    }
}
