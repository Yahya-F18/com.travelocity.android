package com.expedia.trips.template.block.catalog;

import a03.InterfaceC0087n;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.C3274k;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ax2.C5675a0;
import bx2.EnumC7191a;
import cc0.SharedUIAndroid_TripsPageToolbarQuery;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.data.template.TemplateComponent;
import com.expedia.bookings.sdui.dialog.TripsShareDialogViewModelImpl;
import com.expedia.cars.utils.CarsTestingTags;
import com.expedia.trips.common.navigation.TripsViewArgsExtensionsKt;
import com.expedia.trips.provider.TripsTemplateBlockInputProvider;
import com.expedia.trips.provider.TripsTemplateBlockInputProviderKt;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProvider;
import com.expedia.trips.provider.TripsTemplateErrorBoundaryProviderKt;
import com.expedia.trips.provider.TripsTemplateLoadingStateProvider;
import com.expedia.trips.provider.TripsTemplateLoadingStateProviderKt;
import com.expedia.trips.provider.TripsTemplateScrollStateProvider;
import com.expedia.trips.provider.TripsTemplateScrollStateProviderKt;
import com.expedia.trips.template.TripsScreen;
import com.expedia.trips.template.TripsScreenKt;
import com.expedia.trips.template.block.TripsTemplateBlock;
import com.expedia.trips.template.block.TripsTemplateBlockType;
import com.expedia.trips.template.block.TripsTemplateConfigExtensionsKt;
import com.expedia.trips.template.block.TripsTemplateContainerScope;
import com.expedia.trips.template.block.TripsTemplateContentKt;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ld3.C43635d;
import ld3.EnumC43634c;
import ma.AbstractC46506w0;
import md0.ContextInput;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import rz2.C66892f0;
import uz2.AbstractC76863d;
import uz2.EnumC76865f;
import vz2.AbstractC78634e;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wz2.EnumC81214a;

