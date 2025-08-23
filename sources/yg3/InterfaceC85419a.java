package yg3;

import a40.TravelContentTextQuery;
import ah3.EnumC1008a;
import bt2.EnumC7011i;
import com.expedia.bookings.androidcommon.uilistitem.SearchEntryLobItem;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh3.CollectionCarouselConfig;
import fo.CollectionLodgingCarouselComponentLoadQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertySearchCriteriaInput;
import org.jetbrains.annotations.NotNull;
import p046bu.DiscoveryFlightCollectionQuery;
import p046bu.DiscoveryPackageCollectionQuery;
import uz2.AbstractC76863d;
import xs2.EnumC83959j;

/* compiled from: MerchandisingComponent.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001:\u000b\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u000b\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, m122960d2 = {"Lyg3/a;", "", "", "getComponentId", "()Ljava/lang/String;", "componentId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "j", "i", "g", "e", "k", PhoneLaunchActivity.TAG, "h", "Lyg3/a$a;", "Lyg3/a$b;", "Lyg3/a$c;", "Lyg3/a$d;", "Lyg3/a$e;", "Lyg3/a$f;", "Lyg3/a$g;", "Lyg3/a$h;", "Lyg3/a$i;", "Lyg3/a$j;", "Lyg3/a$k;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yg3.a */
/* loaded from: classes6.dex */
public interface InterfaceC85419a {

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lyg3/a$e;", "Lyg3/a;", "", "componentId", "Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", "searchEntryLobItem", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", "Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", "()Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$e, reason: from toString */
    public static final /* data */ class LobSelector implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final SearchEntryLobItem searchEntryLobItem;

