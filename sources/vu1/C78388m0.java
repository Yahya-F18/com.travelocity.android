package vu1;

import ab3.C0438i;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import db3.C21575f;
import defpackage.C7289c0;
import java.util.Iterator;
import java.util.List;
import jd3.CellBorder;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pa0;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import re.CreditCardApplicationBenefitCardContainer;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;
import sb3.EnumC68180e;
import su1.C69811z0;

/* compiled from: PillarPageCardContainer.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aW\u0010\r\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001aW\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\u0011\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0004\u0012\u00020\t0\u000b2\u001a\u0010\u0013\u001a\u0016\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u000f\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aO\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aO\u0010\u0018\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t0\u000bH\u0003¢\u0006\u0004\b\u0018\u0010\u0017\u001a#\u0010\u001c\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lre/oj;", "data", "Lvu1/b;", LocalState.JSON_PROPERTY_PARENT, "Lkotlin/Function2;", "Lke/s3;", "Lmd0/pa0;", "", "onApplyClick", "Lkotlin/Function1;", "onLinkClick", "k", "(Landroidx/compose/ui/Modifier;Lre/oj;Lvu1/b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "Lre/oj$a;", "cardInfoContent", "Lre/oj$b;", "disclaimerContent", "e", "(Landroidx/compose/ui/Modifier;Lre/oj;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "g", "(Landroidx/compose/ui/Modifier;Lre/oj;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "i", "", "drawOnTop", "drawVertical", "m", "(Landroidx/compose/ui/Modifier;ZZ)Landroidx/compose/ui/Modifier;", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vu1.m0 */
/* loaded from: classes18.dex */
public final class C78388m0 {

    /* compiled from: PillarPageCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vu1.m0$a */
    public static final class a implements Function3<List<? extends CreditCardApplicationBenefitCardContainer.CardInfo>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<UiLinkAction, pa0, Unit> f321108d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f321109e;

        /* compiled from: PillarPageCardContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vu1.m0$a$a, reason: collision with other inner class name */
        public static final class C90262a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ CreditCardApplicationBenefitCardContainer.CardInfo f321110d;

            /* renamed from: e */
            public final /* synthetic */ Function2<UiLinkAction, pa0, Unit> f321111e;

            /* renamed from: f */
            public final /* synthetic */ Function1<UiLinkAction, Unit> f321112f;

            /* JADX WARN: Multi-variable type inference failed */
            public C90262a(CreditCardApplicationBenefitCardContainer.CardInfo cardInfo, Function2<? super UiLinkAction, ? super pa0, Unit> function2, Function1<? super UiLinkAction, Unit> function1) {
                this.f321110d = cardInfo;
                this.f321111e = function2;
                this.f321112f = function1;
            }

