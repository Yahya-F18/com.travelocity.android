package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: NotificationOptionalContextInput.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0086\b\u0018\u00002\u00020\u0001B÷\u0001\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0016\b\u0002\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u0002\u0012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u0002\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\"\u001a\u0004\b$\u0010#R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b%\u0010#R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\"\u001a\u0004\b&\u0010#R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b'\u0010#R%\u0010\r\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b(\u0010\"\u001a\u0004\b(\u0010#R\u001f\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b)\u0010#R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\"\u001a\u0004\b*\u0010#R\u001f\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\"\u001a\u0004\b+\u0010#R\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b,\u0010#R\u001f\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\"\u001a\u0004\b-\u0010#R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\"\u001a\u0004\b.\u0010#R\u001f\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b/\u0010\"\u001a\u0004\b/\u0010#¨\u00060"}, m122960d2 = {"Lmd0/ef2;", "", "Lma/w0;", "", "additionalLink", "Lmd0/su;", "calculateAward", "errorToken", "Lmd0/te2;", "inModuleMessage", "itineraryNumber", "", "Lmd0/gf2;", "journeyCriterias", "Lmd0/of2;", "rafInfo", "referer", "sessionId", "travelApiId", "tripFolderId", "tripItemId", "userEmail", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.ef2, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class NotificationOptionalContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> additionalLink;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CalculateAwardInput> calculateAward;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> errorToken;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<NotificationInModuleMessageInput> inModuleMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> itineraryNumber;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<NotificationOptionalContextJourneyCriteriaInput>> journeyCriterias;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<NotificationRafInfoInput> rafInfo;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> referer;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> sessionId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> travelApiId;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripFolderId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripItemId;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> userEmail;

    public NotificationOptionalContextInput() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<String> m149369a() {
        return this.additionalLink;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<CalculateAwardInput> m149370b() {
        return this.calculateAward;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m149371c() {
        return this.errorToken;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<NotificationInModuleMessageInput> m149372d() {
        return this.inModuleMessage;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<String> m149373e() {
        return this.itineraryNumber;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationOptionalContextInput)) {
            return false;
        }
        NotificationOptionalContextInput notificationOptionalContextInput = (NotificationOptionalContextInput) other;
        return Intrinsics.m123810e(this.additionalLink, notificationOptionalContextInput.additionalLink) && Intrinsics.m123810e(this.calculateAward, notificationOptionalContextInput.calculateAward) && Intrinsics.m123810e(this.errorToken, notificationOptionalContextInput.errorToken) && Intrinsics.m123810e(this.inModuleMessage, notificationOptionalContextInput.inModuleMessage) && Intrinsics.m123810e(this.itineraryNumber, notificationOptionalContextInput.itineraryNumber) && Intrinsics.m123810e(this.journeyCriterias, notificationOptionalContextInput.journeyCriterias) && Intrinsics.m123810e(this.rafInfo, notificationOptionalContextInput.rafInfo) && Intrinsics.m123810e(this.referer, notificationOptionalContextInput.referer) && Intrinsics.m123810e(this.sessionId, notificationOptionalContextInput.sessionId) && Intrinsics.m123810e(this.travelApiId, notificationOptionalContextInput.travelApiId) && Intrinsics.m123810e(this.tripFolderId, notificationOptionalContextInput.tripFolderId) && Intrinsics.m123810e(this.tripItemId, notificationOptionalContextInput.tripItemId) && Intrinsics.m123810e(this.userEmail, notificationOptionalContextInput.userEmail);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<List<NotificationOptionalContextJourneyCriteriaInput>> m149374f() {
        return this.journeyCriterias;
    }

    @NotNull
    /* renamed from: g */
    public final AbstractC46506w0<NotificationRafInfoInput> m149375g() {
        return this.rafInfo;
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC46506w0<String> m149376h() {
        return this.referer;
    }

    public int hashCode() {
        return (((((((((((((((((((((((this.additionalLink.hashCode() * 31) + this.calculateAward.hashCode()) * 31) + this.errorToken.hashCode()) * 31) + this.inModuleMessage.hashCode()) * 31) + this.itineraryNumber.hashCode()) * 31) + this.journeyCriterias.hashCode()) * 31) + this.rafInfo.hashCode()) * 31) + this.referer.hashCode()) * 31) + this.sessionId.hashCode()) * 31) + this.travelApiId.hashCode()) * 31) + this.tripFolderId.hashCode()) * 31) + this.tripItemId.hashCode()) * 31) + this.userEmail.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final AbstractC46506w0<String> m149377i() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: j */
    public final AbstractC46506w0<String> m149378j() {
        return this.travelApiId;
    }

    @NotNull
    /* renamed from: k */
    public final AbstractC46506w0<String> m149379k() {
        return this.tripFolderId;
    }

    @NotNull
    /* renamed from: l */
    public final AbstractC46506w0<String> m149380l() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: m */
    public final AbstractC46506w0<String> m149381m() {
        return this.userEmail;
    }

    @NotNull
    public String toString() {
        return "NotificationOptionalContextInput(additionalLink=" + this.additionalLink + ", calculateAward=" + this.calculateAward + ", errorToken=" + this.errorToken + ", inModuleMessage=" + this.inModuleMessage + ", itineraryNumber=" + this.itineraryNumber + ", journeyCriterias=" + this.journeyCriterias + ", rafInfo=" + this.rafInfo + ", referer=" + this.referer + ", sessionId=" + this.sessionId + ", travelApiId=" + this.travelApiId + ", tripFolderId=" + this.tripFolderId + ", tripItemId=" + this.tripItemId + ", userEmail=" + this.userEmail + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NotificationOptionalContextInput(@NotNull AbstractC46506w0<String> additionalLink, @NotNull AbstractC46506w0<CalculateAwardInput> calculateAward, @NotNull AbstractC46506w0<String> errorToken, @NotNull AbstractC46506w0<NotificationInModuleMessageInput> inModuleMessage, @NotNull AbstractC46506w0<String> itineraryNumber, @NotNull AbstractC46506w0<? extends List<NotificationOptionalContextJourneyCriteriaInput>> journeyCriterias, @NotNull AbstractC46506w0<NotificationRafInfoInput> rafInfo, @NotNull AbstractC46506w0<String> referer, @NotNull AbstractC46506w0<String> sessionId, @NotNull AbstractC46506w0<String> travelApiId, @NotNull AbstractC46506w0<String> tripFolderId, @NotNull AbstractC46506w0<String> tripItemId, @NotNull AbstractC46506w0<String> userEmail) {
        Intrinsics.checkNotNullParameter(additionalLink, "additionalLink");
        Intrinsics.checkNotNullParameter(calculateAward, "calculateAward");
        Intrinsics.checkNotNullParameter(errorToken, "errorToken");
        Intrinsics.checkNotNullParameter(inModuleMessage, "inModuleMessage");
        Intrinsics.checkNotNullParameter(itineraryNumber, "itineraryNumber");
        Intrinsics.checkNotNullParameter(journeyCriterias, "journeyCriterias");
        Intrinsics.checkNotNullParameter(rafInfo, "rafInfo");
        Intrinsics.checkNotNullParameter(referer, "referer");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(travelApiId, "travelApiId");
        Intrinsics.checkNotNullParameter(tripFolderId, "tripFolderId");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        this.additionalLink = additionalLink;
        this.calculateAward = calculateAward;
        this.errorToken = errorToken;
        this.inModuleMessage = inModuleMessage;
        this.itineraryNumber = itineraryNumber;
        this.journeyCriterias = journeyCriterias;
        this.rafInfo = rafInfo;
        this.referer = referer;
        this.sessionId = sessionId;
        this.travelApiId = travelApiId;
        this.tripFolderId = tripFolderId;
        this.tripItemId = tripItemId;
        this.userEmail = userEmail;
    }

    public /* synthetic */ NotificationOptionalContextInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, AbstractC46506w0 abstractC46506w05, AbstractC46506w0 abstractC46506w06, AbstractC46506w0 abstractC46506w07, AbstractC46506w0 abstractC46506w08, AbstractC46506w0 abstractC46506w09, AbstractC46506w0 abstractC46506w010, AbstractC46506w0 abstractC46506w011, AbstractC46506w0 abstractC46506w012, AbstractC46506w0 abstractC46506w013, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04, (i14 & 16) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w05, (i14 & 32) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w06, (i14 & 64) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w07, (i14 & 128) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w08, (i14 & 256) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w09, (i14 & 512) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w010, (i14 & 1024) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w011, (i14 & 2048) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w012, (i14 & 4096) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w013);
    }
}
