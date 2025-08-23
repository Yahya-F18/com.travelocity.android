package com.expedia.bookings.platformfeatures.result;

import com.expedia.bookings.platformfeatures.result.DisplayError;
import com.expedia.bookings.platformfeatures.result.EGResult;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGResult.kt */
@Metadata(m122959d1 = {"\u00000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003\u001a\u001c\u0010\u0005\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00040\u0003\u001a>\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u0001H\u0002\u0012\u0004\u0012\u00020\u00010\u000bH\u0086\bø\u0001\u0000\u001aO\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\r0\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u0002H\u00020\u00032%\b\u0004\u0010\u000e\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u0001H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u0002H\r0\u000bH\u0086\bø\u0001\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0012"}, m122960d2 = {"isLoadingAndNoItems", "", "T", "Lcom/expedia/bookings/platformfeatures/result/EGResult;", "", "isErrorAndNoItems", "toDisplayError", "Lcom/expedia/bookings/platformfeatures/result/DisplayError;", "fallbackMessage", "", "isVisible", "Lkotlin/Function1;", "map", "R", "transform", "Lkotlin/ParameterName;", "name", "value", "PlatformFeatures_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class EGResultKt {
    public static final <T> boolean isErrorAndNoItems(@NotNull EGResult<? extends List<? extends T>> eGResult) {
        Intrinsics.checkNotNullParameter(eGResult, "<this>");
        if (!(eGResult instanceof EGResult.Error)) {
            return false;
        }
        Collection collection = (Collection) ((EGResult.Error) eGResult).getData();
        return collection == null || collection.isEmpty();
    }

    public static final <T> boolean isLoadingAndNoItems(@NotNull EGResult<? extends List<? extends T>> eGResult) {
        Intrinsics.checkNotNullParameter(eGResult, "<this>");
        if (!(eGResult instanceof EGResult.Loading)) {
            return false;
        }
        Collection collection = (Collection) ((EGResult.Loading) eGResult).getData();
        return collection == null || collection.isEmpty();
    }

    @NotNull
    public static final <T, R> EGResult<R> map(@NotNull EGResult<? extends T> eGResult, @NotNull Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(eGResult, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (eGResult instanceof EGResult.Error) {
            EGResult.Error error = (EGResult.Error) eGResult;
            return new EGResult.Error(transform.invoke((Object) error.getData()), error.getThrowable());
        }
        if (eGResult instanceof EGResult.Loading) {
            return new EGResult.Loading(transform.invoke((Object) ((EGResult.Loading) eGResult).getData()));
        }
        if (eGResult instanceof EGResult.Success) {
            return new EGResult.Success(transform.invoke((Object) ((EGResult.Success) eGResult).getData()));
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    public static final <T> DisplayError toDisplayError(@NotNull EGResult<? extends T> eGResult, @NotNull String fallbackMessage, @NotNull Function1<? super T, Boolean> isVisible) {
        Intrinsics.checkNotNullParameter(eGResult, "<this>");
        Intrinsics.checkNotNullParameter(fallbackMessage, "fallbackMessage");
        Intrinsics.checkNotNullParameter(isVisible, "isVisible");
        if (eGResult instanceof EGResult.Error) {
            EGResult.Error error = (EGResult.Error) eGResult;
            if (isVisible.invoke((Object) error.getData()).booleanValue()) {
                String message = error.getThrowable().getMessage();
                if (message != null) {
                    fallbackMessage = message;
                }
                return new DisplayError.Visible(fallbackMessage);
            }
        }
        return DisplayError.Hidden.INSTANCE;
    }

    public static /* synthetic */ DisplayError toDisplayError$default(final EGResult eGResult, String fallbackMessage, Function1 isVisible, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            fallbackMessage = "";
        }
        if ((i14 & 2) != 0) {
            isVisible = new Function1() { // from class: com.expedia.bookings.platformfeatures.result.EGResultKt.toDisplayError.1
                @Override // kotlin.jvm.functions.Function1
                public final Boolean invoke(Object obj2) {
                    return Boolean.valueOf(eGResult.getData() == null);
                }
            };
        }
        Intrinsics.checkNotNullParameter(eGResult, "<this>");
        Intrinsics.checkNotNullParameter(fallbackMessage, "fallbackMessage");
        Intrinsics.checkNotNullParameter(isVisible, "isVisible");
        if (eGResult instanceof EGResult.Error) {
            EGResult.Error error = (EGResult.Error) eGResult;
            if (((Boolean) isVisible.invoke(error.getData())).booleanValue()) {
                String message = error.getThrowable().getMessage();
                if (message != null) {
                    fallbackMessage = message;
                }
                return new DisplayError.Visible(fallbackMessage);
            }
        }
        return DisplayError.Hidden.INSTANCE;
    }
}
