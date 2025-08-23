package p692w4;

import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.C4098h1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p764y4.C84778g;

/* compiled from: ViewModelProviderImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ1\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lw4/f;", "", "Landroidx/lifecycle/h1;", PlaceTypes.STORE, "Landroidx/lifecycle/g1$c;", "factory", "Lw4/a;", "extras", "<init>", "(Landroidx/lifecycle/h1;Landroidx/lifecycle/g1$c;Lw4/a;)V", "Landroidx/lifecycle/d1;", "T", "Lkotlin/reflect/KClass;", "modelClass", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KClass;Ljava/lang/String;)Landroidx/lifecycle/d1;", "Landroidx/lifecycle/h1;", "b", "Landroidx/lifecycle/g1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lw4/a;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w4.f */
/* loaded from: classes.dex */
public final class C78840f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C4098h1 store;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C4095g1.c factory;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC78835a extras;

    public C78840f(@NotNull C4098h1 store, @NotNull C4095g1.c factory, @NotNull AbstractC78835a extras) {
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(extras, "extras");
        this.store = store;
        this.factory = factory;
        this.extras = extras;
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC4086d1 m247564b(C78840f c78840f, KClass kClass, String str, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            str = C84778g.f349146a.m266809e(kClass);
        }
        return c78840f.m247565a(kClass, str);
    }

    @NotNull
    /* renamed from: a */
    public final <T extends AbstractC4086d1> T m247565a(@NotNull KClass<T> modelClass, @NotNull String key) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Intrinsics.checkNotNullParameter(key, "key");
        T t14 = (T) this.store.m18704b(key);
        if (!modelClass.mo123793x(t14)) {
            C78838d c78838d = new C78838d(this.extras);
            c78838d.m247561c(C84778g.a.f349147a, key);
            T t15 = (T) C78841g.m247566a(this.factory, modelClass, c78838d);
            this.store.m18706d(key, t15);
            return t15;
        }
        Object obj = this.factory;
        if (obj instanceof C4095g1.e) {
            Intrinsics.m123812g(t14);
            ((C4095g1.e) obj).mo18622a(t14);
        }
        Intrinsics.m123813h(t14, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.ViewModelProviderImpl.getViewModel");
        return t14;
    }
}
