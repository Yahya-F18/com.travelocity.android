package kotlin;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.draw.C3089q;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.p063eg.universal_login.p068ui.C9492R;
import f23.InterfaceC26302c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.ClickstreamAnalyticsData;
import o03.IdentityImage;
import o03.IdentityImg;
import o03.UiToolBar;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import r03.C63530c;
import t03.C71306h;
import y13.C84664c;

/* compiled from: IdentityImage.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u000f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u000f\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0010\u0010\u000e\u001a\u000f\u0010\u0011\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0011\u0010\u000e\u001a\u000f\u0010\u0012\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a/\u0010\u0019\u001a\u00020\u0014*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lo03/g2;", "Lf23/c;", "viewModel", "", "topPadding", "", "imageScaleFactor", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/g2;Lf23/c;IFLandroidx/compose/runtime/a;II)V", "Ll2/h;", PhoneLaunchActivity.TAG, "(Lf23/c;Landroidx/compose/runtime/a;I)F", "b", "(Landroidx/compose/runtime/a;I)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "h", "(Landroidx/compose/runtime/a;I)I", "Landroidx/compose/ui/Modifier;", "scaleFactor", "clipHeightScale", "", "isScaleRequired", "g", "(Landroidx/compose/ui/Modifier;FFZLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.j */
/* loaded from: classes3.dex */
public final class C45958j {

    /* compiled from: IdentityImage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: m13.j$a */
    public static final class a extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public static final a f184574d = new a();

