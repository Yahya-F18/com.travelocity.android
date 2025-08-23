package av2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import tv2.C74273y;
import tv2.EnumC74261r0;
import tv2.InterfaceC74271w0;

/* compiled from: CreateTripItineraryTemplateMutation.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0006\u001a\u0004\b\u0005\u0010\b¨\u0006\u000e"}, m122960d2 = {"Lav2/e;", "", "<init>", "()V", "Ltv2/y;", "b", "Ltv2/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltv2/y;", "COMPLETE", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "LOADING", "d", "ERROR", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: av2.e */
/* loaded from: classes2.dex */
public final class C5464e {

    /* renamed from: a */
    @NotNull
    public static final C5464e f29376a = new C5464e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final C74273y COMPLETE;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C74273y LOADING;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C74273y ERROR;

    static {
        EnumC74261r0 enumC74261r0 = EnumC74261r0.f300094t;
        COMPLETE = new C74273y(InterfaceC74271w0.a.f300123a, enumC74261r0);
        LOADING = new C74273y(InterfaceC74271w0.c.f300125a, enumC74261r0);
        ERROR = new C74273y(InterfaceC74271w0.b.f300124a, enumC74261r0);
    }

    @NotNull
    /* renamed from: a */
    public final C74273y m25217a() {
        return COMPLETE;
    }

    @NotNull
    /* renamed from: b */
    public final C74273y m25218b() {
        return ERROR;
    }

    @NotNull
    /* renamed from: c */
    public final C74273y m25219c() {
        return LOADING;
    }
}
