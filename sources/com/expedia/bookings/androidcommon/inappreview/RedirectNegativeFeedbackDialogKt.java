package com.expedia.bookings.androidcommon.inappreview;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDialogKt;
import com.expedia.bookings.androidcommon.utils.BrandNameSource;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Arrays;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C72522f;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p723x0.C81225c;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import za3.C87005e;

/* compiled from: RedirectNegativeFeedbackDialog.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aC\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a9\u0010\u0011\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00042\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u00072\u000e\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\rH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001f\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001f²\u0006\u000e\u0010\u001c\u001a\u00020\u001b8\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;", "brandNameSource", "", "urlSource", "Lkotlin/Function0;", "", "goToInAppReview", "goToDirectWord", "RedirectNegativeFeedbackDialog", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/androidcommon/utils/BrandNameSource;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "heading", "", "Lmc3/b;", "buttonAttributes", "onDismiss", "RNFDialogContainer", "(Ljava/lang/String;[Lmc3/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "RNFDialogHeading", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "HorizontalDialogButtons", "([Lmc3/b;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "RNFDialogButton", "(Lmc3/b;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "", "showDialog", "Lcq1/f;", "bottomSheetData", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class RedirectNegativeFeedbackDialogKt {

    /* compiled from: RedirectNegativeFeedbackDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDialogKt$RedirectNegativeFeedbackDialog$1 */
    public static final class C103261 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Lazy<BottomSheetDialogData> $bottomSheetData$delegate;
        final /* synthetic */ C20475j $bottomSheetDialogHelper;
        final /* synthetic */ Function0<Unit> $goToDirectWord;
        final /* synthetic */ Function0<Unit> $goToInAppReview;
        final /* synthetic */ String $message;
        final /* synthetic */ InterfaceC53449i1<Boolean> $showDialog$delegate;

        public C103261(String str, C20475j c20475j, Lazy<BottomSheetDialogData> lazy, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function02) {
            this.$message = str;
            this.$bottomSheetDialogHelper = c20475j;
            this.$bottomSheetData$delegate = lazy;
            this.$goToDirectWord = function0;
            this.$showDialog$delegate = interfaceC53449i1;
            this.$goToInAppReview = function02;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(C20475j c20475j, Function0 function0, Lazy lazy, InterfaceC53449i1 interfaceC53449i1) {
            C20475j.m59705i(c20475j, RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$7(lazy), false, false, 6, null);
            function0.invoke();
            RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$3(interfaceC53449i1, !RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$2(interfaceC53449i1));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
            function0.invoke();
            RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$3(interfaceC53449i1, !RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$2(interfaceC53449i1));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(InterfaceC53449i1 interfaceC53449i1) {
            RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$3(interfaceC53449i1, !RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$2(interfaceC53449i1));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1232021999, i14, -1, "com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDialog.<anonymous> (RedirectNegativeFeedbackDialog.kt:71)");
            }
            if (RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$2(this.$showDialog$delegate)) {
                String str = this.$message;
                String strM223057b = C71330i.m223057b(C10001R.string.button_text_no, interfaceC3048a, 0);
                interfaceC3048a.mo12271u(1704942191);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$bottomSheetDialogHelper) | interfaceC3048a.mo12203Q(this.$bottomSheetData$delegate) | interfaceC3048a.mo12268t(this.$goToDirectWord) | interfaceC3048a.mo12268t(this.$showDialog$delegate);
                final C20475j c20475j = this.$bottomSheetDialogHelper;
                final Function0<Unit> function0 = this.$goToDirectWord;
                final Lazy<BottomSheetDialogData> lazy = this.$bottomSheetData$delegate;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showDialog$delegate;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.inappreview.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RedirectNegativeFeedbackDialogKt.C103261.invoke$lambda$1$lambda$0(c20475j, function0, lazy, interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(strM223057b, false, (Function0) objMo12199O, 2, null);
                String strM223057b2 = C71330i.m223057b(C10001R.string.button_text_yes, interfaceC3048a, 0);
                interfaceC3048a.mo12271u(1704953386);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.$goToInAppReview) | interfaceC3048a.mo12268t(this.$showDialog$delegate);
                final Function0<Unit> function02 = this.$goToInAppReview;
                final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$showDialog$delegate;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.inappreview.r
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RedirectNegativeFeedbackDialogKt.C103261.invoke$lambda$3$lambda$2(function02, interfaceC53449i12);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(strM223057b2, false, (Function0) objMo12199O2, 2, null)};
                interfaceC3048a.mo12271u(1704958484);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$showDialog$delegate);
                final InterfaceC53449i1<Boolean> interfaceC53449i13 = this.$showDialog$delegate;
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.bookings.androidcommon.inappreview.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RedirectNegativeFeedbackDialogKt.C103261.invoke$lambda$5$lambda$4(interfaceC53449i13);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                RedirectNegativeFeedbackDialogKt.RNFDialogContainer(str, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048a, EGDSDialogButtonAttributes.f187439d << 3);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void HorizontalDialogButtons(final EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1739509737);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributesArr) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1739509737, i15, -1, "com.expedia.bookings.androidcommon.inappreview.HorizontalDialogButtons (RedirectNegativeFeedbackDialog.kt:131)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7421b, cVarM12806i, interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1500777826);
            int length = eGDSDialogButtonAttributesArr.length;
            int i16 = 0;
            int i17 = 0;
            while (i16 < length) {
                EGDSDialogButtonAttributes eGDSDialogButtonAttributes = eGDSDialogButtonAttributesArr[i16];
                int i18 = i17 + 1;
                interfaceC3048aMo12172C.mo12271u(1500779216);
                if (i17 > 0) {
                    C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, C18518c.f60317a.m48513z1(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                RNFDialogButton(eGDSDialogButtonAttributes, c2038p1.mo7511a(Modifier.INSTANCE, 1.0f, true), interfaceC3048aMo12172C, EGDSDialogButtonAttributes.f187439d);
                i16++;
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.inappreview.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedirectNegativeFeedbackDialogKt.HorizontalDialogButtons$lambda$15(eGDSDialogButtonAttributesArr, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit HorizontalDialogButtons$lambda$15(EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        HorizontalDialogButtons(eGDSDialogButtonAttributesArr, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final void RNFDialogButton(final EGDSDialogButtonAttributes eGDSDialogButtonAttributes, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-504100046);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSDialogButtonAttributes) : interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributes) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-504100046, i15, -1, "com.expedia.bookings.androidcommon.inappreview.RNFDialogButton (RedirectNegativeFeedbackDialog.kt:150)");
            }
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null);
            String label = eGDSDialogButtonAttributes.getLabel();
            interfaceC3048aMo12172C.mo12271u(-813253797);
            boolean z14 = (i15 & 14) == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributes));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.inappreview.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RedirectNegativeFeedbackDialogKt.RNFDialogButton$lambda$17$lambda$16(eGDSDialogButtonAttributes);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O, modifier, null, label, null, false, false, false, null, interfaceC3048aMo12172C, ((i15 << 3) & 896) | 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.inappreview.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedirectNegativeFeedbackDialogKt.RNFDialogButton$lambda$18(eGDSDialogButtonAttributes, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RNFDialogButton$lambda$17$lambda$16(EGDSDialogButtonAttributes eGDSDialogButtonAttributes) {
        eGDSDialogButtonAttributes.m146903b().invoke();
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RNFDialogButton$lambda$18(EGDSDialogButtonAttributes eGDSDialogButtonAttributes, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RNFDialogButton(eGDSDialogButtonAttributes, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void RNFDialogContainer(@NotNull final String heading, @NotNull final EGDSDialogButtonAttributes[] buttonAttributes, @NotNull Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(buttonAttributes, "buttonAttributes");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1502699948);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14 : i14;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        interfaceC3048aMo12172C.mo12209T(988328605, Integer.valueOf(buttonAttributes.length));
        for (EGDSDialogButtonAttributes eGDSDialogButtonAttributes : buttonAttributes) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(eGDSDialogButtonAttributes) : interfaceC3048aMo12172C.mo12203Q(eGDSDialogButtonAttributes) ? 32 : 0;
        }
        interfaceC3048aMo12172C.mo12219Y();
        if ((i15 & 112) == 0) {
            i15 |= 16;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onDismiss;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1502699948, i15, -1, "com.expedia.bookings.androidcommon.inappreview.RNFDialogContainer (RedirectNegativeFeedbackDialog.kt:100)");
            }
            function0 = onDismiss;
            C87005e.m273033a(new AbstractC7990d.c(true, C76975c.m241308e(-441154463, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDialogKt.RNFDialogContainer.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                    if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-441154463, i16, -1, "com.expedia.bookings.androidcommon.inappreview.RNFDialogContainer.<anonymous> (RedirectNegativeFeedbackDialog.kt:104)");
                    }
                    InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                    String str = heading;
                    EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = buttonAttributes;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048a2, 48);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2044s c2044s = C2044s.f10280a;
                    RedirectNegativeFeedbackDialogKt.RNFDialogHeading(str, interfaceC3048a2, 0);
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                    RedirectNegativeFeedbackDialogKt.HorizontalDialogButtons(eGDSDialogButtonAttributesArr, interfaceC3048a2, 0);
                    interfaceC3048a2.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048aMo12172C, 54)), C3519q2.m15206a(Modifier.INSTANCE, "RNF_DIALOG_COMPONENT"), true, EnumC7989c.f41016f, function0, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 3504 | ((i15 << 6) & 57344), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.inappreview.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedirectNegativeFeedbackDialogKt.RNFDialogContainer$lambda$9(heading, buttonAttributes, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RNFDialogContainer$lambda$9(String str, EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RNFDialogContainer(str, (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length), function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RNFDialogHeading(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1675503206);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1675503206, i15, -1, "com.expedia.bookings.androidcommon.inappreview.RNFDialogHeading (RedirectNegativeFeedbackDialog.kt:119)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "RNF_DIALOG_HEADING");
            interfaceC3048aMo12172C.mo12271u(332035928);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.inappreview.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RedirectNegativeFeedbackDialogKt.RNFDialogHeading$lambda$11$lambda$10((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), C18516a.f60310a.m47183R6(interfaceC3048aMo12172C, C18516a.f60311b), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C72522f.f292892a.m228440A(interfaceC3048aMo12172C, C72522f.f292893b), interfaceC3048a2, i15 & 14, 0, 65528);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.inappreview.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedirectNegativeFeedbackDialogKt.RNFDialogHeading$lambda$12(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RNFDialogHeading$lambda$11$lambda$10(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RNFDialogHeading$lambda$12(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RNFDialogHeading(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void RedirectNegativeFeedbackDialog(@NotNull final StringSource stringSource, @NotNull final BrandNameSource brandNameSource, @NotNull final String urlSource, @NotNull final Function0<Unit> goToInAppReview, @NotNull final Function0<Unit> goToDirectWord, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(brandNameSource, "brandNameSource");
        Intrinsics.checkNotNullParameter(urlSource, "urlSource");
        Intrinsics.checkNotNullParameter(goToInAppReview, "goToInAppReview");
        Intrinsics.checkNotNullParameter(goToDirectWord, "goToDirectWord");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1556104747);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(stringSource) : interfaceC3048aMo12172C.mo12203Q(stringSource) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(brandNameSource) : interfaceC3048aMo12172C.mo12203Q(brandNameSource) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(urlSource) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(goToInAppReview) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(goToDirectWord) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1556104747, i15, -1, "com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDialog (RedirectNegativeFeedbackDialog.kt:48)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-1711965615);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.inappreview.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$1$lambda$0();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            String string = stringSource.template(C10001R.string.do_you_love_brand_TEMPLATE).put("brand", brandNameSource.getBrandName()).format().toString();
            interfaceC3048aMo12172C.mo12271u(-1711956469);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1711954492);
            boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(c20475j);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.inappreview.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$6$lambda$5(c20475j, urlSource);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            kotlin.Function0.m31516e(C76975c.m241308e(1232021999, true, new C103261(string, c20475j, LazyKt__LazyJVMKt.m122956b((Function0) objMo12199O2), goToDirectWord, interfaceC53449i1, goToInAppReview), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.androidcommon.inappreview.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RedirectNegativeFeedbackDialogKt.RedirectNegativeFeedbackDialog$lambda$8(stringSource, brandNameSource, urlSource, goToInAppReview, goToDirectWord, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 RedirectNegativeFeedbackDialog$lambda$1$lambda$0() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean RedirectNegativeFeedbackDialog$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RedirectNegativeFeedbackDialog$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BottomSheetDialogData RedirectNegativeFeedbackDialog$lambda$6$lambda$5(final C20475j c20475j, final String str) {
        return new BottomSheetDialogData(null, C76975c.m241306c(-648784012, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDialogKt$RedirectNegativeFeedbackDialog$bottomSheetData$2$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-648784012, i14, -1, "com.expedia.bookings.androidcommon.inappreview.RedirectNegativeFeedbackDialog.<anonymous>.<anonymous>.<anonymous> (RedirectNegativeFeedbackDialog.kt:61)");
                }
                DirectWordSurveyBottomSheetKt.DirectWordSurveyBottomSheet(C2733e2.m10779j(EnumC2743g2.HalfExpanded, null, null, false, interfaceC3048a, 6, 14), c20475j, str, interfaceC3048a, C2738f2.f14586e | (C20475j.f70343e << 3));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 0, 5, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BottomSheetDialogData RedirectNegativeFeedbackDialog$lambda$7(Lazy<BottomSheetDialogData> lazy) {
        return lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RedirectNegativeFeedbackDialog$lambda$8(StringSource stringSource, BrandNameSource brandNameSource, String str, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        RedirectNegativeFeedbackDialog(stringSource, brandNameSource, str, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
