package c02;

import android.content.res.Configuration;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import lu3.C45420c;
import ma3.EnumC46542e;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: WindowSizeClass.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0017\u0010\u0006\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ln0/d3;", "Lma3/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Ln0/d3;", "Ll2/h;", "screenWidth", "b", "(F)Lma3/e;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c02.x */
/* loaded from: classes19.dex */
public final class C7323x {
    /* renamed from: b */
    public static final EnumC46542e m30879b(float f14) {
        C42759h c42759hM134760k = C42759h.m134760k(C42759h.m134762p(0));
        EnumC46542e enumC46542e = EnumC46542e.f187004e;
        if (C45420c.m143231d(c42759hM134760k, C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(f14))) {
            return enumC46542e;
        }
        C42759h c42759hM134760k2 = C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String());
        EnumC46542e enumC46542e2 = EnumC46542e.f187005f;
        return C45420c.m143231d(c42759hM134760k2, C42759h.m134760k(enumC46542e2.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(f14)) ? enumC46542e2 : EnumC46542e.f187006g;
    }

    @NotNull
    /* renamed from: c */
    public static final InterfaceC53426d3<EnumC46542e> m30880c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1118897607);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1118897607, i14, -1, "com.eg.shareduicomponents.discovery.common.rememberWindowSizeClass (WindowSizeClass.kt:12)");
        }
        final float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp);
        interfaceC3048a.mo12271u(399865569);
        boolean zMo12277w = interfaceC3048a.mo12277w(fM134762p);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12277w || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53493s2.m167617d(new Function0() { // from class: c02.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C7323x.m30881d(fM134762p);
                }
            });
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53426d3<EnumC46542e> interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3;
    }

    /* renamed from: d */
    public static final EnumC46542e m30881d(float f14) {
        return m30879b(f14);
    }
}
