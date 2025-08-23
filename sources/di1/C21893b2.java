package di1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import ci1.ActivityTravelerSelectorDialog;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18455s0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import di1.C21893b2;
import ge.EgdsButton;
import ge.EgdsStepInput;
import ge.EgdsTravelerStepInput;
import hd3.EGDSStepInputContentDescription;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41079v;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ActivityTicketInput;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import za3.C87006f;

/* compiled from: LXOfferTravelerStepInputDialog.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a?\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0018\u0010\b\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rj\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f`\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a?\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u001e\u0010\u0019\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0018\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001e\u001a\u00020\u001d2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lci1/b;", "data", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "", "Lmd0/c5;", "onUpdate", "g", "(Lci1/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lge/y8;", "list", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "q", "(Ljava/util/List;)Ljava/util/HashMap;", "", "p", "(Ljava/util/Map;)Ljava/util/List;", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Pair;", "onValueChange", "l", "(Lci1/b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "tickets", "", "r", "(Ljava/util/Map;)Z", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di1.b2 */
/* loaded from: classes18.dex */
public final class C21893b2 {

    /* compiled from: LXOfferTravelerStepInputDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: di1.b2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ActivityTravelerSelectorDialog f75748d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f75749e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f75750f;

        /* renamed from: g */
        public final /* synthetic */ Function1<List<ActivityTicketInput>, Unit> f75751g;

