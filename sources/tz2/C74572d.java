package tz2;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vx3.C78546a;
import yz2.SystemEvent;

/* compiled from: TelemetryProvider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\t\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Ltz2/d;", "Ltz2/u;", "<init>", "()V", "Lyz2/a;", "event", "", "", "data", GrowthMobileProviderImpl.MESSAGE, "", "throwable", "", "log", "(Lyz2/a;Ljava/util/Map;Ljava/lang/String;Ljava/lang/Throwable;)V", "", "(Lyz2/a;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Throwable;)V", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.d */
/* loaded from: classes2.dex */
public final class C74572d implements InterfaceC74589u {
    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent event, @NotNull Map<String, String> data, @NotNull String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(message, "message");
        if (throwable != null) {
            C78546a.INSTANCE.mo246642h(6, event.getLevel() + " : " + event.getName() + " " + message + " " + data, throwable);
            return;
        }
        C78546a.INSTANCE.mo246642h(3, event.getLevel() + " : " + event.getName() + " " + message + " " + data, new Object[0]);
    }

    @Override // tz2.InterfaceC74589u
    public void log(@NotNull SystemEvent event, Object data, @NotNull String message, Throwable throwable) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(message, "message");
        if (throwable != null) {
            C78546a.INSTANCE.mo246642h(6, event.getLevel() + " : " + event.getName() + " " + message + " " + data, throwable);
            return;
        }
        C78546a.INSTANCE.mo246642h(3, event.getLevel() + " : " + event.getName() + " " + message + " " + data, new Object[0]);
    }
}
