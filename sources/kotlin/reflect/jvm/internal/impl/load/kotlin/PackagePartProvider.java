package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagePartProvider.kt */
/* loaded from: classes11.dex */
public interface PackagePartProvider {

    /* compiled from: PackagePartProvider.kt */
    public static final class Empty implements PackagePartProvider {

        /* renamed from: a */
        @NotNull
        public static final Empty f162029a = new Empty();

        private Empty() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.PackagePartProvider
        @NotNull
        /* renamed from: a */
        public List<String> mo126423a(@NotNull String packageFqName) {
            Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
            return C41063f.m123527n();
        }
    }

    @NotNull
    /* renamed from: a */
    List<String> mo126423a(@NotNull String str);
}
