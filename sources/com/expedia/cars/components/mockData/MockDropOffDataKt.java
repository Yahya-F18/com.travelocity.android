package com.expedia.cars.components.mockData;

import com.expedia.cars.data.details.Action;
import com.expedia.cars.data.details.Icon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;

/* compiled from: MockDropOffData.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "id", "Lcom/expedia/cars/data/details/Icon;", "mockIcon", "(Ljava/lang/String;)Lcom/expedia/cars/data/details/Icon;", "Lmd0/bv;", "actionType", "Lcom/expedia/cars/data/details/Action;", "mockAction", "(Lmd0/bv;)Lcom/expedia/cars/data/details/Action;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockDropOffDataKt {
    @NotNull
    public static final Action mockAction(@NotNull EnumC47048bv actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new Action(null, actionType, null);
    }

    @NotNull
    public static final Icon mockIcon(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new Icon("", id4, "", null, null);
    }
}
