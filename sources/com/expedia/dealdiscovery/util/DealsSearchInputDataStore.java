package com.expedia.dealdiscovery.util;

import com.expedia.bookings.androidcommon.utils.PersistenceProvider;
import com.google.gson.C19427e;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import ma.AbstractC46506w0;
import md0.TravelerDetailsInput;
import md0.fp3;
import org.jetbrains.annotations.NotNull;
import yw1.DealDiscoveryResultInput;

/* compiled from: DealsSearchInputDataStore.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0016B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0013\u0010\n\u001a\u00020\t*\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\b*\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\t¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore;", "", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "persistenceProvider", "Lcom/google/gson/e;", "gson", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;Lcom/google/gson/e;)V", "Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore$DealDiscoveryResultInputCache;", "Lyw1/d;", "toInputModel", "(Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore$DealDiscoveryResultInputCache;)Lyw1/d;", "toCacheModel", "(Lyw1/d;)Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore$DealDiscoveryResultInputCache;", "searchCriteriaInput", "", "saveSearchInput", "(Lyw1/d;)V", "retrieveSearchInput", "()Lyw1/d;", "Lcom/expedia/bookings/androidcommon/utils/PersistenceProvider;", "Lcom/google/gson/e;", "Companion", "DealDiscoveryResultInputCache", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class DealsSearchInputDataStore {

    @NotNull
    public static final String DEALS_SEARCH_INPUT_CACHE_KEY = "DEALS_SEARCH_INPUT_CACHE_KEY";

    @NotNull
    private final C19427e gson;

    @NotNull
    private final PersistenceProvider persistenceProvider;
    public static final int $stable = 8;

    /* compiled from: DealsSearchInputDataStore.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0082\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u001f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J%\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore$DealDiscoveryResultInputCache;", "", "originAirportCode", "", "travelers", "", "Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore$DealDiscoveryResultInputCache$TravelerDetailsInputCache;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getOriginAirportCode", "()Ljava/lang/String;", "getTravelers", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "TravelerDetailsInputCache", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class DealDiscoveryResultInputCache {
        private final String originAirportCode;

        @NotNull
        private final List<TravelerDetailsInputCache> travelers;

        /* compiled from: DealsSearchInputDataStore.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J$\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore$DealDiscoveryResultInputCache$TravelerDetailsInputCache;", "", "age", "", "travelerDetailsType", "", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getAge", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTravelerDetailsType", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/expedia/dealdiscovery/util/DealsSearchInputDataStore$DealDiscoveryResultInputCache$TravelerDetailsInputCache;", "equals", "", "other", "hashCode", "toString", "deal-discovery_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class TravelerDetailsInputCache {
            public static final int $stable = 0;
            private final Integer age;

            @NotNull
            private final String travelerDetailsType;

            public TravelerDetailsInputCache(Integer num, @NotNull String travelerDetailsType) {
                Intrinsics.checkNotNullParameter(travelerDetailsType, "travelerDetailsType");
                this.age = num;
                this.travelerDetailsType = travelerDetailsType;
            }

            public static /* synthetic */ TravelerDetailsInputCache copy$default(TravelerDetailsInputCache travelerDetailsInputCache, Integer num, String str, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    num = travelerDetailsInputCache.age;
                }
                if ((i14 & 2) != 0) {
                    str = travelerDetailsInputCache.travelerDetailsType;
                }
                return travelerDetailsInputCache.copy(num, str);
            }

            /* renamed from: component1, reason: from getter */
            public final Integer getAge() {
                return this.age;
            }

            @NotNull
            /* renamed from: component2, reason: from getter */
            public final String getTravelerDetailsType() {
                return this.travelerDetailsType;
            }

            @NotNull
            public final TravelerDetailsInputCache copy(Integer age, @NotNull String travelerDetailsType) {
                Intrinsics.checkNotNullParameter(travelerDetailsType, "travelerDetailsType");
                return new TravelerDetailsInputCache(age, travelerDetailsType);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof TravelerDetailsInputCache)) {
                    return false;
                }
                TravelerDetailsInputCache travelerDetailsInputCache = (TravelerDetailsInputCache) other;
                return Intrinsics.m123810e(this.age, travelerDetailsInputCache.age) && Intrinsics.m123810e(this.travelerDetailsType, travelerDetailsInputCache.travelerDetailsType);
            }

            public final Integer getAge() {
                return this.age;
            }

            @NotNull
            public final String getTravelerDetailsType() {
                return this.travelerDetailsType;
            }

            public int hashCode() {
                Integer num = this.age;
                return ((num == null ? 0 : num.hashCode()) * 31) + this.travelerDetailsType.hashCode();
            }

            @NotNull
            public String toString() {
                return "TravelerDetailsInputCache(age=" + this.age + ", travelerDetailsType=" + this.travelerDetailsType + ")";
            }
        }

        public DealDiscoveryResultInputCache(String str, @NotNull List<TravelerDetailsInputCache> travelers) {
            Intrinsics.checkNotNullParameter(travelers, "travelers");
            this.originAirportCode = str;
            this.travelers = travelers;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DealDiscoveryResultInputCache copy$default(DealDiscoveryResultInputCache dealDiscoveryResultInputCache, String str, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = dealDiscoveryResultInputCache.originAirportCode;
            }
            if ((i14 & 2) != 0) {
                list = dealDiscoveryResultInputCache.travelers;
            }
            return dealDiscoveryResultInputCache.copy(str, list);
        }

        /* renamed from: component1, reason: from getter */
        public final String getOriginAirportCode() {
            return this.originAirportCode;
        }

        @NotNull
        public final List<TravelerDetailsInputCache> component2() {
            return this.travelers;
        }

        @NotNull
        public final DealDiscoveryResultInputCache copy(String originAirportCode, @NotNull List<TravelerDetailsInputCache> travelers) {
            Intrinsics.checkNotNullParameter(travelers, "travelers");
            return new DealDiscoveryResultInputCache(originAirportCode, travelers);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DealDiscoveryResultInputCache)) {
                return false;
            }
            DealDiscoveryResultInputCache dealDiscoveryResultInputCache = (DealDiscoveryResultInputCache) other;
            return Intrinsics.m123810e(this.originAirportCode, dealDiscoveryResultInputCache.originAirportCode) && Intrinsics.m123810e(this.travelers, dealDiscoveryResultInputCache.travelers);
        }

        public final String getOriginAirportCode() {
            return this.originAirportCode;
        }

        @NotNull
        public final List<TravelerDetailsInputCache> getTravelers() {
            return this.travelers;
        }

        public int hashCode() {
            String str = this.originAirportCode;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.travelers.hashCode();
        }

        @NotNull
        public String toString() {
            return "DealDiscoveryResultInputCache(originAirportCode=" + this.originAirportCode + ", travelers=" + this.travelers + ")";
        }
    }

    public DealsSearchInputDataStore(@NotNull PersistenceProvider persistenceProvider, @NotNull C19427e gson) {
        Intrinsics.checkNotNullParameter(persistenceProvider, "persistenceProvider");
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.persistenceProvider = persistenceProvider;
        this.gson = gson;
    }

    private final DealDiscoveryResultInputCache toCacheModel(DealDiscoveryResultInput dealDiscoveryResultInput) {
        String strM146515a = dealDiscoveryResultInput.m270726d().m146515a();
        List<TravelerDetailsInput> listM270728f = dealDiscoveryResultInput.m270728f();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM270728f, 10));
        for (TravelerDetailsInput travelerDetailsInput : listM270728f) {
            arrayList.add(new DealDiscoveryResultInputCache.TravelerDetailsInputCache(travelerDetailsInput.m149000a().m146515a(), travelerDetailsInput.getType().getRawValue()));
        }
        return new DealDiscoveryResultInputCache(strM146515a, arrayList);
    }

    private final DealDiscoveryResultInput toInputModel(DealDiscoveryResultInputCache dealDiscoveryResultInputCache) {
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(dealDiscoveryResultInputCache.getOriginAirportCode());
        List<DealDiscoveryResultInputCache.TravelerDetailsInputCache> travelers = dealDiscoveryResultInputCache.getTravelers();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(travelers, 10));
        for (DealDiscoveryResultInputCache.TravelerDetailsInputCache travelerDetailsInputCache : travelers) {
            arrayList.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(travelerDetailsInputCache.getAge()), fp3.valueOf(travelerDetailsInputCache.getTravelerDetailsType())));
        }
        return new DealDiscoveryResultInput(abstractC46506w0M146519c, null, arrayList, null, 10, null);
    }

    public final DealDiscoveryResultInput retrieveSearchInput() {
        String string$default = PersistenceProvider.DefaultImpls.getString$default(this.persistenceProvider, DEALS_SEARCH_INPUT_CACHE_KEY, null, 2, null);
        if (StringsKt.m130339n0(string$default)) {
            return null;
        }
        try {
            Object objM53906l = this.gson.m53906l(string$default, DealDiscoveryResultInputCache.class);
            Intrinsics.checkNotNullExpressionValue(objM53906l, "fromJson(...)");
            return toInputModel((DealDiscoveryResultInputCache) objM53906l);
        } catch (JsonSyntaxException unused) {
            this.persistenceProvider.removeKey(DEALS_SEARCH_INPUT_CACHE_KEY);
            return null;
        }
    }

    public final void saveSearchInput(@NotNull DealDiscoveryResultInput searchCriteriaInput) {
        Intrinsics.checkNotNullParameter(searchCriteriaInput, "searchCriteriaInput");
        String strM53917x = this.gson.m53917x(toCacheModel(searchCriteriaInput));
        PersistenceProvider persistenceProvider = this.persistenceProvider;
        Intrinsics.m123812g(strM53917x);
        persistenceProvider.putString(DEALS_SEARCH_INPUT_CACHE_KEY, strM53917x);
    }
}
