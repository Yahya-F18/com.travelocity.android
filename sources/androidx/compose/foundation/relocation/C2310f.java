package androidx.compose.foundation.relocation;

import androidx.compose.p019ui.layout.InterfaceC3348w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p501p1.C59286m1;
import p501p1.InterfaceC59266g;

/* compiled from: BringIntoViewResponder.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lp1/g;", "Landroidx/compose/foundation/relocation/a;", "b", "(Lp1/g;)Landroidx/compose/foundation/relocation/a;", "Landroidx/compose/ui/layout/w;", "sourceCoordinates", "Ld1/i;", "rect", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/w;Landroidx/compose/ui/layout/w;Ld1/i;)Ld1/i;", "foundation_release"}, m122961k = 5, m122962mv = {1, 8, 0}, m122964xi = 48, m122965xs = "androidx/compose/foundation/relocation/BringIntoViewRequesterKt")
/* renamed from: androidx.compose.foundation.relocation.f */
/* loaded from: classes.dex */
public final /* synthetic */ class C2310f {
    /* renamed from: b */
    public static final InterfaceC2305a m8655b(@NotNull InterfaceC59266g interfaceC59266g) {
        if (!interfaceC59266g.getNode().getIsAttached()) {
            return null;
        }
        InterfaceC2305a interfaceC2305a = (InterfaceC2305a) C59286m1.m185366a(interfaceC59266g, C2313i.f11659g);
        return interfaceC2305a == null ? C2314j.m8666b(interfaceC59266g) : interfaceC2305a;
    }

    /* renamed from: c */
    public static final C21063i m8656c(InterfaceC3348w interfaceC3348w, InterfaceC3348w interfaceC3348w2, C21063i c21063i) {
        return c21063i.m61917B(interfaceC3348w.mo14054i0(interfaceC3348w2, false).m61935t());
    }
}
