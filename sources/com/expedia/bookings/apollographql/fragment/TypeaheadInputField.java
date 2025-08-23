package com.expedia.bookings.apollographql.fragment;

import com.expedia.bookings.apollographql.type.EGDSTypeaheadRenderType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeaheadInputField.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001:\u0003DEFB{\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0017J\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0017J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0011HÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b'\u0010\u0017J\u009c\u0001\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010\u0017J\u0010\u0010,\u001a\u00020+HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020\r2\b\u0010/\u001a\u0004\u0018\u00010.HÖ\u0003¢\u0006\u0004\b0\u00101R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b4\u0010\u0017R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b5\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u00102\u001a\u0004\b6\u0010\u0017R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b8\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u00102\u001a\u0004\b9\u0010\u0017R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u00102\u001a\u0004\b:\u0010\u0017R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010;\u001a\u0004\b<\u0010 R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010=\u001a\u0004\b>\u0010\"R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010?\u001a\u0004\b@\u0010$R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010A\u001a\u0004\bB\u0010&R\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u00102\u001a\u0004\bC\u0010\u0017¨\u0006G"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField;", "Lma/m0;", "", "egdsElementId", "errorMessage", "instructions", PillElement.JSON_PROPERTY_LABEL, "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;", "leftIcon", "placeholder", "typeaheadPlaceholder", "Lcom/expedia/bookings/apollographql/type/EGDSTypeaheadRenderType;", "renderType", "", "required", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;", "rightIcon", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;", "typeaheadInfo", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/EGDSTypeaheadRenderType;Ljava/lang/Boolean;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "()Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;", "component6", "component7", "component8", "()Lcom/expedia/bookings/apollographql/type/EGDSTypeaheadRenderType;", "component9", "()Ljava/lang/Boolean;", "component10", "()Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;", "component11", "()Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/EGDSTypeaheadRenderType;Ljava/lang/Boolean;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;Ljava/lang/String;)Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEgdsElementId", "getErrorMessage", "getInstructions", "getLabel", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;", "getLeftIcon", "getPlaceholder", "getTypeaheadPlaceholder", "Lcom/expedia/bookings/apollographql/type/EGDSTypeaheadRenderType;", "getRenderType", "Ljava/lang/Boolean;", "getRequired", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;", "getRightIcon", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;", "getTypeaheadInfo", "getValue", "LeftIcon", "RightIcon", "TypeaheadInfo", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class TypeaheadInputField implements InterfaceC46486m0 {
    private final String egdsElementId;
    private final String errorMessage;
    private final String instructions;

    @NotNull
    private final String label;
    private final LeftIcon leftIcon;
    private final String placeholder;
    private final EGDSTypeaheadRenderType renderType;
    private final Boolean required;
    private final RightIcon rightIcon;

    @NotNull
    private final TypeaheadInfo typeaheadInfo;
    private final String typeaheadPlaceholder;
    private final String value;

    /* compiled from: TypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$LeftIcon;", "", "__typename", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/apollographql/fragment/Icon;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/Icon;)V", "get__typename", "()Ljava/lang/String;", "getIcon", "()Lcom/expedia/bookings/apollographql/fragment/Icon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class LeftIcon {

        @NotNull
        private final String __typename;

        @NotNull
        private final Icon icon;

        public LeftIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        public static /* synthetic */ LeftIcon copy$default(LeftIcon leftIcon, String str, Icon icon, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = leftIcon.__typename;
            }
            if ((i14 & 2) != 0) {
                icon = leftIcon.icon;
            }
            return leftIcon.copy(str, icon);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final LeftIcon copy(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new LeftIcon(__typename, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LeftIcon)) {
                return false;
            }
            LeftIcon leftIcon = (LeftIcon) other;
            return Intrinsics.m123810e(this.__typename, leftIcon.__typename) && Intrinsics.m123810e(this.icon, leftIcon.icon);
        }

        @NotNull
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeftIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: TypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$RightIcon;", "", "__typename", "", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/apollographql/fragment/Icon;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/Icon;)V", "get__typename", "()Ljava/lang/String;", "getIcon", "()Lcom/expedia/bookings/apollographql/fragment/Icon;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class RightIcon {

        @NotNull
        private final String __typename;

        @NotNull
        private final Icon icon;

        public RightIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        public static /* synthetic */ RightIcon copy$default(RightIcon rightIcon, String str, Icon icon, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = rightIcon.__typename;
            }
            if ((i14 & 2) != 0) {
                icon = rightIcon.icon;
            }
            return rightIcon.copy(str, icon);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final RightIcon copy(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            return new RightIcon(__typename, icon);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RightIcon)) {
                return false;
            }
            RightIcon rightIcon = (RightIcon) other;
            return Intrinsics.m123810e(this.__typename, rightIcon.__typename) && Intrinsics.m123810e(this.icon, rightIcon.icon);
        }

        @NotNull
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "RightIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: TypeaheadInputField.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/TypeaheadInputField$TypeaheadInfo;", "", "__typename", "", "typeaheadInfo", "Lcom/expedia/bookings/apollographql/fragment/TypeaheadInfo;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/TypeaheadInfo;)V", "get__typename", "()Ljava/lang/String;", "getTypeaheadInfo", "()Lcom/expedia/bookings/apollographql/fragment/TypeaheadInfo;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class TypeaheadInfo {

        @NotNull
        private final String __typename;

        @NotNull
        private final com.expedia.bookings.apollographql.fragment.TypeaheadInfo typeaheadInfo;

        public TypeaheadInfo(@NotNull String __typename, @NotNull com.expedia.bookings.apollographql.fragment.TypeaheadInfo typeaheadInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(typeaheadInfo, "typeaheadInfo");
            this.__typename = __typename;
            this.typeaheadInfo = typeaheadInfo;
        }

        public static /* synthetic */ TypeaheadInfo copy$default(TypeaheadInfo typeaheadInfo, String str, com.expedia.bookings.apollographql.fragment.TypeaheadInfo typeaheadInfo2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = typeaheadInfo.__typename;
            }
            if ((i14 & 2) != 0) {
                typeaheadInfo2 = typeaheadInfo.typeaheadInfo;
            }
            return typeaheadInfo.copy(str, typeaheadInfo2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final com.expedia.bookings.apollographql.fragment.TypeaheadInfo getTypeaheadInfo() {
            return this.typeaheadInfo;
        }

        @NotNull
        public final TypeaheadInfo copy(@NotNull String __typename, @NotNull com.expedia.bookings.apollographql.fragment.TypeaheadInfo typeaheadInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(typeaheadInfo, "typeaheadInfo");
            return new TypeaheadInfo(__typename, typeaheadInfo);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TypeaheadInfo)) {
                return false;
            }
            TypeaheadInfo typeaheadInfo = (TypeaheadInfo) other;
            return Intrinsics.m123810e(this.__typename, typeaheadInfo.__typename) && Intrinsics.m123810e(this.typeaheadInfo, typeaheadInfo.typeaheadInfo);
        }

        @NotNull
        public final com.expedia.bookings.apollographql.fragment.TypeaheadInfo getTypeaheadInfo() {
            return this.typeaheadInfo;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.typeaheadInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "TypeaheadInfo(__typename=" + this.__typename + ", typeaheadInfo=" + this.typeaheadInfo + ")";
        }
    }

    public TypeaheadInputField(String str, String str2, String str3, @NotNull String label, LeftIcon leftIcon, String str4, String str5, EGDSTypeaheadRenderType eGDSTypeaheadRenderType, Boolean bool, RightIcon rightIcon, @NotNull TypeaheadInfo typeaheadInfo, String str6) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(typeaheadInfo, "typeaheadInfo");
        this.egdsElementId = str;
        this.errorMessage = str2;
        this.instructions = str3;
        this.label = label;
        this.leftIcon = leftIcon;
        this.placeholder = str4;
        this.typeaheadPlaceholder = str5;
        this.renderType = eGDSTypeaheadRenderType;
        this.required = bool;
        this.rightIcon = rightIcon;
        this.typeaheadInfo = typeaheadInfo;
        this.value = str6;
    }

    public static /* synthetic */ TypeaheadInputField copy$default(TypeaheadInputField typeaheadInputField, String str, String str2, String str3, String str4, LeftIcon leftIcon, String str5, String str6, EGDSTypeaheadRenderType eGDSTypeaheadRenderType, Boolean bool, RightIcon rightIcon, TypeaheadInfo typeaheadInfo, String str7, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = typeaheadInputField.egdsElementId;
        }
        if ((i14 & 2) != 0) {
            str2 = typeaheadInputField.errorMessage;
        }
        if ((i14 & 4) != 0) {
            str3 = typeaheadInputField.instructions;
        }
        if ((i14 & 8) != 0) {
            str4 = typeaheadInputField.label;
        }
        if ((i14 & 16) != 0) {
            leftIcon = typeaheadInputField.leftIcon;
        }
        if ((i14 & 32) != 0) {
            str5 = typeaheadInputField.placeholder;
        }
        if ((i14 & 64) != 0) {
            str6 = typeaheadInputField.typeaheadPlaceholder;
        }
        if ((i14 & 128) != 0) {
            eGDSTypeaheadRenderType = typeaheadInputField.renderType;
        }
        if ((i14 & 256) != 0) {
            bool = typeaheadInputField.required;
        }
        if ((i14 & 512) != 0) {
            rightIcon = typeaheadInputField.rightIcon;
        }
        if ((i14 & 1024) != 0) {
            typeaheadInfo = typeaheadInputField.typeaheadInfo;
        }
        if ((i14 & 2048) != 0) {
            str7 = typeaheadInputField.value;
        }
        TypeaheadInfo typeaheadInfo2 = typeaheadInfo;
        String str8 = str7;
        Boolean bool2 = bool;
        RightIcon rightIcon2 = rightIcon;
        String str9 = str6;
        EGDSTypeaheadRenderType eGDSTypeaheadRenderType2 = eGDSTypeaheadRenderType;
        LeftIcon leftIcon2 = leftIcon;
        String str10 = str5;
        return typeaheadInputField.copy(str, str2, str3, str4, leftIcon2, str10, str9, eGDSTypeaheadRenderType2, bool2, rightIcon2, typeaheadInfo2, str8);
    }

    /* renamed from: component1, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: component10, reason: from getter */
    public final RightIcon getRightIcon() {
        return this.rightIcon;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final TypeaheadInfo getTypeaheadInfo() {
        return this.typeaheadInfo;
    }

    /* renamed from: component12, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component2, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component5, reason: from getter */
    public final LeftIcon getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: component7, reason: from getter */
    public final String getTypeaheadPlaceholder() {
        return this.typeaheadPlaceholder;
    }

    /* renamed from: component8, reason: from getter */
    public final EGDSTypeaheadRenderType getRenderType() {
        return this.renderType;
    }

    /* renamed from: component9, reason: from getter */
    public final Boolean getRequired() {
        return this.required;
    }

    @NotNull
    public final TypeaheadInputField copy(String egdsElementId, String errorMessage, String instructions, @NotNull String label, LeftIcon leftIcon, String placeholder, String typeaheadPlaceholder, EGDSTypeaheadRenderType renderType, Boolean required, RightIcon rightIcon, @NotNull TypeaheadInfo typeaheadInfo, String value) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(typeaheadInfo, "typeaheadInfo");
        return new TypeaheadInputField(egdsElementId, errorMessage, instructions, label, leftIcon, placeholder, typeaheadPlaceholder, renderType, required, rightIcon, typeaheadInfo, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TypeaheadInputField)) {
            return false;
        }
        TypeaheadInputField typeaheadInputField = (TypeaheadInputField) other;
        return Intrinsics.m123810e(this.egdsElementId, typeaheadInputField.egdsElementId) && Intrinsics.m123810e(this.errorMessage, typeaheadInputField.errorMessage) && Intrinsics.m123810e(this.instructions, typeaheadInputField.instructions) && Intrinsics.m123810e(this.label, typeaheadInputField.label) && Intrinsics.m123810e(this.leftIcon, typeaheadInputField.leftIcon) && Intrinsics.m123810e(this.placeholder, typeaheadInputField.placeholder) && Intrinsics.m123810e(this.typeaheadPlaceholder, typeaheadInputField.typeaheadPlaceholder) && this.renderType == typeaheadInputField.renderType && Intrinsics.m123810e(this.required, typeaheadInputField.required) && Intrinsics.m123810e(this.rightIcon, typeaheadInputField.rightIcon) && Intrinsics.m123810e(this.typeaheadInfo, typeaheadInputField.typeaheadInfo) && Intrinsics.m123810e(this.value, typeaheadInputField.value);
    }

    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    public final LeftIcon getLeftIcon() {
        return this.leftIcon;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final EGDSTypeaheadRenderType getRenderType() {
        return this.renderType;
    }

    public final Boolean getRequired() {
        return this.required;
    }

    public final RightIcon getRightIcon() {
        return this.rightIcon;
    }

    @NotNull
    public final TypeaheadInfo getTypeaheadInfo() {
        return this.typeaheadInfo;
    }

    public final String getTypeaheadPlaceholder() {
        return this.typeaheadPlaceholder;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.errorMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.instructions;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.label.hashCode()) * 31;
        LeftIcon leftIcon = this.leftIcon;
        int iHashCode4 = (iHashCode3 + (leftIcon == null ? 0 : leftIcon.hashCode())) * 31;
        String str4 = this.placeholder;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.typeaheadPlaceholder;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        EGDSTypeaheadRenderType eGDSTypeaheadRenderType = this.renderType;
        int iHashCode7 = (iHashCode6 + (eGDSTypeaheadRenderType == null ? 0 : eGDSTypeaheadRenderType.hashCode())) * 31;
        Boolean bool = this.required;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        RightIcon rightIcon = this.rightIcon;
        int iHashCode9 = (((iHashCode8 + (rightIcon == null ? 0 : rightIcon.hashCode())) * 31) + this.typeaheadInfo.hashCode()) * 31;
        String str6 = this.value;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TypeaheadInputField(egdsElementId=" + this.egdsElementId + ", errorMessage=" + this.errorMessage + ", instructions=" + this.instructions + ", label=" + this.label + ", leftIcon=" + this.leftIcon + ", placeholder=" + this.placeholder + ", typeaheadPlaceholder=" + this.typeaheadPlaceholder + ", renderType=" + this.renderType + ", required=" + this.required + ", rightIcon=" + this.rightIcon + ", typeaheadInfo=" + this.typeaheadInfo + ", value=" + this.value + ")";
    }
}
