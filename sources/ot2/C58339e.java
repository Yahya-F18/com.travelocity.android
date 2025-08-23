package ot2;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw2.C5481b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.UUID;
import kotlin.C53447i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ot2.C58339e;
import p727x4.C81552c;

/* compiled from: ModifierExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "", Element.JSON_PROPERTY_KEY, "Lkotlin/Function0;", "", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/Modifier;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ot2.e */
/* loaded from: classes2.dex */
public final class C58339e {

    /* compiled from: ModifierExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ot2.e$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ String f232173d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f232174e;

        public a(String str, Function0<Unit> function0) {
            this.f232173d = str;
            this.f232174e = function0;
        }

        /* renamed from: h */
        public static final Unit m182578h(C5481b c5481b, int i14, Function0 function0, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            c5481b.m25243o3(i14, coordinates, function0);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final Modifier m182579g(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1979319288);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1979319288, i14, -1, "com.eg.shareduicomponents.trips.common.onInitialDisplay.<anonymous> (ModifierExtensions.kt:18)");
            }
            String str = this.f232173d;
            if (str == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return composed;
            }
            final int iM167445a = C53447i.m167445a(interfaceC3048a, 0) + str.hashCode();
            final C5481b c5481b = (C5481b) C81552c.m258241d(C5481b.class, null, null, null, null, interfaceC3048a, 0, 30);
            interfaceC3048a.mo12271u(2015478295);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c5481b) | interfaceC3048a.mo12283y(iM167445a) | interfaceC3048a.mo12268t(this.f232174e);
            final Function0<Unit> function0 = this.f232174e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ot2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58339e.a.m182578h(c5481b, iM167445a, function0, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM14150a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m182579g(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final Modifier m182575a(@NotNull Modifier modifier, String str, @NotNull Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        return C3093f.m12880c(modifier, null, new a(str, block), 1, null);
    }

    /* renamed from: b */
    public static /* synthetic */ Modifier m182576b(Modifier modifier, String str, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = UUID.randomUUID().toString();
        }
        return m182575a(modifier, str, function0);
    }
}
