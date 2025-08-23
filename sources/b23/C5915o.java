package b23;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.ClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;
import t03.C71301c;

/* compiled from: ClickStreamAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lb23/o;", "Lt03/c;", "", "eventName", "", "payload", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b23.o */
/* loaded from: classes3.dex */
public final class C5915o extends C71301c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5915o(@NotNull String eventName, String str, String str2) {
        super(new ClickstreamAnalyticsData(eventName, str2 == null ? "1.0.0" : str2, str == null ? "" : str));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
