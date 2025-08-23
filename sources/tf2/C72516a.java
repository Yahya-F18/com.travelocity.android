package tf2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import md0.vr0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DateSelectorAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, m122960d2 = {"Ltf2/a;", "", "<init>", "()V", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/l;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tf2.a */
/* loaded from: classes19.dex */
public final class C72516a {

    /* renamed from: a */
    @NotNull
    public static final C72516a f291101a = new C72516a();

    @NotNull
    /* renamed from: a */
    public final ClientSideAnalytics m226651a() {
        return new ClientSideAnalytics("Infosite Change Dates", "App.Hotels.IS.ChangeDates", vr0.f205000g);
    }

    @NotNull
    /* renamed from: b */
    public final ClientSideAnalytics m226652b() {
        return new ClientSideAnalytics("Calendar closed", "App.Hotels.Calendar.Done", vr0.f205000g);
    }
}
