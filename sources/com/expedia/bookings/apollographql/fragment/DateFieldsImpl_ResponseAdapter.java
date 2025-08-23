package com.expedia.bookings.apollographql.fragment;

import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DateFieldsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/DateFieldsImpl_ResponseAdapter;", "", "<init>", "()V", "DateFields", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class DateFieldsImpl_ResponseAdapter {

    @NotNull
    public static final DateFieldsImpl_ResponseAdapter INSTANCE = new DateFieldsImpl_ResponseAdapter();

    /* compiled from: DateFieldsImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/DateFieldsImpl_ResponseAdapter$DateFields;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/DateFields;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/DateFields;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/DateFields;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DateFields implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.DateFields> {

        @NotNull
        public static final DateFields INSTANCE = new DateFields();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("day", "month", "year");

        private DateFields() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.DateFields fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Integer numFromJson = null;
            Integer numFromJson2 = null;
            Integer numFromJson3 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 2) {
                        break;
                    }
                    numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                }
            }
            if (numFromJson == null) {
                C46471f.m146418a(reader, "day");
                throw new KotlinNothingValueException();
            }
            int iIntValue = numFromJson.intValue();
            if (numFromJson2 == null) {
                C46471f.m146418a(reader, "month");
                throw new KotlinNothingValueException();
            }
            int iIntValue2 = numFromJson2.intValue();
            if (numFromJson3 != null) {
                return new com.expedia.bookings.apollographql.fragment.DateFields(iIntValue, iIntValue2, numFromJson3.intValue());
            }
            C46471f.m146418a(reader, "year");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.DateFields value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("day");
            InterfaceC46460a<Integer> interfaceC46460a = C46463b.f186408b;
            interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getDay()));
            writer.mo193593r0("month");
            interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getMonth()));
            writer.mo193593r0("year");
            interfaceC46460a.toJson(writer, customScalarAdapters, Integer.valueOf(value.getYear()));
        }
    }

    private DateFieldsImpl_ResponseAdapter() {
    }
}
