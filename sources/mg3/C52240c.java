package mg3;

import ah1.ChoreographyConfig;
import android.content.Context;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.action.EGActionHandler;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.data.sdui.SDUIEventType;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg3.InterfaceC29957b;
import java.util.List;
import kotlin.C59071y2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.bm2;
import org.jetbrains.annotations.NotNull;

/* compiled from: DestinationGalleryItem.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0001\rB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0015R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lmg3/c;", "Lgg3/b;", "Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "egActionHandler", "<init>", "(Lcom/expedia/bookings/androidcommon/action/EGActionHandler;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "", "uri", "Landroid/content/Context;", "context", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Landroid/content/Context;)V", "Lcom/expedia/bookings/androidcommon/action/EGActionHandler;", "Law3/i;", "", "getFlow", "()Law3/i;", CancelUrlParams.flow, "b", "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mg3.c */
/* loaded from: classes6.dex */
public final class C52240c implements InterfaceC29957b {

    /* renamed from: c */
    public static final int f209168c = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EGActionHandler egActionHandler;

    public C52240c(@NotNull EGActionHandler egActionHandler) {
        Intrinsics.checkNotNullParameter(egActionHandler, "egActionHandler");
        this.egActionHandler = egActionHandler;
    }

    /* renamed from: d */
    public static final Unit m164305d(C52240c c52240c, Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c52240c.m164307f("https://www.expedia.com/destination-category/" + it, context);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m164306e(C52240c c52240c, Context context, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c52240c.m164307f(it, context);
        return Unit.f159932a;
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(-739818024);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-739818024, i14, -1, "com.experiences.discover.item.discovergallery.DestinationGalleryItem.Composable (DestinationGalleryItem.kt:38)");
        }
        final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(bm2.f188621g);
        ChoreographyConfig choreographyConfig = new ChoreographyConfig(z14, false, null, null, 14, null);
        interfaceC3048a.mo12271u(1218786740);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(context);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: mg3.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C52240c.m164305d(this.f209163d, context, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1218793668);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(context);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function1() { // from class: mg3.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C52240c.m164306e(this.f209165d, context, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C59071y2.m184869b(null, presentM146518b, null, null, null, false, choreographyConfig, null, null, null, function1, (Function1) objMo12199O2, z14, interfaceC3048a, ChoreographyConfig.f4220e << 18, i14 & 896, 957);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    /* renamed from: f */
    public final void m164307f(String uri, Context context) {
        this.egActionHandler.handleAction(new DeepLinkAction(uri, new SDUIAnalytics("", "", (SDUIEventType) null, (String) null, (List) null, (SDUIClickstreamAnalytics) null, 60, (DefaultConstructorMarker) null)), context, null, null);
    }

    @Override // gg3.InterfaceC29957b
    @NotNull
    public InterfaceC5604i<Object> getFlow() {
        return C5608k.m25661L(Unit.f159932a);
    }
}
