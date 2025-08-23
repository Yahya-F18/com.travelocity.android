package com.expedia.bookings.apollographql.type.adapter;

import com.expedia.bookings.apollographql.type.ContextInput;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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

/* compiled from: ContextInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/type/adapter/ContextInput_InputAdapter;", "Lma/a;", "Lcom/expedia/bookings/apollographql/type/ContextInput;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/type/ContextInput;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/type/ContextInput;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ContextInput_InputAdapter implements InterfaceC46460a<ContextInput> {

    @NotNull
    public static final ContextInput_InputAdapter INSTANCE = new ContextInput_InputAdapter();

    private ContextInput_InputAdapter() {
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // ma.InterfaceC46460a
    @NotNull
    public ContextInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ContextInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.getClientInfo() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("clientInfo");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(ClientInfoInput_InputAdapter.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getClientInfo());
        }
        if (value.getCurrency() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("currency");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getCurrency());
        }
        if (value.getDebugContext() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("debugContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(DebugContextInput_InputAdapter.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getDebugContext());
        }
        writer.mo193593r0("device");
        C46463b.m146340d(DeviceInput_InputAdapter.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getDevice());
        if (value.getEapid() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("eapid");
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getEapid());
        }
        if (value.getIdentity() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("identity");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(IdentityInput_InputAdapter.INSTANCE, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getIdentity());
        }
        writer.mo193593r0(C20314k.a.f69542n);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLocale());
        if (value.getPrivacyTrackingState() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("privacyTrackingState");
            C46463b.m146341e(C46463b.m146338b(PrivacyTrackingState_ResponseAdapter.INSTANCE)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getPrivacyTrackingState());
        }
        writer.mo193593r0("siteId");
        C46463b.f186408b.toJson(writer, customScalarAdapters, Integer.valueOf(value.getSiteId()));
        if (value.getTpid() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tpid");
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.getTpid());
        }
    }
}
