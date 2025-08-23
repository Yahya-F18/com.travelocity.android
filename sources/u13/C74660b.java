package u13;

import android.content.Context;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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
import o03.Mark;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import sb3.AbstractC68185j;
import u13.AbstractC74661c;
import z13.C86525c;

/* compiled from: ThirdPartySignInButton.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a9\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a<\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a4\u0010\u001d\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u001a\u001a\u00020\r2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u001b¢\u0006\u0002\b\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001f"}, m122960d2 = {"Lu13/a;", C20314k.a.f69536h, "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "La0/l;", "interactionSource", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lu13/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;La0/l;Landroidx/compose/runtime/a;II)V", "Lu13/c$a;", "buttonMode", "", "isActiveOrPressed", "Landroidx/compose/ui/graphics/Color;", "labelColor", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lu13/c$a;Lu13/a;ZJLandroidx/compose/runtime/a;II)V", "Lo03/l7;", "mark", "", "g", "(Lo03/l7;Landroidx/compose/runtime/a;I)Ljava/lang/Integer;", "b", "(Landroidx/compose/ui/Modifier;Lu13/a;Landroidx/compose/runtime/a;I)V", "isEnabled", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u13.b */
/* loaded from: classes3.dex */
public final class C74660b {

    /* compiled from: ThirdPartySignInButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u13.b$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f301857d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC74661c.LOADED f301858e;

        /* renamed from: f */
        public final /* synthetic */ ThirdPartySignInButtonAttributes f301859f;

        /* renamed from: g */
        public final /* synthetic */ boolean f301860g;

        /* renamed from: h */
        public final /* synthetic */ long f301861h;

        /* renamed from: i */
        public final /* synthetic */ int f301862i;

