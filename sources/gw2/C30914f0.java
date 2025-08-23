package gw2;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.trips.C18513R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import defpackage.C53404n;
import du3.C23268a;
import gw2.C30918g0;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.reflect.KFunction;
import md0.v44;
import md0.w44;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pb0.SharedUIAndroid_TripManageExternalItemsQuery;
import pc3.EnumC59867a;
import qr1.C62963h;
import rb0.EntryPointCardBottomSection;
import rb0.ManageExternalItemsEntryPointCard;
import rb0.ManageExternalItemsEntryPointEmptyStateAction;
import rb0.ManageExternalItemsEntryPointLinkEmailAction;
import rb0.ManageExternalItemsEntryPointManageItemsAction;
import rb0.ManageExternalItemsEntryPointOnboardingAction;
import rb0.ManageExternalItemsForwardEmailAction;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68032h;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tv2.AbstractC74249l0;
import tv2.C74233d0;
import tv2.C74238g;
import tv2.C74250m;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;
import xv3.InterfaceC84103o0;

/* compiled from: ExternalItemsCard.kt */
@Metadata(m122959d1 = {"\u0000®\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a1\u0010\r\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000f2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0019\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a=\u0010\u001d\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00040\u0016H\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001aC\u0010%\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00040\u00162\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00040#H\u0007¢\u0006\u0004\b%\u0010&\u001a!\u0010'\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b'\u0010(\u001a!\u0010)\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b)\u0010(\u001a%\u0010-\u001a\u00020\u0004*\u00020*2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b-\u0010.\u001a1\u00102\u001a\u00020\u00042\u0006\u0010/\u001a\u00020\u00002\u000e\u00101\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u0001002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b2\u00103\u001a!\u00104\u001a\u00020\u00042\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b4\u00105\u001a!\u00108\u001a\u00020\u00042\u0006\u00107\u001a\u0002062\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b8\u00109\u001a3\u0010@\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010;\u001a\u00020:2\b\b\u0002\u0010=\u001a\u00020<2\b\b\u0002\u0010?\u001a\u00020>¢\u0006\u0004\b@\u0010A\"\u0018\u0010F\u001a\u00020C*\u00020B8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E\"\u0018\u0010K\u001a\u00020H*\u00020G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bI\u0010J\"\u0018\u0010N\u001a\u00020\u0017*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bL\u0010M¨\u0006Q²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010P\u001a\u00020O8\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002"}, m122960d2 = {"", "tripId", "Landroidx/compose/ui/Modifier;", "modifier", "", "B", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lgw2/g0$b;", "manageItemsSheetState", "Lgw2/g0;", "viewModel", "Lcq1/j;", "bottomSheetHelper", "R", "(Landroidx/compose/ui/Modifier;Lgw2/g0$b;Lgw2/g0;Lcq1/j;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "X", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Ln0/i1;", "T", "(Lgw2/g0;Landroidx/compose/runtime/a;I)V", "Lrb0/j1;", "action", "Lkotlin/Function1;", "Lke/l;", "onCloseClick", "d0", "(Landroidx/compose/ui/Modifier;Lcq1/j;Lrb0/j1;Lkotlin/jvm/functions/Function1;)V", "Lrb0/q0;", "linkEmailAction", "g0", "(Landroidx/compose/ui/Modifier;Lcq1/j;Lrb0/q0;Lkotlin/jvm/functions/Function1;)V", "Lrb0/d0;", "card", "Lke/n;", "onImpression", "Lkotlin/Function0;", "onClick", "C", "(Lrb0/d0;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "z", "(Lrb0/d0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "M", "Landroidx/compose/foundation/layout/o1;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "K", "(Landroidx/compose/foundation/layout/o1;Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "primary", "", "secondaries", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "P", "(Lcom/bex/graphqlmodels/egds/fragment/Icon;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lrb0/g;", "section", "s", "(Lrb0/g;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "Lvz2/e;", "batching", "Y", "(Ljava/lang/String;Lwz2/a;Luz2/f;Lvz2/e;)V", "Lmd0/w44;", "Lsb3/c;", "c0", "(Lmd0/w44;)Lsb3/c;", "toEDGSBorder", "Lmd0/v44;", "Lsb3/b;", "b0", "(Lmd0/v44;)Lsb3/b;", "toEDGSBackgroundTheme", "a0", "(Lrb0/j1;)Lke/l;", "onDismissAnalytics", "Lgw2/g0$c;", "state", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gw2.f0 */
/* loaded from: classes2.dex */
public final class C30914f0 {

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ClientSideImpressionEventAnalytics, Unit> {
        public a(Object obj) {
            super(1, obj, C30918g0.class, "logCardImpression", "logCardImpression(Lcom/bex/graphqlmodels/egds/fragment/ClientSideImpressionEventAnalytics;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            m92075r(clientSideImpressionEventAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m92075r(ClientSideImpressionEventAnalytics p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C30918g0) this.receiver).m92093j(p04);
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCardKt$ExternalItemsCard$4$1", m123675f = "ExternalItemsCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: gw2.f0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f115591d;

        /* renamed from: e */
        public final /* synthetic */ Function1<ClientSideImpressionEventAnalytics, Unit> f115592e;

        /* renamed from: f */
        public final /* synthetic */ ManageExternalItemsEntryPointCard f115593f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super ClientSideImpressionEventAnalytics, Unit> function1, ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f115592e = function1;
            this.f115593f = manageExternalItemsEntryPointCard;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f115592e, this.f115593f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f115591d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f115592e.invoke(this.f115593f.getAnalytics().getClientSideImpressionEventAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsEntryPointCard f115594d;

        public c(ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard) {
            this.f115594d = manageExternalItemsEntryPointCard;
        }

        /* renamed from: a */
        public final void m92076a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-86363277, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemsCard.<anonymous> (ExternalItemsCard.kt:278)");
            }
            ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard = this.f115594d;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48120B5 = c18518c.m48120B5(interfaceC3048a, i15);
            float fM48120B52 = c18518c.m48120B5(interfaceC3048a, i15);
            C30914f0.m92074z(manageExternalItemsEntryPointCard, C1998d1.m7351n(companion, c18518c.m48136D5(interfaceC3048a, i15), fM48120B5, c18518c.m48120B5(interfaceC3048a, i15), fM48120B52), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92076a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$d */
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function0<Unit> {
        public d(Object obj) {
            super(0, obj, C30918g0.class, "dismissManageItemsSheet", "dismissManageItemsSheet()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C30918g0) this.receiver).m92089e();
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<ClientSideAnalytics, Unit> {
        public e(Object obj) {
            super(1, obj, C30918g0.class, "logEvent", "logEvent(Lcom/bex/graphqlmodels/egds/fragment/ClientSideAnalytics;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClientSideAnalytics clientSideAnalytics) {
            m92077r(clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m92077r(ClientSideAnalytics clientSideAnalytics) {
            ((C30918g0) this.receiver).m92094k(clientSideAnalytics);
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<ClientSideAnalytics, Unit> {
        public f(Object obj) {
            super(1, obj, C30918g0.class, "dismissMailboxSheet", "dismissMailboxSheet(Lcom/bex/graphqlmodels/egds/fragment/ClientSideAnalytics;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClientSideAnalytics clientSideAnalytics) {
            m92078r(clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m92078r(ClientSideAnalytics p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C30918g0) this.receiver).m92088d(p04);
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$g */
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function0<Unit> {
        public g(Object obj) {
            super(0, obj, C30918g0.class, "dismissManageItemsSheet", "dismissManageItemsSheet()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C30918g0) this.receiver).m92089e();
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$h */
    public /* synthetic */ class h extends FunctionReferenceImpl implements Function1<ClientSideAnalytics, Unit> {
        public h(Object obj) {
            super(1, obj, C30918g0.class, "logEvent", "logEvent(Lcom/bex/graphqlmodels/egds/fragment/ClientSideAnalytics;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClientSideAnalytics clientSideAnalytics) {
            m92079r(clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m92079r(ClientSideAnalytics clientSideAnalytics) {
            ((C30918g0) this.receiver).m92094k(clientSideAnalytics);
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$i */
    public /* synthetic */ class i extends FunctionReferenceImpl implements Function0<Unit> {
        public i(Object obj) {
            super(0, obj, C30918g0.class, "dismissManageItemsSheet", "dismissManageItemsSheet()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C30918g0) this.receiver).m92089e();
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function1<ClientSideAnalytics, Unit> {
        public j(Object obj) {
            super(1, obj, C30918g0.class, "logEvent", "logEvent(Lcom/bex/graphqlmodels/egds/fragment/ClientSideAnalytics;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClientSideAnalytics clientSideAnalytics) {
            m92080r(clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m92080r(ClientSideAnalytics clientSideAnalytics) {
            ((C30918g0) this.receiver).m92094k(clientSideAnalytics);
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$k */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function1<ClientSideAnalytics, Unit> {
        public k(Object obj) {
            super(1, obj, C30918g0.class, "dismissMailboxSheet", "dismissMailboxSheet(Lcom/bex/graphqlmodels/egds/fragment/ClientSideAnalytics;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClientSideAnalytics clientSideAnalytics) {
            m92081r(clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m92081r(ClientSideAnalytics p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C30918g0) this.receiver).m92088d(p04);
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$l */
    public /* synthetic */ class l {

        /* renamed from: a */
        public static final /* synthetic */ int[] f115595a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f115596b;

        static {
            int[] iArr = new int[w44.values().length];
            try {
                iArr[w44.f205254g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[w44.f205255h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f115595a = iArr;
            int[] iArr2 = new int[v44.values().length];
            try {
                iArr2[v44.f204559k.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[v44.f204562n.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f115596b = iArr2;
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$m */
    public static final class m implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManageExternalItemsForwardEmailAction f115597d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f115598e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f115599f;

        public m(ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction, Function0<Unit> function0, Modifier modifier) {
            this.f115597d = manageExternalItemsForwardEmailAction;
            this.f115598e = function0;
            this.f115599f = modifier;
        }

        /* renamed from: a */
        public final void m92082a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1155541554, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.showForwardEmailSheet.<anonymous> (ExternalItemsCard.kt:203)");
            }
            C30957s0.m92293n(this.f115597d, C2733e2.m10779j(EnumC2743g2.Expanded, null, null, true, interfaceC3048a, 3078, 6), this.f115598e, this.f115599f, null, interfaceC3048a, C2738f2.f14586e << 3, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92082a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gw2.f0$n */
    public /* synthetic */ class n extends FunctionReferenceImpl implements Function0<Unit> {
        public n(Object obj) {
            super(0, obj, C20475j.class, "hide", "hide()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((C20475j) this.receiver).m59708g();
        }
    }

    /* compiled from: ExternalItemsCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: gw2.f0$o */
    public static final class o implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f115600d;

        /* renamed from: e */
        public final /* synthetic */ ManageExternalItemsEntryPointLinkEmailAction f115601e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f115602f;

        /* renamed from: g */
        public final /* synthetic */ Function1<ClientSideAnalytics, Unit> f115603g;

        /* compiled from: ExternalItemsCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: gw2.f0$o$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, C20475j.class, "hide", "hide()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((C20475j) this.receiver).m59708g();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public o(C20475j c20475j, ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailAction, Modifier modifier, Function1<? super ClientSideAnalytics, Unit> function1) {
            this.f115600d = c20475j;
            this.f115601e = manageExternalItemsEntryPointLinkEmailAction;
            this.f115602f = modifier;
            this.f115603g = function1;
        }

        /* renamed from: a */
        public final void m92083a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(956428972, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.showMailBoxSheet.<anonymous> (ExternalItemsCard.kt:228)");
            }
            C20475j c20475j = this.f115600d;
            interfaceC3048a.mo12271u(-2058793618);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c20475j);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(c20475j);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C30929j.m92174k(this.f115601e, C2733e2.m10779j(EnumC2743g2.Expanded, null, null, true, interfaceC3048a, 3078, 6), this.f115602f, (Function0) ((KFunction) objMo12199O), this.f115603g, interfaceC3048a, C2738f2.f14586e << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m92083a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m92015A(ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92074z(manageExternalItemsEntryPointCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:57:? A[RETURN, SYNTHETIC] */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92016B(@org.jetbrains.annotations.NotNull final java.lang.String r16, androidx.compose.p019ui.Modifier r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30914f0.m92016B(java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:99:? A[RETURN, SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92017C(@org.jetbrains.annotations.NotNull final rb0.ManageExternalItemsEntryPointCard r22, androidx.compose.p019ui.Modifier r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.ClientSideImpressionEventAnalytics, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30914f0.m92017C(rb0.d0, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final C30918g0 m92018D(InterfaceC53449i1<C30918g0> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: E */
    public static final C30918g0.c m92019E(InterfaceC53426d3<? extends C30918g0.c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: F */
    public static final C30918g0.b m92020F(InterfaceC53426d3<? extends C30918g0.b> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: G */
    public static final Unit m92021G(ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
        C77035t.m241632d0(clearAndSetSemantics, manageExternalItemsEntryPointCard.getAccessibility());
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m92022H(ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92017C(manageExternalItemsEntryPointCard, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m92023I(InterfaceC53449i1 interfaceC53449i1) {
        m92018D(interfaceC53449i1).m92087c();
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m92024J(String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92016B(str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:81:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92025K(final androidx.compose.foundation.layout.InterfaceC2035o1 r23, com.bex.graphqlmodels.egds.fragment.Icon r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30914f0.m92025K(androidx.compose.foundation.layout.o1, com.bex.graphqlmodels.egds.fragment.Icon, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m92026L(InterfaceC2035o1 interfaceC2035o1, Icon icon, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92025K(interfaceC2035o1, icon, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92027M(final rb0.ManageExternalItemsEntryPointCard r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30914f0.m92027M(rb0.d0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m92028N(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m92029O(ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92027M(manageExternalItemsEntryPointCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final void m92030P(final Icon icon, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(601910097);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(icon) ? 4 : 2) | i14;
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
                C3049b.m12472S(601910097, i16, -1, "com.eg.shareduicomponents.trips.tripItems.external.RightGraphic (ExternalItemsCard.kt:385)");
            }
            C18470y.m46503d(C62963h.m195970k(icon.getToken(), "icon__", C18513R.drawable.icon__chevron_right, interfaceC3048aMo12172C, 48, 0), EnumC59867a.f237977h, C2043r1.m7587v(modifier, C18518c.f60317a.m48247R4(interfaceC3048aMo12172C, C18518c.f60318b)), null, C68032h.m213511b(icon.getTheme()).m187179b(interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 48, 8);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30914f0.m92031Q(icon, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Q */
    public static final Unit m92031Q(Icon icon, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92030P(icon, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m92032R(Modifier modifier, final C30918g0.b bVar, final C30918g0 c30918g0, final C20475j c20475j, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1579835166);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(bVar) : interfaceC3048aMo12172C.mo12203Q(bVar) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c30918g0) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier2 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1579835166, i16, -1, "com.eg.shareduicomponents.trips.tripItems.external.ShowManageExternalItemsSheet (ExternalItemsCard.kt:124)");
            }
            if (bVar instanceof C30918g0.b.Onboarding) {
                interfaceC3048aMo12172C.mo12271u(-491512658);
                interfaceC3048aMo12172C.mo12271u(-985684386);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c30918g0);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new d(c30918g0);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                KFunction kFunction = (KFunction) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                ManageExternalItemsEntryPointOnboardingAction action = ((C30918g0.b.Onboarding) bVar).getAction();
                interfaceC3048aMo12172C.mo12271u(-985680785);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c30918g0);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new e(c30918g0);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C30924h2.m92117K(action, (Function0) kFunction, modifier2, (Function1) ((KFunction) objMo12199O2), null, interfaceC3048a2, (i16 << 6) & 896, 16);
                modifier = modifier2;
                interfaceC3048a2.mo12262r();
            } else {
                modifier = modifier2;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                if (bVar instanceof C30918g0.b.LinkEmail) {
                    interfaceC3048a2.mo12271u(-985678079);
                    ManageExternalItemsEntryPointLinkEmailAction action2 = ((C30918g0.b.LinkEmail) bVar).getAction();
                    interfaceC3048a2.mo12271u(-985673254);
                    boolean zMo12203Q3 = interfaceC3048a2.mo12203Q(c30918g0);
                    Object objMo12199O3 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new f(c30918g0);
                        interfaceC3048a2.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a2.mo12262r();
                    m92056h0(null, c20475j, action2, (Function1) ((KFunction) objMo12199O3), 1, null);
                    interfaceC3048a2.mo12262r();
                } else if (bVar instanceof C30918g0.b.ManageItems) {
                    interfaceC3048a2.mo12271u(-491002770);
                    interfaceC3048a2.mo12271u(-985668930);
                    boolean zMo12203Q4 = interfaceC3048a2.mo12203Q(c30918g0);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new g(c30918g0);
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    KFunction kFunction2 = (KFunction) objMo12199O4;
                    interfaceC3048a2.mo12262r();
                    ManageExternalItemsEntryPointManageItemsAction action3 = ((C30918g0.b.ManageItems) bVar).getAction();
                    interfaceC3048a2.mo12271u(-985665329);
                    boolean zMo12203Q5 = interfaceC3048a2.mo12203Q(c30918g0);
                    Object objMo12199O5 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q5 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new h(c30918g0);
                        interfaceC3048a2.mo12187I(objMo12199O5);
                    }
                    interfaceC3048a2.mo12262r();
                    C30943n1.m92251z(action3, (Function0) kFunction2, (Function1) ((KFunction) objMo12199O5), null, null, interfaceC3048a2, 0, 24);
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2 = interfaceC3048a2;
                } else if (bVar instanceof C30918g0.b.EmptyState) {
                    interfaceC3048a2.mo12271u(-490769681);
                    interfaceC3048a2.mo12271u(-985661442);
                    boolean zMo12203Q6 = interfaceC3048a2.mo12203Q(c30918g0);
                    Object objMo12199O6 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q6 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O6 = new i(c30918g0);
                        interfaceC3048a2.mo12187I(objMo12199O6);
                    }
                    KFunction kFunction3 = (KFunction) objMo12199O6;
                    interfaceC3048a2.mo12262r();
                    ManageExternalItemsEntryPointEmptyStateAction action4 = ((C30918g0.b.EmptyState) bVar).getAction();
                    interfaceC3048a2.mo12271u(-985657841);
                    boolean zMo12203Q7 = interfaceC3048a2.mo12203Q(c30918g0);
                    Object objMo12199O7 = interfaceC3048a2.mo12199O();
                    if (zMo12203Q7 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O7 = new j(c30918g0);
                        interfaceC3048a2.mo12187I(objMo12199O7);
                    }
                    interfaceC3048a2.mo12262r();
                    interfaceC3048a2 = interfaceC3048a2;
                    C53404n.m167337d(action4, (Function0) kFunction3, null, (Function1) ((KFunction) objMo12199O7), interfaceC3048a2, 0, 4);
                    interfaceC3048a2.mo12262r();
                } else {
                    interfaceC3048a2 = interfaceC3048a2;
                    if (bVar instanceof C30918g0.b.ForwardEmail) {
                        interfaceC3048a2.mo12271u(-985655043);
                        ManageExternalItemsForwardEmailAction action5 = ((C30918g0.b.ForwardEmail) bVar).getAction();
                        interfaceC3048a2.mo12271u(-985650342);
                        boolean zMo12203Q8 = interfaceC3048a2.mo12203Q(c30918g0);
                        Object objMo12199O8 = interfaceC3048a2.mo12199O();
                        if (zMo12203Q8 || objMo12199O8 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O8 = new k(c30918g0);
                            interfaceC3048a2.mo12187I(objMo12199O8);
                        }
                        interfaceC3048a2.mo12262r();
                        m92050e0(null, c20475j, action5, (Function1) ((KFunction) objMo12199O8), 1, null);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(-985648480);
                        interfaceC3048a2.mo12262r();
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier3 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30914f0.m92033S(modifier3, bVar, c30918g0, c20475j, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m92033S(Modifier modifier, C30918g0.b bVar, C30918g0 c30918g0, C20475j c20475j, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92032R(modifier, bVar, c30918g0, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m92034T(final C30918g0 c30918g0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1402934709);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c30918g0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1402934709, i15, -1, "com.eg.shareduicomponents.trips.tripItems.external.SubscribeToRefreshSignals (ExternalItemsCard.kt:181)");
            }
            KClass[] kClassArr = {Reflection.m123839c(C74233d0.class), Reflection.m123839c(C74250m.class)};
            interfaceC3048aMo12172C.mo12271u(-1087385720);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c30918g0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: gw2.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C30914f0.m92035U(c30918g0, (AbstractC74249l0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C74238g.m233964b(kClassArr, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30914f0.m92036V(c30918g0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final Unit m92035U(C30918g0 c30918g0, AbstractC74249l0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c30918g0.m92090f(true);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m92036V(C30918g0 c30918g0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m92034T(c30918g0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final InterfaceC53449i1<C30918g0> m92038X(String str, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-365802739);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-365802739, i14, -1, "com.eg.shareduicomponents.trips.tripItems.external.createViewModel (ExternalItemsCard.kt:162)");
        }
        InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        SharedUIAndroid_TripManageExternalItemsQuery sharedUIAndroid_TripManageExternalItemsQuery = new SharedUIAndroid_TripManageExternalItemsQuery(C66892f0.m209675E(interfaceC3048a, 0), str);
        InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(null, false, false, "ExternalItemsCardViewModel", interfaceC3048a, 3072, 7);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
        interfaceC3048a.mo12271u(191062437);
        boolean zMo12268t = interfaceC3048a.mo12268t(sharedUIAndroid_TripManageExternalItemsQuery) | interfaceC3048a.mo12268t(tracking) | interfaceC3048a.mo12268t(interfaceC0087nM209701z) | interfaceC3048a.mo12268t(coroutineScope);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = C53513x2.m167685f(new C30918g0(coroutineScope, tracking, sharedUIAndroid_TripManageExternalItemsQuery, null, null, interfaceC0087nM209701z, 24, null), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        InterfaceC53449i1<C30918g0> interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53449i1;
    }

    /* renamed from: Y */
    public static final void m92039Y(@NotNull String tripId, @NotNull EnumC81214a cacheStrategy, @NotNull EnumC76865f fetchStrategy, @NotNull AbstractC78634e batching) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(cacheStrategy, "cacheStrategy");
        Intrinsics.checkNotNullParameter(fetchStrategy, "fetchStrategy");
        Intrinsics.checkNotNullParameter(batching, "batching");
        C66892f0.m209688m(batching, false, false, 6, null).mo241L2(new SharedUIAndroid_TripManageExternalItemsQuery(C66892f0.m209689n().contextInput(), tripId), cacheStrategy, fetchStrategy, true);
    }

    /* renamed from: Z */
    public static /* synthetic */ void m92040Z(String str, EnumC81214a enumC81214a, EnumC76865f enumC76865f, AbstractC78634e abstractC78634e, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC81214a = EnumC81214a.f335356f;
        }
        if ((i14 & 4) != 0) {
            enumC76865f = EnumC76865f.f311913e;
        }
        if ((i14 & 8) != 0) {
            abstractC78634e = AbstractC78634e.b.f322201b;
        }
        m92039Y(str, enumC81214a, enumC76865f, abstractC78634e);
    }

    /* renamed from: a0 */
    public static final ClientSideAnalytics m92042a0(ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction) {
        return manageExternalItemsForwardEmailAction.getToolbarWrapper().getForwardEmailSheetToolbarWrapper().getToolbar().getTripsUISheetToolbar().getCloseAnalytics().getClientSideAnalytics();
    }

    /* renamed from: b0 */
    public static final EnumC68177b m92044b0(v44 v44Var) {
        int i14 = l.f115596b[v44Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC68177b.f272713e : EnumC68177b.f272714f : EnumC68177b.f272722n;
    }

    /* renamed from: c0 */
    public static final EnumC68178c m92046c0(w44 w44Var) {
        int i14 = l.f115595a[w44Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? EnumC68178c.f272727d : EnumC68178c.f272728e : EnumC68178c.f272730g;
    }

    /* renamed from: d0 */
    public static final void m92048d0(@NotNull Modifier modifier, @NotNull final C20475j bottomSheetHelper, @NotNull final ManageExternalItemsForwardEmailAction action, @NotNull final Function1<? super ClientSideAnalytics, Unit> onCloseClick) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(bottomSheetHelper, "bottomSheetHelper");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        Function0 function0 = new Function0() { // from class: gw2.d0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C30914f0.m92052f0(bottomSheetHelper, onCloseClick, action);
            }
        };
        C20475j.m59705i(bottomSheetHelper, new BottomSheetDialogData(function0, C76975c.m241306c(-1155541554, true, new m(action, function0, modifier)), 0, 4, null), false, false, 6, null);
    }

    /* renamed from: e0 */
    public static /* synthetic */ void m92050e0(Modifier modifier, C20475j c20475j, ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        m92048d0(modifier, c20475j, manageExternalItemsForwardEmailAction, function1);
    }

    /* renamed from: f0 */
    public static final Unit m92052f0(C20475j c20475j, Function1 function1, ManageExternalItemsForwardEmailAction manageExternalItemsForwardEmailAction) {
        c20475j.m59708g();
        function1.invoke(m92042a0(manageExternalItemsForwardEmailAction));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m92054g0(@NotNull Modifier modifier, @NotNull C20475j bottomSheetHelper, @NotNull ManageExternalItemsEntryPointLinkEmailAction linkEmailAction, @NotNull Function1<? super ClientSideAnalytics, Unit> onCloseClick) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(bottomSheetHelper, "bottomSheetHelper");
        Intrinsics.checkNotNullParameter(linkEmailAction, "linkEmailAction");
        Intrinsics.checkNotNullParameter(onCloseClick, "onCloseClick");
        C20475j.m59705i(bottomSheetHelper, new BottomSheetDialogData(new n(bottomSheetHelper), C76975c.m241306c(956428972, true, new o(bottomSheetHelper, linkEmailAction, modifier, onCloseClick)), 0, 4, null), false, false, 6, null);
    }

    /* renamed from: h0 */
    public static /* synthetic */ void m92056h0(Modifier modifier, C20475j c20475j, ManageExternalItemsEntryPointLinkEmailAction manageExternalItemsEntryPointLinkEmailAction, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            modifier = Modifier.INSTANCE;
        }
        m92054g0(modifier, c20475j, manageExternalItemsEntryPointLinkEmailAction, function1);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92067s(final rb0.EntryPointCardBottomSection r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30914f0.m92067s(rb0.g, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m92068t(EntryPointCardBottomSection entryPointCardBottomSection, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, entryPointCardBottomSection.getText());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m92069u(EntryPointCardBottomSection entryPointCardBottomSection, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92067s(entryPointCardBottomSection, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m92070v(final java.lang.String r23, final java.util.List<java.lang.String> r24, androidx.compose.p019ui.Modifier r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: gw2.C30914f0.m92070v(java.lang.String, java.util.List, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m92071w(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m92072x(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m92073y(String str, List list, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m92070v(str, list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m92074z(final ManageExternalItemsEntryPointCard manageExternalItemsEntryPointCard, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(277415973);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(manageExternalItemsEntryPointCard) ? 4 : 2) | i14;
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
                C3049b.m12472S(277415973, i16, -1, "com.eg.shareduicomponents.trips.tripItems.external.ExternalItemCardContent (ExternalItemsCard.kt:297)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C2043r1.m7561E(modifier, null, false, 3, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            m92027M(manageExternalItemsEntryPointCard, null, interfaceC3048aMo12172C, i16 & 14, 2);
            ManageExternalItemsEntryPointCard.BottomSection bottomSection = manageExternalItemsEntryPointCard.getBottomSection();
            interfaceC3048aMo12172C.mo12271u(1802681873);
            if (bottomSection != null) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48183J4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                m92067s(bottomSection.getEntryPointCardBottomSection(), null, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: gw2.c0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C30914f0.m92015A(manageExternalItemsEntryPointCard, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
