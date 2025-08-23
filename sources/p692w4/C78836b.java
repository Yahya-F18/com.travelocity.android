package p692w4;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p764y4.C84778g;

/* compiled from: InitializerViewModelFactory.android.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u001a\u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\"\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\r\u001a\u00028\u0000\"\b\b\u0000\u0010\b*\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lw4/b;", "Landroidx/lifecycle/g1$c;", "", "Lw4/e;", "initializers", "<init>", "([Lw4/e;)V", "Landroidx/lifecycle/d1;", "VM", "Ljava/lang/Class;", "modelClass", "Lw4/a;", "extras", "create", "(Ljava/lang/Class;Lw4/a;)Landroidx/lifecycle/d1;", "b", "[Lw4/e;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: w4.b */
/* loaded from: classes.dex */
public final class C78836b implements C4095g1.c {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C78839e<?>[] initializers;

    public C78836b(@NotNull C78839e<?>... initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        this.initializers = initializers;
    }

    @Override // androidx.view.C4095g1.c
    @NotNull
    public <VM extends AbstractC4086d1> VM create(@NotNull Class<VM> modelClass, @NotNull AbstractC78835a extras) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        C84778g c84778g = C84778g.f349146a;
        KClass<VM> kClassM123765e = JvmClassMappingKt.m123765e(modelClass);
        C78839e<?>[] c78839eArr = this.initializers;
        return (VM) c84778g.m266806b(kClassM123765e, extras, (C78839e[]) Arrays.copyOf(c78839eArr, c78839eArr.length));
    }
}