        /* renamed from: j */
        public final /* synthetic */ int f301863j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Modifier modifier, AbstractC74661c.LOADED loaded, ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, boolean z14, long j14, int i14, int i15) {
            super(2);
            this.f301857d = modifier;
            this.f301858e = loaded;
            this.f301859f = thirdPartySignInButtonAttributes;
            this.f301860g = z14;
            this.f301861h = j14;
            this.f301862i = i14;
            this.f301863j = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C74660b.m234828a(this.f301857d, this.f301858e, this.f301859f, this.f301860g, this.f301861h, interfaceC3048a, C53512x1.m167679a(this.f301862i | 1), this.f301863j);
        }
    }

    /* compiled from: ThirdPartySignInButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u13.b$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f301864d;

        /* renamed from: e */
        public final /* synthetic */ ThirdPartySignInButtonAttributes f301865e;

        /* renamed from: f */
        public final /* synthetic */ int f301866f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Modifier modifier, ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, int i14) {
            super(2);
            this.f301864d = modifier;
            this.f301865e = thirdPartySignInButtonAttributes;
            this.f301866f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C74660b.m234829b(this.f301864d, this.f301865e, interfaceC3048a, C53512x1.m167679a(this.f301866f | 1));
        }
    }

    /* compiled from: ThirdPartySignInButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: u13.b$c */
    public static final class c extends Lambda implements Function1<Modifier, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ float f301867d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(float f14) {
            super(1);
            this.f301867d = f14;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Modifier invoke(@NotNull Modifier applyAlphaIfButtonDisabled) {
            Intrinsics.checkNotNullParameter(applyAlphaIfButtonDisabled, "$this$applyAlphaIfButtonDisabled");
            return C3073a.m12816a(applyAlphaIfButtonDisabled, this.f301867d);
        }
    }

    /* compiled from: ThirdPartySignInButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u13.b$d */
    public static final class d extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ ThirdPartySignInButtonAttributes f301868d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f301869e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, Function0<Unit> function0) {
            super(0);
            this.f301868d = thirdPartySignInButtonAttributes;
            this.f301869e = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f301868d.getButtonMode() instanceof AbstractC74661c.LOADED) {
                this.f301869e.invoke();
            }
        }
    }

    /* compiled from: ThirdPartySignInButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/o1;", "", "invoke", "(Landroidx/compose/foundation/layout/o1;Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: u13.b$e */
    public static final class e extends Lambda implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ThirdPartySignInButtonAttributes f301870d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f301871e;

        /* renamed from: f */
        public final /* synthetic */ boolean f301872f;

        /* renamed from: g */
        public final /* synthetic */ long f301873g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, Modifier modifier, boolean z14, long j14) {
            super(3);
            this.f301870d = thirdPartySignInButtonAttributes;
            this.f301871e = modifier;
            this.f301872f = z14;
            this.f301873g = j14;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2035o1 Button, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(Button, "$this$Button");
            if ((i14 & 81) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1412369198, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ThirdPartySignInButton.<anonymous> (ThirdPartySignInButton.kt:71)");
            }
            AbstractC74661c buttonMode = this.f301870d.getButtonMode();
            if (buttonMode instanceof AbstractC74661c.LOADED) {
                interfaceC3048a.mo12197N(2064154930);
                C74660b.m234828a(this.f301871e, (AbstractC74661c.LOADED) buttonMode, this.f301870d, this.f301872f, this.f301873g, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12221Z();
            } else if (buttonMode instanceof AbstractC74661c.b) {
                interfaceC3048a.mo12197N(2064155287);
                C74660b.m234829b(this.f301871e, this.f301870d, interfaceC3048a, 0);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(2064155393);
                interfaceC3048a.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ThirdPartySignInButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: u13.b$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ThirdPartySignInButtonAttributes f301874d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f301875e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f301876f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC0016l f301877g;

        /* renamed from: h */
        public final /* synthetic */ int f301878h;

        /* renamed from: i */
        public final /* synthetic */ int f301879i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, Function0<Unit> function0, Modifier modifier, InterfaceC0016l interfaceC0016l, int i14, int i15) {
            super(2);
            this.f301874d = thirdPartySignInButtonAttributes;
            this.f301875e = function0;
            this.f301876f = modifier;
            this.f301877g = interfaceC0016l;
            this.f301878h = i14;
            this.f301879i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C74660b.m234830c(this.f301874d, this.f301875e, this.f301876f, this.f301877g, interfaceC3048a, C53512x1.m167679a(this.f301878h | 1), this.f301879i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234828a(androidx.compose.p019ui.Modifier r33, u13.AbstractC74661c.LOADED r34, u13.ThirdPartySignInButtonAttributes r35, boolean r36, long r37, androidx.compose.runtime.InterfaceC3048a r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u13.C74660b.m234828a(androidx.compose.ui.Modifier, u13.c$a, u13.a, boolean, long, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b */
    public static final void m234829b(Modifier modifier, ThirdPartySignInButtonAttributes thirdPartySignInButtonAttributes, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-205008509);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(thirdPartySignInButtonAttributes) ? 32 : 16;
        }
        if ((i15 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-205008509, i15, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.ButtonLoadingState (ThirdPartySignInButton.kt:144)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(modifier, null, false, 3, null), "THIRD_PARTY_SIGN_IN_BUTTON_LOADING_ROW");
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
            C18422e0.m45866b(thirdPartySignInButtonAttributes.getButtonType().mo234846e(interfaceC3048aMo12172C, 0), C3519q2.m15206a(C2038p1.f10238a.mo7511a(modifier, 1.0f, false), "THIRD_PARTY_SIGN_IN_BUTTON_LOADING_SPINNER"), null, interfaceC3048aMo12172C, AbstractC68185j.f272764h, 4);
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
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier, thirdPartySignInButtonAttributes, i14));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m234830c(@org.jetbrains.annotations.NotNull u13.ThirdPartySignInButtonAttributes r30, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.p019ui.Modifier r32, p002a0.InterfaceC0016l r33, androidx.compose.runtime.InterfaceC3048a r34, int r35, int r36) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: u13.C74660b.m234830c(u13.a, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, a0.l, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Modifier m234833f(Modifier modifier, boolean z14, Function1<? super Modifier, ? extends Modifier> function1) {
        return z14 ? modifier : modifier.then(function1.invoke(Modifier.INSTANCE));
    }

    /* renamed from: g */
    public static final Integer m234834g(Mark mark, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12197N(249584078);
        if (C3049b.m12463J()) {
            C3049b.m12472S(249584078, i14, -1, "com.eg.universal_login.ui.common.component.creation.thirdpartysigninbutton.getIconResource (ThirdPartySignInButton.kt:134)");
        }
        Integer numM271540a = C86525c.m271540a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), mark.getToken());
        if (numM271540a == null || numM271540a.intValue() == 0) {
            numM271540a = null;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return numM271540a;
    }
}
