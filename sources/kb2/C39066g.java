package kb2;

import android.content.Context;
import androidx.core.app.C3747q;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tv2.C74229b0;
import vj0.InterfaceC77835d;

/* compiled from: CheckSystemNotificationPermission.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroid/content/Context;", "appContext", "Lkotlin/Function0;", "", "performMutation", "Lvj0/d;", "egSignalProvider", "Lkotlin/Function1;", "", "notificationsEnabled", "b", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;Lvj0/d;Lkotlin/jvm/functions/Function1;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.g */
/* loaded from: classes19.dex */
public final class C39066g {
    /* renamed from: b */
    public static final void m116652b(@NotNull Context appContext, @NotNull Function0<Unit> performMutation, @NotNull InterfaceC77835d egSignalProvider, @NotNull Function1<? super Context, Boolean> notificationsEnabled) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(performMutation, "performMutation");
        Intrinsics.checkNotNullParameter(egSignalProvider, "egSignalProvider");
        Intrinsics.checkNotNullParameter(notificationsEnabled, "notificationsEnabled");
        if (notificationsEnabled.invoke(appContext).booleanValue()) {
            performMutation.invoke();
        } else {
            egSignalProvider.publish(new C74229b0(performMutation));
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m116653c(Context context, Function0 function0, InterfaceC77835d interfaceC77835d, Function1 function1, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            function1 = new Function1() { // from class: kb2.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Boolean.valueOf(C39066g.m116654d((Context) obj2));
                }
            };
        }
        m116652b(context, function0, interfaceC77835d, function1);
    }

    /* renamed from: d */
    public static final boolean m116654d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C3747q.m16418c(context).m16421a();
    }
}
