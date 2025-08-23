package com.expedia.bookings.apollographql.adapter;

import com.expedia.bookings.apollographql.DestinationTravelGuideQuery;
import com.expedia.destination.utils.ConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DestinationTravelGuideQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/DestinationTravelGuideQuery_ResponseAdapter;", "", "<init>", "()V", "Data", "DestinationInsights", ConstantsKt.PAGE_ID, "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DestinationTravelGuideQuery_ResponseAdapter {

    @NotNull
    public static final DestinationTravelGuideQuery_ResponseAdapter INSTANCE = new DestinationTravelGuideQuery_ResponseAdapter();

    /* compiled from: DestinationTravelGuideQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/DestinationTravelGuideQuery_ResponseAdapter$Data;", "Lma/a;", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$Data;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$Data;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$Data;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Data implements InterfaceC46460a<DestinationTravelGuideQuery.Data> {

        @NotNull
        public static final Data INSTANCE = new Data();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("destinationInsights");

        private Data() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public DestinationTravelGuideQuery.Data fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            DestinationTravelGuideQuery.DestinationInsights destinationInsights = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                destinationInsights = (DestinationTravelGuideQuery.DestinationInsights) C46463b.m146340d(DestinationInsights.INSTANCE, false, 1, null).fromJson(reader, customScalarAdapters);
            }
            if (destinationInsights != null) {
                return new DestinationTravelGuideQuery.Data(destinationInsights);
            }
            C46471f.m146418a(reader, "destinationInsights");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationTravelGuideQuery.Data value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("destinationInsights");
            C46463b.m146340d(DestinationInsights.INSTANCE, false, 1, null).toJson(writer, customScalarAdapters, value.getDestinationInsights());
        }
    }

    /* compiled from: DestinationTravelGuideQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/DestinationTravelGuideQuery_ResponseAdapter$DestinationInsights;", "Lma/a;", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$DestinationInsights;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DestinationInsights implements InterfaceC46460a<DestinationTravelGuideQuery.DestinationInsights> {

        @NotNull
        public static final DestinationInsights INSTANCE = new DestinationInsights();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("travelGuide");

        private DestinationInsights() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public DestinationTravelGuideQuery.DestinationInsights fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            DestinationTravelGuideQuery.TravelGuide travelGuide = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                travelGuide = (DestinationTravelGuideQuery.TravelGuide) C46463b.m146338b(C46463b.m146340d(TravelGuide.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            return new DestinationTravelGuideQuery.DestinationInsights(travelGuide);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationTravelGuideQuery.DestinationInsights value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("travelGuide");
            C46463b.m146338b(C46463b.m146340d(TravelGuide.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getTravelGuide());
        }
    }

    /* compiled from: DestinationTravelGuideQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/DestinationTravelGuideQuery_ResponseAdapter$TravelGuide;", "Lma/a;", "Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$TravelGuide;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$TravelGuide;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/DestinationTravelGuideQuery$TravelGuide;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class TravelGuide implements InterfaceC46460a<DestinationTravelGuideQuery.TravelGuide> {

        @NotNull
        public static final TravelGuide INSTANCE = new TravelGuide();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e("url");

        private TravelGuide() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public DestinationTravelGuideQuery.TravelGuide fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            String str = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            }
            return new DestinationTravelGuideQuery.TravelGuide(str);
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DestinationTravelGuideQuery.TravelGuide value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("url");
            C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getUrl());
        }
    }

    private DestinationTravelGuideQuery_ResponseAdapter() {
    }
}
