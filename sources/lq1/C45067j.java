package lq1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lq1.C45067j;
import md3.AbstractC52073a;
import nq1.AbstractC55875h0;
import p165d1.C21061g;
import p396l2.C42753b;
import p396l2.C42769r;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import sc2.C68226j0;
import tc2.C72095a;
import tz2.InterfaceC74590v;
import uq1.C76216b0;
import uq1.EnumC76225k;

/* compiled from: CarouselImageItem.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a¶\u0001\u0010\u001a\u001a\u00020\u00122\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000b2\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00032#\b\u0002\u0010\u0019\u001a\u001d\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u00120\u0015H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001ac\u0010$\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u001e\u001a\u00020\u000b2\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u0000H\u0007¢\u0006\u0004\b$\u0010%¨\u0006)²\u0006\u000e\u0010&\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010(\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "imageUrl", "imageContentDescription", "", "imageIndex", "Lqc3/a;", "imageAspectRatio", "Lqc3/c;", "imageContentMode", "Lqc3/g;", "imageSize", "", "isPinchToZoomEnabled", "isOnScreenElementsVisible", "isRoomsAndRates", "shouldShowItemDescription", "shouldShowCounter", "Lkotlin/Function0;", "", "onClickListener", "pageCount", "Lkotlin/Function1;", "Lnq1/h0;", "Lkotlin/ParameterName;", "name", "interaction", "i", "(Ljava/lang/String;Ljava/lang/String;ILqc3/a;Lqc3/c;Lqc3/g;ZZZZZLkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", "Landroidx/compose/ui/Modifier;", "modifier", "shouldShowImageDescText", "Lmd3/a;", "egdsTextStyleImageDesc", "egdsTextStyleImageCounter", "testTagImageCounter", "testTagImageDescription", "w", "(Landroidx/compose/ui/Modifier;ZZLjava/lang/String;IILmd3/a;Lmd3/a;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "zoomedIn", "containerYPosition", "imageYPosition", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lq1.j */
/* loaded from: classes18.dex */
public final class C45067j {

    /* compiled from: CarouselImageItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lq1.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f181012d;

        /* renamed from: e */
        public final /* synthetic */ String f181013e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC62205g f181014f;

        /* renamed from: g */
        public final /* synthetic */ EnumC62199a f181015g;

        /* renamed from: h */
        public final /* synthetic */ EnumC62201c f181016h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f181017i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Integer> f181018j;

