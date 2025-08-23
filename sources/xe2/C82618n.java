package xe2;

import android.annotation.SuppressLint;
import aw3.InterfaceC5606j;
import cd2.AbstractC7918j1;
import cd2.BrandResultListingLodgingAdTarget;
import cd2.C7963u;
import cd2.C7976x0;
import cd2.InterfaceC7947q;
import cd2.SponsoredContentCarouselLodgingData;
import cd2.SponsoredContentLodgingData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.quantummetric.instrument.BuildConfig;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import jo.DiscoveryItemsGroup;
import js2.AbstractC37958f;
import js2.C37955c;
import js2.C37960h;
import kotlin.C53493s2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DestinationInput;
import md0.MultiItemSearchContextInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingContextInput;
import md0.SponsoredContentContextInput;
import md0.cm3;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p760y0.SnapshotStateMap;
import pz2.InterfaceC61717d;
import tj0.ComponentFailed;
import tj0.ComponentReadyForInteraction;
import tz2.AbstractC74583o;
import uz2.AbstractC76863d;
import uz2.InterfaceC76873n;
import w12.EnumC78671a;
import x20.BrandResultListingQuery;
import x20.MultiListingAdQuery;
import x20.SponsoredContentImageGalleryQuery;
import xv3.InterfaceC84103o0;
import z20.BrandResultListing;
import z20.MultiListingAdCarousel;
import z20.SponsoredContentBeacon;
import z20.SponsoredContentImageGallery;

