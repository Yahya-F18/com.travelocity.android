package ng2;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ig2.AbstractC34493x6;
import ig2.C34337j7;
import ig2.C34504y6;
import ig2.EnumC34258d0;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ng2.C55067a0;
import nq1.ImageCarouselData;
import p497oy.LodgingDialogToolbar;
import p497oy.LodgingHeader;
import rf2.AbstractC65360e0;
import rz2.C66903q;
import s72.C68042r;
import sy.LodgingCategorizedUnit;
import sy.PropertyUnit;
import sy.PropertyUnitDetailsDialog;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vc2.C77628d;
import vc2.PropertyGalleryData;

/* compiled from: UnitPropertyOffersDetailsScreen.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¡\u0001\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e0\r2\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lig2/j7;", "viewModel", "Lig2/d0;", "detailDialogState", "", "isLoyaltyActive", "isCompactRoomCard", "isTabletMode", "", "buttonLabel", "propertyId", "", "cardIndex", "Lkotlin/Function1;", "", "onGalleryImageChange", "Lig2/x6;", "reserveButtonHandler", "Lrf2/e0;", "interaction", "Lkotlin/Function0;", "reserveDismissDialog", "d", "(Lig2/j7;Lig2/d0;ZZZLjava/lang/String;Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "currentIndex", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ng2.a0 */
/* loaded from: classes19.dex */
public final class C55067a0 {

    /* compiled from: UnitPropertyOffersDetailsScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ng2.a0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34337j7 f217886d;

        /* renamed from: e */
        public final /* synthetic */ String f217887e;

        /* renamed from: f */
        public final /* synthetic */ EnumC34258d0 f217888f;

        /* renamed from: g */
        public final /* synthetic */ boolean f217889g;

        /* renamed from: h */
        public final /* synthetic */ boolean f217890h;

        /* renamed from: i */
        public final /* synthetic */ boolean f217891i;

        /* renamed from: j */
        public final /* synthetic */ String f217892j;

        /* renamed from: k */
        public final /* synthetic */ int f217893k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f217894l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AbstractC65360e0, Unit> f217895m;

        /* renamed from: n */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f217896n;

