package com.expedia.bookings.apollographql.Property.fragment.selections;

import com.expedia.bookings.apollographql.type.GraphQLInt;
import com.expedia.bookings.apollographql.type.GraphQLString;
import com.expedia.bookings.apollographql.type.MessageType;
import com.expedia.bookings.apollographql.type.MessagingAction;
import com.expedia.bookings.apollographql.type.MessagingResultAction;
import com.expedia.bookings.apollographql.type.MessagingResultTitle;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import ma.AbstractC46511z;
import ma.C46499t;
import ma.C46501u;
import ma.C46503v;
import org.jetbrains.annotations.NotNull;

/* compiled from: MessageResultDataSelections.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u0007\u001a\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/selections/MessageResultDataSelections;", "", "<init>", "()V", "", "Lma/z;", "__title", "Ljava/util/List;", "__subtitle", "__primary", "__secondary", "__action", "__root", "get__root", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MessageResultDataSelections {

    @NotNull
    public static final MessageResultDataSelections INSTANCE = new MessageResultDataSelections();

    @NotNull
    private static final List<AbstractC46511z> __action;

    @NotNull
    private static final List<AbstractC46511z> __primary;

    @NotNull
    private static final List<AbstractC46511z> __root;

    @NotNull
    private static final List<AbstractC46511z> __secondary;

    @NotNull
    private static final List<AbstractC46511z> __subtitle;

    @NotNull
    private static final List<AbstractC46511z> __title;

    static {
        GraphQLString.Companion companion = GraphQLString.INSTANCE;
        C46499t c46499tM146484c = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar = new C46501u.a("MessagingResultTitle", C41062e.m123518e("MessagingResultTitle"));
        MessagingResultTitleDataSelections messagingResultTitleDataSelections = MessagingResultTitleDataSelections.INSTANCE;
        List<AbstractC46511z> listM123530q = C41063f.m123530q(c46499tM146484c, aVar.m146496c(messagingResultTitleDataSelections.get__root()).m146494a());
        __title = listM123530q;
        List<AbstractC46511z> listM123530q2 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("MessagingResultTitle", C41062e.m123518e("MessagingResultTitle")).m146496c(messagingResultTitleDataSelections.get__root()).m146494a());
        __subtitle = listM123530q2;
        C46499t c46499tM146484c2 = new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c();
        C46501u.a aVar2 = new C46501u.a("MessagingAction", C41062e.m123518e("MessagingAction"));
        MessagingActionDataSelections messagingActionDataSelections = MessagingActionDataSelections.INSTANCE;
        List<AbstractC46511z> listM123530q3 = C41063f.m123530q(c46499tM146484c2, aVar2.m146496c(messagingActionDataSelections.get__root()).m146494a());
        __primary = listM123530q3;
        List<AbstractC46511z> listM123530q4 = C41063f.m123530q(new C46499t.a("__typename", C46503v.m146498b(companion.getType())).m146484c(), new C46501u.a("MessagingAction", C41062e.m123518e("MessagingAction")).m146496c(messagingActionDataSelections.get__root()).m146494a());
        __secondary = listM123530q4;
        MessagingAction.Companion companion2 = MessagingAction.INSTANCE;
        List<AbstractC46511z> listM123530q5 = C41063f.m123530q(new C46499t.a("primary", companion2.getType()).m146486e(listM123530q3).m146484c(), new C46499t.a("secondary", companion2.getType()).m146486e(listM123530q4).m146484c());
        __action = listM123530q5;
        MessagingResultTitle.Companion companion3 = MessagingResultTitle.INSTANCE;
        __root = C41063f.m123530q(new C46499t.a("title", companion3.getType()).m146486e(listM123530q).m146484c(), new C46499t.a(NotificationMessage.NOTIF_KEY_SUB_TITLE, companion3.getType()).m146486e(listM123530q2).m146484c(), new C46499t.a("action", MessagingResultAction.INSTANCE.getType()).m146486e(listM123530q5).m146484c(), new C46499t.a(LocalStatePropertyMutation.JSON_PROPERTY_INDEX, GraphQLInt.INSTANCE.getType()).m146484c(), new C46499t.a("type", MessageType.INSTANCE.getType()).m146484c());
    }

    private MessageResultDataSelections() {
    }

    @NotNull
    public final List<AbstractC46511z> get__root() {
        return __root;
    }
}
