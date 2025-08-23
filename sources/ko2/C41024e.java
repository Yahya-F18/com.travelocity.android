package ko2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayoutType.kt */
@Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, m122960d2 = {"Lko2/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lko2/d;", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ko2.e */
/* loaded from: classes2.dex */
public final class C41024e {
    @NotNull
    /* renamed from: a */
    public static final EnumC41023d m122892a(InterfaceC3048a interfaceC3048a, int i14) {
        EnumC41023d enumC41023d;
        interfaceC3048a.mo12271u(1388153422);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1388153422, i14, -1, "com.eg.shareduicomponents.rowonboarding.common.getLayoutType (LayoutType.kt:11)");
        }
        interfaceC3048a.mo12271u(1434056748);
        boolean z14 = false;
        EnumC41028i enumC41028iM122901b = C41029j.m122901b(interfaceC3048a, 0);
        EnumC41028i enumC41028i = EnumC41028i.f159834f;
        boolean z15 = enumC41028iM122901b == enumC41028i || C41029j.m122900a(interfaceC3048a, 0) == EnumC41028i.f159832d;
        interfaceC3048a.mo12262r();
        if (z15) {
            enumC41023d = EnumC41023d.f159817f;
        } else {
            interfaceC3048a.mo12271u(1434205517);
            if (C41029j.m122901b(interfaceC3048a, 0) == EnumC41028i.f159833e && C41029j.m122900a(interfaceC3048a, 0) == enumC41028i) {
                z14 = true;
            }
            interfaceC3048a.mo12262r();
            enumC41023d = z14 ? EnumC41023d.f159816e : EnumC41023d.f159815d;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC41023d;
    }
}
