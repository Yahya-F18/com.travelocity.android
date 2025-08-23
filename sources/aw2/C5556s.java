package aw2;

import android.content.Context;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw2.InterfaceC5496e;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import db3.C21574e;
import e60.TripsUICommentsAndVotesSheetToolbar;
import e60.TripsUICommentsAndVotesSheetToolbarButton;
import e60.TripsUIViewPackageAction;
import fv2.C28088b;
import fv2.InterfaceC28089c;
import fv2.InterfaceC28092f;
import java.util.ArrayList;
import jw2.C38386r1;
import ke.UiLinkAction;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kt2.C41803j;
import ma.AbstractC46506w0;
import md0.vr0;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import nf3.C55049b;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p658v0.C76975c;
import p662v4.C77246a;
import p723x0.C81225c;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import t50.TripsUISheetToolbar;
import tv2.AbstractC74249l0;
import tv2.C74233d0;
import tv2.C74238g;
import tv2.C74241h0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import za2.ClientSideAnalytics;

/* compiled from: TripItemComments.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\b\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a5\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u0013*\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006\"²\u0006\u000e\u0010\u000e\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Law2/e$a;", "comments", "", "q", "(Law2/e$a;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "", "onCommentsChanged", "n", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Law2/e$a$b;", "sheet", "Lcq1/z;", "dialogHelper", "showComments", "Lkotlin/Function0;", "onDismiss", "l", "(Law2/e$a$b;Lcq1/z;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Le60/o1;", "toolbarButton", "Ltz2/v;", "tracking", "Lnd3/e;", "C", "(Le60/o1;Ltz2/v;Landroidx/compose/runtime/a;I)Lnd3/e;", "button", "Lfv2/c;", "B", "(Le60/o1;Landroidx/compose/runtime/a;I)Lfv2/c;", "Le60/n1;", "A", "(Le60/n1;)Le60/o1;", "hasCommentsChanged", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.s */
/* loaded from: classes2.dex */
public final class C5556s {