        /* renamed from: o */
        public final /* synthetic */ Function0<Unit> f217897o;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C34337j7 c34337j7, String str, EnumC34258d0 enumC34258d0, boolean z14, boolean z15, boolean z16, String str2, int i14, Function1<? super Integer, Unit> function1, Function1<? super AbstractC65360e0, Unit> function12, Function1<? super AbstractC34493x6, Unit> function13, Function0<Unit> function0) {
            this.f217886d = c34337j7;
            this.f217887e = str;
            this.f217888f = enumC34258d0;
            this.f217889g = z14;
            this.f217890h = z15;
            this.f217891i = z16;
            this.f217892j = str2;
            this.f217893k = i14;
            this.f217894l = function1;
            this.f217895m = function12;
            this.f217896n = function13;
            this.f217897o = function0;
        }

        /* renamed from: i */
        private static final int m171324i(InterfaceC53434f1 interfaceC53434f1) {
            return interfaceC53434f1.getIntValue();
        }

        /* renamed from: k */
        private static final void m171325k(InterfaceC53434f1 interfaceC53434f1, int i14) {
            interfaceC53434f1.setIntValue(i14);
        }

        /* renamed from: m */
        public static final Unit m171326m(Function1 function1, InterfaceC53434f1 interfaceC53434f1, int i14) {
            m171325k(interfaceC53434f1, i14);
            function1.invoke(Integer.valueOf(i14));
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m171327n(Function0 function0, C34337j7 c34337j7, InterfaceC74590v interfaceC74590v, String str, int i14, InterfaceC53434f1 interfaceC53434f1) {
            PropertyUnit.DetailsDialog detailsDialog;
            PropertyUnitDetailsDialog propertyUnitDetailsDialog;
            PropertyUnitDetailsDialog.Toolbar toolbar;
            LodgingDialogToolbar lodgingDialogToolbar;
            LodgingDialogToolbar.ClientSideAnalytics clientSideAnalytics;
            ImageCarouselData imageCarouselData;
            String id4;
            function0.invoke();
            ClientSideAnalytics clientSideAnalytics2 = null;
            PropertyGalleryData propertyGalleryDataM243530c = C77628d.m243530c(c34337j7, 0, 1, null);
            List<ImageCarouselData> listM243525g = propertyGalleryDataM243530c.m243525g();
            int size = listM243525g != null ? listM243525g.size() : 0;
            PropertyUnit propertyUnitM102221p = c34337j7.m102221p();
            Integer intOrNull = (propertyUnitM102221p == null || (id4 = propertyUnitM102221p.getId()) == null) ? null : StringsKt.toIntOrNull(id4);
            int iM171324i = m171324i(interfaceC53434f1);
            List<ImageCarouselData> listM243525g2 = propertyGalleryDataM243530c.m243525g();
            String imageId = (listM243525g2 == null || (imageCarouselData = (ImageCarouselData) CollectionsKt.m123365x0(listM243525g2, m171324i(interfaceC53434f1))) == null) ? null : imageCarouselData.getImageId();
            if (imageId == null) {
                imageId = "";
            }
            C34504y6.m102784z(interfaceC74590v, size, "PDP_ROOM_INFO", iM171324i, imageId, null, str, intOrNull, i14, 16, null);
            PropertyUnit propertyUnitM102221p2 = c34337j7.m102221p();
            if (propertyUnitM102221p2 != null && (detailsDialog = propertyUnitM102221p2.getDetailsDialog()) != null && (propertyUnitDetailsDialog = detailsDialog.getPropertyUnitDetailsDialog()) != null && (toolbar = propertyUnitDetailsDialog.getToolbar()) != null && (lodgingDialogToolbar = toolbar.getLodgingDialogToolbar()) != null && (clientSideAnalytics = lodgingDialogToolbar.getClientSideAnalytics()) != null) {
                clientSideAnalytics2 = clientSideAnalytics.getClientSideAnalytics();
            }
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics2);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m171328h(InterfaceC3048a interfaceC3048a, int i14) {
            LodgingHeader lodgingHeader;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(69827415, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.offerdetails.UnitPropertyOffersDetailsScreen.<anonymous> (UnitPropertyOffersDetailsScreen.kt:52)");
            }
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048a, 6, 0);
            C55066a c55066a = C55066a.f217882a;
            LodgingCategorizedUnit.Header header = this.f217886d.getData().getHeader();
            String text = (header == null || (lodgingHeader = header.getLodgingHeader()) == null) ? null : lodgingHeader.getText();
            if (text == null) {
                text = "";
            }
            String str = text;
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048a.mo12271u(-375989893);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f217887e);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048a.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7569d(companion, 0.0f, 1, null), 0.0f, 1, null), "PropertyOffersDetailsScreen");
            final C34337j7 c34337j7 = this.f217886d;
            EnumC34258d0 enumC34258d0 = this.f217888f;
            boolean z14 = this.f217889g;
            boolean z15 = this.f217890h;
            boolean z16 = this.f217891i;
            String str2 = this.f217892j;
            final String str3 = this.f217887e;
            final int i15 = this.f217893k;
            final Function1<Integer, Unit> function1 = this.f217894l;
            Function1<AbstractC65360e0, Unit> function12 = this.f217895m;
            Function1<AbstractC34493x6, Unit> function13 = this.f217896n;
            final Function0<Unit> function0 = this.f217897o;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a.mo12271u(1447892243);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC53434f1) | interfaceC3048a.mo12268t(function1);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ng2.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55067a0.a.m171326m(function1, interfaceC53434f1, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C55084r.m171365p(c34337j7, false, null, scrollStateM6664c, enumC34258d0, z14, z15, z16, true, str2, c55066a, str3, i15, (Function1) objMo12199O2, function12, function13, function0, interfaceC3048a, 100663296, 0, 6);
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12812o());
            interfaceC3048a.mo12271u(1447907380);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(function0) | interfaceC3048a.mo12203Q(c34337j7) | interfaceC3048a.mo12268t(interfaceC53434f1) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12268t(str3) | interfaceC3048a.mo12283y(i15);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ng2.z
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55067a0.a.m171327n(function0, c34337j7, tracking, str3, i15, interfaceC53434f1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C55084r.m171338J(modifierMo7508d, z16, str, scrollStateM6664c, c55066a, (Function0) objMo12199O3, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m171328h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0131  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171318d(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r24, @org.jetbrains.annotations.NotNull final ig2.EnumC34258d0 r25, final boolean r26, boolean r27, final boolean r28, final java.lang.String r29, @org.jetbrains.annotations.NotNull final java.lang.String r30, int r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super rf2.AbstractC65360e0, kotlin.Unit> r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38, final int r39) {
        /*
            Method dump skipped, instructions count: 626
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ng2.C55067a0.m171318d(ig2.j7, ig2.d0, boolean, boolean, boolean, java.lang.String, java.lang.String, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m171319e(AbstractC65360e0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m171320f(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m171321g(C34337j7 c34337j7, EnumC34258d0 enumC34258d0, boolean z14, boolean z15, boolean z16, String str, String str2, int i14, Function1 function1, Function1 function12, Function1 function13, Function0 function0, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m171318d(c34337j7, enumC34258d0, z14, z15, z16, str, str2, i14, function1, function12, function13, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }
}
