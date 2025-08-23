package f12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TriviaQuestion.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lf12/e;", "", "Lke/l;", "toolbarClose", "pageButton", "<init>", "(Lke/l;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/l;", "b", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f12.e, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TriviaQuestionAnalytics {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics toolbarClose;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics pageButton;

    public TriviaQuestionAnalytics(ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
        this.toolbarClose = clientSideAnalytics;
        this.pageButton = clientSideAnalytics2;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getPageButton() {
        return this.pageButton;
    }

    /* renamed from: b, reason: from getter */
    public final ClientSideAnalytics getToolbarClose() {
        return this.toolbarClose;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TriviaQuestionAnalytics)) {
            return false;
        }
        TriviaQuestionAnalytics triviaQuestionAnalytics = (TriviaQuestionAnalytics) other;
        return Intrinsics.m123810e(this.toolbarClose, triviaQuestionAnalytics.toolbarClose) && Intrinsics.m123810e(this.pageButton, triviaQuestionAnalytics.pageButton);
    }

    public int hashCode() {
        ClientSideAnalytics clientSideAnalytics = this.toolbarClose;
        int iHashCode = (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode()) * 31;
        ClientSideAnalytics clientSideAnalytics2 = this.pageButton;
        return iHashCode + (clientSideAnalytics2 != null ? clientSideAnalytics2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TriviaQuestionAnalytics(toolbarClose=" + this.toolbarClose + ", pageButton=" + this.pageButton + ")";
    }
}
