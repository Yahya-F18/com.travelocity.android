package cd2;

import android.net.Uri;
import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.apollographql.PropertySearchQuery;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.lodging.propertyListing.PropertyListingPrefetchIncompleteException;
import ee2.PBBundledEntryCardAnalytics;
import gc2.ProductActionParamFragment;
import ge2.IndexedProperty;
import io.ably.lib.transport.Defaults;
import iz2.InterfaceC35840b;
import java.util.List;
import jo.DiscoveryCard;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryStandardLink;
import kb2.TripsViewData;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import md0.lr2;
import org.jetbrains.annotations.NotNull;
import p325iv.PropertySearchQuery;
import p497oy.LodgingCard;
import p497oy.LodgingGalleryCarousel;
import qd2.GalleryData;
import tc2.C72096b;
import tv2.TripsToastSignalPayload;
import uz2.EGError;
import ve2.DisplayMessageSaveItem;
import vr2.SponsoredContentAdData;

/* compiled from: PropertyListInteraction.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b4\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u0000 \u00042\u00020\u0001:2\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0004\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./012345B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001/6789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcd¨\u0006e"}, m122960d2 = {"Lcd2/j1;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "e", "r", "q", "j0", "l0", "x0", "m0", "t0", "d", "x", "s", "k0", "l", "q0", "p", "p0", "d0", "e0", "f0", "w", "h0", "r0", "i", "h", "j", "b", "z", "y", "n", "o", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b0", "c0", "i0", "t", "g0", "k", "m", "u0", "w0", "v0", "u", Defaults.ABLY_VERSION_PARAM, "n0", "s0", "o0", "a0", "Lcd2/j1$a;", "Lcd2/j1$b;", "Lcd2/j1$c;", "Lcd2/j1$d;", "Lcd2/j1$e;", "Lcd2/j1$f;", "Lcd2/j1$h;", "Lcd2/j1$j;", "Lcd2/j1$k;", "Lcd2/j1$l;", "Lcd2/j1$m;", "Lcd2/j1$n;", "Lcd2/j1$o;", "Lcd2/j1$p;", "Lcd2/j1$q;", "Lcd2/j1$r;", "Lcd2/j1$s;", "Lcd2/j1$t;", "Lcd2/j1$u;", "Lcd2/j1$v;", "Lcd2/j1$w;", "Lcd2/j1$x;", "Lcd2/j1$y;", "Lcd2/j1$z;", "Lcd2/j1$a0;", "Lcd2/j1$b0;", "Lcd2/j1$c0;", "Lcd2/j1$d0;", "Lcd2/j1$f0;", "Lcd2/j1$g0;", "Lcd2/j1$h0;", "Lcd2/j1$i0;", "Lcd2/j1$j0;", "Lcd2/j1$k0;", "Lcd2/j1$l0;", "Lcd2/j1$m0;", "Lcd2/j1$n0;", "Lcd2/j1$o0;", "Lcd2/j1$p0;", "Lcd2/j1$q0;", "Lcd2/j1$r0;", "Lcd2/j1$s0;", "Lcd2/j1$t0;", "Lcd2/j1$u0;", "Lcd2/j1$v0;", "Lcd2/j1$w0;", "Lcd2/j1$x0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.j1 */
/* loaded from: classes19.dex */
public abstract class AbstractC7918j1 {

