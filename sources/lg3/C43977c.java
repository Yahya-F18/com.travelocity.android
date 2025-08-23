package lg3;

import android.location.Location;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.CoordinatesInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: DipItem.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ln0/d3;", "Landroid/location/Location;", "Lma/w0;", "Lmd0/m50;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d3;)Lma/w0;", "discover_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lg3.c */
/* loaded from: classes6.dex */
public final class C43977c {
    @NotNull
    /* renamed from: a */
    public static final AbstractC46506w0<CoordinatesInput> m138279a(@NotNull InterfaceC53426d3<? extends Location> interfaceC53426d3) {
        Intrinsics.checkNotNullParameter(interfaceC53426d3, "<this>");
        Location value = interfaceC53426d3.getValue();
        return value == null ? AbstractC46506w0.INSTANCE.m146517a() : AbstractC46506w0.INSTANCE.m146518b(new CoordinatesInput(value.getLatitude(), value.getLongitude()));
    }
}
