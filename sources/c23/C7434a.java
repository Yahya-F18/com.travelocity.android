package c23;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d23.C21199a;
import d23.C21202d;
import d23.C21204f;
import d23.C21206h;
import d23.C21208j;
import d23.EnumC21203e;
import d23.InterfaceC21200b;
import d23.InterfaceC21201c;
import d23.InterfaceC21205g;
import d23.InterfaceC21207i;
import e23.C23892h;
import e23.InterfaceC23888d;
import f23.C26300a;
import f23.InterfaceC26302c;
import g23.MigrationParams;
import h23.InterfaceC31268a;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import o03.Layout;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p338j7.C36209k;
import p658v0.C76975c;
import v03.InterfaceC76995a;
import v03.InterfaceC76997c;
import v03.InterfaceC77012r;
import v03.InterfaceC77015u;
import xv3.C84128u1;
import y13.C84664c;
import y13.C84666e;

/* compiled from: NavigationComponent.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a-\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lc23/d;", "navigationViewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc23/d;Landroidx/compose/runtime/a;I)V", "Lg23/b;", "migrationParams", "Ld23/b;", "migrationProvider", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lc23/d;Lg23/b;Ld23/b;Landroidx/compose/runtime/a;II)V", "Ld23/c;", "sharedUIProvider", "Lf23/c;", "d", "(Lc23/d;Ld23/c;Ld23/b;Landroidx/compose/runtime/a;II)Lf23/c;", "Lo03/c7;", "nextLayout", "Lc23/e;", "nextScreenContext", "", "isSingleTop", "Ld23/e;", "sharedUIScreen", "e", "(Lc23/d;Lo03/c7;Lc23/e;ZLd23/e;Lg23/b;)V", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c23.a */
/* loaded from: classes3.dex */
public final class C7434a {

    /* compiled from: NavigationComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Li7/y;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/y;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: c23.a$a */
    public static final class a extends Lambda implements Function1<C33756y, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C7437d f38409d;

        /* compiled from: NavigationComponent.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Li7/n;", "entry", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Li7/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @SourceDebugExtension
        /* renamed from: c23.a$a$a, reason: collision with other inner class name */
        public static final class C89341a extends Lambda implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C7437d f38410d;

            /* compiled from: NavigationComponent.kt */
            @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lh23/a;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lh23/a;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            /* renamed from: c23.a$a$a$a, reason: collision with other inner class name */
            public static final class C89342a extends Lambda implements Function1<InterfaceC31268a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ Ref.ObjectRef<InterfaceC26302c> f38411d;

                /* renamed from: e */
                public final /* synthetic */ EnumC21203e f38412e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89342a(Ref.ObjectRef<InterfaceC26302c> objectRef, EnumC21203e enumC21203e) {
                    super(1);
                    this.f38411d = objectRef;
                    this.f38412e = enumC21203e;
                }

