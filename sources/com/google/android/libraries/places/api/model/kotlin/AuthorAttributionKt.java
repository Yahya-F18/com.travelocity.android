package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.AuthorAttribution;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a+\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u001b\b\u0002\u0010\u0004\u001a\u0015\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b¨\u0006\t"}, m122960d2 = {"authorAttribution", "Lcom/google/android/libraries/places/api/model/AuthorAttribution;", "name", "", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/model/AuthorAttribution$Builder;", "", "Lkotlin/ExtensionFunctionType;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes10.dex */
public final class AuthorAttributionKt {
    @NotNull
    public static final AuthorAttribution authorAttribution(@RecentlyNonNull String name, Function1<? super AuthorAttribution.Builder, Unit> function1) {
        Intrinsics.checkNotNullParameter(name, "name");
        AuthorAttribution.Builder builder = AuthorAttribution.builder(name);
        if (function1 != null) {
            function1.invoke(builder);
        }
        AuthorAttribution authorAttributionBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(authorAttributionBuild, "build(...)");
        return authorAttributionBuild;
    }

    @RecentlyNonNull
    public static /* synthetic */ AuthorAttribution authorAttribution$default(@RecentlyNonNull String str, @RecentlyNonNull Function1 function1, int i14, @RecentlyNonNull Object obj) {
        if ((i14 & 2) != 0) {
            function1 = null;
        }
        return authorAttribution(str, function1);
    }
}
