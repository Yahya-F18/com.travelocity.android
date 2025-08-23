package sl2;

import android.content.res.Configuration;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.EnumC46542e;

/* compiled from: DeviceUtilities.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)F", "", "b", "(Landroidx/compose/runtime/a;I)Z", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sl2.g */
/* loaded from: classes2.dex */
public final class C69244g {
    /* renamed from: a */
    public static final float m216361a(InterfaceC3048a interfaceC3048a, int i14) {
        float fM48216N5;
        interfaceC3048a.mo12271u(1940648281);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1940648281, i14, -1, "com.eg.shareduicomponents.product.common.getPaddingBasedOnDeviceType (DeviceUtilities.kt:9)");
        }
        if (((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp > EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()) {
            interfaceC3048a.mo12271u(166181757);
            fM48216N5 = C18518c.f60317a.m48208M5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(166253181);
            fM48216N5 = C18518c.f60317a.m48216N5(interfaceC3048a, C18518c.f60318b);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48216N5;
    }

    /* renamed from: b */
    public static final boolean m216362b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(555433622);
        if (C3049b.m12463J()) {
            C3049b.m12472S(555433622, i14, -1, "com.eg.shareduicomponents.product.common.isTablet (DeviceUtilities.kt:20)");
        }
        boolean z14 = ((float) ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp) > EnumC46542e.f187004e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }
}
