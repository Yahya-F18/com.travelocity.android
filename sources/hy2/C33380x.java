package hy2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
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
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import hy2.C33380x;
import io.ably.lib.transport.Defaults;
import iy2.C35793b;
import iy2.C35794c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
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
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71323b;
import p607t1.C71326e;
import p638uc.AiAgentEntryPointFragment;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import rz2.C66903q;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import sc.AiAgentEntryPointQuery;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import w12.EnumC78671a;

/* compiled from: AiAgentBanner.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\u001aK\u0010\f\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\f\u0010\r\u001a]\u0010\u0012\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001aI\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a]\u0010\u0016\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0018\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a#\u0010\u001b\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u001a\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0005H\u0001¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u000f\u0010\u001e\u001a\u00020\nH\u0001¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lsc/a$c;", "state", "Ln0/i1;", "", "selectedSuggestionState", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onAction", "m", "(Ln0/d3;Ln0/i1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "isHcom", "Ltz2/v;", "tracking", "p", "(Landroidx/compose/ui/Modifier;Ln0/d3;ZLn0/i1;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "x", "(Landroidx/compose/ui/Modifier;ZLn0/i1;Lkotlin/jvm/functions/Function0;Ltz2/v;Landroidx/compose/runtime/a;II)V", "s", "(Landroidx/compose/ui/Modifier;Ln0/d3;ZLn0/i1;Lkotlin/jvm/functions/Function0;Ltz2/v;Landroidx/compose/runtime/a;II)V", "C", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "E", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "A", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hy2.x */
/* loaded from: classes2.dex */
public final class C33380x {

    /* compiled from: AiAgentBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f125854d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f125855e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f125856f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f125857g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AiAgentEntryPointQuery.Data>> f125858h;

        /* renamed from: i */
        public final /* synthetic */ boolean f125859i;

        /* compiled from: AiAgentBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hy2.x$a$a, reason: collision with other inner class name */
        public static final class C89771a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<AiAgentEntryPointQuery.Data>> f125860d;

            /* renamed from: e */
            public final /* synthetic */ Modifier f125861e;

            /* renamed from: f */
            public final /* synthetic */ boolean f125862f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<String> f125863g;

            /* renamed from: h */
            public final /* synthetic */ Function0<Unit> f125864h;

