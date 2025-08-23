package tm1;

import android.content.res.Resources;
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
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18422e0;
import de.CouponRedemptionView;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.CouponIdentifierInput;
import md0.xx1;
import rm1.CouponSheetContentState;
import sb3.AbstractC68185j;

/* compiled from: CouponSheet.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aÍ\u0001\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001aÉ\u0001\u0010\"\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\u0003¢\u0006\u0004\b\"\u0010#\u001aÉ\u0001\u0010%\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00040\u00022\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010$\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020 2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\nH\u0003¢\u0006\u0004\b%\u0010#¨\u0006&"}, m122960d2 = {"Lrm1/a;", "couponSheetContentState", "Lkotlin/Function1;", "Lde/n$e;", "", "updateSelectedCoupon", "", "onCouponCodeInputFieldOnValueChange", "Lmd0/y50;", "onCouponApplyButtonClick", "", "onApplyCouponLoadingState", "Lde/n;", "couponSheetData", "Lkotlin/Function0;", "onDismissClick", "onSignInLinkClick", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroidx/compose/ui/Modifier;", "modifier", "onCouponCodeEntryTabSwitch", "onSelectAccountCouponTabSwitch", "onSignInLoadingState", "isNewInModuleErrorEnabled", "j", "(Lrm1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLde/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/a;III)V", "Lde/n$g;", "couponEntryTypeSelection", "Lde/n$a;", "accountCoupons", "Lde/n$d;", "codeEntry", "n", "(Lrm1/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lde/n$g;Lde/n$a;Lde/n$d;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ZZLandroidx/compose/runtime/a;III)V", "tabs", "g", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tm1.x */
/* loaded from: classes18.dex */
public final class C73678x {

    /* compiled from: CouponSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: tm1.x$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f297668d;

        /* renamed from: e */
        public final /* synthetic */ CouponSheetContentState f297669e;

        /* renamed from: f */
        public final /* synthetic */ Function1<CouponIdentifierInput, Unit> f297670f;

        /* renamed from: g */
        public final /* synthetic */ Function1<CouponRedemptionView.Coupon, Unit> f297671g;

        /* renamed from: h */
        public final /* synthetic */ Function1<String, Unit> f297672h;

        /* renamed from: i */
        public final /* synthetic */ CouponRedemptionView f297673i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f297674j;

        /* renamed from: k */
        public final /* synthetic */ String f297675k;

        /* renamed from: l */
        public final /* synthetic */ xx1 f297676l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f297677m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f297678n;

        /* renamed from: o */
        public final /* synthetic */ boolean f297679o;

