package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorLocalizationFragment.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b\"\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b\u001f\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010 \u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b$\u0010\u0016R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010 \u001a\u0004\b&\u0010\u0016R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010 \u001a\u0004\b(\u0010\u0016R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010\u0016R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010 \u001a\u0004\b+\u0010\u0016R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010 \u001a\u0004\b,\u0010\u0016R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010 \u001a\u0004\b-\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010 \u001a\u0004\b)\u0010\u0016R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010 \u001a\u0004\b/\u0010\u0016R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b0\u0010 \u001a\u0004\b.\u0010\u0016R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b1\u0010 \u001a\u0004\b%\u0010\u0016R\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u0010 \u001a\u0004\b'\u0010\u0016¨\u00063"}, m122960d2 = {"Lre/yu;", "Lma/m0;", "", "lostConnection", "refreshOrTryLater", "havingTroubleLoading", "refreshOrReconnect", "refreshToContinue", "sessionExpired", "somethingWentWrong", "tryToReconnect", "technicalProblem", "exitChatLine1", "exitChatLine2", "seemOffline", "checkConnection", "unsupprtedCardError", "removeExcessCharacters", "removeSingleExcessCharacter", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "g", PhoneLaunchActivity.TAG, "h", "i", "l", "j", "m", "k", "o", "n", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "p", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "q", "r", "s", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.yu, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class ErrorLocalizationFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lostConnection;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String refreshOrTryLater;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String havingTroubleLoading;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String refreshOrReconnect;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String refreshToContinue;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionExpired;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String somethingWentWrong;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tryToReconnect;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String technicalProblem;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final String exitChatLine1;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final String exitChatLine2;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    @NotNull
    public final String seemOffline;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkConnection;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final String unsupprtedCardError;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    @NotNull
    public final String removeExcessCharacters;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    @NotNull
    public final String removeSingleExcessCharacter;

    public ErrorLocalizationFragment(@NotNull String lostConnection, @NotNull String refreshOrTryLater, @NotNull String havingTroubleLoading, @NotNull String refreshOrReconnect, @NotNull String refreshToContinue, @NotNull String sessionExpired, @NotNull String somethingWentWrong, @NotNull String tryToReconnect, @NotNull String technicalProblem, @NotNull String exitChatLine1, @NotNull String exitChatLine2, @NotNull String seemOffline, @NotNull String checkConnection, @NotNull String unsupprtedCardError, @NotNull String removeExcessCharacters, @NotNull String removeSingleExcessCharacter) {
        Intrinsics.checkNotNullParameter(lostConnection, "lostConnection");
        Intrinsics.checkNotNullParameter(refreshOrTryLater, "refreshOrTryLater");
        Intrinsics.checkNotNullParameter(havingTroubleLoading, "havingTroubleLoading");
        Intrinsics.checkNotNullParameter(refreshOrReconnect, "refreshOrReconnect");
        Intrinsics.checkNotNullParameter(refreshToContinue, "refreshToContinue");
        Intrinsics.checkNotNullParameter(sessionExpired, "sessionExpired");
        Intrinsics.checkNotNullParameter(somethingWentWrong, "somethingWentWrong");
        Intrinsics.checkNotNullParameter(tryToReconnect, "tryToReconnect");
        Intrinsics.checkNotNullParameter(technicalProblem, "technicalProblem");
        Intrinsics.checkNotNullParameter(exitChatLine1, "exitChatLine1");
        Intrinsics.checkNotNullParameter(exitChatLine2, "exitChatLine2");
        Intrinsics.checkNotNullParameter(seemOffline, "seemOffline");
        Intrinsics.checkNotNullParameter(checkConnection, "checkConnection");
        Intrinsics.checkNotNullParameter(unsupprtedCardError, "unsupprtedCardError");
        Intrinsics.checkNotNullParameter(removeExcessCharacters, "removeExcessCharacters");
        Intrinsics.checkNotNullParameter(removeSingleExcessCharacter, "removeSingleExcessCharacter");
        this.lostConnection = lostConnection;
        this.refreshOrTryLater = refreshOrTryLater;
        this.havingTroubleLoading = havingTroubleLoading;
        this.refreshOrReconnect = refreshOrReconnect;
        this.refreshToContinue = refreshToContinue;
        this.sessionExpired = sessionExpired;
        this.somethingWentWrong = somethingWentWrong;
        this.tryToReconnect = tryToReconnect;
        this.technicalProblem = technicalProblem;
        this.exitChatLine1 = exitChatLine1;
        this.exitChatLine2 = exitChatLine2;
        this.seemOffline = seemOffline;
        this.checkConnection = checkConnection;
        this.unsupprtedCardError = unsupprtedCardError;
        this.removeExcessCharacters = removeExcessCharacters;
        this.removeSingleExcessCharacter = removeSingleExcessCharacter;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getCheckConnection() {
        return this.checkConnection;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getExitChatLine1() {
        return this.exitChatLine1;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getExitChatLine2() {
        return this.exitChatLine2;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getHavingTroubleLoading() {
        return this.havingTroubleLoading;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLostConnection() {
        return this.lostConnection;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ErrorLocalizationFragment)) {
            return false;
        }
        ErrorLocalizationFragment errorLocalizationFragment = (ErrorLocalizationFragment) other;
        return Intrinsics.m123810e(this.lostConnection, errorLocalizationFragment.lostConnection) && Intrinsics.m123810e(this.refreshOrTryLater, errorLocalizationFragment.refreshOrTryLater) && Intrinsics.m123810e(this.havingTroubleLoading, errorLocalizationFragment.havingTroubleLoading) && Intrinsics.m123810e(this.refreshOrReconnect, errorLocalizationFragment.refreshOrReconnect) && Intrinsics.m123810e(this.refreshToContinue, errorLocalizationFragment.refreshToContinue) && Intrinsics.m123810e(this.sessionExpired, errorLocalizationFragment.sessionExpired) && Intrinsics.m123810e(this.somethingWentWrong, errorLocalizationFragment.somethingWentWrong) && Intrinsics.m123810e(this.tryToReconnect, errorLocalizationFragment.tryToReconnect) && Intrinsics.m123810e(this.technicalProblem, errorLocalizationFragment.technicalProblem) && Intrinsics.m123810e(this.exitChatLine1, errorLocalizationFragment.exitChatLine1) && Intrinsics.m123810e(this.exitChatLine2, errorLocalizationFragment.exitChatLine2) && Intrinsics.m123810e(this.seemOffline, errorLocalizationFragment.seemOffline) && Intrinsics.m123810e(this.checkConnection, errorLocalizationFragment.checkConnection) && Intrinsics.m123810e(this.unsupprtedCardError, errorLocalizationFragment.unsupprtedCardError) && Intrinsics.m123810e(this.removeExcessCharacters, errorLocalizationFragment.removeExcessCharacters) && Intrinsics.m123810e(this.removeSingleExcessCharacter, errorLocalizationFragment.removeSingleExcessCharacter);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getRefreshOrReconnect() {
        return this.refreshOrReconnect;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getRefreshOrTryLater() {
        return this.refreshOrTryLater;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getRefreshToContinue() {
        return this.refreshToContinue;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((this.lostConnection.hashCode() * 31) + this.refreshOrTryLater.hashCode()) * 31) + this.havingTroubleLoading.hashCode()) * 31) + this.refreshOrReconnect.hashCode()) * 31) + this.refreshToContinue.hashCode()) * 31) + this.sessionExpired.hashCode()) * 31) + this.somethingWentWrong.hashCode()) * 31) + this.tryToReconnect.hashCode()) * 31) + this.technicalProblem.hashCode()) * 31) + this.exitChatLine1.hashCode()) * 31) + this.exitChatLine2.hashCode()) * 31) + this.seemOffline.hashCode()) * 31) + this.checkConnection.hashCode()) * 31) + this.unsupprtedCardError.hashCode()) * 31) + this.removeExcessCharacters.hashCode()) * 31) + this.removeSingleExcessCharacter.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getRemoveExcessCharacters() {
        return this.removeExcessCharacters;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getRemoveSingleExcessCharacter() {
        return this.removeSingleExcessCharacter;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getSeemOffline() {
        return this.seemOffline;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getSessionExpired() {
        return this.sessionExpired;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final String getSomethingWentWrong() {
        return this.somethingWentWrong;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String getTechnicalProblem() {
        return this.technicalProblem;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final String getTryToReconnect() {
        return this.tryToReconnect;
    }

    @NotNull
    /* renamed from: p, reason: from getter */
    public final String getUnsupprtedCardError() {
        return this.unsupprtedCardError;
    }

    @NotNull
    public String toString() {
        return "ErrorLocalizationFragment(lostConnection=" + this.lostConnection + ", refreshOrTryLater=" + this.refreshOrTryLater + ", havingTroubleLoading=" + this.havingTroubleLoading + ", refreshOrReconnect=" + this.refreshOrReconnect + ", refreshToContinue=" + this.refreshToContinue + ", sessionExpired=" + this.sessionExpired + ", somethingWentWrong=" + this.somethingWentWrong + ", tryToReconnect=" + this.tryToReconnect + ", technicalProblem=" + this.technicalProblem + ", exitChatLine1=" + this.exitChatLine1 + ", exitChatLine2=" + this.exitChatLine2 + ", seemOffline=" + this.seemOffline + ", checkConnection=" + this.checkConnection + ", unsupprtedCardError=" + this.unsupprtedCardError + ", removeExcessCharacters=" + this.removeExcessCharacters + ", removeSingleExcessCharacter=" + this.removeSingleExcessCharacter + ")";
    }
}
