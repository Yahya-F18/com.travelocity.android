package com.expedia.bookings.services.graphql;

import com.expedia.bookings.apollographql.type.ContextInput;
import com.expedia.bookings.apollographql.type.ExposureInput;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: IContextInputProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0006\u001a\u00020\u00032\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/services/graphql/IContextInputProvider;", "", "contextInput", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "getContextInput", "()Lcom/expedia/bookings/apollographql/type/ContextInput;", "createContextInput", "abtests", "", "Lcom/expedia/bookings/apollographql/type/ExposureInput;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface IContextInputProvider {
    @NotNull
    ContextInput createContextInput(List<ExposureInput> abtests);

    @NotNull
    ContextInput getContextInput();
}
