package wd2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import cd2.LodgingCardData;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge2.C29729c0;
import it2.C35550b0;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21061g;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s30.TripsCoachmark;
import ve2.DisplayMessageSaveItem;
import ve2.SaveItemData;
import ve2.SaveItemStrings;
import wd2.C79190c0;

/* compiled from: LodgingImageOverlayContent.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ah\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\u0006\u0010\u0015\u001a\u00020\b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aV\u0010\u001a\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000bH\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001f\u0010 \u001aT\u0010\"\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u0013H\u0001¢\u0006\u0004\b\"\u0010#\u001a¨\u0001\u0010*\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u00162!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b2\u000e\b\u0002\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00100\u00132\b\b\u0002\u0010%\u001a\u00020\b2F\b\u0002\u0010)\u001a@\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100\u0013¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b('\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00100\u0013¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b((\u0012\u0004\u0012\u00020\u0010\u0018\u00010&H\u0001¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lge2/c0;", "compareViewModel", "Lcd2/k;", "card", "", "isCompactCardView", "isMapCard", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "u", "(Landroidx/compose/ui/Modifier;ILge2/c0;Lcd2/k;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "trigger", "savedTrip", "Lkb2/s1;", "tripsSaveItemVM", "y", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;ZLkb2/s1;Landroidx/compose/runtime/a;II)V", "D", "(ZLge2/c0;Lcd2/k;Lkb2/s1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/layout/w;", "coordinates", "item", "L", "(Landroidx/compose/ui/layout/w;Lkb2/s1;)V", "onDrawerClosed", "F", "(Landroidx/compose/ui/Modifier;Lcd2/k;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "data", "swipe", "Lkotlin/Function2;", "triggerChange", "favComponent", "onFavoriteContent", "p", "(Landroidx/compose/ui/Modifier;Lkb2/s1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wd2.c0 */
/* loaded from: classes19.dex */
public final class C79190c0 {

    /* compiled from: LodgingImageOverlayContent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: wd2.c0$a */
    public static final class a implements Function4<Function0<? extends Unit>, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsSaveItemVM f326199d;

        /* renamed from: e */
        public final /* synthetic */ Boolean f326200e;

        public a(TripsSaveItemVM tripsSaveItemVM, Boolean bool) {
            this.f326199d = tripsSaveItemVM;
            this.f326200e = bool;
        }

