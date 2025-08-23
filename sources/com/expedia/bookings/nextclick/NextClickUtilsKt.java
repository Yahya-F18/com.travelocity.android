package com.expedia.bookings.nextclick;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.q33;
import org.jetbrains.annotations.NotNull;

/* compiled from: NextClickUtils.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "rawValue", "Lmd0/q33;", "parsePropertyTypesOffersView", "(Ljava/lang/String;)Lmd0/q33;", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class NextClickUtilsKt {
    @NotNull
    public static final q33 parsePropertyTypesOffersView(@NotNull String rawValue) {
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        q33[] q33VarArrM155995c = q33.INSTANCE.m155995c();
        ArrayList arrayList = new ArrayList(q33VarArrM155995c.length);
        for (q33 q33Var : q33VarArrM155995c) {
            arrayList.add(q33Var.getRawValue());
        }
        return arrayList.contains(rawValue) ? q33.valueOf(rawValue) : q33.f198153i;
    }
}
