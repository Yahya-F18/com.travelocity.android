package p692w4;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p764y4.C84778g;
import p764y4.C84779h;

/* compiled from: InitializerViewModelFactory.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\r\u001a\u00020\f\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0017\u0010\u000b\u001a\u0013\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00028\u00000\b¢\u0006\u0002\b\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R(\u0010\u0015\u001a\u0016\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0006\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014¨\u0006\u0016"}, m122960d2 = {"Lw4/c;", "", "<init>", "()V", "Landroidx/lifecycle/d1;", "T", "Lkotlin/reflect/KClass;", "clazz", "Lkotlin/Function1;", "Lw4/a;", "Lkotlin/ExtensionFunctionType;", "initializer", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Landroidx/lifecycle/g1$c;", "b", "()Landroidx/lifecycle/g1$c;", "", "Lw4/e;", "Ljava/util/Map;", "initializers", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: w4.c */
/* loaded from: classes.dex */
public final class C78837c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<KClass<?>, C78839e<?>> initializers = new LinkedHashMap();

    /* renamed from: a */
    public final <T extends AbstractC4086d1> void m247559a(@NotNull KClass<T> clazz, @NotNull Function1<? super AbstractC78835a, ? extends T> initializer) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        if (!this.initializers.containsKey(clazz)) {
            this.initializers.put(clazz, new C78839e<>(clazz, initializer));
            return;
        }
        throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + C84779h.m266811a(clazz) + '.').toString());
    }

    @NotNull
    /* renamed from: b */
    public final C4095g1.c m247560b() {
        return C84778g.f349146a.m266805a(this.initializers.values());
    }
}