        public a(String str, String str2, AbstractC62205g abstractC62205g, EnumC62199a enumC62199a, EnumC62201c enumC62201c, Function0<Unit> function0, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f181012d = str;
            this.f181013e = str2;
            this.f181014f = abstractC62205g;
            this.f181015g = enumC62199a;
            this.f181016h = enumC62201c;
            this.f181017i = function0;
            this.f181018j = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m142175h(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            if (C45067j.m142169v(interfaceC53449i1) == 0) {
                C45067j.m142158k(interfaceC53449i1, C42769r.m134845f(coordinates.mo14052b()) / 2);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m142176g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(649146891, i14, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.imageitem.CarouselImageItem.<anonymous>.<anonymous> (CarouselImageItem.kt:105)");
            }
            String str = this.f181012d;
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str == null ? "" : str, false, null, false, 14, null);
            String str2 = this.f181013e;
            String str3 = str2 != null ? str2 : "";
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(671543689);
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f181018j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lq1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45067j.a.m142175h(interfaceC53449i1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18399a0.m45666b(remote, C3519q2.m15206a(C3343t0.m14150a(companion, (Function1) objMo12199O), "imageCarouselView"), str3, this.f181014f, this.f181015g, null, this.f181016h, 0, false, this.f181017i, null, null, null, interfaceC3048a, 48, 0, 7584);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m142176g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0228  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0596  */
    /* JADX WARN: Removed duplicated region for block: B:277:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x012a  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m142156i(final java.lang.String r46, final java.lang.String r47, final int r48, qc3.EnumC62199a r49, @org.jetbrains.annotations.NotNull final qc3.EnumC62201c r50, @org.jetbrains.annotations.NotNull final qc3.AbstractC62205g r51, boolean r52, final boolean r53, boolean r54, boolean r55, boolean r56, kotlin.jvm.functions.Function0<kotlin.Unit> r57, int r58, kotlin.jvm.functions.Function1<? super nq1.AbstractC55875h0, kotlin.Unit> r59, androidx.compose.runtime.InterfaceC3048a r60, final int r61, final int r62, final int r63) {
        /*
            Method dump skipped, instructions count: 1462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lq1.C45067j.m142156i(java.lang.String, java.lang.String, int, qc3.a, qc3.c, qc3.g, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function0, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m142157j(AbstractC55875h0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m142158k(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: l */
    public static final Unit m142159l(InterfaceC53449i1 interfaceC53449i1, InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        if (m142167t(interfaceC53449i1) == 0) {
            m142168u(interfaceC53449i1, C42769r.m134845f(coordinates.mo14052b()) / 2);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m142160m(Function1 function1, InterfaceC53449i1 interfaceC53449i1, float f14, C21061g c21061g, float f15) {
        double d14 = f14;
        if (d14 > 1.0d && !m142165r(interfaceC53449i1)) {
            m142166s(interfaceC53449i1, true);
            function1.invoke(new AbstractC55875h0.a(true));
        } else if (d14 <= 1.0d && m142165r(interfaceC53449i1)) {
            m142166s(interfaceC53449i1, false);
            function1.invoke(new AbstractC55875h0.a(false));
        }
        return f14 > 1.0f;
    }

    /* renamed from: n */
    public static final float m142161n(boolean z14, InterfaceC74590v interfaceC74590v, int i14, Function1 function1, InterfaceC53449i1 interfaceC53449i1, EnumC76225k zoomLevel) {
        Intrinsics.checkNotNullParameter(zoomLevel, "zoomLevel");
        if (z14) {
            C68226j0.m214042a0(interfaceC74590v, C72095a.f289039a.m224952c(i14));
        } else {
            C68226j0.m214042a0(interfaceC74590v, C72095a.f289039a.m224951b(i14));
        }
        m142166s(interfaceC53449i1, zoomLevel != EnumC76225k.f309179d);
        function1.invoke(new AbstractC55875h0.a(m142165r(interfaceC53449i1)));
        return C76216b0.m238743j().invoke(zoomLevel).floatValue();
    }

    /* renamed from: o */
    public static final InterfaceC3324l0 m142162o(final InterfaceC53449i1 interfaceC53449i1, final InterfaceC53449i1 interfaceC53449i12, InterfaceC3327m0 layout, InterfaceC3318j0 measurable, C42753b c42753b) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        Intrinsics.checkNotNullParameter(measurable, "measurable");
        final AbstractC3298c1 abstractC3298c1Mo14089Y0 = measurable.mo14089Y0(c42753b.getValue());
        return InterfaceC3327m0.m14130T0(layout, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new Function1() { // from class: lq1.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C45067j.m142163p(abstractC3298c1Mo14089Y0, interfaceC53449i1, interfaceC53449i12, (AbstractC3298c1.a) obj);
            }
        }, 4, null);
    }

    /* renamed from: p */
    public static final Unit m142163p(AbstractC3298c1 abstractC3298c1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, AbstractC3298c1.a layout) {
        Intrinsics.checkNotNullParameter(layout, "$this$layout");
        AbstractC3298c1.a.m14004i(layout, abstractC3298c1, 0, m142167t(interfaceC53449i1) + m142169v(interfaceC53449i12), 0.0f, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m142164q(String str, String str2, int i14, EnumC62199a enumC62199a, EnumC62201c enumC62201c, AbstractC62205g abstractC62205g, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, Function0 function0, int i15, Function1 function1, int i16, int i17, int i18, InterfaceC3048a interfaceC3048a, int i19) {
        m142156i(str, str2, i14, enumC62199a, enumC62201c, abstractC62205g, z14, z15, z16, z17, z18, function0, i15, function1, interfaceC3048a, C53512x1.m167679a(i16 | 1), C53512x1.m167679a(i17), i18);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final boolean m142165r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m142166s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final int m142167t(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: u */
    public static final void m142168u(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: v */
    public static final int m142169v(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0118  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m142170w(@org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r24, final boolean r25, boolean r26, final java.lang.String r27, final int r28, final int r29, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r30, @org.jetbrains.annotations.NotNull final md3.AbstractC52073a r31, @org.jetbrains.annotations.NotNull final java.lang.String r32, @org.jetbrains.annotations.NotNull final java.lang.String r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: lq1.C45067j.m142170w(androidx.compose.ui.Modifier, boolean, boolean, java.lang.String, int, int, md3.a, md3.a, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m142171x(Modifier modifier, boolean z14, boolean z15, String str, int i14, int i15, AbstractC52073a abstractC52073a, AbstractC52073a abstractC52073a2, String str2, String str3, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m142170w(modifier, z14, z15, str, i14, i15, abstractC52073a, abstractC52073a2, str2, str3, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }
}