            /* renamed from: a */
            public final void m246223a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-809907391, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ComparisonHeaderCardContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PillarPageCardContainer.kt:95)");
                }
                C78395q.m246243q(null, this.f321110d, EnumC78363b.f320990d, this.f321111e, this.f321112f, interfaceC3048a, 384, 1);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m246223a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super UiLinkAction, ? super pa0, Unit> function2, Function1<? super UiLinkAction, Unit> function1) {
            this.f321108d = function2;
            this.f321109e = function1;
        }

        /* renamed from: a */
        public final void m246222a(List<CreditCardApplicationBenefitCardContainer.CardInfo> cardInfoList, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(cardInfoList, "cardInfoList");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1126031121, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ComparisonHeaderCardContainer.<anonymous> (PillarPageCardContainer.kt:77)");
            }
            Modifier modifierM7555a = C2042r0.m7555a(C2043r1.m7559C(Modifier.INSTANCE, 0.0f, C42759h.m134762p(340), 1, null), EnumC2048t0.Max);
            C2008g c2008g = C2008g.f10113a;
            float fM48112A5 = C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b);
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            C2008g.e eVarM7435p = c2008g.m7435p(fM48112A5, companion.m12804g());
            Function2<UiLinkAction, pa0, Unit> function2 = this.f321108d;
            Function1<UiLinkAction, Unit> function1 = this.f321109e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, companion.m12809l(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7555a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(1244299805);
            Iterator<T> it = cardInfoList.iterator();
            while (it.hasNext()) {
                C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, EnumC68180e.f272738d, C76975c.m241308e(-809907391, true, new C90262a((CreditCardApplicationBenefitCardContainer.CardInfo) it.next(), function2, function1), interfaceC3048a2, 54)), null, null, null, EnumC68178c.f272728e, false, false, 110, null), InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), null, interfaceC3048a2, EGDSCardAttributes.f272704i, 4);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CreditCardApplicationBenefitCardContainer.CardInfo> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m246222a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PillarPageCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vu1.m0$b */
    public static final class b implements Function3<List<? extends CreditCardApplicationBenefitCardContainer.CardInfo>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<UiLinkAction, pa0, Unit> f321113d;

        /* renamed from: e */
        public final /* synthetic */ Function1<UiLinkAction, Unit> f321114e;

        /* compiled from: PillarPageCardContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: vu1.m0$b$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2035o1 f321115d;

            /* renamed from: e */
            public final /* synthetic */ int f321116e;

            /* renamed from: f */
            public final /* synthetic */ List<CreditCardApplicationBenefitCardContainer.CardInfo> f321117f;

            /* renamed from: g */
            public final /* synthetic */ CreditCardApplicationBenefitCardContainer.CardInfo f321118g;

            /* renamed from: h */
            public final /* synthetic */ Function2<UiLinkAction, pa0, Unit> f321119h;

            /* renamed from: i */
            public final /* synthetic */ Function1<UiLinkAction, Unit> f321120i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC2035o1 interfaceC2035o1, int i14, List<CreditCardApplicationBenefitCardContainer.CardInfo> list, CreditCardApplicationBenefitCardContainer.CardInfo cardInfo, Function2<? super UiLinkAction, ? super pa0, Unit> function2, Function1<? super UiLinkAction, Unit> function1) {
                this.f321115d = interfaceC2035o1;
                this.f321116e = i14;
                this.f321117f = list;
                this.f321118g = cardInfo;
                this.f321119h = function2;
                this.f321120i = function1;
            }

            /* renamed from: a */
            public final void m246225a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1157801615, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ComparisonTableCardContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PillarPageCardContainer.kt:133)");
                }
                C78395q.m246243q(C1998d1.m7348k(C78388m0.m246221m(InterfaceC2035o1.m7538e(this.f321115d, Modifier.INSTANCE, 1.0f, false, 2, null), true, this.f321116e != C41063f.m123529p(this.f321117f)), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), this.f321118g, EnumC78363b.f320991e, this.f321119h, this.f321120i, interfaceC3048a, 384, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m246225a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super UiLinkAction, ? super pa0, Unit> function2, Function1<? super UiLinkAction, Unit> function1) {
            this.f321113d = function2;
            this.f321114e = function1;
        }

        /* renamed from: a */
        public final void m246224a(List<CreditCardApplicationBenefitCardContainer.CardInfo> it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-846378522, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ComparisonTableCardContainer.<anonymous> (PillarPageCardContainer.kt:130)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            Function2<UiLinkAction, pa0, Unit> function2 = this.f321113d;
            Function1<UiLinkAction, Unit> function1 = this.f321114e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a.mo12271u(-609894715);
            int i15 = 0;
            for (Object obj : it) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                List<CreditCardApplicationBenefitCardContainer.CardInfo> list = it;
                C21575f.m63405d(C69811z0.m217926a(interfaceC3048a, 0), C76975c.m241308e(1157801615, true, new a(c2038p1, i15, list, (CreditCardApplicationBenefitCardContainer.CardInfo) obj, function2, function1), interfaceC3048a, 54), interfaceC3048a, 48, 0);
                i15 = i16;
                it = list;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends CreditCardApplicationBenefitCardContainer.CardInfo> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m246224a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PillarPageCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vu1.m0$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f321121a;

        static {
            int[] iArr = new int[EnumC78363b.values().length];
            try {
                iArr[EnumC78363b.f320990d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC78363b.f320991e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f321121a = iArr;
        }
    }

    /* compiled from: PillarPageCardContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: vu1.m0$d */
    public static final class d implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ boolean f321122d;

        /* renamed from: e */
        public final /* synthetic */ boolean f321123e;

        public d(boolean z14, boolean z15) {
            this.f321122d = z14;
            this.f321123e = z15;
        }

        /* renamed from: a */
        public final Modifier m246226a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(891321779);
            if (C3049b.m12463J()) {
                C3049b.m12472S(891321779, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.cardInfoBorder.<anonymous> (PillarPageCardContainer.kt:163)");
            }
            CellBorder cellBorder = new CellBorder(C42759h.m134762p(1), C7289c0.m30707a(interfaceC3048a, 0), null);
            Modifier modifierM1314n = C0438i.m1314n(Modifier.INSTANCE, null, this.f321122d ? cellBorder : null, this.f321123e ? cellBorder : null, cellBorder, 1, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM1314n;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m246226a(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: e */
    public static final void m246213e(Modifier modifier, final CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer, final Function3<? super List<CreditCardApplicationBenefitCardContainer.CardInfo>, ? super InterfaceC3048a, ? super Integer, Unit> function3, final Function3<? super List<CreditCardApplicationBenefitCardContainer.Disclaimer>, ? super InterfaceC3048a, ? super Integer, Unit> function32, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1841615104);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(creditCardApplicationBenefitCardContainer) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function32) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1841615104, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.CardContainerLayout (PillarPageCardContainer.kt:56)");
            }
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            function3.invoke(creditCardApplicationBenefitCardContainer.m202133a(), interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 112));
            function32.invoke(creditCardApplicationBenefitCardContainer.m202134b(), interfaceC3048aMo12172C, Integer.valueOf((i16 >> 6) & 112));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78388m0.m246214f(modifier2, creditCardApplicationBenefitCardContainer, function3, function32, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m246214f(Modifier modifier, CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer, Function3 function3, Function3 function32, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246213e(modifier, creditCardApplicationBenefitCardContainer, function3, function32, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m246215g(Modifier modifier, final CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer, final Function2<? super UiLinkAction, ? super pa0, Unit> function2, final Function1<? super UiLinkAction, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-223929627);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(creditCardApplicationBenefitCardContainer) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-223929627, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.ComparisonHeaderCardContainer (PillarPageCardContainer.kt:72)");
            }
            m246213e(C3519q2.m15206a(modifier, "pillarPageComparisonHeaderCardContainer"), creditCardApplicationBenefitCardContainer, C76975c.m241308e(1126031121, true, new a(function2, function1), interfaceC3048aMo12172C, 54), C78369d.f321013a.m246136a(), interfaceC3048aMo12172C, (i16 & 112) | 3456, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.k0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78388m0.m246216h(modifier2, creditCardApplicationBenefitCardContainer, function2, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m246216h(Modifier modifier, CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246215g(modifier, creditCardApplicationBenefitCardContainer, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246217i(androidx.compose.p019ui.Modifier r17, final re.CreditCardApplicationBenefitCardContainer r18, final kotlin.jvm.functions.Function2<? super ke.UiLinkAction, ? super md0.pa0, kotlin.Unit> r19, final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 233
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vu1.C78388m0.m246217i(androidx.compose.ui.Modifier, re.oj, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m246218j(Modifier modifier, CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246217i(modifier, creditCardApplicationBenefitCardContainer, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m246219k(Modifier modifier, @NotNull final CreditCardApplicationBenefitCardContainer data, @NotNull final EnumC78363b parent, @NotNull final Function2<? super UiLinkAction, ? super pa0, Unit> onApplyClick, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(onApplyClick, "onApplyClick");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2024945866);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(parent) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onApplyClick) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2024945866, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.common.PillarPageBenefitCardContainer (PillarPageCardContainer.kt:41)");
            }
            int i18 = c.f321121a[parent.ordinal()];
            if (i18 == 1) {
                modifier2 = modifier;
                interfaceC3048aMo12172C.mo12271u(1492858656);
                int i19 = i16 >> 3;
                m246215g(modifier2, data, onApplyClick, onLinkClick, interfaceC3048aMo12172C, (i16 & WebSocketProtocol.PAYLOAD_SHORT) | (i19 & 896) | (i19 & 7168), 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i18 != 2) {
                    interfaceC3048aMo12172C.mo12271u(1492856437);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(1492862879);
                int i24 = i16 >> 3;
                modifier2 = modifier;
                m246217i(modifier2, data, onApplyClick, onLinkClick, interfaceC3048aMo12172C, (i16 & WebSocketProtocol.PAYLOAD_SHORT) | (i24 & 896) | (i24 & 7168), 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vu1.i0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78388m0.m246220l(modifier3, data, parent, onApplyClick, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m246220l(Modifier modifier, CreditCardApplicationBenefitCardContainer creditCardApplicationBenefitCardContainer, EnumC78363b enumC78363b, Function2 function2, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246219k(modifier, creditCardApplicationBenefitCardContainer, enumC78363b, function2, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: m */
    public static final Modifier m246221m(@NotNull Modifier modifier, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, new d(z14, z15), 1, null);
    }
}
