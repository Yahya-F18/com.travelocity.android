package mt2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k90.TripsUIConfirmDeleteButton;
import k90.TripsUIDeleteCommentDialog;
import k90.TripsUIDeleteCommentDialogButton;
import k90.TripsUIDeleteTripItemCommentPrimer;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUICloseDialogButton;
import tv2.AbstractC74249l0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vu2.InterfaceC78415a;

/* compiled from: DeleteCommentDialog.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001aC\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0006\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003*\b\u0012\u0004\u0012\u00020\u000b0\u00032\u001c\u0010\u0006\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001aC\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u001c\u0010\u0006\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\"\u0015\u0010\u001a\u001a\u00020\u000f*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019\"\u0015\u0010\u001d\u001a\u00020\u0013*\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lk90/v0;", "deleteCommentDialog", "Lkotlin/Function1;", "", "Ltv2/l0;", "", "onResult", "Lkotlin/Function0;", "onDismiss", "e", "(Lk90/v0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lk90/v0$b;", "Lmc3/b;", "n", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Ljava/util/List;", "Lt50/h1;", "close", "h", "(Lt50/h1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lmc3/b;", "Lk90/q0;", "confirm", "j", "(Lk90/q0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lmc3/b;", "Lk90/w0;", "l", "(Lk90/w0;)Lt50/h1;", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "m", "(Lk90/w0;)Lk90/q0;", "confirmDeleteButton", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mt2.l */
/* loaded from: classes2.dex */
public final class C53173l {
    /* renamed from: e */
    public static final void m166839e(@NotNull final TripsUIDeleteCommentDialog deleteCommentDialog, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(deleteCommentDialog, "deleteCommentDialog");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1989598644);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(deleteCommentDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResult) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1989598644, i15, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.menu.DeleteCommentDialog (DeleteCommentDialog.kt:22)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final TripsUIDeleteCommentDialog.Dialog dialog = deleteCommentDialog.getDialog();
            String strE0 = CollectionsKt.m123302E0(deleteCommentDialog.m116398a(), " ", null, null, 0, null, null, 62, null);
            List<EGDSDialogButtonAttributes> listM166848n = m166848n(deleteCommentDialog.m116400c(), onResult, onDismiss, interfaceC3048aMo12172C, i15 & 1008);
            EnumC46643c enumC46643c = EnumC46643c.f187444e;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) listM166848n.toArray(new EGDSDialogButtonAttributes[0]);
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
            interfaceC3048aMo12172C.mo12271u(-721673832);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(dialog);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mt2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53173l.m166840f(interfaceC74590vM234673a, dialog);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46268e(strE0, enumC46643c, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 6) | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mt2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53173l.m166841g(deleteCommentDialog, onResult, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m166840f(InterfaceC74590v interfaceC74590v, TripsUIDeleteCommentDialog.Dialog dialog) {
        C68042r.m213549l(interfaceC74590v, dialog.getTripsUIDialog().getCloseAnalytics().getClientSideAnalytics());
        InterfaceC74590v.a.m234672f(interfaceC74590v, dialog.getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics().getEvent(), dialog.getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics().getLinkName(), dialog.getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics().getReferrerId(), null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m166841g(TripsUIDeleteCommentDialog tripsUIDeleteCommentDialog, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166839e(tripsUIDeleteCommentDialog, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final EGDSDialogButtonAttributes m166842h(TripsUICloseDialogButton tripsUICloseDialogButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1187864617);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1187864617, i14, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.menu.closeButton (DeleteCommentDialog.kt:64)");
        }
        String primary = tripsUICloseDialogButton.getButton().getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        final TripsUIButton.ClickAnalytics clickAnalytics = tripsUICloseDialogButton.getButton().getTripsUIButton().getClickAnalytics();
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        interfaceC3048a.mo12271u(409112097);
        boolean zMo12203Q = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function0)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(clickAnalytics) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: mt2.j
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C53173l.m166843i(clickAnalytics, interfaceC74590vM234673a, function0);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary, false, (Function0) objMo12199O);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDialogButtonAttributes;
    }

    /* renamed from: i */
    public static final Unit m166843i(TripsUIButton.ClickAnalytics clickAnalytics, InterfaceC74590v interfaceC74590v, Function0 function0) {
        if (clickAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, C68042r.m213548k(clickAnalytics.getUisPrimeClientSideAnalytics()));
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final EGDSDialogButtonAttributes m166844j(TripsUIConfirmDeleteButton tripsUIConfirmDeleteButton, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(250983143);
        if (C3049b.m12463J()) {
            C3049b.m12472S(250983143, i14, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.menu.confirmButton (DeleteCommentDialog.kt:85)");
        }
        TripsUIDeleteTripItemCommentPrimer tripsUIDeleteTripItemCommentPrimer = tripsUIConfirmDeleteButton.getPrimer().getTripsUIDeleteTripItemCommentPrimer();
        String primary = tripsUIConfirmDeleteButton.getButton().getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        final TripsUIButton.ClickAnalytics clickAnalytics = tripsUIConfirmDeleteButton.getButton().getTripsUIButton().getClickAnalytics();
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        final InterfaceC78415a interfaceC78415aM166869b = C53183v.m166869b(tripsUIDeleteTripItemCommentPrimer.getCommentId(), tripsUIDeleteTripItemCommentPrimer.getTripId(), tripsUIDeleteTripItemCommentPrimer.getItemId(), "TripCommentMenu", function1, interfaceC3048a, ((i14 << 9) & 57344) | 3072);
        interfaceC3048a.mo12271u(1245883050);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(clickAnalytics) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a.mo12203Q(interfaceC78415aM166869b) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function0)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: mt2.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C53173l.m166845k(clickAnalytics, interfaceC74590vM234673a, interfaceC78415aM166869b, function0);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary, true, (Function0) objMo12199O);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDialogButtonAttributes;
    }

    /* renamed from: k */
    public static final Unit m166845k(TripsUIButton.ClickAnalytics clickAnalytics, InterfaceC74590v interfaceC74590v, InterfaceC78415a interfaceC78415a, Function0 function0) {
        if (clickAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clickAnalytics.getUisPrimeClientSideAnalytics().getReferrerId(), clickAnalytics.getUisPrimeClientSideAnalytics().getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
        }
        interfaceC78415a.execute();
        function0.invoke();
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: l */
    public static final TripsUICloseDialogButton m166846l(@NotNull TripsUIDeleteCommentDialogButton tripsUIDeleteCommentDialogButton) {
        Intrinsics.checkNotNullParameter(tripsUIDeleteCommentDialogButton, "<this>");
        TripsUIDeleteCommentDialogButton.OnTripsUICloseDialogButton onTripsUICloseDialogButton = tripsUIDeleteCommentDialogButton.getOnTripsUICloseDialogButton();
        Intrinsics.m123812g(onTripsUICloseDialogButton);
        return onTripsUICloseDialogButton.getTripsUICloseDialogButton();
    }

    @NotNull
    /* renamed from: m */
    public static final TripsUIConfirmDeleteButton m166847m(@NotNull TripsUIDeleteCommentDialogButton tripsUIDeleteCommentDialogButton) {
        Intrinsics.checkNotNullParameter(tripsUIDeleteCommentDialogButton, "<this>");
        TripsUIDeleteCommentDialogButton.OnTripsUIConfirmDeleteButton onTripsUIConfirmDeleteButton = tripsUIDeleteCommentDialogButton.getOnTripsUIConfirmDeleteButton();
        Intrinsics.m123812g(onTripsUIConfirmDeleteButton);
        return onTripsUIConfirmDeleteButton.getTripsUIConfirmDeleteButton();
    }

    /* renamed from: n */
    public static final List<EGDSDialogButtonAttributes> m166848n(List<TripsUIDeleteCommentDialog.FooterButton> list, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(238483967);
        if (C3049b.m12463J()) {
            C3049b.m12472S(238483967, i14, -1, "com.eg.shareduicomponents.trips.commentsAndVotes.menu.mapDialogButtons (DeleteCommentDialog.kt:48)");
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            TripsUIDeleteCommentDialogButton tripsUIDeleteCommentDialogButton = ((TripsUIDeleteCommentDialog.FooterButton) it.next()).getTripsUIDeleteCommentDialogButton();
            interfaceC3048a.mo12271u(1735343341);
            List listM123516c = C41062e.m123516c();
            TripsUIDeleteCommentDialogButton.OnTripsUICloseDialogButton onTripsUICloseDialogButton = tripsUIDeleteCommentDialogButton.getOnTripsUICloseDialogButton();
            interfaceC3048a.mo12271u(1735345181);
            if (onTripsUICloseDialogButton != null) {
                listM123516c.add(m166842h(m166846l(tripsUIDeleteCommentDialogButton), function0, interfaceC3048a, (i14 >> 3) & 112));
            }
            interfaceC3048a.mo12262r();
            TripsUIDeleteCommentDialogButton.OnTripsUIConfirmDeleteButton onTripsUIConfirmDeleteButton = tripsUIDeleteCommentDialogButton.getOnTripsUIConfirmDeleteButton();
            interfaceC3048a.mo12271u(1735349841);
            if (onTripsUIConfirmDeleteButton != null) {
                listM123516c.add(m166844j(m166847m(tripsUIDeleteCommentDialogButton), function1, function0, interfaceC3048a, i14 & 1008));
            }
            interfaceC3048a.mo12262r();
            List listM123514a = C41062e.m123514a(listM123516c);
            interfaceC3048a.mo12262r();
            C41068k.m123544E(arrayList, listM123514a);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }
}
