package tv2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripMutationSignals.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\u000b\u0010\bR\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\r\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\u0014"}, m122960d2 = {"Ltv2/a;", "", "<init>", "()V", "Ltv2/y;", "b", "Ltv2/y;", PhoneLaunchActivity.TAG, "()Ltv2/y;", "saveUnSaveStartSignal", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "saveUnSaveEndSignal", "e", "saveUnSaveErrorSignal", "refreshRemoveStartSignal", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "refreshRemoveEndSignal", "g", "refreshRemoveErrorSignal", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.a */
/* loaded from: classes2.dex */
public final class C74226a {

    /* renamed from: a */
    @NotNull
    public static final C74226a f299965a = new C74226a();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C74273y saveUnSaveStartSignal;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C74273y saveUnSaveEndSignal;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C74273y saveUnSaveErrorSignal;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final C74273y refreshRemoveStartSignal;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final C74273y refreshRemoveEndSignal;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final C74273y refreshRemoveErrorSignal;

    static {
        C74274z c74274z = C74274z.f300130a;
        saveUnSaveStartSignal = c74274z.m234048c();
        saveUnSaveEndSignal = c74274z.m234046a();
        saveUnSaveErrorSignal = c74274z.m234047b();
        refreshRemoveStartSignal = c74274z.m234048c();
        refreshRemoveEndSignal = c74274z.m234046a();
        refreshRemoveErrorSignal = c74274z.m234047b();
    }

    @NotNull
    /* renamed from: a */
    public final C74273y m233933a() {
        return refreshRemoveEndSignal;
    }

    @NotNull
    /* renamed from: b */
    public final C74273y m233934b() {
        return refreshRemoveErrorSignal;
    }

    @NotNull
    /* renamed from: c */
    public final C74273y m233935c() {
        return refreshRemoveStartSignal;
    }

    @NotNull
    /* renamed from: d */
    public final C74273y m233936d() {
        return saveUnSaveEndSignal;
    }

    @NotNull
    /* renamed from: e */
    public final C74273y m233937e() {
        return saveUnSaveErrorSignal;
    }

    @NotNull
    /* renamed from: f */
    public final C74273y m233938f() {
        return saveUnSaveStartSignal;
    }
}