/* compiled from: SponsoredContentLazyFetch.kt */
@Metadata(m122959d1 = {"\u0000Ä\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001DB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J0\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J0\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0011\u0010\u0010JS\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000e0\u0012H\u0087@¢\u0006\u0004\b\u0017\u0010\u0018J:\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2!\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000e0\u0012H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001f\u001a\u00020\u000e2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u000e2\u0006\u0010!\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b&\u0010%J'\u0010,\u001a\u00020+2\u0006\u0010'\u001a\u00020\n2\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010-J!\u00101\u001a\u0004\u0018\u0001002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b1\u00102J#\u00105\u001a\u0004\u0018\u0001042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u000103H\u0002¢\u0006\u0004\b5\u00106J6\u0010:\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020908072\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b:\u0010;J>\u0010>\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020=08072\u0006\u0010)\u001a\u00020(2\u0006\u0010<\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\b>\u0010?J>\u0010A\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020@08072\u0006\u0010)\u001a\u00020(2\u0006\u0010<\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0082@¢\u0006\u0004\bA\u0010?J\u000f\u0010B\u001a\u00020+H\u0002¢\u0006\u0004\bB\u0010CR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER#\u0010K\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020(0F8\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR#\u0010N\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020(0F8\u0006¢\u0006\f\n\u0004\bL\u0010H\u001a\u0004\bM\u0010JR3\u0010U\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020(0Oj\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020(`P8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR$\u0010\\\u001a\u0004\u0018\u00010(8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010_R\u001b\u0010d\u001a\u00020`8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010a\u001a\u0004\bb\u0010cR#\u0010i\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\"0e8\u0006¢\u0006\f\n\u0004\b>\u0010f\u001a\u0004\bg\u0010h¨\u0006j"}, m122960d2 = {"Lxe2/n;", "", "Ltz2/o;", "experimentProvider", "<init>", "(Ltz2/o;)V", "Lmd0/u40;", "context", "Luz2/n;", "sharedUIRepo", "Lcd2/x0;", "viewModel", "", "lastVisibleIndexOfPropertyList", "", Defaults.ABLY_VERSION_PARAM, "(Lmd0/u40;Luz2/n;Lcd2/x0;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "u", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "w", "(Lmd0/u40;Luz2/n;Lcd2/x0;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Lcd2/x0;Lkotlin/jvm/functions/Function1;)V", "Lmd0/db3;", "shoppingContextInput", "Lcd2/q;", "lodgingPropertyListingConfig", "s", "(Lmd0/db3;Lcd2/q;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lxe2/a;", "loaderState", "z", "(ILxe2/a;)V", "A", "srpViewModel", "Lxe2/f;", "lazyData", "lastVisibleIndex", "", "y", "(Lcd2/x0;Lxe2/f;I)Z", "Lcd2/g3;", "data", "Lx20/a;", "g", "(Lmd0/u40;Lcd2/g3;)Lx20/a;", "Lcd2/f3;", "Lx20/f;", "h", "(Lmd0/u40;Lcd2/f3;)Lx20/f;", "Law3/i;", "Luz2/d;", "Lx20/f$d;", "k", "(Lxe2/f;Lmd0/u40;Luz2/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "placementIndex", "Lx20/a$c;", "i", "(Lxe2/f;ILmd0/u40;Luz2/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lx20/g$b;", "j", "t", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltz2/o;", "Ljava/util/concurrent/ConcurrentHashMap;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "o", "()Ljava/util/concurrent/ConcurrentHashMap;", "lodgingBRLRequestMap", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "p", "lodgingDEGRequestMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "d", "Ljava/util/HashMap;", "n", "()Ljava/util/HashMap;", "carsBrlRequestMap", "e", "Lxe2/f;", "q", "()Lxe2/f;", "x", "(Lxe2/f;)V", "scFbcAdLazyData", PhoneLaunchActivity.TAG, "Lmd0/db3;", "Lcd2/q;", "", "Lkotlin/Lazy;", "r", "()Ljava/lang/String;", "viewId", "Ly0/x;", "Ly0/x;", "m", "()Ly0/x;", "adDataLazyLoadStatusMap", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xe2.n */
/* loaded from: classes19.dex */
public final class C82618n {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: k */
    public static final int f341023k = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final AbstractC74583o experimentProvider;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<Integer, SponsoredContentLazyFetchData> lodgingBRLRequestMap;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<Integer, SponsoredContentLazyFetchData> lodgingDEGRequestMap;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final HashMap<Integer, SponsoredContentLazyFetchData> carsBrlRequestMap;

    /* renamed from: e, reason: from kotlin metadata */
    public SponsoredContentLazyFetchData scFbcAdLazyData;

    /* renamed from: f, reason: from kotlin metadata */
    public ShoppingContextInput shoppingContextInput;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC7947q lodgingPropertyListingConfig;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewId;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final SnapshotStateMap<Integer, EnumC82592a> adDataLazyLoadStatusMap;

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJC\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lxe2/n$a;", "", "<init>", "()V", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lmd0/cm3;", "productType", "Lpz2/d;", "mesoCarsLazyLoadExperiment", "b", "(ILmd0/cm3;Lpz2/d;)Ljava/lang/Integer;", "Liv/b$f0;", "propertySearchListing", "Liv/b$x;", "sponsoredContentPlacement", "Lmd0/w23;", "propertySearchCriteria", "Lmd0/ty2;", "productShoppingCriteriaInput", "Lxe2/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILiv/b$f0;Liv/b$x;Lmd0/w23;Lmd0/ty2;Lpz2/d;)Lxe2/f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe2.n$a, reason: from kotlin metadata */
    public static final class Companion {

        /* compiled from: SponsoredContentLazyFetch.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xe2.n$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90304a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f341033a;

            static {
                int[] iArr = new int[cm3.values().length];
                try {
                    iArr[cm3.f189269i.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[cm3.f189275o.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f341033a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final SponsoredContentLazyFetchData m260963a(int index, @NotNull PropertySearchQuery.PropertySearchListing propertySearchListing, @NotNull PropertySearchQuery.OnSponsoredContentPlacement sponsoredContentPlacement, PropertySearchCriteriaInput propertySearchCriteria, ProductShoppingCriteriaInput productShoppingCriteriaInput, @NotNull InterfaceC61717d mesoCarsLazyLoadExperiment) {
            Intrinsics.checkNotNullParameter(propertySearchListing, "propertySearchListing");
            Intrinsics.checkNotNullParameter(sponsoredContentPlacement, "sponsoredContentPlacement");
            Intrinsics.checkNotNullParameter(mesoCarsLazyLoadExperiment, "mesoCarsLazyLoadExperiment");
            cm3 productType = sponsoredContentPlacement.getSponsoredContentPlacement().getProductType();
            Integer numM260964b = m260964b(index, productType, mesoCarsLazyLoadExperiment);
            SponsoredContentCarouselLodgingData sponsoredContentCarouselLodgingDataM260975C0 = null;
            if (numM260964b == null) {
                return null;
            }
            int iIntValue = numM260964b.intValue();
            int i14 = C90304a.f341033a[productType.ordinal()];
            if (i14 == 1) {
                PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement = propertySearchListing.getOnSponsoredContentPlacement();
                return new SponsoredContentLazyFetchData(iIntValue, productType, SponsoredContentLodgingData.m32461b(C82639x0.m260981F0(onSponsoredContentPlacement != null ? onSponsoredContentPlacement.getSponsoredContentPlacement() : null), null, null, null, null, null, productShoppingCriteriaInput, 0, 95, null), null, null, 24, null);
            }
            if (i14 != 2) {
                PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement2 = propertySearchListing.getOnSponsoredContentPlacement();
                return new SponsoredContentLazyFetchData(iIntValue, productType, SponsoredContentLodgingData.m32461b(C82639x0.m260981F0(onSponsoredContentPlacement2 != null ? onSponsoredContentPlacement2.getSponsoredContentPlacement() : null), null, null, null, null, null, C37960h.m113783b(propertySearchCriteria), 0, 95, null), null, null, 24, null);
            }
            if (propertySearchCriteria != null) {
                PropertySearchQuery.OnSponsoredContentPlacement onSponsoredContentPlacement3 = propertySearchListing.getOnSponsoredContentPlacement();
                sponsoredContentCarouselLodgingDataM260975C0 = C82639x0.m260975C0(propertySearchCriteria, onSponsoredContentPlacement3 != null ? onSponsoredContentPlacement3.getSponsoredContentPlacement() : null);
            }
            return new SponsoredContentLazyFetchData(iIntValue, productType, null, sponsoredContentCarouselLodgingDataM260975C0, null, 20, null);
        }

        /* renamed from: b */
        public final Integer m260964b(int index, @NotNull cm3 productType, @NotNull InterfaceC61717d mesoCarsLazyLoadExperiment) {
            Intrinsics.checkNotNullParameter(productType, "productType");
            Intrinsics.checkNotNullParameter(mesoCarsLazyLoadExperiment, "mesoCarsLazyLoadExperiment");
            if (C90304a.f341033a[productType.ordinal()] == 1) {
                return Integer.valueOf(index - (mesoCarsLazyLoadExperiment.isVariant1() ? EnumC82620o.f341110f.getPrefetchItemFactor() : EnumC82620o.f341111g.getPrefetchItemFactor()));
            }
            return Integer.valueOf(index - 4);
        }

        public Companion() {
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe2.n$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f341034a;

        static {
            int[] iArr = new int[cm3.values().length];
            try {
                iArr[cm3.f189272l.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cm3.f189274n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f341034a = iArr;
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {531}, m123677m = "fetchBRLSponsoredContent")
    /* renamed from: xe2.n$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f341035d;

        /* renamed from: f */
        public int f341037f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f341035d = obj;
            this.f341037f |= Integer.MIN_VALUE;
            return C82618n.this.m260945i(null, 0, null, null, this);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {554}, m123677m = "fetchDegSponsoredContent")
    /* renamed from: xe2.n$d */
    public static final class d extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f341038d;

        /* renamed from: f */
        public int f341040f;

        public d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f341038d = obj;
            this.f341040f |= Integer.MIN_VALUE;
            return C82618n.this.m260946j(null, 0, null, null, this);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {516}, m123677m = "fetchFBCSponsoredContent")
    /* renamed from: xe2.n$e */
    public static final class e extends ContinuationImpl {

        /* renamed from: d */
        public Object f341041d;

        /* renamed from: e */
        public /* synthetic */ Object f341042e;

        /* renamed from: g */
        public int f341044g;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f341042e = obj;
            this.f341044g |= Integer.MIN_VALUE;
            return C82618n.this.m260947k(null, null, null, this);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {200}, m123677m = "loadBrlSponsoredContent")
    /* renamed from: xe2.n$f */
    public static final class f extends ContinuationImpl {

        /* renamed from: d */
        public Object f341045d;

        /* renamed from: e */
        public Object f341046e;

        /* renamed from: f */
        public Object f341047f;

        /* renamed from: g */
        public Object f341048g;

        /* renamed from: h */
        public Object f341049h;

        /* renamed from: i */
        public int f341050i;

        /* renamed from: j */
        public /* synthetic */ Object f341051j;

        /* renamed from: l */
        public int f341053l;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f341051j = obj;
            this.f341053l |= Integer.MIN_VALUE;
            return C82618n.this.m260957u(null, null, null, 0, this);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager$loadBrlSponsoredContent$2$1", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {202, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "invokeSuspend")
    /* renamed from: xe2.n$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f341054d;

        /* renamed from: e */
        public /* synthetic */ Object f341055e;

        /* renamed from: g */
        public final /* synthetic */ SponsoredContentLazyFetchData f341057g;

        /* renamed from: h */
        public final /* synthetic */ int f341058h;

        /* renamed from: i */
        public final /* synthetic */ ContextInput f341059i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC76873n f341060j;

        /* renamed from: k */
        public final /* synthetic */ C7976x0 f341061k;

        /* renamed from: l */
        public final /* synthetic */ String f341062l;

        /* compiled from: SponsoredContentLazyFetch.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lx20/a$c;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager$loadBrlSponsoredContent$2$1$1", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: xe2.n$g$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends BrandResultListingQuery.Data>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f341063d;

            /* renamed from: e */
            public final /* synthetic */ C82618n f341064e;

            /* renamed from: f */
            public final /* synthetic */ int f341065f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C82618n c82618n, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f341064e = c82618n;
                this.f341065f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f341064e, this.f341065f, continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<BrandResultListingQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f341063d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f341064e.m260962z(this.f341065f, EnumC82592a.f340907f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends BrandResultListingQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return invoke2((InterfaceC5606j<? super AbstractC76863d<BrandResultListingQuery.Data>>) interfaceC5606j, continuation);
            }
        }

        /* compiled from: SponsoredContentLazyFetch.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xe2.n$g$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C82618n f341066d;

            /* renamed from: e */
            public final /* synthetic */ int f341067e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f341068f;

            /* renamed from: g */
            public final /* synthetic */ C7976x0 f341069g;

            /* renamed from: h */
            public final /* synthetic */ String f341070h;

            public b(C82618n c82618n, int i14, InterfaceC84103o0 interfaceC84103o0, C7976x0 c7976x0, String str) {
                this.f341066d = c82618n;
                this.f341067e = i14;
                this.f341068f = interfaceC84103o0;
                this.f341069g = c7976x0;
                this.f341070h = str;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<BrandResultListingQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                BrandResultListing brandResultListing;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f341066d.m260962z(this.f341067e, EnumC82592a.f340907f);
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    BrandResultListingQuery.BrandResultListing brandResultListing2 = ((BrandResultListingQuery.Data) success.mo240752a()).getSponsoredContent().getBrandResultListing();
                    if (brandResultListing2 == null || (brandResultListing = brandResultListing2.getBrandResultListing()) == null) {
                        this.f341069g.m32875j5(this.f341067e, null);
                    } else {
                        C7976x0 c7976x0 = this.f341069g;
                        int i14 = this.f341067e;
                        C82618n c82618n = this.f341066d;
                        String str = this.f341070h;
                        c7976x0.m32875j5(i14, brandResultListing);
                        c7976x0.updateTraceIdsMap(brandResultListing, C37955c.m113770a(success.mo240753b()));
                        c7976x0.m32870g5(new ComponentReadyForInteraction(c82618n.m260954r(), str, 0, null, 12, null));
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f341066d.m260962z(this.f341067e, EnumC82592a.f340906e);
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f341066d.m260962z(this.f341067e, EnumC82592a.f340907f);
                    this.f341069g.m32875j5(this.f341067e, null);
                    this.f341069g.m32870g5(new ComponentFailed(this.f341066d.m260954r(), this.f341070h, 0, ((AbstractC76863d.Error) abstractC76863d).getThrowable(), null, 20, null));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(SponsoredContentLazyFetchData sponsoredContentLazyFetchData, int i14, ContextInput contextInput, InterfaceC76873n interfaceC76873n, C7976x0 c7976x0, String str, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f341057g = sponsoredContentLazyFetchData;
            this.f341058h = i14;
            this.f341059i = contextInput;
            this.f341060j = interfaceC76873n;
            this.f341061k = c7976x0;
            this.f341062l = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = C82618n.this.new g(this.f341057g, this.f341058h, this.f341059i, this.f341060j, this.f341061k, this.f341062l, continuation);
            gVar.f341055e = obj;
            return gVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
        
            if (r11.collect(r3, r9) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f341054d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L25
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r12)     // Catch: java.lang.Exception -> L6b
                goto L85
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1b:
                java.lang.Object r1 = r11.f341055e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r12)     // Catch: java.lang.Exception -> L6b
                r9 = r11
            L23:
                r6 = r1
                goto L43
            L25:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.f341055e
                r1 = r12
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                xe2.n r4 = xe2.C82618n.this     // Catch: java.lang.Exception -> L6b
                xe2.f r5 = r11.f341057g     // Catch: java.lang.Exception -> L6b
                int r6 = r11.f341058h     // Catch: java.lang.Exception -> L6b
                md0.u40 r7 = r11.f341059i     // Catch: java.lang.Exception -> L6b
                uz2.n r8 = r11.f341060j     // Catch: java.lang.Exception -> L6b
                r11.f341055e = r1     // Catch: java.lang.Exception -> L6b
                r11.f341054d = r3     // Catch: java.lang.Exception -> L6b
                r9 = r11
                java.lang.Object r12 = xe2.C82618n.m260937b(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L6b
                if (r12 != r0) goto L23
                goto L6a
            L43:
                aw3.i r12 = (aw3.InterfaceC5604i) r12     // Catch: java.lang.Exception -> L6b
                xe2.n$g$a r11 = new xe2.n$g$a     // Catch: java.lang.Exception -> L6b
                xe2.n r1 = xe2.C82618n.this     // Catch: java.lang.Exception -> L6b
                int r3 = r9.f341058h     // Catch: java.lang.Exception -> L6b
                r10 = 0
                r11.<init>(r1, r3, r10)     // Catch: java.lang.Exception -> L6b
                aw3.i r11 = aw3.C5608k.m25670U(r12, r11)     // Catch: java.lang.Exception -> L6b
                xe2.n$g$b r3 = new xe2.n$g$b     // Catch: java.lang.Exception -> L6b
                xe2.n r4 = xe2.C82618n.this     // Catch: java.lang.Exception -> L6b
                int r5 = r9.f341058h     // Catch: java.lang.Exception -> L6b
                cd2.x0 r7 = r9.f341061k     // Catch: java.lang.Exception -> L6b
                java.lang.String r8 = r9.f341062l     // Catch: java.lang.Exception -> L6b
                r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L6b
                r9.f341055e = r10     // Catch: java.lang.Exception -> L6b
                r9.f341054d = r2     // Catch: java.lang.Exception -> L6b
                java.lang.Object r11 = r11.collect(r3, r9)     // Catch: java.lang.Exception -> L6b
                if (r11 != r0) goto L85
            L6a:
                return r0
            L6b:
                r0 = move-exception
                r11 = r0
                java.lang.String r11 = r11.getMessage()
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>()
                java.lang.String r0 = "Error fetching BRL sponsored content: "
                r12.append(r0)
                r12.append(r11)
                java.lang.String r11 = r12.toString()
                s02.C67008c.m210068a(r11)
            L85:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: xe2.C82618n.g.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {BuildConfig.VERSION_CODE}, m123677m = "loadDegSponsoredContent")
    /* renamed from: xe2.n$h */
    public static final class h extends ContinuationImpl {

        /* renamed from: d */
        public Object f341071d;

        /* renamed from: e */
        public Object f341072e;

        /* renamed from: f */
        public Object f341073f;

        /* renamed from: g */
        public Object f341074g;

        /* renamed from: h */
        public Object f341075h;

        /* renamed from: i */
        public int f341076i;

        /* renamed from: j */
        public /* synthetic */ Object f341077j;

        /* renamed from: l */
        public int f341079l;

        public h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f341077j = obj;
            this.f341079l |= Integer.MIN_VALUE;
            return C82618n.this.m260958v(null, null, null, 0, this);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager$loadDegSponsoredContent$2$1", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {137, 145}, m123677m = "invokeSuspend")
    /* renamed from: xe2.n$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f341080d;

        /* renamed from: e */
        public /* synthetic */ Object f341081e;

        /* renamed from: g */
        public final /* synthetic */ SponsoredContentLazyFetchData f341083g;

        /* renamed from: h */
        public final /* synthetic */ int f341084h;

        /* renamed from: i */
        public final /* synthetic */ ContextInput f341085i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC76873n f341086j;

        /* renamed from: k */
        public final /* synthetic */ C7976x0 f341087k;

        /* renamed from: l */
        public final /* synthetic */ String f341088l;

        /* compiled from: SponsoredContentLazyFetch.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lx20/g$b;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager$loadDegSponsoredContent$2$1$1", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: xe2.n$i$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends SponsoredContentImageGalleryQuery.Data>>, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f341089d;

            /* renamed from: e */
            public final /* synthetic */ C82618n f341090e;

            /* renamed from: f */
            public final /* synthetic */ int f341091f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C82618n c82618n, int i14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f341090e = c82618n;
                this.f341091f = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f341090e, this.f341091f, continuation);
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<SponsoredContentImageGalleryQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f341089d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                this.f341090e.m260942A(this.f341091f, EnumC82592a.f340907f);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends SponsoredContentImageGalleryQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
                return invoke2((InterfaceC5606j<? super AbstractC76863d<SponsoredContentImageGalleryQuery.Data>>) interfaceC5606j, continuation);
            }
        }

        /* compiled from: SponsoredContentLazyFetch.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: xe2.n$i$b */
        public static final class b<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ C82618n f341092d;

            /* renamed from: e */
            public final /* synthetic */ int f341093e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f341094f;

            /* renamed from: g */
            public final /* synthetic */ C7976x0 f341095g;

            /* renamed from: h */
            public final /* synthetic */ String f341096h;

            public b(C82618n c82618n, int i14, InterfaceC84103o0 interfaceC84103o0, C7976x0 c7976x0, String str) {
                this.f341092d = c82618n;
                this.f341093e = i14;
                this.f341094f = interfaceC84103o0;
                this.f341095g = c7976x0;
                this.f341096h = str;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<SponsoredContentImageGalleryQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
                SponsoredContentImageGallery sponsoredContentImageGallery;
                if (abstractC76863d instanceof AbstractC76863d.Success) {
                    this.f341092d.m260942A(this.f341093e, EnumC82592a.f340907f);
                    AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                    SponsoredContentImageGalleryQuery.ImageGallery imageGallery = ((SponsoredContentImageGalleryQuery.Data) success.mo240752a()).getSponsoredContent().getImageGallery();
                    if (imageGallery == null || (sponsoredContentImageGallery = imageGallery.getSponsoredContentImageGallery()) == null) {
                        this.f341095g.m32877k5(this.f341093e, null);
                    } else {
                        C7976x0 c7976x0 = this.f341095g;
                        int i14 = this.f341093e;
                        C82618n c82618n = this.f341092d;
                        String str = this.f341096h;
                        c7976x0.m32877k5(i14, sponsoredContentImageGallery);
                        c7976x0.updateTraceIdsMap(sponsoredContentImageGallery, C37955c.m113770a(success.mo240753b()));
                        c7976x0.m32870g5(new ComponentReadyForInteraction(c82618n.m260954r(), str, 0, null, 12, null));
                    }
                } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    this.f341092d.m260942A(this.f341093e, EnumC82592a.f340906e);
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f341092d.m260942A(this.f341093e, EnumC82592a.f340907f);
                    this.f341095g.m32877k5(this.f341093e, null);
                    this.f341095g.m32870g5(new ComponentFailed(this.f341092d.m260954r(), this.f341096h, 0, ((AbstractC76863d.Error) abstractC76863d).getThrowable(), null, 20, null));
                }
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(SponsoredContentLazyFetchData sponsoredContentLazyFetchData, int i14, ContextInput contextInput, InterfaceC76873n interfaceC76873n, C7976x0 c7976x0, String str, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f341083g = sponsoredContentLazyFetchData;
            this.f341084h = i14;
            this.f341085i = contextInput;
            this.f341086j = interfaceC76873n;
            this.f341087k = c7976x0;
            this.f341088l = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            i iVar = C82618n.this.new i(this.f341083g, this.f341084h, this.f341085i, this.f341086j, this.f341087k, this.f341088l, continuation);
            iVar.f341081e = obj;
            return iVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
        
            if (r11.collect(r3, r9) == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r11.f341080d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L25
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r12)     // Catch: java.lang.Exception -> L6b
                goto L85
            L13:
                java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                r11.<init>(r12)
                throw r11
            L1b:
                java.lang.Object r1 = r11.f341081e
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                kotlin.ResultKt.m122984b(r12)     // Catch: java.lang.Exception -> L6b
                r9 = r11
            L23:
                r6 = r1
                goto L43
            L25:
                kotlin.ResultKt.m122984b(r12)
                java.lang.Object r12 = r11.f341081e
                r1 = r12
                xv3.o0 r1 = (xv3.InterfaceC84103o0) r1
                xe2.n r4 = xe2.C82618n.this     // Catch: java.lang.Exception -> L6b
                xe2.f r5 = r11.f341083g     // Catch: java.lang.Exception -> L6b
                int r6 = r11.f341084h     // Catch: java.lang.Exception -> L6b
                md0.u40 r7 = r11.f341085i     // Catch: java.lang.Exception -> L6b
                uz2.n r8 = r11.f341086j     // Catch: java.lang.Exception -> L6b
                r11.f341081e = r1     // Catch: java.lang.Exception -> L6b
                r11.f341080d = r3     // Catch: java.lang.Exception -> L6b
                r9 = r11
                java.lang.Object r12 = xe2.C82618n.m260938c(r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Exception -> L6b
                if (r12 != r0) goto L23
                goto L6a
            L43:
                aw3.i r12 = (aw3.InterfaceC5604i) r12     // Catch: java.lang.Exception -> L6b
                xe2.n$i$a r11 = new xe2.n$i$a     // Catch: java.lang.Exception -> L6b
                xe2.n r1 = xe2.C82618n.this     // Catch: java.lang.Exception -> L6b
                int r3 = r9.f341084h     // Catch: java.lang.Exception -> L6b
                r10 = 0
                r11.<init>(r1, r3, r10)     // Catch: java.lang.Exception -> L6b
                aw3.i r11 = aw3.C5608k.m25670U(r12, r11)     // Catch: java.lang.Exception -> L6b
                xe2.n$i$b r3 = new xe2.n$i$b     // Catch: java.lang.Exception -> L6b
                xe2.n r4 = xe2.C82618n.this     // Catch: java.lang.Exception -> L6b
                int r5 = r9.f341084h     // Catch: java.lang.Exception -> L6b
                cd2.x0 r7 = r9.f341087k     // Catch: java.lang.Exception -> L6b
                java.lang.String r8 = r9.f341088l     // Catch: java.lang.Exception -> L6b
                r3.<init>(r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L6b
                r9.f341081e = r10     // Catch: java.lang.Exception -> L6b
                r9.f341080d = r2     // Catch: java.lang.Exception -> L6b
                java.lang.Object r11 = r11.collect(r3, r9)     // Catch: java.lang.Exception -> L6b
                if (r11 != r0) goto L85
            L6a:
                return r0
            L6b:
                r0 = move-exception
                r11 = r0
                java.lang.String r11 = r11.getMessage()
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                r12.<init>()
                java.lang.String r0 = "Error fetching DEG sponsored content: "
                r12.append(r0)
                r12.append(r11)
                java.lang.String r11 = r12.toString()
                s02.C67008c.m210068a(r11)
            L85:
                kotlin.Unit r11 = kotlin.Unit.f159932a
                return r11
            */
            throw new UnsupportedOperationException("Method not decompiled: xe2.C82618n.i.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {272, 278}, m123677m = "loadFbcSponsoredContent")
    /* renamed from: xe2.n$j */
    public static final class j extends ContinuationImpl {

        /* renamed from: d */
        public Object f341097d;

        /* renamed from: e */
        public Object f341098e;

        /* renamed from: f */
        public Object f341099f;

        /* renamed from: g */
        public Object f341100g;

        /* renamed from: h */
        public /* synthetic */ Object f341101h;

        /* renamed from: j */
        public int f341103j;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f341101h = obj;
            this.f341103j |= Integer.MIN_VALUE;
            return C82618n.this.m260959w(null, null, null, 0, null, this);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Law3/j;", "Luz2/d;", "Lx20/f$d;", "", "<anonymous>", "(Law3/j;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.sponsoredcontent.SponsoredContentLazyFetchManager$loadFbcSponsoredContent$2$1", m123675f = "SponsoredContentLazyFetch.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: xe2.n$k */
    public static final class k extends SuspendLambda implements Function2<InterfaceC5606j<? super AbstractC76863d<? extends MultiListingAdQuery.Data>>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f341104d;

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C82618n.this.new k(continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(InterfaceC5606j<? super AbstractC76863d<MultiListingAdQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return ((k) create(interfaceC5606j, continuation)).invokeSuspend(Unit.f159932a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f341104d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            SponsoredContentLazyFetchData scFbcAdLazyData = C82618n.this.getScFbcAdLazyData();
            if (scFbcAdLazyData != null) {
                scFbcAdLazyData.m260921f(EnumC82592a.f340907f);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC5606j<? super AbstractC76863d<? extends MultiListingAdQuery.Data>> interfaceC5606j, Continuation<? super Unit> continuation) {
            return invoke2((InterfaceC5606j<? super AbstractC76863d<MultiListingAdQuery.Data>>) interfaceC5606j, continuation);
        }
    }

    /* compiled from: SponsoredContentLazyFetch.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xe2.n$l */
    public static final class l<T> implements InterfaceC5606j {

        /* renamed from: d */
        public final /* synthetic */ C7976x0 f341106d;

        /* renamed from: e */
        public final /* synthetic */ C82618n f341107e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC7918j1, Unit> f341108f;

        /* renamed from: g */
        public final /* synthetic */ String f341109g;

        /* JADX WARN: Multi-variable type inference failed */
        public l(C7976x0 c7976x0, C82618n c82618n, Function1<? super AbstractC7918j1, Unit> function1, String str) {
            this.f341106d = c7976x0;
            this.f341107e = c82618n;
            this.f341108f = function1;
            this.f341109g = str;
        }

        @Override // aw3.InterfaceC5606j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(AbstractC76863d<MultiListingAdQuery.Data> abstractC76863d, Continuation<? super Unit> continuation) {
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                this.f341106d.m32879l5(abstractC76863d);
                AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                MultiListingAdQuery.MultiListingAd multiListingAd = ((MultiListingAdQuery.Data) success.mo240752a()).getSponsoredContent().getMultiListingAd();
                if (multiListingAd != null) {
                    C7976x0 c7976x0 = this.f341106d;
                    C82618n c82618n = this.f341107e;
                    String str = this.f341109g;
                    c7976x0.updateTraceIdsMap(multiListingAd, C37955c.m113770a(success.mo240753b()));
                    c7976x0.m32870g5(new ComponentReadyForInteraction(c82618n.m260954r(), str, 0, null, 12, null));
                }
                SponsoredContentLazyFetchData scFbcAdLazyData = this.f341107e.getScFbcAdLazyData();
                if (scFbcAdLazyData != null) {
                    scFbcAdLazyData.m260921f(EnumC82592a.f340907f);
                }
                this.f341107e.m260948l(this.f341106d, this.f341108f);
            } else if (abstractC76863d instanceof AbstractC76863d.Loading) {
                SponsoredContentLazyFetchData scFbcAdLazyData2 = this.f341107e.getScFbcAdLazyData();
                if (scFbcAdLazyData2 != null) {
                    scFbcAdLazyData2.m260921f(EnumC82592a.f340906e);
                }
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    throw new NoWhenBranchMatchedException();
                }
                SponsoredContentLazyFetchData scFbcAdLazyData3 = this.f341107e.getScFbcAdLazyData();
                if (scFbcAdLazyData3 != null) {
                    scFbcAdLazyData3.m260921f(EnumC82592a.f340907f);
                }
                this.f341106d.m32870g5(new ComponentFailed(this.f341107e.m260954r(), this.f341109g, 0, ((AbstractC76863d.Error) abstractC76863d).getThrowable(), null, 20, null));
            }
            return Unit.f159932a;
        }
    }

    public C82618n(@NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        this.experimentProvider = experimentProvider;
        this.lodgingBRLRequestMap = new ConcurrentHashMap<>();
        this.lodgingDEGRequestMap = new ConcurrentHashMap<>();
        this.carsBrlRequestMap = new HashMap<>();
        this.viewId = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: xe2.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C82618n.m260935B(this.f341017d);
            }
        });
        this.adDataLazyLoadStatusMap = C53493s2.m167621h();
    }

    /* renamed from: B */
    public static final String m260935B(C82618n c82618n) {
        if (!c82618n.experimentProvider.resolveExperiment(EnumC78671a.f322494a4.getId()).isControl()) {
            return "";
        }
        InterfaceC7947q interfaceC7947q = c82618n.lodgingPropertyListingConfig;
        String legacyScreenId = interfaceC7947q != null ? interfaceC7947q.getLegacyScreenId() : null;
        return legacyScreenId == null ? "" : legacyScreenId;
    }

    /* renamed from: A */
    public final void m260942A(int index, EnumC82592a loaderState) {
        SponsoredContentLazyFetchData sponsoredContentLazyFetchData = this.lodgingDEGRequestMap.get(Integer.valueOf(index));
        if (sponsoredContentLazyFetchData != null) {
            sponsoredContentLazyFetchData.m260921f(loaderState);
        }
    }

    /* renamed from: g */
    public final BrandResultListingQuery m260943g(ContextInput context, SponsoredContentLodgingData data) {
        ProductShoppingCriteriaInput productShoppingCriteriaInput = data.getProductShoppingCriteriaInput();
        if (productShoppingCriteriaInput == null) {
            return null;
        }
        String pageName = data.getPageName();
        if (pageName == null) {
            pageName = "";
        }
        String sponsoredContentId = data.getSponsoredContentId();
        String str = sponsoredContentId != null ? sponsoredContentId : "";
        BrandResultListingLodgingAdTarget target = data.getTarget();
        return new BrandResultListingQuery(context, new SponsoredContentContextInput(pageName, str, new AbstractC46506w0.Present(target != null ? C7963u.m32765J(target) : null), new AbstractC46506w0.Present(data.getVariant())), productShoppingCriteriaInput);
    }

    /* renamed from: h */
    public final MultiListingAdQuery m260944h(ContextInput context, SponsoredContentCarouselLodgingData data) {
        SponsoredContentLodgingData sponsoredContentLodgingData;
        if (data == null || (sponsoredContentLodgingData = data.getSponsoredContentLodgingData()) == null) {
            return null;
        }
        String pageName = sponsoredContentLodgingData.getPageName();
        if (pageName == null) {
            pageName = "";
        }
        String sponsoredContentId = sponsoredContentLodgingData.getSponsoredContentId();
        String str = sponsoredContentId != null ? sponsoredContentId : "";
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        BrandResultListingLodgingAdTarget target = sponsoredContentLodgingData.getTarget();
        return new MultiListingAdQuery(context, new SponsoredContentContextInput(pageName, str, companion.m146519c(target != null ? C7963u.m32765J(target) : null), companion.m146519c(sponsoredContentLodgingData.getVariant())), new MultiItemSearchContextInput(null, null, companion.m146519c(C41062e.m123518e(PropertySearchCriteriaInput.m161534b(data.getPropertySearchCriteriaInput(), PrimaryPropertyCriteriaInput.m153513b(data.getPropertySearchCriteriaInput().getPrimary(), null, DestinationInput.m147213b(data.getPropertySearchCriteriaInput().getPrimary().getDestination(), null, null, companion.m146519c(data.m32451a()), null, null, null, null, 123, null), null, null, 13, null), null, 2, null))), null, 11, null), companion.m146518b("featured_brand_carousel:lodging_srp"), companion.m146518b("search-results"), companion.m146518b(Constants.PROMOTION_ID), m260956t() ? companion.m146519c(this.shoppingContextInput) : companion.m146517a());
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m260945i(xe2.SponsoredContentLazyFetchData r13, int r14, md0.ContextInput r15, uz2.InterfaceC76873n r16, kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<x20.BrandResultListingQuery.Data>>> r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof xe2.C82618n.c
            if (r1 == 0) goto L16
            r1 = r0
            xe2.n$c r1 = (xe2.C82618n.c) r1
            int r2 = r1.f341037f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f341037f = r2
        L14:
            r9 = r1
            goto L1c
        L16:
            xe2.n$c r1 = new xe2.n$c
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r9.f341035d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r9.f341037f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.m122984b(r0)
            goto L5f
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            kotlin.ResultKt.m122984b(r0)
            cd2.g3 r13 = r13.getSponsoredContentLodgingData()
            if (r13 == 0) goto L66
            x20.a r13 = r12.m260943g(r15, r13)
            if (r13 == 0) goto L66
            xe2.a r0 = xe2.EnumC82592a.f340906e
            r12.m260962z(r14, r0)
            if (r16 == 0) goto L62
            r9.f341037f = r3
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 62
            r11 = 0
            r3 = r13
            r2 = r16
            java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r1) goto L5f
            return r1
        L5f:
            aw3.i r0 = (aw3.InterfaceC5604i) r0
            goto L63
        L62:
            r0 = 0
        L63:
            if (r0 == 0) goto L66
            return r0
        L66:
            aw3.i r12 = aw3.C5608k.m25650A()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82618n.m260945i(xe2.f, int, md0.u40, uz2.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0091 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m260946j(xe2.SponsoredContentLazyFetchData r13, int r14, md0.ContextInput r15, uz2.InterfaceC76873n r16, kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<x20.SponsoredContentImageGalleryQuery.Data>>> r17) {
        /*
            r12 = this;
            r0 = r17
            boolean r1 = r0 instanceof xe2.C82618n.d
            if (r1 == 0) goto L16
            r1 = r0
            xe2.n$d r1 = (xe2.C82618n.d) r1
            int r2 = r1.f341040f
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f341040f = r2
        L14:
            r9 = r1
            goto L1c
        L16:
            xe2.n$d r1 = new xe2.n$d
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r9.f341038d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r9.f341040f
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.m122984b(r0)
            goto L8a
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            kotlin.ResultKt.m122984b(r0)
            cd2.g3 r13 = r13.getSponsoredContentLodgingData()
            if (r13 == 0) goto L92
            x20.g r0 = new x20.g
            md0.sl3 r2 = new md0.sl3
            java.lang.String r4 = r13.getPageName()
            java.lang.String r5 = ""
            if (r4 != 0) goto L4b
            r4 = r5
        L4b:
            java.lang.String r6 = r13.getSponsoredContentId()
            if (r6 != 0) goto L52
            goto L53
        L52:
            r5 = r6
        L53:
            ma.w0$b r6 = ma.AbstractC46506w0.INSTANCE
            ma.w0$a r7 = r6.m146517a()
            java.lang.String r8 = r13.getVariant()
            ma.w0 r8 = r6.m146519c(r8)
            r2.<init>(r4, r5, r7, r8)
            md0.ty2 r13 = r13.getProductShoppingCriteriaInput()
            ma.w0$c r13 = r6.m146518b(r13)
            r0.<init>(r15, r2, r13)
            xe2.a r13 = xe2.EnumC82592a.f340906e
            r12.m260942A(r14, r13)
            if (r16 == 0) goto L8d
            r9.f341040f = r3
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 62
            r11 = 0
            r2 = r16
            r3 = r0
            java.lang.Object r0 = uz2.InterfaceC76873n.a.m240799a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r0 != r1) goto L8a
            return r1
        L8a:
            aw3.i r0 = (aw3.InterfaceC5604i) r0
            goto L8e
        L8d:
            r0 = 0
        L8e:
            if (r0 != 0) goto L91
            goto L92
        L91:
            return r0
        L92:
            aw3.i r12 = aw3.C5608k.m25650A()
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82618n.m260946j(xe2.f, int, md0.u40, uz2.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m260947k(xe2.SponsoredContentLazyFetchData r12, md0.ContextInput r13, uz2.InterfaceC76873n r14, kotlin.coroutines.Continuation<? super aw3.InterfaceC5604i<? extends uz2.AbstractC76863d<x20.MultiListingAdQuery.Data>>> r15) {
        /*
            r11 = this;
            boolean r0 = r15 instanceof xe2.C82618n.e
            if (r0 == 0) goto L14
            r0 = r15
            xe2.n$e r0 = (xe2.C82618n.e) r0
            int r1 = r0.f341044g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f341044g = r1
        L12:
            r8 = r0
            goto L1a
        L14:
            xe2.n$e r0 = new xe2.n$e
            r0.<init>(r15)
            goto L12
        L1a:
            java.lang.Object r15 = r8.f341042e
            java.lang.Object r0 = du3.C23268a.m68194g()
            int r1 = r8.f341044g
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            java.lang.Object r11 = r8.f341041d
            xe2.n r11 = (xe2.C82618n) r11
            kotlin.ResultKt.m122984b(r15)
            goto L5d
        L2f:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L37:
            kotlin.ResultKt.m122984b(r15)
            cd2.f3 r12 = r12.getSponsoredContentCarouselData()
            if (r12 == 0) goto L6f
            x20.f r12 = r11.m260944h(r13, r12)
            if (r12 == 0) goto L6f
            if (r14 == 0) goto L6b
            r8.f341041d = r11
            r8.f341044g = r2
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r9 = 62
            r10 = 0
            r2 = r12
            r1 = r14
            java.lang.Object r15 = uz2.InterfaceC76873n.a.m240799a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r15 != r0) goto L5d
            return r0
        L5d:
            aw3.i r15 = (aw3.InterfaceC5604i) r15
            if (r15 == 0) goto L6b
            xe2.f r11 = r11.scFbcAdLazyData
            if (r11 == 0) goto L6c
            xe2.a r12 = xe2.EnumC82592a.f340906e
            r11.m260921f(r12)
            goto L6c
        L6b:
            r15 = 0
        L6c:
            if (r15 == 0) goto L6f
            return r15
        L6f:
            aw3.i r11 = aw3.C5608k.m25650A()
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82618n.m260947k(xe2.f, md0.u40, uz2.n, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @SuppressLint({"VisibleForTests"})
    /* renamed from: l */
    public final void m260948l(@NotNull C7976x0 viewModel, @NotNull Function1<? super AbstractC7918j1, Unit> interaction) {
        SponsoredContentBeacon sponsoredContentBeacon;
        MultiListingAdCarousel multiListingAdCarousel;
        MultiListingAdCarousel.BrandDiscoveryProperties brandDiscoveryProperties;
        DiscoveryItemsGroup discoveryItemsGroup;
        MultiListingAdQuery.Data dataMo240752a;
        MultiListingAdQuery.SponsoredContent sponsoredContent;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        AbstractC76863d<MultiListingAdQuery.Data> value = viewModel.mo32446o2().getValue();
        List<String> listM123527n = null;
        MultiListingAdQuery.MultiListingAd multiListingAd = (value == null || (dataMo240752a = value.mo240752a()) == null || (sponsoredContent = dataMo240752a.getSponsoredContent()) == null) ? null : sponsoredContent.getMultiListingAd();
        List<DiscoveryItemsGroup.Card> listM112619c = (multiListingAd == null || (multiListingAdCarousel = multiListingAd.getMultiListingAdCarousel()) == null || (brandDiscoveryProperties = multiListingAdCarousel.getBrandDiscoveryProperties()) == null || (discoveryItemsGroup = brandDiscoveryProperties.getDiscoveryItemsGroup()) == null) ? null : discoveryItemsGroup.m112619c();
        if (listM112619c == null || listM112619c.isEmpty()) {
            return;
        }
        MultiListingAdQuery.Beacons beacons = multiListingAd.getBeacons();
        if (beacons != null && (sponsoredContentBeacon = beacons.getSponsoredContentBeacon()) != null) {
            listM123527n = sponsoredContentBeacon.m272005a();
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        C82639x0.m260991K0(new AbstractC37958f.GamBeaconCallback(listM123527n), viewModel, interaction);
    }

    @NotNull
    /* renamed from: m */
    public final SnapshotStateMap<Integer, EnumC82592a> m260949m() {
        return this.adDataLazyLoadStatusMap;
    }

    @NotNull
    /* renamed from: n */
    public final HashMap<Integer, SponsoredContentLazyFetchData> m260950n() {
        return this.carsBrlRequestMap;
    }

    @NotNull
    /* renamed from: o */
    public final ConcurrentHashMap<Integer, SponsoredContentLazyFetchData> m260951o() {
        return this.lodgingBRLRequestMap;
    }

    @NotNull
    /* renamed from: p */
    public final ConcurrentHashMap<Integer, SponsoredContentLazyFetchData> m260952p() {
        return this.lodgingDEGRequestMap;
    }

    /* renamed from: q, reason: from getter */
    public final SponsoredContentLazyFetchData getScFbcAdLazyData() {
        return this.scFbcAdLazyData;
    }

    @NotNull
    /* renamed from: r */
    public final String m260954r() {
        return (String) this.viewId.getValue();
    }

    /* renamed from: s */
    public final void m260955s(ShoppingContextInput shoppingContextInput, InterfaceC7947q lodgingPropertyListingConfig) {
        this.shoppingContextInput = shoppingContextInput;
        this.lodgingPropertyListingConfig = lodgingPropertyListingConfig;
    }

    /* renamed from: t */
    public final boolean m260956t() {
        InterfaceC7947q interfaceC7947q = this.lodgingPropertyListingConfig;
        return interfaceC7947q != null && interfaceC7947q.fromPackages();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00c9 -> B:23:0x00cd). Please report as a decompilation issue!!! */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m260957u(@org.jetbrains.annotations.NotNull md0.ContextInput r18, @org.jetbrains.annotations.NotNull uz2.InterfaceC76873n r19, @org.jetbrains.annotations.NotNull cd2.C7976x0 r20, int r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            r17 = this;
            r0 = r17
            r1 = r22
            boolean r2 = r1 instanceof xe2.C82618n.f
            if (r2 == 0) goto L17
            r2 = r1
            xe2.n$f r2 = (xe2.C82618n.f) r2
            int r3 = r2.f341053l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f341053l = r3
            goto L1c
        L17:
            xe2.n$f r2 = new xe2.n$f
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f341051j
            java.lang.Object r3 = du3.C23268a.m68194g()
            int r4 = r2.f341053l
            r5 = 1
            if (r4 == 0) goto L4c
            if (r4 != r5) goto L44
            int r0 = r2.f341050i
            java.lang.Object r4 = r2.f341049h
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r6 = r2.f341048g
            cd2.x0 r6 = (cd2.C7976x0) r6
            java.lang.Object r7 = r2.f341047f
            uz2.n r7 = (uz2.InterfaceC76873n) r7
            java.lang.Object r8 = r2.f341046e
            md0.u40 r8 = (md0.ContextInput) r8
            java.lang.Object r9 = r2.f341045d
            xe2.n r9 = (xe2.C82618n) r9
            kotlin.ResultKt.m122984b(r1)
            goto Lcd
        L44:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4c:
            kotlin.ResultKt.m122984b(r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, xe2.f> r1 = r0.lodgingBRLRequestMap
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r10 = r18
            r11 = r19
            r12 = r20
            r7 = r0
            r4 = r1
            r0 = r21
        L63:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Ld2
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r6 = r1.getKey()
            java.lang.Number r6 = (java.lang.Number) r6
            int r9 = r6.intValue()
            java.lang.Object r1 = r1.getValue()
            r8 = r1
            xe2.f r8 = (xe2.SponsoredContentLazyFetchData) r8
            boolean r1 = r7.m260961y(r12, r8, r0)
            if (r1 == 0) goto L63
            boolean r1 = r7.m260956t()
            java.lang.String r13 = qr2.C62978d.m196005b(r1, r9)
            tj0.i r1 = new tj0.i
            java.lang.String r6 = r7.m260954r()
            r14 = 4
            r15 = 0
            r16 = 0
            r17 = r1
            r18 = r6
            r19 = r13
            r21 = r14
            r22 = r15
            r20 = r16
            r17.<init>(r18, r19, r20, r21, r22)
            r12.m32870g5(r1)
            xv3.k0 r1 = xv3.C84060e1.m264495b()
            xe2.n$g r6 = new xe2.n$g
            r14 = 0
            r6.<init>(r8, r9, r10, r11, r12, r13, r14)
            r2.f341045d = r7
            r2.f341046e = r10
            r2.f341047f = r11
            r2.f341048g = r12
            r2.f341049h = r4
            r2.f341050i = r0
            r2.f341053l = r5
            java.lang.Object r1 = xv3.C84078i.m264606g(r1, r6, r2)
            if (r1 != r3) goto Lc9
            return r3
        Lc9:
            r9 = r7
            r8 = r10
            r7 = r11
            r6 = r12
        Lcd:
            r12 = r6
            r11 = r7
            r10 = r8
            r7 = r9
            goto L63
        Ld2:
            kotlin.Unit r0 = kotlin.Unit.f159932a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82618n.m260957u(md0.u40, uz2.n, cd2.x0, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00c9 -> B:23:0x00cd). Please report as a decompilation issue!!! */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m260958v(@org.jetbrains.annotations.NotNull md0.ContextInput r18, @org.jetbrains.annotations.NotNull uz2.InterfaceC76873n r19, @org.jetbrains.annotations.NotNull cd2.C7976x0 r20, int r21, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            r17 = this;
            r0 = r17
            r1 = r22
            boolean r2 = r1 instanceof xe2.C82618n.h
            if (r2 == 0) goto L17
            r2 = r1
            xe2.n$h r2 = (xe2.C82618n.h) r2
            int r3 = r2.f341079l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f341079l = r3
            goto L1c
        L17:
            xe2.n$h r2 = new xe2.n$h
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f341077j
            java.lang.Object r3 = du3.C23268a.m68194g()
            int r4 = r2.f341079l
            r5 = 1
            if (r4 == 0) goto L4c
            if (r4 != r5) goto L44
            int r0 = r2.f341076i
            java.lang.Object r4 = r2.f341075h
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r6 = r2.f341074g
            cd2.x0 r6 = (cd2.C7976x0) r6
            java.lang.Object r7 = r2.f341073f
            uz2.n r7 = (uz2.InterfaceC76873n) r7
            java.lang.Object r8 = r2.f341072e
            md0.u40 r8 = (md0.ContextInput) r8
            java.lang.Object r9 = r2.f341071d
            xe2.n r9 = (xe2.C82618n) r9
            kotlin.ResultKt.m122984b(r1)
            goto Lcd
        L44:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L4c:
            kotlin.ResultKt.m122984b(r1)
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, xe2.f> r1 = r0.lodgingDEGRequestMap
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
            r10 = r18
            r11 = r19
            r12 = r20
            r7 = r0
            r4 = r1
            r0 = r21
        L63:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Ld2
            java.lang.Object r1 = r4.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r6 = r1.getKey()
            java.lang.Number r6 = (java.lang.Number) r6
            int r9 = r6.intValue()
            java.lang.Object r1 = r1.getValue()
            r8 = r1
            xe2.f r8 = (xe2.SponsoredContentLazyFetchData) r8
            boolean r1 = r7.m260961y(r12, r8, r0)
            if (r1 == 0) goto L63
            boolean r1 = r7.m260956t()
            java.lang.String r13 = qr2.C62978d.m196006c(r1, r9)
            tj0.i r1 = new tj0.i
            java.lang.String r6 = r7.m260954r()
            r14 = 4
            r15 = 0
            r16 = 0
            r17 = r1
            r18 = r6
            r19 = r13
            r21 = r14
            r22 = r15
            r20 = r16
            r17.<init>(r18, r19, r20, r21, r22)
            r12.m32870g5(r1)
            xv3.k0 r1 = xv3.C84060e1.m264495b()
            xe2.n$i r6 = new xe2.n$i
            r14 = 0
            r6.<init>(r8, r9, r10, r11, r12, r13, r14)
            r2.f341071d = r7
            r2.f341072e = r10
            r2.f341073f = r11
            r2.f341074g = r12
            r2.f341075h = r4
            r2.f341076i = r0
            r2.f341079l = r5
            java.lang.Object r1 = xv3.C84078i.m264606g(r1, r6, r2)
            if (r1 != r3) goto Lc9
            return r3
        Lc9:
            r9 = r7
            r8 = r10
            r7 = r11
            r6 = r12
        Lcd:
            r12 = r6
            r11 = r7
            r10 = r8
            r7 = r9
            goto L63
        Ld2:
            kotlin.Unit r0 = kotlin.Unit.f159932a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82618n.m260958v(md0.u40, uz2.n, cd2.x0, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b1, code lost:
    
        if (r1.collect(r6, r2) != r3) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @android.annotation.SuppressLint({"VisibleForTests"})
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m260959w(@org.jetbrains.annotations.NotNull md0.ContextInput r15, @org.jetbrains.annotations.NotNull uz2.InterfaceC76873n r16, @org.jetbrains.annotations.NotNull cd2.C7976x0 r17, int r18, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r19, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r20) {
        /*
            r14 = this;
            r0 = r17
            r1 = r20
            boolean r2 = r1 instanceof xe2.C82618n.j
            if (r2 == 0) goto L17
            r2 = r1
            xe2.n$j r2 = (xe2.C82618n.j) r2
            int r3 = r2.f341103j
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f341103j = r3
            goto L1c
        L17:
            xe2.n$j r2 = new xe2.n$j
            r2.<init>(r1)
        L1c:
            java.lang.Object r1 = r2.f341101h
            java.lang.Object r3 = du3.C23268a.m68194g()
            int r4 = r2.f341103j
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L52
            if (r4 == r6) goto L39
            if (r4 != r5) goto L31
            kotlin.ResultKt.m122984b(r1)     // Catch: java.lang.Exception -> Lb4
            goto Lce
        L31:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L39:
            java.lang.Object r14 = r2.f341100g
            java.lang.String r14 = (java.lang.String) r14
            java.lang.Object r0 = r2.f341099f
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            java.lang.Object r4 = r2.f341098e
            cd2.x0 r4 = (cd2.C7976x0) r4
            java.lang.Object r6 = r2.f341097d
            xe2.n r6 = (xe2.C82618n) r6
            kotlin.ResultKt.m122984b(r1)     // Catch: java.lang.Exception -> Lb4
            r10 = r4
            r4 = r0
            r0 = r10
            r10 = r14
            r14 = r6
            goto L92
        L52:
            kotlin.ResultKt.m122984b(r1)
            xe2.f r1 = r14.scFbcAdLazyData
            if (r1 == 0) goto Lce
            r4 = r18
            boolean r4 = r14.m260961y(r0, r1, r4)
            if (r4 != 0) goto L64
            kotlin.Unit r14 = kotlin.Unit.f159932a
            return r14
        L64:
            boolean r4 = r14.m260956t()
            r7 = 15
            java.lang.String r10 = qr2.C62978d.m196007d(r4, r7)
            tj0.i r8 = new tj0.i
            java.lang.String r9 = r14.m260954r()
            r12 = 4
            r13 = 0
            r11 = 0
            r8.<init>(r9, r10, r11, r12, r13)
            r0.m32870g5(r8)
            r2.f341097d = r14     // Catch: java.lang.Exception -> Lb4
            r2.f341098e = r0     // Catch: java.lang.Exception -> Lb4
            r4 = r19
            r2.f341099f = r4     // Catch: java.lang.Exception -> Lb4
            r2.f341100g = r10     // Catch: java.lang.Exception -> Lb4
            r2.f341103j = r6     // Catch: java.lang.Exception -> Lb4
            r7 = r16
            java.lang.Object r1 = r14.m260947k(r1, r15, r7, r2)     // Catch: java.lang.Exception -> Lb4
            if (r1 != r3) goto L92
            goto Lb3
        L92:
            aw3.i r1 = (aw3.InterfaceC5604i) r1     // Catch: java.lang.Exception -> Lb4
            xe2.n$k r6 = new xe2.n$k     // Catch: java.lang.Exception -> Lb4
            r7 = 0
            r6.<init>(r7)     // Catch: java.lang.Exception -> Lb4
            aw3.i r1 = aw3.C5608k.m25670U(r1, r6)     // Catch: java.lang.Exception -> Lb4
            xe2.n$l r6 = new xe2.n$l     // Catch: java.lang.Exception -> Lb4
            r6.<init>(r0, r14, r4, r10)     // Catch: java.lang.Exception -> Lb4
            r2.f341097d = r7     // Catch: java.lang.Exception -> Lb4
            r2.f341098e = r7     // Catch: java.lang.Exception -> Lb4
            r2.f341099f = r7     // Catch: java.lang.Exception -> Lb4
            r2.f341100g = r7     // Catch: java.lang.Exception -> Lb4
            r2.f341103j = r5     // Catch: java.lang.Exception -> Lb4
            java.lang.Object r14 = r1.collect(r6, r2)     // Catch: java.lang.Exception -> Lb4
            if (r14 != r3) goto Lce
        Lb3:
            return r3
        Lb4:
            r0 = move-exception
            r14 = r0
            java.lang.String r14 = r14.getMessage()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "Error fetching FBC sponsored content: "
            r0.append(r1)
            r0.append(r14)
            java.lang.String r14 = r0.toString()
            s02.C67008c.m210068a(r14)
        Lce:
            kotlin.Unit r14 = kotlin.Unit.f159932a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: xe2.C82618n.m260959w(md0.u40, uz2.n, cd2.x0, int, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: x */
    public final void m260960x(SponsoredContentLazyFetchData sponsoredContentLazyFetchData) {
        this.scFbcAdLazyData = sponsoredContentLazyFetchData;
    }

    /* renamed from: y */
    public final boolean m260961y(C7976x0 srpViewModel, SponsoredContentLazyFetchData lazyData, int lastVisibleIndex) {
        InterfaceC7947q config;
        int i14 = b.f341034a[lazyData.getSponsoredContentType().ordinal()];
        if (i14 == 1) {
            InterfaceC7947q config2 = srpViewModel.getConfig();
            if (config2 != null && config2.isFromVrboBrand() && !srpViewModel.getIsVrboVariantDRLEnabled()) {
                return false;
            }
        } else if (i14 == 2 && (config = srpViewModel.getConfig()) != null && config.isFromVrboBrand() && !srpViewModel.getIsVrboVariantDEGEnabled()) {
            return false;
        }
        return lazyData.getSponsoredPrefetchContentIndex() <= lastVisibleIndex && lazyData.getLoaderState().m260902i();
    }

    /* renamed from: z */
    public final void m260962z(int index, EnumC82592a loaderState) {
        SponsoredContentLazyFetchData sponsoredContentLazyFetchData = this.lodgingBRLRequestMap.get(Integer.valueOf(index));
        if (sponsoredContentLazyFetchData != null) {
            sponsoredContentLazyFetchData.m260921f(loaderState);
        }
    }
}
