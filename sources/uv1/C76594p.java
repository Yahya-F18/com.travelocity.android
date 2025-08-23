package uv1;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import io.ably.lib.transport.Defaults;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p699wb.ClaimIncentivesQuery;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import re.ClaimIncentivesLink;
import rz2.C66903q;
import sb3.AbstractC68185j;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: ClaimIncentivesScreen.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u001a_\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001aA\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\nH\u0003¢\u0006\u0004\b\u001a\u0010\u0018\u001a\u0017\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u001bH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001aE\u0010\"\u001a\u00020\u0007*\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b\"\u0010#\u001a=\u0010%\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\n2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b%\u0010&\u001aQ\u0010+\u001a\u00020\u0007*\u00020'2\u0006\u0010(\u001a\u00020\n2\b\u0010)\u001a\u0004\u0018\u00010\n2\u0006\u0010*\u001a\u00020\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020\u0007H\u0007¢\u0006\u0004\b-\u0010.¨\u0006/"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lwb/g$c;", "state", "Lkotlin/Function0;", "", "onButtonClick", "Lkotlin/Function1;", "", "urlHandler", "errorHandler", "q", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "result", "t", "(Lwb/g$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "x", "(Lwb/g$c;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "D", "(Lwb/g$c;Landroidx/compose/runtime/a;I)V", "title", "B", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "subTitle", "z", "Lke/c2;", "backgroundImage", Defaults.ABLY_VERSION_PARAM, "(Lke/c2;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/k;", "Ltz2/v;", "tracking", "o", "(Landroidx/compose/foundation/layout/k;Lwb/g$c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", PillElement.JSON_PROPERTY_LABEL, "F", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lwb/g$c;Ltz2/v;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/q;", TextNodeElement.JSON_PROPERTY_TEXT, "url", "contentDescription", "I", "(Landroidx/compose/foundation/layout/q;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lwb/g$c;Ltz2/v;Landroidx/compose/runtime/a;I)V", "N", "(Landroidx/compose/runtime/a;I)V", "customer_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uv1.p */
/* loaded from: classes18.dex */
public final class C76594p {

    /* compiled from: ClaimIncentivesScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uv1.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f310688d;

        /* renamed from: e */
        public final /* synthetic */ ClaimIncentivesQuery.Data f310689e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f310690f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f310691g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f310692h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, ClaimIncentivesQuery.Data data, Function0<Unit> function0, Function1<? super String, Unit> function1, InterfaceC74590v interfaceC74590v) {
            this.f310688d = modifier;
            this.f310689e = data;
            this.f310690f = function0;
            this.f310691g = function1;
            this.f310692h = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m239991a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1616650857, i14, -1, "com.eg.shareduicomponents.customer.notifications.IncentivesScreen.<anonymous> (ClaimIncentivesScreen.kt:101)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(this.f310688d, 0.0f, 1, null), C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), null, 2, null);
            ClaimIncentivesQuery.Data data = this.f310689e;
            Function0<Unit> function0 = this.f310690f;
            Function1<String, Unit> function1 = this.f310691g;
            InterfaceC74590v interfaceC74590v = this.f310692h;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C76594p.m239953D(data, interfaceC3048a, 0);
            C76594p.m239979o(c2024l, data, function0, function1, interfaceC74590v, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m239991a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m239950A(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239990z(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m239951B(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-305656261);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-305656261, i15, -1, "com.eg.shareduicomponents.customer.notifications.IncentivesTitle (ClaimIncentivesScreen.kt:127)");
            }
            EGDSTypographyAttributes eGDSTypographyAttributes = new EGDSTypographyAttributes(str, null, false, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0, 46, null);
            str2 = str;
            AbstractC52077e.f fVar = AbstractC52077e.f.f208203b;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion, c18518c.m48152F5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), 0.0f, 1, null), "IncentivesTitle"), eGDSTypographyAttributes, fVar, interfaceC3048a2, (AbstractC52077e.f.f208212k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239952C(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m239952C(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239951B(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m239953D(final ClaimIncentivesQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1742046024);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1742046024, i15, -1, "com.eg.shareduicomponents.customer.notifications.MainSection (ClaimIncentivesScreen.kt:112)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7546b = InterfaceC2039q.m7546b(c2044s, companion, 0.54f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7546b);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            Image imageM239828a = C76536a.m239828a(data);
            interfaceC3048aMo12172C.mo12271u(-2146517707);
            if (imageM239828a != null) {
                m239986v(imageM239828a, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7546b2 = InterfaceC2039q.m7546b(c2044s, companion, 0.46f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7546b2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            String strM239839l = C76536a.m239839l(data);
            interfaceC3048aMo12172C.mo12271u(-2146513745);
            if (strM239839l != null) {
                m239951B(strM239839l, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            String strM239838k = C76536a.m239838k(data);
            interfaceC3048aMo12172C.mo12271u(-2146511886);
            if (strM239838k != null) {
                m239990z(strM239838k, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239954E(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m239954E(ClaimIncentivesQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239953D(data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m239955F(final Modifier modifier, final String str, final Function0<Unit> function0, final ClaimIncentivesQuery.Data data, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(810808957);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(810808957, i15, -1, "com.eg.shareduicomponents.customer.notifications.SignInButton (ClaimIncentivesScreen.kt:219)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "IncentivesSignInButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, str, false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(2020341011);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uv1.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76594p.m239956G(data, interfaceC74590v, function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239957H(modifier, str, function0, data, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m239956G(ClaimIncentivesQuery.Data data, InterfaceC74590v interfaceC74590v, Function0 function0) {
        vr0 eventType;
        ClientSideAnalytics clientSideAnalyticsM239831d = C76536a.m239831d(data);
        String strValueOf = String.valueOf(clientSideAnalyticsM239831d != null ? clientSideAnalyticsM239831d.getReferrerId() : null);
        ClientSideAnalytics clientSideAnalyticsM239831d2 = C76536a.m239831d(data);
        String strName = (clientSideAnalyticsM239831d2 == null || (eventType = clientSideAnalyticsM239831d2.getEventType()) == null) ? null : eventType.name();
        ClientSideAnalytics clientSideAnalyticsM239831d3 = C76536a.m239831d(data);
        InterfaceC74590v.a.m234672f(interfaceC74590v, strValueOf, clientSideAnalyticsM239831d3 != null ? clientSideAnalyticsM239831d3.getLinkName() : null, strName, null, 8, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m239957H(Modifier modifier, String str, Function0 function0, ClaimIncentivesQuery.Data data, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239955F(modifier, str, function0, data, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m239958I(final InterfaceC2039q interfaceC2039q, final String str, final String str2, final String str3, final Function1<? super String, Unit> function1, final ClaimIncentivesQuery.Data data, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str4;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1020713216);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2039q) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            str4 = str3;
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 2048 : 1024;
        } else {
            str4 = str3;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1020713216, i15, -1, "com.eg.shareduicomponents.customer.notifications.TermsNConditionsLink (ClaimIncentivesScreen.kt:247)");
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(str, EnumC72105i.f289077h, false, false, 0.0f, 0, str4, 60, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(interfaceC2039q.mo7548c(C1998d1.m7352o(companion, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 5, null), InterfaceC3070c.INSTANCE.m12804g()), "IncentivesLink");
            interfaceC3048aMo12172C.mo12271u(-732497323);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 896) == 256) | ((i15 & 57344) == 16384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: uv1.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C76594p.m239959J(data, interfaceC74590v, str2, function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239960K(interfaceC2039q, str, str2, str3, function1, data, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m239959J(ClaimIncentivesQuery.Data data, InterfaceC74590v interfaceC74590v, String str, Function1 function1) {
        vr0 eventType;
        ClaimIncentivesLink.Analytics analyticsM239830c = C76536a.m239830c(data);
        String strValueOf = String.valueOf(analyticsM239830c != null ? analyticsM239830c.getReferrerId() : null);
        ClaimIncentivesLink.Analytics analyticsM239830c2 = C76536a.m239830c(data);
        String strName = (analyticsM239830c2 == null || (eventType = analyticsM239830c2.getEventType()) == null) ? null : eventType.name();
        ClaimIncentivesLink.Analytics analyticsM239830c3 = C76536a.m239830c(data);
        InterfaceC74590v.a.m234672f(interfaceC74590v, strValueOf, analyticsM239830c3 != null ? analyticsM239830c3.getLinkName() : null, strName, null, 8, null);
        if (str != null) {
            function1.invoke(str);
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m239960K(InterfaceC2039q interfaceC2039q, String str, String str2, String str3, Function1 function1, ClaimIncentivesQuery.Data data, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239958I(interfaceC2039q, str, str2, str3, function1, data, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m239963N(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1681186162);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1681186162, i14, -1, "com.eg.shareduicomponents.customer.notifications.showLoadingIndicator (ClaimIncentivesScreen.kt:274)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(companion, 0.0f, 1, null), "IncentivesLoading");
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18422e0.m45866b(AbstractC68185j.c.f272777i, C2024l.f10204a.mo7508d(companion, companion2.m12802e()), null, interfaceC3048aMo12172C, AbstractC68185j.c.f272778j, 4);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239964O(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m239964O(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239963N(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m239979o(final InterfaceC2021k interfaceC2021k, final ClaimIncentivesQuery.Data data, final Function0<Unit> function0, final Function1<? super String, Unit> function1, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super String, Unit> function12;
        C18518c c18518c;
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-130590081);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2021k) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-130590081, i15, -1, "com.eg.shareduicomponents.customer.notifications.BottomSection (ClaimIncentivesScreen.kt:181)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierMo7508d = interfaceC2021k.mo7508d(companion, companion2.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7423d(), companion2.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            int i19 = i15 << 6;
            m239955F(C1998d1.m7350m(companion, c18518c2.m48152F5(interfaceC3048aMo12172C, i18), 0.0f, 2, null), C76536a.m239829b(data), function0, data, interfaceC74590v, interfaceC3048aMo12172C, (i19 & 7168) | (i15 & 896) | (i15 & 57344));
            interfaceC3048aMo12172C.mo12271u(179351243);
            if (C76536a.m239834g(data) != null) {
                int i24 = (i19 & 3670016) | ((i15 << 12) & 458752) | 6 | (57344 & (i15 << 3));
                i16 = i18;
                i17 = 0;
                c18518c = c18518c2;
                m239958I(c2044s, C76536a.m239836i(data), C76536a.m239837j(data), C76536a.m239835h(data), function12, data, interfaceC74590v, interfaceC3048aMo12172C, i24);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                c18518c = c18518c2;
                i16 = i18;
                i17 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48152F5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239980p(interfaceC2021k, data, function0, function1, interfaceC74590v, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m239980p(InterfaceC2021k interfaceC2021k, ClaimIncentivesQuery.Data data, Function0 function0, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239979o(interfaceC2021k, data, function0, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m239981q(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<ClaimIncentivesQuery.Data>> state, @NotNull final Function0<Unit> onButtonClick, @NotNull final Function1<? super String, Unit> urlHandler, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> function03;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        Intrinsics.checkNotNullParameter(urlHandler, "urlHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(484700779);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(urlHandler) ? 2048 : 1024;
        }
        int i18 = i15 & 16;
        if (i18 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function03 = function0;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            modifier2 = modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1527257572);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: uv1.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C76594p.m239982r();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function02 = (Function0) objMo12199O;
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(484700779, i16, -1, "com.eg.shareduicomponents.customer.notifications.ClaimIncentivesScreen (ClaimIncentivesScreen.kt:61)");
            }
            AbstractC76863d<ClaimIncentivesQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-1527255065);
                m239984t((ClaimIncentivesQuery.Data) ((AbstractC76863d.Success) value).mo240752a(), modifier2, onButtonClick, urlHandler, function02, interfaceC3048aMo12172C, ((i16 << 3) & 112) | (i16 & 896) | (i16 & 7168) | (i16 & 57344));
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-1527251632);
                m239963N(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-1527256965);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-100108657);
                interfaceC3048aMo12172C.mo12262r();
                function02.invoke();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function03 = function02;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239983s(modifier2, state, onButtonClick, urlHandler, function03, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m239982r() {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m239983s(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function1 function1, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239981q(modifier, interfaceC53426d3, function0, function1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m239984t(ClaimIncentivesQuery.Data data, Modifier modifier, Function0<Unit> function0, Function1<? super String, Unit> function1, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super String, Unit> function12;
        final Function0<Unit> function03;
        final Modifier modifier2;
        final ClaimIncentivesQuery.Data data2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-58660633);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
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
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
            function03 = function0;
            modifier2 = modifier;
            data2 = data;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-58660633, i15, -1, "com.eg.shareduicomponents.customer.notifications.HandleSuccess (ClaimIncentivesScreen.kt:76)");
            }
            String strM239839l = C76536a.m239839l(data);
            if (strM239839l == null || strM239839l.length() == 0) {
                function12 = function1;
                function03 = function0;
                modifier2 = modifier;
                data2 = data;
                function02.invoke();
            } else {
                function12 = function1;
                m239988x(data, modifier, function0, function12, interfaceC3048aMo12172C, i15 & 8190);
                data2 = data;
                modifier2 = modifier;
                function03 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function1<? super String, Unit> function13 = function12;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239985u(data2, modifier2, function03, function13, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m239985u(ClaimIncentivesQuery.Data data, Modifier modifier, Function0 function0, Function1 function1, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239984t(data, modifier, function0, function1, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m239986v(final Image image, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-316092688);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(image) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-316092688, i15, -1, "com.eg.shareduicomponents.customer.notifications.IncentivesBannerImage (ClaimIncentivesScreen.kt:161)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null), C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), image.m120541e(), null, EnumC62199a.f247569f, new EGDSImageRoundCorner(EnumC62203e.f247606g, C41062e.m123518e(EnumC62202d.f247593d)), EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1794096, 0, 8072);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239987w(image, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m239987w(Image image, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239986v(image, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m239988x(@NotNull final ClaimIncentivesQuery.Data result, @NotNull final Modifier modifier, @NotNull final Function0<Unit> onButtonClick, @NotNull final Function1<? super String, Unit> urlHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onButtonClick, "onButtonClick");
        Intrinsics.checkNotNullParameter(urlHandler, "urlHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1553899952);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(result) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onButtonClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(urlHandler) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1553899952, i15, -1, "com.eg.shareduicomponents.customer.notifications.IncentivesScreen (ClaimIncentivesScreen.kt:90)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM239832e = C76536a.m239832e(result);
            String strValueOf = String.valueOf(clientSideImpressionEventAnalyticsM239832e != null ? clientSideImpressionEventAnalyticsM239832e.getReferrerId() : null);
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM239832e2 = C76536a.m239832e(result);
            String event = clientSideImpressionEventAnalyticsM239832e2 != null ? clientSideImpressionEventAnalyticsM239832e2.getEvent() : null;
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalyticsM239832e3 = C76536a.m239832e(result);
            InterfaceC74590v.a.m234672f(tracking, strValueOf, clientSideImpressionEventAnalyticsM239832e3 != null ? clientSideImpressionEventAnalyticsM239832e3.getLinkName() : null, event, null, 8, null);
            C9068b.m35798d(true, false, null, C76975c.m241308e(1616650857, true, new a(modifier, result, onButtonClick, urlHandler, tracking), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3078, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239989y(result, modifier, onButtonClick, urlHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m239989y(ClaimIncentivesQuery.Data data, Modifier modifier, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239988x(data, modifier, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m239990z(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1975136401);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1975136401, i15, -1, "com.eg.shareduicomponents.customer.notifications.IncentivesSubTitle (ClaimIncentivesScreen.kt:146)");
            }
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99530f(), null, 11, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(str, cVar, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48152F5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), "IncentivesSubtitle"), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76594p.m239950A(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
