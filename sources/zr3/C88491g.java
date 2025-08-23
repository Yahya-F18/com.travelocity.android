package zr3;

import androidx.compose.animation.C1851z0;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC76910i;
import kotlin.InterfaceC76970z;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SnapperFlingBehavior.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052<\u0010\r\u001a8\u0012\u0004\u0012\u00020\u0000\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0013\u0012\u00110\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lzr3/h;", "layoutInfo", "Lv/z;", "", "decayAnimationSpec", "Lv/i;", "springAnimationSpec", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "startIndex", "targetIndex", "snapIndex", "Lzr3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzr3/h;Lv/z;Lv/i;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)Lzr3/e;", "lib_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: zr3.g */
/* loaded from: classes11.dex */
public final class C88491g {
    @NotNull
    /* renamed from: a */
    public static final C88489e m278368a(@NotNull AbstractC88492h layoutInfo, InterfaceC76970z<Float> interfaceC76970z, InterfaceC76910i<Float> interfaceC76910i, @NotNull Function3<? super AbstractC88492h, ? super Integer, ? super Integer, Integer> snapIndex, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(layoutInfo, "layoutInfo");
        Intrinsics.checkNotNullParameter(snapIndex, "snapIndex");
        interfaceC3048a.mo12197N(1638456080);
        if ((i15 & 2) != 0) {
            interfaceC76970z = C1851z0.m6638b(interfaceC3048a, 0);
        }
        if ((i15 & 4) != 0) {
            interfaceC76910i = C88490f.f366331a.m278365c();
        }
        Object[] objArr = {layoutInfo, interfaceC76970z, interfaceC76910i, snapIndex};
        interfaceC3048a.mo12197N(-568225417);
        boolean zMo12268t = false;
        for (int i16 = 0; i16 < 4; i16++) {
            zMo12268t |= interfaceC3048a.mo12268t(objArr[i16]);
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C88489e(layoutInfo, interfaceC76970z, interfaceC76910i, snapIndex);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12221Z();
        C88489e c88489e = (C88489e) objMo12199O;
        interfaceC3048a.mo12221Z();
        return c88489e;
    }
}
