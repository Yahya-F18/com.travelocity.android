package p360jv;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertySearchQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljv/t0;", "Lma/a;", "Liv/b$f0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Liv/b$f0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Liv/b$f0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jv.t0 */
/* loaded from: classes15.dex */
public final class C38230t0 implements InterfaceC46460a<PropertySearchQuery.PropertySearchListing> {

    /* renamed from: a */
    @NotNull
    public static final C38230t0 f147777a = new C38230t0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertySearchQuery.PropertySearchListing fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PropertySearchQuery.OnLodgingCard onLodgingCardM114366a;
        PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacementFromJson;
        PropertySearchQuery.OnEGDSStandardMessagingCard onEGDSStandardMessagingCardFromJson;
        PropertySearchQuery.OnPropertySearchListingsOverfilteredCard onPropertySearchListingsOverfilteredCardFromJson;
        PropertySearchQuery.OnPropertySearchListingsSoldOutCard onPropertySearchListingsSoldOutCardFromJson;
        PropertySearchQuery.OnPropertySearchListingPlaceholder onPropertySearchListingPlaceholderFromJson;
        PropertySearchQuery.OnLodgingHeading onLodgingHeadingFromJson;
        PropertySearchQuery.OnShoppingListingContainer onShoppingListingContainerFromJson;
        PropertySearchQuery.OnNestedListingContainer onNestedListingContainerFromJson;
        PropertySearchQuery.OnFlexibleDateSearchCard onFlexibleDateSearchCardFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PropertySearchQuery.OnShoppingBanner onShoppingBannerFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onLodgingCardM114366a = C38176b0.f147661a.fromJson(reader, customScalarAdapters);
        } else {
            onLodgingCardM114366a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SponsoredContentPlacement"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onSponsoredContentPlacementFromJson = C38206l0.f147730a.fromJson(reader, customScalarAdapters);
        } else {
            onSponsoredContentPlacementFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSStandardMessagingCardFromJson = C38243y.f147802a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSStandardMessagingCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertySearchListingsOverfilteredCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPropertySearchListingsOverfilteredCardFromJson = C38194h0.f147703a.fromJson(reader, customScalarAdapters);
        } else {
            onPropertySearchListingsOverfilteredCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertySearchListingsSoldOutCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPropertySearchListingsSoldOutCardFromJson = C38197i0.f147709a.fromJson(reader, customScalarAdapters);
        } else {
            onPropertySearchListingsSoldOutCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PropertySearchListingPlaceholder"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPropertySearchListingPlaceholderFromJson = C38191g0.f147696a.fromJson(reader, customScalarAdapters);
        } else {
            onPropertySearchListingPlaceholderFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("LodgingHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onLodgingHeadingFromJson = C38182d0.f147675a.fromJson(reader, customScalarAdapters);
        } else {
            onLodgingHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("ShoppingListingContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onShoppingListingContainerFromJson = C38203k0.f147723a.fromJson(reader, customScalarAdapters);
        } else {
            onShoppingListingContainerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("NestedListingContainer"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onNestedListingContainerFromJson = C38188f0.f147689a.fromJson(reader, customScalarAdapters);
        } else {
            onNestedListingContainerFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("FlexibleDateSearchCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onFlexibleDateSearchCardFromJson = C38245z.f147806a.fromJson(reader, customScalarAdapters);
        } else {
            onFlexibleDateSearchCardFromJson = null;
        }
        PropertySearchQuery.OnLodgingCard onLodgingCard = onLodgingCardM114366a;
        if (C46487n.m146445c(C46487n.m146453k("ShoppingBanner"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onShoppingBannerFromJson = C38200j0.f147716a.fromJson(reader, customScalarAdapters);
        }
        return new PropertySearchQuery.PropertySearchListing(strFromJson, onLodgingCard, onSponsoredContentPlacementFromJson, onEGDSStandardMessagingCardFromJson, onPropertySearchListingsOverfilteredCardFromJson, onPropertySearchListingsSoldOutCardFromJson, onPropertySearchListingPlaceholderFromJson, onLodgingHeadingFromJson, onShoppingListingContainerFromJson, onNestedListingContainerFromJson, onFlexibleDateSearchCardFromJson, onShoppingBannerFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertySearchQuery.PropertySearchListing value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnLodgingCard() != null) {
            C38176b0.f147661a.toJson(writer, customScalarAdapters, value.getOnLodgingCard());
        }
        if (value.getOnSponsoredContentPlacement() != null) {
            C38206l0.f147730a.toJson(writer, customScalarAdapters, value.getOnSponsoredContentPlacement());
        }
        if (value.getOnEGDSStandardMessagingCard() != null) {
            C38243y.f147802a.toJson(writer, customScalarAdapters, value.getOnEGDSStandardMessagingCard());
        }
        if (value.getOnPropertySearchListingsOverfilteredCard() != null) {
            C38194h0.f147703a.toJson(writer, customScalarAdapters, value.getOnPropertySearchListingsOverfilteredCard());
        }
        if (value.getOnPropertySearchListingsSoldOutCard() != null) {
            C38197i0.f147709a.toJson(writer, customScalarAdapters, value.getOnPropertySearchListingsSoldOutCard());
        }
        if (value.getOnPropertySearchListingPlaceholder() != null) {
            C38191g0.f147696a.toJson(writer, customScalarAdapters, value.getOnPropertySearchListingPlaceholder());
        }
        if (value.getOnLodgingHeading() != null) {
            C38182d0.f147675a.toJson(writer, customScalarAdapters, value.getOnLodgingHeading());
        }
        if (value.getOnShoppingListingContainer() != null) {
            C38203k0.f147723a.toJson(writer, customScalarAdapters, value.getOnShoppingListingContainer());
        }
        if (value.getOnNestedListingContainer() != null) {
            C38188f0.f147689a.toJson(writer, customScalarAdapters, value.getOnNestedListingContainer());
        }
        if (value.getOnFlexibleDateSearchCard() != null) {
            C38245z.f147806a.toJson(writer, customScalarAdapters, value.getOnFlexibleDateSearchCard());
        }
        if (value.getOnShoppingBanner() != null) {
            C38200j0.f147716a.toJson(writer, customScalarAdapters, value.getOnShoppingBanner());
        }
    }
}
