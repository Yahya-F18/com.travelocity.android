package iy2;

import androidx.compose.foundation.C2654u;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21571b;
import db3.EGDSColorTheme;
import hy2.C33341n0;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import pz2.InterfaceC61717d;
import rz2.C66903q;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: AIAgentUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\b\u001a\u000f\u0010\n\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\n\u0010\u0005\u001a\u000f\u0010\u000b\u001a\u00020\u0003H\u0001¢\u0006\u0004\b\u000b\u0010\u0005¨\u0006\f"}, m122960d2 = {"Ldb3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Ldb3/c;", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)Z", "isHcom", "b", "(ZLandroidx/compose/runtime/a;II)Ldb3/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "d", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: iy2.c */
/* loaded from: classes2.dex */
public final class C35794c {
    @NotNull
    /* renamed from: a */
    public static final EGDSColorTheme m107045a(boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        EGDSColorTheme eGDSColorThemeM63345b;
        interfaceC3048a.mo12271u(1718354774);
        boolean z15 = (i15 & 1) == 0 ? z14 : true;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1718354774, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.util.aiAgentDarkColorTheme (AIAgentUtil.kt:72)");
        }
        if (z15) {
            interfaceC3048a.mo12271u(-305699819);
            EGDSColorTheme eGDSColorThemeM63344a = C21571b.m63344a(interfaceC3048a, 0);
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            long jM47711l5 = c18516a.m47711l5(interfaceC3048a, i16);
            eGDSColorThemeM63345b = EGDSColorTheme.m63345b(eGDSColorThemeM63344a, c18516a.m47657j5(interfaceC3048a, i16), c18516a.m47077N4(interfaceC3048a, i16), 0L, jM47711l5, 0L, 0L, c18516a.m47764n5(interfaceC3048a, i16), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a.m47810p(interfaceC3048a, i16), c18516a.m47155Q4(interfaceC3048a, i16), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a.m47810p(interfaceC3048a, i16), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -100663372, 67108735, null);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-305206609);
            EGDSColorTheme eGDSColorThemeM63344a2 = C21571b.m63344a(interfaceC3048a, 0);
            C18516a c18516a2 = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            long jM47711l52 = c18516a2.m47711l5(interfaceC3048a, i17);
            eGDSColorThemeM63345b = EGDSColorTheme.m63345b(eGDSColorThemeM63344a2, c18516a2.m47657j5(interfaceC3048a, i17), c18516a2.m47077N4(interfaceC3048a, i17), 0L, jM47711l52, 0L, 0L, c18516a2.m47764n5(interfaceC3048a, i17), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a2.m47311W4(interfaceC3048a, i17), c18516a2.m47155Q4(interfaceC3048a, i17), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a2.m47375Yg(interfaceC3048a, i17), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -100663372, 67108735, null);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM63345b;
    }

    @NotNull
    /* renamed from: b */
    public static final EGDSColorTheme m107046b(boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        EGDSColorTheme eGDSColorThemeM63345b;
        interfaceC3048a.mo12271u(782946484);
        boolean z15 = (i15 & 1) == 0 ? z14 : true;
        if (C3049b.m12463J()) {
            C3049b.m12472S(782946484, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.util.aiAgentLightColorTheme (AIAgentUtil.kt:44)");
        }
        if (z15) {
            interfaceC3048a.mo12271u(1033063375);
            EGDSColorTheme eGDSColorThemeM98702a = C33341n0.m98702a(interfaceC3048a, 0);
            C18516a c18516a = C18516a.f60310a;
            int i16 = C18516a.f60311b;
            long jM47733m0 = c18516a.m47733m0(interfaceC3048a, i16);
            eGDSColorThemeM63345b = EGDSColorTheme.m63345b(eGDSColorThemeM98702a, c18516a.m47957ug(interfaceC3048a, i16), c18516a.m47115Og(interfaceC3048a, i16), 0L, jM47733m0, 0L, 0L, c18516a.m47679k0(interfaceC3048a, i16), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a.m47723lh(interfaceC3048a, i16), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a.m47810p(interfaceC3048a, i16), c18516a.m47219Sg(interfaceC3048a, i16), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a.m47810p(interfaceC3048a, i16), 0L, 0L, c18516a.m46916H(interfaceC3048a, i16), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -100728908, 67107711, null);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1033730929);
            EGDSColorTheme eGDSColorThemeM98702a2 = C33341n0.m98702a(interfaceC3048a, 0);
            C18516a c18516a2 = C18516a.f60310a;
            int i17 = C18516a.f60311b;
            long jM47669jh = c18516a2.m47669jh(interfaceC3048a, i17);
            eGDSColorThemeM63345b = EGDSColorTheme.m63345b(eGDSColorThemeM98702a2, c18516a2.m47401Zg(interfaceC3048a, i17), c18516a2.m47115Og(interfaceC3048a, i17), 0L, jM47669jh, 0L, 0L, c18516a2.m47669jh(interfaceC3048a, i17), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a2.m47723lh(interfaceC3048a, i17), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a2.m47375Yg(interfaceC3048a, i17), c18516a2.m47219Sg(interfaceC3048a, i17), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, c18516a2.m47375Yg(interfaceC3048a, i17), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, -100728908, 67108735, null);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM63345b;
    }

    @NotNull
    /* renamed from: c */
    public static final EGDSColorTheme m107047c(InterfaceC3048a interfaceC3048a, int i14) {
        EGDSColorTheme eGDSColorThemeM107045a;
        interfaceC3048a.mo12271u(-504024524);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-504024524, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.util.getAIAgentColorTheme (AIAgentUtil.kt:25)");
        }
        if (C2654u.m10476a(interfaceC3048a, 0)) {
            interfaceC3048a.mo12271u(1120768623);
            eGDSColorThemeM107045a = m107045a(m107050f(interfaceC3048a, 0), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(1120715086);
            eGDSColorThemeM107045a = m107046b(m107050f(interfaceC3048a, 0), interfaceC3048a, 0, 0);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSColorThemeM107045a;
    }

    /* renamed from: d */
    public static final boolean m107048d(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1213539689);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1213539689, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.util.isAIAgentFabEnabled (AIAgentUtil.kt:103)");
        }
        InterfaceC61717d interfaceC61717dResolveExperimentAndLog = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322431O.getId());
        InterfaceC61717d interfaceC61717dResolveExperimentAndLog2 = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322426N.getId());
        boolean z14 = true;
        boolean z15 = interfaceC61717dResolveExperimentAndLog.isVariant1() || interfaceC61717dResolveExperimentAndLog.isVariant3();
        boolean z16 = interfaceC61717dResolveExperimentAndLog2.isVariant1() || interfaceC61717dResolveExperimentAndLog2.isVariant3();
        if (!z15 && !z16) {
            z14 = false;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: e */
    public static final boolean m107049e(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1154183294);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1154183294, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.util.isAIAgentOff (AIAgentUtil.kt:96)");
        }
        AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
        boolean z14 = abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322426N.getId()).isControl() && abstractC74583o.resolveExperimentAndLog(EnumC78671a.f322431O.getId()).isControl();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: f */
    public static final boolean m107050f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1736631721);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1736631721, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.util.isHcom (AIAgentUtil.kt:34)");
        }
        InterfaceC61717d interfaceC61717dResolveExperimentAndLog = ((AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322426N.getId());
        boolean z14 = interfaceC61717dResolveExperimentAndLog.isVariant1() || interfaceC61717dResolveExperimentAndLog.isVariant2() || interfaceC61717dResolveExperimentAndLog.isVariant3();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }
}
