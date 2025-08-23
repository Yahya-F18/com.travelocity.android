package uv1;

import android.content.res.Resources;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.C9064R;
import gb3.C29275d;
import kotlin.C53447i;
import kotlin.C53451i3;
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
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74591w;
import wv1.C80967a;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: ErrorScreenExistingMemberShortJourney.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062\u0006\u0010\t\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a_\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aZ\u0010\u0013\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onButtonClick", "onCloseClick", "Lkotlin/Function1;", "", "urlHandler", "localizedAmount", "h", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "onPrimaryButtonClick", "onTertiaryButtonClick", "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", "buttonContent", "e", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "customer_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uv1.n0 */
/* loaded from: classes18.dex */
public final class C76589n0 {

    /* compiled from: ErrorScreenExistingMemberShortJourney.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv1.n0$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f310677d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f310678e;

        public a(Modifier modifier, Function0<Unit> function0) {
            this.f310677d = modifier;
            this.f310678e = function0;
        }

        /* renamed from: a */
        public final void m239948a(InterfaceC2039q BaseErrorScreenExistingMemeberShortJourney, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(BaseErrorScreenExistingMemeberShortJourney, "$this$BaseErrorScreenExistingMemeberShortJourney");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1509962987, i14, -1, "com.eg.shareduicomponents.customer.notifications.ErrorScreenExistingMemberShortJourney.<anonymous> (ErrorScreenExistingMemberShortJourney.kt:47)");
            }
            String strM223057b = C71330i.m223057b(C9064R.string.error_screen_existing_member_button_label, interfaceC3048a, 0);
            EGDSButtonKt.m45619h(new AbstractC82441k.Primary(EnumC82438h.f340254h), this.f310678e, C3519q2.m15206a(C2043r1.m7573h(this.f310677d, 0.0f, 1, null), "shortJourneyContinueButton"), null, strM223057b, null, false, false, false, null, strM223057b, interfaceC3048a, 6, 0, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m239948a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ErrorScreenExistingMemberShortJourney.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uv1.n0$b */
    public static final class b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f310679d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f310680e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f310681f;

        public b(Modifier modifier, Function0<Unit> function0, Function0<Unit> function02) {
            this.f310679d = modifier;
            this.f310680e = function0;
            this.f310681f = function02;
        }

        /* renamed from: a */
        public final void m239949a(InterfaceC2039q BaseErrorScreenExistingMemeberShortJourney, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(BaseErrorScreenExistingMemeberShortJourney, "$this$BaseErrorScreenExistingMemeberShortJourney");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-769317639, i14, -1, "com.eg.shareduicomponents.customer.notifications.ErrorTripInviteScreenExistingMemberShortJourney.<anonymous> (ErrorScreenExistingMemberShortJourney.kt:75)");
            }
            String strM223057b = C71330i.m223057b(C9064R.string.error_screen_existing_member_join_trip_button_label, interfaceC3048a, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(this.f310679d, 0.0f, 1, null), "shortJourneyContinueButton");
            EnumC82438h enumC82438h = EnumC82438h.f340254h;
            EGDSButtonKt.m45619h(new AbstractC82441k.Primary(enumC82438h), this.f310680e, modifierM15206a, null, strM223057b, null, false, false, false, null, strM223057b, interfaceC3048a, 6, 0, 1000);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            String strM223057b2 = C71330i.m223057b(C9064R.string.error_screen_existing_member_button_label, interfaceC3048a, 0);
            EGDSButtonKt.m45619h(new AbstractC82441k.Tertiary(enumC82438h, null, 2, null), this.f310681f, C3519q2.m15206a(C2043r1.m7573h(this.f310679d, 0.0f, 1, null), "shortJourneyTertiaryButton"), null, strM223057b2, null, false, false, false, null, strM223057b2, interfaceC3048a, 6, 0, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m239949a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m239941e(final String str, final Modifier modifier, final Function0<Unit> function0, final Function1<? super String, Unit> function1, final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1118599549);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i16 = i15;
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1118599549, i16, -1, "com.eg.shareduicomponents.customer.notifications.BaseErrorScreenExistingMemeberShortJourney (ErrorScreenExistingMemberShortJourney.kt:110)");
            }
            String strM223057b = C71330i.m223057b(C9064R.string.error_screen_existing_member_title, interfaceC3048aMo12172C, 0);
            String strM223057b2 = C71330i.m223057b(C9064R.string.error_screen_existing_member_body, interfaceC3048aMo12172C, 0);
            String strM223058c = C71330i.m223058c(C9064R.string.error_screen_existing_member_body_line_2, new Object[]{str}, interfaceC3048aMo12172C, 0);
            String strM223057b3 = C71330i.m223057b(C9064R.string.error_screen_existing_member_body_line_3, interfaceC3048aMo12172C, 0);
            String strM223057b4 = C71330i.m223057b(C9064R.string.error_screen_existing_member_tnc, interfaceC3048aMo12172C, 0);
            new C80967a().m256135a(((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking());
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(ScrollKt.m6667f(C1998d1.m7352o(modifier, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), 0.0f, 10, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null), "shortJourneyExistingMemberErrorPage");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C29275d.m87111b(new EGDSToolBarAttributes(EnumC54975x.f217499h, new EGDSToolBarNavigationItem(EnumC54971t.f217476f, null, false, null, function0, 14, null), null, null, 12, null), C3519q2.m15206a(modifier, "shortJourneyToolbar"), null, interfaceC3048aMo12172C, 0, 4);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48152F5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 7, null), "shortJourneyTitle");
            EnumC52076d enumC52076d = EnumC52076d.f208150g;
            C18465v0.m46468a(strM223057b, new AbstractC52073a.f(enumC52076d, null, 0, null, 14, null), modifierM15206a2, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            Modifier modifierM15206a3 = C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 7, null), "shortJourneyBody");
            EnumC52076d enumC52076d2 = EnumC52076d.f208148e;
            AbstractC52073a.c cVar = new AbstractC52073a.c(enumC52076d2, null, 0, null, 14, null);
            int i18 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(strM223057b2, cVar, modifierM15206a3, 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 56);
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            C18465v0.m46468a(strM223058c, new AbstractC52073a.c(enumC52076d2, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 7, null), "shortJourneyBody_2"), 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 56);
            C18465v0.m46468a(strM223057b3, new AbstractC52073a.c(enumC52076d, null, 0, null, 14, null), C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 7, null), "shortJourneyBody_3"), 0, 0, null, interfaceC3048aMo12172C, i18 << 3, 56);
            AbstractC72106j.c cVar2 = new AbstractC72106j.c(strM223057b4, EnumC72105i.f289076g, false, false, 0.0f, 0, strM223057b4, 60, null);
            Modifier modifierM15206a4 = C3519q2.m15206a(C1998d1.m7352o(modifier, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i17), 7, null), "shortJourneyLegalTextLink");
            interfaceC3048aMo12172C.mo12271u(2109175176);
            boolean z14 = (i16 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uv1.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76589n0.m239942f(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar2, modifierM15206a4, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48152F5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            function3.invoke(c2044s, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 9) & 112) | 6));
            C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48152F5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76589n0.m239943g(str, modifier, function0, function1, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m239942f(Function1 function1) {
        function1.invoke("https://www.expedia.com/lp/referral-terms");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m239943g(String str, Modifier modifier, Function0 function0, Function1 function1, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m239941e(str, modifier, function0, function1, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m239944h(Modifier modifier, @NotNull final Function0<Unit> onButtonClick, @NotNull Function0<Unit> onCloseClick, @NotNull Function1<? super String, Unit> urlHandler, @NotNull String localizedAmount, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final String str;
        final Function0<Unit> function0;
        final Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Intrinsics.checkNotNullParameter(urlHandler, "urlHandler");
        Intrinsics.checkNotNullParameter(localizedAmount, "localizedAmount");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1280405793);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCloseClick) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(urlHandler) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(localizedAmount) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = localizedAmount;
            function1 = urlHandler;
            function0 = onCloseClick;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1280405793, i16, -1, "com.eg.shareduicomponents.customer.notifications.ErrorScreenExistingMemberShortJourney (ErrorScreenExistingMemberShortJourney.kt:40)");
            }
            m239941e(localizedAmount, modifier2, onCloseClick, urlHandler, C76975c.m241308e(-1509962987, true, new a(modifier2, onButtonClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 12) & 14) | 24576 | ((i16 << 3) & 112) | (i16 & 896) | (i16 & 7168));
            str = localizedAmount;
            function0 = onCloseClick;
            function1 = urlHandler;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier3 = modifier;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.j0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76589n0.m239945i(modifier3, onButtonClick, function0, function1, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m239945i(Modifier modifier, Function0 function0, Function0 function02, Function1 function1, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239944h(modifier, function0, function02, function1, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m239946j(Modifier modifier, @NotNull final String localizedAmount, @NotNull final Function1<? super String, Unit> urlHandler, @NotNull final Function0<Unit> onPrimaryButtonClick, @NotNull final Function0<Unit> onTertiaryButtonClick, @NotNull final Function0<Unit> onCloseClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(localizedAmount, "localizedAmount");
        Intrinsics.checkNotNullParameter(urlHandler, "urlHandler");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClick, "onPrimaryButtonClick");
        Intrinsics.checkNotNullParameter(onTertiaryButtonClick, "onTertiaryButtonClick");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1333387325);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(localizedAmount) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(urlHandler) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryButtonClick) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onTertiaryButtonClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onCloseClick) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1333387325, i16, -1, "com.eg.shareduicomponents.customer.notifications.ErrorTripInviteScreenExistingMemberShortJourney (ErrorScreenExistingMemberShortJourney.kt:68)");
            }
            int i18 = i16 << 3;
            m239941e(localizedAmount, modifier3, onCloseClick, urlHandler, C76975c.m241308e(-769317639, true, new b(modifier3, onPrimaryButtonClick, onTertiaryButtonClick), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 24576 | (i18 & 112) | ((i16 >> 9) & 896) | (i18 & 7168));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76589n0.m239947k(modifier2, localizedAmount, urlHandler, onPrimaryButtonClick, onTertiaryButtonClick, onCloseClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m239947k(Modifier modifier, String str, Function1 function1, Function0 function0, Function0 function02, Function0 function03, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239946j(modifier, str, function1, function0, function02, function03, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
