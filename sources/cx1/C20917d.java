package cx1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightTimeLine.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u000f\u0010\u0012R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\u0016R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0014\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lcx1/d;", "", "Lcx1/a;", "start", "end", "Lge/c9;", "primary", "", "secondary", "", "stops", "Lcx1/c;", "theme", "<init>", "(Lcx1/a;Lcx1/a;Lge/c9;Ljava/util/List;ILcx1/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcx1/a;", "d", "()Lcx1/a;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/c9;", "()Lge/c9;", "Ljava/util/List;", "()Ljava/util/List;", "e", "I", "()I", PhoneLaunchActivity.TAG, "Lcx1/c;", "()Lcx1/c;", "deal-discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cx1.d */
/* loaded from: classes18.dex */
public final class C20917d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final FlightDurationSection start;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final FlightDurationSection end;

    /* renamed from: c, reason: from kotlin metadata */
    public final EgdsStylizedText primary;

    /* renamed from: d, reason: from kotlin metadata */
    public final List<EgdsStylizedText> secondary;

    /* renamed from: e, reason: from kotlin metadata */
    public final int stops;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC20916c theme;

    public C20917d(@NotNull FlightDurationSection start, @NotNull FlightDurationSection end, EgdsStylizedText egdsStylizedText, List<EgdsStylizedText> list, int i14, @NotNull EnumC20916c theme) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(theme, "theme");
        this.start = start;
        this.end = end;
        this.primary = egdsStylizedText;
        this.secondary = list;
        this.stops = i14;
        this.theme = theme;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final FlightDurationSection getEnd() {
        return this.end;
    }

    /* renamed from: b, reason: from getter */
    public final EgdsStylizedText getPrimary() {
        return this.primary;
    }

    /* renamed from: c */
    public final List<EgdsStylizedText> m61203c() {
        return this.secondary;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final FlightDurationSection getStart() {
        return this.start;
    }

    /* renamed from: e, reason: from getter */
    public final int getStops() {
        return this.stops;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final EnumC20916c getTheme() {
        return this.theme;
    }
}
