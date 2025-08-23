package b23;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.ClickstreamAnalyticsData;
import org.jetbrains.annotations.NotNull;
import t03.C71306h;
import v03.C76998d;

/* compiled from: ClickStreamAnalytics.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lb23/s;", "Lt03/h;", "", "pageName", "pageNameDetailed", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: b23.s */
/* loaded from: classes3.dex */
public final class C5923s extends C71306h {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5923s(@NotNull String pageName, String str) {
        super(new ClickstreamAnalyticsData("sign_in.succeeded", "", C76998d.m241371f("sign_in.succeeded", "1.0.0", "Outcome", "Email", pageName, str, null, false, 192, null)));
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }
}
