package com.expedia.bookings.androidcommon.extensions;

import androidx.fragment.app.Fragment;
import androidx.view.AbstractC1524s;
import androidx.view.C1525t;
import androidx.view.C1527v;
import kotlin.C33747p;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p373k7.C38792d;

/* compiled from: FragmentExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a \u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006¨\u0006\u0007"}, m122960d2 = {"addNavigateUpOnBackPressedCallback", "", "Landroidx/fragment/app/Fragment;", "skipOnBack", "", "onBack", "Lkotlin/Function0;", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FragmentExtensionsKt {
    public static final void addNavigateUpOnBackPressedCallback(@NotNull final Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        C1525t onBackPressedDispatcher = fragment.requireActivity().getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        C1527v.m4823b(onBackPressedDispatcher, fragment.getViewLifecycleOwner(), false, new Function1() { // from class: com.expedia.bookings.androidcommon.extensions.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FragmentExtensionsKt.addNavigateUpOnBackPressedCallback$lambda$0(fragment, (AbstractC1524s) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addNavigateUpOnBackPressedCallback$lambda$0(Fragment fragment, AbstractC1524s addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        C33747p c33747pM115975a = C38792d.m115975a(fragment);
        if (c33747pM115975a.m100262I() != null) {
            c33747pM115975a.m100281d0();
        } else {
            addCallback.remove();
            fragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit addNavigateUpOnBackPressedCallback$lambda$1(Fragment fragment, boolean z14, Function0 function0, AbstractC1524s addCallback) {
        Intrinsics.checkNotNullParameter(addCallback, "$this$addCallback");
        if (!C38792d.m115975a(fragment).m100281d0() || z14) {
            addCallback.remove();
            fragment.requireActivity().getOnBackPressedDispatcher().m4808l();
        } else {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    public static final void addNavigateUpOnBackPressedCallback(@NotNull final Fragment fragment, final boolean z14, @NotNull final Function0<Unit> onBack) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        C1525t onBackPressedDispatcher = fragment.requireActivity().getOnBackPressedDispatcher();
        Intrinsics.checkNotNullExpressionValue(onBackPressedDispatcher, "<get-onBackPressedDispatcher>(...)");
        C1527v.m4823b(onBackPressedDispatcher, fragment.getViewLifecycleOwner(), false, new Function1() { // from class: com.expedia.bookings.androidcommon.extensions.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FragmentExtensionsKt.addNavigateUpOnBackPressedCallback$lambda$1(fragment, z14, onBack, (AbstractC1524s) obj);
            }
        }, 2, null);
    }
}
