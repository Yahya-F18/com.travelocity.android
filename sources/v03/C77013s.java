package v03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.C71320v;

/* compiled from: TelemetryProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lv03/r;", "Lt03/v;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv03/r;Lt03/v;)V", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.s */
/* loaded from: classes3.dex */
public final class C77013s {
    /* renamed from: a */
    public static final void m241398a(@NotNull InterfaceC77012r interfaceC77012r, @NotNull C71320v event) {
        Intrinsics.checkNotNullParameter(interfaceC77012r, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event instanceof InterfaceC77003i) {
            return;
        }
        interfaceC77012r.log(event, event.getData(), event.getError());
    }
}
