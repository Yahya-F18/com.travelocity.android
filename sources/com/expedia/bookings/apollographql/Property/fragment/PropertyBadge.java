package com.expedia.bookings.apollographql.Property.fragment;

import com.expedia.bookings.apollographql.type.Theme;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyBadge.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001:\u0002'(B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J@\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001f\u001a\u0004\b \u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010\u000fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b&\u0010\u0013¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/apollographql/type/Theme;", "theme_temp", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Icon_temp;", "icon_temp", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Mark;", "mark", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/Theme;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Icon_temp;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Mark;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/apollographql/type/Theme;", "component3", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Icon_temp;", "component4", "()Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Mark;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/Theme;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Icon_temp;Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Mark;)Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getText", "Lcom/expedia/bookings/apollographql/type/Theme;", "getTheme_temp", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Icon_temp;", "getIcon_temp", "Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Mark;", "getMark", "Icon_temp", "Mark", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PropertyBadge implements InterfaceC46486m0 {
    private final Icon_temp icon_temp;
    private final Mark mark;
    private final String text;
    private final Theme theme_temp;

    /* compiled from: PropertyBadge.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Icon_temp;", "", "id", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Icon_temp {

        @NotNull
        private final String description;

        @NotNull
        private final String id;

        public Icon_temp(@NotNull String id4, @NotNull String description) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id4;
            this.description = description;
        }

        public static /* synthetic */ Icon_temp copy$default(Icon_temp icon_temp, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = icon_temp.id;
            }
            if ((i14 & 2) != 0) {
                str2 = icon_temp.description;
            }
            return icon_temp.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final Icon_temp copy(@NotNull String id4, @NotNull String description) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            return new Icon_temp(id4, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon_temp)) {
                return false;
            }
            Icon_temp icon_temp = (Icon_temp) other;
            return Intrinsics.m123810e(this.id, icon_temp.id) && Intrinsics.m123810e(this.description, icon_temp.description);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon_temp(id=" + this.id + ", description=" + this.description + ")";
        }
    }

    /* compiled from: PropertyBadge.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/Property/fragment/PropertyBadge$Mark;", "", "id", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getDescription", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Mark {

        @NotNull
        private final String description;

        @NotNull
        private final String id;

        public Mark(@NotNull String id4, @NotNull String description) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            this.id = id4;
            this.description = description;
        }

        public static /* synthetic */ Mark copy$default(Mark mark, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = mark.id;
            }
            if ((i14 & 2) != 0) {
                str2 = mark.description;
            }
            return mark.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final Mark copy(@NotNull String id4, @NotNull String description) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(description, "description");
            return new Mark(id4, description);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Mark)) {
                return false;
            }
            Mark mark = (Mark) other;
            return Intrinsics.m123810e(this.id, mark.id) && Intrinsics.m123810e(this.description, mark.description);
        }

        @NotNull
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.description.hashCode();
        }

        @NotNull
        public String toString() {
            return "Mark(id=" + this.id + ", description=" + this.description + ")";
        }
    }

    public PropertyBadge(String str, Theme theme, Icon_temp icon_temp, Mark mark) {
        this.text = str;
        this.theme_temp = theme;
        this.icon_temp = icon_temp;
        this.mark = mark;
    }

    public static /* synthetic */ PropertyBadge copy$default(PropertyBadge propertyBadge, String str, Theme theme, Icon_temp icon_temp, Mark mark, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = propertyBadge.text;
        }
        if ((i14 & 2) != 0) {
            theme = propertyBadge.theme_temp;
        }
        if ((i14 & 4) != 0) {
            icon_temp = propertyBadge.icon_temp;
        }
        if ((i14 & 8) != 0) {
            mark = propertyBadge.mark;
        }
        return propertyBadge.copy(str, theme, icon_temp, mark);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final Theme getTheme_temp() {
        return this.theme_temp;
    }

    /* renamed from: component3, reason: from getter */
    public final Icon_temp getIcon_temp() {
        return this.icon_temp;
    }

    /* renamed from: component4, reason: from getter */
    public final Mark getMark() {
        return this.mark;
    }

    @NotNull
    public final PropertyBadge copy(String text, Theme theme_temp, Icon_temp icon_temp, Mark mark) {
        return new PropertyBadge(text, theme_temp, icon_temp, mark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyBadge)) {
            return false;
        }
        PropertyBadge propertyBadge = (PropertyBadge) other;
        return Intrinsics.m123810e(this.text, propertyBadge.text) && this.theme_temp == propertyBadge.theme_temp && Intrinsics.m123810e(this.icon_temp, propertyBadge.icon_temp) && Intrinsics.m123810e(this.mark, propertyBadge.mark);
    }

    public final Icon_temp getIcon_temp() {
        return this.icon_temp;
    }

    public final Mark getMark() {
        return this.mark;
    }

    public final String getText() {
        return this.text;
    }

    public final Theme getTheme_temp() {
        return this.theme_temp;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Theme theme = this.theme_temp;
        int iHashCode2 = (iHashCode + (theme == null ? 0 : theme.hashCode())) * 31;
        Icon_temp icon_temp = this.icon_temp;
        int iHashCode3 = (iHashCode2 + (icon_temp == null ? 0 : icon_temp.hashCode())) * 31;
        Mark mark = this.mark;
        return iHashCode3 + (mark != null ? mark.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PropertyBadge(text=" + this.text + ", theme_temp=" + this.theme_temp + ", icon_temp=" + this.icon_temp + ", mark=" + this.mark + ")";
    }
}
