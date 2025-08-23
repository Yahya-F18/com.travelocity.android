package io2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18420d1;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.loyalty.C9325R;
import eo2.C25332n0;
import gb3.C29279h;
import io2.C35237q1;
import iz2.InterfaceC35841c;
import ke.ClickstreamAnalyticsData;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p433mj.LoyaltyRewardsQuery;
import p607t1.C71330i;
import p658v0.C76975c;
import qd3.AbstractC62273b;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import va3.EnumC77521d;
import wp1.C80145a;

/* compiled from: RewardsToolbar.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0086\u0001\u0010\u0013\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\r2\u0019\b\u0002\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0002\b\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aN\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0017\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0002\b\u0011H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Luz2/d;", "Lmj/c$c;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "refreshDataAction", "Lkotlin/Function0;", "", "onBack", "", "withCloseIcon", "withLoyaltyRewardsCards", "Lkotlin/Function1;", "", "onLinkClicked", "Landroidx/compose/foundation/layout/q;", "Lkotlin/ExtensionFunctionType;", "content", "g", "(Luz2/d;Landroidx/compose/ui/Modifier;Liz2/c;Lkotlin/jvm/functions/Function0;ZZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "heading", "e", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: io2.q1 */
/* loaded from: classes2.dex */
public final class C35237q1 {

    /* compiled from: RewardsToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: io2.q1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f134486d;

        /* renamed from: e */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f134487e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f134486d = str;
            this.f134487e = function3;
        }

        /* renamed from: a */
        public final void m105390a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1669608840, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.Component.<anonymous> (RewardsToolbar.kt:138)");
            }
            String str = this.f134486d;
            Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> function3 = this.f134487e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            if (str.length() > 0) {
                interfaceC3048a.mo12271u(316686077);
                C18420d1.m45847c(str, EnumC77521d.f316082d, null, null, null, AbstractC62273b.a.f247950b, 0.0f, null, interfaceC3048a, (AbstractC62273b.a.f247951c << 15) | 48, PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(316920995);
                C2049t1.m7612a(C2043r1.m7574i(companion, AbstractC62273b.a.f247950b.mo194024a(interfaceC3048a, AbstractC62273b.a.f247951c)), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            }
            function3.invoke(c2044s, interfaceC3048a, 6);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m105390a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RewardsToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: io2.q1$b */
    public static final class b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f134488d;

        /* renamed from: e */
        public final /* synthetic */ boolean f134489e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f134490f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC76863d<LoyaltyRewardsQuery.Data> f134491g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f134492h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, boolean z14, Modifier modifier, AbstractC76863d<LoyaltyRewardsQuery.Data> abstractC76863d, Function1<? super String, Unit> function1) {
            this.f134488d = function3;
            this.f134489e = z14;
            this.f134490f = modifier;
            this.f134491g = abstractC76863d;
            this.f134492h = function1;
        }

        /* renamed from: h */
        public static final Unit m105392h(InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Function1 function1, String str, ClickstreamAnalyticsData clickstreamAnalyticsData) {
            if (clickstreamAnalyticsData != null) {
                C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
            }
            if (str != null) {
                function1.invoke(str);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m105393g(InterfaceC2039q Component, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(Component, "$this$Component");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(Component) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1980224919, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.RewardsToolbar.<anonymous> (RewardsToolbar.kt:80)");
            }
            this.f134488d.invoke(Component, interfaceC3048a, Integer.valueOf(i14 & 14));
            if (this.f134489e) {
                final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
                final InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T());
                Modifier modifier = this.f134490f;
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifier, c18518c.m48240Q5(interfaceC3048a, i15), 0.0f, c18518c.m48240Q5(interfaceC3048a, i15), c18518c.m48240Q5(interfaceC3048a, i15), 2, null), "RewardsCards");
                LoyaltyRewardsQuery.Data data = (LoyaltyRewardsQuery.Data) ((AbstractC76863d.Success) this.f134491g).mo240752a();
                interfaceC3048a.mo12271u(-170424857);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(interfaceC74589u) | interfaceC3048a.mo12268t(this.f134492h);
                final Function1<String, Unit> function1 = this.f134492h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function2() { // from class: io2.r1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C35237q1.b.m105392h(tracking, interfaceC74589u, function1, (String) obj, (ClickstreamAnalyticsData) obj2);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C25332n0.m75182h(data, modifierM15206a, (Function2) objMo12199O, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m105393g(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m105384e(final String str, final Modifier modifier, final Function0<Unit> function0, final boolean z14, final Function3<? super InterfaceC2039q, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        String strM223057b;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1762090325);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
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
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1762090325, i15, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.Component (RewardsToolbar.kt:118)");
            }
            AbstractC54976y.b bVar = new AbstractC54976y.b(EnumC54973v.f217488e);
            EnumC54971t enumC54971t = z14 ? EnumC54971t.f217476f : EnumC54971t.f217475e;
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "RewardsToolbar");
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(250012199);
                strM223057b = C71330i.m223057b(C9325R.string.rewards_toolbar_close_content_description, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(250112360);
                strM223057b = C71330i.m223057b(C9325R.string.rewards_toolbar_back_content_description, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29279h.m87163d(bVar, enumC54971t, function0, modifierM15206a, null, str, null, false, strM223057b, null, 0.0f, AbstractC62273b.a.f247950b, null, null, null, C76975c.m241308e(-1669608840, true, new a(str, function3), interfaceC3048aMo12172C, 54), interfaceC3048a2, AbstractC54976y.b.f217508d | (i15 & 896) | ((i15 << 15) & 458752), (AbstractC62273b.a.f247951c << 3) | 196608, 30416);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: io2.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C35237q1.m105385f(str, modifier, function0, z14, function3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m105385f(String str, Modifier modifier, Function0 function0, boolean z14, Function3 function3, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m105384e(str, modifier, function0, z14, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011b  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m105386g(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p433mj.LoyaltyRewardsQuery.Data> r19, androidx.compose.p019ui.Modifier r20, iz2.InterfaceC35841c r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, boolean r23, boolean r24, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.InterfaceC2039q, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io2.C35237q1.m105386g(uz2.d, androidx.compose.ui.Modifier, iz2.c, kotlin.jvm.functions.Function0, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m105387h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m105388i(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m105389j(AbstractC76863d abstractC76863d, Modifier modifier, InterfaceC35841c interfaceC35841c, Function0 function0, boolean z14, boolean z15, Function1 function1, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m105386g(abstractC76863d, modifier, interfaceC35841c, function0, z14, z15, function1, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
