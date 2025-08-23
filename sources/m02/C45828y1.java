package m02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expediagroup.egds.tokens.C18518c;
import dd3.EnumC21643f;
import fo.DiscoveryRecentActivityModuleQuery;
import java.util.List;
import jo.DiscoveryContainer;
import jo.DiscoveryItemsGroup;
import k02.C38579j;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import p02.DiscoveryModuleProperties;
import sy.EgdsExpandoCardFragment;
import uz2.AbstractC76863d;
import vq1.ScreenBorderRatio;
import zz1.DiscoveryCardsProperties;

/* compiled from: DiscoveryRecentActivityModule.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\u001aW\u0010\u000f\u001a\u00020\u00072\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u0012\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00008\nX\u008a\u0084\u0002"}, m122960d2 = {"Luz2/d;", "Lfo/c$b;", "result", "Lzz1/w;", "cardsProperties", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Landroidx/compose/ui/Modifier;", "modifier", "Lp02/c;", "moduleProperties", "", "componentName", "d", "(Luz2/d;Lzz1/w;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lp02/c;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "internalData", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.y1 */
/* loaded from: classes19.dex */
public final class C45828y1 {

    /* compiled from: DiscoveryRecentActivityModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.y1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DiscoveryCardsProperties f184140d;

        public a(DiscoveryCardsProperties discoveryCardsProperties) {
            this.f184140d = discoveryCardsProperties;
        }

        /* renamed from: a */
        public final void m144351a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1597546843, i14, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryRecentActivityModule.<anonymous> (DiscoveryRecentActivityModule.kt:184)");
            }
            C45775k2.m144181b(this.f184140d.getContentSize(), C1998d1.m7340c(0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 1, null), EnumC21643f.f74846d, null, interfaceC3048a, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144351a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryRecentActivityModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.y1$b */
    public static final class b implements Function3<DiscoveryRecentActivityModuleQuery.RecentActivitiesModule, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f184141d;

        /* renamed from: e */
        public final /* synthetic */ DiscoveryCardsProperties f184142e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryModuleProperties f184143f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f184144g;

        /* renamed from: h */
        public final /* synthetic */ String f184145h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties, Function1<? super AbstractC7318s, Unit> function1, String str) {
            this.f184141d = modifier;
            this.f184142e = discoveryCardsProperties;
            this.f184143f = discoveryModuleProperties;
            this.f184144g = function1;
            this.f184145h = str;
        }

        /* renamed from: a */
        public final void m144352a(DiscoveryRecentActivityModuleQuery.RecentActivitiesModule data, InterfaceC3048a interfaceC3048a, int i14) {
            DiscoveryItemsGroup.OnDiscoveryContainer onDiscoveryContainer;
            DiscoveryContainer discoveryContainer;
            DiscoveryContainer.Wrapper wrapper;
            Intrinsics.checkNotNullParameter(data, "data");
            if (C3049b.m12463J()) {
                C3049b.m12472S(2115459063, i14, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryRecentActivityModule.<anonymous> (DiscoveryRecentActivityModule.kt:191)");
            }
            DiscoveryItemsGroup discoveryItemsGroup = data.getDiscoveryItemsGroup();
            EgdsExpandoCardFragment egdsExpandoCardFragment = null;
            Modifier modifierM7560D = C2043r1.m7560D(C2043r1.m7573h(this.f184141d, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12806i(), true);
            DiscoveryItemsGroup.Container container = data.getDiscoveryItemsGroup().getContainer();
            if (container != null && (onDiscoveryContainer = container.getOnDiscoveryContainer()) != null && (discoveryContainer = onDiscoveryContainer.getDiscoveryContainer()) != null && (wrapper = discoveryContainer.getWrapper()) != null) {
                egdsExpandoCardFragment = wrapper.getEgdsExpandoCardFragment();
            }
            C38579j.m115413m(0, this.f184142e, modifierM7560D, null, this.f184143f, discoveryItemsGroup, this.f184144g, egdsExpandoCardFragment, this.f184145h, null, null, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3) | 6, 0, 1544);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(DiscoveryRecentActivityModuleQuery.RecentActivitiesModule recentActivitiesModule, InterfaceC3048a interfaceC3048a, Integer num) {
            m144352a(recentActivitiesModule, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144347d(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<fo.DiscoveryRecentActivityModuleQuery.Data> r17, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r19, androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r21, java.lang.String r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45828y1.m144347d(uz2.d, zz1.w, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, p02.c, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final DiscoveryRecentActivityModuleQuery.RecentActivitiesModule m144348e(AbstractC76863d.Success DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        DiscoveryRecentActivityModuleQuery.Data data = (DiscoveryRecentActivityModuleQuery.Data) DiscoveryEGResultHandler.mo240752a();
        if (data != null) {
            return data.getRecentActivitiesModule();
        }
        return null;
    }

    /* renamed from: f */
    public static final List m144349f(DiscoveryRecentActivityModuleQuery.RecentActivitiesModule DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return DiscoveryEGResultHandler.getDiscoveryItemsGroup().m112619c();
    }

    /* renamed from: g */
    public static final Unit m144350g(AbstractC76863d abstractC76863d, DiscoveryCardsProperties discoveryCardsProperties, Function1 function1, Modifier modifier, DiscoveryModuleProperties discoveryModuleProperties, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144347d(abstractC76863d, discoveryCardsProperties, function1, modifier, discoveryModuleProperties, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