        /* JADX WARN: Multi-variable type inference failed */
        public LobSelector() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final SearchEntryLobItem getSearchEntryLobItem() {
            return this.searchEntryLobItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LobSelector)) {
                return false;
            }
            LobSelector lobSelector = (LobSelector) other;
            return Intrinsics.m123810e(this.componentId, lobSelector.componentId) && Intrinsics.m123810e(this.searchEntryLobItem, lobSelector.searchEntryLobItem);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            int iHashCode = this.componentId.hashCode() * 31;
            SearchEntryLobItem searchEntryLobItem = this.searchEntryLobItem;
            return iHashCode + (searchEntryLobItem == null ? 0 : searchEntryLobItem.hashCode());
        }

        @NotNull
        public String toString() {
            return "LobSelector(componentId=" + this.componentId + ", searchEntryLobItem=" + this.searchEntryLobItem + ")";
        }

        public LobSelector(@NotNull String componentId, SearchEntryLobItem searchEntryLobItem) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            this.componentId = componentId;
            this.searchEntryLobItem = searchEntryLobItem;
        }

        public /* synthetic */ LobSelector(String str, SearchEntryLobItem searchEntryLobItem, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4917e.getId() : str, (i14 & 2) != 0 ? null : searchEntryLobItem);
        }
    }

    @NotNull
    String getComponentId();

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lyg3/a$g;", "Lyg3/a;", "", "componentId", "Lmd0/w23;", "searchCriteriaInput", "<init>", "(Ljava/lang/String;Lmd0/w23;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", "Lmd0/w23;", "()Lmd0/w23;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$g, reason: from toString */
    public static final /* data */ class ProductSearchForm implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PropertySearchCriteriaInput searchCriteriaInput;

        public ProductSearchForm(@NotNull String componentId, PropertySearchCriteriaInput propertySearchCriteriaInput) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            this.componentId = componentId;
            this.searchCriteriaInput = propertySearchCriteriaInput;
        }

        /* renamed from: a, reason: from getter */
        public final PropertySearchCriteriaInput getSearchCriteriaInput() {
            return this.searchCriteriaInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ProductSearchForm)) {
                return false;
            }
            ProductSearchForm productSearchForm = (ProductSearchForm) other;
            return Intrinsics.m123810e(this.componentId, productSearchForm.componentId) && Intrinsics.m123810e(this.searchCriteriaInput, productSearchForm.searchCriteriaInput);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            int iHashCode = this.componentId.hashCode() * 31;
            PropertySearchCriteriaInput propertySearchCriteriaInput = this.searchCriteriaInput;
            return iHashCode + (propertySearchCriteriaInput == null ? 0 : propertySearchCriteriaInput.hashCode());
        }

        @NotNull
        public String toString() {
            return "ProductSearchForm(componentId=" + this.componentId + ", searchCriteriaInput=" + this.searchCriteriaInput + ")";
        }

        public /* synthetic */ ProductSearchForm(String str, PropertySearchCriteriaInput propertySearchCriteriaInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4918f.getId() : str, propertySearchCriteriaInput);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0012\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lyg3/a$f;", "Lyg3/a;", "", "componentId", "pageName", "contentTopic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$f, reason: from toString */
    public static final /* data */ class ManagedBanner implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentTopic;

        public ManagedBanner(@NotNull String componentId, @NotNull String pageName, @NotNull String contentTopic) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
            this.componentId = componentId;
            this.pageName = pageName;
            this.contentTopic = contentTopic;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getContentTopic() {
            return this.contentTopic;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ManagedBanner)) {
                return false;
            }
            ManagedBanner managedBanner = (ManagedBanner) other;
            return Intrinsics.m123810e(this.componentId, managedBanner.componentId) && Intrinsics.m123810e(this.pageName, managedBanner.pageName) && Intrinsics.m123810e(this.contentTopic, managedBanner.contentTopic);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((this.componentId.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.contentTopic.hashCode();
        }

        @NotNull
        public String toString() {
            return "ManagedBanner(componentId=" + this.componentId + ", pageName=" + this.pageName + ", contentTopic=" + this.contentTopic + ")";
        }

        public /* synthetic */ ManagedBanner(String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4920h.getId() : str, str2, str3);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0014\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lyg3/a$h;", "Lyg3/a;", "", "componentId", "contentTopic", "Luz2/d;", "La40/a$e;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Luz2/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luz2/d;", "()Luz2/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$h, reason: from toString */
    public static final /* data */ class SignInButton implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentTopic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<TravelContentTextQuery.Data> result;

        public SignInButton(@NotNull String componentId, @NotNull String contentTopic, @NotNull AbstractC76863d<TravelContentTextQuery.Data> result) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
            Intrinsics.checkNotNullParameter(result, "result");
            this.componentId = componentId;
            this.contentTopic = contentTopic;
            this.result = result;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getContentTopic() {
            return this.contentTopic;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC76863d<TravelContentTextQuery.Data> m268409b() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SignInButton)) {
                return false;
            }
            SignInButton signInButton = (SignInButton) other;
            return Intrinsics.m123810e(this.componentId, signInButton.componentId) && Intrinsics.m123810e(this.contentTopic, signInButton.contentTopic) && Intrinsics.m123810e(this.result, signInButton.result);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((this.componentId.hashCode() * 31) + this.contentTopic.hashCode()) * 31) + this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "SignInButton(componentId=" + this.componentId + ", contentTopic=" + this.contentTopic + ", result=" + this.result + ")";
        }

        public /* synthetic */ SignInButton(String str, String str2, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4924l.getId() : str, str2, (i14 & 4) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001f¨\u0006 "}, m122960d2 = {"Lyg3/a$i;", "Lyg3/a;", "", "componentId", "contentTopic", "Lxs2/j;", "style", "Luz2/d;", "La40/a$e;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lxs2/j;Luz2/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxs2/j;", "()Lxs2/j;", "d", "Luz2/d;", "()Luz2/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$i, reason: from toString */
    public static final /* data */ class TravelContentExperienceCard implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentTopic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC83959j style;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<TravelContentTextQuery.Data> result;

        public TravelContentExperienceCard(@NotNull String componentId, @NotNull String contentTopic, @NotNull EnumC83959j style, @NotNull AbstractC76863d<TravelContentTextQuery.Data> result) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
            Intrinsics.checkNotNullParameter(style, "style");
            Intrinsics.checkNotNullParameter(result, "result");
            this.componentId = componentId;
            this.contentTopic = contentTopic;
            this.style = style;
            this.result = result;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getContentTopic() {
            return this.contentTopic;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC76863d<TravelContentTextQuery.Data> m268411b() {
            return this.result;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC83959j getStyle() {
            return this.style;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelContentExperienceCard)) {
                return false;
            }
            TravelContentExperienceCard travelContentExperienceCard = (TravelContentExperienceCard) other;
            return Intrinsics.m123810e(this.componentId, travelContentExperienceCard.componentId) && Intrinsics.m123810e(this.contentTopic, travelContentExperienceCard.contentTopic) && this.style == travelContentExperienceCard.style && Intrinsics.m123810e(this.result, travelContentExperienceCard.result);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((((this.componentId.hashCode() * 31) + this.contentTopic.hashCode()) * 31) + this.style.hashCode()) * 31) + this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelContentExperienceCard(componentId=" + this.componentId + ", contentTopic=" + this.contentTopic + ", style=" + this.style + ", result=" + this.result + ")";
        }

        public /* synthetic */ TravelContentExperienceCard(String str, String str2, EnumC83959j enumC83959j, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4925m.getId() : str, str2, enumC83959j, (i14 & 8) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0019\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001f¨\u0006 "}, m122960d2 = {"Lyg3/a$k;", "Lyg3/a;", "", "componentId", "contentTopic", "Luz2/d;", "La40/a$e;", "result", "Lbt2/i;", "style", "<init>", "(Ljava/lang/String;Ljava/lang/String;Luz2/d;Lbt2/i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Luz2/d;", "()Luz2/d;", "d", "Lbt2/i;", "()Lbt2/i;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$k, reason: from toString */
    public static final /* data */ class TravelContentText implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentTopic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<TravelContentTextQuery.Data> result;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EnumC7011i style;

        public TravelContentText(@NotNull String componentId, @NotNull String contentTopic, @NotNull AbstractC76863d<TravelContentTextQuery.Data> result, @NotNull EnumC7011i style) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(style, "style");
            this.componentId = componentId;
            this.contentTopic = contentTopic;
            this.result = result;
            this.style = style;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getContentTopic() {
            return this.contentTopic;
        }

        @NotNull
        /* renamed from: b */
        public final AbstractC76863d<TravelContentTextQuery.Data> m268418b() {
            return this.result;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EnumC7011i getStyle() {
            return this.style;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelContentText)) {
                return false;
            }
            TravelContentText travelContentText = (TravelContentText) other;
            return Intrinsics.m123810e(this.componentId, travelContentText.componentId) && Intrinsics.m123810e(this.contentTopic, travelContentText.contentTopic) && Intrinsics.m123810e(this.result, travelContentText.result) && this.style == travelContentText.style;
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((((this.componentId.hashCode() * 31) + this.contentTopic.hashCode()) * 31) + this.result.hashCode()) * 31) + this.style.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelContentText(componentId=" + this.componentId + ", contentTopic=" + this.contentTopic + ", result=" + this.result + ", style=" + this.style + ")";
        }

        public /* synthetic */ TravelContentText(String str, String str2, AbstractC76863d abstractC76863d, EnumC7011i enumC7011i, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4921i.getId() : str, str2, (i14 & 4) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d, enumC7011i);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, m122960d2 = {"Lyg3/a$a;", "Lyg3/a;", "", "componentId", "pageName", "id", "Lfh3/a;", "config", "Luz2/d;", "Lfo/b$r;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfh3/a;Luz2/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lfh3/a;", "()Lfh3/a;", "e", "Luz2/d;", "()Luz2/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$a, reason: from toString */
    public static final /* data */ class CollectionLodgingCarousel implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionCarouselConfig config;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data> result;

        public CollectionLodgingCarousel(@NotNull String componentId, @NotNull String pageName, @NotNull String id4, @NotNull CollectionCarouselConfig config, @NotNull AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data> result) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(result, "result");
            this.componentId = componentId;
            this.pageName = pageName;
            this.id = id4;
            this.config = config;
            this.result = result;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionCarouselConfig getConfig() {
            return this.config;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: d */
        public final AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data> m268391d() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectionLodgingCarousel)) {
                return false;
            }
            CollectionLodgingCarousel collectionLodgingCarousel = (CollectionLodgingCarousel) other;
            return Intrinsics.m123810e(this.componentId, collectionLodgingCarousel.componentId) && Intrinsics.m123810e(this.pageName, collectionLodgingCarousel.pageName) && Intrinsics.m123810e(this.id, collectionLodgingCarousel.id) && Intrinsics.m123810e(this.config, collectionLodgingCarousel.config) && Intrinsics.m123810e(this.result, collectionLodgingCarousel.result);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((((((this.componentId.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.id.hashCode()) * 31) + this.config.hashCode()) * 31) + this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollectionLodgingCarousel(componentId=" + this.componentId + ", pageName=" + this.pageName + ", id=" + this.id + ", config=" + this.config + ", result=" + this.result + ")";
        }

        public /* synthetic */ CollectionLodgingCarousel(String str, String str2, String str3, CollectionCarouselConfig collectionCarouselConfig, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4922j.getId() : str, str2, str3, collectionCarouselConfig, (i14 & 16) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, m122960d2 = {"Lyg3/a$b;", "Lyg3/a;", "", "componentId", "pageName", "id", "Lfh3/a;", "config", "Luz2/d;", "Lfo/b$r;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfh3/a;Luz2/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lfh3/a;", "()Lfh3/a;", "e", "Luz2/d;", "()Luz2/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$b, reason: from toString */
    public static final /* data */ class CollectionLodgingList implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionCarouselConfig config;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data> result;

        public CollectionLodgingList(@NotNull String componentId, @NotNull String pageName, @NotNull String id4, @NotNull CollectionCarouselConfig config, @NotNull AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data> result) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(result, "result");
            this.componentId = componentId;
            this.pageName = pageName;
            this.id = id4;
            this.config = config;
            this.result = result;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionCarouselConfig getConfig() {
            return this.config;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: d */
        public final AbstractC76863d<CollectionLodgingCarouselComponentLoadQuery.Data> m268395d() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectionLodgingList)) {
                return false;
            }
            CollectionLodgingList collectionLodgingList = (CollectionLodgingList) other;
            return Intrinsics.m123810e(this.componentId, collectionLodgingList.componentId) && Intrinsics.m123810e(this.pageName, collectionLodgingList.pageName) && Intrinsics.m123810e(this.id, collectionLodgingList.id) && Intrinsics.m123810e(this.config, collectionLodgingList.config) && Intrinsics.m123810e(this.result, collectionLodgingList.result);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((((((this.componentId.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.id.hashCode()) * 31) + this.config.hashCode()) * 31) + this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollectionLodgingList(componentId=" + this.componentId + ", pageName=" + this.pageName + ", id=" + this.id + ", config=" + this.config + ", result=" + this.result + ")";
        }

        public /* synthetic */ CollectionLodgingList(String str, String str2, String str3, CollectionCarouselConfig collectionCarouselConfig, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4923k.getId() : str, str2, str3, collectionCarouselConfig, (i14 & 16) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, m122960d2 = {"Lyg3/a$c;", "Lyg3/a;", "", "componentId", "pageName", "id", "Lfh3/a;", "config", "Luz2/d;", "Lbu/b$e;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfh3/a;Luz2/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lfh3/a;", "()Lfh3/a;", "e", "Luz2/d;", "()Luz2/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$c, reason: from toString */
    public static final /* data */ class DiscoveryFlightModule implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionCarouselConfig config;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<DiscoveryFlightCollectionQuery.Data> result;

        public DiscoveryFlightModule(@NotNull String componentId, @NotNull String pageName, @NotNull String id4, @NotNull CollectionCarouselConfig config, @NotNull AbstractC76863d<DiscoveryFlightCollectionQuery.Data> result) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(result, "result");
            this.componentId = componentId;
            this.pageName = pageName;
            this.id = id4;
            this.config = config;
            this.result = result;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionCarouselConfig getConfig() {
            return this.config;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: d */
        public final AbstractC76863d<DiscoveryFlightCollectionQuery.Data> m268399d() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscoveryFlightModule)) {
                return false;
            }
            DiscoveryFlightModule discoveryFlightModule = (DiscoveryFlightModule) other;
            return Intrinsics.m123810e(this.componentId, discoveryFlightModule.componentId) && Intrinsics.m123810e(this.pageName, discoveryFlightModule.pageName) && Intrinsics.m123810e(this.id, discoveryFlightModule.id) && Intrinsics.m123810e(this.config, discoveryFlightModule.config) && Intrinsics.m123810e(this.result, discoveryFlightModule.result);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((((((this.componentId.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.id.hashCode()) * 31) + this.config.hashCode()) * 31) + this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "DiscoveryFlightModule(componentId=" + this.componentId + ", pageName=" + this.pageName + ", id=" + this.id + ", config=" + this.config + ", result=" + this.result + ")";
        }

        public /* synthetic */ DiscoveryFlightModule(String str, String str2, String str3, CollectionCarouselConfig collectionCarouselConfig, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4922j.getId() : str, str2, str3, collectionCarouselConfig, (i14 & 16) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001a\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0017\u0010\u001eR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!¨\u0006\""}, m122960d2 = {"Lyg3/a$d;", "Lyg3/a;", "", "componentId", "pageName", "id", "Lfh3/a;", "config", "Luz2/d;", "Lbu/c$e;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfh3/a;Luz2/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lfh3/a;", "()Lfh3/a;", "e", "Luz2/d;", "()Luz2/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$d, reason: from toString */
    public static final /* data */ class DiscoveryPackageModule implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionCarouselConfig config;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<DiscoveryPackageCollectionQuery.Data> result;

        public DiscoveryPackageModule(@NotNull String componentId, @NotNull String pageName, @NotNull String id4, @NotNull CollectionCarouselConfig config, @NotNull AbstractC76863d<DiscoveryPackageCollectionQuery.Data> result) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(result, "result");
            this.componentId = componentId;
            this.pageName = pageName;
            this.id = id4;
            this.config = config;
            this.result = result;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionCarouselConfig getConfig() {
            return this.config;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: d */
        public final AbstractC76863d<DiscoveryPackageCollectionQuery.Data> m268403d() {
            return this.result;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DiscoveryPackageModule)) {
                return false;
            }
            DiscoveryPackageModule discoveryPackageModule = (DiscoveryPackageModule) other;
            return Intrinsics.m123810e(this.componentId, discoveryPackageModule.componentId) && Intrinsics.m123810e(this.pageName, discoveryPackageModule.pageName) && Intrinsics.m123810e(this.id, discoveryPackageModule.id) && Intrinsics.m123810e(this.config, discoveryPackageModule.config) && Intrinsics.m123810e(this.result, discoveryPackageModule.result);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((((((this.componentId.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.id.hashCode()) * 31) + this.config.hashCode()) * 31) + this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "DiscoveryPackageModule(componentId=" + this.componentId + ", pageName=" + this.pageName + ", id=" + this.id + ", config=" + this.config + ", result=" + this.result + ")";
        }

        public /* synthetic */ DiscoveryPackageModule(String str, String str2, String str3, CollectionCarouselConfig collectionCarouselConfig, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4922j.getId() : str, str2, str3, collectionCarouselConfig, (i14 & 16) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }

    /* compiled from: MerchandisingComponent.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u0016\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 ¨\u0006!"}, m122960d2 = {"Lyg3/a$j;", "Lyg3/a;", "", "componentId", "pageName", "contentTopic", "", "showButton", "Luz2/d;", "La40/a$e;", "result", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLuz2/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getComponentId", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Z", "()Z", "e", "Luz2/d;", "()Luz2/d;", "merchandising_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yg3.a$j, reason: from toString */
    public static final /* data */ class TravelContentHeroBanner implements InterfaceC85419a {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageName;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentTopic;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean showButton;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC76863d<TravelContentTextQuery.Data> result;

        public TravelContentHeroBanner(@NotNull String componentId, @NotNull String pageName, @NotNull String contentTopic, boolean z14, @NotNull AbstractC76863d<TravelContentTextQuery.Data> result) {
            Intrinsics.checkNotNullParameter(componentId, "componentId");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(contentTopic, "contentTopic");
            Intrinsics.checkNotNullParameter(result, "result");
            this.componentId = componentId;
            this.pageName = pageName;
            this.contentTopic = contentTopic;
            this.showButton = z14;
            this.result = result;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getContentTopic() {
            return this.contentTopic;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC76863d<TravelContentTextQuery.Data> m268415c() {
            return this.result;
        }

        /* renamed from: d, reason: from getter */
        public final boolean getShowButton() {
            return this.showButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelContentHeroBanner)) {
                return false;
            }
            TravelContentHeroBanner travelContentHeroBanner = (TravelContentHeroBanner) other;
            return Intrinsics.m123810e(this.componentId, travelContentHeroBanner.componentId) && Intrinsics.m123810e(this.pageName, travelContentHeroBanner.pageName) && Intrinsics.m123810e(this.contentTopic, travelContentHeroBanner.contentTopic) && this.showButton == travelContentHeroBanner.showButton && Intrinsics.m123810e(this.result, travelContentHeroBanner.result);
        }

        @Override // yg3.InterfaceC85419a
        @NotNull
        public String getComponentId() {
            return this.componentId;
        }

        public int hashCode() {
            return (((((((this.componentId.hashCode() * 31) + this.pageName.hashCode()) * 31) + this.contentTopic.hashCode()) * 31) + Boolean.hashCode(this.showButton)) * 31) + this.result.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelContentHeroBanner(componentId=" + this.componentId + ", pageName=" + this.pageName + ", contentTopic=" + this.contentTopic + ", showButton=" + this.showButton + ", result=" + this.result + ")";
        }

        public /* synthetic */ TravelContentHeroBanner(String str, String str2, String str3, boolean z14, AbstractC76863d abstractC76863d, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? EnumC1008a.f4919g.getId() : str, str2, str3, (i14 & 8) != 0 ? false : z14, (i14 & 16) != 0 ? new AbstractC76863d.Loading(null, null, 2, null) : abstractC76863d);
        }
    }
}
