package com.expedia.android.maps.google;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AbstractComposeView;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.AbstractC3050c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGMarker;
import com.expedia.android.maps.common.DimenExtensionsKt;
import com.expedia.android.maps.extensions.api.EGMarkerExtensionsKt;
import com.google.android.gms.maps.model.Circle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import kotlin.C53447i;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p396l2.InterfaceC42755d;
import wp3.C80167f;
import wp3.C80225x1;
import wp3.C80231z1;

/* compiled from: GoogleAdvancedMarker.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/android/maps/api/EGMarker;", "egMarker", "Lkotlin/Function1;", "", "onMarkerClick", "GoogleAdvancedMarker", "(Lcom/expedia/android/maps/api/EGMarker;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GoogleAdvancedMarkerKt {
    public static final void GoogleAdvancedMarker(@NotNull final EGMarker egMarker, @NotNull final Function1<? super EGMarker, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        int i16;
        int i17;
        int i18;
        final Function1<? super EGMarker, Unit> onMarkerClick = function1;
        Intrinsics.checkNotNullParameter(egMarker, "egMarker");
        Intrinsics.checkNotNullParameter(onMarkerClick, "onMarkerClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1544350681);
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
                C3049b.m12472S(-1544350681, i15, -1, "com.expedia.android.maps.google.GoogleAdvancedMarker (GoogleAdvancedMarker.kt:28)");
            }
            if (!EGGoogleMapExtensionsKt.hasHeightAndWidth((View) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k()))) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.android.maps.google.j
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return GoogleAdvancedMarkerKt.GoogleAdvancedMarker$lambda$0(egMarker, onMarkerClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14824k());
            Intrinsics.m123813h(objMo12231e, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup = (ViewGroup) objMo12231e;
            AbstractC3050c abstractC3050cM167448d = C53447i.m167448d(interfaceC3048aMo12172C, 0);
            Context context = viewGroup.getContext();
            interfaceC3048aMo12172C.mo12197N(1573184677);
            int i19 = i15 & 14;
            boolean z15 = i19 == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Intrinsics.m123812g(context);
                objMo12199O = AdvancedMarkerComposeViewKt.toAdvancedMarkerComposeView(egMarker, context, viewGroup, abstractC3050cM167448d);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            AbstractComposeView abstractComposeView = (AbstractComposeView) objMo12199O;
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12209T(1573188808, abstractComposeView);
            if (abstractComposeView == null) {
                i16 = i15;
                i17 = 32;
                z14 = false;
                i18 = i19;
            } else {
                int i24 = i15;
                String contentDescription = egMarker.getContentDescription();
                C80231z1 c80231z1 = new C80231z1(EGGoogleMapExtensionsKt.toLatLng(egMarker.getLatLng()));
                Pair<Float, Float> pairAnchorPoint = EGMarkerExtensionsKt.anchorPoint(egMarker, interfaceC3048aMo12172C, i19);
                long offset = pairAnchorPoint != null ? EGGoogleMapExtensionsKt.toOffset(pairAnchorPoint) : C21062h.m61909a(0.0f, 0.0f);
                float zIndex = egMarker.getZIndex();
                interfaceC3048aMo12172C.mo12197N(572871759);
                boolean z16 = ((i24 & 112) == 32) | (i19 == 4);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: com.expedia.android.maps.google.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Boolean.valueOf(GoogleAdvancedMarkerKt.GoogleAdvancedMarker$lambda$4$lambda$3$lambda$2(onMarkerClick, egMarker, (Marker) obj));
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12221Z();
                z14 = false;
                i16 = i24;
                i17 = 32;
                i18 = i19;
                C80225x1.m253472a(c80231z1, contentDescription, 0.0f, offset, false, false, 0L, 0.0f, null, null, null, false, zIndex, (Function1) objMo12199O2, null, null, null, null, abstractComposeView, 1, interfaceC3048aMo12172C, C80231z1.f331696f, (AbstractComposeView.$stable << 24) | 805306368, 249844);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12219Y();
            interfaceC3048aMo12172C.mo12209T(1573217154, egMarker.getContentDescription());
            if (egMarker instanceof EGMarker.BitmapObfuscateMarker) {
                interfaceC3048aMo12172C.mo12197N(1525162944);
                EGMarker.BitmapObfuscateMarker bitmapObfuscateMarker = (EGMarker.BitmapObfuscateMarker) egMarker;
                LatLng latLng = EGGoogleMapExtensionsKt.toLatLng(bitmapObfuscateMarker.getLatLng());
                double radius = bitmapObfuscateMarker.getRadius();
                long jColor = ColorKt.Color(bitmapObfuscateMarker.getColor());
                long jColor2 = ColorKt.Color(bitmapObfuscateMarker.getBorderColor());
                float fM279848convertToPxD5KLDUw = DimenExtensionsKt.m279848convertToPxD5KLDUw(bitmapObfuscateMarker.getBorderWidth(), interfaceC42755d);
                interfaceC3048aMo12172C.mo12197N(1573230400);
                boolean z17 = ((i16 & 112) == i17 ? true : z14) | (i18 != 4 ? z14 : true);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    onMarkerClick = function1;
                    objMo12199O3 = new Function1() { // from class: com.expedia.android.maps.google.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GoogleAdvancedMarkerKt.GoogleAdvancedMarker$lambda$6$lambda$5(onMarkerClick, egMarker, (Circle) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                } else {
                    onMarkerClick = function1;
                }
                interfaceC3048aMo12172C.mo12221Z();
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C80167f.m253322a(latLng, false, jColor, radius, jColor2, null, fM279848convertToPxD5KLDUw, null, false, 0.0f, (Function1) objMo12199O3, interfaceC3048a2, 0, 0, 930);
                interfaceC3048aMo12172C = interfaceC3048a2;
                interfaceC3048aMo12172C.mo12221Z();
            } else if (egMarker instanceof EGMarker.ObfuscateMarker) {
                interfaceC3048aMo12172C.mo12197N(1525714496);
                EGMarker.ObfuscateMarker obfuscateMarker = (EGMarker.ObfuscateMarker) egMarker;
                LatLng latLng2 = EGGoogleMapExtensionsKt.toLatLng(obfuscateMarker.getLatLng());
                double radius2 = obfuscateMarker.getRadius();
                long jColor3 = ColorKt.Color(obfuscateMarker.getColor());
                long jColor4 = ColorKt.Color(obfuscateMarker.getBorderColor());
                float fM279848convertToPxD5KLDUw2 = DimenExtensionsKt.m279848convertToPxD5KLDUw(obfuscateMarker.getBorderWidth(), interfaceC42755d);
                interfaceC3048aMo12172C.mo12197N(1573248192);
                boolean z18 = ((i16 & 112) == i17 ? true : z14) | (i18 != 4 ? z14 : true);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z18 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: com.expedia.android.maps.google.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GoogleAdvancedMarkerKt.GoogleAdvancedMarker$lambda$8$lambda$7(function1, egMarker, (Circle) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12221Z();
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C80167f.m253322a(latLng2, false, jColor3, radius2, jColor4, null, fM279848convertToPxD5KLDUw2, null, false, 0.0f, (Function1) objMo12199O4, interfaceC3048a3, 0, 0, 930);
                interfaceC3048aMo12172C = interfaceC3048a3;
                interfaceC3048aMo12172C.mo12221Z();
                onMarkerClick = function1;
            } else if (egMarker instanceof EGMarker.ComposeObfuscateMarker) {
                interfaceC3048aMo12172C.mo12197N(1526219424);
                EGMarker.ComposeObfuscateMarker composeObfuscateMarker = (EGMarker.ComposeObfuscateMarker) egMarker;
                LatLng latLng3 = EGGoogleMapExtensionsKt.toLatLng(composeObfuscateMarker.getLatLng());
                double radius3 = composeObfuscateMarker.getRadius();
                long jColor5 = ColorKt.Color(composeObfuscateMarker.getColor());
                long jColor6 = ColorKt.Color(composeObfuscateMarker.getBorderColor());
                float fM279848convertToPxD5KLDUw3 = DimenExtensionsKt.m279848convertToPxD5KLDUw(composeObfuscateMarker.getBorderWidth(), interfaceC42755d);
                interfaceC3048aMo12172C.mo12197N(1573264480);
                boolean z19 = ((i16 & 112) == i17 ? true : z14) | (i18 != 4 ? z14 : true);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (z19 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: com.expedia.android.maps.google.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return GoogleAdvancedMarkerKt.GoogleAdvancedMarker$lambda$10$lambda$9(function1, egMarker, (Circle) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12221Z();
                InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                onMarkerClick = function1;
                C80167f.m253322a(latLng3, false, jColor5, radius3, jColor6, null, fM279848convertToPxD5KLDUw3, null, false, 0.0f, (Function1) objMo12199O5, interfaceC3048a4, 0, 0, 930);
                interfaceC3048aMo12172C = interfaceC3048a4;
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                onMarkerClick = function1;
                interfaceC3048aMo12172C.mo12197N(1573268381);
                interfaceC3048aMo12172C.mo12221Z();
            }
            interfaceC3048aMo12172C.mo12219Y();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: com.expedia.android.maps.google.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GoogleAdvancedMarkerKt.GoogleAdvancedMarker$lambda$11(egMarker, onMarkerClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleAdvancedMarker$lambda$0(EGMarker eGMarker, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        GoogleAdvancedMarker(eGMarker, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleAdvancedMarker$lambda$10$lambda$9(Function1 function1, EGMarker eGMarker, Circle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleAdvancedMarker$lambda$11(EGMarker eGMarker, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        GoogleAdvancedMarker(eGMarker, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean GoogleAdvancedMarker$lambda$4$lambda$3$lambda$2(Function1 function1, EGMarker eGMarker, Marker it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleAdvancedMarker$lambda$6$lambda$5(Function1 function1, EGMarker eGMarker, Circle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit GoogleAdvancedMarker$lambda$8$lambda$7(Function1 function1, EGMarker eGMarker, Circle it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(eGMarker);
        return Unit.f159932a;
    }
}
