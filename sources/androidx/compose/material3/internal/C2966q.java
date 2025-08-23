package androidx.compose.material3.internal;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: Strings.android.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0005"}, m122960d2 = {"Landroidx/compose/material3/internal/p;", "string", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;I)Ljava/lang/String;", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.internal.q */
/* loaded from: classes.dex */
public final class C2966q {
    @NotNull
    /* renamed from: a */
    public static final String m11878a(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-907677715, i15, -1, "androidx.compose.material3.internal.getString (Strings.android.kt:30)");
        }
        interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f());
        String string = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getString(i14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return string;
    }
}
