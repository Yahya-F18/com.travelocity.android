package com.expedia.bookings.apollographql.fragment;

import com.salesforce.marketingcloud.storage.p158db.C20311h;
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

/* compiled from: CoordinateObjectImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/CoordinateObjectImpl_ResponseAdapter;", "", "<init>", "()V", "CoordinateObject", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CoordinateObjectImpl_ResponseAdapter {

    @NotNull
    public static final CoordinateObjectImpl_ResponseAdapter INSTANCE = new CoordinateObjectImpl_ResponseAdapter();

    /* compiled from: CoordinateObjectImpl_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/CoordinateObjectImpl_ResponseAdapter$CoordinateObject;", "Lma/a;", "Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/fragment/CoordinateObject;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class CoordinateObject implements InterfaceC46460a<com.expedia.bookings.apollographql.fragment.CoordinateObject> {

        @NotNull
        public static final CoordinateObject INSTANCE = new CoordinateObject();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q(C20311h.a.f69492b, C20311h.a.f69493c);

        private CoordinateObject() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public com.expedia.bookings.apollographql.fragment.CoordinateObject fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Double dFromJson = null;
            Double dFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    dFromJson = C46463b.f186409c.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 1) {
                        break;
                    }
                    dFromJson2 = C46463b.f186409c.fromJson(reader, customScalarAdapters);
                }
            }
            if (dFromJson == null) {
                C46471f.m146418a(reader, C20311h.a.f69492b);
                throw new KotlinNothingValueException();
            }
            double dDoubleValue = dFromJson.doubleValue();
            if (dFromJson2 != null) {
                return new com.expedia.bookings.apollographql.fragment.CoordinateObject(dDoubleValue, dFromJson2.doubleValue());
            }
            C46471f.m146418a(reader, C20311h.a.f69493c);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull com.expedia.bookings.apollographql.fragment.CoordinateObject value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(C20311h.a.f69492b);
            InterfaceC46460a<Double> interfaceC46460a = C46463b.f186409c;
            interfaceC46460a.toJson(writer, customScalarAdapters, Double.valueOf(value.getLatitude()));
            writer.mo193593r0(C20311h.a.f69493c);
            interfaceC46460a.toJson(writer, customScalarAdapters, Double.valueOf(value.getLongitude()));
        }
    }

    private CoordinateObjectImpl_ResponseAdapter() {
    }
}
