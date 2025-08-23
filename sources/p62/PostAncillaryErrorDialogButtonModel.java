package p62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PostAncillaryErrorDialogButtonModel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001e\u0010\u001fR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001d\u001a\u0004\b\u0014\u0010\f\"\u0004\b \u0010\u001f¨\u0006!"}, m122960d2 = {"Lp62/c;", "", "Lkotlin/Function0;", "", "primaryErrorButtonClick", "secondaryErrorButtonClick", "", "seatInlineError", "bagInlineError", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function0;", "b", "()Lkotlin/jvm/functions/Function0;", "setPrimaryErrorButtonClick", "(Lkotlin/jvm/functions/Function0;)V", "d", "setSecondaryErrorButtonClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "setSeatInlineError", "(Ljava/lang/String;)V", "setBagInlineError", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p62.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PostAncillaryErrorDialogButtonModel {

    /* renamed from: e */
    public static final int f236997e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public Function0<Unit> primaryErrorButtonClick;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public Function0<Unit> secondaryErrorButtonClick;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public String seatInlineError;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String bagInlineError;

    public PostAncillaryErrorDialogButtonModel(@NotNull Function0<Unit> primaryErrorButtonClick, @NotNull Function0<Unit> secondaryErrorButtonClick, String str, String str2) {
        Intrinsics.checkNotNullParameter(primaryErrorButtonClick, "primaryErrorButtonClick");
        Intrinsics.checkNotNullParameter(secondaryErrorButtonClick, "secondaryErrorButtonClick");
        this.primaryErrorButtonClick = primaryErrorButtonClick;
        this.secondaryErrorButtonClick = secondaryErrorButtonClick;
        this.seatInlineError = str;
        this.bagInlineError = str2;
    }

    /* renamed from: a, reason: from getter */
    public final String getBagInlineError() {
        return this.bagInlineError;
    }

    @NotNull
    /* renamed from: b */
    public final Function0<Unit> m186551b() {
        return this.primaryErrorButtonClick;
    }

    /* renamed from: c, reason: from getter */
    public final String getSeatInlineError() {
        return this.seatInlineError;
    }

    @NotNull
    /* renamed from: d */
    public final Function0<Unit> m186553d() {
        return this.secondaryErrorButtonClick;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PostAncillaryErrorDialogButtonModel)) {
            return false;
        }
        PostAncillaryErrorDialogButtonModel postAncillaryErrorDialogButtonModel = (PostAncillaryErrorDialogButtonModel) other;
        return Intrinsics.m123810e(this.primaryErrorButtonClick, postAncillaryErrorDialogButtonModel.primaryErrorButtonClick) && Intrinsics.m123810e(this.secondaryErrorButtonClick, postAncillaryErrorDialogButtonModel.secondaryErrorButtonClick) && Intrinsics.m123810e(this.seatInlineError, postAncillaryErrorDialogButtonModel.seatInlineError) && Intrinsics.m123810e(this.bagInlineError, postAncillaryErrorDialogButtonModel.bagInlineError);
    }

    public int hashCode() {
        int iHashCode = ((this.primaryErrorButtonClick.hashCode() * 31) + this.secondaryErrorButtonClick.hashCode()) * 31;
        String str = this.seatInlineError;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.bagInlineError;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PostAncillaryErrorDialogButtonModel(primaryErrorButtonClick=" + this.primaryErrorButtonClick + ", secondaryErrorButtonClick=" + this.secondaryErrorButtonClick + ", seatInlineError=" + this.seatInlineError + ", bagInlineError=" + this.bagInlineError + ")";
    }
}
