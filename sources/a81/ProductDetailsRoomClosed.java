package a81;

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

/* compiled from: ProductDetailsRoomClosed.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00029:BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006;"}, m122960d2 = {"La81/f;", "Lcom/eg/clickstream/schema_v5/Event;", "La81/b;", "event", "La81/c;", "experience", "", "La81/g;", "productList", "La81/a;", "additionalContext", "La81/h;", ShareLogConstants.ROOMS, "<init>", "(La81/b;La81/c;[La81/g;La81/a;[La81/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "La81/b;", "getEvent", "()La81/b;", "setEvent", "(La81/b;)V", "e", "La81/c;", "getExperience", "()La81/c;", "setExperience", "(La81/c;)V", PhoneLaunchActivity.TAG, "[La81/g;", "getProductList", "()[La81/g;", "setProductList", "([La81/g;)V", "g", "La81/a;", "getAdditionalContext", "()La81/a;", "setAdditionalContext", "(La81/a;)V", "h", "[La81/h;", "getRooms", "()[La81/h;", "setRooms", "([La81/h;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a81.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ProductDetailsRoomClosed implements Event {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f1574j = 8;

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
    public ProductListItem[] productList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    public AdditionalContext additionalContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ShareLogConstants.ROOMS)
    public RoomsItem[] rooms;

    /* compiled from: ProductDetailsRoomClosed.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00002\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00002\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0018R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0019R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u001bR\u001e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"La81/f$a;", "", "La81/b;", "event", "La81/c;", "experience", "<init>", "(La81/b;La81/c;)V", "", "La81/g;", "productList", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([La81/g;)La81/f$a;", "La81/a;", "additionalContext", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La81/a;)La81/f$a;", "La81/h;", ShareLogConstants.ROOMS, "d", "([La81/h;)La81/f$a;", "La81/f;", "b", "()La81/f;", "La81/b;", "La81/c;", "[La81/g;", "La81/a;", "e", "[La81/h;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a81.f$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        public ProductListItem[] productList;

        /* renamed from: d, reason: from kotlin metadata */
        public AdditionalContext additionalContext;

        /* renamed from: e, reason: from kotlin metadata */
        public RoomsItem[] rooms;

        public a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.experience = experience;
        }

        @NotNull
        /* renamed from: a */
        public final a m931a(AdditionalContext additionalContext) {
            this.additionalContext = additionalContext;
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final ProductDetailsRoomClosed m932b() {
            return new ProductDetailsRoomClosed(this.event, this.experience, this.productList, this.additionalContext, this.rooms);
        }

        @NotNull
        /* renamed from: c */
        public final a m933c(ProductListItem[] productList) {
            this.productList = productList;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m934d(RoomsItem[] rooms) {
            this.rooms = rooms;
            return this;
        }
    }

    /* compiled from: ProductDetailsRoomClosed.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"La81/f$b;", "", "<init>", "()V", "La81/b;", "event", "La81/c;", "experience", "La81/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(La81/b;La81/c;)La81/f$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: a81.f$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m935a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new a(event, experience);
        }

        public Companion() {
        }
    }

    public ProductDetailsRoomClosed(@NotNull Event event, @NotNull Experience experience, ProductListItem[] productListItemArr, AdditionalContext additionalContext, RoomsItem[] roomsItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.productList = productListItemArr;
        this.additionalContext = additionalContext;
        this.rooms = roomsItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductDetailsRoomClosed)) {
            return false;
        }
        ProductDetailsRoomClosed productDetailsRoomClosed = (ProductDetailsRoomClosed) other;
        return Intrinsics.m123810e(this.event, productDetailsRoomClosed.event) && Intrinsics.m123810e(this.experience, productDetailsRoomClosed.experience) && Intrinsics.m123810e(this.productList, productDetailsRoomClosed.productList) && Intrinsics.m123810e(this.additionalContext, productDetailsRoomClosed.additionalContext) && Intrinsics.m123810e(this.rooms, productDetailsRoomClosed.rooms);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        ProductListItem[] productListItemArr = this.productList;
        int iHashCode2 = (iHashCode + (productListItemArr == null ? 0 : Arrays.hashCode(productListItemArr))) * 31;
        AdditionalContext additionalContext = this.additionalContext;
        int iHashCode3 = (iHashCode2 + (additionalContext == null ? 0 : additionalContext.hashCode())) * 31;
        RoomsItem[] roomsItemArr = this.rooms;
        return iHashCode3 + (roomsItemArr != null ? Arrays.hashCode(roomsItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "ProductDetailsRoomClosed(event=" + this.event + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ", additionalContext=" + this.additionalContext + ", rooms=" + Arrays.toString(this.rooms) + ")";
    }
}
