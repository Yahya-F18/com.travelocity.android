package re;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.PackageSearchResultsListingFragment;

/* compiled from: PackageSearchResultsListingFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/ba0;", "Lma/a;", "Lre/u90;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/u90;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/u90;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class ba0 implements InterfaceC46460a<PackageSearchResultsListingFragment> {

    /* renamed from: a */
    @NotNull
    public static final ba0 f255820a = new ba0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    /* renamed from: c */
    public static final int f255822c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackageSearchResultsListingFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        PackageSearchResultsListingFragment.OnPackageCard onPackageCardFromJson;
        PackageSearchResultsListingFragment.OnEGDSHeading onEGDSHeadingFromJson;
        PackageSearchResultsListingFragment.OnPackageUIMessagingCard onPackageUIMessagingCardFromJson;
        PackageSearchResultsListingFragment.OnEGDSStandardMessagingCard onEGDSStandardMessagingCardFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        PackageSearchResultsListingFragment.OnPackageUIClientIllustrationCard onPackageUIClientIllustrationCardFromJson = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("PackageCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPackageCardFromJson = y90.f261196a.fromJson(reader, customScalarAdapters);
        } else {
            onPackageCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSHeading"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSHeadingFromJson = w90.f260772a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSHeadingFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PackageUIMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPackageUIMessagingCardFromJson = aa0.f255603a.fromJson(reader, customScalarAdapters);
        } else {
            onPackageUIMessagingCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("EGDSStandardMessagingCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onEGDSStandardMessagingCardFromJson = x90.f261008a.fromJson(reader, customScalarAdapters);
        } else {
            onEGDSStandardMessagingCardFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("PackageUIClientIllustrationCard"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            onPackageUIClientIllustrationCardFromJson = z90.f261508a.fromJson(reader, customScalarAdapters);
        }
        return new PackageSearchResultsListingFragment(strFromJson, onPackageCardFromJson, onEGDSHeadingFromJson, onPackageUIMessagingCardFromJson, onEGDSStandardMessagingCardFromJson, onPackageUIClientIllustrationCardFromJson);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackageSearchResultsListingFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getOnPackageCard() != null) {
            y90.f261196a.toJson(writer, customScalarAdapters, value.getOnPackageCard());
        }
        if (value.getOnEGDSHeading() != null) {
            w90.f260772a.toJson(writer, customScalarAdapters, value.getOnEGDSHeading());
        }
        if (value.getOnPackageUIMessagingCard() != null) {
            aa0.f255603a.toJson(writer, customScalarAdapters, value.getOnPackageUIMessagingCard());
        }
        if (value.getOnEGDSStandardMessagingCard() != null) {
            x90.f261008a.toJson(writer, customScalarAdapters, value.getOnEGDSStandardMessagingCard());
        }
        if (value.getOnPackageUIClientIllustrationCard() != null) {
            z90.f261508a.toJson(writer, customScalarAdapters, value.getOnPackageUIClientIllustrationCard());
        }
    }
}
