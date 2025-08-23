package pg3;

import ah1.ChoreographyConfig;
import android.content.Context;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import gg3.EnumC29958c;
import gg3.InterfaceC29957b;
import kotlin.C77054d0;
import kotlin.C77062g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.qc2;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoriesCarousel.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0017¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u001e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lpg3/c;", "Lgg3/b;", "Lpg3/f;", "displayController", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "intentFactory", "<init>", "(Lpg3/f;Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;Lcom/expedia/bookings/utils/intent/EGIntentFactory;)V", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "", "enableChoreography", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/layout/f1;ZLandroidx/compose/runtime/a;I)V", "Lpg3/f;", "b", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "Lgg3/c;", "d", "Lgg3/c;", "getId", "()Lgg3/c;", "id", "Law3/i;", "e", "Law3/i;", "getFlow", "()Law3/i;", CancelUrlParams.flow, "discover_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pg3.c */
/* loaded from: classes6.dex */
public final class C60039c implements InterfaceC29957b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C60042f displayController;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final INavUtilsWrapper navUtils;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EGIntentFactory intentFactory;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final EnumC29958c id;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5604i<Unit> flow;

    public C60039c(@NotNull C60042f displayController, @NotNull INavUtilsWrapper navUtils, @NotNull EGIntentFactory intentFactory) {
        Intrinsics.checkNotNullParameter(displayController, "displayController");
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        this.displayController = displayController;
        this.navUtils = navUtils;
        this.intentFactory = intentFactory;
        this.id = EnumC29958c.f111778k;
        this.flow = displayController.m187525d() ? C5608k.m25661L(Unit.f159932a) : C5608k.m25661L(null);
    }

    /* renamed from: d */
    public static final Unit m187518d(C60039c c60039c, Context context, String videoId, int i14) {
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        c60039c.navUtils.goToStoriesActivity(context, videoId, false, c60039c.intentFactory);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m187519e(C60039c c60039c, Context context, String link) {
        Intrinsics.checkNotNullParameter(link, "link");
        c60039c.navUtils.goToStoriesActivity(context, C77054d0.INSTANCE.m241744a(link), false, c60039c.intentFactory);
        return Unit.f159932a;
    }

    @Override // gg3.InterfaceC29957b
    /* renamed from: a */
    public void mo89374a(@NotNull Modifier modifier, @NotNull InterfaceC2006f1 paddingValues, boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
        interfaceC3048a.mo12271u(2058112822);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2058112822, i14, -1, "com.experiences.discover.item.stories.StoriesCarousel.Composable (StoriesCarousel.kt:37)");
        }
        if (this.displayController.m187525d()) {
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            AbstractC46506w0.Present presentM146518b = AbstractC46506w0.INSTANCE.m146518b(qc2.f198314g);
            ChoreographyConfig choreographyConfig = new ChoreographyConfig(z14, false, null, null, 14, null);
            interfaceC3048a.mo12271u(152320251);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(context);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function2() { // from class: pg3.a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return C60039c.m187518d(this.f238717d, context, (String) obj, ((Integer) obj2).intValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function2 function2 = (Function2) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(152329164);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this) | interfaceC3048a.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: pg3.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C60039c.m187519e(this.f238719d, context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C77062g.m241760b(null, presentM146518b, null, null, null, false, choreographyConfig, null, null, null, function2, (Function1) objMo12199O2, paddingValues, interfaceC3048a, ChoreographyConfig.f4220e << 18, (i14 << 3) & 896, 957);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // gg3.InterfaceC29957b
    @NotNull
    public InterfaceC5604i<Unit> getFlow() {
        return this.flow;
    }
}
