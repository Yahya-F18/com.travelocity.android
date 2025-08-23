package com.expedia.bookings.apollographql.type.adapter;

import com.expedia.bookings.apollographql.type.KCPPaymentConfigInput;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: KCPPaymentConfigInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/adapter/KCPPaymentConfigInput_InputAdapter;", "Lma/a;", "Lcom/expedia/bookings/apollographql/type/KCPPaymentConfigInput;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/type/KCPPaymentConfigInput;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/type/KCPPaymentConfigInput;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class KCPPaymentConfigInput_InputAdapter implements InterfaceC46460a<KCPPaymentConfigInput> {

    @NotNull
    public static final KCPPaymentConfigInput_InputAdapter INSTANCE = new KCPPaymentConfigInput_InputAdapter();

    private KCPPaymentConfigInput_InputAdapter() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // ma.InterfaceC46460a
    @NotNull
    public KCPPaymentConfigInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull KCPPaymentConfigInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getEncodedData() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("encodedData");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getEncodedData());
        }
        if (value.getEncodedInfo() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("encodedInfo");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getEncodedInfo());
        }
        if (value.getResultCode() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("resultCode");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getResultCode());
        }
        if (value.getResultMessage() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("resultMessage");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getResultMessage());
        }
        if (value.getTransactionCode() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("transactionCode");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getTransactionCode());
        }
    }
}
