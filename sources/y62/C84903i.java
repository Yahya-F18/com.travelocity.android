package y62;

import android.content.res.Resources;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsDismissAction;
import hq1.C32718a;
import ke.ClientSideAnalytics;
import ke.Image;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md3.EnumC52075c;
import p275h1.AbstractC31158c;
import p396l2.C42769r;
import p607t1.C71326e;
import p607t1.C71330i;
import pc3.EnumC59867a;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62203e;
import qr1.C62963h;
import s72.C68031g;
import s72.C68042r;
import tz2.InterfaceC74590v;
import us.HomeCard;
import us.HomeDismissAction;

/* compiled from: ImageGalleryNextClickExpComponent.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001aÚ\u0001\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u000428\u0010\u000e\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u000628\u0010\u000f\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u00062\u0014\u0010\u0011\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\r0\u00102%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a>\u0010\u0017\u001a\u00020\r2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152#\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\u0010H\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001c²\u0006\u000e\u0010\u001a\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lus/f;", "data", "Lmd3/c;", "egdsTextTheme", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "url", "Lke/l;", "analytics", "", "onClickPropertyDetail", "onClickMoreProperties", "Lkotlin/Function1;", "onClose", "trackingImpression", "l", "(Lus/f;Lmd3/c;Landroidx/compose/foundation/layout/f1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lus/w;", "homeDismissAction", "i", "(Lus/w;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y62.i */
/* loaded from: classes19.dex */
public final class C84903i {

    /* compiled from: ImageGalleryNextClickExpComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y62.i$a */
    public static final class a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ HomeCard f349680d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f349681e;

        public a(HomeCard homeCard, PagerState pagerState) {
            this.f349680d = homeCard;
            this.f349681e = pagerState;
        }

        /* renamed from: a */
        public final void m267121a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1097115320, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.imagegallery.ImageGalleryNextClickExpComponent.<anonymous>.<anonymous> (ImageGalleryNextClickExpComponent.kt:129)");
            }
            Image image = this.f349680d.m239156h().get(this.f349681e.getCurrentPage()).getImage();
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(image.m120543g(), false, null, false, 14, null);
            String strM120541e = image.m120541e();
            EnumC62199a enumC62199aM96930d = C32718a.m96930d(image.m120540d(), EnumC62199a.f247570g);
            EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247606g, null, 2, null);
            EnumC62201c enumC62201c = EnumC62201c.f247586d;
            C18399a0.m45666b(remote, Modifier.INSTANCE, strM120541e, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), enumC62199aM96930d, eGDSImageRoundCorner, enumC62201c, 0, false, null, null, null, null, interfaceC3048a, 1769520, 0, 8064);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m267121a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m267107i(final HomeDismissAction homeDismissAction, final Function1<? super ClientSideAnalytics, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        String description;
        EnumC59867a enumC59867aM213507b;
        uh1 size;
        HomeDismissAction.DismissAction dismissAction;
        EgdsDismissAction egdsDismissAction;
        HomeDismissAction.DismissIcon dismissIcon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1385809381);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(homeDismissAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1385809381, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.imagegallery.CloseIcon (ImageGalleryNextClickExpComponent.kt:181)");
            }
            Icon icon = (homeDismissAction == null || (dismissIcon = homeDismissAction.getDismissIcon()) == null) ? null : dismissIcon.getIcon();
            if (homeDismissAction == null || (dismissAction = homeDismissAction.getDismissAction()) == null || (egdsDismissAction = dismissAction.getEgdsDismissAction()) == null || (description = egdsDismissAction.getAccessibility()) == null) {
                description = icon != null ? icon.getDescription() : null;
            }
            interfaceC3048aMo12172C.mo12271u(-2010910629);
            if (description == null) {
                description = C71330i.m223057b(C18376R.string.accessibility_close_button, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            String id4 = icon != null ? icon.getId() : null;
            interfaceC3048aMo12172C.mo12271u(-2010902715);
            Integer numM195972m = id4 != null ? C62963h.m195972m(id4, null, interfaceC3048aMo12172C, 0, 1) : null;
            interfaceC3048aMo12172C.mo12262r();
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__close, interfaceC3048aMo12172C, 0);
            if (icon == null || (size = icon.getSize()) == null || (enumC59867aM213507b = C68031g.m213507b(size)) == null) {
                enumC59867aM213507b = EnumC59867a.f237977h;
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48516z4(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, c18518c.m48516z4(interfaceC3048aMo12172C, i16), 6, null);
            interfaceC3048aMo12172C.mo12271u(-2010893422);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(homeDismissAction) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: y62.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C84903i.m267108j(function1, homeDismissAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46501b(abstractC31158cM223049c, enumC59867aM213507b, C3519q2.m15206a(C2258n.m8471d(modifierM7352o, false, null, null, (Function0) objMo12199O, 7, null), "close_icon"), description, null, interfaceC3048aMo12172C, 0, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y62.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C84903i.m267109k(homeDismissAction, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m267108j(Function1 function1, HomeDismissAction homeDismissAction) {
        HomeDismissAction.DismissAction dismissAction;
        EgdsDismissAction egdsDismissAction;
        EgdsDismissAction.Analytics analytics;
        function1.invoke((homeDismissAction == null || (dismissAction = homeDismissAction.getDismissAction()) == null || (egdsDismissAction = dismissAction.getEgdsDismissAction()) == null || (analytics = egdsDismissAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m267109k(HomeDismissAction homeDismissAction, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m267107i(homeDismissAction, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x04a0  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:204:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x013d  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267110l(@org.jetbrains.annotations.NotNull final us.HomeCard r45, md3.EnumC52075c r46, @org.jetbrains.annotations.NotNull final androidx.compose.foundation.layout.InterfaceC2006f1 r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r48, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super ke.ClientSideAnalytics, kotlin.Unit> r49, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r50, kotlin.jvm.functions.Function1<? super ke.ClientSideAnalytics, kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53, final int r54) {
        /*
            Method dump skipped, instructions count: 1370
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.C84903i.m267110l(us.f, md3.c, androidx.compose.foundation.layout.f1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m267111m(ClientSideAnalytics clientSideAnalytics) {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m267112n(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m267120v(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m267118t(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m267113o(Function1 function1, ClientSideAnalytics clientSideAnalytics) {
        function1.invoke(clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m267114p(Function1 function1, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics) {
        if (clientSideAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        function1.invoke(clientSideAnalytics);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m267115q(HomeCard homeCard, EnumC52075c enumC52075c, InterfaceC2006f1 interfaceC2006f1, Function2 function2, Function2 function22, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267110l(homeCard, enumC52075c, interfaceC2006f1, function2, function22, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final int m267116r(HomeCard homeCard) {
        return homeCard.m239156h().size();
    }

    /* renamed from: s */
    public static final int m267117s(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: t */
    public static final void m267118t(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: u */
    public static final int m267119u(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: v */
    public static final void m267120v(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }
}
