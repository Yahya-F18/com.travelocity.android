package n93;

import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p396l2.C42760i;
import p396l2.C42762k;
import p420m0.C45725d;
import p420m0.WindowSizeClass;
import p658v0.C76975c;

/* compiled from: EGDSTeamLayoutContextProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a@\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\"&\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lm0/d;", "windowWidthSizeClass", "Landroidx/compose/ui/c;", "contentAlignment", "Lkotlin/Function0;", "", "content", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lm0/d;Landroidx/compose/ui/c;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Ln93/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln93/b;Landroidx/compose/runtime/a;I)Z", "Ln0/u1;", "Ln0/u1;", "b", "()Ln0/u1;", "getLocalEGDSTeamLayoutContext$annotations", "()V", "LocalEGDSTeamLayoutContext", "app-shell_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: n93.c */
/* loaded from: classes7.dex */
public final class C53878c {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<EGDSTeamLayoutContext> f215945a = C53482q.m167590f(c.f215955d);

    /* compiled from: EGDSTeamLayoutContextProvider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/layout/n;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/layout/n;Landroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: n93.c$a */
    public static final class a extends Lambda implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C45725d f215946d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f215947e;

        /* compiled from: EGDSTeamLayoutContextProvider.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: n93.c$a$a, reason: collision with other inner class name */
        public static final class C89994a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f215948d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C89994a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                super(2);
                this.f215948d = function2;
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
                    C3049b.m12472S(996194732, i14, -1, "com.expediagroup.egds.components.app_shell.composables.layout.EGDSTeamLayoutContextProvider.<anonymous>.<anonymous> (EGDSTeamLayoutContextProvider.kt:57)");
                }
                this.f215948d.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C45725d c45725d, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            super(3);
            this.f215946d = c45725d;
            this.f215947e = function2;
        }

        /* renamed from: a */
        public final void m168819a(@NotNull InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 14) == 0) {
                i14 |= interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2;
            }
            if ((i14 & 91) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1521392020, i14, -1, "com.expediagroup.egds.components.app_shell.composables.layout.EGDSTeamLayoutContextProvider.<anonymous> (EGDSTeamLayoutContextProvider.kt:53)");
            }
            C45725d c45725d = this.f215946d;
            C53482q.m167585a(C53878c.m168817b().m167645d(new EGDSTeamLayoutContext(c45725d != null ? c45725d.getValue() : WindowSizeClass.Companion.m144050b(WindowSizeClass.INSTANCE, C42760i.m134774b(BoxWithConstraints.mo7530f(), BoxWithConstraints.mo7531g()), null, null, 6, null).getWidthSizeClass(), C42760i.m134774b(BoxWithConstraints.mo7530f(), BoxWithConstraints.mo7531g()), null)), C76975c.m241308e(996194732, true, new C89994a(this.f215947e), interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m168819a(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EGDSTeamLayoutContextProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: n93.c$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f215949d;

        /* renamed from: e */
        public final /* synthetic */ C45725d f215950e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3070c f215951f;

        /* renamed from: g */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f215952g;

        /* renamed from: h */
        public final /* synthetic */ int f215953h;

        /* renamed from: i */
        public final /* synthetic */ int f215954i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, C45725d c45725d, InterfaceC3070c interfaceC3070c, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, int i14, int i15) {
            super(2);
            this.f215949d = modifier;
            this.f215950e = c45725d;
            this.f215951f = interfaceC3070c;
            this.f215952g = function2;
            this.f215953h = i14;
            this.f215954i = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C53878c.m168816a(this.f215949d, this.f215950e, this.f215951f, this.f215952g, interfaceC3048a, C53512x1.m167679a(this.f215953h | 1), this.f215954i);
        }
    }

    /* compiled from: EGDSTeamLayoutContextProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ln93/b;", "g", "()Ln93/b;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: n93.c$c */
    public static final class c extends Lambda implements Function0<EGDSTeamLayoutContext> {

        /* renamed from: d */
        public static final c f215955d = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final EGDSTeamLayoutContext invoke() {
            return new EGDSTeamLayoutContext(C45725d.INSTANCE.m144069d(), C42762k.INSTANCE.m134797a(), null);
        }
    }

    @Deprecated
    /* renamed from: a */
    public static final void m168816a(Modifier modifier, C45725d c45725d, InterfaceC3070c interfaceC3070c, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        Modifier modifier2;
        InterfaceC3070c interfaceC3070c2;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1557920386);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(c45725d) ? 32 : 16;
        }
        int i19 = i15 & 4;
        if (i19 != 0) {
            i16 |= 384;
        } else if ((i14 & 896) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC3070c) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 7168) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 2048 : 1024;
        }
        if ((i16 & 5851) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3070c2 = interfaceC3070c;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                c45725d = null;
            }
            if (i19 != 0) {
                interfaceC3070c = InterfaceC3070c.INSTANCE.m12812o();
            }
            InterfaceC3070c interfaceC3070c3 = interfaceC3070c;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1557920386, i16, -1, "com.expediagroup.egds.components.app_shell.composables.layout.EGDSTeamLayoutContextProvider (EGDSTeamLayoutContextProvider.kt:48)");
            }
            Modifier modifier3 = modifier;
            C2027m.m7517a(modifier3, interfaceC3070c3, false, C76975c.m241308e(-1521392020, true, new a(c45725d, content), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i16 & 14) | 3072 | ((i16 >> 3) & 112), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            interfaceC3070c2 = interfaceC3070c3;
        }
        C45725d c45725d2 = c45725d;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(modifier2, c45725d2, interfaceC3070c2, content, i14, i15));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC53500u1<EGDSTeamLayoutContext> m168817b() {
        return f215945a;
    }

    @Deprecated
    /* renamed from: c */
    public static final boolean m168818c(@NotNull EGDSTeamLayoutContext eGDSTeamLayoutContext, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(eGDSTeamLayoutContext, "<this>");
        interfaceC3048a.mo12271u(-992559201);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-992559201, i14, -1, "com.expediagroup.egds.components.app_shell.composables.layout.isExpanded (EGDSTeamLayoutContextProvider.kt:141)");
        }
        boolean zM144061t = C45725d.m144061t(eGDSTeamLayoutContext.getWindowWidthSizeClass(), C45725d.INSTANCE.m144071f());
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return zM144061t;
    }
}
