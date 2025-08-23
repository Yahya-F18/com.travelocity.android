package yu1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18432h;
import db3.C21575f;
import ke.UiBanner;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lt1.C45282o;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qr1.C62963h;
import su1.C69811z0;
import wb3.AbstractC79138a;
import wb3.AbstractC79142e;
import wb3.EnumC79139b;
import wb3.EnumC79141d;

/* compiled from: IneligibleMessageBanner.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lke/h3;", "data", "Lwb3/d;", "theme", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lke/h3;Lwb3/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yu1.h */
/* loaded from: classes18.dex */
public final class C86120h {

    /* compiled from: IneligibleMessageBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: yu1.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UiBanner f355275d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f355276e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f355277f;

        /* renamed from: g */
        public final /* synthetic */ EnumC79141d f355278g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(UiBanner uiBanner, Function1<? super UiLinkAction, Unit> function1, Modifier modifier, EnumC79141d enumC79141d) {
            this.f355275d = uiBanner;
            this.f355276e = function1;
            this.f355277f = modifier;
            this.f355278g = enumC79141d;
        }

        /* renamed from: a */
        public final void m270388a(InterfaceC3048a interfaceC3048a, int i14) {
            Icon icon;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(975936065, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.ineligiblemessage.IneligibleMessageBanner.<anonymous> (IneligibleMessageBanner.kt:28)");
            }
            UiBanner uiBanner = this.f355275d;
            Function1<UiLinkAction, Unit> function1 = this.f355276e;
            Modifier modifier = this.f355277f;
            EnumC79141d enumC79141d = this.f355278g;
            AbstractC79138a abstractC79138aM143004b = C45282o.m143004b(uiBanner.m120655a(), function1);
            String message = uiBanner.getMessage();
            String str = message.length() == 0 ? null : message;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null), "pillarPageIneligibleMessageBanner");
            AbstractC79142e.b bVar = new AbstractC79142e.b(EnumC79139b.f325966e);
            String heading = uiBanner.getHeading();
            UiBanner.Icon icon2 = uiBanner.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048a.mo12271u(1295272686);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0) : null;
            interfaceC3048a.mo12262r();
            C18432h.m45947j(modifierM15206a, bVar, heading, str, numM195972m, abstractC79138aM143004b, enumC79141d, interfaceC3048a, AbstractC79142e.b.f325980c << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m270388a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m270385c(Modifier modifier, @NotNull final UiBanner data, EnumC79141d enumC79141d, Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2103903861);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC79141d) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                enumC79141d = EnumC79141d.f325972e;
            }
            if (i19 != 0) {
                interfaceC3048aMo12172C.mo12271u(299699256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: yu1.f
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C86120h.m270386d((UiLinkAction) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2103903861, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.ineligiblemessage.IneligibleMessageBanner (IneligibleMessageBanner.kt:26)");
            }
            C21575f.m63405d(C69811z0.m217926a(interfaceC3048aMo12172C, 0), C76975c.m241308e(975936065, true, new a(data, function1, modifier, enumC79141d), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final EnumC79141d enumC79141d2 = enumC79141d;
        final Function1<? super UiLinkAction, Unit> function12 = function1;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: yu1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86120h.m270387e(modifier2, data, enumC79141d2, function12, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m270386d(UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m270387e(Modifier modifier, UiBanner uiBanner, EnumC79141d enumC79141d, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270385c(modifier, uiBanner, enumC79141d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
