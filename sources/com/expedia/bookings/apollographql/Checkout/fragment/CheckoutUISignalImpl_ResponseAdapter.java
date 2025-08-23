package com.expedia.bookings.apollographql.Checkout.fragment;

import com.expedia.bookings.apollographql.Checkout.fragment.CheckoutDomainInfoImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal;
import com.expedia.bookings.apollographql.Checkout.fragment.SignalDetailImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.type.UISignal;
import com.expedia.bookings.apollographql.type.adapter.UISignal_ResponseAdapter;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CheckoutUISignalImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignalImpl_ResponseAdapter;", "", "<init>", "()V", "CheckoutUISignal", "DomainInfoList", "Payload", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CheckoutUISignalImpl_ResponseAdapter {

    @NotNull
    public static final CheckoutUISignalImpl_ResponseAdapter INSTANCE = new CheckoutUISignalImpl_ResponseAdapter();

    /* compiled from: CheckoutUISignalImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignalImpl_ResponseAdapter$CheckoutUISignal;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CheckoutUISignal implements InterfaceC46460a<com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal> {

        @NotNull
        public static final CheckoutUISignal INSTANCE = new CheckoutUISignal();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("signal", "domainInfoList", "payload");

        private CheckoutUISignal() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            UISignal uISignalFromJson = null;
            List list = null;
            List list2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    uISignalFromJson = UISignal_ResponseAdapter.INSTANCE.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(DomainInfoList.INSTANCE, true))).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        break;
                    }
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(Payload.INSTANCE, true))).fromJson(reader, customScalarAdapters);
                }
            }
            if (uISignalFromJson != null) {
                return new com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal(uISignalFromJson, list, list2);
            }
            C46471f.m146418a(reader, "signal");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.Checkout.fragment.CheckoutUISignal value) {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("signal");
            UISignal_ResponseAdapter.INSTANCE.toJson(writer, customScalarAdapters, value.getSignal());
            writer.mo193593r0("domainInfoList");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(DomainInfoList.INSTANCE, true))).toJson(writer, customScalarAdapters, value.getDomainInfoList());
            writer.mo193593r0("payload");
            C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(Payload.INSTANCE, true))).toJson(writer, customScalarAdapters, value.getPayload());
        }
    }

    /* compiled from: CheckoutUISignalImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignalImpl_ResponseAdapter$DomainInfoList;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$DomainInfoList;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$DomainInfoList;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$DomainInfoList;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DomainInfoList implements InterfaceC46460a<CheckoutUISignal.DomainInfoList> {

        @NotNull
        public static final DomainInfoList INSTANCE = new DomainInfoList();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private DomainInfoList() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public CheckoutUISignal.DomainInfoList fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            CheckoutDomainInfo checkoutDomainInfoFromJson = CheckoutDomainInfoImpl_ResponseAdapter.CheckoutDomainInfo.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new CheckoutUISignal.DomainInfoList(strFromJson, checkoutDomainInfoFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CheckoutUISignal.DomainInfoList value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            CheckoutDomainInfoImpl_ResponseAdapter.CheckoutDomainInfo.INSTANCE.toJson(writer, customScalarAdapters, value.getCheckoutDomainInfo());
        }
    }

    /* compiled from: CheckoutUISignalImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignalImpl_ResponseAdapter$Payload;", "Lma/a;", "Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$Payload;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$Payload;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/Checkout/fragment/CheckoutUISignal$Payload;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Payload implements InterfaceC46460a<CheckoutUISignal.Payload> {

        @NotNull
        public static final Payload INSTANCE = new Payload();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private Payload() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public CheckoutUISignal.Payload fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            reader.rewind();
            SignalDetail signalDetailFromJson = SignalDetailImpl_ResponseAdapter.SignalDetail.INSTANCE.fromJson(reader, customScalarAdapters);
            if (strFromJson != null) {
                return new CheckoutUISignal.Payload(strFromJson, signalDetailFromJson);
            }
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CheckoutUISignal.Payload value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            SignalDetailImpl_ResponseAdapter.SignalDetail.INSTANCE.toJson(writer, customScalarAdapters, value.getSignalDetail());
        }
    }

    private CheckoutUISignalImpl_ResponseAdapter() {
    }
}
