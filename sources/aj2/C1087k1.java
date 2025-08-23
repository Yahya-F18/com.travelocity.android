package aj2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kb2.TripsViewData;
import ke.ClientSideAnalytics;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.DateRangeInput;
import p338j7.C36207i;
import p658v0.C76975c;
import p699wb.OffersContactHostQuery;
import p699wb.SubmitInquiryMutation;
import q10.EgdsSearchFormTravelersField;
import re.OffersInquiryFormDialogAction;
import re.OffersInquiryFormLayout;
import ui2.AbstractC75743k0;
import ui2.OffersInquiryDataProvider;

/* compiled from: OffersInquiryFormNavigation.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aá\u0001\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0014\b\u0002\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u00022\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00142\u0014\b\u0002\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0014H\u0007¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Li7/b0;", "navController", "Lkotlin/Function1;", "Laj2/q1;", "", "navHandler", "Lwb/n0$b;", "contactHostQueryResult", "", "launchExternalUrl", "launchInternalUrl", "Lmd0/lc0;", "dateRangeInput", "Lui2/l0;", "inquiryDataProvider", "navigationData", "Lui2/k0;", "inquiryAction", "Lkb2/k2;", "onActionCompleted", "Lkotlin/Function0;", "onDialogueClose", "showToast", "travelerQAComponent", "j", "(Li7/b0;Lkotlin/jvm/functions/Function1;Lwb/n0$b;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lmd0/lc0;Lui2/l0;Laj2/q1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;III)V", "inquiry_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aj2.k1 */
/* loaded from: classes2.dex */
public final class C1087k1 {

    /* compiled from: OffersInquiryFormNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aj2.k1$a */
    public static final class a implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OffersContactHostQuery.Data f5708d;

        /* renamed from: e */
        public final /* synthetic */ Function1<OffersInquiryNavigationData, Unit> f5709e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f5710f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f5711g;

        /* renamed from: h */
        public final /* synthetic */ DateRangeInput f5712h;

        /* renamed from: i */
        public final /* synthetic */ OffersInquiryDataProvider f5713i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AbstractC75743k0, Unit> f5714j;

        /* renamed from: k */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f5715k;

        /* JADX WARN: Multi-variable type inference failed */
        public a(OffersContactHostQuery.Data data, Function1<? super OffersInquiryNavigationData, Unit> function1, Function1<? super String, Unit> function12, Function1<? super String, Unit> function13, DateRangeInput dateRangeInput, OffersInquiryDataProvider offersInquiryDataProvider, Function1<? super AbstractC75743k0, Unit> function14, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f5708d = data;
            this.f5709e = function1;
            this.f5710f = function12;
            this.f5711g = function13;
            this.f5712h = dateRangeInput;
            this.f5713i = offersInquiryDataProvider;
            this.f5714j = function14;
            this.f5715k = function2;
        }

