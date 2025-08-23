package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.annotation.Annotation;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;

/* compiled from: Enums.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\u0005\u001a;\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001aq\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u000e\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00042\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00040\u00042\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0004H\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"", "T", "", "serialName", "", "values", "Lnw3/d;", "b", "(Ljava/lang/String;[Ljava/lang/Enum;)Lnw3/d;", "names", "", "entryAnnotations", "classAnnotations", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;[Ljava/lang/Enum;[Ljava/lang/String;[[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lnw3/d;", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.j0 */
/* loaded from: classes11.dex */
public final class C66234j0 {
    @PublishedApi
    @NotNull
    /* renamed from: a */
    public static final <T extends Enum<T>> InterfaceC56343d<T> m207738a(@NotNull String serialName, @NotNull T[] values, @NotNull String[] names, @NotNull Annotation[][] entryAnnotations, Annotation[] annotationArr) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(names, "names");
        Intrinsics.checkNotNullParameter(entryAnnotations, "entryAnnotations");
        C66219g0 c66219g0 = new C66219g0(serialName, values.length);
        if (annotationArr != null) {
            for (Annotation annotation : annotationArr) {
                c66219g0.m207733x(annotation);
            }
        }
        int length = values.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            T t14 = values[i14];
            int i16 = i15 + 1;
            String strName = (String) ArraysKt___ArraysKt.m123255f0(names, i15);
            if (strName == null) {
                strName = t14.name();
            }
            C66231i2.m207723q(c66219g0, strName, false, 2, null);
            Annotation[] annotationArr2 = (Annotation[]) ArraysKt___ArraysKt.m123255f0(entryAnnotations, i15);
            if (annotationArr2 != null) {
                for (Annotation annotation2 : annotationArr2) {
                    c66219g0.m207732w(annotation2);
                }
            }
            i14++;
            i15 = i16;
        }
        return new C66229i0(serialName, values, c66219g0);
    }

    @PublishedApi
    @NotNull
    /* renamed from: b */
    public static final <T extends Enum<T>> InterfaceC56343d<T> m207739b(@NotNull String serialName, @NotNull T[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        return new C66229i0(serialName, values);
    }
}
