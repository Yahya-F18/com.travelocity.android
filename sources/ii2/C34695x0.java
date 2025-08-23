package ii2;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ii2.C34695x0;
import kotlin.C53512x1;
import kotlin.C73886t0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import p307i2.C33510a;
import p396l2.C42774w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import re.LoyaltyIconAndDescription;
import re.LoyaltyProgramTitle;
import re.LoyaltyRewardsValueSection;
import re.LoyaltyUniversalPopUpDialog;
import tz2.InterfaceC74590v;

/* compiled from: AvailableValueSectionComposable.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aa\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00072\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Lre/j10;", "loyaltyRewardsValueSection", "Lkotlin/Function1;", "", "", "linkClick", "Lkotlin/Function0;", "onClick", "linkText", "Ltz2/v;", "tracking", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/c$b;Lre/j10;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ltz2/v;Landroidx/compose/runtime/a;II)V", TextNodeElement.JSON_PROPERTY_TEXT, "j", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "normalText", "superText", "l", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "showSummaryInfo", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ii2.x0 */
/* loaded from: classes18.dex */
public final class C34695x0 {

    /* compiled from: AvailableValueSectionComposable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ii2.x0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LoyaltyRewardsValueSection f131983d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f131984e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f131985f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(LoyaltyRewardsValueSection loyaltyRewardsValueSection, Function1<? super String, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f131983d = loyaltyRewardsValueSection;
            this.f131984e = function1;
            this.f131985f = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m103412i(Function1 function1, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            function1.invoke(url);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m103413k(InterfaceC53449i1 interfaceC53449i1) {
            C34695x0.m103402g(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m103414h(InterfaceC3048a interfaceC3048a, int i14) {
            LoyaltyIconAndDescription loyaltyIconAndDescription;
            LoyaltyIconAndDescription.Dialog dialog;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-852083320, i14, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.AvailableValueSectionComposable.<anonymous>.<anonymous> (AvailableValueSectionComposable.kt:76)");
            }
            LoyaltyProgramTitle.InfoIconAndDescription infoIconAndDescription = this.f131983d.getTitle().getLoyaltyProgramTitle().getInfoIconAndDescription();
            LoyaltyUniversalPopUpDialog loyaltyUniversalPopUpDialog = (infoIconAndDescription == null || (loyaltyIconAndDescription = infoIconAndDescription.getLoyaltyIconAndDescription()) == null || (dialog = loyaltyIconAndDescription.getDialog()) == null) ? null : dialog.getLoyaltyUniversalPopUpDialog();
            if (loyaltyUniversalPopUpDialog != null) {
                final Function1<String, Unit> function1 = this.f131984e;
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f131985f;
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "AccountSummaryLoyaltyUniversalPopUpDialog");
                interfaceC3048a.mo12271u(-203988200);
                boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ii2.v0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C34695x0.a.m103412i(function1, (String) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function1 function12 = (Function1) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-203984849);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: ii2.w0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C34695x0.a.m103413k(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C73886t0.m232988I(loyaltyUniversalPopUpDialog, modifierM15206a, function12, (Function0) objMo12199O2, interfaceC3048a, 3120, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m103414h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0441  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04e2  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0146  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103400e(androidx.compose.p019ui.Modifier r29, androidx.compose.p019ui.InterfaceC3070c.b r30, @org.jetbrains.annotations.NotNull final re.LoyaltyRewardsValueSection r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r33, final java.lang.String r34, final tz2.InterfaceC74590v r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34695x0.m103400e(androidx.compose.ui.Modifier, androidx.compose.ui.c$b, re.j10, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, tz2.v, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final boolean m103401f(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final void m103402g(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: h */
    public static final Unit m103403h(InterfaceC53449i1 interfaceC53449i1) {
        m103402g(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m103404i(Modifier modifier, InterfaceC3070c.b bVar, LoyaltyRewardsValueSection loyaltyRewardsValueSection, Function1 function1, Function0 function0, String str, InterfaceC74590v interfaceC74590v, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103400e(modifier, bVar, loyaltyRewardsValueSection, function1, function0, str, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103405j(androidx.compose.p019ui.Modifier r39, final java.lang.String r40, final kotlin.jvm.functions.Function0<kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34695x0.m103405j(androidx.compose.ui.Modifier, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m103406k(Modifier modifier, String str, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103405j(modifier, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m103407l(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1580167972);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1580167972, i15, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.RewardsText (AvailableValueSectionComposable.kt:163)");
            }
            C81400d.a aVar = new C81400d.a(0, 1, null);
            C33510a.Companion companion = C33510a.INSTANCE;
            int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, null, null, null, null, null, 0L, C33510a.m99412c(companion.m99419a()), null, null, 0L, null, null, null, null, 65279, null));
            try {
                aVar.m257448g(str);
                Unit unit = Unit.f159932a;
                aVar.m257453l(iM257456o);
                iM257456o = aVar.m257456o(new SpanStyle(0L, C42774w.m134876f(8), null, null, null, null, null, 0L, C33510a.m99412c(companion.m99420b()), null, null, 0L, null, null, null, null, 65277, null));
                try {
                    aVar.m257448g(str2 == null ? "" : str2);
                    aVar.m257453l(iM257456o);
                    C18465v0.m46469b(aVar.m257458q(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "rewardsTextAvailableValueSection"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            } finally {
                aVar.m257453l(iM257456o);
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ii2.t0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34695x0.m103408m(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m103408m(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103407l(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