        /* renamed from: p */
        public final /* synthetic */ boolean f297680p;

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, CouponSheetContentState couponSheetContentState, Function1<? super CouponIdentifierInput, Unit> function1, Function1<? super CouponRedemptionView.Coupon, Unit> function12, Function1<? super String, Unit> function13, CouponRedemptionView couponRedemptionView, Function1<? super String, Unit> function14, String str, xx1 xx1Var, Function0<Unit> function0, Function0<Unit> function02, boolean z15, boolean z16) {
            this.f297668d = z14;
            this.f297669e = couponSheetContentState;
            this.f297670f = function1;
            this.f297671g = function12;
            this.f297672h = function13;
            this.f297673i = couponRedemptionView;
            this.f297674j = function14;
            this.f297675k = str;
            this.f297676l = xx1Var;
            this.f297677m = function0;
            this.f297678n = function02;
            this.f297679o = z15;
            this.f297680p = z16;
        }

        /* renamed from: a */
        public final void m232287a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2062074053, i14, -1, "com.eg.shareduicomponents.checkout.coupon.presentation.ui.component.CouponSheet.<anonymous> (CouponSheet.kt:64)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            boolean z14 = this.f297668d;
            CouponSheetContentState couponSheetContentState = this.f297669e;
            Function1<CouponIdentifierInput, Unit> function1 = this.f297670f;
            Function1<CouponRedemptionView.Coupon, Unit> function12 = this.f297671g;
            Function1<String, Unit> function13 = this.f297672h;
            CouponRedemptionView couponRedemptionView = this.f297673i;
            Function1<String, Unit> function14 = this.f297674j;
            String str = this.f297675k;
            xx1 xx1Var = this.f297676l;
            Function0<Unit> function0 = this.f297677m;
            Function0<Unit> function02 = this.f297678n;
            boolean z15 = this.f297679o;
            boolean z16 = this.f297680p;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            if (z14) {
                interfaceC3048a.mo12271u(-1810072209);
                C18422e0.m45866b(AbstractC68185j.b.f272771i, C3519q2.m15206a(c2024l.mo7508d(companion, companion2.m12802e()), "Coupon SheetLoading Spinner"), null, interfaceC3048a, AbstractC68185j.b.f272776n, 4);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1809689886);
                C73678x.m232284n(couponSheetContentState, function1, function12, function13, couponRedemptionView.getCouponEntryTypeSelection(), couponRedemptionView.getAccountCoupons(), couponRedemptionView.getCodeEntry(), function14, str, xx1Var, null, function0, function02, z15, z16, interfaceC3048a, 0, 0, 1024);
                if (z15) {
                    C18422e0.m45866b(AbstractC68185j.b.f272771i, C3519q2.m15206a(c2024l.mo7508d(companion, companion2.m12802e()), "Coupon SheetLoading Spinner"), null, interfaceC3048a, AbstractC68185j.b.f272776n, 4);
                }
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m232287a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03ea  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010a  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232277g(final rm1.CouponSheetContentState r29, final kotlin.jvm.functions.Function1<? super md0.CouponIdentifierInput, kotlin.Unit> r30, final kotlin.jvm.functions.Function1<? super de.CouponRedemptionView.Coupon, kotlin.Unit> r31, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, final de.CouponRedemptionView.CouponEntryTypeSelection r33, final de.CouponRedemptionView.AccountCoupons r34, final de.CouponRedemptionView.CodeEntry r35, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, final java.lang.String r37, final md0.xx1 r38, androidx.compose.p019ui.Modifier r39, final kotlin.jvm.functions.Function0<kotlin.Unit> r40, final kotlin.jvm.functions.Function0<kotlin.Unit> r41, final boolean r42, final boolean r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 1226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm1.C73678x.m232277g(rm1.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, de.n$g, de.n$a, de.n$d, kotlin.jvm.functions.Function1, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m232278h(InterfaceC53434f1 interfaceC53434f1, CouponRedemptionView.CouponEntryTypeSelection couponEntryTypeSelection, Function0 function0, Function0 function02, int i14) {
        interfaceC53434f1.setIntValue(i14);
        if (Intrinsics.m123810e(couponEntryTypeSelection.m63669b().get(i14).getTabId(), "CouponCodeSelect")) {
            function0.invoke();
        } else {
            function02.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m232279i(CouponSheetContentState couponSheetContentState, Function1 function1, Function1 function12, Function1 function13, CouponRedemptionView.CouponEntryTypeSelection couponEntryTypeSelection, CouponRedemptionView.AccountCoupons accountCoupons, CouponRedemptionView.CodeEntry codeEntry, Function1 function14, String str, xx1 xx1Var, Modifier modifier, Function0 function0, Function0 function02, boolean z14, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m232277g(couponSheetContentState, function1, function12, function13, couponEntryTypeSelection, accountCoupons, codeEntry, function14, str, xx1Var, modifier, function0, function02, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x015f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232280j(@org.jetbrains.annotations.NotNull final rm1.CouponSheetContentState r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super de.CouponRedemptionView.Coupon, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.CouponIdentifierInput, kotlin.Unit> r34, final boolean r35, @org.jetbrains.annotations.NotNull final de.CouponRedemptionView r36, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, @org.jetbrains.annotations.NotNull final java.lang.String r39, @org.jetbrains.annotations.NotNull final md0.xx1 r40, androidx.compose.p019ui.Modifier r41, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r42, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r43, final boolean r44, final boolean r45, androidx.compose.runtime.InterfaceC3048a r46, final int r47, final int r48, final int r49) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 829
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm1.C73678x.m232280j(rm1.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, boolean, de.n, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m232281k(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m232282l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m232283m(CouponSheetContentState couponSheetContentState, Function1 function1, Function1 function12, Function1 function13, boolean z14, CouponRedemptionView couponRedemptionView, Function0 function0, Function1 function14, String str, xx1 xx1Var, Modifier modifier, Function0 function02, Function0 function03, boolean z15, boolean z16, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) throws Resources.NotFoundException {
        m232280j(couponSheetContentState, function1, function12, function13, z14, couponRedemptionView, function0, function14, str, xx1Var, modifier, function02, function03, z15, z16, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:207:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0106  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m232284n(final rm1.CouponSheetContentState r29, final kotlin.jvm.functions.Function1<? super md0.CouponIdentifierInput, kotlin.Unit> r30, final kotlin.jvm.functions.Function1<? super de.CouponRedemptionView.Coupon, kotlin.Unit> r31, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, final de.CouponRedemptionView.CouponEntryTypeSelection r33, final de.CouponRedemptionView.AccountCoupons r34, final de.CouponRedemptionView.CodeEntry r35, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, final java.lang.String r37, final md0.xx1 r38, androidx.compose.p019ui.Modifier r39, final kotlin.jvm.functions.Function0<kotlin.Unit> r40, final kotlin.jvm.functions.Function0<kotlin.Unit> r41, final boolean r42, final boolean r43, androidx.compose.runtime.InterfaceC3048a r44, final int r45, final int r46, final int r47) {
        /*
            Method dump skipped, instructions count: 889
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: tm1.C73678x.m232284n(rm1.a, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, de.n$g, de.n$a, de.n$d, kotlin.jvm.functions.Function1, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, boolean, boolean, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m232285o(CouponSheetContentState couponSheetContentState, Function1 function1, Function1 function12, Function1 function13, CouponRedemptionView.CouponEntryTypeSelection couponEntryTypeSelection, CouponRedemptionView.AccountCoupons accountCoupons, CouponRedemptionView.CodeEntry codeEntry, Function1 function14, String str, xx1 xx1Var, Modifier modifier, Function0 function0, Function0 function02, boolean z14, boolean z15, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m232284n(couponSheetContentState, function1, function12, function13, couponEntryTypeSelection, accountCoupons, codeEntry, function14, str, xx1Var, modifier, function0, function02, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
