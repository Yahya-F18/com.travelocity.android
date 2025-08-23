package uw2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import vb3.AbstractC77607a;
import vb3.AbstractC77610d;
import vb3.AbstractC77612f;
import vb3.EnumC77613g;
import w12.EnumC78671a;

/* compiled from: TripLiteEntryPointView.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Luw2/g;", "", "<init>", "()V", "", "toggleState", "Ltz2/o;", "experimentProvider", "b", "(ZLtz2/o;)Z", "Lvb3/d$b;", "Lvb3/d$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvb3/d$b;", "notificationBadge", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uw2.g */
/* loaded from: classes2.dex */
public final class C76747g {

    /* renamed from: a */
    @NotNull
    public static final C76747g f311371a = new C76747g();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AbstractC77610d.Notification notificationBadge = new AbstractC77610d.Notification(new AbstractC77612f.b(EnumC77613g.f316531d), AbstractC77607a.b.f316455a);

    @NotNull
    /* renamed from: a */
    public final AbstractC77610d.Notification m240454a() {
        return notificationBadge;
    }

    /* renamed from: b */
    public final boolean m240455b(boolean toggleState, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        return toggleState && !experimentProvider.resolveExperimentAndLog(EnumC78671a.f322478X1.getId()).isControl();
    }
}