        /* renamed from: a */
        public final void m3546a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            OffersInquiryFormDialogAction.InquiryFormModal inquiryFormModal;
            OffersInquiryFormDialogAction.DialogAnalytics dialogAnalytics;
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-391827632, i14, -1, "com.eg.shareduicomponents.offersinquiry.inquiryform.OffersInquiryFormNavigation.<anonymous>.<anonymous>.<anonymous> (OffersInquiryFormNavigation.kt:34)");
            }
            OffersInquiryFormDialogAction offersInquiryFormDialogActionM3460d0 = C1057a1.m3460d0(this.f5708d);
            OffersInquiryFormLayout offersInquiryFormLayout = null;
            ClientSideAnalytics clientSideAnalytics = (offersInquiryFormDialogActionM3460d0 == null || (dialogAnalytics = offersInquiryFormDialogActionM3460d0.getDialogAnalytics()) == null) ? null : dialogAnalytics.getClientSideAnalytics();
            EgdsSearchFormTravelersField egdsSearchFormTravelersFieldM3462e0 = C1057a1.m3462e0(this.f5708d);
            OffersInquiryFormDialogAction offersInquiryFormDialogActionM3460d02 = C1057a1.m3460d0(this.f5708d);
            if (offersInquiryFormDialogActionM3460d02 != null && (inquiryFormModal = offersInquiryFormDialogActionM3460d02.getInquiryFormModal()) != null) {
                offersInquiryFormLayout = inquiryFormModal.getOffersInquiryFormLayout();
            }
            C1057a1.m3438L(offersInquiryFormLayout, clientSideAnalytics, egdsSearchFormTravelersFieldM3462e0, this.f5709e, this.f5710f, this.f5711g, this.f5712h, this.f5713i, this.f5714j, this.f5715k, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m3546a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OffersInquiryFormNavigation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aj2.k1$b */
    public static final class b implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OffersInquiryNavigationData f5716d;

        /* renamed from: e */
        public final /* synthetic */ Function1<TripsViewData, Unit> f5717e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f5718f;

        /* renamed from: g */
        public final /* synthetic */ Function1<String, Unit> f5719g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(OffersInquiryNavigationData offersInquiryNavigationData, Function1<? super TripsViewData, Unit> function1, Function0<Unit> function0, Function1<? super String, Unit> function12) {
            this.f5716d = offersInquiryNavigationData;
            this.f5717e = function1;
            this.f5718f = function0;
            this.f5719g = function12;
        }

        /* renamed from: a */
        public final void m3547a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(82379015, i14, -1, "com.eg.shareduicomponents.offersinquiry.inquiryform.OffersInquiryFormNavigation.<anonymous>.<anonymous>.<anonymous> (OffersInquiryFormNavigation.kt:48)");
            }
            OffersInquiryNavigationData offersInquiryNavigationData = this.f5716d;
            C1065d0.m3521u((SubmitInquiryMutation.Data) (offersInquiryNavigationData != null ? offersInquiryNavigationData.getParams() : null), this.f5717e, this.f5718f, this.f5719g, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m3547a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0322  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:252:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0124  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m3536j(@org.jetbrains.annotations.NotNull final kotlin.C33721b0 r32, kotlin.jvm.functions.Function1<? super aj2.OffersInquiryNavigationData, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final p699wb.OffersContactHostQuery.Data r34, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r35, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, final md0.DateRangeInput r37, @org.jetbrains.annotations.NotNull final ui2.OffersInquiryDataProvider r38, aj2.OffersInquiryNavigationData r39, kotlin.jvm.functions.Function1<? super ui2.AbstractC75743k0, kotlin.Unit> r40, kotlin.jvm.functions.Function1<? super kb2.TripsViewData, kotlin.Unit> r41, kotlin.jvm.functions.Function0<kotlin.Unit> r42, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r44, androidx.compose.runtime.InterfaceC3048a r45, final int r46, final int r47, final int r48) {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aj2.C1087k1.m3536j(i7.b0, kotlin.jvm.functions.Function1, wb.n0$b, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, md0.lc0, ui2.l0, aj2.q1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m3537k(OffersInquiryNavigationData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m3538l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m3539m(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m3540n(OffersContactHostQuery.Data data, Function1 function1, Function1 function12, Function1 function13, DateRangeInput dateRangeInput, OffersInquiryDataProvider offersInquiryDataProvider, Function1 function14, Function2 function2, OffersInquiryNavigationData offersInquiryNavigationData, Function1 function15, Function0 function0, Function1 function16, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, EnumC1108r1.f5776d.m3621b(), null, null, C76975c.m241306c(-391827632, true, new a(data, function1, function12, function13, dateRangeInput, offersInquiryDataProvider, function14, function2)), 6, null);
        C36207i.m108290b(NavHost, EnumC1108r1.f5777e.m3621b(), null, null, C76975c.m241306c(82379015, true, new b(offersInquiryNavigationData, function15, function0, function16)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m3541o(C33721b0 c33721b0, Function1 function1, OffersContactHostQuery.Data data, Function1 function12, Function1 function13, DateRangeInput dateRangeInput, OffersInquiryDataProvider offersInquiryDataProvider, OffersInquiryNavigationData offersInquiryNavigationData, Function1 function14, Function1 function15, Function0 function0, Function1 function16, Function2 function2, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m3536j(c33721b0, function1, data, function12, function13, dateRangeInput, offersInquiryDataProvider, offersInquiryNavigationData, function14, function15, function0, function16, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m3542p(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m3543q(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m3544r(AbstractC75743k0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m3545s(TripsViewData it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }
}
