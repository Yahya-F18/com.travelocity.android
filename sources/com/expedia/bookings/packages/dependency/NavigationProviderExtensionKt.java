package com.expedia.bookings.packages.dependency;

import android.content.Context;
import kotlin.C33747p;
import kotlin.C33752u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationProviderExtension.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Li7/u;", "", "getLabel", "(Li7/u;)Ljava/lang/CharSequence;", "Li7/p;", "Landroid/content/Context;", "getContext", "(Li7/p;)Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class NavigationProviderExtensionKt {
    @NotNull
    public static final Context getContext(@NotNull C33747p c33747p) {
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        return c33747p.getContext();
    }

    public static final CharSequence getLabel(@NotNull C33752u c33752u) {
        Intrinsics.checkNotNullParameter(c33752u, "<this>");
        return c33752u.getCom.expediagroup.ui.platform.mojo.protocol.model.PillElement.JSON_PROPERTY_LABEL java.lang.String();
    }
}
