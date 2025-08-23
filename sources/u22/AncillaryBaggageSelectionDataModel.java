package u22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cr.BaggageAncillaryDetailsLoadedQuery;
import cr.FlightsAncillaryBagUpdateMutation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l22.FlightAncillaryToolbarData;
import md0.EnumC51946zk;
import md0.FlightsDetailComponentsCriteriaInput;
import md0.ShoppingContextInput;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: FlightAncillaryBaggagePage.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b \b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u001c\b\u0002\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0004\u0012\u00020\u000b0\b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r\u0012\u0010\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\t\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0098\u0001\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u001c\b\u0002\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0004\u0012\u00020\u000b0\b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r2\u0012\b\u0002\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\t2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010+\u001a\u0004\b,\u0010-R+\u0010\f\u001a\u0016\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R!\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b7\u00108R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b4\u00109\u001a\u0004\b2\u0010:R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b,\u0010;\u001a\u0004\b<\u0010=R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b<\u0010>\u001a\u0004\b?\u0010@¨\u0006A"}, m122960d2 = {"Lu22/b;", "", "", "journeyContinuationId", "Ll22/s;", "toolbarData", "Lu22/b0;", "errorCard", "Lkotlin/Function1;", "Luz2/d;", "Lcr/c$b;", "", "bookingResult", "Lkotlin/Function0;", "closeFragment", "Lcr/b$e;", "prefetchedData", "Lmd0/zk;", "ancillaryShoppingPath", "Lmd0/v21;", "flightsDetailComponentsCriteriaInput", "Lmd0/db3;", "shoppingContextInput", "<init>", "(Ljava/lang/String;Ll22/s;Lu22/b0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Luz2/d;Lmd0/zk;Lmd0/v21;Lmd0/db3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ll22/s;Lu22/b0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Luz2/d;Lmd0/zk;Lmd0/v21;Lmd0/db3;)Lu22/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "j", "b", "Ll22/s;", "m", "()Ll22/s;", "Lu22/b0;", "h", "()Lu22/b0;", "d", "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function1;", "e", "Lkotlin/jvm/functions/Function0;", "g", "()Lkotlin/jvm/functions/Function0;", "Luz2/d;", "k", "()Luz2/d;", "Lmd0/zk;", "()Lmd0/zk;", "Lmd0/v21;", "i", "()Lmd0/v21;", "Lmd0/db3;", "l", "()Lmd0/db3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u22.b, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AncillaryBaggageSelectionDataModel {

    /* renamed from: j */
    public static final int f301962j = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String journeyContinuationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final FlightAncillaryToolbarData toolbarData;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final BaggageErrorStateData errorCard;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data>, Unit> bookingResult;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> closeFragment;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> prefetchedData;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final EnumC51946zk ancillaryShoppingPath;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final ShoppingContextInput shoppingContextInput;

    /* JADX WARN: Multi-variable type inference failed */
    public AncillaryBaggageSelectionDataModel(String str, @NotNull FlightAncillaryToolbarData toolbarData, BaggageErrorStateData baggageErrorStateData, @NotNull Function1<? super AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data>, Unit> bookingResult, @NotNull Function0<Unit> closeFragment, AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> abstractC76863d, EnumC51946zk enumC51946zk, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, ShoppingContextInput shoppingContextInput) {
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        Intrinsics.checkNotNullParameter(bookingResult, "bookingResult");
        Intrinsics.checkNotNullParameter(closeFragment, "closeFragment");
        this.journeyContinuationId = str;
        this.toolbarData = toolbarData;
        this.errorCard = baggageErrorStateData;
        this.bookingResult = bookingResult;
        this.closeFragment = closeFragment;
        this.prefetchedData = abstractC76863d;
        this.ancillaryShoppingPath = enumC51946zk;
        this.flightsDetailComponentsCriteriaInput = flightsDetailComponentsCriteriaInput;
        this.shoppingContextInput = shoppingContextInput;
    }

    /* renamed from: b */
    public static final Unit m234861b(AbstractC76863d it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static /* synthetic */ AncillaryBaggageSelectionDataModel m234862d(AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel, String str, FlightAncillaryToolbarData flightAncillaryToolbarData, BaggageErrorStateData baggageErrorStateData, Function1 function1, Function0 function0, AbstractC76863d abstractC76863d, EnumC51946zk enumC51946zk, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, ShoppingContextInput shoppingContextInput, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = ancillaryBaggageSelectionDataModel.journeyContinuationId;
        }
        if ((i14 & 2) != 0) {
            flightAncillaryToolbarData = ancillaryBaggageSelectionDataModel.toolbarData;
        }
        if ((i14 & 4) != 0) {
            baggageErrorStateData = ancillaryBaggageSelectionDataModel.errorCard;
        }
        if ((i14 & 8) != 0) {
            function1 = ancillaryBaggageSelectionDataModel.bookingResult;
        }
        if ((i14 & 16) != 0) {
            function0 = ancillaryBaggageSelectionDataModel.closeFragment;
        }
        if ((i14 & 32) != 0) {
            abstractC76863d = ancillaryBaggageSelectionDataModel.prefetchedData;
        }
        if ((i14 & 64) != 0) {
            enumC51946zk = ancillaryBaggageSelectionDataModel.ancillaryShoppingPath;
        }
        if ((i14 & 128) != 0) {
            flightsDetailComponentsCriteriaInput = ancillaryBaggageSelectionDataModel.flightsDetailComponentsCriteriaInput;
        }
        if ((i14 & 256) != 0) {
            shoppingContextInput = ancillaryBaggageSelectionDataModel.shoppingContextInput;
        }
        FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput2 = flightsDetailComponentsCriteriaInput;
        ShoppingContextInput shoppingContextInput2 = shoppingContextInput;
        AbstractC76863d abstractC76863d2 = abstractC76863d;
        EnumC51946zk enumC51946zk2 = enumC51946zk;
        Function0 function02 = function0;
        BaggageErrorStateData baggageErrorStateData2 = baggageErrorStateData;
        return ancillaryBaggageSelectionDataModel.m234863c(str, flightAncillaryToolbarData, baggageErrorStateData2, function1, function02, abstractC76863d2, enumC51946zk2, flightsDetailComponentsCriteriaInput2, shoppingContextInput2);
    }

    @NotNull
    /* renamed from: c */
    public final AncillaryBaggageSelectionDataModel m234863c(String journeyContinuationId, @NotNull FlightAncillaryToolbarData toolbarData, BaggageErrorStateData errorCard, @NotNull Function1<? super AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data>, Unit> bookingResult, @NotNull Function0<Unit> closeFragment, AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> prefetchedData, EnumC51946zk ancillaryShoppingPath, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, ShoppingContextInput shoppingContextInput) {
        Intrinsics.checkNotNullParameter(toolbarData, "toolbarData");
        Intrinsics.checkNotNullParameter(bookingResult, "bookingResult");
        Intrinsics.checkNotNullParameter(closeFragment, "closeFragment");
        return new AncillaryBaggageSelectionDataModel(journeyContinuationId, toolbarData, errorCard, bookingResult, closeFragment, prefetchedData, ancillaryShoppingPath, flightsDetailComponentsCriteriaInput, shoppingContextInput);
    }

    /* renamed from: e, reason: from getter */
    public final EnumC51946zk getAncillaryShoppingPath() {
        return this.ancillaryShoppingPath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AncillaryBaggageSelectionDataModel)) {
            return false;
        }
        AncillaryBaggageSelectionDataModel ancillaryBaggageSelectionDataModel = (AncillaryBaggageSelectionDataModel) other;
        return Intrinsics.m123810e(this.journeyContinuationId, ancillaryBaggageSelectionDataModel.journeyContinuationId) && Intrinsics.m123810e(this.toolbarData, ancillaryBaggageSelectionDataModel.toolbarData) && Intrinsics.m123810e(this.errorCard, ancillaryBaggageSelectionDataModel.errorCard) && Intrinsics.m123810e(this.bookingResult, ancillaryBaggageSelectionDataModel.bookingResult) && Intrinsics.m123810e(this.closeFragment, ancillaryBaggageSelectionDataModel.closeFragment) && Intrinsics.m123810e(this.prefetchedData, ancillaryBaggageSelectionDataModel.prefetchedData) && this.ancillaryShoppingPath == ancillaryBaggageSelectionDataModel.ancillaryShoppingPath && Intrinsics.m123810e(this.flightsDetailComponentsCriteriaInput, ancillaryBaggageSelectionDataModel.flightsDetailComponentsCriteriaInput) && Intrinsics.m123810e(this.shoppingContextInput, ancillaryBaggageSelectionDataModel.shoppingContextInput);
    }

    @NotNull
    /* renamed from: f */
    public final Function1<AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data>, Unit> m234865f() {
        return this.bookingResult;
    }

    @NotNull
    /* renamed from: g */
    public final Function0<Unit> m234866g() {
        return this.closeFragment;
    }

    /* renamed from: h, reason: from getter */
    public final BaggageErrorStateData getErrorCard() {
        return this.errorCard;
    }

    public int hashCode() {
        String str = this.journeyContinuationId;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.toolbarData.hashCode()) * 31;
        BaggageErrorStateData baggageErrorStateData = this.errorCard;
        int iHashCode2 = (((((iHashCode + (baggageErrorStateData == null ? 0 : baggageErrorStateData.hashCode())) * 31) + this.bookingResult.hashCode()) * 31) + this.closeFragment.hashCode()) * 31;
        AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> abstractC76863d = this.prefetchedData;
        int iHashCode3 = (iHashCode2 + (abstractC76863d == null ? 0 : abstractC76863d.hashCode())) * 31;
        EnumC51946zk enumC51946zk = this.ancillaryShoppingPath;
        int iHashCode4 = (iHashCode3 + (enumC51946zk == null ? 0 : enumC51946zk.hashCode())) * 31;
        FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput = this.flightsDetailComponentsCriteriaInput;
        int iHashCode5 = (iHashCode4 + (flightsDetailComponentsCriteriaInput == null ? 0 : flightsDetailComponentsCriteriaInput.hashCode())) * 31;
        ShoppingContextInput shoppingContextInput = this.shoppingContextInput;
        return iHashCode5 + (shoppingContextInput != null ? shoppingContextInput.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final FlightsDetailComponentsCriteriaInput getFlightsDetailComponentsCriteriaInput() {
        return this.flightsDetailComponentsCriteriaInput;
    }

    /* renamed from: j, reason: from getter */
    public final String getJourneyContinuationId() {
        return this.journeyContinuationId;
    }

    /* renamed from: k */
    public final AbstractC76863d<BaggageAncillaryDetailsLoadedQuery.Data> m234870k() {
        return this.prefetchedData;
    }

    /* renamed from: l, reason: from getter */
    public final ShoppingContextInput getShoppingContextInput() {
        return this.shoppingContextInput;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final FlightAncillaryToolbarData getToolbarData() {
        return this.toolbarData;
    }

    @NotNull
    public String toString() {
        return "AncillaryBaggageSelectionDataModel(journeyContinuationId=" + this.journeyContinuationId + ", toolbarData=" + this.toolbarData + ", errorCard=" + this.errorCard + ", bookingResult=" + this.bookingResult + ", closeFragment=" + this.closeFragment + ", prefetchedData=" + this.prefetchedData + ", ancillaryShoppingPath=" + this.ancillaryShoppingPath + ", flightsDetailComponentsCriteriaInput=" + this.flightsDetailComponentsCriteriaInput + ", shoppingContextInput=" + this.shoppingContextInput + ")";
    }

    public /* synthetic */ AncillaryBaggageSelectionDataModel(String str, FlightAncillaryToolbarData flightAncillaryToolbarData, BaggageErrorStateData baggageErrorStateData, Function1 function1, Function0 function0, AbstractC76863d abstractC76863d, EnumC51946zk enumC51946zk, FlightsDetailComponentsCriteriaInput flightsDetailComponentsCriteriaInput, ShoppingContextInput shoppingContextInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, flightAncillaryToolbarData, baggageErrorStateData, (i14 & 8) != 0 ? new Function1() { // from class: u22.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AncillaryBaggageSelectionDataModel.m234861b((AbstractC76863d) obj);
            }
        } : function1, function0, abstractC76863d, (i14 & 64) != 0 ? null : enumC51946zk, flightsDetailComponentsCriteriaInput, (i14 & 256) != 0 ? null : shoppingContextInput);
    }
}
