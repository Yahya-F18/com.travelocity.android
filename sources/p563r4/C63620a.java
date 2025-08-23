package p563r4;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.view.C4095g1;
import androidx.view.ComponentActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C33744n;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tr3.C74083c;

/* compiled from: HiltNavBackStackEntry.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Landroid/content/Context;", "context", "Li7/n;", "navBackStackEntry", "Landroidx/lifecycle/g1$c;", "b", "(Landroid/content/Context;Li7/n;)Landroidx/lifecycle/g1$c;", "delegateFactory", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Landroidx/lifecycle/g1$c;)Landroidx/lifecycle/g1$c;", "hilt-navigation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
/* renamed from: r4.a */
/* loaded from: classes.dex */
public final class C63620a {
    @JvmName
    @NotNull
    /* renamed from: a */
    public static final C4095g1.c m198079a(@NotNull Context context, @NotNull C4095g1.c delegateFactory) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegateFactory, "delegateFactory");
        while (context instanceof ContextWrapper) {
            if (context instanceof ComponentActivity) {
                ComponentActivity componentActivity = (ComponentActivity) context;
                C4095g1.c cVarM233597b = C74083c.m233597b(componentActivity, componentActivity, null, delegateFactory);
                Intrinsics.checkNotNullExpressionValue(cVarM233597b, "createInternal(\n        … */ delegateFactory\n    )");
                return cVarM233597b;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "ctx.baseContext");
        }
        throw new IllegalStateException("Expected an activity context for creating a HiltViewModelFactory but instead found: " + context);
    }

    @JvmName
    @NotNull
    /* renamed from: b */
    public static final C4095g1.c m198080b(@NotNull Context context, @NotNull C33744n navBackStackEntry) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(navBackStackEntry, "navBackStackEntry");
        return m198079a(context, navBackStackEntry.getDefaultViewModelProviderFactory());
    }
}
