package tz2;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yz2.SystemEvent;

/* compiled from: TelemetryProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JA\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ltz2/u;", "", "Lyz2/a;", "event", "", "", "data", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", "log", "(Lyz2/a;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Throwable;)V", "(Lyz2/a;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Throwable;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.u */
/* loaded from: classes2.dex */
public interface InterfaceC74589u {

    /* compiled from: TelemetryProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.u$a */
    public static final class a {
        /* renamed from: a */
        public static void m234664a(@NotNull InterfaceC74589u interfaceC74589u, @NotNull SystemEvent event, Object obj, @NotNull String message, Throwable th4) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(message, "message");
        }

        /* renamed from: b */
        public static /* synthetic */ void m234665b(InterfaceC74589u interfaceC74589u, SystemEvent c86407a, Object obj, String str, Throwable th4, int i14, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i14 & 4) != 0) {
                str = "";
            }
            if ((i14 & 8) != 0) {
                th4 = null;
            }
            interfaceC74589u.log(c86407a, obj, str, th4);
        }

        /* renamed from: c */
        public static /* synthetic */ void m234666c(InterfaceC74589u interfaceC74589u, SystemEvent c86407a, Map map, String str, Throwable th4, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
            }
            if ((i14 & 4) != 0) {
                str = "";
            }
            if ((i14 & 8) != 0) {
                th4 = null;
            }
            interfaceC74589u.log(c86407a, (Map<String, String>) map, str, th4);
        }
    }

    void log(@NotNull SystemEvent event, Object data, @NotNull String message, Throwable throwable);

    void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, @NotNull String message, Throwable throwable);
}
