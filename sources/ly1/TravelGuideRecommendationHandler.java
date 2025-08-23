package ly1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p183dn.WishlistToast;

/* compiled from: WishlistToggleUtil.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001Bn\u0012#\b\u0002\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u0002\u0012@\b\u0002\u0010\f\u001a:\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00070\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R2\u0010\b\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cRO\u0010\f\u001a:\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0007\u0018\u00010\n¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00070\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lly1/p0;", "", "Lkotlin/Function1;", "Ldn/g9;", "Lkotlin/ParameterName;", "name", "wishlistToast", "", "onSuccess", "Lkotlin/Function2;", "Lkotlin/Function0;", "afterToast", "onError", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "()Lkotlin/jvm/functions/Function1;", "b", "Lkotlin/jvm/functions/Function2;", "e", "()Lkotlin/jvm/functions/Function2;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly1.p0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class TravelGuideRecommendationHandler {

    /* renamed from: c */
    public static final int f183291c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<WishlistToast, Unit> onSuccess;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function2<WishlistToast, Function0<Unit>, Unit> onError;

    /* JADX WARN: Multi-variable type inference failed */
    public TravelGuideRecommendationHandler() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: c */
    public static final Unit m143852c(WishlistToast it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: d */
    public static final Unit m143853d(WishlistToast wishlistToast, Function0 function0) {
        Intrinsics.checkNotNullParameter(wishlistToast, "<unused var>");
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: e */
    public final Function2<WishlistToast, Function0<Unit>, Unit> m143854e() {
        return this.onError;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelGuideRecommendationHandler)) {
            return false;
        }
        TravelGuideRecommendationHandler travelGuideRecommendationHandler = (TravelGuideRecommendationHandler) other;
        return Intrinsics.m123810e(this.onSuccess, travelGuideRecommendationHandler.onSuccess) && Intrinsics.m123810e(this.onError, travelGuideRecommendationHandler.onError);
    }

    @NotNull
    /* renamed from: f */
    public final Function1<WishlistToast, Unit> m143855f() {
        return this.onSuccess;
    }

    public int hashCode() {
        return (this.onSuccess.hashCode() * 31) + this.onError.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelGuideRecommendationHandler(onSuccess=" + this.onSuccess + ", onError=" + this.onError + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TravelGuideRecommendationHandler(@NotNull Function1<? super WishlistToast, Unit> onSuccess, @NotNull Function2<? super WishlistToast, ? super Function0<Unit>, Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.onSuccess = onSuccess;
        this.onError = onError;
    }

    public /* synthetic */ TravelGuideRecommendationHandler(Function1 function1, Function2 function2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new Function1() { // from class: ly1.n0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TravelGuideRecommendationHandler.m143852c((WishlistToast) obj);
            }
        } : function1, (i14 & 2) != 0 ? new Function2() { // from class: ly1.o0
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return TravelGuideRecommendationHandler.m143853d((WishlistToast) obj, (Function0) obj2);
            }
        } : function2);
    }
}
