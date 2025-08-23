package ah2;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import b22.AbstractC5880b;
import b22.C5886h;
import b22.InterfaceC5881c;
import ch2.C8199a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21638a;
import dd3.EnumC21639b;
import dd3.EnumC21643f;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.PropertySearchCriteriaInput;
import mo.RandomAccessOneQuery;
import p396l2.C42759h;
import uz2.AbstractC76863d;

/* compiled from: SpaSpotlight.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aE\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u0010\u001a\u00020\t2\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/w23;", "searchCriteria", "", "propertyId", "Lah1/d;", "choreographyConfig", "Lkotlin/Function0;", "", "onError", "h", "(Landroidx/compose/ui/Modifier;Lmd0/w23;Ljava/lang/String;Lah1/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Luz2/d;", "Lmo/a$b;", "result", PhoneLaunchActivity.TAG, "(Luz2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "l", "(Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ah2.r3 */
/* loaded from: classes19.dex */
public final class C0968r3 {

    /* compiled from: SpaSpotlight.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"ah2/r3$a", "Lb22/c;", "Lb22/b;", "action", "", "onAction", "(Lb22/b;)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.r3$a */
    public static final class a implements InterfaceC5881c {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC53449i1<AbstractC5880b> f4798a;

        public a(InterfaceC53449i1<AbstractC5880b> interfaceC53449i1) {
            this.f4798a = interfaceC53449i1;
        }

        @Override // b22.InterfaceC5881c
        public void onAction(AbstractC5880b action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.f4798a.setValue(action);
        }
    }

    /* compiled from: SpaSpotlight.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.r3$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, InterfaceC5625s0<? extends AbstractC76863d<? extends RandomAccessOneQuery.Data>>> {

        /* renamed from: d */
        public final /* synthetic */ PropertySearchCriteriaInput f4799d;

        /* renamed from: e */
        public final /* synthetic */ String f4800e;

        public b(PropertySearchCriteriaInput propertySearchCriteriaInput, String str) {
            this.f4799d = propertySearchCriteriaInput;
            this.f4800e = str;
        }

        /* renamed from: a */
        public final InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> m3017a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1393534567);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1393534567, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.SpaSpotlight.<anonymous> (SpaSpotlight.kt:45)");
            }
            InterfaceC5625s0<AbstractC76863d<RandomAccessOneQuery.Data>> interfaceC5625s0M26543g = C5886h.m26543g("standout_stays_spa", null, C8199a.m33559a(this.f4799d, this.f4800e), null, false, null, null, interfaceC3048a, 6, 122);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return interfaceC5625s0M26543g;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ InterfaceC5625s0<? extends AbstractC76863d<? extends RandomAccessOneQuery.Data>> invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m3017a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: SpaSpotlight.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ah2.r3$c */
    public static final class c implements Function3<AbstractC76863d<? extends RandomAccessOneQuery.Data>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f4801d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f4802e;

        public c(Function0<Unit> function0, Modifier modifier) {
            this.f4801d = function0;
            this.f4802e = modifier;
        }

        /* renamed from: a */
        public final void m3018a(AbstractC76863d<RandomAccessOneQuery.Data> result, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(result, "result");
            if ((i14 & 6) == 0) {
                i14 |= (i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(218224491, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.SpaSpotlight.<anonymous> (SpaSpotlight.kt:52)");
            }
            C0968r3.m3008f(result, this.f4801d, this.f4802e, interfaceC3048a, (i14 & 14) | AbstractC76863d.f311893d);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC76863d<? extends RandomAccessOneQuery.Data> abstractC76863d, InterfaceC3048a interfaceC3048a, Integer num) {
            m3018a(abstractC76863d, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m3008f(final AbstractC76863d<RandomAccessOneQuery.Data> abstractC76863d, final Function0<Unit> function0, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(255577375);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(255577375, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.LoadRandomAccessData (SpaSpotlight.kt:62)");
            }
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(1449009562);
                interfaceC3048aMo12172C.mo12262r();
                function0.invoke();
            } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(1449075561);
                m3014l(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1449175071);
                interfaceC3048aMo12172C.mo12271u(185296420);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = C53513x2.m167685f(null, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C5886h.m26540d(C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "SUCCESS_STATE"), null, (AbstractC76863d.Success) abstractC76863d, new a((InterfaceC53449i1) objMo12199O), interfaceC3048aMo12172C, AbstractC76863d.Success.f311906j << 6, 2);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1449775324);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.p3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0968r3.m3009g(abstractC76863d, function0, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m3009g(AbstractC76863d abstractC76863d, Function0 function0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m3008f(abstractC76863d, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013b  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3010h(androidx.compose.p019ui.Modifier r18, final md0.PropertySearchCriteriaInput r19, @org.jetbrains.annotations.NotNull final java.lang.String r20, ah1.ChoreographyConfig r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ah2.C0968r3.m3010h(androidx.compose.ui.Modifier, md0.w23, java.lang.String, ah1.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m3011i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m3012j(Modifier modifier, PropertySearchCriteriaInput propertySearchCriteriaInput, String str, ChoreographyConfig choreographyConfig, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3010h(modifier, propertySearchCriteriaInput, str, choreographyConfig, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m3013k(Modifier modifier, PropertySearchCriteriaInput propertySearchCriteriaInput, String str, ChoreographyConfig choreographyConfig, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m3010h(modifier, propertySearchCriteriaInput, str, choreographyConfig, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m3014l(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1210574175);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1210574175, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertysummary.SpaSpotlightLoadingState (SpaSpotlight.kt:97)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "LOADING_STATE");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i15)), 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7350m = C1998d1.m7350m(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i15), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i15)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
            Function0<InterfaceC3377c> function0M14357a2 = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = aVar.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, aVar.m14362f());
            C18449p0.m46231a(EnumC21643f.f74846d, null, null, interfaceC3048aMo12172C, 6, 6);
            C18449p0.m46231a(EnumC21643f.f74848f, EnumC21639b.f74831e, new AbstractC21638a.SizeValue(C42759h.m134762p(256), C42759h.m134762p(192), null), interfaceC3048aMo12172C, (AbstractC21638a.SizeValue.f74827c << 6) | 54, 0);
            C18449p0.m46231a(EnumC21643f.f74847e, null, null, interfaceC3048aMo12172C, 6, 6);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ah2.q3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0968r3.m3015m(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m3015m(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m3014l(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
