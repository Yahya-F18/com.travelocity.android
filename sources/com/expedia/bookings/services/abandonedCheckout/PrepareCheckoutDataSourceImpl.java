package com.expedia.bookings.services.abandonedCheckout;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.bookings.services.graphql.GraphQLCoroutinesClient;
import com.expedia.cars.utils.Navigation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import ma.C46469e;
import md0.CheckoutOptionInput;
import md0.ContextInput;
import md0.DateInput;
import md0.OfferTokenInput;
import md0.PropertyNaturalKeyInput;
import md0.PropertyRoomInput;
import md0.ax1;
import md0.j00;
import org.jetbrains.annotations.NotNull;
import p755xw.PropertyNaturalKey;
import ss.HomePrepareCheckoutMutation;
import us.HomePrepareCheckoutAction;

/* compiled from: PrepareCheckoutDataSource.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\b*\b\u0012\u0004\u0012\u00020\t0\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b*\b\u0012\u0004\u0012\u00020\r0\bH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u0013\u0010\u0010\u001a\u00020\n*\u00020\tH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0018\u001a\u00020\u0017*\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u001e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001e\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010!\u001a\u00020 H\u0096@¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSourceImpl;", "Lcom/expedia/bookings/services/abandonedCheckout/PrepareCheckoutDataSource;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "contextInputProvider", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "client", "<init>", "(Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;)V", "", "Lus/f0$c;", "Lmd0/ng2;", "toOfferTokenInputList", "(Ljava/util/List;)Ljava/util/List;", "Lus/f0$d;", "Lmd0/t13;", "toPropertyNaturalKeyInputList", "toOfferTokenInput", "(Lus/f0$c;)Lmd0/ng2;", "Lke/z;", "Lmd0/fc0;", "toDateInput", "(Lke/z;)Lmd0/fc0;", "Lxw/y2$c;", "Lmd0/u23;", "toPropertyRoomInput", "(Lxw/y2$c;)Lmd0/u23;", "", Navigation.CAR_SEARCH_PARAMS, "Lma/e;", "Lss/c$b;", "fetch", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lus/f0;", "homePrepareCheckoutAction", "prepareCheckout", "(Lus/f0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/expedia/bookings/services/graphql/BexApiContextInputProvider;", "Lcom/expedia/bookings/services/graphql/GraphQLCoroutinesClient;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PrepareCheckoutDataSourceImpl implements PrepareCheckoutDataSource {

    @NotNull
    private final GraphQLCoroutinesClient client;

    @NotNull
    private final BexApiContextInputProvider contextInputProvider;

    public PrepareCheckoutDataSourceImpl(@NotNull BexApiContextInputProvider contextInputProvider, @NotNull GraphQLCoroutinesClient client) {
        Intrinsics.checkNotNullParameter(contextInputProvider, "contextInputProvider");
        Intrinsics.checkNotNullParameter(client, "client");
        this.contextInputProvider = contextInputProvider;
        this.client = client;
    }

    private final DateInput toDateInput(Date date) {
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    private final OfferTokenInput toOfferTokenInput(HomePrepareCheckoutAction.OfferToken offerToken) {
        return new OfferTokenInput(offerToken.getOfferToken().getLineOfBusiness(), offerToken.getOfferToken().getToken());
    }

    private final List<OfferTokenInput> toOfferTokenInputList(List<HomePrepareCheckoutAction.OfferToken> list) {
        List<HomePrepareCheckoutAction.OfferToken> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(toOfferTokenInput((HomePrepareCheckoutAction.OfferToken) it.next()));
        }
        return arrayList;
    }

    private final List<PropertyNaturalKeyInput> toPropertyNaturalKeyInputList(List<HomePrepareCheckoutAction.PropertyNaturalKey> list) {
        List<HomePrepareCheckoutAction.PropertyNaturalKey> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (HomePrepareCheckoutAction.PropertyNaturalKey propertyNaturalKey : list2) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(propertyNaturalKey.getBusinessModelType());
            DateInput dateInput = toDateInput(propertyNaturalKey.getPropertyNaturalKey().getCheckIn().getDate());
            DateInput dateInput2 = toDateInput(propertyNaturalKey.getPropertyNaturalKey().getCheckOut().getDate());
            String id4 = propertyNaturalKey.getPropertyNaturalKey().getId();
            ax1 inventoryType = propertyNaturalKey.getPropertyNaturalKey().getInventoryType();
            AbstractC46506w0 abstractC46506w0M146519c2 = companion.m146519c(propertyNaturalKey.getPropertyNaturalKey().getNoCreditCard());
            String ratePlanId = propertyNaturalKey.getPropertyNaturalKey().getRatePlanId();
            String roomTypeId = propertyNaturalKey.getPropertyNaturalKey().getRoomTypeId();
            AbstractC46506w0 abstractC46506w0M146519c3 = companion.m146519c(propertyNaturalKey.getPropertyNaturalKey().getRatePlanType());
            List<PropertyNaturalKey.Room> listM265126j = propertyNaturalKey.getPropertyNaturalKey().m265126j();
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM265126j, 10));
            Iterator<T> it = listM265126j.iterator();
            while (it.hasNext()) {
                arrayList2.add(toPropertyRoomInput((PropertyNaturalKey.Room) it.next()));
            }
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            arrayList.add(new PropertyNaturalKeyInput(abstractC46506w0M146519c, dateInput, dateInput2, null, id4, inventoryType, null, null, null, abstractC46506w0M146519c2, companion2.m146519c(propertyNaturalKey.getPropertyNaturalKey().getPetsIncluded()), ratePlanId, abstractC46506w0M146519c3, arrayList2, roomTypeId, companion2.m146519c(propertyNaturalKey.getPropertyNaturalKey().getShoppingPath()), 456, null));
        }
        return arrayList;
    }

    private final PropertyRoomInput toPropertyRoomInput(PropertyNaturalKey.Room room) {
        return new PropertyRoomInput(room.m265132a(), room.getNumberOfAdults(), null, 4, null);
    }

    @Override // com.expedia.bookings.services.repo.EGNetworkDataSource
    public /* bridge */ /* synthetic */ Object fetch(Object obj, Continuation continuation) {
        return fetch((String) obj, (Continuation<? super C46469e<HomePrepareCheckoutMutation.Data>>) continuation);
    }

    @Override // com.expedia.bookings.services.abandonedCheckout.PrepareCheckoutDataSource
    public Object prepareCheckout(@NotNull HomePrepareCheckoutAction homePrepareCheckoutAction, @NotNull Continuation<? super C46469e<HomePrepareCheckoutMutation.Data>> continuation) {
        ArrayList arrayList;
        j00 j00Var;
        List<HomePrepareCheckoutAction.CheckoutOption> listM239201c = homePrepareCheckoutAction.m239201c();
        if (listM239201c != null) {
            List<HomePrepareCheckoutAction.CheckoutOption> list = listM239201c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (HomePrepareCheckoutAction.CheckoutOption checkoutOption : list) {
                j00[] j00VarArrM151886c = j00.INSTANCE.m151886c();
                int length = j00VarArrM151886c.length;
                int i14 = 0;
                while (true) {
                    if (i14 >= length) {
                        j00Var = null;
                        break;
                    }
                    j00Var = j00VarArrM151886c[i14];
                    if (Intrinsics.m123810e(j00Var.getRawValue(), checkoutOption.getCheckoutOptions().getType())) {
                        break;
                    }
                    i14++;
                }
                if (j00Var == null) {
                    j00Var = j00.f193266E;
                }
                arrayList.add(new CheckoutOptionInput(j00Var, checkoutOption.getCheckoutOptions().getValue()));
            }
        } else {
            arrayList = null;
        }
        ContextInput contextInput = this.contextInputProvider.getContextInput();
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(arrayList);
        List<HomePrepareCheckoutAction.OfferToken> listM239202d = homePrepareCheckoutAction.m239202d();
        return GraphQLCoroutinesClient.DefaultImpls.mutation$default(this.client, new HomePrepareCheckoutMutation(contextInput, abstractC46506w0M146519c, companion.m146519c(listM239202d != null ? toOfferTokenInputList(listM239202d) : null), companion.m146519c(toPropertyNaturalKeyInputList(homePrepareCheckoutAction.m239203e()))), null, null, continuation, 6, null);
    }

    public Object fetch(@NotNull String str, @NotNull Continuation<? super C46469e<HomePrepareCheckoutMutation.Data>> continuation) {
        return GraphQLCoroutinesClient.DefaultImpls.mutation$default(this.client, new HomePrepareCheckoutMutation(this.contextInputProvider.getContextInput(), null, null, null, 14, null), null, null, continuation, 6, null);
    }
}
