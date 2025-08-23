package jv2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import cv2.C20724b;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.b84;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import rz2.C66903q;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUICloseDialogButton;
import ta0.TripsUILeaveTripButton;
import ta0.TripsUIManageParticipantConfirmationDialog;
import ta0.TripsUIManageParticipantConfirmationDialogFooter;
import ta0.TripsUIManageParticipantPrimer;
import ta0.TripsUIRemoveParticipantButton;
import ta0.TripsUIRemovePendingInviteButton;
import tv2.AbstractC74249l0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vu2.InterfaceC78415a;

/* compiled from: ManageParticipantsActionDialog.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\t\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u001c\u0010\u0006\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0003*\b\u0012\u0004\u0012\u00020\u000b0\u00032\u001c\u0010\u0006\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001aC\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00132\u001c\u0010\u0006\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001aC\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0006\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0004\u0012\u00020\u00050\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a%\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\"\u001a\u0010 \u001a\u0004\u0018\u00010\u0013*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\"\u001a\u0010\u0017\u001a\u0004\u0018\u00010\u0016*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\"\u001a\u0010%\u001a\u0004\u0018\u00010\u000f*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u001a\u0010(\u001a\u0004\u0018\u00010\u001a*\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'\"\u0018\u0010-\u001a\u00020**\u00020)8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b+\u0010,¨\u0006."}, m122960d2 = {"Lta0/x;", "confirmationDialog", "Lkotlin/Function1;", "", "Ltv2/l0;", "", "onResult", "Lkotlin/Function0;", "onDismiss", "g", "(Lta0/x;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lta0/y$a;", "Lmc3/b;", "s", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Ljava/util/List;", "Lta0/g2;", "remove", Defaults.ABLY_VERSION_PARAM, "(Lta0/g2;Landroidx/compose/runtime/a;I)Lmc3/b;", "Lta0/c2;", "t", "(Lta0/c2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lmc3/b;", "Lta0/p;", "leave", "q", "(Lta0/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lmc3/b;", "Lt50/h1;", "cancel", "j", "(Lt50/h1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lmc3/b;", "o", "(Lta0/y$a;)Lta0/c2;", "removeParticipant", "n", "(Lta0/y$a;)Lta0/p;", "p", "(Lta0/y$a;)Lta0/g2;", "removePendingInvite", "m", "(Lta0/y$a;)Lt50/h1;", "close", "Lmd0/b84;", "Lmc3/c;", "l", "(Lmd0/b84;)Lmc3/c;", "buttonOrientation", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jv2.h */
/* loaded from: classes2.dex */
public final class C38282h {

