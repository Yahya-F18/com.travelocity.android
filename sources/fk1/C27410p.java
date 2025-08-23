package fk1;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.material.C2815t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import defpackage.C35843j;
import fk1.C27410p;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import p378kc.AffiliateButton;
import p378kc.AffiliatesButtonAction;
import p378kc.AffiliatesDialog;
import p378kc.AffiliatesFormError;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p658v0.C76975c;

/* compiled from: AffiliateDialog.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0085\u0001\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042#\b\u0002\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062#\b\u0002\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00062\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lkc/ra;", "affilateDialog", "Lkc/bd;", "affiliatesFormError", "", "isLoading", "Lkotlin/Function1;", "Lkc/d3;", "Lkotlin/ParameterName;", "name", "affiliatesButtonAction", "", "onPrimaryClick", "onSecondaryClick", "Lkotlin/Function0;", "onDismiss", "d", "(Lkc/ra;Lkc/bd;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fk1.p */
/* loaded from: classes18.dex */
public final class C27410p {

    /* compiled from: AffiliateDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fk1.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f100849d;

        /* renamed from: e */
        public final /* synthetic */ AffiliatesDialog f100850e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesFormError f100851f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AffiliatesButtonAction, Unit> f100852g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AffiliatesButtonAction, Unit> f100853h;

        /* compiled from: AffiliateDialog.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fk1.p$a$a, reason: collision with other inner class name */
        public static final class C89696a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AffiliatesDialog f100854d;

            /* renamed from: e */
            public final /* synthetic */ AffiliatesFormError f100855e;

            /* renamed from: f */
            public final /* synthetic */ Function1<AffiliatesButtonAction, Unit> f100856f;

            /* renamed from: g */
            public final /* synthetic */ Function1<AffiliatesButtonAction, Unit> f100857g;

            /* JADX WARN: Multi-variable type inference failed */
            public C89696a(AffiliatesDialog affiliatesDialog, AffiliatesFormError affiliatesFormError, Function1<? super AffiliatesButtonAction, Unit> function1, Function1<? super AffiliatesButtonAction, Unit> function12) {
                this.f100854d = affiliatesDialog;
                this.f100855e = affiliatesFormError;
                this.f100856f = function1;
                this.f100857g = function12;
            }

