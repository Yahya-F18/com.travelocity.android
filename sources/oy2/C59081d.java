package oy2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.AbstractC18442m;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import fz2.C28644x;
import ix2.AbstractC35723f;
import ix2.C35733p;
import ix2.ClientSideAttributes;
import ix2.InterfaceC35731n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import oy2.C59081d;
import p396l2.C42759h;
import p618te.DynamicCardActionFragment;
import p618te.DynamicCardCarouselFragment;
import p618te.VacDynamicCardFragment;
import p658v0.C76975c;
import re.VacAnalyticsFragment;
import wq1.C80246j;

/* compiled from: DynamicCardCarousel.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001ae\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022:\u0010\f\u001a6\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00042\u0006\u0010\r\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lte/v0;", "src", "Lkotlin/Function2;", "Lte/j0;", "Lkotlin/ParameterName;", "name", "cardActionFrag", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "handleAction", "messageId", "b", "(Landroidx/compose/ui/Modifier;Lte/v0;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy2.d */
/* loaded from: classes2.dex */
public final class C59081d {

    /* compiled from: DynamicCardCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy2.d$a */
    public static final class a implements Function5<InterfaceC2021k, Integer, C42759h, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f234909d;

        /* renamed from: e */
        public final /* synthetic */ List<DynamicCardCarouselFragment.Card> f234910e;

        /* renamed from: f */
        public final /* synthetic */ List<VacDynamicCardFragment> f234911f;

