package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.fragment.PriceLineHeadingImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.PriceLineTextImpl_ResponseAdapter;
import com.expedia.bookings.apollographql.fragment.PricePresentationLineItemEntry;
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
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PricePresentationLineItemEntryImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntryImpl_ResponseAdapter;", "", "<init>", "()V", "PricePresentationLineItemEntry", "PrimaryMessage", "SecondaryMessage", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PricePresentationLineItemEntryImpl_ResponseAdapter {

    @NotNull
    public static final PricePresentationLineItemEntryImpl_ResponseAdapter INSTANCE = new PricePresentationLineItemEntryImpl_ResponseAdapter();

    /* compiled from: PricePresentationLineItemEntryImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntryImpl_ResponseAdapter$PricePresentationLineItemEntry;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PricePresentationLineItemEntry implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.PricePresentationLineItemEntry> {

        @NotNull
        public static final PricePresentationLineItemEntry INSTANCE = new PricePresentationLineItemEntry();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("primaryMessage", "secondaryMessages");

        private PricePresentationLineItemEntry() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.PricePresentationLineItemEntry fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PricePresentationLineItemEntry.PrimaryMessage primaryMessage = null;
            List listFromJson = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    primaryMessage = (PricePresentationLineItemEntry.PrimaryMessage) C46463b.m146339c(PrimaryMessage.INSTANCE, true).fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    listFromJson = C46463b.m146337a(C46463b.m146339c(SecondaryMessage.INSTANCE, true)).fromJson(reader, customScalarAdapters);
                }
            }
            if (primaryMessage == null) {
                C46471f.m146418a(reader, "primaryMessage");
                throw new KotlinNothingValueException();
            }
            if (listFromJson != null) {
                return new com.expedia.bookings.apollographql.fragment.PricePresentationLineItemEntry(primaryMessage, listFromJson);
            }
            C46471f.m146418a(reader, "secondaryMessages");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.PricePresentationLineItemEntry value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("primaryMessage");
            C46463b.m146339c(PrimaryMessage.INSTANCE, true).toJson(writer, customScalarAdapters, value.getPrimaryMessage());
            writer.mo193593r0("secondaryMessages");
            C46463b.m146337a(C46463b.m146339c(SecondaryMessage.INSTANCE, true)).toJson(writer, customScalarAdapters, value.getSecondaryMessages());
        }
    }

    /* compiled from: PricePresentationLineItemEntryImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntryImpl_ResponseAdapter$PrimaryMessage;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$PrimaryMessage;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PrimaryMessage implements InterfaceC46460a<PricePresentationLineItemEntry.PrimaryMessage> {

        @NotNull
        public static final PrimaryMessage INSTANCE = new PrimaryMessage();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private PrimaryMessage() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PricePresentationLineItemEntry.PrimaryMessage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            PriceLineText priceLineTextFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PriceLineHeading priceLineHeadingFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("PriceLineText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                priceLineTextFromJson = PriceLineTextImpl_ResponseAdapter.PriceLineText.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                priceLineTextFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("PriceLineHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                priceLineHeadingFromJson = PriceLineHeadingImpl_ResponseAdapter.PriceLineHeading.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new PricePresentationLineItemEntry.PrimaryMessage(strFromJson, priceLineTextFromJson, priceLineHeadingFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PricePresentationLineItemEntry.PrimaryMessage value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getPriceLineText() != null) {
                PriceLineTextImpl_ResponseAdapter.PriceLineText.INSTANCE.toJson(writer, customScalarAdapters, value.getPriceLineText());
            }
            if (value.getPriceLineHeading() != null) {
                PriceLineHeadingImpl_ResponseAdapter.PriceLineHeading.INSTANCE.toJson(writer, customScalarAdapters, value.getPriceLineHeading());
            }
        }
    }

    /* compiled from: PricePresentationLineItemEntryImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntryImpl_ResponseAdapter$SecondaryMessage;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$SecondaryMessage;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$SecondaryMessage;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/PricePresentationLineItemEntry$SecondaryMessage;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SecondaryMessage implements InterfaceC46460a<PricePresentationLineItemEntry.SecondaryMessage> {

        @NotNull
        public static final SecondaryMessage INSTANCE = new SecondaryMessage();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

        private SecondaryMessage() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public PricePresentationLineItemEntry.SecondaryMessage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            PriceLineText priceLineTextFromJson;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            PriceLineHeading priceLineHeadingFromJson = null;
            String strFromJson = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
            if (strFromJson == null) {
                throw new IllegalStateException("__typename was not found");
            }
            if (C46487n.m146445c(C46487n.m146453k("PriceLineText"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                priceLineTextFromJson = PriceLineTextImpl_ResponseAdapter.PriceLineText.INSTANCE.fromJson(reader, customScalarAdapters);
            } else {
                priceLineTextFromJson = null;
            }
            if (C46487n.m146445c(C46487n.m146453k("PriceLineHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
                reader.rewind();
                priceLineHeadingFromJson = PriceLineHeadingImpl_ResponseAdapter.PriceLineHeading.INSTANCE.fromJson(reader, customScalarAdapters);
            }
            return new PricePresentationLineItemEntry.SecondaryMessage(strFromJson, priceLineTextFromJson, priceLineHeadingFromJson);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PricePresentationLineItemEntry.SecondaryMessage value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
            if (value.getPriceLineText() != null) {
                PriceLineTextImpl_ResponseAdapter.PriceLineText.INSTANCE.toJson(writer, customScalarAdapters, value.getPriceLineText());
            }
            if (value.getPriceLineHeading() != null) {
                PriceLineHeadingImpl_ResponseAdapter.PriceLineHeading.INSTANCE.toJson(writer, customScalarAdapters, value.getPriceLineHeading());
            }
        }
    }

    private PricePresentationLineItemEntryImpl_ResponseAdapter() {
    }
}
