package com.expedia.packages.error.tracking;

import com.expedia.analytics.tracking.data.UISPrimeData;
import com.expedia.analytics.tracking.helpers.ParentViewProvider;
import com.expedia.analytics.tracking.uisPrime.Component;
import com.expedia.analytics.tracking.uisPrime.EventType;
import com.expedia.analytics.tracking.uisPrime.ExtensionProvider;
import com.expedia.analytics.tracking.uisPrime.UISPrimeTracking;
import com.expedia.packages.error.tracking.PackagesErrorTrackingImpl;
import com.expedia.packages.shared.PkgScreen;
import com.expedia.packages.tracking.PackagesPageIdentityProvider;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u0019\u001a\u00020\u001a2\u0018\u0010\u001b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\u001d0\u001c2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u001aH\u0016J\u0010\u0010!\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R+\u0010\f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017¨\u0006#"}, m122960d2 = {"Lcom/expedia/packages/error/tracking/PackagesErrorTrackingImpl;", "Lcom/expedia/packages/error/tracking/PackagesErrorTracking;", "uisPrimeTracking", "Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;", "extensionProvider", "Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;", "packagesPageIdentityProvider", "Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;", "parentViewProvider", "Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;", "<init>", "(Lcom/expedia/analytics/tracking/uisPrime/UISPrimeTracking;Lcom/expedia/analytics/tracking/uisPrime/ExtensionProvider;Lcom/expedia/packages/tracking/PackagesPageIdentityProvider;Lcom/expedia/analytics/tracking/helpers/ParentViewProvider;)V", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "", "", "", "getExtensions", "()Ljava/util/Map;", "extensions$delegate", "Lkotlin/Lazy;", "parentView", "Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "getParentView", "()Lcom/expedia/analytics/tracking/data/UISPrimeData$ParentView;", "parentView$delegate", "trackClickEvent", "", "analyticsList", "", "Lkotlin/Pair;", "screenName", "Lcom/expedia/packages/shared/PkgScreen;", "clearExtensions", "getPageIdentity", "Lcom/expedia/analytics/tracking/data/UISPrimeData$PageIdentity;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class PackagesErrorTrackingImpl implements PackagesErrorTracking {
    public static final int $stable = 8;

    @NotNull
    private final ExtensionProvider extensionProvider;

    /* renamed from: extensions$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy extensions;

    @NotNull
    private final PackagesPageIdentityProvider packagesPageIdentityProvider;

    /* renamed from: parentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentView;

    @NotNull
    private final ParentViewProvider parentViewProvider;

    @NotNull
    private final UISPrimeTracking uisPrimeTracking;

    /* compiled from: PackagesErrorTrackingImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PkgScreen.values().length];
            try {
                iArr[PkgScreen.HSR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PkgScreen.HIS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PkgScreen.UDP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PackagesErrorTrackingImpl(@NotNull UISPrimeTracking uisPrimeTracking, @NotNull ExtensionProvider extensionProvider, @NotNull PackagesPageIdentityProvider packagesPageIdentityProvider, @NotNull ParentViewProvider parentViewProvider) {
        Intrinsics.checkNotNullParameter(uisPrimeTracking, "uisPrimeTracking");
        Intrinsics.checkNotNullParameter(extensionProvider, "extensionProvider");
        Intrinsics.checkNotNullParameter(packagesPageIdentityProvider, "packagesPageIdentityProvider");
        Intrinsics.checkNotNullParameter(parentViewProvider, "parentViewProvider");
        this.uisPrimeTracking = uisPrimeTracking;
        this.extensionProvider = extensionProvider;
        this.packagesPageIdentityProvider = packagesPageIdentityProvider;
        this.parentViewProvider = parentViewProvider;
        this.extensions = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: i83.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesErrorTrackingImpl.extensions_delegate$lambda$0(this.f128471d);
            }
        });
        this.parentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: i83.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PackagesErrorTrackingImpl.parentView_delegate$lambda$1(this.f128472d);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensions_delegate$lambda$0(PackagesErrorTrackingImpl packagesErrorTrackingImpl) {
        return packagesErrorTrackingImpl.extensionProvider.getExtension(Component.PackagesErrorScreen.INSTANCE);
    }

    private final Map<String, Object> getExtensions() {
        return (Map) this.extensions.getValue();
    }

    private final UISPrimeData.PageIdentity getPageIdentity(PkgScreen screenName) {
        int i14 = WhenMappings.$EnumSwitchMapping$0[screenName.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? this.packagesPageIdentityProvider.getResultsPageIdentity(0) : this.packagesPageIdentityProvider.getRateDetailsPageIdentity() : this.packagesPageIdentityProvider.getHISPageIdentity() : this.packagesPageIdentityProvider.getHSRPageIdentity();
    }

    private final UISPrimeData.ParentView getParentView() {
        return (UISPrimeData.ParentView) this.parentView.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UISPrimeData.ParentView parentView_delegate$lambda$1(PackagesErrorTrackingImpl packagesErrorTrackingImpl) {
        return packagesErrorTrackingImpl.parentViewProvider.getParentView(packagesErrorTrackingImpl.getExtensions());
    }

    @Override // com.expedia.packages.error.tracking.PackagesErrorTracking
    public void clearExtensions() {
        ExtensionProvider extensionProvider = this.extensionProvider;
        Intrinsics.m123813h(extensionProvider, "null cannot be cast to non-null type com.expedia.packages.error.tracking.PackagesErrorScreenExtensionProviderImpl");
        ((PackagesErrorScreenExtensionProviderImpl) extensionProvider).clearExtensions();
    }

    @Override // com.expedia.packages.error.tracking.PackagesErrorTracking
    public void trackClickEvent(@NotNull List<Pair<String, String>> analyticsList, @NotNull PkgScreen screenName) {
        Intrinsics.checkNotNullParameter(analyticsList, "analyticsList");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.uisPrimeTracking.trackReferrer(analyticsList, getPageIdentity(screenName), getParentView(), EventType.Click.INSTANCE);
    }
}
