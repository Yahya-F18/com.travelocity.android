package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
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
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Arrays;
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
import mc3.C46641a;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import za3.C87005e;

/* compiled from: EGDSDialog.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aA\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aI\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aM\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001f\u0010\u0011\u001a\u00020\b2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0013\u001a\u00020\b2\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0012\u001a\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001a\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"", "paragraph", "Lmc3/c;", "buttonOrientation", "", "Lmc3/b;", "buttonAttributes", "Lkotlin/Function0;", "", "onDismiss", "e", "(Ljava/lang/String;Lmc3/c;[Lmc3/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "heading", "d", "(Ljava/lang/String;Ljava/lang/String;Lmc3/c;[Lmc3/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Lmc3/c;[Lmc3/b;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "g", "([Lmc3/b;Landroidx/compose/runtime/a;I)V", "h", "Landroidx/compose/ui/Modifier;", "buttonModifier", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmc3/b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "b", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.expediagroup.egds.components.core.composables.q */
/* loaded from: classes7.dex */
public final class C18450q {

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDialogButtonAttributes f57827d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EGDSDialogButtonAttributes eGDSDialogButtonAttributes) {
            super(0);
            this.f57827d = eGDSDialogButtonAttributes;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f57827d.m146903b().invoke();
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDialogButtonAttributes f57828d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f57829e;

        /* renamed from: f */
        public final /* synthetic */ int f57830f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(EGDSDialogButtonAttributes eGDSDialogButtonAttributes, Modifier modifier, int i14) {
            super(2);
            this.f57828d = eGDSDialogButtonAttributes;
            this.f57829e = modifier;
            this.f57830f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18450q.m46264a(this.f57828d, this.f57829e, interfaceC3048a, C53512x1.m167679a(this.f57830f | 1));
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: com.expediagroup.egds.components.core.composables.q$c */
    public static final class c extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final c f57831d = new c();

        public c() {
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
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57832d;

        /* renamed from: e */
        public final /* synthetic */ int f57833e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, int i14) {
            super(2);
            this.f57832d = str;
            this.f57833e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18450q.m46265b(this.f57832d, interfaceC3048a, C53512x1.m167679a(this.f57833e | 1));
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57834d;

        /* renamed from: e */
        public final /* synthetic */ int f57835e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str, int i14) {
            super(2);
            this.f57834d = str;
            this.f57835e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18450q.m46266c(this.f57834d, interfaceC3048a, C53512x1.m167679a(this.f57835e | 1));
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57836d;

        /* renamed from: e */
        public final /* synthetic */ EnumC46643c f57837e;

        /* renamed from: f */
        public final /* synthetic */ EGDSDialogButtonAttributes[] f57838f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57839g;

        /* renamed from: h */
        public final /* synthetic */ int f57840h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str, EnumC46643c enumC46643c, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, Function0<Unit> function0, int i14) {
            super(2);
            this.f57836d = str;
            this.f57837e = enumC46643c;
            this.f57838f = eGDSDialogButtonAttributesArr;
            this.f57839g = function0;
            this.f57840h = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            String str = this.f57836d;
            EnumC46643c enumC46643c = this.f57837e;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = this.f57838f;
            C18450q.m46268e(str, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), this.f57839g, interfaceC3048a, C53512x1.m167679a(this.f57840h | 1));
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57841d;

        /* renamed from: e */
        public final /* synthetic */ String f57842e;

        /* renamed from: f */
        public final /* synthetic */ EnumC46643c f57843f;

        /* renamed from: g */
        public final /* synthetic */ EGDSDialogButtonAttributes[] f57844g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f57845h;

        /* renamed from: i */
        public final /* synthetic */ int f57846i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, EnumC46643c enumC46643c, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, Function0<Unit> function0, int i14) {
            super(2);
            this.f57841d = str;
            this.f57842e = str2;
            this.f57843f = enumC46643c;
            this.f57844g = eGDSDialogButtonAttributesArr;
            this.f57845h = function0;
            this.f57846i = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            String str = this.f57841d;
            String str2 = this.f57842e;
            EnumC46643c enumC46643c = this.f57843f;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = this.f57844g;
            C18450q.m46267d(str, str2, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), this.f57845h, interfaceC3048a, C53512x1.m167679a(this.f57846i | 1));
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: com.expediagroup.egds.components.core.composables.q$h */
    public static final class h extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57847d;

        /* renamed from: e */
        public final /* synthetic */ String f57848e;

        /* renamed from: f */
        public final /* synthetic */ EnumC46643c f57849f;

        /* renamed from: g */
        public final /* synthetic */ EGDSDialogButtonAttributes[] f57850g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, String str2, EnumC46643c enumC46643c, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr) {
            super(2);
            this.f57847d = str;
            this.f57848e = str2;
            this.f57849f = enumC46643c;
            this.f57850g = eGDSDialogButtonAttributesArr;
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
                C3049b.m12472S(997778350, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSDialogContainer.<anonymous> (EGDSDialog.kt:72)");
            }
            String str = this.f57847d;
            String str2 = this.f57848e;
            EnumC46643c enumC46643c = this.f57849f;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = this.f57850g;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-2097835898);
            if (str != null) {
                C18450q.m46265b(str, interfaceC3048a, 0);
                C18453r0.m46349a(C18518c.f60317a.m48132D1(interfaceC3048a, C18518c.f60318b), null, interfaceC3048a, 0, 2);
            }
            interfaceC3048a.mo12262r();
            C18450q.m46266c(str2, interfaceC3048a, 0);
            C18453r0.m46349a(C18518c.f60317a.m48108A1(interfaceC3048a, C18518c.f60318b), null, interfaceC3048a, 0, 2);
            if (enumC46643c == EnumC46643c.f187443d) {
                interfaceC3048a.mo12271u(-608024173);
                C18450q.m46271h(eGDSDialogButtonAttributesArr, interfaceC3048a, 8);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-607939791);
                C18450q.m46270g(eGDSDialogButtonAttributesArr, interfaceC3048a, 8);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f57851d;

        /* renamed from: e */
        public final /* synthetic */ EnumC46643c f57852e;

        /* renamed from: f */
        public final /* synthetic */ EGDSDialogButtonAttributes[] f57853f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f57854g;

        /* renamed from: h */
        public final /* synthetic */ String f57855h;

        /* renamed from: i */
        public final /* synthetic */ int f57856i;

        /* renamed from: j */
        public final /* synthetic */ int f57857j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, EnumC46643c enumC46643c, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, Function0<Unit> function0, String str2, int i14, int i15) {
            super(2);
            this.f57851d = str;
            this.f57852e = enumC46643c;
            this.f57853f = eGDSDialogButtonAttributesArr;
            this.f57854g = function0;
            this.f57855h = str2;
            this.f57856i = i14;
            this.f57857j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            String str = this.f57851d;
            EnumC46643c enumC46643c = this.f57852e;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = this.f57853f;
            C18450q.m46269f(str, enumC46643c, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), this.f57854g, this.f57855h, interfaceC3048a, C53512x1.m167679a(this.f57856i | 1), this.f57857j);
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDialogButtonAttributes[] f57858d;

        /* renamed from: e */
        public final /* synthetic */ int f57859e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, int i14) {
            super(2);
            this.f57858d = eGDSDialogButtonAttributesArr;
            this.f57859e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18450q.m46270g(this.f57858d, interfaceC3048a, C53512x1.m167679a(this.f57859e | 1));
        }
    }

    /* compiled from: EGDSDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.q$k */
    public static final class k extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSDialogButtonAttributes[] f57860d;

        /* renamed from: e */
        public final /* synthetic */ int f57861e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, int i14) {
            super(2);
            this.f57860d = eGDSDialogButtonAttributesArr;
            this.f57861e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18450q.m46271h(this.f57860d, interfaceC3048a, C53512x1.m167679a(this.f57861e | 1));
        }
    }

    /* renamed from: a */
    public static final void m46264a(EGDSDialogButtonAttributes eGDSDialogButtonAttributes, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1090487352);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1090487352, i14, -1, "com.expediagroup.egds.components.core.composables.DialogButton (EGDSDialog.kt:121)");
        }
        EGDSButtonKt.m45618g(eGDSDialogButtonAttributes.getIsPrimary() ? new AbstractC82441k.Primary(EnumC82438h.f340253g) : new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), new a(eGDSDialogButtonAttributes), modifier, null, eGDSDialogButtonAttributes.getLabel(), null, false, false, false, null, interfaceC3048aMo12172C, (i14 << 3) & 896, 1000);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(eGDSDialogButtonAttributes, modifier, i14));
        }
    }

    /* renamed from: b */
    public static final void m46265b(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1889622404);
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
                C3049b.m12472S(1889622404, i15, -1, "com.expediagroup.egds.components.core.composables.DialogHeading (EGDSDialog.kt:147)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241498f(C3519q2.m15206a(Modifier.INSTANCE, "dialogHeading"), false, c.f57831d, 1, null), C46641a.f187438a.m146900a(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228440A(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, i15 & 14, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(str, i14));
        }
    }

    /* renamed from: c */
    public static final void m46266c(String str, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-696239080);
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
                C3049b.m12472S(-696239080, i15, -1, "com.expediagroup.egds.components.core.composables.DialogParagraph (EGDSDialog.kt:136)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C3519q2.m15206a(Modifier.INSTANCE, "dialogParagraph"), C46641a.f187438a.m146901b(interfaceC3048aMo12172C, 6), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C7835a.m32277c(C72522f.f292892a.m228442B(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048aMo12172C, 0), interfaceC3048a2, (i15 & 14) | 48, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(str, i14));
        }
    }

    /* renamed from: d */
    public static final void m46267d(@NotNull String heading, @NotNull String paragraph, @NotNull EnumC46643c buttonOrientation, @NotNull EGDSDialogButtonAttributes[] buttonAttributes, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(buttonOrientation, "buttonOrientation");
        Intrinsics.checkNotNullParameter(buttonAttributes, "buttonAttributes");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(50332660);
        if (C3049b.m12463J()) {
            C3049b.m12472S(50332660, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSDialog (EGDSDialog.kt:50)");
        }
        int i15 = i14 >> 3;
        m46269f(paragraph, buttonOrientation, (EGDSDialogButtonAttributes[]) Arrays.copyOf(buttonAttributes, buttonAttributes.length), onDismiss, heading, interfaceC3048aMo12172C, (i15 & 7168) | (i15 & 14) | 512 | (i15 & 112) | ((i14 << 12) & 57344), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(heading, paragraph, buttonOrientation, buttonAttributes, onDismiss, i14));
        }
    }

    /* renamed from: e */
    public static final void m46268e(@NotNull String paragraph, @NotNull EnumC46643c buttonOrientation, @NotNull EGDSDialogButtonAttributes[] buttonAttributes, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(buttonOrientation, "buttonOrientation");
        Intrinsics.checkNotNullParameter(buttonAttributes, "buttonAttributes");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1311032891);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1311032891, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSDialog (EGDSDialog.kt:33)");
        }
        m46269f(paragraph, buttonOrientation, (EGDSDialogButtonAttributes[]) Arrays.copyOf(buttonAttributes, buttonAttributes.length), onDismiss, null, interfaceC3048aMo12172C, (i14 & 14) | 25088 | (i14 & 112) | (i14 & 7168), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(paragraph, buttonOrientation, buttonAttributes, onDismiss, i14));
        }
    }

    /* renamed from: f */
    public static final void m46269f(String str, EnumC46643c enumC46643c, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, Function0<Unit> function0, String str2, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1265191805);
        String str3 = (i15 & 16) != 0 ? null : str2;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1265191805, i14, -1, "com.expediagroup.egds.components.core.composables.EGDSDialogContainer (EGDSDialog.kt:67)");
        }
        C87005e.m273034b(new AbstractC7990d.c(false, C76975c.m241308e(997778350, true, new h(str3, str, enumC46643c, eGDSDialogButtonAttributesArr), interfaceC3048aMo12172C, 54), 1, null), C3519q2.m15206a(Modifier.INSTANCE, "EGDSDialog"), false, function0, interfaceC3048aMo12172C, (i14 & 7168) | 48, 4);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(str, enumC46643c, eGDSDialogButtonAttributesArr, function0, str3, i14, i15));
        }
    }

    /* renamed from: g */
    public static final void m46270g(EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(683456463);
        if (C3049b.m12463J()) {
            C3049b.m12472S(683456463, i14, -1, "com.expediagroup.egds.components.core.composables.HorizontalDialogButtons (EGDSDialog.kt:90)");
        }
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
        Modifier.Companion companion = Modifier.INSTANCE;
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048aMo12172C, 54);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.mo12169B()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
        C2038p1 c2038p1 = C2038p1.f10238a;
        interfaceC3048aMo12172C.mo12271u(1309915642);
        int length = eGDSDialogButtonAttributesArr.length;
        int i15 = 0;
        int i16 = 0;
        while (i15 < length) {
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = eGDSDialogButtonAttributesArr[i15];
            int i17 = i16 + 1;
            interfaceC3048aMo12172C.mo12271u(1309917029);
            if (i16 > 0) {
                C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48513z1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            m46264a(eGDSDialogButtonAttributes, c2038p1.mo7511a(Modifier.INSTANCE, 1.0f, true), interfaceC3048aMo12172C, 8);
            i15++;
            i16 = i17;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new j(eGDSDialogButtonAttributesArr, i14));
        }
    }

    /* renamed from: h */
    public static final void m46271h(EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-976184515);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-976184515, i14, -1, "com.expediagroup.egds.components.core.composables.VerticalDialogButtons (EGDSDialog.kt:106)");
        }
        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.mo12169B()) {
            interfaceC3048aMo12172C.mo12213V(function0M14357a);
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        interfaceC3048aMo12172C.mo12271u(2111168345);
        int length = eGDSDialogButtonAttributesArr.length;
        int i15 = 0;
        int i16 = 0;
        while (i15 < length) {
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = eGDSDialogButtonAttributesArr[i15];
            int i17 = i16 + 1;
            interfaceC3048aMo12172C.mo12271u(2111169741);
            if (i16 > 0) {
                C18453r0.m46349a(C18518c.f60317a.m48513z1(interfaceC3048aMo12172C, C18518c.f60318b), null, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m46264a(eGDSDialogButtonAttributes, C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 56);
            i15++;
            i16 = i17;
        }
        interfaceC3048aMo12172C.mo12262r();
        interfaceC3048aMo12172C.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new k(eGDSDialogButtonAttributesArr, i14));
        }
    }
}
