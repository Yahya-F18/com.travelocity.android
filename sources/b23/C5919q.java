package b23;

import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o03.ClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;
import t03.C71301c;
import v03.C76998d;
import v03.ErrorData;

/* compiled from: ClickStreamAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lb23/q;", "Lt03/c;", "", "eventName", "Lv03/j;", "error", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Lv03/j;Ljava/lang/String;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b23.q */
/* loaded from: classes3.dex */
public final class C5919q extends C71301c {
    public /* synthetic */ C5919q(String str, ErrorData errorData, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "sign_in.failed" : str, errorData, (i14 & 4) != 0 ? null : str2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C5919q(@NotNull String eventName, @NotNull ErrorData error, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(error, "error");
        String str3 = str == null ? "1.0.0" : str;
        if (Intrinsics.m123810e(eventName, "sign_up.failed")) {
            str2 = "email otp without password";
        } else {
            str2 = "email otp with password";
        }
        super(new ClickstreamAnalyticsData(eventName, str == null ? "1.0.0" : str, C76998d.m241370e(eventName, str3, "Outcome", "Naver", "initial auth step", str2, error, true)));
    }
}
