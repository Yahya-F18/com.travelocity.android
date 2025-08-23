package b23;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.ClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;
import t03.C71306h;
import v03.C76998d;

/* compiled from: ClickStreamAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lb23/x;", "Lt03/h;", "", "eventName", "method", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b23.x */
/* loaded from: classes3.dex */
public final class C5929x extends C71306h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5929x(@NotNull String eventName, @NotNull String method) {
        super(new ClickstreamAnalyticsData(eventName, "", C76998d.m241371f(eventName, "1.0.0", "Outcome", method, "initial auth step", null, null, false, 224, null)));
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(method, "method");
    }
}
