package ge2;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCheckbox_PropertyComparison.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001aO\u0010\n\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0019\b\u0002\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\b\u00072\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0002\b\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"", "g", "(Landroidx/compose/runtime/a;I)F", "Landroidx/compose/ui/Modifier;", "", "expression", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "ifTrue", "ifFalse", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ge2.w */
/* loaded from: classes19.dex */
public final class C29769w {
    @NotNull
    /* renamed from: c */
    public static final Modifier m88816c(@NotNull Modifier modifier, boolean z14, @NotNull Function1<? super Modifier, ? extends Modifier> ifTrue, @NotNull Function1<? super Modifier, ? extends Modifier> ifFalse) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(ifTrue, "ifTrue");
        Intrinsics.checkNotNullParameter(ifFalse, "ifFalse");
        if (z14) {
            return modifier.then(ifTrue.invoke(Modifier.INSTANCE));
        }
        if (z14) {
            throw new NoWhenBranchMatchedException();
        }
        return modifier.then(ifFalse.invoke(Modifier.INSTANCE));
    }

    /* renamed from: d */
    public static /* synthetic */ Modifier m88817d(Modifier modifier, boolean z14, Function1 function1, Function1 function12, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            function1 = new Function1() { // from class: ge2.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C29769w.m88818e((Modifier) obj2);
                }
            };
        }
        if ((i14 & 4) != 0) {
            function12 = new Function1() { // from class: ge2.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C29769w.m88819f((Modifier) obj2);
                }
            };
        }
        return m88816c(modifier, z14, function1, function12);
    }

    /* renamed from: e */
    public static final Modifier m88818e(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return modifier;
    }

    /* renamed from: f */
    public static final Modifier m88819f(Modifier modifier) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return modifier;
    }

    /* renamed from: g */
    public static final float m88820g(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-959922442);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-959922442, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.propertycompare.getSystemFontScale (EGDSCheckbox_PropertyComparison.kt:8)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }
}
