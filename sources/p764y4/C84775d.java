package p764y4;

import androidx.view.AbstractC4086d1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: JvmViewModelProviders.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Ly4/d;", "", "<init>", "()V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y4.d */
/* loaded from: classes.dex */
public final class C84775d {

    /* renamed from: a */
    @NotNull
    public static final C84775d f349141a = new C84775d();

    @NotNull
    /* renamed from: a */
    public final <T extends AbstractC4086d1> T m266796a(@NotNull Class<T> modelClass) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        try {
            T tNewInstance = modelClass.getDeclaredConstructor(null).newInstance(null);
            Intrinsics.checkNotNullExpressionValue(tNewInstance, "{\n            modelClass…).newInstance()\n        }");
            return tNewInstance;
        } catch (IllegalAccessException e14) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e14);
        } catch (InstantiationException e15) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e15);
        } catch (NoSuchMethodException e16) {
            throw new RuntimeException("Cannot create an instance of " + modelClass, e16);
        }
    }
}
