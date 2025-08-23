package com.expedia.cars.components.carDetails;

import android.content.res.Configuration;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.C13193R;
import com.expedia.cars.jacoco.NoTestCoverageGenerated;
import com.expedia.cars.utils.CISLoadingScreenTestingTags;
import com.expedia.cars.utils.CarsTestingTags;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;
import p607t1.C71330i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68178c;

/* compiled from: CISLoadingScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\t\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u0017\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0002\"\u0014\u0010\n\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000b\"\u0014\u0010\f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000b\"\u0014\u0010\r\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m122960d2 = {"", "CISLoadingScreen", "(Landroidx/compose/runtime/a;I)V", "VehicleInfoSkeletonCard", "BasicSkeletonCard", "", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "EmptyCard", "(FLandroidx/compose/runtime/a;I)V", "LoadingScreenPreview", "VehicleInfoCardAspectRatio", "F", "SmallLoadingCardAspectRatio", "LargeLoadingCardAspectRatio", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CISLoadingScreenKt {
    public static final float LargeLoadingCardAspectRatio = 2.5f;
    public static final float SmallLoadingCardAspectRatio = 4.0f;
    public static final float VehicleInfoCardAspectRatio = 1.5f;

    public static final void BasicSkeletonCard(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1958602194);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1958602194, i14, -1, "com.expedia.cars.components.carDetails.BasicSkeletonCard (CISLoadingScreen.kt:104)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, ComposableSingletons$CISLoadingScreenKt.INSTANCE.m279959getLambda2$cars_release(), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C2012h.m7455b(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, CISLoadingScreenTestingTags.BASIC_SKELETON_LOADING_CARD), 0.0f, 1, null), 2.5f, false, 2, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i | 48, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.carDetails.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISLoadingScreenKt.BasicSkeletonCard$lambda$7(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit BasicSkeletonCard$lambda$7(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        BasicSkeletonCard(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void CISLoadingScreen(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(323393402);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(323393402, i14, -1, "com.expedia.cars.components.carDetails.CISLoadingScreen (CISLoadingScreen.kt:40)");
            }
            interfaceC3048aMo12172C.mo12271u(1767825064);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final String strM223057b = C71330i.m223057b(C13193R.string.car_accessibility_cont_desc_cis_loading, interfaceC3048aMo12172C, 0);
            Modifier modifierM13102a = C3144z.m13102a(FocusableKt.m6657c(Modifier.INSTANCE, true, null, 2, null), c3143y);
            interfaceC3048aMo12172C.mo12271u(1767833355);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM223057b);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: com.expedia.cars.components.carDetails.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CISLoadingScreenKt.CISLoadingScreen$lambda$2$lambda$1(strM223057b, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM13102a, false, (Function1) objMo12199O2, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(C1998d1.m7348k(modifierM241498f, c18518c.m48120B5(interfaceC3048aMo12172C, i15)), CarsTestingTags.loadingComponent), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i15)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            VehicleInfoSkeletonCard(interfaceC3048aMo12172C, 0);
            BasicSkeletonCard(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1556040629);
            for (int i16 = 0; i16 < 4; i16++) {
                EmptyCard(i16 % 2 == 0 ? 4.0f : 2.5f, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1767849624);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new CISLoadingScreenKt$CISLoadingScreen$3$1(c3143y, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.carDetails.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISLoadingScreenKt.CISLoadingScreen$lambda$5(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISLoadingScreen$lambda$2$lambda$1(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CISLoadingScreen$lambda$5(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        CISLoadingScreen(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void EmptyCard(final float f14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1142903114);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1142903114, i15, -1, "com.expedia.cars.components.carDetails.EmptyCard (CISLoadingScreen.kt:132)");
            }
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(true, null, ComposableSingletons$CISLoadingScreenKt.INSTANCE.m279960getLambda3$cars_release(), 2, null), null, null, null, EnumC68178c.f272728e, false, false, 110, null), C2043r1.m7574i(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, CISLoadingScreenTestingTags.EMPTY_LOADING_CARD), 0.0f, 1, null), C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp / f14)), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.carDetails.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISLoadingScreenKt.EmptyCard$lambda$8(f14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyCard$lambda$8(float f14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        EmptyCard(f14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    public static final void LoadingScreenPreview(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(935464735);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(935464735, i14, -1, "com.expedia.cars.components.carDetails.LoadingScreenPreview (CISLoadingScreen.kt:163)");
            }
            Modifier modifierM6778d = C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46891G0(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            CISLoadingScreen(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.carDetails.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISLoadingScreenKt.LoadingScreenPreview$lambda$10(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LoadingScreenPreview$lambda$10(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        LoadingScreenPreview(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public static final void VehicleInfoSkeletonCard(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(53281146);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(53281146, i14, -1, "com.expedia.cars.components.carDetails.VehicleInfoSkeletonCard (CISLoadingScreen.kt:66)");
            }
            C18436j.m46020j(true, C2012h.m7455b(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, CISLoadingScreenTestingTags.VEHICLE_INFO_LOADING_CARD), 0.0f, 1, null), 1.5f, false, 2, null), null, null, null, false, false, false, null, null, ComposableSingletons$CISLoadingScreenKt.INSTANCE.m279958getLambda1$cars_release(), interfaceC3048aMo12172C, 54, 6, 1020);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.cars.components.carDetails.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CISLoadingScreenKt.VehicleInfoSkeletonCard$lambda$6(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VehicleInfoSkeletonCard$lambda$6(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        VehicleInfoSkeletonCard(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
