package dq1;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdBadgeUtils.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u001a\u001b\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001b\u0010\u0006\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"", "partnerNamesString", "", "d", "(Ljava/lang/String;)Ljava/util/List;", "partnerNames", "b", "(Ljava/util/List;)Ljava/lang/String;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dq1.d */
/* loaded from: classes18.dex */
public final class C22958d {
    @NotNull
    /* renamed from: b */
    public static final String m67279b(@NotNull List<String> partnerNames) {
        Intrinsics.checkNotNullParameter(partnerNames, "partnerNames");
        return partnerNames.isEmpty() ? "" : partnerNames.size() != 1 ? CollectionsKt.m123302E0(partnerNames, null, null, null, 0, null, new Function1() { // from class: dq1.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C22958d.m67280c((String) obj);
            }
        }, 31, null) : partnerNames.get(0);
    }

    /* renamed from: c */
    public static final CharSequence m67280c(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it;
    }

    @NotNull
    /* renamed from: d */
    public static final List<String> m67281d(@NotNull String partnerNamesString) {
        Intrinsics.checkNotNullParameter(partnerNamesString, "partnerNamesString");
        List listSplit$default = StringsKt.split$default(partnerNamesString, new String[]{" | "}, false, 0, 6, null);
        return listSplit$default.isEmpty() ? C41063f.m123527n() : CollectionsKt.m123352q1(listSplit$default);
    }
}
