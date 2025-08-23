package p764y4;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p692w4.C78836b;
import p692w4.C78839e;

/* compiled from: ViewModelProviders.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0012B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\t\u001a\u00020\b\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0010\u0010\u0010\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f0\u000eH\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJK\u0010\u001d\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u001b\u001a\u00020\u00182\u001a\u0010\u0010\u001a\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u000f0\u001c\"\u0006\u0012\u0002\b\u00030\u000fH\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ly4/g;", "", "<init>", "()V", "Landroidx/lifecycle/d1;", "T", "Lkotlin/reflect/KClass;", "modelClass", "", "e", "(Lkotlin/reflect/KClass;)Ljava/lang/String;", "VM", PhoneLaunchActivity.TAG, "()Landroidx/lifecycle/d1;", "", "Lw4/e;", "initializers", "Landroidx/lifecycle/g1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Collection;)Landroidx/lifecycle/g1$c;", "Landroidx/lifecycle/i1;", "owner", "d", "(Landroidx/lifecycle/i1;)Landroidx/lifecycle/g1$c;", "Lw4/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/lifecycle/i1;)Lw4/a;", "extras", "", "b", "(Lkotlin/reflect/KClass;Lw4/a;[Lw4/e;)Landroidx/lifecycle/d1;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y4.g */
/* loaded from: classes.dex */
public final class C84778g {

    /* renamed from: a */
    @NotNull
    public static final C84778g f349146a = new C84778g();

    /* compiled from: ViewModelProviders.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Ly4/g$a;", "Lw4/a$b;", "", "<init>", "()V", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: y4.g$a */
    public static final class a implements AbstractC78835a.b<String> {

        /* renamed from: a */
        @NotNull
        public static final a f349147a = new a();
    }

    @NotNull
    /* renamed from: a */
    public final C4095g1.c m266805a(@NotNull Collection<? extends C78839e<?>> initializers) {
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        C78839e[] c78839eArr = (C78839e[]) initializers.toArray(new C78839e[0]);
        return new C78836b((C78839e[]) Arrays.copyOf(c78839eArr, c78839eArr.length));
    }

    @NotNull
    /* renamed from: b */
    public final <VM extends AbstractC4086d1> VM m266806b(@NotNull KClass<VM> modelClass, @NotNull AbstractC78835a extras, @NotNull C78839e<?>... initializers) {
        VM vm4;
        C78839e<?> c78839e;
        Function1<AbstractC78835a, T> function1M247563b;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(initializers, "initializers");
        int length = initializers.length;
        int i14 = 0;
        while (true) {
            vm4 = null;
            if (i14 >= length) {
                c78839e = null;
                break;
            }
            c78839e = initializers[i14];
            if (Intrinsics.m123810e(c78839e.m247562a(), modelClass)) {
                break;
            }
            i14++;
        }
        if (c78839e != null && (function1M247563b = c78839e.m247563b()) != 0) {
            vm4 = (VM) function1M247563b.invoke(extras);
        }
        if (vm4 != null) {
            return vm4;
        }
        throw new IllegalArgumentException(("No initializer set for given class " + C84779h.m266811a(modelClass)).toString());
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC78835a m266807c(@NotNull InterfaceC4101i1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof InterfaceC4121o ? ((InterfaceC4121o) owner).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
    }

    @NotNull
    /* renamed from: d */
    public final C4095g1.c m266808d(@NotNull InterfaceC4101i1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        return owner instanceof InterfaceC4121o ? ((InterfaceC4121o) owner).getDefaultViewModelProviderFactory() : C84774c.f349140b;
    }

    @NotNull
    /* renamed from: e */
    public final <T extends AbstractC4086d1> String m266809e(@NotNull KClass<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        String strM266811a = C84779h.m266811a(modelClass);
        if (strM266811a == null) {
            throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
        }
        return "androidx.lifecycle.ViewModelProvider.DefaultKey:" + strM266811a;
    }

    @NotNull
    /* renamed from: f */
    public final <VM extends AbstractC4086d1> VM m266810f() {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }
}
