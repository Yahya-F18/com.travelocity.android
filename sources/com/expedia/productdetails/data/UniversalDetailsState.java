package com.expedia.productdetails.data;

import com.expedia.data.UniversalStateError;
import ig2.PropertyUnitCategorizationFeatureConfig;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import yg2.LodgingPropertyOffersConfig;

/* compiled from: UniversalDetailsState.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\u0002NOB\u009d\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\r\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0012\u0010(\u001a\u0004\u0018\u00010\u0010HÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\rHÆ\u0003¢\u0006\u0004\b,\u0010&J\u0012\u0010-\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b-\u0010\u001dJ\u0012\u0010.\u001a\u0004\u0018\u00010\u0016HÆ\u0003¢\u0006\u0004\b.\u0010/J¦\u0001\u00100\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\r2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\r2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÆ\u0001¢\u0006\u0004\b0\u00101J\u0010\u00102\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b2\u0010\u001dJ\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00107\u001a\u00020\r2\b\u00106\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b7\u00108R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00109\u001a\u0004\b:\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010;\u001a\u0004\b<\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010;\u001a\u0004\b=\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010>\u001a\u0004\b?\u0010 R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010@\u001a\u0004\bA\u0010\"R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010B\u001a\u0004\bC\u0010$R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010D\u001a\u0004\b\u000e\u0010&R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000f\u0010D\u001a\u0004\bE\u0010&R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010F\u001a\u0004\bG\u0010)R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010H\u001a\u0004\bI\u0010+R\u0017\u0010\u0014\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0014\u0010D\u001a\u0004\bJ\u0010&R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010;\u001a\u0004\bK\u0010\u001dR\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006¢\u0006\f\n\u0004\b\u0017\u0010L\u001a\u0004\bM\u0010/¨\u0006P"}, m122960d2 = {"Lcom/expedia/productdetails/data/UniversalDetailsState;", "", "Lcom/expedia/data/UniversalStateError;", "productDetailsError", "", "productDetailsImageUrl", "productDetailsTitle", "Lig2/w6;", "unitCategorizationFeatureConfig", "Lyg2/d;", "productOffersConfig", "Lmd0/sl3;", "sponsoredContentPartnerGalleryContextInput", "", "isLoading", "areComponentsLoading", "Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Loading;", "prepareCheckoutLoading", "Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Error;", "prepareCheckoutError", "shouldHandleAlertDeeplink", "lastVisibleComponentId", "Lcom/expedia/productdetails/data/UniversalDetailsState$InfoDialogState;", "infoDialogDialogState", "<init>", "(Lcom/expedia/data/UniversalStateError;Ljava/lang/String;Ljava/lang/String;Lig2/w6;Lyg2/d;Lmd0/sl3;ZZLcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Loading;Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Error;ZLjava/lang/String;Lcom/expedia/productdetails/data/UniversalDetailsState$InfoDialogState;)V", "component1", "()Lcom/expedia/data/UniversalStateError;", "component2", "()Ljava/lang/String;", "component3", "component4", "()Lig2/w6;", "component5", "()Lyg2/d;", "component6", "()Lmd0/sl3;", "component7", "()Z", "component8", "component9", "()Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Loading;", "component10", "()Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Error;", "component11", "component12", "component13", "()Lcom/expedia/productdetails/data/UniversalDetailsState$InfoDialogState;", "copy", "(Lcom/expedia/data/UniversalStateError;Ljava/lang/String;Ljava/lang/String;Lig2/w6;Lyg2/d;Lmd0/sl3;ZZLcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Loading;Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Error;ZLjava/lang/String;Lcom/expedia/productdetails/data/UniversalDetailsState$InfoDialogState;)Lcom/expedia/productdetails/data/UniversalDetailsState;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/data/UniversalStateError;", "getProductDetailsError", "Ljava/lang/String;", "getProductDetailsImageUrl", "getProductDetailsTitle", "Lig2/w6;", "getUnitCategorizationFeatureConfig", "Lyg2/d;", "getProductOffersConfig", "Lmd0/sl3;", "getSponsoredContentPartnerGalleryContextInput", "Z", "getAreComponentsLoading", "Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Loading;", "getPrepareCheckoutLoading", "Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Error;", "getPrepareCheckoutError", "getShouldHandleAlertDeeplink", "getLastVisibleComponentId", "Lcom/expedia/productdetails/data/UniversalDetailsState$InfoDialogState;", "getInfoDialogDialogState", "InfoDialogState", "PrepareCheckoutInteractionState", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class UniversalDetailsState {
    public static final int $stable = 8;
    private final boolean areComponentsLoading;
    private final InfoDialogState infoDialogDialogState;
    private final boolean isLoading;
    private final String lastVisibleComponentId;
    private final PrepareCheckoutInteractionState.Error prepareCheckoutError;
    private final PrepareCheckoutInteractionState.Loading prepareCheckoutLoading;
    private final UniversalStateError productDetailsError;
    private final String productDetailsImageUrl;
    private final String productDetailsTitle;
    private final LodgingPropertyOffersConfig productOffersConfig;
    private final boolean shouldHandleAlertDeeplink;
    private final SponsoredContentContextInput sponsoredContentPartnerGalleryContextInput;
    private final PropertyUnitCategorizationFeatureConfig unitCategorizationFeatureConfig;

    /* compiled from: UniversalDetailsState.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/productdetails/data/UniversalDetailsState$InfoDialogState;", "", "heading", "", "paragraph", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getParagraph", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class InfoDialogState {
        public static final int $stable = 0;
        private final String heading;

        @NotNull
        private final String paragraph;

        public InfoDialogState(String str, @NotNull String paragraph) {
            Intrinsics.checkNotNullParameter(paragraph, "paragraph");
            this.heading = str;
            this.paragraph = paragraph;
        }

        public static /* synthetic */ InfoDialogState copy$default(InfoDialogState infoDialogState, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = infoDialogState.heading;
            }
            if ((i14 & 2) != 0) {
                str2 = infoDialogState.paragraph;
            }
            return infoDialogState.copy(str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getParagraph() {
            return this.paragraph;
        }

        @NotNull
        public final InfoDialogState copy(String heading, @NotNull String paragraph) {
            Intrinsics.checkNotNullParameter(paragraph, "paragraph");
            return new InfoDialogState(heading, paragraph);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoDialogState)) {
                return false;
            }
            InfoDialogState infoDialogState = (InfoDialogState) other;
            return Intrinsics.m123810e(this.heading, infoDialogState.heading) && Intrinsics.m123810e(this.paragraph, infoDialogState.paragraph);
        }

        public final String getHeading() {
            return this.heading;
        }

        @NotNull
        public final String getParagraph() {
            return this.paragraph;
        }

        public int hashCode() {
            String str = this.heading;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.paragraph.hashCode();
        }

        @NotNull
        public String toString() {
            return "InfoDialogState(heading=" + this.heading + ", paragraph=" + this.paragraph + ")";
        }
    }

    /* compiled from: UniversalDetailsState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState;", "", "<init>", "()V", "Loading", "Error", "Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Error;", "Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Loading;", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static abstract class PrepareCheckoutInteractionState {
        public static final int $stable = 0;

        /* compiled from: UniversalDetailsState.kt */
        @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Error;", "Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState;", "error", "Lcom/expedia/data/UniversalStateError;", "onRetry", "Lkotlin/Function0;", "", "<init>", "(Lcom/expedia/data/UniversalStateError;Lkotlin/jvm/functions/Function0;)V", "getError", "()Lcom/expedia/data/UniversalStateError;", "getOnRetry", "()Lkotlin/jvm/functions/Function0;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class Error extends PrepareCheckoutInteractionState {
            public static final int $stable = UniversalStateError.$stable;

            @NotNull
            private final UniversalStateError error;

            @NotNull
            private final Function0<Unit> onRetry;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Error(@NotNull UniversalStateError error, @NotNull Function0<Unit> onRetry) {
                super(null);
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(onRetry, "onRetry");
                this.error = error;
                this.onRetry = onRetry;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Error copy$default(Error error, UniversalStateError universalStateError, Function0 function0, int i14, Object obj) {
                if ((i14 & 1) != 0) {
                    universalStateError = error.error;
                }
                if ((i14 & 2) != 0) {
                    function0 = error.onRetry;
                }
                return error.copy(universalStateError, function0);
            }

            @NotNull
            /* renamed from: component1, reason: from getter */
            public final UniversalStateError getError() {
                return this.error;
            }

            @NotNull
            public final Function0<Unit> component2() {
                return this.onRetry;
            }

            @NotNull
            public final Error copy(@NotNull UniversalStateError error, @NotNull Function0<Unit> onRetry) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(onRetry, "onRetry");
                return new Error(error, onRetry);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                Error error = (Error) other;
                return Intrinsics.m123810e(this.error, error.error) && Intrinsics.m123810e(this.onRetry, error.onRetry);
            }

            @NotNull
            public final UniversalStateError getError() {
                return this.error;
            }

            @NotNull
            public final Function0<Unit> getOnRetry() {
                return this.onRetry;
            }

            public int hashCode() {
                return (this.error.hashCode() * 31) + this.onRetry.hashCode();
            }

            @NotNull
            public String toString() {
                return "Error(error=" + this.error + ", onRetry=" + this.onRetry + ")";
            }
        }

        /* compiled from: UniversalDetailsState.kt */
        @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m122960d2 = {"Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState$Loading;", "Lcom/expedia/productdetails/data/UniversalDetailsState$PrepareCheckoutInteractionState;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "product-details_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class Loading extends PrepareCheckoutInteractionState {
            public static final int $stable = 0;

            @NotNull
            public static final Loading INSTANCE = new Loading();

            private Loading() {
                super(null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Loading);
            }

            public int hashCode() {
                return 480187798;
            }

            @NotNull
            public String toString() {
                return "Loading";
            }
        }

        public /* synthetic */ PrepareCheckoutInteractionState(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private PrepareCheckoutInteractionState() {
        }
    }

    public UniversalDetailsState() {
        this(null, null, null, null, null, null, false, false, null, null, false, null, null, 8191, null);
    }

    public static /* synthetic */ UniversalDetailsState copy$default(UniversalDetailsState universalDetailsState, UniversalStateError universalStateError, String str, String str2, PropertyUnitCategorizationFeatureConfig c34482w6, LodgingPropertyOffersConfig c85388d, SponsoredContentContextInput sl3Var, boolean z14, boolean z15, PrepareCheckoutInteractionState.Loading loading, PrepareCheckoutInteractionState.Error error, boolean z16, String str3, InfoDialogState infoDialogState, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            universalStateError = universalDetailsState.productDetailsError;
        }
        return universalDetailsState.copy(universalStateError, (i14 & 2) != 0 ? universalDetailsState.productDetailsImageUrl : str, (i14 & 4) != 0 ? universalDetailsState.productDetailsTitle : str2, (i14 & 8) != 0 ? universalDetailsState.unitCategorizationFeatureConfig : c34482w6, (i14 & 16) != 0 ? universalDetailsState.productOffersConfig : c85388d, (i14 & 32) != 0 ? universalDetailsState.sponsoredContentPartnerGalleryContextInput : sl3Var, (i14 & 64) != 0 ? universalDetailsState.isLoading : z14, (i14 & 128) != 0 ? universalDetailsState.areComponentsLoading : z15, (i14 & 256) != 0 ? universalDetailsState.prepareCheckoutLoading : loading, (i14 & 512) != 0 ? universalDetailsState.prepareCheckoutError : error, (i14 & 1024) != 0 ? universalDetailsState.shouldHandleAlertDeeplink : z16, (i14 & 2048) != 0 ? universalDetailsState.lastVisibleComponentId : str3, (i14 & 4096) != 0 ? universalDetailsState.infoDialogDialogState : infoDialogState);
    }

    /* renamed from: component1, reason: from getter */
    public final UniversalStateError getProductDetailsError() {
        return this.productDetailsError;
    }

    /* renamed from: component10, reason: from getter */
    public final PrepareCheckoutInteractionState.Error getPrepareCheckoutError() {
        return this.prepareCheckoutError;
    }

    /* renamed from: component11, reason: from getter */
    public final boolean getShouldHandleAlertDeeplink() {
        return this.shouldHandleAlertDeeplink;
    }

    /* renamed from: component12, reason: from getter */
    public final String getLastVisibleComponentId() {
        return this.lastVisibleComponentId;
    }

    /* renamed from: component13, reason: from getter */
    public final InfoDialogState getInfoDialogDialogState() {
        return this.infoDialogDialogState;
    }

    /* renamed from: component2, reason: from getter */
    public final String getProductDetailsImageUrl() {
        return this.productDetailsImageUrl;
    }

    /* renamed from: component3, reason: from getter */
    public final String getProductDetailsTitle() {
        return this.productDetailsTitle;
    }

    /* renamed from: component4, reason: from getter */
    public final PropertyUnitCategorizationFeatureConfig getUnitCategorizationFeatureConfig() {
        return this.unitCategorizationFeatureConfig;
    }

    /* renamed from: component5, reason: from getter */
    public final LodgingPropertyOffersConfig getProductOffersConfig() {
        return this.productOffersConfig;
    }

    /* renamed from: component6, reason: from getter */
    public final SponsoredContentContextInput getSponsoredContentPartnerGalleryContextInput() {
        return this.sponsoredContentPartnerGalleryContextInput;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getIsLoading() {
        return this.isLoading;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getAreComponentsLoading() {
        return this.areComponentsLoading;
    }

    /* renamed from: component9, reason: from getter */
    public final PrepareCheckoutInteractionState.Loading getPrepareCheckoutLoading() {
        return this.prepareCheckoutLoading;
    }

    @NotNull
    public final UniversalDetailsState copy(UniversalStateError productDetailsError, String productDetailsImageUrl, String productDetailsTitle, PropertyUnitCategorizationFeatureConfig unitCategorizationFeatureConfig, LodgingPropertyOffersConfig productOffersConfig, SponsoredContentContextInput sponsoredContentPartnerGalleryContextInput, boolean isLoading, boolean areComponentsLoading, PrepareCheckoutInteractionState.Loading prepareCheckoutLoading, PrepareCheckoutInteractionState.Error prepareCheckoutError, boolean shouldHandleAlertDeeplink, String lastVisibleComponentId, InfoDialogState infoDialogDialogState) {
        return new UniversalDetailsState(productDetailsError, productDetailsImageUrl, productDetailsTitle, unitCategorizationFeatureConfig, productOffersConfig, sponsoredContentPartnerGalleryContextInput, isLoading, areComponentsLoading, prepareCheckoutLoading, prepareCheckoutError, shouldHandleAlertDeeplink, lastVisibleComponentId, infoDialogDialogState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UniversalDetailsState)) {
            return false;
        }
        UniversalDetailsState universalDetailsState = (UniversalDetailsState) other;
        return Intrinsics.m123810e(this.productDetailsError, universalDetailsState.productDetailsError) && Intrinsics.m123810e(this.productDetailsImageUrl, universalDetailsState.productDetailsImageUrl) && Intrinsics.m123810e(this.productDetailsTitle, universalDetailsState.productDetailsTitle) && Intrinsics.m123810e(this.unitCategorizationFeatureConfig, universalDetailsState.unitCategorizationFeatureConfig) && Intrinsics.m123810e(this.productOffersConfig, universalDetailsState.productOffersConfig) && Intrinsics.m123810e(this.sponsoredContentPartnerGalleryContextInput, universalDetailsState.sponsoredContentPartnerGalleryContextInput) && this.isLoading == universalDetailsState.isLoading && this.areComponentsLoading == universalDetailsState.areComponentsLoading && Intrinsics.m123810e(this.prepareCheckoutLoading, universalDetailsState.prepareCheckoutLoading) && Intrinsics.m123810e(this.prepareCheckoutError, universalDetailsState.prepareCheckoutError) && this.shouldHandleAlertDeeplink == universalDetailsState.shouldHandleAlertDeeplink && Intrinsics.m123810e(this.lastVisibleComponentId, universalDetailsState.lastVisibleComponentId) && Intrinsics.m123810e(this.infoDialogDialogState, universalDetailsState.infoDialogDialogState);
    }

    public final boolean getAreComponentsLoading() {
        return this.areComponentsLoading;
    }

    public final InfoDialogState getInfoDialogDialogState() {
        return this.infoDialogDialogState;
    }

    public final String getLastVisibleComponentId() {
        return this.lastVisibleComponentId;
    }

    public final PrepareCheckoutInteractionState.Error getPrepareCheckoutError() {
        return this.prepareCheckoutError;
    }

    public final PrepareCheckoutInteractionState.Loading getPrepareCheckoutLoading() {
        return this.prepareCheckoutLoading;
    }

    public final UniversalStateError getProductDetailsError() {
        return this.productDetailsError;
    }

    public final String getProductDetailsImageUrl() {
        return this.productDetailsImageUrl;
    }

    public final String getProductDetailsTitle() {
        return this.productDetailsTitle;
    }

    public final LodgingPropertyOffersConfig getProductOffersConfig() {
        return this.productOffersConfig;
    }

    public final boolean getShouldHandleAlertDeeplink() {
        return this.shouldHandleAlertDeeplink;
    }

    public final SponsoredContentContextInput getSponsoredContentPartnerGalleryContextInput() {
        return this.sponsoredContentPartnerGalleryContextInput;
    }

    public final PropertyUnitCategorizationFeatureConfig getUnitCategorizationFeatureConfig() {
        return this.unitCategorizationFeatureConfig;
    }

    public int hashCode() {
        UniversalStateError universalStateError = this.productDetailsError;
        int iHashCode = (universalStateError == null ? 0 : universalStateError.hashCode()) * 31;
        String str = this.productDetailsImageUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.productDetailsTitle;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PropertyUnitCategorizationFeatureConfig c34482w6 = this.unitCategorizationFeatureConfig;
        int iHashCode4 = (iHashCode3 + (c34482w6 == null ? 0 : c34482w6.hashCode())) * 31;
        LodgingPropertyOffersConfig c85388d = this.productOffersConfig;
        int iHashCode5 = (iHashCode4 + (c85388d == null ? 0 : c85388d.hashCode())) * 31;
        SponsoredContentContextInput sl3Var = this.sponsoredContentPartnerGalleryContextInput;
        int iHashCode6 = (((((iHashCode5 + (sl3Var == null ? 0 : sl3Var.hashCode())) * 31) + Boolean.hashCode(this.isLoading)) * 31) + Boolean.hashCode(this.areComponentsLoading)) * 31;
        PrepareCheckoutInteractionState.Loading loading = this.prepareCheckoutLoading;
        int iHashCode7 = (iHashCode6 + (loading == null ? 0 : loading.hashCode())) * 31;
        PrepareCheckoutInteractionState.Error error = this.prepareCheckoutError;
        int iHashCode8 = (((iHashCode7 + (error == null ? 0 : error.hashCode())) * 31) + Boolean.hashCode(this.shouldHandleAlertDeeplink)) * 31;
        String str3 = this.lastVisibleComponentId;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        InfoDialogState infoDialogState = this.infoDialogDialogState;
        return iHashCode9 + (infoDialogState != null ? infoDialogState.hashCode() : 0);
    }

    public final boolean isLoading() {
        return this.isLoading;
    }

    @NotNull
    public String toString() {
        return "UniversalDetailsState(productDetailsError=" + this.productDetailsError + ", productDetailsImageUrl=" + this.productDetailsImageUrl + ", productDetailsTitle=" + this.productDetailsTitle + ", unitCategorizationFeatureConfig=" + this.unitCategorizationFeatureConfig + ", productOffersConfig=" + this.productOffersConfig + ", sponsoredContentPartnerGalleryContextInput=" + this.sponsoredContentPartnerGalleryContextInput + ", isLoading=" + this.isLoading + ", areComponentsLoading=" + this.areComponentsLoading + ", prepareCheckoutLoading=" + this.prepareCheckoutLoading + ", prepareCheckoutError=" + this.prepareCheckoutError + ", shouldHandleAlertDeeplink=" + this.shouldHandleAlertDeeplink + ", lastVisibleComponentId=" + this.lastVisibleComponentId + ", infoDialogDialogState=" + this.infoDialogDialogState + ")";
    }

    public UniversalDetailsState(UniversalStateError universalStateError, String str, String str2, PropertyUnitCategorizationFeatureConfig c34482w6, LodgingPropertyOffersConfig c85388d, SponsoredContentContextInput sl3Var, boolean z14, boolean z15, PrepareCheckoutInteractionState.Loading loading, PrepareCheckoutInteractionState.Error error, boolean z16, String str3, InfoDialogState infoDialogState) {
        this.productDetailsError = universalStateError;
        this.productDetailsImageUrl = str;
        this.productDetailsTitle = str2;
        this.unitCategorizationFeatureConfig = c34482w6;
        this.productOffersConfig = c85388d;
        this.sponsoredContentPartnerGalleryContextInput = sl3Var;
        this.isLoading = z14;
        this.areComponentsLoading = z15;
        this.prepareCheckoutLoading = loading;
        this.prepareCheckoutError = error;
        this.shouldHandleAlertDeeplink = z16;
        this.lastVisibleComponentId = str3;
        this.infoDialogDialogState = infoDialogState;
    }

    public /* synthetic */ UniversalDetailsState(UniversalStateError universalStateError, String str, String str2, PropertyUnitCategorizationFeatureConfig c34482w6, LodgingPropertyOffersConfig c85388d, SponsoredContentContextInput sl3Var, boolean z14, boolean z15, PrepareCheckoutInteractionState.Loading loading, PrepareCheckoutInteractionState.Error error, boolean z16, String str3, InfoDialogState infoDialogState, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : universalStateError, (i14 & 2) != 0 ? null : str, (i14 & 4) != 0 ? null : str2, (i14 & 8) != 0 ? null : c34482w6, (i14 & 16) != 0 ? null : c85388d, (i14 & 32) != 0 ? null : sl3Var, (i14 & 64) != 0 ? false : z14, (i14 & 128) != 0 ? false : z15, (i14 & 256) != 0 ? null : loading, (i14 & 512) != 0 ? null : error, (i14 & 1024) == 0 ? z16 : false, (i14 & 2048) != 0 ? null : str3, (i14 & 4096) != 0 ? null : infoDialogState);
    }
}
