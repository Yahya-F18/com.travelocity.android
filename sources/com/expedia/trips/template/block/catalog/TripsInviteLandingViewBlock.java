package com.expedia.trips.template.block.catalog;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProvider;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import nu2.C56160a0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: TripsInviteLandingViewBlock.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006H\u0017¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0017¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u00020\u0015*\u00020\u00148BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripsInviteLandingViewBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Invite;", "", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs$Invite;)Ljava/lang/String;", "viewModelKey", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripsInviteLandingViewBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripsInviteLandingViewBlock INSTANCE = new TripsInviteLandingViewBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripsInviteLandingViewBlock() {
        super(TripsTemplateBlockType.TRIP_INVITE_LANDING_BLOCK.getType());
    }

    private final String getViewModelKey(TripsViewArgs.Invite invite) {
        return getBlockId() + "_" + invite.getInviteId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$1$lambda$0(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str, TemplateComponent templateComponent) {
        tripsTemplateLoadingStateProvider.getOnLoadingComplete().invoke(str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$3$lambda$2(TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider, String str) {
        tripsTemplateLoadingStateProvider.getLoadingStart().invoke(str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit prefetch$lambda$5$lambda$4(Function3 function3, TemplateComponent templateComponent, String str) {
        function3.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(templateComponent.getConfig())), str, templateComponent);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object] */
    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        ?? next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-320823831);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-320823831, i14, -1, "com.expedia.trips.template.block.catalog.TripsInviteLandingViewBlock.compose (TripsInviteLandingViewBlock.kt:29)");
        }
        interfaceC3048a.mo12271u(1725836851);
        Iterator it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.Invite) {
                    break;
                }
            }
        }
        TripsViewArgs.Invite invite = next instanceof TripsViewArgs.Invite ? next : null;
        if (invite != null) {
            interfaceC3048a.mo12262r();
            C56160a0.m175323x(Modifier.INSTANCE, getViewModelKey(invite), TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), interfaceC3048a, (AbstractC78634e.f322198a << 6) | 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return;
        }
        throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.Invite.class) + " found.").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [androidx.compose.runtime.a] */
    /* JADX WARN: Type inference failed for: r1v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull final TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        ?? next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-1349185221);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1349185221, i14, -1, "com.expedia.trips.template.block.catalog.TripsInviteLandingViewBlock.prefetch (TripsInviteLandingViewBlock.kt:39)");
        }
        super.prefetch(component, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
        interfaceC3048a.mo12271u(1725836851);
        Iterator it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs.Invite) {
                    break;
                }
            }
        }
        TripsViewArgs.Invite invite = next instanceof TripsViewArgs.Invite ? next : null;
        if (invite == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.Invite.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        final Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        final TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        final String viewModelKey = getViewModelKey(invite);
        String inviteId = invite.getInviteId();
        EnumC81214a enumC81214a = cacheStrategy;
        EnumC76865f enumC76865f = fetchStrategy;
        AbstractC78634e batching = TripsTemplateConfigExtensionsKt.getBatching(component.getConfig());
        interfaceC3048a.mo12271u(190679006);
        boolean zMo12268t = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12268t(viewModelKey) | interfaceC3048a.mo12203Q(component);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.trips.template.block.catalog.h2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripsInviteLandingViewBlock.prefetch$lambda$1$lambda$0(tripsTemplateLoadingStateProvider, viewModelKey, component);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function0 function0 = (Function0) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(190684590);
        boolean zMo12268t2 = interfaceC3048a.mo12268t(tripsTemplateLoadingStateProvider) | interfaceC3048a.mo12268t(viewModelKey);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.trips.template.block.catalog.i2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripsInviteLandingViewBlock.prefetch$lambda$3$lambda$2(tripsTemplateLoadingStateProvider, viewModelKey);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function0 function02 = (Function0) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(190681759);
        boolean zMo12268t3 = interfaceC3048a.mo12268t(onError) | interfaceC3048a.mo12203Q(component) | interfaceC3048a.mo12268t(viewModelKey);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.j2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TripsInviteLandingViewBlock.prefetch$lambda$5$lambda$4(onError, component, viewModelKey);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O3);
        }
        interfaceC3048a.mo12262r();
        C56160a0.m175318s(null, inviteId, viewModelKey, null, enumC81214a, enumC76865f, batching, function0, function02, (Function0) objMo12199O3, interfaceC3048a, AbstractC78634e.f322198a << 18, 9);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
