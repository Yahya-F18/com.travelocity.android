package androidx.compose.foundation.text;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3303e0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC7402n;
import kotlin.C7423y;
import kotlin.C7424z;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81439w0;
import p724x1.TextStyle;

/* compiled from: TextFieldSize.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lx1/v0;", "style", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lx1/v0;)Landroidx/compose/ui/Modifier;", "", "typeface", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.v0 */
/* loaded from: classes.dex */
public final class C2645v0 {

    /* compiled from: TextFieldSize.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.v0$a */
    public static final class a extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ TextStyle f13709d;

        /* compiled from: TextFieldSize.kt */
        @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.text.v0$a$a, reason: collision with other inner class name */
        public static final class C89153a extends Lambda implements Function3<InterfaceC3327m0, InterfaceC3318j0, C42753b, InterfaceC3324l0> {

            /* renamed from: d */
            public final /* synthetic */ C2643u0 f13710d;

            /* compiled from: TextFieldSize.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: androidx.compose.foundation.text.v0$a$a$a, reason: collision with other inner class name */
            public static final class C89154a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public final /* synthetic */ AbstractC3298c1 f13711d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89154a(AbstractC3298c1 abstractC3298c1) {
                    super(1);
                    this.f13711d = abstractC3298c1;
                }

                /* renamed from: a */
                public final void m10432a(@NotNull AbstractC3298c1.a aVar) {
                    AbstractC3298c1.a.m14006m(aVar, this.f13711d, 0, 0, 0.0f, 4, null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m10432a(aVar);
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89153a(C2643u0 c2643u0) {
                super(3);
                this.f13710d = c2643u0;
            }

            @NotNull
            /* renamed from: a */
            public final InterfaceC3324l0 m10431a(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
                long minSize = this.f13710d.getMinSize();
                AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, C41123b.m123979q(C42769r.m134846g(minSize), C42753b.m134729n(j14), C42753b.m134727l(j14)), 0, C41123b.m123979q(C42769r.m134845f(minSize), C42753b.m134728m(j14), C42753b.m134726k(j14)), 0, 10, null));
                return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new C89154a(abstractC3298c1Mo14089Y0), 4, null);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ InterfaceC3324l0 invoke(InterfaceC3327m0 interfaceC3327m0, InterfaceC3318j0 interfaceC3318j0, C42753b c42753b) {
                return m10431a(interfaceC3327m0, interfaceC3318j0, c42753b.getValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TextStyle textStyle) {
            super(3);
            this.f13709d = textStyle;
        }

        /* renamed from: g */
        private static final Object m10429g(InterfaceC53426d3<? extends Object> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m10430a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1582736677);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1582736677, i14, -1, "androidx.compose.foundation.text.textFieldMinSize.<anonymous> (TextFieldSize.kt:37)");
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            AbstractC7402n.b bVar = (AbstractC7402n.b) interfaceC3048a.mo12231e(C3448c1.m14928i());
            EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f13709d) | interfaceC3048a.mo12268t(enumC42771t);
            TextStyle textStyle = this.f13709d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C81439w0.m257844d(textStyle, enumC42771t);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            TextStyle textStyle2 = (TextStyle) objMo12199O;
            boolean zMo12268t2 = interfaceC3048a.mo12268t(bVar) | interfaceC3048a.mo12268t(textStyle2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                AbstractC7402n abstractC7402nM257818j = textStyle2.m257818j();
                FontWeight fontWeightM257823o = textStyle2.m257823o();
                if (fontWeightM257823o == null) {
                    fontWeightM257823o = FontWeight.INSTANCE.m31078d();
                }
                C7423y c7423yM257821m = textStyle2.m257821m();
                int value = c7423yM257821m != null ? c7423yM257821m.getValue() : C7423y.INSTANCE.m31194b();
                C7424z c7424zM257822n = textStyle2.m257822n();
                objMo12199O2 = bVar.mo31129a(abstractC7402nM257818j, fontWeightM257823o, value, c7424zM257822n != null ? c7424zM257822n.getValue() : C7424z.INSTANCE.m31208a());
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
            TextStyle textStyle3 = this.f13709d;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion.m12453a()) {
                Object c2643u0 = new C2643u0(enumC42771t, interfaceC42755d, bVar, textStyle3, m10429g(interfaceC53426d3));
                interfaceC3048a.mo12187I(c2643u0);
                objMo12199O3 = c2643u0;
            }
            C2643u0 c2643u02 = (C2643u0) objMo12199O3;
            c2643u02.m10419c(enumC42771t, interfaceC42755d, bVar, textStyle2, m10429g(interfaceC53426d3));
            Modifier.Companion companion2 = Modifier.INSTANCE;
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c2643u02);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new C89153a(c2643u02);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            Modifier modifierM14041a = C3303e0.m14041a(companion2, (Function3) objMo12199O4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14041a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m10430a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m10428a(@NotNull Modifier modifier, @NotNull TextStyle textStyle) {
        return C3093f.m12880c(modifier, null, new a(textStyle), 1, null);
    }
}
