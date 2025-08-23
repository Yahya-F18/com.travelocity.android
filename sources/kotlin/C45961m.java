package kotlin;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18519d;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.p063eg.universal_login.p068ui.C9492R;
import f23.InterfaceC26302c;
import io.ably.lib.transport.Defaults;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.IdentitySocialButton;
import o03.Mark;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p607t1.C71327f;
import p658v0.C76975c;
import r03.C63531d;
import sb3.AbstractC68185j;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import x03.EnumC81267a2;
import x03.EnumC81292f2;
import z13.C86525c;

/* compiled from: NonAppShellSocialButton.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a)\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\n\u0010\u000b\u001a)\u0010\f\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\f\u0010\u000b\u001a\u000f\u0010\r\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0003¢\u0006\u0004\b\u0017\u0010\u0014\u001a\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a'\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b \u0010!\u001a!\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010\u0007\u001a\u00020\u0000H\u0002¢\u0006\u0004\b'\u0010&¨\u0006("}, m122960d2 = {"Lo03/w4;", "socialButton", "Lf23/c;", "viewModel", "", "b", "(Lo03/w4;Lf23/c;Landroidx/compose/runtime/a;I)V", "identitySocialButton", "Landroidx/compose/ui/Modifier;", "modifier", "i", "(Lf23/c;Lo03/w4;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/w4;Landroidx/compose/runtime/a;I)V", "Lo03/l7;", "mark", "d", "(Lo03/l7;Landroidx/compose/runtime/a;I)V", "e", "(Lf23/c;Lo03/w4;Landroidx/compose/runtime/a;I)V", "g", "", "socialIconResource", PhoneLaunchActivity.TAG, "(ILandroidx/compose/runtime/a;I)V", "", PillElement.JSON_PROPERTY_LABEL, "h", "(Ljava/lang/String;Lf23/c;Lo03/w4;Landroidx/compose/runtime/a;I)V", "x", "(Lf23/c;Lo03/w4;)V", "Lx03/f2;", "socialLoadingProvider", "", "w", "(Lx03/f2;Lo03/w4;)Z", Defaults.ABLY_VERSION_PARAM, "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.m */
/* loaded from: classes3.dex */
public final class C45961m {

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f184621d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14) {
            super(2);
            this.f184621d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144754a(interfaceC3048a, C53512x1.m167679a(this.f184621d | 1));
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentitySocialButton f184622d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184623e;

        /* renamed from: f */
        public final /* synthetic */ int f184624f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(IdentitySocialButton identitySocialButton, InterfaceC26302c interfaceC26302c, int i14) {
            super(2);
            this.f184622d = identitySocialButton;
            this.f184623e = interfaceC26302c;
            this.f184624f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144755b(this.f184622d, this.f184623e, interfaceC3048a, C53512x1.m167679a(this.f184624f | 1));
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentitySocialButton f184625d;

        /* renamed from: e */
        public final /* synthetic */ int f184626e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(IdentitySocialButton identitySocialButton, int i14) {
            super(2);
            this.f184625d = identitySocialButton;
            this.f184626e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144756c(this.f184625d, interfaceC3048a, C53512x1.m167679a(this.f184626e | 1));
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$d */
    public static final class d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Mark f184627d;

        /* renamed from: e */
        public final /* synthetic */ int f184628e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Mark mark, int i14) {
            super(2);
            this.f184627d = mark;
            this.f184628e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144757d(this.f184627d, interfaceC3048a, C53512x1.m167679a(this.f184628e | 1));
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184629d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184630e;

        /* renamed from: f */
        public final /* synthetic */ int f184631f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, int i14) {
            super(2);
            this.f184629d = interfaceC26302c;
            this.f184630e = identitySocialButton;
            this.f184631f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144758e(this.f184629d, this.f184630e, interfaceC3048a, C53512x1.m167679a(this.f184631f | 1));
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f184632d;

        /* renamed from: e */
        public final /* synthetic */ int f184633e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i14, int i15) {
            super(2);
            this.f184632d = i14;
            this.f184633e = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144759f(this.f184632d, interfaceC3048a, C53512x1.m167679a(this.f184633e | 1));
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Mark f184634d;

        /* renamed from: e */
        public final /* synthetic */ int f184635e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Mark mark, int i14) {
            super(2);
            this.f184634d = mark;
            this.f184635e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144760g(this.f184634d, interfaceC3048a, C53512x1.m167679a(this.f184635e | 1));
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$h */
    public static final class h extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184636d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184637e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
            super(0);
            this.f184636d = interfaceC26302c;
            this.f184637e = identitySocialButton;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C45961m.m144777x(this.f184636d, this.f184637e);
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$i */
    public static final class i extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f184638d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184639e;

        /* renamed from: f */
        public final /* synthetic */ IdentitySocialButton f184640f;

        /* renamed from: g */
        public final /* synthetic */ int f184641g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(String str, InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, int i14) {
            super(2);
            this.f184638d = str;
            this.f184639e = interfaceC26302c;
            this.f184640f = identitySocialButton;
            this.f184641g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144761h(this.f184638d, this.f184639e, this.f184640f, interfaceC3048a, C53512x1.m167679a(this.f184641g | 1));
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: m13.m$j */
    public static final class j extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184642d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184643e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
            super(2);
            this.f184642d = interfaceC26302c;
            this.f184643e = identitySocialButton;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            Modifier modifierM7348k;
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(688677835, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToPrimarySocialButton.<anonymous> (NonAppShellSocialButton.kt:80)");
            }
            boolean zM144776w = C45961m.m144776w(this.f184642d.getPageState().m241892d().getValue(), this.f184643e);
            if (zM144776w) {
                interfaceC3048a.mo12197N(-1611723915);
                modifierM7348k = C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b));
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1611724003);
                modifierM7348k = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47571g(interfaceC3048a, C18516a.f60311b), null, 2, null);
                interfaceC3048a.mo12221Z();
            }
            Modifier modifierM7561E = C2043r1.m7561E(modifierM7348k, null, false, 3, null);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            IdentitySocialButton identitySocialButton = this.f184643e;
            interfaceC3048a.mo12197N(693286680);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7561E);
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (zM144776w) {
                interfaceC3048a.mo12197N(-1414063408);
                C45961m.m144754a(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1414063340);
                C45961m.m144756c(identitySocialButton, interfaceC3048a, 8);
                interfaceC3048a.mo12221Z();
            }
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$k */
    public static final class k extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184644d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184645e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
            super(0);
            this.f184644d = interfaceC26302c;
            this.f184645e = identitySocialButton;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C45961m.m144777x(this.f184644d, this.f184645e);
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184646d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184647e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f184648f;

        /* renamed from: g */
        public final /* synthetic */ int f184649g;

        /* renamed from: h */
        public final /* synthetic */ int f184650h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, Modifier modifier, int i14, int i15) {
            super(2);
            this.f184646d = interfaceC26302c;
            this.f184647e = identitySocialButton;
            this.f184648f = modifier;
            this.f184649g = i14;
            this.f184650h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144762i(this.f184646d, this.f184647e, this.f184648f, interfaceC3048a, C53512x1.m167679a(this.f184649g | 1), this.f184650h);
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: m13.m$m */
    public static final class m extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184651d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184652e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
            super(2);
            this.f184651d = interfaceC26302c;
            this.f184652e = identitySocialButton;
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
                C3049b.m12472S(315487897, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToSecondarySocialButton.<anonymous> (NonAppShellSocialButton.kt:128)");
            }
            boolean zM144776w = C45961m.m144776w(this.f184651d.getPageState().m241892d().getValue(), this.f184652e);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier modifierM7561E = C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null);
            InterfaceC26302c interfaceC26302c = this.f184651d;
            IdentitySocialButton identitySocialButton = this.f184652e;
            interfaceC3048a.mo12197N(693286680);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7561E);
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (zM144776w) {
                interfaceC3048a.mo12197N(2004584037);
                C45961m.m144754a(interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(2004584105);
                C45961m.m144758e(interfaceC26302c, identitySocialButton, interfaceC3048a, 64);
                interfaceC3048a.mo12221Z();
            }
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$n */
    public static final class n extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184653d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184654e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
            super(0);
            this.f184653d = interfaceC26302c;
            this.f184654e = identitySocialButton;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C45961m.m144777x(this.f184653d, this.f184654e);
        }
    }

    /* compiled from: NonAppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.m$o */
    public static final class o extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184655d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184656e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f184657f;

        /* renamed from: g */
        public final /* synthetic */ int f184658g;

        /* renamed from: h */
        public final /* synthetic */ int f184659h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, Modifier modifier, int i14, int i15) {
            super(2);
            this.f184655d = interfaceC26302c;
            this.f184656e = identitySocialButton;
            this.f184657f = modifier;
            this.f184658g = i14;
            this.f184659h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45961m.m144763j(this.f184655d, this.f184656e, this.f184657f, interfaceC3048a, C53512x1.m167679a(this.f184658g | 1), this.f184659h);
        }
    }

    /* renamed from: a */
    public static final void m144754a(InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-979477433);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-979477433, i14, -1, "com.eg.universal_login.ui.common.component.creation.LoadingState (NonAppShellSocialButton.kt:155)");
            }
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "SOCIAL_BUTTON_LOADING_STATE");
            interfaceC3048aMo12172C.mo12197N(693286680);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12197N(2058660585);
            C2038p1 c2038p1 = C2038p1.f10238a;
            C18422e0.m45865a(null, AbstractC68185j.e.f272781i, true, null, interfaceC3048aMo12172C, (AbstractC68185j.e.f272782j << 3) | 384, 9);
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(i14));
        }
    }

    /* renamed from: b */
    public static final void m144755b(@NotNull IdentitySocialButton socialButton, @NotNull InterfaceC26302c viewModel, InterfaceC3048a interfaceC3048a, int i14) {
        IdentitySocialButton identitySocialButton;
        InterfaceC26302c interfaceC26302c;
        Intrinsics.checkNotNullParameter(socialButton, "socialButton");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-649519654);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-649519654, i14, -1, "com.eg.universal_login.ui.common.component.creation.NonAppShellSocialButton (NonAppShellSocialButton.kt:48)");
        }
        if (socialButton.getType() == EnumC81267a2.f335583g) {
            interfaceC3048aMo12172C.mo12197N(774663773);
            identitySocialButton = socialButton;
            interfaceC26302c = viewModel;
            m144762i(interfaceC26302c, identitySocialButton, null, interfaceC3048aMo12172C, ((i14 >> 3) & 14) | 64, 4);
            interfaceC3048aMo12172C.mo12221Z();
        } else {
            identitySocialButton = socialButton;
            interfaceC26302c = viewModel;
            interfaceC3048aMo12172C.mo12197N(774663910);
            m144763j(interfaceC26302c, identitySocialButton, null, interfaceC3048aMo12172C, ((i14 >> 3) & 14) | 64, 4);
            interfaceC3048aMo12172C.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(identitySocialButton, interfaceC26302c, i14));
        }
    }

    /* renamed from: c */
    public static final void m144756c(IdentitySocialButton identitySocialButton, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1936568819);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1936568819, i14, -1, "com.eg.universal_login.ui.common.component.creation.PrimarySocialButtonContent (NonAppShellSocialButton.kt:170)");
        }
        Modifier.Companion companion = Modifier.INSTANCE;
        Modifier modifierM7348k = C1998d1.m7348k(C3519q2.m15206a(C2043r1.m7561E(companion, null, false, 3, null), "SOCIAL_BUTTON_CONTENT_STATE"), C18518c.f60317a.m48353f1(interfaceC3048aMo12172C, C18518c.f60318b));
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        interfaceC3048aMo12172C.mo12197N(693286680);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7348k);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2038p1 c2038p1 = C2038p1.f10238a;
        m144757d(identitySocialButton.getMark().getMark(), interfaceC3048aMo12172C, 8);
        C2711a4.m10603b(identitySocialButton.getLabel(), C2043r1.m7573h(companion, 0.0f, 1, null), Color.INSTANCE.m13139i(), C18519d.f60319a.m48526h(interfaceC3048aMo12172C, C18519d.f60320b), null, null, null, 0L, null, C33519j.m99518h(C33519j.INSTANCE.m99525a()), 0L, 0, false, 0, 0, null, null, interfaceC3048aMo12172C, 432, 0, 130544);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(identitySocialButton, i14));
        }
    }

    /* renamed from: d */
    public static final void m144757d(Mark mark, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(485837850);
        if (C3049b.m12463J()) {
            C3049b.m12472S(485837850, i14, -1, "com.eg.universal_login.ui.common.component.creation.PrimarySocialButtonIconFromMark (NonAppShellSocialButton.kt:190)");
        }
        Integer numM271540a = C86525c.m271540a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), mark.getToken());
        if (numM271540a != null && numM271540a.intValue() != 0) {
            int iIntValue = numM271540a.intValue();
            Modifier modifierM7587v = C2043r1.m7587v(Modifier.INSTANCE, C71327f.m223050a(C9492R.dimen.sizing__10x, interfaceC3048aMo12172C, 0));
            long jM13139i = Color.INSTANCE.m13139i();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18430g0.m45932a(iIntValue, C3519q2.m15206a(C1998d1.m7349l(C1882e.m6777c(modifierM7587v, jM13139i, C2329e.m8720d(c18518c.m48345e1(interfaceC3048aMo12172C, i15))), c18518c.m48112A5(interfaceC3048aMo12172C, i15), c18518c.m48112A5(interfaceC3048aMo12172C, i15)), "primarySocialIcon"), null, interfaceC3048aMo12172C, 0, 4);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new d(mark, i14));
        }
    }

    /* renamed from: e */
    public static final void m144758e(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(842792821);
        if (C3049b.m12463J()) {
            C3049b.m12472S(842792821, i14, -1, "com.eg.universal_login.ui.common.component.creation.SecondarySocialButtonContent (NonAppShellSocialButton.kt:214)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), "SOCIAL_BUTTON_CONTENT_STATE");
        InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
        interfaceC3048aMo12172C.mo12197N(693286680);
        InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM15206a);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2038p1 c2038p1 = C2038p1.f10238a;
        m144760g(identitySocialButton.getMark().getMark(), interfaceC3048aMo12172C, 8);
        m144761h(identitySocialButton.getLabel(), interfaceC26302c, identitySocialButton, interfaceC3048aMo12172C, ((i14 << 3) & 112) | 512);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new e(interfaceC26302c, identitySocialButton, i14));
        }
    }

    /* renamed from: f */
    public static final void m144759f(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(937787911);
        if ((i15 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i16 & 11) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(937787911, i16, -1, "com.eg.universal_login.ui.common.component.creation.SecondarySocialButtonIcon (NonAppShellSocialButton.kt:239)");
            }
            i17 = i14;
            C18430g0.m45932a(i17, C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C71327f.m223050a(C9492R.dimen.sizing__6x, interfaceC3048aMo12172C, 0)), "secondarySocialIcon"), null, interfaceC3048aMo12172C, i16 & 14, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new f(i17, i15));
        }
    }

    /* renamed from: g */
    public static final void m144760g(Mark mark, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(131600524);
        if (C3049b.m12463J()) {
            C3049b.m12472S(131600524, i14, -1, "com.eg.universal_login.ui.common.component.creation.SecondarySocialButtonIconFromMark (NonAppShellSocialButton.kt:231)");
        }
        Integer numM271540a = C86525c.m271540a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), mark.getToken());
        if (numM271540a != null && numM271540a.intValue() != 0) {
            m144759f(numM271540a.intValue(), interfaceC3048aMo12172C, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new g(mark, i14));
        }
    }

    /* renamed from: h */
    public static final void m144761h(String str, InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1072253475);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1072253475, i14, -1, "com.eg.universal_login.ui.common.component.creation.SecondarySocialButtonTitle (NonAppShellSocialButton.kt:253)");
        }
        C18409b0.m45711a(new AbstractC72106j.c(str, EnumC72105i.f289077h, false, false, 0.0f, 0, null, 124, null), C2043r1.m7573h(C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null), 0.0f, 1, null), new h(interfaceC26302c, identitySocialButton), false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | 48, 8);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new i(str, interfaceC26302c, identitySocialButton, i14));
        }
    }

    /* renamed from: i */
    public static final void m144762i(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-501139492);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(-501139492, i16, -1, "com.eg.universal_login.ui.common.component.creation.ToPrimarySocialButton (NonAppShellSocialButton.kt:67)");
        } else {
            i16 = i14;
        }
        C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241305b(interfaceC3048aMo12172C, 688677835, true, new j(interfaceC26302c, identitySocialButton))), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(modifier2, 0.0f, 1, null), null, false, 3, null), "SOCIAL_BUTTON"), new k(interfaceC26302c, identitySocialButton), interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
        interfaceC26302c.mo78147P0(identitySocialButton);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new l(interfaceC26302c, identitySocialButton, modifier2, i16, i15));
        }
    }

    /* renamed from: j */
    public static final void m144763j(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-637662614);
        Modifier modifier2 = (i15 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if (C3049b.m12463J()) {
            i16 = i14;
            C3049b.m12472S(-637662614, i16, -1, "com.eg.universal_login.ui.common.component.creation.ToSecondarySocialButton (NonAppShellSocialButton.kt:115)");
        } else {
            i16 = i14;
        }
        C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, EnumC68180e.f272738d, C76975c.m241305b(interfaceC3048aMo12172C, 315487897, true, new m(interfaceC26302c, identitySocialButton))), EnumC68177b.f272713e, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(modifier2, 0.0f, 1, null), null, false, 3, null), "SOCIAL_BUTTON"), new n(interfaceC26302c, identitySocialButton), interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 0);
        interfaceC26302c.mo78147P0(identitySocialButton);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new o(interfaceC26302c, identitySocialButton, modifier2, i16, i15));
        }
    }

    /* renamed from: v */
    public static final boolean m144775v(EnumC81292f2 enumC81292f2, IdentitySocialButton identitySocialButton) {
        return (enumC81292f2 == null || C63531d.m197855d(identitySocialButton) == enumC81292f2) ? false : true;
    }

    /* renamed from: w */
    public static final boolean m144776w(EnumC81292f2 enumC81292f2, IdentitySocialButton identitySocialButton) {
        return enumC81292f2 != null && C63531d.m197855d(identitySocialButton) == enumC81292f2;
    }

    /* renamed from: x */
    public static final void m144777x(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
        if (interfaceC26302c.getPageState().m241894f().getValue() == null) {
            if (!m144775v(interfaceC26302c.getPageState().m241892d().getValue(), identitySocialButton)) {
                interfaceC26302c.mo78181f3(identitySocialButton);
            }
            Unit unit = Unit.f159932a;
        }
    }
}
