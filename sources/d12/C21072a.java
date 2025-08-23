package d12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ld1.Event;
import ld1.Experience;
import ld1.UpdateAvailableClosed;
import md1.UpdateAvailablePresented;
import nd1.UpdateAvailableSelected;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppUpgradeTrackingProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"", "actionReason", "Lnd1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Lnd1/c;", "Lmd1/c;", "b", "(Ljava/lang/String;)Lmd1/c;", "Lld1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Lld1/c;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d12.a */
/* loaded from: classes19.dex */
public final class C21072a {
    @NotNull
    /* renamed from: a */
    public static final UpdateAvailableClosed m61980a(@NotNull String actionReason) {
        Intrinsics.checkNotNullParameter(actionReason, "actionReason");
        return new UpdateAvailableClosed(new Event(null, null, null, actionReason, null, 23, null), new Experience("Home"));
    }

    @NotNull
    /* renamed from: b */
    public static final UpdateAvailablePresented m61981b(@NotNull String actionReason) {
        Intrinsics.checkNotNullParameter(actionReason, "actionReason");
        return new UpdateAvailablePresented(new md1.Event(null, null, null, actionReason, null, 23, null), new md1.Experience("Home"));
    }

    @NotNull
    /* renamed from: c */
    public static final UpdateAvailableSelected m61982c(@NotNull String actionReason) {
        Intrinsics.checkNotNullParameter(actionReason, "actionReason");
        return new UpdateAvailableSelected(new nd1.Event(null, null, null, actionReason, null, 23, null), new nd1.Experience("Home"));
    }
}
