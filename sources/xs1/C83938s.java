package xs1;

import a03.InterfaceC0078e;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.material.C2749h3;
import androidx.compose.material.C2821u2;
import androidx.compose.material.C2831w2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.C33747p;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90402k;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import md.GlobalFooterQuery;
import md.ManageSocialConnectionsMutation;
import md.SocialConnectionsQuery;
import md0.ContextInput;
import md0.SocialConnectionsClientContextInput;
import md0.ti3;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p473od.GlobalFooterText;
import p473od.SocialConnectionsHubAcceptedSection;
import p473od.SocialConnectionsHubPendingSection;
import p473od.SocialConnectionsHubPotentialSection;
import p473od.SocialConnectionsHubSuccessResponse;
import p658v0.C76975c;
import p662v4.C77246a;
import qr1.C62963h;
import rz2.C66892f0;
import rz2.C66903q;
import sb3.EnumC68193r;
import tz2.C74592x;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import ws1.C80829i;
import ws2.C80830a;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xs1.C83909d0;
import xs1.C83938s;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import ys1.AbstractC86032e;

/* compiled from: OneGraphConnectionCard.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a5\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a?\u0010\u0015\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001aM\u0010&\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010%\u001a\u00020$2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010'\u001a#\u0010*\u001a\u00020\u00052\u0012\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0\u00010\u0000H\u0007¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lmd/d$c;", "state", "Lkotlin/Function0;", "", "onDismiss", "Lmd0/zh3;", "clientContext", "Li7/p;", "navController", "q", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lmd0/zh3;Li7/p;Landroidx/compose/runtime/a;I)V", "Lmd/d$b;", "it", "l", "(Lmd/d$b;Lkotlin/jvm/functions/Function0;Lmd0/zh3;Li7/p;Landroidx/compose/runtime/a;I)V", "Lod/j1;", ReqResponseLog.KEY_RESPONSE, "Lxs1/d0;", "oneGraphConnectionViewModel", "u", "(Lod/j1;Lmd0/zh3;Lxs1/d0;Lkotlin/jvm/functions/Function0;Li7/p;Landroidx/compose/runtime/a;I)V", "Lxs1/d0$b;", "showToast", "Landroidx/compose/material/h3;", "snackbarHostState", "w", "(Lxs1/d0$b;Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyColumnState", "Lxs1/d0$c;", "collectedSections", "La03/e;", "Lmd/c$b;", "mutationVM", "Lmd0/u40;", "context", "n", "(Landroidx/compose/foundation/lazy/LazyListState;Lxs1/d0$c;Lxs1/d0;La03/e;Lmd0/u40;Lmd0/zh3;Li7/p;Landroidx/compose/runtime/a;I)V", "Lmd/b$c;", "globalFooterState", "j", "(Ln0/d3;Landroidx/compose/runtime/a;I)V", "connections_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xs1.s */
/* loaded from: classes18.dex */
public final class C83938s {

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.s$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LazyListState f346285d;

        /* renamed from: e */
        public final /* synthetic */ C33747p f346286e;

        public a(LazyListState lazyListState, C33747p c33747p) {
            this.f346285d = lazyListState;
            this.f346286e = c33747p;
        }

