package hw2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18450q;
import du3.C23268a;
import g60.TripsUIRemoveItemFromTripDialog;
import g60.TripsUIRemoveItemFromTripDialogFooter;
import g60.TripsUIUpdateTripItemTripButton;
import hw2.InterfaceC33239z;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md0.b84;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import s72.C68042r;
import t50.TripsUIButton;
import t50.TripsUICloseDialogButton;
import tz2.InterfaceC74590v;
import u90.TripsUIFavoriteToggle;
import x60.TripsUIUnsaveTrigger;
import xv2.C84037a;
import xv3.InterfaceC84103o0;

/* compiled from: UnSaveTripItem.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a5\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a9\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lx60/y1;", "unsaveTrigger", "Landroidx/compose/ui/Modifier;", "modifier", "Ltz2/v;", "tracking", "Lhw2/k0;", "viewModel", "", "m", "(Lx60/y1;Landroidx/compose/ui/Modifier;Ltz2/v;Lhw2/k0;Landroidx/compose/runtime/a;II)V", "Lg60/a2;", "dialog", "Lkotlin/Function1;", "Lhw2/z;", "onDismiss", "i", "(Lg60/a2;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onClick", "", "Lmc3/b;", "s", "(Lg60/a2;Ltz2/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)[Lmc3/b;", "", "dialogShown", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hw2.i0 */
/* loaded from: classes2.dex */
public final class C33220i0 {

