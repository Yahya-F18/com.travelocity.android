package gw2;

import a03.C0083j;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.RippleConfiguration;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18448p;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsHeading;
import i50.TripsUIMessagingCard;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.ContextInput;
import md0.kl0;
import md0.um0;
import nd3.EGDSToolBarActionItem;
import org.jetbrains.annotations.NotNull;
import p305i0.RippleAlpha;
import p658v0.C76975c;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import qq1.C62931l;
import qr1.C62963h;
import rb0.ManageExternalItemsCheckboxCard;
import rb0.ManageExternalItemsEntryPointManageItemsAction;
import rb0.ManageExternalItemsLearnMoreAction;
import rb0.ManageItemsSubmitButton;
import rt2.C65974h;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIButton;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: ManageItemsSheet.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aO\u0010\f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0015\u001a\u00020\u00032\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a/\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00122\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a5\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u00132\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b \u0010!\u001a5\u0010$\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\"2\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b$\u0010%\u001a!\u0010'\u001a\u00020\u00032\u0006\u0010#\u001a\u00020&2\b\b\u0002\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b'\u0010(\u001a7\u0010,\u001a\u00020\u00032\u0006\u0010*\u001a\u00020)2\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010+\u0012\u0004\u0012\u00020\u00030\u0005H\u0003¢\u0006\u0004\b,\u0010-\u001a+\u0010/\u001a\b\u0012\u0004\u0012\u00020\u000e0.2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b/\u00100\"\u0018\u00105\u001a\u000202*\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b3\u00104\"\u001a\u0010;\u001a\u0002068CX\u0082\u0004¢\u0006\f\u0012\u0004\b9\u0010:\u001a\u0004\b7\u00108\"\u001a\u0010>\u001a\u0004\u0018\u00010\u0017*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\"\u001a\u0010B\u001a\u0004\u0018\u00010?*\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A\"\u001a\u0010D\u001a\u0004\u0018\u00010?*\u00020\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bC\u0010A\"\u001a\u0010I\u001a\u0004\u0018\u00010F*\u00020E8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bG\u0010H¨\u0006L²\u0006\f\u0010J\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\f\u0010K\u001a\u00020\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"Lrb0/v0;", "content", "Lkotlin/Function0;", "", "onDismiss", "Lkotlin/Function1;", "Lke/l;", "trackEvent", "Landroidx/compose/ui/Modifier;", "modifier", "Lgw2/y0;", "learnMoreSheetViewModel", "z", "(Lrb0/v0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lgw2/y0;Landroidx/compose/runtime/a;II)V", "Lgw2/p1;", "viewmodel", "E", "(Lrb0/v0;Lgw2/p1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "Lrb0/v0$b;", "sections", "o", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Lt50/c1;", "toolbarButton", "onClick", "Lnd3/e;", "U", "(Lt50/c1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)Ljava/util/List;", "section", "Lgw2/m;", "onCardClick", "x", "(Lrb0/v0$b;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lrb0/x;", "card", "q", "(Lrb0/x;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Li50/h;", Defaults.ABLY_VERSION_PARAM, "(Li50/h;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lrb0/l2;", "submitButton", "Lke/m4;", "I", "(Lrb0/l2;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "Q", "(Lrb0/v0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Ln0/i1;", "Lmd0/kl0;", "Lw1/a;", "X", "(Lmd0/kl0;)Lw1/a;", "toToggleableState", "Landroidx/compose/material/q2;", "W", "(Landroidx/compose/runtime/a;I)Landroidx/compose/material/q2;", "getNoRippleTheme$annotations", "()V", "noRippleTheme", "S", "(Lrb0/v0;)Lt50/c1;", "learnMoreButton", "", "Y", "(Lt50/c1;)Ljava/lang/String;", "token", "R", "iconAccessibility", "Lrb0/v0$e;", "Lrb0/t1;", "T", "(Lrb0/v0$e;)Lrb0/t1;", "learnMoreButtonAction", "manageItemsSheetViewModel", "sheetContent", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw2.n1 */
/* loaded from: classes2.dex */
public final class C30943n1 {

    /* compiled from: ManageItemsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.n1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<EnumC78664a> f115750d;

        /* renamed from: e */
        public final /* synthetic */ Function1<EnumC78664a, Unit> f115751e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53449i1<EnumC78664a> interfaceC53449i1, Function1<? super EnumC78664a, Unit> function1) {
            this.f115750d = interfaceC53449i1;
            this.f115751e = function1;
        }

        /* renamed from: a */
        public final void m92252a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1903056178, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.ManageItemSectionCard.<anonymous>.<anonymous> (ManageItemsSheet.kt:270)");
            }
            C18448p.m46205g("", C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48298Y0(interfaceC3048a, C18518c.f60318b)), this.f115750d, false, false, null, null, null, this.f115751e, null, interfaceC3048a, 6, 760);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92252a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ManageItemsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.n1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsCheckboxCard f115752d;

        public b(ManageExternalItemsCheckboxCard manageExternalItemsCheckboxCard) {
            this.f115752d = manageExternalItemsCheckboxCard;
        }

        /* renamed from: a */
        public final void m92253a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2033465057, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.ManageItemSectionCard.<anonymous>.<anonymous> (ManageItemsSheet.kt:283)");
            }
            C30943n1.m92247v(this.f115752d.getCard().getTripsUIMessagingCard(), null, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92253a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ManageItemsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.n1$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function0<Unit> {
        public c(Object obj) {
            super(0, obj, C30949p1.class, "dismiss", "dismiss()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C30949p1) this.receiver).m92264g();
        }
    }

    /* compiled from: ManageItemsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.n1$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        public d(Object obj) {
            super(0, obj, C30949p1.class, "dismiss", "dismiss()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C30949p1) this.receiver).m92264g();
        }
    }

    /* compiled from: ManageItemsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.n1$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ManageExternalItemsEntryPointManageItemsAction> f115753d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<C30949p1> f115754e;

        public e(InterfaceC53426d3<ManageExternalItemsEntryPointManageItemsAction> interfaceC53426d3, InterfaceC53449i1<C30949p1> interfaceC53449i1) {
            this.f115753d = interfaceC53426d3;
            this.f115754e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m92254a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(16074780, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.ManageItemsSheet.<anonymous> (ManageItemsSheet.kt:99)");
            }
            C30943n1.m92205E(C30943n1.m92202B(this.f115753d), C30943n1.m92201A(this.f115754e), null, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92254a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ManageItemsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.n1$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsEntryPointManageItemsAction f115755d;

        public f(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction) {
            this.f115755d = manageExternalItemsEntryPointManageItemsAction;
        }

        /* renamed from: a */
        public final void m92255a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1369539179, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.ManageItemsSheetContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ManageItemsSheet.kt:137)");
            }
            C62931l.m195906b(null, new EgdsHeading(this.f115755d.getPrimary(), um0.f202304k), null, null, 0, interfaceC3048a, 0, 29);
            C30943n1.m92240o(this.f115755d.m199098e(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m92255a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ManageItemsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.n1$g */
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function1<ExternalItem, Unit> {
        public g(Object obj) {
            super(1, obj, C30949p1.class, "cardClicked", "cardClicked(Lcom/eg/shareduicomponents/trips/tripItems/external/ExternalItem;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ExternalItem externalItem) {
            m92256r(externalItem);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m92256r(ExternalItem p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C30949p1) this.receiver).m92263f(p04);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: gw2.n1$h */
    public static final class h extends Lambda implements Function1 {

        /* renamed from: d */
        public static final h f115756d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((ManageExternalItemsEntryPointManageItemsAction.Section) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(ManageExternalItemsEntryPointManageItemsAction.Section section) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: gw2.n1$i */
    public static final class i extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f115757d;

        /* renamed from: e */
        public final /* synthetic */ List f115758e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Function1 function1, List list) {
            super(1);
            this.f115757d = function1;
            this.f115758e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f115757d.invoke(this.f115758e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: gw2.n1$j */
    public static final class j extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f115759d;

        /* renamed from: e */
        public final /* synthetic */ C30949p1 f115760e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(List list, C30949p1 c30949p1) {
            super(4);
            this.f115759d = list;
            this.f115760e = c30949p1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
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
            ManageExternalItemsEntryPointManageItemsAction.Section section = (ManageExternalItemsEntryPointManageItemsAction.Section) this.f115759d.get(i14);
            interfaceC3048a.mo12271u(-228241059);
            interfaceC3048a.mo12271u(962471575);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f115760e);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new g(this.f115760e);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30943n1.m92249x(section, null, (Function1) ((KFunction) objMo12199O), interfaceC3048a, 0, 2);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ManageItemsSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.n1$k */
    public /* synthetic */ class k {

        /* renamed from: a */
        public static final /* synthetic */ int[] f115761a;

        static {
            int[] iArr = new int[kl0.values().length];
            try {
                iArr[kl0.f194393h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[kl0.f194392g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f115761a = iArr;
        }
    }

    /* renamed from: A */
    public static final C30949p1 m92201A(InterfaceC53449i1<C30949p1> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: B */
    public static final ManageExternalItemsEntryPointManageItemsAction m92202B(InterfaceC53426d3<ManageExternalItemsEntryPointManageItemsAction> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: C */
    public static final Unit m92203C(C30975y0 c30975y0, Function1 function1, ManageExternalItemsLearnMoreAction manageExternalItemsLearnMoreAction) {
        ManageExternalItemsLearnMoreAction.Analytics analytics;
        c30975y0.m92333q3(true);
        function1.invoke((manageExternalItemsLearnMoreAction == null || (analytics = manageExternalItemsLearnMoreAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m92204D(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction, Function0 function0, Function1 function1, Modifier modifier, C30975y0 c30975y0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92251z(manageExternalItemsEntryPointManageItemsAction, function0, function1, modifier, c30975y0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92205E(final rb0.ManageExternalItemsEntryPointManageItemsAction r19, final gw2.C30949p1 r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30943n1.m92205E(rb0.v0, gw2.p1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m92206F(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction, C30949p1 c30949p1, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1369539179, true, new f(manageExternalItemsEntryPointManageItemsAction)), 3, null);
        List<ManageExternalItemsEntryPointManageItemsAction.Section> listM199098e = manageExternalItemsEntryPointManageItemsAction.m199098e();
        LazyColumn.mo7967j(listM199098e.size(), null, new i(h.f115756d, listM199098e), C76975c.m241306c(-632812321, true, new j(listM199098e, c30949p1)));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m92207G(C30949p1 c30949p1, UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        c30949p1.m92270n(uisPrimeClientSideAnalytics);
        c30949p1.m92268k();
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m92208H(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction, C30949p1 c30949p1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92205E(manageExternalItemsEntryPointManageItemsAction, c30949p1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m92209I(final ManageItemsSubmitButton manageItemsSubmitButton, Modifier modifier, final Function1<? super UisPrimeClientSideAnalytics, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1397268649);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(manageItemsSubmitButton) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1397268649, i16, -1, "com.eg.shareduicomponents.trips.tripItems.external.SubmitItemsButton (ManageItemsSheet.kt:331)");
            }
            C65974h.m207026i(manageItemsSubmitButton.getButton().getTripsUIPrimaryButton(), C2043r1.m7573h(modifier, 0.0f, 1, null), EnumC82438h.f340254h, null, function1, interfaceC3048aMo12172C, (57344 & (i16 << 6)) | 384, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30943n1.m92210J(manageItemsSubmitButton, modifier2, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m92210J(ManageItemsSubmitButton manageItemsSubmitButton, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92209I(manageItemsSubmitButton, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final InterfaceC53449i1<C30949p1> m92217Q(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(965800218);
        if (C3049b.m12463J()) {
            C3049b.m12472S(965800218, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.createViewModel (ManageItemsSheet.kt:343)");
        }
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        C0083j c0083jM209696u = C66892f0.m209696u(interfaceC3048a, 0);
        interfaceC3048a.mo12271u(191265401);
        boolean zMo12268t = interfaceC3048a.mo12268t(contextInputM209675E) | interfaceC3048a.mo12268t(coroutineScope) | interfaceC3048a.mo12268t(tracking) | interfaceC3048a.mo12268t(c0083jM209696u) | interfaceC3048a.mo12268t(manageExternalItemsEntryPointManageItemsAction);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            C30949p1 c30949p1 = new C30949p1(coroutineScope, manageExternalItemsEntryPointManageItemsAction, tracking, contextInputM209675E, interfaceC77835d, c0083jM209696u);
            c30949p1.m92269m(function0);
            objMo12199O2 = C53513x2.m167685f(c30949p1, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1<C30949p1> interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* renamed from: R */
    public static final String m92218R(TripsUIButton tripsUIButton) {
        Icon icon;
        TripsUIButton.Icon icon2 = tripsUIButton.getIcon();
        if (icon2 == null || (icon = icon2.getIcon()) == null) {
            return null;
        }
        return icon.getDescription();
    }

    /* renamed from: S */
    public static final TripsUIButton m92219S(ManageExternalItemsEntryPointManageItemsAction manageExternalItemsEntryPointManageItemsAction) {
        ManageExternalItemsEntryPointManageItemsAction.ToolbarButton toolbarButton = manageExternalItemsEntryPointManageItemsAction.getToolbarButton();
        if (toolbarButton != null) {
            return toolbarButton.getTripsManageExternalItemsSheetToolbarButton().getButton().getTripsUIButton();
        }
        return null;
    }

    /* renamed from: T */
    public static final ManageExternalItemsLearnMoreAction m92220T(ManageExternalItemsEntryPointManageItemsAction.ToolbarButton toolbarButton) {
        return toolbarButton.getTripsManageExternalItemsSheetToolbarButton().getAction().getManageExternalItemsLearnMoreAction();
    }

    /* renamed from: U */
    public static final List<EGDSToolBarActionItem> m92221U(TripsUIButton tripsUIButton, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1029226478);
        if ((i15 & 2) != 0) {
            interfaceC3048a.mo12271u(-673582588);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: gw2.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C30943n1.m92222V();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
        }
        Function0<Unit> function02 = function0;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1029226478, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.getLearnMoreIconAction (ManageItemsSheet.kt:182)");
        }
        List<EGDSToolBarActionItem> listM123518e = tripsUIButton != null ? C41062e.m123518e(new EGDSToolBarActionItem(null, Integer.valueOf(C62963h.m195970k(m92225Y(tripsUIButton), "icon__", C18515R.drawable.icon__info_outline, interfaceC3048a, 48, 0)), null, m92218R(tripsUIButton), null, !tripsUIButton.getDisabled(), function02, 21, null)) : C41063f.m123527n();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123518e;
    }

    /* renamed from: V */
    public static final Unit m92222V() {
        return Unit.f159932a;
    }

    @JvmName
    /* renamed from: W */
    public static final RippleConfiguration m92223W(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1017566349);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1017566349, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.<get-noRippleTheme> (ManageItemsSheet.kt:373)");
        }
        RippleConfiguration rippleConfiguration = new RippleConfiguration(Color.INSTANCE.m13138h(), new RippleAlpha(0.0f, 0.0f, 0.0f, 0.0f), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return rippleConfiguration;
    }

    /* renamed from: X */
    public static final EnumC78664a m92224X(kl0 kl0Var) {
        int i14 = k.f115761a[kl0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC78664a.Off : EnumC78664a.On : EnumC78664a.Indeterminate;
    }

    /* renamed from: Y */
    public static final String m92225Y(TripsUIButton tripsUIButton) {
        Icon icon;
        TripsUIButton.Icon icon2 = tripsUIButton.getIcon();
        if (icon2 == null || (icon = icon2.getIcon()) == null) {
            return null;
        }
        return icon.getToken();
    }

    /* renamed from: o */
    public static final void m92240o(final List<ManageExternalItemsEntryPointManageItemsAction.Section> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48144E5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1744084367);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1744084367, i15, -1, "com.eg.shareduicomponents.trips.tripItems.external.HeaderSpacer (ManageItemsSheet.kt:169)");
            }
            String primary = ((ManageExternalItemsEntryPointManageItemsAction.Section) CollectionsKt.m123361v0(list)).getManageExternalItemsSheetSection().getPrimary();
            Modifier.Companion companion = Modifier.INSTANCE;
            if (primary == null || primary.length() == 0) {
                interfaceC3048aMo12172C.mo12271u(1837883282);
                fM48144E5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(1837884114);
                fM48144E5 = C18518c.f60317a.m48461s5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, fM48144E5), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30943n1.m92241p(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m92241p(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92240o(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92242q(final rb0.ManageExternalItemsCheckboxCard r29, androidx.compose.p019ui.Modifier r30, final kotlin.jvm.functions.Function1<? super gw2.ExternalItem, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30943n1.m92242q(rb0.x, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m92243r(InterfaceC53449i1 interfaceC53449i1, Function1 function1, ManageExternalItemsCheckboxCard manageExternalItemsCheckboxCard, EnumC78664a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(it);
        function1.invoke(new ExternalItem(manageExternalItemsCheckboxCard.getItemId(), manageExternalItemsCheckboxCard.getActionType()));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m92244s(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
        function1.invoke(C18448p.m46219u((EnumC78664a) interfaceC53449i1.getValue()));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m92245t(ManageExternalItemsCheckboxCard manageExternalItemsCheckboxCard, InterfaceC53449i1 interfaceC53449i1, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, manageExternalItemsCheckboxCard.getAccessibility());
        C77035t.m241596C0(clearAndSetSemantics, (EnumC78664a) interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m92246u(ManageExternalItemsCheckboxCard manageExternalItemsCheckboxCard, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92242q(manageExternalItemsCheckboxCard, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0305  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92247v(final i50.TripsUIMessagingCard r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30943n1.m92247v(i50.h, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m92248w(TripsUIMessagingCard tripsUIMessagingCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92247v(tripsUIMessagingCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01d7 A[LOOP:1: B:70:0x01d1->B:72:0x01d7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92249x(rb0.ManageExternalItemsEntryPointManageItemsAction.Section r23, androidx.compose.p019ui.Modifier r24, final kotlin.jvm.functions.Function1<? super gw2.ExternalItem, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30943n1.m92249x(rb0.v0$b, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m92250y(ManageExternalItemsEntryPointManageItemsAction.Section section, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92249x(section, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0176  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92251z(@org.jetbrains.annotations.NotNull final rb0.ManageExternalItemsEntryPointManageItemsAction r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r30, androidx.compose.p019ui.Modifier r31, gw2.C30975y0 r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30943n1.m92251z(rb0.v0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, gw2.y0, androidx.compose.runtime.a, int, int):void");
    }
}
