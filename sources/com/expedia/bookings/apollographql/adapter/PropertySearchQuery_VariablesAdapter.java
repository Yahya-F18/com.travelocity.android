package com.expedia.bookings.apollographql.adapter;

import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.apollographql.type.adapter.ContextInput_InputAdapter;
import com.expedia.bookings.apollographql.type.adapter.DestinationInput_InputAdapter;
import com.expedia.bookings.apollographql.type.adapter.PaginationInput_InputAdapter;
import com.expedia.bookings.apollographql.type.adapter.PropertyDateRangeInput_InputAdapter;
import com.expedia.bookings.apollographql.type.adapter.PropertySort_ResponseAdapter;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/PropertySearchQuery_VariablesAdapter;", "", "<init>", "()V", "Lqa/g;", "writer", "Lcom/expedia/bookings/apollographql/PropertySearchQuery;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lcom/expedia/bookings/apollographql/PropertySearchQuery;Lma/c0;Z)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PropertySearchQuery_VariablesAdapter {

    @NotNull
    public static final PropertySearchQuery_VariablesAdapter INSTANCE = new PropertySearchQuery_VariablesAdapter();

    private PropertySearchQuery_VariablesAdapter() {
    }

    public final void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull PropertySearchQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(ContextInput_InputAdapter.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.getDateRange() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dateRange");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(PropertyDateRangeInput_InputAdapter.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getDateRange());
        }
        writer.mo193593r0("destination");
        C46463b.m146340d(DestinationInput_InputAdapter.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getDestination());
        if (value.getSort() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.HOTEL_FILTER_SORT_KEY);
            C46463b.m146341e(C46463b.m146338b(PropertySort_ResponseAdapter.INSTANCE)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getSort());
        }
        if (value.getPagination() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pagination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(PaginationInput_InputAdapter.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getPagination());
        }
    }
}
