package ig3;

import ah1.ChoreographyConfig;
import ak1.C1245a;
import ak1.InterfaceC1248d;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg3.InterfaceC29957b;
import iz2.InterfaceC35841c;
import jy1.C38437c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.qo3;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import sg3.C68684c;
import sg3.InterfaceC68685d;
import up1.C76129a;

/* compiled from: TravelShopItem.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0016\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0015R\u0016\u0010\u0018\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lig3/c;", "Lgg3/b;", "Lsg3/d;", "Lsg3/c;", "refreshController", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lsg3/c;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "b", "()V", "Liz2/c;", "Liz2/c;", "refresher", "Z", "canShowLink", "Law3/i;", "", "getFlow", "()Law3/i;", CancelUrlParams.flow, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig3.c */
/* loaded from: classes6.dex */
public final class C34521c implements InterfaceC29957b, InterfaceC68685d {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public InterfaceC35841c refresher;

    /* renamed from: b, reason: from kotlin metadata */
    public boolean canShowLink;

    public C34521c(@NotNull C68684c refreshController, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(refreshController, "refreshController");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.refresher = C76129a.f308672a;
        refreshController.m214706a(this);
        this.canShowLink = tnLEvaluator.isVariant(TnLMVTValue.TRAVEL_SHOP_LINK, true);
    }

    /* renamed from: e */
    public static final Unit m102793e(InterfaceC1248d interfaceC1248d, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC1248d.mo3800a(HttpUrl.INSTANCE.get(it).encodedPath());
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m102794f(C34521c c34521c, InterfaceC35841c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c34521c.refresher = it;
        return Unit.f159932a;
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(-1573148172);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1573148172, i14, -1, "com.experiences.discover.item.collections.TravelShopItem.Composable (TravelShopItem.kt:45)");
        }
        final InterfaceC1248d<String> interfaceC1248dM3799a = C1245a.m3799a(interfaceC3048a, 0);
        AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(qo3.f198519g);
        boolean z15 = this.canShowLink;
        ChoreographyConfig choreographyConfig = new ChoreographyConfig(z14, false, null, null, 14, null);
        interfaceC3048a.mo12271u(1294033076);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC1248dM3799a);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: ig3.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C34521c.m102793e(interfaceC1248dM3799a, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1294036773);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: ig3.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C34521c.m102794f(this.f131363d, (InterfaceC35841c) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C38437c.m114983b(null, presentM146518b, null, null, null, false, choreographyConfig, null, null, null, modifier, function1, (Function1) objMo12199O2, Boolean.valueOf(z15), interfaceC3048a, ChoreographyConfig.f4220e << 18, i14 & 14, 957);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // sg3.InterfaceC68685d
    /* renamed from: b */
    public void mo102795b() {
        this.refresher.invoke();
    }

    @Override // gg3.InterfaceC29957b
    @NotNull
    public InterfaceC5604i<Object> getFlow() {
        return C5608k.m25661L(Unit.f159932a);
    }
}