    /* renamed from: b */
    public static final int f40572b = 0;

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005¨\u0006\u000b"}, m122960d2 = {"Lcd2/j1$a;", "Lcd2/j1;", "Lvr2/a;", "adData", "<init>", "(Lvr2/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvr2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvr2/a;", "setAdData", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$a */
    public static final class a extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public SponsoredContentAdData adData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull SponsoredContentAdData adData) {
            super(null);
            Intrinsics.checkNotNullParameter(adData, "adData");
            this.adData = adData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentAdData getAdData() {
            return this.adData;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcd2/j1$b;", "Lcd2/j1;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$b */
    public static final class b extends AbstractC7918j1 {

        /* renamed from: c */
        @NotNull
        public static final b f40575c = new b();

        public b() {
            super(null);
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$b0;", "Lcd2/j1;", "", "itemCount", "<init>", "(I)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getItemCount", "()I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$b0 */
    public static final class b0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final int itemCount;

        public b0(int i14) {
            super(null);
            this.itemCount = i14;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$c;", "Lcd2/j1;", "Ljo/b2$b;", "data", "<init>", "(Ljo/b2$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljo/b2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/b2$b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$c */
    public static final class c extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryCard.CardAction data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@NotNull DiscoveryCard.CardAction data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryCard.CardAction getData() {
            return this.data;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcd2/j1$c0;", "Lcd2/j1;", "Liv/b$e0;", PropertySearchQuery.OPERATION_NAME, "", "traceID", "<init>", "(Liv/b$e0;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liv/b$e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liv/b$e0;", "d", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$c0 */
    public static final class c0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final PropertySearchQuery.PropertySearch propertySearch;

        /* renamed from: d, reason: from kotlin metadata */
        public final String traceID;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c0(@NotNull PropertySearchQuery.PropertySearch propertySearch, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(propertySearch, "propertySearch");
            this.propertySearch = propertySearch;
            this.traceID = str;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertySearchQuery.PropertySearch getPropertySearch() {
            return this.propertySearch;
        }

        /* renamed from: b, reason: from getter */
        public final String getTraceID() {
            return this.traceID;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$d;", "Lcd2/j1;", "Liz2/b;", "buttonAction", "<init>", "(Liz2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liz2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liz2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$d */
    public static final class d extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final InterfaceC35840b buttonAction;

        public d(InterfaceC35840b interfaceC35840b) {
            super(null);
            this.buttonAction = interfaceC35840b;
        }

        /* renamed from: a, reason: from getter */
        public final InterfaceC35840b getButtonAction() {
            return this.buttonAction;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$d0;", "Lcd2/j1;", "Lcd2/j1$e0;", "surveyType", "<init>", "(Lcd2/j1$e0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd2/j1$e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcd2/j1$e0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$d0 */
    public static final class d0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final e0 surveyType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d0(@NotNull e0 surveyType) {
            super(null);
            Intrinsics.checkNotNullParameter(surveyType, "surveyType");
            this.surveyType = surveyType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final e0 getSurveyType() {
            return this.surveyType;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0007\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\n\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0017\u0010\u000f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u000f\u0010'¨\u0006("}, m122960d2 = {"Lcd2/j1$e;", "Lcd2/j1;", "Lcd2/k;", "data", "Lkotlin/Function0;", "", "reDrawDialog", "Lkotlin/Function1;", "", "onShowComparableProperty", "", "cardIndex", "Ltc2/b;", "analyticsData", "currentImageIndex", "isImageClicked", "<init>", "(Lcd2/k;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ILtc2/b;IZ)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd2/k;", "()Lcd2/k;", "d", "Lkotlin/jvm/functions/Function0;", "e", "()Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "I", "b", "()I", "g", "Ltc2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltc2/b;", "h", "getCurrentImageIndex", "i", "Z", "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$e */
    public static final class e extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final LodgingCardData data;

        /* renamed from: d, reason: from kotlin metadata */
        public final Function0<Unit> reDrawDialog;

        /* renamed from: e, reason: from kotlin metadata */
        public final Function1<Boolean, Unit> onShowComparableProperty;

        /* renamed from: f, reason: from kotlin metadata */
        public final int cardIndex;

        /* renamed from: g, reason: from kotlin metadata */
        public final C72096b analyticsData;

        /* renamed from: h, reason: from kotlin metadata */
        public final int currentImageIndex;

        /* renamed from: i, reason: from kotlin metadata */
        public final boolean isImageClicked;

        public /* synthetic */ e(LodgingCardData lodgingCardData, Function0 function0, Function1 function1, int i14, C72096b c72096b, int i15, boolean z14, int i16, DefaultConstructorMarker defaultConstructorMarker) {
            this(lodgingCardData, (i16 & 2) != 0 ? null : function0, (i16 & 4) != 0 ? null : function1, (i16 & 8) != 0 ? -1 : i14, (i16 & 16) != 0 ? null : c72096b, (i16 & 32) != 0 ? -1 : i15, (i16 & 64) != 0 ? false : z14);
        }

        /* renamed from: a, reason: from getter */
        public final C72096b getAnalyticsData() {
            return this.analyticsData;
        }

        /* renamed from: b, reason: from getter */
        public final int getCardIndex() {
            return this.cardIndex;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final LodgingCardData getData() {
            return this.data;
        }

        /* renamed from: d */
        public final Function1<Boolean, Unit> m32490d() {
            return this.onShowComparableProperty;
        }

        /* renamed from: e */
        public final Function0<Unit> m32491e() {
            return this.reDrawDialog;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(@NotNull LodgingCardData data, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, int i14, C72096b c72096b, int i15, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.reDrawDialog = function0;
            this.onShowComparableProperty = function1;
            this.cardIndex = i14;
            this.analyticsData = c72096b;
            this.currentImageIndex = i15;
            this.isImageClicked = z14;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcd2/j1$e0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$e0 */
    public static final class e0 {

        /* renamed from: d */
        public static final e0 f40589d = new e0("ALWAYS_ON", 0);

        /* renamed from: e */
        public static final e0 f40590e = new e0("PERSONALISED", 1);

        /* renamed from: f */
        public static final /* synthetic */ e0[] f40591f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f40592g;

        static {
            e0[] e0VarArrM32492a = m32492a();
            f40591f = e0VarArrM32492a;
            f40592g = EnumEntriesKt.m123683a(e0VarArrM32492a);
        }

        public e0(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ e0[] m32492a() {
            return new e0[]{f40589d, f40590e};
        }

        public static e0 valueOf(String str) {
            return (e0) Enum.valueOf(e0.class, str);
        }

        public static e0[] values() {
            return (e0[]) f40591f.clone();
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lcd2/j1$f;", "Lcd2/j1;", "Lqd2/a;", "galleryData", "", "id", "", "cardIndex", "imageIndex", "<init>", "(Lqd2/a;Ljava/lang/String;II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lqd2/a;", "getGalleryData", "()Lqd2/a;", "d", "Ljava/lang/String;", "getId", "()Ljava/lang/String;", "e", "I", "getCardIndex", "()I", PhoneLaunchActivity.TAG, "getImageIndex", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$f */
    public static final class f extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final GalleryData galleryData;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final String id;

        /* renamed from: e, reason: from kotlin metadata */
        public final int cardIndex;

        /* renamed from: f, reason: from kotlin metadata */
        public final int imageIndex;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(@NotNull GalleryData galleryData, @NotNull String id4, int i14, int i15) {
            super(null);
            Intrinsics.checkNotNullParameter(galleryData, "galleryData");
            Intrinsics.checkNotNullParameter(id4, "id");
            this.galleryData = galleryData;
            this.id = id4;
            this.cardIndex = i14;
            this.imageIndex = i15;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcd2/j1$f0;", "Lcd2/j1;", "Lma/w0;", "Lmd0/ge3;", "searchCriteria", "<init>", "(Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/w0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$f0 */
    public static final class f0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final AbstractC46506w0<ShoppingSearchCriteriaInput> searchCriteria;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f0(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> searchCriteria) {
            super(null);
            Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
            this.searchCriteria = searchCriteria;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC46506w0<ShoppingSearchCriteriaInput> m32493a() {
            return this.searchCriteria;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$g0;", "Lcd2/j1;", "Lcd2/k;", "data", "<init>", "(Lcd2/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd2/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcd2/k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$g0 */
    public static final class g0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final LodgingCardData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g0(@NotNull LodgingCardData data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardData getData() {
            return this.data;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcd2/j1$h;", "Lcd2/j1;", "Lcd2/j1$i;", "displayed", "", "componentHeight", "<init>", "(Lcd2/j1$i;Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd2/j1$i;", "b", "()Lcd2/j1$i;", "d", "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Integer;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$h */
    public static final class h extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final i displayed;

        /* renamed from: d, reason: from kotlin metadata */
        public final Integer componentHeight;

        public /* synthetic */ h(i iVar, Integer num, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(iVar, (i14 & 2) != 0 ? null : num);
        }

        /* renamed from: a, reason: from getter */
        public final Integer getComponentHeight() {
            return this.componentHeight;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final i getDisplayed() {
            return this.displayed;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(@NotNull i displayed, Integer num) {
            super(null);
            Intrinsics.checkNotNullParameter(displayed, "displayed");
            this.displayed = displayed;
            this.componentHeight = num;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lcd2/j1$h0;", "Lcd2/j1;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "id", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$h0 */
    public static final class h0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final String id;

        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$i;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$i */
    public static final class i {

        /* renamed from: d */
        public static final i f40602d = new i("HIDDEN", 0);

        /* renamed from: e */
        public static final i f40603e = new i("SHOWN", 1);

        /* renamed from: f */
        public static final i f40604f = new i("COLLAPSED", 2);

        /* renamed from: g */
        public static final i f40605g = new i("EXPANDED", 3);

        /* renamed from: h */
        public static final i f40606h = new i("ONE_PROPERTY", 4);

        /* renamed from: i */
        public static final i f40607i = new i("NUM_PROPERTIES", 5);

        /* renamed from: j */
        public static final /* synthetic */ i[] f40608j;

        /* renamed from: k */
        public static final /* synthetic */ EnumEntries f40609k;

        static {
            i[] iVarArrM32498a = m32498a();
            f40608j = iVarArrM32498a;
            f40609k = EnumEntriesKt.m123683a(iVarArrM32498a);
        }

        public i(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ i[] m32498a() {
            return new i[]{f40602d, f40603e, f40604f, f40605g, f40606h, f40607i};
        }

        public static i valueOf(String str) {
            return (i) Enum.valueOf(i.class, str);
        }

        public static i[] values() {
            return (i[]) f40608j.clone();
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$i0;", "Lcd2/j1;", "Landroid/net/Uri;", "destinationUri", "<init>", "(Landroid/net/Uri;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/net/Uri;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/net/Uri;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$i0 */
    public static final class i0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final Uri destinationUri;

        public i0(Uri uri) {
            super(null);
            this.destinationUri = uri;
        }

        /* renamed from: a, reason: from getter */
        public final Uri getDestinationUri() {
            return this.destinationUri;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcd2/j1$j;", "Lcd2/j1;", "", "Lge2/x;", "list", "<init>", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$j */
    public static final class j extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final List<IndexedProperty> list;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(@NotNull List<IndexedProperty> list) {
            super(null);
            Intrinsics.checkNotNullParameter(list, "list");
            this.list = list;
        }

        @NotNull
        /* renamed from: a */
        public final List<IndexedProperty> m32500a() {
            return this.list;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcd2/j1$j0;", "Lcd2/j1;", "Lve2/a;", GrowthMobileProviderImpl.MESSAGE, "Lcd2/k;", "card", "<init>", "(Lve2/a;Lcd2/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lve2/a;", "getMessage", "()Lve2/a;", "d", "Lcd2/k;", "getCard", "()Lcd2/k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$j0 */
    public static final class j0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final DisplayMessageSaveItem message;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final LodgingCardData card;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j0(@NotNull DisplayMessageSaveItem message, @NotNull LodgingCardData card) {
            super(null);
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(card, "card");
            this.message = message;
            this.card = card;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcd2/j1$k;", "Lcd2/j1;", "Lgc2/f;", "data", "<init>", "(Lgc2/f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lgc2/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lgc2/f;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$k, reason: from toString */
    public static final /* data */ class DynamicFlightCardInteraction extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductActionParamFragment data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DynamicFlightCardInteraction(@NotNull ProductActionParamFragment data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductActionParamFragment getData() {
            return this.data;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof DynamicFlightCardInteraction) && Intrinsics.m123810e(this.data, ((DynamicFlightCardInteraction) other).data);
        }

        public int hashCode() {
            return this.data.hashCode();
        }

        @NotNull
        public String toString() {
            return "DynamicFlightCardInteraction(data=" + this.data + ")";
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$k0;", "Lcd2/j1;", "", "isLoading", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$k0 */
    public static final class k0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean isLoading;

        public k0(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcd2/j1$l;", "Lcd2/j1;", "", "Luz2/b;", "errors", "", "throwable", "<init>", "(Ljava/util/List;Ljava/lang/Throwable;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "d", "Ljava/lang/Throwable;", "b", "()Ljava/lang/Throwable;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$l */
    public static final class l extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final List<EGError> errors;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Throwable throwable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(List<EGError> list, @NotNull Throwable throwable) {
            super(null);
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            this.errors = list;
            this.throwable = throwable;
        }

        /* renamed from: a */
        public final List<EGError> m32503a() {
            return this.errors;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Throwable getThrowable() {
            return this.throwable;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$l0;", "Lcd2/j1;", "Lkb2/k2;", "tripsViewData", "<init>", "(Lkb2/k2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lkb2/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkb2/k2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$l0 */
    public static final class l0 extends AbstractC7918j1 {

        /* renamed from: d */
        public static final int f40618d = TripsViewData.f151558e;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final TripsViewData tripsViewData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l0(@NotNull TripsViewData tripsViewData) {
            super(null);
            Intrinsics.checkNotNullParameter(tripsViewData, "tripsViewData");
            this.tripsViewData = tripsViewData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsViewData getTripsViewData() {
            return this.tripsViewData;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcd2/j1$m;", "Lcd2/j1;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$m */
    public static final class m extends AbstractC7918j1 {

        /* renamed from: c */
        @NotNull
        public static final m f40620c = new m();

        public m() {
            super(null);
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$m0;", "Lcd2/j1;", "Lcd2/k;", "lodgingCardData", "<init>", "(Lcd2/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd2/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcd2/k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$m0 */
    public static final class m0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final LodgingCardData lodgingCardData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m0(@NotNull LodgingCardData lodgingCardData) {
            super(null);
            Intrinsics.checkNotNullParameter(lodgingCardData, "lodgingCardData");
            this.lodgingCardData = lodgingCardData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardData getLodgingCardData() {
            return this.lodgingCardData;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcd2/j1$n;", "Lcd2/j1;", "", "Loy/v7$a;", "attemptEventList", "<init>", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$n */
    public static final class n extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> attemptEventList;

        public n(List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> list) {
            super(null);
            this.attemptEventList = list;
        }

        /* renamed from: a */
        public final List<LodgingGalleryCarousel.AdaptExAnalyticsAttemptEvent> m32507a() {
            return this.attemptEventList;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcd2/j1$n0;", "Lcd2/j1;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$n0 */
    public static final /* data */ class n0 extends AbstractC7918j1 {

        /* renamed from: c */
        @NotNull
        public static final n0 f40623c = new n0();

        public n0() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof n0);
        }

        public int hashCode() {
            return 1681804070;
        }

        @NotNull
        public String toString() {
            return "ScrollsToView";
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcd2/j1$o;", "Lcd2/j1;", "", "Loy/v7$b;", "successEventList", "<init>", "(Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$o */
    public static final class o extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final List<LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent> successEventList;

        public o(List<LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent> list) {
            super(null);
            this.successEventList = list;
        }

        /* renamed from: a */
        public final List<LodgingGalleryCarousel.AdaptExAnalyticsSuccessEvent> m32508a() {
            return this.successEventList;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lcd2/j1$o0;", "Lcd2/j1;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$o0, reason: from toString */
    public static final /* data */ class SegmentedControlsOptionClick extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SegmentedControlsOptionClick(@NotNull String id4) {
            super(null);
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SegmentedControlsOptionClick) && Intrinsics.m123810e(this.id, ((SegmentedControlsOptionClick) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "SegmentedControlsOptionClick(id=" + this.id + ")";
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0005¨\u0006\u000b"}, m122960d2 = {"Lcd2/j1$p;", "Lcd2/j1;", "Lvr2/a;", "adData", "<init>", "(Lvr2/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lvr2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvr2/a;", "setAdData", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$p */
    public static final class p extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public SponsoredContentAdData adData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(@NotNull SponsoredContentAdData adData) {
            super(null);
            Intrinsics.checkNotNullParameter(adData, "adData");
            this.adData = adData;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final SponsoredContentAdData getAdData() {
            return this.adData;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcd2/j1$p0;", "Lcd2/j1;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$p0 */
    public static final class p0 extends AbstractC7918j1 {

        /* renamed from: c */
        @NotNull
        public static final p0 f40627c = new p0();

        public p0() {
            super(null);
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcd2/j1$q;", "Lcd2/j1;", "", "actionName", "", "Loy/c1$a0;", "keyValueParams", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "d", "Ljava/util/List;", "b", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$q */
    public static final class q extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String actionName;

        /* renamed from: d, reason: from kotlin metadata */
        public final List<LodgingCard.KeyValueParam> keyValueParams;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(@NotNull String actionName, List<LodgingCard.KeyValueParam> list) {
            super(null);
            Intrinsics.checkNotNullParameter(actionName, "actionName");
            this.actionName = actionName;
            this.keyValueParams = list;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getActionName() {
            return this.actionName;
        }

        /* renamed from: b */
        public final List<LodgingCard.KeyValueParam> m32512b() {
            return this.keyValueParams;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcd2/j1$q0;", "Lcd2/j1;", "Liz2/b;", "linkAction", "Lkotlin/Function0;", "", "onWebViewClosed", "<init>", "(Liz2/b;Lkotlin/jvm/functions/Function0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liz2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liz2/b;", "d", "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$q0 */
    public static final class q0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC35840b linkAction;

        /* renamed from: d, reason: from kotlin metadata */
        public final Function0<Unit> onWebViewClosed;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q0(@NotNull InterfaceC35840b linkAction, Function0<Unit> function0) {
            super(null);
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.linkAction = linkAction;
            this.onWebViewClosed = function0;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC35840b getLinkAction() {
            return this.linkAction;
        }

        /* renamed from: b */
        public final Function0<Unit> m32514b() {
            return this.onWebViewClosed;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$r;", "Lcd2/j1;", "Liz2/b;", "linkAction", "<init>", "(Liz2/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Liz2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Liz2/b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$r */
    public static final class r extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC35840b linkAction;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(@NotNull InterfaceC35840b linkAction) {
            super(null);
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.linkAction = linkAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final InterfaceC35840b getLinkAction() {
            return this.linkAction;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$r0;", "Lcd2/j1;", "", "url", "<init>", "(Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$r0 */
    public static final class r0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r0(@NotNull String url) {
            super(null);
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$s;", "Lcd2/j1;", "", "isLoading", "<init>", "(Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$s */
    public static final class s extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final boolean isLoading;

        public s(boolean z14) {
            super(null);
            this.isLoading = z14;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lcd2/j1$s0;", "Lcd2/j1;", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$s0, reason: from toString */
    public static final /* data */ class ThematicSearchCategoryClick extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ThematicSearchCategoryClick(@NotNull String id4) {
            super(null);
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ThematicSearchCategoryClick) && Intrinsics.m123810e(this.id, ((ThematicSearchCategoryClick) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "ThematicSearchCategoryClick(id=" + this.id + ")";
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$t;", "Lcd2/j1;", "Lcd2/k;", "data", "<init>", "(Lcd2/k;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcd2/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcd2/k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$t */
    public static final class t extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final LodgingCardData data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(@NotNull LodgingCardData data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardData getData() {
            return this.data;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$t0;", "Lcd2/j1;", "Lmd0/lr2;", "points", "<init>", "(Lmd0/lr2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/lr2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/lr2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$t0 */
    public static final class t0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final lr2 points;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t0(@NotNull lr2 points) {
            super(null);
            Intrinsics.checkNotNullParameter(points, "points");
            this.points = points;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final lr2 getPoints() {
            return this.points;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcd2/j1$u;", "Lcd2/j1;", "Ljo/b2$b;", "data", "", "clickBeacon", "<init>", "(Ljo/b2$b;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljo/b2$b;", "b", "()Ljo/b2$b;", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$u */
    public static final class u extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryCard.CardAction data;

        /* renamed from: d, reason: from kotlin metadata */
        public final String clickBeacon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(@NotNull DiscoveryCard.CardAction data, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.clickBeacon = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getClickBeacon() {
            return this.clickBeacon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DiscoveryCard.CardAction getData() {
            return this.data;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$u0;", "Lcd2/j1;", "Ljo/b2$b;", "data", "<init>", "(Ljo/b2$b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljo/b2$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/b2$b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$u0 */
    public static final class u0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryCard.CardAction data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u0(@NotNull DiscoveryCard.CardAction data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryCard.CardAction getData() {
            return this.data;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcd2/j1$v;", "Lcd2/j1;", "Ljo/o8$a;", "data", "", "clickBeacon", "<init>", "(Ljo/o8$a;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljo/o8$a;", "b", "()Ljo/o8$a;", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$v */
    public static final class v extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryStandardLink.Action data;

        /* renamed from: d, reason: from kotlin metadata */
        public final String clickBeacon;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(@NotNull DiscoveryStandardLink.Action data, String str) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
            this.clickBeacon = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getClickBeacon() {
            return this.clickBeacon;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final DiscoveryStandardLink.Action getData() {
            return this.data;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$v0;", "Lcd2/j1;", "Ljo/c3;", "data", "<init>", "(Ljo/c3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$v0 */
    public static final class v0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryClientSideAnalytics data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v0(@NotNull DiscoveryClientSideAnalytics data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcd2/j1$w;", "Lcd2/j1;", "Lma/w0;", "Lmd0/ge3;", "searchCriteria", "<init>", "(Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/w0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$w */
    public static final class w extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final AbstractC46506w0<ShoppingSearchCriteriaInput> searchCriteria;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> searchCriteria) {
            super(null);
            Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
            this.searchCriteria = searchCriteria;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC46506w0<ShoppingSearchCriteriaInput> m32527a() {
            return this.searchCriteria;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$w0;", "Lcd2/j1;", "Ljo/c3;", "data", "<init>", "(Ljo/c3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljo/c3;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/c3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$w0 */
    public static final class w0 extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final DiscoveryClientSideAnalytics data;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public w0(@NotNull DiscoveryClientSideAnalytics data) {
            super(null);
            Intrinsics.checkNotNullParameter(data, "data");
            this.data = data;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getData() {
            return this.data;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\f\u0010\n¨\u0006\r"}, m122960d2 = {"Lcd2/j1$x;", "Lcd2/j1;", "", "size", "startingIndex", "<init>", "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "getSize", "()I", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$x */
    public static final class x extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        public final int size;

        /* renamed from: d, reason: from kotlin metadata */
        public final int startingIndex;

        public x(int i14, int i15) {
            super(null);
            this.size = i14;
            this.startingIndex = i15;
        }

        /* renamed from: a, reason: from getter */
        public final int getStartingIndex() {
            return this.startingIndex;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$x0;", "Lcd2/j1;", "Ltv2/s0;", "tripData", "<init>", "(Ltv2/s0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltv2/s0;", "getTripData", "()Ltv2/s0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$x0 */
    public static final class x0 extends AbstractC7918j1 {

        /* renamed from: d */
        public static final int f40648d = TripsToastSignalPayload.f300103i;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final TripsToastSignalPayload tripData;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x0(@NotNull TripsToastSignalPayload tripData) {
            super(null);
            Intrinsics.checkNotNullParameter(tripData, "tripData");
            this.tripData = tripData;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$y;", "Lcd2/j1;", "Lee2/c;", "analytics", "<init>", "(Lee2/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lee2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lee2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$y */
    public static final class y extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final PBBundledEntryCardAnalytics analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(@NotNull PBBundledEntryCardAnalytics analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PBBundledEntryCardAnalytics getAnalytics() {
            return this.analytics;
        }
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lcd2/j1$z;", "Lcd2/j1;", "Lee2/c;", "analytics", "<init>", "(Lee2/c;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lee2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lee2/c;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$z */
    public static final class z extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public final PBBundledEntryCardAnalytics analytics;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(@NotNull PBBundledEntryCardAnalytics analytics) {
            super(null);
            Intrinsics.checkNotNullParameter(analytics, "analytics");
            this.analytics = analytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PBBundledEntryCardAnalytics getAnalytics() {
            return this.analytics;
        }
    }

    public /* synthetic */ AbstractC7918j1(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* compiled from: PropertyListInteraction.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B=\b\u0016\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0004\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcd2/j1$a0;", "Lcd2/j1;", "Lcom/eg/shareduicomponents/lodging/propertyListing/PropertyListingPrefetchIncompleteException;", "exception", "<init>", "(Lcom/eg/shareduicomponents/lodging/propertyListing/PropertyListingPrefetchIncompleteException;)V", "", "appName", Constants.APP_VERSION_COOKIE, CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, Key.METADATA, "", "caused", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/eg/shareduicomponents/lodging/propertyListing/PropertyListingPrefetchIncompleteException;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/eg/shareduicomponents/lodging/propertyListing/PropertyListingPrefetchIncompleteException;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.j1$a0, reason: from toString */
    public static final /* data */ class PrefetchIncompleteError extends AbstractC7918j1 {

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyListingPrefetchIncompleteException exception;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PrefetchIncompleteError(@NotNull PropertyListingPrefetchIncompleteException exception) {
            super(null);
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.exception = exception;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyListingPrefetchIncompleteException getException() {
            return this.exception;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof PrefetchIncompleteError) && Intrinsics.m123810e(this.exception, ((PrefetchIncompleteError) other).exception);
        }

        public int hashCode() {
            return this.exception.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrefetchIncompleteError(exception=" + this.exception + ")";
        }

        public PrefetchIncompleteError(String str, String str2, String str3, String str4, Throwable th4) {
            this(new PropertyListingPrefetchIncompleteException(str, str2, str3, str4, th4));
        }
    }

    public AbstractC7918j1() {
    }
}
