package x02;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hb2.C31739k2;
import kb2.TripsSaveItemVM;
import kb2.TripsViewData;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.mt0;
import s30.TripsSaveItem;
import x02.C81263e;

/* compiled from: DiscoveryTripSaveItem.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\f\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\u0010*\n\u0010\u0012\"\u00020\u00112\u00020\u0011*\n\u0010\u0014\"\u00020\u00132\u00020\u0013¨\u0006\u0017²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, m122960d2 = {"Ls30/zj;", "card", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lc02/s;", "", "interaction", "Lkotlin/Function0;", "onClick", "", "singleCardIdentifier", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/zj;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lmd0/mt0;", "h", "(Ls30/zj;)Lmd0/mt0;", "Lc02/s$u;", "SaveTripItemResponse", "Lc02/s$t;", "SaveTripItemLoadingState", "Lkb2/s1;", "data", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x02.e */
/* loaded from: classes19.dex */
public final class C81263e {

    /* compiled from: DiscoveryTripSaveItem.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x02.e$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f335554d;

        /* renamed from: e */
        public final /* synthetic */ String f335555e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7318s, Unit> f335556f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f335557g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<TripsSaveItemVM> f335558h;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, String str, Function1<? super AbstractC7318s, Unit> function1, Function0<Unit> function0, InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3) {
            this.f335554d = modifier;
            this.f335555e = str;
            this.f335556f = function1;
            this.f335557g = function0;
            this.f335558h = interfaceC53426d3;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m256935i(Function1 function1, TripsViewData tripsViewData) {
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            function1.invoke(new AbstractC7318s.t(false));
            function1.invoke(new AbstractC7318s.u(tripsViewData));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m256936k(Function1 function1) {
            function1.invoke(new AbstractC7318s.t(true));
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m256937h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(396086998, i14, -1, "com.eg.shareduicomponents.discovery.tripsaveitem.DiscoveryTripSaveItem.<anonymous>.<anonymous> (DiscoveryTripSaveItem.kt:29)");
            }
            TripsSaveItemVM tripsSaveItemVMM256929e = C81263e.m256929e(this.f335558h);
            Modifier modifierM15206a = C3519q2.m15206a(this.f335554d, "Discovery Trip Save Item favorite " + this.f335555e);
            interfaceC3048a.mo12271u(1950165278);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f335556f);
            final Function1<AbstractC7318s, Unit> function1 = this.f335556f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: x02.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81263e.a.m256935i(function1, (TripsViewData) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            Function0<Unit> function0 = this.f335557g;
            interfaceC3048a.mo12271u(1950161223);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f335556f);
            final Function1<AbstractC7318s, Unit> function13 = this.f335556f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: x02.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C81263e.a.m256936k(function13);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C31739k2.m94229R(modifierM15206a, tripsSaveItemVMM256929e, false, function12, null, function0, (Function0) objMo12199O2, null, interfaceC3048a, TripsSaveItemVM.f151658p << 3, 148);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256937h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256927c(@org.jetbrains.annotations.NotNull final s30.TripsSaveItem r14, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r15, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r16, kotlin.jvm.functions.Function0<kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final java.lang.String r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x02.C81263e.m256927c(s30.zj, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m256928d() {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final TripsSaveItemVM m256929e(InterfaceC53426d3<TripsSaveItemVM> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: f */
    public static final Unit m256930f(TripsSaveItem tripsSaveItem, Modifier modifier, Function1 function1, Function0 function0, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256927c(tripsSaveItem, modifier, function1, function0, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final mt0 m256932h(TripsSaveItem tripsSaveItem) {
        TripsSaveItem.Attributes attributes = tripsSaveItem.getAttributes();
        if ((attributes != null ? attributes.getTripsSaveStayAttributes() : null) != null) {
            return mt0.f195970l;
        }
        TripsSaveItem.Attributes attributes2 = tripsSaveItem.getAttributes();
        if ((attributes2 != null ? attributes2.getTripsSavePackageAttributes() : null) != null) {
            return mt0.f195971m;
        }
        TripsSaveItem.Attributes attributes3 = tripsSaveItem.getAttributes();
        if ((attributes3 != null ? attributes3.getTripsSaveFlightSearchAttributes() : null) != null) {
            return mt0.f195968j;
        }
        TripsSaveItem.Attributes attributes4 = tripsSaveItem.getAttributes();
        if ((attributes4 != null ? attributes4.getTripsSaveActivityAttributes() : null) != null) {
            return mt0.f195965g;
        }
        TripsSaveItem.Attributes attributes5 = tripsSaveItem.getAttributes();
        return (attributes5 != null ? attributes5.getTripsSaveCarOfferAttributes() : null) != null ? mt0.f195966h : mt0.f195973o;
    }
}
