package kh1;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ge.EgdsButton;
import java.util.List;
import jh1.DialogData;
import jh1.LXCarouselCardData;
import jh1.TripAction;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.DateInput;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p707wk.ActivityAnalytics;
import p707wk.ActivityImageHeaderCardFragment;
import ph1.AbstractC60047a;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xv3.InterfaceC84103o0;

/* compiled from: LXCarouselCardView.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\u001aI\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\f\u0010\r\u001a5\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001aM\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001a2\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ljh1/e;", "carouselData", "Ll2/h;", "missingHeight", "", "isUdpCarousel", "Lkotlin/Function1;", "Lph1/a;", "", "interactions", "m", "(Landroidx/compose/ui/Modifier;Ljh1/e;Ll2/h;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "buttonData", "Lxb3/k;", "buttonType", "i", "(Ljh1/e;Lxb3/k;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lge/m1;", "Lkotlin/Function0;", "onClick", "n", "(Lxb3/k;Lge/m1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "pageIndex", "", "itemList", "q", "(ILjava/util/List;Ll2/h;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kh1.i */
/* loaded from: classes18.dex */
public final class C40481i {

    /* compiled from: LXCarouselCardView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.LXCarouselCardViewKt$LXCarouselCard$1$1", m123675f = "LXCarouselCardView.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: kh1.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f157464d;

        /* renamed from: e */
        public final /* synthetic */ LXCarouselCardData f157465e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f157466f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(LXCarouselCardData lXCarouselCardData, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f157465e = lXCarouselCardData;
            this.f157466f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f157465e, this.f157466f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String linkName;
            String referrerId;
            vr0 eventType;
            C23268a.m68194g();
            if (this.f157464d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            ClientSideAnalytics analytics = this.f157465e.getAnalytics();
            String strName = (analytics == null || (eventType = analytics.getEventType()) == null) ? null : eventType.name();
            ClientSideAnalytics analytics2 = this.f157465e.getAnalytics();
            String str = (analytics2 == null || (referrerId = analytics2.getReferrerId()) == null) ? "" : referrerId;
            ClientSideAnalytics analytics3 = this.f157465e.getAnalytics();
            InterfaceC74590v.a.m234672f(this.f157466f, str, (analytics3 == null || (linkName = analytics3.getLinkName()) == null) ? "" : linkName, strName, null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LXCarouselCardView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kh1.i$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ LXCarouselCardData f157467d;

        /* renamed from: e */
        public final /* synthetic */ C42759h f157468e;

        /* renamed from: f */
        public final /* synthetic */ boolean f157469f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AbstractC60047a, Unit> f157470g;

        /* JADX WARN: Multi-variable type inference failed */
        public b(LXCarouselCardData lXCarouselCardData, C42759h c42759h, boolean z14, Function1<? super AbstractC60047a, Unit> function1) {
            this.f157467d = lXCarouselCardData;
            this.f157468e = c42759h;
            this.f157469f = z14;
            this.f157470g = function1;
        }

        /* renamed from: a */
        public final void m121536a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-145744003, i14, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.LXCarouselCardTemplate.<anonymous> (LXCarouselCardView.kt:195)");
            }
            LXCarouselCardData lXCarouselCardData = this.f157467d;
            if (lXCarouselCardData != null) {
                C40481i.m121528m(Modifier.INSTANCE, lXCarouselCardData, this.f157468e, this.f157469f, this.f157470g, interfaceC3048a, 6, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121536a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: i */
    public static final void m121524i(final LXCarouselCardData lXCarouselCardData, @NotNull final AbstractC82441k buttonType, @NotNull final Function1<? super AbstractC60047a, Unit> interactions, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(interactions, "interactions");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1681220433);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lXCarouselCardData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(buttonType) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interactions) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1681220433, i15, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.CreateButtons (LXCarouselCardView.kt:95)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7422c(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            EgdsButton addToTripButton = lXCarouselCardData != null ? lXCarouselCardData.getAddToTripButton() : null;
            interfaceC3048aMo12172C.mo12271u(1203873638);
            if (addToTripButton != null) {
                interfaceC3048aMo12172C.mo12271u(-1318159525);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(lXCarouselCardData) | ((i15 & 896) == 256);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: kh1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40481i.m121526k(tracking, lXCarouselCardData, interactions);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m121529n(buttonType, addToTripButton, (Function0) objMo12199O, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsButton modifyTripButton = lXCarouselCardData != null ? lXCarouselCardData.getModifyTripButton() : null;
            interfaceC3048aMo12172C.mo12271u(1203892788);
            if (modifyTripButton != null) {
                EgdsButton egdsButton = modifyTripButton;
                C2049t1.m7612a(C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12271u(-1318137957);
                boolean zMo12203Q2 = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(lXCarouselCardData);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: kh1.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C40481i.m121525j(tracking, lXCarouselCardData, interactions);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m121529n(buttonType, egdsButton, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kh1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40481i.m121527l(lXCarouselCardData, buttonType, interactions, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m121525j(InterfaceC74590v interfaceC74590v, LXCarouselCardData lXCarouselCardData, Function1 function1) {
        TripAction tripAction = lXCarouselCardData.getTripAction();
        C68042r.m213549l(interfaceC74590v, tripAction != null ? tripAction.getClientSideAnalytics() : null);
        String activityID = lXCarouselCardData.getActivityID();
        TripAction tripAction2 = lXCarouselCardData.getTripAction();
        DateInput dateInput = tripAction2 != null ? tripAction2.getDateInput() : null;
        TripAction tripAction3 = lXCarouselCardData.getTripAction();
        function1.invoke(new AbstractC60047a.a(activityID, dateInput, tripAction3 != null ? tripAction3.getOfferDialogData() : null));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m121526k(InterfaceC74590v interfaceC74590v, LXCarouselCardData lXCarouselCardData, Function1 function1) {
        TripAction tripAction = lXCarouselCardData.getTripAction();
        C68042r.m213549l(interfaceC74590v, tripAction != null ? tripAction.getClientSideAnalytics() : null);
        String activityID = lXCarouselCardData.getActivityID();
        TripAction tripAction2 = lXCarouselCardData.getTripAction();
        DateInput dateInput = tripAction2 != null ? tripAction2.getDateInput() : null;
        TripAction tripAction3 = lXCarouselCardData.getTripAction();
        function1.invoke(new AbstractC60047a.a(activityID, dateInput, tripAction3 != null ? tripAction3.getOfferDialogData() : null));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m121527l(LXCarouselCardData lXCarouselCardData, AbstractC82441k abstractC82441k, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121524i(lXCarouselCardData, abstractC82441k, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d2  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121528m(androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final jh1.LXCarouselCardData r28, p396l2.C42759h r29, final boolean r30, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super ph1.AbstractC60047a, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 701
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kh1.C40481i.m121528m(androidx.compose.ui.Modifier, jh1.e, l2.h, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final void m121529n(@NotNull AbstractC82441k buttonType, @NotNull final EgdsButton buttonData, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC82441k abstractC82441k;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(406687580);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(buttonType) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(buttonData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            abstractC82441k = buttonType;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(406687580, i16, -1, "com.eg.shareduicomponents.activities.lx.lxcarousel.presentation.card.LXCarouselCardButton (LXCarouselCardView.kt:142)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(buttonType, null, buttonData.getPrimary(), false, false, false, buttonData.getAccessibility(), 58, null);
            abstractC82441k = buttonType;
            interfaceC3048aMo12172C.mo12271u(1994714202);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: kh1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40481i.m121530o(onClick);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048a2, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: kh1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40481i.m121531p(abstractC82441k, buttonData, onClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m121530o(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m121531p(AbstractC82441k abstractC82441k, EgdsButton egdsButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121529n(abstractC82441k, egdsButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121532q(final int r26, @org.jetbrains.annotations.NotNull final java.util.List<jh1.LXCarouselCardData> r27, p396l2.C42759h r28, final boolean r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ph1.AbstractC60047a, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kh1.C40481i.m121532q(int, java.util.List, l2.h, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m121533r(boolean z14, InterfaceC74590v interfaceC74590v, LXCarouselCardData lXCarouselCardData, Function1 function1) {
        ActivityImageHeaderCardFragment.ClickAction clickAction;
        ActivityImageHeaderCardFragment.OnActivityLinkClickAction onActivityLinkClickAction;
        ActivityImageHeaderCardFragment.Analytics1 analytics;
        ActivityAnalytics activityAnalytics;
        TripAction tripAction;
        TripAction tripAction2;
        TripAction tripAction3;
        DateInput dateInput = null;
        if (z14) {
            C68042r.m213549l(interfaceC74590v, (lXCarouselCardData == null || (tripAction3 = lXCarouselCardData.getTripAction()) == null) ? null : tripAction3.getClientSideAnalytics());
        } else if (lXCarouselCardData != null && (clickAction = lXCarouselCardData.getClickAction()) != null && (onActivityLinkClickAction = clickAction.getOnActivityLinkClickAction()) != null && (analytics = onActivityLinkClickAction.getAnalytics()) != null && (activityAnalytics = analytics.getActivityAnalytics()) != null) {
            InterfaceC74590v.a.m234672f(interfaceC74590v, activityAnalytics.getReferrerId(), activityAnalytics.getLinkName(), null, null, 12, null);
        }
        String activityID = lXCarouselCardData != null ? lXCarouselCardData.getActivityID() : null;
        DialogData offerDialogData = (lXCarouselCardData == null || (tripAction2 = lXCarouselCardData.getTripAction()) == null) ? null : tripAction2.getOfferDialogData();
        if (lXCarouselCardData != null && (tripAction = lXCarouselCardData.getTripAction()) != null) {
            dateInput = tripAction.getDateInput();
        }
        function1.invoke(new AbstractC60047a.a(activityID, dateInput, offerDialogData));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m121534s(int i14, List list, C42759h c42759h, boolean z14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m121532q(i14, list, c42759h, z14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m121535t(Modifier modifier, LXCarouselCardData lXCarouselCardData, C42759h c42759h, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121528m(modifier, lXCarouselCardData, c42759h, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
