package kotlin;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import gb3.C29275d;
import kotlin.C53512x1;
import kotlin.C90426i0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarAttributes;
import nd3.EGDSToolBarNavigationItem;
import nd3.EGDSToolBarTitleItem;
import nd3.EnumC54971t;
import nd3.EnumC54975x;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import za3.C87006f;

/* compiled from: HelpCenterTripBookingDetailsLoadingCard.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a3\u0010\b\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\n\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lkotlin/Function0;", "Ln0/i1;", "", "showTripBookingDetails", "", "tripName", "timePeriod", "", "e", "(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)V", "help-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o72.i0, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C90426i0 {

    /* compiled from: HelpCenterTripBookingDetailsLoadingCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o72.i0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226173d;

        /* renamed from: e */
        public final /* synthetic */ String f226174e;

        /* renamed from: f */
        public final /* synthetic */ String f226175f;

        /* compiled from: HelpCenterTripBookingDetailsLoadingCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: o72.i0$a$a, reason: collision with other inner class name */
        public static final class C90024a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function0<InterfaceC53449i1<Boolean>> f226176d;

            /* renamed from: e */
            public final /* synthetic */ String f226177e;

            /* renamed from: f */
            public final /* synthetic */ String f226178f;

            /* JADX WARN: Multi-variable type inference failed */
            public C90024a(Function0<? extends InterfaceC53449i1<Boolean>> function0, String str, String str2) {
                this.f226176d = function0;
                this.f226177e = str;
                this.f226178f = str2;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* renamed from: h */
            public static final Unit m177921h(Function0 function0) {
                ((InterfaceC53449i1) function0.invoke()).setValue(Boolean.FALSE);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m177922g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1222702081, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsLoadingCard.<anonymous>.<anonymous> (HelpCenterTripBookingDetailsLoadingCard.kt:54)");
                }
                EnumC54975x enumC54975x = EnumC54975x.f217496e;
                EnumC54971t enumC54971t = EnumC54971t.f217475e;
                interfaceC3048a.mo12271u(1325707428);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f226176d);
                final Function0<InterfaceC53449i1<Boolean>> function0 = this.f226176d;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: o72.h0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C90426i0.a.C90024a.m177921h(function0);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C29275d.m87111b(new EGDSToolBarAttributes(enumC54975x, new EGDSToolBarNavigationItem(enumC54971t, null, false, null, (Function0) objMo12199O, 14, null), new EGDSToolBarTitleItem(this.f226177e, this.f226178f, null, 4, null), null, 8, null), C3519q2.m15206a(Modifier.INSTANCE, "Help Articles Toolbar"), null, interfaceC3048a, 48, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m177922g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function0<? extends InterfaceC53449i1<Boolean>> function0, String str, String str2) {
            this.f226173d = function0;
            this.f226174e = str;
            this.f226175f = str2;
        }

        /* renamed from: a */
        public final void m177919a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1471492804, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsLoadingCard.<anonymous> (HelpCenterTripBookingDetailsLoadingCard.kt:52)");
            }
            C2821u2.m11207a(null, null, C76975c.m241308e(1222702081, true, new C90024a(this.f226173d, this.f226174e, this.f226175f), interfaceC3048a, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C57054e.f226124a.m177862a(), interfaceC3048a, 384, 12582912, 131067);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m177919a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m177915c(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1982986748);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1982986748, i14, -1, "com.eg.shareduicomponents.helpcenter.tripview.BookingDetailsSkeletonCard (HelpCenterTripBookingDetailsLoadingCard.kt:89)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48152F5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            C18436j.m46020j(false, C3080h.m12843a(C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), C42759h.m134762p(c18518c.m48509y5(interfaceC3048aMo12172C, i15) * 4)), C2329e.m8720d(c18518c.m48112A5(interfaceC3048aMo12172C, i15))), null, EnumC68177b.f272713e, EnumC68178c.f272728e, false, false, false, null, null, C57054e.f226124a.m177866e(), interfaceC3048aMo12172C, 27654, 6, 996);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90426i0.m177916d(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m177916d(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177915c(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m177917e(@NotNull final Function0<? extends InterfaceC53449i1<Boolean>> showTripBookingDetails, @NotNull final String tripName, @NotNull final String timePeriod, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(showTripBookingDetails, "showTripBookingDetails");
        Intrinsics.checkNotNullParameter(tripName, "tripName");
        Intrinsics.checkNotNullParameter(timePeriod, "timePeriod");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-845001882);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(showTripBookingDetails) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripName) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(timePeriod) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-845001882, i15, -1, "com.eg.shareduicomponents.helpcenter.tripview.HelpCenterTripBookingDetailsLoadingCard (HelpCenterTripBookingDetailsLoadingCard.kt:46)");
            }
            C87006f.m273044b(null, null, null, new AbstractC7990d.c(false, C76975c.m241308e(-1471492804, true, new a(showTripBookingDetails, tripName, timePeriod), interfaceC3048aMo12172C, 54), 1, null), true, false, interfaceC3048aMo12172C, (AbstractC7990d.c.f41033d << 9) | 221184, 7);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o72.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90426i0.m177918f(showTripBookingDetails, tripName, timePeriod, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m177918f(Function0 function0, String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m177917e(function0, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
