package ly1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WishlistToggleUtil.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lly1/l0;", "", "Lkotlin/Function0;", "", "isUserLoggedIn", "onRefresh", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ly1.l0, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class LoginResultHandler {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> isUserLoggedIn;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onRefresh;

    public LoginResultHandler(@NotNull Function0<Unit> isUserLoggedIn, @NotNull Function0<Unit> onRefresh) {
        Intrinsics.checkNotNullParameter(isUserLoggedIn, "isUserLoggedIn");
        Intrinsics.checkNotNullParameter(onRefresh, "onRefresh");
        this.isUserLoggedIn = isUserLoggedIn;
        this.onRefresh = onRefresh;
    }

    @NotNull
    /* renamed from: a */
    public final Function0<Unit> m143811a() {
        return this.onRefresh;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m143812b() {
        return this.isUserLoggedIn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoginResultHandler)) {
            return false;
        }
        LoginResultHandler loginResultHandler = (LoginResultHandler) other;
        return Intrinsics.m123810e(this.isUserLoggedIn, loginResultHandler.isUserLoggedIn) && Intrinsics.m123810e(this.onRefresh, loginResultHandler.onRefresh);
    }

    public int hashCode() {
        return (this.isUserLoggedIn.hashCode() * 31) + this.onRefresh.hashCode();
    }

    @NotNull
    public String toString() {
        return "LoginResultHandler(isUserLoggedIn=" + this.isUserLoggedIn + ", onRefresh=" + this.onRefresh + ")";
    }
}