    /* compiled from: TripItemComments.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw2.s$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5496e.Comments.CommentsSheet f29670d;

        public a(InterfaceC5496e.Comments.CommentsSheet commentsSheet) {
            this.f29670d = commentsSheet;
        }

        /* renamed from: a */
        public final void m25542a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1379800189, i14, -1, "com.eg.shareduicomponents.trips.tripItems.CommentsAndVotesSheet.<anonymous> (TripItemComments.kt:137)");
            }
            Modifier modifierM6778d = C1882e.m6778d(C3519q2.m15206a(Modifier.INSTANCE, "CommentsAndVotesSheet"), C21574e.f74567a.m63399a(interfaceC3048a, C21574e.f74568b).m11277c(), null, 2, null);
            InterfaceC5496e.Comments.CommentsSheet commentsSheet = this.f29670d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C41803j.m131641b(null, commentsSheet.getPrimer().getTripId(), commentsSheet.getPrimer().getItemId(), AbstractC46506w0.INSTANCE.m146519c(commentsSheet.getPrimer().getDefaultTab()), null, null, null, false, null, null, null, commentsSheet.getFallback(), interfaceC3048a, 0, 0, 2033);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m25542a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final TripsUICommentsAndVotesSheetToolbarButton m25510A(TripsUICommentsAndVotesSheetToolbar tripsUICommentsAndVotesSheetToolbar) {
        TripsUICommentsAndVotesSheetToolbar.Button button = tripsUICommentsAndVotesSheetToolbar.getButton();
        if (button != null) {
            return button.getTripsUICommentsAndVotesSheetToolbarButton();
        }
        return null;
    }

    /* renamed from: B */
    public static final InterfaceC28089c m25511B(TripsUICommentsAndVotesSheetToolbarButton tripsUICommentsAndVotesSheetToolbarButton, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        TripsUICommentsAndVotesSheetToolbarButton.Action action;
        interfaceC3048a.mo12271u(964877720);
        if (C3049b.m12463J()) {
            C3049b.m12472S(964877720, i14, -1, "com.eg.shareduicomponents.trips.tripItems.getPackageViewModel (TripItemComments.kt:198)");
        }
        InterfaceC28089c interfaceC28089cM83631d = null;
        TripsUIViewPackageAction tripsUIViewPackageAction = (tripsUICommentsAndVotesSheetToolbarButton == null || (action = tripsUICommentsAndVotesSheetToolbarButton.getAction()) == null) ? null : action.getTripsUIViewPackageAction();
        if (tripsUIViewPackageAction == null) {
            interfaceC3048a2 = interfaceC3048a;
        } else {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC28089cM83631d = C28088b.m83631d(tripsUIViewPackageAction.getPrimer().getTripsSelectPackagePrimer(), null, null, null, interfaceC3048a2, 0, 14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return interfaceC28089cM83631d;
    }

    /* renamed from: C */
    public static final EGDSToolBarActionItem m25512C(final TripsUICommentsAndVotesSheetToolbarButton tripsUICommentsAndVotesSheetToolbarButton, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1663939909);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1663939909, i14, -1, "com.eg.shareduicomponents.trips.tripItems.getToolBarItem (TripItemComments.kt:159)");
        }
        final InterfaceC28089c interfaceC28089cM25511B = m25511B(tripsUICommentsAndVotesSheetToolbarButton, interfaceC3048a, i14 & 14);
        interfaceC3048a.mo12271u(1765369784);
        InterfaceC53426d3 interfaceC53426d3M242495c = interfaceC28089cM25511B == null ? null : C77246a.m242495c(interfaceC28089cM25511B.getUiState(), null, null, null, interfaceC3048a, 0, 7);
        interfaceC3048a.mo12262r();
        final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048a.mo12231e(C80871f.m255875f());
        interfaceC3048a.mo12271u(1765374295);
        if (interfaceC53426d3M242495c != null) {
            InterfaceC28092f interfaceC28092f = (InterfaceC28092f) interfaceC53426d3M242495c.getValue();
            interfaceC3048a.mo12271u(-813494373);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC28089cM25511B) | interfaceC3048a.mo12203Q(tripsUICommentsAndVotesSheetToolbarButton);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: aw2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5556s.m25513D(interfaceC28089cM25511B, tripsUICommentsAndVotesSheetToolbarButton);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-813488079);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC28089cM25511B);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: aw2.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5556s.m25514E(interfaceC28089cM25511B);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C38386r1.m114820o(interfaceC28092f, null, function0, (Function0) objMo12199O2, interfaceC3048a, 0, 2);
            Unit unit = Unit.f159932a;
        }
        interfaceC3048a.mo12262r();
        String label = tripsUICommentsAndVotesSheetToolbarButton.getLabel();
        TripsUICommentsAndVotesSheetToolbarButton.Icon icon = tripsUICommentsAndVotesSheetToolbarButton.getIcon();
        interfaceC3048a.mo12271u(1765389401);
        Integer numValueOf = icon != null ? Integer.valueOf(C68036l.m213517a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), icon.getIcon().getToken())) : null;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1765394454);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(tripsUICommentsAndVotesSheetToolbarButton) | interfaceC3048a.mo12203Q(interfaceC74590v) | interfaceC3048a.mo12203Q(interfaceC80867b) | interfaceC3048a.mo12203Q(interfaceC28089cM25511B);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: aw2.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C5556s.m25515F(tripsUICommentsAndVotesSheetToolbarButton, interfaceC74590v, interfaceC80867b, interfaceC28089cM25511B);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        EGDSToolBarActionItem eGDSToolBarActionItem = new EGDSToolBarActionItem(null, numValueOf, label, null, null, false, (Function0) objMo12199O3, 57, null);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSToolBarActionItem;
    }

    /* renamed from: D */
    public static final Unit m25513D(InterfaceC28089c interfaceC28089c, TripsUICommentsAndVotesSheetToolbarButton tripsUICommentsAndVotesSheetToolbarButton) {
        TripsUIViewPackageAction.Analytics analytics;
        TripsUIViewPackageAction tripsUIViewPackageAction = tripsUICommentsAndVotesSheetToolbarButton.getAction().getTripsUIViewPackageAction();
        interfaceC28089c.mo83636a((tripsUIViewPackageAction == null || (analytics = tripsUIViewPackageAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m25514E(InterfaceC28089c interfaceC28089c) {
        interfaceC28089c.resetState();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m25515F(TripsUICommentsAndVotesSheetToolbarButton tripsUICommentsAndVotesSheetToolbarButton, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, InterfaceC28089c interfaceC28089c) {
        UiLinkAction uiLinkAction = tripsUICommentsAndVotesSheetToolbarButton.getAction().getUiLinkAction();
        if (uiLinkAction != null) {
            C68042r.m213549l(interfaceC74590v, uiLinkAction.getAnalytics().getClientSideAnalytics());
            interfaceC80867b.navigate(C80871f.m255877h(uiLinkAction));
        }
        TripsUIViewPackageAction tripsUIViewPackageAction = tripsUICommentsAndVotesSheetToolbarButton.getAction().getTripsUIViewPackageAction();
        if (tripsUIViewPackageAction != null) {
            C68042r.m213549l(interfaceC74590v, tripsUIViewPackageAction.getAnalytics().getClientSideAnalytics());
            if (interfaceC28089c != null) {
                interfaceC28089c.execute();
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m25527l(@NotNull final InterfaceC5496e.Comments.CommentsSheet sheet, @NotNull final C20520z dialogHelper, final boolean z14, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(dialogHelper, "dialogHelper");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1235098296);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(dialogHelper) : interfaceC3048aMo12172C.mo12203Q(dialogHelper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1235098296, i15, -1, "com.eg.shareduicomponents.trips.tripItems.CommentsAndVotesSheet (TripItemComments.kt:117)");
            }
            if (z14) {
                InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
                TripsUICommentsAndVotesSheetToolbarButton tripsUICommentsAndVotesSheetToolbarButtonM25510A = m25510A(sheet.getCommentsAndVotesSheetToolbar());
                ArrayList arrayList = new ArrayList();
                interfaceC3048aMo12172C.mo12271u(-1696036307);
                if (tripsUICommentsAndVotesSheetToolbarButtonM25510A != null) {
                    arrayList.add(m25512C(tripsUICommentsAndVotesSheetToolbarButtonM25510A, tracking, interfaceC3048aMo12172C, 0));
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                dialogHelper.m59848h(new FullScreenDialogData(sheet.getCommentsAndVotesSheetToolbar().getToolbar().getTripsUISheetToolbar().getTitle(), null, EnumC54971t.f217476f, EnumC54975x.f217498g, arrayList, onDismiss, C76975c.m241308e(-1379800189, true, new a(sheet), interfaceC3048aMo12172C, 54), 0, sheet.getCommentsAndVotesSheetToolbar().getToolbar().getTripsUISheetToolbar().getCloseAccessibility(), 130, null));
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5556s.m25528m(sheet, dialogHelper, z14, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m25528m(InterfaceC5496e.Comments.CommentsSheet commentsSheet, C20520z c20520z, boolean z14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25527l(commentsSheet, c20520z, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m25529n(@NotNull final Function1<? super Boolean, Unit> onCommentsChanged, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onCommentsChanged, "onCommentsChanged");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-781387182);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onCommentsChanged) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-781387182, i15, -1, "com.eg.shareduicomponents.trips.tripItems.SubscribeToCommentSignal (TripItemComments.kt:101)");
            }
            boolean z14 = true;
            KClass[] kClassArr = {Reflection.m123839c(C74241h0.class)};
            interfaceC3048aMo12172C.mo12271u(-2013541649);
            if ((i15 & 14) != 4) {
                z14 = false;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: aw2.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5556s.m25530o(onCommentsChanged, (AbstractC74249l0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C74238g.m233964b(kClassArr, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5556s.m25531p(onCommentsChanged, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m25530o(Function1 function1, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74241h0) {
            function1.invoke(Boolean.TRUE);
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m25531p(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25529n(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m25532q(@NotNull final InterfaceC5496e.Comments comments, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(comments, "comments");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2069993843);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(comments) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2069993843, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripItemComments (TripItemComments.kt:46)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(1384507384);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: aw2.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5556s.m25533r();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            interfaceC3048aMo12172C.mo12271u(1384509745);
            C20520z c20520z = new C20520z();
            int i16 = C20520z.f70476c;
            c20520z.m59846d(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(1384513089);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1384515174);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: aw2.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5556s.m25541z(interfaceC53449i12, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            m25529n((Function1) objMo12199O3, interfaceC3048aMo12172C, 6);
            String accessibility = comments.getTrigger().getAccessibility();
            int count = comments.getTrigger().getCount();
            AbstractC31158c icon = comments.getTrigger().getIcon();
            interfaceC3048aMo12172C.mo12271u(1384521005);
            if (icon == null) {
                icon = C18522g.f60324a.m48570r(interfaceC3048aMo12172C, C18522g.f60325b);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "Trip Item Comments");
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), 1, null);
            interfaceC3048aMo12172C.mo12271u(1384529888);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(comments) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: aw2.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5556s.m25534s(comments, tracking, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C55049b.m171268a(count, icon, modifierM15206a, accessibility, false, interfaceC2006f1M7342e, null, (Function0) objMo12199O4, interfaceC3048aMo12172C, 384, 80);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            final TripsUISheetToolbar.CloseAnalytics closeAnalytics = comments.getSheet().getCommentsAndVotesSheetToolbar().getToolbar().getTripsUISheetToolbar().getCloseAnalytics();
            InterfaceC5496e.Comments.CommentsSheet sheet = comments.getSheet();
            boolean zM25537v = m25537v(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(1384554792);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) | interfaceC3048aMo12172C.mo12203Q(closeAnalytics) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O5 == companion.m12453a()) {
                Function0 function0 = new Function0() { // from class: aw2.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5556s.m25535t(closeAnalytics, tracking, interfaceC77835d, interfaceC53449i1, interfaceC53449i12);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O5 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            m25527l(sheet, c20520z, zM25537v, (Function0) objMo12199O5, interfaceC3048aMo12172C, i16 << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5556s.m25536u(comments, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final InterfaceC53449i1 m25533r() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: s */
    public static final Unit m25534s(InterfaceC5496e.Comments comments, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1) {
        m25538w(interfaceC53449i1, true);
        InterfaceC74590v.a.m234672f(interfaceC74590v, comments.getTrigger().getAnalytics().getReferrerID(), comments.getTrigger().getAnalytics().getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
        ClientSideAnalytics impressionAnalytics = comments.getTrigger().getImpressionAnalytics();
        if (impressionAnalytics != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, impressionAnalytics.getReferrerID(), impressionAnalytics.getLinkName(), vr0.f205001h.toString(), null, 8, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m25535t(TripsUISheetToolbar.CloseAnalytics closeAnalytics, InterfaceC74590v interfaceC74590v, InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        m25538w(interfaceC53449i1, false);
        InterfaceC74590v.a.m234672f(interfaceC74590v, closeAnalytics.getClientSideAnalytics().getReferrerId(), closeAnalytics.getClientSideAnalytics().getLinkName(), vr0.f205000g.getRawValue(), null, 8, null);
        if (m25539x(interfaceC53449i12)) {
            interfaceC77835d.publish(new C74233d0());
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m25536u(InterfaceC5496e.Comments comments, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25532q(comments, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final boolean m25537v(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: w */
    public static final void m25538w(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: x */
    public static final boolean m25539x(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: y */
    public static final void m25540y(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: z */
    public static final Unit m25541z(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m25540y(interfaceC53449i1, z14);
        return Unit.f159932a;
    }
}
