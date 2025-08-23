package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.EGDSLinkSize;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProfileLink.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001:\u0001!B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0012\u0010\rJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b\u001e\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010\u000f¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileLink;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/fragment/ProfileLink$LinkAction;", "linkAction", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;", "size", "<init>", "(Lcom/expedia/bookings/apollographql/fragment/ProfileLink$LinkAction;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;)V", "component1", "()Lcom/expedia/bookings/apollographql/fragment/ProfileLink$LinkAction;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;", "copy", "(Lcom/expedia/bookings/apollographql/fragment/ProfileLink$LinkAction;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;)Lcom/expedia/bookings/apollographql/fragment/ProfileLink;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/fragment/ProfileLink$LinkAction;", "getLinkAction", "Ljava/lang/String;", "getText", "Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;", "getSize", "LinkAction", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ProfileLink implements InterfaceC46486m0 {

    @NotNull
    private final LinkAction linkAction;

    @NotNull
    private final EGDSLinkSize size;

    @NotNull
    private final String text;

    /* compiled from: ProfileLink.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/ProfileLink$LinkAction;", "", "__typename", "", "passportFormAction", "Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;)V", "get__typename", "()Ljava/lang/String;", "getPassportFormAction", "()Lcom/expedia/bookings/apollographql/fragment/PassportFormAction;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LinkAction {

        @NotNull
        private final String __typename;
        private final PassportFormAction passportFormAction;

        public LinkAction(@NotNull String __typename, PassportFormAction passportFormAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.passportFormAction = passportFormAction;
        }

        public static /* synthetic */ LinkAction copy$default(LinkAction linkAction, String str, PassportFormAction passportFormAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = linkAction.__typename;
            }
            if ((i14 & 2) != 0) {
                passportFormAction = linkAction.passportFormAction;
            }
            return linkAction.copy(str, passportFormAction);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        /* renamed from: component2, reason: from getter */
        public final PassportFormAction getPassportFormAction() {
            return this.passportFormAction;
        }

        @NotNull
        public final LinkAction copy(@NotNull String __typename, PassportFormAction passportFormAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new LinkAction(__typename, passportFormAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LinkAction)) {
                return false;
            }
            LinkAction linkAction = (LinkAction) other;
            return Intrinsics.m123810e(this.__typename, linkAction.__typename) && Intrinsics.m123810e(this.passportFormAction, linkAction.passportFormAction);
        }

        public final PassportFormAction getPassportFormAction() {
            return this.passportFormAction;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PassportFormAction passportFormAction = this.passportFormAction;
            return iHashCode + (passportFormAction == null ? 0 : passportFormAction.hashCode());
        }

        @NotNull
        public String toString() {
            return "LinkAction(__typename=" + this.__typename + ", passportFormAction=" + this.passportFormAction + ")";
        }
    }

    public ProfileLink(@NotNull LinkAction linkAction, @NotNull String text, @NotNull EGDSLinkSize size) {
        Intrinsics.checkNotNullParameter(linkAction, "linkAction");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(size, "size");
        this.linkAction = linkAction;
        this.text = text;
        this.size = size;
    }

    public static /* synthetic */ ProfileLink copy$default(ProfileLink profileLink, LinkAction linkAction, String str, EGDSLinkSize eGDSLinkSize, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            linkAction = profileLink.linkAction;
        }
        if ((i14 & 2) != 0) {
            str = profileLink.text;
        }
        if ((i14 & 4) != 0) {
            eGDSLinkSize = profileLink.size;
        }
        return profileLink.copy(linkAction, str, eGDSLinkSize);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final LinkAction getLinkAction() {
        return this.linkAction;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final EGDSLinkSize getSize() {
        return this.size;
    }

    @NotNull
    public final ProfileLink copy(@NotNull LinkAction linkAction, @NotNull String text, @NotNull EGDSLinkSize size) {
        Intrinsics.checkNotNullParameter(linkAction, "linkAction");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(size, "size");
        return new ProfileLink(linkAction, text, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileLink)) {
            return false;
        }
        ProfileLink profileLink = (ProfileLink) other;
        return Intrinsics.m123810e(this.linkAction, profileLink.linkAction) && Intrinsics.m123810e(this.text, profileLink.text) && this.size == profileLink.size;
    }

    @NotNull
    public final LinkAction getLinkAction() {
        return this.linkAction;
    }

    @NotNull
    public final EGDSLinkSize getSize() {
        return this.size;
    }

    @NotNull
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        return (((this.linkAction.hashCode() * 31) + this.text.hashCode()) * 31) + this.size.hashCode();
    }

    @NotNull
    public String toString() {
        return "ProfileLink(linkAction=" + this.linkAction + ", text=" + this.text + ", size=" + this.size + ")";
    }
}