                /* renamed from: a */
                public final void m31235a(@NotNull InterfaceC31268a it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.f38411d.f160328d.mo78070W1(this.f38412e, it);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC31268a interfaceC31268a) {
                    m31235a(interfaceC31268a);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89341a(C7437d c7437d) {
                super(3);
                this.f38410d = c7437d;
            }

            /* JADX WARN: Type inference failed for: r12v3, types: [T, f23.c] */
            /* JADX WARN: Type inference failed for: r4v2, types: [T, java.lang.Object] */
            /* renamed from: a */
            public final void m31234a(@NotNull C33744n entry, InterfaceC3048a interfaceC3048a, int i14) {
                String string;
                InterfaceC3048a interfaceC3048a2;
                String string2;
                Intrinsics.checkNotNullParameter(entry, "entry");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(539492359, i14, -1, "com.eg.universal_login.ui.navigation.NavigationComponent.<anonymous>.<anonymous> (NavigationComponent.kt:57)");
                }
                Bundle arguments = entry.getArguments();
                if (arguments == null || (string = arguments.getString("fromNavigation")) == null) {
                    string = "0";
                }
                Bundle arguments2 = entry.getArguments();
                EnumC21203e enumC21203eValueOf = (arguments2 == null || (string2 = arguments2.getString("sharedUIScreenName")) == null) ? null : EnumC21203e.valueOf(string2);
                Bundle arguments3 = entry.getArguments();
                String string3 = arguments3 != null ? arguments3.getString("migrationStepIdentifier") : null;
                if (string3 == null) {
                    string3 = "";
                }
                Bundle arguments4 = entry.getArguments();
                String string4 = arguments4 != null ? arguments4.getString("migrationContext") : null;
                String str = string4 != null ? string4 : "";
                InterfaceC21201c interfaceC21201c = (InterfaceC21201c) interfaceC3048a.mo12231e(C21202d.m62295a());
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.f160328d = this.f38410d.m31251s3().get(string);
                interfaceC3048a.mo12197N(-2038170074);
                if (objectRef.f160328d == 0) {
                    interfaceC3048a2 = interfaceC3048a;
                    objectRef.f160328d = C7434a.m31231d(this.f38410d, interfaceC21201c, null, interfaceC3048a2, 8, 4);
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                }
                interfaceC3048a2.mo12221Z();
                this.f38410d.m31251s3().putIfAbsent(string, objectRef.f160328d);
                ((InterfaceC26302c) objectRef.f160328d).mo78064K(null);
                if (!StringsKt.m130339n0(string3) && !StringsKt.m130339n0(str)) {
                    interfaceC3048a2.mo12197N(-2038169516);
                    ((InterfaceC26302c) objectRef.f160328d).mo78064K(new MigrationParams(string3, str));
                    C26300a.m78046b((InterfaceC26302c) objectRef.f160328d, interfaceC3048a2, 0);
                    interfaceC3048a2.mo12221Z();
                } else if (enumC21203eValueOf == null || enumC21203eValueOf == EnumC21203e.f73086s) {
                    interfaceC3048a2.mo12197N(-2038168816);
                    C26300a.m78046b((InterfaceC26302c) objectRef.f160328d, interfaceC3048a2, 0);
                    interfaceC3048a2.mo12221Z();
                } else {
                    interfaceC3048a2.mo12197N(-2038169180);
                    interfaceC3048a2.mo12197N(-2038169162);
                    if (((InterfaceC26302c) objectRef.f160328d).mo78079h2()) {
                        C84664c.m266448b(interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12221Z();
                    Function2<InterfaceC3048a, Integer, Unit> function2ShowSharedUiScreen = interfaceC21201c != null ? interfaceC21201c.showSharedUiScreen(enumC21203eValueOf, new C89342a(objectRef, enumC21203eValueOf)) : null;
                    if (function2ShowSharedUiScreen != null) {
                        function2ShowSharedUiScreen.invoke(interfaceC3048a2, 0);
                    }
                    interfaceC3048a2.mo12221Z();
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                m31234a(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C7437d c7437d) {
            super(1);
            this.f38409d = c7437d;
        }

        /* renamed from: a */
        public final void m31233a(@NotNull C33756y NavHost) {
            Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
            C36207i.m108290b(NavHost, "IDENTITY_VIEW?fromNavigation={fromNavigation}&sharedUIScreenName={sharedUIScreenName}&migrationStepIdentifier={migrationStepIdentifier}&migrationContext={migrationContext}", null, null, C76975c.m241306c(539492359, true, new C89341a(this.f38409d)), 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C33756y c33756y) {
            m31233a(c33756y);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavigationComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c23.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C7437d f38413d;

        /* renamed from: e */
        public final /* synthetic */ int f38414e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C7437d c7437d, int i14) {
            super(2);
            this.f38413d = c7437d;
            this.f38414e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7434a.m31228a(this.f38413d, interfaceC3048a, C53512x1.m167679a(this.f38414e | 1));
        }
    }

    /* compiled from: NavigationComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: c23.a$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C7437d f38415d;

        /* renamed from: e */
        public final /* synthetic */ MigrationParams f38416e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC21200b f38417f;

        /* renamed from: g */
        public final /* synthetic */ int f38418g;

        /* renamed from: h */
        public final /* synthetic */ int f38419h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C7437d c7437d, MigrationParams migrationParams, InterfaceC21200b interfaceC21200b, int i14, int i15) {
            super(2);
            this.f38415d = c7437d;
            this.f38416e = migrationParams;
            this.f38417f = interfaceC21200b;
            this.f38418g = i14;
            this.f38419h = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C7434a.m31230c(this.f38415d, this.f38416e, this.f38417f, interfaceC3048a, C53512x1.m167679a(this.f38418g | 1), this.f38419h);
        }
    }

    /* renamed from: a */
    public static final void m31228a(@NotNull C7437d navigationViewModel, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1052489172);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1052489172, i14, -1, "com.eg.universal_login.ui.navigation.NavigationComponent (NavigationComponent.kt:49)");
        }
        C36209k.m108300b(navigationViewModel.getNavController(), "IDENTITY_VIEW?fromNavigation={fromNavigation}&sharedUIScreenName={sharedUIScreenName}&migrationStepIdentifier={migrationStepIdentifier}&migrationContext={migrationContext}", null, null, new a(navigationViewModel), interfaceC3048aMo12172C, 56, 12);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(navigationViewModel, i14));
        }
    }

    /* renamed from: c */
    public static final void m31230c(@NotNull C7437d navigationViewModel, MigrationParams migrationParams, @NotNull InterfaceC21200b migrationProvider, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        Intrinsics.checkNotNullParameter(migrationProvider, "migrationProvider");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-761329294);
        MigrationParams migrationParams2 = (i15 & 2) != 0 ? null : migrationParams;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-761329294, i14, -1, "com.eg.universal_login.ui.navigation.initSDUIFromSharedUI (NavigationComponent.kt:108)");
        }
        InterfaceC26302c interfaceC26302cM31231d = m31231d(navigationViewModel, (InterfaceC21201c) interfaceC3048aMo12172C.mo12231e(C21202d.m62295a()), migrationProvider, interfaceC3048aMo12172C, (i14 & 896) | 8, 0);
        String migrationStepIdentifier = migrationParams2 != null ? migrationParams2.getMigrationStepIdentifier() : null;
        if (migrationStepIdentifier == null) {
            migrationStepIdentifier = "";
        }
        String migrationContext = migrationParams2 != null ? migrationParams2.getMigrationContext() : null;
        interfaceC26302cM31231d.mo78064K(new MigrationParams(migrationStepIdentifier, migrationContext != null ? migrationContext : ""));
        C26300a.m78046b(interfaceC26302cM31231d, interfaceC3048aMo12172C, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(navigationViewModel, migrationParams2, migrationProvider, i14, i15));
        }
    }

    /* renamed from: d */
    public static final InterfaceC26302c m31231d(C7437d c7437d, InterfaceC21201c interfaceC21201c, InterfaceC21200b interfaceC21200b, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12197N(2030533854);
        InterfaceC21200b interfaceC21200b2 = (i15 & 4) != 0 ? null : interfaceC21200b;
        if (C3049b.m12463J()) {
            C3049b.m12472S(2030533854, i14, -1, "com.eg.universal_login.ui.navigation.initViewModel (NavigationComponent.kt:127)");
        }
        InterfaceC77012r interfaceC77012r = (InterfaceC77012r) interfaceC3048a.mo12231e(C21204f.m62312a());
        InterfaceC76995a interfaceC76995a = (InterfaceC76995a) interfaceC3048a.mo12231e(C21199a.m62288a());
        InterfaceC21207i interfaceC21207i = (InterfaceC21207i) interfaceC3048a.mo12231e(C21208j.m62316a());
        Object systemService = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getSystemService(Constants.HOTEL_FILTER_ACCESSIBILITY);
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        InterfaceC26302c interfaceC26302cM78051g = C26300a.m78051g(c7437d, new C23892h(InterfaceC23888d.a.f83775a.m70241a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()))), new C84666e((AccessibilityManager) systemService, (View) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14824k()), C84128u1.f346822d), interfaceC76995a, (InterfaceC76997c) interfaceC3048a.mo12231e(C21199a.m62289b()), interfaceC77012r, (InterfaceC21205g) interfaceC3048a.mo12231e(C21199a.m62290c()), interfaceC21207i, (InterfaceC77015u) interfaceC3048a.mo12231e(C21206h.m62314a()), interfaceC21201c, interfaceC21200b2);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return interfaceC26302cM78051g;
    }

    /* renamed from: e */
    public static final void m31232e(@NotNull C7437d navigationViewModel, Layout layout, AbstractC7438e abstractC7438e, boolean z14, EnumC21203e enumC21203e, MigrationParams migrationParams) {
        String str;
        Intrinsics.checkNotNullParameter(navigationViewModel, "navigationViewModel");
        navigationViewModel.m31247o3();
        navigationViewModel.m31259z3(layout);
        navigationViewModel.m31245C3(abstractC7438e);
        if (z14) {
            navigationViewModel.m31248p3();
            navigationViewModel.getNavController().m100283f0();
        }
        if (enumC21203e != null) {
            str = ((Object) "IDENTITY_VIEW?") + "fromNavigation=" + navigationViewModel.getScreenCounter() + "&sharedUIScreenName=" + enumC21203e.name();
        } else {
            str = ((Object) "IDENTITY_VIEW?") + "fromNavigation=" + navigationViewModel.getScreenCounter() + "&sharedUIScreenName=NONE";
            if (migrationParams != null) {
                str = ((Object) str) + "&migrationStepIdentifier=" + migrationParams.getMigrationStepIdentifier() + "&migrationContext=" + migrationParams.getMigrationContext();
            }
        }
        String str2 = str;
        navigationViewModel.m31246D3(navigationViewModel.getScreenCounter() + 1);
        C33747p.m100233b0(navigationViewModel.getNavController(), str2, null, null, 6, null);
    }
}
