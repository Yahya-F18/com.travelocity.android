package com.expedia.packages.psr.common.sharedUI.compose.map;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import bk2.AbstractC6678a;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGClusterClickedListener;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.android.maps.api.EGMapCenterChangeListener;
import com.expedia.android.maps.api.EGMapClickedListener;
import com.expedia.android.maps.api.EGMapFeatureClickedListener;
import com.expedia.android.maps.api.EGMapZoomChangeListener;
import com.expedia.android.maps.api.MapFeature;
import com.expedia.android.maps.api.configuration.EGMapConfiguration;
import com.expedia.android.maps.api.delegate.EGMapExternalActionsDelegate;
import com.expedia.android.maps.clustering.EGMapCluster;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import ke.EgdsBasicMap;
import kotlin.AbstractC21841u;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import rj2.C65633q;
import yq1.C85920f0;
import zj2.AbstractC87886a;

/* compiled from: PackagesMap.kt */
@Metadata(m122959d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001au\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a[\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u001a\u0010\u0015\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0018\u00010\u00130\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001aS\u0010\u001d\u001a\u00020\u00062\u001a\u0010\u001c\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b\u0018\u00010\u00130\u00122\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u008d\u0001\u0010)\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00192\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060 2\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00060\u00042\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u00042\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060 2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00060 2\u0016\b\u0002\u0010(\u001a\u0010\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00042\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010,\u001a\u00020+*\u00020\u0019H\u0002¢\u0006\u0004\b,\u0010-\u001a\u0013\u00100\u001a\u00020/*\u00020.H\u0002¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "mapState", "Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;", "configuration", "Lkotlin/Function1;", "Lzj2/a;", "", "cardInteraction", "", "markerClickedCallback", "Lbk2/a;", "mapInteraction", "Lcom/expedia/android/maps/api/MapFeature;", "markerPinClicked", "PackagesMap", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/constraintlayout/compose/g;", "packageCard", "Ln0/i1;", "Lkotlin/Pair;", "Ldh1/u$a;", "selectedPackageCard", "CardView", "(Landroidx/constraintlayout/compose/g;Ln0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lke/n0;", "Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;", "toDynamicMapData", "(Lke/n0;)Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;", "packageSearchCard", "MapPackageCard", "(Ln0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "mapData", "Lkotlin/Function0;", "zoomChangeListener", "Lcom/expedia/android/maps/api/EGLatLng;", "centerChangeListener", "mapFeatureClickListener", "clusterClickListener", "mapClickListener", "Lcom/expedia/android/maps/api/delegate/EGMapExternalActionsDelegate;", "externalActionProvider", "Map", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lcom/expedia/android/maps/api/configuration/EGMapConfiguration;Landroidx/compose/runtime/a;II)V", "Lyq1/a;", "toComposeMapData", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapData;)Lyq1/a;", "Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;", "Lyq1/g0;", "toComposeMapMarkers", "(Lcom/expedia/packages/psr/common/sharedUI/compose/map/DynamicMapMarkers;)Lyq1/g0;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class PackagesMapKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void CardView(final C3662g c3662g, final InterfaceC53449i1<Pair<AbstractC21841u.PackageSearchCard, Integer>> interfaceC53449i1, final Function1<? super Integer, Unit> function1, final Function1<? super AbstractC87886a, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1<Pair<AbstractC21841u.PackageSearchCard, Integer>> interfaceC53449i12;
        Function1<? super Integer, Unit> function13;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1480763811);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c3662g) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC53449i12 = interfaceC53449i1;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        if ((i14 & 384) == 0) {
            function13 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 256 : 128;
        } else {
            function13 = function1;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1480763811, i15, -1, "com.expedia.packages.psr.common.sharedUI.compose.map.CardView (PackagesMap.kt:119)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            final C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
            final Function0<Unit> function0M122968b = pairM15574j.m122968b();
            final int i16 = 6;
            final InterfaceC53449i1<Pair<AbstractC21841u.PackageSearchCard, Integer>> interfaceC53449i13 = interfaceC53449i12;
            final Function1<? super Integer, Unit> function14 = function13;
            C3297c0.m13978a(C77028m.m241498f(modifierM7571f, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt$CardView$$inlined$ConstraintLayout$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                    invoke2(interfaceC77038w);
                    return Unit.f159932a;
                }

                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull InterfaceC77038w semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    C3679o0.m15752a(semantics, c3673l0);
                }
            }, 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt$CardView$$inlined$ConstraintLayout$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                    if (((i17 & 11) ^ 2) == 0 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                    constraintLayoutScope.mo15579m();
                    ConstraintLayoutScope constraintLayoutScope2 = constraintLayoutScope;
                    interfaceC3048a2.mo12271u(1109562096);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C3662g c3662g2 = c3662g;
                    interfaceC3048a2.mo12271u(1559815339);
                    Object objMo12199O4 = interfaceC3048a2.mo12199O();
                    InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
                    if (objMo12199O4 == companion3.m12453a()) {
                        objMo12199O4 = new Function1<C3660f, Unit>() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt$CardView$1$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                                invoke2(c3660f);
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(C3660f constrainAs) {
                                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
                                InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O4);
                    }
                    interfaceC3048a2.mo12262r();
                    Modifier modifierM15580o = constraintLayoutScope2.m15580o(companion2, c3662g2, (Function1) objMo12199O4);
                    C18518c c18518c = C18518c.f60317a;
                    int i18 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(modifierM15580o, c18518c.m48112A5(interfaceC3048a2, i18), 0.0f, c18518c.m48112A5(interfaceC3048a2, i18), c18518c.m48136D5(interfaceC3048a2, i18), 2, null);
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7352o);
                    InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                    Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
                    if (interfaceC3048a2.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a2.mo12250n();
                    if (interfaceC3048a2.getInserting()) {
                        interfaceC3048a2.mo12213V(function0M14357a);
                    } else {
                        interfaceC3048a2.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    InterfaceC53449i1 interfaceC53449i14 = interfaceC53449i13;
                    Function1 function15 = function14;
                    interfaceC3048a2.mo12271u(26082339);
                    boolean zMo12268t = interfaceC3048a2.mo12268t(function12);
                    Object objMo12199O5 = interfaceC3048a2.mo12199O();
                    if (zMo12268t || objMo12199O5 == companion3.m12453a()) {
                        final Function1 function16 = function12;
                        objMo12199O5 = new Function1<AbstractC87886a, Unit>() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt$CardView$1$2$1$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(AbstractC87886a abstractC87886a) {
                                invoke2(abstractC87886a);
                                return Unit.f159932a;
                            }

                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2(AbstractC87886a it) {
                                Intrinsics.checkNotNullParameter(it, "it");
                                function16.invoke(it);
                            }
                        };
                        interfaceC3048a2.mo12187I(objMo12199O5);
                    }
                    interfaceC3048a2.mo12262r();
                    PackagesMapKt.MapPackageCard(interfaceC53449i14, function15, (Function1) objMo12199O5, interfaceC3048a2, 0);
                    interfaceC3048a2.mo12244l();
                    interfaceC3048a2.mo12262r();
                    if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                        function0M122968b.invoke();
                    }
                }
            }), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesMapKt.CardView$lambda$21(c3662g, interfaceC53449i1, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CardView$lambda$21(C3662g c3662g, InterfaceC53449i1 interfaceC53449i1, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CardView(c3662g, interfaceC53449i1, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Map(DynamicMapData dynamicMapData, final Function0<Unit> function0, final Function1<? super EGLatLng, Unit> function1, final Function1<? super MapFeature, Unit> function12, final Function0<Unit> function02, final Function0<Unit> function03, Function1<? super EGMapExternalActionsDelegate, Unit> function13, EGMapConfiguration eGMapConfiguration, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        DynamicMapData dynamicMapData2;
        int i16;
        Function1<? super EGMapExternalActionsDelegate, Unit> function14;
        EGMapConfiguration eGMapConfiguration2;
        InterfaceC3048a interfaceC3048a2;
        final EGMapConfiguration eGMapConfiguration3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-295162626);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
            dynamicMapData2 = dynamicMapData;
        } else if ((i14 & 6) == 0) {
            dynamicMapData2 = dynamicMapData;
            i16 = (interfaceC3048aMo12172C.mo12268t(dynamicMapData2) ? 4 : 2) | i14;
        } else {
            dynamicMapData2 = dynamicMapData;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 32) != 0) {
            i16 |= 196608;
        } else if ((i14 & 196608) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 131072 : 65536;
        }
        int i17 = i15 & 64;
        if (i17 != 0) {
            i16 |= 1572864;
            function14 = function13;
        } else {
            function14 = function13;
            if ((i14 & 1572864) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12203Q(function14) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
            }
        }
        int i18 = i15 & 128;
        if (i18 != 0) {
            i16 |= 12582912;
            eGMapConfiguration2 = eGMapConfiguration;
        } else {
            eGMapConfiguration2 = eGMapConfiguration;
            if ((i14 & 12582912) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(eGMapConfiguration2) ? 8388608 : 4194304;
            }
        }
        if ((i16 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            eGMapConfiguration3 = eGMapConfiguration2;
        } else {
            Function1<? super EGMapExternalActionsDelegate, Unit> function15 = i17 != 0 ? null : function14;
            EGMapConfiguration eGMapConfiguration4 = i18 != 0 ? null : eGMapConfiguration2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-295162626, i16, -1, "com.expedia.packages.psr.common.sharedUI.compose.map.Map (PackagesMap.kt:191)");
            }
            yq1.DynamicMapData composeMapData = toComposeMapData(dynamicMapData2);
            EGMapConfiguration eGMapConfiguration5 = eGMapConfiguration4 == null ? new EGMapConfiguration(0.0f, null, null, false, false, 0, 0, 0, 0, 0, 0, 0.0f, 0.0f, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 511, null) : eGMapConfiguration4;
            interfaceC3048aMo12172C.mo12271u(1275855931);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new EGMapZoomChangeListener() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.i
                    @Override // com.expedia.android.maps.api.EGMapZoomChangeListener
                    public final void onZoomChanged(float f14) {
                        function0.invoke();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            EGMapZoomChangeListener eGMapZoomChangeListener = (EGMapZoomChangeListener) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1275857904);
            boolean z15 = (i16 & 896) == 256;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new EGMapCenterChangeListener() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.j
                    @Override // com.expedia.android.maps.api.EGMapCenterChangeListener
                    public final void onCenterChanged(EGLatLng eGLatLng, Bounds bounds) {
                        PackagesMapKt.Map$lambda$30$lambda$29(function1, eGLatLng, bounds);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            EGMapCenterChangeListener eGMapCenterChangeListener = (EGMapCenterChangeListener) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1275860674);
            boolean z16 = (i16 & 7168) == 2048;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new EGMapFeatureClickedListener() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.k
                    @Override // com.expedia.android.maps.api.EGMapFeatureClickedListener
                    public final void onMapFeatureClick(MapFeature mapFeature) {
                        PackagesMapKt.Map$lambda$32$lambda$31(function12, mapFeature);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            EGMapFeatureClickedListener eGMapFeatureClickedListener = (EGMapFeatureClickedListener) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1275862909);
            boolean z17 = (57344 & i16) == 16384;
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O4 = new EGClusterClickedListener() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.l
                    @Override // com.expedia.android.maps.api.EGClusterClickedListener
                    public final void onClusterClick(EGMapCluster eGMapCluster) {
                        PackagesMapKt.Map$lambda$34$lambda$33(function02, eGMapCluster);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            EGClusterClickedListener eGClusterClickedListener = (EGClusterClickedListener) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1275864793);
            boolean z18 = (458752 & i16) == 131072;
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O5 = new EGMapClickedListener() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.m
                    @Override // com.expedia.android.maps.api.EGMapClickedListener
                    public final void onMapClick(EGLatLng eGLatLng) {
                        PackagesMapKt.Map$lambda$36$lambda$35(function03, eGLatLng);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            EGMapClickedListener eGMapClickedListener = (EGMapClickedListener) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            Function1<? super EGMapExternalActionsDelegate, Unit> function16 = function15;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C85920f0.m269832x(composeMapData, null, eGMapConfiguration5.copy(((-269189137) & 1) != 0 ? eGMapConfiguration5.defaultZoomLevel : 0.0f, ((-269189137) & 2) != 0 ? eGMapConfiguration5._mapProvider : null, ((-269189137) & 4) != 0 ? eGMapConfiguration5.defaultPushDataAction : null, ((-269189137) & 8) != 0 ? eGMapConfiguration5.centerCamera : false, ((-269189137) & 16) != 0 ? eGMapConfiguration5.animateCameraMoves : false, ((-269189137) & 32) != 0 ? eGMapConfiguration5.cameraAnimationDuration : 0, ((-269189137) & 64) != 0 ? eGMapConfiguration5.cameraPadding : 0, ((-269189137) & 128) != 0 ? eGMapConfiguration5._mapPaddingLeft : 0, ((-269189137) & 256) != 0 ? eGMapConfiguration5._mapPaddingTop : 0, ((-269189137) & 512) != 0 ? eGMapConfiguration5._mapPaddingRight : 0, ((-269189137) & 1024) != 0 ? eGMapConfiguration5._mapPaddingBottom : 0, ((-269189137) & 2048) != 0 ? eGMapConfiguration5._minZoomLevel : 0.0f, ((-269189137) & 4096) != 0 ? eGMapConfiguration5._maxZoomLevel : 0.0f, ((-269189137) & Segment.SIZE) != 0 ? eGMapConfiguration5.navigationWalkingLimit : 0, ((-269189137) & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? eGMapConfiguration5._externalConfigEndpoint : null, ((-269189137) & 32768) != 0 ? eGMapConfiguration5.markerFactory : null, ((-269189137) & 65536) != 0 ? eGMapConfiguration5.actionOnMapClick : null, ((-269189137) & 131072) != 0 ? eGMapConfiguration5.popupFactory : null, ((-269189137) & 262144) != 0 ? eGMapConfiguration5.pointOfInterestClickedListener : null, ((-269189137) & 524288) != 0 ? eGMapConfiguration5.mapFeatureClickedListener : eGMapFeatureClickedListener, ((-269189137) & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? eGMapConfiguration5.polygonClickedListener : null, ((-269189137) & 2097152) != 0 ? eGMapConfiguration5.mapClickListener : eGMapClickedListener, ((-269189137) & 4194304) != 0 ? eGMapConfiguration5.routeClickedListener : null, ((-269189137) & 8388608) != 0 ? eGMapConfiguration5.clusterClickedListener : eGClusterClickedListener, ((-269189137) & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 ? eGMapConfiguration5.popupClickedListener : null, ((-269189137) & 33554432) != 0 ? eGMapConfiguration5.cameraMoveStartedListener : null, ((-269189137) & 67108864) != 0 ? eGMapConfiguration5.cameraMoveListener : null, ((-269189137) & 134217728) != 0 ? eGMapConfiguration5.cameraMoveEndedListener : null, ((-269189137) & 268435456) != 0 ? eGMapConfiguration5.zoomChangeListener : eGMapZoomChangeListener, ((-269189137) & 536870912) != 0 ? eGMapConfiguration5.tiltChangeListener : null, ((-269189137) & 1073741824) != 0 ? eGMapConfiguration5.bearingChangeListener : null, ((-269189137) & Integer.MIN_VALUE) != 0 ? eGMapConfiguration5.centerChangeListener : eGMapCenterChangeListener, (407 & 1) != 0 ? eGMapConfiguration5.mapLifecycleEventListener : null, (407 & 2) != 0 ? eGMapConfiguration5.externalActionProvider : function15 != null ? new C16586x9971b8f5(function15) : null, (407 & 4) != 0 ? eGMapConfiguration5.mapLogger : null, (407 & 8) != 0 ? eGMapConfiguration5._placeFeatureConfiguration : null, (407 & 16) != 0 ? eGMapConfiguration5._propertyFeatureConfiguration : null, (407 & 32) != 0 ? eGMapConfiguration5._gesturesConfiguration : null, (407 & 64) != 0 ? eGMapConfiguration5._styleConfiguration : null, (407 & 128) != 0 ? eGMapConfiguration5._routesConfiguration : null, (407 & 256) != 0 ? eGMapConfiguration5._tileServerConfiguration : null), null, false, false, null, null, null, false, null, null, null, null, null, interfaceC3048a2, 0, 0, 32762);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function14 = function16;
            eGMapConfiguration3 = eGMapConfiguration4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final DynamicMapData dynamicMapData3 = dynamicMapData2;
            final Function1<? super EGMapExternalActionsDelegate, Unit> function17 = function14;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesMapKt.Map$lambda$37(dynamicMapData3, function0, function1, function12, function02, function03, function17, eGMapConfiguration3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Map$lambda$30$lambda$29(Function1 function1, EGLatLng latLng, Bounds bounds) {
        Intrinsics.checkNotNullParameter(latLng, "latLng");
        Intrinsics.checkNotNullParameter(bounds, "<unused var>");
        function1.invoke(latLng);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Map$lambda$32$lambda$31(Function1 function1, MapFeature it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Map$lambda$34$lambda$33(Function0 function0, EGMapCluster it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Map$lambda$36$lambda$35(Function0 function0, EGLatLng it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Map$lambda$37(DynamicMapData dynamicMapData, Function0 function0, Function1 function1, Function1 function12, Function0 function02, Function0 function03, Function1 function13, EGMapConfiguration eGMapConfiguration, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        Map(dynamicMapData, function0, function1, function12, function02, function03, function13, eGMapConfiguration, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MapPackageCard(final InterfaceC53449i1<Pair<AbstractC21841u.PackageSearchCard, Integer>> interfaceC53449i1, final Function1<? super Integer, Unit> function1, final Function1<? super AbstractC87886a, Unit> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(531111399);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(531111399, i15, -1, "com.expedia.packages.psr.common.sharedUI.compose.map.MapPackageCard (PackagesMap.kt:166)");
            }
            Pair<AbstractC21841u.PackageSearchCard, Integer> value = interfaceC53449i1.getValue();
            AbstractC21841u.PackageSearchCard packageSearchCardM122970e = value != null ? value.m122970e() : null;
            if (packageSearchCardM122970e == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                Modifier modifierM7561E = C2043r1.m7561E(Modifier.INSTANCE, null, false, 3, null);
                interfaceC3048aMo12172C.mo12271u(1455050655);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.p
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PackagesMapKt.MapPackageCard$lambda$25$lambda$23$lambda$22(function1, (InterfaceC3348w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM14150a = C3343t0.m14150a(modifierM7561E, (Function1) objMo12199O);
                interfaceC3048aMo12172C.mo12197N(-270267587);
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new C3673l0();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12221Z();
                final C3673l0 c3673l0 = (C3673l0) objMo12199O2;
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new ConstraintLayoutScope();
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12221Z();
                final ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
                interfaceC3048aMo12172C.mo12197N(-3687241);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12221Z();
                Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048aMo12172C, 4544);
                InterfaceC3321k0 interfaceC3321k0M122967a = pairM15574j.m122967a();
                final Function0<Unit> function0M122968b = pairM15574j.m122968b();
                final AbstractC21841u.PackageSearchCard packageSearchCard = packageSearchCardM122970e;
                final int i16 = 0;
                C3297c0.m13978a(C77028m.m241498f(modifierM14150a, false, new Function1<InterfaceC77038w, Unit>() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt$MapPackageCard$lambda$25$$inlined$ConstraintLayout$1
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                        invoke2(interfaceC77038w);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@NotNull InterfaceC77038w semantics) {
                        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                        C3679o0.m15752a(semantics, c3673l0);
                    }
                }, 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt$MapPackageCard$lambda$25$$inlined$ConstraintLayout$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                        invoke(interfaceC3048a3, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a3, int i17) {
                        if (((i17 & 11) ^ 2) == 0 && interfaceC3048a3.mo12229d()) {
                            interfaceC3048a3.mo12256p();
                            return;
                        }
                        int helpersHashCode = constraintLayoutScope.getHelpersHashCode();
                        constraintLayoutScope.mo15579m();
                        interfaceC3048a3.mo12271u(-1818277942);
                        C65633q.m205258r(null, packageSearchCard, function12, interfaceC3048a3, AbstractC21841u.PackageSearchCard.f75557o << 3, 1);
                        interfaceC3048a3.mo12262r();
                        if (constraintLayoutScope.getHelpersHashCode() != helpersHashCode) {
                            function0M122968b.invoke();
                        }
                    }
                }), interfaceC3321k0M122967a, interfaceC3048aMo12172C, 48, 0);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.packages.psr.common.sharedUI.compose.map.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackagesMapKt.MapPackageCard$lambda$26(interfaceC53449i1, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapPackageCard$lambda$25$lambda$23$lambda$22(Function1 function1, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(Integer.valueOf(C42769r.m134845f(it.mo14052b())));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MapPackageCard$lambda$26(InterfaceC53449i1 interfaceC53449i1, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        MapPackageCard(interfaceC53449i1, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0165  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void PackagesMap(@org.jetbrains.annotations.NotNull final com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData r21, com.expedia.android.maps.api.configuration.EGMapConfiguration r22, kotlin.jvm.functions.Function1<? super zj2.AbstractC87886a, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super bk2.AbstractC6678a, kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super com.expedia.android.maps.api.MapFeature, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapKt.PackagesMap(com.expedia.packages.psr.common.sharedUI.compose.map.PackagesMapData, com.expedia.android.maps.api.configuration.EGMapConfiguration, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PackagesMap$hideCard(InterfaceC53449i1<Pair<AbstractC21841u.PackageSearchCard, Integer>> interfaceC53449i1, Function1<? super AbstractC6678a, Unit> function1) {
        interfaceC53449i1.setValue(null);
        function1.invoke(AbstractC6678a.b.f35041a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesMap$lambda$1$lambda$0(AbstractC87886a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PackagesMap$lambda$16(PackagesMapData packagesMapData, EGMapConfiguration eGMapConfiguration, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        PackagesMap(packagesMapData, eGMapConfiguration, function1, function12, function13, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void PackagesMap$updateSelectedCard(PackagesMapData packagesMapData, InterfaceC53449i1<Pair<AbstractC21841u.PackageSearchCard, Integer>> interfaceC53449i1, MapFeature mapFeature) {
        Object next;
        Iterator<T> it = packagesMapData.getCards().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.m123810e(((AbstractC21841u.PackageSearchCard) next).getIdentifier(), mapFeature.getId())) {
                    break;
                }
            }
        }
        AbstractC21841u.PackageSearchCard packageSearchCard = (AbstractC21841u.PackageSearchCard) next;
        if (packageSearchCard != null) {
            interfaceC53449i1.setValue(new Pair<>(packageSearchCard, Integer.valueOf(packagesMapData.getCards().indexOf(packageSearchCard))));
        }
    }

    private static final yq1.DynamicMapData toComposeMapData(DynamicMapData dynamicMapData) {
        return new yq1.DynamicMapData(dynamicMapData.getBounds(), dynamicMapData.getCenter(), null, dynamicMapData.getInitialViewport(), dynamicMapData.getZoom(), toComposeMapMarkers(dynamicMapData.getMarkerList()), dynamicMapData.getConfig(), dynamicMapData.getLabel(), dynamicMapData.isMapStatic(), null, 516, null);
    }

    private static final yq1.DynamicMapMarkers toComposeMapMarkers(DynamicMapMarkers dynamicMapMarkers) {
        return new yq1.DynamicMapMarkers(dynamicMapMarkers.getMarkers());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DynamicMapData toDynamicMapData(EgdsBasicMap egdsBasicMap) {
        EgdsBasicMap.Bounds bounds = egdsBasicMap.getBounds();
        EgdsBasicMap.Center center = egdsBasicMap.getCenter();
        Integer zoom = egdsBasicMap.getZoom();
        EgdsBasicMap.Config config = egdsBasicMap.getConfig();
        String label = egdsBasicMap.getLabel();
        return new DynamicMapData(bounds, center, egdsBasicMap.getInitialViewport(), zoom, new DynamicMapMarkers(egdsBasicMap.m120770i()), config, label, false, 128, null);
    }
}
