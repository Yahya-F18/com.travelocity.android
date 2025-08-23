package aq2;

import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aq2.C5079d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC88161b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s73;
import md0.vr0;
import na3.AbstractC53901a;
import p002a0.C0015k;
import p002a0.C0019o;
import p002a0.InterfaceC0016l;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateList;
import rz2.C66903q;
import s72.C68042r;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;

/* compiled from: CondensedProductSelector.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a`\u0010\u000f\u001a\u00020\r\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a`\u0010\u0015\u001a\u00020\r\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0014\u001a\u00020\u00122!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\bH\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u001b²\u0006\u000e\u0010\u0017\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00198\nX\u008a\u0084\u0002"}, m122960d2 = {"Lzp2/b;", "T", "Landroidx/compose/ui/Modifier;", "modifier", "", "items", "Lna3/a;", "innerPaddingCarouselStyle", "Lkotlin/Function1;", "Lmd0/s73;", "Lkotlin/ParameterName;", "name", "searchFormProductType", "", "onLobSelected", "d", "(Landroidx/compose/ui/Modifier;Ljava/util/List;Lna3/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ly0/v;", "", "removedIndices", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, PhoneLaunchActivity.TAG, "(Ljava/util/List;Ly0/v;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "isPressed", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aq2.d */
/* loaded from: classes2.dex */
public final class C5079d {

    /* compiled from: CondensedProductSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: aq2.d$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<T> f27571d;

        /* renamed from: e */
        public final /* synthetic */ SnapshotStateList<Integer> f27572e;

