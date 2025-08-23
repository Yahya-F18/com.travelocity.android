package com.expedia.android.maps.google;

import android.view.View;
import androidx.compose.foundation.ImageKt;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.common.DimenExtensionsKt;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import wp3.C80167f;
import wp3.C80225x1;
import wp3.C80231z1;

/* compiled from: GoogleMarker.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMarker;", "egMarker", "Lkotlin/Function1;", "", "onMarkerClick", "GoogleMarker", "(Lcom/expedia/android/maps/api/EGMarker;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GoogleMarkerKt {
    public static final void GoogleMarker(@NotNull final EGMarker egMarker, @NotNull final Function1<? super EGMarker, Unit> onMarkerClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(egMarker, "egMarker");
        Intrinsics.checkNotNullParameter(onMarkerClick, "onMarkerClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2058104405);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(egMarker) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onMarkerClick) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2058104405, i15, -1, "com.expedia.android.maps.google.GoogleMarker (GoogleMarker.kt:19)");
            }
            if (!EGGoogleMapExtensionsKt.hasHeightAndWidth((View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k()))) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.android.maps.google.h0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return GoogleMarkerKt.GoogleMarker$lambda$0(egMarker, onMarkerClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            interfaceC3048aMo12172C.mo12209T(-1465962635, egMarker.getContentDescription());
            if (egMarker instanceof EGMarker.BitmapMarker) {
                interfaceC3048aMo12172C.mo12197N(1799841849);
                Object[] objArr = {egMarker};
                EGMarker.BitmapMarker bitmapMarker = (EGMarker.BitmapMarker) egMarker;
                String contentDescription = bitmapMarker.getContentDescription();
                int i16 = i15;
                C80231z1 c80231z1 = new C80231z1(EGGoogleMapExtensionsKt.toLatLng(bitmapMarker.getLatLng()));
                long offset = EGGoogleMapExtensionsKt.toOffset(bitmapMarker.getAnchorPoint());
                float zIndex = bitmapMarker.getZIndex();
                interfaceC3048aMo12172C.mo12197N(-1465950469);
                boolean z14 = ((i16 & 14) == 4) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: com.expedia.android.maps.google.i0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(GoogleMarkerKt.GoogleMarker$lambda$2$lambda$1(onMarkerClick, egMarker, (Marker) obj));
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12221Z();
                C80225x1.m253474c(objArr, c80231z1, contentDescription, 0.0f, offset, false, false, 0L, 0.0f, null, null, null, false, zIndex, (Function1) objMo12199O, null, null, null, C76975c.m241305b(interfaceC3048aMo12172C, -1115196301, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.android.maps.google.GoogleMarkerKt.GoogleMarker.3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                        if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1115196301, i17, -1, "com.expedia.android.maps.google.GoogleMarker.<anonymous>.<anonymous> (GoogleMarker.kt:48)");
                        }
                        ImageKt.m6660b(((EGMarker.BitmapMarker) egMarker).getImageBitmap(), "", null, null, null, 0.0f, null, 0, interfaceC3048a2, 48, 252);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }), interfaceC3048aMo12172C, C80231z1.f331696f << 3, 100663296, 237544);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                int i17 = i15;
                if (egMarker instanceof EGMarker.BitmapObfuscateMarker) {
                    interfaceC3048aMo12172C.mo12197N(1800558879);
                    Object[] objArr2 = {egMarker};
                    EGMarker.BitmapObfuscateMarker bitmapObfuscateMarker = (EGMarker.BitmapObfuscateMarker) egMarker;
                    String contentDescription2 = bitmapObfuscateMarker.getContentDescription();
                    C80231z1 c80231z12 = new C80231z1(EGGoogleMapExtensionsKt.toLatLng(bitmapObfuscateMarker.getLatLng()));
                    long offset2 = EGGoogleMapExtensionsKt.toOffset(bitmapObfuscateMarker.getAnchorPoint());
                    float zIndex2 = bitmapObfuscateMarker.getZIndex();
                    interfaceC3048aMo12172C.mo12197N(-1465927781);
                    int i18 = i17 & 112;
                    int i19 = i17 & 14;
                    boolean z15 = (i18 == 32) | (i19 == 4);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.android.maps.google.j0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(GoogleMarkerKt.GoogleMarker$lambda$4$lambda$3(onMarkerClick, egMarker, (Marker) obj));
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12221Z();
                    C80225x1.m253474c(objArr2, c80231z12, contentDescription2, 0.0f, offset2, false, false, 0L, 0.0f, null, null, null, false, zIndex2, (Function1) objMo12199O2, null, null, null, C76975c.m241305b(interfaceC3048aMo12172C, 1084268906, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.android.maps.google.GoogleMarkerKt.GoogleMarker.5
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                            invoke(interfaceC3048a2, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a2, int i24) {
                            if ((i24 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                                interfaceC3048a2.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1084268906, i24, -1, "com.expedia.android.maps.google.GoogleMarker.<anonymous>.<anonymous> (GoogleMarker.kt:67)");
                            }
                            ImageKt.m6660b(((EGMarker.BitmapObfuscateMarker) egMarker).getImageBitmap(), "", null, null, null, 0.0f, null, 0, interfaceC3048a2, 48, 252);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }), interfaceC3048aMo12172C, C80231z1.f331696f << 3, 100663296, 237544);
                    LatLng latLng = EGGoogleMapExtensionsKt.toLatLng(bitmapObfuscateMarker.getLatLng());
                    double radius = bitmapObfuscateMarker.getRadius();
                    long jColor = ColorKt.Color(bitmapObfuscateMarker.getColor());
                    long jColor2 = ColorKt.Color(bitmapObfuscateMarker.getBorderColor());
                    float fM279848convertToPxD5KLDUw = DimenExtensionsKt.m279848convertToPxD5KLDUw(bitmapObfuscateMarker.getBorderWidth(), interfaceC42755d);
                    interfaceC3048aMo12172C.mo12197N(-1465907234);
                    boolean z16 = (i18 == 32) | (i19 == 4);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (z16 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: com.expedia.android.maps.google.k0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GoogleMarkerKt.GoogleMarker$lambda$6$lambda$5(onMarkerClick, egMarker, (Circle) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12221Z();
                    C80167f.m253322a(latLng, false, jColor, radius, jColor2, null, fM279848convertToPxD5KLDUw, null, false, 0.0f, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0, 0, 930);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12221Z();
                } else if (egMarker instanceof EGMarker.ObfuscateMarker) {
                    interfaceC3048aMo12172C.mo12197N(1801728354);
                    EGMarker.ObfuscateMarker obfuscateMarker = (EGMarker.ObfuscateMarker) egMarker;
                    LatLng latLng2 = EGGoogleMapExtensionsKt.toLatLng(obfuscateMarker.getLatLng());
                    double radius2 = obfuscateMarker.getRadius();
                    long jColor3 = ColorKt.Color(obfuscateMarker.getColor());
                    long jColor4 = ColorKt.Color(obfuscateMarker.getBorderColor());
                    float fM279848convertToPxD5KLDUw2 = DimenExtensionsKt.m279848convertToPxD5KLDUw(obfuscateMarker.getBorderWidth(), interfaceC42755d);
                    interfaceC3048aMo12172C.mo12197N(-1465889442);
                    boolean z17 = ((i17 & 112) == 32) | ((i17 & 14) == 4);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (z17 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O4 = new Function1() { // from class: com.expedia.android.maps.google.l0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GoogleMarkerKt.GoogleMarker$lambda$8$lambda$7(onMarkerClick, egMarker, (Circle) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12221Z();
                    C80167f.m253322a(latLng2, false, jColor3, radius2, jColor4, null, fM279848convertToPxD5KLDUw2, null, false, 0.0f, (Function1) objMo12199O4, interfaceC3048aMo12172C, 0, 0, 930);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12221Z();
                } else if (egMarker instanceof EGMarker.ComposableMarker) {
                    interfaceC3048aMo12172C.mo12197N(1802229965);
                    Object[] objArr3 = {egMarker};
                    EGMarker.ComposableMarker composableMarker = (EGMarker.ComposableMarker) egMarker;
                    String contentDescription3 = composableMarker.getContentDescription();
                    C80231z1 c80231z13 = new C80231z1(EGGoogleMapExtensionsKt.toLatLng(composableMarker.getLatLng()));
                    long offset3 = EGGoogleMapExtensionsKt.toOffset(composableMarker.getAnchorPoint().invoke(interfaceC3048aMo12172C, 0));
                    float zIndex3 = composableMarker.getZIndex();
                    Function2<InterfaceC3048a, Integer, Unit> mapPin = composableMarker.getMapPin();
                    interfaceC3048aMo12172C.mo12197N(-1465871525);
                    boolean z18 = ((i17 & 112) == 32) | ((i17 & 14) == 4);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (z18 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new Function1() { // from class: com.expedia.android.maps.google.m0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(GoogleMarkerKt.GoogleMarker$lambda$10$lambda$9(onMarkerClick, egMarker, (Marker) obj));
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12221Z();
                    C80225x1.m253474c(objArr3, c80231z13, contentDescription3, 0.0f, offset3, false, false, 0L, 0.0f, null, null, null, false, zIndex3, (Function1) objMo12199O5, null, null, null, mapPin, interfaceC3048aMo12172C, C80231z1.f331696f << 3, 0, 237544);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12221Z();
                } else {
                    if (!(egMarker instanceof EGMarker.ComposeObfuscateMarker)) {
                        interfaceC3048aMo12172C.mo12197N(-1465961308);
                        interfaceC3048aMo12172C.mo12221Z();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12197N(1802832915);
                    Object[] objArr4 = {egMarker};
                    EGMarker.ComposeObfuscateMarker composeObfuscateMarker = (EGMarker.ComposeObfuscateMarker) egMarker;
                    String contentDescription4 = composeObfuscateMarker.getContentDescription();
                    C80231z1 c80231z14 = new C80231z1(EGGoogleMapExtensionsKt.toLatLng(composeObfuscateMarker.getLatLng()));
                    long offset4 = EGGoogleMapExtensionsKt.toOffset(composeObfuscateMarker.getAnchorPoint().invoke(interfaceC3048aMo12172C, 0));
                    float zIndex4 = composeObfuscateMarker.getZIndex();
                    Function2<InterfaceC3048a, Integer, Unit> mapPin2 = composeObfuscateMarker.getMapPin();
                    interfaceC3048aMo12172C.mo12197N(-1465852517);
                    int i24 = i17 & 112;
                    int i25 = i17 & 14;
                    boolean z19 = (i24 == 32) | (i25 == 4);
                    Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                    if (z19 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O6 = new Function1() { // from class: com.expedia.android.maps.google.n0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Boolean.valueOf(GoogleMarkerKt.GoogleMarker$lambda$12$lambda$11(onMarkerClick, egMarker, (Marker) obj));
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                    }
                    interfaceC3048aMo12172C.mo12221Z();
                    C80225x1.m253474c(objArr4, c80231z14, contentDescription4, 0.0f, offset4, false, false, 0L, 0.0f, null, null, null, false, zIndex4, (Function1) objMo12199O6, null, null, null, mapPin2, interfaceC3048aMo12172C, C80231z1.f331696f << 3, 0, 237544);
                    LatLng latLng3 = EGGoogleMapExtensionsKt.toLatLng(composeObfuscateMarker.getLatLng());
                    double radius3 = composeObfuscateMarker.getRadius();
                    long jColor5 = ColorKt.Color(composeObfuscateMarker.getColor());
                    long jColor6 = ColorKt.Color(composeObfuscateMarker.getBorderColor());
                    float fM279848convertToPxD5KLDUw3 = DimenExtensionsKt.m279848convertToPxD5KLDUw(composeObfuscateMarker.getBorderWidth(), interfaceC42755d);
                    interfaceC3048aMo12172C.mo12197N(-1465837474);
                    boolean z24 = (i24 == 32) | (i25 == 4);
                    Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
                    if (z24 || objMo12199O7 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O7 = new Function1() { // from class: com.expedia.android.maps.google.o0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return GoogleMarkerKt.GoogleMarker$lambda$14$lambda$13(onMarkerClick, egMarker, (Circle) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O7);
                    }
                    interfaceC3048aMo12172C.mo12221Z();
                    C80167f.m253322a(latLng3, false, jColor5, radius3, jColor6, null, fM279848convertToPxD5KLDUw3, null, false, 0.0f, (Function1) objMo12199O7, interfaceC3048aMo12172C, 0, 0, 930);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12221Z();
                }
            }
            interfaceC3048aMo12172C.mo12219Y();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.android.maps.google.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GoogleMarkerKt.GoogleMarker$lambda$15(egMarker, onMarkerClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMarker$lambda$0(EGMarker eGMarker, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        GoogleMarker(eGMarker, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GoogleMarker$lambda$10$lambda$9(Function1 function1, EGMarker eGMarker, Marker it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GoogleMarker$lambda$12$lambda$11(Function1 function1, EGMarker eGMarker, Marker it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMarker$lambda$14$lambda$13(Function1 function1, EGMarker eGMarker, Circle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMarker$lambda$15(EGMarker eGMarker, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        GoogleMarker(eGMarker, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GoogleMarker$lambda$2$lambda$1(Function1 function1, EGMarker eGMarker, Marker it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GoogleMarker$lambda$4$lambda$3(Function1 function1, EGMarker eGMarker, Marker it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMarker$lambda$6$lambda$5(Function1 function1, EGMarker eGMarker, Circle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleMarker$lambda$8$lambda$7(Function1 function1, EGMarker eGMarker, Circle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return Unit.f159932a;
    }
}
