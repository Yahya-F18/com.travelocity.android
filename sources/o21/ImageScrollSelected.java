package o21;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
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
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b*\b\u0087\b\u0018\u0000 D2\u00020\u0001:\u0002EFB_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R(\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R*\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006G"}, m122960d2 = {"Lo21/g;", "Lcom/eg/clickstream/schema_v5/Event;", "Lo21/b;", "event", "Lo21/d;", "identifiers", "Lo21/c;", "experience", "Lo21/j;", ReqResponseLog.KEY_REQUEST, "Lo21/a;", "additionalContext", "", "Lo21/i;", "productList", "Lo21/k;", ShareLogConstants.ROOMS, "Lo21/l;", "searchRequest", "<init>", "(Lo21/b;Lo21/d;Lo21/c;Lo21/j;Lo21/a;[Lo21/i;[Lo21/k;Lo21/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lo21/b;", "getEvent", "()Lo21/b;", "setEvent", "(Lo21/b;)V", "e", "Lo21/d;", "getIdentifiers", "()Lo21/d;", "setIdentifiers", "(Lo21/d;)V", PhoneLaunchActivity.TAG, "Lo21/c;", "getExperience", "()Lo21/c;", "setExperience", "(Lo21/c;)V", "g", "Lo21/a;", "getAdditionalContext", "()Lo21/a;", "setAdditionalContext", "(Lo21/a;)V", "h", "[Lo21/i;", "getProductList", "()[Lo21/i;", "setProductList", "([Lo21/i;)V", "i", "[Lo21/k;", "getRooms", "()[Lo21/k;", "setRooms", "([Lo21/k;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o21.g, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class ImageScrollSelected implements Event {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: k */
    public static final int f225190k = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("identifiers")
    @NotNull
    public Identifiers identifiers;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    @NotNull
    public ProductListItem[] productList;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c(ShareLogConstants.ROOMS)
    public C56847k[] rooms;

    /* compiled from: ImageScrollSelected.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lo21/g$a;", "", "Lo21/b;", "event", "Lo21/d;", "identifiers", "Lo21/c;", "experience", "Lo21/a;", "additionalContext", "", "Lo21/i;", "productList", "<init>", "(Lo21/b;Lo21/d;Lo21/c;Lo21/a;[Lo21/i;)V", "Lo21/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo21/g;", "Lo21/b;", "b", "Lo21/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lo21/c;", "d", "Lo21/a;", "e", "[Lo21/i;", "Lo21/k;", PhoneLaunchActivity.TAG, "[Lo21/k;", ShareLogConstants.ROOMS, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o21.g$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Identifiers identifiers;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public AdditionalContext additionalContext;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public ProductListItem[] productList;

        /* renamed from: f, reason: from kotlin metadata */
        public C56847k[] rooms;

        public a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, @NotNull ProductListItem[] productList) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            Intrinsics.checkNotNullParameter(productList, "productList");
            this.event = event;
            this.identifiers = identifiers;
            this.experience = experience;
            this.additionalContext = additionalContext;
            this.productList = productList;
        }

        @NotNull
        /* renamed from: a */
        public final ImageScrollSelected m177268a() {
            return new ImageScrollSelected(this.event, this.identifiers, this.experience, null, this.additionalContext, this.productList, this.rooms, null);
        }
    }

    /* compiled from: ImageScrollSelected.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lo21/g$b;", "", "<init>", "()V", "Lo21/b;", "event", "Lo21/d;", "identifiers", "Lo21/c;", "experience", "Lo21/a;", "additionalContext", "", "Lo21/i;", "productList", "Lo21/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo21/b;Lo21/d;Lo21/c;Lo21/a;[Lo21/i;)Lo21/g$a;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o21.g$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m177269a(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, @NotNull AdditionalContext additionalContext, @NotNull ProductListItem[] productList) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(identifiers, "identifiers");
            Intrinsics.checkNotNullParameter(experience, "experience");
            Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
            Intrinsics.checkNotNullParameter(productList, "productList");
            return new a(event, identifiers, experience, additionalContext, productList);
        }

        public Companion() {
        }
    }

    public ImageScrollSelected(@NotNull Event event, @NotNull Identifiers identifiers, @NotNull Experience experience, C56846j c56846j, @NotNull AdditionalContext additionalContext, @NotNull ProductListItem[] productList, C56847k[] c56847kArr, C56848l c56848l) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(identifiers, "identifiers");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        Intrinsics.checkNotNullParameter(productList, "productList");
        this.event = event;
        this.identifiers = identifiers;
        this.experience = experience;
        this.additionalContext = additionalContext;
        this.productList = productList;
        this.rooms = c56847kArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ImageScrollSelected)) {
            return false;
        }
        ImageScrollSelected imageScrollSelected = (ImageScrollSelected) other;
        return Intrinsics.m123810e(this.event, imageScrollSelected.event) && Intrinsics.m123810e(this.identifiers, imageScrollSelected.identifiers) && Intrinsics.m123810e(this.experience, imageScrollSelected.experience) && Intrinsics.m123810e(null, null) && Intrinsics.m123810e(this.additionalContext, imageScrollSelected.additionalContext) && Intrinsics.m123810e(this.productList, imageScrollSelected.productList) && Intrinsics.m123810e(this.rooms, imageScrollSelected.rooms) && Intrinsics.m123810e(null, null);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.event.hashCode() * 31) + this.identifiers.hashCode()) * 31) + this.experience.hashCode()) * 961) + this.additionalContext.hashCode()) * 31) + Arrays.hashCode(this.productList)) * 31;
        C56847k[] c56847kArr = this.rooms;
        return (iHashCode + (c56847kArr == null ? 0 : Arrays.hashCode(c56847kArr))) * 31;
    }

    @NotNull
    public String toString() {
        return "ImageScrollSelected(event=" + this.event + ", identifiers=" + this.identifiers + ", experience=" + this.experience + ", request=" + ((Object) null) + ", additionalContext=" + this.additionalContext + ", productList=" + Arrays.toString(this.productList) + ", rooms=" + Arrays.toString(this.rooms) + ", searchRequest=" + ((Object) null) + ")";
    }
}
