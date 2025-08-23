package c22;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import y12.AccessibilityNode;

/* compiled from: FastTrackAccessibilityHandler.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Ly12/a;", "accessibilityNode", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ly12/a;)Landroidx/compose/ui/Modifier;", "", "Lv1/i;", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Lv1/i;", "fast-track_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c22.c */
/* loaded from: classes19.dex */
public final class C7433c {
    @NotNull
    /* renamed from: c */
    public static final Modifier m31224c(@NotNull Modifier modifier, final AccessibilityNode accessibilityNode) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        if (accessibilityNode == null) {
            return modifier;
        }
        Boolean importantForAccessibility = accessibilityNode.getImportantForAccessibility();
        if (!(importantForAccessibility != null ? importantForAccessibility.booleanValue() : true)) {
            return C77028m.m241498f(modifier, false, new Function1() { // from class: c22.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C7433c.m31226e((InterfaceC77038w) obj);
                }
            }, 1, null);
        }
        Boolean mergeDescendants = accessibilityNode.getMergeDescendants();
        return C77028m.m241497e(modifier, mergeDescendants != null ? mergeDescendants.booleanValue() : false, new Function1() { // from class: c22.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C7433c.m31225d(accessibilityNode, (InterfaceC77038w) obj);
            }
        });
    }

    /* renamed from: d */
    public static final Unit m31225d(AccessibilityNode accessibilityNode, InterfaceC77038w semantics) {
        C77024i c77024iM31227f;
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String description = accessibilityNode.getDescription();
        if (description != null) {
            C77035t.m241632d0(semantics, description);
        }
        String role = accessibilityNode.getRole();
        if (role != null && (c77024iM31227f = m31227f(role)) != null) {
            C77035t.m241654o0(semantics, c77024iM31227f.getValue());
        }
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m31226e(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final C77024i m31227f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1377687758:
                if (lowerCase.equals("button")) {
                    return C77024i.m241438h(C77024i.INSTANCE.m241445a());
                }
                return null;
            case -889473228:
                if (lowerCase.equals("switch")) {
                    return C77024i.m241438h(C77024i.INSTANCE.m241450f());
                }
                return null;
            case -432061423:
                if (lowerCase.equals("dropdown")) {
                    return C77024i.m241438h(C77024i.INSTANCE.m241447c());
                }
                return null;
            case 114581:
                if (lowerCase.equals("tab")) {
                    return C77024i.m241438h(C77024i.INSTANCE.m241451g());
                }
                return null;
            case 100313435:
                if (lowerCase.equals(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG)) {
                    return C77024i.m241438h(C77024i.INSTANCE.m241448d());
                }
                return null;
            case 108270587:
                if (lowerCase.equals("radio")) {
                    return C77024i.m241438h(C77024i.INSTANCE.m241449e());
                }
                return null;
            case 1536891843:
                if (lowerCase.equals("checkbox")) {
                    return C77024i.m241438h(C77024i.INSTANCE.m241446b());
                }
                return null;
            default:
                return null;
        }
    }
}
