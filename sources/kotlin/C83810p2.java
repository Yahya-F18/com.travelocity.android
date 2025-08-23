package kotlin;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as1.AnalyticsUiState;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import fs1.C27950c0;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import qs1.AbstractC63015x;
import qs1.NotificationMenuItemModel;
import tr1.C74043a;

/* compiled from: NotificationActionsMenu.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lqs1/x;", "card", "Ltr1/a;", "tracking", "Lkotlin/Function0;", "", "inverseReadStateAction", "deleteNotificationAction", "unsubscribeAction", "Landroidx/compose/ui/Modifier;", "modifier", "d", "(Lqs1/x;Ltr1/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xr1.p2 */
/* loaded from: classes18.dex */
public final class C83810p2 {

    /* compiled from: NotificationActionsMenu.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xr1.p2$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<NotificationMenuItemModel> f345751d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f345752e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f345753f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f345754g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f345755h;

        public a(List<NotificationMenuItemModel> list, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
            this.f345751d = list;
            this.f345752e = interfaceC53449i1;
            this.f345753f = function0;
            this.f345754g = function02;
            this.f345755h = function03;
        }

        /* renamed from: a */
        public final void m263853a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1769890528, i14, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationActionsMenu.<anonymous> (NotificationActionsMenu.kt:58)");
            }
            C27950c0.m83271j(this.f345751d, this.f345752e, this.f345753f, this.f345754g, this.f345755h, interfaceC3048a, 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m263853a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m263849d(@NotNull final AbstractC63015x card, @NotNull final C74043a tracking, @NotNull final Function0<Unit> inverseReadStateAction, @NotNull final Function0<Unit> deleteNotificationAction, @NotNull final Function0<Unit> unsubscribeAction, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(inverseReadStateAction, "inverseReadStateAction");
        Intrinsics.checkNotNullParameter(deleteNotificationAction, "deleteNotificationAction");
        Intrinsics.checkNotNullParameter(unsubscribeAction, "unsubscribeAction");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1690396032);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(inverseReadStateAction) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(deleteNotificationAction) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(unsubscribeAction) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1690396032, i15, -1, "com.eg.shareduicomponents.communicationcenter.legacy.uicomponents.NotificationActionsMenu (NotificationActionsMenu.kt:31)");
            }
            interfaceC3048aMo12172C.mo12271u(149838177);
            C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(149839697);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7587v = C2043r1.m7587v(modifier, C18518c.f60317a.m48444q4(interfaceC3048aMo12172C, C18518c.f60318b));
            C77024i c77024iM241438h = C77024i.m241438h(C77024i.INSTANCE.m241445a());
            interfaceC3048aMo12172C.mo12271u(149844951);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(card) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xr1.m2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83810p2.m263850e(card, interfaceC53449i1, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8470c = C2258n.m8470c(modifierM7587v, true, null, c77024iM241438h, (Function0) objMo12199O2);
            interfaceC3048aMo12172C.mo12271u(149850028);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(card);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: xr1.n2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83810p2.m263851f(card, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8470c, false, (Function1) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18470y.m46501b(C18522g.f60324a.m48534C(interfaceC3048aMo12172C, C18522g.f60325b), EnumC59867a.f237977h, null, null, null, interfaceC3048aMo12172C, 48, 28);
            interfaceC3048aMo12172C.mo12244l();
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241308e(1769890528, true, new a(card.getMenu().m196139e(card.m196151l(), interfaceC3048aMo12172C, 0), interfaceC53449i1, inverseReadStateAction, deleteNotificationAction, unsubscribeAction), interfaceC3048aMo12172C, 54), 0, 5, null), false, false, 6, null);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xr1.o2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83810p2.m263852g(card, tracking, inverseReadStateAction, deleteNotificationAction, unsubscribeAction, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m263850e(AbstractC63015x abstractC63015x, InterfaceC53449i1 interfaceC53449i1, C74043a c74043a) {
        AnalyticsUiState clickAnalytics = abstractC63015x.getMenu().getClickAnalytics();
        if (clickAnalytics != null) {
            c74043a.m233478n(clickAnalytics);
        }
        interfaceC53449i1.setValue(Boolean.TRUE);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m263851f(AbstractC63015x abstractC63015x, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String contentDescription = abstractC63015x.getMenu().getContentDescription();
        if (contentDescription != null) {
            C77035t.m241632d0(semantics, contentDescription);
        }
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m263852g(AbstractC63015x abstractC63015x, C74043a c74043a, Function0 function0, Function0 function02, Function0 function03, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m263849d(abstractC63015x, c74043a, function0, function02, function03, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
