package qr2;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26241c;
import p501p1.C59262e1;
import qr2.C62978d;

/* compiled from: MeSoRumUtils.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u001d\u0010\n\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u0006\u001a\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0006\u001a'\u0010\u0011\u001a\u00020\f*\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rH\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"", "isFromPackages", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "b", "(ZI)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "", "callback", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "sponsored-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qr2.d */
/* loaded from: classes2.dex */
public final class C62978d {

    /* compiled from: MeSoRumUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qr2.d$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC3348w, Unit> f251229d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super InterfaceC3348w, Unit> function1) {
            this.f251229d = function1;
        }

        /* renamed from: i */
        public static final Unit m196012i(C59262e1 c59262e1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            c59262e1.m185256b(coordinates);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m196013k(C59262e1 c59262e1, Function1 function1, InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            drawWithContent.mo77875z0();
            InterfaceC3348w interfaceC3348w = (InterfaceC3348w) c59262e1.m185255a();
            if (interfaceC3348w != null) {
                function1.invoke(interfaceC3348w);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m196014h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-213805268);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-213805268, i14, -1, "com.eg.shareduicomponents.sponsoredcontent.analytics.onDrawContent.<anonymous> (MeSoRumUtils.kt:69)");
            }
            interfaceC3048a.mo12271u(163879877);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C59262e1();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final C59262e1 c59262e1 = (C59262e1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(163882414);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c59262e1);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: qr2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62978d.a.m196012i(c59262e1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O2);
            interfaceC3048a.mo12271u(163885795);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c59262e1) | interfaceC3048a.mo12268t(this.f251229d);
            final Function1<InterfaceC3348w, Unit> function1 = this.f251229d;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qr2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C62978d.a.m196013k(c59262e1, function1, (InterfaceC26241c) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM12849d = C3082j.m12849d(modifierM14150a, (Function1) objMo12199O3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM12849d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m196014h(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m196004a(int i14) {
        return "cars_srp_brl_" + i14;
    }

    @NotNull
    /* renamed from: b */
    public static final String m196005b(boolean z14, int i14) {
        if (z14) {
            return "packages_hotel_srp_brl_" + i14;
        }
        return "hotels_srp_brl_" + i14;
    }

    @NotNull
    /* renamed from: c */
    public static final String m196006c(boolean z14, int i14) {
        if (z14) {
            return "packages_hotel_srp_deg_" + i14;
        }
        return "hotels_srp_deg_" + i14;
    }

    @NotNull
    /* renamed from: d */
    public static final String m196007d(boolean z14, int i14) {
        if (z14) {
            return "packages_hotel_srp_fbc_" + i14;
        }
        return "hotels_srp_fbc_" + i14;
    }

    @NotNull
    /* renamed from: e */
    public static final String m196008e(int i14) {
        return "carsushop_srp_brl_" + i14;
    }

    @NotNull
    /* renamed from: f */
    public static final Modifier m196009f(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC3348w, Unit> callback) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return C3093f.m12880c(modifier, null, new a(callback), 1, null);
    }
}
