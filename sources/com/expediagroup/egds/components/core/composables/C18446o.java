package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cb3.C7835a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import hb3.C31808e;
import java.util.Iterator;
import java.util.List;
import jc3.EGDSCheckboxComposableAttributes;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C72522f;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p307i2.C33529t;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import p724x1.TextStyle;

/* compiled from: EGDSCheckboxGroup.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a?\u0010\t\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"", "Ljc3/b;", "items", "Landroidx/compose/ui/Modifier;", "modifier", "", "header", "error", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "b", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "isHeaderVisible", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.o */
/* loaded from: classes7.dex */
public final class C18446o {

    /* compiled from: EGDSCheckboxGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.o$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57592d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str) {
            super(1);
            this.f57592d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241653o(semantics, this.f57592d);
        }
    }

    /* compiled from: EGDSCheckboxGroup.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.o$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57593d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str) {
            super(2);
            this.f57593d = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(264344587, i14, -1, "com.expediagroup.egds.components.core.composables.CheckboxGroupError.<anonymous> (EGDSCheckboxGroup.kt:108)");
            }
            long jM47630i4 = C18516a.f60310a.m47630i4(interfaceC3048a, C18516a.f60311b);
            int iM99530f = C33519j.INSTANCE.m99530f();
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228520s(interfaceC3048a, C72522f.f292893b), interfaceC3048a, 0);
            C2711a4.m10603b(this.f57593d, C3519q2.m15206a(Modifier.INSTANCE, "checkboxGroupError"), jM47630i4, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99530f), 0L, 0, false, 0, 0, null, textStyleM32277c, interfaceC3048a, 48, 0, 65016);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSCheckboxGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.o$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57594d;

        /* renamed from: e */
        public final /* synthetic */ boolean f57595e;

