package c02;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.C7302c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21643f;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62203e;

/* compiled from: CommonCardContentSizeConfig.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lc02/b;", "", "<init>", "()V", "Lc02/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)Lc02/f;", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.b */
/* loaded from: classes19.dex */
public abstract class AbstractC7301b {
    @NotNull
    /* renamed from: a */
    public final ContentSizeConfig m30770a(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1374460876);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1374460876, i14, -1, "com.eg.shareduicomponents.discovery.common.CommonCardContentSizeConfig.getDefaultConfig (CommonCardContentSizeConfig.kt:54)");
        }
        InterfaceC3070c.b bVarM12807j = InterfaceC3070c.INSTANCE.m12807j();
        ContentSizeBreakPoints contentSizeBreakPointsM30776b = C7302c.INSTANCE.m30776b();
        ContentLoadingConfig contentLoadingConfig = new ContentLoadingConfig(C3519q2.m15206a(C2043r1.m7588w(Modifier.INSTANCE, C7302c.a.f37904a.m30772b(interfaceC3048a, 6)), "Default Card Loading Size"), C18518c.f60317a.m48127C4(interfaceC3048a, C18518c.f60318b), EnumC21643f.f74847e, null);
        EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247604e, null, 2, null);
        C7302c.d dVar = C7302c.d.f37906a;
        ContentSizeStyle contentSizeStyle = new ContentSizeStyle(dVar.m30792h(interfaceC3048a, 6), dVar.m30789e(), dVar.m30788d(interfaceC3048a, 6), null);
        C7302c.c cVar = C7302c.c.f37905a;
        ContentSizeConfig contentSizeConfig = new ContentSizeConfig(bVarM12807j, contentLoadingConfig, eGDSImageRoundCorner, contentSizeBreakPointsM30776b, contentSizeStyle, new ContentSizePadding(cVar.m30780d(interfaceC3048a, 6), cVar.m30779c(interfaceC3048a, 6), cVar.m30783g(interfaceC3048a, 6), cVar.m30777a(interfaceC3048a, 6), cVar.m30784h(interfaceC3048a, 6), cVar.m30781e(interfaceC3048a, 6), cVar.m30782f(interfaceC3048a, 6), cVar.m30778b(interfaceC3048a, 6), null));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return contentSizeConfig;
    }
}