/* compiled from: TripPageHeaderToolbarBlock.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013J5\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010#J'\u0010)\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u000e\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0&H\u0017¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b+\u0010\u0011J \u0010.\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010-\u001a\u00020,H\u0096@¢\u0006\u0004\b.\u0010/R\u0014\u00101\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00104\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00108\u001a\u00020\u0016*\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b6\u00107¨\u0006:²\u0006\u000e\u00109\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/trips/template/block/catalog/TripPageHeaderToolbarBlock;", "Lcom/expedia/trips/template/block/TripsTemplateBlock;", "<init>", "()V", "Lbx2/a;", "toolbarMode", "", "mediumBreakpoint", "getInitialToolbarMod", "(Lbx2/a;Z)Lbx2/a;", "Lcom/expedia/bookings/data/template/TemplateComponent;", CarsTestingTags.CHECKBOX_COMPONENT, "initialMode", "", "PinnedToolbar", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lbx2/a;Landroidx/compose/runtime/a;I)V", "FloatingToolbar", "(Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", TripsShareDialogViewModelImpl.REFID_TOOLBAR, "(Lbx2/a;Lcom/expedia/bookings/data/template/TemplateComponent;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "context", "", "tripId", "tripItemId", "Lcom/expedia/trips/template/TripsScreen;", "screen", "Lcc0/b;", "getTripPageToolbarQuery", "(Lmd0/u40;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/trips/template/TripsScreen;Landroidx/compose/runtime/a;II)Lcc0/b;", "getToolbarMode", "(Lbx2/a;Landroidx/compose/runtime/a;I)Lbx2/a;", "mode", "elevationThresholdMet", "isFloatingThresholdMet", "(Lbx2/a;Z)Z", "canScrollBackward", "isPinnedThresholdMet", "Lcom/expedia/trips/template/block/TripsTemplateContainerScope;", "", "scope", "compose", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/trips/template/block/TripsTemplateContainerScope;Landroidx/compose/runtime/a;I)V", "prefetch", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "args", "fetchBlockData", "(Lcom/expedia/bookings/data/template/TemplateComponent;Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lwz2/a;", "cacheStrategy", "Lwz2/a;", "Luz2/f;", "fetchStrategy", "Luz2/f;", "getViewModelKey", "(Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;)Ljava/lang/String;", "viewModelKey", "forceRefresh", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class TripPageHeaderToolbarBlock extends TripsTemplateBlock {
    public static final int $stable = 0;

    @NotNull
    public static final TripPageHeaderToolbarBlock INSTANCE = new TripPageHeaderToolbarBlock();

    @NotNull
    private static final EnumC81214a cacheStrategy = EnumC81214a.f335356f;

    @NotNull
    private static final EnumC76865f fetchStrategy = EnumC76865f.f311916h;

    private TripPageHeaderToolbarBlock() {
        super(TripsTemplateBlockType.TRIPS_PAGE_HEADER_TOOLBAR_BLOCK.getType());
    }

    private final void FloatingToolbar(final TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(505433395);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(templateComponent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(505433395, i15, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock.FloatingToolbar (TripPageHeaderToolbarBlock.kt:95)");
            }
            int i16 = i15 << 3;
            Toolbar(EnumC7191a.f37431e, templateComponent, interfaceC3048aMo12172C, (i16 & 896) | (i16 & 112) | 6);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, getBlockId() + "_FloatingToolbar");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            List<TemplateComponent> children = templateComponent.getChildren();
            if (children == null) {
                children = C41063f.m123527n();
            }
            TripsTemplateContentKt.TripsTemplateBlockContent(children, (TripsTemplateContainerScope<? extends Object>) null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripPageHeaderToolbarBlock.FloatingToolbar$lambda$4(this.f55384d, templateComponent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit FloatingToolbar$lambda$4(TripPageHeaderToolbarBlock tripPageHeaderToolbarBlock, TemplateComponent templateComponent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripPageHeaderToolbarBlock.FloatingToolbar(templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void PinnedToolbar(final TemplateComponent templateComponent, final EnumC7191a enumC7191a, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(333789053);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(templateComponent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC7191a) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(333789053, i15, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock.PinnedToolbar (TripPageHeaderToolbarBlock.kt:83)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, getBlockId() + "_PinnedToolbar");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            INSTANCE.Toolbar(enumC7191a, templateComponent, interfaceC3048aMo12172C, ((i15 << 3) & 112) | ((i15 >> 3) & 14) | 384);
            List<TemplateComponent> children = templateComponent.getChildren();
            if (children == null) {
                children = C41063f.m123527n();
            }
            TripsTemplateContentKt.TripsTemplateBlockContent(children, (TripsTemplateContainerScope<? extends Object>) null, interfaceC3048aMo12172C, 0, 2);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.o1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TripPageHeaderToolbarBlock.PinnedToolbar$lambda$2(this.f55374d, templateComponent, enumC7191a, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PinnedToolbar$lambda$2(TripPageHeaderToolbarBlock tripPageHeaderToolbarBlock, TemplateComponent templateComponent, EnumC7191a enumC7191a, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripPageHeaderToolbarBlock.PinnedToolbar(templateComponent, enumC7191a, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void Toolbar(final EnumC7191a enumC7191a, final TemplateComponent templateComponent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object next;
        TripPageHeaderToolbarBlock tripPageHeaderToolbarBlock;
        InterfaceC3048a interfaceC3048a2;
        final TripPageHeaderToolbarBlock tripPageHeaderToolbarBlock2;
        TripPageHeaderToolbarBlock tripPageHeaderToolbarBlock3 = this;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(768430419);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(enumC7191a) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(templateComponent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripPageHeaderToolbarBlock3) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            tripPageHeaderToolbarBlock2 = tripPageHeaderToolbarBlock3;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(768430419, i15, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock.Toolbar (TripPageHeaderToolbarBlock.kt:105)");
            }
            Object obj = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            interfaceC3048aMo12172C.mo12271u(1725836851);
            Iterator<T> it = ((TripsTemplateBlockInputProvider) interfaceC3048aMo12172C.mo12231e(TripsTemplateBlockInputProviderKt.getLocalTripsTemplateBlockInputProvider())).getInputs().iterator();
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
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), false, false, tripPageHeaderToolbarBlock3.getViewModelKey(tripsViewArgs), interfaceC3048aMo12172C, AbstractC78634e.f322198a, 6);
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(interfaceC0087nM209701z.getState(), null, interfaceC3048aMo12172C, 0, 1);
            EnumC7191a toolbarMode = tripPageHeaderToolbarBlock3.getToolbarMode(enumC7191a, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 3) & 112));
            interfaceC3048aMo12172C.mo12271u(-1972867483);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC35841c interfaceC35841c = new InterfaceC35841c() { // from class: com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock$Toolbar$refreshDataAction$1
                @Override // iz2.InterfaceC35841c
                public void invoke() {
                    TripPageHeaderToolbarBlock.Toolbar$lambda$7(interfaceC53449i1, true);
                }

                @Override // iz2.InterfaceC35841c
                public void invoke(EnumC76865f fetchStrategy2) {
                    Intrinsics.checkNotNullParameter(fetchStrategy2, "fetchStrategy");
                    TripPageHeaderToolbarBlock.Toolbar$lambda$7(interfaceC53449i1, true);
                }
            };
            Modifier modifierM15206a = C3519q2.m15206a(C3274k.m13892a(Modifier.INSTANCE, 1.0f), tripPageHeaderToolbarBlock3.getBlockId() + "_" + toolbarMode);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            int i16 = i15;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.mo12169B()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1054834101);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(obj);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new TripPageHeaderToolbarBlock$Toolbar$1$1$1(obj);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C5675a0.m25894d(interfaceC53426d3M167615b, interfaceC35841c, toolbarMode, (Function1) ((KFunction) objMo12199O2), null, interfaceC3048aMo12172C, 0, 16);
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            interfaceC3048a3.mo12244l();
            if (Toolbar$lambda$6(interfaceC53449i1)) {
                TripPageHeaderToolbarBlock tripPageHeaderToolbarBlock4 = this;
                final SharedUIAndroid_TripsPageToolbarQuery tripPageToolbarQuery = tripPageHeaderToolbarBlock4.getTripPageToolbarQuery(null, TripsViewArgsExtensionsKt.getTripId(tripsViewArgs), null, TripsScreenKt.getScreen(tripsViewArgs), interfaceC3048a3, (57344 & (i16 << 6)) | 384, 1);
                interfaceC3048a3.mo12271u(-1972838305);
                boolean zMo12203Q2 = interfaceC3048a3.mo12203Q(interfaceC0087nM209701z) | interfaceC3048a3.mo12203Q(tripPageToolbarQuery);
                Object objMo12199O3 = interfaceC3048a3.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: com.expedia.trips.template.block.catalog.m1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return TripPageHeaderToolbarBlock.Toolbar$lambda$11$lambda$10(interfaceC0087nM209701z, tripPageToolbarQuery);
                        }
                    };
                    interfaceC3048a3.mo12187I(objMo12199O3);
                }
                interfaceC3048a3.mo12262r();
                C90423g0.m167429i((Function0) objMo12199O3, interfaceC3048a3, 0);
                Toolbar$lambda$7(interfaceC53449i1, false);
                tripPageHeaderToolbarBlock = tripPageHeaderToolbarBlock4;
            } else {
                tripPageHeaderToolbarBlock = this;
            }
            tripPageHeaderToolbarBlock2 = tripPageHeaderToolbarBlock;
            interfaceC3048a2 = interfaceC3048a3;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
                tripPageHeaderToolbarBlock2 = tripPageHeaderToolbarBlock;
                interfaceC3048a2 = interfaceC3048a3;
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.trips.template.block.catalog.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return TripPageHeaderToolbarBlock.Toolbar$lambda$12(this.f55365d, enumC7191a, templateComponent, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Toolbar$lambda$11$lambda$10(InterfaceC0087n interfaceC0087n, SharedUIAndroid_TripsPageToolbarQuery sharedUIAndroid_TripsPageToolbarQuery) {
        interfaceC0087n.mo241L2(sharedUIAndroid_TripsPageToolbarQuery, cacheStrategy, fetchStrategy, true);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Toolbar$lambda$12(TripPageHeaderToolbarBlock tripPageHeaderToolbarBlock, EnumC7191a enumC7191a, TemplateComponent templateComponent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        tripPageHeaderToolbarBlock.Toolbar(enumC7191a, templateComponent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private static final boolean Toolbar$lambda$6(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Toolbar$lambda$7(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    private final EnumC7191a getInitialToolbarMod(EnumC7191a toolbarMode, boolean mediumBreakpoint) {
        return (toolbarMode != EnumC7191a.f37431e || mediumBreakpoint) ? toolbarMode : EnumC7191a.f37430d;
    }

    private final EnumC7191a getToolbarMode(EnumC7191a enumC7191a, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1082668441);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1082668441, i14, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock.getToolbarMode (TripPageHeaderToolbarBlock.kt:166)");
        }
        TripsTemplateScrollStateProvider tripsTemplateScrollStateProvider = (TripsTemplateScrollStateProvider) interfaceC3048a.mo12231e(TripsTemplateScrollStateProviderKt.getLocalTripsTemplateScrollStateProvider());
        if (isFloatingThresholdMet(enumC7191a, tripsTemplateScrollStateProvider.isElevationThresholdMet().getValue().booleanValue()) || isPinnedThresholdMet(enumC7191a, tripsTemplateScrollStateProvider.getScrollState().getCanScrollBackward())) {
            enumC7191a = EnumC7191a.f37433g;
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC7191a;
    }

    private final SharedUIAndroid_TripsPageToolbarQuery getTripPageToolbarQuery(ContextInput contextInput, String str, String str2, TripsScreen tripsScreen, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-732918658);
        if ((i15 & 1) != 0) {
            contextInput = C66892f0.m209675E(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-732918658, i14, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock.getTripPageToolbarQuery (TripPageHeaderToolbarBlock.kt:156)");
        }
        interfaceC3048a.mo12271u(-1760373339);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            objMo12199O = new SharedUIAndroid_TripsPageToolbarQuery(contextInput, companion.m146519c(str), companion.m146519c(str2), TripsScreenKt.toGraphTripsScreen(tripsScreen));
            interfaceC3048a.mo12187I(objMo12199O);
        }
        SharedUIAndroid_TripsPageToolbarQuery sharedUIAndroid_TripsPageToolbarQuery = (SharedUIAndroid_TripsPageToolbarQuery) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return sharedUIAndroid_TripsPageToolbarQuery;
    }

    private final String getViewModelKey(TripsViewArgs tripsViewArgs) {
        String str;
        String blockId = getBlockId();
        String tripId = TripsViewArgsExtensionsKt.getTripId(tripsViewArgs);
        if (tripId != null) {
            str = "_" + tripId;
        } else {
            str = null;
        }
        return blockId + "_" + str;
    }

    private final boolean isFloatingThresholdMet(EnumC7191a mode, boolean elevationThresholdMet) {
        return mode == EnumC7191a.f37431e && elevationThresholdMet;
    }

    private final boolean isPinnedThresholdMet(EnumC7191a mode, boolean canScrollBackward) {
        return mode != EnumC7191a.f37431e && canScrollBackward;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void compose(@NotNull TemplateComponent component, @NotNull TripsTemplateContainerScope<? extends Object> scope, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(scope, "scope");
        interfaceC3048a.mo12271u(-1702316609);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1702316609, i14, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock.compose (TripPageHeaderToolbarBlock.kt:62)");
        }
        EnumC7191a initialToolbarMod = getInitialToolbarMod(TripsTemplateConfigExtensionsKt.getToolbarMode(component.getConfig()), C43635d.m137068a(interfaceC3048a, 0).ordinal() <= EnumC43634c.f174740f.ordinal());
        if (initialToolbarMod == EnumC7191a.f37431e) {
            interfaceC3048a.mo12271u(769036118);
            FloatingToolbar(component, interfaceC3048a, (i14 & 14) | ((i14 >> 3) & 112));
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(769092011);
            PinnedToolbar(component, initialToolbarMod, interfaceC3048a, i14 & 910);
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public Object fetchBlockData(@NotNull TemplateComponent templateComponent, @NotNull TripsViewArgs tripsViewArgs, @NotNull Continuation<? super Unit> continuation) {
        C5675a0.m25900j(TripsViewArgsExtensionsKt.getTripId(tripsViewArgs), TripsViewArgsExtensionsKt.getTripItemId(tripsViewArgs), TripsScreenKt.toGraphTripsScreen(TripsScreenKt.getScreen(tripsViewArgs)), null, null, TripsTemplateConfigExtensionsKt.getBatching(templateComponent.getConfig()), 24, null);
        return Unit.f159932a;
    }

    @Override // com.expedia.trips.template.block.TripsTemplateBlock
    public void prefetch(@NotNull TemplateComponent component, InterfaceC3048a interfaceC3048a, int i14) {
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        interfaceC3048a.mo12271u(-939141743);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-939141743, i14, -1, "com.expedia.trips.template.block.catalog.TripPageHeaderToolbarBlock.prefetch (TripPageHeaderToolbarBlock.kt:188)");
        }
        super.prefetch(component, interfaceC3048a, i14 & WebSocketProtocol.PAYLOAD_SHORT);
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
        SharedUIAndroid_TripsPageToolbarQuery tripPageToolbarQuery = getTripPageToolbarQuery(null, TripsViewArgsExtensionsKt.getTripId(tripsViewArgs), null, TripsScreenKt.getScreen(tripsViewArgs), interfaceC3048a, ((i14 << 9) & 57344) | 384, 1);
        InterfaceC0087n interfaceC0087nM209701z = C66892f0.m209701z(TripsTemplateConfigExtensionsKt.getBatching(component.getConfig()), false, false, getViewModelKey(tripsViewArgs), interfaceC3048a, AbstractC78634e.f322198a, 6);
        ((TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider())).getLoadingStart().invoke(getViewModelKey(tripsViewArgs));
        Function3<Boolean, String, TemplateComponent, Unit> onError = ((TripsTemplateErrorBoundaryProvider) interfaceC3048a.mo12231e(TripsTemplateErrorBoundaryProviderKt.getLocalTripsTemplateErrorBoundaryProvider())).getOnError();
        TripsTemplateLoadingStateProvider tripsTemplateLoadingStateProvider = (TripsTemplateLoadingStateProvider) interfaceC3048a.mo12231e(TripsTemplateLoadingStateProviderKt.getLocalTripsTemplateLoadingStateProvider());
        Function2<String, TemplateComponent, Unit> onLoadingComplete = tripsTemplateLoadingStateProvider.getOnLoadingComplete();
        String refreshKey = tripsTemplateLoadingStateProvider.getRefreshKey();
        AbstractC76863d abstractC76863d = (AbstractC76863d) C77246a.m242495c(interfaceC0087nM209701z.getState(), null, null, null, interfaceC3048a, 0, 7).getValue();
        if (abstractC76863d instanceof AbstractC76863d.Error) {
            onError.invoke(Boolean.valueOf(TripsTemplateConfigExtensionsKt.getRequired(component.getConfig())), getViewModelKey(tripsViewArgs), component);
        } else if (abstractC76863d instanceof AbstractC76863d.Success) {
            onLoadingComplete.invoke(getViewModelKey(tripsViewArgs), component);
        }
        interfaceC3048a.mo12271u(-249391356);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC0087nM209701z) | interfaceC3048a.mo12203Q(tripPageToolbarQuery);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new TripPageHeaderToolbarBlock$prefetch$1$1(interfaceC0087nM209701z, tripPageToolbarQuery, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(refreshKey, (Function2) objMo12199O, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
