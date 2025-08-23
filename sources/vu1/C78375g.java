package vu1;

import androidx.compose.material.C2815t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import db3.C21575f;
import ke.UiLinkAction;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import re.ApplyButton;
import su1.C69771m;
import xb3.EnumC82438h;

/* compiled from: PillarPageApplyButton.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/l;", "applyButton", "Lxb3/h;", "size", "Lkotlin/Function1;", "Lke/s3;", "", "onApplyClick", "b", "(Landroidx/compose/ui/Modifier;Lre/l;Lxb3/h;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vu1.g */
/* loaded from: classes18.dex */
public final class C78375g {

    /* compiled from: PillarPageApplyButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f321041d;

        /* renamed from: e */
        public final /* synthetic */ ApplyButton f321042e;

        /* renamed from: f */
        public final /* synthetic */ EnumC82438h f321043f;

        /* renamed from: g */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f321044g;

        /* compiled from: PillarPageApplyButton.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vu1.g$a$a, reason: collision with other inner class name */
        public static final class C90260a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Modifier f321045d;

            /* renamed from: e */
            public final /* synthetic */ ApplyButton f321046e;

            /* renamed from: f */
            public final /* synthetic */ EnumC82438h f321047f;

            /* renamed from: g */
            public final /* synthetic */ Function1<UiLinkAction, Unit> f321048g;

            /* JADX WARN: Multi-variable type inference failed */
            public C90260a(Modifier modifier, ApplyButton applyButton, EnumC82438h enumC82438h, Function1<? super UiLinkAction, Unit> function1) {
                this.f321045d = modifier;
                this.f321046e = applyButton;
                this.f321047f = enumC82438h;
                this.f321048g = function1;
            }

            /* renamed from: a */
            public final void m246147a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(499507657, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.PillarPageApplyButton.<anonymous>.<anonymous> (PillarPageApplyButton.kt:23)");
                }
                C69771m.m217847d(this.f321045d, this.f321046e, this.f321047f, this.f321048g, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m246147a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, ApplyButton applyButton, EnumC82438h enumC82438h, Function1<? super UiLinkAction, Unit> function1) {
            this.f321041d = modifier;
            this.f321042e = applyButton;
            this.f321043f = enumC82438h;
            this.f321044g = function1;
        }

        /* renamed from: a */
        public final void m246146a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-395801335, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.PillarPageApplyButton.<anonymous> (PillarPageApplyButton.kt:22)");
            }
            C53482q.m167585a(C2815t1.m11189b().m167645d(Boolean.FALSE), C76975c.m241308e(499507657, true, new C90260a(this.f321041d, this.f321042e, this.f321043f, this.f321044g), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m246146a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m246144b(Modifier modifier, @NotNull final ApplyButton applyButton, EnumC82438h enumC82438h, @NotNull final Function1<? super UiLinkAction, Unit> onApplyClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(applyButton, "applyButton");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1133337685);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(applyButton) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC82438h) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onApplyClick) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                enumC82438h = EnumC82438h.f340253g;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1133337685, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.PillarPageApplyButton (PillarPageApplyButton.kt:20)");
            }
            C21575f.m63404c(null, C76975c.m241308e(-395801335, true, new a(modifier, applyButton, enumC82438h, onApplyClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 54);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final EnumC82438h enumC82438h2 = enumC82438h;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78375g.m246145c(modifier2, applyButton, enumC82438h2, onApplyClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m246145c(Modifier modifier, ApplyButton applyButton, EnumC82438h enumC82438h, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246144b(modifier, applyButton, enumC82438h, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
