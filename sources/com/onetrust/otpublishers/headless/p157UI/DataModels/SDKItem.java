package com.onetrust.otpublishers.headless.p157UI.DataModels;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J3\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\f¨\u0006\u001a"}, m122960d2 = {"Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItem;", "", "id", "", "name", "description", "consentState", "Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItemConsentState;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItemConsentState;)V", "getConsentState", "()Lcom/onetrust/otpublishers/headless/UI/DataModels/SDKItemConsentState;", "getDescription", "()Ljava/lang/String;", "getId", "getName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "OTPublishersHeadlessSDK_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: com.onetrust.otpublishers.headless.UI.DataModels.f, reason: from Kotlin metadata and from toString */
/* loaded from: classes11.dex */
public final /* data */ class SDKItem {

    /* renamed from: a, reason: from toString */
    @NotNull
    public final String id;

    /* renamed from: b, reason: from toString */
    @NotNull
    public final String name;

    /* renamed from: c, reason: from toString */
    public final String description;

    /* renamed from: d, reason: from toString */
    @NotNull
    public final SDKItemConsentState consentState;

    public SDKItem(@NotNull String id4, @NotNull String name, String str, @NotNull SDKItemConsentState consentState) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(consentState, "consentState");
        this.id = id4;
        this.name = name;
        this.description = str;
        this.consentState = consentState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDKItem)) {
            return false;
        }
        SDKItem sDKItem = (SDKItem) other;
        return Intrinsics.m123810e(this.id, sDKItem.id) && Intrinsics.m123810e(this.name, sDKItem.name) && Intrinsics.m123810e(this.description, sDKItem.description) && this.consentState == sDKItem.consentState;
    }

    public int hashCode() {
        int iHashCode = ((this.id.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.description;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.consentState.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDKItem(id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", consentState=" + this.consentState + ')';
    }
}
