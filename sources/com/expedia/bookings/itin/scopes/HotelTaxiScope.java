package com.expedia.bookings.itin.scopes;

import androidx.view.InterfaceC4149x;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinDetailsScope.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B!\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J.\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\rR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u000fR\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010#\u001a\u0004\b$\u0010\u0011¨\u0006%"}, m122960d2 = {"Lcom/expedia/bookings/itin/scopes/HotelTaxiScope;", "Lcom/expedia/bookings/itin/scopes/HasItinRepo;", "Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;", "Lcom/expedia/bookings/itin/scopes/HasItinIdentifier;", "Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "itinRepo", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "<init>", "(Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;Landroidx/lifecycle/x;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;)V", "component1", "()Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "component2", "()Landroidx/lifecycle/x;", "component3", "()Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "copy", "(Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;Landroidx/lifecycle/x;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;)Lcom/expedia/bookings/itin/scopes/HotelTaxiScope;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "getItinRepo", "Landroidx/lifecycle/x;", "getLifecycleOwner", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "getIdentifier", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelTaxiScope implements HasItinRepo, HasLifecycleOwner, HasItinIdentifier {
    public static final int $stable = 8;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final ItinRepoInterface itinRepo;

    @NotNull
    private final InterfaceC4149x lifecycleOwner;

    public HotelTaxiScope(@NotNull ItinRepoInterface itinRepo, @NotNull InterfaceC4149x lifecycleOwner, @NotNull ItinIdentifier identifier) {
        Intrinsics.checkNotNullParameter(itinRepo, "itinRepo");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.itinRepo = itinRepo;
        this.lifecycleOwner = lifecycleOwner;
        this.identifier = identifier;
    }

    public static /* synthetic */ HotelTaxiScope copy$default(HotelTaxiScope hotelTaxiScope, ItinRepoInterface itinRepoInterface, InterfaceC4149x interfaceC4149x, ItinIdentifier itinIdentifier, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            itinRepoInterface = hotelTaxiScope.itinRepo;
        }
        if ((i14 & 2) != 0) {
            interfaceC4149x = hotelTaxiScope.lifecycleOwner;
        }
        if ((i14 & 4) != 0) {
            itinIdentifier = hotelTaxiScope.identifier;
        }
        return hotelTaxiScope.copy(itinRepoInterface, interfaceC4149x, itinIdentifier);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ItinRepoInterface getItinRepo() {
        return this.itinRepo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final InterfaceC4149x getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ItinIdentifier getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final HotelTaxiScope copy(@NotNull ItinRepoInterface itinRepo, @NotNull InterfaceC4149x lifecycleOwner, @NotNull ItinIdentifier identifier) {
        Intrinsics.checkNotNullParameter(itinRepo, "itinRepo");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new HotelTaxiScope(itinRepo, lifecycleOwner, identifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelTaxiScope)) {
            return false;
        }
        HotelTaxiScope hotelTaxiScope = (HotelTaxiScope) other;
        return Intrinsics.m123810e(this.itinRepo, hotelTaxiScope.itinRepo) && Intrinsics.m123810e(this.lifecycleOwner, hotelTaxiScope.lifecycleOwner) && Intrinsics.m123810e(this.identifier, hotelTaxiScope.identifier);
    }

    @Override // com.expedia.bookings.itin.scopes.HasItinIdentifier
    @NotNull
    public ItinIdentifier getIdentifier() {
        return this.identifier;
    }

    @Override // com.expedia.bookings.itin.scopes.HasItinRepo
    @NotNull
    public ItinRepoInterface getItinRepo() {
        return this.itinRepo;
    }

    @Override // com.expedia.bookings.itin.scopes.HasLifecycleOwner
    @NotNull
    public InterfaceC4149x getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    public int hashCode() {
        return (((this.itinRepo.hashCode() * 31) + this.lifecycleOwner.hashCode()) * 31) + this.identifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "HotelTaxiScope(itinRepo=" + this.itinRepo + ", lifecycleOwner=" + this.lifecycleOwner + ", identifier=" + this.identifier + ")";
    }
}