            /* renamed from: i */
            public static final Unit m81616i(Function1 function1, AffiliateButton affiliateButton, AffiliatesButtonAction it) {
                Intrinsics.checkNotNullParameter(it, "it");
                function1.invoke(affiliateButton.getAction().getAffiliatesButtonAction());
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m81617k(Function1 function1, AffiliateButton affiliateButton, AffiliatesButtonAction it) {
                Intrinsics.checkNotNullParameter(it, "it");
                function1.invoke(affiliateButton.getAction().getAffiliatesButtonAction());
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m81618h(InterfaceC3048a interfaceC3048a, int i14) throws NoSuchFieldException, Resources.NotFoundException {
                C2038p1 c2038p1;
                InterfaceC3048a interfaceC3048a2;
                AffiliatesFormError.ErrorMessage errorMessage;
                ArrayList arrayList;
                Unit unit;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1512560320, i14, -1, "com.eg.shareduicomponents.affiliate.common.ui.AffiliateDialog.<anonymous>.<anonymous> (AffiliateDialog.kt:35)");
                }
                AffiliatesDialog affiliatesDialog = this.f100854d;
                AffiliatesFormError affiliatesFormError = this.f100855e;
                final Function1<AffiliatesButtonAction, Unit> function1 = this.f100856f;
                final Function1<AffiliatesButtonAction, Unit> function12 = this.f100857g;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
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
                interfaceC3048a.mo12271u(1410816591);
                List<AffiliatesDialog.Content> listM119130b = affiliatesDialog.m119130b();
                int i15 = 10;
                ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM119130b, 10));
                Iterator<T> it = listM119130b.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    List<AffiliatesSpannableText.InlineContent> listM119443b = ((AffiliatesDialog.Content) it.next()).getAffiliatesSpannableText().m119443b();
                    interfaceC3048a.mo12271u(1410821064);
                    List<AffiliatesSpannableText.InlineContent> list = listM119443b;
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, i15));
                    Iterator<T> it4 = list.iterator();
                    while (it4.hasNext()) {
                        AffiliatesText affiliatesText = ((AffiliatesSpannableText.InlineContent) it4.next()).getAffiliatesText();
                        String text = affiliatesText != null ? affiliatesText.getText() : null;
                        interfaceC3048a.mo12271u(1410825223);
                        if (text == null) {
                            arrayList = arrayList3;
                            unit = null;
                        } else {
                            arrayList = arrayList3;
                            C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 60);
                            unit = Unit.f159932a;
                        }
                        interfaceC3048a.mo12262r();
                        arrayList.add(unit);
                        arrayList3 = arrayList;
                    }
                    interfaceC3048a.mo12262r();
                    arrayList2.add(arrayList3);
                    i15 = 10;
                }
                interfaceC3048a.mo12262r();
                AffiliatesSpannableText affiliatesSpannableText = (affiliatesFormError == null || (errorMessage = affiliatesFormError.getErrorMessage()) == null) ? null : errorMessage.getAffiliatesSpannableText();
                interfaceC3048a.mo12271u(1410837710);
                if (affiliatesSpannableText != null) {
                    C27414r.m81641b(affiliatesSpannableText, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null), interfaceC3048a, 0, 0);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
                Modifier.Companion companion3 = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(companion3, 0.0f, c18518c.m48144E5(interfaceC3048a, i16), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048a, i16)), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7352o);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p12 = C2038p1.f10238a;
                final AffiliateButton affiliateButton = affiliatesDialog.getPrimaryButton().getAffiliateButton();
                AffiliatesDialog.SecondaryButton secondaryButton = affiliatesDialog.getSecondaryButton();
                final AffiliateButton affiliateButton2 = secondaryButton != null ? secondaryButton.getAffiliateButton() : null;
                interfaceC3048a.mo12271u(-105325903);
                if (affiliateButton2 == null) {
                    c2038p1 = c2038p12;
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p12, companion3, 1.0f, false, 2, null);
                    c2038p1 = c2038p12;
                    companion3 = companion3;
                    interfaceC3048a.mo12271u(1466321431);
                    boolean zMo12268t = interfaceC3048a.mo12268t(function12) | interfaceC3048a.mo12203Q(affiliateButton2);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: fk1.n
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C27410p.a.C89696a.m81616i(function12, affiliateButton2, (AffiliatesButtonAction) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C35843j.m107161e(modifierM7538e, affiliateButton2, null, false, null, (Function1) objMo12199O, interfaceC3048a, 0, 28);
                    interfaceC3048a2 = interfaceC3048a;
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a2.mo12262r();
                Modifier modifierM7538e2 = InterfaceC2035o1.m7538e(c2038p1, companion3, 1.0f, false, 2, null);
                interfaceC3048a2.mo12271u(-105307700);
                boolean zMo12268t2 = interfaceC3048a2.mo12268t(function1) | interfaceC3048a2.mo12203Q(affiliateButton);
                Object objMo12199O2 = interfaceC3048a2.mo12199O();
                if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: fk1.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C27410p.a.C89696a.m81617k(function1, affiliateButton, (AffiliatesButtonAction) obj);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O2);
                }
                interfaceC3048a2.mo12262r();
                C35843j.m107161e(modifierM7538e2, affiliateButton, null, false, null, (Function1) objMo12199O2, interfaceC3048a2, 0, 28);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws NoSuchFieldException, Resources.NotFoundException {
                m81618h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z14, AffiliatesDialog affiliatesDialog, AffiliatesFormError affiliatesFormError, Function1<? super AffiliatesButtonAction, Unit> function1, Function1<? super AffiliatesButtonAction, Unit> function12) {
            this.f100849d = z14;
            this.f100850e = affiliatesDialog;
            this.f100851f = affiliatesFormError;
            this.f100852g = function1;
            this.f100853h = function12;
        }

        /* renamed from: a */
        public final void m81613a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1799076664, i14, -1, "com.eg.shareduicomponents.affiliate.common.ui.AffiliateDialog.<anonymous> (AffiliateDialog.kt:31)");
            }
            C27431z0.m81672b(C2815t1.m11191d(Modifier.INSTANCE), this.f100849d, C76975c.m241308e(1512560320, true, new C89696a(this.f100850e, this.f100851f, this.f100852g, this.f100853h), interfaceC3048a, 54), interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m81613a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0166  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m81609d(@org.jetbrains.annotations.NotNull final p378kc.AffiliatesDialog r16, p378kc.AffiliatesFormError r17, boolean r18, kotlin.jvm.functions.Function1<? super p378kc.AffiliatesButtonAction, kotlin.Unit> r19, kotlin.jvm.functions.Function1<? super p378kc.AffiliatesButtonAction, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fk1.C27410p.m81609d(kc.ra, kc.bd, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m81610e(AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m81611f(AffiliatesButtonAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m81612g(AffiliatesDialog affiliatesDialog, AffiliatesFormError affiliatesFormError, boolean z14, Function1 function1, Function1 function12, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m81609d(affiliatesDialog, affiliatesFormError, z14, function1, function12, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
