package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.expedia.cars.utils.Navigation;
import com.google.android.libraries.places.api.model.AuthorAttribution;
import com.google.android.libraries.places.api.model.Review;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
@Metadata(m122959d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a3\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u001b\b\u0002\u0010\u0006\u001a\u0015\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007¢\u0006\u0002\b\n¨\u0006\u000b"}, m122960d2 = {Navigation.NAV_CUSTOMER_RECOMMENDATION, "Lcom/google/android/libraries/places/api/model/Review;", "rating", "", "authorAttribution", "Lcom/google/android/libraries/places/api/model/AuthorAttribution;", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/model/Review$Builder;", "", "Lkotlin/ExtensionFunctionType;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes10.dex */
public final class ReviewKt {
    @NotNull
    public static final Review review(double d14, @RecentlyNonNull AuthorAttribution authorAttribution, Function1<? super Review.Builder, Unit> function1) {
        Intrinsics.checkNotNullParameter(authorAttribution, "authorAttribution");
        Review.Builder builder = Review.builder(Double.valueOf(d14), authorAttribution);
        if (function1 != null) {
            function1.invoke(builder);
        }
        Review reviewBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(reviewBuild, "build(...)");
        return reviewBuild;
    }

    @RecentlyNonNull
    public static /* synthetic */ Review review$default(double d14, @RecentlyNonNull AuthorAttribution authorAttribution, @RecentlyNonNull Function1 function1, int i14, @RecentlyNonNull Object obj) {
        if ((i14 & 4) != 0) {
            function1 = null;
        }
        return review(d14, authorAttribution, function1);
    }
}
