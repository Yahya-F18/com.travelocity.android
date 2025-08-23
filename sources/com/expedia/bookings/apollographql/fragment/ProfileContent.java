package com.expedia.bookings.apollographql.fragment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileContent.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileContent;", "Lma/m0;", "", "__typename", "Lcom/expedia/bookings/apollographql/fragment/ContentParagraph;", "contentParagraph", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ContentParagraph;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/ContentParagraph;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/ContentParagraph;)Lcom/expedia/bookings/apollographql/fragment/ProfileContent;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "get__typename", "Lcom/expedia/bookings/apollographql/fragment/ContentParagraph;", "getContentParagraph", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileContent implements InterfaceC46486m0 {

    @NotNull
    private final String __typename;
    private final ContentParagraph contentParagraph;

    public ProfileContent(@NotNull String __typename, ContentParagraph contentParagraph) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.contentParagraph = contentParagraph;
    }

    public static /* synthetic */ ProfileContent copy$default(ProfileContent profileContent, String str, ContentParagraph contentParagraph, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = profileContent.__typename;
        }
        if ((i14 & 2) != 0) {
            contentParagraph = profileContent.contentParagraph;
        }
        return profileContent.copy(str, contentParagraph);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    /* renamed from: component2, reason: from getter */
    public final ContentParagraph getContentParagraph() {
        return this.contentParagraph;
    }

    @NotNull
    public final ProfileContent copy(@NotNull String __typename, ContentParagraph contentParagraph) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        return new ProfileContent(__typename, contentParagraph);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileContent)) {
            return false;
        }
        ProfileContent profileContent = (ProfileContent) other;
        return Intrinsics.m123810e(this.__typename, profileContent.__typename) && Intrinsics.m123810e(this.contentParagraph, profileContent.contentParagraph);
    }

    public final ContentParagraph getContentParagraph() {
        return this.contentParagraph;
    }

    @NotNull
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        ContentParagraph contentParagraph = this.contentParagraph;
        return iHashCode + (contentParagraph == null ? 0 : contentParagraph.hashCode());
    }

    @NotNull
    public String toString() {
        return "ProfileContent(__typename=" + this.__typename + ", contentParagraph=" + this.contentParagraph + ")";
    }
}
