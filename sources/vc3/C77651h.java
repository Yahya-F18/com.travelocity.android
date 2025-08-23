package vc3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.C72522f;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import org.jetbrains.annotations.NotNull;
import p724x1.TextStyle;

/* compiled from: EGDSMapPinType.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0010X\u0090D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0010X\u0090D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR\u0014\u0010\u0011\u001a\u00020\u000e8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00128WX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0013R\u001a\u0010\u0016\u001a\u00020\u00128WX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"Lvc3/h;", "Lvc3/l;", "Lvc3/o;", "<init>", "()V", "", "b", "Z", "j", "()Z", "hasTail", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "canBeSaved", "Lx1/v0;", "e", "(Landroidx/compose/runtime/a;I)Lx1/v0;", "pinTextFont", "Landroidx/compose/ui/graphics/Color;", "(Landroidx/compose/runtime/a;I)J", "selectedPinTextColor", "d", "pinTextColor", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vc3.h */
/* loaded from: classes7.dex */
public final class C77651h extends AbstractC77655l implements InterfaceC77658o {

    /* renamed from: a */
    @NotNull
    public static final C77651h f316714a = new C77651h();

    /* renamed from: b, reason: from kotlin metadata */
    public static final boolean hasTail = false;

    /* renamed from: c, reason: from kotlin metadata */
    public static final boolean canBeSaved = false;

    @Override // vc3.InterfaceC77658o
    @JvmName
    /* renamed from: b */
    public long mo243594b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-531893877);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-531893877, i14, -1, "com.expediagroup.egds.components.core.model.mappin.ProductCluster.<get-selectedPinTextColor> (EGDSMapPinType.kt:41)");
        }
        long jM47670ji = C18516a.f60310a.m47670ji(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47670ji;
    }

    @Override // vc3.InterfaceC77658o
    @JvmName
    /* renamed from: d */
    public long mo243595d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(574131051);
        if (C3049b.m12463J()) {
            C3049b.m12472S(574131051, i14, -1, "com.expediagroup.egds.components.core.model.mappin.ProductCluster.<get-pinTextColor> (EGDSMapPinType.kt:42)");
        }
        long jM47456bi = C18516a.f60310a.m47456bi(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47456bi;
    }

    @Override // vc3.InterfaceC77658o
    @JvmName
    @NotNull
    /* renamed from: e */
    public TextStyle mo243596e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(385531476);
        if (C3049b.m12463J()) {
            C3049b.m12472S(385531476, i14, -1, "com.expediagroup.egds.components.core.model.mappin.ProductCluster.<get-pinTextFont> (EGDSMapPinType.kt:40)");
        }
        TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228509m0(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textStyleM32277c;
    }

    @Override // vc3.AbstractC77646c
    /* renamed from: g */
    public boolean mo243578g() {
        return canBeSaved;
    }

    @Override // vc3.AbstractC77646c
    /* renamed from: j */
    public boolean getHasTail() {
        return hasTail;
    }
}
