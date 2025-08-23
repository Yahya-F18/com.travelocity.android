package fo2;

import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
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
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import fo2.C27696q;
import ge.EgdsHeading;
import ge.EgdsStylizedText;
import java.util.Iterator;
import java.util.List;
import ke.ClickstreamAnalyticsData;
import ke.HttpURI;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import nc3.EGDSExpandoListItem;
import or1.C58274b;
import org.jetbrains.annotations.NotNull;
import p479oj.LoyaltyBookingExpandoContent;
import p479oj.LoyaltyBookingSectionDetailsList;
import p479oj.LoyaltyRewardsActivityItems;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62919e0;
import qq1.C62931l;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wp1.C80145a;

/* compiled from: RewardActivityExpandable.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a7\u0010\b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a(\u0010\u001f\u001a\u00020\u00062\u0017\u0010\u001e\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0002\b\u001dH\u0007¢\u0006\u0004\b\u001f\u0010 \u001a\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\rH\u0003¢\u0006\u0004\b!\u0010\"\u001a!\u0010%\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b'\u0010&\u001a!\u0010(\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\r2\b\b\u0002\u0010$\u001a\u00020#H\u0003¢\u0006\u0004\b(\u0010&\u001a+\u0010)\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b)\u0010*\u001a+\u0010,\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020+2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b,\u0010-\u001a\u0017\u0010/\u001a\u00020\u00062\u0006\u0010.\u001a\u00020\u0005H\u0003¢\u0006\u0004\b/\u00100¨\u00062²\u0006\u000e\u00101\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Loj/v0;", "items", "", "visibleItemsCount", "Lkotlin/Function1;", "", "", "onLinkClicked", "q", "(Loj/v0;Ljava/lang/Integer;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "limit", "", "Loj/v0$q;", "records", "O", "(IILjava/util/List;Landroidx/compose/runtime/a;I)V", "Q", "(ILjava/util/List;)I", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetry", "", "isExpanded", "record", "R", "(Ltz2/v;Ltz2/u;ZLoj/v0$q;)V", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", "content", "s", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "A", "(Loj/v0$q;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "w", "(Loj/v0$q;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "y", "u", "o", "(Loj/v0$q;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Loj/l;", "C", "(Loj/l;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "header", "I", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "expand", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fo2.q */
/* loaded from: classes2.dex */
public final class C27696q {

    /* compiled from: RewardActivityExpandable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fo2.q$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Integer f102303d;

        /* renamed from: e */
        public final /* synthetic */ List<LoyaltyRewardsActivityItems.Record> f102304e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f102305f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f102306g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f102307h;

        /* compiled from: RewardActivityExpandable.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fo2.q$a$a, reason: collision with other inner class name */
        public static final class C89701a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ LoyaltyRewardsActivityItems.Record f102308d;

            public C89701a(LoyaltyRewardsActivityItems.Record record) {
                this.f102308d = record;
            }

