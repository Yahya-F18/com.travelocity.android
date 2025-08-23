package vf2;

import ah1.ChoreographyConfig;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.lodging.C9324R;
import ge.EgdsHeading;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ProductIdentifierInput;
import md0.PropertySearchCriteriaInput;
import md0.um0;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import qq1.C62931l;
import uf2.AbstractC75595a;

/* compiled from: DateTravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a?\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lmd0/jx2;", "productIdentifierInput", "Landroidx/compose/ui/Modifier;", "modifier", "Lah1/d;", "choreographyConfig", "Lkotlin/Function1;", "Luf2/a;", "", "onAction", PhoneLaunchActivity.TAG, "(Lmd0/jx2;Landroidx/compose/ui/Modifier;Lah1/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "d", "(Lmd0/jx2;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vf2.j */
/* loaded from: classes19.dex */
public final class C77758j {

    /* compiled from: DateTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vf2.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductIdentifierInput f317254d;

        /* renamed from: e */
        public final /* synthetic */ Function1<AbstractC75595a, Unit> f317255e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ProductIdentifierInput productIdentifierInput, Function1<? super AbstractC75595a, Unit> function1) {
            this.f317254d = productIdentifierInput;
            this.f317255e = function1;
        }

        /* renamed from: a */
        public final void m243888a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(192552137, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.datetravelerselector.ui.DateTravelerSelector.<anonymous> (DateTravelerSelector.kt:30)");
            }
            C77758j.m243883d(this.f317254d, this.f317255e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m243888a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final void m243883d(@NotNull ProductIdentifierInput productIdentifierInput, @NotNull Function1<? super AbstractC75595a, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final ProductIdentifierInput productIdentifierInput2;
        final Function1<? super AbstractC75595a, Unit> function1;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(productIdentifierInput, "productIdentifierInput");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-484532215);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(productIdentifierInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            productIdentifierInput2 = productIdentifierInput;
            function1 = onAction;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-484532215, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.datetravelerselector.ui.DateSelectorHeading (DateTravelerSelector.kt:39)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C62931l.m195906b(C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), new EgdsHeading(C71330i.m223057b(C9324R.string.date_traveler_selector_select_a_room_heading, interfaceC3048aMo12172C, 0), um0.f202304k), null, null, 0, interfaceC3048aMo12172C, 0, 28);
            productIdentifierInput2 = productIdentifierInput;
            function1 = onAction;
            C77754f.m243871f(productIdentifierInput2, C2043r1.m7573h(companion, 0.0f, 1, null), function1, interfaceC3048aMo12172C, (i15 & 14) | 48 | ((i15 << 3) & 896), 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vf2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C77758j.m243884e(productIdentifierInput2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m243884e(ProductIdentifierInput productIdentifierInput, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m243883d(productIdentifierInput, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m243885f(@org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r23, androidx.compose.p019ui.Modifier r24, ah1.ChoreographyConfig r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super uf2.AbstractC75595a, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vf2.C77758j.m243885f(md0.jx2, androidx.compose.ui.Modifier, ah1.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m243886g(Function1 function1, PropertySearchCriteriaInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC75595a.TravelersChanged(it));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m243887h(ProductIdentifierInput productIdentifierInput, Modifier modifier, ChoreographyConfig choreographyConfig, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m243885f(productIdentifierInput, modifier, choreographyConfig, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
