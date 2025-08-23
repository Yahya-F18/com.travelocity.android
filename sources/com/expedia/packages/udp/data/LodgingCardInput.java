package com.expedia.packages.udp.data;

import com.expedia.flights.shared.FlightsConstants;
import com.expedia.packages.psr.detailsPage.compose.lodging.LodgingChangeRoomInput;
import com.expedia.packages.shared.data.ShoppingPathPrimers;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingCardInput.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J@\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010 \u001a\u0004\b!\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010&\u001a\u0004\b'\u0010\u0013¨\u0006("}, m122960d2 = {"Lcom/expedia/packages/udp/data/LodgingCardInput;", "", "Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/db3;", FlightsConstants.SHOPPING_CONTEXT, "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "shoppingPathPrimers", "Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "lodgingChangeRoomInput", "<init>", "(Lmd0/w23;Lmd0/db3;Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;)V", "component1", "()Lmd0/w23;", "component2", "()Lmd0/db3;", "component3", "()Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "component4", "()Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "copy", "(Lmd0/w23;Lmd0/db3;Lcom/expedia/packages/shared/data/ShoppingPathPrimers;Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;)Lcom/expedia/packages/udp/data/LodgingCardInput;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lmd0/w23;", "getPropertySearchCriteriaInput", "Lmd0/db3;", "getShoppingContext", "Lcom/expedia/packages/shared/data/ShoppingPathPrimers;", "getShoppingPathPrimers", "Lcom/expedia/packages/psr/detailsPage/compose/lodging/LodgingChangeRoomInput;", "getLodgingChangeRoomInput", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class LodgingCardInput {
    public static final int $stable = 8;
    private final LodgingChangeRoomInput lodgingChangeRoomInput;
    private final PropertySearchCriteriaInput propertySearchCriteriaInput;
    private final ShoppingContextInput shoppingContext;
    private final ShoppingPathPrimers shoppingPathPrimers;

    public LodgingCardInput() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ LodgingCardInput copy$default(LodgingCardInput lodgingCardInput, PropertySearchCriteriaInput propertySearchCriteriaInput, ShoppingContextInput shoppingContextInput, ShoppingPathPrimers shoppingPathPrimers, LodgingChangeRoomInput lodgingChangeRoomInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            propertySearchCriteriaInput = lodgingCardInput.propertySearchCriteriaInput;
        }
        if ((i14 & 2) != 0) {
            shoppingContextInput = lodgingCardInput.shoppingContext;
        }
        if ((i14 & 4) != 0) {
            shoppingPathPrimers = lodgingCardInput.shoppingPathPrimers;
        }
        if ((i14 & 8) != 0) {
            lodgingChangeRoomInput = lodgingCardInput.lodgingChangeRoomInput;
        }
        return lodgingCardInput.copy(propertySearchCriteriaInput, shoppingContextInput, shoppingPathPrimers, lodgingChangeRoomInput);
    }

    /* renamed from: component1, reason: from getter */
    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    /* renamed from: component2, reason: from getter */
    public final ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    /* renamed from: component3, reason: from getter */
    public final ShoppingPathPrimers getShoppingPathPrimers() {
        return this.shoppingPathPrimers;
    }

    /* renamed from: component4, reason: from getter */
    public final LodgingChangeRoomInput getLodgingChangeRoomInput() {
        return this.lodgingChangeRoomInput;
    }

    @NotNull
    public final LodgingCardInput copy(PropertySearchCriteriaInput propertySearchCriteriaInput, ShoppingContextInput shoppingContext, ShoppingPathPrimers shoppingPathPrimers, LodgingChangeRoomInput lodgingChangeRoomInput) {
        return new LodgingCardInput(propertySearchCriteriaInput, shoppingContext, shoppingPathPrimers, lodgingChangeRoomInput);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCardInput)) {
            return false;
        }
        LodgingCardInput lodgingCardInput = (LodgingCardInput) other;
        return Intrinsics.m123810e(this.propertySearchCriteriaInput, lodgingCardInput.propertySearchCriteriaInput) && Intrinsics.m123810e(this.shoppingContext, lodgingCardInput.shoppingContext) && Intrinsics.m123810e(this.shoppingPathPrimers, lodgingCardInput.shoppingPathPrimers) && Intrinsics.m123810e(this.lodgingChangeRoomInput, lodgingCardInput.lodgingChangeRoomInput);
    }

    public final LodgingChangeRoomInput getLodgingChangeRoomInput() {
        return this.lodgingChangeRoomInput;
    }

    public final PropertySearchCriteriaInput getPropertySearchCriteriaInput() {
        return this.propertySearchCriteriaInput;
    }

    public final ShoppingContextInput getShoppingContext() {
        return this.shoppingContext;
    }

    public final ShoppingPathPrimers getShoppingPathPrimers() {
        return this.shoppingPathPrimers;
    }

    public int hashCode() {
        PropertySearchCriteriaInput propertySearchCriteriaInput = this.propertySearchCriteriaInput;
        int iHashCode = (propertySearchCriteriaInput == null ? 0 : propertySearchCriteriaInput.hashCode()) * 31;
        ShoppingContextInput shoppingContextInput = this.shoppingContext;
        int iHashCode2 = (iHashCode + (shoppingContextInput == null ? 0 : shoppingContextInput.hashCode())) * 31;
        ShoppingPathPrimers shoppingPathPrimers = this.shoppingPathPrimers;
        int iHashCode3 = (iHashCode2 + (shoppingPathPrimers == null ? 0 : shoppingPathPrimers.hashCode())) * 31;
        LodgingChangeRoomInput lodgingChangeRoomInput = this.lodgingChangeRoomInput;
        return iHashCode3 + (lodgingChangeRoomInput != null ? lodgingChangeRoomInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingCardInput(propertySearchCriteriaInput=" + this.propertySearchCriteriaInput + ", shoppingContext=" + this.shoppingContext + ", shoppingPathPrimers=" + this.shoppingPathPrimers + ", lodgingChangeRoomInput=" + this.lodgingChangeRoomInput + ")";
    }

    public LodgingCardInput(PropertySearchCriteriaInput propertySearchCriteriaInput, ShoppingContextInput shoppingContextInput, ShoppingPathPrimers shoppingPathPrimers, LodgingChangeRoomInput lodgingChangeRoomInput) {
        this.propertySearchCriteriaInput = propertySearchCriteriaInput;
        this.shoppingContext = shoppingContextInput;
        this.shoppingPathPrimers = shoppingPathPrimers;
        this.lodgingChangeRoomInput = lodgingChangeRoomInput;
    }

    public /* synthetic */ LodgingCardInput(PropertySearchCriteriaInput propertySearchCriteriaInput, ShoppingContextInput shoppingContextInput, ShoppingPathPrimers shoppingPathPrimers, LodgingChangeRoomInput lodgingChangeRoomInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : propertySearchCriteriaInput, (i14 & 2) != 0 ? null : shoppingContextInput, (i14 & 4) != 0 ? null : shoppingPathPrimers, (i14 & 8) != 0 ? null : lodgingChangeRoomInput);
    }
}
