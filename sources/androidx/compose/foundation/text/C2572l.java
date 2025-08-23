package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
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
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81439w0;
import p724x1.TextStyle;

/* compiled from: HeightInLinesModifier.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "", "minLines", "maxLines", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lx1/v0;II)Landroidx/compose/ui/Modifier;", "", "b", "(II)V", "", "typeface", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.text.l */
/* loaded from: classes.dex */
public final class C2572l {

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.l$a */
    public static final class a extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f13099d;

        /* renamed from: e */
        public final /* synthetic */ int f13100e;

        /* renamed from: f */
        public final /* synthetic */ TextStyle f13101f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, int i15, TextStyle textStyle) {
            super(1);
            this.f13099d = i14;
            this.f13100e = i15;
            this.f13101f = textStyle;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("heightInLines");
            c3523r1.getProperties().m15356c("minLines", Integer.valueOf(this.f13099d));
            c3523r1.getProperties().m15356c("maxLines", Integer.valueOf(this.f13100e));
            c3523r1.getProperties().m15356c(HeadingElement.JSON_PROPERTY_TEXT_STYLE, this.f13101f);
        }
    }

    /* compiled from: HeightInLinesModifier.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.text.l$b */
    public static final class b extends Lambda implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ int f13102d;

        /* renamed from: e */
        public final /* synthetic */ int f13103e;

        /* renamed from: f */
        public final /* synthetic */ TextStyle f13104f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, int i15, TextStyle textStyle) {
            super(3);
            this.f13102d = i14;
            this.f13103e = i15;
            this.f13104f = textStyle;
        }

        /* renamed from: g */
        public static final Object m9823g(InterfaceC53426d3<? extends Object> interfaceC53426d3) {
            return interfaceC53426d3.getValue();
        }

        @NotNull
        /* renamed from: a */
        public final Modifier m9824a(@NotNull Modifier modifier, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(408240218);
            if (C3049b.m12463J()) {
                C3049b.m12472S(408240218, i14, -1, "androidx.compose.foundation.text.heightInLines.<anonymous> (HeightInLinesModifier.kt:59)");
            }
            C2572l.m9822b(this.f13102d, this.f13103e);
            if (this.f13102d == 1 && this.f13103e == Integer.MAX_VALUE) {
                Modifier.Companion companion = Modifier.INSTANCE;
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return companion;
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g());
            AbstractC7402n.b bVar = (AbstractC7402n.b) interfaceC3048a.mo12231e(C3448c1.m14928i());
            EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048a.mo12231e(C3448c1.m14932m());
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f13104f) | interfaceC3048a.mo12268t(enumC42771t);
            TextStyle textStyle = this.f13104f;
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
            boolean zMo12268t3 = interfaceC3048a.mo12268t(m9823g(interfaceC53426d3)) | interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12268t(bVar) | interfaceC3048a.mo12268t(this.f13104f) | interfaceC3048a.mo12268t(enumC42771t);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = Integer.valueOf(C42769r.m134845f(C2573l0.m9825a(textStyle2, interfaceC42755d, bVar, C2573l0.m9827c(), 1)));
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            int iIntValue = ((Number) objMo12199O3).intValue();
            boolean zMo12268t4 = interfaceC3048a.mo12268t(enumC42771t) | interfaceC3048a.mo12268t(interfaceC42755d) | interfaceC3048a.mo12268t(bVar) | interfaceC3048a.mo12268t(this.f13104f) | interfaceC3048a.mo12268t(m9823g(interfaceC53426d3));
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = Integer.valueOf(C42769r.m134845f(C2573l0.m9825a(textStyle2, interfaceC42755d, bVar, C2573l0.m9827c() + '\n' + C2573l0.m9827c(), 2)));
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            int iIntValue2 = ((Number) objMo12199O4).intValue() - iIntValue;
            int i15 = this.f13102d;
            Integer numValueOf = i15 == 1 ? null : Integer.valueOf(((i15 - 1) * iIntValue2) + iIntValue);
            int i16 = this.f13103e;
            Integer numValueOf2 = i16 != Integer.MAX_VALUE ? Integer.valueOf(iIntValue + (iIntValue2 * (i16 - 1))) : null;
            Modifier modifierM7575j = C2043r1.m7575j(Modifier.INSTANCE, numValueOf != null ? interfaceC42755d.mo6764w(numValueOf.intValue()) : C42759h.INSTANCE.m134772c(), numValueOf2 != null ? interfaceC42755d.mo6764w(numValueOf2.intValue()) : C42759h.INSTANCE.m134772c());
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7575j;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m9824a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m9821a(@NotNull Modifier modifier, @NotNull TextStyle textStyle, int i14, int i15) {
        return C3093f.m12879b(modifier, C3513p1.m15203b() ? new a(i14, i15, textStyle) : C3513p1.m15202a(), new b(i14, i15, textStyle));
    }

    /* renamed from: b */
    public static final void m9822b(int i14, int i15) {
        if (i14 <= 0 || i15 <= 0) {
            throw new IllegalArgumentException(("both minLines " + i14 + " and maxLines " + i15 + " must be greater than zero").toString());
        }
        if (i14 <= i15) {
            return;
        }
        throw new IllegalArgumentException(("minLines " + i14 + " must be less than or equal to maxLines " + i15).toString());
    }
}
