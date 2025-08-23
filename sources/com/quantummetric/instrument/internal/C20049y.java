package com.quantummetric.instrument.internal;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.gestures.InterfaceC1928n0;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.pager.PagerScrollPosition;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.text.C2383g0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.node.LayoutNode;
import androidx.compose.p019ui.semantics.SemanticsModifier;
import androidx.compose.runtime.MutableState;
import com.expedia.cars.utils.CarConstants;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.quantummetric.instrument.QuantumMetricModifiersKt;
import com.quantummetric.instrument.internal.C20023g;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.InterfaceC53434f1;
import p659v1.AccessibilityAction;
import p659v1.C77037v;
import p760y0.InterfaceC84466u;

@SuppressLint({"UnsafeOptInUsageError"})
/* renamed from: com.quantummetric.instrument.internal.y */
/* loaded from: classes11.dex */
public final class C20049y {
    /* renamed from: a */
    private static Bitmap m57496a(LayoutNode layoutNode, Modifier modifier, Object obj, boolean z14) {
        Object objM56169b = C19905aa.m56169b(obj, "state$delegate");
        if (objM56169b != null) {
            Object value = objM56169b instanceof InterfaceC84466u ? ((InterfaceC84466u) objM56169b).getValue() : null;
            if (value != null) {
                if (z14 && value.getClass().getName().contains("Loading")) {
                    C19985cy.m56806a().m56837w().m57300a(layoutNode, C20023g.e.IMAGE_LOADING).m57310a("PAINTER_MODIFIER", modifier);
                    return null;
                }
                Object objM56169b2 = C19905aa.m56169b(C19905aa.m56169b(value, "result"), CarConstants.KEY_DRAWABLE);
                if (objM56169b2 instanceof BitmapDrawable) {
                    return ((BitmapDrawable) objM56169b2).getBitmap();
                }
            }
        }
        return null;
    }

    /* renamed from: b */
    private static Object m57506b(Object obj) {
        Object objM56169b = C19905aa.m56169b(obj, "$coercedProgress");
        return (objM56169b == null || (objM56169b instanceof Float)) ? objM56169b : C19905aa.m56169b(objM56169b, "$progress", "$progress");
    }

    /* renamed from: a */
    public static Bitmap m57497a(LayoutNode layoutNode, Modifier modifier, boolean z14) {
        Object objM57496a;
        Object objM56169b = C19905aa.m56169b(modifier, PlaceTypes.PAINTER);
        if (objM56169b != null) {
            String name = objM56169b.getClass().getName();
            if (name.contains("coil")) {
                objM57496a = m57496a(layoutNode, modifier, objM56169b, z14);
            } else {
                Object objM56169b2 = name.contains("vector") ? C19905aa.m56169b(modifier, PlaceTypes.PAINTER, "vector", "cacheDrawScope", "mCachedImage", "bitmap") : name.contains("BitmapPainter") ? C19905aa.m56169b(objM56169b, ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "bitmap") : null;
                if (objM56169b2 == null && z14) {
                    C19985cy.m56806a().m56837w().m57300a(layoutNode, C20023g.e.IMAGE_LOADING).m57310a("PAINTER_MODIFIER", modifier);
                }
                objM57496a = objM56169b2;
            }
        } else {
            objM57496a = null;
        }
        if (objM57496a instanceof Bitmap) {
            return (Bitmap) objM57496a;
        }
        return null;
    }

