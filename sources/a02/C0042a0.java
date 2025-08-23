package a02;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import c02.C7308i;
import c02.ContentSizeBreakPoints;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import jo.DiscoveryItemsGroup;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import ma3.C46540c;
import md3.AbstractC52073a;
import na3.AbstractC53901a;
import na3.CarouselFreeScrollVisibleItemStyle;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p02.DiscoveryModuleProperties;
import p396l2.C42759h;
import p658v0.C76975c;
import vq1.ScreenBorderRatio;
import zz1.C89008u;
import zz1.DiscoveryCardsProperties;
import zz1.InterfaceC89010v;

/* compiled from: DiscoveryCarouselWrapper.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001aq\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a3\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00002\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0\u000bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"", "singleCarouselIdentifier", "Lp02/c;", "moduleProperties", "Lzz1/w;", "cardsProperties", "", "tripId", "", "Ljo/y5$a;", "cards", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "componentName", "Landroidx/compose/foundation/ScrollState;", "scrollState", "tabIndex", PhoneLaunchActivity.TAG, "(ILp02/c;Lzz1/w;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Landroidx/compose/foundation/ScrollState;Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", "La02/g0;", "config", "size", "card", "d", "(La02/g0;ILandroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "h", "(La02/g0;ILkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;I)V", "k", "(ILzz1/w;Lp02/c;Landroidx/compose/runtime/a;I)La02/g0;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a02.a0 */
/* loaded from: classes19.dex */
public final class C0042a0 {