    /* compiled from: UnSaveTripItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.gallery.UnSaveTripItemKt$UnSaveDialog$1$1", m123675f = "UnSaveTripItem.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: hw2.i0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f125158d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f125159e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIRemoveItemFromTripDialog f125160f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, TripsUIRemoveItemFromTripDialog tripsUIRemoveItemFromTripDialog, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f125159e = interfaceC74590v;
            this.f125160f = tripsUIRemoveItemFromTripDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f125159e, this.f125160f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f125158d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84037a.m264406c(this.f125159e, this.f125160f.getDialog().getTripsUIDialog().getAnalytics().getClientSideImpressionEventAnalytics(), null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: UnSaveTripItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hw2.i0$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f125161a;

        static {
            int[] iArr = new int[b84.values().length];
            try {
                iArr[b84.f188425h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f125161a = iArr;
        }
    }

    /* renamed from: i */
    public static final void m98369i(@NotNull final TripsUIRemoveItemFromTripDialog dialog, @NotNull final InterfaceC74590v tracking, @NotNull final Function1<? super InterfaceC33239z, Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1222691751);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1222691751, i15, -1, "com.eg.shareduicomponents.trips.tripItems.gallery.UnSaveDialog (UnSaveTripItem.kt:69)");
            }
            interfaceC3048aMo12172C.mo12271u(2022546709);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(dialog);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(tracking, dialog, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(dialog, (Function2) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            interfaceC3048aMo12172C.mo12271u(2022551969);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(dialog) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: hw2.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C33220i0.m98370j(tracking, dialog, onDismiss, (InterfaceC33239z) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArrM98379s = m98379s(dialog, tracking, function1, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            b84 layout = dialog.getFooter().getTripsUIRemoveItemFromTripDialogFooter().getLayout();
            EnumC46643c enumC46643c = (layout != null ? b.f125161a[layout.ordinal()] : -1) == 1 ? EnumC46643c.f187443d : EnumC46643c.f187444e;
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArrM98379s, eGDSDialogButtonAttributesArrM98379s.length);
            String str = (String) CollectionsKt.m123361v0(dialog.m86093a());
            interfaceC3048aMo12172C.mo12271u(2022573691);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: hw2.e0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C33220i0.m98371k(function1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46268e(str, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, EGDSDialogButtonAttributes.f187439d << 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: hw2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C33220i0.m98372l(dialog, tracking, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m98370j(InterfaceC74590v interfaceC74590v, TripsUIRemoveItemFromTripDialog tripsUIRemoveItemFromTripDialog, Function1 function1, InterfaceC33239z it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C68042r.m213549l(interfaceC74590v, tripsUIRemoveItemFromTripDialog.getDialog().getTripsUIDialog().getCloseAnalytics().getClientSideAnalytics());
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m98371k(Function1 function1) {
        function1.invoke(InterfaceC33239z.a.f125235a);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m98372l(TripsUIRemoveItemFromTripDialog tripsUIRemoveItemFromTripDialog, InterfaceC74590v interfaceC74590v, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m98369i(tripsUIRemoveItemFromTripDialog, interfaceC74590v, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b9  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m98373m(@org.jetbrains.annotations.NotNull final x60.TripsUIUnsaveTrigger r18, androidx.compose.p019ui.Modifier r19, tz2.InterfaceC74590v r20, hw2.C33224k0 r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: hw2.C33220i0.m98373m(x60.y1, androidx.compose.ui.Modifier, tz2.v, hw2.k0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final boolean m98374n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m98375o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final Unit m98376p(InterfaceC74590v interfaceC74590v, TripsUIFavoriteToggle tripsUIFavoriteToggle, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        C68042r.m213549l(interfaceC74590v, tripsUIFavoriteToggle.getAnalytics().getClientSideAnalytics());
        m98375o(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m98377q(C33224k0 c33224k0, InterfaceC53449i1 interfaceC53449i1, InterfaceC33239z it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m98375o(interfaceC53449i1, false);
        if (it instanceof InterfaceC33239z.Update) {
            c33224k0.m98385c(((InterfaceC33239z.Update) it).getPrimer());
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m98378r(TripsUIUnsaveTrigger tripsUIUnsaveTrigger, Modifier modifier, InterfaceC74590v interfaceC74590v, C33224k0 c33224k0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m98373m(tripsUIUnsaveTrigger, modifier, interfaceC74590v, c33224k0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final EGDSDialogButtonAttributes[] m98379s(TripsUIRemoveItemFromTripDialog tripsUIRemoveItemFromTripDialog, final InterfaceC74590v interfaceC74590v, final Function1<? super InterfaceC33239z, Unit> function1, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1393187036);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1393187036, i14, -1, "com.eg.shareduicomponents.trips.tripItems.gallery.extractButtonAttributes (UnSaveTripItem.kt:102)");
        }
        List<TripsUIRemoveItemFromTripDialogFooter.Button> listM86111a = tripsUIRemoveItemFromTripDialog.getFooter().getTripsUIRemoveItemFromTripDialogFooter().m86111a();
        ArrayList arrayList = new ArrayList();
        for (TripsUIRemoveItemFromTripDialogFooter.Button button : listM86111a) {
            List listM123516c = C41062e.m123516c();
            final TripsUICloseDialogButton tripsUICloseDialogButton = button.getTripsUICloseDialogButton();
            if (tripsUICloseDialogButton != null) {
                boolean zM123810e = Intrinsics.m123810e(tripsUICloseDialogButton.getButton().get__typename(), "TripsUIPrimaryButton");
                String primary = tripsUICloseDialogButton.getButton().getTripsUIButton().getPrimary();
                if (primary == null) {
                    primary = "";
                }
                interfaceC3048a.mo12271u(1773464173);
                boolean zMo12203Q = ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i14 & 384) == 256) | interfaceC3048a.mo12203Q(tripsUICloseDialogButton) | interfaceC3048a.mo12203Q(interfaceC74590v);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: hw2.g0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33220i0.m98380t(tripsUICloseDialogButton, function1, interfaceC74590v);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                listM123516c.add(new EGDSDialogButtonAttributes(primary, zM123810e, (Function0) objMo12199O));
            }
            final TripsUIUpdateTripItemTripButton tripsUIUpdateTripItemTripButton = button.getTripsUIUpdateTripItemTripButton();
            if (tripsUIUpdateTripItemTripButton != null) {
                String primary2 = tripsUIUpdateTripItemTripButton.getButton().getTripsUIButton().getPrimary();
                String str = primary2 != null ? primary2 : "";
                boolean zM123810e2 = Intrinsics.m123810e(tripsUIUpdateTripItemTripButton.getButton().get__typename(), "TripsUIPrimaryButton");
                interfaceC3048a.mo12271u(1773483218);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(tripsUIUpdateTripItemTripButton) | interfaceC3048a.mo12203Q(interfaceC74590v) | ((((i14 & 896) ^ 384) > 256 && interfaceC3048a.mo12268t(function1)) || (i14 & 384) == 256);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: hw2.h0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C33220i0.m98381u(tripsUIUpdateTripItemTripButton, function1, interfaceC74590v);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                listM123516c.add(new EGDSDialogButtonAttributes(str, zM123810e2, (Function0) objMo12199O2));
            }
            C41068k.m123544E(arrayList, C41062e.m123514a(listM123516c));
        }
        EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) arrayList.toArray(new EGDSDialogButtonAttributes[0]);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDialogButtonAttributesArr;
    }

    /* renamed from: t */
    public static final Unit m98380t(TripsUICloseDialogButton tripsUICloseDialogButton, Function1 function1, InterfaceC74590v interfaceC74590v) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUICloseDialogButton.getButton().getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null) {
            C84037a.m264407d(interfaceC74590v, clickAnalytics.getUisPrimeClientSideAnalytics(), null, null, 6, null);
        }
        function1.invoke(InterfaceC33239z.a.f125235a);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m98381u(TripsUIUpdateTripItemTripButton tripsUIUpdateTripItemTripButton, Function1 function1, InterfaceC74590v interfaceC74590v) {
        TripsUIButton.ClickAnalytics clickAnalytics = tripsUIUpdateTripItemTripButton.getButton().getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null) {
            C84037a.m264407d(interfaceC74590v, clickAnalytics.getUisPrimeClientSideAnalytics(), null, null, 6, null);
        }
        function1.invoke(new InterfaceC33239z.Update(tripsUIUpdateTripItemTripButton.getPrimer().getTripsUIUpdateTripItemTripPrimer()));
        return Unit.f159932a;
    }
}
