package com.expedia.bookings.itin.common;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinShareTextTemplates.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/ItinShareTextTemplates;", "", "emailSubject", "", "emailBody", "smsBody", "lob", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getEmailSubject", "()Ljava/lang/String;", "getEmailBody", "getSmsBody", "getLob", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinShareTextTemplates {
    public static final int $stable = 0;

    @NotNull
    private final String emailBody;

    @NotNull
    private final String emailSubject;

    @NotNull
    private final String lob;

    @NotNull
    private final String smsBody;

    public ItinShareTextTemplates(@NotNull String emailSubject, @NotNull String emailBody, @NotNull String smsBody, @NotNull String lob) {
        Intrinsics.checkNotNullParameter(emailSubject, "emailSubject");
        Intrinsics.checkNotNullParameter(emailBody, "emailBody");
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        Intrinsics.checkNotNullParameter(lob, "lob");
        this.emailSubject = emailSubject;
        this.emailBody = emailBody;
        this.smsBody = smsBody;
        this.lob = lob;
    }

    public static /* synthetic */ ItinShareTextTemplates copy$default(ItinShareTextTemplates itinShareTextTemplates, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = itinShareTextTemplates.emailSubject;
        }
        if ((i14 & 2) != 0) {
            str2 = itinShareTextTemplates.emailBody;
        }
        if ((i14 & 4) != 0) {
            str3 = itinShareTextTemplates.smsBody;
        }
        if ((i14 & 8) != 0) {
            str4 = itinShareTextTemplates.lob;
        }
        return itinShareTextTemplates.copy(str, str2, str3, str4);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEmailSubject() {
        return this.emailSubject;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getEmailBody() {
        return this.emailBody;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSmsBody() {
        return this.smsBody;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLob() {
        return this.lob;
    }

    @NotNull
    public final ItinShareTextTemplates copy(@NotNull String emailSubject, @NotNull String emailBody, @NotNull String smsBody, @NotNull String lob) {
        Intrinsics.checkNotNullParameter(emailSubject, "emailSubject");
        Intrinsics.checkNotNullParameter(emailBody, "emailBody");
        Intrinsics.checkNotNullParameter(smsBody, "smsBody");
        Intrinsics.checkNotNullParameter(lob, "lob");
        return new ItinShareTextTemplates(emailSubject, emailBody, smsBody, lob);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinShareTextTemplates)) {
            return false;
        }
        ItinShareTextTemplates itinShareTextTemplates = (ItinShareTextTemplates) other;
        return Intrinsics.m123810e(this.emailSubject, itinShareTextTemplates.emailSubject) && Intrinsics.m123810e(this.emailBody, itinShareTextTemplates.emailBody) && Intrinsics.m123810e(this.smsBody, itinShareTextTemplates.smsBody) && Intrinsics.m123810e(this.lob, itinShareTextTemplates.lob);
    }

    @NotNull
    public final String getEmailBody() {
        return this.emailBody;
    }

    @NotNull
    public final String getEmailSubject() {
        return this.emailSubject;
    }

    @NotNull
    public final String getLob() {
        return this.lob;
    }

    @NotNull
    public final String getSmsBody() {
        return this.smsBody;
    }

    public int hashCode() {
        return (((((this.emailSubject.hashCode() * 31) + this.emailBody.hashCode()) * 31) + this.smsBody.hashCode()) * 31) + this.lob.hashCode();
    }

    @NotNull
    public String toString() {
        return "ItinShareTextTemplates(emailSubject=" + this.emailSubject + ", emailBody=" + this.emailBody + ", smsBody=" + this.smsBody + ", lob=" + this.lob + ")";
    }
}