        /* renamed from: f */
        public final /* synthetic */ int f57596f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z14, int i14) {
            super(2);
            this.f57594d = str;
            this.f57595e = z14;
            this.f57596f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18446o.m46180a(this.f57594d, this.f57595e, interfaceC3048a, C53512x1.m167679a(this.f57596f | 1));
        }
    }

    /* compiled from: EGDSCheckboxGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.o$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final d f57597d = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241667v(semantics);
            C77035t.m241666u0(semantics, "checkboxGroupHeader");
        }
    }

    /* compiled from: EGDSCheckboxGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.o$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57598d;

        /* renamed from: e */
        public final /* synthetic */ int f57599e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, int i14) {
            super(2);
            this.f57598d = str;
            this.f57599e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18446o.m46181b(this.f57598d, interfaceC3048a, C53512x1.m167679a(this.f57599e | 1));
        }
    }

    /* compiled from: EGDSCheckboxGroup.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.o$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final f f57600d = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241666u0(semantics, "EGDSCheckboxGroup");
        }
    }

    /* compiled from: EGDSCheckboxGroup.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lw1/a;", "newState", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lw1/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.o$g */
    public static final class g extends Lambda implements Function1<EnumC78664a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSCheckboxComposableAttributes f57601d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(EGDSCheckboxComposableAttributes eGDSCheckboxComposableAttributes) {
            super(1);
            this.f57601d = eGDSCheckboxComposableAttributes;
        }

        /* renamed from: a */
        public final void m46185a(@NotNull EnumC78664a newState) {
            Intrinsics.checkNotNullParameter(newState, "newState");
            this.f57601d.m109045g().setValue(newState);
            this.f57601d.m109043e().invoke(newState);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a) {
            m46185a(enumC78664a);
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSCheckboxGroup.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.o$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<EGDSCheckboxComposableAttributes> f57602d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57603e;

        /* renamed from: f */
        public final /* synthetic */ String f57604f;

        /* renamed from: g */
        public final /* synthetic */ String f57605g;

        /* renamed from: h */
        public final /* synthetic */ int f57606h;

        /* renamed from: i */
        public final /* synthetic */ int f57607i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(List<EGDSCheckboxComposableAttributes> list, Modifier modifier, String str, String str2, int i14, int i15) {
            super(2);
            this.f57602d = list;
            this.f57603e = modifier;
            this.f57604f = str;
            this.f57605g = str2;
            this.f57606h = i14;
            this.f57607i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18446o.m46182c(this.f57602d, this.f57603e, this.f57604f, this.f57605g, interfaceC3048a, C53512x1.m167679a(this.f57606h | 1), this.f57607i);
        }
    }

    /* renamed from: a */
    public static final void m46180a(String str, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1411151784);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1411151784, i15, -1, "com.expediagroup.egds.components.core.composables.CheckboxGroupError (EGDSCheckboxGroup.kt:90)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(375186005);
            float fM48183J4 = !z14 ? C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b) : C42759h.m134762p(0);
            interfaceC3048aMo12172C.mo12262r();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM6657c = FocusableKt.m6657c(C2043r1.m7563G(C1998d1.m7352o(companion, 0.0f, fM48183J4, c18518c.m48143E4(interfaceC3048aMo12172C, i16), c18518c.m48275V0(interfaceC3048aMo12172C, i16), 1, null), null, false, 3, null), true, null, 2, null);
            interfaceC3048aMo12172C.mo12271u(375196734);
            boolean z15 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(str);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C31808e.m94417a(C77028m.m241498f(modifierM6657c, false, (Function1) objMo12199O, 1, null), C76975c.m241308e(264344587, true, new b(str), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(str, z14, i14));
        }
    }

    /* renamed from: b */
    public static final void m46181b(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-911112530);
        if ((i14 & 14) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-911112530, i15, -1, "com.expediagroup.egds.components.core.composables.CheckboxGroupHeading (EGDSCheckboxGroup.kt:67)");
            }
            long jM47677jp = C18516a.f60310a.m47677jp(interfaceC3048aMo12172C, C18516a.f60311b);
            int iM99530f = C33519j.INSTANCE.m99530f();
            TextStyle textStyleM32277c = C7835a.m32277c(C72522f.f292892a.m228476S(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0);
            int iM99604b = C33529t.INSTANCE.m99604b();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241498f(FocusableKt.m6657c(C2043r1.m7563G(C1998d1.m7352o(companion, 0.0f, c18518c.m48183J4(interfaceC3048aMo12172C, i16), c18518c.m48143E4(interfaceC3048aMo12172C, i16), 0.0f, 9, null), null, false, 3, null), true, null, 2, null), false, d.f57597d, 1, null), jM47677jp, 0L, null, null, null, 0L, null, C33519j.m99518h(iM99530f), 0L, iM99604b, false, 1, 0, null, textStyleM32277c, interfaceC3048a2, i15 & 14, 3120, 54776);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(str, i14));
        }
    }

    /* renamed from: c */
    public static final void m46182c(@NotNull List<EGDSCheckboxComposableAttributes> items, Modifier modifier, String str, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(items, "items");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2100653945);
        Modifier modifier2 = (i15 & 2) != 0 ? Modifier.INSTANCE : modifier;
        String str3 = (i15 & 4) != 0 ? null : str;
        String str4 = (i15 & 8) == 0 ? str2 : null;
        if (C3049b.m12463J()) {
            C3049b.m12472S(2100653945, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSCheckboxGroup (EGDSCheckboxGroup.kt:33)");
        }
        Modifier modifierM241497e = C77028m.m241497e(modifier2, true, f.f57600d);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12271u(-879984715);
        if (str3 != null && str3.length() != 0) {
            m46181b(str3, interfaceC3048aMo12172C, (i14 >> 6) & 14);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(-879981814);
        if (str4 != null && str4.length() != 0) {
            m46180a(str4, !(str3 == null || str3.length() == 0), interfaceC3048aMo12172C, (i14 >> 9) & 14);
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12271u(-879977560);
        Iterator it = items.iterator();
        while (it.hasNext()) {
            EGDSCheckboxComposableAttributes eGDSCheckboxComposableAttributes = (EGDSCheckboxComposableAttributes) it.next();
            String str5 = str4;
            String label = eGDSCheckboxComposableAttributes.getLabel();
            Modifier modifier3 = eGDSCheckboxComposableAttributes.getModifier();
            EnumC78664a value = eGDSCheckboxComposableAttributes.m109045g().getValue();
            boolean isEnabled = eGDSCheckboxComposableAttributes.getIsEnabled();
            boolean required = eGDSCheckboxComposableAttributes.getRequired();
            String suffix = eGDSCheckboxComposableAttributes.getSuffix();
            String description = eGDSCheckboxComposableAttributes.getDescription();
            String contentDescription = eGDSCheckboxComposableAttributes.getContentDescription();
            Iterator it4 = it;
            interfaceC3048aMo12172C.mo12271u(721377124);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(eGDSCheckboxComposableAttributes);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(eGDSCheckboxComposableAttributes);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18448p.m46206h(label, value, (Function1) objMo12199O, modifier3, isEnabled, required, suffix, description, null, contentDescription, interfaceC3048aMo12172C, 100663296, 0);
            str4 = str5;
            it = it4;
        }
        String str6 = str4;
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new h(items, modifier2, str3, str6, i14, i15));
        }
    }
}
