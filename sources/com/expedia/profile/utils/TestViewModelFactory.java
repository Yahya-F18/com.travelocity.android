package com.expedia.profile.utils;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: TestViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0007*\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/profile/utils/TestViewModelFactory;", "Landroidx/lifecycle/g1$c;", "Lkotlin/Function0;", "Landroidx/lifecycle/d1;", PhoneLaunchActivity.TAG, "<init>", "(Lkotlin/jvm/functions/Function0;)V", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Lkotlin/jvm/functions/Function0;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class TestViewModelFactory implements C4095g1.c {
    public static final int $stable = 0;

    @NotNull
    private final Function0<AbstractC4086d1> f;

    /* JADX WARN: Multi-variable type inference failed */
    public TestViewModelFactory(@NotNull Function0<? extends AbstractC4086d1> f14) {
        Intrinsics.checkNotNullParameter(f14, "f");
        this.f = f14;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull Class cls, @NotNull AbstractC78835a abstractC78835a) {
        return super.create(cls, abstractC78835a);
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public /* bridge */ /* synthetic */ AbstractC4086d1 create(@NotNull KClass kClass, @NotNull AbstractC78835a abstractC78835a) {
        return super.create(kClass, abstractC78835a);
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        AbstractC4086d1 abstractC4086d1Invoke = this.f.invoke();
        Intrinsics.m123813h(abstractC4086d1Invoke, "null cannot be cast to non-null type T of com.expedia.profile.utils.TestViewModelFactory.create");
        return (T) abstractC4086d1Invoke;
    }
}
