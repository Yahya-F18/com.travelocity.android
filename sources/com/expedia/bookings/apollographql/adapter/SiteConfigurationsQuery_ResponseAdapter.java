package com.expedia.bookings.apollographql.adapter;

import com.expedia.bookings.apollographql.SiteConfigurationsQuery;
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

/* compiled from: SiteConfigurationsQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SiteConfigurationsQuery_ResponseAdapter;", "", "<init>", "()V", "Data", "SiteConfiguration", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SiteConfigurationsQuery_ResponseAdapter {

    @NotNull
    public static final SiteConfigurationsQuery_ResponseAdapter INSTANCE = new SiteConfigurationsQuery_ResponseAdapter();

    /* compiled from: SiteConfigurationsQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SiteConfigurationsQuery_ResponseAdapter$Data;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$Data;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$Data;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$Data;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Data implements InterfaceC46460a<SiteConfigurationsQuery.Data> {

        @NotNull
        public static final Data INSTANCE = new Data();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41062e.m123518e(SiteConfigurationsQuery.OPERATION_NAME);

        private Data() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SiteConfigurationsQuery.Data fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            List listM146458a = null;
            while (reader.selectName(RESPONSE_NAMES) == 0) {
                listM146458a = C46463b.m146337a(C46463b.m146340d(SiteConfiguration.INSTANCE, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
            if (listM146458a != null) {
                return new SiteConfigurationsQuery.Data(listM146458a);
            }
            C46471f.m146418a(reader, SiteConfigurationsQuery.OPERATION_NAME);
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SiteConfigurationsQuery.Data value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0(SiteConfigurationsQuery.OPERATION_NAME);
            C46463b.m146337a(C46463b.m146340d(SiteConfiguration.INSTANCE, false, 1, null)).toJson(writer, customScalarAdapters, value.getSiteConfigurations());
        }
    }

    /* compiled from: SiteConfigurationsQuery_ResponseAdapter.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/adapter/SiteConfigurationsQuery_ResponseAdapter$SiteConfiguration;", "Lma/a;", "Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$SiteConfiguration;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", "fromJson", "(Lqa/f;Lma/c0;)Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$SiteConfiguration;", "Lqa/g;", "writer", "value", "", "toJson", "(Lqa/g;Lma/c0;Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$SiteConfiguration;)V", "", "", "RESPONSE_NAMES", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SiteConfiguration implements InterfaceC46460a<SiteConfigurationsQuery.SiteConfiguration> {

        @NotNull
        public static final SiteConfiguration INSTANCE = new SiteConfiguration();

        @NotNull
        private static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "siteId", "eapid", "tpid", "domain");

        private SiteConfiguration() {
        }

        @NotNull
        public final List<String> getRESPONSE_NAMES() {
            return RESPONSE_NAMES;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // ma.InterfaceC46460a
        @NotNull
        public SiteConfigurationsQuery.SiteConfiguration fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
            Integer num;
            Intrinsics.checkNotNullParameter(reader, "reader");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Integer numFromJson = null;
            Integer numFromJson2 = null;
            String strFromJson = null;
            Integer numFromJson3 = null;
            String strFromJson2 = null;
            while (true) {
                int iSelectName = reader.selectName(RESPONSE_NAMES);
                if (iSelectName == 0) {
                    num = numFromJson2;
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 1) {
                    numFromJson = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 2) {
                    numFromJson2 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                } else if (iSelectName == 3) {
                    num = numFromJson2;
                    numFromJson3 = C46463b.f186408b.fromJson(reader, customScalarAdapters);
                } else {
                    if (iSelectName != 4) {
                        break;
                    }
                    num = numFromJson2;
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                }
                numFromJson2 = num;
            }
            Integer num2 = numFromJson2;
            if (strFromJson == null) {
                C46471f.m146418a(reader, "__typename");
                throw new KotlinNothingValueException();
            }
            if (numFromJson == null) {
                C46471f.m146418a(reader, "siteId");
                throw new KotlinNothingValueException();
            }
            Integer num3 = numFromJson3;
            int iIntValue = numFromJson.intValue();
            if (num2 == null) {
                C46471f.m146418a(reader, "eapid");
                throw new KotlinNothingValueException();
            }
            int iIntValue2 = num2.intValue();
            if (num3 == null) {
                C46471f.m146418a(reader, "tpid");
                throw new KotlinNothingValueException();
            }
            int iIntValue3 = num3.intValue();
            if (strFromJson2 != null) {
                return new SiteConfigurationsQuery.SiteConfiguration(strFromJson, iIntValue, iIntValue2, iIntValue3, strFromJson2);
            }
            C46471f.m146418a(reader, "domain");
            throw new KotlinNothingValueException();
        }

        @Override // ma.InterfaceC46460a
        public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SiteConfigurationsQuery.SiteConfiguration value) throws IOException {
            Intrinsics.checkNotNullParameter(writer, "writer");
            Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
            Intrinsics.checkNotNullParameter(value, "value");
            writer.mo193593r0("__typename");
            InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
            interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
            writer.mo193593r0("siteId");
            InterfaceC46460a<Integer> interfaceC46460a2 = C46463b.f186408b;
            interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getSiteId()));
            writer.mo193593r0("eapid");
            interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getEapid()));
            writer.mo193593r0("tpid");
            interfaceC46460a2.toJson(writer, customScalarAdapters, Integer.valueOf(value.getTpid()));
            writer.mo193593r0("domain");
            interfaceC46460a.toJson(writer, customScalarAdapters, value.getDomain());
        }
    }

    private SiteConfigurationsQuery_ResponseAdapter() {
    }
}
