package n21;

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

/* compiled from: ImageScrollSelected.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b$\b\u0087\b\u0018\u0000 82\u00020\u0001:\u00029:B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R*\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107¨\u0006;"}, m122960d2 = {"Ln21/f;", "Lcom/eg/clickstream/schema_v5/Event;", "Ln21/b;", "event", "Ln21/c;", "experience", "Ln21/a;", "additionalContext", "", "Ln21/g;", "productList", "Ln21/h;", ShareLogConstants.ROOMS, "<init>", "(Ln21/b;Ln21/c;Ln21/a;[Ln21/g;[Ln21/h;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ln21/b;", "getEvent", "()Ln21/b;", "setEvent", "(Ln21/b;)V", "e", "Ln21/c;", "getExperience", "()Ln21/c;", "setExperience", "(Ln21/c;)V", PhoneLaunchActivity.TAG, "Ln21/a;", "getAdditionalContext", "()Ln21/a;", "setAdditionalContext", "(Ln21/a;)V", "g", "[Ln21/g;", "getProductList", "()[Ln21/g;", "setProductList", "([Ln21/g;)V", "h", "[Ln21/h;", "getRooms", "()[Ln21/h;", "setRooms", "([Ln21/h;)V", "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: n21.f, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ImageScrollSelected implements Event {

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: j */
    public static final int f214818j = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    @NotNull
    public ProductListItem[] productList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ShareLogConstants.ROOMS)
    public RoomsItem[] rooms;

    /* compiled from: ImageScrollSelected.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B/\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u00002\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ln21/f$a;", "", "Ln21/b;", "event", "Ln21/c;", "experience", "Ln21/a;", "additionalContext", "", "Ln21/g;", "productList", "<init>", "(Ln21/b;Ln21/c;Ln21/a;[Ln21/g;)V", "Ln21/h;", ShareLogConstants.ROOMS, "b", "([Ln21/h;)Ln21/f$a;", "Ln21/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ln21/f;", "Ln21/b;", "Ln21/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln21/a;", "d", "[Ln21/g;", "e", "[Ln21/h;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n21.f$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public AdditionalContext additionalContext;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public ProductListItem[] productList;

        /* renamed from: e, reason: from kotlin metadata */
        public RoomsItem[] rooms;

        public a(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, @NotNull ProductListItem[] productList) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            Intrinsics.checkNotNullParameter(productList, "productList");
            this.event = event;
            this.experience = experience;
            this.additionalContext = additionalContext;
            this.productList = productList;
        }

        @NotNull
        /* renamed from: a */
        public final ImageScrollSelected m168090a() {
            return new ImageScrollSelected(this.event, this.experience, this.additionalContext, this.productList, this.rooms);
        }

        @NotNull
        /* renamed from: b */
        public final a m168091b(RoomsItem[] rooms) {
            this.rooms = rooms;
            return this;
        }
    }

    /* compiled from: ImageScrollSelected.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ln21/f$b;", "", "<init>", "()V", "Ln21/b;", "event", "Ln21/c;", "experience", "Ln21/a;", "additionalContext", "", "Ln21/g;", "productList", "Ln21/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln21/b;Ln21/c;Ln21/a;[Ln21/g;)Ln21/f$a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n21.f$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m168092a(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, @NotNull ProductListItem[] productList) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            Intrinsics.checkNotNullParameter(productList, "productList");
            return new a(event, experience, additionalContext, productList);
        }

        public Companion() {
        }
    }

    public ImageScrollSelected(@NotNull Event event, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, @NotNull ProductListItem[] productList, RoomsItem[] roomsItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        Intrinsics.checkNotNullParameter(productList, "productList");
        this.event = event;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.productList = productList;
        this.rooms = roomsItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageScrollSelected)) {
            return false;
        }
        ImageScrollSelected imageScrollSelected = (ImageScrollSelected) other;
        return Intrinsics.m123810e(this.event, imageScrollSelected.event) && Intrinsics.m123810e(this.experience, imageScrollSelected.experience) && Intrinsics.m123810e(this.additionalContext, imageScrollSelected.additionalContext) && Intrinsics.m123810e(this.productList, imageScrollSelected.productList) && Intrinsics.m123810e(this.rooms, imageScrollSelected.rooms);
    }

    public int hashCode() {
        int iHashCode = ((((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.additionalContext.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31;
        RoomsItem[] roomsItemArr = this.rooms;
        return iHashCode + (roomsItemArr == null ? 0 : Arrays.hashCode(roomsItemArr));
    }

    @NotNull
    public String toString() {
        return "ImageScrollSelected(event=" + this.event + ", experience=" + this.experience + ", additionalContext=" + this.additionalContext + ", productList=" + Arrays.toString(this.productList) + ", rooms=" + Arrays.toString(this.rooms) + ")";
    }
}
