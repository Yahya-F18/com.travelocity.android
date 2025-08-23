package com.expedia.trips.template.block.catalog;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.offline.dagger.LegacyDependencyProvider;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.expedia.trips.provider.TripsBuildConfigProviderKt;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.template.TripsScreen;
import com.expedia.trips.template.TripsScreenKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.GraphQLPairInput;
import org.jetbrains.annotations.NotNull;
import uz2.EnumC76865f;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import wz2.EnumC81214a;
import xv1.C84032c;
import xv1.C84036g;

/* compiled from: VoiceOfTheCustomerBlock.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u000e\u0010\u0010\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000f0\u000eH\u0017¢\u0006\u0004\b\u0012\u0010\u0013J \u0010\u0016\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/VoiceOfTheCustomerBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "", "tripId", Constants.APP_VERSION_COOKIE, "pageName", "", "Lmd0/df1;", "additionalParams", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/List;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class VoiceOfTheCustomerBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final VoiceOfTheCustomerBlock INSTANCE = new VoiceOfTheCustomerBlock();

    private VoiceOfTheCustomerBlock() {
        super(TripsTemplateBlockType.VOICE_OF_THE_CUSTOMER.getType());
    }

    private final List<GraphQLPairInput> additionalParams(String tripId, String appVersion, String pageName) {
        return C41063f.m123532s(tripId != null ? new GraphQLPairInput("trip_id", tripId) : null, new GraphQLPairInput("appversion", appVersion), new GraphQLPairInput("pagename", pageName));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit compose$lambda$2$lambda$1$lambda$0(InterfaceC80867b interfaceC80867b, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        interfaceC80867b.navigate(new InterfaceC80868c.e(url, true, false, false, false, 28, null));
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(426385835);
        if (C3049b.m12463J()) {
            C3049b.m12472S(426385835, i14, -1, "com.expedia.trips.template.block.catalog.VoiceOfTheCustomerBlock.compose (VoiceOfTheCustomerBlock.kt:42)");
        }
        final InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048a.mo12231e(C80871f.m255875f());
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (next instanceof TripsViewArgs) {
                    break;
                }
            }
        }
        if (!(next instanceof TripsViewArgs)) {
            next = null;
        }
        TripsViewArgs tripsViewArgs = (TripsViewArgs) next;
        if (tripsViewArgs == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsViewArgs.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        interfaceC3048a.mo12271u(1725836851);
        Iterator<T> it4 = ((TripsTemplateBlockInputProvider) interfaceC3048a.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
        while (true) {
            if (!it4.hasNext()) {
                next2 = null;
                break;
            } else {
                next2 = it4.next();
                if (next2 instanceof TripsScreen) {
                    break;
                }
            }
        }
        TripsScreen tripsScreen = (TripsScreen) (next2 instanceof TripsScreen ? next2 : null);
        if (tripsScreen == null) {
            throw new IllegalArgumentException(("No input of type " + Reflection.m123839c(TripsScreen.class) + " found.").toString());
        }
        interfaceC3048a.mo12262r();
        String versionName = ((BuildConfigProvider) interfaceC3048a.mo12231e(TripsBuildConfigProviderKt.getLocalTripsBuildConfigProvider())).getVersionName();
        Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsVoiceOfTheCustomerTemplateBlock");
        InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
        int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
        InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
        Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        if (interfaceC3048a.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048a.mo12250n();
        if (interfaceC3048a.getInserting()) {
            interfaceC3048a.mo12213V(function0M14357a);
        } else {
            interfaceC3048a.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
        Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
        if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
            interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
            interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
        }
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
        C2044s c2044s = C2044s.f10280a;
        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.Present presentM146518b = companion2.m146518b(TripsTemplateConfigExtensionsKt.getSurveyContext(component.getConfig()));
        AbstractC46506w0 abstractC46506w0M146519c = companion2.m146519c(INSTANCE.additionalParams(tripId, versionName, VoiceOfTheCustomerBlockKt.getPageName(tripsScreen)));
        EnumC81214a enumC81214a = EnumC81214a.f335356f;
        EnumC76865f enumC76865f = EnumC76865f.f311916h;
        interfaceC3048a.mo12271u(1370497784);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC80867b);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.trips.template.block.catalog.k2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return VoiceOfTheCustomerBlock.compose$lambda$2$lambda$1$lambda$0(interfaceC80867b, (String) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C84032c.m264392b(null, presentM146518b, abstractC46506w0M146519c, enumC81214a, enumC76865f, null, false, null, null, null, (Function1) objMo12199O, interfaceC3048a, 27648, 0, 993);
        interfaceC3048a.mo12244l();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        C84036g.m264403i(TripsTemplateConfigExtensionsKt.getSurveyContext(templateComponent.getConfig()), additionalParams(TripsViewArgsExtensionsKt.getTripId(tripsViewArgs), LegacyDependencyProvider.INSTANCE.getBuildConfigProvider().getVersionName(), VoiceOfTheCustomerBlockKt.getPageName(TripsScreenKt.getScreen(tripsViewArgs))), null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 12, null);
        return Unit.f159932a;
    }
}