    /* renamed from: a */
    private static C2383g0 m57498a(Object obj) {
        Object objM241403a;
        Object obj2;
        try {
            int i14 = 0;
            if (obj instanceof AccessibilityAction) {
                try {
                    objM241403a = ((AccessibilityAction) obj).m241403a();
                } catch (Throwable unused) {
                    for (Field field : obj.getClass().getDeclaredFields()) {
                        Class<?> type = field.getType();
                        if (type != String.class && type != Integer.TYPE && type != Float.TYPE && type != Double.TYPE && type != Long.TYPE) {
                            field.setAccessible(true);
                            objM241403a = field.get(obj);
                            break;
                        }
                    }
                }
            } else {
                objM241403a = null;
            }
            if (objM241403a == null) {
                return null;
            }
            Field[] declaredFields = objM241403a.getClass().getDeclaredFields();
            int length = declaredFields.length;
            while (true) {
                if (i14 >= length) {
                    obj2 = null;
                    break;
                }
                Field field2 = declaredFields[i14];
                if (field2.getType().getName().contains("TextController")) {
                    field2.setAccessible(true);
                    obj2 = field2.get(objM241403a);
                    break;
                }
                i14++;
            }
            if (obj2 != null) {
                return (C2383g0) C19905aa.m56169b(obj2, "state", "textDelegate");
            }
            return null;
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: a */
    private static InterfaceC19912ah m57499a(Object obj, Field field) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        field.setAccessible(true);
        Object obj2 = field.get(obj);
        InterfaceC19912ah c19909ae = (!(obj2 instanceof MutableState) || (obj2 instanceof C19910af)) ? C20029j.m57344d(obj2) ? new C19909ae((InterfaceC53434f1) obj2) : null : new C19910af((MutableState) obj2);
        if (c19909ae != null) {
            field.set(obj, c19909ae);
        }
        return c19909ae;
    }

    @NonNull
    /* renamed from: a */
    private static List<Integer> m57500a(AbstractC3154b0 abstractC3154b0) {
        List list = (List) C19905aa.m56169b(abstractC3154b0, "colors");
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < list.size(); i14++) {
            Object objM56160a = C19905aa.m56160a(((Long) C19905aa.m56169b(list.get(i14), "value")).longValue());
            if (objM56160a instanceof Integer) {
                Integer num = (Integer) objM56160a;
                if (num.intValue() != 0) {
                    arrayList.add(num);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static void m57501a(LayoutNode layoutNode) {
        C19985cy.m56806a().m56837w();
        for (LayoutNode layoutNode2 : C20023g.m57275a(layoutNode)) {
            if (layoutNode2.getMeasurePolicy().toString().contains("CoreTextField")) {
                C19985cy.m56806a().m56839y().m56560a(layoutNode2.hashCode());
                return;
            }
            m57501a(layoutNode2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x01cc  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m57502a(com.quantummetric.instrument.internal.C19928ax r10, com.quantummetric.instrument.internal.C19937be r11, androidx.compose.p019ui.Modifier r12) throws java.lang.IllegalAccessException {
        /*
            Method dump skipped, instructions count: 1509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C20049y.m57502a(com.quantummetric.instrument.internal.ax, com.quantummetric.instrument.internal.be, androidx.compose.ui.Modifier):void");
    }

    /* renamed from: a */
    public static void m57503a(C19928ax c19928ax, C19949bq c19949bq, Modifier modifier) {
        Iterator<Map.Entry<? extends C77037v<?>, ? extends Object>> it = ((SemanticsModifier) modifier).getSemanticsConfiguration().iterator();
        while (it.hasNext()) {
            Map.Entry<? extends C77037v<?>, ? extends Object> next = it.next();
            String string = next.getKey().toString();
            if (string.contains("ContentDescription")) {
                c19949bq.f67042y = next.getValue().toString().replace("[", "").replace("]", "");
            } else if (string.contains("Role")) {
                c19949bq.f67043z = next.getValue().toString().replace("[", "").replace("]", "");
            } else if (string.contains("Password")) {
                m57501a(c19949bq.f67041x.get());
            } else if (string.contains("GetTextLayoutResult")) {
                if (c19928ax instanceof C19929ay) {
                    ((C19929ay) c19928ax).f66822F = m57498a(next.getValue());
                }
            } else if (string.contains("OnClick")) {
                c19949bq.f67032B = true;
            } else if (next.getKey().toString().contains("ScrollAxisRange") && (c19949bq instanceof C19948bp)) {
                C19948bp c19948bp = (C19948bp) c19949bq;
                if (!c19948bp.f67029v) {
                    c19948bp.f67029v = true;
                    Object objM56169b = C19905aa.m56169b(next.getValue(), "value", "$state");
                    if (objM56169b != null && !(objM56169b instanceof InterfaceC1928n0)) {
                        objM56169b = C19905aa.m56169b(objM56169b, "$state");
                    }
                    c19948bp.f67028u = !string.contains("Horizontal");
                    m57504a(objM56169b, c19948bp);
                }
            } else if (string.contains(QuantumMetricModifiersKt.KEY_QM_MASK)) {
                c19949bq.f66799b = true;
            } else if (string.contains(QuantumMetricModifiersKt.KEY_QM_ENCRYPT)) {
                c19949bq.f66801d = true;
            } else if (string.contains(QuantumMetricModifiersKt.KEY_QM_WHITELIST)) {
                c19949bq.f66802e = true;
            }
        }
    }

    /* renamed from: a */
    private static void m57504a(Object obj, C19948bp c19948bp) {
        try {
            C20023g.a aVar = new C20023g.a(c19948bp, c19948bp.f67041x.get().hashCode());
            if (obj instanceof LazyListState) {
                LazyListState lazyListState = (LazyListState) obj;
                try {
                    m57499a(lazyListState, lazyListState.getClass().getDeclaredField("layoutInfoState")).mo56192a(aVar);
                } catch (Throwable unused) {
                }
                Object objM56169b = C19905aa.m56169b(lazyListState, "scrollableState");
                if (objM56169b != null) {
                    Field declaredField = objM56169b.getClass().getDeclaredField("isScrollingState");
                    m57499a(objM56169b, declaredField).mo56192a(new C20023g.b(c19948bp));
                    return;
                }
                return;
            }
            if (obj instanceof ScrollState) {
                c19948bp.m56528b(C19905aa.m56169b(obj, "value$delegate"));
                m57499a(obj, obj.getClass().getDeclaredField("value$delegate")).mo56192a(aVar);
                return;
            }
            if (obj instanceof PagerState) {
                PagerState pagerState = (PagerState) obj;
                Object objM56168b = C19905aa.m56168b(pagerState, PagerState.class, "scrollPosition");
                if (objM56168b instanceof PagerScrollPosition) {
                    PagerScrollPosition pagerScrollPosition = (PagerScrollPosition) objM56168b;
                    try {
                        try {
                            m57499a(pagerScrollPosition, pagerScrollPosition.getClass().getDeclaredField("scrollOffset$delegate")).mo56192a(aVar);
                        } catch (Throwable unused2) {
                        }
                        aVar.f67832a = C20023g.c.PAGER;
                    } catch (Throwable unused3) {
                        c19948bp.f67030w = pagerState.getPageSize$foundation_release() + pagerState.getPageSpacing$foundation_release();
                        try {
                            m57499a(pagerScrollPosition, pagerScrollPosition.getClass().getDeclaredField("currentPage$delegate")).mo56192a(aVar);
                        } catch (Throwable unused4) {
                        }
                        aVar.f67832a = C20023g.c.PAGER_1_7;
                    }
                }
            }
        } catch (Throwable unused5) {
        }
    }

    /* renamed from: a */
    public static boolean m57505a(Modifier modifier) {
        Object objM57506b = m57506b(C19905aa.m56169b(modifier, "onDraw"));
        return (objM57506b instanceof Float) && ((Float) objM57506b).floatValue() >= 0.0f;
    }
}
