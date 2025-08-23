package ym1;

import com.expedia.bookings.androidcommon.checkout.CheckoutTrackingEventKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gz0.ErrorListItem;
import gz0.ErrorViewed;
import gz0.Event;
import gz0.Experience;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UnrecoverableErrorTracking.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lym1/b;", "", "<init>", "()V", "Lym1/a;", "screenIdentifiers", "Lgz0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lym1/a;)Lgz0/b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ym1.b */
/* loaded from: classes18.dex */
public final class C85719b {

    /* renamed from: a */
    @NotNull
    public static final C85719b f353593a = new C85719b();

    @NotNull
    /* renamed from: a */
    public final ErrorViewed m269187a(@NotNull ErrorScreenIdentifiers screenIdentifiers) {
        Intrinsics.checkNotNullParameter(screenIdentifiers, "screenIdentifiers");
        return new ErrorViewed(new Event("Page View", "error", null, null, null, null, null, null, 252, null), new Experience("Error", "Error Screen Native HCKO", null, CheckoutTrackingEventKt.CHECKOUT_PLATFORM_NAME, null, 20, null), new ErrorListItem[]{new ErrorListItem("error_" + screenIdentifiers.getModule(), screenIdentifiers.getDescription(), screenIdentifiers.getReasonUrn())});
    }
}