    /* compiled from: DiscoveryCarouselWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.a0$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f143d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f143d = function3;
        }

        /* renamed from: a */
        public final void m112a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2062728334, i15, -1, "com.eg.shareduicomponents.discovery.carousel.AdaptiveHeightEgdsCarousel.<anonymous> (DiscoveryCarouselWrapper.kt:122)");
            }
            this.f143d.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m112a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCarouselWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.a0$b */
    public static final class b implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<DiscoveryItemsGroup.Card> f144d;

        /* renamed from: e */
        public final /* synthetic */ DiscoveryCardsProperties f145e;

        /* renamed from: f */
        public final /* synthetic */ String f146f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f147g;

        /* renamed from: h */
        public final /* synthetic */ Integer f148h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<DiscoveryItemsGroup.Card> list, DiscoveryCardsProperties discoveryCardsProperties, String str, Function1<? super AbstractC7318s, Unit> function1, Integer num) {
            this.f144d = list;
            this.f145e = discoveryCardsProperties;
            this.f146f = str;
            this.f147g = function1;
            this.f148h = num;
        }

        /* renamed from: a */
        public final void m113a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i16 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1820340429, i16, -1, "com.eg.shareduicomponents.discovery.carousel.DiscoveryCarouselWrapper.<anonymous> (DiscoveryCarouselWrapper.kt:54)");
            }
            C89008u.m279657d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), this.f145e, this.f144d.get(i14).getDiscoveryCard(), i14, this.f146f, this.f147g, this.f148h, InterfaceC89010v.a.f368051a, null, null, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3) | 12582918 | ((i16 << 9) & 7168), 768);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m113a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCarouselWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.a0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, EGDSCarouselConfig> {

        /* renamed from: d */
        public final /* synthetic */ int f149d;

        /* renamed from: e */
        public final /* synthetic */ DiscoveryCardsProperties f150e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryModuleProperties f151f;

        public c(int i14, DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties) {
            this.f149d = i14;
            this.f150e = discoveryCardsProperties;
            this.f151f = discoveryModuleProperties;
        }

        /* renamed from: a */
        public final EGDSCarouselConfig m114a(InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(-1392217545);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1392217545, i14, -1, "com.eg.shareduicomponents.discovery.carousel.DiscoveryCarouselWrapper.<anonymous> (DiscoveryCarouselWrapper.kt:66)");
            }
            EGDSCarouselConfig eGDSCarouselConfigM111k = C0042a0.m111k(this.f149d, this.f150e, this.f151f, interfaceC3048a, (ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return eGDSCarouselConfigM111k;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ EGDSCarouselConfig invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            return m114a(interfaceC3048a, num.intValue());
        }
    }

    /* compiled from: DiscoveryCarouselWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.a0$d */
    public static final class d implements Function3<InterfaceC0051f, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f152d;

        /* renamed from: e */
        public final /* synthetic */ List<DiscoveryItemsGroup.Card> f153e;

        /* renamed from: f */
        public final /* synthetic */ DiscoveryCardsProperties f154f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f155g;

        /* renamed from: h */
        public final /* synthetic */ String f156h;

        /* renamed from: i */
        public final /* synthetic */ String f157i;

        /* JADX WARN: Multi-variable type inference failed */
        public d(int i14, List<DiscoveryItemsGroup.Card> list, DiscoveryCardsProperties discoveryCardsProperties, Function1<? super AbstractC7318s, Unit> function1, String str, String str2) {
            this.f152d = i14;
            this.f153e = list;
            this.f154f = discoveryCardsProperties;
            this.f155g = function1;
            this.f156h = str;
            this.f157i = str2;
        }

        /* renamed from: a */
        public final void m115a(InterfaceC0051f impl, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(impl, "impl");
            if ((i14 & 6) == 0) {
                i15 = ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(impl) : interfaceC3048a.mo12203Q(impl) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(380989366, i15, -1, "com.eg.shareduicomponents.discovery.carousel.DiscoveryCarouselWrapper.<anonymous> (DiscoveryCarouselWrapper.kt:43)");
            }
            C0060m.m157g(this.f152d, this.f153e, this.f154f, this.f155g, this.f156h, this.f157i, null, impl, interfaceC3048a, ((ScreenBorderRatio.f320522e | AbstractC52073a.f208120e) << 6) | ((i15 << 21) & 29360128), 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0051f interfaceC0051f, InterfaceC3048a interfaceC3048a, Integer num) {
            m115a(interfaceC0051f, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCarouselWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a02.a0$e */
    public static final class e implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f158d;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f158d = function3;
        }

        /* renamed from: a */
        public final void m116a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1030304841, i15, -1, "com.eg.shareduicomponents.discovery.carousel.NotAdaptiveEgdsCarousel.<anonymous> (DiscoveryCarouselWrapper.kt:139)");
            }
            this.f158d.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m116a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m104d(final EGDSCarouselConfig eGDSCarouselConfig, final int i14, final ScrollState scrollState, final Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        int i17;
        ScrollState scrollState2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-657784521);
        if ((i15 & 6) == 0) {
            i16 = ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSCarouselConfig) : interfaceC3048aMo12172C.mo12203Q(eGDSCarouselConfig) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            scrollState2 = scrollState;
            i16 |= interfaceC3048aMo12172C.mo12268t(scrollState2) ? 256 : 128;
        } else {
            scrollState2 = scrollState;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-657784521, i16, -1, "com.eg.shareduicomponents.discovery.carousel.AdaptiveHeightEgdsCarousel (DiscoveryCarouselWrapper.kt:114)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146579d(i17, scrollState2, eGDSCarouselConfig.getModifier(), false, false, eGDSCarouselConfig.getContentAlignment(), null, eGDSCarouselConfig.getVisibleItemStyle(), null, eGDSCarouselConfig.m148c(), null, null, null, null, C76975c.m241308e(2062728334, true, new a(function3), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | (CarouselFreeScrollVisibleItemStyle.f216068d << 21) | (AbstractC53901a.a.f216054e << 27), 24576, 15704);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: a02.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0042a0.m105e(eGDSCarouselConfig, i14, scrollState, function3, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m105e(EGDSCarouselConfig eGDSCarouselConfig, int i14, ScrollState scrollState, Function3 function3, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104d(eGDSCarouselConfig, i14, scrollState, function3, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011d  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m106f(int r19, @org.jetbrains.annotations.NotNull final p02.DiscoveryModuleProperties r20, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r21, java.lang.String r22, @org.jetbrains.annotations.NotNull final java.util.List<jo.DiscoveryItemsGroup.Card> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final java.lang.String r25, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.ScrollState r26, java.lang.Integer r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 657
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: a02.C0042a0.m106f(int, p02.c, zz1.w, java.lang.String, java.util.List, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.foundation.ScrollState, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m107g(int i14, DiscoveryModuleProperties discoveryModuleProperties, DiscoveryCardsProperties discoveryCardsProperties, String str, List list, Function1 function1, String str2, ScrollState scrollState, Integer num, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m106f(i14, discoveryModuleProperties, discoveryCardsProperties, str, list, function1, str2, scrollState, num, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m108h(final EGDSCarouselConfig eGDSCarouselConfig, final int i14, final Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(804702399);
        if ((i15 & 6) == 0) {
            i16 = ((i15 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSCarouselConfig) : interfaceC3048aMo12172C.mo12203Q(eGDSCarouselConfig) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(804702399, i16, -1, "com.eg.shareduicomponents.discovery.carousel.NotAdaptiveEgdsCarousel (DiscoveryCarouselWrapper.kt:131)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C46540c.m146583h(i14, eGDSCarouselConfig.getModifier(), eGDSCarouselConfig.getContentAlignment(), C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3), null, eGDSCarouselConfig.getVisibleItemStyle(), null, eGDSCarouselConfig.m148c(), null, false, false, null, null, null, null, C76975c.m241308e(1030304841, true, new e(function3), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i16 >> 3) & 14) | (CarouselFreeScrollVisibleItemStyle.f216068d << 15) | (AbstractC53901a.a.f216054e << 21), 196608, 32592);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: a02.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C0042a0.m109i(eGDSCarouselConfig, i14, function3, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m109i(EGDSCarouselConfig eGDSCarouselConfig, int i14, Function3 function3, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m108h(eGDSCarouselConfig, i14, function3, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final EGDSCarouselConfig m111k(int i14, DiscoveryCardsProperties discoveryCardsProperties, DiscoveryModuleProperties discoveryModuleProperties, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(1298682477);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1298682477, i15, -1, "com.eg.shareduicomponents.discovery.carousel.getEGDSCarouselConfig (DiscoveryCarouselWrapper.kt:148)");
        }
        ContentSizeBreakPoints contentSizeBreakPoints = new C7308i(discoveryCardsProperties.getContentSize()).m30820c(interfaceC3048a, 0).getContentSizeBreakPoints();
        Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "Discovery Carousel " + i14);
        C42759h horizontalPadding = discoveryModuleProperties.getHorizontalPadding();
        EGDSCarouselConfig eGDSCarouselConfig = new EGDSCarouselConfig(modifierM15206a, horizontalPadding == null ? C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b) : horizontalPadding.m134769v(), new CarouselFreeScrollVisibleItemStyle(contentSizeBreakPoints.getSizeS(), contentSizeBreakPoints.getSizeM(), contentSizeBreakPoints.getSizeLorXL()), InterfaceC3070c.INSTANCE.m12809l(), null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSCarouselConfig;
    }
}