    /* compiled from: ManageParticipantsActionDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jv2.h$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f147934a;

        static {
            int[] iArr = new int[b84.values().length];
            try {
                iArr[b84.f188424g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b84.f188426i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b84.f188425h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f147934a = iArr;
        }
    }

    /* renamed from: g */
    public static final void m114569g(@NotNull final TripsUIManageParticipantConfirmationDialog confirmationDialog, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onResult, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(confirmationDialog, "confirmationDialog");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1432978806);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(confirmationDialog) ? 4 : 2) | i14;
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
                C3049b.m12472S(1432978806, i15, -1, "com.eg.shareduicomponents.trips.participants.ManageParticipantsActionDialog (ManageParticipantsActionDialog.kt:26)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final TripsUIManageParticipantConfirmationDialog.Dialog dialog = confirmationDialog.getDialog();
            String primary = confirmationDialog.getPrimary();
            String strE0 = CollectionsKt.m123302E0(confirmationDialog.m224811a(), " ", null, null, 0, null, null, 62, null);
            TripsUIManageParticipantConfirmationDialogFooter tripsUIManageParticipantConfirmationDialogFooter = confirmationDialog.getFooter().getTripsUIManageParticipantConfirmationDialogFooter();
            EnumC46643c enumC46643cM114574l = m114574l(tripsUIManageParticipantConfirmationDialogFooter.getLayout());
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) m114581s(tripsUIManageParticipantConfirmationDialogFooter.m224823a(), onResult, onDismiss, interfaceC3048aMo12172C, i15 & 1008).toArray(new EGDSDialogButtonAttributes[0]);
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
            interfaceC3048aMo12172C.mo12271u(1397606324);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | interfaceC3048aMo12172C.mo12203Q(dialog);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jv2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C38282h.m114570h(interfaceC74590vM234673a, dialog);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46267d(primary, strE0, enumC46643cM114574l, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O, interfaceC3048aMo12172C, EGDSDialogButtonAttributes.f187439d << 9);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jv2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C38282h.m114571i(confirmationDialog, onResult, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m114570h(InterfaceC74590v interfaceC74590v, TripsUIManageParticipantConfirmationDialog.Dialog dialog) {
        C68042r.m213549l(interfaceC74590v, dialog.getTripsUIDialog().getCloseAnalytics().getClientSideAnalytics());
        InterfaceC74590v.a.m234672f(interfaceC74590v, dialog.getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics().getEvent(), dialog.getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics().getLinkName(), dialog.getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics().getReferrerId(), null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m114571i(TripsUIManageParticipantConfirmationDialog tripsUIManageParticipantConfirmationDialog, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m114569g(tripsUIManageParticipantConfirmationDialog, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final EGDSDialogButtonAttributes m114572j(TripsUICloseDialogButton tripsUICloseDialogButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1778314467);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1778314467, i14, -1, "com.eg.shareduicomponents.trips.participants.cancelButton (ManageParticipantsActionDialog.kt:155)");
        }
        String primary = tripsUICloseDialogButton.getButton().getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        final TripsUIButton.ClickAnalytics clickAnalytics = tripsUICloseDialogButton.getButton().getTripsUIButton().getClickAnalytics();
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        interfaceC3048a.mo12271u(1787419448);
        boolean zMo12203Q = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(function0)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(clickAnalytics) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: jv2.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C38282h.m114573k(clickAnalytics, interfaceC74590vM234673a, function0);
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

    /* renamed from: k */
    public static final Unit m114573k(TripsUIButton.ClickAnalytics clickAnalytics, InterfaceC74590v interfaceC74590v, Function0 function0) {
        if (clickAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, C68042r.m213548k(clickAnalytics.getUisPrimeClientSideAnalytics()));
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final EnumC46643c m114574l(b84 b84Var) {
        int i14 = a.f147934a[b84Var.ordinal()];
        if (i14 == 1 || i14 == 2) {
            return EnumC46643c.f187444e;
        }
        if (i14 == 3) {
            return EnumC46643c.f187443d;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: m */
    public static final TripsUICloseDialogButton m114575m(TripsUIManageParticipantConfirmationDialogFooter.Button button) {
        return button.getTripsUIManageParticipantConfirmationDialogFooterButton().getTripsUICloseDialogButton();
    }

    /* renamed from: n */
    public static final TripsUILeaveTripButton m114576n(TripsUIManageParticipantConfirmationDialogFooter.Button button) {
        return button.getTripsUIManageParticipantConfirmationDialogFooterButton().getTripsUILeaveTripButton();
    }

    /* renamed from: o */
    public static final TripsUIRemoveParticipantButton m114577o(TripsUIManageParticipantConfirmationDialogFooter.Button button) {
        return button.getTripsUIManageParticipantConfirmationDialogFooterButton().getTripsUIRemoveParticipantButton();
    }

    /* renamed from: p */
    public static final TripsUIRemovePendingInviteButton m114578p(TripsUIManageParticipantConfirmationDialogFooter.Button button) {
        return button.getTripsUIManageParticipantConfirmationDialogFooterButton().getTripsUIRemovePendingInviteButton();
    }

    /* renamed from: q */
    public static final EGDSDialogButtonAttributes m114579q(TripsUILeaveTripButton tripsUILeaveTripButton, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(2087115579);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2087115579, i14, -1, "com.eg.shareduicomponents.trips.participants.leaveButton (ManageParticipantsActionDialog.kt:122)");
        }
        TripsUIManageParticipantPrimer tripsUIManageParticipantPrimer = tripsUILeaveTripButton.getPrimer().getTripsUIManageParticipantPrimer();
        String primary = tripsUILeaveTripButton.getButton().getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        final TripsUIButton.ClickAnalytics clickAnalytics = tripsUILeaveTripButton.getButton().getTripsUIButton().getClickAnalytics();
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        final InterfaceC78415a interfaceC78415aM60706c = C20724b.m60706c(tripsUIManageParticipantPrimer.getOperationType(), tripsUIManageParticipantPrimer.getTripId(), tripsUIManageParticipantPrimer.getUserId(), "ManageParticipantsSheet", function1, interfaceC3048a, ((i14 << 9) & 57344) | 3072);
        interfaceC3048a.mo12271u(-1536940358);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(clickAnalytics) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a.mo12203Q(interfaceC78415aM60706c) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function0)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: jv2.c
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C38282h.m114580r(clickAnalytics, interfaceC74590vM234673a, interfaceC78415aM60706c, function0);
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

    /* renamed from: r */
    public static final Unit m114580r(TripsUIButton.ClickAnalytics clickAnalytics, InterfaceC74590v interfaceC74590v, InterfaceC78415a interfaceC78415a, Function0 function0) {
        if (clickAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clickAnalytics.getUisPrimeClientSideAnalytics().getReferrerId(), clickAnalytics.getUisPrimeClientSideAnalytics().getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
        }
        interfaceC78415a.execute();
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final List<EGDSDialogButtonAttributes> m114581s(List<TripsUIManageParticipantConfirmationDialogFooter.Button> list, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        EGDSDialogButtonAttributes eGDSDialogButtonAttributesM114579q;
        interfaceC3048a.mo12271u(1041484717);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1041484717, i14, -1, "com.eg.shareduicomponents.trips.participants.mapDialogButtons (ManageParticipantsActionDialog.kt:55)");
        }
        ArrayList arrayList = new ArrayList();
        for (TripsUIManageParticipantConfirmationDialogFooter.Button button : list) {
            if (m114575m(button) != null) {
                interfaceC3048a.mo12271u(-1350170735);
                TripsUICloseDialogButton tripsUICloseDialogButtonM114575m = m114575m(button);
                Intrinsics.m123812g(tripsUICloseDialogButtonM114575m);
                eGDSDialogButtonAttributesM114579q = m114572j(tripsUICloseDialogButtonM114575m, function0, interfaceC3048a, (i14 >> 3) & 112);
                interfaceC3048a.mo12262r();
            } else if (m114578p(button) != null) {
                interfaceC3048a.mo12271u(-1350167845);
                TripsUIRemovePendingInviteButton tripsUIRemovePendingInviteButtonM114578p = m114578p(button);
                Intrinsics.m123812g(tripsUIRemovePendingInviteButtonM114578p);
                eGDSDialogButtonAttributesM114579q = m114584v(tripsUIRemovePendingInviteButtonM114578p, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (m114577o(button) != null) {
                interfaceC3048a.mo12271u(-1350164697);
                TripsUIRemoveParticipantButton tripsUIRemoveParticipantButtonM114577o = m114577o(button);
                Intrinsics.m123812g(tripsUIRemoveParticipantButtonM114577o);
                eGDSDialogButtonAttributesM114579q = m114582t(tripsUIRemoveParticipantButtonM114577o, function1, function0, interfaceC3048a, i14 & 1008);
                interfaceC3048a.mo12262r();
            } else if (m114576n(button) != null) {
                interfaceC3048a.mo12271u(-1350161574);
                TripsUILeaveTripButton tripsUILeaveTripButtonM114576n = m114576n(button);
                Intrinsics.m123812g(tripsUILeaveTripButtonM114576n);
                eGDSDialogButtonAttributesM114579q = m114579q(tripsUILeaveTripButtonM114576n, function1, function0, interfaceC3048a, i14 & 1008);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1094731251);
                interfaceC3048a.mo12262r();
                eGDSDialogButtonAttributesM114579q = null;
            }
            if (eGDSDialogButtonAttributesM114579q != null) {
                arrayList.add(eGDSDialogButtonAttributesM114579q);
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    /* renamed from: t */
    public static final EGDSDialogButtonAttributes m114582t(TripsUIRemoveParticipantButton tripsUIRemoveParticipantButton, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(381404849);
        if (C3049b.m12463J()) {
            C3049b.m12472S(381404849, i14, -1, "com.eg.shareduicomponents.trips.participants.removeButton (ManageParticipantsActionDialog.kt:88)");
        }
        TripsUIManageParticipantPrimer tripsUIManageParticipantPrimer = tripsUIRemoveParticipantButton.getPrimer().getTripsUIManageParticipantPrimer();
        String primary = tripsUIRemoveParticipantButton.getButton().getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        final TripsUIButton.ClickAnalytics clickAnalytics = tripsUIRemoveParticipantButton.getButton().getTripsUIButton().getClickAnalytics();
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        final InterfaceC78415a interfaceC78415aM60706c = C20724b.m60706c(tripsUIManageParticipantPrimer.getOperationType(), tripsUIManageParticipantPrimer.getTripId(), tripsUIManageParticipantPrimer.getUserId(), "ManageParticipantsSheet", function1, interfaceC3048a, ((i14 << 9) & 57344) | 3072);
        interfaceC3048a.mo12271u(2124151235);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(clickAnalytics) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a) | interfaceC3048a.mo12203Q(interfaceC78415aM60706c) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function0)) || (i14 & 384) == 256);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: jv2.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C38282h.m114583u(clickAnalytics, interfaceC74590vM234673a, interfaceC78415aM60706c, function0);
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

    /* renamed from: u */
    public static final Unit m114583u(TripsUIButton.ClickAnalytics clickAnalytics, InterfaceC74590v interfaceC74590v, InterfaceC78415a interfaceC78415a, Function0 function0) {
        if (clickAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, clickAnalytics.getUisPrimeClientSideAnalytics().getReferrerId(), clickAnalytics.getUisPrimeClientSideAnalytics().getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
        }
        interfaceC78415a.execute();
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final EGDSDialogButtonAttributes m114584v(TripsUIRemovePendingInviteButton tripsUIRemovePendingInviteButton, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(902193872);
        if (C3049b.m12463J()) {
            C3049b.m12472S(902193872, i14, -1, "com.eg.shareduicomponents.trips.participants.removePendingButton (ManageParticipantsActionDialog.kt:68)");
        }
        String primary = tripsUIRemovePendingInviteButton.getButton().getTripsUIButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        final TripsUIButton.ClickAnalytics clickAnalytics = tripsUIRemovePendingInviteButton.getButton().getTripsUIButton().getClickAnalytics();
        final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U()));
        interfaceC3048a.mo12271u(1397424317);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(clickAnalytics) | interfaceC3048a.mo12203Q(interfaceC74590vM234673a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: jv2.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C38282h.m114585w(clickAnalytics, interfaceC74590vM234673a);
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

    /* renamed from: w */
    public static final Unit m114585w(TripsUIButton.ClickAnalytics clickAnalytics, InterfaceC74590v interfaceC74590v) {
        if (clickAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, C68042r.m213548k(clickAnalytics.getUisPrimeClientSideAnalytics()));
        }
        return Unit.f159932a;
    }
}
