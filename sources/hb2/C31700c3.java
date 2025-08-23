package hb2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsGraphicText;
import ge.EgdsPlainText;
import java.util.Iterator;
import java.util.List;
import kb2.TripsSlimCardVM;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p307i2.C33529t;
import p415lq.UIGraphicFragment;
import p607t1.C71327f;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62928j;
import qq1.C62942w;
import qr1.C62959d;
import qr1.C62963h;
import s30.TripsSlimCard;
import s72.EnumC68025a;
import za2.ClientSideImpressionAnalytics;

/* compiled from: TripsSlimCard.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a¼\u0001\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\n2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0018\u00010\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a<\u0010\u001a\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00112!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001ah\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\t\u001a\u00020\b2\u0016\b\u0002\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000f\u0018\u00010\n2#\b\u0002\u0010\u001e\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\nH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0019\u0010!\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b!\u0010\"\u001aI\u0010#\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b#\u0010$\u001a\u000f\u0010%\u001a\u00020\u000fH\u0003¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "primary", "", "secondaries", "Ls30/qm$i;", "slimCardSubTexts", "Ls72/a;", "slimCardType", "Lkotlin/Function1;", "Lhb2/a;", "Lkotlin/ParameterName;", "name", "type", "", "onActionClick", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "deleteIcon", "contentDescriptionText", "Lza2/c;", "impressionAnalytics", "impressionAnalyticsEvent", "x", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ls72/a;Lkotlin/jvm/functions/Function1;Lqr1/d;Lqr1/d;Ljava/lang/String;Lza2/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "p", "(Lqr1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lkb2/a2;", "viewModel", "onClick", "u", "(Lkb2/a2;Landroidx/compose/ui/Modifier;Ls72/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "s", "(Lqr1/d;Landroidx/compose/runtime/a;I)V", "n", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ls72/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "l", "(Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hb2.c3 */
/* loaded from: classes19.dex */
public final class C31700c3 {

    /* compiled from: TripsSlimCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hb2.c3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C62959d f119177d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC31686a, Unit> f119178e;

        /* renamed from: f */
        public final /* synthetic */ C62959d f119179f;

        /* renamed from: g */
        public final /* synthetic */ String f119180g;

        /* renamed from: h */
        public final /* synthetic */ List<String> f119181h;

        /* renamed from: i */
        public final /* synthetic */ List<TripsSlimCard.SlimCardSubText> f119182i;

