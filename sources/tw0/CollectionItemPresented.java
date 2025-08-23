package tw0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.schema_v5.Event;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionItemPresented.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b)\b\u0087\b\u0018\u0000 @2\u00020\u0001:\u0001ABE\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u000e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006B"}, m122960d2 = {"Ltw0/b;", "Lcom/eg/clickstream/schema_v5/Event;", "Ltw0/e;", "event", "Ltw0/f;", "experience", "Ltw0/g;", "incentive", "", "Ltw0/h;", "productList", "Ltw0/d;", "destination", "Ltw0/a;", "additionalContext", "<init>", "(Ltw0/e;Ltw0/f;Ltw0/g;[Ltw0/h;Ltw0/d;Ltw0/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ltw0/e;", "getEvent", "()Ltw0/e;", "setEvent", "(Ltw0/e;)V", "e", "Ltw0/f;", "getExperience", "()Ltw0/f;", "setExperience", "(Ltw0/f;)V", PhoneLaunchActivity.TAG, "Ltw0/g;", "getIncentive", "()Ltw0/g;", "setIncentive", "(Ltw0/g;)V", "g", "[Ltw0/h;", "getProductList", "()[Ltw0/h;", "setProductList", "([Ltw0/h;)V", "h", "Ltw0/d;", "getDestination", "()Ltw0/d;", "setDestination", "(Ltw0/d;)V", "i", "Ltw0/a;", "getAdditionalContext", "()Ltw0/a;", "setAdditionalContext", "(Ltw0/a;)V", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw0.b, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class CollectionItemPresented implements Event {

    /* renamed from: k */
    public static final int f300165k = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("event")
    @NotNull
    public Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("experience")
    @NotNull
    public Experience experience;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("incentive")
    @NotNull
    public Incentive incentive;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("product_list")
    public ProductListItem[] productList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("destination")
    public Destination destination;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @InterfaceC55851c("additional_context")
    @NotNull
    public AdditionalContext additionalContext;

    public CollectionItemPresented(@NotNull Event event, @NotNull Experience experience, @NotNull Incentive incentive, ProductListItem[] productListItemArr, Destination destination, @NotNull AdditionalContext additionalContext) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(incentive, "incentive");
        Intrinsics.checkNotNullParameter(additionalContext, "additionalContext");
        this.event = event;
        this.experience = experience;
        this.incentive = incentive;
        this.productList = productListItemArr;
        this.destination = destination;
        this.additionalContext = additionalContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CollectionItemPresented)) {
            return false;
        }
        CollectionItemPresented collectionItemPresented = (CollectionItemPresented) other;
        return Intrinsics.m123810e(this.event, collectionItemPresented.event) && Intrinsics.m123810e(this.experience, collectionItemPresented.experience) && Intrinsics.m123810e(this.incentive, collectionItemPresented.incentive) && Intrinsics.m123810e(this.productList, collectionItemPresented.productList) && Intrinsics.m123810e(this.destination, collectionItemPresented.destination) && Intrinsics.m123810e(this.additionalContext, collectionItemPresented.additionalContext);
    }

    public int hashCode() {
        int iHashCode = ((((this.event.hashCode() * 31) + this.experience.hashCode()) * 31) + this.incentive.hashCode()) * 31;
        ProductListItem[] productListItemArr = this.productList;
        int iHashCode2 = (iHashCode + (productListItemArr == null ? 0 : Arrays.hashCode(productListItemArr))) * 31;
        Destination destination = this.destination;
        return ((iHashCode2 + (destination != null ? destination.hashCode() : 0)) * 31) + this.additionalContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "CollectionItemPresented(event=" + this.event + ", experience=" + this.experience + ", incentive=" + this.incentive + ", productList=" + Arrays.toString(this.productList) + ", destination=" + this.destination + ", additionalContext=" + this.additionalContext + ")";
    }
}
