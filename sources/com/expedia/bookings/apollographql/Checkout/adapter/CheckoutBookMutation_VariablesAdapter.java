package com.expedia.bookings.apollographql.Checkout.adapter;

import com.expedia.bookings.apollographql.Checkout.CheckoutBookMutation;
import com.expedia.bookings.apollographql.type.adapter.CheckoutDomainInfoInput_InputAdapter;
import com.expedia.bookings.apollographql.type.adapter.CheckoutSessionInfoInput_InputAdapter;
import com.expedia.bookings.apollographql.type.adapter.ContextInput_InputAdapter;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: CheckoutBookMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/adapter/CheckoutBookMutation_VariablesAdapter;", "", "<init>", "()V", "Lqa/g;", "writer", "Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lcom/expedia/bookings/apollographql/Checkout/CheckoutBookMutation;Lma/c0;Z)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CheckoutBookMutation_VariablesAdapter {

    @NotNull
    public static final CheckoutBookMutation_VariablesAdapter INSTANCE = new CheckoutBookMutation_VariablesAdapter();

    private CheckoutBookMutation_VariablesAdapter() {
    }

    public final void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull CheckoutBookMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(ContextInput_InputAdapter.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("checkoutSessionInfo");
        C46463b.m146340d(CheckoutSessionInfoInput_InputAdapter.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getCheckoutSessionInfo());
        if (value.getDomainInfoList() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("domainInfoList");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(CheckoutDomainInfoInput_InputAdapter.INSTANCE, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getDomainInfoList());
        }
    }
}
