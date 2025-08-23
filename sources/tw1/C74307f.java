package tw1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C88668j0;
import kotlin.C88697t;
import kotlin.C88700u;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import tm.ProfileIllustration;
import tm.UniversalProfileButton;
import tm.UniversalProfileSignInComponent;
import tw1.InterfaceC74302a;

/* compiled from: SignInComponent.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a/\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ltm/ec;", "data", "Lzv1/u;", "onClickProvider", "Ltw1/b;", "signInActionHandler", "", "isDarkMode", "", PhoneLaunchActivity.TAG, "(Ltm/ec;Lzv1/u;Ltw1/b;ZLandroidx/compose/runtime/a;I)V", "Ltm/ec$c;", "d", "(Ltm/ec$c;ZLandroidx/compose/runtime/a;I)V", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw1.f */
/* loaded from: classes18.dex */
public final class C74307f {

    /* compiled from: SignInComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw1.f$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<UniversalProfileButton.Action, Unit> {
        public a(Object obj) {
            super(1, obj, C88700u.class, "provide", "provide(Lcom/bex/graphqlmodels/spinner/customerProfile/fragment/UniversalProfileButton$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UniversalProfileButton.Action action) {
            m234079r(action);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m234079r(UniversalProfileButton.Action p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C88700u) this.receiver).m278658a(p04);
        }
    }

    /* compiled from: SignInComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw1.f$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<UniversalProfileButton.Action, Unit> {
        public b(Object obj) {
            super(1, obj, C88700u.class, "provide", "provide(Lcom/bex/graphqlmodels/spinner/customerProfile/fragment/UniversalProfileButton$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UniversalProfileButton.Action action) {
            m234080r(action);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m234080r(UniversalProfileButton.Action p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C88700u) this.receiver).m278658a(p04);
        }
    }

    /* renamed from: d */
    public static final void m234074d(final UniversalProfileSignInComponent.Illustration illustration, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2133764420);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(illustration) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2133764420, i15, -1, "com.eg.shareduicomponents.customerprofile.signIn.Illustration (SignInComponent.kt:80)");
            }
            Pair pair = z14 ? new Pair(illustration.getDark().getProfileIllustration(), "dark_Illustration") : new Pair(illustration.getStandard().getProfileIllustration(), "light_Illustration");
            ProfileIllustration profileIllustration = (ProfileIllustration) pair.m122967a();
            String str = (String) pair.m122968b();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(profileIllustration.getUrl(), false, null, false, 14, null), C3519q2.m15206a(C2043r1.m7572g(Modifier.INSTANCE, 0.5f), str), profileIllustration.getDescription(), new AbstractC62205g.FillMaxWidth(0.5f), null, null, null, 0, false, null, null, null, null, interfaceC3048a2, 0, 0, 8176);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tw1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74307f.m234075e(illustration, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m234075e(UniversalProfileSignInComponent.Illustration illustration, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234074d(illustration, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m234076f(@NotNull final UniversalProfileSignInComponent data, @NotNull final C88700u onClickProvider, @NotNull final InterfaceC74303b signInActionHandler, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClickProvider, "onClickProvider");
        Intrinsics.checkNotNullParameter(signInActionHandler, "signInActionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-614258978);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickProvider) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(signInActionHandler) : interfaceC3048aMo12172C.mo12203Q(signInActionHandler) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        int i16 = i15;
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-614258978, i16, -1, "com.eg.shareduicomponents.customerprofile.signIn.SignInComponent (SignInComponent.kt:36)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.b bVarM12804g = companion.m12804g();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion2, "signInContainer");
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion2, "headingToolBar");
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            String strM223057b = C71330i.m223057b(C18376R.string.accessibility_close_button, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1172274201);
            boolean z15 = (i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(signInActionHandler));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: tw1.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C74307f.m234077g(signInActionHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C88668j0.m278594b(enumC54971t, strM223057b, (Function0) objMo12199O, null, modifierM15206a2, interfaceC3048aMo12172C, 27654, 0);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7559C(companion2, 0.0f, c18518c.m48436p4(interfaceC3048aMo12172C, i17), 1, null), c18518c.m48247R4(interfaceC3048aMo12172C, i17), 0.0f, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48444q4(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            m234074d(data.getIllustration(), z14, interfaceC3048aMo12172C, (i16 >> 6) & 112);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48444q4(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            UniversalProfileButton universalProfileButton = data.getSignInButton().getUniversalProfileButton();
            Modifier modifierM15206a3 = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "sign_in_button");
            interfaceC3048aMo12172C.mo12271u(691150120);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(onClickProvider);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(onClickProvider);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C88697t.m278653e(universalProfileButton, modifierM15206a3, null, false, (Function1) ((KFunction) objMo12199O2), interfaceC3048aMo12172C, 48, 12);
            UniversalProfileButton universalProfileButton2 = data.getCreateAccountButton().getUniversalProfileButton();
            Modifier modifierM15206a4 = C3519q2.m15206a(C2043r1.m7573h(companion2, 0.0f, 1, null), "account_button");
            interfaceC3048aMo12172C.mo12271u(691161288);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(onClickProvider);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new b(onClickProvider);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C88697t.m278653e(universalProfileButton2, modifierM15206a4, null, false, (Function1) ((KFunction) objMo12199O3), interfaceC3048aMo12172C, 48, 12);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tw1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74307f.m234078h(data, onClickProvider, signInActionHandler, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m234077g(InterfaceC74303b interfaceC74303b) {
        interfaceC74303b.handle(InterfaceC74302a.a.f300210a);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m234078h(UniversalProfileSignInComponent universalProfileSignInComponent, C88700u c88700u, InterfaceC74303b interfaceC74303b, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m234076f(universalProfileSignInComponent, c88700u, interfaceC74303b, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