            /* renamed from: a */
            public final void m82540a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1225417848, i14, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardActivityExpandable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RewardActivityExpandable.kt:75)");
                }
                C27696q.m82489A(this.f102308d, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m82540a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: RewardActivityExpandable.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: fo2.q$a$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ LoyaltyRewardsActivityItems.Record f102309d;

            /* renamed from: e */
            public final /* synthetic */ Function1<String, Unit> f102310e;

            /* JADX WARN: Multi-variable type inference failed */
            public b(LoyaltyRewardsActivityItems.Record record, Function1<? super String, Unit> function1) {
                this.f102309d = record;
                this.f102310e = function1;
            }

            /* renamed from: a */
            public final void m82541a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(135052391, i14, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardActivityExpandable.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RewardActivityExpandable.kt:78)");
                }
                C27696q.m82521o(this.f102309d, this.f102310e, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m82541a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Integer num, List<LoyaltyRewardsActivityItems.Record> list, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Function1<? super String, Unit> function1) {
            this.f102303d = num;
            this.f102304e = list;
            this.f102305f = interfaceC74590v;
            this.f102306g = interfaceC74589u;
            this.f102307h = function1;
        }

        /* renamed from: i */
        private static final boolean m82535i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
            return interfaceC53449i1.getValue().booleanValue();
        }

        /* renamed from: k */
        private static final void m82536k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
        }

        /* renamed from: m */
        public static final Unit m82537m(InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, LoyaltyRewardsActivityItems.Record record, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            C27696q.m82506R(interfaceC74590v, interfaceC74589u, z14, record);
            m82536k(interfaceC53449i1, !m82535i(interfaceC53449i1));
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m82538n(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, "");
            return Unit.f159932a;
        }

        /* JADX WARN: Type inference failed for: r8v0 */
        /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
        /* JADX WARN: Type inference failed for: r8v2 */
        /* renamed from: h */
        public final void m82539h(InterfaceC2039q RewardActivityExpandableOuterBorder, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC74590v interfaceC74590v;
            InterfaceC74589u interfaceC74589u;
            Intrinsics.checkNotNullParameter(RewardActivityExpandableOuterBorder, "$this$RewardActivityExpandableOuterBorder");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1965201303, i14, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardActivityExpandable.<anonymous>.<anonymous> (RewardActivityExpandable.kt:64)");
            }
            Integer num = this.f102303d;
            ?? r84 = 1;
            int iIntValue = num != null ? num.intValue() : C41063f.m123529p(this.f102304e) + 1;
            List<LoyaltyRewardsActivityItems.Record> list = this.f102304e;
            final InterfaceC74590v interfaceC74590v2 = this.f102305f;
            final InterfaceC74589u interfaceC74589u2 = this.f102306g;
            Function1<String, Unit> function1 = this.f102307h;
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                final LoyaltyRewardsActivityItems.Record record = (LoyaltyRewardsActivityItems.Record) obj;
                interfaceC3048a.mo12271u(-848333579);
                if (i15 < iIntValue) {
                    interfaceC3048a.mo12271u(446716698);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O == companion.m12453a()) {
                        objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    boolean zM82535i = m82535i(interfaceC53449i1);
                    InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1225417848, r84, new C89701a(record), interfaceC3048a, 54);
                    int i17 = i15;
                    InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(135052391, r84, new b(record, function1), interfaceC3048a, 54);
                    interfaceC3048a.mo12271u(446741413);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v2) | interfaceC3048a.mo12203Q(interfaceC74589u2) | interfaceC3048a.mo12203Q(record);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: fo2.o
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C27696q.a.m82537m(interfaceC74590v2, interfaceC74589u2, record, interfaceC53449i1, ((Boolean) obj2).booleanValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    List listM123518e = C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM82535i, (Function1) objMo12199O2));
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(446751687);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: fo2.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return C27696q.a.m82538n((InterfaceC77038w) obj2);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM7573h = C2043r1.m7573h(C77028m.m241498f(companion2, false, (Function1) objMo12199O3, r84, null), 0.0f, r84, null);
                    C18518c c18518c = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    interfaceC74590v = interfaceC74590v2;
                    interfaceC74589u = interfaceC74589u2;
                    C18460t.m46397a(listM123518e, C3519q2.m15206a(C1998d1.m7350m(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i18), 0.0f, 2, null), "Rewards Activity Expando List"), false, false, false, interfaceC3048a, 3456, 16);
                    C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48128C5(interfaceC3048a, i18)), interfaceC3048a, 0);
                    C27696q.m82503O(i17, iIntValue, list, interfaceC3048a, 0);
                    C2049t1.m7612a(C2043r1.m7574i(companion2, c18518c.m48112A5(interfaceC3048a, i18)), interfaceC3048a, 0);
                } else {
                    interfaceC74590v = interfaceC74590v2;
                    interfaceC74589u = interfaceC74589u2;
                }
                interfaceC3048a.mo12262r();
                i15 = i16;
                interfaceC74590v2 = interfaceC74590v;
                interfaceC74589u2 = interfaceC74589u;
                r84 = 1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m82539h(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m82489A(final LoyaltyRewardsActivityItems.Record record, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1327733449);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(record) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1327733449, i15, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardActivityHeaderRow (RewardActivityExpandable.kt:167)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48264T5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            int i16 = i15 & 14;
            int i17 = i16 | 48;
            m82529w(record, C2043r1.m7565I(companion, null, false, 3, null), interfaceC3048aMo12172C, i17, 0);
            m82531y(record, InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), interfaceC3048aMo12172C, i16, 0);
            m82527u(record, C2043r1.m7565I(companion, null, false, 3, null), interfaceC3048aMo12172C, i17, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27696q.m82490B(record, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m82490B(LoyaltyRewardsActivityItems.Record record, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82489A(record, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [int] */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* renamed from: C */
    public static final void m82491C(final LoyaltyBookingExpandoContent loyaltyBookingExpandoContent, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        int i15;
        ?? r14;
        int i16;
        int i17;
        Iterator it;
        Object obj;
        boolean z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-633377279);
        int i18 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(loyaltyBookingExpandoContent) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i18 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i19 = i18;
        if ((i19 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-633377279, i19, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardBookingRow (RewardActivityExpandable.kt:318)");
            }
            int size = loyaltyBookingExpandoContent.m180373b().size();
            int i24 = 0;
            int i25 = 0;
            for (Object obj2 : loyaltyBookingExpandoContent.m180373b()) {
                int i26 = i25 + 1;
                if (i25 < 0) {
                    C41063f.m123537x();
                }
                LoyaltyBookingExpandoContent.Section section = (LoyaltyBookingExpandoContent.Section) obj2;
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "RewardBookingRow");
                interfaceC3048aMo12172C.mo12271u(-202689746);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: fo2.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return C27696q.m82492D((InterfaceC77038w) obj3);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241497e = C77028m.m241497e(modifierM15206a, true, (Function1) objMo12199O);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, i24);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, i24);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241497e);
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
                m82497I(section.getHeader(), interfaceC3048aMo12172C, 0);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1573036708);
                Iterator it4 = section.m180376a().iterator();
                while (it4.hasNext()) {
                    LoyaltyBookingSectionDetailsList loyaltyBookingSectionDetailsList = ((LoyaltyBookingExpandoContent.Content) it4.next()).getLoyaltyBookingSectionDetailsList();
                    LoyaltyBookingSectionDetailsList.OnEGDSPlainText onEGDSPlainText = loyaltyBookingSectionDetailsList.getOnEGDSPlainText();
                    interfaceC3048aMo12172C.mo12271u(-1573034265);
                    if (onEGDSPlainText == null) {
                        i16 = size;
                        i17 = i25;
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                        it = it4;
                        i15 = i19;
                        z14 = false;
                        obj = null;
                        r14 = 1;
                    } else {
                        String text = onEGDSPlainText.getEgdsPlainText().getText();
                        AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                        Modifier.Companion companion3 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-2140777861);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: fo2.b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return C27696q.m82493E((InterfaceC77038w) obj3);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                        i15 = i19;
                        r14 = 1;
                        i16 = size;
                        i17 = i25;
                        it = it4;
                        obj = null;
                        z14 = false;
                        C18465v0.m46468a(text, cVar, C77028m.m241498f(companion3, false, (Function1) objMo12199O2, 1, null), 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
                    }
                    interfaceC3048a3.mo12262r();
                    final LoyaltyBookingSectionDetailsList.OnEGDSStandardLink onEGDSStandardLink = loyaltyBookingSectionDetailsList.getOnEGDSStandardLink();
                    interfaceC3048a3.mo12271u(-1573022224);
                    if (onEGDSStandardLink != null) {
                        AbstractC72106j.c cVar2 = new AbstractC72106j.c(onEGDSStandardLink.getEgdsStandardLink().getText(), EnumC72105i.f289077h, false, false, 0.0f, 0, null, 124, null);
                        Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "RewardBookingRowLink");
                        interfaceC3048a3.mo12271u(-2140764810);
                        boolean zMo12203Q = interfaceC3048a3.mo12203Q(onEGDSStandardLink) | ((i15 & 112) == 32 ? r14 : z14);
                        Object objMo12199O3 = interfaceC3048a3.mo12199O();
                        if (zMo12203Q || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: fo2.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C27696q.m82494F(onEGDSStandardLink, function1);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O3);
                        }
                        interfaceC3048a3.mo12262r();
                        InterfaceC3048a interfaceC3048a4 = interfaceC3048a3;
                        C18409b0.m45711a(cVar2, modifierM15206a2, (Function0) objMo12199O3, false, interfaceC3048a4, AbstractC72106j.c.f289105k | 48, 8);
                        interfaceC3048a3 = interfaceC3048a4;
                    }
                    interfaceC3048a3.mo12262r();
                    LoyaltyBookingSectionDetailsList.OnEGDSStylizedText onEGDSStylizedText = loyaltyBookingSectionDetailsList.getOnEGDSStylizedText();
                    interfaceC3048a3.mo12271u(-1572995554);
                    if (onEGDSStylizedText != null) {
                        EgdsStylizedText egdsStylizedText = onEGDSStylizedText.getEgdsStylizedText();
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        interfaceC3048a3.mo12271u(-2140740421);
                        Object objMo12199O4 = interfaceC3048a3.mo12199O();
                        if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: fo2.d
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj3) {
                                    return C27696q.m82495G((InterfaceC77038w) obj3);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a3.mo12262r();
                        InterfaceC3048a interfaceC3048a5 = interfaceC3048a3;
                        C62919e0.m195855b(C77028m.m241498f(companion4, z14, (Function1) objMo12199O4, r14, obj), egdsStylizedText, 0, 0, 0, interfaceC3048a5, 0, 28);
                        interfaceC3048a3 = interfaceC3048a5;
                    }
                    interfaceC3048a3.mo12262r();
                    it4 = it;
                    interfaceC3048aMo12172C = interfaceC3048a3;
                    i19 = i15;
                    size = i16;
                    i25 = i17;
                }
                int i27 = size;
                InterfaceC3048a interfaceC3048a6 = interfaceC3048aMo12172C;
                int i28 = i19;
                interfaceC3048a6.mo12262r();
                interfaceC3048a6.mo12244l();
                interfaceC3048a6.mo12271u(-586596821);
                if (i25 < i27 - 1) {
                    Modifier.Companion companion5 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i29 = C18518c.f60318b;
                    C2049t1.m7612a(C2043r1.m7574i(companion5, c18518c.m48128C5(interfaceC3048a6, i29)), interfaceC3048a6, 0);
                    C18452r.m46347a(C2043r1.m7573h(companion5, 0.0f, 1, null), interfaceC3048a6, 6);
                    C2049t1.m7612a(C2043r1.m7574i(companion5, c18518c.m48128C5(interfaceC3048a6, i29)), interfaceC3048a6, 0);
                }
                interfaceC3048a6.mo12262r();
                i24 = 0;
                interfaceC3048aMo12172C = interfaceC3048a6;
                i25 = i26;
                i19 = i28;
                size = i27;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C27696q.m82496H(loyaltyBookingExpandoContent, function1, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m82492D(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m82493E(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241640h0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m82494F(LoyaltyBookingSectionDetailsList.OnEGDSStandardLink onEGDSStandardLink, Function1 function1) {
        HttpURI httpURI = onEGDSStandardLink.getEgdsStandardLink().getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
        String value = httpURI != null ? httpURI.getValue() : null;
        if (value != null) {
            function1.invoke(value);
        }
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m82495G(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241640h0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m82496H(LoyaltyBookingExpandoContent loyaltyBookingExpandoContent, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82491C(loyaltyBookingExpandoContent, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m82497I(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-88696401);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-88696401, i15, -1, "com.eg.shareduicomponents.rewardsactivity.components.RowHeader (RewardActivityExpandable.kt:380)");
            }
            C62931l.m195906b(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), new EgdsHeading(str, um0.f202306m), null, null, 0, interfaceC3048aMo12172C, 6, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27696q.m82498J(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m82498J(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82497I(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m82503O(final int i14, final int i15, final List<LoyaltyRewardsActivityItems.Record> list, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1645782586);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1645782586, i17, -1, "com.eg.shareduicomponents.rewardsactivity.components.divider (RewardActivityExpandable.kt:111)");
            }
            if (i14 < m82505Q(i15, list)) {
                C18452r.m46347a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27696q.m82504P(i14, i15, list, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m82504P(int i14, int i15, List list, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m82503O(i14, i15, list, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final int m82505Q(int i14, List<LoyaltyRewardsActivityItems.Record> list) {
        return Math.min(i14 - 1, C41063f.m123529p(list));
    }

    /* renamed from: R */
    public static final void m82506R(InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, boolean z14, LoyaltyRewardsActivityItems.Record record) {
        ClickstreamAnalyticsData clickstreamAnalyticsData;
        ClickstreamAnalyticsData clickstreamAnalyticsData2;
        if (z14) {
            LoyaltyRewardsActivityItems.ExpandAnalytics expandAnalytics = record.getExpando().getExpandAnalytics();
            if (expandAnalytics == null || (clickstreamAnalyticsData2 = expandAnalytics.getClickstreamAnalyticsData()) == null) {
                return;
            }
            C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData2, interfaceC74590v, interfaceC74589u, null, 8, null);
            return;
        }
        LoyaltyRewardsActivityItems.CollapseAnalytics collapseAnalytics = record.getExpando().getCollapseAnalytics();
        if (collapseAnalytics == null || (clickstreamAnalyticsData = collapseAnalytics.getClickstreamAnalyticsData()) == null) {
            return;
        }
        C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
    }

    /* renamed from: o */
    public static final void m82521o(final LoyaltyRewardsActivityItems.Record record, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1914520970);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(record) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1914520970, i16, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardActivityContent (RewardActivityExpandable.kt:283)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, "rewardActivityContent"), 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            Modifier modifierM7560D = C2043r1.m7560D(modifierM7573h, companion2.m12806i(), true);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7560D);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "RewardsActivityContentColumn");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            LoyaltyBookingExpandoContent loyaltyBookingExpandoContent = record.getContent().getLoyaltyBookingExpandoContent();
            interfaceC3048aMo12172C.mo12271u(665014971);
            if (loyaltyBookingExpandoContent != null) {
                String header = loyaltyBookingExpandoContent.getHeader();
                interfaceC3048aMo12172C.mo12271u(665015844);
                if (header != null) {
                    C62931l.m195906b(null, new EgdsHeading(header, um0.f202303j), null, null, 0, interfaceC3048aMo12172C, 0, 29);
                }
                interfaceC3048aMo12172C.mo12262r();
                m82491C(loyaltyBookingExpandoContent, function1, interfaceC3048aMo12172C, i16 & 112);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27696q.m82522p(record, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m82522p(LoyaltyRewardsActivityItems.Record record, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82521o(record, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m82523q(final LoyaltyRewardsActivityItems loyaltyRewardsActivityItems, Integer num, @NotNull Function1<? super String, Unit> onLinkClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Integer num2;
        final Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-509318188);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsActivityItems) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            num2 = num;
            function1 = onLinkClicked;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-509318188, i15, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardActivityExpandable (RewardActivityExpandable.kt:59)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            List<LoyaltyRewardsActivityItems.Record> listM180659b = loyaltyRewardsActivityItems != null ? loyaltyRewardsActivityItems.m180659b() : null;
            if (listM180659b == null) {
                num2 = num;
                function1 = onLinkClicked;
            } else {
                num2 = num;
                function1 = onLinkClicked;
                m82525s(C76975c.m241308e(-1965201303, true, new a(num2, listM180659b, tracking, interfaceC74589u, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27696q.m82524r(loyaltyRewardsActivityItems, num2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m82524r(LoyaltyRewardsActivityItems loyaltyRewardsActivityItems, Integer num, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82523q(loyaltyRewardsActivityItems, num, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m82525s(@NotNull final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1258183260);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(content) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1258183260, i15, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardActivityExpandableOuterBorder (RewardActivityExpandable.kt:151)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(BorderKt.m6645g(Modifier.INSTANCE, C18518c.f60317a.m48107A0(interfaceC3048aMo12172C, C18518c.f60318b), C18516a.f60310a.m47024L3(interfaceC3048aMo12172C, C18516a.f60311b), C18436j.m46035y(interfaceC3048aMo12172C, 0)), "RewardsActivityExpandoList");
            int i16 = (i15 << 9) & 7168;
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
            content.invoke(C2044s.f10280a, interfaceC3048aMo12172C, Integer.valueOf(((i16 >> 6) & 112) | 6));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27696q.m82526t(content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m82526t(Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82525s(function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0252  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82527u(final p479oj.LoyaltyRewardsActivityItems.Record r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fo2.C27696q.m82527u(oj.v0$q, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m82528v(LoyaltyRewardsActivityItems.Record record, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82527u(record, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m82529w(final LoyaltyRewardsActivityItems.Record record, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-310078381);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(record) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-310078381, i16, -1, "com.eg.shareduicomponents.rewardsactivity.components.RewardActivityHeaderIcon (RewardActivityExpandable.kt:192)");
            }
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C58274b.m182300b(record.getExpando().getIcon().getIconFragment(), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fo2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27696q.m82530x(record, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m82530x(LoyaltyRewardsActivityItems.Record record, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82529w(record, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82531y(final p479oj.LoyaltyRewardsActivityItems.Record r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fo2.C27696q.m82531y(oj.v0$q, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m82532z(LoyaltyRewardsActivityItems.Record record, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82531y(record, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
