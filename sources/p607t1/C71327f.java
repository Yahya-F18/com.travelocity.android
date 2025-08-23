package p607t1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.InterfaceC42755d;

/* compiled from: PrimitiveResources.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u00002\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "id", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/runtime/a;I)I", "", "b", "(ILandroidx/compose/runtime/a;I)[I", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;I)F", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t1.f */
/* loaded from: classes.dex */
public final class C71327f {
    /* renamed from: a */
    public static final float m223050a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        if (C3049b.m12463J()) {
            C3049b.m12472S(804324951, i15, -1, "androidx.compose.ui.res.dimensionResource (PrimitiveResources.android.kt:75)");
        }
        float fM134762p = C42759h.m134762p(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getDimension(i14) / ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).getDensity());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return fM134762p;
    }

    @NotNull
    /* renamed from: b */
    public static final int[] m223051b(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        if (C3049b.m12463J()) {
            C3049b.m12472S(-93991766, i15, -1, "androidx.compose.ui.res.integerArrayResource (PrimitiveResources.android.kt:49)");
        }
        int[] intArray = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getIntArray(i14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return intArray;
    }

    /* renamed from: c */
    public static final int m223052c(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        if (C3049b.m12463J()) {
            C3049b.m12472S(916701108, i15, -1, "androidx.compose.ui.res.integerResource (PrimitiveResources.android.kt:36)");
        }
        int integer = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getInteger(i14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        return integer;
    }
}
