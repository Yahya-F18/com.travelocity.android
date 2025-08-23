package ly1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;

/* compiled from: WishlistToggleUtil.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0081\u0001\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00040\u0002\u0012)\u0010\f\u001a%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u0002\u0012#\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0019\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR%\u0010\u0007\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR:\u0010\f\u001a%\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR4\u0010\u000f\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\r¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001e¨\u0006!"}, m122960d2 = {"Lly1/q0;", "", "Lkotlin/Function1;", "", "", "onLoadingState", "Lke/l;", "toastImpression", "Lkotlin/Function0;", "Lkotlin/ParameterName;", "name", "retryAction", "onErrorToast", "Ldn/g9;", "wishlistToast", "onSuccessToast", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", "b", "()Lkotlin/jvm/functions/Function1;", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly1.q0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TravelGuideToolbarHandler {

    /* renamed from: e */
    public static final int f183300e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Boolean, Unit> onLoadingState;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<ClientSideAnalytics, Unit> toastImpression;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<Function0<Unit>, Unit> onErrorToast;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<WishlistToast, Unit> onSuccessToast;

    /* JADX WARN: Multi-variable type inference failed */
    public TravelGuideToolbarHandler(@NotNull Function1<? super Boolean, Unit> onLoadingState, @NotNull Function1<? super ClientSideAnalytics, Unit> toastImpression, @NotNull Function1<? super Function0<Unit>, Unit> onErrorToast, @NotNull Function1<? super WishlistToast, Unit> onSuccessToast) {
        Intrinsics.checkNotNullParameter(onLoadingState, "onLoadingState");
        Intrinsics.checkNotNullParameter(toastImpression, "toastImpression");
        Intrinsics.checkNotNullParameter(onErrorToast, "onErrorToast");
        Intrinsics.checkNotNullParameter(onSuccessToast, "onSuccessToast");
        this.onLoadingState = onLoadingState;
        this.toastImpression = toastImpression;
        this.onErrorToast = onErrorToast;
        this.onSuccessToast = onSuccessToast;
    }

    @NotNull
    /* renamed from: a */
    public final Function1<Function0<Unit>, Unit> m143856a() {
        return this.onErrorToast;
    }

    @NotNull
    /* renamed from: b */
    public final Function1<Boolean, Unit> m143857b() {
        return this.onLoadingState;
    }

    @NotNull
    /* renamed from: c */
    public final Function1<WishlistToast, Unit> m143858c() {
        return this.onSuccessToast;
    }

    @NotNull
    /* renamed from: d */
    public final Function1<ClientSideAnalytics, Unit> m143859d() {
        return this.toastImpression;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelGuideToolbarHandler)) {
            return false;
        }
        TravelGuideToolbarHandler travelGuideToolbarHandler = (TravelGuideToolbarHandler) other;
        return Intrinsics.m123810e(this.onLoadingState, travelGuideToolbarHandler.onLoadingState) && Intrinsics.m123810e(this.toastImpression, travelGuideToolbarHandler.toastImpression) && Intrinsics.m123810e(this.onErrorToast, travelGuideToolbarHandler.onErrorToast) && Intrinsics.m123810e(this.onSuccessToast, travelGuideToolbarHandler.onSuccessToast);
    }

    public int hashCode() {
        return (((((this.onLoadingState.hashCode() * 31) + this.toastImpression.hashCode()) * 31) + this.onErrorToast.hashCode()) * 31) + this.onSuccessToast.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelGuideToolbarHandler(onLoadingState=" + this.onLoadingState + ", toastImpression=" + this.toastImpression + ", onErrorToast=" + this.onErrorToast + ", onSuccessToast=" + this.onSuccessToast + ")";
    }
}
