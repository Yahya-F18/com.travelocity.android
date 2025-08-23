package com.expedia.bookings.itin.scopes;

import androidx.view.InterfaceC4149x;
import com.expedia.bookings.androidcommon.utils.FontProvider;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.tripstore.ItinRepoInterface;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinDetailsScope.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005B1\b\u0007\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJB\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0007\u0010)\u001a\u0004\b*\u0010\u0013R\u001a\u0010\t\u001a\u00020\b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b,\u0010\u0015R\u001a\u0010\u000b\u001a\u00020\n8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010-\u001a\u0004\b.\u0010\u0017R\u001a\u0010\r\u001a\u00020\f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b0\u0010\u0019R\u001a\u0010\u000f\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u00101\u001a\u0004\b2\u0010\u001b¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/itin/scopes/HotelPricingAdditionalInfoScope;", "Lcom/expedia/bookings/itin/scopes/HasItinRepo;", "Lcom/expedia/bookings/itin/scopes/HasStringProvider;", "Lcom/expedia/bookings/itin/scopes/HasLifecycleOwner;", "Lcom/expedia/bookings/itin/scopes/HasItinIdentifier;", "Lcom/expedia/bookings/itin/scopes/HasFontProvider;", "Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "itinRepo", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "strings", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "fontProvider", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "<init>", "(Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Landroidx/lifecycle/x;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;)V", "component1", "()Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "component2", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "component3", "()Landroidx/lifecycle/x;", "component4", "()Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "component5", "()Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "copy", "(Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Landroidx/lifecycle/x;Lcom/expedia/bookings/androidcommon/utils/FontProvider;Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;)Lcom/expedia/bookings/itin/scopes/HotelPricingAdditionalInfoScope;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/itin/tripstore/ItinRepoInterface;", "getItinRepo", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStrings", "Landroidx/lifecycle/x;", "getLifecycleOwner", "Lcom/expedia/bookings/androidcommon/utils/FontProvider;", "getFontProvider", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "getIdentifier", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class HotelPricingAdditionalInfoScope implements HasItinRepo, HasStringProvider, HasLifecycleOwner, HasItinIdentifier, HasFontProvider {
    public static final int $stable = 8;

    @NotNull
    private final FontProvider fontProvider;

    @NotNull
    private final ItinIdentifier identifier;

    @NotNull
    private final ItinRepoInterface itinRepo;

    @NotNull
    private final InterfaceC4149x lifecycleOwner;

    @NotNull
    private final StringSource strings;

    public HotelPricingAdditionalInfoScope(@NotNull ItinRepoInterface itinRepo, @NotNull StringSource strings, @NotNull InterfaceC4149x lifecycleOwner, @NotNull FontProvider fontProvider, @NotNull ItinIdentifier identifier) {
        Intrinsics.checkNotNullParameter(itinRepo, "itinRepo");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        this.itinRepo = itinRepo;
        this.strings = strings;
        this.lifecycleOwner = lifecycleOwner;
        this.fontProvider = fontProvider;
        this.identifier = identifier;
    }

    public static /* synthetic */ HotelPricingAdditionalInfoScope copy$default(HotelPricingAdditionalInfoScope hotelPricingAdditionalInfoScope, ItinRepoInterface itinRepoInterface, StringSource stringSource, InterfaceC4149x interfaceC4149x, FontProvider fontProvider, ItinIdentifier itinIdentifier, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            itinRepoInterface = hotelPricingAdditionalInfoScope.itinRepo;
        }
        if ((i14 & 2) != 0) {
            stringSource = hotelPricingAdditionalInfoScope.strings;
        }
        if ((i14 & 4) != 0) {
            interfaceC4149x = hotelPricingAdditionalInfoScope.lifecycleOwner;
        }
        if ((i14 & 8) != 0) {
            fontProvider = hotelPricingAdditionalInfoScope.fontProvider;
        }
        if ((i14 & 16) != 0) {
            itinIdentifier = hotelPricingAdditionalInfoScope.identifier;
        }
        ItinIdentifier itinIdentifier2 = itinIdentifier;
        InterfaceC4149x interfaceC4149x2 = interfaceC4149x;
        return hotelPricingAdditionalInfoScope.copy(itinRepoInterface, stringSource, interfaceC4149x2, fontProvider, itinIdentifier2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final ItinRepoInterface getItinRepo() {
        return this.itinRepo;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final StringSource getStrings() {
        return this.strings;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final InterfaceC4149x getLifecycleOwner() {
        return this.lifecycleOwner;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final FontProvider getFontProvider() {
        return this.fontProvider;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final ItinIdentifier getIdentifier() {
        return this.identifier;
    }

    @NotNull
    public final HotelPricingAdditionalInfoScope copy(@NotNull ItinRepoInterface itinRepo, @NotNull StringSource strings, @NotNull InterfaceC4149x lifecycleOwner, @NotNull FontProvider fontProvider, @NotNull ItinIdentifier identifier) {
        Intrinsics.checkNotNullParameter(itinRepo, "itinRepo");
        Intrinsics.checkNotNullParameter(strings, "strings");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fontProvider, "fontProvider");
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return new HotelPricingAdditionalInfoScope(itinRepo, strings, lifecycleOwner, fontProvider, identifier);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HotelPricingAdditionalInfoScope)) {
            return false;
        }
        HotelPricingAdditionalInfoScope hotelPricingAdditionalInfoScope = (HotelPricingAdditionalInfoScope) other;
        return Intrinsics.m123810e(this.itinRepo, hotelPricingAdditionalInfoScope.itinRepo) && Intrinsics.m123810e(this.strings, hotelPricingAdditionalInfoScope.strings) && Intrinsics.m123810e(this.lifecycleOwner, hotelPricingAdditionalInfoScope.lifecycleOwner) && Intrinsics.m123810e(this.fontProvider, hotelPricingAdditionalInfoScope.fontProvider) && Intrinsics.m123810e(this.identifier, hotelPricingAdditionalInfoScope.identifier);
    }

    @Override // com.expedia.bookings.itin.scopes.HasFontProvider
    @NotNull
    public FontProvider getFontProvider() {
        return this.fontProvider;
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

    @Override // com.expedia.bookings.itin.scopes.HasStringProvider
    @NotNull
    public StringSource getStrings() {
        return this.strings;
    }

    public int hashCode() {
        return (((((((this.itinRepo.hashCode() * 31) + this.strings.hashCode()) * 31) + this.lifecycleOwner.hashCode()) * 31) + this.fontProvider.hashCode()) * 31) + this.identifier.hashCode();
    }

    @NotNull
    public String toString() {
        return "HotelPricingAdditionalInfoScope(itinRepo=" + this.itinRepo + ", strings=" + this.strings + ", lifecycleOwner=" + this.lifecycleOwner + ", fontProvider=" + this.fontProvider + ", identifier=" + this.identifier + ")";
    }
}
