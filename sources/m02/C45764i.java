package m02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import java.util.List;
import jo.DiscoveryContainer;
import jo.DiscoveryItemsGroup;
import k02.C38579j;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.C45764i;
import m02.InterfaceC45772k;
import md0.nh0;
import md3.AbstractC52073a;
import o02.C56487s;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p02.DiscoveryModuleProperties;
import r02.C63526g;
import r02.InterfaceC63520a;
import rz2.C66903q;
import t02.C71274b0;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import vq1.ScreenBorderRatio;
import zz1.DiscoveryCardsProperties;

/* compiled from: CollectionDiscoveryModule.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0084\u0001\u0010\u0014\u001a\u00020\u00102\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2#\b\u0002\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u000bH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001aM\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lfo/b$r;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "", "componentName", "pageName", "Lm02/k;", "style", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "success", "", "onLoaded", "Lc02/s;", "interaction", PhoneLaunchActivity.TAG, "(Ln0/d3;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Lm02/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lfo/b$m;", "data", "Lp02/c;", "moduleProperties", "Lzz1/w;", "cardsProperties", "k", "(Lfo/b$m;Lp02/c;Lzz1/w;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m02.i */
/* loaded from: classes19.dex */
public final class C45764i {

    /* compiled from: CollectionDiscoveryModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.i$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC45772k f183775d;

        public a(InterfaceC45772k interfaceC45772k) {
            this.f183775d = interfaceC45772k;
        }

        /* renamed from: a */
        public final void m144159a(InterfaceC3048a interfaceC3048a, int i14) {
            nh0 contentSize;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1212609191, i14, -1, "com.eg.shareduicomponents.discovery.modules.CollectionDiscoveryModule.<anonymous> (CollectionDiscoveryModule.kt:58)");
            }
            InterfaceC45772k interfaceC45772k = this.f183775d;
            if (interfaceC45772k instanceof InterfaceC45772k.DISCOVERY) {
                contentSize = ((InterfaceC45772k.DISCOVERY) interfaceC45772k).getCardsProperties().getContentSize();
            } else {
                if (!(interfaceC45772k instanceof InterfaceC45772k.HERO)) {
                    throw new NoWhenBranchMatchedException();
                }
                contentSize = nh0.f196374h;
            }
            nh0 nh0Var = contentSize;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C45775k2.m144181b(nh0Var, C1998d1.m7342e(c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), 4, null), null, null, interfaceC3048a, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m144159a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CollectionDiscoveryModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: m02.i$b */
    public static final class b implements Function3<CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC63520a f183776d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f183777e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC45772k f183778f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f183779g;

        /* renamed from: h */
        public final /* synthetic */ String f183780h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC63520a interfaceC63520a, Function1<? super AbstractC7318s, Unit> function1, InterfaceC45772k interfaceC45772k, Modifier modifier, String str) {
            this.f183776d = interfaceC63520a;
            this.f183777e = function1;
            this.f183778f = interfaceC45772k;
            this.f183779g = modifier;
            this.f183780h = str;
        }

        /* renamed from: h */
        public static final Unit m144161h(InterfaceC63520a interfaceC63520a, CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, Function1 function1, AbstractC7318s event) {
            Intrinsics.checkNotNullParameter(event, "event");
            interfaceC63520a.mo197760a(collectionLodgingCarousel, event, function1);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m144162g(final CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel data, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1259030399, i14, -1, "com.eg.shareduicomponents.discovery.modules.CollectionDiscoveryModule.<anonymous> (CollectionDiscoveryModule.kt:71)");
            }
            interfaceC3048a.mo12271u(-2094003235);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f183776d) | interfaceC3048a.mo12203Q(data) | interfaceC3048a.mo12268t(this.f183777e);
            final InterfaceC63520a interfaceC63520a = this.f183776d;
            final Function1<AbstractC7318s, Unit> function1 = this.f183777e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: m02.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45764i.b.m144161h(interfaceC63520a, data, function1, (AbstractC7318s) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            InterfaceC45772k interfaceC45772k = this.f183778f;
            if (interfaceC45772k instanceof InterfaceC45772k.DISCOVERY) {
                interfaceC3048a.mo12271u(-2093994069);
                C45764i.m144156k(data, ((InterfaceC45772k.DISCOVERY) this.f183778f).getModuleProperties(), ((InterfaceC45772k.DISCOVERY) this.f183778f).getCardsProperties(), function12, this.f183779g, this.f183780h, interfaceC3048a, (i14 & 14) | ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 6));
                interfaceC3048a.mo12262r();
            } else {
                if (!(interfaceC45772k instanceof InterfaceC45772k.HERO)) {
                    interfaceC3048a.mo12271u(-2093995865);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-2093981464);
                C56487s.m176001M(this.f183779g, data, this.f183780h, function12, ((InterfaceC45772k.HERO) this.f183778f).getHeroCarouselProperties().getScrimColor(), ((InterfaceC45772k.HERO) this.f183778f).getHeroCarouselProperties().getScrimAlpha(), interfaceC3048a, (i14 << 3) & 112);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, InterfaceC3048a interfaceC3048a, Integer num) {
            m144162g(collectionLodgingCarousel, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010f  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m144151f(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<fo.CollectionLodgingCarouselComponentLoadQuery.Data>> r20, androidx.compose.p019ui.Modifier r21, java.lang.String r22, java.lang.String r23, @org.jetbrains.annotations.NotNull final m02.InterfaceC45772k r24, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m02.C45764i.m144151f(n0.d3, androidx.compose.ui.Modifier, java.lang.String, java.lang.String, m02.k, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m144152g(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel m144153h(AbstractC76863d.Success DiscoveryEGResultHandler) {
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        return ((CollectionLodgingCarouselComponentLoadQuery.Data) DiscoveryEGResultHandler.mo240752a()).getCollectionLodgingCarousel();
    }

    /* renamed from: i */
    public static final List m144154i(CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel DiscoveryEGResultHandler) {
        CollectionLodgingCarouselComponentLoadQuery.OnCollectionCarouselMediaTilesBody onCollectionCarouselMediaTilesBody;
        List<CollectionLodgingCarouselComponentLoadQuery.Tile> listM82291d;
        Intrinsics.checkNotNullParameter(DiscoveryEGResultHandler, "$this$DiscoveryEGResultHandler");
        CollectionLodgingCarouselComponentLoadQuery.CollectionBody collectionBody = DiscoveryEGResultHandler.getCollectionBody();
        return (collectionBody == null || (onCollectionCarouselMediaTilesBody = collectionBody.getOnCollectionCarouselMediaTilesBody()) == null || (listM82291d = onCollectionCarouselMediaTilesBody.m82291d()) == null) ? C41063f.m123527n() : listM82291d;
    }

    /* renamed from: j */
    public static final Unit m144155j(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, String str, String str2, InterfaceC45772k interfaceC45772k, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m144151f(interfaceC53426d3, modifier, str, str2, interfaceC45772k, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m144156k(final CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, final DiscoveryModuleProperties discoveryModuleProperties, final DiscoveryCardsProperties discoveryCardsProperties, final Function1<? super AbstractC7318s, Unit> function1, final Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Modifier modifierM7351n;
        DiscoveryItemsGroup.OnDiscoveryContainer onDiscoveryContainer;
        DiscoveryContainer discoveryContainer;
        DiscoveryContainer.Wrapper wrapper;
        float fM48461s5;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1420910952);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(collectionLodgingCarousel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(discoveryModuleProperties) : interfaceC3048aMo12172C.mo12203Q(discoveryModuleProperties) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(discoveryCardsProperties) : interfaceC3048aMo12172C.mo12203Q(discoveryCardsProperties) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1420910952, i15, -1, "com.eg.shareduicomponents.discovery.modules.DiscoveryContent (CollectionDiscoveryModule.kt:120)");
            }
            DiscoveryItemsGroup discoveryItemsGroupM197797l = C63526g.m197797l(collectionLodgingCarousel, C71274b0.m222936a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M())));
            if (discoveryItemsGroupM197797l != null) {
                interfaceC3048aMo12172C.mo12271u(-396370487);
                if (modifier == null) {
                    Modifier modifierM7560D = C2043r1.m7560D(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), InterfaceC3070c.INSTANCE.m12806i(), true);
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    float fM48144E5 = c18518c.m48144E5(interfaceC3048aMo12172C, i16);
                    float fM48144E52 = c18518c.m48144E5(interfaceC3048aMo12172C, i16);
                    float fM48144E53 = c18518c.m48144E5(interfaceC3048aMo12172C, i16);
                    if (discoveryItemsGroupM197797l.m112619c().size() == 1) {
                        interfaceC3048aMo12172C.mo12271u(-396359081);
                        fM48461s5 = c18518c.m48144E5(interfaceC3048aMo12172C, i16);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-396357609);
                        fM48461s5 = c18518c.m48461s5(interfaceC3048aMo12172C, i16);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    modifierM7351n = C1998d1.m7351n(modifierM7560D, fM48144E5, fM48144E52, fM48461s5, fM48144E53);
                } else {
                    modifierM7351n = modifier;
                }
                interfaceC3048aMo12172C.mo12262r();
                DiscoveryItemsGroup.Container container = discoveryItemsGroupM197797l.getContainer();
                int i17 = i15 << 9;
                C38579j.m115413m(0, discoveryCardsProperties, modifierM7351n, null, discoveryModuleProperties, discoveryItemsGroupM197797l, function1, (container == null || (onDiscoveryContainer = container.getOnDiscoveryContainer()) == null || (discoveryContainer = onDiscoveryContainer.getDiscoveryContainer()) == null || (wrapper = discoveryContainer.getWrapper()) == null) ? null : wrapper.getEgdsExpandoCardFragment(), str, null, null, interfaceC3048aMo12172C, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3) | 6 | ((i15 >> 3) & 112) | (57344 & i17) | (3670016 & i17) | (i17 & 234881024), 0, 1544);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: m02.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45764i.m144157l(collectionLodgingCarousel, discoveryModuleProperties, discoveryCardsProperties, function1, modifier, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m144157l(CollectionLodgingCarouselComponentLoadQuery.CollectionLodgingCarousel collectionLodgingCarousel, DiscoveryModuleProperties discoveryModuleProperties, DiscoveryCardsProperties discoveryCardsProperties, Function1 function1, Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m144156k(collectionLodgingCarousel, discoveryModuleProperties, discoveryCardsProperties, function1, modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
