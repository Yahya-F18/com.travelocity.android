package com.p063eg.clickstream;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19435m;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SchemaMerger.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcom/eg/clickstream/SchemaMerger;", "Lcom/eg/clickstream/JsonMerger;", "<init>", "()V", "Lcom/google/gson/m;", "source", "target", "Lcom/google/gson/k;", "deepMerge", "(Lcom/google/gson/m;Lcom/google/gson/m;)Lcom/google/gson/k;", "clickstream-sdk-android_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class SchemaMerger implements JsonMerger {
    @Override // com.p063eg.clickstream.JsonMerger
    @NotNull
    public AbstractC19433k deepMerge(@NotNull C19435m source, @NotNull C19435m target) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(target, "target");
        for (String str : source.m53970J()) {
            AbstractC19433k abstractC19433kM53965D = source.m53965D(str);
            if (!target.m53969H(str)) {
                target.m53972u(str, abstractC19433kM53965D);
            } else if (abstractC19433kM53965D instanceof C19435m) {
                C19435m c19435mM53967F = target.m53967F(str);
                Intrinsics.checkNotNullExpressionValue(c19435mM53967F, "getAsJsonObject(...)");
                deepMerge((C19435m) abstractC19433kM53965D, c19435mM53967F);
            } else {
                target.m53972u(str, abstractC19433kM53965D);
            }
        }
        return target;
    }
}
