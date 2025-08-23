package u72;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2773l2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b82.InterfaceC6213q0;
import com.expediagroup.egds.tokens.C18518c;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import ke.Mark;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p002a0.InterfaceC0016l;
import p191dw.IdentitySocialAuthButton;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import u72.AbstractC74923j;
import w72.C78974a;

/* compiled from: ThirdPartySignInButton.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a4\u0010\u001e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001c¢\u0006\u0002\b\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lu72/a;", C20314k.a.f69536h, "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "Lb82/q0;", "socialButtonProvider", "La0/l;", "interactionSource", "n", "(Lu72/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Lb82/q0;La0/l;Landroidx/compose/runtime/a;II)V", "Lu72/j$a;", "buttonMode", "Landroidx/compose/ui/graphics/Color;", "labelColor", "h", "(Landroidx/compose/ui/Modifier;Lu72/j$a;Lu72/a;JLb82/q0;Landroidx/compose/runtime/a;II)V", "Ldw/i4$b;", "markIcon", "", "u", "(Ldw/i4$b;Landroidx/compose/runtime/a;I)Ljava/lang/Integer;", "k", "(Landroidx/compose/ui/Modifier;Lu72/a;Landroidx/compose/runtime/a;I)V", "", "isEnabled", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "t", "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u72.i */
/* loaded from: classes19.dex */
public final class C74922i {

    /* compiled from: ThirdPartySignInButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u72.i$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ThirdPartySignInButtonAttributes f302928d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f302929e;

        /* renamed from: f */
        public final /* synthetic */ long f302930f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC6213q0 f302931g;

        public a(ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, Modifier modifier, long j14, InterfaceC6213q0 interfaceC6213q0) {
            this.f302928d = thirdPartySignInButtonAttributes;
            this.f302929e = modifier;
            this.f302930f = j14;
            this.f302931g = interfaceC6213q0;
        }

        /* renamed from: a */
        public final void m235279a(InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(946528556, i14, -1, "com.eg.shareduicomponents.identity.components.ThirdPartySignInButton.<anonymous> (ThirdPartySignInButton.kt:78)");
            }
            AbstractC74923j buttonMode = this.f302928d.getButtonMode();
            if (buttonMode instanceof AbstractC74923j.LOADED) {
                interfaceC3048a.mo12271u(37033204);
                C74922i.m235265h(this.f302929e, (AbstractC74923j.LOADED) buttonMode, this.f302928d, this.f302930f, this.f302931g, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (!(buttonMode instanceof AbstractC74923j.b)) {
                    interfaceC3048a.mo12271u(-1522828105);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(37386728);
                C74922i.m235268k(this.f302929e, this.f302928d, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m235279a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e5  */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [boolean, int] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235265h(androidx.compose.p019ui.Modifier r33, u72.AbstractC74923j.LOADED r34, final u72.ThirdPartySignInButtonAttributes r35, final long r36, final b82.InterfaceC6213q0 r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 747
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u72.C74922i.m235265h(androidx.compose.ui.Modifier, u72.j$a, u72.a, long, b82.q0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m235266i(InterfaceC6213q0 interfaceC6213q0, String str, InterfaceC77038w semantics) {
        Mark mark;
        String description;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        IdentitySocialAuthButton.Mark markMo27419a = interfaceC6213q0.mo27419a();
        if (markMo27419a != null && (mark = markMo27419a.getMark()) != null && (description = mark.getDescription()) != null) {
            str = description;
        }
        C77035t.m241632d0(semantics, String.valueOf(str));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m235267j(Modifier modifier, AbstractC74923j.LOADED loaded, ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, long j14, InterfaceC6213q0 interfaceC6213q0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m235265h(modifier, loaded, thirdPartySignInButtonAttributes, j14, interfaceC6213q0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m235268k(final Modifier modifier, final ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(821900235);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(thirdPartySignInButtonAttributes) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(821900235, i15, -1, "com.eg.shareduicomponents.identity.components.ButtonLoadingState (ThirdPartySignInButton.kt:166)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(modifier, null, false, 3, null), "thirdPartySignInButtonLoading");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7587v(C2038p1.f10238a.mo7511a(Modifier.INSTANCE, 1.0f, false), C18518c.f60317a.m48197L2(interfaceC3048aMo12172C, C18518c.f60318b)), "thirdPartySignInButtonLoadingSpinner");
            interfaceC3048aMo12172C.mo12271u(-290180816);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: u72.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74922i.m235269l((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2773l2.m10966b(C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O, 1, null), thirdPartySignInButtonAttributes.getButtonType().mo235290f(interfaceC3048aMo12172C, 0), 0.0f, thirdPartySignInButtonAttributes.getButtonType().mo235289e(interfaceC3048aMo12172C, 0), 0, interfaceC3048aMo12172C, 0, 20);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: u72.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74922i.m235270m(modifier, thirdPartySignInButtonAttributes, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m235269l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, "Loading");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m235270m(Modifier modifier, ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m235268k(modifier, thirdPartySignInButtonAttributes, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01fe  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m235271n(@org.jetbrains.annotations.NotNull final u72.ThirdPartySignInButtonAttributes r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.p019ui.Modifier r31, @org.jetbrains.annotations.NotNull final b82.InterfaceC6213q0 r32, p002a0.InterfaceC0016l r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u72.C74922i.m235271n(u72.a, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, b82.q0, a0.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Modifier m235272o(float f14, Modifier applyAlphaIfButtonDisabled) {
        Intrinsics.checkNotNullParameter(applyAlphaIfButtonDisabled, "$this$applyAlphaIfButtonDisabled");
        return C3073a.m12816a(applyAlphaIfButtonDisabled, f14);
    }

    /* renamed from: p */
    public static final Unit m235273p(ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, Function0 function0) {
        if (thirdPartySignInButtonAttributes.getButtonMode() instanceof AbstractC74923j.LOADED) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m235274q(ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, Function0 function0, Modifier modifier, InterfaceC6213q0 interfaceC6213q0, InterfaceC0016l interfaceC0016l, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m235271n(thirdPartySignInButtonAttributes, function0, modifier, interfaceC6213q0, interfaceC0016l, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Modifier m235277t(Modifier modifier, boolean z14, Function1<? super Modifier, ? extends Modifier> function1) {
        return z14 ? modifier : modifier.then(function1.invoke(Modifier.INSTANCE));
    }

    /* renamed from: u */
    public static final Integer m235278u(IdentitySocialAuthButton.Mark mark, InterfaceC3048a interfaceC3048a, int i14) {
        Mark mark2;
        interfaceC3048a.mo12271u(229005216);
        if (C3049b.m12463J()) {
            C3049b.m12472S(229005216, i14, -1, "com.eg.shareduicomponents.identity.components.getIconResource (ThirdPartySignInButton.kt:151)");
        }
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        Integer num = null;
        String token = (mark == null || (mark2 = mark.getMark()) == null) ? null : mark2.getToken();
        if (token == null || token.length() == 0) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return null;
        }
        Integer numM247925a = C78974a.m247925a(context, token);
        if (numM247925a != null && numM247925a.intValue() != 0) {
            num = numM247925a;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return num;
    }
}
