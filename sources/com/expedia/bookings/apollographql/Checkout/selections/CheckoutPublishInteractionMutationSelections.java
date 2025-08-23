package com.expedia.bookings.apollographql.Checkout.selections;

import com.expedia.bookings.apollographql.type.EGDSToast;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.InteractionEventResponse;
import com.expedia.bookings.apollographql.type.Mutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46464b0;
import ma.C46491p;
import ma.C46499t;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutPublishInteractionMutationSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0007\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/selections/CheckoutPublishInteractionMutationSelections;", "", "<init>", "()V", "", "Lma/z;", "__feedbackMessage", "Ljava/util/List;", "__publishInteractionEvent", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CheckoutPublishInteractionMutationSelections {

    @NotNull
    public static final CheckoutPublishInteractionMutationSelections INSTANCE = new CheckoutPublishInteractionMutationSelections();

    @NotNull
    private static final List<AbstractC46511z> __feedbackMessage;

    @NotNull
    private static final List<AbstractC46511z> __publishInteractionEvent;

    @NotNull
    private static final List<AbstractC46511z> __root;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        List<AbstractC46511z> listM123518e = C41062e.m123518e(new C46499t.a(TextNodeElement.JSON_PROPERTY_TEXT, C46503v.m146498b(companion.getType())).m146484c());
        __feedbackMessage = listM123518e;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(new C46499t.a("feedbackMessage", EGDSToast.INSTANCE.getType()).m146486e(listM123518e).m146484c(), new C46499t.a("uisPrimeMicroMessage", companion.getType()).m146484c());
        __publishInteractionEvent = listM123530q;
        C46499t.a aVar = new C46499t.a("publishInteractionEvent", C46503v.m146498b(InteractionEventResponse.INSTANCE.getType()));
        Mutation.Companion companion2 = Mutation.INSTANCE;
        __root = C41062e.m123518e(aVar.m146483b(C41063f.m123530q(new C46491p.a(companion2.get__publishInteractionEvent_context()).m146463b(new C46464b0("context")).m146462a(), new C46491p.a(companion2.get__publishInteractionEvent_errorToken()).m146463b(new C46464b0("errorToken")).m146462a(), new C46491p.a(companion2.get__publishInteractionEvent_eventName()).m146463b(new C46464b0("eventName")).m146462a(), new C46491p.a(companion2.get__publishInteractionEvent_id()).m146463b(new C46464b0("id")).m146462a(), new C46491p.a(companion2.get__publishInteractionEvent_sessionId()).m146463b(new C46464b0("sessionId")).m146462a(), new C46491p.a(companion2.get__publishInteractionEvent_tripId()).m146463b(new C46464b0("tripId")).m146462a())).m146486e(listM123530q).m146484c());
    }

    private CheckoutPublishInteractionMutationSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
