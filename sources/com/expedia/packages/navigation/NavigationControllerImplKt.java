package com.expedia.packages.navigation;

import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.C33727e0;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: NavigationControllerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a4\u0010\b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Li7/p;", "", PlaceTypes.ROUTE, "Lkotlin/Function1;", "Li7/e0;", "", "Lkotlin/ExtensionFunctionType;", "builder", "safeNavigate", "(Li7/p;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NavigationControllerImplKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final void safeNavigate(C33747p c33747p, String str, Function1<? super C33727e0, Unit> function1) {
        try {
            c33747p.m100279a0(str, function1);
        } catch (IllegalArgumentException e14) {
            e14.printStackTrace();
        }
    }
}
