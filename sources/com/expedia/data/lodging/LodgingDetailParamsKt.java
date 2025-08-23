package com.expedia.data.lodging;

import com.expedia.data.lodging.LodgingDetailParams;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingDetailParams.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0017\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0002\b\u0006¨\u0006\u0007"}, m122960d2 = {"buildLodgingDetailParams", "Lcom/expedia/data/lodging/LodgingDetailParams;", "block", "Lkotlin/Function1;", "Lcom/expedia/data/lodging/LodgingDetailParams$Builder;", "", "Lkotlin/ExtensionFunctionType;", "shopping-store_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LodgingDetailParamsKt {
    @NotNull
    public static final LodgingDetailParams buildLodgingDetailParams(@NotNull Function1<? super LodgingDetailParams.Builder, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LodgingDetailParams.Builder builder = new LodgingDetailParams.Builder();
        block.invoke(builder);
        return builder.build();
    }
}
