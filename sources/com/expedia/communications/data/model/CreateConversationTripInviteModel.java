package com.expedia.communications.data.model;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreateConversationTripInviteModel.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003JC\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/communications/data/model/CreateConversationTripInviteModel;", "", "inviteUrl", "", GrowthMobileProviderImpl.MESSAGE, "title", "expirationMessage", "imageURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getInviteUrl", "()Ljava/lang/String;", "getMessage", "getTitle", "getExpirationMessage", "getImageURL", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CreateConversationTripInviteModel {
    public static final int $stable = 0;
    private final String expirationMessage;
    private final String imageURL;

    @NotNull
    private final String inviteUrl;
    private final String message;
    private final String title;

    public CreateConversationTripInviteModel(@NotNull String inviteUrl, String str, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(inviteUrl, "inviteUrl");
        this.inviteUrl = inviteUrl;
        this.message = str;
        this.title = str2;
        this.expirationMessage = str3;
        this.imageURL = str4;
    }

    public static /* synthetic */ CreateConversationTripInviteModel copy$default(CreateConversationTripInviteModel createConversationTripInviteModel, String str, String str2, String str3, String str4, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = createConversationTripInviteModel.inviteUrl;
        }
        if ((i14 & 2) != 0) {
            str2 = createConversationTripInviteModel.message;
        }
        if ((i14 & 4) != 0) {
            str3 = createConversationTripInviteModel.title;
        }
        if ((i14 & 8) != 0) {
            str4 = createConversationTripInviteModel.expirationMessage;
        }
        if ((i14 & 16) != 0) {
            str5 = createConversationTripInviteModel.imageURL;
        }
        String str6 = str5;
        String str7 = str3;
        return createConversationTripInviteModel.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getInviteUrl() {
        return this.inviteUrl;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component4, reason: from getter */
    public final String getExpirationMessage() {
        return this.expirationMessage;
    }

    /* renamed from: component5, reason: from getter */
    public final String getImageURL() {
        return this.imageURL;
    }

    @NotNull
    public final CreateConversationTripInviteModel copy(@NotNull String inviteUrl, String message, String title, String expirationMessage, String imageURL) {
        Intrinsics.checkNotNullParameter(inviteUrl, "inviteUrl");
        return new CreateConversationTripInviteModel(inviteUrl, message, title, expirationMessage, imageURL);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateConversationTripInviteModel)) {
            return false;
        }
        CreateConversationTripInviteModel createConversationTripInviteModel = (CreateConversationTripInviteModel) other;
        return Intrinsics.m123810e(this.inviteUrl, createConversationTripInviteModel.inviteUrl) && Intrinsics.m123810e(this.message, createConversationTripInviteModel.message) && Intrinsics.m123810e(this.title, createConversationTripInviteModel.title) && Intrinsics.m123810e(this.expirationMessage, createConversationTripInviteModel.expirationMessage) && Intrinsics.m123810e(this.imageURL, createConversationTripInviteModel.imageURL);
    }

    public final String getExpirationMessage() {
        return this.expirationMessage;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    @NotNull
    public final String getInviteUrl() {
        return this.inviteUrl;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = this.inviteUrl.hashCode() * 31;
        String str = this.message;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.title;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.expirationMessage;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.imageURL;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateConversationTripInviteModel(inviteUrl=" + this.inviteUrl + ", message=" + this.message + ", title=" + this.title + ", expirationMessage=" + this.expirationMessage + ", imageURL=" + this.imageURL + ")";
    }

    public /* synthetic */ CreateConversationTripInviteModel(String str, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5);
    }
}
