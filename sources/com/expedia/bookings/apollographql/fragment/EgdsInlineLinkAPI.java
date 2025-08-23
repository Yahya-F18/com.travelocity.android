package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.EGDSLinkSize;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsInlineLinkAPI.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0001&B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001e\u001a\u0004\b\u001f\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010 \u001a\u0004\b!\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010$\u001a\u0004\b%\u0010\u0013¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsInlineLinkAPI;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/apollographql/fragment/EgdsInlineLinkAPI$Action;", "action", "Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;", "size", "", "disabled", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/EgdsInlineLinkAPI$Action;Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;Z)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/fragment/EgdsInlineLinkAPI$Action;", "component3", "()Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;", "component4", "()Z", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/EgdsInlineLinkAPI$Action;Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;Z)Lcom/expedia/bookings/apollographql/fragment/EgdsInlineLinkAPI;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lcom/expedia/bookings/apollographql/fragment/EgdsInlineLinkAPI$Action;", "getAction", "Lcom/expedia/bookings/apollographql/type/EGDSLinkSize;", "getSize", "Z", "getDisabled", "Action", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EgdsInlineLinkAPI implements InterfaceC46486m0 {

    @NotNull
    private final Action action;
    private final boolean disabled;

    @NotNull
    private final EGDSLinkSize size;

    @NotNull
    private final String text;

    /* compiled from: EgdsInlineLinkAPI.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/EgdsInlineLinkAPI$Action;", "", "__typename", "", "linkAction", "Lcom/expedia/bookings/apollographql/fragment/LinkAction;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/LinkAction;)V", "get__typename", "()Ljava/lang/String;", "getLinkAction", "()Lcom/expedia/bookings/apollographql/fragment/LinkAction;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Action {

        @NotNull
        private final String __typename;

        @NotNull
        private final LinkAction linkAction;

        public Action(@NotNull String __typename, @NotNull LinkAction linkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.__typename = __typename;
            this.linkAction = linkAction;
        }

        public static /* synthetic */ Action copy$default(Action action, String str, LinkAction linkAction, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = action.__typename;
            }
            if ((i14 & 2) != 0) {
                linkAction = action.linkAction;
            }
            return action.copy(str, linkAction);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final LinkAction getLinkAction() {
            return this.linkAction;
        }

        @NotNull
        public final Action copy(@NotNull String __typename, @NotNull LinkAction linkAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            return new Action(__typename, linkAction);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.linkAction, action.linkAction);
        }

        @NotNull
        public final LinkAction getLinkAction() {
            return this.linkAction;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.linkAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", linkAction=" + this.linkAction + ")";
        }
    }

    public EgdsInlineLinkAPI(@NotNull String text, @NotNull Action action, @NotNull EGDSLinkSize size, boolean z14) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(size, "size");
        this.text = text;
        this.action = action;
        this.size = size;
        this.disabled = z14;
    }

    public static /* synthetic */ EgdsInlineLinkAPI copy$default(EgdsInlineLinkAPI egdsInlineLinkAPI, String str, Action action, EGDSLinkSize eGDSLinkSize, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = egdsInlineLinkAPI.text;
        }
        if ((i14 & 2) != 0) {
            action = egdsInlineLinkAPI.action;
        }
        if ((i14 & 4) != 0) {
            eGDSLinkSize = egdsInlineLinkAPI.size;
        }
        if ((i14 & 8) != 0) {
            z14 = egdsInlineLinkAPI.disabled;
        }
        return egdsInlineLinkAPI.copy(str, action, eGDSLinkSize, z14);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final EGDSLinkSize getSize() {
        return this.size;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    @NotNull
    public final EgdsInlineLinkAPI copy(@NotNull String text, @NotNull Action action, @NotNull EGDSLinkSize size, boolean disabled) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(size, "size");
        return new EgdsInlineLinkAPI(text, action, size, disabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsInlineLinkAPI)) {
            return false;
        }
        EgdsInlineLinkAPI egdsInlineLinkAPI = (EgdsInlineLinkAPI) other;
        return Intrinsics.m123810e(this.text, egdsInlineLinkAPI.text) && Intrinsics.m123810e(this.action, egdsInlineLinkAPI.action) && this.size == egdsInlineLinkAPI.size && this.disabled == egdsInlineLinkAPI.disabled;
    }

    @NotNull
    public final Action getAction() {
        return this.action;
    }

    public final boolean getDisabled() {
        return this.disabled;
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
        return (((((this.text.hashCode() * 31) + this.action.hashCode()) * 31) + this.size.hashCode()) * 31) + Boolean.hashCode(this.disabled);
    }

    @NotNull
    public String toString() {
        return "EgdsInlineLinkAPI(text=" + this.text + ", action=" + this.action + ", size=" + this.size + ", disabled=" + this.disabled + ")";
    }
}
