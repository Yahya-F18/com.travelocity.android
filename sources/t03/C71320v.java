package t03;

import com.expedia.bookings.utils.BranchConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v03.EnumC77007m;
import v03.InterfaceC77005k;

/* compiled from: ULEvent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0012\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0004\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u000f¨\u0006\u001b"}, m122960d2 = {"Lt03/v;", "Lv03/k;", "Lt03/k;", "", "eventName", "Lv03/m;", BranchConstants.BRANCH_EVENT_LEVEL, "", "data", "", "error", "<init>", "(Ljava/lang/String;Lv03/m;Ljava/util/Map;Ljava/lang/Throwable;)V", "Ljava/lang/String;", "getEventName", "()Ljava/lang/String;", "Lv03/m;", "getLevel", "()Lv03/m;", "Ljava/util/Map;", "getData", "()Ljava/util/Map;", "Ljava/lang/Throwable;", "getError", "()Ljava/lang/Throwable;", "getEventClassName", "eventClassName", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: t03.v */
/* loaded from: classes3.dex */
public class C71320v implements InterfaceC77005k, InterfaceC71309k {

    @NotNull
    private final Map<String, String> data;
    private final Throwable error;

    @NotNull
    private final String eventName;

    @NotNull
    private final EnumC77007m level;

    public C71320v() {
        this(null, null, null, null, 15, null);
    }

    private final String getEventClassName() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @NotNull
    public final Map<String, String> getData() {
        return this.data;
    }

    public final Throwable getError() {
        return this.error;
    }

    @NotNull
    public String getEventClass() {
        return InterfaceC77005k.a.m241387a(this);
    }

    @Override // v03.InterfaceC77005k
    @NotNull
    public String getEventName() {
        return this.eventName;
    }

    @Override // v03.InterfaceC77005k
    @NotNull
    public EnumC77007m getLevel() {
        return this.level;
    }

    public C71320v(@NotNull String eventName, @NotNull EnumC77007m level, @NotNull Map<String, String> data, Throwable th4) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(data, "data");
        this.eventName = eventName;
        this.level = level;
        this.data = data;
        this.error = th4;
        data.put("ID", getEventName());
        data.put("CLASS_NAME", getEventClassName());
        data.put("TYPE", "UniversalLoginSDKTelemetryEvent");
    }

    public /* synthetic */ C71320v(String str, EnumC77007m enumC77007m, Map map, Throwable th4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "UniversalLoginSDKTelemetryEvent" : str, (i14 & 2) != 0 ? EnumC77007m.f312775g : enumC77007m, (i14 & 4) != 0 ? new LinkedHashMap() : map, (i14 & 8) != 0 ? null : th4);
    }
}