        /* renamed from: h */
        public static final Unit m249642h(TripsSaveItemVM tripsSaveItemVM, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            if (tripsSaveItemVM != null) {
                C79190c0.m249614L(coordinates, tripsSaveItemVM);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m249643g(Function0<Unit> trigger, Function2<? super InterfaceC3048a, ? super Integer, Unit> unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12203Q(trigger) ? 4 : 2;
            }
            if ((i14 & 131) == 130 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2132937417, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.ImageOverlayContentForCompactCard.<anonymous>.<anonymous>.<anonymous> (LodgingImageOverlayContent.kt:198)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(500675087);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f326199d);
            final TripsSaveItemVM tripsSaveItemVM = this.f326199d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: wd2.b0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C79190c0.a.m249642h(tripsSaveItemVM, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C79190c0.m249639y(C3343t0.m14150a(companion, (Function1) objMo12199O), trigger, this.f326200e.booleanValue(), this.f326199d, interfaceC3048a, ((i14 << 3) & 112) | (TripsSaveItemVM.f151658p << 9), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(Function0<? extends Unit> function0, Function2<? super InterfaceC3048a, ? super Integer, ? extends Unit> function2, InterfaceC3048a interfaceC3048a, Integer num) {
            m249643g(function0, function2, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m249603A(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m249604B(Modifier modifier, Function0 function0, boolean z14, TripsSaveItemVM tripsSaveItemVM, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249639y(modifier, function0, z14, tripsSaveItemVM, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m249605C() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0254  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249606D(final boolean r25, final ge2.C29729c0 r26, final cd2.LodgingCardData r27, final kb2.TripsSaveItemVM r28, final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31) {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79190c0.m249606D(boolean, ge2.c0, cd2.k, kb2.s1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: E */
    public static final Unit m249607E(boolean z14, C29729c0 c29729c0, LodgingCardData lodgingCardData, TripsSaveItemVM tripsSaveItemVM, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249606D(z14, c29729c0, lodgingCardData, tripsSaveItemVM, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:89:? A[RETURN, SYNTHETIC] */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249608F(androidx.compose.p019ui.Modifier r16, @org.jetbrains.annotations.NotNull final cd2.LodgingCardData r17, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79190c0.m249608F(androidx.compose.ui.Modifier, cd2.k, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m249609G() {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m249610H(SaveItemData saveItemData, Function1 function1, LodgingCardData lodgingCardData, boolean z14) {
        SaveItemStrings messages = saveItemData.getMessages();
        function1.invoke(new AbstractC7918j1.j0(new DisplayMessageSaveItem(messages != null ? saveItemData.getInitialChecked() ? messages.getRemove() : messages.getSave() : null), lodgingCardData));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m249611I(Modifier modifier, LodgingCardData lodgingCardData, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249608F(modifier, lodgingCardData, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m249614L(InterfaceC3348w interfaceC3348w, TripsSaveItemVM tripsSaveItemVM) {
        TripsCoachmark coachMark = tripsSaveItemVM.getCoachMark();
        if (coachMark != null) {
            long jM14162g = C3350x.m14162g(interfaceC3348w);
            long jM14161f = C3350x.m14161f(interfaceC3348w);
            C35550b0.m106163g0("LODGING_SRP", C21061g.m61896m(jM14162g), C21061g.m61897n(jM14162g), C21061g.m61896m(jM14161f), C21061g.m61897n(jM14161f), interfaceC3348w.mo14052b(), coachMark, tripsSaveItemVM);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x011a  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249630p(androidx.compose.p019ui.Modifier r17, final kb2.TripsSaveItemVM r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, boolean r21, kotlin.jvm.functions.Function4<? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? super kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79190c0.m249630p(androidx.compose.ui.Modifier, kb2.s1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, boolean, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m249631q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m249632r(Function1 function1, TripsViewData tripsViewData) {
        Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
        function1.invoke(new AbstractC7918j1.k0(false));
        function1.invoke(new AbstractC7918j1.l0(tripsViewData));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m249633s(Function1 function1, Function0 function0) {
        function1.invoke(new AbstractC7918j1.k0(true));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m249634t(Modifier modifier, TripsSaveItemVM tripsSaveItemVM, Function1 function1, Function0 function0, boolean z14, Function4 function4, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m249630p(modifier, tripsSaveItemVM, function1, function0, z14, function4, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:160:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0138  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249635u(androidx.compose.p019ui.Modifier r19, final int r20, final ge2.C29729c0 r21, @org.jetbrains.annotations.NotNull final cd2.LodgingCardData r22, final boolean r23, boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79190c0.m249635u(androidx.compose.ui.Modifier, int, ge2.c0, cd2.k, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: v */
    public static final Unit m249636v(C29729c0 c29729c0, int i14) {
        c29729c0.m88663V3(i14);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m249637w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m249638x(Modifier modifier, int i14, C29729c0 c29729c0, LodgingCardData lodgingCardData, boolean z14, boolean z15, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m249635u(modifier, i14, c29729c0, lodgingCardData, z14, z15, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024c A[PHI: r2
  0x024c: PHI (r2v39 java.lang.String) = (r2v29 java.lang.String), (r2v40 java.lang.String) binds: [B:116:0x025a, B:109:0x0249] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x021a  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m249639y(final androidx.compose.p019ui.Modifier r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, final boolean r25, final kb2.TripsSaveItemVM r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 707
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wd2.C79190c0.m249639y(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, boolean, kb2.s1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m249640z(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }
}