        /* renamed from: h */
        public static final Unit m264221h(C33747p c33747p) {
            C33747p.m100233b0(c33747p, AbstractC86032e.b.f354903b.m270177b(null), null, null, 6, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m264222g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-951562548, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleLazyColumn.<anonymous>.<anonymous>.<anonymous> (OneGraphConnectionCard.kt:259)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48517z5(interfaceC3048a, i15)), "public_profile_one_graph_card_spacer_test_tag"), interfaceC3048a, 0);
            LazyListState lazyListState = this.f346285d;
            interfaceC3048a.mo12271u(972913609);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f346286e);
            final C33747p c33747p = this.f346286e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: xs1.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83938s.a.m264221h(c33747p);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83916h.m264155e(lazyListState, false, (Function0) objMo12199O, interfaceC3048a, 0, 2);
            C2049t1.m7612a(C3519q2.m15206a(C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048a, i15)), "public_profile_one_graph_card_spacer1_test_tag"), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m264222g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.s$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C83909d0.ManageSocialCollectionData f346287d;

        /* renamed from: e */
        public final /* synthetic */ C33747p f346288e;

        public b(C83909d0.ManageSocialCollectionData cVar, C33747p c33747p) {
            this.f346287d = cVar;
            this.f346288e = c33747p;
        }

        /* renamed from: h */
        public static final Unit m264224h(C33747p c33747p, String token) {
            Intrinsics.checkNotNullParameter(token, "token");
            C33747p.m100233b0(c33747p, AbstractC86032e.b.f354903b.m270177b(token), null, null, 6, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m264225g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1566664131, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleLazyColumn.<anonymous>.<anonymous>.<anonymous> (OneGraphConnectionCard.kt:273)");
            }
            C83909d0.ManageSectionItems aVarM264149c = this.f346287d.getList();
            SocialConnectionsHubAcceptedSection socialConnectionsHubAcceptedSectionM264135b = aVarM264149c != null ? aVarM264149c.getSocialConnectionsHubAcceptedSection() : null;
            interfaceC3048a.mo12271u(972926739);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f346288e);
            final C33747p c33747p = this.f346288e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: xs1.t
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83938s.b.m264224h(c33747p, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83919i0.m264170g(socialConnectionsHubAcceptedSectionM264135b, (Function1) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m264225g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.s$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C83909d0.ManageSocialCollectionData f346289d;

        /* renamed from: e */
        public final /* synthetic */ C83909d0 f346290e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0078e<ManageSocialConnectionsMutation.Data> f346291f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f346292g;

        /* renamed from: h */
        public final /* synthetic */ SocialConnectionsClientContextInput f346293h;

        public c(C83909d0.ManageSocialCollectionData cVar, C83909d0 c83909d0, InterfaceC0078e<ManageSocialConnectionsMutation.Data> interfaceC0078e, ContextInput contextInput, SocialConnectionsClientContextInput socialConnectionsClientContextInput) {
            this.f346289d = cVar;
            this.f346290e = c83909d0;
            this.f346291f = interfaceC0078e;
            this.f346292g = contextInput;
            this.f346293h = socialConnectionsClientContextInput;
        }

        /* renamed from: i */
        public static final Unit m264228i(C83909d0 c83909d0, InterfaceC0078e interfaceC0078e, ContextInput contextInput, SocialConnectionsClientContextInput socialConnectionsClientContextInput, String id4, ti3 type) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            c83909d0.m264129r3(id4, type, interfaceC0078e, contextInput, socialConnectionsClientContextInput, new Function0() { // from class: xs1.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C83938s.c.m264229k();
                }
            });
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m264229k() {
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m264230h(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1941952508, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleLazyColumn.<anonymous>.<anonymous>.<anonymous> (OneGraphConnectionCard.kt:279)");
            }
            C83909d0.ManageSectionItems aVarM264149c = this.f346289d.getList();
            SocialConnectionsHubPendingSection socialConnectionsHubPendingSectionM264136c = aVarM264149c != null ? aVarM264149c.getSocialConnectionsHubPendingSection() : null;
            interfaceC3048a.mo12271u(972935859);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f346290e) | interfaceC3048a.mo12203Q(this.f346291f) | interfaceC3048a.mo12203Q(this.f346292g) | interfaceC3048a.mo12203Q(this.f346293h);
            final C83909d0 c83909d0 = this.f346290e;
            final InterfaceC0078e<ManageSocialConnectionsMutation.Data> interfaceC0078e = this.f346291f;
            final ContextInput contextInput = this.f346292g;
            final SocialConnectionsClientContextInput socialConnectionsClientContextInput = this.f346293h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: xs1.u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C83938s.c.m264228i(c83909d0, interfaceC0078e, contextInput, socialConnectionsClientContextInput, (String) obj, (ti3) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83929n0.m264180e(socialConnectionsHubPendingSectionM264136c, (Function2) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m264230h(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xs1.s$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C83909d0.ManageSocialCollectionData f346294d;

        public d(C83909d0.ManageSocialCollectionData cVar) {
            this.f346294d = cVar;
        }

        /* renamed from: a */
        public final void m264231a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1155601851, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleLazyColumn.<anonymous>.<anonymous>.<anonymous> (OneGraphConnectionCard.kt:288)");
            }
            C83909d0.ManageSectionItems aVarM264149c = this.f346294d.getList();
            C83907c0.m264121c(aVarM264149c != null ? aVarM264149c.getSocialConnectionsHubSentSection() : null, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m264231a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.s$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C83909d0.ManageSocialCollectionData f346295d;

        /* renamed from: e */
        public final /* synthetic */ C83909d0 f346296e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0078e<ManageSocialConnectionsMutation.Data> f346297f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f346298g;

        /* renamed from: h */
        public final /* synthetic */ SocialConnectionsClientContextInput f346299h;

        public e(C83909d0.ManageSocialCollectionData cVar, C83909d0 c83909d0, InterfaceC0078e<ManageSocialConnectionsMutation.Data> interfaceC0078e, ContextInput contextInput, SocialConnectionsClientContextInput socialConnectionsClientContextInput) {
            this.f346295d = cVar;
            this.f346296e = c83909d0;
            this.f346297f = interfaceC0078e;
            this.f346298g = contextInput;
            this.f346299h = socialConnectionsClientContextInput;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m264234i(C83909d0 c83909d0, InterfaceC0078e interfaceC0078e, ContextInput contextInput, SocialConnectionsClientContextInput socialConnectionsClientContextInput, String id4, ti3 type) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(type, "type");
            c83909d0.m264129r3(id4, type, interfaceC0078e, contextInput, socialConnectionsClientContextInput, new Function0() { // from class: xs1.x
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C83938s.e.m264235k();
                }
            });
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m264235k() {
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m264236h(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-369251194, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleLazyColumn.<anonymous>.<anonymous>.<anonymous> (OneGraphConnectionCard.kt:294)");
            }
            C83909d0.ManageSectionItems aVarM264149c = this.f346295d.getList();
            SocialConnectionsHubPotentialSection socialConnectionsHubPotentialSectionM264137d = aVarM264149c != null ? aVarM264149c.getSocialConnectionsHubPotentialSection() : null;
            interfaceC3048a.mo12271u(972952467);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f346296e) | interfaceC3048a.mo12203Q(this.f346297f) | interfaceC3048a.mo12203Q(this.f346298g) | interfaceC3048a.mo12203Q(this.f346299h);
            final C83909d0 c83909d0 = this.f346296e;
            final InterfaceC0078e<ManageSocialConnectionsMutation.Data> interfaceC0078e = this.f346297f;
            final ContextInput contextInput = this.f346298g;
            final SocialConnectionsClientContextInput socialConnectionsClientContextInput = this.f346299h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: xs1.w
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C83938s.e.m264234i(c83909d0, interfaceC0078e, contextInput, socialConnectionsClientContextInput, (String) obj, (ti3) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C83937r0.m264190d(socialConnectionsHubPotentialSectionM264137d, (Function2) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m264236h(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xs1.s$f */
    public static final class f implements Function3<C2749h3, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C2831w2 f346300d;

        public f(C2831w2 c2831w2) {
            this.f346300d = c2831w2;
        }

        /* renamed from: a */
        public final void m264237a(C2749h3 hostState, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(hostState, "hostState");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(766151212, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionUi.<anonymous> (OneGraphConnectionCard.kt:158)");
            }
            C18467w0.m46480b(null, this.f346300d.getSnackbarHostState(), EnumC68193r.f272842d, interfaceC3048a, 384, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C2749h3 c2749h3, InterfaceC3048a interfaceC3048a, Integer num) {
            m264237a(c2749h3, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: xs1.s$g */
    public static final class g implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Ref.ObjectRef<C83909d0.ManageSocialCollectionData> f346301d;

        /* renamed from: e */
        public final /* synthetic */ C83909d0 f346302e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0078e<ManageSocialConnectionsMutation.Data> f346303f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f346304g;

        /* renamed from: h */
        public final /* synthetic */ SocialConnectionsClientContextInput f346305h;

        /* renamed from: i */
        public final /* synthetic */ C33747p f346306i;

        /* renamed from: j */
        public final /* synthetic */ C2831w2 f346307j;

        /* renamed from: k */
        public final /* synthetic */ SocialConnectionsHubSuccessResponse f346308k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f346309l;

        public g(Ref.ObjectRef<C83909d0.ManageSocialCollectionData> objectRef, C83909d0 c83909d0, InterfaceC0078e<ManageSocialConnectionsMutation.Data> interfaceC0078e, ContextInput contextInput, SocialConnectionsClientContextInput socialConnectionsClientContextInput, C33747p c33747p, C2831w2 c2831w2, SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse, Function0<Unit> function0) {
            this.f346301d = objectRef;
            this.f346302e = c83909d0;
            this.f346303f = interfaceC0078e;
            this.f346304g = contextInput;
            this.f346305h = socialConnectionsClientContextInput;
            this.f346306i = c33747p;
            this.f346307j = c2831w2;
            this.f346308k = socialConnectionsHubSuccessResponse;
            this.f346309l = function0;
        }

        /* renamed from: i */
        public static final Unit m264240i(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m264241k() {
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m264242h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse;
            SocialConnectionsHubSuccessResponse.BackButton backButton;
            SocialConnectionsHubSuccessResponse.Button button;
            SocialConnectionsHubSuccessResponse.Icon icon;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1202664271, i14, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionUi.<anonymous> (OneGraphConnectionCard.kt:164)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7571f(C3519q2.m15206a(companion, "public_profile_one_graph_card_column_test_tag"), 0.0f, 1, null), C18516a.f60310a.m47731lp(interfaceC3048a, C18516a.f60311b), null, 2, null);
            Ref.ObjectRef<C83909d0.ManageSocialCollectionData> objectRef = this.f346301d;
            C83909d0 c83909d0 = this.f346302e;
            InterfaceC0078e<ManageSocialConnectionsMutation.Data> interfaceC0078e = this.f346303f;
            ContextInput contextInput = this.f346304g;
            SocialConnectionsClientContextInput socialConnectionsClientContextInput = this.f346305h;
            C33747p c33747p = this.f346306i;
            C2831w2 c2831w2 = this.f346307j;
            SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse2 = this.f346308k;
            final Function0<Unit> function0 = this.f346309l;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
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
            Modifier modifierM7573h = C2043r1.m7573h(C1882e.m6778d(C3519q2.m15206a(companion, "public_profile_one_graph_card_row_test_tag"), Color.INSTANCE.m13139i(), null, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            String token = (socialConnectionsHubSuccessResponse2 == null || (backButton = socialConnectionsHubSuccessResponse2.getBackButton()) == null || (button = backButton.getButton()) == null || (icon = button.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048a.mo12271u(-455586849);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-455585463);
            if (numM195972m == null) {
                socialConnectionsHubSuccessResponse = socialConnectionsHubSuccessResponse2;
            } else {
                EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), new AbstractC82436f.IconOnly(numM195972m.intValue(), null, 2, null), null, false, false, false, null, 124, null);
                Modifier modifierM15206a = C3519q2.m15206a(companion, "public_profile_one_graph_card_egdsbutton_test_tag");
                interfaceC3048a.mo12271u(-1215054225);
                boolean zMo12268t = interfaceC3048a.mo12268t(function0);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: xs1.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83938s.g.m264240i(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                socialConnectionsHubSuccessResponse = socialConnectionsHubSuccessResponse2;
                EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 384, 8);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            String navigationTitle = socialConnectionsHubSuccessResponse != null ? socialConnectionsHubSuccessResponse.getNavigationTitle() : null;
            if (navigationTitle == null) {
                navigationTitle = "";
            }
            C18465v0.m46468a(navigationTitle, new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), "public_profile_one_graph_card_egdstext_test_tag"), 0, 0, null, interfaceC3048a, AbstractC52073a.d.f208128f << 3, 56);
            EGDSButtonAttributes eGDSButtonAttributes2 = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340254h, null, 2, null), null, null, false, false, false, null, WebSocketProtocol.PAYLOAD_SHORT, null);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "public_profile_one_graph_card_egdsbutton1_test_tag");
            interfaceC3048a.mo12271u(-455545112);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: xs1.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C83938s.g.m264241k();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes2, (Function0) objMo12199O2, modifierM15206a2, null, interfaceC3048a, 438, 8);
            interfaceC3048a.mo12244l();
            C83938s.m264209n(C2079a0.m7737c(0, 0, interfaceC3048a, 0, 3), objectRef.f160328d, c83909d0, interfaceC0078e, contextInput, socialConnectionsClientContextInput, c33747p, interfaceC3048a, 0);
            C83938s.m264218w((C83909d0.ManageSectionToast) C77246a.m242495c(c83909d0.m264128q3(), null, null, null, interfaceC3048a, 0, 7).getValue(), c2831w2.getSnackbarHostState(), interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m264242h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneGraphConnectionCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionCardKt$ToastMessageNCopyToClipBoard$1$1$1", m123675f = "OneGraphConnectionCard.kt", m123676l = {236}, m123677m = "invokeSuspend")
    /* renamed from: xs1.s$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f346310d;

        /* renamed from: e */
        public final /* synthetic */ C2749h3 f346311e;

        /* renamed from: f */
        public final /* synthetic */ String f346312f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C2749h3 c2749h3, String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f346311e = c2749h3;
            this.f346312f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f346311e, this.f346312f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f346310d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2749h3 c2749h3 = this.f346311e;
                String str = this.f346312f;
                this.f346310d = 1;
                if (C2749h3.m10859e(c2749h3, str, null, null, this, 6, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: j */
    public static final void m264205j(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<GlobalFooterQuery.Data>> globalFooterState, InterfaceC3048a interfaceC3048a, final int i14) {
        Object next;
        GlobalFooterText globalFooterText;
        Intrinsics.checkNotNullParameter(globalFooterState, "globalFooterState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-733009737);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(globalFooterState) ? 4 : 2) | i14 : i14;
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-733009737, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.FooterUi (OneGraphConnectionCard.kt:309)");
            }
            AbstractC76863d<GlobalFooterQuery.Data> value = globalFooterState.getValue();
            if (value instanceof AbstractC76863d.Success) {
                Modifier.Companion companion = Modifier.INSTANCE;
                String str = null;
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "public_profile_one_graph_foter_ui_column_test_tag");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7420a(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
                int i16 = 0;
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
                C2049t1.m7612a(C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48477u5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "public_profile_one_graph_spacer3_test_tag"), interfaceC3048aMo12172C, 0);
                Iterator<T> it = ((GlobalFooterQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getGlobalFooter().m146946a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    GlobalFooterQuery.SectionDatum sectionDatum = (GlobalFooterQuery.SectionDatum) next;
                    if (Intrinsics.m123810e(sectionDatum != null ? sectionDatum.get__typename() : null, "NorthstarFooterSectionText") && !sectionDatum.m146948a().isEmpty()) {
                        break;
                    }
                }
                GlobalFooterQuery.SectionDatum sectionDatum2 = (GlobalFooterQuery.SectionDatum) next;
                List<GlobalFooterQuery.Data1> listM146948a = sectionDatum2 != null ? sectionDatum2.m146948a() : null;
                interfaceC3048aMo12172C.mo12271u(-176397660);
                if (listM146948a != null) {
                    for (GlobalFooterQuery.Data1 data1 : listM146948a) {
                        String text = (data1 == null || (globalFooterText = data1.getGlobalFooterText()) == null) ? str : globalFooterText.getText();
                        if (text == null) {
                            text = "";
                        }
                        C18465v0.m46468a(text, new AbstractC52073a.b(null, null, C33519j.INSTANCE.m99525a(), null, 11, null), C3519q2.m15206a(Modifier.INSTANCE, "public_profile_one_graph_footer_ui_egdstext_test_tag"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.b.f208126f << 3) | 384, 56);
                        str = str;
                        i16 = i16;
                    }
                }
                int i17 = i16;
                interfaceC3048aMo12172C.mo12262r();
                C2049t1.m7612a(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "public_profile_one_graph_spacer4_test_tag"), interfaceC3048aMo12172C, i17);
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83938s.m264206k(globalFooterState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m264206k(InterfaceC53426d3 interfaceC53426d3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264205j(interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m264207l(@NotNull final SocialConnectionsQuery.ConnectionHub it, @NotNull Function0<Unit> onDismiss, @NotNull SocialConnectionsClientContextInput clientContext, @NotNull C33747p navController, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function0;
        final C33747p c33747p;
        final SocialConnectionsClientContextInput socialConnectionsClientContextInput;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(76583384);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(it) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientContext) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navController) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
            c33747p = navController;
            socialConnectionsClientContextInput = clientContext;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(76583384, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleConnectionResponse (OneGraphConnectionCard.kt:108)");
            }
            InterfaceC74591w interfaceC74591w = (InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            C83909d0 c83909d0 = new C83909d0();
            if (it.getSocialConnectionsHubFailureResponse() != null) {
                interfaceC3048aMo12172C.mo12271u(561192223);
                String heading = it.getSocialConnectionsHubFailureResponse().getError().getHeading();
                if (heading == null) {
                    function0 = onDismiss;
                } else {
                    C80829i.m255745o(heading, it.getSocialConnectionsHubFailureResponse().getError().getMessage(), onDismiss, null, interfaceC3048aMo12172C, (i15 << 3) & 896, 8);
                    function0 = onDismiss;
                }
                interfaceC3048aMo12172C.mo12262r();
                c33747p = navController;
                socialConnectionsClientContextInput = clientContext;
            } else {
                function0 = onDismiss;
                if (it.getSocialConnectionsHubSuccessResponse() != null) {
                    interfaceC3048aMo12172C.mo12271u(217481602);
                    Iterator<T> it4 = it.getSocialConnectionsHubSuccessResponse().m178679c().iterator();
                    while (it4.hasNext()) {
                        C80830a.m255759h(C74592x.m234673a(interfaceC74591w), (SocialConnectionsHubSuccessResponse.ImpressionAnalytic) it4.next(), null, 2, null);
                    }
                    c83909d0.m264131t3(it.getSocialConnectionsHubSuccessResponse().m178681e());
                    m264216u(it.getSocialConnectionsHubSuccessResponse(), clientContext, c83909d0, function0, navController, interfaceC3048aMo12172C, ((i15 >> 3) & 112) | ((i15 << 6) & 7168) | ((i15 << 3) & 57344));
                    socialConnectionsClientContextInput = clientContext;
                    c33747p = navController;
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    c33747p = navController;
                    socialConnectionsClientContextInput = clientContext;
                    interfaceC3048aMo12172C.mo12271u(217989196);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function02 = function0;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83938s.m264208m(it, function02, socialConnectionsClientContextInput, c33747p, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m264208m(SocialConnectionsQuery.ConnectionHub connectionHub, Function0 function0, SocialConnectionsClientContextInput socialConnectionsClientContextInput, C33747p c33747p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264207l(connectionHub, function0, socialConnectionsClientContextInput, c33747p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m264209n(@NotNull final LazyListState lazyColumnState, @NotNull final C83909d0.ManageSocialCollectionData collectedSections, @NotNull final C83909d0 oneGraphConnectionViewModel, @NotNull final InterfaceC0078e<ManageSocialConnectionsMutation.Data> mutationVM, @NotNull final ContextInput context, @NotNull final SocialConnectionsClientContextInput clientContext, @NotNull final C33747p navController, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(lazyColumnState, "lazyColumnState");
        Intrinsics.checkNotNullParameter(collectedSections, "collectedSections");
        Intrinsics.checkNotNullParameter(oneGraphConnectionViewModel, "oneGraphConnectionViewModel");
        Intrinsics.checkNotNullParameter(mutationVM, "mutationVM");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-640440520);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(lazyColumnState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(collectedSections) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(oneGraphConnectionViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(mutationVM) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientContext) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navController) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-640440520, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.HandleLazyColumn (OneGraphConnectionCard.kt:252)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b)), "public_profile_one_graph_card_lazycolumn_test_tag");
            interfaceC3048aMo12172C.mo12271u(-1355666135);
            boolean zMo12203Q = ((i15 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(navController) | interfaceC3048aMo12172C.mo12203Q(collectedSections) | interfaceC3048aMo12172C.mo12203Q(oneGraphConnectionViewModel) | interfaceC3048aMo12172C.mo12203Q(mutationVM) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(clientContext);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function1 = new Function1() { // from class: xs1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C83938s.m264210o(lazyColumnState, navController, collectedSections, oneGraphConnectionViewModel, mutationVM, context, clientContext, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15206a, lazyColumnState, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 << 3) & 112, 252);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83938s.m264211p(lazyColumnState, collectedSections, oneGraphConnectionViewModel, mutationVM, context, clientContext, navController, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m264210o(LazyListState lazyListState, C33747p c33747p, C83909d0.ManageSocialCollectionData cVar, C83909d0 c83909d0, InterfaceC0078e interfaceC0078e, ContextInput contextInput, SocialConnectionsClientContextInput socialConnectionsClientContextInput, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-951562548, true, new a(lazyListState, c33747p)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1566664131, true, new b(cVar, c33747p)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1941952508, true, new c(cVar, c83909d0, interfaceC0078e, contextInput, socialConnectionsClientContextInput)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1155601851, true, new d(cVar)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-369251194, true, new e(cVar, c83909d0, interfaceC0078e, contextInput, socialConnectionsClientContextInput)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C83902a.f346146a.m264111a(), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m264211p(LazyListState lazyListState, C83909d0.ManageSocialCollectionData cVar, C83909d0 c83909d0, InterfaceC0078e interfaceC0078e, ContextInput contextInput, SocialConnectionsClientContextInput socialConnectionsClientContextInput, C33747p c33747p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264209n(lazyListState, cVar, c83909d0, interfaceC0078e, contextInput, socialConnectionsClientContextInput, c33747p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m264212q(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SocialConnectionsQuery.Data>> state, @NotNull final Function0<Unit> onDismiss, @NotNull SocialConnectionsClientContextInput clientContext, @NotNull C33747p navController, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C33747p c33747p;
        final SocialConnectionsClientContextInput socialConnectionsClientContextInput;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1786970031);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientContext) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navController) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c33747p = navController;
            socialConnectionsClientContextInput = clientContext;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1786970031, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionCard (OneGraphConnectionCard.kt:81)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC76863d<SocialConnectionsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-478435074);
                C90402k.m64099g(onDismiss, interfaceC3048aMo12172C, (i15 >> 3) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
                c33747p = navController;
                socialConnectionsClientContextInput = clientContext;
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-478334169);
                SocialConnectionsQuery.ConnectionHub connectionHub = ((SocialConnectionsQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getSocialConnections().getConnectionHub();
                interfaceC3048aMo12172C.mo12271u(1745893222);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(context);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: xs1.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83938s.m264213r(context);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m264207l(connectionHub, (Function0) objMo12199O, clientContext, navController, interfaceC3048aMo12172C, i15 & 8064);
                socialConnectionsClientContextInput = clientContext;
                c33747p = navController;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                c33747p = navController;
                socialConnectionsClientContextInput = clientContext;
                interfaceC3048aMo12172C.mo12271u(-478076869);
                interfaceC3048aMo12172C.mo12271u(1647147845);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c33747p);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: xs1.n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C83938s.m264214s(c33747p);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C80829i.m255745o(null, null, (Function0) objMo12199O2, null, interfaceC3048aMo12172C, 0, 11);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83938s.m264215t(state, onDismiss, socialConnectionsClientContextInput, c33747p, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m264213r(Context context) {
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m264214s(C33747p c33747p) {
        c33747p.m100283f0();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m264215t(InterfaceC53426d3 interfaceC53426d3, Function0 function0, SocialConnectionsClientContextInput socialConnectionsClientContextInput, C33747p c33747p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264212q(interfaceC53426d3, function0, socialConnectionsClientContextInput, c33747p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Object] */
    @SuppressLint({"UnusedMaterialScaffoldPaddingParameter"})
    /* renamed from: u */
    public static final void m264216u(final SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse, @NotNull final SocialConnectionsClientContextInput clientContext, @NotNull final C83909d0 oneGraphConnectionViewModel, @NotNull final Function0<Unit> onDismiss, @NotNull final C33747p navController, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(oneGraphConnectionViewModel, "oneGraphConnectionViewModel");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(navController, "navController");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(121662195);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialConnectionsHubSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientContext) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(oneGraphConnectionViewModel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navController) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(121662195, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.OneGraphConnectionUi (OneGraphConnectionCard.kt:149)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(oneGraphConnectionViewModel.m264127p3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = interfaceC53426d3M242495c.getValue();
            InterfaceC0078e interfaceC0078eM209693r = C66892f0.m209693r(interfaceC3048aMo12172C, 0);
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048aMo12172C, 0);
            C2831w2 c2831w2M11213g = C2821u2.m11213g(null, null, interfaceC3048aMo12172C, 0, 3);
            C2821u2.m11207a(null, c2831w2M11213g, null, null, C76975c.m241308e(766151212, true, new f(c2831w2M11213g), interfaceC3048aMo12172C, 54), null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(-1202664271, true, new g(objectRef, oneGraphConnectionViewModel, interfaceC0078eM209693r, contextInputM209675E, clientContext, navController, c2831w2M11213g, socialConnectionsHubSuccessResponse, onDismiss), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24576, 12582912, 131053);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83938s.m264217v(socialConnectionsHubSuccessResponse, clientContext, oneGraphConnectionViewModel, onDismiss, navController, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m264217v(SocialConnectionsHubSuccessResponse socialConnectionsHubSuccessResponse, SocialConnectionsClientContextInput socialConnectionsClientContextInput, C83909d0 c83909d0, Function0 function0, C33747p c33747p, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264216u(socialConnectionsHubSuccessResponse, socialConnectionsClientContextInput, c83909d0, function0, c33747p, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m264218w(@NotNull final C83909d0.ManageSectionToast showToast, @NotNull final C2749h3 snackbarHostState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showToast, "showToast");
        Intrinsics.checkNotNullParameter(snackbarHostState, "snackbarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-406285892);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(showToast) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(snackbarHostState) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-406285892, i15, -1, "com.eg.shareduicomponents.connections.onegraphconnection.ToastMessageNCopyToClipBoard (OneGraphConnectionCard.kt:229)");
            }
            if (showToast.getShowToast()) {
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                    interfaceC3048aMo12172C.mo12187I(c53498u);
                    objMo12199O = c53498u;
                }
                InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
                String strM264145b = showToast.getToastMessage();
                if (strM264145b != null) {
                    interfaceC3048aMo12172C.mo12271u(1071528631);
                    boolean zMo12268t = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(strM264145b);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = new h(snackbarHostState, strM264145b, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C84086k.m264625d(coroutineScope, null, null, (Function2) objMo12199O2, 3, null);
                    showToast.m264146c(false);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xs1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83938s.m264219x(showToast, snackbarHostState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m264219x(C83909d0.ManageSectionToast bVar, C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m264218w(bVar, c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
