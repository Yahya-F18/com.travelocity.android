package kotlin;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import f23.InterfaceC26302c;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o03.IdentitySocialButton;
import org.jetbrains.annotations.NotNull;
import r03.C63531d;
import u13.AbstractC74661c;
import u13.AbstractC74662d;
import u13.AbstractC74663e;
import u13.C74660b;
import u13.ThirdPartySignInButtonAttributes;
import x03.EnumC81267a2;
import x03.EnumC81292f2;

/* compiled from: AppShellSocialButton.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lf23/c;", "viewModel", "Lo03/w4;", "socialButton", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lf23/c;Lo03/w4;Landroidx/compose/runtime/a;I)V", "Lx03/a2;", "Lu13/e;", "g", "(Lx03/a2;)Lu13/e;", "identitySocialButton", PhoneLaunchActivity.TAG, "(Lf23/c;Lo03/w4;)V", "", "d", "(Lf23/c;Lo03/w4;)Z", "Lx03/f2;", "socialLoadingProvider", "e", "(Lx03/f2;Lo03/w4;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m13.a */
/* loaded from: classes3.dex */
public final class C45949a {

    /* compiled from: AppShellSocialButton.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.a$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184516d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184517e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
            super(0);
            this.f184516d = interfaceC26302c;
            this.f184517e = identitySocialButton;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C45949a.m144703f(this.f184516d, this.f184517e);
        }
    }

    /* compiled from: AppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC26302c f184518d;

        /* renamed from: e */
        public final /* synthetic */ IdentitySocialButton f184519e;

        /* renamed from: f */
        public final /* synthetic */ int f184520f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton, int i14) {
            super(2);
            this.f184518d = interfaceC26302c;
            this.f184519e = identitySocialButton;
            this.f184520f = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45949a.m144698a(this.f184518d, this.f184519e, interfaceC3048a, C53512x1.m167679a(this.f184520f | 1));
        }
    }

    /* compiled from: AppShellSocialButton.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.a$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f184521a;

        static {
            int[] iArr = new int[EnumC81267a2.values().length];
            try {
                iArr[EnumC81267a2.f335583g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC81267a2.f335584h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC81267a2.f335585i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f184521a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m144698a(@NotNull InterfaceC26302c viewModel, @NotNull IdentitySocialButton socialButton, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(socialButton, "socialButton");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1675050456);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1675050456, i14, -1, "com.eg.universal_login.ui.common.component.creation.AppShellSocialButton (AppShellSocialButton.kt:20)");
        }
        C74660b.m234830c(new ThirdPartySignInButtonAttributes(m144704g(socialButton.getType()), AbstractC74662d.a.f301883a, m144702e(viewModel.getPageState().m241892d().getValue(), socialButton) ? AbstractC74661c.b.f301882a : new AbstractC74661c.LOADED(socialButton.getLabel(), socialButton.getMark().getMark()), false, false, 24, null), new a(viewModel, socialButton), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, interfaceC3048aMo12172C, 384, 8);
        viewModel.mo78147P0(socialButton);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(viewModel, socialButton, i14));
        }
    }

    /* renamed from: c */
    public static final boolean m144700c(EnumC81292f2 enumC81292f2, IdentitySocialButton identitySocialButton) {
        return (enumC81292f2 == null || C63531d.m197855d(identitySocialButton) == enumC81292f2) ? false : true;
    }

    /* renamed from: d */
    public static final boolean m144701d(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
        return ((interfaceC26302c.getPageState().m241894f().getValue() != null) || m144700c(interfaceC26302c.getPageState().m241892d().getValue(), identitySocialButton)) ? false : true;
    }

    /* renamed from: e */
    public static final boolean m144702e(EnumC81292f2 enumC81292f2, IdentitySocialButton identitySocialButton) {
        return enumC81292f2 != null && C63531d.m197855d(identitySocialButton) == enumC81292f2;
    }

    /* renamed from: f */
    public static final void m144703f(InterfaceC26302c interfaceC26302c, IdentitySocialButton identitySocialButton) {
        if (m144701d(interfaceC26302c, identitySocialButton)) {
            interfaceC26302c.mo78181f3(identitySocialButton);
        }
    }

    @NotNull
    /* renamed from: g */
    public static final AbstractC74663e m144704g(@NotNull EnumC81267a2 enumC81267a2) {
        Intrinsics.checkNotNullParameter(enumC81267a2, "<this>");
        int i14 = c.f184521a[enumC81267a2.ordinal()];
        if (i14 == 1) {
            return AbstractC74663e.a.f301884a;
        }
        if (i14 == 2) {
            return AbstractC74663e.b.f301885a;
        }
        if (i14 == 3) {
            return AbstractC74663e.b.f301885a;
        }
        throw new NoWhenBranchMatchedException();
    }
}