        /* renamed from: h */
        public final /* synthetic */ SnapshotStateMap<String, Integer> f75752h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ActivityTravelerSelectorDialog activityTravelerSelectorDialog, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC74590v interfaceC74590v, Function1<? super List<ActivityTicketInput>, Unit> function1, SnapshotStateMap<String, Integer> snapshotStateMap) {
            this.f75748d = activityTravelerSelectorDialog;
            this.f75749e = interfaceC53426d3;
            this.f75750f = interfaceC74590v;
            this.f75751g = function1;
            this.f75752h = snapshotStateMap;
        }

        /* renamed from: i */
        public static final Unit m64293i(SnapshotStateMap snapshotStateMap, Pair it) {
            Intrinsics.checkNotNullParameter(it, "it");
            snapshotStateMap.put(it.m122970e(), it.m122971f());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m64294k(InterfaceC74590v interfaceC74590v, ActivityTravelerSelectorDialog activityTravelerSelectorDialog, Function1 function1, SnapshotStateMap snapshotStateMap) {
            EgdsButton.Analytics analytics;
            EgdsButton doneButton = activityTravelerSelectorDialog.getDoneButton();
            C68042r.m213549l(interfaceC74590v, (doneButton == null || (analytics = doneButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            function1.invoke(C21893b2.m64288p(snapshotStateMap));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m64295h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(292646246, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.LXOfferTravelerStepInputDialog.<anonymous> (LXOfferTravelerStepInputDialog.kt:58)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "traveler step input dialog");
            final ActivityTravelerSelectorDialog activityTravelerSelectorDialog = this.f75748d;
            InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f75749e;
            final InterfaceC74590v interfaceC74590v = this.f75750f;
            final Function1<List<ActivityTicketInput>, Unit> function1 = this.f75751g;
            final SnapshotStateMap<String, Integer> snapshotStateMap = this.f75752h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String heading = activityTravelerSelectorDialog.getTravelerStepInputData().getHeading();
            if (heading == null) {
                heading = "";
            }
            C18400a1.m45685a(null, new EGDSTypographyAttributes(heading, null, false, null, null, 0, 62, null), AbstractC52077e.h.f208223b, interfaceC3048a, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.h.f208232k << 6), 1);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48136D5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            Modifier modifierThen = modifierM15206a.then(InterfaceC2039q.m7546b(c2044s, companion, 1.0f, false, 2, null));
            interfaceC3048a.mo12271u(921729358);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion3.m12453a()) {
                objMo12199O = new Function1() { // from class: di1.z1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21893b2.a.m64293i(snapshotStateMap, (Pair) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C21893b2.m64284l(activityTravelerSelectorDialog, modifierThen, (Function1) objMo12199O, interfaceC3048a, 384);
            AbstractC82441k.d dVar = AbstractC82441k.d.f340283b;
            EgdsButton doneButton = activityTravelerSelectorDialog.getDoneButton();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(dVar, null, doneButton != null ? doneButton.getPrimary() : null, false, interfaceC53426d3.getValue().booleanValue(), false, null, 106, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "doneButton");
            interfaceC3048a.mo12271u(921744154);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(activityTravelerSelectorDialog) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function0() { // from class: di1.a2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21893b2.a.m64294k(interfaceC74590v, activityTravelerSelectorDialog, function1, snapshotStateMap);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a2, null, interfaceC3048a, 384, 8);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64295h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LXOfferTravelerStepInputDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di1.b2$b */
    public static final class b implements Function2<Integer, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsStepInput f75753d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Pair<String, Integer>, Unit> f75754e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f75755f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(EgdsStepInput egdsStepInput, Function1<? super Pair<String, Integer>, Unit> function1, InterfaceC74590v interfaceC74590v) {
            this.f75753d = egdsStepInput;
            this.f75754e = function1;
            this.f75755f = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m64296a(int i14, int i15) {
            EgdsTravelerStepInput.DecreaseAnalytics decreaseAnalytics;
            EgdsTravelerStepInput.IncreaseAnalytics increaseAnalytics;
            if (i15 > i14) {
                EgdsTravelerStepInput egdsTravelerStepInput = this.f75753d.getEgdsTravelerStepInput();
                if (egdsTravelerStepInput != null && (increaseAnalytics = egdsTravelerStepInput.getIncreaseAnalytics()) != null) {
                    C68042r.m213549l(this.f75755f, increaseAnalytics.getClientSideAnalytics());
                }
            } else {
                EgdsTravelerStepInput egdsTravelerStepInput2 = this.f75753d.getEgdsTravelerStepInput();
                if (egdsTravelerStepInput2 != null && (decreaseAnalytics = egdsTravelerStepInput2.getDecreaseAnalytics()) != null) {
                    C68042r.m213549l(this.f75755f, decreaseAnalytics.getClientSideAnalytics());
                }
            }
            Function1<Pair<String, Integer>, Unit> function1 = this.f75754e;
            String key = this.f75753d.getEgdsStepInputFields().getKey();
            if (key == null) {
                key = "";
            }
            function1.invoke(new Pair<>(key, Integer.valueOf(i15)));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            m64296a(num.intValue(), num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: di1.b2$c */
    public static final class c extends Lambda implements Function1 {

        /* renamed from: d */
        public static final c f75756d = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((EgdsStepInput) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(EgdsStepInput egdsStepInput) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: di1.b2$d */
    public static final class d extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f75757d;

        /* renamed from: e */
        public final /* synthetic */ List f75758e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function1 function1, List list) {
            super(1);
            this.f75757d = function1;
            this.f75758e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f75757d.invoke(this.f75758e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: di1.b2$e */
    public static final class e extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f75759d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f75760e;

        /* renamed from: f */
        public final /* synthetic */ Function1 f75761f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List list, InterfaceC74590v interfaceC74590v, Function1 function1) {
            super(4);
            this.f75759d = list;
            this.f75760e = interfaceC74590v;
            this.f75761f = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            EgdsStepInput egdsStepInput = (EgdsStepInput) this.f75759d.get(i14);
            interfaceC3048a.mo12271u(-2060855541);
            interfaceC3048a.mo12271u(-1036311122);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Integer.valueOf(egdsStepInput.getEgdsStepInputFields().getValue()), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048a.mo12262r();
            String label = egdsStepInput.getEgdsStepInputFields().getLabel();
            String subLabel = egdsStepInput.getEgdsStepInputFields().getSubLabel();
            Integer min = egdsStepInput.getEgdsStepInputFields().getMin();
            int iIntValue = min != null ? min.intValue() : 0;
            Integer max = egdsStepInput.getEgdsStepInputFields().getMax();
            int iIntValue2 = max != null ? max.intValue() : 99;
            int step = egdsStepInput.getEgdsStepInputFields().getStep();
            String increaseText = egdsStepInput.getEgdsStepInputFields().getIncreaseText();
            if (increaseText == null) {
                increaseText = "";
            }
            String decreaseText = egdsStepInput.getEgdsStepInputFields().getDecreaseText();
            String str = decreaseText != null ? decreaseText : "";
            EGDSStepInputContentDescription eGDSStepInputContentDescription = new EGDSStepInputContentDescription(increaseText, str, egdsStepInput.getEgdsStepInputFields().getLabel() + egdsStepInput.getEgdsStepInputFields().getSubLabel());
            interfaceC3048a.mo12271u(-1036278124);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(egdsStepInput) | interfaceC3048a.mo12203Q(this.f75760e) | interfaceC3048a.mo12268t(this.f75761f);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new b(egdsStepInput, this.f75761f, this.f75760e);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C18455s0.m46361b(interfaceC53449i1, label, null, subLabel, false, false, false, eGDSStepInputContentDescription, (Function2) objMo12199O2, iIntValue, iIntValue2, step, interfaceC3048a, 6, 0, 116);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: g */
    public static final void m64279g(@NotNull final ActivityTravelerSelectorDialog data, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super List<ActivityTicketInput>, Unit> onUpdate, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(253348534);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUpdate) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(253348534, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.LXOfferTravelerStepInputDialog (LXOfferTravelerStepInputDialog.kt:38)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(-250703049);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53493s2.m167635v(C41079v.m123624D(m64289q(data.getTravelerStepInputData().m33709b())));
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-250697674);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53493s2.m167617d(new Function0() { // from class: di1.t1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C21893b2.m64280h(snapshotStateMap));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-250693768);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: di1.u1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21893b2.m64281i(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            Function0 function0 = (Function0) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            String toolBarHeading = data.getToolBarHeading();
            if (toolBarHeading == null) {
                toolBarHeading = "";
            }
            String str = toolBarHeading;
            String strM223057b = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-250686200);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data) | (i16 == 32);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: di1.v1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21893b2.m64282j(tracking, data, onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273043a(null, null, function0, new AbstractC7990d.e(str, (Function0) objMo12199O4, strM223057b, null, null, null, false, C76975c.m241308e(292646246, true, new a(data, interfaceC53426d3, tracking, onUpdate, snapshotStateMap), interfaceC3048aMo12172C, 54), Constants.SWIPE_MIN_DISTANCE, null), false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 24576, 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.w1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21893b2.m64283k(data, onDismiss, onUpdate, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final boolean m64280h(SnapshotStateMap snapshotStateMap) {
        return m64290r(snapshotStateMap);
    }

    /* renamed from: i */
    public static final Unit m64281i(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m64282j(InterfaceC74590v interfaceC74590v, ActivityTravelerSelectorDialog activityTravelerSelectorDialog, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, activityTravelerSelectorDialog.getCloseAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m64283k(ActivityTravelerSelectorDialog activityTravelerSelectorDialog, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m64279g(activityTravelerSelectorDialog, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m64284l(@NotNull final ActivityTravelerSelectorDialog data, @NotNull final Modifier modifier, @NotNull final Function1<? super Pair<String, Integer>, Unit> onValueChange, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(407139618);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onValueChange) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(407139618, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.LXTravelerStepInputView (LXOfferTravelerStepInputDialog.kt:116)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(167095500);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: di1.x1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21893b2.m64285m(data, tracking, onValueChange, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifier, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 >> 3) & 14, 254);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21893b2.m64286n(data, modifier, onValueChange, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m64285m(ActivityTravelerSelectorDialog activityTravelerSelectorDialog, InterfaceC74590v interfaceC74590v, Function1 function1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        List<EgdsStepInput> listM33709b = activityTravelerSelectorDialog.getTravelerStepInputData().m33709b();
        LazyColumn.mo7967j(listM33709b.size(), null, new d(c.f75756d, listM33709b), C76975c.m241306c(-632812321, true, new e(listM33709b, interfaceC74590v, function1)));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m64286n(ActivityTravelerSelectorDialog activityTravelerSelectorDialog, Modifier modifier, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64284l(activityTravelerSelectorDialog, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final List<ActivityTicketInput> m64288p(Map<String, Integer> map) {
        ArrayList arrayList = new ArrayList();
        for (String str : map.keySet()) {
            Integer num = map.get(str);
            arrayList.add(new ActivityTicketInput(str, num != null ? num.intValue() : 0));
        }
        return arrayList;
    }

    /* renamed from: q */
    public static final HashMap<String, Integer> m64289q(List<EgdsStepInput> list) {
        HashMap<String, Integer> map = new HashMap<>();
        for (EgdsStepInput egdsStepInput : list) {
            String key = egdsStepInput.getEgdsStepInputFields().getKey();
            if (key == null) {
                key = "";
            }
            map.put(key, Integer.valueOf(egdsStepInput.getEgdsStepInputFields().getValue()));
        }
        return map;
    }

    /* renamed from: r */
    public static final boolean m64290r(Map<String, Integer> map) {
        return CollectionsKt.m123334h1(map.values()) > 0;
    }
}
