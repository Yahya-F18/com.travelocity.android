package p420m0;

import android.app.Activity;
import androidx.compose.p019ui.graphics.C3217r1;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p402l8.InterfaceC43239m;
import p420m0.WindowSizeClass;

/* compiled from: AndroidWindowSizeClass.android.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Landroid/app/Activity;", "activity", "Lm0/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Activity;Landroidx/compose/runtime/a;I)Lm0/c;", "material3-window-size-class_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m0.a */
/* loaded from: classes.dex */
public final class C45722a {
    @NotNull
    /* renamed from: a */
    public static final WindowSizeClass m144029a(@NotNull Activity activity, InterfaceC3048a interfaceC3048a, int i14) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(866044206, i14, -1, "androidx.compose.material3.windowsizeclass.calculateWindowSizeClass (AndroidWindowSizeClass.android.kt:36)");
        }
        interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        WindowSizeClass windowSizeClassM144050b = WindowSizeClass.Companion.m144050b(WindowSizeClass.INSTANCE, ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6760n(C3217r1.m13555e(InterfaceC43239m.INSTANCE.m136454a().mo136453b(activity).m136451a()).m61932q()), null, null, 6, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return windowSizeClassM144050b;
    }
}
