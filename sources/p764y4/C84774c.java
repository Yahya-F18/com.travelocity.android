package p764y4;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;

/* compiled from: DefaultViewModelProviderFactory.jvm.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\n\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ly4/c;", "Landroidx/lifecycle/g1$c;", "<init>", "()V", "Landroidx/lifecycle/d1;", "T", "Lkotlin/reflect/KClass;", "modelClass", "Lw4/a;", "extras", "create", "(Lkotlin/reflect/KClass;Lw4/a;)Landroidx/lifecycle/d1;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y4.c */
/* loaded from: classes.dex */
public final class C84774c implements C4095g1.c {

    /* renamed from: b */
    @NotNull
    public static final C84774c f349140b = new C84774c();

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <T extends AbstractC4086d1> T create(@NotNull KClass<T> modelClass, @NotNull AbstractC78835a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return (T) C84775d.f349141a.m266796a(JvmClassMappingKt.m123762b(modelClass));
    }
}
