package l21;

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

/* compiled from: ImagePresented.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00029:B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006;"}, m122960d2 = {"Ll21/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Ll21/b;", "event", "Ll21/c;", "experience", "", "Ll21/g;", "productList", "Ll21/h;", ShareLogConstants.ROOMS, "Ll21/a;", "additionalContext", "<init>", "(Ll21/b;Ll21/c;[Ll21/g;[Ll21/h;Ll21/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ll21/b;", "getEvent", "()Ll21/b;", "setEvent", "(Ll21/b;)V", "e", "Ll21/c;", "getExperience", "()Ll21/c;", "setExperience", "(Ll21/c;)V", PhoneLaunchActivity.TAG, "[Ll21/g;", "getProductList", "()[Ll21/g;", "setProductList", "([Ll21/g;)V", "g", "[Ll21/h;", "getRooms", "()[Ll21/h;", "setRooms", "([Ll21/h;)V", "h", "Ll21/a;", "getAdditionalContext", "()Ll21/a;", "setAdditionalContext", "(Ll21/a;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l21.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ImagePresented implements Event {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f170556j = 8;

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
    @InterfaceC55851c(ShareLogConstants.ROOMS)
    public RoomsItem[] rooms;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* compiled from: ImagePresented.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ll21/f$a;", "", "Ll21/b;", "event", "Ll21/c;", "experience", "", "Ll21/g;", "productList", "Ll21/a;", "additionalContext", "<init>", "(Ll21/b;Ll21/c;[Ll21/g;Ll21/a;)V", "Ll21/h;", ShareLogConstants.ROOMS, "b", "([Ll21/h;)Ll21/f$a;", "Ll21/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ll21/f;", "Ll21/b;", "Ll21/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Ll21/g;", "d", "[Ll21/h;", "e", "Ll21/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l21.f$a */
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
        public RoomsItem[] rooms;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public AdditionalContext additionalContext;

        public a(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            this.event = event;
            this.experience = experience;
            this.productList = productList;
            this.additionalContext = additionalContext;
        }

        @NotNull
        /* renamed from: a */
        public final ImagePresented m134970a() {
            return new ImagePresented(this.event, this.experience, this.productList, this.rooms, this.additionalContext);
        }

        @NotNull
        /* renamed from: b */
        public final a m134971b(RoomsItem[] rooms) {
            this.rooms = rooms;
            return this;
        }
    }

    /* compiled from: ImagePresented.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ll21/f$b;", "", "<init>", "()V", "Ll21/b;", "event", "Ll21/c;", "experience", "", "Ll21/g;", "productList", "Ll21/a;", "additionalContext", "Ll21/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll21/b;Ll21/c;[Ll21/g;Ll21/a;)Ll21/f$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l21.f$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m134972a(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, @NotNull AdditionalContext additionalContext) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(productList, "productList");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            return new a(event, experience, productList, additionalContext);
        }

        public Companion() {
        }
    }

    public ImagePresented(@NotNull Event event, @NotNull Experience experience, @NotNull ProductListItem[] productList, RoomsItem[] roomsItemArr, @NotNull AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(productList, "productList");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        this.event = event;
        this.experience = experience;
        this.productList = productList;
        this.rooms = roomsItemArr;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImagePresented)) {
            return false;
        }
        ImagePresented imagePresented = (ImagePresented) other;
        return Intrinsics.m123810e(this.event, imagePresented.event) && Intrinsics.m123810e(this.experience, imagePresented.experience) && Intrinsics.m123810e(this.productList, imagePresented.productList) && Intrinsics.m123810e(this.rooms, imagePresented.rooms) && Intrinsics.m123810e(this.additionalContext, imagePresented.additionalContext);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31;
        RoomsItem[] roomsItemArr = this.rooms;
        return ((iHashCode + (roomsItemArr == null ? 0 : Arrays.hashCode(roomsItemArr))) * 31) + this.additionalContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "ImagePresented(event=" + this.event + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ", rooms=" + Arrays.toString(this.rooms) + ", additionalContext=" + this.additionalContext + ")";
    }
}
