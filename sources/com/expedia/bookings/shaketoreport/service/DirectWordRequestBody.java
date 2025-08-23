package com.expedia.bookings.shaketoreport.service;

import com.p063eg.clickstream.serde.Key;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: DirectWordRequestBody.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\t\u001a\u00020\u0003HÂ\u0003J\t\u0010\n\u001a\u00020\u0003HÂ\u0003J\t\u0010\u000b\u001a\u00020\u0006HÂ\u0003J'\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0010\u0010\u0002\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/service/DirectWordRequestBody;", "", "email", "", "description", "directWordMetaData", "Lcom/expedia/bookings/shaketoreport/service/DirectWordMetaData;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/shaketoreport/service/DirectWordMetaData;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DirectWordRequestBody {
    public static final int $stable = 0;

    @InterfaceC55851c("verbatim")
    @NotNull
    private final String description;

    @InterfaceC55851c(Key.METADATA)
    @NotNull
    private final DirectWordMetaData directWordMetaData;

    @InterfaceC55851c("email")
    @NotNull
    private final String email;

    public DirectWordRequestBody(@NotNull String email, @NotNull String description, @NotNull DirectWordMetaData directWordMetaData) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(directWordMetaData, "directWordMetaData");
        this.email = email;
        this.description = description;
        this.directWordMetaData = directWordMetaData;
    }

    /* renamed from: component1, reason: from getter */
    private final String getEmail() {
        return this.email;
    }

    /* renamed from: component2, reason: from getter */
    private final String getDescription() {
        return this.description;
    }

    /* renamed from: component3, reason: from getter */
    private final DirectWordMetaData getDirectWordMetaData() {
        return this.directWordMetaData;
    }

    public static /* synthetic */ DirectWordRequestBody copy$default(DirectWordRequestBody directWordRequestBody, String str, String str2, DirectWordMetaData directWordMetaData, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = directWordRequestBody.email;
        }
        if ((i14 & 2) != 0) {
            str2 = directWordRequestBody.description;
        }
        if ((i14 & 4) != 0) {
            directWordMetaData = directWordRequestBody.directWordMetaData;
        }
        return directWordRequestBody.copy(str, str2, directWordMetaData);
    }

    @NotNull
    public final DirectWordRequestBody copy(@NotNull String email, @NotNull String description, @NotNull DirectWordMetaData directWordMetaData) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(directWordMetaData, "directWordMetaData");
        return new DirectWordRequestBody(email, description, directWordMetaData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DirectWordRequestBody)) {
            return false;
        }
        DirectWordRequestBody directWordRequestBody = (DirectWordRequestBody) other;
        return Intrinsics.m123810e(this.email, directWordRequestBody.email) && Intrinsics.m123810e(this.description, directWordRequestBody.description) && Intrinsics.m123810e(this.directWordMetaData, directWordRequestBody.directWordMetaData);
    }

    public int hashCode() {
        return (((this.email.hashCode() * 31) + this.description.hashCode()) * 31) + this.directWordMetaData.hashCode();
    }

    @NotNull
    public String toString() {
        return "DirectWordRequestBody(email=" + this.email + ", description=" + this.description + ", directWordMetaData=" + this.directWordMetaData + ")";
    }
}
