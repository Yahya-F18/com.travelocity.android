package un2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerQAFeedbackRequest.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lun2/b;", "", "", "requestText", "", "Lun2/c;", "requestOptions", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: un2.b, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class TravelerQAFeedbackRequestModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String requestText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TravelerQAFeedbackRequestOptionModel> requestOptions;

    /* JADX WARN: Multi-variable type inference failed */
    public TravelerQAFeedbackRequestModel() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @NotNull
    /* renamed from: a */
    public final List<TravelerQAFeedbackRequestOptionModel> m238229a() {
        return this.requestOptions;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getRequestText() {
        return this.requestText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerQAFeedbackRequestModel)) {
            return false;
        }
        TravelerQAFeedbackRequestModel travelerQAFeedbackRequestModel = (TravelerQAFeedbackRequestModel) other;
        return Intrinsics.m123810e(this.requestText, travelerQAFeedbackRequestModel.requestText) && Intrinsics.m123810e(this.requestOptions, travelerQAFeedbackRequestModel.requestOptions);
    }

    public int hashCode() {
        return (this.requestText.hashCode() * 31) + this.requestOptions.hashCode();
    }

    @NotNull
    public String toString() {
        return "TravelerQAFeedbackRequestModel(requestText=" + this.requestText + ", requestOptions=" + this.requestOptions + ")";
    }

    public TravelerQAFeedbackRequestModel(@NotNull String requestText, @NotNull List<TravelerQAFeedbackRequestOptionModel> requestOptions) {
        Intrinsics.checkNotNullParameter(requestText, "requestText");
        Intrinsics.checkNotNullParameter(requestOptions, "requestOptions");
        this.requestText = requestText;
        this.requestOptions = requestOptions;
    }

    public /* synthetic */ TravelerQAFeedbackRequestModel(String str, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? C41063f.m123527n() : list);
    }
}
