package yf1;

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

/* compiled from: VideoUnmuteSelected.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0018\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)*B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006+"}, m122960d2 = {"Lyf1/d;", "Lcom/eg/clickstream/schema_v5/Event;", "Lyf1/a;", "event", "Lyf1/b;", "experience", "", "Lyf1/c;", "productList", "<init>", "(Lyf1/a;Lyf1/b;[Lyf1/c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lyf1/a;", "getEvent", "()Lyf1/a;", "setEvent", "(Lyf1/a;)V", "e", "Lyf1/b;", "getExperience", "()Lyf1/b;", "setExperience", "(Lyf1/b;)V", PhoneLaunchActivity.TAG, "[Lyf1/c;", "getProductList", "()[Lyf1/c;", "setProductList", "([Lyf1/c;)V", "g", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yf1.d, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class VideoUnmuteSelected implements Event {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f352193h = 8;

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

    /* compiled from: VideoUnmuteSelected.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\u00002\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0011R\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lyf1/d$a;", "", "Lyf1/a;", "event", "Lyf1/b;", "experience", "<init>", "(Lyf1/a;Lyf1/b;)V", "", "Lyf1/c;", "productList", "b", "([Lyf1/c;)Lyf1/d$a;", "Lyf1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lyf1/d;", "Lyf1/a;", "Lyf1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Lyf1/c;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yf1.d$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public Event event;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Experience experience;

        /* renamed from: c, reason: from kotlin metadata */
        public ProductListItem[] productList;

        public a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            this.event = event;
            this.experience = experience;
        }

        @NotNull
        /* renamed from: a */
        public final VideoUnmuteSelected m268163a() {
            return new VideoUnmuteSelected(this.event, this.experience, this.productList);
        }

        @NotNull
        /* renamed from: b */
        public final a m268164b(ProductListItem[] productList) {
            this.productList = productList;
            return this;
        }
    }

    /* compiled from: VideoUnmuteSelected.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lyf1/d$b;", "", "<init>", "()V", "Lyf1/a;", "event", "Lyf1/b;", "experience", "Lyf1/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lyf1/a;Lyf1/b;)Lyf1/d$a;", "sponsored-content_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yf1.d$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final a m268165a(@NotNull Event event, @NotNull Experience experience) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(experience, "experience");
            return new a(event, experience);
        }

        public Companion() {
        }
    }

    public VideoUnmuteSelected(@NotNull Event event, @NotNull Experience experience, ProductListItem[] productListItemArr) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        this.event = event;
        this.experience = experience;
        this.productList = productListItemArr;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VideoUnmuteSelected)) {
            return false;
        }
        VideoUnmuteSelected videoUnmuteSelected = (VideoUnmuteSelected) other;
        return Intrinsics.m123810e(this.event, videoUnmuteSelected.event) && Intrinsics.m123810e(this.experience, videoUnmuteSelected.experience) && Intrinsics.m123810e(this.productList, videoUnmuteSelected.productList);
    }

    public int hashCode() {
        int iHashCode = ((this.event.hashCode() * 31) + this.experience.hashCode()) * 31;
        ProductListItem[] productListItemArr = this.productList;
        return iHashCode + (productListItemArr == null ? 0 : Arrays.hashCode(productListItemArr));
    }

    @NotNull
    public String toString() {
        return "VideoUnmuteSelected(event=" + this.event + ", experience=" + this.experience + ", productList=" + Arrays.toString(this.productList) + ")";
    }
}