        public a() {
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
            C77035t.m241675z(semantics);
        }
    }

    /* compiled from: IdentityImage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: m13.j$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f184575d;

        /* renamed from: e */
        public final /* synthetic */ IdentityImage f184576e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC26302c f184577f;

        /* compiled from: IdentityImage.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: m13.j$b$a */
        public static final class a extends Lambda implements Function1<InterfaceC3247z0, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f184578d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i14) {
                super(1);
                this.f184578d = i14;
            }

            /* renamed from: a */
            public final void m144739a(@NotNull InterfaceC3247z0 graphicsLayer) {
                Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo13165e(this.f184578d);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
                m144739a(interfaceC3247z0);
                return Unit.f159932a;
            }
        }

        /* compiled from: IdentityImage.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: m13.j$b$b, reason: collision with other inner class name */
        public static final class C89952b extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ IdentityImage f184579d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC26302c f184580e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89952b(IdentityImage identityImage, InterfaceC26302c interfaceC26302c) {
                super(0);
                this.f184579d = identityImage;
                this.f184580e = interfaceC26302c;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ClickstreamAnalyticsData clickstreamAnalyticsDataM197830b = C63530c.m197830b(this.f184579d);
                if (clickstreamAnalyticsDataM197830b != null) {
                    this.f184580e.mo78087s1(new C71306h(clickstreamAnalyticsDataM197830b));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, IdentityImage identityImage, InterfaceC26302c interfaceC26302c) {
            super(2);
            this.f184575d = i14;
            this.f184576e = identityImage;
            this.f184577f = interfaceC26302c;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1607628966, i14, -1, "com.eg.universal_login.ui.common.component.creation.ToHeroImage.<anonymous>.<anonymous> (IdentityImage.kt:62)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12197N(-2101227997);
            boolean zMo12283y = interfaceC3048a.mo12283y(this.f184575d);
            int i15 = this.f184575d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12283y || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(i15);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            Modifier modifierM13758a = C3244y0.m13758a(companion, (Function1) objMo12199O);
            IdentityImage identityImage = this.f184576e;
            InterfaceC26302c interfaceC26302c = this.f184577f;
            interfaceC3048a.mo12197N(733328855);
            InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(InterfaceC3070c.INSTANCE.m12812o(), false, interfaceC3048a, 0);
            interfaceC3048a.mo12197N(-1323940314);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM13758a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048a)), interfaceC3048a, 0);
            interfaceC3048a.mo12197N(2058660585);
            C2024l c2024l = C2024l.f10204a;
            IdentityImage.OverlayToolbar overlayToolbar = identityImage.getOverlayToolbar();
            UiToolBar uiToolBar = overlayToolbar != null ? overlayToolbar.getUiToolBar() : null;
            interfaceC3048a.mo12197N(-2101227846);
            if (uiToolBar == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                interfaceC3048a2 = interfaceC3048a;
                C45970v.m144823a(uiToolBar, interfaceC26302c, null, new C89952b(identityImage, interfaceC26302c), interfaceC3048a2, 8, 2);
            }
            interfaceC3048a2.mo12221Z();
            interfaceC3048a2.mo12221Z();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12221Z();
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: IdentityImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.j$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ IdentityImage f184581d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26302c f184582e;

        /* renamed from: f */
        public final /* synthetic */ int f184583f;

        /* renamed from: g */
        public final /* synthetic */ float f184584g;

        /* renamed from: h */
        public final /* synthetic */ int f184585h;

        /* renamed from: i */
        public final /* synthetic */ int f184586i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(IdentityImage identityImage, InterfaceC26302c interfaceC26302c, int i14, float f14, int i15, int i16) {
            super(2);
            this.f184581d = identityImage;
            this.f184582e = interfaceC26302c;
            this.f184583f = i14;
            this.f184584g = f14;
            this.f184585h = i15;
            this.f184586i = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45958j.m144731a(this.f184581d, this.f184582e, this.f184583f, this.f184584g, interfaceC3048a, C53512x1.m167679a(this.f184585h | 1), this.f184586i);
        }
    }

    /* renamed from: a */
    public static final void m144731a(@NotNull IdentityImage identityImage, @NotNull InterfaceC26302c viewModel, int i14, float f14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        int iM144738h;
        int i17;
        IdentityImg identityImg;
        IdentityImg identityImg2;
        Intrinsics.checkNotNullParameter(identityImage, "<this>");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(338730194);
        if ((i16 & 2) != 0) {
            i17 = i15 & (-897);
            iM144738h = m144738h(interfaceC3048aMo12172C, 0);
        } else {
            iM144738h = i14;
            i17 = i15;
        }
        float f15 = (i16 & 4) != 0 ? 1.15f : f14;
        if (C3049b.m12463J()) {
            C3049b.m12472S(338730194, i17, -1, "com.eg.universal_login.ui.common.component.creation.ToHeroImage (IdentityImage.kt:40)");
        }
        int i18 = i17;
        float f16 = f15;
        Modifier.Companion companion = Modifier.INSTANCE;
        String description = null;
        Modifier modifierM7573h = C2043r1.m7573h(companion.then(C2043r1.m7574i(companion, m144736f(viewModel, interfaceC3048aMo12172C, (i18 >> 3) & 14))), 0.0f, 1, null);
        interfaceC3048aMo12172C.mo12197N(733328855);
        InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(InterfaceC3070c.INSTANCE.m12812o(), false, interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(-1323940314);
        int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
        InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
        Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13981d = C3297c0.m13981d(modifierM7573h);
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
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion2.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        function3M13981d.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
        interfaceC3048aMo12172C.mo12197N(2058660585);
        C2024l c2024l = C2024l.f10204a;
        Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(m144737g(companion, f16, 0.0f, false, interfaceC3048aMo12172C, ((i18 >> 6) & 112) | 6, 6), false, a.f184574d, 1, null), "HERO_IMAGE");
        AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
        IdentityImage.Image image = identityImage.getImage();
        String url = (image == null || (identityImg2 = image.getIdentityImg()) == null) ? null : identityImg2.getUrl();
        AbstractC62206h.Remote remote = new AbstractC62206h.Remote(url == null ? "" : url, false, null, false, 14, null);
        IdentityImage.Image image2 = identityImage.getImage();
        if (image2 != null && (identityImg = image2.getIdentityImg()) != null) {
            description = identityImg.getDescription();
        }
        int i19 = iM144738h;
        C18399a0.m45666b(remote, modifierM15206a, description != null ? description : "", fillMaxWidth, EnumC62199a.f247576m, null, EnumC62201c.f247587e, 0, false, null, null, null, C76975c.m241305b(interfaceC3048aMo12172C, 1607628966, true, new b(iM144738h, identityImage, viewModel)), interfaceC3048aMo12172C, 1597440, 384, 4000);
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(identityImage, viewModel, i19, f16, i15, i16));
        }
    }

    /* renamed from: b */
    public static final float m144732b(InterfaceC3048a interfaceC3048a, int i14) {
        float fM144734d;
        interfaceC3048a.mo12197N(-32818897);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-32818897, i14, -1, "com.eg.universal_login.ui.common.component.creation.calculateBoxHeightForHero (IdentityImage.kt:90)");
        }
        if (C84664c.m266450d(interfaceC3048a, 0)) {
            interfaceC3048a.mo12197N(996954048);
            fM144734d = m144733c(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        } else {
            interfaceC3048a.mo12197N(996954108);
            fM144734d = m144734d(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fM144734d;
    }

    /* renamed from: c */
    public static final float m144733c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(718952523);
        if (C3049b.m12463J()) {
            C3049b.m12472S(718952523, i14, -1, "com.eg.universal_login.ui.common.component.creation.calculateBoxHeightForHeroInLandScape (IdentityImage.kt:99)");
        }
        float f14 = C84664c.m266452f(interfaceC3048a, 0) ? 0.55f : 0.2f;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return f14;
    }

    /* renamed from: d */
    public static final float m144734d(InterfaceC3048a interfaceC3048a, int i14) {
        float f14;
        interfaceC3048a.mo12197N(-1471861649);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1471861649, i14, -1, "com.eg.universal_login.ui.common.component.creation.calculateBoxHeightForHeroInPortrait (IdentityImage.kt:108)");
        }
        interfaceC3048a.mo12197N(-737190381);
        boolean zM266452f = C84664c.m266452f(interfaceC3048a, 0);
        interfaceC3048a.mo12221Z();
        if (zM266452f) {
            f14 = 0.75f;
        } else {
            interfaceC3048a.mo12197N(-737190302);
            boolean zM266451e = C84664c.m266451e(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
            f14 = zM266451e ? 0.4f : 0.58f;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return f14;
    }

    /* renamed from: e */
    public static final float m144735e(InterfaceC3048a interfaceC3048a, int i14) {
        float f14;
        interfaceC3048a.mo12197N(597566495);
        if (C3049b.m12463J()) {
            C3049b.m12472S(597566495, i14, -1, "com.eg.universal_login.ui.common.component.creation.calculateBoxHeightForHeroWithError (IdentityImage.kt:119)");
        }
        interfaceC3048a.mo12197N(817076915);
        interfaceC3048a.mo12197N(817076930);
        boolean zM266452f = C84664c.m266452f(interfaceC3048a, 0);
        interfaceC3048a.mo12221Z();
        if (zM266452f) {
            f14 = 0.1f;
        } else {
            interfaceC3048a.mo12197N(817076988);
            boolean zM266450d = C84664c.m266450d(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
            f14 = zM266450d ? 0.0f : 0.22f;
        }
        interfaceC3048a.mo12221Z();
        float fM144732b = m144732b(interfaceC3048a, 0) - f14;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fM144732b;
    }

    /* renamed from: f */
    public static final float m144736f(InterfaceC26302c interfaceC26302c, InterfaceC3048a interfaceC3048a, int i14) {
        float fM144735e;
        interfaceC3048a.mo12197N(779456687);
        if (C3049b.m12463J()) {
            C3049b.m12472S(779456687, i14, -1, "com.eg.universal_login.ui.common.component.creation.calculateFinalHeight (IdentityImage.kt:79)");
        }
        float f14 = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().screenHeightDp;
        if (interfaceC26302c.getPageState().m241895g().getValue().booleanValue()) {
            interfaceC3048a.mo12197N(1990040694);
            fM144735e = m144735e(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        } else {
            interfaceC3048a.mo12197N(1990040637);
            fM144735e = m144732b(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        }
        float fM134762p = C42759h.m134762p(f14 * fM144735e);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return fM134762p;
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m144737g(@NotNull Modifier modifier, float f14, float f15, boolean z14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12197N(1733147828);
        if ((i15 & 2) != 0) {
            f15 = 0.95f;
        }
        if ((i15 & 4) != 0) {
            z14 = true;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1733147828, i14, -1, "com.eg.universal_login.ui.common.component.creation.imageModifier (IdentityImage.kt:156)");
        }
        if (z14) {
            modifier = C3080h.m12843a(C3089q.m12869a(modifier, f14), C84664c.m266447a(0.0f, f15, interfaceC3048a, (i14 >> 3) & 112, 1));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return modifier;
    }

    /* renamed from: h */
    public static final int m144738h(InterfaceC3048a interfaceC3048a, int i14) {
        float fM223050a;
        interfaceC3048a.mo12197N(772570855);
        if (C3049b.m12463J()) {
            C3049b.m12472S(772570855, i14, -1, "com.eg.universal_login.ui.common.component.creation.toolbarPadding (IdentityImage.kt:129)");
        }
        interfaceC3048a.mo12197N(-1361653126);
        boolean zM266452f = C84664c.m266452f(interfaceC3048a, 0);
        interfaceC3048a.mo12221Z();
        if (zM266452f) {
            interfaceC3048a.mo12197N(-1361653112);
            fM223050a = C71327f.m223050a(C9492R.dimen.toolbar__height, interfaceC3048a, 0) + C71327f.m223050a(C9492R.dimen.standard__spacing__large, interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
        } else {
            interfaceC3048a.mo12197N(-1361652930);
            boolean zM266451e = C84664c.m266451e(interfaceC3048a, 0);
            interfaceC3048a.mo12221Z();
            if (zM266451e) {
                interfaceC3048a.mo12197N(-1361652911);
                fM223050a = C71327f.m223050a(C9492R.dimen.toolbar__height, interfaceC3048a, 0) + C71327f.m223050a(C9492R.dimen.standard__spacing__layout_min_page_margin_small, interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1361652698);
                fM223050a = C71327f.m223050a(C9492R.dimen.toolbar__height, interfaceC3048a, 0) + C71327f.m223050a(C9492R.dimen.spacing__16x, interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            }
        }
        int i15 = (int) fM223050a;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return i15;
    }
}
