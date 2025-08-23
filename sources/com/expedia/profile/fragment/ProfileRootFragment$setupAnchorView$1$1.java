package com.expedia.profile.fragment;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.sdui.element.SDUIElement;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ProfileRootFragment.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ProfileRootFragment$setupAnchorView$1$1 implements Function2<InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ List<SDUIElement> $elements;
    final /* synthetic */ ProfileRootFragment this$0;

    /* JADX WARN: Multi-variable type inference failed */
    public ProfileRootFragment$setupAnchorView$1$1(List<? extends SDUIElement> list, ProfileRootFragment profileRootFragment) {
        this.$elements = list;
        this.this$0 = profileRootFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1(final List list, final ProfileRootFragment profileRootFragment, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final C17599x145f171e c17599x145f171e = new Function1() { // from class: com.expedia.profile.fragment.ProfileRootFragment$setupAnchorView$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(SDUIElement sDUIElement) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((SDUIElement) obj);
            }
        };
        LazyColumn.mo7967j(list.size(), null, new Function1<Integer, Object>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$setupAnchorView$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return c17599x145f171e.invoke(list.get(i14));
            }
        }, C76975c.m241306c(-632812321, true, new Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.profile.fragment.ProfileRootFragment$setupAnchorView$1$1$invoke$lambda$2$lambda$1$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                SDUIElement sDUIElement = (SDUIElement) list.get(i14);
                interfaceC3048a.mo12271u(-1600739235);
                profileRootFragment.getViewModel().create(sDUIElement, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
        if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
            interfaceC3048a.mo12256p();
            return;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1312678408, i14, -1, "com.expedia.profile.fragment.ProfileRootFragment.setupAnchorView.<anonymous>.<anonymous> (ProfileRootFragment.kt:167)");
        }
        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        C2008g.m mVarM7420a = C2008g.f10113a.m7420a();
        InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
        interfaceC3048a.mo12271u(42832124);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$elements) | interfaceC3048a.mo12203Q(this.this$0);
        final List<SDUIElement> list = this.$elements;
        final ProfileRootFragment profileRootFragment = this.this$0;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.profile.fragment.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProfileRootFragment$setupAnchorView$1$1.invoke$lambda$2$lambda$1(list, profileRootFragment, (InterfaceC2252x) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C2080b.m7739a(modifierM7573h, null, null, false, mVarM7420a, bVarM12804g, null, false, (Function1) objMo12199O, interfaceC3048a, 221190, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SERVICE_SPECIFIC_OFF);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
