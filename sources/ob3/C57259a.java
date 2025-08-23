package ob3;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.provider.Settings;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.ArrayList;
import jb3.C36376e;
import jr3.C37921a;
import kotlin.EGDSShadow;
import kotlin.FontWeight;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21062h;
import p396l2.InterfaceC42755d;
import p607t1.C71327f;

/* compiled from: ComposableExtensions.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\f\u001a\u00020\u000b2\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u0010\u001a\u00020\u000f*\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00160\u00150\u00142\b\b\u0001\u0010\u0012\u001a\u00020\u00002\b\b\u0001\u0010\u0013\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u000f\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"", "id", "Ll2/v;", "b", "(ILandroidx/compose/runtime/a;I)J", "Lc2/d0;", "d", "(ILandroidx/compose/runtime/a;I)Lc2/d0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroidx/compose/runtime/a;I)F", "Landroid/content/res/TypedArray;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;I)Landroid/content/res/TypedArray;", "Ltf3/g;", "Landroidx/compose/ui/graphics/d2;", "h", "(Ltf3/g;)Landroidx/compose/ui/graphics/d2;", "gradientColorsId", "gradientStopsId", "", "Lkotlin/Pair;", "Landroidx/compose/ui/graphics/Color;", "e", "(IILandroidx/compose/runtime/a;I)[Lkotlin/Pair;", "", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)Z", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "count", "", "g", "(IILandroidx/compose/runtime/a;I)Ljava/lang/String;", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ob3.a */
/* loaded from: classes7.dex */
public final class C57259a {
    @NotNull
    /* renamed from: a */
    public static final TypedArray m178520a(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(2031346519);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2031346519, i15, -1, "com.expediagroup.egds.components.core.internal.util.arrayResource (ComposableExtensions.kt:38)");
        }
        TypedArray typedArrayObtainTypedArray = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().obtainTypedArray(i14);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return typedArrayObtainTypedArray;
    }

    /* renamed from: b */
    public static final long m178521b(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(884824599);
        if (C3049b.m12463J()) {
            C3049b.m12472S(884824599, i15, -1, "com.expediagroup.egds.components.core.internal.util.dimenToSp (ComposableExtensions.kt:25)");
        }
        long jMo6754B = ((InterfaceC42755d) interfaceC3048a.mo12231e(C3448c1.m14926g())).mo6754B(C71327f.m223050a(i14, interfaceC3048a, i15 & 14));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return jMo6754B;
    }

    /* renamed from: c */
    public static final float m178522c(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1503813241);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1503813241, i15, -1, "com.expediagroup.egds.components.core.internal.util.floatResource (ComposableExtensions.kt:34)");
        }
        C36376e c36376e = C36376e.f139663a;
        Resources resources = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        float fM108769d = c36376e.m108769d(resources, i14);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM108769d;
    }

    @NotNull
    /* renamed from: d */
    public static final FontWeight m178523d(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        interfaceC3048a.mo12271u(-266034245);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-266034245, i15, -1, "com.expediagroup.egds.components.core.internal.util.fontWeight (ComposableExtensions.kt:30)");
        }
        FontWeight fontWeight = new FontWeight(C71327f.m223052c(i14, interfaceC3048a, i15 & 14));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fontWeight;
    }

    @NotNull
    /* renamed from: e */
    public static final Pair<Float, Color>[] m178524e(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1642374583);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1642374583, i16, -1, "com.expediagroup.egds.components.core.internal.util.gradientResourceToColorStopPairsArray (ComposableExtensions.kt:52)");
        }
        TypedArray typedArrayM178520a = m178520a(i14, interfaceC3048a, i16 & 14);
        TypedArray typedArrayM178520a2 = m178520a(i15, interfaceC3048a, (i16 >> 3) & 14);
        ArrayList arrayList = new ArrayList();
        int length = typedArrayM178520a.length();
        for (int i17 = 0; i17 < length; i17++) {
            arrayList.add(TuplesKt.m122991a(Float.valueOf(typedArrayM178520a2.getFloat(i17, 0.0f)), Color.m13116j(ColorKt.Color(typedArrayM178520a.getColor(i17, 0)))));
        }
        typedArrayM178520a.recycle();
        typedArrayM178520a2.recycle();
        Pair<Float, Color>[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairArr;
    }

    /* renamed from: f */
    public static final boolean m178525f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(200866512);
        if (C3049b.m12463J()) {
            C3049b.m12472S(200866512, i14, -1, "com.expediagroup.egds.components.core.internal.util.isAnimationDisabled (ComposableExtensions.kt:72)");
        }
        ContentResolver contentResolver = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getContentResolver();
        boolean z14 = false;
        try {
            if (Settings.Global.getFloat(contentResolver, "animator_duration_scale") == 0.0f && Settings.Global.getFloat(contentResolver, "transition_animation_scale") == 0.0f) {
                if (Settings.Global.getFloat(contentResolver, "window_animation_scale") == 0.0f) {
                    z14 = true;
                }
            }
        } catch (Settings.SettingNotFoundException unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    @NotNull
    /* renamed from: g */
    public static final String m178526g(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(4057345);
        if (C3049b.m12463J()) {
            C3049b.m12472S(4057345, i16, -1, "com.expediagroup.egds.components.core.internal.util.listItemContentDescription (ComposableExtensions.kt:90)");
        }
        String string = C37921a.m113651c((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), C18376R.string.list_item_content_description_TEMPLATE).m113661k(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, i14).m113661k("count", i15).m113657b().toString();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return string;
    }

    @NotNull
    /* renamed from: h */
    public static final Shadow m178527h(@NotNull EGDSShadow eGDSShadow) {
        Intrinsics.checkNotNullParameter(eGDSShadow, "<this>");
        return new Shadow(eGDSShadow.getColor(), C21062h.m61909a(eGDSShadow.getX(), eGDSShadow.getY()), eGDSShadow.getBlur(), null);
    }
}