        /* renamed from: g */
        public final /* synthetic */ Function2<DynamicCardActionFragment, String, Unit> f234912g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String str, List<DynamicCardCarouselFragment.Card> list, List<VacDynamicCardFragment> list2, Function2<? super DynamicCardActionFragment, ? super String, Unit> function2) {
            this.f234909d = str;
            this.f234910e = list;
            this.f234911f = list2;
            this.f234912g = function2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v0, types: [T, ix2.b] */
        /* renamed from: h */
        public static final Unit m184880h(Function2 function2, List list, int i14, AbstractC35723f.DcfCard dcfCard, Ref.ObjectRef objectRef, InterfaceC35731n interfaceC35731n, VacAnalyticsFragment vacAnalyticsFragment, DynamicCardActionFragment dynamicCardActionFragment, String str, String str2) {
            function2.invoke(dynamicCardActionFragment, str);
            if (((VacDynamicCardFragment) list.get(i14)).m225881d() != null) {
                dcfCard.m106879c(str2);
                dcfCard.m106880d(str);
                ?? M106866b = ClientSideAttributes.m106866b((ClientSideAttributes) objectRef.f160328d, null, null, C41076s.m123584f(TuplesKt.m122991a(dcfCard.getRawValue(), dcfCard)), null, 11, null);
                objectRef.f160328d = M106866b;
                InterfaceC35731n.a.m106908c(interfaceC35731n, vacAnalyticsFragment, M106866b, null, null, null, 24, null);
            }
            return Unit.f159932a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r12v1, types: [T, ix2.b] */
        /* renamed from: g */
        public final void m184881g(InterfaceC2021k AdaptiveHeightScrollable, final int i14, float f14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Object next;
            Intrinsics.checkNotNullParameter(AdaptiveHeightScrollable, "$this$AdaptiveHeightScrollable");
            if ((i15 & 48) == 0) {
                i16 = (interfaceC3048a.mo12283y(i14) ? 32 : 16) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 384) == 0) {
                i16 |= interfaceC3048a.mo12277w(f14) ? 256 : 128;
            }
            int i17 = i16;
            if ((i17 & 1169) == 1168 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(695123334, i17, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.VacDynamicCardCarouselV3.<anonymous> (DynamicCardCarousel.kt:49)");
            }
            final InterfaceC35731n interfaceC35731n = (InterfaceC35731n) interfaceC3048a.mo12231e(C35733p.m106914c());
            final AbstractC35723f.DcfCard dcfCard = new AbstractC35723f.DcfCard(this.f234909d, String.valueOf(i14), null, "cardCarousel", null, Integer.valueOf(this.f234910e.size()), Integer.valueOf(i14 + 1), null, 148, null);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f160328d = new ClientSideAttributes(null, null, C41076s.m123584f(TuplesKt.m122991a(dcfCard.getRawValue(), dcfCard)), this.f234909d, 3, null);
            List<VacDynamicCardFragment.Analytic> listM225879b = this.f234911f.get(i14).m225879b();
            VacAnalyticsFragment vacAnalyticsFragment = null;
            if (listM225879b != null) {
                Iterator<T> it = listM225879b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it.next();
                        if (((VacDynamicCardFragment.Analytic) next).getVacAnalyticsFragment().getOnVirtualAgentControlInteractionAnalyticEvent() != null) {
                            break;
                        }
                    }
                }
                VacDynamicCardFragment.Analytic analytic = (VacDynamicCardFragment.Analytic) next;
                if (analytic != null) {
                    vacAnalyticsFragment = analytic.getVacAnalyticsFragment();
                }
            }
            final VacAnalyticsFragment vacAnalyticsFragment2 = vacAnalyticsFragment;
            VacDynamicCardFragment vacDynamicCardFragment = this.f234911f.get(i14);
            ClientSideAttributes clientSideAttributes = (ClientSideAttributes) objectRef.f160328d;
            final Function2<DynamicCardActionFragment, String, Unit> function2 = this.f234912g;
            final List<VacDynamicCardFragment> list = this.f234911f;
            C59082d0.m184906Y(null, f14, vacDynamicCardFragment, null, new Function3() { // from class: oy2.c
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return C59081d.a.m184880h(function2, list, i14, dcfCard, objectRef, interfaceC35731n, vacAnalyticsFragment2, (DynamicCardActionFragment) obj, (String) obj2, (String) obj3);
                }
            }, clientSideAttributes, interfaceC3048a, (i17 >> 3) & 112, 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, C42759h c42759h, InterfaceC3048a interfaceC3048a, Integer num2) {
            m184881g(interfaceC2021k, num.intValue(), c42759h.m134769v(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m184877b(Modifier modifier, @NotNull final DynamicCardCarouselFragment src, @NotNull final Function2<? super DynamicCardActionFragment, ? super String, Unit> handleAction, @NotNull final String messageId, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(handleAction, "handleAction");
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-435455664);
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
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(src) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(handleAction) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(messageId) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-435455664, i16, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.dynamiccard.VacDynamicCardCarouselV3 (DynamicCardCarousel.kt:22)");
            }
            List<DynamicCardCarouselFragment.Card> listM226262a = src.m226262a();
            if (listM226262a != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<DynamicCardCarouselFragment.Card> it = listM226262a.iterator();
                while (it.hasNext()) {
                    VacDynamicCardFragment vacDynamicCardFragmentM85353m = new C28644x().m85353m(it.next().getCardPayload());
                    if (vacDynamicCardFragmentM85353m != null) {
                        arrayList.add(vacDynamicCardFragmentM85353m);
                    }
                }
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C80246j.m253598v(null, arrayList.size(), C59075a.f234883a.m184874a(), modifier4, null, new AbstractC18442m.b(true, false, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), AbstractC18442m.VisibleItemsConfig.m46080b(new AbstractC18442m.VisibleItemsConfig(0, 0, 0, 0, 0, 31, null), 1, 2, 3, 0, 4, 8, null), 2, null), 0.0f, null, false, false, null, C76975c.m241308e(695123334, true, new a(messageId, listM226262a, arrayList, handleAction), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i16 << 9) & 7168) | 390 | (AbstractC18442m.b.f57332f << 15), 48, 2000);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C59081d.m184878c(modifier3, src, handleAction, messageId, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m184878c(Modifier modifier, DynamicCardCarouselFragment dynamicCardCarouselFragment, Function2 function2, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m184877b(modifier, dynamicCardCarouselFragment, function2, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
