package com.expedia.utils;

import android.os.Bundle;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p595s4.C67895a;
import p692w4.AbstractC78835a;
import p727x4.C81552c;

/* compiled from: NavBackStackEntryExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u001a2\u0010\u0007\u001a\u00028\u0000\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0087\b¢\u0006\u0004\b\u0007\u0010\b\u001a\u001b\u0010\n\u001a\u0004\u0018\u00010\u0005*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000b\u001a\u0019\u0010\r\u001a\u00020\f*\u00020\u00022\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Landroidx/lifecycle/d1;", "T", "Li7/n;", "Li7/p;", "navController", "", "navGraphRoute", "sharedViewModel", "(Li7/n;Li7/p;Ljava/lang/String;Landroidx/compose/runtime/a;II)Landroidx/lifecycle/d1;", Element.JSON_PROPERTY_KEY, "stringArgOrNull", "(Li7/n;Ljava/lang/String;)Ljava/lang/String;", "", "removeArg", "(Li7/n;Ljava/lang/String;)V", "PRODUCT_GRAPH_SHOPPING", "Ljava/lang/String;", "PRODUCT_SEARCH_RESULTS_GRAPH_ROUTE", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class NavBackStackEntryExtensionsKt {

    @NotNull
    public static final String PRODUCT_GRAPH_SHOPPING = "product_graph_shopping";

    @NotNull
    public static final String PRODUCT_SEARCH_RESULTS_GRAPH_ROUTE = "product-search-results-graph";

    public static final void removeArg(@NotNull C33744n c33744n, @NotNull String key) {
        Intrinsics.checkNotNullParameter(c33744n, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle arguments = c33744n.getArguments();
        if (arguments != null) {
            arguments.remove(key);
        }
    }

    public static final /* synthetic */ <T extends AbstractC4086d1> T sharedViewModel(C33744n c33744n, C33747p navController, String str, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(c33744n, "<this>");
        Intrinsics.checkNotNullParameter(navController, "navController");
        interfaceC3048a.mo12271u(-1607265371);
        if ((i15 & 2) != 0) {
            str = PRODUCT_GRAPH_SHOPPING;
        }
        interfaceC3048a.mo12271u(1011071048);
        boolean zMo12268t = interfaceC3048a.mo12268t(c33744n);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = navController.m100308y(str);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C33744n c33744n2 = (C33744n) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12197N(1890788296);
        C4095g1.c cVarM213168a = C67895a.m213168a(c33744n2, interfaceC3048a, 8);
        interfaceC3048a.mo12197N(1729797275);
        AbstractC78835a defaultViewModelCreationExtras = c33744n2 != null ? c33744n2.getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
        Intrinsics.m123818m(4, "T");
        T t14 = (T) C81552c.m258241d(AbstractC4086d1.class, c33744n2, null, cVarM213168a, defaultViewModelCreationExtras, interfaceC3048a, 36936, 0);
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12221Z();
        interfaceC3048a.mo12262r();
        return t14;
    }

    public static final String stringArgOrNull(@NotNull C33744n c33744n, @NotNull String key) {
        Intrinsics.checkNotNullParameter(c33744n, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle arguments = c33744n.getArguments();
        if (arguments != null) {
            return arguments.getString(key);
        }
        return null;
    }
}
