package com.expedia.bookings.vac;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p308i3.C33545c;
import py2.EnumC61683f;
import py2.InterfaceC61684g;

/* compiled from: VacActionRouterImpl.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/vac/VacActionRouterImpl;", "Lpy2/g;", "<init>", "()V", "Lpy2/f;", "routeType", "", "value", "Landroid/content/Context;", "context", "", "navigate", "(Lpy2/f;Ljava/lang/String;Landroid/content/Context;)V", "vac_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class VacActionRouterImpl implements InterfaceC61684g {
    public static final int $stable = 0;

    @Override // py2.InterfaceC61684g
    public void navigate(@NotNull EnumC61683f routeType, @NotNull String value, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setClassName(context, "com.expedia.bookings.activity.DeepLinkRouterActivity");
        intent.setData(Uri.parse(value));
        Pair pairM122991a = TuplesKt.m122991a("buildNewTask", Boolean.TRUE);
        Boolean bool = Boolean.FALSE;
        intent.putExtras(C33545c.m99648b(pairM122991a, TuplesKt.m122991a("isInternalDeepLink", bool), TuplesKt.m122991a("shouldPlayAnimation", bool), TuplesKt.m122991a(Constants.OPEN_LAUNCH_SCREEN_ON_BACK, bool)));
        context.startActivity(intent);
    }
}
