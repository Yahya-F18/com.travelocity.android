package gu2;

import a03.C0083j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import md0.ContextInput;
import md0.GraphQLPairInput;
import org.jetbrains.annotations.NotNull;
import r60.CreateTripExternalProductItemMutation;
import t50.TripsUIToast;
import uz2.AbstractC76863d;

/* compiled from: CreateTripExternalProductItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a]\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "tripId", "itemType", "", "Lmd0/df1;", "itemData", "La03/j;", "viewModel", "Lmd0/u40;", "contextInput", "Lkotlin/Function1;", "Lt50/r4;", "", "success", "Lkotlin/Function0;", "error", "b", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;La03/j;Lmd0/u40;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gu2.e */
/* loaded from: classes2.dex */
public final class C30704e {
    /* renamed from: b */
    public static final void m91646b(@NotNull String tripId, @NotNull String itemType, @NotNull List<GraphQLPairInput> itemData, @NotNull C0083j viewModel, @NotNull ContextInput contextInput, @NotNull final Function1<? super TripsUIToast, Unit> success, @NotNull final Function0<Unit> error) {
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(error, "error");
        C0083j.m233s3(viewModel, new CreateTripExternalProductItemMutation(contextInput, tripId, itemType, itemData), null, new Function1() { // from class: gu2.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C30704e.m91647c(success, error, (AbstractC76863d) obj);
            }
        }, 2, null);
    }

    /* renamed from: c */
    public static final Unit m91647c(Function1 function1, Function0 function0, AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof AbstractC76863d.Success) {
            function1.invoke(((CreateTripExternalProductItemMutation.Data) ((AbstractC76863d.Success) it).mo240752a()).getCreateTripExternalProductItem().getToast().getTripsUIToast());
        } else if (it instanceof AbstractC76863d.Error) {
            function0.invoke();
        }
        return Unit.f159932a;
    }
}
