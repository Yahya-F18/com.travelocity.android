package v03;

import com.expedia.bookings.utils.BranchConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TelemetryProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lv03/k;", "", "", "getEventName", "()Ljava/lang/String;", "eventName", "Lv03/m;", "getLevel", "()Lv03/m;", BranchConstants.BRANCH_EVENT_LEVEL, "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v03.k */
/* loaded from: classes3.dex */
public interface InterfaceC77005k {

    /* compiled from: TelemetryProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v03.k$a */
    public static final class a {
        @NotNull
        /* renamed from: a */
        public static String m241387a(@NotNull InterfaceC77005k interfaceC77005k) {
            String name = interfaceC77005k.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }
    }

    @NotNull
    String getEventName();

    @NotNull
    EnumC77007m getLevel();
}
