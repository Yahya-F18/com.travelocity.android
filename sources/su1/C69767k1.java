package su1;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import p307i2.C33519j;
import re.CreditCardApplicationEarlyExitDialog;
import re.CreditCardCtaButton;

/* compiled from: EarlyExitDialog.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\u001a]\u0010\u000b\u001a\u00020\u00062\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0014\u0010\b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a)\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lre/vk;", "data", "", "dismissOnGesture", "Lkotlin/Function1;", "Lre/mn$a;", "", "onPrimaryButtonClicked", "onTertiaryButtonClicked", "Lkotlin/Function0;", "onDismissRequest", PhoneLaunchActivity.TAG, "(Lre/vk;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "texts", "d", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su1.k1 */
/* loaded from: classes18.dex */
public final class C69767k1 {

    /* compiled from: EarlyExitDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: su1.k1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CreditCardApplicationEarlyExitDialog f279501d;

        /* renamed from: e */
        public final /* synthetic */ CreditCardApplicationEarlyExitDialog f279502e;

        /* renamed from: f */
        public final /* synthetic */ Function1<CreditCardCtaButton.Action, Unit> f279503f;

        /* renamed from: g */
        public final /* synthetic */ Function1<CreditCardCtaButton.Action, Unit> f279504g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog, CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog2, Function1<? super CreditCardCtaButton.Action, Unit> function1, Function1<? super CreditCardCtaButton.Action, Unit> function12) {
            this.f279501d = creditCardApplicationEarlyExitDialog;
            this.f279502e = creditCardApplicationEarlyExitDialog2;
            this.f279503f = function1;
            this.f279504g = function12;
        }

        /* renamed from: a */
        public final void m217843a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-596040577, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.EarlyExitDialog.<anonymous>.<anonymous> (EarlyExitDialog.kt:35)");
            }
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48108A1(interfaceC3048a, C18518c.f60318b));
            CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog = this.f279501d;
            CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog2 = this.f279502e;
            Function1<CreditCardCtaButton.Action, Unit> function1 = this.f279503f;
            Function1<CreditCardCtaButton.Action, Unit> function12 = this.f279504g;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C69737c1.m217767c(C3519q2.m15206a(companion, "earlyExitDialogTitle"), creditCardApplicationEarlyExitDialog.getTitle(), null, interfaceC3048a, 6, 4);
            C69767k1.m217837d(C3519q2.m15206a(companion, "dialogTexts"), creditCardApplicationEarlyExitDialog2.m203487b(), interfaceC3048a, 6, 0);
            List<CreditCardApplicationEarlyExitDialog.Button> listM203486a = creditCardApplicationEarlyExitDialog.m203486a();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM203486a, 10));
            Iterator<T> it = listM203486a.iterator();
            while (it.hasNext()) {
                arrayList.add(((CreditCardApplicationEarlyExitDialog.Button) it.next()).getCreditCardCtaButton());
            }
            C69807y.m217890b(null, null, arrayList, function1, function12, false, interfaceC3048a, 0, 35);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217843a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m217837d(Modifier modifier, final List<String> list, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1428345200);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1428345200, i18, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.common.DialogTexts (EarlyExitDialog.kt:62)");
            }
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    C18465v0.m46468a((String) it.next(), new AbstractC52073a.c(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null), modifier3, 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | ((i18 << 6) & 896), 56);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su1.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69767k1.m217838e(modifier2, list, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m217838e(Modifier modifier, List list, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217837d(modifier, list, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:80:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217839f(final re.CreditCardApplicationEarlyExitDialog r15, final boolean r16, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.CreditCardCtaButton.Action, kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super re.CreditCardCtaButton.Action, kotlin.Unit> r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: su1.C69767k1.m217839f(re.vk, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m217840g() {
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m217841h(CreditCardApplicationEarlyExitDialog creditCardApplicationEarlyExitDialog, boolean z14, Function1 function1, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217839f(creditCardApplicationEarlyExitDialog, z14, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
