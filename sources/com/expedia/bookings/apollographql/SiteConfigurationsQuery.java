package com.expedia.bookings.apollographql;

import com.expedia.bookings.apollographql.adapter.SiteConfigurationsQuery_ResponseAdapter;
import com.expedia.bookings.apollographql.adapter.SiteConfigurationsQuery_VariablesAdapter;
import com.expedia.bookings.apollographql.selections.SiteConfigurationsQuerySelections;
import com.expedia.bookings.apollographql.type.Query;
import com.expedia.bookings.apollographql.type.SiteConfigurationsRequestInput;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SiteConfigurationsQuery.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\t\b\u0086\b\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003*+)B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001f\u0010\tJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020\u00102\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b(\u0010\u001c¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery;", "Lma/y0;", "Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$Data;", "Lcom/expedia/bookings/apollographql/type/SiteConfigurationsRequestInput;", "requestInput", "<init>", "(Lcom/expedia/bookings/apollographql/type/SiteConfigurationsRequestInput;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "component1", "()Lcom/expedia/bookings/apollographql/type/SiteConfigurationsRequestInput;", "copy", "(Lcom/expedia/bookings/apollographql/type/SiteConfigurationsRequestInput;)Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/type/SiteConfigurationsRequestInput;", "getRequestInput", "Companion", "Data", "SiteConfiguration", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SiteConfigurationsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String OPERATION_ID = "bfbbe34bec5c21d72fdb0ce521da6e7aaba542689ed8869f227f3eadf5cf607c";

    @NotNull
    public static final String OPERATION_NAME = "siteConfigurations";

    @NotNull
    private final SiteConfigurationsRequestInput requestInput;

    /* compiled from: SiteConfigurationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$Companion;", "", "<init>", "()V", "OPERATION_ID", "", "OPERATION_DOCUMENT", "getOPERATION_DOCUMENT", "()Ljava/lang/String;", "OPERATION_NAME", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final String getOPERATION_DOCUMENT() {
            return "query siteConfigurations($requestInput: SiteConfigurationsRequestInput!) { siteConfigurations(request: $requestInput) { __typename siteId eapid tpid domain } }";
        }

        private Companion() {
        }
    }

    /* compiled from: SiteConfigurationsQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ \u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0016\u001a\u0004\b\u0017\u0010\b¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$Data;", "Lma/y0$a;", "", "Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$SiteConfiguration;", SiteConfigurationsQuery.OPERATION_NAME, "<init>", "(Ljava/util/List;)V", "component1", "()Ljava/util/List;", "copy", "(Ljava/util/List;)Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$Data;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getSiteConfigurations", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        @NotNull
        private final List<SiteConfiguration> siteConfigurations;

        public Data(@NotNull List<SiteConfiguration> siteConfigurations) {
            Intrinsics.checkNotNullParameter(siteConfigurations, "siteConfigurations");
            this.siteConfigurations = siteConfigurations;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Data copy$default(Data data, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                list = data.siteConfigurations;
            }
            return data.copy(list);
        }

        @NotNull
        public final List<SiteConfiguration> component1() {
            return this.siteConfigurations;
        }

        @NotNull
        public final Data copy(@NotNull List<SiteConfiguration> siteConfigurations) {
            Intrinsics.checkNotNullParameter(siteConfigurations, "siteConfigurations");
            return new Data(siteConfigurations);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.siteConfigurations, ((Data) other).siteConfigurations);
        }

        @NotNull
        public final List<SiteConfiguration> getSiteConfigurations() {
            return this.siteConfigurations;
        }

        public int hashCode() {
            return this.siteConfigurations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(siteConfigurations=" + this.siteConfigurations + ")";
        }
    }

    /* compiled from: SiteConfigurationsQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/SiteConfigurationsQuery$SiteConfiguration;", "", "__typename", "", "siteId", "", "eapid", "tpid", "domain", "<init>", "(Ljava/lang/String;IIILjava/lang/String;)V", "get__typename", "()Ljava/lang/String;", "getSiteId", "()I", "getEapid", "getTpid", "getDomain", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class SiteConfiguration {

        @NotNull
        private final String __typename;

        @NotNull
        private final String domain;
        private final int eapid;
        private final int siteId;
        private final int tpid;

        public SiteConfiguration(@NotNull String __typename, int i14, int i15, int i16, @NotNull String domain) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(domain, "domain");
            this.__typename = __typename;
            this.siteId = i14;
            this.eapid = i15;
            this.tpid = i16;
            this.domain = domain;
        }

        public static /* synthetic */ SiteConfiguration copy$default(SiteConfiguration siteConfiguration, String str, int i14, int i15, int i16, String str2, int i17, Object obj) {
            if ((i17 & 1) != 0) {
                str = siteConfiguration.__typename;
            }
            if ((i17 & 2) != 0) {
                i14 = siteConfiguration.siteId;
            }
            if ((i17 & 4) != 0) {
                i15 = siteConfiguration.eapid;
            }
            if ((i17 & 8) != 0) {
                i16 = siteConfiguration.tpid;
            }
            if ((i17 & 16) != 0) {
                str2 = siteConfiguration.domain;
            }
            String str3 = str2;
            int i18 = i15;
            return siteConfiguration.copy(str, i14, i18, i16, str3);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final int getSiteId() {
            return this.siteId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getEapid() {
            return this.eapid;
        }

        /* renamed from: component4, reason: from getter */
        public final int getTpid() {
            return this.tpid;
        }

        @NotNull
        /* renamed from: component5, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        @NotNull
        public final SiteConfiguration copy(@NotNull String __typename, int siteId, int eapid, int tpid, @NotNull String domain) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(domain, "domain");
            return new SiteConfiguration(__typename, siteId, eapid, tpid, domain);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SiteConfiguration)) {
                return false;
            }
            SiteConfiguration siteConfiguration = (SiteConfiguration) other;
            return Intrinsics.m123810e(this.__typename, siteConfiguration.__typename) && this.siteId == siteConfiguration.siteId && this.eapid == siteConfiguration.eapid && this.tpid == siteConfiguration.tpid && Intrinsics.m123810e(this.domain, siteConfiguration.domain);
        }

        @NotNull
        public final String getDomain() {
            return this.domain;
        }

        public final int getEapid() {
            return this.eapid;
        }

        public final int getSiteId() {
            return this.siteId;
        }

        public final int getTpid() {
            return this.tpid;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (((((((this.__typename.hashCode() * 31) + Integer.hashCode(this.siteId)) * 31) + Integer.hashCode(this.eapid)) * 31) + Integer.hashCode(this.tpid)) * 31) + this.domain.hashCode();
        }

        @NotNull
        public String toString() {
            return "SiteConfiguration(__typename=" + this.__typename + ", siteId=" + this.siteId + ", eapid=" + this.eapid + ", tpid=" + this.tpid + ", domain=" + this.domain + ")";
        }
    }

    public SiteConfigurationsQuery(@NotNull SiteConfigurationsRequestInput requestInput) {
        Intrinsics.checkNotNullParameter(requestInput, "requestInput");
        this.requestInput = requestInput;
    }

    public static /* synthetic */ SiteConfigurationsQuery copy$default(SiteConfigurationsQuery siteConfigurationsQuery, SiteConfigurationsRequestInput siteConfigurationsRequestInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            siteConfigurationsRequestInput = siteConfigurationsQuery.requestInput;
        }
        return siteConfigurationsQuery.copy(siteConfigurationsRequestInput);
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(SiteConfigurationsQuery_ResponseAdapter.Data.INSTANCE, false, 1, null);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SiteConfigurationsRequestInput getRequestInput() {
        return this.requestInput;
    }

    @NotNull
    public final SiteConfigurationsQuery copy(@NotNull SiteConfigurationsRequestInput requestInput) {
        Intrinsics.checkNotNullParameter(requestInput, "requestInput");
        return new SiteConfigurationsQuery(requestInput);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String document() {
        return INSTANCE.getOPERATION_DOCUMENT();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SiteConfigurationsQuery) && Intrinsics.m123810e(this.requestInput, ((SiteConfigurationsQuery) other).requestInput);
    }

    @NotNull
    public final SiteConfigurationsRequestInput getRequestInput() {
        return this.requestInput;
    }

    public int hashCode() {
        return this.requestInput.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return OPERATION_ID;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return OPERATION_NAME;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", Query.INSTANCE.getType()).m146486e(SiteConfigurationsQuerySelections.INSTANCE.get__root()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SiteConfigurationsQuery_VariablesAdapter.INSTANCE.serializeVariables(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SiteConfigurationsQuery(requestInput=" + this.requestInput + ")";
    }
}
