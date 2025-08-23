package com.expediagroup.egds.components.core.composables;

import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import db3.C21585p;
import db3.EGDSColorTheme;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: EGDSDivider.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0006\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/graphics/Color;", "b", "(Landroidx/compose/runtime/a;I)J", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.r */
/* loaded from: classes7.dex */
public final class C18452r {

    /* compiled from: EGDSDivider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.r$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f58041d;

        /* renamed from: e */
        public final /* synthetic */ int f58042e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, int i14) {
            super(2);
            this.f58041d = modifier;
            this.f58042e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18452r.m46347a(this.f58041d, interfaceC3048a, C53512x1.m167679a(this.f58042e | 1));
        }
    }

    /* renamed from: a */
    public static final void m46347a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1047085839);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1047085839, i15, -1, "com.expediagroup.egds.components.core.composables.EGDSDivider (EGDSDivider.kt:16)");
            }
            C2809s0.m11172a(C3519q2.m15206a(modifier, "EGDSDivider"), m46348b(interfaceC3048aMo12172C, 0), C42759h.m134762p(1), 0.0f, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(modifier, i14));
        }
    }

    /* renamed from: b */
    public static final long m46348b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1861621523);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1861621523, i14, -1, "com.expediagroup.egds.components.core.composables.dividerColor (EGDSDivider.kt:30)");
        }
        EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048a.mo12231e(C21585p.m63423d());
        Color colorM13116j = eGDSColorTheme != null ? Color.m13116j(eGDSColorTheme.getOutlineVariant()) : null;
        long jM47307W0 = colorM13116j == null ? C18516a.f60310a.m47307W0(interfaceC3048a, C18516a.f60311b) : colorM13116j.getValue();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jM47307W0;
    }
}
