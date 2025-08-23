package androidx.compose.material;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.material.C2764j3;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Strings.android.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/material/j3;", "string", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;I)Ljava/lang/String;", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.k3 */
/* loaded from: classes.dex */
public final class C2769k3 {
    @NotNull
    /* renamed from: a */
    public static final String m10950a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-726638443, i15, -1, "androidx.compose.material.getString (Strings.android.kt:24)");
        }
        interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        Resources resources = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
        C2764j3.Companion companion = C2764j3.INSTANCE;
        String string = C2764j3.m10917i(i14, companion.m10922e()) ? resources.getString(C3067R.string.navigation_menu) : C2764j3.m10917i(i14, companion.m10918a()) ? resources.getString(C3067R.string.close_drawer) : C2764j3.m10917i(i14, companion.m10919b()) ? resources.getString(C3067R.string.close_sheet) : C2764j3.m10917i(i14, companion.m10920c()) ? resources.getString(C3067R.string.default_error_message) : C2764j3.m10917i(i14, companion.m10921d()) ? resources.getString(C3067R.string.dropdown_menu) : C2764j3.m10917i(i14, companion.m10924g()) ? resources.getString(C3067R.string.range_start) : C2764j3.m10917i(i14, companion.m10923f()) ? resources.getString(C3067R.string.range_end) : "";
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return string;
    }
}