            /* JADX WARN: Multi-variable type inference failed */
            public C89771a(InterfaceC53426d3<? extends AbstractC76863d<AiAgentEntryPointQuery.Data>> interfaceC53426d3, Modifier modifier, boolean z14, InterfaceC53449i1<String> interfaceC53449i1, Function0<Unit> function0) {
                this.f125860d = interfaceC53426d3;
                this.f125861e = modifier;
                this.f125862f = z14;
                this.f125863g = interfaceC53449i1;
                this.f125864h = function0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m98891h(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m98892g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                AiAgentEntryPointQuery.AiAgentEntryPointQuery aiAgentEntryPointQuery;
                AiAgentEntryPointQuery.AiAgentEntryPointQuery aiAgentEntryPointQuery2;
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-518793206, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentBannerLoadedContents.<anonymous>.<anonymous> (AiAgentBanner.kt:251)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                AiAgentEntryPointFragment aiAgentEntryPointFragment = null;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048a.mo12271u(574083751);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hy2.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33380x.a.C89771a.m98891h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
                InterfaceC53426d3<AbstractC76863d<AiAgentEntryPointQuery.Data>> interfaceC53426d3 = this.f125860d;
                Modifier modifier = this.f125861e;
                boolean z14 = this.f125862f;
                InterfaceC53449i1<String> interfaceC53449i1 = this.f125863g;
                Function0<Unit> function0 = this.f125864h;
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                AiAgentEntryPointQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
                AiAgentEntryPointFragment aiAgentEntryPointFragment2 = (dataMo240752a == null || (aiAgentEntryPointQuery2 = dataMo240752a.getAiAgentEntryPointQuery()) == null) ? null : aiAgentEntryPointQuery2.getAiAgentEntryPointFragment();
                interfaceC3048a.mo12271u(-1803256685);
                if (aiAgentEntryPointFragment2 != null) {
                    Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                    int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7561E);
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
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                    if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                        interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                        interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48517z5(interfaceC3048a, i15), 0.0f, 8, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
                    Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    Modifier modifierM7561E2 = C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a3 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                    int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM7561E2);
                    Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a4);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7539a3, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                    if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                        interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                        interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                    Modifier modifierM7561E3 = C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null);
                    InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
                    int iM167445a5 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM7561E3);
                    Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a5);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7537b2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
                    if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                        interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                        interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
                    C33380x.m98857C(null, interfaceC3048a, 0, 1);
                    C33380x.m98859E(null, aiAgentEntryPointFragment2.getAgentName().getEgdsSpannableText().getText(), interfaceC3048a, 0, 1);
                    interfaceC3048a.mo12244l();
                    Modifier modifierM7350m = C1998d1.m7350m(companion, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a4 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                    int iM167445a6 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i6 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f6 = C3093f.m12883f(interfaceC3048a, modifierM7350m);
                    Function0<InterfaceC3377c> function0M14357a6 = companion3.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a6);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a6 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC3321k0M7539a4, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a6, interfaceC53486rMo12239i6, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b6 = companion3.m14358b();
                    if (interfaceC3048aM167455a6.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a6.mo12199O(), Integer.valueOf(iM167445a6))) {
                        interfaceC3048aM167455a6.mo12187I(Integer.valueOf(iM167445a6));
                        interfaceC3048aM167455a6.mo12235g(Integer.valueOf(iM167445a6), function2M14358b6);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a6, modifierM12883f6, companion3.m14362f());
                    int size = aiAgentEntryPointFragment2.m236579c().size();
                    String str = "";
                    for (int i16 = 0; i16 < size; i16++) {
                        str = str + (i16 == 0 ? aiAgentEntryPointFragment2.m236579c().get(i16).getEgdsSpannableText().getText() : "\n" + aiAgentEntryPointFragment2.m236579c().get(i16).getEgdsSpannableText().getText());
                    }
                    C33380x.m98855A(null, str, interfaceC3048a, 0, 1);
                    interfaceC3048a.mo12244l();
                    interfaceC3048a.mo12244l();
                    interfaceC3048a.mo12244l();
                    interfaceC3048a.mo12244l();
                    AiAgentEntryPointQuery.Data dataMo240752a2 = interfaceC53426d3.getValue().mo240752a();
                    if (dataMo240752a2 != null && (aiAgentEntryPointQuery = dataMo240752a2.getAiAgentEntryPointQuery()) != null) {
                        aiAgentEntryPointFragment = aiAgentEntryPointQuery.getAiAgentEntryPointFragment();
                    }
                    C33337m0.m98684l(z14, interfaceC53449i1, null, aiAgentEntryPointFragment, function0, interfaceC3048a, 0, 4);
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m98892g(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<String> interfaceC53449i1, Function0<Unit> function0, InterfaceC53426d3<? extends AbstractC76863d<AiAgentEntryPointQuery.Data>> interfaceC53426d3, boolean z14) {
            this.f125854d = modifier;
            this.f125855e = interfaceC74590v;
            this.f125856f = interfaceC53449i1;
            this.f125857g = function0;
            this.f125858h = interfaceC53426d3;
            this.f125859i = z14;
        }

        /* renamed from: h */
        public static final Unit m98888h(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98852d(), null, 2, null);
            interfaceC53449i1.setValue("");
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m98889g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1073534776, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentBannerLoadedContents.<anonymous> (AiAgentBanner.kt:240)");
            }
            EnumC68177b enumC68177b = EnumC68177b.f272722n;
            Modifier modifierM7573h = C2043r1.m7573h(this.f125854d, 0.0f, 1, null);
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            interfaceC3048a.mo12271u(-157592);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f125855e) | interfaceC3048a.mo12268t(this.f125856f) | interfaceC3048a.mo12268t(this.f125857g);
            final InterfaceC74590v interfaceC74590v = this.f125855e;
            final InterfaceC53449i1<String> interfaceC53449i1 = this.f125856f;
            final Function0<Unit> function0 = this.f125857g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hy2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33380x.a.m98888h(interfaceC74590v, interfaceC53449i1, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46020j(false, modifierM7573h, (Function0) objMo12199O, enumC68177b, enumC68178c, false, false, false, null, null, C76975c.m241308e(-518793206, true, new C89771a(this.f125858h, this.f125854d, this.f125859i, this.f125856f, this.f125857g), interfaceC3048a, 54), interfaceC3048a, 27654, 6, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m98889g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AiAgentBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hy2.x$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f125865d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f125866e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<String> f125867f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f125868g;

        /* renamed from: h */
        public final /* synthetic */ boolean f125869h;

        /* compiled from: AiAgentBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: hy2.x$b$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ boolean f125870d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<String> f125871e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f125872f;

            /* renamed from: g */
            public final /* synthetic */ Modifier f125873g;

            public a(boolean z14, InterfaceC53449i1<String> interfaceC53449i1, Function0<Unit> function0, Modifier modifier) {
                this.f125870d = z14;
                this.f125871e = interfaceC53449i1;
                this.f125872f = function0;
                this.f125873g = modifier;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m98897h(InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m98898g(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-467715140, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentBannerStaticContents.<anonymous>.<anonymous> (AiAgentBanner.kt:185)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                interfaceC3048a.mo12271u(363751152);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: hy2.z
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C33380x.b.a.m98897h((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null);
                boolean z14 = this.f125870d;
                InterfaceC53449i1<String> interfaceC53449i1 = this.f125871e;
                Function0<Unit> function0 = this.f125872f;
                Modifier modifier = this.f125873g;
                C2008g c2008g = C2008g.f10113a;
                C2008g.m mVarM7427h = c2008g.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48517z5(interfaceC3048a, i15), 0.0f, 8, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null);
                InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
                int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7561E);
                Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a3);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                    interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                    interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                }
                C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                Modifier modifierM7561E2 = C2043r1.m7561E(C2043r1.m7573h(modifier, 0.0f, 1, null), null, false, 3, null);
                InterfaceC3321k0 interfaceC3321k0M7537b2 = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM7561E2);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b2, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                C33380x.m98857C(null, interfaceC3048a, 0, 1);
                C33380x.m98859E(null, null, interfaceC3048a, 0, 3);
                interfaceC3048a.mo12244l();
                C33380x.m98855A(C1998d1.m7350m(companion, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 1, null), z14 ? "Make plans. Get help.\nJust ask." : "Get inspired. Make plans.\nJust ask.", interfaceC3048a, 0, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                C33337m0.m98684l(z14, interfaceC53449i1, null, null, function0, interfaceC3048a, 0, 12);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48120B5(interfaceC3048a, i15)), interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m98898g(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(Modifier modifier, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<String> interfaceC53449i1, Function0<Unit> function0, boolean z14) {
            this.f125865d = modifier;
            this.f125866e = interfaceC74590v;
            this.f125867f = interfaceC53449i1;
            this.f125868g = function0;
            this.f125869h = z14;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m98894h(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, Function0 function0) {
            InterfaceC74590v.a.m234668b(interfaceC74590v, C33379w2.m98852d(), null, 2, null);
            interfaceC53449i1.setValue("");
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m98895g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(974222074, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentBannerStaticContents.<anonymous> (AiAgentBanner.kt:174)");
            }
            EnumC68177b enumC68177b = EnumC68177b.f272722n;
            Modifier modifierM7573h = C2043r1.m7573h(this.f125865d, 0.0f, 1, null);
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            interfaceC3048a.mo12271u(-1658691023);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f125866e) | interfaceC3048a.mo12268t(this.f125867f) | interfaceC3048a.mo12268t(this.f125868g);
            final InterfaceC74590v interfaceC74590v = this.f125866e;
            final InterfaceC53449i1<String> interfaceC53449i1 = this.f125867f;
            final Function0<Unit> function0 = this.f125868g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: hy2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33380x.b.m98894h(interfaceC74590v, interfaceC53449i1, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46020j(false, modifierM7573h, (Function0) objMo12199O, enumC68177b, enumC68178c, false, false, false, null, null, C76975c.m241308e(-467715140, true, new a(this.f125869h, this.f125867f, this.f125868g, this.f125865d), interfaceC3048a, 54), interfaceC3048a, 27654, 6, 992);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m98895g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m98855A(Modifier modifier, @NotNull final String text, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final Modifier modifier2;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1474981155);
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
            i16 |= interfaceC3048aMo12172C.mo12268t(text) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            modifier2 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1474981155, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentHeading (AiAgentBanner.kt:356)");
            }
            C18400a1.m45686b(text, AbstractC52077e.b.f208165b, modifier2, null, true, null, null, 0, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 24576 | (AbstractC52077e.b.f208174k << 3) | ((i16 << 6) & 896), 232);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33380x.m98856B(modifier2, text, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m98856B(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m98855A(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m98857C(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2089009795);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(2089009795, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentIcon (AiAgentBanner.kt:314)");
            }
            float f14 = (float) 8.1d;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6777c(C2043r1.m7587v(modifier3, C42759h.m134762p(24)), C35794c.m107047c(interfaceC3048aMo12172C, 0).getInfo(), C2329e.m8722f(C42759h.m134762p(f14), C42759h.m134762p(f14), C42759h.m134762p(f14), 0.0f, 8, null)), "AI Agent Logo");
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C18470y.m46502c(C71326e.m223049c(C18515R.drawable.icon__ai, interfaceC3048aMo12172C, 0), EnumC59867a.f237976g, C71323b.m223039a(C18515R.color.neutral__white, interfaceC3048aMo12172C, 0), C2043r1.m7587v(C2024l.f10204a.mo7508d(modifier3, companion.m12802e()), C42759h.m134762p((float) 13.7d)), null, interfaceC3048aMo12172C, 48, 16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33380x.m98858D(modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m98858D(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98857C(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98859E(androidx.compose.p019ui.Modifier r19, java.lang.String r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) throws android.content.res.Resources.NotFoundException {
        /*
            r0 = r22
            r1 = r23
            r2 = 91185044(0x56f5f94, float:1.1255281E-35)
            r3 = r21
            androidx.compose.runtime.a r11 = r3.mo12172C(r2)
            r3 = r1 & 1
            if (r3 == 0) goto L17
            r4 = r0 | 6
            r5 = r4
            r4 = r19
            goto L2b
        L17:
            r4 = r0 & 6
            if (r4 != 0) goto L28
            r4 = r19
            boolean r5 = r11.mo12268t(r4)
            if (r5 == 0) goto L25
            r5 = 4
            goto L26
        L25:
            r5 = 2
        L26:
            r5 = r5 | r0
            goto L2b
        L28:
            r4 = r19
            r5 = r0
        L2b:
            r6 = r1 & 2
            if (r6 == 0) goto L34
            r5 = r5 | 48
        L31:
            r7 = r20
            goto L46
        L34:
            r7 = r0 & 48
            if (r7 != 0) goto L31
            r7 = r20
            boolean r8 = r11.mo12268t(r7)
            if (r8 == 0) goto L43
            r8 = 32
            goto L45
        L43:
            r8 = 16
        L45:
            r5 = r5 | r8
        L46:
            r8 = r5 & 19
            r9 = 18
            if (r8 != r9) goto L59
            boolean r8 = r11.mo12229d()
            if (r8 != 0) goto L53
            goto L59
        L53:
            r11.mo12256p()
            r14 = r4
            r3 = r7
            goto La9
        L59:
            if (r3 == 0) goto L5f
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.p019ui.Modifier.INSTANCE
            r12 = r3
            goto L60
        L5f:
            r12 = r4
        L60:
            if (r6 == 0) goto L65
            java.lang.String r3 = "AI Agent"
            goto L66
        L65:
            r3 = r7
        L66:
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto L72
            r4 = -1
            java.lang.String r6 = "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentSmallHeading (AiAgentBanner.kt:343)"
            androidx.compose.runtime.C3049b.m12472S(r2, r5, r4, r6)
        L72:
            com.expediagroup.egds.tokens.c r2 = com.expediagroup.egds.tokens.C18518c.f60317a
            int r4 = com.expediagroup.egds.tokens.C18518c.f60318b
            float r13 = r2.m48112A5(r11, r4)
            r17 = 14
            r18 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            androidx.compose.ui.Modifier r2 = androidx.compose.foundation.layout.C1998d1.m7352o(r12, r13, r14, r15, r16, r17, r18)
            r14 = r12
            md3.e$h r4 = md3.AbstractC52077e.h.f208223b
            int r5 = r5 >> 3
            r5 = r5 & 14
            r5 = r5 | 24576(0x6000, float:3.4438E-41)
            int r6 = md3.AbstractC52077e.h.f208232k
            int r6 = r6 << 3
            r12 = r5 | r6
            r13 = 232(0xe8, float:3.25E-43)
            r6 = 0
            r7 = 1
            r8 = 0
            r9 = 0
            r10 = 0
            r5 = r2
            com.expediagroup.egds.components.core.composables.C18400a1.m45686b(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            boolean r2 = androidx.compose.runtime.C3049b.m12463J()
            if (r2 == 0) goto La9
            androidx.compose.runtime.C3049b.m12471R()
        La9:
            n0.i2 r2 = r11.mo12181F()
            if (r2 == 0) goto Lb7
            hy2.k r4 = new hy2.k
            r4.<init>()
            r2.mo12535a(r4)
        Lb7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33380x.m98859E(androidx.compose.ui.Modifier, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: F */
    public static final Unit m98860F(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m98859E(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m98873m(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<AiAgentEntryPointQuery.Data>> state, @NotNull final InterfaceC53449i1<String> selectedSuggestionState, Modifier modifier, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function0<Unit> function02;
        Modifier modifier2;
        final Modifier modifier3;
        final Function0<Unit> function03;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(selectedSuggestionState, "selectedSuggestionState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-856723992);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(selectedSuggestionState) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            function03 = function0;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1172812842);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hy2.j
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33380x.m98874n();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function02 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-856723992, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentBanner (AiAgentBanner.kt:80)");
            }
            boolean z14 = !((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322426N.getId()).isControl();
            boolean zIsVariant1 = ((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())).resolveExperimentAndLog(EnumC78671a.f322436P.getId()).isVariant1();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            if (zIsVariant1) {
                modifier2 = modifier4;
                interfaceC3048aMo12172C.mo12271u(-1996742640);
                int i19 = ((i16 >> 6) & 14) | ((i16 << 3) & 112);
                int i24 = i16 << 6;
                m98876p(modifier2, state, z14, selectedSuggestionState, tracking, function02, interfaceC3048aMo12172C, i19 | (i24 & 7168) | (i24 & 458752), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1997005396);
                Modifier modifier5 = modifier4;
                m98884x(modifier5, z14, selectedSuggestionState, function02, tracking, interfaceC3048aMo12172C, (i16 & 7168) | ((i16 >> 6) & 14) | ((i16 << 3) & 896), 0);
                modifier2 = modifier5;
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
            function03 = function02;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33380x.m98875o(state, selectedSuggestionState, modifier3, function03, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m98874n() {
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m98875o(InterfaceC53426d3 interfaceC53426d3, InterfaceC53449i1 interfaceC53449i1, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98873m(interfaceC53426d3, interfaceC53449i1, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0182  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98876p(androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<sc.AiAgentEntryPointQuery.Data>> r15, boolean r16, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r17, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33380x.m98876p(androidx.compose.ui.Modifier, n0.d3, boolean, n0.i1, tz2.v, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m98877q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m98878r(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, boolean z14, InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98876p(modifier, interfaceC53426d3, z14, interfaceC53449i1, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98879s(androidx.compose.p019ui.Modifier r14, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<sc.AiAgentEntryPointQuery.Data>> r15, boolean r16, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53449i1<java.lang.String> r17, kotlin.jvm.functions.Function0<kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hy2.C33380x.m98879s(androidx.compose.ui.Modifier, n0.d3, boolean, n0.i1, kotlin.jvm.functions.Function0, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m98880t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m98881u(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, boolean z14, InterfaceC53449i1 interfaceC53449i1, Function0 function0, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98879s(modifier, interfaceC53426d3, z14, interfaceC53449i1, function0, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m98882v(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(599644089);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(599644089, i14, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentBannerLoadingContents (AiAgentBanner.kt:367)");
            }
            C18436j.m46020j(false, C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), null, EnumC68177b.f272713e, EnumC68178c.f272727d, false, false, false, null, null, C33361s0.f125731a.m98744f(), interfaceC3048aMo12172C, 27702, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33380x.m98883w(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m98883w(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98882v(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m98884x(Modifier modifier, boolean z14, @NotNull final InterfaceC53449i1<String> selectedSuggestionState, Function0<Unit> function0, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        Function0<Unit> function02;
        final Function0<Unit> function03;
        final boolean z15;
        Intrinsics.checkNotNullParameter(selectedSuggestionState, "selectedSuggestionState");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-874867580);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(selectedSuggestionState) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            z15 = z14;
            function03 = function0;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            modifier2 = modifier;
            boolean z16 = i18 != 0 ? true : z14;
            if (i19 != 0) {
                interfaceC3048aMo12172C.mo12271u(83317758);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hy2.p
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33380x.m98885y();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function02 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-874867580, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.romie.AiAgentBannerStaticContents (AiAgentBanner.kt:172)");
            }
            function03 = function02;
            new C35793b().m107043b(C76975c.m241308e(974222074, true, new b(modifier2, tracking, selectedSuggestionState, function03, z16), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hy2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33380x.m98886z(modifier2, z15, selectedSuggestionState, function03, tracking, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m98885y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m98886z(Modifier modifier, boolean z14, InterfaceC53449i1 interfaceC53449i1, Function0 function0, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98884x(modifier, z14, interfaceC53449i1, function0, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
