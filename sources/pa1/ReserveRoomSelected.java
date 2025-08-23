package pa1;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReserveRoomSelected.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0002ABBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R(\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006C"}, m122960d2 = {"Lpa1/g;", "Lcom/eg/clickstream/schema_v5/Event;", "Lpa1/b;", "event", "Lpa1/c;", "experience", "", "Lpa1/f;", "productList", "Lpa1/a;", "additionalContext", "Lpa1/h;", ShareLogConstants.ROOMS, "Lpa1/i;", "searchRequest", "<init>", "(Lpa1/b;Lpa1/c;[Lpa1/f;Lpa1/a;[Lpa1/h;Lpa1/i;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lpa1/b;", "getEvent", "()Lpa1/b;", "setEvent", "(Lpa1/b;)V", "e", "Lpa1/c;", "getExperience", "()Lpa1/c;", "setExperience", "(Lpa1/c;)V", PhoneLaunchActivity.TAG, "[Lpa1/f;", "getProductList", "()[Lpa1/f;", "setProductList", "([Lpa1/f;)V", "g", "Lpa1/a;", "getAdditionalContext", "()Lpa1/a;", "setAdditionalContext", "(Lpa1/a;)V", "h", "[Lpa1/h;", "getRooms", "()[Lpa1/h;", "setRooms", "([Lpa1/h;)V", "i", "Lpa1/i;", "getSearchRequest", "()Lpa1/i;", "setSearchRequest", "(Lpa1/i;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pa1.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ReserveRoomSelected implements Event {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: k */
    public static final int f237598k = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    @NotNull
    public ProductListItem[] productList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ShareLogConstants.ROOMS)
    @NotNull
    public RoomsItem[] rooms;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("search_request")
    public SearchRequest searchRequest;

    /* compiled from: ReserveRoomSelected.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B=\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lpa1/g$a;", "", "Lpa1/b;", "event", "Lpa1/c;", "experience", "", "Lpa1/f;", "productList", "Lpa1/a;", "additionalContext", "Lpa1/h;", ShareLogConstants.ROOMS, "<init>", "(Lpa1/b;Lpa1/c;[Lpa1/f;Lpa1/a;[Lpa1/h;)V", "Lpa1/i;", "searchRequest", "b", "(Lpa1/i;)Lpa1/g$a;", "Lpa1/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lpa1/g;", "Lpa1/b;", "Lpa1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Lpa1/f;", "d", "Lpa1/a;", "e", "[Lpa1/h;", PhoneLaunchActivity.TAG, "Lpa1/i;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pa1.g$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public ProductListItem[] productList;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public AdditionalContext additionalContext;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public RoomsItem[] rooms;

        /* renamed from: f, reason: from kotlin metadata */
        public SearchRequest searchRequest;

        public a(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext, @NotNull RoomsItem[] rooms) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            Intrinsics.checkNotNullParameter(rooms, "rooms");
            this.event = event;
            this.experience = experience;
            this.productList = productList;
            this.additionalContext = additionalContext;
            this.rooms = rooms;
        }

        @NotNull
        /* renamed from: a */
        public final ReserveRoomSelected m186933a() {
            return new ReserveRoomSelected(this.event, this.experience, this.productList, this.additionalContext, this.rooms, this.searchRequest);
        }

        @NotNull
        /* renamed from: b */
        public final a m186934b(SearchRequest searchRequest) {
            this.searchRequest = searchRequest;
            return this;
        }
    }

    /* compiled from: ReserveRoomSelected.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lpa1/g$b;", "", "<init>", "()V", "Lpa1/b;", "event", "Lpa1/c;", "experience", "", "Lpa1/f;", "productList", "Lpa1/a;", "additionalContext", "Lpa1/h;", ShareLogConstants.ROOMS, "Lpa1/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpa1/b;Lpa1/c;[Lpa1/f;Lpa1/a;[Lpa1/h;)Lpa1/g$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pa1.g$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m186935a(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext, @NotNull RoomsItem[] rooms) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            Intrinsics.checkNotNullParameter(rooms, "rooms");
            return new a(event, experience, productList, additionalContext, rooms);
        }

        public Companion() {
        }
    }

    public ReserveRoomSelected(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext, @NotNull RoomsItem[] rooms, SearchRequest searchRequest) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        this.event = event;
        this.experience = experience;
        this.productList = productList;
        this.additionalContext = additionalContext;
        this.rooms = rooms;
        this.searchRequest = searchRequest;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReserveRoomSelected)) {
            return false;
        }
        ReserveRoomSelected reserveRoomSelected = (ReserveRoomSelected) other;
        return Intrinsics.m123810e(this.event, reserveRoomSelected.event) && Intrinsics.m123810e(this.experience, reserveRoomSelected.experience) && Intrinsics.m123810e(this.productList, reserveRoomSelected.productList) && Intrinsics.m123810e(this.additionalContext, reserveRoomSelected.additionalContext) && Intrinsics.m123810e(this.rooms, reserveRoomSelected.rooms) && Intrinsics.m123810e(this.searchRequest, reserveRoomSelected.searchRequest);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31) + this.additionalContext.hashCode()) * 31) + Arrays.hashCode(this.rooms)) * 31;
        SearchRequest searchRequest = this.searchRequest;
        return iHashCode + (searchRequest == null ? 0 : searchRequest.hashCode());
    }

    @NotNull
    public String toString() {
        return "ReserveRoomSelected(event=" + this.event + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ", additionalContext=" + this.additionalContext + ", rooms=" + Arrays.toString(this.rooms) + ", searchRequest=" + this.searchRequest + ")";
    }
}
