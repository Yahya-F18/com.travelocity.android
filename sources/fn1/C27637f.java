package fn1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import en1.C25256j0;
import ge.EgdsBulletedList;
import ge.EgdsStandardLink;
import ge.EgdsText;
import ge.EgdsTextStandardListItem;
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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.qq0;
import md3.AbstractC52073a;
import oq1.C58215c;
import org.jetbrains.annotations.NotNull;
import p737xe.PaymentAction;
import p737xe.PaymentLink;
import p737xe.PaymentSheet;
import qq1.C62915c0;
import s72.C68028d;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;

/* compiled from: GiftCardHelpSheetContent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a;\u0010\t\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\t\u0010\n\u001a%\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a1\u0010\u0012\u001a\u00020\u00072\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"", "Lxe/o1$a;", "elements", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "", "", "onLinkClick", "d", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lge/j1$a;", "list", "Landroid/content/Context;", "context", "Luc3/j;", "i", "(Ljava/util/List;Landroid/content/Context;)Luc3/j;", PhoneLaunchActivity.TAG, "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fn1.f */
/* loaded from: classes18.dex */
public final class C27637f {
    /* renamed from: d */
    public static final void m82225d(@NotNull final List<PaymentSheet.Content> elements, Modifier modifier, @NotNull final Function1<? super String, Unit> onLinkClick, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        AbstractC75457i list1;
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(onLinkClick, "onLinkClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2090610177);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(elements) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLinkClick) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2090610177, i16, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.GiftCardHelpSheetContent (GiftCardHelpSheetContent.kt:31)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "GiftCardHelpSheetContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            interfaceC3048aMo12172C.mo12271u(1628361292);
            for (PaymentSheet.Content content : elements) {
                if (content.getPaymentList() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1657101288);
                    EgdsBulletedList egdsBulletedList = content.getPaymentList().getList().getEgdsBulletedList();
                    List<EgdsBulletedList.ListItem> listM87755d = egdsBulletedList.m87755d();
                    interfaceC3048aMo12172C.mo12271u(-1854567371);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(listM87755d);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = m82230i(egdsBulletedList.m87755d(), context);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    AbstractC75458j abstractC75458j = (AbstractC75458j) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "GiftCardHelpSheetList");
                    qq0 size = egdsBulletedList.getSize();
                    if (size == null || (list1 = C68028d.m213498b(size)) == null) {
                        list1 = new AbstractC75457i.List1(false, 1, null);
                    }
                    C18412c0.m45797c(new EGDSListAttributes(list1, abstractC75458j), modifierM15206a2, interfaceC3048aMo12172C, 48, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (content.getPaymentHorizontalLine() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1656476824);
                    C18452r.m46347a(C3519q2.m15206a(Modifier.INSTANCE, "GiftCardHelpSheetDivider"), interfaceC3048aMo12172C, 6);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(-1656380724);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            m82227f(elements, onLinkClick, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 112));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fn1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27637f.m82226e(elements, modifier2, onLinkClick, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m82226e(List list, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m82225d(list, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m82227f(final List<PaymentSheet.Content> list, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048a3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2064255921);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2064255921, i16, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.component.GiftCardHelpSheetFooterContent (GiftCardHelpSheetContent.kt:82)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-1091600262);
            for (final PaymentSheet.Content content : list) {
                if (content.getPaymentText() != null) {
                    interfaceC3048aMo12172C.mo12271u(-1868071351);
                    EgdsText egdsText = content.getPaymentText().getEgdsText().getEgdsText();
                    if (egdsText == null) {
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                    } else {
                        interfaceC3048a3 = interfaceC3048aMo12172C;
                        C18465v0.m46468a(egdsText.getText(), new AbstractC52073a.d(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "GiftCardHelpSheetFooterText"), 0, 0, null, interfaceC3048a3, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                    }
                    interfaceC3048a3.mo12262r();
                } else {
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                    if (content.getPaymentLink() != null) {
                        interfaceC3048a3.mo12271u(-2075261590);
                        EgdsStandardLink egdsStandardLinkM74932L0 = C25256j0.m74932L0(content.getPaymentLink());
                        interfaceC3048a3.mo12271u(-1868055167);
                        boolean zMo12203Q = interfaceC3048a3.mo12203Q(content) | ((i16 & 112) == 32);
                        Object objMo12199O = interfaceC3048a3.mo12199O();
                        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function0() { // from class: fn1.d
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C27637f.m82228g(content, function1);
                                }
                            };
                            interfaceC3048a3.mo12187I(objMo12199O);
                        }
                        interfaceC3048a3.mo12262r();
                        C62915c0.m195844f(egdsStandardLinkM74932L0, (Function0) objMo12199O, C3519q2.m15206a(Modifier.INSTANCE, "GiftCardHelpSheetFooterLink"), 0.0f, null, interfaceC3048a3, 384, 24);
                        interfaceC3048a3 = interfaceC3048a3;
                        interfaceC3048a3.mo12262r();
                    } else {
                        interfaceC3048a3.mo12271u(-2074772441);
                        interfaceC3048a3.mo12262r();
                    }
                }
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fn1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27637f.m82229h(list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m82228g(PaymentSheet.Content content, Function1 function1) {
        PaymentAction paymentAction;
        PaymentAction.OnPaymentNavigateToExternalLink onPaymentNavigateToExternalLink;
        String navigationLink;
        PaymentLink.Action action = content.getPaymentLink().getAction();
        if (action != null && (paymentAction = action.getPaymentAction()) != null && (onPaymentNavigateToExternalLink = paymentAction.getOnPaymentNavigateToExternalLink()) != null && (navigationLink = onPaymentNavigateToExternalLink.getNavigationLink()) != null) {
            function1.invoke(navigationLink);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m82229h(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82227f(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final AbstractC75458j m82230i(List<EgdsBulletedList.ListItem> list, Context context) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            EgdsTextStandardListItem egdsTextStandardListItem = ((EgdsBulletedList.ListItem) it.next()).getEgdsTextStandardListItem();
            if (egdsTextStandardListItem != null) {
                arrayList.addAll(C58215c.m182115a(egdsTextStandardListItem, context));
            }
        }
        return new AbstractC75458j.a(arrayList);
    }
}