        /* renamed from: j */
        public final /* synthetic */ EnumC68025a f119183j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C62959d c62959d, Function1<? super EnumC31686a, Unit> function1, C62959d c62959d2, String str, List<String> list, List<TripsSlimCard.SlimCardSubText> list2, EnumC68025a enumC68025a) {
            this.f119177d = c62959d;
            this.f119178e = function1;
            this.f119179f = c62959d2;
            this.f119180g = str;
            this.f119181h = list;
            this.f119182i = list2;
            this.f119183j = enumC68025a;
        }

        /* renamed from: a */
        public final void m94124a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(992358620, i14, -1, "com.eg.shareduicomponents.legacy.trips.composables.TripsSlimCardDetails.<anonymous> (TripsSlimCard.kt:68)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7348k(companion, C18518c.f60317a.m48163H0(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12809l = companion2.m12809l();
            C62959d c62959d = this.f119177d;
            Function1<EnumC31686a, Unit> function1 = this.f119178e;
            C62959d c62959d2 = this.f119179f;
            String str = this.f119180g;
            List<String> list = this.f119181h;
            List<TripsSlimCard.SlimCardSubText> list2 = this.f119182i;
            EnumC68025a enumC68025a = this.f119183j;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12809l, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7573h2 = C2043r1.m7573h(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7573h2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            int i15 = C62959d.f251130g;
            C31700c3.m94116s(c62959d2, interfaceC3048a, i15);
            C31700c3.m94111n(str, list, list2, enumC68025a, InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048a, 0);
            interfaceC3048a.mo12271u(122897962);
            if (enumC68025a == EnumC68025a.f272056e) {
                C31700c3.m94109l(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            C31700c3.m94113p(c62959d, function1, interfaceC3048a, i15);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m94124a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsSlimCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hb2.c3$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f119184a;

        static {
            int[] iArr = new int[EnumC68025a.values().length];
            try {
                iArr[EnumC68025a.f272056e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68025a.f272055d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f119184a = iArr;
        }
    }

    /* renamed from: A */
    public static final Unit m94092A(Function1 function1) {
        function1.invoke(EnumC31686a.f119148d);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m94093B(Modifier modifier, String str, List list, List list2, EnumC68025a enumC68025a, Function1 function1, C62959d c62959d, C62959d c62959d2, String str2, ClientSideImpressionAnalytics clientSideImpressionAnalytics, Function1 function12, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m94121x(modifier, str, list, list2, enumC68025a, function1, c62959d, c62959d2, str2, clientSideImpressionAnalytics, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m94109l(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-499989189);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-499989189, i14, -1, "com.eg.shareduicomponents.legacy.trips.composables.ChevronRight (TripsSlimCard.kt:267)");
            }
            C62963h.m195963d(C3519q2.m15206a(Modifier.INSTANCE, "slimCardChevron"), new C62959d("icon__chevron_right", "", uh1.MEDIUM, null, null, null, 56, null), null, null, null, null, interfaceC3048aMo12172C, (C62959d.f251130g << 3) | 6, 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.y2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31700c3.m94110m(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m94110m(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94109l(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m94111n(final String str, final List<String> list, final List<TripsSlimCard.SlimCardSubText> list2, final EnumC68025a enumC68025a, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        EnumC68025a enumC68025a2;
        Modifier modifierM7576k;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1810736608);
        int i16 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            enumC68025a2 = enumC68025a;
            i16 |= interfaceC3048aMo12172C.mo12268t(enumC68025a2) ? 2048 : 1024;
        } else {
            enumC68025a2 = enumC68025a;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1810736608, i16, -1, "com.eg.shareduicomponents.legacy.trips.composables.Content (TripsSlimCard.kt:172)");
            }
            String str2 = str == null ? "" : str;
            C2008g c2008g = C2008g.f10113a;
            C2008g.f fVarM7421b = c2008g.m7421b();
            int[] iArr = b.f119184a;
            int i17 = iArr[enumC68025a2.ordinal()];
            if (i17 == 1) {
                interfaceC3048aMo12172C.mo12271u(1432942278);
                modifierM7576k = C2043r1.m7576k(modifier, C71327f.m223050a(C18515R.dimen.sizing__9x, interfaceC3048aMo12172C, 0), 0.0f, 2, null);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i17 != 2) {
                    interfaceC3048aMo12172C.mo12271u(1432939907);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1432946159);
                modifierM7576k = C2043r1.m7576k(modifier, C71327f.m223050a(C18515R.dimen.sizing__twenty_four, interfaceC3048aMo12172C, 0), 0.0f, 2, null);
                interfaceC3048aMo12172C.mo12262r();
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifierM7576k, "slimCardContent");
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7421b, companion.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i18 = iArr[enumC68025a2.ordinal()];
            if (i18 == 1) {
                String str3 = str2;
                i15 = 0;
                interfaceC3048aMo12172C.mo12271u(723390124);
                C18465v0.m46468a(str3, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "slimCardPrimary"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
            } else {
                if (i18 != 2) {
                    interfaceC3048aMo12172C.mo12271u(723388288);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(723399159);
                String str4 = str2;
                i15 = 0;
                C18465v0.m46468a(str4, new AbstractC52073a.d(EnumC52076d.f208150g, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "slimCardPrimaryWithOverFlowMaxLines"), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 28032, 32);
                interfaceC3048aMo12172C.mo12262r();
                Unit unit2 = Unit.f159932a;
            }
            Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "slimCardColumn"), 0.0f, C71327f.m223050a(C18515R.dimen.sizing__1x, interfaceC3048aMo12172C, i15), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion.m12808k(), interfaceC3048aMo12172C, i15);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, i15);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a2 = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion2.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion2.m14362f());
            List<String> list3 = list;
            if (list3 == null || list3.isEmpty()) {
                List<TripsSlimCard.SlimCardSubText> list4 = list2;
                if (list4 == null || list4.isEmpty()) {
                    interfaceC3048aMo12172C.mo12271u(1389430360);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(1386911579);
                    for (TripsSlimCard.SlimCardSubText slimCardSubText : list2) {
                        EgdsPlainText egdsPlainText = slimCardSubText.getTripsText().getEgdsPlainText();
                        EgdsGraphicText egdsGraphicText = slimCardSubText.getTripsText().getEgdsGraphicText();
                        if (egdsPlainText != null) {
                            interfaceC3048aMo12172C.mo12271u(1267546049);
                            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                            C62942w.m195928b(new EgdsPlainText(egdsPlainText.getText(), null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C18515R.dimen.sizing__1x, interfaceC3048aMo12172C, i15), 0.0f, C71327f.m223050a(C18515R.dimen.sizing__1x, interfaceC3048aMo12172C, i15), 5, null), "slimCardSubTextsPlainText"), 1, C33529t.INSTANCE.m99604b(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), interfaceC3048a2, (AbstractC52073a.c.f208127f << 12) | 3456, 0);
                            interfaceC3048aMo12172C = interfaceC3048a2;
                            interfaceC3048aMo12172C.mo12262r();
                        } else if (egdsGraphicText != null) {
                            interfaceC3048aMo12172C.mo12271u(1268431378);
                            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                            C62928j.m195884k(C3519q2.m15206a(Modifier.INSTANCE, "slimCardSubTextsGraphicText"), 0.0f, new EgdsGraphicText(egdsGraphicText.getText(), new EgdsGraphicText.Graphic("", new UIGraphicFragment("", null, new UIGraphicFragment.OnIllustration("Airline logo", "", "https://images.trvl-media.com/media/content/expus/graphics/static_content/fusion/v0.1b/images/airlines/s/DL_sq.jpg"), null)), null), null, null, interfaceC3048a3, 6, 26);
                            interfaceC3048aMo12172C = interfaceC3048a3;
                            interfaceC3048aMo12172C.mo12262r();
                        } else {
                            interfaceC3048aMo12172C.mo12271u(1269843769);
                            interfaceC3048aMo12172C.mo12262r();
                        }
                    }
                    interfaceC3048aMo12172C.mo12262r();
                }
            } else {
                interfaceC3048aMo12172C.mo12271u(1386469519);
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), C3519q2.m15206a(Modifier.INSTANCE, "slimCardSecondaries"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.s2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31700c3.m94112o(str, list, list2, enumC68025a, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m94112o(String str, List list, List list2, EnumC68025a enumC68025a, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94111n(str, list, list2, enumC68025a, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m94113p(final C62959d c62959d, final Function1<? super EnumC31686a, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-131953688);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c62959d) : interfaceC3048aMo12172C.mo12203Q(c62959d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-131953688, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.DeleteIcon (TripsSlimCard.kt:111)");
            }
            if (c62959d != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
                interfaceC3048aMo12172C.mo12271u(587359529);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hb2.a3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C31700c3.m94114q(function1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62963h.m195963d(C3519q2.m15206a(C2258n.m8471d(companion, false, null, c77024iM241438h, (Function0) objMo12199O, 3, null), "slimCardDeleteIcon"), c62959d, null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.b3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31700c3.m94115r(c62959d, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m94114q(Function1 function1) {
        function1.invoke(EnumC31686a.f119149e);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m94115r(C62959d c62959d, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94113p(c62959d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m94116s(final C62959d c62959d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(909652102);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c62959d) : interfaceC3048aMo12172C.mo12203Q(c62959d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(909652102, i15, -1, "com.eg.shareduicomponents.legacy.trips.composables.Icon (TripsSlimCard.kt:148)");
            }
            if (c62959d != null) {
                C62963h.m195963d(C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7557A(Modifier.INSTANCE, C71327f.m223050a(C18515R.dimen.sizing__12x, interfaceC3048aMo12172C, 0)), 0.0f, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048aMo12172C, 0), 0.0f, 11, null), "slimCardIcon"), c62959d, null, null, null, null, interfaceC3048aMo12172C, C62959d.f251130g << 3, 60);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hb2.z2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C31700c3.m94117t(c62959d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m94117t(C62959d c62959d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m94116s(c62959d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94118u(@org.jetbrains.annotations.NotNull final kb2.TripsSlimCardVM r22, androidx.compose.p019ui.Modifier r23, s72.EnumC68025a r24, kotlin.jvm.functions.Function1<? super za2.ClientSideImpressionAnalytics, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super hb2.EnumC31686a, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31700c3.m94118u(kb2.a2, androidx.compose.ui.Modifier, s72.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m94119v(EnumC31686a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m94120w(TripsSlimCardVM tripsSlimCardVM, Modifier modifier, EnumC68025a enumC68025a, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m94118u(tripsSlimCardVM, modifier, enumC68025a, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:191:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3 A[PHI: r20
  0x00c3: PHI (r20v20 int) = (r20v0 int), (r20v6 int), (r20v7 int) binds: [B:67:0x00c1, B:77:0x00de, B:76:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7 A[PHI: r20
  0x00e7: PHI (r20v19 int) = (r20v9 int), (r20v15 int), (r20v16 int) binds: [B:79:0x00e5, B:89:0x0102, B:88:0x00ff] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0114  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m94121x(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r34, java.lang.String r35, java.util.List<java.lang.String> r36, java.util.List<s30.TripsSlimCard.SlimCardSubText> r37, @org.jetbrains.annotations.NotNull final s72.EnumC68025a r38, kotlin.jvm.functions.Function1<? super hb2.EnumC31686a, kotlin.Unit> r39, qr1.C62959d r40, qr1.C62959d r41, java.lang.String r42, za2.ClientSideImpressionAnalytics r43, kotlin.jvm.functions.Function1<? super za2.ClientSideImpressionAnalytics, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 756
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hb2.C31700c3.m94121x(androidx.compose.ui.Modifier, java.lang.String, java.util.List, java.util.List, s72.a, kotlin.jvm.functions.Function1, qr1.d, qr1.d, java.lang.String, za2.c, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m94122y(EnumC31686a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m94123z(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        if (str == null) {
            str = "";
        }
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }
}