        /* renamed from: f */
        public final /* synthetic */ Function1<s73, Unit> f27573f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<? extends T> list, SnapshotStateList<Integer> snapshotStateList, Function1<? super s73, Unit> function1) {
            this.f27571d = list;
            this.f27572e = snapshotStateList;
            this.f27573f = function1;
        }

        /* renamed from: a */
        public final void m24018a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(103276380, i15, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.CondensedProductSelector.<anonymous>.<anonymous> (CondensedProductSelector.kt:84)");
            }
            C5079d.m24004f(this.f27571d, this.f27572e, i14, this.f27573f, interfaceC3048a, ((i15 << 3) & 896) | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m24018a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CondensedProductSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aq2.d$b */
    public static final class b implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<T> f27574d;

        /* renamed from: e */
        public final /* synthetic */ int f27575e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f27576f;

        /* renamed from: g */
        public final /* synthetic */ Function1<s73, Unit> f27577g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f27578h;

        /* renamed from: i */
        public final /* synthetic */ String f27579i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53434f1 f27580j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53434f1 f27581k;

        /* compiled from: CondensedProductSelector.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: aq2.d$b$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f27582d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f27583e;

            /* renamed from: f */
            public final /* synthetic */ List<T> f27584f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53434f1 f27585g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53434f1 f27586h;

            /* renamed from: i */
            public final /* synthetic */ String f27587i;

            /* JADX WARN: Multi-variable type inference failed */
            public a(int i14, InterfaceC74590v interfaceC74590v, List<? extends T> list, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, String str) {
                this.f27582d = i14;
                this.f27583e = interfaceC74590v;
                this.f27584f = list;
                this.f27585g = interfaceC53434f1;
                this.f27586h = interfaceC53434f12;
                this.f27587i = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: k */
            public static final Unit m24027k(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w layoutCoordinates) {
                Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
                C5079d.m24011m(interfaceC53434f1, C42769r.m134845f(layoutCoordinates.mo14052b()));
                C5079d.m24009k(interfaceC53434f12, C42769r.m134846g(layoutCoordinates.mo14052b()));
                return Unit.f159932a;
            }

            /* renamed from: m */
            public static final Unit m24028m(InterfaceC74590v interfaceC74590v, String str, List list, int i14) {
                C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics("App Landing", str + ((InterfaceC88161b) list.get(i14)).getType().getRawValue() + ".Viewed", vr0.f205001h));
                return Unit.f159932a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: n */
            public static final Unit m24029n(InterfaceC77038w clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                C77035t.m241675z(clearAndSetSemantics);
                return Unit.f159932a;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x010b  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0117  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x011b  */
            /* JADX WARN: Removed duplicated region for block: B:33:0x0148  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x01e6  */
            /* JADX WARN: Removed duplicated region for block: B:39:0x0210  */
            /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
            /* renamed from: i */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void m24030i(androidx.compose.foundation.layout.InterfaceC2006f1 r24, androidx.compose.runtime.InterfaceC3048a r25, int r26) {
                /*
                    Method dump skipped, instructions count: 532
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: aq2.C5079d.b.a.m24030i(androidx.compose.foundation.layout.f1, androidx.compose.runtime.a, int):void");
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m24030i(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(List<? extends T> list, int i14, InterfaceC74590v interfaceC74590v, Function1<? super s73, Unit> function1, InterfaceC53426d3<Boolean> interfaceC53426d3, String str, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12) {
            this.f27574d = list;
            this.f27575e = i14;
            this.f27576f = interfaceC74590v;
            this.f27577g = function1;
            this.f27578h = interfaceC53426d3;
            this.f27579i = str;
            this.f27580j = interfaceC53434f1;
            this.f27581k = interfaceC53434f12;
        }

        /* renamed from: i */
        public static final Unit m24021i(List list, int i14, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241654o0(clearAndSetSemantics, C77024i.INSTANCE.m241445a());
            C77035t.m241632d0(clearAndSetSemantics, ((InterfaceC88161b) list.get(i14)).getLabel());
            C77035t.m241666u0(clearAndSetSemantics, "CardCondensedProductSelector");
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m24022k(InterfaceC74590v interfaceC74590v, String str, List list, int i14, Function1 function1) {
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics("App Landing", str + ((InterfaceC88161b) list.get(i14)).getType().getRawValue() + ".Clicked", vr0.f205000g));
            function1.invoke(((InterfaceC88161b) list.get(i14)).getType());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m24023h(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1165598794, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.ShowCardBasedCondensedProductSelectorSkeleton.<anonymous> (CondensedProductSelector.kt:114)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1937847737);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f27574d) | interfaceC3048a.mo12283y(this.f27575e);
            final List<T> list = this.f27574d;
            final int i15 = this.f27575e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: aq2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5079d.b.m24021i(list, i15, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            EnumC68178c enumC68178c = C5079d.m24005g(this.f27578h) ? EnumC68178c.f272730g : EnumC68178c.f272727d;
            interfaceC3048a.mo12271u(1937858784);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f27576f) | interfaceC3048a.mo12203Q(this.f27574d) | interfaceC3048a.mo12283y(this.f27575e) | interfaceC3048a.mo12268t(this.f27577g);
            final InterfaceC74590v interfaceC74590v = this.f27576f;
            final String str = this.f27579i;
            final List<T> list2 = this.f27574d;
            final int i16 = this.f27575e;
            final Function1<s73, Unit> function1 = this.f27577g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: aq2.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5079d.b.m24022k(interfaceC74590v, str, list2, i16, function1);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O2 = function0;
            }
            interfaceC3048a.mo12262r();
            C18436j.m46020j(true, modifierM241495c, (Function0) objMo12199O2, null, enumC68178c, false, false, false, null, null, C76975c.m241308e(-2029874548, true, new a(this.f27575e, this.f27576f, this.f27574d, this.f27580j, this.f27581k, this.f27579i), interfaceC3048a, 54), interfaceC3048a, 6, 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m24023h(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0066  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends kotlin.InterfaceC88161b> void m24002d(androidx.compose.p019ui.Modifier r22, final java.util.List<? extends T> r23, na3.AbstractC53901a r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super md0.s73, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aq2.C5079d.m24002d(androidx.compose.ui.Modifier, java.util.List, na3.a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m24003e(Modifier modifier, List list, AbstractC53901a abstractC53901a, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m24002d(modifier, list, abstractC53901a, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final <T extends InterfaceC88161b> void m24004f(final List<? extends T> list, final SnapshotStateList<Integer> snapshotStateList, final int i14, final Function1<? super s73, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(259363698);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(snapshotStateList) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(259363698, i16, -1, "com.eg.shareduicomponents.searchtools.forms.lob.condensedproductselector.ShowCardBasedCondensedProductSelectorSkeleton (CondensedProductSelector.kt:103)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            interfaceC3048aMo12172C.mo12271u(1105839389);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1105841053);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1105843043);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C0015k.m16a();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53426d3<Boolean> interfaceC53426d3M23a = C0019o.m23a((InterfaceC0016l) objMo12199O3, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1105848362);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function1() { // from class: aq2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5079d.m24006h((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C1811f.m6367g(!snapshotStateList.contains(Integer.valueOf(i14)), C77028m.m241498f(companion2, false, (Function1) objMo12199O4, 1, null), null, null, null, C76975c.m241308e(1165598794, true, new b(list, i14, tracking, function1, interfaceC53426d3M23a, "App.LS.CompactLOB.", interfaceC53434f12, interfaceC53434f1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 196608, 28);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aq2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5079d.m24007i(list, snapshotStateList, i14, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final boolean m24005g(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final Unit m24006h(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241647l(semantics);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m24007i(List list, SnapshotStateList snapshotStateList, int i14, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m24004f(list, snapshotStateList, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final int m24008j(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: k */
    public static final void m24009k(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: l */
    public static final int m24010l(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: m */
    public static final void m24011m(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }
}
