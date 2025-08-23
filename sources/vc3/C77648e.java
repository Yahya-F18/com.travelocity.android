package vc3;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmName;

/* compiled from: EGDSMapPinType.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0004\u001a\u00020\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000b8WX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u001a\u0010\u000f\u001a\u00020\u000b8WX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0007\u0010\rR\u0014\u0010\u0013\u001a\u00020\u00108PX\u0090\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0014"}, m122960d2 = {"Lvc3/e;", "Lvc3/f;", "Lvc3/d;", "", IconElement.JSON_PROPERTY_ICON, "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getIcon", "()I", "Landroidx/compose/ui/graphics/Color;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)J", OTUXParamsKeys.OT_UX_ICON_COLOR, "selectedIconColor", "", "h", "()Z", "hasLabel", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: vc3.e */
/* loaded from: classes7.dex */
public final class C77648e extends AbstractC77649f implements InterfaceC77647d {

    /* renamed from: a, reason: from kotlin metadata */
    public final int icon;

    public C77648e(int i14) {
        this.icon = i14;
    }

    @Override // vc3.InterfaceC77647d
    @JvmName
    /* renamed from: a */
    public long mo243592a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1702187388);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1702187388, i14, -1, "com.expediagroup.egds.components.core.model.mappin.PlaceIcon.<get-selectedIconColor> (EGDSMapPinType.kt:92)");
        }
        long jM47298Vh = C18516a.f60310a.m47298Vh(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47298Vh;
    }

    @Override // vc3.InterfaceC77647d
    @JvmName
    /* renamed from: c */
    public long mo243593c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1519494414);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1519494414, i14, -1, "com.expediagroup.egds.components.core.model.mappin.PlaceIcon.<get-iconColor> (EGDSMapPinType.kt:91)");
        }
        long jM47168Qh = C18516a.f60310a.m47168Qh(interfaceC3048a, C18516a.f60311b);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47168Qh;
    }

    @Override // vc3.InterfaceC77647d
    public int getIcon() {
        return this.icon;
    }

    @Override // vc3.AbstractC77646c
    /* renamed from: h */
    public boolean mo243579h() {
        return true;
    }
}
