package r02;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import tz2.InterfaceC74591w;

/* compiled from: CollectionClickstreamAnalyticsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "pageName", "Lr02/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Lr02/a;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r02.c */
/* loaded from: classes19.dex */
public final class C63522c {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC63520a m197763a(@NotNull String pageName, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        interfaceC3048a.mo12271u(173692490);
        if (C3049b.m12463J()) {
            C3049b.m12472S(173692490, i14, -1, "com.eg.shareduicomponents.discovery.modules.utils.rememberCollectionActionHandler (CollectionClickstreamAnalyticsActionHandler.kt:13)");
        }
        InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U());
        interfaceC3048a.mo12271u(-1782713185);
        boolean zMo12268t = ((((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12268t(pageName)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC74591w);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C63521b(interfaceC74591w, new C63524e(), pageName);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C63521b c63521b = (C63521b) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c63521b;
    }
}
